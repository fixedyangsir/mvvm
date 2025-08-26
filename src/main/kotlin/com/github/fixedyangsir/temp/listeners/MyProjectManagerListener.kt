package com.github.fixedyangsir.temp.listeners

import com.android.tools.idea.wizard.template.ModuleTemplateData
import com.intellij.openapi.components.service
import com.intellij.openapi.project.Project
import com.intellij.openapi.project.ProjectManagerListener
import com.github.fixedyangsir.temp.services.MyProjectService
import com.intellij.openapi.vfs.VfsUtil
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import java.text.SimpleDateFormat
import java.util.Date

internal class MyProjectManagerListener : ProjectManagerListener {

    override fun projectOpened(project: Project) {
        projectInstance = project
        if (userName == null) {
            //开启一个子线程
            Thread {
                try {
                    userName = getGitUserName(File(project.basePath))
                    println("userName: " + userName)
                } catch (e: Exception) {

                }
            }.start()
        }

    }

    override fun projectClosing(project: Project) {
        projectInstance = null
        super.projectClosing(project)
    }

    companion object {
        var projectInstance: Project? = null
        var userName: String? = null

        /**
         * 获取注释
         */
        fun getDocComment(): String {
            val createTime = getCreateTime()
            //去掉最后的换行符
            return """
            /**
             * @作者：$userName
             * @时间：$createTime
             * @描述： 
             */
            """

        }

        /**
         * 获取创建时间
         * 2025/6/26 11:39
         */
        fun getCreateTime(): String {
            val date = Date()
            val dateFormat = SimpleDateFormat("yyyy/MM/dd HH:mm")
            return dateFormat.format(date)
        }

        fun savaManifest(
            moduleData: ModuleTemplateData,
            packageName: String,
            activityClass: String
        ) {
            Thread {
                val manifest = moduleData.manifestDir.resolve("AndroidManifest.xml")

                val activityData =
                    "\n\t\t<activity\n\t\t\tandroid:name=\"${packageName}.${activityClass}Activity\"\n\t\t\tandroid:screenOrientation=\"portrait\"\n\t\t\tandroid:theme=\"@style/AppTheme\"/>\n\t</application>"

                val xml = manifest.readText()
                if (!xml.contains("${packageName}.${activityClass}Activity")) {
                    val newXml = xml.replace(
                        "</application>",
                        activityData
                    )
                    manifest.writeText(newXml)
                }
                // 写完文件后执行
                projectInstance?.let {
                    val virtualFile = moduleData.manifestDir
                        .resolve("AndroidManifest.xml")
                        .let { f ->
                            com.intellij.openapi.vfs.LocalFileSystem.getInstance()
                                .refreshAndFindFileByIoFile(f)
                        }

                    virtualFile?.let { vf ->
                        VfsUtil.markDirtyAndRefresh(
                            /* asynchronous = */ false,
                            /* recursive = */ false,
                            /* reloadChildren = */ false,
                            vf
                        )
                    }
                }
            }.start()
        }
    }

    fun getGitUserName(repoDir: File): String? {
        val name = runGitConfig("user.name", repoDir)
        if (!name.isNullOrBlank()) {
            return name
        }
        // fallback to global
        return runGitConfig("--global user.name", repoDir)
    }

    private fun runGitConfig(key: String, repoDir: File): String? {
        return try {

            val parts =
                if (key.startsWith("--global")) listOf("git", "config", "--global", "user.name")
                else listOf("git", "config", "--get", key)
            val process = ProcessBuilder(parts).directory(repoDir).redirectErrorStream(true).start()

            BufferedReader(InputStreamReader(process.inputStream)).use { it.readLine()?.trim() }
        } catch (e: Exception) {
            null
        }
    }
}

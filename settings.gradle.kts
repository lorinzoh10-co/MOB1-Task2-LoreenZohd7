// Opening THIS folder in Android Studio loads all five apps together.
// Choose which app to run from the dropdown next to the Run button.
pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "MOB1-Task2-LoreenZahd"

listOf("DiceRoller", "Lemonade", "TipCalculator", "Affirmations", "Courses").forEach { app ->
    include(":$app")
    project(":$app").projectDir = file("$app/app")
}

# DigTube

A small utility to make browsing YouTube's recycle bin easier. Based on [KVN AUST] [YouTube's Recycle Bin v.4.0.0](https://docs.google.com/document/d/1mV5PhumaIJ8mtH8XmohqXkk5fjK_HlqcineMccPQm5A/edit?usp=drive_link), updated as of Dec 5, 2025).

## Build (IntelliJ)
1. Open the project in IntelliJ IDEA.
2. Configure an artifact: Build \> Generate Artifacts \> JAR \> From modules with dependencies.
3. Build the artifact: Build \> Build Artifacts \> Select the created artifact \> Build.

The built JAR will typically appear under the artifacts output folder (example Windows path):
`out/artifacts/digtube_jar/digtube.jar`

## Run
- From a terminal (Windows PowerShell or CMD):
    - `java -jar out/artifacts/digtube_jar/digtube.jar`

When running, the application shows an interactive menu. The menu returns after each action and loops until the "Exit" option is selected.

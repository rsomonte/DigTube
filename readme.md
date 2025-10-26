# DigTube

A small utility to make browsing YouTube's recycle bin easier. Inspired by @KVNAUST's series — based on the video's map from: _Exploring "0-View YouTube" until I get a Bingo (Halloween)_ (https://youtu.be/Mx-Mna6u4lc?si=ZVEgO7J-ceT9p0Kt, published Oct 24, 2025).

## Build (IntelliJ)
1. Open the project in IntelliJ IDEA.
2. Configure an artifact: Build \> Generate Artifacts \> JAR \> From modules with dependencies.
3. Build the artifact: Build \> Build Artifacts \> Select the created artifact \> Build.

The built JAR will typically appear under the artifacts output folder (example Windows path):
`out\artifacts\digtube_jar\digtube.jar`

## Run
- From a terminal (Windows PowerShell or CMD):
    - `java -jar out\artifacts\digtube_jar\digtube.jar`

When running, the application shows an interactive menu. The menu returns after each action and loops until the "Exit" option is selected.

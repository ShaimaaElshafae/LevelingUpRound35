# LevelingUpRound35 001

## Select a browser

All TestNG tasks read `TargetBrowser` from `src/test/resources/config.properties`.
Set it to `chrome` or `firefox` to choose the browser on Windows. Selenium Manager
resolves the matching browser driver, so a separate driver path is not required.

Run the suite with Maven:

```powershell
mvn test
```
test workflow is configured to run on GitHub Actions with the `maven-tests.yml` workflow file. The workflow runs on Ubuntu and sets the `CI` environment variable to `true`, which triggers headless mode for Chrome in the tests. testgit
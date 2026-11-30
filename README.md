# LevelingUpRound35 001

## Select a browser

All TestNG tasks read `TargetBrowser` from `src/test/resources/config.properties`.
Set it to `chrome` or `firefox` to choose the browser on Windows. Selenium Manager
resolves the matching browser driver, so a separate driver path is not required.

Run the suite with Maven:

```powershell
mvn test
```

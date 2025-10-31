// File: src/Main.groovy
// DigTube - small interactive utility to generate representative video/file
// keyphrases (e.g. "IMG 0123", "PXL 20230910", "GOPR1234").
// The program presents a menu and will continue to loop until the user
// selects the "Exit" option.

import java.awt.datatransfer.StringSelection
import java.awt.Toolkit
import java.awt.datatransfer.Clipboard
/**
 * Entry point for the DigTube program.
 *
 * Presents a small interactive menu to generate fake video/file keyphrases.
 * The menu runs in a loop and will reappear after each action until the user
 * chooses the "Exit" option (5), which closes the Scanner and returns.
 */
static void main(String[] args) {
    println "//// Welcome to the DigTube Program ////"
    // single Scanner and digTube instance for the session
    Scanner scanner = new Scanner(System.in)
    def dt = new digTube()

    while (true) {
        println "\nWhat do you want to do today?"
        println "1. Get a random video with ~0 views\n" +
                "2. Get a random brand new video with ~0 views\n" +
                "3. Get a random old & forgotten video with ~0 views\n" +
                "4. Get a specific keyphrase\n" +
                "5. Exit the program\n"
        print "Enter choice: "

        int choice = -1
        if (scanner.hasNextInt()) {
            choice = scanner.nextInt()
        } else {
            // consume the invalid token and loop again
            def bad = scanner.next()
            println "Invalid input ('${bad}'). Please enter a number between 1 and 5."
            continue
        }

        String keyphrase = ""
        switch (choice) {
            case 1:
                keyphrase = dt.randomVideo()
                Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(keyphrase), null)
                println keyphrase
                break
            case 2:
                keyphrase = dt.randomNewVideo()
                Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(keyphrase), null)
                println keyphrase
                break
            case 3:
                keyphrase = dt.randomOldVideo()
                Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(keyphrase), null)
                println keyphrase
                break
            case 4:
                // specificKeyphrase() prompts its own input and returns; then we loop back
                keyphrase = dt.specificKeyphrase()
                Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(keyphrase), null)
                break
            case 5:
                println "Exiting the program. Goodbye!"
                scanner.close()
                return
            default:
                println "Invalid choice. Please try again."
        }
    }
}

/**
 * digTube: utility class that generates representative video/file keyphrases.
 *
 * Methods fall into a few categories:
 *  - Random generation helpers (dates, numbers)
 *  - New-video style generators (recent-looking filenames)
 *  - Old/forgotten style generators (legacy device formats)
 *  - A selector method (`specificKeyphrase`) that prompts the user to pick
 *    a specific keyphrase and optional modifier, then prints the result.
 */
class digTube {

    /**
     * Produce a random "new" video keyphrase by picking one of a number of
     * patterns commonly used by modern devices/apps.
     *
     * @return a generated keyphrase string (e.g. "IMG 0123", "PXL 20230910")
     */
    def randomNewVideo() {
        //generate a random number between 1 and 30 (inclusive)
        int randomNum = (int) (Math.random() * 30) + 1
        switch (randomNum) {
            case 1:
                return IMG()
            case 2:
                return MVI()
            case 3:
                return YYYYMMDDGenNew()
            case 4:
                return Capture(0)
            case 5:
                return WIN(0)
            case 6:
                return MyMovie()
            case 7:
                return MyEditedVideo()
            case 8:
                return storageEmulated()
            case 9:
                return PXL()
            case 10:
                return InShot()
            case 11:
                return WhatsappVideo(1)
            case 12:
                return FullSizeRender()
            case 13:
                return RPReplay()
            case 14:
                return VTS(1)
            case 15:
                return DVR()
            case 16:
                return VLCRecord()
            case 17:
                return Robloxapp()
            case 18:
                return videoExtensions()
            case 19:
                return copyMusicExtensions()
            case 20:
                return userCreatedMusicExtensions()
            case 21:
                return Recordinggvo()
            case 22:
                return Lv0()
            case 23:
                return bmdjAAAF()
            case 24:
                return YouCut()
            case 25:
                return Video()
            case 26:
                return CopyOfCopyOf()
            case 27:
                return UntitledVideo()
            case 28:
                return ComOculusVrshell()
            case 29:
                return ComOculusMetacam()
            case 30:
                return Desktop()
        }
    }

    /**
     * Generate a random date string in the form YYYYMMDD between `startYear`
     * and the current year. Useful for recent/new-style filenames.
     *
     * @param startYear lower bound for the generated year (default 2010)
     * @return formatted date string "YYYYMMDD"
     */
    def YYYYMMDDGenNew(int startYear = 2010) {
        def currentYear = Calendar.getInstance().get(Calendar.YEAR)
        if (startYear > currentYear) startYear = currentYear
        def year = (int) (Math.random() * (currentYear - startYear + 1)) + startYear
        def month = (int) (Math.random() * 12) + 1
        def day = (int) (Math.random() * 28) + 1
        def date = String.format("%04d%02d%02d", year, month, day)
        return date
    }

    /**
     * Generate a random year string between `startYear` and the current year.
     *
     * @param startYear lower bound for year (default 2010)
     * @return year as String
     */
    def YearGenNew(int startYear = 2010) {
        def currentYear = Calendar.getInstance().get(Calendar.YEAR)
        if (startYear > currentYear) startYear = currentYear
        def year = (int) (Math.random() * (currentYear - startYear + 1)) + startYear
        return year.toString()
    }

    /**
     * Generate a zero-padded numeric token.
     *
     * @param upperLimit the inclusive upper bound for the generated number
     * @return 4-digit zero-padded string (e.g. "0123")
     */
    def randomXXXX(int upperLimit = 9999) {
        if (upperLimit < 0) upperLimit = 0
        int randomNum = (int) (Math.random() * (upperLimit + 1))
        return String.format("%04d", randomNum)
    }

    /**
     * Generate a date string in the older range (1995-2009) in YYYYMMDD format.
     * Used by old/forgotten filename formats.
     *
     * @return formatted date string "YYYYMMDD"
     */
    def YYYYMMDDGenOld() {
        def startYear = 1995
        def endYear = 2009
        def year = (int) (Math.random() * (endYear - startYear + 1)) + startYear
        def month = (int) (Math.random() * 12) + 1
        def day = (int) (Math.random() * 28) + 1
        def date = String.format("%04d%02d%02d", year, month, day)
        return date
    }

    // --- simple pattern generator methods (kept short / self-explanatory) ---

    // format: "IMG ####" (4 digits)
    def IMG() {
        // format: IMG ####
        return "IMG " + randomXXXX()
    }

    // format: "MVI ####" (4 digits)
    def MVI() {
        return "MVI " + randomXXXX()
    }

    // format: "WIN YYYYMMDD"
    def WIN(int modifier) {
        // format: WIN YYYYMMDD (modifier 1 restricts lower bound to 2014)
        if (modifier == 1) {
            return "WIN " + YYYYMMDDGenNew(2014)
        } else {
            return "WIN " + YYYYMMDDGenNew()
        }
    }

    // format: "Capture YYYYMMDD"
    def Capture(int modifier) {
        // format: Capture YYYYMMDD (modifier 1 restricts lower bound to 2009)
        if (modifier == 1) {
            return "Capture " + YYYYMMDDGenNew(2009)
        } else {
            return "Capture " + YYYYMMDDGenNew()
        }
    }

    // format: "VID YYYYMMDD"
    def VID(int modifier) {
        if (modifier == 1) {
            return "VID " + YYYYMMDDGenNew(2009)
        } else {
            return "VID " + YYYYMMDDGenNew()
        }
    }

    // format: "My Movie X.Y..." (floating suffix)
    def MyMovie() {
        return "My Movie " + (Math.random() + 1)
    }

    // format: "My Edited Video"
    def MyEditedVideo() {
        return "My Edited Video"
    }

    // format: "/Storage/Emulated"
    def storageEmulated() {
        return "/Storage/Emulated"
    }

    // format: "PXL YYYYMMDD"
    def PXL() {
        return "PXL " + YYYYMMDDGenNew(2020)
    }

    // format: "InShot YYYYMMDD"
    def InShot() {
        return "InShot " + YYYYMMDDGenNew(2017)
    }

    // format: "WhatsApp Video YYYY" or "WhatsApp Video YYYY MM DD"
    def WhatsappVideo(int modifier) {
        if (modifier == 1) {
            return "WhatsApp Video " + YearGenNew(2011)
        } else {
            def date = YYYYMMDDGenNew(2016)
            return "WhatsApp Video " + date.substring(0, 4) + " " + date.substring(4, 6) + " " + date.substring(6, 8)
        }
    }

    // format: "FullSizeRender"
    def FullSizeRender() {
        return "FullSizeRender"
    }

    // format: "RPReplay"
    def RPReplay() {
        return "RPReplay"
    }

    // format variations:
    // 1 -> "VTS 01"
    // 2 -> "VTS XX X"
    // 3 -> "VTS XXX 1"
    // 4 -> "VTS 01 XXX"
    def VTS(int modifier) {
        switch (modifier) {
            case 1:
                return "VTS 01"
            case 2:
                return "VTS " + String.format("%02d", (int) (Math.random() * 100)) +
                        " " + String.format("%d", (int) (Math.random() * 10))
            case 3:
                return "VTS " + String.format("%03d", (int) (Math.random() * 1000)) + " 1"
            case 4:
                return "VTS 01 " + String.format("%03d", (int) (Math.random() * 1000))
            default:
                VTS(1)
        }
    }

    // format: "DVR"
    def DVR() {
        return "DVR"
    }

    // format: "VLC Record"
    def VLCRecord() {
        return "VLC Record"
    }

    // format: "Robloxapp"
    def Robloxapp() {
        return "Robloxapp"
    }

    // format: returns one of ".MP4", ".AVI", ".MOV", ".3gp", ".WMV"
    def videoExtensions(int modifier = 0) {
        switch (modifier) {
            case 0:
                int randomNum = (int) (Math.random() * 5) + 1
                return videoExtensions(randomNum)
            case 1:
                return ".MP4"
            case 2:
                return ".AVI"
            case 3:
                return ".MOV"
            case 4:
                return ".3gp"
            case 5:
                return ".WMV"
        }
    }

    // format: ".FLAC"
    def copyMusicExtensions() {
        return ".FLAC"
    }

    // format: ".WAV"
    def userCreatedMusicExtensions() {
        return ".WAV"
    }

    // format: "Recording gvo"
    def Recordinggvo() {
        return "Recording gvo"
    }

    // format: "Lv 0"
    def Lv0() {
        return "Lv 0"
    }

    // format: "bmdjAAAF"
    def bmdjAAAF() {
        return "bmdjAAAF"
    }

    // format: "YouCut YYYYMMDD"
    def YouCut() {
        return "YouCut " + YYYYMMDDGenNew()
    }

    // format: "Video YYYYMMDD" or "VideoXXXX" (modifier 1)
    def Video(int modifier = 0) {
        if (modifier == 0) {
            return "Video " + YYYYMMDDGenNew()
        } else {
            return "Video" + randomXXXX()
        }
    }

    // format: "Copy of Copy of"
    def CopyOfCopyOf() {
        return "Copy of Copy of"
    }

    // format: "Untitled Video"
    def UntitledVideo() {
        return "Untitled Video"
    }

    // format: "Com Oculus Vrshell"
    def ComOculusVrshell() {
        return "Com Oculus Vrshell"
    }

    // format: "Com Oculus Metacam"
    def ComOculusMetacam() {
        return "Com Oculus Metacam"
    }

    // format: "Desktop YYYY MM DD"
    def Desktop() {
        def date = YYYYMMDDGenNew()
        return "Desktop " + date.substring(0, 4) + " " + date.substring(4, 6) + " " + date.substring(6, 8)
    }

    // old forgotten video methods ------------------------------------------------

    /**
     * Produce a random "old/forgotten" video keyphrase by selecting from
     * a larger pool of legacy formats.
     *
     * @return a generated keyphrase string representing an older filename format
     */
    def randomOldVideo() {
        //generate a random number between 1 and 65 (inclusive)
        int randomNum = (int) (Math.random() * 65) + 1
        switch (randomNum) {
            case 1:
                return IMG()
            case 2:
                return MVI()
            case 3:
                return MOV()
            case 4:
                return Hundred()
            case 5:
                return SAM()
            case 6:
                return DSC()
            case 7:
                return SDV()
            case 8:
                return DSCF()
            case 9:
                return DSCN()
            case 10:
                return PICT()
            case 11:
                return MAQ0()
            case 12:
                return FILE()
            case 13:
                return GOPR()
            case 14:
                return GP01()
            case 15:
                return GX01()
            case 16:
                return DJI()
            case 17:
                return HNI()
            case 18:
                return WA0()
            case 19:
                return MOL0()
            case 20:
                return P100()
            case 21:
                return VTS(2)
            case 22:
                return VTS(3)
            case 23:
                return VTS(4)
            case 24:
                return MySlideshowVideo()
            case 25:
                return MySlideshow()
            case 26:
                return MySlideshow(1)
            case 27:
                return MyStupeflixVideo()
            case 28:
                return MyStupeflixVideo(1)
            case 29:
                return YYYYMMDDGenOld()
            case 30:
                return WIN(1)
            case 31:
                return VID(1)
            case 32:
                return Capture(1)
            case 33:
                return InShot()
            case 34:
                return PXL()
            case 35:
                return AUD()
            case 36:
                return P240()
            case 37:
                return P480k200()
            case 38:
                return P480k2000()
            case 39:
                return P720k1500()
            case 40:
                return P720k4000()
            case 41:
                return Clips4Sale()
            case 42:
                return WhatsappVideo(0)
            case 43:
                return Desktop()
            case 44:
                return AxonBodyVideo()
            case 45:
                return WP()
            case 46:
                return Video()
            case 47:
                return KakaoTalkVideo()
            case 48:
                return AVSEQXX()
            case 49:
                return MOVI()
            case 50:
                return GMT()
            case 51:
                return SVM()
            case 52:
                return KVID()
            case 53:
                return MyVideoliciousVideo()
            case 54:
                return M2U0()
            case 55:
                return GH01()
            case 56:
                return phoneDate()
            case 57:
                return MAH0()
            case 58:
                return CIMG()
            case 59:
                return IMGP()
            case 60:
                return Video(1)
            case 61:
                return MOV0()
            case 62:
                return four()
            case 63:
                return Trim4()
            case 64:
                return Copy4()
            case 65:
                return Video4()
        }
    }

    // format: "MOV ####"
    def MOV() {
        return "MOV " + randomXXXX()
    }

    // format: "100 ####"
    def Hundred() {
        return "100 " + randomXXXX()
    }

    // format: "SAM ####"
    def SAM() {
        return "SAM " + randomXXXX()
    }

    // format: "DSC ####"
    def DSC() {
        return "DSC " + randomXXXX()
    }

    // format: "SDV ####"
    def SDV() {
        return "SDV " + randomXXXX()
    }

    // format: "DSCF####"
    def DSCF() {
        return "DSCF" + randomXXXX()
    }

    // format: "DSCN####"
    def DSCN() {
        return "DSCN" + randomXXXX()
    }

    // format: "PICT####"
    def PICT() {
        return "PICT" + randomXXXX()
    }

    // format: "MAQ0####"
    def MAQ0() {
        return "MAQ0" + randomXXXX()
    }

    // format: "FILE####"
    def FILE() {
        return "FILE" + randomXXXX()
    }

    // format: "GOPR####"
    def GOPR() {
        return "GOPR" + randomXXXX()
    }

    // format: "GP01####"
    def GP01() {
        return "GP01" + randomXXXX()
    }

    // format: "GX01####"
    def GX01() {
        return "GX01" + randomXXXX()
    }

    // format: "DJI ####"
    def DJI() {
        return "DJI " + randomXXXX()
    }

    // format: "HNI 0XXX" (three digits)
    def HNI() {
        // format: HNI 0XXX (XXX random 000-999)
        return "HNI 0" + String.format("%03d", (int) (Math.random() * 1000))
    }

    // format: "WA0XXX" (three digits)
    def WA0() {
        // format: WA0XXX (XXX random 000-999)
        return "WA0" + String.format("%03d", (int) (Math.random() * 1000))
    }

    // format variations:
    // 1 -> "MOL0XX"
    // 2 -> "MOL0XX HHMMSS"
    def MOL0(int modifier = 0) {
        switch (modifier) {
            case 0:
                int randomNum = (int) (Math.random() * 2) + 1
                return MOL0(randomNum)
            case 1:
                return "MOL0" + String.format("%02d", (int) (Math.random() * 100))
            case 2:
                def chars = ('A'..'F') + ('0'..'9')
                def randomChars = (1..2).collect { chars[(int) (Math.random() * chars.size())] }.join()
                return "MOL0" + randomChars + " " + String.format("%02d%02d%02d",
                        (int) (Math.random() * 24), (int) (Math.random() * 60), (int) (Math.random() * 60))
        }
    }

    // format: "P100 ####"
    def P100() {
        return "P100 " + randomXXXX()
    }

    // format: "My Slideshow Video"
    def MySlideshowVideo() {
        return "My Slideshow Video"
    }

    // format: "My Slideshow" or "My Slideshow XX"
    def MySlideshow(int modifier = 0) {
        if (modifier == 0) {
            return "My Slideshow"
        } else {
            return "My Slideshow " + String.format("%02d", (int) (Math.random() * 100))
        }
    }

    // format: "My Stupeflix Video" or "My Stupeflix Video XXXX"
    def MyStupeflixVideo(int modifier = 0) {
        if (modifier == 0) {
            return "My Stupeflix Video"
        } else {
            return "My Stupeflix Video " + randomXXXX(1050)
        }
    }

    // format: "AUD-####"
    def AUD() {
        return "AUD-" + randomXXXX()
    }

    // format: "240p 400k"
    def P240() {
        return "240p 400k"
    }

    // format: "480p 600k"
    def P480k200() {
        return "480p 600k"
    }

    // format: "480p 2000k"
    def P480k2000() {
        return "480p 2000k"
    }

    // format: "720p 1500k"
    def P720k1500() {
        return "720p 1500k"
    }

    // format: "720p 4000k"
    def P720k4000() {
        return "720p 4000k"
    }

    // format: "Clips4Sale"
    def Clips4Sale() {
        return "Clips4Sale"
    }

    // format: "Axon Body ^ Video"
    def AxonBodyVideo() {
        return "Axon Body ^ Video"
    }

    // format: "WP YYYYMMDD"
    def WP() {
        return "WP " + YYYYMMDDGenNew(2013)
    }

    // format: "KakaoTalk Video YYYY MM"
    def KakaoTalkVideo() {
        def date = YYYYMMDDGenNew(2013)
        return "KakaoTalk Video " + date.substring(0, 4) + " " + date.substring(4, 6)
    }

    // format variations:
    // 1 -> "AVSEQXX"
    // 2 -> "AVSEQXX.DAT"
    def AVSEQXX(int modifier = 0) {
        switch (modifier) {
            case 0:
                int randomNum = (int) (Math.random() * 2) + 1
                return AVSEQXX(randomNum)
            case 1:
                return "AVSEQ" + String.format("%02d", (int) (Math.random() * 100))
            case 2:
                return "AVSEQ" + String.format("%02d", (int) (Math.random() * 100)) + ".DAT"
        }
    }

    // format: "MOVI####"
    def MOVI() {
        return "MOVI" + randomXXXX(1050)
    }

    // format: "GMTYYYYMMDD"
    def GMT() {
        return "GMT" + YYYYMMDDGenNew()
    }

    // format: "SVM A####"
    def SVM() {
        return "SVM A" + randomXXXX(1000)
    }

    // format: "KVID ####"
    def KVID() {
        return "KVID " + randomXXXX(1000)
    }

    // format: "My Videolicious Video"
    def MyVideoliciousVideo() {
        return "My Videolicious Video"
    }

    // format: "M2U0####"
    def M2U0() {
        return "M2U0" + randomXXXX()
    }

    // format: "GH01####"
    def GH01() {
        return "GH01" + randomXXXX()
    }

    // format: "Month D, YYYY" (e.g. "January 1, 2020")
    def phoneDate() {
        def months = ["January", "February", "March", "April", "May", "June",
                      "July", "August", "September", "October", "November", "December"]
        def month = months[(int) (Math.random() * months.size())]
        def day = (int) (Math.random() * 28) + 1
        def year = (int) (Math.random() * 5) + 2020
        return month + " " + day + ", " + year
    }

    // format: "MAH0####"
    def MAH0() {
        return "MAH0" + randomXXXX()
    }

    // format: "CIMG####"
    def CIMG() {
        return "CIMG" + randomXXXX()
    }

    // format: "IMGP####"
    def IMGP() {
        return "IMGP" + randomXXXX()
    }

    // format: "MOV0####"
    def MOV0() {
        return "MOV0" + randomXXXX()
    }

    // format: "4XXX" where X are hex/digit chars
    def four() {
        def chars = ('A'..'F') + ('0'..'9')
        def randomChars = (1..3).collect { chars[(int) (Math.random() * chars.size())] }.join()
        return "4" + randomChars
    }

    // format: "Trim 4XXX"
    def Trim4() {
        return "Trim " + four()
    }

    // format: "Copy 4XXX"
    def Copy4() {
        return "Copy " + four()
    }

    // format: "Video 4XXX"
    def Video4() {
        return "Video " + four()
    }

    /**
     * Randomly choose between a new-style or old-style keyphrase generator.
     *
     * @return generated keyphrase string
     */
    def randomVideo() {
        int randomNum = (int) (Math.random() * 2) + 1
        if (randomNum == 1) {
            return randomNewVideo()
        } else {
            return randomOldVideo()
        }
    }

    /**
     * Prompt the user with a list of available keyphrases (both new and old).
     * The user can pick a keyphrase and optionally a modifier (if available).
     * The method prints the result and returns it. It handles invalid input
     * by printing a message and returning to the main menu.
     *
     * Behavior/edge cases handled:
     *  - Non-integer input when selecting a keyphrase or modifier: returns early.
     *  - Choosing the Cancel/Back option: returns early without printing.
     *  - If the selected method does not accept a modifier, the code falls back
     *    to calling the method without arguments.
     *
     * @return the generated keyphrase string, or null on cancel/error
     */
    def specificKeyphrase() {
        Scanner scanner = new Scanner(System.in)
        println("Here's the list of available keyphrases (new and old). Pick a number:")

        def keyphrases = [
                [display: 'IMG', method: 'IMG'],
                [display: 'MVI', method: 'MVI'],
                [display: 'WIN', method: 'WIN', modifiers: [[label: 'Default (recent)', value: 0], [label: 'Year > 2013', value: 1]]],
                [display: 'Capture', method: 'Capture', modifiers: [[label: 'Default (recent)', value: 0], [label: 'Year > 2008', value: 1]]],
                [display: 'YYYYMMDD (new)', method: 'YYYYMMDDGenNew'],
                [display: 'VID', method: 'VID', modifiers: [[label: 'Default (recent)', value: 0], [label: 'Year > 2008', value: 1]]],
                [display: 'My Movie', method: 'MyMovie'],
                [display: 'My Edited Video', method: 'MyEditedVideo'],
                [display: '/Storage/Emulated', method: 'storageEmulated'],
                [display: 'PXL', method: 'PXL'],
                [display: 'InShot', method: 'InShot'],
                [display: 'WhatsApp Video', method: 'WhatsappVideo', modifiers: [[label: 'Year-only (modifier 1)', value: 1], [label: 'Full date (modifier 0)', value: 0]]],
                [display: 'FullSizeRender', method: 'FullSizeRender'],
                [display: 'RPReplay', method: 'RPReplay'],
                [display: 'VTS', method: 'VTS', modifiers: [[label: 'VTS 01 (1)', value: 1], [label: 'VTS XX X (2)', value: 2], [label: 'VTS XXX (3)', value: 3], [label: 'VTS 01 XXX (4)', value: 4]]],
                [display: 'DVR', method: 'DVR'],
                [display: 'VLC Record', method: 'VLCRecord'],
                [display: 'Robloxapp', method: 'Robloxapp'],
                [display: 'Video Extensions', method: 'videoExtensions', modifiers: [[label: '.MP4 (1)', value: 1], [label: '.AVI (2)', value: 2], [label: '.MOV (3)', value: 3], [label: '.3gp (4)', value: 4], [label: '.WMV (5)', value: 5]]],
                [display: 'Copy Music Extensions (.FLAC)', method: 'copyMusicExtensions'],
                [display: 'User Created Music Extensions (.WAV)', method: 'userCreatedMusicExtensions'],
                [display: 'Recording gvo', method: 'Recordinggvo'],
                [display: 'Lv 0', method: 'Lv0'],
                [display: 'bmdjAAAF', method: 'bmdjAAAF'],
                [display: 'YouCut', method: 'YouCut'],
                [display: 'Video', method: 'Video', modifiers: [[label: 'Video YYYYMMDD (0)', value: 0], [label: 'VideoXXXX (1)', value: 1]]],
                [display: 'Copy of Copy of', method: 'CopyOfCopyOf'],
                [display: 'Untitled Video', method: 'UntitledVideo'],
                [display: 'Com Oculus Vrshell', method: 'ComOculusVrshell'],
                [display: 'Com Oculus Metacam', method: 'ComOculusMetacam'],
                [display: 'Desktop', method: 'Desktop'],

                // old / forgotten
                [display: 'MOV', method: 'MOV'],
                [display: '100', method: 'Hundred'],
                [display: 'SAM', method: 'SAM'],
                [display: 'DSC', method: 'DSC'],
                [display: 'SDV', method: 'SDV'],
                [display: 'DSCF', method: 'DSCF'],
                [display: 'DSCN', method: 'DSCN'],
                [display: 'PICT', method: 'PICT'],
                [display: 'MAQ0', method: 'MAQ0'],
                [display: 'FILE', method: 'FILE'],
                [display: 'GOPR', method: 'GOPR'],
                [display: 'GP01', method: 'GP01'],
                [display: 'GX01', method: 'GX01'],
                [display: 'DJI', method: 'DJI'],
                [display: 'HNI', method: 'HNI'],
                [display: 'WA0', method: 'WA0'],
                [display: 'MOL0', method: 'MOL0', modifiers: [[label: 'MOL0XX (1)', value: 1], [label: 'MOL0XX HHMMSS (2)', value: 2]]],
                [display: 'P100', method: 'P100'],
                [display: 'My Slideshow Video', method: 'MySlideshowVideo'],
                [display: 'My Slideshow', method: 'MySlideshow', modifiers: [[label: 'Default (no number)', value: 0], [label: 'My Slideshow XX (1)', value: 1]]],
                [display: 'My Stupeflix Video', method: 'MyStupeflixVideo', modifiers: [[label: 'Default', value: 0], [label: 'My Stupeflix Video XXXX (1)', value: 1]]],
                [display: 'YYYYMMDD (old)', method: 'YYYYMMDDGenOld'],
                [display: 'AUD', method: 'AUD'],
                [display: '240p 400k (P240)', method: 'P240'],
                [display: '480p 600k (P480k200)', method: 'P480k200'],
                [display: '480p 2000k (P480k2000)', method: 'P480k2000'],
                [display: '720p 1500k (P720k1500)', method: 'P720k1500'],
                [display: '720p 4000k (P720k4000)', method: 'P720k4000'],
                [display: 'Clips4Sale', method: 'Clips4Sale'],
                [display: 'Axon Body ^ Video', method: 'AxonBodyVideo'],
                [display: 'WP', method: 'WP'],
                [display: 'KakaoTalk Video', method: 'KakaoTalkVideo'],
                [display: 'AVSEQXX', method: 'AVSEQXX', modifiers: [[label: 'AVSEQXX (1)', value: 1], [label: 'AVSEQXX.DAT (2)', value: 2]]],
                [display: 'MOVI', method: 'MOVI'],
                [display: 'GMT', method: 'GMT'],
                [display: 'SVM', method: 'SVM'],
                [display: 'KVID', method: 'KVID'],
                [display: 'My Videolicious Video', method: 'MyVideoliciousVideo'],
                [display: 'M2U0', method: 'M2U0'],
                [display: 'GH01', method: 'GH01'],
                [display: 'phoneDate', method: 'phoneDate'],
                [display: 'MAH0', method: 'MAH0'],
                [display: 'CIMG', method: 'CIMG'],
                [display: 'IMGP', method: 'IMGP'],
                [display: 'MOV0', method: 'MOV0'],
                [display: '4XXX (four)', method: 'four'],
                [display: 'Trim 4', method: 'Trim4'],
                [display: 'Copy 4', method: 'Copy4'],
                [display: 'Video 4', method: 'Video4']
        ]

        keyphrases.eachWithIndex { kp, idx ->
            println((idx + 1) + ". " + kp.display)
        }
        println((keyphrases.size() + 1) + ". Cancel / Back")

        int choice = -1
        try {
            choice = scanner.nextInt()
        } catch (Exception e) {
            println("Invalid input. Returning to main menu.")
            return
        }

        if (choice <= 0 || choice > keyphrases.size()) {
            println("Cancelled or invalid choice. Returning to main menu.")
            return
        }

        def selected = keyphrases[choice - 1]

        if (selected.modifiers) {
            println("Options for ${selected.display}:")
            selected.modifiers.eachWithIndex { m, i ->
                println((i + 1) + ". " + m.label)
            }
            println((selected.modifiers.size() + 1) + ". Cancel / Back")

            int subChoice = -1
            try {
                subChoice = scanner.nextInt()
            } catch (Exception e) {
                println("Invalid input. Returning to main menu.")
                return
            }

            if (subChoice <= 0 || subChoice > selected.modifiers.size()) {
                println("Cancelled or invalid option. Returning to main menu.")
                return
            }

            def modValue = selected.modifiers[subChoice - 1].value
            try {
                def result = this."${selected.method}"(modValue)
                println(result)
                return result
            } catch (MissingMethodException mme) {
                // fallback: try calling without argument
                try {
                    def result = this."${selected.method}"()
                    println(result)
                    return result
                } catch (Exception ex) {
                    println("Failed to call ${selected.method} with modifier: " + ex.getMessage())
                }
            }
        } else {
            try {
                def result = this."${selected.method}"()
                println(result)
                return result
            } catch (MissingMethodException mme) {
                println("Failed to call ${selected.method}: " + mme.getMessage())
            }
        }
    }

}

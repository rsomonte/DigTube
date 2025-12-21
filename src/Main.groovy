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
                "4. Get a random low view video (2006-2008 range)\n" +
                "5. Get a specific keyphrase\n" +
                "6. Exit the program\n"
        print "Enter choice: "

        int choice = -1
        if (scanner.hasNextInt()) {
            choice = scanner.nextInt()
        } else {
            // consume the invalid token and loop again
            def bad = scanner.next()
            println "Invalid input ('${bad}'). Please enter a number between 1 and 6."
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
                keyphrase = dt.lowViewVideo2000()
                Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(keyphrase), null)
                println keyphrase
                break
            case 5:
                // specificKeyphrase() prompts its own input and returns; then we loop back
                keyphrase = dt.specificKeyphrase()
                Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(keyphrase), null)
                break
            case 6:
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
        //generate a random number between 1 and 81 (inclusive)
        int randomNum = (int) (Math.random() * 81) + 1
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
            case 31:
                return Videoplayback()
            case 32:
                return VideoOutput()
            case 33:
                return KM()
            case 34:
                return PortraitVideoNannyCanon()
            case 35:
                return Sequence()
            case 36:
                return VideoAssignment()
            case 37:
                return UntitledVideoMadeClipchamp()
            case 38:
                return Bandicam()
            case 39:
                return UntitledDesign()
            case 40:
                return Javaw()
            case 41:
                return Injected()
            case 42:
                return YouCutYYYYMMDD()
            case 43:
                return KmYYYYMMDD()
            case 44:
                return SimplescreenrecorderYYYYMMDD()
            case 45:
                return _720pYYMMDD()
            case 46:
                return XRecorderYYYYMMDD()
            case 47:
                return XRecorderDDMMYYYY()
            case 48:
                return WAVIDYYYYMMDD()
            case 49:
                return ARDrone20VideoYYYY()
            case 50:
                return SCRYYYYMMDD()
            case 51:
                return FlipagramMonthYYYY()
            case 52:
                return ChromeYYYYMMDD()
            case 53:
                return BandicamYYYYMMDD()
            case 54:
                return ScreenRecordingYYYYMMDD()
            case 55:
                return MicrosoftTeamsVideo()
            case 56:
                return AxonFlexVideo()
            case 57:
                return TestUpload()
            case 58:
                return Moviemakeronlinecom()
            case 59:
                return myvideoconvert2videocom()
            case 60:
                return Myvideoimagetovideocom()
            case 61:
                return YouTubeSlideshowCreator()
            case 62:
                return YouTubeVideoEditor()
            case 63:
                return SentFromMyBlackberrySmartphone()
            case 64:
                return VideoFromTweetcaster()
            case 65:
                return MyEzvidVideo()
            case 66:
                return UploadedFromAndroidPhone()
            case 67:
                return XiaoYingvideo()
            case 68:
                return ProjectOfDDMth2011PDT()
            case 69:
                return WebcamvideofromDate()
            case 70:
                return Iw3mpYYYYMMDD()
            case 71:
                return CODWAWMPYYYYMMDD()
            case 72:
                return Hl2YYYYMMDD()
            case 73:
                return GrandTheftAuto5YYYYMMDD()
            case 74:
                return JavawYYYYMMDD()
            case 75:
                return KazamScreencast000XX()
            case 76:
                return CADDX0000XX()
            case 77:
                return ZOE00XX()
            case 78:
                return Video_ts_vob()
            case 79:
                return VOB()
            case 80:
                return copyVideoCyrillic()
            case 81:
                return copyVideoCyrillicFull()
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

    // new video methods ------------------------------------------------

    // format: "IMG XXXX" (4 digits) TODO: IMG and MVI don't have modifiers for new videos
    def IMG() {
        // format: IMG XXXX
        return "IMG " + randomXXXX()
    }

    // format: "MVI XXXX" (4 digits)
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
        return "\"My Movie " + (Math.random() + 1) + "\""
    }

    // format: "My Edited Video"
    def MyEditedVideo() {
        return "\"My Edited Video\""
    }

    // format: "/Storage/Emulated"
    def storageEmulated() {
        return "/Storage/Emulated"
    }

    // format: "PXL YYYYMMDD" TODO: PXL doesn't have modifiers for new videos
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

    // format: returns one of ".MP4", ".AVI", ".MOV", ".3gp", ".WMV", ".FLAC", ".WAV", ".3g2"
    def videoExtensions(int modifier = 0) {
        switch (modifier) {
            case 0:
                int randomNum = (int) (Math.random() * 8) + 1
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
            case 6:
                return ".FLAC"
            case 7:
                return ".WAV"
            case 8:
                return ".3g2"
        }
    }

    // format: ".FLAC" TODO: remove
    def copyMusicExtensions() {
        return ".FLAC"
    }

    // format: ".WAV" TODO: remove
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

    // format: "Videoplayback"
    def Videoplayback() {
        return "Videoplayback"
    }

    // format: "Video Output"
    def VideoOutput() {
        return "Video Output"
    }

    // format: "KM YYYYMMDD"
    def KM() {
        return "KM " + YYYYMMDDGenNew() // TODO: it should have YYYYMMDD
    }

    // format: "Portrait Video Nanny Canon"
    def PortraitVideoNannyCanon() {
        return "Portrait Video Nanny Canon" //NSFW
    }

    // format: "Sequence 01 1"
    def Sequence() {
        return "Sequence 01 1"
    }

    // format: "Video Assignment"
    def VideoAssignment() {
        return "Video Assignment" // School Projects
    }

    // format: "Untitled Video Made with Clipchamp"
    def UntitledVideoMadeClipchamp() {
        return "Untitled Video Made with Clipchamp"
    }

    // format: "Bandicam"
    def Bandicam() {
        return "Bandicam"
    }

    // format: "Untitled Design"
    def UntitledDesign() {
        return "Untitled Design"
    }

    // format: "Javaw"
    def Javaw() {
        return "Javaw" // Minecraft Videos
    }

    // format: "Injected"
    def Injected() {
        return "Injected" // Filter: 360 Video
    }

    // end of new video methods ------------------------------------------------

    // old forgotten video methods ------------------------------------------------

    /**
     * Produce a random "old/forgotten" video keyphrase by selecting from
     * a larger pool of legacy formats.
     *
     * @return a generated keyphrase string representing an older filename format
     */
    def randomOldVideo() {
        //generate a random number between 1 and 179 (inclusive)
        int randomNum = (int) (Math.random() * 179) + 1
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
            case 66:
                return MUSIC0X()
            case 67:
                return RECXXXX()
            case 68:
                return AVI00XXX()
            case 69:
                return AVI0XXX()
            case 70:
                return M4H0XXXX()
            case 71:
                return M4V0XXXX()
            case 72:
                return SDC1XXXX()
            case 73:
                return SANYXXXX()
            case 74:
                return HPIMXXXX()
            case 75:
                return DEDCXXXX()
            case 76:
                return XXXXmp4()
            case 77:
                return VID0XXXX()
            case 78:
                return DSC0XXXX()
            case 79:
                return CAM0XXXX()
            case 80:
                return AMBAXXXX()
            case 81:
                return HDV0XXXX()
            case 82:
                return DSCIXXXX()
            case 83:
                return SNV3XXXX()
            case 84:
                return MOVXXXXA()
            case 85:
                return Zi6XXXX()
            case 86:
                return ClipXXXX()
            case 87:
                return YDXJXXXX()
            case 88:
                return _0XXXXMTS()
            case 89:
                return SSPXXXX()
            case 90:
                return _00XXXXA()
            case 91:
                return IMAGXXXX()
            case 92:
                return CXXXX()
            case 93:
                return SUNPXXXX()
            case 94:
                return PictureXXX()
            case 95:
                return PC10XXXX()
            case 96:
                return PTDCXXXX()
            case 97:
                return VideoCyrillicXXXX()
            case 98:
                return VCLPXXXX()
            case 99:
                return FHDXXXX()
            case 100:
                return Moto_0XXX()
            case 101:
                return WEB_0XXX()
            case 102:
                return P1XX0XXX()
            case 103:
                return im000XXX()
            case 104:
                return ZOOM0XXX()
            case 105:
                return SVA0XXX()
            case 106:
                return VideoplaybackXXX()
            case 107:
                return GEDV0XXX()
            case 108:
                return _00010XXX()
            case 109:
                return ACTP0XXX()
            case 110:
                return PAXX0XXX()
            case 111:
                return PBXX0XXX()
            case 112:
                return IM000XXX()
            case 113:
                return MAV0XXX()
            case 114:
                return MOVIE0XXX()
            case 115:
                return ANMR0XXX()
            case 116:
                return SnimekXXX()
            case 117:
                return DIGI0XXX()
            case 118:
                return ASF0XXX()
            case 119:
                return VXX0XXX()
            case 120:
                return IONX0XXX()
            case 121:
                return VICO0XXX()
            case 122:
                return ArcSoftVideoXXX()
            case 123:
                return PRMS0XXX()
            case 124:
                return SMOV0XXX()
            case 125:
                return RCA0XXX()
            case 126:
                return MOVA0XXX()
            case 127:
                return SequenceXXX()
            case 128:
                return WideoXXX()
            case 129:
                return MAX0XXX()
            case 130:
                return MDGC0XXX()
            case 131:
                return PCDV0XXX()
            case 132:
                return HD00XXX()
            case 133:
                return Filmato0XXX()
            case 134:
                return IlMioFilmatoX()
            case 135:
                return LOOP0XXX()
            case 136:
                return MAX_0XXX()
            case 137:
                return SMDC0XXX()
            case 138:
                return HUNT0XXX()
            case 139:
                return ACXS0XXX()
            case 140:
                return MVCXXXV()
            case 141:
                return MA000XX()
            case 142:
                return MMF00XX()
            case 143:
                return G01000XX()
            case 144:
                return PCXX00XX()
            case 145:
                return SequenceXX_X()
            case 146:
                return MyProjectX()
            case 147:
                return SprintPictureMail()
            case 148:
                return Tempvideoforshare()
            case 149:
                return MyStopMotionMovie()
            case 150:
                return Dvgrab()
            case 151:
                return pictureMail()
            case 152:
                return media13gp()
            case 153:
                return media13g2()
            case 154:
                return video3g2()
            case 155:
                return newMultimediaMessage()
            case 156:
                return multimediaMessage()
            case 157:
                return videofrommyphone()
            case 158:
                return videouploadedfrommymobilephone()
            case 159:
                return ForMonthDDYYYY()
            case 160:
                return RecordedonDateFlipVideoCamcorder()
            case 161:
                return Video0XX()
            case 162:
                return Vid0XX()
            case 163:
                return MOV000XX()
            case 164:
                return RecordedonDateFlipVideoCamera()
            case 165:
                return CreatedonDateusingFlipShare()
            case 166:
                return VideoVanMijnTelefoon()
            case 167:
                return videogeluploadvanmijnmobiel()
            case 168:
                return VideoDesdemiTelefono()
            case 169:
                return videosubidodesdemitelefonomovil()
            case 170:
                return muuvee00XX()
            case 171:
                return _VIDEO_0XX()
            case 172:
                return Youhavereceivedanewmessage()
            case 173:
                return MyGreatMovie()
            case 174:
                return MyFirstProject()
            case 175:
                return Stopmotionavi()
            case 176:
                return QuickCaptureVideoDate()
            case 177:
                return WebcamYYYYMMDD()
            case 178:
                return WebcamRecordedVideoDate()
            case 179:
                return WebcamvideoDate()
        }
    }

    // format: "MOV XXXX"
    def MOV() {
        return "MOV " + randomXXXX()
    }

    // format: "100 XXXX"
    def Hundred() {
        return "100 " + randomXXXX()
    }

    // format: "SAM XXXX"
    def SAM() {
        return "SAM " + randomXXXX()
    }

    // format: "DSC XXXX"
    def DSC() {
        return "DSC " + randomXXXX()
    }

    // format: "SDV XXXX"
    def SDV() {
        return "SDV " + randomXXXX()
    }

    // format: "DSCFXXXX"
    def DSCF() {
        return "DSCF" + randomXXXX()
    }

    // format: "DSCNXXXX"
    def DSCN() {
        return "DSCN" + randomXXXX()
    }

    // format: "PICTXXXX"
    def PICT() {
        return "PICT" + randomXXXX()
    }

    // format: "MAQ0XXXX"
    def MAQ0() {
        return "MAQ0" + randomXXXX()
    }

    // format: "FILEXXXX"
    def FILE() {
        return "FILE" + randomXXXX()
    }

    // format: "GOPRXXXX"
    def GOPR() {
        return "GOPR" + randomXXXX()
    }

    // format: "GP01XXXX"
    def GP01() {
        return "GP01" + randomXXXX()
    }

    // format: "GX01XXXX"
    def GX01() {
        return "GX01" + randomXXXX()
    }

    // format: "DJI XXXX" TODO: the modifier should be (0000-2000)
    def DJI() {
        return "DJI " + randomXXXX()
    }

    // format: "HNI 0XXX" (XXX random 000-100)
    def HNI() {
        return "HNI 0" + String.format("%03d", (int) (Math.random() * 101))
    }

    // format: "WA0XXX" (XXX random 000-999)
    def WA0() {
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

    // format: "P100 XXXX" TODO: the modifier should be (0000-1999)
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

    // format: "My Stupeflix Video" or "My Stupeflix Video XXXX" TODO: possible modifier to option 1: YYYYMMDD
    def MyStupeflixVideo(int modifier = 0) {
        if (modifier == 0) {
            return "My Stupeflix Video"
        } else {
            return "My Stupeflix Video " + randomXXXX(1050)
        }
    }

    // format: "AUD-XXXX"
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

    // format: "Axon Body ^ Video" TODO: caret now is asterisk?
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

    // format: "MOVIXXXX" (0000-1050)
    def MOVI() {
        return "MOVI" + randomXXXX(1050)
    }

    // format: "GMTYYYYMMDD"
    def GMT() {
        return "GMT" + YYYYMMDDGenNew()
    }

    // format: "SVM AXXXX"
    def SVM() {
        return "SVM A" + randomXXXX(1000)
    }

    // format: "KVID XXXX"
    def KVID() {
        return "KVID " + randomXXXX(1000)
    }

    // format: "My Videolicious Video"
    def MyVideoliciousVideo() {
        return "My Videolicious Video"
    }

    // format: "M2U0XXXX"
    def M2U0() {
        return "M2U0" + randomXXXX()
    }

    // format: "GH01XXXX" TODO: possible date modifier: Month DD, YYYY
    def GH01() {
        return "GH01" + randomXXXX()
    }

    // format: "Month D, YYYY" (e.g. "January 1, 2020") TODO: this was a misunderstanding,
    // it should be DD and it should be part of the above GH01 method
    def phoneDate() {
        def months = ["January", "February", "March", "April", "May", "June",
                      "July", "August", "September", "October", "November", "December"]
        def month = months[(int) (Math.random() * months.size())]
        def day = (int) (Math.random() * 28) + 1
        def year = (int) (Math.random() * 5) + 2020
        return month + " " + day + ", " + year
    }

    // format: "MAH0XXXX"
    def MAH0() {
        return "MAH0" + randomXXXX()
    }

    // format: "CIMGXXXX"
    def CIMG() {
        return "CIMG" + randomXXXX()
    }

    // format: "IMGPXXXX"
    def IMGP() {
        return "IMGP" + randomXXXX()
    }

    // format: "MOV0XXXX"
    def MOV0() {
        return "MOV0" + randomXXXX()
    }

    // format: "MUSIC0X.DAT" where X is an integer (0-9)
    def MUSIC0X(){
        return "MUSIC0" + (int)(Math.random()*10) + ".DAT"
    }

    // format: REC XXXX
    def RECXXXX(){
        return "REC " + randomXXXX()
    }

    // format: AVI00XXX (000-100)
    def AVI00XXX(){
        return "AVI00" + String.format("%03d", (int)(Math.random()*101))
    }

    // format: AVI 0XXX (001-150)
    def AVI0XXX(){
        return "AVI 0" + String.format("%03d", (int)(Math.random()*150 + 1))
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

    // format: M4H0XXXX
    def M4H0XXXX() {
        return "M4H0" + randomXXXX()
    }

    // format: M4V0XXXX
    def M4V0XXXX() {
        return "M4V0" + randomXXXX()
    }

    // format: SDC1XXXX
    def SDC1XXXX() {
        return "SDC1" + randomXXXX()
    }

    // format: SANYXXXX
    def SANYXXXX() {
        return "SANY" + randomXXXX()
    }

    // format: HPIMXXXX
    def HPIMXXXX() {
        return "HPIM" + randomXXXX()
    }

    // format: DEDCXXXX
    def DEDCXXXX() {
        return "DEDC" + randomXXXX()
    }

    // format: XXXX.mp4
    def XXXXmp4() {
        return randomXXXX() + ".mp4"
    }

    // format: VID0XXXX (0000-5000)
    def VID0XXXX() {
        return "VID0" + randomXXXX(5000)
    }

    // format: DSC 0XXXX (0000-5000)
    def DSC0XXXX() {
        return "DSC 0" + randomXXXX(5000)
    }

    // format: CAM0XXXX (0000-5000)
    def CAM0XXXX() {
        return "CAM0" + randomXXXX(5000)
    }

    // format: AMBAXXXX (0001-5000)
    def AMBAXXXX() {
        return "AMBA" + randomXXXX(5000)
    }

    // format: HDV 0XXXX (0001-5000)
    def HDV0XXXX() {
        return "HDV 0" + randomXXXX(5000)
    }

    // format: DSCIXXXX (0001-4000)
    def DSCIXXXX() {
        return "DSCI" + randomXXXX(4000)
    }

    // format: SNV3XXXX (0001-3000)
    def SNV3XXXX() {
        return "SNV3" + randomXXXX(3000)
    }

    // format: MOVXXXXA (0001-3000)
    def MOVXXXXA() {
        return "MOV" + randomXXXX(3000) + "A"
    }

    // format: Zi6 XXXX (0001-2000)
    def Zi6XXXX() {
        return "Zi6 " + randomXXXX(2000)
    }

    // format: ClipXXXX (0000-2000)
    def ClipXXXX() {
        return "Clip" + randomXXXX(1999)
    }

    // format: YDXJXXXX (0001-2000)
    def YDXJXXXX() {
        return "YDXJ" + randomXXXX(2000)
    }

    // format: 0XXXX.MTS (0000-2000)
    def _0XXXXMTS() {
        return randomXXXX(1999) + ".MTS"
    }

    // format: SSPX(XXXX) (0001-2000)
    def SSPXXXX() {
        return "SSPX(" + randomXXXX(2000) + ")"
    }

    // format: 00XXXXA (0001-2000)
    def _00XXXXA() {
        return "00" + randomXXXX(2000) + "A"
    }

    // format: IMAGXXXX (0000-2000)
    def IMAGXXXX() {
        return "IMAG" + randomXXXX(1999)
    }

    // format: CXXXX (0000-2000)
    def CXXXX() {
        return "C" + randomXXXX(1999)
    }

    // format: SUNPXXXX (0000-1500)
    def SUNPXXXX() {
        return "SUNP" + randomXXXX(1499)
    }

    // format: Picture XXX (001-1220)
    def PictureXXX() {
        return "Picture " + String.format("%03d", (int)(Math.random()*1220 + 1))
    }

    // format: PC10XXXX (0001-1050)
    def PC10XXXX() {
        return "PC10" + randomXXXX(1050)
    }

    // format: PTDCXXXX (0000-1000)
    def PTDCXXXX() {
        return "PTDC" + randomXXXX(999)
    }

    // format:  ВидеоXXXX (0000-1000)
    def VideoCyrillicXXXX() {
        return "Видео" + randomXXXX(999)
    }

    // format: VCLPXXXX (0001-1000)
    def VCLPXXXX() {
        return "VCLP" + randomXXXX(1000)
    }

    // format: FHDXXXX (0001-1000)
    def FHDXXXX() {
        return "FHD" + randomXXXX(1000)
    }

    // format: Moto_0XXX (000-999)
    def Moto_0XXX() {
        return "Moto_0" + String.format("%03d", (int)(Math.random()*1000))
    }

    // format: WEB_0XXX (000-999)
    def WEB_0XXX() {
        return "WEB_0" + String.format("%03d", (int)(Math.random()*1000))
    }

    // format: P1XX0XXX (01-35) (001-999)
    def P1XX0XXX() {
        return "P" + String.format("%02d", (int)(Math.random()*35 + 1)) + "X0" + String.format("%03d", (int)(Math.random()*999 + 1))
    }

    // format: im000XXX (001-899)
    def im000XXX() {
        return "im000" + String.format("%03d", (int)(Math.random()*899 + 1))
    }

    // format: ZOOM0XXX (001-800)
    def ZOOM0XXX() {
        return "ZOOM0" + String.format("%03d", (int)(Math.random()*800 + 1))
    }

    // format: SV A0XXX (001-600)
    def SVA0XXX() {
        return "SV A0" + String.format("%03d", (int)(Math.random()*600 + 1))
    }

    // format: Videoplayback XXX (1-500)
    def VideoplaybackXXX() {
        return "Videoplayback " + String.format("%03d", (int)(Math.random()*500 + 1))
    }

    // format: GEDV0XXX (001-500)
    def GEDV0XXX() {
        return "GEDV0" + String.format("%03d", (int)(Math.random()*500 + 1))
    }

    // format: “0001 0XXX” (019-500)
    def _00010XXX() {
        return "\0001 0" + String.format("%03d", (int)(Math.random()*482 + 19))
    }

    // format: ACTP0XXX (001-400)
    def ACTP0XXX() {
        return "ACTP0" + String.format("%03d", (int)(Math.random()*400 + 1))
    }

    // format: PAXX0XXX (00-30) (001-499)
    def PAXX0XXX() {
        return "PA" + String.format("%02d", (int)(Math.random()*31)) + "0" + String.format("%03d", (int)(Math.random()*499 + 1))
    }

    // format: PBXX0XXX (00-30) (001-499)
    def PBXX0XXX() {
        return "PB" + String.format("%02d", (int)(Math.random()*31)) + "0" + String.format("%03d", (int)(Math.random()*499 + 1))
    }

    // format: IM000XXX (000-400)
    def IM000XXX() {
        return "IM000" + String.format("%03d", (int)(Math.random()*401))
    }

    // format: MAV 0XXX (000-399)
    def MAV0XXX() {
        return "MAV 0" + String.format("%03d", (int)(Math.random()*400))
    }

    // format: MOVIE 0XXX (000-300)
    def MOVIE0XXX() {
        return "MOVIE 0" + String.format("%03d", (int)(Math.random()*300))
    }

    // format: ANMR0XXX (000-300)
    def ANMR0XXX() {
        return "ANMR0" + String.format("%03d", (int)(Math.random()*300))
    }

    // format: Snímek XXX (001-300)
    def SnimekXXX() {
        return "Snímek " + String.format("%03d", (int)(Math.random()*300 + 1))
    }

    // format: DIGI0XXX (001-300)
    def DIGI0XXX() {
        return "DIGI0" + String.format("%03d", (int)(Math.random()*300 + 1))
    }

    // format: ASF 0XXX (001-300)
    def ASF0XXX() {
        return "ASF 0" + String.format("%03d", (int)(Math.random()*300 + 1))
    }

    // format: VXX0XXX (00-50) (101-300)
    def VXX0XXX() {
        return "V" + String.format("%02d", (int)(Math.random()*51)) + "0" + String.format("%03d", (int)(Math.random()*200 + 101))
    }

    // format: IONX0XXX (001-250)
    def IONX0XXX() {
        return "IONX0" + String.format("%03d", (int)(Math.random()*250 + 1))
    }

    // format: VICO0XXX (001-250)
    def VICO0XXX() {
        return "VICO0" + String.format("%03d", (int)(Math.random()*250 + 1))
    }

    // format: ArcSoft VideoXXX (1-249)
    def ArcSoftVideoXXX() {
        return "ArcSoft Video" + String.format("%03d", (int)(Math.random()*249 + 1))
    }

    // format: PRMS0XXX (001-200)
    def PRMS0XXX() {
        return "PRMS0" + String.format("%03d", (int)(Math.random()*200 + 1))
    }

    // format: SMOV0XXX (001-200)
    def SMOV0XXX() {
        return "SMOV0" + String.format("%03d", (int)(Math.random()*200 + 1))
    }

    // format: RCA 0XXX (001-200)
    def RCA0XXX() {
        return "RCA 0" + String.format("%03d", (int)(Math.random()*200 + 1))
    }

    // format: MOVA0XXX (001-200)
    def MOVA0XXX() {
        return "MOVA0" + String.format("%03d", (int)(Math.random()*200 + 1))
    }

    // format: “Sequence XXX” (001-200)
    def SequenceXXX() {
        return "Sequence " + String.format("%03d", (int)(Math.random()*200 + 1))
    }

    // format: WideoXXX (000-199)
    def WideoXXX() {
        return "Wideo" + String.format("%03d", (int)(Math.random()*200))
    }

    // format: MAX 0XXX (001-150)
    def MAX0XXX() {
        return "MAX 0" + String.format("%03d", (int)(Math.random()*150 + 1))
    }

    // format: MDGC0XXX (001-150)
    def MDGC0XXX() {
        return "MDGC0" + String.format("%03d", (int)(Math.random()*150 + 1))
    }

    // format: PCDV0XXX (001-150)
    def PCDV0XXX() {
        return "PCDV0" + String.format("%03d", (int)(Math.random()*150 + 1))
    }

    // format: HD0 0XXX (000-120)
    def HD00XXX() {
        return "HD0 0" + String.format("%03d", (int)(Math.random()*121))
    }

    // format: “Filmato 0XXX” (001-120)
    def Filmato0XXX() {
        return "Filmato 0" + String.format("%03d", (int)(Math.random()*120 + 1))
    }

    // format: “Il mio filmato X” (1-100)
    def IlMioFilmatoX() {
        return "Il mio filmato " + (int)(Math.random()*100 + 1)
    }

    // format: LOOP0XXX (001-100)
    def LOOP0XXX() {
        return "LOOP0" + String.format("%03d", (int)(Math.random()*100 + 1))
    }

    // format: MAX 0XXX (001-100)
    def MAX_0XXX() {
        return "MAX 0" + String.format("%03d", (int)(Math.random()*100 + 1))
    }

    // format: SMDC0XXX (001-100)
    def SMDC0XXX() {
        return "SMDC0" + String.format("%03d", (int)(Math.random()*100 + 1))
    }

    // format: HUNT0XXX (001-100)
    def HUNT0XXX() {
        return "HUNT0" + String.format("%03d", (int)(Math.random()*100 + 1))
    }

    // format: ACXS0XXX (001-100)
    def ACXS0XXX() {
        return "ACXS0" + String.format("%03d", (int)(Math.random()*100 + 1))
    }

    // format: MVC XXXV (001-100)
    def MVCXXXV() {
        return "MVC " + String.format("%03d", (int)(Math.random()*100 + 1)) + "V"
    }

    // format: MA0 00XX (00-99)
    def MA000XX() {
        return "MA0 00" + String.format("%02d", (int)(Math.random()*100))
    }

    // format: MMF00XX (00-99)
    def MMF00XX() {
        return "MMF00" + String.format("%02d", (int)(Math.random()*100))
    }

    // format: G01000XX (10-99)
    def G01000XX() {
        return "G01000" + String.format("%02d", (int)(Math.random()*90 + 10))
    }

    // format: PCXX00XX (00-30) (01-99)
    def PCXX00XX() {
        return "PC" + String.format("%02d", (int)(Math.random()*31)) + "00" + String.format("%02d", (int)(Math.random()*99 + 1))
    }

    // format: “Sequence XX X” (01-99) (1-3)
    def SequenceXX_X() {
        return "\"Sequence " + String.format("%02d", (int)(Math.random()*99 + 1)) + " " + ((int)(Math.random()*3 + 1)) + "\""
    }

    // format: “My Project X” (0-50)
    def MyProjectX() {
        return "\"My Project " + (int)(Math.random()*51) + "\""
    }

    // format: "Kazam Screencast 000XX" (01-50)
    def KazamScreencast000XX() {
        return "\"Kazam Screencast 000" + String.format("%02d", (int)(Math.random()*50 + 1)) + "\""
    }

    // format: CADDX0000XX (01-50)
    def CADDX0000XX() {
        return "CADDX0000" + String.format("%02d", (int)(Math.random()*50 + 1))
    }

    // format: ZOE 00XX (01-50)
    def ZOE00XX() {
        return "ZOE 00" + String.format("%02d", (int)(Math.random()*50 + 1))
    }

    // format: “Video_ts.vob”
    def Video_ts_vob() {
        return "\"Video_ts.vob\""
    }

    // format: “MicrosoftTeams Video”
    def MicrosoftTeamsVideo() {
        return "\"MicrosoftTeams Video\""
    }

    // format: “Axon Flex Video”
    def AxonFlexVideo() {
        return "\"Axon Flex Video\""
    }

    // format: “Test upload”
    def TestUpload() {
        return "\"Test upload\""
    }

    // format: “Moviemakeronline com”
    def Moviemakeronlinecom() {
        return "\"Moviemakeronline com\""
    }

    // format: “myvideo convert2video com”
    def myvideoconvert2videocom() {
        return "\"myvideo convert2video com\""
    }

    // format: "Myvideo imagetovideo com"
    def Myvideoimagetovideocom() {
        return "\"Myvideo imagetovideo com\""
    }

    // format: "I created this video with the YouTube Slideshow Creator"
    def YouTubeSlideshowCreator() {
        return "\"I created this video with the YouTube Slideshow Creator\""
    }

    // format: "I created this video with the YouTube Video Editor"
    def YouTubeVideoEditor() {
        return "\"I created this video with the YouTube Video Editor\""
    }

    // format: “Sent from my blackberry smartphone"
    def SentFromMyBlackberrySmartphone() {
        return "\"Sent from my blackberry smartphone\""
    }

    // format: “Video from Tweetcaster”
    def VideoFromTweetcaster() {
        return "\"Video from Tweetcaster\""
    }

    // format: “My Ezvid Video”
    def MyEzvidVideo() {
        return "\"My Ezvid Video\""
    }

    // format: "This video was uploaded from an Android phone"
    def UploadedFromAndroidPhone() {
        return "\"This video was uploaded from an Android phone\""
    }

    // format: “.VOB”
    def VOB() {
        return "\".VOB\""
    }

    // format: "копия видео"
    def copyVideoCyrillic() {
        return "\"копия видео\""
    }

    // format: "копия видео Копия видео"
    def copyVideoCyrillicFull() {
        return "\"копия видео Копия видео\""
    }

    // format: “Sprint PictureMail”
    def SprintPictureMail() {
        return "\"Sprint PictureMail\""
    }

    // format: “Temp video for share”
    def Tempvideoforshare() {
        return "\"Temp video for share\""
    }

    // format: “My stop motion movie”
    def MyStopMotionMovie() {
        return "\"My stop motion movie\""
    }

    // format: “XiaoYing video”
    def XiaoYingvideo() {
        return "\"XiaoYing video\""
    }

    // format: “Dvgrab”
    def Dvgrab() {
        return "\"Dvgrab\""
    }

    // format: “Stop motion.avi”
    def Stopmotionavi() {
        return "\"Stop motion.avi\""
    }

    // format: “QuickCapture Video - Month D, YYYY” (>2007, <2013) TODO: use phone date gen
    def QuickCaptureVideoDate() {
        def months = ["January", "February", "March", "April", "May", "June",
                      "July", "August", "September", "October", "November", "December"]
        def month = months[(int) (Math.random() * months.size())]
        def day = (int) (Math.random() * 28) + 1
        def year = (int) (Math.random() * 5) + 2020
        return "\"QuickCapture Video - " + month + " " + day + ", " + year + "\""
    }

    // format: Webcam YYYYMMDD (>2007, <2010)
    def WebcamYYYYMMDD() {
        int year = (int) (Math.random() * 3) + 2007
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "Webcam " + String.format("%04d%02d%02d", year, month, day)
    }

    // format: Webcam Recorded Video - Month D, YYYY (>2008, <2010)
    def WebcamRecordedVideoDate() {
        def months = ["January", "February", "March", "April", "May", "June",
                      "July", "August", "September", "October", "November", "December"]
        def month = months[(int) (Math.random() * months.size())]
        def day = (int) (Math.random() * 28) + 1
        def year = (int) (Math.random() * 2) + 2008
        return "Webcam Recorded Video - " + month + " " + day + ", " + year
    }

    // format: Webcam video Month D, YYYY (>2010, <2012)
    def WebcamvideoDate() {
        def months = ["January", "February", "March", "April", "May", "June",
                      "July", "August", "September", "October", "November", "December"]
        def month = months[(int) (Math.random() * months.size())]
        def day = (int) (Math.random() * 28) + 1
        def year = (int) (Math.random() * 2) + 2010
        return "Webcam video " + month + " " + day + ", " + year
    }

    // format: “Project of DD Mth 2011 PDT”
    def ProjectOfDDMth2011PDT() {
        def months = ["Jan", "Feb", "Mar", "Apr", "May", "Jun",
                      "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"]
        def month = months[(int) (Math.random() * months.size())]
        def day = (int) (Math.random() * 28) + 1
        return "Project of " + String.format("%02d", day) + " " + month + " 2011 PDT"
    }

    // format: Webcam video from Month D, YYYY (>2011, <2016)
    def WebcamvideofromDate() {
        def months = ["January", "February", "March", "April", "May", "June",
                      "July", "August", "September", "October", "November", "December"]
        def month = months[(int) (Math.random() * months.size())]
        def day = (int) (Math.random() * 28) + 1
        def year = (int) (Math.random() * 5) + 2011
        return "Webcam video from " + month + " " + day + ", " + year
    }

    // format: SCR YYYYMMDD (>2014, <2018)
    def SCRYYYYMMDD() {
        int year = (int) (Math.random() * 4) + 2014
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "SCR " + String.format("%04d%02d%02d", year, month, day)
    }

    // format: Flipagram Month YYYY (>2013, <2019)
    def FlipagramMonthYYYY() {
        def months = ["January", "February", "March", "April", "May", "June",
                      "July", "August", "September", "October", "November", "December"]
        def month = months[(int) (Math.random() * months.size())]
        def year = (int) (Math.random() * 6) + 2013
        return "Flipagram " + month + " " + year
    }

    // format: Iw3mp YYYYMMDD (>2008, <2020)
    def Iw3mpYYYYMMDD() {
        int year = (int) (Math.random() * 12) + 2008
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "Iw3mp " + String.format("%04d%02d%02d", year, month, day)
    }

    // format: AR.Drone 2.0 Video: YYYY” (>2015, <2021)
    def ARDrone20VideoYYYY() {
        int year = (int) (Math.random() * 6) + 2015
        return "AR.Drone 2.0 Video: " + year
    }

    // format: WA VID YYYYMMDD (>2018, <2023)
    def WAVIDYYYYMMDD() {
        int year = (int) (Math.random() * 5) + 2018
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "WA VID " + String.format("%04d%02d%02d", year, month, day)
    }

    // format: XRecorder DDMMYYYY (>2021, <2024)
    def XRecorderDDMMYYYY() {
        int year = (int) (Math.random() * 3) + 2021
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "XRecorder " + String.format("%02d%02d%04d", day, month, year)
    }

    // format: CODWAWMP YYYY MM DD (>2008, <2023)
    def CODWAWMPYYYYMMDD() {
        int year = (int) (Math.random() * 15) + 2008
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "CODWAWMP " + String.format("%04d %02d %02d", year, month, day)
    }

    // format: Hl2 YYYY MM DD (>2008, <2023)
    def Hl2YYYYMMDD() {
        int year = (int) (Math.random() * 15) + 2008
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "Hl2 " + String.format("%04d %02d %02d", year, month, day)
    }

    // format: Grand Theft Auto 5 YYYY MM DD (>2008)
    def GrandTheftAuto5YYYYMMDD() {
        int year = (int) (Math.random() * 15) + 2008
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "Grand Theft Auto 5 " + String.format("%04d %02d %02d", year, month, day)
    }

    // format: Javaw YYYY MM DD (Game Capture) (>2009)
    def JavawYYYYMMDD() {
        int year = (int) (Math.random() * 14) + 2009
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "Javaw " + String.format("%04d %02d %02d", year, month, day)
    }

    // format: Chrome YYYY MM DD (>2010)
    def ChromeYYYYMMDD() {
        int year = (int) (Math.random() * 13) + 2010
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "Chrome " + String.format("%04d %02d %02d", year, month, day)
    }

    // format: Bandicam YYYY MM DD (>2010)
    def BandicamYYYYMMDD() {
        int year = (int) (Math.random() * 13) + 2010
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "Bandicam " + String.format("%04d %02d %02d", year, month, day)
    }

    // format: Screen Recording YYYY MM DD (>2012)
    def ScreenRecordingYYYYMMDD() {
        int year = (int) (Math.random() * 12) + 2012
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "Screen Recording " + String.format("%04d %02d %02d", year, month, day)
    }

    // format: YouCut YYYYMMDD (>May 2018)
    def YouCutYYYYMMDD() {
        return "YouCut " + YYYYMMDDGenNew(2018)
    }

    // format: Km YYYYMMDD (>2021)
    def KmYYYYMMDD() {
        return "Km " + YYYYMMDDGenNew(2021)
    }

    // format: Simplescreenrecorder YYYY MM DD (>2023)
    def SimplescreenrecorderYYYYMMDD() {
        int year = (int) (Math.random() * 2) + 2023
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "Simplescreenrecorder " + String.format("%04d %02d %02d", year, month, day)
    }

    // format: 720p YYMMDD (>2023)
    def _720pYYMMDD() {
        int year = (int) (Math.random() * 2) + 23
        int month = (int) (Math.random() * 12) + 1
        int day = (int) (Math.random() * 28) + 1
        return "720p " + String.format("%02d%02d%02d", year, month, day)
    }

    // format: XRecorder YYYYMMDD (>2024)
    def XRecorderYYYYMMDD() {
        return "XRecorder " + YYYYMMDDGenNew(2024)
    }

    // end of old forgotten video methods ------------------------------------------------


    // random low-view video methods ------------------------------------------------

    /*
     * Produce a random low-view video keyphrase between 2006 and 2008.
     *
     * @return generated keyphrase string
     */
    def lowViewVideo2000(){
        int randomNum = (int) (Math.random() * 8) + 1
        switch (randomNum) {
            case 1:
                return Zi6XXXX()
            case 2:
                return ClipXXXX()
            case 3:
                return YDXJXXXX()
            case 4:
                return _0XXXXMTS()
            case 5:
                return SSPXXXX()
            case 6:
                return _00XXXXA()
            case 7:
                return IMAGXXXX()
            case 8:
                return CXXXX()
        }
    }

    // format: “You have new picture mail! (video)”
    def pictureMail() {
        return "\"You have new picture mail! (video)\""
    }

    // format: “Media1.3gp”
    def media13gp() {
        return "\"Media1.3gp\""
    }

    // format: “Media1.3g2”
    def media13g2() {
        return "\"Media1.3g2\""
    }

    // format: “Video.3g2”
    def video3g2() {
        return "\"Video.3g2\""
    }

    // format: “New Multimedia Message”
    def newMultimediaMessage() {
        return "\"New Multimedia Message\""
    }

    // format: “Multimedia Message”
    def multimediaMessage() {
        return "\"Multimedia Message\""
    }

    // format: “Video from my phone”
    def videofrommyphone() {
        return "\"Video from my phone\""
    }

    // format: “Video uploaded from my mobile phone”
    def videouploadedfrommymobilephone() {
        return "\"Video uploaded from my mobile phone\""
    }

    // format: “For Month DD, YYYY”
    def ForMonthDDYYYY() {
        def months = ["January", "February", "March", "April", "May", "June",
                      "July", "August", "September", "October", "November", "December"]
        def month = months[(int) (Math.random() * months.size())]
        def day = (int) (Math.random() * 28) + 1
        def year = (int) (Math.random() * 3) + 2006
        return "\"For " + month + " " + day + ", " + year + "\""
    }

    // format: “Recorded on Month DD, YYYY using a Flip Video Camcorder”
    def RecordedonDateFlipVideoCamcorder() {
        def months = ["January", "February", "March", "April", "May", "June",
                      "July", "August", "September", "October", "November", "December"]
        def month = months[(int) (Math.random() * months.size())]
        def day = (int) (Math.random() * 28) + 1
        def year = (int) (Math.random() * 3) + 2006
        return "\"Recorded on " + month + " " + day + ", " + year + " using a Flip Video Camcorder\""
    }

    // format: Video0XX
    def Video0XX() {
        return "Video0" + String.format("%02d", (int)(Math.random()*100))
    }

    // format: Vid0XX
    def Vid0XX() {
        return "Vid0" + String.format("%02d", (int)(Math.random()*100))
    }

    // format: MOV000XX
    def MOV000XX() {
        return "MOV000" + String.format("%02d", (int)(Math.random()*100))
    }

    // format: “Recorded on Month DD, YYYY using a Flip Video Camera”
    def RecordedonDateFlipVideoCamera() {
        def months = ["January", "February", "March", "April", "May", "June",
                      "July", "August", "September", "October", "November", "December"]
        def month = months[(int) (Math.random() * months.size())]
        def day = (int) (Math.random() * 28) + 1
        def year = (int) (Math.random() * 3) + 2006
        return "\"Recorded on " + month + " " + day + ", " + year + " using a Flip Video Camera\""
    }

    // format: “Created on Month DD, YYYY using FlipShare”
    def CreatedonDateusingFlipShare() {
        def months = ["January", "February", "March", "April", "May", "June",
                      "July", "August", "September", "October", "November", "December"]
        def month = months[(int) (Math.random() * months.size())]
        def day = (int) (Math.random() * 28) + 1
        def year = (int) (Math.random() * 3) + 2006
        return "\"Created on " + month + " " + day + ", " + year + " using FlipShare\""
    }

    // format: “Video van Mijn telefoon”
    def VideoVanMijnTelefoon() {
        return "\"Video van Mijn telefoon\""
    }

    // format: "video geüpload van mijn mobiel"
    def videogeluploadvanmijnmobiel() {
        return "\"video geüpload van mijn mobiel\""
    }

    // format: “Vídeo desde mi teléfono”
    def VideoDesdemiTelefono() {
        return "\"Vídeo desde mi teléfono\""
    }

    // format: "vídeo subido desde mi teléfono móvil"
    def videosubidodesdemitelefonomovil() {
        return "\"vídeo subido desde mi teléfono móvil\""
    }

    // format: muuvee00XX
    def muuvee00XX() {
        return "muuvee00" + String.format("%02d", (int)(Math.random()*100))
    }

    // format: 0_VIDEO_0XX
    def _VIDEO_0XX() {
        return "0_VIDEO_0" + String.format("%02d", (int)(Math.random()*100))
    }

    // format: "You have received a new message"
    def Youhavereceivedanewmessage() {
        return "\"You have received a new message\""
    }

    // format: “My Great Movie”
    def MyGreatMovie() {
        return "\"My Great Movie\""
    }

    // format: “My First Project”
    def MyFirstProject() {
        return "\"My First Project\""
    }

    // end of random low-view video methods ------------------------------------------------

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
                [display: 'Videoplayback', method: 'Videoplayback'],
                [display: 'Video Output', method: 'VideoOutput'],
                [display: 'KM', method: 'KM'],
                [display: 'Portrait Video Nanny Canon', method: 'PortraitVideoNannyCanon'],
                [display: 'Sequence', method: 'Sequence'],
                [display: 'Video Assignment', method: 'VideoAssignment'],
                [display: 'Untitled Video Made with Clipchamp', method: 'UntitledVideoMadeClipchamp'],
                [display: 'Bandicam', method: 'Bandicam'],
                [display: 'Untitled Design', method: 'UntitledDesign'],
                [display: 'Javaw', method: 'Javaw'],
                [display: 'Injected', method: 'Injected'],
                [display: 'YouCut YYYYMMDD', method: 'YouCutYYYYMMDD'],
                [display: 'Km YYYYMMDD', method: 'KmYYYYMMDD'],
                [display: 'Simplescreenrecorder YYYY MM DD', method: 'SimplescreenrecorderYYYYMMDD'],
                [display: '720p YYMMDD', method: '_720pYYMMDD'],
                [display: 'XRecorder YYYYMMDD', method: 'XRecorderYYYYMMDD'],
                [display: 'XRecorder DDMMYYYY', method: 'XRecorderDDMMYYYY'],
                [display: 'WA VID YYYYMMDD', method: 'WAVIDYYYYMMDD'],
                [display: 'AR.Drone 2.0 Video: YYYY', method: 'ARDrone20VideoYYYY'],
                [display: 'SCR YYYYMMDD', method: 'SCRYYYYMMDD'],
                [display: 'Flipagram Month YYYY', method: 'FlipagramMonthYYYY'],
                [display: 'Chrome YYYY MM DD', method: 'ChromeYYYYMMDD'],
                [display: 'Bandicam YYYY MM DD', method: 'BandicamYYYYMMDD'],
                [display: 'Screen Recording YYYY MM DD', method: 'ScreenRecordingYYYYMMDD'],
                [display: 'MicrosoftTeams Video', method: 'MicrosoftTeamsVideo'],
                [display: 'Axon Flex Video', method: 'AxonFlexVideo'],
                [display: 'Test upload', method: 'TestUpload'],
                [display: 'Moviemakeronline com', method: 'Moviemakeronlinecom'],
                [display: 'myvideo convert2video com', method: 'myvideoconvert2videocom'],
                [display: 'Myvideo imagetovideo com', method: 'Myvideoimagetovideocom'],
                [display: 'YouTube Slideshow Creator', method: 'YouTubeSlideshowCreator'],
                [display: 'YouTube Video Editor', method: 'YouTubeVideoEditor'],
                [display: 'Sent from my blackberry smartphone', method: 'SentFromMyBlackberrySmartphone'],
                [display: 'Video from Tweetcaster', method: 'VideoFromTweetcaster'],
                [display: 'My Ezvid Video', method: 'MyEzvidVideo'],
                [display: 'Uploaded from Android phone', method: 'UploadedFromAndroidPhone'],
                [display: 'XiaoYing video', method: 'XiaoYingvideo'],
                [display: 'Project of DD Mth 2011 PDT', method: 'ProjectOfDDMth2011PDT'],
                [display: 'Webcam video from Month D, YYYY', method: 'WebcamvideofromDate'],
                [display: 'Iw3mp YYYYMMDD', method: 'Iw3mpYYYYMMDD'],
                [display: 'CODWAWMP YYYY MM DD', method: 'CODWAWMPYYYYMMDD'],
                [display: 'Hl2 YYYY MM DD', method: 'Hl2YYYYMMDD'],
                [display: 'Grand Theft Auto 5 YYYY MM DD', method: 'GrandTheftAuto5YYYYMMDD'],
                [display: 'Javaw YYYY MM DD', method: 'JavawYYYYMMDD'],
                [display: 'Kazam Screencast 000XX', method: 'KazamScreencast000XX'],
                [display: 'CADDX0000XX', method: 'CADDX0000XX'],
                [display: 'ZOE 00XX', method: 'ZOE00XX'],
                [display: 'Video_ts.vob', method: 'Video_ts_vob'],
                [display: '.VOB', method: 'VOB'],
                [display: 'copyVideoCyrillic', method: 'copyVideoCyrillic'],
                [display: 'copyVideoCyrillicFull', method: 'copyVideoCyrillicFull'],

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
                [display: 'Video 4', method: 'Video4'],
                [display: 'MUSIC0X', method: 'MUSIC0X'],
                [display: 'RECXXXX', method: 'RECXXXX'],
                [display: 'AVI00XXX', method: 'AVI00XXX'],
                [display: 'AVI0XXX', method: 'AVI0XXX'],
                [display: 'M4H0XXXX', method: 'M4H0XXXX'],
                [display: 'M4V0XXXX', method: 'M4V0XXXX'],
                [display: 'SDC1XXXX', method: 'SDC1XXXX'],
                [display: 'SANYXXXX', method: 'SANYXXXX'],
                [display: 'HPIMXXXX', method: 'HPIMXXXX'],
                [display: 'DEDCXXXX', method: 'DEDCXXXX'],
                [display: 'XXXXmp4', method: 'XXXXmp4'],
                [display: 'VID0XXXX', method: 'VID0XXXX'],
                [display: 'DSC0XXXX', method: 'DSC0XXXX'],
                [display: 'CAM0XXXX', method: 'CAM0XXXX'],
                [display: 'AMBAXXXX', method: 'AMBAXXXX'],
                [display: 'HDV0XXXX', method: 'HDV0XXXX'],
                [display: 'DSCIXXXX', method: 'DSCIXXXX'],
                [display: 'SNV3XXXX', method: 'SNV3XXXX'],
                [display: 'MOVXXXXA', method: 'MOVXXXXA'],
                [display: 'Zi6XXXX', method: 'Zi6XXXX'],
                [display: 'ClipXXXX', method: 'ClipXXXX'],
                [display: 'YDXJXXXX', method: 'YDXJXXXX'],
                [display: '_0XXXXMTS', method: '_0XXXXMTS'],
                [display: 'SSPXXXX', method: 'SSPXXXX'],
                [display: '_00XXXXA', method: '_00XXXXA'],
                [display: 'IMAGXXXX', method: 'IMAGXXXX'],
                [display: 'CXXXX', method: 'CXXXX'],
                [display: 'SUNPXXXX', method: 'SUNPXXXX'],
                [display: 'PictureXXX', method: 'PictureXXX'],
                [display: 'PC10XXXX', method: 'PC10XXXX'],
                [display: 'PTDCXXXX', method: 'PTDCXXXX'],
                [display: 'VideoCyrillicXXXX', method: 'VideoCyrillicXXXX'],
                [display: 'VCLPXXXX', method: 'VCLPXXXX'],
                [display: 'FHDXXXX', method: 'FHDXXXX'],
                [display: 'Moto_0XXX', method: 'Moto_0XXX'],
                [display: 'WEB_0XXX', method: 'WEB_0XXX'],
                [display: 'P1XX0XXX', method: 'P1XX0XXX'],
                [display: 'im000XXX', method: 'im000XXX'],
                [display: 'ZOOM0XXX', method: 'ZOOM0XXX'],
                [display: 'SVA0XXX', method: 'SVA0XXX'],
                [display: 'VideoplaybackXXX', method: 'VideoplaybackXXX'],
                [display: 'GEDV0XXX', method: 'GEDV0XXX'],
                [display: '_00010XXX', method: '_00010XXX'],
                [display: 'ACTP0XXX', method: 'ACTP0XXX'],
                [display: 'PAXX0XXX', method: 'PAXX0XXX'],
                [display: 'PBXX0XXX', method: 'PBXX0XXX'],
                [display: 'IM000XXX', method: 'IM000XXX'],
                [display: 'MAV0XXX', method: 'MAV0XXX'],
                [display: 'MOVIE0XXX', method: 'MOVIE0XXX'],
                [display: 'ANMR0XXX', method: 'ANMR0XXX'],
                [display: 'SnimekXXX', method: 'SnimekXXX'],
                [display: 'DIGI0XXX', method: 'DIGI0XXX'],
                [display: 'ASF0XXX', method: 'ASF0XXX'],
                [display: 'VXX0XXX', method: 'VXX0XXX'],
                [display: 'IONX0XXX', method: 'IONX0XXX'],
                [display: 'VICO0XXX', method: 'VICO0XXX'],
                [display: 'ArcSoftVideoXXX', method: 'ArcSoftVideoXXX'],
                [display: 'PRMS0XXX', method: 'PRMS0XXX'],
                [display: 'SMOV0XXX', method: 'SMOV0XXX'],
                [display: 'RCA0XXX', method: 'RCA0XXX'],
                [display: 'MOVA0XXX', method: 'MOVA0XXX'],
                [display: 'SequenceXXX', method: 'SequenceXXX'],
                [display: 'WideoXXX', method: 'WideoXXX'],
                [display: 'MAX0XXX', method: 'MAX0XXX'],
                [display: 'MDGC0XXX', method: 'MDGC0XXX'],
                [display: 'PCDV0XXX', method: 'PCDV0XXX'],
                [display: 'HD00XXX', method: 'HD00XXX'],
                [display: 'Filmato0XXX', method: 'Filmato0XXX'],
                [display: 'IlMioFilmatoX', method: 'IlMioFilmatoX'],
                [display: 'LOOP0XXX', method: 'LOOP0XXX'],
                [display: 'MAX_0XXX', method: 'MAX_0XXX'],
                [display: 'SMDC0XXX', method: 'SMDC0XXX'],
                [display: 'HUNT0XXX', method: 'HUNT0XXX'],
                [display: 'ACXS0XXX', method: 'ACXS0XXX'],
                [display: 'MVCXXXV', method: 'MVCXXXV'],
                [display: 'MA000XX', method: 'MA000XX'],
                [display: 'MMF00XX', method: 'MMF00XX'],
                [display: 'G01000XX', method: 'G01000XX'],
                [display: 'PCXX00XX', method: 'PCXX00XX'],
                [display: 'SequenceXX_X', method: 'SequenceXX_X'],
                [display: 'MyProjectX', method: 'MyProjectX'],
                [display: 'SprintPictureMail', method: 'SprintPictureMail'],
                [display: 'Tempvideoforshare', method: 'Tempvideoforshare'],
                [display: 'MyStopMotionMovie', method: 'MyStopMotionMovie'],
                [display: 'Dvgrab', method: 'Dvgrab'],
                [display: 'pictureMail', method: 'pictureMail'],
                [display: 'media13gp', method: 'media13gp'],
                [display: 'media13g2', method: 'media13g2'],
                [display: 'video3g2', method: 'video3g2'],
                [display: 'newMultimediaMessage', method: 'newMultimediaMessage'],
                [display: 'multimediaMessage', method: 'multimediaMessage'],
                [display: 'videofrommyphone', method: 'videofrommyphone'],
                [display: 'videouploadedfrommymobilephone', method: 'videouploadedfrommymobilephone'],
                [display: 'ForMonthDDYYYY', method: 'ForMonthDDYYYY'],
                [display: 'RecordedonDateFlipVideoCamcorder', method: 'RecordedonDateFlipVideoCamcorder'],
                [display: 'Video0XX', method: 'Video0XX'],
                [display: 'Vid0XX', method: 'Vid0XX'],
                [display: 'MOV000XX', method: 'MOV000XX'],
                [display: 'RecordedonDateFlipVideoCamera', method: 'RecordedonDateFlipVideoCamera'],
                [display: 'CreatedonDateusingFlipShare', method: 'CreatedonDateusingFlipShare'],
                [display: 'VideoVanMijnTelefoon', method: 'VideoVanMijnTelefoon'],
                [display: 'videogeluploadvanmijnmobiel', method: 'videogeluploadvanmijnmobiel'],
                [display: 'VideoDesdemiTelefono', method: 'VideoDesdemiTelefono'],
                [display: 'videosubidodesdemitelefonomovil', method: 'videosubidodesdemitelefonomovil'],
                [display: 'muuvee00XX', method: 'muuvee00XX'],
                [display: '_VIDEO_0XX', method: '_VIDEO_0XX'],
                [display: 'Youhavereceivedanewmessage', method: 'Youhavereceivedanewmessage'],
                [display: 'MyGreatMovie', method: 'MyGreatMovie'],
                [display: 'MyFirstProject', method: 'MyFirstProject'],
                [display: 'Stopmotionavi', method: 'Stopmotionavi'],
                [display: 'QuickCaptureVideoDate', method: 'QuickCaptureVideoDate'],
                [display: 'WebcamYYYYMMDD', method: 'WebcamYYYYMMDD'],
                [display: 'WebcamRecordedVideoDate', method: 'WebcamRecordedVideoDate'],
                [display: 'WebcamvideoDate', method: 'WebcamvideoDate']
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

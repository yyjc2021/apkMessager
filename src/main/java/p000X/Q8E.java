package p000X;

/* loaded from: classes10.dex */
public abstract class Q8E {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "TRANSCODER_QUEUE";
            case 1:
                return "VIDEO_TRANSCODER";
            case 2:
                return "PLAYER_VIDEO_DEMUX";
            case 3:
                return "PLAYER_VIDEO_DECODE";
            case 4:
                return "VIDEO_DEMUX_DECODE";
            case 5:
                return "VIDEO_ENCODE_MUX";
            case 6:
                return "UPLOADER_FLOW";
            case 7:
                return "UPLOADER_NETWORK_CHANGE";
            case 8:
                return "FB_UPLOADER";
            case 9:
                return "TRANSCODER_REVERSAL_QUEUE";
            case 10:
                return "PLAYER_TRANSCODER_REVERSAL_QUEUE";
            case 11:
                return "PLAYER_PRELOAD_QUEUE";
            case 12:
                return "PLAYER_AUDIO_PRELOAD_QUEUE";
            case 13:
                return "AUDIO_PRELOAD_QUEUE";
            case 14:
                return "QUALITY_SCORE";
            case 15:
                return "SMART_CREATION_SDK";
            case 16:
                return "MEDIA_ACCURACY_SCREENSHOT_CAPTURER";
            case 17:
                return "VOLTRON_DOWNLOADER";
            case 18:
                return "KEY_FRAME_MANAGER";
            case 19:
                return "MEDIA_ACCURACY_SPEC_WRITER";
            default:
                return "AUDIO_TRANSCODER";
        }
    }
}

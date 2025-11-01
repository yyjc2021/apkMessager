package p000X;

/* loaded from: classes10.dex */
public abstract class Q8A {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "video/x-vnd.on2.vp8";
            case 1:
                return "video/x-vnd.on2.vp9";
            case 2:
                return "video/avc";
            case 3:
                return "video/hevc";
            case 4:
                return "video/mp4v-es";
            case 5:
                return "video/3gpp";
            case 6:
                return "audio/3gpp";
            case 7:
                return "audio/amr-wb";
            case 8:
                return "audio/mpeg";
            case 9:
                return "audio/mp4a-latm";
            case 10:
                return "audio/vorbis";
            default:
                return "image/bmp";
        }
    }
}

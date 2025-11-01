package p000X;

import android.text.TextUtils;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.5ea */
/* loaded from: classes4.dex */
public abstract class AbstractC116985ea {
    public static final ArrayList A00 = new ArrayList();
    public static final Pattern A01 = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static int A00(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (A05(str)) {
            return 1;
        }
        if (A09(str)) {
            return 2;
        }
        if (A08(str)) {
            return 3;
        }
        if (A06(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str)) {
            return 5;
        }
        if (AbstractC50862Ofx.A00(190).equals(str)) {
            return 6;
        }
        ArrayList arrayList = A00;
        if (0 >= arrayList.size()) {
            return -1;
        }
        arrayList.get(0);
        throw AnonymousClass001.A0R("mimeType");
    }

    public static String A01(int i) {
        if (i == 32) {
            return "video/mp4v-es";
        }
        if (i == 33) {
            return "video/avc";
        }
        if (i == 35) {
            return "video/hevc";
        }
        if (i == 64) {
            return "audio/mp4a-latm";
        }
        if (i == 163) {
            return "video/wvc1";
        }
        if (i == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i == 221) {
            return "audio/vorbis";
        }
        if (i == 165) {
            return "audio/ac3";
        }
        if (i == 166) {
            return "audio/eac3";
        }
        switch (i) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                return "image/jpeg";
            default:
                switch (i) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    public static String A02(String str) throws NumberFormatException {
        String strA01;
        int i = 0;
        if (str == null) {
            return null;
        }
        String lowerCase = Ascii.toLowerCase(str.trim());
        if (lowerCase.startsWith("avc1") || lowerCase.startsWith("avc3")) {
            return "video/avc";
        }
        if (lowerCase.startsWith("hev1") || lowerCase.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (lowerCase.startsWith("dvav") || lowerCase.startsWith("dva1") || lowerCase.startsWith("dvhe") || lowerCase.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (lowerCase.startsWith("av01")) {
            return "video/av01";
        }
        if (lowerCase.startsWith("vp9") || lowerCase.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (lowerCase.startsWith("vp8") || lowerCase.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (lowerCase.startsWith("mp4a")) {
            if (!lowerCase.startsWith("mp4a.")) {
                return "audio/mp4a-latm";
            }
            Matcher matcher = A01.matcher(lowerCase);
            boolean z = false;
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                AbstractC116205dI.A01(strGroup);
                String strGroup2 = matcher.group(2);
                try {
                    int i2 = Integer.parseInt(strGroup, 16);
                    if (strGroup2 != null) {
                        Integer.parseInt(strGroup2);
                    }
                    z = true;
                    i = i2;
                } catch (NumberFormatException unused) {
                }
            }
            return (!z || (strA01 = A01(i)) == null) ? "audio/mp4a-latm" : strA01;
        }
        if (lowerCase.startsWith("mha1")) {
            return "audio/mha1";
        }
        if (lowerCase.startsWith("mhm1")) {
            return "audio/mhm1";
        }
        if (lowerCase.startsWith("ac-3") || lowerCase.startsWith("dac3")) {
            return "audio/ac3";
        }
        if (lowerCase.startsWith("ec-3") || lowerCase.startsWith("dec3")) {
            return "audio/eac3";
        }
        if (lowerCase.startsWith("ec+3")) {
            return "audio/eac3-joc";
        }
        if (lowerCase.startsWith("ac-4") || lowerCase.startsWith("dac4")) {
            return "audio/ac4";
        }
        if (lowerCase.startsWith("dtsc")) {
            return "audio/vnd.dts";
        }
        if (lowerCase.startsWith("dtse")) {
            return AbstractC50862Ofx.A00(67);
        }
        if (lowerCase.startsWith("dtsh") || lowerCase.startsWith("dtsl")) {
            return "audio/vnd.dts.hd";
        }
        if (lowerCase.startsWith("dtsx")) {
            return AbstractC50862Ofx.A00(68);
        }
        if (lowerCase.startsWith("opus")) {
            return "audio/opus";
        }
        if (lowerCase.startsWith("vorbis")) {
            return "audio/vorbis";
        }
        if (lowerCase.startsWith("flac")) {
            return "audio/flac";
        }
        if (lowerCase.startsWith("stpp")) {
            return "application/ttml+xml";
        }
        if (lowerCase.startsWith("wvtt")) {
            return "text/vtt";
        }
        if (lowerCase.contains("cea708")) {
            return "application/cea-708";
        }
        if (lowerCase.contains("eia608") || lowerCase.contains("cea608")) {
            return "application/cea-608";
        }
        ArrayList arrayList = A00;
        if (0 >= arrayList.size()) {
            return null;
        }
        arrayList.get(0);
        throw AnonymousClass001.A0R("codecPrefix");
    }

    public static String A03(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = Ascii.toLowerCase(str);
        switch (lowerCase.hashCode()) {
            case -1833600100:
                return lowerCase.equals("video/x-mvhevc") ? AbstractC50862Ofx.A00(303) : lowerCase;
            case -1007807498:
                return lowerCase.equals("audio/x-flac") ? "audio/flac" : lowerCase;
            case -979095690:
                return lowerCase.equals("application/x-mpegurl") ? "application/x-mpegURL" : lowerCase;
            case -586683234:
                return lowerCase.equals("audio/x-wav") ? "audio/wav" : lowerCase;
            case -432836268:
                return lowerCase.equals("audio/mpeg-l1") ? "audio/mpeg-L1" : lowerCase;
            case -432836267:
                return lowerCase.equals("audio/mpeg-l2") ? "audio/mpeg-L2" : lowerCase;
            case 187090231:
                return lowerCase.equals("audio/mp3") ? "audio/mpeg" : lowerCase;
            default:
                return lowerCase;
        }
    }

    public static String A04(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    public static boolean A05(String str) {
        return "audio".equals(A04(str));
    }

    public static boolean A06(String str) {
        return "image".equals(A04(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean A07(String str) {
        if (str != null) {
            return str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska");
        }
        return false;
    }

    public static boolean A08(String str) {
        return "text".equals(A04(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static boolean A09(String str) {
        return "video".equals(A04(str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0071 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0A(String str, String str2) throws NumberFormatException {
        String str3;
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    str3 = "audio/eac3-joc";
                    return !str.equals(str3);
                case -432837260:
                    str3 = "audio/mpeg-L1";
                    if (!str.equals(str3)) {
                    }
                    break;
                case -432837259:
                    str3 = "audio/mpeg-L2";
                    if (!str.equals(str3)) {
                    }
                    break;
                case -53558318:
                    if (str.equals("audio/mp4a-latm") && str2 != null) {
                        Matcher matcher = A01.matcher(str2);
                        if (matcher.matches()) {
                            String strGroup = matcher.group(1);
                            if (strGroup == null) {
                                AbstractC116205dI.A01(strGroup);
                                throw C0RU.createAndThrow();
                            }
                            String strGroup2 = matcher.group(2);
                            try {
                                Integer.parseInt(strGroup, 16);
                                int iA00 = AbstractC133406Or.A00(strGroup2 != null ? Integer.parseInt(strGroup2) : 0);
                                if (iA00 == 0 || iA00 == 16) {
                                }
                            } catch (NumberFormatException unused) {
                                break;
                            }
                        }
                    }
                    break;
                case 187078296:
                    str3 = "audio/ac3";
                    if (!str.equals(str3)) {
                    }
                    break;
                case 187094639:
                    str3 = "audio/raw";
                    if (!str.equals(str3)) {
                    }
                    break;
                case 1504578661:
                    str3 = "audio/eac3";
                    if (!str.equals(str3)) {
                    }
                    break;
                case 1504619009:
                    str3 = "audio/flac";
                    if (!str.equals(str3)) {
                    }
                    break;
                case 1504831518:
                    str3 = "audio/mpeg";
                    if (!str.equals(str3)) {
                    }
                    break;
                case 1903231877:
                    str3 = "audio/g711-alaw";
                    if (!str.equals(str3)) {
                    }
                    break;
                case 1903589369:
                    str3 = "audio/g711-mlaw";
                    if (!str.equals(str3)) {
                    }
                    break;
            }
        }
        return false;
    }

    public static boolean A0B(String str, String str2) {
        if (str == null) {
            return false;
        }
        String[] strArrSplit = TextUtils.isEmpty(str) ? new String[0] : str.trim().split("(\\s*,\\s*)", -1);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (String str3 : strArrSplit) {
            if (str2.equals(A02(str3))) {
                AbstractC93754aD.A1O(sbA0k);
                sbA0k.append(str3);
            }
        }
        return sbA0k.length() > 0 && sbA0k.toString() != null;
    }
}

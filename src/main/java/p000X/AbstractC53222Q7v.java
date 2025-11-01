package p000X;

/* renamed from: X.Q7v, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53222Q7v {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return AbstractC44809L6o.A00(92);
            case 1:
                return "HTTPError";
            case 2:
                return "VideoDecodeError";
            case 3:
                return "AudioDecodeError";
            case 4:
                return "GenericDecodeError";
            case 5:
                return "VideoCodecNotSupportedError";
            case 6:
                return "AudioCodecNotSupportedError";
            case 7:
                return "ManifestParseError";
            case 8:
                return "MP4ParseError";
            case 9:
                return "WEBMParseError";
            case 10:
                return "SIDXParseError";
            case 11:
                return "GenericParseError";
            case 12:
                return "RuntimeError";
            case 13:
                return "DRMError";
            default:
                return "GraphQLQueryError";
        }
    }
}

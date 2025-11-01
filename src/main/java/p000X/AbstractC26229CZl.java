package p000X;

import com.facebook.smartcapture.logging.SmartCaptureQpl;

/* renamed from: X.CZl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26229CZl {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final C53292Zf A00(String str) {
        C53292Zf c53292Zf;
        switch (str.hashCode()) {
            case -1078030475:
                if (str.equals(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM)) {
                    c53292Zf = AbstractC53282Ze.A09;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported size: ", str);
            case -756726333:
                if (str.equals("xlarge")) {
                    c53292Zf = AbstractC53282Ze.A00;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported size: ", str);
            case -749920369:
                if (str.equals("xsmall")) {
                    c53292Zf = AbstractC53282Ze.A04;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported size: ", str);
            case 102742843:
                if (str.equals("large")) {
                    c53292Zf = AbstractC53282Ze.A0A;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported size: ", str);
            case 109548807:
                if (str.equals("small")) {
                    c53292Zf = AbstractC53282Ze.A06;
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported size: ", str);
            default:
                throw AbstractC10760Rg.A04("Unsupported size: ", str);
        }
        C24750yX.A0D(c53292Zf);
        return c53292Zf;
    }
}

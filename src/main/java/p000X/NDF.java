package p000X;

import android.content.Context;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class NDF {
    public static final Pattern A04;
    public Context A00;
    public C273418w A01;
    public static final A1I A03 = new A1I();
    public static final C273418w A02 = C273518x.A00(131280);

    static {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(".*/");
        sbA0k.append("Facebook");
        sbA0k.append("/(");
        sbA0k.append("IMG_");
        sbA0k.append("|");
        sbA0k.append("VID_");
        sbA0k.append(")[^/]*");
        sbA0k.append('F');
        sbA0k.append("(\\");
        sbA0k.append(".jpg");
        sbA0k.append("|\\");
        sbA0k.append(".mp4");
        A04 = AbstractC36436HSr.A0r(AnonymousClass001.A0e(")", sbA0k));
    }

    public static final String A00(PeB peB, NDF ndf, boolean z, boolean z2) {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int iOrdinal = peB.ordinal();
        if (iOrdinal == 0) {
            sbA0k.append("IMG_");
            sbA0k.append(C273418w.A00(ndf.A01));
            if (z2) {
                sbA0k.setCharAt(sbA0k.length() - 1, 'F');
            }
            if (z) {
                str = ".jpg";
                sbA0k.append(str);
            }
        } else {
            if (iOrdinal != 1) {
                throw AnonymousClass001.A0P("Unhandled MediaType enum");
            }
            sbA0k.append("VID_");
            sbA0k.append(C273418w.A00(ndf.A01));
            if (z2) {
                sbA0k.setCharAt(sbA0k.length() - 1, 'F');
            }
            if (z) {
                str = ".mp4";
                sbA0k.append(str);
            }
        }
        return C24750yX.A03(sbA0k);
    }
}

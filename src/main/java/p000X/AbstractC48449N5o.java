package p000X;

import android.net.Uri;

/* renamed from: X.N5o */
/* loaded from: classes9.dex */
public abstract class AbstractC48449N5o {
    public static String A00(String str) {
        Uri uriA02;
        if (str == null || (uriA02 = C0C4.A02(new C83953vD(C18O.A0D(), "SecureUriParser"), str)) == null) {
            return null;
        }
        return uriA02.getScheme();
    }

    public static void A01(C35291fi c35291fi, NLU nlu) {
        if (LNT.A00 == null) {
            synchronized (LNT.class) {
                if (LNT.A00 == null) {
                    LNT.A00 = new LNT(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(LNT.A00, "fb4a_sanitized_thirdparty_appsite");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("appsite_data", nlu.toString());
            abstractC62122riA0G.A03();
        }
    }
}

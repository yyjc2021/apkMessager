package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GQO {
    public final C273418w A00 = C273518x.A00(67777);

    public static final boolean A00(Context context, FbUserSession fbUserSession) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        AbstractC272018e.A05(147596);
        int iA08 = C18N.A08(C1CO.A03(), 72620711497629768L);
        boolean zA03 = C0Nt.A03(context, "com.facebook.wakizashi", iA08);
        boolean zA032 = C0Nt.A03(context, "com.facebook.katana", iA08);
        if (zA03 || zA032) {
            return zA0Q;
        }
        return false;
    }

    public static final boolean A01(Uri uri) {
        String scheme;
        String scheme2 = uri.getScheme();
        return ((scheme2 != null && scheme2.equals("http")) || ((scheme = uri.getScheme()) != null && scheme.equals("https"))) && AbstractC12100Xa.A15(AbstractC33499Fqd.A00, uri.getHost()) && C0C4.A08(uri, "facebook.com");
    }

    public final boolean A02(Context context, Uri uri, FbUserSession fbUserSession, Integer num, String str) {
        String strA0i = str;
        boolean zA0A = false;
        AbstractC22360AkL.A1N(fbUserSession, num);
        if (A01(uri)) {
            if (str == null) {
                strA0i = C18P.A0i();
            }
            boolean zA00 = A00(context, fbUserSession);
            C0M4 c0m4 = this.A00.A00;
            C45651zZ c45651zZ = (C45651zZ) c0m4.get();
            String strA00 = C18M.A00(192);
            Integer num2 = C0RG.A0j;
            C45651zZ.A02(c45651zZ, num, num2, strA0i, strA00, zA00);
            if (zA00) {
                ((C45651zZ) c0m4.get()).A07();
                Intent flags = AbstractC93734aB.A0C().setData(uri).setPackage(context.getPackageManager().getLaunchIntentForPackage("com.facebook.wakizashi") == null ? "com.facebook.katana" : "com.facebook.wakizashi").setFlags(268435456);
                C24750yX.A0C(flags);
                C7Zk.A01(flags, strA0i);
                ((C45651zZ) c0m4.get()).A09(num2);
                zA0A = AbstractC10200Or.A0A(context, flags);
                C45651zZ c45651zZ2 = (C45651zZ) c0m4.get();
                if (!zA0A) {
                    c45651zZ2.A06();
                    return zA0A;
                }
                c45651zZ2.A08();
            }
        }
        return zA0A;
    }

    public final boolean A03(Uri uri, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (A01(uri)) {
            return AbstractC139826gX.A05(uri) || AbstractC139826gX.A00(uri) != null || AbstractC83543uH.A02(uri) || AbstractC139826gX.A03(uri) || AbstractC139826gX.A02(uri) || AbstractC83543uH.A00(uri);
        }
        return false;
    }
}

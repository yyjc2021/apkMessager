package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;

/* loaded from: classes6.dex */
public final class D46 {
    public static final D46 A00 = new D46();

    public final int A00(Context context, FbUserSession fbUserSession) {
        int i;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC272018e.A05(83239);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341319577574153L);
        boolean zA1P = AnonymousClass001.A1P(AbstractC22358AkJ.A04(context), 2);
        Resources resources = context.getResources();
        if (zA1X) {
            i = R.integer._name_removed__res_0x7f0c000a;
            if (zA1P) {
                i = R.integer._name_removed__res_0x7f0c0039;
            }
        } else {
            i = R.integer._name_removed__res_0x7f0c0011;
            if (zA1P) {
                i = R.integer._name_removed__res_0x7f0c0035;
            }
        }
        return resources.getInteger(i);
    }
}

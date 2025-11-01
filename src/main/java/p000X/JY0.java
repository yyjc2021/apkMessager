package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class JY0 {
    public final C0M4 A02 = AbstractC93744aC.A0F();
    public final C0M4 A03 = C271818c.A00(115180);
    public final C0M4 A00 = C271818c.A00(115178);
    public final C0M4 A01 = AbstractC36436HSr.A0X();

    public void A00(Context context, FbUserSession fbUserSession, int i) {
        String str;
        String str2 = C39300Ile.A00(context, C18N.A0Q(this.A02)).A0C;
        if (str2.equals("ZeroAutoFlexOptin")) {
            str = "auto_flex";
        } else if (!str2.equals("ZeroOlympusOptin")) {
            return;
        } else {
            str = "olympus";
        }
        ((C41697Jlz) this.A03.get()).A01(fbUserSession, new KIN(context, fbUserSession, this, i), C1O2.DIALTONE, str, "in", null, i);
    }

    public void A01(Context context, FbUserSession fbUserSession, int i) {
        String str;
        String str2 = C39300Ile.A00(context, C18N.A0Q(this.A02)).A0C;
        if (str2.equals("ZeroAutoFlexOptin")) {
            str = "auto_flex";
        } else if (!str2.equals("ZeroOlympusOptin")) {
            return;
        } else {
            str = "olympus";
        }
        ((C41697Jlz) this.A03.get()).A01(fbUserSession, new KIM(AbstractC93754aD.A0N(context), this, i), C1O2.NORMAL, str, "out", null, i);
    }
}

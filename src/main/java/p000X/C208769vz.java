package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.9vz */
/* loaded from: classes5.dex */
public final class C208769vz {
    public final C273418w A00 = C273318u.A00(147554);

    /* JADX WARN: Removed duplicated region for block: B:56:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(Context context, FbUserSession fbUserSession, EnumC28011By enumC28011By, User user) {
        boolean z;
        boolean z2;
        C24750yX.A0H(fbUserSession, 0, context);
        if (user == null || user.A1i || user.A2B) {
            return false;
        }
        C273418w.A0G(this.A00);
        if (user.A1l || user.A0E()) {
            return false;
        }
        if (enumC28011By != EnumC28011By.A0E) {
            z = enumC28011By == EnumC28011By.A0F;
        }
        if (user.A0D() || user.A1e) {
            z2 = false;
        } else {
            z2 = true;
            if (!user.A1m) {
            }
        }
        return ((!z && !z2) || user.A0r.A00(66) || AbstractC31971Xk.A00(context)) ? false : true;
    }
}

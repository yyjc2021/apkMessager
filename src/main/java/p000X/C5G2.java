package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5G2 */
/* loaded from: classes4.dex */
public final class C5G2 {
    public final C273418w A02 = C273518x.A00(69577);
    public final C273418w A00 = C273518x.A00(66320);
    public final C273418w A01 = C273518x.A00(65750);

    @NeverInline
    public C5G2() {
    }

    public final void A00(Context context, Intent intent, FbUserSession fbUserSession) {
        C24750yX.A0I(fbUserSession, context);
        C02M.A05("FbPushDataIntentHelper.sendIntent", 524546846);
        try {
            ((C208929wO) C273418w.A0D(this.A02)).A00(fbUserSession, new RunnableC50157OEr(context, intent, fbUserSession, this));
            C02M.A00(1260515961);
        } catch (Throwable th) {
            C02M.A00(-609303174);
            throw th;
        }
    }
}

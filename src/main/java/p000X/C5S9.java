package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5S9 */
/* loaded from: classes4.dex */
public final class C5S9 {
    public long A00;
    public boolean A01;
    public final C273418w A02 = C273518x.A00(65750);

    public final void A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 101209);
        if (this.A01 || ((C0Js) this.A02.A00.get()).now() - this.A00 > ((MobileConfigUnsafeContext) ((C32652FTm) c29931Lm.get()).A00).AxI(72623979965384208L) || !C18N.A1X(((C32652FTm) c29931Lm.get()).A00, 72342504988615503L)) {
            return;
        }
        this.A01 = true;
    }
}

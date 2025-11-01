package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.516, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass516 {
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A00 = C273518x.A00(131160);

    @NeverInline
    public AnonymousClass516() {
    }

    public final boolean A00() {
        C0M4 c0m4 = this.A01.A00;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        C28051Cd c28051Cd = AbstractC106674zi.A08;
        long jAxM = fbSharedPreferences.AxM(c28051Cd, 0L);
        if (jAxM == 0) {
            jAxM = C273418w.A00(this.A00);
            C48c c48cA0U = C18P.A0U(c0m4);
            c48cA0U.CkB(c28051Cd, jAxM);
            c48cA0U.commit();
        }
        return ((InterfaceC17960lN) this.A00.A00.get()).now() - jAxM > 604800000;
    }
}

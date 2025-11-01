package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118965iu {
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A00 = C273518x.A00(131160);

    public final EnumC134146Rn A00(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (!fbUserSessionImpl.A04) {
            String str = fbUserSessionImpl.A00;
            C0M4 c0m4 = this.A01.A00;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
            C4JC c4jcA06 = AbstractC118975iv.A00(str, j).A06("/expiration_time");
            C24750yX.A0C(c4jcA06);
            long jAxM = fbSharedPreferences.AxM((C28051Cd) c4jcA06, 0L);
            EnumC134146Rn enumC134146Rn = (EnumC134146Rn) EnumC134146Rn.A00.get(Integer.valueOf(((FbSharedPreferences) c0m4.get()).Atr(AbstractC118975iv.A00(str, j), 0)));
            if (jAxM > TimeUnit.MILLISECONDS.toSeconds(((InterfaceC17960lN) this.A00.A00.get()).now())) {
                return enumC134146Rn;
            }
        }
        return null;
    }

    public final EnumC134146Rn A01(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (!fbUserSessionImpl.A04) {
            String str = fbUserSessionImpl.A00;
            C0M4 c0m4 = this.A01.A00;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
            C4JC c4jcA06 = AbstractC118975iv.A01(str, j).A06("/expiration_time");
            C24750yX.A0C(c4jcA06);
            long jAxM = fbSharedPreferences.AxM((C28051Cd) c4jcA06, 0L);
            EnumC134146Rn enumC134146Rn = (EnumC134146Rn) EnumC134146Rn.A00.get(Integer.valueOf(((FbSharedPreferences) c0m4.get()).Atr(AbstractC118975iv.A01(str, j), 0)));
            if (jAxM > TimeUnit.MILLISECONDS.toSeconds(((InterfaceC17960lN) this.A00.A00.get()).now())) {
                return enumC134146Rn;
            }
        }
        return null;
    }

    @NeverInline
    public final void A02(String str) {
        C24750yX.A0G(str, 0);
        C48c c48cEdit = ((FbSharedPreferences) this.A01.A00.get()).edit();
        c48cEdit.Cph(AbstractC118975iv.A00.A06(str));
        c48cEdit.commit();
    }
}

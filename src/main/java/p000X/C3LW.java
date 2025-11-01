package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3LW */
/* loaded from: classes2.dex */
public final class C3LW {
    public final C273418w A01 = C18N.A0L();
    public final C273418w A00 = C273518x.A00(65752);

    @NeverInline
    public static final FbSharedPreferences A00(C3LW c3lw) {
        return C273418w.A0B(c3lw.A01);
    }

    public final void A01(FbUserSession fbUserSession, EnumC25969CLp enumC25969CLp) {
        C24750yX.A0G(fbUserSession, 0);
        long jA07 = AnonymousClass001.A07(enumC25969CLp.maxImpressionCountQuery.invoke(C1CO.A08()));
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A01);
        C28061Ce c28061Ce = C23A.A0h;
        int iAtr = fbSharedPreferencesA0B.Atr(c28061Ce.A06(enumC25969CLp.storageKey), 0) + 1;
        C48c c48cEdit = C273418w.A0B(this.A01).edit();
        c48cEdit.Ck8(c28061Ce.A06(enumC25969CLp.storageKey), iAtr);
        C28061Ce c28061CeA06 = C23A.A0i.A06(enumC25969CLp.storageKey);
        C273418w.A0G(this.A00);
        c48cEdit.CkB(c28061CeA06, System.currentTimeMillis());
        c48cEdit.commit();
        if (iAtr >= jA07) {
            A02(enumC25969CLp);
        }
    }

    public final void A02(EnumC25969CLp enumC25969CLp) {
        C18N.A1I(C273418w.A0B(this.A01).edit(), C23A.A0g.A06(enumC25969CLp.storageKey), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03(FbUserSession fbUserSession, EnumC25969CLp enumC25969CLp) {
        C24750yX.A0G(fbUserSession, 0);
        if (!C273418w.A0B(this.A01).Ac7(C23A.A0g.A06(enumC25969CLp.storageKey), false)) {
            int iAtr = C273418w.A0B(this.A01).Atr(C23A.A0h.A06(enumC25969CLp.storageKey), 0);
            long jAxM = C273418w.A0B(this.A01).AxM(C23A.A0i.A06(enumC25969CLp.storageKey), 0L);
            long jA07 = AnonymousClass001.A07(enumC25969CLp.maxImpressionCountQuery.invoke(C1CO.A08()));
            long jDoubleValue = ((long) ((Number) enumC25969CLp.coolDownTimeSecQuery.invoke(C1CO.A08())).doubleValue()) * 1000;
            if (jAxM != 0) {
                C273418w.A0G(this.A00);
                if (System.currentTimeMillis() - jAxM > jDoubleValue) {
                    if (iAtr < jA07) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

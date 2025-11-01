package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1Xi */
/* loaded from: classes2.dex */
public final class C31951Xi {
    public C31961Xj A00;
    public boolean A01;
    public final C1Ae A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC12750aj A05;

    public C31951Xi(C1Ae c1Ae) {
        C62752sj c62752sj = new C62752sj(4);
        this.A02 = c1Ae;
        this.A05 = c62752sj;
        this.A04 = C273518x.A00(65663);
        this.A03 = C273518x.A00(131160);
    }

    public static final FbSharedPreferences A00(C31951Xi c31951Xi) {
        return (FbSharedPreferences) c31951Xi.A04.A00.get();
    }

    public static final C31961Xj A01(C31951Xi c31951Xi) {
        C31961Xj c31961Xj = c31951Xi.A00;
        if (c31961Xj != null) {
            return c31961Xj;
        }
        Object obj = c31951Xi.A05.get();
        C31961Xj c31961Xj2 = (C31961Xj) obj;
        c31951Xi.A00 = c31961Xj2;
        C24750yX.A0C(obj);
        return c31961Xj2;
    }

    public static final void A02(C31951Xi c31951Xi) {
        if (c31951Xi.A01) {
            return;
        }
        C31961Xj c31961XjA01 = A01(c31951Xi);
        if (!A00(c31951Xi).BRj(A01(c31951Xi).A02)) {
            TriState triStateAcA = A00(c31951Xi).AcA(C18O.A0K(AbstractC28041Cc.A05, "mobile_online_availability"));
            C48c c48cEdit = A00(c31951Xi).edit();
            c48cEdit.putBoolean(c31961XjA01.A02, true);
            if (triStateAcA != TriState.UNSET) {
                c48cEdit.putBoolean(c31961XjA01.A03, triStateAcA.asBoolean());
            }
            c48cEdit.commit();
        }
        c31951Xi.A01 = true;
    }

    public final void A03(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        C48c c48cEdit = A00(this).edit();
        c48cEdit.CkB(A01(this).A04, j);
        c48cEdit.commit();
        C18P.A13(this.A03.A00, A00(this).edit(), A01(this).A01);
    }

    public final void A04(C4GU c4gu) {
        C24750yX.A0G(c4gu, 0);
        A00(this).CmX(c4gu, A01(this).A03);
    }

    public final void A05(C4GU c4gu) {
        C24750yX.A0G(c4gu, 0);
        A00(this).DH1(c4gu, A01(this).A03);
    }

    public final void A06(boolean z) {
        C31961Xj c31961XjA01 = A01(this);
        C18N.A1I(A00(this).edit().putBoolean(c31961XjA01.A03, z), c31961XjA01.A02, true);
        C1BN.A09();
        C18P.A13(this.A03.A00, A00(this).edit(), A01(this).A01);
    }

    public final boolean A07() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A02(this);
        synchronized (this) {
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318509742962606L) && !A00(this).Ac7(A01(this).A00, false)) {
                A00(this).edit().putBoolean(A01(this).A00, true).commitImmediately();
                C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A01(), C1OD.A02, "armadillo_presence_setting_reset");
                if (c62112rgA00.isSampled()) {
                    c62112rgA00.A5N("current_active_status_setting", Boolean.valueOf(A00(this).Ac7(A01(this).A03, true)));
                    c62112rgA00.Beo();
                }
                A06(false);
            }
        }
        return A00(this).Ac7(A01(this).A03, !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318509742962606L));
    }
}

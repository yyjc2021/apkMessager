package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3iG */
/* loaded from: classes3.dex */
public final class C77233iG implements InterfaceC76493fQ {
    public final C0M4 A01 = new C271818c(16691);
    public final InterfaceC90234Iy A00 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);

    @NeverInline
    public C77233iG() {
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean BVX() {
        return ((C40691qE) this.A01.get()).A05("autoflex_new_res_optin");
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D7d() {
        return ((C40691qE) this.A01.get()).A05("carrier_signal_ping");
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D7e() {
        C1BN.A06(C18Q.A09());
        if (C18N.A1X(C1CO.A03(), 72341998183391361L)) {
            return true;
        }
        return ((C40691qE) this.A01.get()).A05("enable_timeout_detection");
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D7g(FbUserSession fbUserSession) {
        C0M4 c0m4 = this.A01;
        return ((C40691qE) c0m4.get()).A04(fbUserSession, "zero_balance_detection") || ((C40691qE) c0m4.get()).A04(fbUserSession, "enable_timeout_detection");
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D8a() {
        return ((C40691qE) this.A01.get()).A05(C18M.A00(327));
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D8b(FbUserSession fbUserSession) {
        return ((C40691qE) this.A01.get()).A05("new_res_expiration_notice");
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D8s() {
        C0M4 c0m4 = this.A01;
        return ((C40691qE) c0m4.get()).A05("freemium_models_fup_banner") && !((C40691qE) c0m4.get()).A05(C18M.A00(30));
    }
}

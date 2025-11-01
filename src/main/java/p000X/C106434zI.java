package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.4zI */
/* loaded from: classes4.dex */
public final class C106434zI implements InterfaceC93454Zf {
    public static final String __redex_internal_original_name = "UpdateAccountRecoveryIdConditionalWorkerInfo";
    public InterfaceC76673fl A00;
    public final C106444zJ A01;
    public final InterfaceC12750aj A02;
    public final InterfaceC12750aj A03 = new C63912uz(this, 0);

    public C106434zI(C45U c45u) {
        this.A00 = c45u.BBz();
        C106444zJ c106444zJ = (C106444zJ) AbstractC272018e.A09(null, 49228);
        C63912uz c63912uz = new C63912uz(this, 1);
        this.A01 = c106444zJ;
        this.A02 = c63912uz;
    }

    @Override // p000X.InterfaceC93454Zf
    public InterfaceC12750aj Afg() {
        return this.A03;
    }

    @Override // p000X.InterfaceC93454Zf
    public long AuI(FbUserSession fbUserSession) {
        return 86400000L;
    }

    @Override // p000X.InterfaceC93454Zf
    public C53582a8 B7b() {
        return AbstractC93734aB.A0P(252356926025912L);
    }

    @Override // p000X.InterfaceC93454Zf
    public C106134yn BAc(FbUserSession fbUserSession) {
        C106094yj c106094yj = new C106094yj();
        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
        C106094yj.A00(c106094yj, EnumC106204yu.A01);
        return c106094yj.A01();
    }

    @Override // p000X.InterfaceC93454Zf
    public AnonymousClass501 BL6() {
        return AnonymousClass501.INTERVAL;
    }

    @Override // p000X.InterfaceC93454Zf
    public boolean D7l(FbUserSession fbUserSession) {
        if (!AnonymousClass001.A1U(this.A02.get())) {
            return false;
        }
        C106444zJ c106444zJ = this.A01;
        return c106444zJ.A02.Atr(((C29051Hk) c106444zJ.A01.get()).A04(AbstractC28041Cc.A0B, "orca_registration/account_recovery_id_version"), -1) < 0;
    }

    @Override // p000X.InterfaceC93454Zf
    public String getFriendlyName() {
        return __redex_internal_original_name;
    }
}

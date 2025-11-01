package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4zW */
/* loaded from: classes4.dex */
public final class C106574zW implements InterfaceC93454Zf {
    public static final C106134yn A04;
    public static final String __redex_internal_original_name = "ProfileBadgeSwitchAccountSummaryLoggerConditionalWorkerInfo";
    public InterfaceC76673fl A00;
    public final C0M4 A02 = new C271818c(98432);
    public final C0M4 A01 = new C271818c(100111);
    public final InterfaceC12750aj A03 = new C187298rX(this, 19);

    static {
        C106094yj c106094yj = new C106094yj();
        C106094yj.A00(c106094yj, EnumC106204yu.A01);
        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
        A04 = c106094yj.A01();
    }

    @NeverInline
    public C106574zW(C45U c45u) {
        this.A00 = c45u.BBz();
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
        return AbstractC93734aB.A0P(1006295696494426L);
    }

    @Override // p000X.InterfaceC93454Zf
    public C106134yn BAc(FbUserSession fbUserSession) {
        return A04;
    }

    @Override // p000X.InterfaceC93454Zf
    public AnonymousClass501 BL6() {
        return AnonymousClass501.INTERVAL;
    }

    @Override // p000X.InterfaceC93454Zf
    public boolean D7l(FbUserSession fbUserSession) {
        this.A01.get();
        return C18N.A1X(C1CO.A0B(fbUserSession, 0), 36313995732721671L) && !((InterfaceC36412HRm) this.A02.get()).AX6().isEmpty();
    }

    @Override // p000X.InterfaceC93454Zf
    public String getFriendlyName() {
        return __redex_internal_original_name;
    }
}

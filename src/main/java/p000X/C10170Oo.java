package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.0Oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10170Oo implements InterfaceC93454Zf {
    public static final String __redex_internal_original_name = "PublicKeyDownloadConditionalWorkerInfo";
    public final C1Ae A00;
    public final C273418w A01;

    @Override // p000X.InterfaceC93454Zf
    public InterfaceC12750aj Afg() {
        return new C20760qU(this, 1);
    }

    @Override // p000X.InterfaceC93454Zf
    public long AuI(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A07()).AxI(36598232373072308L) * 60000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0XL A00() {
        return (C0XL) this.A01.A0L();
    }

    @Override // p000X.InterfaceC93454Zf
    public C53582a8 B7b() {
        return null;
    }

    @Override // p000X.InterfaceC93454Zf
    public C106134yn BAc(FbUserSession fbUserSession) {
        C106094yj c106094yj = new C106094yj();
        c106094yj.A05(EnumC106214yv.CONNECTED);
        c106094yj.A02(EnumC106114yl.BACKGROUND);
        c106094yj.A04(EnumC106204yu.A01);
        return c106094yj.A01();
    }

    @Override // p000X.InterfaceC93454Zf
    public AnonymousClass501 BL6() {
        return AnonymousClass501.STATE_CHANGE;
    }

    @Override // p000X.InterfaceC93454Zf
    public String getFriendlyName() {
        return __redex_internal_original_name;
    }

    public C10170Oo(C1Ae c1Ae) {
        this.A00 = c1Ae;
        this.A01 = C273318u.A03(c1Ae.A00().A00, 271);
    }

    @Override // p000X.InterfaceC93454Zf
    public boolean D7l(FbUserSession fbUserSession) {
        return true;
    }
}

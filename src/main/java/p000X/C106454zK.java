package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4zK */
/* loaded from: classes4.dex */
public final class C106454zK implements InterfaceC93454Zf {
    public static final String __redex_internal_original_name = "MessagingBlendedSearchScoreSyncWorkerInfo";
    public InterfaceC76673fl A00;
    public final InterfaceC12750aj A03 = new C187298rX(this, 14);
    public final C0M4 A01 = new C271818c(99369);
    public final C0M4 A02 = new C271818c(67888);

    @NeverInline
    public C106454zK(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    @Override // p000X.InterfaceC93454Zf
    public InterfaceC12750aj Afg() {
        return this.A03;
    }

    @Override // p000X.InterfaceC93454Zf
    public long AuI(FbUserSession fbUserSession) {
        return ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36591755562582020L);
    }

    @Override // p000X.InterfaceC93454Zf
    public C53582a8 B7b() {
        return AbstractC93734aB.A0P(802523197203077L);
    }

    @Override // p000X.InterfaceC93454Zf
    public C106134yn BAc(FbUserSession fbUserSession) {
        C106094yj c106094yj = new C106094yj();
        C106094yj.A00(c106094yj, EnumC106204yu.A01);
        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
        C106094yj.A00(c106094yj, EnumC106124ym.A01);
        c106094yj.A01.A00 = C0RG.A00;
        return c106094yj.A01();
    }

    @Override // p000X.InterfaceC93454Zf
    public AnonymousClass501 BL6() {
        return AnonymousClass501.INTERVAL;
    }

    @Override // p000X.InterfaceC93454Zf
    public boolean D7l(FbUserSession fbUserSession) {
        if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C35991gy) this.A02.get()).A01.A00.get())).Ac4(36315288517617264L) && ((C48248Mxu) this.A01.get()).A00() && !C19510oB.A09()) {
            return false;
        }
        return !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310280585740288L);
    }

    @Override // p000X.InterfaceC93454Zf
    public String getFriendlyName() {
        return __redex_internal_original_name;
    }
}

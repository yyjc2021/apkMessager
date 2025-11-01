package p000X;

import android.provider.Settings;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.4yt */
/* loaded from: classes4.dex */
public final class C106194yt implements InterfaceC93454Zf {
    public static final C106134yn A04;
    public static final String __redex_internal_original_name = "ClockSkewCheckConditionalWorkerInfo";
    public InterfaceC76673fl A00;
    public final C0M4 A01 = new C271918d((InterfaceC76673fl) null, 49239);
    public final C0M4 A02 = new C271818c(131141);
    public final InterfaceC12750aj A03 = new C187298rX(this, 52);

    static {
        C106094yj c106094yj = new C106094yj();
        C106094yj.A00(c106094yj, EnumC106204yu.A01);
        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
        A04 = c106094yj.A01();
    }

    public C106194yt(C45U c45u) {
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
        return null;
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
        return this.A02.get() == C02P.A0Q && Settings.Global.getInt(((C1068650b) this.A01.get()).A02, "auto_time", 0) == 0;
    }

    @Override // p000X.InterfaceC93454Zf
    public String getFriendlyName() {
        return __redex_internal_original_name;
    }
}

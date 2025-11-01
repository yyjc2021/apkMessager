package p000X;

import com.facebook.analytics.mobileconfigreliability.MobileConfigSampledAccessListenerImpl;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.4yr */
/* loaded from: classes4.dex */
public final class C106174yr implements InterfaceC93454Zf, InterfaceC162087iA {
    public static final String __redex_internal_original_name = "MobileConfigEmergencyPushConditionalWorker";
    public final C0M4 A00;
    public final Set A01 = C272118f.A02(96);

    @NeverInline
    public C106174yr() {
        AbstractC272018e.A00();
        this.A00 = new C271918d(99371);
    }

    @Override // p000X.InterfaceC93454Zf
    public InterfaceC12750aj Afg() {
        return new C44825L7h(this, 10);
    }

    @Override // p000X.InterfaceC93454Zf
    public long AuI(FbUserSession fbUserSession) {
        return 3600000L;
    }

    @Override // p000X.InterfaceC93454Zf
    public C53582a8 B7b() {
        return AbstractC93734aB.A0P(357833938572702L);
    }

    @Override // p000X.InterfaceC93454Zf
    public C106134yn BAc(FbUserSession fbUserSession) {
        C106094yj c106094yj = new C106094yj();
        C106094yj.A00(c106094yj, EnumC106204yu.A01);
        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
        return c106094yj.A01();
    }

    @Override // p000X.InterfaceC93454Zf
    public AnonymousClass501 BL6() {
        return AnonymousClass501.INTERVAL;
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        InterfaceC90144Im interfaceC90144ImAxm = ((C49Q) C272118f.A01(131086)).Axm();
        ((InterfaceC164287lt) this.A00.get()).D5t(interfaceC90144ImAxm, 2);
        interfaceC90144ImAxm.updateEmergencyPushConfigs();
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((MobileConfigSampledAccessListenerImpl) it.next()).A01(C0RG.A1O);
        }
        return true;
    }

    @Override // p000X.InterfaceC93454Zf
    public boolean D7l(FbUserSession fbUserSession) {
        return ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36311461701684450L);
    }

    @Override // p000X.InterfaceC93454Zf
    public String getFriendlyName() {
        return __redex_internal_original_name;
    }
}

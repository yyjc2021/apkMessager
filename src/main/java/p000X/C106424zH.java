package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4zH */
/* loaded from: classes4.dex */
public final class C106424zH implements InterfaceC93454Zf {
    public static final String __redex_internal_original_name = "ContactpointConsentsPrefetchConditionalWorkerInfo";
    public InterfaceC76673fl A00;
    public final InterfaceC12750aj A01 = new C187298rX(this, 11);

    @NeverInline
    public C106424zH(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    @Override // p000X.InterfaceC93454Zf
    public InterfaceC12750aj Afg() {
        return this.A01;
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
        C106094yj c106094yj = new C106094yj();
        C106094yj.A00(c106094yj, EnumC106114yl.FOREGROUND_OR_BACKGROUND);
        return c106094yj.A01();
    }

    @Override // p000X.InterfaceC93454Zf
    public AnonymousClass501 BL6() {
        return AnonymousClass501.INTERVAL;
    }

    @Override // p000X.InterfaceC93454Zf
    public boolean D7l(FbUserSession fbUserSession) {
        StringLocaleUtil.A00("enable_sim_api_consent_flow_fetch = %s", true);
        return true;
    }

    @Override // p000X.InterfaceC93454Zf
    public String getFriendlyName() {
        return __redex_internal_original_name;
    }
}

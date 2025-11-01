package p000X;

import android.app.Application;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.6hB */
/* loaded from: classes4.dex */
public final class C140176hB extends C94B implements InterfaceC184578mD {
    public C0X0 A00;

    @Override // p000X.C94B
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c181488gO, interfaceC22305AjS, c41681s6);
        Context applicationContext = c41681s6.A0C.getApplicationContext();
        C24750yX.A0K(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) applicationContext;
        C0X0 c0x0 = this.A00;
        C24750yX.A0G(application, 1);
        C9AF c9af = new C9AF(application);
        c9af.A02 = interfaceC22305AjS;
        c9af.A03 = c181488gO;
        c9af.A01 = interfaceC187048r6;
        c9af.A04 = interfaceC187018r0;
        c9af.A00 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C9K3 c9k3 = new C9K3();
        c9k3.A00 = fbUserSession;
        c9k3.A01 = c9af;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9k3;
    }

    @Override // p000X.InterfaceC184578mD
    public void CzK(C0X0 c0x0) {
        this.A00 = c0x0;
    }
}

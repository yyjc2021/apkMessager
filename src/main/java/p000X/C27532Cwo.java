package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Cwo */
/* loaded from: classes6.dex */
public final class C27532Cwo {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;
    public final AnonymousClass469 A03;

    public C27532Cwo() {
        Context contextA0D = C18N.A0D();
        this.A02 = contextA0D;
        this.A01 = C273318u.A01(contextA0D, 66026);
        this.A03 = (AnonymousClass469) C272118f.A01(16406);
        this.A00 = C273318u.A00(115506);
    }

    public final Object A00(FbUserSession fbUserSession, InterfaceC22254Aia interfaceC22254Aia, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C0PP c0ppA15 = AbstractC22357AkI.A15(interfaceC09350Kg);
        InterfaceC89604Fx interfaceC89604FxACR = CZo.A00().A01(str).A00(C209679yO.A00(this.A02, interfaceC22254Aia)).ACR();
        if (interfaceC89604FxACR instanceof AbstractC91064Mx) {
            C273418w.A0G(this.A00);
            ((AbstractC91064Mx) interfaceC89604FxACR).A08 = EnumC84823wx.A02;
        }
        C273418w.A0G(this.A01);
        C1E6.A0E(new C45184LWe(this, c0ppA15, 0), AbstractC93744aC.A0T(fbUserSession, interfaceC89604FxACR), this.A03);
        return c0ppA15.A00();
    }
}

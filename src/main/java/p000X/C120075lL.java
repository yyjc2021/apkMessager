package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.5lL */
/* loaded from: classes4.dex */
public final class C120075lL {
    public final C273418w A00;
    public final C1Ae A06;
    public final C273418w A01 = C273518x.A00(16414);
    public final C273418w A05 = C273518x.A00(16421);
    public final C273418w A04 = C273518x.A00(65733);
    public final C273418w A03 = C273518x.A00(65648);
    public final C273418w A02 = C273518x.A00(67732);

    public C120075lL(C1Ae c1Ae) {
        this.A06 = c1Ae;
        this.A00 = C273318u.A03(c1Ae.A00.A00, 131636);
    }

    public final void A00(U9R u9r) {
        if (AnonymousClass001.A1U(AbstractC93744aC.A0f(this.A06, 98344))) {
            if (u9r != null) {
                u9r.onFailure(AnonymousClass001.A0q("Page account cannot reload session cookies."));
            }
        } else {
            C54802cN c54802cN = new C54802cN(new HGH(0, new C48156Muq(((InterfaceC89084Dk) C273418w.A0D(this.A03)).Ax1().mAuthToken, ((C59362mL) C273418w.A0D(this.A02)).A02(), null, "cookie_loader", true), CallerContext.A0B("CookiesLoaderHelper"), this));
            C273418w.A0J(this.A05, new C56271RzN(u9r, 0), c54802cN);
            C273418w.A0E(this.A01).execute(c54802cN);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01() {
        boolean z;
        String str = ((InterfaceC89084Dk) this.A03.A00.get()).Ax1().mSessionCookiesString;
        if (str != null) {
            z = str.length() == 0;
        }
        return !z;
    }
}

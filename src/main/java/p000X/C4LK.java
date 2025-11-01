package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.inject.FbInjector;

/* renamed from: X.4LK */
/* loaded from: classes3.dex */
public final class C4LK {
    public final C273418w A00 = C273518x.A00(65572);
    public final C0K4 A01;
    public final Context A02;

    public C4LK() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = contextA00;
        this.A01 = AnonymousClass016.A00(C0RG.A0C, new C4MB(this, 12));
    }

    public final C22I A00(Uri uri) {
        C24750yX.A0G(uri, 1);
        C53970Qk7 c53970Qk7 = (C53970Qk7) this.A01.getValue();
        C22I c22i = new C22I();
        c53970Qk7.A00.A05(uri, new C66R(), C66S.A05, new C51045Oj7(uri, c22i, c53970Qk7));
        return c22i;
    }

    public final void A01(Uri uri, InterfaceC44264Ktl interfaceC44264Ktl) throws NumberFormatException {
        C53970Qk7 c53970Qk7 = (C53970Qk7) this.A01.getValue();
        c53970Qk7.A00.A05(uri, new C66R(), C66S.A05, new R57(this.A02, uri, interfaceC44264Ktl, c53970Qk7));
    }
}

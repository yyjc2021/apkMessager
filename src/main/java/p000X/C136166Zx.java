package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.6Zx */
/* loaded from: classes4.dex */
public final class C136166Zx {
    public final Context A00;
    public final C273418w A02;
    public final C273418w A03 = C273518x.A00(65723);
    public final C273418w A01 = C273518x.A00(16397);

    public C136166Zx() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A02 = C273518x.A00(16398);
    }

    public static final void A00(C136166Zx c136166Zx, String str, String str2) {
        C2R7 c2r7 = new C2R7(str);
        c2r7.A0E("app_id", str2);
        c2r7.A0E("content_source", "platform_app");
        C45070LNn.A00((C35291fi) C273418w.A0D(c136166Zx.A03)).A03(c2r7);
    }

    public static final void A01(C136166Zx c136166Zx, String str, String str2, String str3) {
        C2R7 c2r7 = new C2R7(str);
        c2r7.A0E("app_id", str2);
        c2r7.A0E("message_id", str3);
        C45070LNn.A00((C35291fi) C273418w.A0D(c136166Zx.A03)).A03(c2r7);
    }

    public final void A02(String str, String str2, String str3) {
        C1BN.A09();
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) C273418w.A0D(this.A01)).submit(new CallableC44824L7g(this, 4));
        C24750yX.A0C(listenableFutureSubmit);
        C273418w.A0J(this.A02, new C49923O4i(this, str, str2, str3), listenableFutureSubmit);
    }
}

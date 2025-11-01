package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.bloksasynccontroller.P2mBloksAsyncControllerXmaHandler;

/* renamed from: X.OBr */
/* loaded from: classes9.dex */
public final class RunnableC50079OBr implements Runnable {
    public static final String __redex_internal_original_name = "P2mBloksAsyncControllerXmaHandler$invoke$1";
    public final /* synthetic */ P2mBloksAsyncControllerXmaHandler A00;
    public final /* synthetic */ String A01;

    public RunnableC50079OBr(P2mBloksAsyncControllerXmaHandler p2mBloksAsyncControllerXmaHandler, String str) {
        this.A00 = p2mBloksAsyncControllerXmaHandler;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P2mBloksAsyncControllerXmaHandler p2mBloksAsyncControllerXmaHandler = this.A00;
        FbUserSession fbUserSession = p2mBloksAsyncControllerXmaHandler.A02;
        String str = this.A01;
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = p2mBloksAsyncControllerXmaHandler.A01;
        if (dialogInterfaceC37358HogA0L == null) {
            HT8 ht8 = new HT8(p2mBloksAsyncControllerXmaHandler.A00);
            ht8.A0K(false);
            ht8.A0J(str);
            dialogInterfaceC37358HogA0L = ht8.A0L();
            p2mBloksAsyncControllerXmaHandler.A01 = dialogInterfaceC37358HogA0L;
        }
        if (dialogInterfaceC37358HogA0L != null) {
            try {
                dialogInterfaceC37358HogA0L.show();
            } catch (Exception e) {
                Object objA0D = C273418w.A0D(p2mBloksAsyncControllerXmaHandler.A03);
                String strA00 = AbstractC165597oP.A00(772);
                C24750yX.A0G(fbUserSession, 0);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "user_click_p2mxma_atomic");
                if (c62112rgA0A.isSampled()) {
                    C45092LOj c45092LOj = new C45092LOj();
                    AbstractC44810L6p.A1B(c45092LOj, objA0D.toString());
                    c45092LOj.A07("target_name", strA00);
                    c45092LOj.A06("invoice_id", C18O.A0Z());
                    c45092LOj.A07("target_url", "");
                    c45092LOj.A07("target_url_base", "");
                    c45092LOj.A07("target_url_subpath", "");
                    AbstractC93734aB.A1L(c62112rgA0A, AbstractC104534v3.A01());
                    AbstractC22363AkO.A15(EnumC56835SXy.A0L, c45092LOj, c62112rgA0A);
                    String message = e.getMessage();
                    c62112rgA0A.A7f("error_message", message != null ? message : "");
                    c62112rgA0A.A7f("error_stacktrace", AbstractC22810u3.A00(e));
                    c62112rgA0A.Beo();
                }
            }
        }
    }
}

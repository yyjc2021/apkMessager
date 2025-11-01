package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9wn */
/* loaded from: classes5.dex */
public final class C209089wn {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final void A00(View view, C209089wn c209089wn, MigColorScheme migColorScheme) {
        try {
            ((C93834aM) C273418w.A0D(c209089wn.A02)).A03(view, migColorScheme, C18N.A0t(view.getContext(), 2132023214));
        } catch (IllegalArgumentException e) {
            C273418w.A06(c209089wn.A03).softReport("SharedStackCtaHandler", "Failed to show CTA error snackbar", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnonymousClass834 A01(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, InterfaceC22303AjQ interfaceC22303AjQ, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0, MigColorScheme migColorScheme, boolean z) {
        boolean z2;
        if (interfaceC22303AjQ == 0) {
            return null;
        }
        if (z) {
            z2 = C24750yX.areEqual(AbstractC165607oQ.A16((HT4) interfaceC22303AjQ), "xma_disabled_cta") ? false : true;
        }
        String strA0q = ((HT4) interfaceC22303AjQ).A0q();
        if (strA0q == null) {
            strA0q = "";
        }
        return new AnonymousClass834(null, C6GG.A02, null, new C21262AEr(fbUserSession, interfaceC22305AjS, interfaceC22303AjQ, c181488gO, interfaceC187018r0, this, migColorScheme), strA0q, null, null, z2);
    }
}

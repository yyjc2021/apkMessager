package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.DiZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28898DiZ implements Runnable {
    public static final String __redex_internal_original_name = "ChatSuggestionHelper$handleMenuItemClick$1$onSuccess$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C34820Gfu A02;
    public final /* synthetic */ C27553CxM A03;
    public final /* synthetic */ C26314CbN A04;
    public final /* synthetic */ Boolean A05;

    public RunnableC28898DiZ(Context context, FbUserSession fbUserSession, C34820Gfu c34820Gfu, C27553CxM c27553CxM, C26314CbN c26314CbN, Boolean bool) {
        this.A02 = c34820Gfu;
        this.A05 = bool;
        this.A03 = c27553CxM;
        this.A01 = fbUserSession;
        this.A04 = c26314CbN;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.DDQ();
        if (AbstractC22359AkK.A1Y(this.A05)) {
            this.A03.A01(this.A01);
            return;
        }
        C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(this.A00);
        c23061AwOA0b.A0M(2132020024);
        c23061AwOA0b.A05(2132020022);
        c23061AwOA0b.A0D(DCA.A00, 2132020023);
        c23061AwOA0b.A03();
    }
}

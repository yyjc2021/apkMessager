package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browsertonativesso.BrowserToNativeSSOTokens;
import java.util.concurrent.CancellationException;

/* renamed from: X.45I */
/* loaded from: classes3.dex */
public abstract class C45I implements C4AW {
    public volatile boolean A00;

    public void A02(Object obj) {
        C82723sa c82723sa = (C82723sa) this;
        BrowserToNativeSSOTokens browserToNativeSSOTokens = (BrowserToNativeSSOTokens) obj;
        if (browserToNativeSSOTokens == null) {
            C37931kS.A01(c82723sa.A00, c82723sa.A02);
            return;
        }
        C37931kS c37931kS = c82723sa.A02;
        C3LI.A00((C3LI) c37931kS.A05.get(), C18M.A00(1896), null);
        C83923vA c83923vA = (C83923vA) c37931kS.A06.get();
        String str = browserToNativeSSOTokens.plainTextToken;
        C48c c48cA0V = C18P.A0V(c83923vA.A01);
        c48cA0V.CkF(AbstractC37941kT.A09, str);
        c48cA0V.commit();
        FbUserSession fbUserSession = c82723sa.A01;
        Context context = c82723sa.A00;
        Integer num = c82723sa.A03;
        boolean z = c82723sa.A07;
        c37931kS.A04(context, fbUserSession, browserToNativeSSOTokens, num, c82723sa.A04, c82723sa.A05, 201, z, c82723sa.A06);
        C34820Gfu c34820Gfu = c37931kS.A00;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
    }

    public void A03(Throwable th) {
        if (!(this instanceof C82723sa)) {
            throw C0RU.createAndThrow();
        }
        C82723sa c82723sa = (C82723sa) this;
        C37931kS.A01(c82723sa.A00, c82723sa.A02);
    }

    public void A04(CancellationException cancellationException) {
    }

    @Override // p000X.C47S
    public boolean BWW() {
        return this.A00;
    }

    @Override // p000X.C4AW
    public void dispose() {
        this.A00 = true;
    }

    @Override // p000X.C4LW
    public final void onFailure(Throwable th) {
        if (this.A00) {
            return;
        }
        if (th instanceof CancellationException) {
            A04((CancellationException) th);
        } else {
            A03(th);
        }
    }

    @Override // p000X.C4LW
    public final void onSuccess(Object obj) {
        if (this.A00) {
            return;
        }
        A02(obj);
    }
}

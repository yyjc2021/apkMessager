package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.DgB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28750DgB implements Runnable {
    public static final String __redex_internal_original_name = "ActiveNowPrefetcher$startLoader$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;

    public RunnableC28750DgB(FbUserSession fbUserSession, Context context) {
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27559CxY c27559CxY = (C27559CxY) AbstractC29061Hl.A06(this.A01, 82997);
        Context context = this.A00;
        C43081up c43081upA10 = AbstractC93754aD.A10();
        c27559CxY.A03 = C0RG.A01;
        AbstractC22352AkD.A1W(c27559CxY.A06, null, new BT9(true, 123));
        c27559CxY.A04 = null;
        c27559CxY.A09 = true;
        c27559CxY.A0B = true;
        c27559CxY.A08 = true;
        C27559CxY.A00(context, c27559CxY, c43081upA10, (int) ((C34841eo) C273418w.A0D(c27559CxY.A01)).A02(c27559CxY.A00));
    }
}

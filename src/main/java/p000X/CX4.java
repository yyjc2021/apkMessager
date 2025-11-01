package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* loaded from: classes6.dex */
public final class CX4 {
    public FbUserSession A00;
    public CallerContext A01;
    public C2DT A02;
    public ExecutorService A03;

    public final SettableFuture A00(C37781kC c37781kC, Set set) {
        C24750yX.A0G(c37781kC, 1);
        HashMap mapA0w = AnonymousClass001.A0w();
        SettableFuture settableFutureA0f = C18N.A0f();
        ArrayList arrayListA1R = AnonymousClass177.A1R(set);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            SettableFuture settableFutureA0f2 = C18N.A0f();
            G40 g40 = new G40(this, c37781kC, settableFutureA0f2, str, mapA0w);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            C4AG c4agA09 = this.A02.A09(AbstractC22364AkP.A0J(uriA04), this.A01);
            c4agA09.DDv(new C31710ErB(2, c4agA09, this, g40), this.A03);
            arrayListA1R.add(settableFutureA0f2);
        }
        C1E6.A04(arrayListA1R).A00(new RunnableC28739Dg0(settableFutureA0f, mapA0w), this.A03);
        return settableFutureA0f;
    }
}

package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.MarkThreadFields;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class F5I extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public GQd A05;
    public C100914nU A06;
    public C100654n3 A07;
    public C34589Gc0 A08;
    public GQV A09;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C32394FEw c32394FEw = (C32394FEw) c34199GCc.A02;
        H3A h3a = (H3A) C32394FEw.A00(c32394FEw, 5);
        GQV gqv = this.A09;
        C4GG it = gqv.A02(h3a.threadKeys).iterator();
        while (it.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(it);
            C101144ns c101144nsA0g = ECF.A0g(this.A01);
            c101144nsA0g.A03.A0e(new MarkThreadFields(null, threadKeyA0m, -1L, -1L, -1L, -1L, false), c34199GCc.A00);
            C34589Gc0 c34589Gc0 = this.A08;
            C34589Gc0.A00(threadKeyA0m, c34589Gc0);
            c34589Gc0.A08.remove(threadKeyA0m);
        }
        List list = h3a.folders;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C4GG it3 = GQd.A00(this.A05, EnumC28011By.A00(AbstractC165607oQ.A1A(GQV.A04, it2.next())), null).A07.A01.iterator();
                while (it3.hasNext()) {
                    ThreadSummary threadSummaryA0M = C18N.A0M(it3);
                    C101144ns c101144nsA0g2 = ECF.A0g(this.A01);
                    ThreadKey threadKey = threadSummaryA0M.A0i;
                    c101144nsA0g2.A03.A0e(new MarkThreadFields(null, threadKey, -1L, -1L, -1L, -1L, false), c34199GCc.A00);
                    C34589Gc0 c34589Gc02 = this.A08;
                    C34589Gc0.A00(threadKey, c34589Gc02);
                    c34589Gc02.A08.remove(threadKey);
                }
            }
        }
        if (AbstractC35722Gzq.A0X(this.A02)) {
            AbstractC35722Gzq.A0U(this.A03, (ThreadKey) C18N.A0p(gqv.A02(h3a.threadKeys)), c32394FEw);
        }
    }
}

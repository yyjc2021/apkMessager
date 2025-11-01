package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class F6O extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C101144ns A0C;

    /* JADX WARN: Removed duplicated region for block: B:51:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle A0h(ThreadSummary threadSummary, HQI hqi, long j) {
        ThreadSummary threadSummary2;
        String str;
        Long lB16 = hqi.B16();
        if (lB16.toString().equals(((User) AbstractC93744aC.A0b(69404)).A17)) {
            ((C868542h) this.A09.get()).A00(this.A00, hqi.BIq().longValue());
        }
        C34682Gda c34682GdaA0N = ECJ.A0N(this.A0A);
        ThreadSummary threadSummaryA0q = threadSummary;
        User user = (User) AbstractC93744aC.A0b(69404);
        if (threadSummary != null && user != null && (str = user.A17) != null) {
            LinkedList linkedListA11 = C18N.A11();
            ImmutableList immutableList = threadSummary.A1B;
            boolean z = true;
            if (immutableList != null) {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
                    if (str.equals(C2NN.A00(threadParticipantA0j).f3830id)) {
                        z = false;
                    }
                    linkedListA11.add(threadParticipantA0j);
                }
                if (z) {
                    C2ME c2me = new C2ME();
                    C79113lz c79113lzA0l = ECF.A0l();
                    c79113lzA0l.A0A = C18N.A0a(str);
                    c79113lzA0l.A0E = null;
                    c79113lzA0l.A0D = null;
                    c79113lzA0l.A08 = user.A0X;
                    linkedListA11.add(ECI.A0Q(c79113lzA0l, c2me));
                }
                C2MQ c2mqA0n = ECF.A0n(threadSummary);
                c2mqA0n.A0D(ImmutableList.copyOf((Collection) linkedListA11));
                threadSummaryA0q = ECF.A0q(c2mqA0n);
            }
        }
        HR6 hr6B1m = hqi.B1m();
        Bundle bundleA03 = c34682GdaA0N.A03(c34682GdaA0N.A04(threadSummaryA0q, hr6B1m), threadSummaryA0q, hr6B1m, j);
        if (!lB16.toString().equals(((User) AbstractC93744aC.A0b(69404)).A17) && (threadSummary2 = ECJ.A0G(this.A01).A0F(threadSummary.A0i).A05) != null) {
            bundleA03.putParcelable("UPDATED_INBOX_THREAD", threadSummary2);
        }
        return bundleA03;
    }

    public void A0i(Bundle bundle, long j) {
        NewMessageResult newMessageResultA0a = ECG.A0a(bundle);
        if (newMessageResultA0a != null) {
            this.A0C.A0B(newMessageResultA0a, j);
            C34589Gc0 c34589Gc0 = (C34589Gc0) this.A04.get();
            ThreadKey threadKey = newMessageResultA0a.A01.A0V;
            C34589Gc0.A00(threadKey, c34589Gc0);
            ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "UPDATED_INBOX_THREAD");
            if (threadSummaryA0o != null) {
                this.A0C.A03.A0c(threadSummaryA0o);
                AbstractC35722Gzq.A0V(this.A04, threadSummaryA0o);
            }
            ImmutableList immutableListA01 = ((C30293EGx) this.A08.get()).A01(this.A00, ImmutableList.m411of((Object) threadKey));
            if (C0DB.A00(immutableListA01)) {
                AbstractC35722Gzq.A0W(this.A06, this, immutableListA01);
            }
        }
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        A0i(bundle, c34199GCc.A00);
    }
}

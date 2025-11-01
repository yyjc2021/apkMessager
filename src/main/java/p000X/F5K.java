package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.DeleteMessagesParams;
import com.facebook.messaging.service.model.DeleteMessagesResult;
import com.google.common.collect.ImmutableSet;
import java.util.List;

/* loaded from: classes7.dex */
public final class F5K extends AbstractC35722Gzq {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C100654n3 A03;
    public C868742j A04;
    public C34589Gc0 A05;
    public GQV A06;

    public Bundle A0g(ThreadKey threadKey, List list, long j, boolean z) throws Throwable {
        ThreadSummary threadSummary;
        ((C34684Gdc) this.A02.get()).A04(threadKey, list);
        DeleteMessagesResult deleteMessagesResultA0N = this.A03.A0N(new DeleteMessagesParams(threadKey, ImmutableSet.A08(list), C0RG.A01), j, z, false);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("deleteMessagesResult", deleteMessagesResultA0N);
        ThreadSummary threadSummary2 = deleteMessagesResultA0N.A01;
        if (threadSummary2 != null) {
            bundleA0G.putParcelable("threadSummary", threadSummary2);
        }
        ThreadKey threadKey2 = deleteMessagesResultA0N.A00;
        if (threadKey2 != null && threadKey2.A1Q() && (threadSummary = ECJ.A0G(this.A01).A0F(threadKey2).A05) != null) {
            bundleA0G.putParcelable("updatedInboxThreadForMontage", threadSummary);
        }
        return bundleA0G;
    }

    public void A0h(Bundle bundle) {
        DeleteMessagesResult deleteMessagesResult = (DeleteMessagesResult) bundle.getParcelable("deleteMessagesResult");
        if (deleteMessagesResult != null) {
            ECF.A0g(this.A00).A02(EnumC28011By.A0M, deleteMessagesResult);
            this.A05.A04(deleteMessagesResult);
            ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "updatedInboxThreadForMontage");
            if (threadSummaryA0o != null) {
                ECK.A1T(this.A00, threadSummaryA0o);
                C34589Gc0.A00(threadSummaryA0o.A0i, this.A05);
            }
        }
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        A0h(bundle);
    }
}

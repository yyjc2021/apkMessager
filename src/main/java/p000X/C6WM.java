package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6WM */
/* loaded from: classes4.dex */
public final class C6WM extends AbstractC1518678r {
    public ThreadSummary A00;
    public InterfaceC76673fl A01;
    public final C0M4 A02 = new C271918d((InterfaceC76673fl) null, 65746);

    public C6WM(C45U c45u) {
        this.A01 = c45u.BBz();
    }

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025207;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "CREATE_INVOICE";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        if (this.A00 != null) {
            C6WD c6wd = (C6WD) this.A02.get();
            ThreadSummary threadSummary = this.A00;
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0G(threadKey, 1);
            ((NFC) C273418w.A0D(c6wd.A00)).A02(threadKey, threadSummary, "marketplace_banner", ECE.A00(366), "INVOICE_BUTTON");
        }
    }
}

package p000X;

import com.facebook.messaging.integrity.frx.selectmessages.ReviewSelectedMessagesFragment;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gll */
/* loaded from: classes7.dex */
public final class C35171Gll implements HP8 {
    public final /* synthetic */ F0g A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ ThreadSummary A02;

    public C35171Gll(F0g f0g, ThreadKey threadKey, ThreadSummary threadSummary) {
        this.A00 = f0g;
        this.A01 = threadKey;
        this.A02 = threadSummary;
    }

    @Override // p000X.HP8
    public void CCL() {
        C18960nH.A0G("ReviewSelectedMessagesPresenter", "message load failed");
        F0g f0g = this.A00;
        if (((EDI) f0g).A00 != null) {
            ((ReviewSelectedMessagesFragment) f0g.A04()).A1S();
        }
    }

    @Override // p000X.HP8
    public void CCj(MessagesCollection messagesCollection) {
        F0g f0g = this.A00;
        ArrayList arrayList = f0g.A08;
        if (((EDI) f0g).A00 == null || arrayList == null) {
            return;
        }
        ThreadKey threadKey = this.A01;
        C32881Fdv c32881Fdv = new C32881Fdv();
        c32881Fdv.A01 = threadKey;
        c32881Fdv.A02 = arrayList;
        c32881Fdv.A00 = messagesCollection;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        f0g.A03 = c32881Fdv;
        ((ReviewSelectedMessagesFragment) f0g.A04()).A1T(c32881Fdv.A00(), this.A02, false);
    }
}

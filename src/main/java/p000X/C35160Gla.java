package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.integrity.frx.selectmessages.ReviewSelectedMessagesFragment;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Gla, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35160Gla implements HP4 {
    public final /* synthetic */ F0g A00;
    public final /* synthetic */ MessagesCollection A01;
    public final /* synthetic */ ThreadSummary A02;

    public C35160Gla(F0g f0g, MessagesCollection messagesCollection, ThreadSummary threadSummary) {
        this.A00 = f0g;
        this.A01 = messagesCollection;
        this.A02 = threadSummary;
    }

    @Override // p000X.HP4
    public void CXp(FeedbackSubmissionResult feedbackSubmissionResult) {
        C0X0 c0x0;
        F0g f0g = this.A00;
        if (((EDI) f0g).A00 != null && (c0x0 = ((Fragment) f0g.A04()).mFragmentManager) != null) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(c0x0.A0U.A0B());
            C0A7 c0a7A0F = ECF.A0F(c0x0);
            Iterator it = arrayListA0v.iterator();
            while (it.hasNext()) {
                c0a7A0F.A0L((Fragment) it.next());
            }
            c0a7A0F.A06();
        }
        C34122G7y c34122G7y = f0g.A04;
        if (c34122G7y != null) {
            c34122G7y.A00(feedbackSubmissionResult);
        }
    }

    @Override // p000X.HP4
    public void onFailure(Throwable th) {
        F0g f0g = this.A00;
        if (((EDI) f0g).A00 != null) {
            ((ReviewSelectedMessagesFragment) f0g.A04()).A1T(this.A01, this.A02, false);
            ReviewSelectedMessagesFragment reviewSelectedMessagesFragment = (ReviewSelectedMessagesFragment) f0g.A04();
            C34203GCg c34203GCg = (C34203GCg) AbstractC165617oR.A0l(reviewSelectedMessagesFragment, 100133);
            if (reviewSelectedMessagesFragment.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C34203GCg.A00(reviewSelectedMessagesFragment.getContext(), GUS.A00(reviewSelectedMessagesFragment, 41), null, c34203GCg, 2132026241);
        }
    }
}

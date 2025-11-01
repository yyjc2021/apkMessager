package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Glm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35172Glm implements HP8 {

    /* renamed from: $t */
    public final int f1867$t;
    public final Object A00;
    public final Object A01;

    public C35172Glm(Object obj, Object obj2, int i) {
        this.f1867$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.HP8
    public void CCL() {
        if (this.f1867$t == 0) {
            ((HP8) this.A00).CCL();
        } else {
            C18960nH.A0G("SelectMessagesPresenter", "message load failed");
            F0h.A00((F0h) this.A01);
        }
    }

    @Override // p000X.HP8
    public void CCj(MessagesCollection messagesCollection) {
        if (this.f1867$t == 0) {
            ImmutableList immutableList = messagesCollection.A01;
            if (immutableList.size() <= 0) {
                ((HP8) this.A00).CCL();
                return;
            }
            C32902FeP c32902FeP = (C32902FeP) this.A01;
            c32902FeP.A03 = AbstractC93734aB.A0i(immutableList, 0).A1f;
            c32902FeP.A00 = immutableList.size();
            c32902FeP.A02 = messagesCollection;
            ((HP8) this.A00).CCj(messagesCollection);
            return;
        }
        F0h f0h = (F0h) this.A01;
        ThreadSummary threadSummary = f0h.A06;
        if (threadSummary == null) {
            F0h.A00(f0h);
            return;
        }
        AbstractC272018e.A05(100173);
        f0h.A03 = new C209109wp((Context) AbstractC272018e.A05(66026), (FbUserSession) this.A00, messagesCollection, threadSummary);
        if (messagesCollection.A01.isEmpty()) {
            return;
        }
        AbstractC272018e.A05(67131);
        f0h.A0B = C18N.A1X(C1CO.A08(), 36312084472664493L);
        F0h.A01(f0h, true);
    }
}

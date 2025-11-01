package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;

/* renamed from: X.Dff, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28718Dff implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingJoinChannelHandler$joinChannel$3";
    public final /* synthetic */ C23949BSm A00;
    public final /* synthetic */ C27361CtQ A01;

    public RunnableC28718Dff(C23949BSm c23949BSm, C27361CtQ c27361CtQ) {
        this.A01 = c27361CtQ;
        this.A00 = c23949BSm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27361CtQ c27361CtQ = this.A01;
        C23949BSm c23949BSm = this.A00;
        synchronized (c27361CtQ) {
            if (C24750yX.areEqual(c23949BSm, c27361CtQ.A07)) {
                C22G c22gA0G = AbstractC22357AkI.A0G(c27361CtQ.A02);
                MutableLiveData mutableLiveData = c27361CtQ.A00;
                C27341Ct0 c27341Ct0 = new C27341Ct0();
                c27341Ct0.A06 = false;
                c27341Ct0.A05 = true;
                c27341Ct0.A02 = "join_timeout";
                c22gA0G.A00(mutableLiveData, new CommunityMessagingThreadSummary(c27341Ct0));
                C27361CtQ.A00(c27361CtQ);
            }
        }
    }
}

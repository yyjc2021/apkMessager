package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gbb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34564Gbb implements Observer {
    public final /* synthetic */ LiveData A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ CommunityMessagingNotification A02;
    public final /* synthetic */ C27757D2s A03;
    public final /* synthetic */ GBN A04;
    public final /* synthetic */ C0BN A05;
    public final /* synthetic */ C03G A06;

    public C34564Gbb(LiveData liveData, FbUserSession fbUserSession, CommunityMessagingNotification communityMessagingNotification, C27757D2s c27757D2s, GBN gbn, C0BN c0bn, C03G c03g) {
        this.A00 = liveData;
        this.A06 = c03g;
        this.A05 = c0bn;
        this.A02 = communityMessagingNotification;
        this.A03 = c27757D2s;
        this.A01 = fbUserSession;
        this.A04 = gbn;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
        C24750yX.A0G(threadSummaryDataModel, 0);
        this.A00.removeObserver(this);
        ThreadSummary threadSummary = threadSummaryDataModel.A00;
        if (threadSummary != null) {
            if (!threadSummary.A2W) {
                this.A06.element = "thread_not_joined";
                this.A05.element = true;
            } else if (!threadSummary.B2U().A02() || threadSummary.B2T() == 4) {
                this.A05.element = true;
                this.A06.element = "thread_muted";
            }
        }
        C27757D2s.A00(this.A02, this.A03, this.A04, (String) this.A06.element, this.A05.element);
    }
}

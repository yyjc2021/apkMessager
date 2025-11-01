package p000X;

import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;

/* renamed from: X.DfY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28711DfY implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingReceiver$handleSurveyResponse$1";
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ CommunityMessagingNotification A01;

    public RunnableC28711DfY(C273418w c273418w, CommunityMessagingNotification communityMessagingNotification) {
        this.A01 = communityMessagingNotification;
        this.A00 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CommunityMessagingNotification communityMessagingNotification = this.A01;
        communityMessagingNotification.A00 = AbstractC26330Cbh.A00(communityMessagingNotification.A0F(), true);
        ((C45E) C273418w.A0D(this.A00)).BmB(communityMessagingNotification);
    }
}

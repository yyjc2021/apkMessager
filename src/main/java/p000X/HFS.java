package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class HFS implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingNotificationSuppressionChecker$checkForThreadStatus$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CommunityMessagingNotification A01;
    public final /* synthetic */ C27757D2s A02;
    public final /* synthetic */ GBN A03;
    public final /* synthetic */ E9N A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ C0BN A06;
    public final /* synthetic */ C03G A07;

    public HFS(FbUserSession fbUserSession, CommunityMessagingNotification communityMessagingNotification, C27757D2s c27757D2s, GBN gbn, E9N e9n, ThreadKey threadKey, C0BN c0bn, C03G c03g) {
        this.A04 = e9n;
        this.A05 = threadKey;
        this.A07 = c03g;
        this.A06 = c0bn;
        this.A01 = communityMessagingNotification;
        this.A02 = c27757D2s;
        this.A00 = fbUserSession;
        this.A03 = gbn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiveData liveDataAU7 = this.A04.AU7(this.A05);
        C03G c03g = this.A07;
        C0BN c0bn = this.A06;
        liveDataAU7.observeForever(new C34564Gbb(liveDataAU7, this.A00, this.A01, this.A02, this.A03, c0bn, c03g));
    }
}

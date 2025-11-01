package p000X;

import android.content.Intent;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class H5O implements C4H4 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C0M4 A01;
    public final /* synthetic */ C0M4 A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ C48332Ba A04;
    public final /* synthetic */ User A05;
    public final /* synthetic */ C34225GDi A06;
    public final /* synthetic */ Boolean A07;

    public H5O(FbUserSession fbUserSession, C0M4 c0m4, C0M4 c0m42, ThreadSummary threadSummary, C48332Ba c48332Ba, User user, C34225GDi c34225GDi, Boolean bool) {
        this.A03 = threadSummary;
        this.A01 = c0m4;
        this.A00 = fbUserSession;
        this.A02 = c0m42;
        this.A05 = user;
        this.A04 = c48332Ba;
        this.A07 = bool;
        this.A06 = c34225GDi;
    }

    @Override // p000X.C4H4
    public void C0a(AbstractC48312Ay abstractC48312Ay) {
        boolean zA1X;
        User userA00 = this.A04.A00(this.A05.A0n);
        if (userA00 == null || (zA1X = AbstractC93744aC.A1X(userA00.A02(), C2MA.NOT_BLOCKED)) == this.A07.booleanValue()) {
            return;
        }
        C34225GDi c34225GDi = this.A06;
        c34225GDi.A03(userA00.A17, "profile_in_messenger_thread_action");
        c34225GDi.A02 = "block_user_success";
        c34225GDi.A02("is_blocked", String.valueOf(zA1X));
        c34225GDi.A01();
    }

    @Override // p000X.C4H4
    public void C0d(AbstractC48312Ay abstractC48312Ay) throws NumberFormatException {
        ThreadSummary threadSummary = this.A03;
        if (C2TH.A08(threadSummary)) {
            this.A01.get();
            FbUserSession fbUserSession = this.A00;
            Long lA12 = AbstractC165607oQ.A12(threadSummary.A0i);
            boolean zA09 = ((C113355Tl) this.A02.get()).A09(threadSummary);
            long j = Long.parseLong(this.A05.A17);
            C24750yX.A0G(fbUserSession, 0);
            C30185ECc.A06(fbUserSession, lA12, 9, j, zA09);
        }
    }

    @Override // p000X.C4H4
    public void CaY(MotionEvent motionEvent) {
    }

    @Override // p000X.C4H4
    public void onActivityResult(int i, int i2, Intent intent) {
    }
}

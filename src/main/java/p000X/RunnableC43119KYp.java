package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.intent.SendFriendRequestIntentHandler;

/* renamed from: X.KYp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43119KYp implements Runnable {
    public static final String __redex_internal_original_name = "SendFriendRequestIntentHandler$sendFriendRequest$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ SendFriendRequestIntentHandler A03;
    public final /* synthetic */ boolean A04;

    public RunnableC43119KYp(FbUserSession fbUserSession, C41681s6 c41681s6, SendFriendRequestIntentHandler sendFriendRequestIntentHandler, long j, boolean z) {
        this.A03 = sendFriendRequestIntentHandler;
        this.A01 = fbUserSession;
        this.A02 = c41681s6;
        this.A00 = j;
        this.A04 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSession fbUserSession = this.A01;
        C41681s6 c41681s6 = this.A02;
        long j = this.A00;
        boolean z = this.A04;
        String strA0P = c41681s6.A0P(z ? 2132022893 : 2132022892);
        C24750yX.A0F(strA0P);
        I10 i10 = new I10(c41681s6);
        i10.A04.A02 = strA0P;
        if (z) {
            I0W i0w = new I0W(c41681s6);
            i0w.A0s(c41681s6.A0P(2132019767));
            ((I16) i0w).A04 = c41681s6.A0P(2132019767);
            ((I16) i0w).A03 = AbstractC165607oQ.A0b(new C29705Dwy(j, fbUserSession, 4));
            i10.A03 = AbstractC40387JCe.A00(i0w);
        }
        C41693Jlu c41693Jlu = new C41693Jlu(c41681s6);
        c41693Jlu.A00 = i10;
        C41693Jlu.A00(c41693Jlu, AbstractC76793hO.A00(342));
    }
}

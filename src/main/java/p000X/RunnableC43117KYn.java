package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.friending.intent.AddFriendInSmallGroupRequestIntentHandler;

/* renamed from: X.KYn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43117KYn implements Runnable {
    public static final String __redex_internal_original_name = "AddFriendInSmallGroupRequestIntentHandler$sendFriendRequest$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ AddFriendInSmallGroupRequestIntentHandler A03;
    public final /* synthetic */ boolean A04;

    public RunnableC43117KYn(Context context, FbUserSession fbUserSession, AddFriendInSmallGroupRequestIntentHandler addFriendInSmallGroupRequestIntentHandler, long j, boolean z) {
        this.A03 = addFriendInSmallGroupRequestIntentHandler;
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A00 = j;
        this.A04 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AddFriendInSmallGroupRequestIntentHandler addFriendInSmallGroupRequestIntentHandler = this.A03;
        FbUserSession fbUserSession = this.A02;
        Context context = this.A01;
        long j = this.A00;
        boolean z = this.A04;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        String strA0P = c41681s6A0L.A0P(z ? 2132022893 : 2132022892);
        C24750yX.A0F(strA0P);
        I10 i10 = new I10(c41681s6A0L);
        i10.A04.A02 = strA0P;
        String strA0P2 = c41681s6A0L.A0P(2132034626);
        I10 i102 = new I10(c41681s6A0L);
        i102.A04.A02 = strA0P2;
        C41693Jlu c41693Jlu = new C41693Jlu(c41681s6A0L);
        c41693Jlu.A00 = i102;
        String strA00 = AbstractC76793hO.A00(256);
        C40289J8k c40289J8kA01 = c41693Jlu.A01(CallerContext.A0B(strA00));
        if (z) {
            I0W i0w = new I0W(c41681s6A0L);
            i0w.A0s(c41681s6A0L.A0P(2132019767));
            ((I16) i0w).A04 = c41681s6A0L.A0P(2132019767);
            ((I16) i0w).A03 = AbstractC165607oQ.A0b(new C43784Kl6(c40289J8kA01, addFriendInSmallGroupRequestIntentHandler, c03gA0x, fbUserSession, context, j));
            i10.A03 = AbstractC40387JCe.A00(i0w);
        }
        C41693Jlu c41693Jlu2 = new C41693Jlu(c41681s6A0L);
        c41693Jlu2.A00 = i10;
        C40289J8k c40289J8kA012 = c41693Jlu2.A01(CallerContext.A0B(strA00));
        c03gA0x.element = c40289J8kA012;
        c40289J8kA012.A01();
    }
}

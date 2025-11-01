package p000X;

import android.content.Context;
import com.facebook.friending.messenger.MessengerQPMoreDetailsActivity;

/* renamed from: X.KXo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43092KXo implements Runnable {
    public static final String __redex_internal_original_name = "MessengerQPMoreDetailsActivity$deleteFriendRequest$1$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MessengerQPMoreDetailsActivity A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ boolean A03;

    public RunnableC43092KXo(Context context, MessengerQPMoreDetailsActivity messengerQPMoreDetailsActivity, C41681s6 c41681s6, boolean z) {
        this.A01 = messengerQPMoreDetailsActivity;
        this.A02 = c41681s6;
        this.A03 = z;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41681s6 c41681s6 = this.A02;
        String strA0v = AbstractC22353AkE.A0v(this.A00, this.A03 ? 2132031616 : 2132031615);
        C24750yX.A0I(c41681s6, strA0v);
        I10 i10 = new I10(c41681s6);
        i10.A04.A02 = strA0v;
        C41693Jlu c41693Jlu = new C41693Jlu(c41681s6);
        c41693Jlu.A00 = i10;
        C41693Jlu.A00(c41693Jlu, "MessengerQPMoreDetailsActivity");
    }
}

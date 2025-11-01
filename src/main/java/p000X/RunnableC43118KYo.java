package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.intent.DeleteFriendRequestIntentHandler;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.KYo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43118KYo implements Runnable {
    public static final String __redex_internal_original_name = "DeleteFriendRequestIntentHandler$deleteFriendRequest$1$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ DeleteFriendRequestIntentHandler A03;
    public final /* synthetic */ boolean A04;

    @NeverInline
    public RunnableC43118KYo(Context context, FbUserSession fbUserSession, C41681s6 c41681s6, DeleteFriendRequestIntentHandler deleteFriendRequestIntentHandler, boolean z) {
        this.A03 = deleteFriendRequestIntentHandler;
        this.A01 = fbUserSession;
        this.A02 = c41681s6;
        this.A04 = z;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41693Jlu.A00(AbstractC42040JuP.A07(this.A02, AbstractC22353AkE.A0v(this.A00, this.A04 ? 2132031616 : 2132031615)), AbstractC76793hO.A00(276));
    }
}

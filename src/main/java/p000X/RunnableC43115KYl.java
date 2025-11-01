package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.intent.AcceptFriendInSmallGroupRequestIntentHandler;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.KYl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43115KYl implements Runnable {
    public static final String __redex_internal_original_name = "AcceptFriendInSmallGroupRequestIntentHandler$acceptFriendRequest$1$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ AcceptFriendInSmallGroupRequestIntentHandler A03;
    public final /* synthetic */ boolean A04;

    @NeverInline
    public RunnableC43115KYl(Context context, FbUserSession fbUserSession, C41681s6 c41681s6, AcceptFriendInSmallGroupRequestIntentHandler acceptFriendInSmallGroupRequestIntentHandler, boolean z) {
        this.A03 = acceptFriendInSmallGroupRequestIntentHandler;
        this.A01 = fbUserSession;
        this.A02 = c41681s6;
        this.A04 = z;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41693Jlu.A00(AbstractC42040JuP.A07(this.A02, AbstractC22353AkE.A0v(this.A00, this.A04 ? 2132017751 : 2132017746)), AbstractC76793hO.A00(254));
    }
}

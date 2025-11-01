package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.intent.AddFriendInSmallGroupRequestIntentHandler;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kl6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43784Kl6 extends C0RQ implements Function1 {
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43784Kl6(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, long j) {
        super(1);
        this.A01 = obj;
        this.A05 = obj2;
        this.A00 = j;
        this.A04 = obj3;
        this.A03 = obj4;
        this.A02 = obj5;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C40289J8k c40289J8k = (C40289J8k) ((C03G) this.A04).element;
        if (c40289J8k != null) {
            c40289J8k.A00();
        }
        AddFriendInSmallGroupRequestIntentHandler addFriendInSmallGroupRequestIntentHandler = (AddFriendInSmallGroupRequestIntentHandler) this.A05;
        FbUserSession fbUserSession = (FbUserSession) this.A03;
        long j = this.A00;
        AbstractC272018e.A05(82507);
        DAB.A01(fbUserSession, null, addFriendInSmallGroupRequestIntentHandler.A00, j);
        ((C40289J8k) this.A01).A01();
        return C0Es.A00;
    }
}

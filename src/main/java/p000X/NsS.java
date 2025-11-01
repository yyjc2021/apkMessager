package p000X;

import com.facebook.loadgeneratorproxy.mca.MailboxLoadGeneratorProxyJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes9.dex */
public final class NsS implements MailboxCallback {

    /* renamed from: $t */
    public final int f2926$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;
    public final boolean A06;

    public NsS(Object obj, Object obj2, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        this.f2926$t = i4;
        this.A03 = obj;
        this.A04 = obj2;
        this.A01 = i;
        this.A02 = i2;
        this.A00 = i3;
        this.A05 = z;
        this.A06 = z2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f2926$t == 0) {
            MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A04, AbstractC165617oR.A0R(), 0, 0, ECE.A00(113), "TrendingCommunityChannels", L7S.A00(this, 8));
            return;
        }
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C46262LvE.A00, 2);
        NotificationScope notificationScopeA01 = accountSession.getSessionedNotificationCenterCallbackManager().A01(new C49662Nsw(this, 0), strA1G, 1);
        ECF.A1U(notificationScopeA01, this.A04, strA1G);
        MailboxLoadGeneratorProxyJNI.dispatchVIIIOOOZZZ(1, this.A02, this.A00, this.A01, accountSession, "Burner receive", notificationScopeA01, this.A05, false, this.A06);
    }
}

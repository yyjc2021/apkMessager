package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes11.dex */
public final class S1P implements MailboxCallback {

    /* renamed from: $t */
    public final int f3305$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public S1P(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f3305$t = i;
        this.A01 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        PrivacyContext privacyContext;
        String str;
        String str2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3305$t) {
            case 0:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C183378k1.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 24);
                privacyContext = null;
                str = "MCAMailboxBMOPBuyerViewFeatureCapabilities";
                str2 = "FetchBMOPBuyerViewFeatureCapabilities";
                break;
            case 1:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, "MCAMailboxInThreadBanner", "InThreadBannerCta", C56231Ryf.A00(this, 146));
                return;
            default:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C122585pq.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 27);
                privacyContext = null;
                str = "MCAMailboxMessageRequest";
                str2 = "OptimisticAcceptMessageRequest";
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, notificationScopeA0Z, privacyContext, str, str2, dbConnectionResolutionCallbackA00);
    }
}

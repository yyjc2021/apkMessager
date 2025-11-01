package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Th5 */
/* loaded from: classes11.dex */
public final class C59032Th5 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3389$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    @NeverInline
    public C59032Th5(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3389$t = i2;
        this.A01 = obj;
        this.A04 = obj2;
        this.A02 = obj3;
        this.A03 = obj4;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        C56229Ryd c56229RydA00;
        String str;
        String str2;
        int i;
        int i2;
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl2;
        int i3;
        boolean z;
        PrivacyContext privacyContext;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String strA00;
        String str3;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3389$t) {
            case 0:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C2XJ.A00, mailbox, this.A04);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A03;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 102);
                strA00 = AbstractC36434HSp.A00(35);
                str3 = "UpdateContactSharingAudience";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, z, i3, 1, notificationScopeA0Z, privacyContext, strA00, str3, dbConnectionResolutionCallbackA00);
                return;
            case 1:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                objA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 53);
                str = "MCAMailboxOrca";
                str2 = "OrcaGroupThreadNameLookup";
                i = 0;
                L7B l7b = C37771kB.A00;
                i2 = 0;
                break;
            case 2:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                PrivacyContext privacyContext2 = (PrivacyContext) this.A03;
                C56229Ryd c56229RydA002 = C56229Ryd.A00(this, 90);
                L7B l7b2 = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl3, false, 0, 1, null, privacyContext2, "MCAMailboxSearch", "DismissPYMKResults", c56229RydA002);
                return;
            case 3:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                objA0R = false;
                c56229RydA00 = C56229Ryd.A00(this, 116);
                str = "MCAMailboxShim";
                str2 = "SHIMTransportHybridThreadUpdateLockedSetting";
                i2 = 1;
                L7B l7b3 = C112715Pz.A00;
                break;
            default:
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C476027o.A00, mailbox, this.A03);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                i3 = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 133);
                privacyContext = null;
                strA00 = "MCAMailboxStatus";
                str3 = "RichStatusOptimisticallyUpdateCustomAudience";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, z, i3, 1, notificationScopeA0Z, privacyContext, strA00, str3, dbConnectionResolutionCallbackA00);
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c56229RydA00);
    }
}

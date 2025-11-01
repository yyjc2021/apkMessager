package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;

/* renamed from: X.DTf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28285DTf implements MailboxCallback {

    /* renamed from: $t */
    public final int f1348$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public C28285DTf(int i, int i2, Object obj, Object obj2) {
        this.f1348$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Executor executor;
        Runnable runnableC28619Ddu;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object objA0R;
        C22420AlK c22420AlKA01;
        String str;
        String str2;
        int i2;
        switch (this.f1348$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 6);
                str = "MCAMailboxAvatarsInfo";
                str2 = "UpdateAvatarUsabilitySettings";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 8);
                str = "MCAMailboxColorFilterSettings";
                str2 = "UpdateColorFilterSettings";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                break;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 50);
                str = "MCAMailboxForwardRateLimit";
                str2 = "IsUserEligibleForForwardRateLimit";
                i = 0;
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 51);
                str = "MCAMailboxForwardRateLimit";
                str2 = "InsertForwardRateLimitTimestamp";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                break;
            case 4:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null || C18N.A04(ecsA0e) == 0) {
                    executor = (Executor) this.A02;
                    runnableC28619Ddu = new RunnableC28619Ddu((InterfaceC30081E7s) this.A01);
                } else {
                    Long nullableLong = ecsA0e.mResultSet.getNullableLong(0, 12);
                    C64Z c64zA00 = C118285hP.A00();
                    c64zA00.A07("cta_id", this.A00);
                    c64zA00.setString("target_id", AbstractC93754aD.A0s(nullableLong));
                    c64zA00.setString("action_url", AbstractC22357AkI.A0u(ecsA0e, 0));
                    c64zA00.setString(AbstractC93724aA.A00(62), AbstractC22357AkI.A0w(ecsA0e, 0));
                    c64zA00.setString(AbstractC93724aA.A00(30), AbstractC22357AkI.A0n(ecsA0e, 0));
                    c64zA00.setString("message_id", AbstractC22357AkI.A0q(ecsA0e, 0));
                    c64zA00.A07(AbstractC93724aA.A00(968), (int) ecsA0e.mResultSet.getLong(0, 2));
                    c64zA00.setString("native_url", AbstractC22357AkI.A0v(ecsA0e, 0));
                    c64zA00.setString("title", AbstractC22357AkI.A0r(ecsA0e, 0));
                    c64zA00.setString("type", AbstractC22357AkI.A0s(ecsA0e, 0));
                    c64zA00.setString("thread_key", AbstractC22356AkH.A0s(ecsA0e.mResultSet, 0, 3));
                    c64zA00.setString(AbstractC93724aA.A00(1482), AbstractC22357AkI.A0t(ecsA0e, 0));
                    Integer nullableInteger = ecsA0e.mResultSet.getNullableInteger(0, 14);
                    c64zA00.A07(AbstractC93724aA.A00(1138), nullableInteger != null ? nullableInteger.intValue() : 0);
                    C118285hP c118285hPA02 = c64zA00.A02();
                    executor = (Executor) this.A02;
                    runnableC28619Ddu = new RunnableC28740Dg1(c118285hPA02, (InterfaceC30081E7s) this.A01);
                }
                executor.execute(runnableC28619Ddu);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 67);
                str = "MCAMailboxMessagingPrivacySettings";
                str2 = "OptimisticallyUpdateMessagingPrivacySettingsWithLog";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                break;
            case 6:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 91);
                str = "MCAMailboxStatus";
                str2 = "RichStatusFetchCustomAudienceV2";
                i = 0;
                L7B l7b = C476027o.A00;
                i2 = i;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                break;
            case 7:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 93);
                str = "MCAMailboxTam";
                str2 = "TamClientRecentThreadsProfilePictureMetadata";
                i = 0;
                L7B l7b2 = C37781kC.A00;
                i2 = i;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                break;
            default:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 94);
                str = "MCAMailboxTam";
                str2 = "TamClientErrorNotificationsHandleNew";
                i = 0;
                i2 = 1;
                L7B l7b3 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                break;
        }
    }

    @NeverInline
    public C28285DTf(C1070751e c1070751e, C37781kC c37781kC, int i, int i2) {
        this.f1348$t = i2;
        this.A01 = c37781kC;
        this.A00 = i;
        this.A02 = c1070751e;
    }
}

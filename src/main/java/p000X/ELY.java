package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class ELY implements MailboxCallback {

    /* renamed from: $t */
    public final int f1683$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public ELY(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f1683$t = i;
        this.A03 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ECS ecs;
        Long nullableLong;
        switch (this.f1683$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                PrivacyContext privacyContext = (PrivacyContext) this.A03;
                ECV ecvA02 = ECV.A02(this, 41);
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, null, privacyContext, "MCAMailboxCommunity", "ReportThreadViewOpen", ecvA02);
                break;
            case 1:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0x = ECF.A0x(null);
                PrivacyContext privacyContext2 = (PrivacyContext) this.A03;
                ECV ecvA022 = ECV.A02(this, 65);
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, mailboxNullableA0x, 0, 0, null, privacyContext2, "MCAMailboxCommunity", "GetThreadPointQueryTtrc", ecvA022);
                break;
            default:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null && (ecs = (ECS) mailboxNullable.value) != null) {
                    C1290166a c1290166a = (C1290166a) this.A02;
                    C22I c22i = (C22I) this.A01;
                    long j = ecs.mResultSet.getLong(0, 3);
                    byte[] blob = ecs.mResultSet.getBlob(0, 7);
                    byte[] blob2 = ecs.mResultSet.getBlob(0, 8);
                    byte[] blob3 = ecs.mResultSet.getBlob(0, 10);
                    Long lA0o = ECG.A0o(ecs.mResultSet, 0, 11);
                    String strA0x = AbstractC22357AkI.A0x(ecs, 0);
                    Integer numValueOf = Integer.valueOf(ecs.mResultSet.getInteger(0, 9));
                    String strA0z = AbstractC22357AkI.A0z(ecs, 0);
                    int integer = ecs.mResultSet.getInteger(0, 0);
                    String string = ecs.mResultSet.getString(0, 1);
                    int iA01 = AbstractC22357AkI.A01(ecs, 0);
                    long jLongValue = -1;
                    if (c1290166a != null && c1290166a.A0B && (nullableLong = ecs.mResultSet.getNullableLong(0, 4)) != null) {
                        jLongValue = nullableLong.longValue();
                    }
                    String strA0r = AbstractC22357AkI.A0r(ecs, 0);
                    C24750yX.A0C(strA0r);
                    c22i.A05(new C1291466p(Boolean.valueOf(ecs.mResultSet.getBoolean(0, 16)), numValueOf, ecs.mResultSet.getNullableInteger(0, 21), lA0o, null, ecs.mResultSet.getNullableLong(0, 19), strA0x, strA0z, null, null, string, null, strA0r, ecs.mResultSet.getString(0, 18), ecs.mResultSet.getString(0, 20), null, blob, blob2, blob3, null, integer, iA01, -1, -1, j, jLongValue, false, C18O.A1Y(ecs.mResultSet.getNullableBoolean(0, 17), true)));
                    break;
                } else {
                    long j2 = this.A00;
                    C22I c22i2 = (C22I) this.A01;
                    C18960nH.A0E(AbstractC93724aA.A00(61), AbstractC10760Rg.A0W("retrieveFullMetadata no metadata found. attachmentPk is ", j2));
                    c22i2.A03();
                    break;
                }
                break;
        }
    }
}

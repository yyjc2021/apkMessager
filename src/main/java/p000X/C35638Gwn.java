package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Gwn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35638Gwn implements MailboxCallback {

    /* renamed from: $t */
    public final int f1957$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C35638Gwn(Object obj, Object obj2, String str, int i) {
        this.f1957$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC21115A8x abstractC21115A8x;
        LiveLocationSession liveLocationSession;
        String string;
        switch (this.f1957$t) {
            case 0:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null && C18N.A04(ecsA0e) > 0) {
                    String str = this.A02;
                    Long nullableLong = ecsA0e.mResultSet.getNullableLong(0, 1);
                    if (nullableLong != null && (string = nullableLong.toString()) != null) {
                        long j = ecsA0e.mResultSet.getLong(0, 3);
                        C2N6.A07(str, "groupishId");
                        ((AbstractC21115A8x) this.A00).A00(new LiveLocationSession(null, null, str, null, null, string, "", 0, j, AbstractC22353AkE.A07(ecsA0e, 0, 2), false));
                        break;
                    }
                }
                abstractC21115A8x = (AbstractC21115A8x) this.A00;
                liveLocationSession = null;
                abstractC21115A8x.A00(liveLocationSession);
                break;
            case 1:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 == null || C18N.A04(ecsA0e2) <= 0) {
                    abstractC21115A8x = (AbstractC21115A8x) this.A00;
                    liveLocationSession = null;
                } else {
                    abstractC21115A8x = (AbstractC21115A8x) this.A00;
                    String str2 = this.A02;
                    String strA0s = AbstractC93754aD.A0s(ecsA0e2.mResultSet.getNullableLong(0, 2));
                    long j2 = ecsA0e2.mResultSet.getLong(0, 7);
                    C2N6.A07(str2, "groupishId");
                    String strValueOf = strA0s == null ? String.valueOf(AbstractC22358AkJ.A0A(ecsA0e2, 0)) : strA0s;
                    C2N6.A07(strValueOf, "sessionId");
                    liveLocationSession = new LiveLocationSession(null, null, str2, null, null, strValueOf, "", 0, j2, ecsA0e2.mResultSet.getLong(0, 6), AnonymousClass001.A1T(strA0s));
                }
                abstractC21115A8x.A00(liveLocationSession);
                break;
            default:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                C34094G4q c34094G4q = new C34094G4q();
                ECV ecvA02 = ECV.A02(this, 160);
                L7B l7b = C5Y9.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, c34094G4q, 0, 1, "MCAMailboxReplyReminder", "EligibleClientMessagesForReadReminder", ecvA02);
                break;
        }
    }
}

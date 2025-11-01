package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Map;

/* renamed from: X.2sQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62562sQ implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f176$t;
    public final Object A00;
    public final String A01;

    public C62562sQ(String str, Object obj, int i) {
        this.f176$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC90064Id
    public void CQS(Map map) {
        Object nonNullNotificationValue;
        MailboxFutureImpl mailboxFutureImpl;
        switch (this.f176$t) {
            case 0:
                if (map != null) {
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 71);
                    mailboxFutureImpl = ((C2SB) this.A00).A01;
                    mailboxFutureImpl.setResult(nonNullNotificationValue);
                    return;
                }
                break;
            case 1:
                if (map != null) {
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2S9.A00, map, this.A01, 68);
                    mailboxFutureImpl = ((C52002Se) this.A00).A01;
                    mailboxFutureImpl.setResult(nonNullNotificationValue);
                    return;
                }
                break;
            default:
                if (map != null) {
                    nonNullNotificationValue = MailboxFeature.getNonNullNotificationValue(C2TU.A00, map, this.A01, 20);
                    mailboxFutureImpl = ((C2TV) this.A00).A00;
                    mailboxFutureImpl.setResult(nonNullNotificationValue);
                    return;
                }
                break;
        }
        C06D.A02(map);
        throw C0RU.createAndThrow();
    }
}

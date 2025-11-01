package p000X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;

/* renamed from: X.Ryr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56242Ryr implements MailboxCallback {

    /* renamed from: $t */
    public final int f3260$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C56242Ryr(int i, Object obj, Object obj2, boolean z) {
        this.f3260$t = i;
        this.A00 = obj;
        this.A02 = z;
        this.A01 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i2;
        boolean z;
        C56229Ryd c56229RydA00;
        String str;
        String str2;
        switch (this.f3260$t) {
            case 0:
                i = 20;
                break;
            case 1:
                i = 22;
                break;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i2 = 0;
                z = false;
                c56229RydA00 = C56229Ryd.A00(this, 62);
                str = "MCAMailboxProfessionalMode";
                str2 = "UpdateProModeBusinessToolsSettings";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i2, 1, str, str2, c56229RydA00);
                return;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i2 = 0;
                z = false;
                c56229RydA00 = C56229Ryd.A00(this, 74);
                str = "MCAMailboxPushNotifications";
                str2 = "OptimisticallyUpdateMutePageAccountMessageReminder";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i2, 1, str, str2, c56229RydA00);
                return;
        }
        MailboxAdvancedCryptoTransportJNI.dispatchVOZ(i, obj, this.A02);
        ((MailboxObservableImpl) this.A01).setResult(null);
    }
}

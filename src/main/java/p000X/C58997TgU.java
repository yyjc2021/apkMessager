package p000X;

import android.net.Uri;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.TgU */
/* loaded from: classes11.dex */
public final class C58997TgU implements MailboxCallback {

    /* renamed from: $t */
    public final int f3373$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public C58997TgU(int i, int i2, Object obj, Object obj2) {
        this.f3373$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A01 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String str;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        C56229Ryd c56229RydA00;
        String str2;
        String str3;
        switch (this.f3373$t) {
            case 0:
                Sg9 sg9 = (Sg9) obj;
                InterfaceC164947n1 interfaceC164947n1 = (InterfaceC164947n1) this.A02;
                if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerPoint(this.A00, "migrate_tincan_attachment_end");
                }
                boolean z = sg9.A02;
                String strA00 = AbstractC50862Ofx.A00(63);
                if (z) {
                    if (interfaceC164947n1 != null) {
                        interfaceC164947n1.markerPoint(this.A00, "migrate_tincan_attachment_success");
                    }
                    Uri uri = sg9.A00;
                    if (uri != null) {
                        ((InterfaceC55798Rps) this.A01).Ccn(uri);
                        return;
                    }
                    str = "Tincan attachment url is null";
                } else {
                    if (interfaceC164947n1 != null) {
                        interfaceC164947n1.markerPoint(this.A00, "migrate_tincan_attachment_fail");
                    }
                    str = "Migrate fail";
                }
                C18960nH.A0E(strA00, str);
                ((InterfaceC55798Rps) this.A01).Ccn(null);
                return;
            case 1:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 43);
                str2 = "MCAMailboxOrca";
                str3 = "OrcaMessageTextPayloadv2";
                break;
            default:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 50);
                str2 = "MCAMailboxOrca";
                str3 = "OrcaClientMessagesTextPayLoad";
                break;
        }
        L7B l7b = C37771kB.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, str2, str3, c56229RydA00);
    }
}

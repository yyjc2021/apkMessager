package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;
import java.io.File;

/* loaded from: classes9.dex */
public final class NsM implements MailboxCallback {

    /* renamed from: $t */
    public final int f2924$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public NsM(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, int i2) {
        this.f2924$t = i2;
        this.A03 = obj3;
        this.A00 = i;
        this.A01 = obj;
        this.A05 = str;
        this.A04 = obj2;
        this.A02 = obj4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f2924$t) {
            case 0:
                Mailbox mailbox = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, false, 0, 1, MailboxFeature.listenForTaskCompletion(CBS.A00, (MailboxFutureImpl) this.A04, mailbox), null, "MCAMailboxCuckoo", "FetchThirdPartyContact", L7S.A00(this, 10));
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                InterfaceC164947n1 interfaceC164947n1 = (InterfaceC164947n1) this.A03;
                if (interfaceC164947n1 != null) {
                    interfaceC164947n1.markerPoint(this.A00, "update_tam_path_end");
                }
                boolean zBooleanValue = bool.booleanValue();
                String strA00 = AbstractC50862Ofx.A00(63);
                if (!zBooleanValue) {
                    C18960nH.A0E(strA00, "Fail to update file path");
                    break;
                } else {
                    Context context = (Context) this.A01;
                    String str = this.A05;
                    Uri uri = (Uri) this.A04;
                    Uri uriFromFile = Uri.fromFile((File) this.A02);
                    C24750yX.A0C(uriFromFile);
                    C143006mP.A02(context, uri, uriFromFile, str);
                    break;
                }
            default:
                Mailbox mailbox2 = (Mailbox) obj;
                String strA1G = ECF.A1G(AbstractC44810L6p.A0O(this.A00), 32);
                NotificationScope notificationScopeA00 = C44816L6x.A00(mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA1G, 59);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                MailboxSDKJNI.dispatchVOOOOO(84, mailbox2, this.A05, this.A03, this.A04, notificationScopeA00);
                break;
        }
    }
}

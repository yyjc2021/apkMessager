package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.search.mca.MailboxSearchJNI;
import java.util.List;

/* renamed from: X.Gxl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35662Gxl implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ PrivacyContext A03;
    public final /* synthetic */ C1070651d A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ List A09;
    public final /* synthetic */ List A0A;

    public C35662Gxl(C1070751e c1070751e, PrivacyContext privacyContext, C1070651d c1070651d, String str, String str2, String str3, String str4, List list, List list2, int i, int i2) {
        this.A04 = c1070651d;
        this.A00 = i;
        this.A02 = c1070751e;
        this.A01 = i2;
        this.A05 = str;
        this.A0A = list;
        this.A09 = list2;
        this.A08 = str2;
        this.A06 = str3;
        this.A07 = str4;
        this.A03 = privacyContext;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        String strA1G = ECF.A1G(C1070651d.A00, 1);
        NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new ECO(strA1G, this, 40), strA1G, 1);
        this.A02.setNotification(strA1G, notificationScopeA01);
        MailboxSearchJNI.dispatchVIOOOOOOOOO(6, this.A01, mailbox, this.A05, this.A0A, this.A09, this.A08, this.A06, this.A07, this.A03, notificationScopeA01);
    }
}

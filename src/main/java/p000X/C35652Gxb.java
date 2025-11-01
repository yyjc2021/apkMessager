package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.tam.mca.MailboxTamJNI;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Gxb */
/* loaded from: classes7.dex */
public final class C35652Gxb implements MailboxCallback {

    /* renamed from: $t */
    public final int f1985$t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final boolean A06;

    @NeverInline
    public C35652Gxb(Object obj, Object obj2, String str, int i, int i2, int i3, long j, boolean z) {
        this.f1985$t = i3;
        this.A03 = obj;
        this.A04 = obj2;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = j;
        this.A05 = str;
        this.A06 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        if (this.f1985$t == 0) {
            MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A04, false, 0, 1, "MCAMailboxInboxFollowupPrompts", "InsertPrompt", ECV.A02(this, 102));
            return;
        }
        AbstractC1070851f.A06(this.A00);
        String strA1G = ECF.A1G(C37781kC.A00, 39);
        NotificationScope notificationScopeA00 = mailbox.getSessionedNotificationCenterCallbackManager().A00(new C28291DTl(strA1G, this, 10), strA1G);
        ECF.A1U(notificationScopeA00, this.A04, strA1G);
        MailboxTamJNI.dispatchVIJOOOOZZ(5, this.A01, this.A02, mailbox, this.A05, null, notificationScopeA00, this.A06, false);
    }
}

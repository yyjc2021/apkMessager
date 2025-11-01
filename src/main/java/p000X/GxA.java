package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GxA implements MailboxCallback {

    /* renamed from: $t */
    public final int f1971$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    public GxA(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.f1971$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A03 = obj4;
        this.A04 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f1971$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C99364kY.A00, 10);
                NotificationScope notificationScopeA00 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A00(new C28291DTl(strA1G, this, 3), strA1G);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOOOZ(17, accountSession, this.A02, this.A03, notificationScopeA00, this.A04);
                break;
            case 1:
                Mailbox mailbox = (Mailbox) obj;
                NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(C2XJ.A00, (MailboxFutureImpl) this.A03, mailbox);
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A01, false, 0, 1, notificationScopeListenForTaskCompletion, (PrivacyContext) this.A02, AbstractC36434HSp.A00(35), "UpdateContactSharingStatus", new C56231Ryf(this, 103));
                break;
            case 2:
                Object obj2 = ((MailboxNullable) obj).value;
                GLK glk = (GLK) this.A03;
                if (obj2 == null) {
                    C475527g c475527g = (C475527g) C273418w.A0D(glk.A0A);
                    ImmutableList immutableListM411of = ImmutableList.m411of((Object) Long.valueOf(((C31761EsB) this.A01).A00));
                    boolean z = this.A04;
                    c475527g.A07(new Gn7((BTN) this.A00, (ThreadKey) this.A02, glk, z), immutableListM411of);
                    GLK.A01(glk);
                    break;
                } else {
                    FTU ftu = (FTU) C273418w.A0D(glk.A05);
                    BTN btn = (BTN) this.A00;
                    long j = ((C31761EsB) btn.A00).A00;
                    boolean z2 = btn.A01;
                    C49Y c49y = (C49Y) AbstractC93744aC.A0c((Context) AbstractC93744aC.A0f(ftu.A00, 66026), 1, 65619);
                    Intent intentA08 = AnonymousClass001.A08(AbstractC22351AkC.A00(55));
                    intentA08.putExtra("status_user_id", j);
                    intentA08.putExtra(AbstractC22351AkC.A00(192), z2);
                    intentA08.putExtra("status_in_progress", true);
                    intentA08.putExtra("status_success", false);
                    c49y.Cur(intentA08);
                    glk.A0D.A00((ThreadKey) this.A02);
                    break;
                }
            default:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                C56229Ryd c56229Ryd = new C56229Ryd(this, 115);
                L7B l7b = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxShim", "SHIMTransportHybridOptimisticToggleReadReceipts", c56229Ryd);
                break;
        }
    }
}

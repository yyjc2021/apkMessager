package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.Gyj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35686Gyj implements MailboxCallback {

    /* renamed from: $t */
    public final int f1996$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;

    public C35686Gyj(C2S9 c2s9, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, String str, String str2, int i) {
        this.f1996$t = 0;
        this.A01 = c2s9;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A04 = number;
        this.A07 = str;
        this.A06 = str2;
        this.A02 = number2;
        this.A05 = number3;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        GTG gtg;
        String str;
        String str2;
        AbstractC187088rA abstractC187088rA;
        C51R c51r;
        String str3;
        boolean z;
        String str4;
        ThreadKey threadKey;
        switch (this.f1996$t) {
            case 0:
                Mailbox mailbox = (Mailbox) obj;
                String strA1G = ECF.A1G(C2S9.A00, 58);
                NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 1);
                ECF.A1U(notificationScopeA00, this.A03, strA1G);
                MailboxCoreJNI.dispatchVIOOOOOOO(27, this.A00, mailbox, this.A04, this.A07, this.A06, this.A02, this.A05, notificationScopeA00);
                return;
            case 1:
                gtg = (GTG) this.A01;
                Message message = (Message) this.A02;
                int i = this.A00;
                str = this.A06;
                C34327GIj c34327GIj = (C34327GIj) this.A03;
                str2 = this.A07;
                abstractC187088rA = (AbstractC187088rA) this.A04;
                c51r = (C51R) this.A05;
                C126985yd c126985yd = (C126985yd) obj;
                GTG.A0C(message, gtg, "send_api_end");
                C18N.A0V(gtg.A0Z).markerEnd(52832466, i, (short) 2);
                String str5 = c126985yd.A01;
                str3 = c126985yd.A00;
                GTG.A0J(gtg, str5, str3);
                String str6 = c34327GIj.A03;
                if (str6 != null) {
                    z = str6.contains(AbstractC133786Qd.A00(C0RG.A0j));
                    str4 = "text";
                    threadKey = message.A0V;
                    break;
                }
            default:
                C32659FTy c32659FTy = (C32659FTy) obj;
                gtg = (GTG) this.A01;
                Message message2 = (Message) this.A03;
                GTG.A0C(message2, gtg, "send_api_end");
                C18N.A0V(gtg.A0Z).markerEnd(52832466, this.A00, (short) 2);
                String str7 = c32659FTy.A00;
                str3 = c32659FTy.A01;
                GTG.A0J(gtg, str7, str3);
                str = this.A06;
                String str8 = ((C34327GIj) this.A02).A03;
                if (str8 != null) {
                    z = str8.contains(AbstractC133786Qd.A00(C0RG.A0j));
                    threadKey = message2.A0V;
                    str2 = this.A07;
                    abstractC187088rA = (AbstractC187088rA) this.A05;
                    c51r = (C51R) this.A04;
                    str4 = "text";
                    break;
                }
        }
        GTG.A0E(threadKey, gtg, c51r, abstractC187088rA, str3, str, str4, str2, z);
    }

    public C35686Gyj(Message message, C34327GIj c34327GIj, GTG gtg, C51R c51r, C5W2 c5w2, String str, String str2, int i, int i2) {
        this.f1996$t = i2;
        if (1 - i2 != 0) {
            this.A01 = gtg;
            this.A03 = message;
            this.A00 = i;
            this.A06 = str;
            this.A02 = c34327GIj;
            this.A07 = str2;
            this.A05 = c5w2;
            this.A04 = c51r;
            return;
        }
        this.A01 = gtg;
        this.A02 = message;
        this.A00 = i;
        this.A06 = str;
        this.A03 = c34327GIj;
        this.A07 = str2;
        this.A04 = c5w2;
        this.A05 = c51r;
    }
}

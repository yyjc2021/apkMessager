package p000X;

import com.facebook.messaging.notify.type.MessageRequestNotification;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.push.constants.PushProperty;

/* renamed from: X.Gwm */
/* loaded from: classes7.dex */
public final class C35637Gwm implements MailboxCallback {

    /* renamed from: $t */
    public final int f1956$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C35637Gwm(Object obj, Object obj2, String str, int i) {
        this.f1956$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f1956$t == 0) {
            MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, AbstractC165617oR.A0R(), 0, 0, AbstractC93724aA.A00(764), "ShareWithYouGetXmaPreview", ECV.A02(this, 85));
            return;
        }
        ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
        if (ecsA0n != null) {
            int iA04 = C18N.A04(ecsA0n);
            for (int i = 0; i < iA04; i++) {
                C89764Gp c89764Gp = (C89764Gp) this.A01;
                C273418w.A0G(c89764Gp.A09);
                String strA16 = AbstractC93734aB.A16(ecsA0n, i, 0);
                String strA0n = AbstractC22357AkI.A0n(ecsA0n, i);
                PushProperty pushProperty = new PushProperty(EnumC110885Ia.A03, null, null, null, this.A02, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, false);
                boolean zA1W = C18O.A1W(this.A00, C0RG.A0Y);
                if (strA16 != null && strA0n != null) {
                    c89764Gp.A0O.A02(new MessageRequestNotification(null, pushProperty, strA16, strA0n, zA1W));
                }
            }
        }
    }
}

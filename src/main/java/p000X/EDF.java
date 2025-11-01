package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.payments.p2m.messenger.plugins.quickpromotion.threadviewbottomsheet.ThreadViewPaymentNotificationBottomSheet;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Set;

/* loaded from: classes7.dex */
public final class EDF extends AbstractC63362tn {

    /* renamed from: $t */
    public final int f1620$t = 0;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EDF(C141726k5 c141726k5) {
        super("orca_contact_list");
        this.A00 = c141726k5;
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        int i = this.f1620$t;
        Object obj = this.A00;
        if (i == 0) {
            C141726k5 c141726k5 = (C141726k5) obj;
            Capabilities capabilities = C141726k5.A0C;
            if (c141726k5.A00 != -1) {
                ((C475527g) C273418w.A0D(c141726k5.A04)).A07(new ACS(c141726k5, 1), ImmutableList.m411of((Object) Long.valueOf(c141726k5.A00)));
                return;
            }
            return;
        }
        ThreadViewPaymentNotificationBottomSheet threadViewPaymentNotificationBottomSheet = (ThreadViewPaymentNotificationBottomSheet) obj;
        ThreadKey threadKeyBIw = threadViewPaymentNotificationBottomSheet.A05.BIw();
        if (threadKeyBIw == null) {
            throw AnonymousClass001.A0O();
        }
        C46264LvG c46264LvG = new C46264LvG((C4GJ) AbstractC29061Hl.A06(threadViewPaymentNotificationBottomSheet.A03, 16585));
        long jA0w = threadKeyBIw.A0w();
        EDK edkA01 = EDK.A01(threadKeyBIw, threadViewPaymentNotificationBottomSheet, 63);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46264LvG.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, edkA01);
        if (interfaceExecutorC879147rARm.CtE(C35681Gye.A00(c46264LvG, mailboxFutureImplA06, 25, jA0w))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EDF(ThreadViewPaymentNotificationBottomSheet threadViewPaymentNotificationBottomSheet) {
        super("payments_p2m_payment_detection_data");
        this.A00 = threadViewPaymentNotificationBottomSheet;
    }
}

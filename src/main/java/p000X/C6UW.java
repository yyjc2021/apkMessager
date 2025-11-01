package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.GroupPaymentInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.P2pPaymentRequestReminderProperties;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.receipt.PaymentsReceiptActivity;
import com.facebook.payments.receipt.model.ReceiptCommonParams;
import com.facebook.payments.receipt.model.ReceiptComponentControllerParams;
import java.util.HashSet;

/* renamed from: X.6UW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6UW implements InterfaceC21987Adk {
    public final InterfaceC164467mE A00;
    public final Context A01;
    public final C0M4 A03;
    public final C0M4 A04 = new C271818c(115118);
    public final C0M4 A02 = new C271818c(65727);

    public C6UW(Context context, InterfaceC164467mE interfaceC164467mE) {
        this.A01 = context;
        this.A03 = new C271918d(context, 131834);
        this.A00 = interfaceC164467mE;
    }

    @Override // p000X.InterfaceC21987Adk
    public void CIy(FbUserSession fbUserSession, Message message) {
        String strA0m;
        C40972Ja1 c40972Ja1A01;
        C118265hN c118265hNBG0;
        I8V i8vBHs;
        HT4 ht4A0J;
        I8B i8b;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (i8vBHs = c118265hNBG0.BHs()) == null) {
            GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
            if (genericAdminMessageInfo != null) {
                String str = genericAdminMessageInfo.A09;
                if (str == ECE.A00(7)) {
                    GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                    if (genericAdminMessageExtensibleData == null) {
                        genericAdminMessageExtensibleData = null;
                    }
                    strA0m = ((GroupPaymentInfoProperties) genericAdminMessageExtensibleData).A06;
                } else if (str == ECE.A00(25)) {
                    GenericAdminMessageExtensibleData genericAdminMessageExtensibleData2 = genericAdminMessageInfo.A03;
                    if (genericAdminMessageExtensibleData2 == null) {
                        genericAdminMessageExtensibleData2 = null;
                    }
                    strA0m = ((P2pPaymentRequestReminderProperties) genericAdminMessageExtensibleData2).A00;
                }
                c40972Ja1A01 = ((C41711JmG) this.A04.get()).A01(null, message);
            }
            C18N.A0I(this.A02).DBR("P2PPaymentAdminMessageListenerImpl", "null id for onP2PPaymentAdminMessageClicked");
        }
        HT4 ht4A0J2 = C18N.A0J(i8vBHs, C58462jc.class, 779040376, -1150380081);
        if (ht4A0J2 != null && (ht4A0J = C18N.A0J(ht4A0J2, C58462jc.class, -542699657, 1243290012)) != null && (i8b = (I8B) ht4A0J.A0L(-1422950858, I8B.class, 1156700751)) != null) {
            C40972Ja1 c40972Ja1A02 = ((C41711JmG) this.A04.get()).A02(null, message);
            Context context = this.A00.getContext();
            ((C46982MZc) C28231Dh.A01(context, 132089)).A00(context, fbUserSession, i8b, ML3.ADMIN_MESSAGE_SEE_DETAILS, c40972Ja1A02, C0RG.A0N);
            return;
        }
        strA0m = i8vBHs.A0m();
        c40972Ja1A01 = ((C41711JmG) this.A04.get()).A02(null, message);
        if (strA0m != null) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ReceiptCommonParams receiptCommonParams = new ReceiptCommonParams(PaymentsDecoratorParams.A01(), new ReceiptComponentControllerParams(SY0.A0K, MG5.P2P, strA0m, AbstractC93764aE.A0e(AbstractC44809L6o.A00(531), hashSetA0x, hashSetA0x)), null);
            Context context2 = this.A00.getContext();
            ((C46982MZc) C28231Dh.A01(context2, 132089)).A02(fbUserSession, ML3.ADMIN_MESSAGE_SEE_DETAILS, c40972Ja1A01);
            AbstractC10200Or.A09(context2, ((C46949MXq) this.A03.get()).A00(context2, PaymentsReceiptActivity.A1A(context2, C1CL.A02(fbUserSession), receiptCommonParams), fbUserSession, EnumC46592MHa.ORION_SEND));
            return;
        }
        C18N.A0I(this.A02).DBR("P2PPaymentAdminMessageListenerImpl", "null id for onP2PPaymentAdminMessageClicked");
    }
}

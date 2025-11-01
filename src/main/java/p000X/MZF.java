package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.receipt.PaymentsReceiptActivity;
import com.facebook.payments.receipt.model.ReceiptCommonParams;
import com.facebook.payments.receipt.model.ReceiptComponentControllerParams;
import java.util.HashSet;

/* loaded from: classes9.dex */
public final class MZF {
    public Context A00;
    public ViewerContext A01;

    public Intent A00(SY0 sy0, MG5 mg5, String str) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C2N6.A07(sy0, "paymentModulesClient");
        C2N6.A07(str, "productId");
        return PaymentsReceiptActivity.A1A(this.A00, this.A01, new ReceiptCommonParams(PaymentsDecoratorParams.A01(), new ReceiptComponentControllerParams(sy0, mg5, str, AbstractC93764aE.A0e("receiptStyle", hashSetA0x, hashSetA0x)), null));
    }

    public void A01(SY0 sy0, MG5 mg5, String str) {
        AbstractC10200Or.A09(this.A00, A00(sy0, mg5, str));
    }

    public void A02(PaymentTransaction paymentTransaction) {
        SY0 sy0;
        MG5 mg5;
        if (!paymentTransaction.A04.equals(EnumC46606MHo.NMOR_TRANSFER)) {
            sy0 = SY0.A0K;
            mg5 = MG5.P2P;
        } else {
            if (!paymentTransaction.A0E) {
                AbstractC10200Or.A0B(this.A00, AbstractC93734aB.A0C().setData(Uri.parse(StringFormatUtil.formatStrLocaleSafe("https://facebook.com/settings?tab=payments&id=%s", paymentTransaction.A0B))));
                return;
            }
            sy0 = SY0.A0L;
            mg5 = MG5.SIMPLE;
        }
        String str = paymentTransaction.A0C;
        if (str == null) {
            str = paymentTransaction.A0B;
        }
        A01(sy0, mg5, str);
    }
}

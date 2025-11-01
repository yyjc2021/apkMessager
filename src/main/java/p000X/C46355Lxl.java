package p000X;

import android.os.Bundle;
import com.facebook.payments.p2p.model.PaymentTransaction;

/* renamed from: X.Lxl */
/* loaded from: classes9.dex */
public final class C46355Lxl extends AbstractC35721Gzp {
    public C35291fi A00;
    public C48316MzA A01;
    public MYD A02;
    public N0x A03;
    public C49191Niy A04;
    public N1Z A05;
    public MPF A06;

    @Override // p000X.AbstractC35721Gzp
    public Bundle A00(C34199GCc c34199GCc) {
        PaymentTransaction paymentTransactionA00;
        NE7 ne7A00;
        C59220TkO c59220TkO = (C59220TkO) C56615SLq.A00((C56615SLq) c34199GCc.A02, 2);
        long jLongValue = c59220TkO.transferFbId.longValue();
        Bundle bundleA0G = C18N.A0G();
        try {
            paymentTransactionA00 = this.A02.A00(jLongValue);
        } catch (Exception unused) {
        }
        if (paymentTransactionA00 == null) {
            this.A04.A01(String.valueOf(jLongValue));
            return bundleA0G;
        }
        boolean zEquals = AbstractC44811L6q.A0k(this.A06.A00).equals(paymentTransactionA00.A05.mId);
        EnumC56819SXd enumC56819SXdA00 = EnumC56819SXd.A00((zEquals ? c59220TkO.newReceiverStatus : c59220TkO.newSenderStatus).name());
        Long l = c59220TkO.timestampMs;
        if (enumC56819SXdA00 == EnumC56819SXd.A0A || enumC56819SXdA00 == EnumC56819SXd.A0S) {
            ne7A00 = NE7.A00(paymentTransactionA00);
            ne7A00.A07 = enumC56819SXdA00;
            ne7A00.A09 = l == null ? null : AbstractC44815L6u.A0j(l);
        } else {
            ne7A00 = NE7.A00(paymentTransactionA00);
            ne7A00.A07 = enumC56819SXdA00;
        }
        ne7A00.A0D = l == null ? null : AbstractC44815L6u.A0j(l);
        PaymentTransaction paymentTransaction = new PaymentTransaction(ne7A00);
        this.A03.A01(paymentTransaction);
        bundleA0G.putParcelable("newPaymentTransaction", paymentTransaction);
        String str = zEquals ? "p2p_receive" : "p2p_send";
        C35291fi c35291fi = this.A00;
        if (LNN.A00 == null) {
            synchronized (LNN.class) {
                if (LNN.A00 == null) {
                    LNN.A00 = new LNN(c35291fi);
                }
            }
        }
        LNN lnn = LNN.A00;
        C45075LNs c45075LNsA05 = C45075LNs.A05("p2p_sync_delta", str);
        c45075LNsA05.A0E("delta_name", "DeltaTransferStatus");
        c45075LNsA05.A0A(c59220TkO.irisSeqId, "iris_seq_id");
        lnn.A03(c45075LNsA05);
        return bundleA0G;
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        PaymentTransaction paymentTransaction = (PaymentTransaction) bundle.getParcelable("newPaymentTransaction");
        if (paymentTransaction != null) {
            this.A01.A00(paymentTransaction);
            this.A05.A00(paymentTransaction.A07, Long.parseLong(paymentTransaction.A0B));
        }
    }
}

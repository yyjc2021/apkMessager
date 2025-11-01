package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.payments.auth.pin.model.PaymentPin;

/* renamed from: X.Nls, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49313Nls implements C4LR {
    public String A00;

    @Override // p000X.C4LR
    public OperationResult BQg(C4G0 c4g0, C1NL c1nl) {
        OperationResult operationResultBQf;
        int i;
        C02M.A05(this.A00, -1896990316);
        try {
            String str = c1nl.A06;
            if ("fetch_payment_pin".equals(str)) {
                if (this instanceof Lx0) {
                    Lx0 lx0 = (Lx0) this;
                    operationResultBQf = OperationResult.A05(lx0.A00.A00(lx0.A04, null, null));
                } else {
                    operationResultBQf = c4g0.BQf(c1nl);
                    PaymentPin paymentPin = (PaymentPin) operationResultBQf.A09();
                    ((C46339Lwz) this).A00.A00(C18O.A0C().A02(), paymentPin);
                }
                i = 957326065;
            } else if ("delete_payment_pin".equals(str)) {
                if (this instanceof Lx0) {
                    Lx0 lx02 = (Lx0) this;
                    lx02.A00.A01(lx02.A02, c1nl.A00.getParcelable("deletePaymentPinParams"));
                } else {
                    c4g0.BQf(c1nl);
                    ((C46339Lwz) this).A00.A00(C18O.A0C().A02(), PaymentPin.A00);
                }
                operationResultBQf = OperationResult.A00;
                i = 1509011565;
            } else if (C18M.A00(424).equals(str)) {
                if (this instanceof Lx0) {
                    Lx0 lx03 = (Lx0) this;
                    operationResultBQf = OperationResult.A05(lx03.A00.A00(lx03.A05, null, null));
                } else {
                    operationResultBQf = c4g0.BQf(c1nl);
                }
                i = 1418587686;
            } else if (C18M.A00(391).equals(str)) {
                if (this instanceof Lx0) {
                    Lx0 lx04 = (Lx0) this;
                    operationResultBQf = new OperationResult((String) lx04.A00.A00(lx04.A01, null, c1nl.A00.getParcelable("createFingerprintNonceParams")), null);
                } else {
                    operationResultBQf = c4g0.BQf(c1nl);
                }
                i = -512989806;
            } else if (C18M.A00(608).equals(str)) {
                if (this instanceof Lx0) {
                    Lx0 lx05 = (Lx0) this;
                    lx05.A00.A01(lx05.A06, c1nl.A00.getParcelable("verifyFingerprintNonceParams"));
                    operationResultBQf = OperationResult.A00;
                } else {
                    operationResultBQf = c4g0.BQf(c1nl);
                }
                i = 1429264832;
            } else if ("disable_fingerprint_nonce".equals(str)) {
                if (this instanceof Lx0) {
                    Lx0 lx06 = (Lx0) this;
                    lx06.A00.A01(lx06.A03, null);
                    operationResultBQf = OperationResult.A00;
                } else {
                    operationResultBQf = c4g0.BQf(c1nl);
                }
                i = 1475312903;
            } else {
                operationResultBQf = c4g0.BQf(c1nl);
                i = 1722489645;
            }
            C02M.A00(i);
            return operationResultBQf;
        } catch (Throwable th) {
            C02M.A00(2125012604);
            throw th;
        }
    }
}

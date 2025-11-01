package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;

/* loaded from: classes9.dex */
public final class LLX extends C0X6 {
    public final /* synthetic */ LTX A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LLX(C0X0 c0x0, LTX ltx) {
        super(c0x0);
        this.A00 = ltx;
    }

    @Override // p000X.C0X5
    public int A0D() {
        return this.A00.A07.A04().size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C0X6
    public Fragment A0K(int i) {
        LTX ltx = this.A00;
        MIE mie = (MIE) ltx.A07.A04().get(i);
        if (mie.mAnalyticsEvent != null) {
            C35291fi c35291fiA09 = AbstractC44810L6p.A09(ltx.A0D);
            if (LNZ.A00 == null) {
                synchronized (LNZ.class) {
                    if (LNZ.A00 == null) {
                        LNZ.A00 = new LNZ(c35291fiA09);
                    }
                }
            }
            LNZ lnz = LNZ.A00;
            C2R7 c2r7A0H = ECF.A0H(mie.mAnalyticsEvent);
            c2r7A0H.A0E("pigeon_reserved_keyword_module", "p2p_settings");
            lnz.A03(c2r7A0H);
        }
        PaymentsLoggingSessionData paymentsLoggingSessionData = ltx.A06.A09;
        if (paymentsLoggingSessionData != null) {
            String str = mie.mPinFlowLoggingEvent;
            if (str != null) {
                ltx.A0F.A07(paymentsLoggingSessionData, str, "page");
            }
            PaymentPinParams paymentPinParams = ltx.A06;
            PaymentItemType paymentItemType = paymentPinParams.A0A;
            if (paymentItemType != null) {
                ltx.A0F.A02(null, PaymentsFlowStep.A0s, paymentPinParams.A09, paymentItemType);
            }
        }
        PaymentPinParams paymentPinParams2 = ltx.A06;
        return mie.mFragmentProvider.A01(AbstractC93744aC.A05(ltx), paymentPinParams2, mie, i);
    }
}

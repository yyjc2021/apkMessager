package p000X;

import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;

/* loaded from: classes9.dex */
public final class LLY extends C0X6 {
    public final /* synthetic */ LTY A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LLY(C0X0 c0x0, LTY lty) {
        super(c0x0);
        this.A00 = lty;
    }

    @Override // p000X.C0X5
    public int A0D() {
        return this.A00.A07.A04().size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C0X6
    public Fragment A0K(int i) throws Resources.NotFoundException {
        LTY lty = this.A00;
        MIE mie = (MIE) lty.A07.A04().get(i);
        PaymentPinParams paymentPinParams = lty.A06;
        Fragment fragmentA01 = mie.mFragmentProvider.A01(AbstractC93744aC.A05(lty), paymentPinParams, mie, i);
        if (mie.mFragmentProvider == MFD.A05) {
            fragmentA01.setTargetFragment(null, 100001);
        }
        return fragmentA01;
    }
}

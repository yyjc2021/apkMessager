package p000X;

import com.facebook.payments.p2m.buyershipping.bottomsheet.P2MBuyerShippingBottomSheetActivity;

/* loaded from: classes8.dex */
public final class KF1 implements InterfaceC44317Kuc {
    public final /* synthetic */ P2MBuyerShippingBottomSheetActivity A00;

    public KF1(P2MBuyerShippingBottomSheetActivity p2MBuyerShippingBottomSheetActivity) {
        this.A00 = p2MBuyerShippingBottomSheetActivity;
    }

    @Override // p000X.InterfaceC44317Kuc
    public final void onDismiss() {
        P2MBuyerShippingBottomSheetActivity p2MBuyerShippingBottomSheetActivity = this.A00;
        if (p2MBuyerShippingBottomSheetActivity.isFinishing()) {
            return;
        }
        p2MBuyerShippingBottomSheetActivity.finish();
    }
}

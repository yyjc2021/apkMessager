package p000X;

import com.facebook.payments.p2m.nux.P2mBuyerValuePropBottomSheetActivity;

/* loaded from: classes8.dex */
public final class KF2 implements InterfaceC44317Kuc {
    public final /* synthetic */ P2mBuyerValuePropBottomSheetActivity A00;

    public KF2(P2mBuyerValuePropBottomSheetActivity p2mBuyerValuePropBottomSheetActivity) {
        this.A00 = p2mBuyerValuePropBottomSheetActivity;
    }

    @Override // p000X.InterfaceC44317Kuc
    public final void onDismiss() {
        P2mBuyerValuePropBottomSheetActivity p2mBuyerValuePropBottomSheetActivity = this.A00;
        if (p2mBuyerValuePropBottomSheetActivity.isFinishing()) {
            return;
        }
        p2mBuyerValuePropBottomSheetActivity.finish();
    }
}

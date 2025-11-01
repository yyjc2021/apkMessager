package com.facebook.messaging.threadlist.pin.nux;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;

/* loaded from: classes5.dex */
public final class PinNuxBottomSheetActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        new PinNuxBottomSheetFragment().A0x(BH4(), "PinNuxBottomSheetFragment");
    }
}

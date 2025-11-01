package com.facebook.oxygen.preloads.integration.install.m4a.activity;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22356AkH;
import p000X.AbstractC26540CfO;
import p000X.C09Z;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C23073Awe;
import p000X.C24750yX;
import p000X.CD5;
import p000X.CD6;
import p000X.CD7;
import p000X.CD8;
import p000X.CD9;

/* loaded from: classes6.dex */
public final class Fb4aUnifiedInstallActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        C0X0 c0x0BH4;
        C09Z cd7;
        BH4().A1I(new C23073Awe(this, 17), false);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B != null) {
            String string = bundleA0B.getString("screen_type", "");
            C24750yX.A0C(string);
            Integer[] numArrA00 = C0RG.A00(5);
            int length = numArrA00.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Integer num = numArrA00[i];
                if (!C24750yX.areEqual(AbstractC26540CfO.A00(num), string)) {
                    i++;
                } else if (num != null) {
                    int iIntValue = num.intValue();
                    if (iIntValue == 0) {
                        c0x0BH4 = BH4();
                        C24750yX.A0G(c0x0BH4, 0);
                        cd7 = new CD7();
                    } else if (iIntValue == 1) {
                        c0x0BH4 = BH4();
                        C24750yX.A0G(c0x0BH4, 0);
                        cd7 = new CD9();
                    } else if (iIntValue == 2) {
                        c0x0BH4 = BH4();
                        C24750yX.A0G(c0x0BH4, 0);
                        cd7 = new CD8();
                    } else if (iIntValue == 3) {
                        c0x0BH4 = BH4();
                        C24750yX.A0G(c0x0BH4, 0);
                        cd7 = new CD5();
                    } else if (iIntValue == 4) {
                        c0x0BH4 = BH4();
                        C24750yX.A0G(c0x0BH4, 0);
                        cd7 = new CD6();
                    }
                    cd7.setArguments(bundleA0B);
                    cd7.A0x(c0x0BH4, "MainEntryBottomSheetDialogFragment");
                    return;
                }
            }
        }
        finish();
    }
}

package com.facebook.messaging.widget.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R$style.C01942;
import p000X.AnonymousClass001;
import p000X.C0DX;

/* loaded from: classes6.dex */
public abstract class SlidingSheetFullScreenDialogFragment extends SlidingSheetDialogFragment {
    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        Window window = dialogA0y.getWindow();
        if (window == null) {
            throw AnonymousClass001.A0O();
        }
        int height = -1;
        if (!A1N()) {
            Fragment fragment = this.mParentFragment;
            while (true) {
                if (fragment == null) {
                    break;
                }
                if (fragment.mParentFragment != null) {
                    fragment = fragment.mParentFragment;
                } else {
                    View view = fragment.mView;
                    if (view != null) {
                        height = view.getHeight();
                    }
                }
            }
        }
        window.setLayout(-1, height);
        return dialogA0y;
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-90281823);
        super.onCreate(bundle);
        boolean zA1N = A1N();
        int i = C01942._name_removed__res_0x7f1f04ee;
        if (zA1N) {
            i = C01942._name_removed__res_0x7f1f04ed;
        }
        A0q(2, i);
        C0DX.A08(1193326645, iA02);
    }
}

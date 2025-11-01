package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;

/* renamed from: X.Fp9, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33408Fp9 {
    public static final void A00(Fragment fragment, FullScreenDialogFragment fullScreenDialogFragment) {
        C32879Fdt c32879FdtA00 = AbstractC33083Fjf.A00(fragment);
        Bundle bundle = fullScreenDialogFragment.mArguments;
        if (bundle != null) {
            c32879FdtA00.A00(bundle);
            fullScreenDialogFragment.A0x(fragment.getChildFragmentManager(), AbstractC165597oP.A00(670));
        }
    }
}

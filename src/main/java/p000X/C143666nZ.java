package p000X;

import android.view.Window;
import android.view.WindowManager;
import com.facebook.common.dextricks.Constants;

/* renamed from: X.6nZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143666nZ {
    public boolean A00;

    public final void A00(Window window) {
        WindowManager.LayoutParams attributes;
        Integer numValueOf = (window == null || (attributes = window.getAttributes()) == null) ? null : Integer.valueOf(attributes.flags);
        if (this.A00 || numValueOf == null || (numValueOf.intValue() & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            return;
        }
        window.addFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        window.toString();
        this.A00 = true;
    }
}

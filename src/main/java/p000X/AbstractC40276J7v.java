package p000X;

import android.app.Dialog;
import android.view.Window;
import com.facebook.widget.popover.SimplePopoverFragment;

@Deprecated
/* renamed from: X.J7v */
/* loaded from: classes8.dex */
public abstract class AbstractC40276J7v {
    public void A00(float f) {
        Dialog dialog;
        Window window;
        SimplePopoverFragment simplePopoverFragment = ((AbstractC39259Ike) this).A00;
        if (simplePopoverFragment.A00 != 0 || (dialog = simplePopoverFragment.mDialog) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setDimAmount((1.0f - f) * 0.7f);
    }

    public abstract boolean A01(Integer num);
}

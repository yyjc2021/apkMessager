package p000X;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes9.dex */
public abstract class LL9 extends C09Z {
    public static final String __redex_internal_original_name = "ActionSheetNativeBaseDialogFragment";

    /* JADX WARN: Removed duplicated region for block: B:30:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DialogC37023HhI A11(View view, String str, boolean z) {
        int i;
        DialogC37023HhI dialogC37023HhI;
        DialogC37023HhI dialogC37023HhI2;
        Window window;
        DFZ dfz;
        View view2;
        if (this instanceof C45155LTv) {
            Context context = getContext();
            dialogC37023HhI = null;
            if (context != null) {
                dialogC37023HhI2 = new DialogC37023HhI(context, R.style.Theme.DeviceDefault.Light.Dialog.Alert);
                dialogC37023HhI2.setContentView(C01932._name_removed__res_0x7f1e003c);
                i = 1;
                dialogC37023HhI2.A02(context, view, str, z, true);
                window = dialogC37023HhI2.getWindow();
                if (window != null) {
                    dfz = new DFZ(context, window.getDecorView(), this);
                    window.setDimAmount(0.5f);
                    AbstractC44811L6q.A0w(window, 0);
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.gravity = 80;
                    window.setAttributes(attributes);
                    view2 = dialogC37023HhI2.A00;
                    if (view2 != null) {
                        view2.setOnTouchListener(new DFY(dfz, i));
                    }
                    return dialogC37023HhI2;
                }
            }
            return dialogC37023HhI;
        }
        i = 0;
        Context context2 = getContext();
        dialogC37023HhI = null;
        if (context2 != null) {
            dialogC37023HhI2 = new DialogC37023HhI(context2, R.style.Theme.DeviceDefault.Light.Dialog.Alert);
            dialogC37023HhI2.setContentView(C01932._name_removed__res_0x7f1e003c);
            dialogC37023HhI2.A02(context2, view, str, false, false);
            window = dialogC37023HhI2.getWindow();
            if (window != null) {
                View decorView = window.getDecorView();
                C24750yX.A0C(decorView);
                dfz = new DFZ(context2, decorView, this);
                window.setDimAmount(0.5f);
                AbstractC44811L6q.A0w(window, 0);
                WindowManager.LayoutParams attributes2 = window.getAttributes();
                attributes2.gravity = 80;
                window.setAttributes(attributes2);
                view2 = dialogC37023HhI2.A00;
                if (view2 != null) {
                }
                return dialogC37023HhI2;
            }
        }
        return dialogC37023HhI;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1971061792);
        super.onPause();
        A0z();
        C0DX.A08(1786805275, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1355232698);
        super.onResume();
        C0DX.A08(-1415124921, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        int i;
        int iA02 = C0DX.A02(1455931632);
        super.onStart();
        Dialog dialog = this.mDialog;
        if (dialog == null) {
            i = -678093968;
        } else {
            Window window = dialog.getWindow();
            if (window == null) {
                i = 541786507;
            } else {
                window.setLayout(-1, -2);
                i = -1272991781;
            }
        }
        C0DX.A08(i, iA02);
    }
}

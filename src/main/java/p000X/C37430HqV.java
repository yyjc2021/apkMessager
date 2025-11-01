package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: X.HqV */
/* loaded from: classes8.dex */
public final class C37430HqV extends C4C1 {
    public static final String __redex_internal_original_name = "ProgressDialogFragment";
    public DialogInterface.OnCancelListener A00;
    public DialogInterface.OnDismissListener A01;
    public boolean A02;

    public static C37430HqV A05(String str, int i, int i2, boolean z, boolean z2) {
        C37430HqV c37430HqV = new C37430HqV();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("message", str);
        bundleA0G.putInt("message_res_id", i);
        bundleA0G.putInt("theme_id", i2);
        bundleA0G.putBoolean("is_indeterminate", true);
        bundleA0G.putBoolean("is_cancelable", z);
        bundleA0G.putBoolean("is_canceled_on_touch_outside", z2);
        bundleA0G.putBoolean("dismiss_on_pause", false);
        c37430HqV.setArguments(bundleA0G);
        return c37430HqV;
    }

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Bundle bundleRequireArguments = requireArguments();
        String string = bundleRequireArguments.getString("title");
        String string2 = bundleRequireArguments.getString("message");
        int i = bundleRequireArguments.getInt("message_res_id");
        int i2 = bundleRequireArguments.getInt("theme_id");
        boolean z = bundleRequireArguments.getBoolean("is_indeterminate", true);
        boolean z2 = bundleRequireArguments.getBoolean("is_cancelable", true);
        boolean z3 = bundleRequireArguments.getBoolean("is_canceled_on_touch_outside", z2);
        this.A02 = bundleRequireArguments.getBoolean("dismiss_on_pause");
        int i3 = bundleRequireArguments.getInt("window_type");
        Context context = getContext();
        if (i2 <= 0) {
            i2 = 0;
        }
        DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(context, i2);
        dialogC37896Hzm.A03 = 0;
        dialogC37896Hzm.A05(z);
        dialogC37896Hzm.setCancelable(z2);
        dialogC37896Hzm.setCanceledOnTouchOutside(z3);
        A0u(z2);
        if (!TextUtils.isEmpty(string)) {
            dialogC37896Hzm.setTitle(string);
        }
        if (i > 0) {
            dialogC37896Hzm.A04(getText(i));
        } else if (!AbstractC29281Ij.A0A(string2)) {
            dialogC37896Hzm.A04(string2);
        }
        if (i3 > 0) {
            dialogC37896Hzm.getWindow().setType(i3);
        }
        return dialogC37896Hzm;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.A00;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1271506774);
        super.onDestroyView();
        this.A00 = null;
        this.A01 = null;
        C0DX.A08(538144897, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.A01;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-762476386);
        if (this.A02) {
            A10();
        }
        super.onPause();
        C0DX.A08(50989784, iA02);
    }
}

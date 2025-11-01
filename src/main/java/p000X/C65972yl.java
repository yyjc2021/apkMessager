package p000X;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;

/* renamed from: X.2yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65972yl extends C09Z {
    public static final String __redex_internal_original_name = "SupportErrorDialogFragment";
    public Dialog A00;
    public DialogInterface.OnCancelListener A01;
    public Dialog A02;

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialog = this.A00;
        if (dialog != null) {
            return dialog;
        }
        this.mShowsDialog = false;
        Dialog dialog2 = this.A02;
        if (dialog2 != null) {
            return dialog2;
        }
        Context context = getContext();
        C1ZW.A02(context);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).create();
        this.A02 = alertDialogCreate;
        return alertDialogCreate;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.A01;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}

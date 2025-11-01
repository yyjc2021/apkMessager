package com.facebook.bugreporter;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11930Wj;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.DialogC37896Hzm;
import p000X.InterfaceC83863v3;

/* loaded from: classes9.dex */
public class BugReporterProgressDialog extends AbstractC48312Ay implements InterfaceC83863v3 {
    public DialogInterface.OnDismissListener A00;
    public String A01;

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Bundle bundleRequireArguments = requireArguments();
        String string = bundleRequireArguments.getString("title");
        String string2 = bundleRequireArguments.getString("message");
        this.A01 = bundleRequireArguments.getString(FalcoACSProvider.TAG);
        DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(getContext());
        dialogC37896Hzm.A03 = 0;
        dialogC37896Hzm.A05(true);
        dialogC37896Hzm.setCancelable(true);
        dialogC37896Hzm.setCanceledOnTouchOutside(true);
        if (!TextUtils.isEmpty(string)) {
            dialogC37896Hzm.setTitle(string);
        }
        if (!TextUtils.isEmpty(string2)) {
            dialogC37896Hzm.A04(string2);
        }
        return dialogC37896Hzm;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        String str = this.A01;
        return AbstractC10760Rg.A0Z("bug_report_progress_dialog", str != null ? AbstractC10760Rg.A0Z("_", str) : "");
    }

    @Override // p000X.C4C1, androidx.fragment.app.Fragment
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        AbstractC11930Wj abstractC11930Wj = this.mHost;
        if (abstractC11930Wj != null) {
            return abstractC11930Wj.A03().cloneInContext(abstractC11930Wj.A01);
        }
        throw AnonymousClass001.A0P(AnonymousClass000.A00(320));
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.A00;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }
}

package com.facebook.messaging.accountswitch.fragment;

import android.text.Editable;
import android.widget.Button;
import android.widget.EditText;
import com.facebook.auth.login.p006ui.LoginErrorData;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class LoginApprovalDialogFragment extends BaseLoadingActionDialogFragment {
    public EditText A00;
    public LoginErrorData A01;
    public String A02;

    public static final void A06(LoginApprovalDialogFragment loginApprovalDialogFragment) {
        EditText editText = loginApprovalDialogFragment.A00;
        if (editText == null) {
            throw AnonymousClass001.A0O();
        }
        Editable text = editText.getText();
        C24750yX.A0C(text);
        boolean zA1T = C18O.A1T(text.length());
        Button button = loginApprovalDialogFragment.A03;
        if (button == null) {
            C24750yX.A0O("primaryAction");
            throw C0RU.createAndThrow();
        }
        button.setEnabled(zA1T);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_accounts_2fac";
    }
}

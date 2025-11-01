package com.facebook.messaging.accountswitch.addaccount;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC28041Cc;
import p000X.AbstractC36437HSs;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C2LH;
import p000X.C49550NqR;
import p000X.InterfaceC12750aj;
import p000X.N2V;
import p000X.OZR;

/* loaded from: classes9.dex */
public final class AddAccountDialogFragment extends BaseLoadingActionDialogFragment {
    public static boolean A0H;
    public static final C28051Cd A0I = C18O.A0K(AbstractC28041Cc.A04, "oauth_switcher_add_account_auto_logged_in/");
    public int A00;
    public CheckBox A01;
    public EditText A02;
    public EditText A03;
    public TextView A04;
    public FbUserSession A05;
    public N2V A06;
    public BetterTextView A07;
    public InterfaceC12750aj A08;
    public boolean A09;
    public final C273418w A0D = C273318u.A00(670);
    public final C273418w A0A = C273318u.A00(132363);
    public final C273418w A0E = C273318u.A00(16396);
    public final C273418w A0C = C273318u.A00(101383);
    public final C273418w A0B = C18N.A0L();
    public final C2LH A0G = (C2LH) C272118f.A01(67321);
    public final OZR A0F = new C49550NqR(this, 7);

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(AddAccountDialogFragment addAccountDialogFragment) {
        boolean z;
        Button button;
        String str;
        EditText editText = addAccountDialogFragment.A02;
        if (editText == null) {
            str = "passwordInput";
        } else if (AbstractC36437HSs.A0J(editText) <= 0) {
            z = false;
            button = ((BaseLoadingActionDialogFragment) addAccountDialogFragment).A03;
            if (button == null) {
                button.setEnabled(z);
                return;
            }
            str = "primaryAction";
        } else {
            EditText editText2 = addAccountDialogFragment.A03;
            if (editText2 == null) {
                str = "usernameInput";
            } else {
                z = true;
                if (AbstractC36437HSs.A0J(editText2) <= 0) {
                }
                button = ((BaseLoadingActionDialogFragment) addAccountDialogFragment).A03;
                if (button == null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_accounts_add";
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        N2V n2v;
        super.onActivityResult(i, i2, intent);
        if (i != 55 || (n2v = this.A06) == null || intent == null) {
            return;
        }
        n2v.A01(i2);
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1797896769);
        super.onCreate(bundle);
        this.A05 = C18P.A0L(this);
        C0DX.A08(-1088905725, iA02);
    }
}

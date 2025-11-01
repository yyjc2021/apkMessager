package com.facebook.messaging.accountswitch.fragment;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44812L6r;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2LH;
import p000X.EnumC46611MHt;
import p000X.NPK;

/* loaded from: classes9.dex */
public final class SwitchSavedAccountDialogFragment extends BaseLoadingActionDialogFragment {
    public CheckBox A00;
    public EditText A01;
    public FbUserSession A02;
    public MessengerAccountInfo A03;
    public boolean A04;
    public boolean A05;
    public final C273418w A0A = C273318u.A00(98420);
    public final C273418w A09 = C273318u.A00(101311);
    public final C273418w A07 = C273318u.A00(147693);
    public final C273418w A08 = C273318u.A00(101386);
    public final C273418w A06 = C273318u.A00(101383);
    public final C2LH A0B = (C2LH) C272118f.A01(67321);

    public static final void A06(SwitchSavedAccountDialogFragment switchSavedAccountDialogFragment) {
        EditText editText = switchSavedAccountDialogFragment.A01;
        if (editText == null) {
            throw AnonymousClass001.A0O();
        }
        boolean zA1T = C18O.A1T(AbstractC36437HSs.A0J(editText));
        Button button = ((BaseLoadingActionDialogFragment) switchSavedAccountDialogFragment).A03;
        if (button == null) {
            C24750yX.A0O("primaryAction");
            throw C0RU.createAndThrow();
        }
        button.setEnabled(zA1T);
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment
    public void A1U() {
        EnumC46611MHt enumC46611MHt;
        MessengerAccountInfo messengerAccountInfo;
        super.A1U();
        NPK npkA0b = AbstractC44812L6r.A0b(this.A0D);
        EnumC46611MHt enumC46611MHt2 = EnumC46611MHt.A3Z;
        MessengerAccountInfo messengerAccountInfo2 = this.A03;
        if (messengerAccountInfo2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        npkA0b.A0H(enumC46611MHt2, messengerAccountInfo2.A0A);
        EditText editText = this.A01;
        if (editText == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iA0J = AbstractC36437HSs.A0J(editText);
        NPK npkA0b2 = AbstractC44812L6r.A0b(this.A0D);
        if (iA0J == 0) {
            enumC46611MHt = EnumC46611MHt.A3c;
            messengerAccountInfo = this.A03;
            if (messengerAccountInfo == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            enumC46611MHt = EnumC46611MHt.A3d;
            messengerAccountInfo = this.A03;
            if (messengerAccountInfo == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        npkA0b2.A0H(enumC46611MHt, messengerAccountInfo.A0A);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "mswitch_accounts_saved";
    }

    @Override // com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1075746540);
        super.onCreate(bundle);
        this.A02 = C18P.A0L(this);
        C0DX.A08(-22758551, iA02);
    }
}

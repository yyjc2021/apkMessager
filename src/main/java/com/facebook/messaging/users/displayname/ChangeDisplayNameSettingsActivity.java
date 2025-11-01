package com.facebook.messaging.users.displayname;

import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C28231Dh;
import p000X.C33953Fym;
import p000X.GPW;
import p000X.ViewOnClickListenerC34509Gah;

/* loaded from: classes7.dex */
public final class ChangeDisplayNameSettingsActivity extends FbFragmentActivity {
    public InputMethodManager A00;
    public Toolbar A01;
    public GPW A02;

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.A2d(fragment);
        if (fragment instanceof ChangeDisplayNameSettingsFragment) {
            ((ChangeDisplayNameSettingsFragment) fragment).A05 = new C33953Fym(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A02 = (GPW) AbstractC272018e.A05(100525);
        this.A00 = (InputMethodManager) C28231Dh.A01(this, 131209);
        setContentView(C01932._name_removed__res_0x7f1e010d);
        Toolbar toolbar = (Toolbar) requireViewById(R.id._name_removed__res_0x7f0b06e1);
        this.A01 = toolbar;
        if (toolbar != null) {
            toolbar.A0L(2132029700);
            Toolbar toolbar2 = this.A01;
            if (toolbar2 != null) {
                toolbar2.A0P(ViewOnClickListenerC34509Gah.A00(this, 11));
                return;
            }
        }
        C24750yX.A0O("toolBar");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
        GPW gpw = this.A02;
        if (gpw == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        GPW.A01(gpw, "edit_name_flow_cancelled");
        InputMethodManager inputMethodManager = this.A00;
        if (inputMethodManager == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Toolbar toolbar = this.A01;
        if (toolbar == null) {
            C24750yX.A0O("toolBar");
            throw C0RU.createAndThrow();
        }
        AbstractC22359AkK.A1A(toolbar, inputMethodManager);
    }
}

package com.facebook.messaging.about;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.webview.BasicWebViewDoNotUse;
import com.facebook.widget.listview.EmptyListViewItem;
import p000X.AbstractC272018e;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.M19;
import p000X.NLN;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class MessengerAboutLicenseActivity extends FbFragmentActivity {
    public ViewGroup A00;
    public BasicWebViewDoNotUse A01;
    public EmptyListViewItem A02;
    public boolean A03;
    public NLN A04;

    public static final void A1A(MessengerAboutLicenseActivity messengerAboutLicenseActivity) {
        String str;
        ViewGroup viewGroup = messengerAboutLicenseActivity.A00;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
            BasicWebViewDoNotUse basicWebViewDoNotUse = messengerAboutLicenseActivity.A01;
            if (basicWebViewDoNotUse != null) {
                basicWebViewDoNotUse.setVisibility(8);
                EmptyListViewItem emptyListViewItem = messengerAboutLicenseActivity.A02;
                if (emptyListViewItem == null) {
                    str = "emptyItemView";
                } else {
                    emptyListViewItem.setVisibility(0);
                    messengerAboutLicenseActivity.A03 = false;
                    NLN nln = messengerAboutLicenseActivity.A04;
                    if (nln == null) {
                        str = "secureWebViewHelper";
                    } else {
                        BasicWebViewDoNotUse basicWebViewDoNotUse2 = messengerAboutLicenseActivity.A01;
                        if (basicWebViewDoNotUse2 != null) {
                            nln.A01(basicWebViewDoNotUse2, "https://m.facebook.com/legal/thirdpartynotices");
                            return;
                        }
                    }
                }
            }
            C24750yX.A0O("basicWebView");
            throw C0RU.createAndThrow();
        }
        str = "connectionErrorContainer";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0033);
        View viewA2e = A2e(R.id._name_removed__res_0x7f0b1731);
        C24750yX.A0K(viewA2e, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        Toolbar toolbar = (Toolbar) viewA2e;
        toolbar.A0L(2132026091);
        ViewOnClickListenerC48818NbV.A02(toolbar, this, 48);
        this.A01 = (BasicWebViewDoNotUse) A2e(R.id._name_removed__res_0x7f0b18b5);
        EmptyListViewItem emptyListViewItem = (EmptyListViewItem) A2e(R.id._name_removed__res_0x7f0b0016);
        this.A02 = emptyListViewItem;
        String str = "emptyItemView";
        if (emptyListViewItem != null) {
            emptyListViewItem.A0E(2132023201);
            EmptyListViewItem emptyListViewItem2 = this.A02;
            if (emptyListViewItem2 != null) {
                emptyListViewItem2.A0G(true);
                this.A00 = (ViewGroup) A2e(R.id._name_removed__res_0x7f0b055b);
                ViewOnClickListenerC48818NbV.A01(A2e(R.id._name_removed__res_0x7f0b055a), this, 47);
                BasicWebViewDoNotUse basicWebViewDoNotUse = this.A01;
                if (basicWebViewDoNotUse != null) {
                    basicWebViewDoNotUse.A06(new M19(this, 1));
                    A1A(this);
                    return;
                }
                str = "basicWebView";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        this.A04 = (NLN) AbstractC272018e.A05(101184);
    }
}

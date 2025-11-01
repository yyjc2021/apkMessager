package com.facebook.messaging.about.deactivate;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.webview.FacebookWebViewDoNotUse;
import com.facebook.widget.listview.EmptyListViewItem;
import p000X.AbstractC165607oQ;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.LJE;
import p000X.NLN;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class DeactivateMessengerActivity extends FbFragmentActivity {
    public FacebookWebViewDoNotUse A00;
    public EmptyListViewItem A01;
    public final C273418w A03 = C273318u.A00(101184);
    public final C273418w A02 = AbstractC165607oQ.A0O();

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0180);
        View viewA2e = A2e(R.id._name_removed__res_0x7f0b1731);
        C24750yX.A0K(viewA2e, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        Toolbar toolbar = (Toolbar) viewA2e;
        toolbar.A0L(2132021357);
        ViewOnClickListenerC48818NbV.A02(toolbar, this, 49);
        EmptyListViewItem emptyListViewItem = (EmptyListViewItem) A2e(R.id._name_removed__res_0x7f0b0660);
        this.A01 = emptyListViewItem;
        C24750yX.A0F(emptyListViewItem);
        emptyListViewItem.A0G(true);
        EmptyListViewItem emptyListViewItem2 = this.A01;
        C24750yX.A0F(emptyListViewItem2);
        emptyListViewItem2.A0E(2132023201);
        FacebookWebViewDoNotUse facebookWebViewDoNotUse = (FacebookWebViewDoNotUse) A2e(R.id._name_removed__res_0x7f0b0661);
        this.A00 = facebookWebViewDoNotUse;
        C24750yX.A0F(facebookWebViewDoNotUse);
        facebookWebViewDoNotUse.setFocusableInTouchMode(true);
        FacebookWebViewDoNotUse facebookWebViewDoNotUse2 = this.A00;
        C24750yX.A0F(facebookWebViewDoNotUse2);
        facebookWebViewDoNotUse2.setWebViewClient(new LJE(this, 1));
        NLN nln = (NLN) C273418w.A0D(this.A03);
        FacebookWebViewDoNotUse facebookWebViewDoNotUse3 = this.A00;
        C24750yX.A0F(facebookWebViewDoNotUse3);
        nln.A01(facebookWebViewDoNotUse3, "https://m.facebook.com/deactivate/messenger");
        setTitle(2132021357);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onRestoreInstanceState(bundle);
        FacebookWebViewDoNotUse facebookWebViewDoNotUse = this.A00;
        if (facebookWebViewDoNotUse != null) {
            facebookWebViewDoNotUse.restoreState(bundle);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        FacebookWebViewDoNotUse facebookWebViewDoNotUse = this.A00;
        if (facebookWebViewDoNotUse != null) {
            facebookWebViewDoNotUse.saveState(bundle);
        }
    }
}

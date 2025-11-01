package com.facebook.messaging.neue.nux.webview;

import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.webview.FacebookWebViewDoNotUse;
import com.facebook.widget.listview.EmptyListViewItem;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0CP;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C25126Bqt;
import p000X.C273318u;
import p000X.C273418w;
import p000X.ECG;
import p000X.ECH;
import p000X.EnumC34121dP;
import p000X.EnumC93924aW;
import p000X.InterfaceC75383cx;
import p000X.LFS;
import p000X.LJE;
import p000X.NLN;

/* loaded from: classes9.dex */
public final class NeueNuxWebViewActivity extends FbFragmentActivity implements InterfaceC75383cx {
    public C273418w A00;
    public FacebookWebViewDoNotUse A01;
    public EmptyListViewItem A02;
    public NLN A03;
    public final C273418w A04 = AbstractC165607oQ.A0O();
    public final C273418w A05 = C273318u.A01(this, 66203);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A03 = (NLN) AbstractC272018e.A05(101184);
        this.A00 = ECG.A0O(this);
        setContentView(C01932._name_removed__res_0x7f1e052e);
        LithoView lithoView = (LithoView) A2e(R.id._name_removed__res_0x7f0b0c9f);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A05);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        lithoView.A10(new C25126Bqt(null, migColorSchemeA0o, EnumC93924aW.A02, EnumC34121dP.A02, new LFS(this, 8), null, bundleA0B.getString("title_arg", ""), null, 0, true, true, false, false));
        EmptyListViewItem emptyListViewItem = (EmptyListViewItem) A2e(R.id._name_removed__res_0x7f0b07a9);
        this.A02 = emptyListViewItem;
        C24750yX.A0F(emptyListViewItem);
        emptyListViewItem.A0G(true);
        EmptyListViewItem emptyListViewItem2 = this.A02;
        C24750yX.A0F(emptyListViewItem2);
        emptyListViewItem2.A0E(2132023201);
        FacebookWebViewDoNotUse facebookWebViewDoNotUse = (FacebookWebViewDoNotUse) A2e(R.id._name_removed__res_0x7f0b1892);
        this.A01 = facebookWebViewDoNotUse;
        C24750yX.A0F(facebookWebViewDoNotUse);
        facebookWebViewDoNotUse.setFocusableInTouchMode(true);
        FacebookWebViewDoNotUse facebookWebViewDoNotUse2 = this.A01;
        C24750yX.A0F(facebookWebViewDoNotUse2);
        facebookWebViewDoNotUse2.setWebViewClient(new LJE(this, 3));
        Bundle bundleA0B2 = AbstractC22356AkH.A0B(this);
        C24750yX.A0F(bundleA0B2);
        String string = bundleA0B2.getString("uri_arg", "");
        Uri uri = C0CP.A00;
        if (C0CP.A04(string != null ? Uri.parse(string) : null)) {
            NLN nln = this.A03;
            if (nln == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            FacebookWebViewDoNotUse facebookWebViewDoNotUse3 = this.A01;
            C24750yX.A0F(facebookWebViewDoNotUse3);
            nln.A01(facebookWebViewDoNotUse3, string);
            return;
        }
        C273418w c273418w = this.A00;
        if (c273418w == null) {
            C24750yX.A0O("toaster");
            throw C0RU.createAndThrow();
        }
        AbstractC165617oR.A1T(ECH.A0e(c273418w), 2132023194);
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        C24750yX.A0G(menuItem, 0);
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onRestoreInstanceState(bundle);
        FacebookWebViewDoNotUse facebookWebViewDoNotUse = this.A01;
        if (facebookWebViewDoNotUse != null) {
            facebookWebViewDoNotUse.restoreState(bundle);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        FacebookWebViewDoNotUse facebookWebViewDoNotUse = this.A01;
        if (facebookWebViewDoNotUse != null) {
            facebookWebViewDoNotUse.saveState(bundle);
        }
    }
}

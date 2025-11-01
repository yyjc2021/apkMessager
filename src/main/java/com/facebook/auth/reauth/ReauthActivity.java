package com.facebook.auth.reauth;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import java.util.concurrent.CancellationException;
import p000X.AbstractC08940Hq;
import p000X.AbstractC36438HSt;
import p000X.C0A7;
import p000X.C0X0;
import p000X.C18N;
import p000X.C1C7;
import p000X.C49188Niv;
import p000X.ECF;
import p000X.LT6;
import p000X.ORN;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public class ReauthActivity extends FbFragmentActivity implements ORN {
    public LT6 A00;
    public C49188Niv A01;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e06b2);
        Toolbar toolbar = (Toolbar) A2e(R.id._name_removed__res_0x7f0b1731);
        toolbar.A0L(2132031425);
        ViewOnClickListenerC48818NbV.A02(toolbar, this, 0);
        C0X0 c0x0BH4 = BH4();
        this.A00 = new LT6();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("message", getIntent().getStringExtra("message"));
        this.A00.setArguments(bundleA0G);
        C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
        c0a7A0F.A0O(this.A00, R.id._name_removed__res_0x7f0b12a6);
        c0a7A0F.A06();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        this.A01 = (C49188Niv) C1C7.A04(AbstractC36438HSt.A0Z(this), 131921);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
        C49188Niv c49188Niv = this.A01;
        Preconditions.checkNotNull(c49188Niv);
        c49188Niv.A06.onFailure(new CancellationException("Cancelled"));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        boolean zOnCreateOptionsMenu = super.onCreateOptionsMenu(menu);
        menu.clear();
        return zOnCreateOptionsMenu;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }
}

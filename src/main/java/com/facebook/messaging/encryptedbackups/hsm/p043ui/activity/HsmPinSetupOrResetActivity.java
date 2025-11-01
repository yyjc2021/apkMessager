package com.facebook.messaging.encryptedbackups.hsm.p043ui.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.EotrPinCodeSetupFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import kotlin.Deprecated;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC26376CcS;
import p000X.AbstractC26400Ccr;
import p000X.AnonymousClass016;
import p000X.C0A7;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27634Cz1;
import p000X.C29688Dwh;
import p000X.C36453HTn;
import p000X.DMU;
import p000X.EnumC25999CMt;

/* loaded from: classes6.dex */
public final class HsmPinSetupOrResetActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public final C273418w A01 = AbstractC22354AkF.A0U(this);
    public final C273418w A02 = AbstractC22354AkF.A0C();
    public final C273418w A04 = AbstractC22354AkF.A0K();
    public final C273418w A03 = C273518x.A00(82194);
    public final C0K4 A05 = AnonymousClass016.A01(C29688Dwh.A01(this, 1));

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0286);
        this.A00 = AbstractC22360AkL.A0J(this, this.A02);
        C18P.A11(A2e(R.id._name_removed__res_0x7f0b08f6), AbstractC165627oS.A0o(this.A01));
        ((C36453HTn) this.A05.getValue()).A01(this);
        if (bundle == null) {
            Bundle bundleA0G = C18N.A0G();
            boolean booleanExtra = getIntent().getBooleanExtra("reset_pin", false);
            Intent intent = getIntent();
            C24750yX.A0G(intent, 0);
            EnumC25999CMt enumC25999CMtA00 = AbstractC26376CcS.A00(intent.getStringExtra("ENTRY_POINT"));
            bundleA0G.putBoolean("reset_pin", booleanExtra);
            boolean booleanExtra2 = getIntent().getBooleanExtra("is_eotr_flow", false);
            bundleA0G.putBoolean("from_setting", getIntent().getBooleanExtra("from_setting", false));
            bundleA0G.putBoolean("is_eotr_flow", booleanExtra2);
            bundleA0G.putString("ENTRY_POINT_KEY", String.valueOf(enumC25999CMtA00));
            bundleA0G.putBoolean("show_success_bottomsheet", getIntent().getBooleanExtra("show_success_bottomsheet", false));
            bundleA0G.putBoolean("is_from_deep_link", getIntent().getBooleanExtra("is_from_deep_link", false));
            Fragment eotrPinCodeSetupFragment = booleanExtra2 ? new EotrPinCodeSetupFragment() : new HsmPinCodeSetupFragment();
            eotrPinCodeSetupFragment.setArguments(bundleA0G);
            if (enumC25999CMtA00 == EnumC25999CMt.A09 || enumC25999CMtA00 == EnumC25999CMt.A0Y) {
                ((C27634Cz1) C273418w.A0D(this.A03)).A00(enumC25999CMtA00, booleanExtra);
            } else {
                DMU dmuA0T = AbstractC22357AkI.A0T(this.A04);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                if (enumC25999CMtA00 == null) {
                    enumC25999CMtA00 = EnumC25999CMt.A0f;
                }
                DMU.A01(fbUserSession, dmuA0T, enumC25999CMtA00, null, null);
            }
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0O(eotrPinCodeSetupFragment, R.id._name_removed__res_0x7f0b08f6);
            c0a7A0F.A06();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (AbstractC26400Ccr.A00(this)) {
            return;
        }
        super.onBackPressed();
    }
}

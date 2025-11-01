package com.facebook.messaging.encryptedbackups.nux.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.base.fragment.DefaultNavigableFragmentController;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupSettingRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.NuxLoadingFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.io.Serializable;
import java.util.Map;
import kotlin.Deprecated;
import p000X.AbstractC071909t;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C46093Lq2;
import p000X.C78603ky;
import p000X.CJR;
import p000X.CRC;
import p000X.D54;
import p000X.DAP;
import p000X.DHN;
import p000X.DMR;
import p000X.DMU;
import p000X.EnumC26000CMu;
import p000X.LSz;
import p000X.NEZ;

/* loaded from: classes6.dex */
public final class EncryptedBackupsNuxActivity extends FbFragmentActivity {
    public static final Map A03 = AbstractC165637oT.A0z(CJR.A02, EnumC26000CMu.A0J, C18N.A17(CJR.A04, EnumC26000CMu.A14), C18N.A17(CJR.A03, EnumC26000CMu.A15));
    public DefaultNavigableFragmentController A00;
    public final C273418w A01 = AbstractC22354AkF.A0U(this);
    public final C273418w A02 = C273518x.A00(82167);

    private final CJR A1A() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null && (string = extras.getString("initial_state")) != null) {
            for (CJR cjr : CJR.values()) {
                if (C24750yX.areEqual(cjr.name(), string)) {
                    return cjr;
                }
            }
        }
        throw AnonymousClass001.A0L("please create nux activity by getIntent, missing initial_state");
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.A2d(fragment);
        if (fragment instanceof LSz) {
            ((LSz) fragment).A01 = new DHN(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        C03R[] c03rArrA1b;
        Bundle extras;
        C46093Lq2 c46093Lq2A00;
        Bundle extras2;
        Bundle extras3;
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e01d0);
        C18P.A11(A2e(R.id._name_removed__res_0x7f0b07ad), AbstractC165627oS.A0o(this.A01));
        AbstractC22357AkI.A17(this, A2g());
        Fragment fragmentA0X = BH4().A0X(R.id._name_removed__res_0x7f0b07b0);
        C24750yX.A0K(fragmentA0X, "null cannot be cast to non-null type com.facebook.base.fragment.DefaultNavigableFragmentController");
        this.A00 = (DefaultNavigableFragmentController) fragmentA0X;
        if (bundle == null) {
            CJR cjrA1A = A1A();
            Intent intent = getIntent();
            boolean z = (intent == null || (extras3 = intent.getExtras()) == null) ? false : extras3.getBoolean("is_from_deep_link");
            Object obj = A03.get(cjrA1A);
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            EnumC26000CMu enumC26000CMu = (EnumC26000CMu) obj;
            Intent intent2 = getIntent();
            String string = (intent2 == null || (extras2 = intent2.getExtras()) == null) ? null : extras2.getString("entry_point_key");
            CRC crc = (CRC) AbstractC29061Hl.A06(A2g(), 82182);
            DefaultNavigableFragmentController defaultNavigableFragmentController = this.A00;
            if (defaultNavigableFragmentController == null) {
                C24750yX.A0O("fragmentController");
                throw C0RU.createAndThrow();
            }
            if (enumC26000CMu.ordinal() != 2) {
                c03rArrA1b = AbstractC22356AkH.A1b("entry_point_key", string, AbstractC22357AkI.A13("is_from_deep_link", z));
            } else {
                Intent intent3 = getIntent();
                Serializable serializable = (intent3 == null || (extras = intent3.getExtras()) == null) ? null : extras.getSerializable("is_generate_new_recovery_code_flow");
                C24750yX.A0K(serializable, C18M.A00(1));
                c03rArrA1b = new C03R[]{C18N.A17("is_generate_new_recovery_code_flow", serializable), AbstractC22357AkI.A13("is_from_deep_link", z), C18N.A17("entry_point_key", string)};
            }
            Bundle bundleA00 = AbstractC071909t.A00(c03rArrA1b);
            D54 d54 = (D54) C273418w.A0D(crc.A00);
            String str = enumC26000CMu.key;
            C24750yX.A0G(str, 0);
            if (str.equals(EnumC26000CMu.A14.key) || str.equals(EnumC26000CMu.A15.key)) {
                c46093Lq2A00 = D54.A00(bundleA00, d54.A00, d54, NuxLoadingFragment.class, str);
            } else {
                if (!str.equals(EnumC26000CMu.A0J.key)) {
                    throw C18O.A0W("Improper initial intent arguments: ", str);
                }
                C273418w.A0D(d54.A02);
                c46093Lq2A00 = DAP.A01(null, EbSetupSettingRecoveryCodeFragment.class, false);
            }
            if (c46093Lq2A00 == null) {
                throw AnonymousClass001.A0O();
            }
            Class cls = c46093Lq2A00.A01;
            C24750yX.A0G(cls, 0);
            Intent intent4 = new NEZ(cls).A00;
            intent4.putExtra("com.facebook.fragment.BUNDLE_EXTRAS", bundleA00);
            LSz.A02(intent4, defaultNavigableFragmentController, null);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A39() {
        return false;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        DefaultNavigableFragmentController defaultNavigableFragmentController = this.A00;
        if (defaultNavigableFragmentController == null) {
            C24750yX.A0O("fragmentController");
            throw C0RU.createAndThrow();
        }
        if (defaultNavigableFragmentController.A1X()) {
            return;
        }
        int iOrdinal = A1A().ordinal();
        if (iOrdinal == 0) {
            ((DMU) C272118f.A01(82187)).A03();
        } else if (iOrdinal == 1) {
            DMR dmrA0a = AbstractC22359AkK.A0a();
            FbUserSession fbUserSessionA2g = A2g();
            boolean zA01 = ((C78603ky) C273418w.A0D(this.A02)).A01(A2g());
            C24750yX.A0G(fbUserSessionA2g, 0);
            if (dmrA0a.A01) {
                if (zA01) {
                    dmrA0a.A08("EXIT_WITH_BACK_BUTTON");
                } else {
                    dmrA0a.A01(fbUserSessionA2g, "EXIT_WITH_BACK_BUTTON");
                }
            }
        }
        super.onBackPressed();
    }
}

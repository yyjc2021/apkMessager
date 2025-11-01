package com.facebook.messaging.encryptedbackups.nux.activity;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSettingPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupMoreOptionFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import kotlin.Deprecated;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26400Ccr;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass223;
import p000X.C0A7;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27442CvB;
import p000X.C29688Dwh;
import p000X.C36453HTn;
import p000X.CK8;

/* loaded from: classes6.dex */
public final class EncryptedBackupsTltvFlowActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public final C273418w A01 = AbstractC22354AkF.A0U(this);
    public final C273418w A02 = AbstractC22354AkF.A0C();
    public final C273418w A03 = C273318u.A00(82170);
    public final C273418w A04 = AbstractC22354AkF.A0E();
    public final C0K4 A05 = AnonymousClass016.A01(C29688Dwh.A01(this, 46));

    /* JADX WARN: Removed duplicated region for block: B:27:0x009f  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        String string;
        Integer num;
        C0A7 c0a7A0F;
        int i;
        Fragment ebSettingPinSetupFragment;
        String str;
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e01ce);
        this.A00 = AbstractC22361AkM.A0B(this);
        C18P.A11(A2e(R.id._name_removed__res_0x7f0b07ae), AbstractC165627oS.A0o(this.A01));
        ((C36453HTn) this.A05.getValue()).A01(this);
        if (bundle == null) {
            Bundle bundleA0B = AbstractC22356AkH.A0B(this);
            if (bundleA0B == null || (string = bundleA0B.getString("USER_FLOW_ARG")) == null) {
                throw AnonymousClass001.A0O();
            }
            if (string.equals("DEFAULT")) {
                num = C0RG.A00;
            } else if (string.equals("ADVANCED_OPTION")) {
                num = C0RG.A01;
            } else if (string.equals("SETUP_BACKUP_SETTING")) {
                num = C0RG.A0C;
            } else {
                if (!string.equals("PIN")) {
                    throw AnonymousClass001.A0L(string);
                }
                num = C0RG.A0N;
            }
            int iIntValue = num.intValue();
            if (iIntValue != 0 && iIntValue != 3) {
                AnonymousClass223 anonymousClass223A0V = AbstractC22357AkI.A0V(this.A04);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    if (anonymousClass223A0V.A0L(fbUserSession)) {
                        C27442CvB c27442CvB = (C27442CvB) C273418w.A0D(this.A03);
                        FbUserSession fbUserSession2 = this.A00;
                        if (fbUserSession2 != null) {
                            CK8 ck8 = c27442CvB.A00(fbUserSession2) ? CK8.A03 : CK8.A04;
                            c0a7A0F = AbstractC22357AkI.A0F(this);
                            i = R.id._name_removed__res_0x7f0b07af;
                            ebSettingPinSetupFragment = new EbSetupMoreOptionFragment();
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putBoolean("IS_FROM_SETTING", true);
                            bundleA0G.putString("PREFERRED_OPTION", ck8.toString());
                            ebSettingPinSetupFragment.setArguments(bundleA0G);
                            str = "Advanced_Option";
                        }
                    }
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            c0a7A0F = AbstractC22357AkI.A0F(this);
            i = R.id._name_removed__res_0x7f0b07af;
            ebSettingPinSetupFragment = new EbSettingPinSetupFragment();
            str = "Default_Option";
            c0a7A0F.A0S(ebSettingPinSetupFragment, str, i);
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

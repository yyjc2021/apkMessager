package com.facebook.dialtone.activity;

import android.os.Bundle;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import p000X.AbstractC08940Hq;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1O2;
import p000X.C271818c;
import p000X.C2R7;
import p000X.C35291fi;
import p000X.C37645HuK;
import p000X.InterfaceC44081Kqm;
import p000X.InterfaceC83863v3;
import p000X.K09;

/* loaded from: classes8.dex */
public class DialtoneWifiInterstitialActivity extends FbFragmentActivity implements InterfaceC83863v3, InterfaceC44081Kqm {
    public FbUserSession A00;
    public final C0M4 A01 = AbstractC36436HSr.A0d();
    public final C0M4 A02 = C271818c.A00(65723);
    public final C0M4 A04 = AbstractC36437HSs.A0g();
    public final C0M4 A03 = AbstractC36436HSr.A0b();

    public static void A1A(DialtoneWifiInterstitialActivity dialtoneWifiInterstitialActivity, String str) {
        C2R7 c2r7 = new C2R7(str);
        c2r7.A0E("pigeon_reserved_keyword_module", "dialtone");
        c2r7.A0E("carrier_id", C18N.A0b(dialtoneWifiInterstitialActivity.A04).A09(C1O2.NORMAL));
        C35291fi c35291fi = (C35291fi) dialtoneWifiInterstitialActivity.A02.get();
        if (C37645HuK.A00 == null) {
            synchronized (C37645HuK.class) {
                if (C37645HuK.A00 == null) {
                    C37645HuK.A00 = new C37645HuK(c35291fi);
                }
            }
        }
        C37645HuK.A00.A03(c2r7);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        setContentView(R.layout._name_removed__res_0x7f0e0004);
        TextView textViewA0m = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b1718);
        String string = getString(2132021651);
        textViewA0m.setText(string);
        textViewA0m.setContentDescription(string);
        TextView textViewA0m2 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b0695);
        String strA04 = AbstractC36435HSq.A12(this.A03).A04(this.A00, "to_use_facebook_text_mode", C18O.A0f(this, C18N.A0b(this.A04).A0G(C1O2.DIALTONE, getString(2132021636)), 2132021650));
        textViewA0m2.setText(strA04);
        textViewA0m2.setContentDescription(strA04);
        K09.A01(A2e(R.id._name_removed__res_0x7f0b0fd3), this, 13);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "dialtone_wifi_interstitial";
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        AbstractC93734aB.A0S(this.A01).A09(C0RG.A02);
        super.onBackPressed();
        A1A(this, C18M.A00(1227));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-784858113);
        super.onPause();
        A1A(this, C18M.A00(1228));
        C0DX.A07(144944523, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1526256487);
        super.onResume();
        A1A(this, C18M.A00(1229));
        C0DX.A07(360583960, iA00);
    }
}

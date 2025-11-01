package com.facebook.fxcropapp;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.TextView;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fxcrop.SimpleCropView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbButton;
import p000X.AbstractC165607oQ;
import p000X.AbstractC48586NBb;
import p000X.AbstractC48607NBz;
import p000X.C07950Cz;
import p000X.C24750yX;
import p000X.C47717Mn2;
import p000X.C49355Nmf;
import p000X.HTZ;
import p000X.InterfaceC33671cR;
import p000X.JD1;
import p000X.LHW;
import p000X.NLT;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class CropActivity extends FbFragmentActivity implements InterfaceC33671cR {
    public static final float A02 = JD1.A00(16);
    public SimpleCropView A00;
    public FbButton A01;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String string;
        String string2;
        String string3;
        if (C07950Cz.A03().A04(this, getIntent(), this)) {
            super.A31(bundle);
            setContentView(C01932._name_removed__res_0x7f1e072b);
            String str = "";
            Parcelable parcelableExtra = getIntent().getParcelableExtra("");
            C24750yX.A0F(parcelableExtra);
            Uri uri = (Uri) parcelableExtra;
            SimpleCropView simpleCropView = (SimpleCropView) findViewById(R.id._name_removed__res_0x7f0b14a0);
            this.A00 = simpleCropView;
            if (simpleCropView != null && uri != null) {
                simpleCropView.A09 = uri;
                NLT.A06.A01(simpleCropView.getContext(), uri, new C49355Nmf(simpleCropView), "LOAD_SMALL_BITMAP_FOR_EDITING_PREVIEW", false, false);
            }
            TextView textView = (TextView) findViewById(R.id._name_removed__res_0x7f0b03de);
            if (textView != null) {
                HTZ htz = AbstractC48607NBz.A03;
                String str2 = "";
                if (htz != null && (string3 = htz.getString(35)) != null) {
                    str2 = string3;
                }
                textView.setText(str2);
                ViewOnClickListenerC48818NbV.A01(textView, this, 44);
            }
            TextView textView2 = (TextView) findViewById(R.id._name_removed__res_0x7f0b06ef);
            if (textView2 != null) {
                HTZ htz2 = AbstractC48607NBz.A03;
                String str3 = "";
                if (htz2 != null && (string2 = htz2.getString(36)) != null) {
                    str3 = string2;
                }
                textView2.setText(str3);
                ViewOnClickListenerC48818NbV.A01(textView2, this, 45);
            }
            FbButton fbButton = (FbButton) findViewById(R.id._name_removed__res_0x7f0b134d);
            this.A01 = fbButton;
            if (fbButton != null) {
                HTZ htz3 = AbstractC48607NBz.A03;
                if (htz3 != null && (string = htz3.getString(38)) != null) {
                    str = string;
                }
                fbButton.setText(str);
                FbButton fbButton2 = this.A01;
                if (fbButton2 != null) {
                    AbstractC165607oQ.A1E(this, fbButton2, 2132031071);
                }
                FbButton fbButton3 = this.A01;
                if (fbButton3 != null) {
                    ViewOnClickListenerC48818NbV.A01(fbButton3, this, 46);
                }
                String strA00 = AbstractC48607NBz.A00(43);
                C47717Mn2 c47717Mn2 = new C47717Mn2(this);
                LHW lhw = new LHW();
                lhw.A02 = strA00;
                lhw.A01 = c47717Mn2;
                lhw.A00 = null;
                lhw.execute(new Void[0]);
            }
            overridePendingTransition(R.anim._name_removed__res_0x7f010052, R.anim._name_removed__res_0x7f010053);
            AbstractC48586NBb.A01("ON_SHOWN_CROPPER");
        }
    }
}

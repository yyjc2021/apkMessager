package com.facebook.smartcapture.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.logging.SelfieCaptureStep;
import com.facebook.smartcapture.p109ui.DefaultSelfieCaptureUi;
import p000X.AbstractC08530Ft;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36554HYh;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC53209Q7a;
import p000X.AbstractC53307QBn;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.HOO;
import p000X.Js3;
import p000X.P4e;

/* loaded from: classes10.dex */
public final class SelfieCapturePermissionsActivity extends BaseSelfieCaptureActivity implements HOO {
    public int A00;
    public P4e A01;
    public boolean A02;

    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity
    public void A2g() {
        Integer numA02 = A2e().A02();
        if (numA02 == null || numA02.intValue() != 1) {
            super.A2g();
            return;
        }
        int color = getColor(C01872._name_removed__res_0x7f18000c);
        Js3.A01(this, color, color);
        if (Js3.A03(this)) {
            getWindow().setStatusBarColor(color);
            getWindow().setNavigationBarColor(color);
            AbstractC22355AkG.A0B(this).setSystemUiVisibility(1280);
        }
    }

    @Override // p000X.HOO
    public void BsB() {
        this.A00++;
        if (!this.A02) {
            AbstractC36554HYh.A06(this, new String[]{"android.permission.CAMERA"}, 10);
            return;
        }
        Intent intent = new Intent(AbstractC44809L6o.A00(4));
        intent.setData(Uri.fromParts("package", getPackageName(), null));
        startActivityForResult(intent, 2);
        BaseSelfieCaptureActivity.A00(this).logPermissionNeverAskAgain();
    }

    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            setResult(i2, intent);
            finish();
        }
    }

    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        String string;
        String string2;
        String string3;
        int iA00 = C0DX.A00(-906699008);
        if (AbstractC44815L6u.A1T(this)) {
            super.onCreate(bundle);
            setContentView(C01932._name_removed__res_0x7f1e0711);
            if (AbstractC08530Ft.A00(this, AbstractC53307QBn.A00[0]) != 0) {
                if (bundle == null) {
                    DefaultSelfieCaptureUi defaultSelfieCaptureUi = this.A06;
                    String string4 = null;
                    if (defaultSelfieCaptureUi == null) {
                        A2j("SmartCaptureUi is null", null);
                        IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("SmartCaptureUi must not be null");
                        C0DX.A07(-1484077836, iA00);
                        throw illegalStateExceptionA0P;
                    }
                    try {
                        this.A01 = (P4e) defaultSelfieCaptureUi.A00().newInstance();
                        Bundle bundle2 = A2e().A03;
                        P4e p4e = this.A01;
                        C24750yX.A0F(p4e);
                        String str = A2e().A0T;
                        String str2 = A2e().A0P;
                        if (bundle2 != null) {
                            string = bundle2.getString("challenge_use_case");
                            string2 = bundle2.getString("av_session_id");
                            string3 = bundle2.getString("flow_id");
                            string4 = bundle2.getString("product_surface");
                        } else {
                            string = null;
                            string2 = null;
                            string3 = null;
                        }
                        p4e.A00(str, str2, string, string2, string3, string4);
                        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                        P4e p4e2 = this.A01;
                        C24750yX.A0F(p4e2);
                        c0a7A0F.A0P(p4e2, R.id._name_removed__res_0x7f0b08f6);
                        c0a7A0F.A06();
                    } catch (IllegalAccessException | InstantiationException e) {
                        A2j(e.getMessage(), e);
                    }
                }
                A2g();
                i = -2560216;
            } else {
                A2h(AbstractC53209Q7a.A00(this, A2e(), SelfieCaptureStep.PERMISSIONS), SelfieCaptureStep.CAPTURE);
                i = -110895599;
            }
        } else {
            finish();
            i = -351049216;
        }
        C0DX.A07(i, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        C24750yX.A0H(strArr, 1, iArr);
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 10 || iArr.length <= 0) {
            return;
        }
        int iA0G = AbstractC50863Ofy.A0G(iArr);
        if (iA0G == 0) {
            BaseSelfieCaptureActivity.A00(this).logPermissionGrant(this.A00);
        } else if (iA0G == -1) {
            BaseSelfieCaptureActivity.A00(this).logPermissionReject();
            if (AbstractC36554HYh.A07(this, "android.permission.CAMERA")) {
                return;
            }
            this.A02 = true;
        }
    }

    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1334803524);
        super.onResume();
        if (AbstractC08530Ft.A00(this, AbstractC53307QBn.A00[0]) == 0 && this.A01 != null) {
            A2h(AbstractC53209Q7a.A00(this, A2e(), SelfieCaptureStep.PERMISSIONS), SelfieCaptureStep.CAPTURE);
        }
        C0DX.A07(543765449, iA00);
    }
}

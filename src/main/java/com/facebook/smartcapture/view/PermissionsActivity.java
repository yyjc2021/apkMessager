package com.facebook.smartcapture.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.logging.CancelReason;
import com.facebook.smartcapture.logging.IdCaptureStep;
import com.facebook.smartcapture.p109ui.DefaultIdCaptureUi;
import p000X.AbstractC08530Ft;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36554HYh;
import p000X.AbstractC44809L6o;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC53307QBn;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.HOO;
import p000X.Js3;
import p000X.P4e;

/* loaded from: classes10.dex */
public final class PermissionsActivity extends IdCaptureBaseActivity implements HOO {
    public boolean A00;
    public int A01;
    public P4e A02;
    public boolean A03;

    @Override // p000X.HOO
    public void BsB() {
        this.A01++;
        if (!this.A03) {
            AbstractC36554HYh.A06(this, new String[]{"android.permission.CAMERA"}, 10);
            return;
        }
        Intent intent = new Intent(AbstractC44809L6o.A00(4));
        intent.setData(Uri.fromParts("package", getPackageName(), null));
        startActivityForResult(intent, 2);
        A2f().logPermissionNeverAskAgain();
    }

    @Override // com.facebook.smartcapture.view.IdCaptureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            setResult(i2, intent);
            finish();
        }
    }

    @Override // com.facebook.smartcapture.view.IdCaptureBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        A2f().logFlowCancel(CancelReason.SYSTEM_BACK_BUTTON);
        super.onBackPressed();
    }

    @Override // com.facebook.smartcapture.view.IdCaptureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        String string;
        String string2;
        String string3;
        String string4;
        int iA00 = C0DX.A00(2086729728);
        super.onCreate(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0633);
        boolean booleanExtra = getIntent().getBooleanExtra("permissions_activity_force_show", false);
        this.A00 = booleanExtra;
        if (booleanExtra || AbstractC08530Ft.A00(this, AbstractC53307QBn.A00[0]) != 0) {
            if (bundle == null) {
                DefaultIdCaptureUi defaultIdCaptureUi = this.A08;
                String string5 = null;
                if (defaultIdCaptureUi == null) {
                    A2f().logError("IdCaptureUi is null", null);
                    IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("IdCaptureUi must not be null");
                    C0DX.A07(1746595195, iA00);
                    throw illegalStateExceptionA0P;
                }
                try {
                    P4e p4e = (P4e) defaultIdCaptureUi.A01().newInstance();
                    Bundle bundle2 = A2e().A03;
                    String str = A2e().A0J;
                    if (bundle2 != null) {
                        string = bundle2.getString("challenge_id");
                        string2 = bundle2.getString("challenge_use_case");
                        string3 = bundle2.getString("av_session_id");
                        string4 = bundle2.getString("flow_id");
                        string5 = bundle2.getString("product_surface");
                    } else {
                        string = null;
                        string2 = null;
                        string3 = null;
                        string4 = null;
                    }
                    p4e.A00(str, string, string2, string3, string4, string5);
                    C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                    c0a7A0F.A0P(p4e, R.id._name_removed__res_0x7f0b110d);
                    c0a7A0F.A06();
                    this.A02 = p4e;
                } catch (IllegalAccessException | InstantiationException e) {
                    A2f().logError(e.toString(), e.getMessage(), e);
                }
            }
            if (this.A06 == IdCaptureStep.INITIAL) {
                A2f().logFlowStart();
            }
            A2f().logPermissionExplain();
            int iA002 = Js3.A00(this, getColor(android.R.color.transparent));
            Js3.A01(this, iA002, iA002);
            i = -1742291520;
        } else {
            Intent intentA00 = IdCaptureActivity.A07.A00(this, super.A01, A2e(), IdCaptureStep.PERMISSIONS);
            this.A05 = IdCaptureStep.FIRST_PHOTO_CAPTURE;
            startActivityForResult(intentA00, 1);
            i = -1626083041;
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
            A2f().logPermissionGrant(this.A01);
        } else if (iA0G == -1) {
            A2f().logPermissionReject();
            if (AbstractC36554HYh.A07(this, "android.permission.CAMERA")) {
                return;
            }
            this.A03 = true;
        }
    }

    @Override // com.facebook.smartcapture.view.IdCaptureBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1928878986);
        super.onResume();
        if (!this.A00 && AbstractC08530Ft.A00(this, AbstractC53307QBn.A00[0]) == 0 && this.A02 != null) {
            Intent intentA00 = IdCaptureActivity.A07.A00(this, super.A01, A2e(), IdCaptureStep.PERMISSIONS);
            this.A05 = IdCaptureStep.FIRST_PHOTO_CAPTURE;
            startActivityForResult(intentA00, 1);
        }
        C0DX.A07(-795199342, iA00);
    }
}

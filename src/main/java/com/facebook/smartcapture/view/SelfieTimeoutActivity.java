package com.facebook.smartcapture.view;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.p109ui.DefaultSelfieCaptureUi;
import p000X.AbstractC22357AkI;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.HME;
import p000X.Js3;

/* loaded from: classes10.dex */
public final class SelfieTimeoutActivity extends BaseSelfieCaptureActivity implements HME {
    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        DefaultSelfieCaptureUi defaultSelfieCaptureUi;
        int iA00 = C0DX.A00(361467093);
        super.onCreate(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0711);
        try {
            defaultSelfieCaptureUi = this.A06;
        } catch (IllegalAccessException | InstantiationException e) {
            A2j(e.getMessage(), e);
        }
        if (defaultSelfieCaptureUi == null) {
            A2j("SmartCaptureUi is null", null);
            IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("SmartCaptureUi must not be null");
            C0DX.A07(111281715, iA00);
            throw illegalStateExceptionA0P;
        }
        Fragment fragment = (Fragment) defaultSelfieCaptureUi.A02().newInstance();
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        c0a7A0F.A0P(fragment, R.id._name_removed__res_0x7f0b08f6);
        c0a7A0F.A06();
        int iA002 = Js3.A00(this, getColor(android.R.color.transparent));
        Js3.A01(this, iA002, iA002);
        C0DX.A07(-316789280, iA00);
    }
}

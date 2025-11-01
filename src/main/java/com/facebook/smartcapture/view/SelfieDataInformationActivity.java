package com.facebook.smartcapture.view;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.p109ui.consent.ResolvedConsentTextsProvider;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36434HSp;
import p000X.AbstractC44815L6u;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C18N;
import p000X.C39020Ies;

/* loaded from: classes10.dex */
public final class SelfieDataInformationActivity extends BaseSelfieCaptureActivity {
    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        Fragment fragment;
        Parcelable parcelable;
        int iA00 = C0DX.A00(143707883);
        if (AbstractC44815L6u.A1T(this)) {
            super.onCreate(bundle);
            setContentView(C01932._name_removed__res_0x7f1e0711);
            if (this.A06 == null) {
                A2j("SmartCaptureUi is null", null);
                IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("SmartCaptureUi must not be null");
                C0DX.A07(905598511, iA00);
                throw illegalStateExceptionA0P;
            }
            try {
                fragment = (Fragment) C39020Ies.class.newInstance();
                Bundle extras = getIntent().getExtras();
                parcelable = extras != null ? extras.getParcelable("texts_provider") : null;
            } catch (IllegalAccessException | InstantiationException e) {
                A2j(e.getMessage(), e);
            }
            if (!(parcelable instanceof ResolvedConsentTextsProvider) || parcelable == null) {
                IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L(AbstractC36434HSp.A00(226));
                C0DX.A07(524885099, iA00);
                throw illegalArgumentExceptionA0L;
            }
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("texts_provider", parcelable);
            fragment.setArguments(bundleA0G);
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0P(fragment, R.id._name_removed__res_0x7f0b08f6);
            c0a7A0F.A06();
            A2g();
            i = 2052269366;
        } else {
            finish();
            i = -444045952;
        }
        C0DX.A07(i, iA00);
    }
}

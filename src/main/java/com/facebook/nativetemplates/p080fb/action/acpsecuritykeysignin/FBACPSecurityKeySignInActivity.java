package com.facebook.nativetemplates.p080fb.action.acpsecuritykeysignin;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Base64;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10740Re;
import p000X.AbstractC21730s9;
import p000X.AbstractC22352AkD;
import p000X.AbstractC29151Hw;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.AbstractC63332tk;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass001;
import p000X.AnonymousClass416;
import p000X.C0FX;
import p000X.C0S5;
import p000X.C18960nH;
import p000X.C1ZW;
import p000X.C24750yX;
import p000X.C41O;
import p000X.C48852Nc9;
import p000X.C49900O3c;
import p000X.C49906O3o;
import p000X.ECa;
import p000X.InterfaceC33671cR;
import p000X.LGF;
import p000X.LGG;
import p000X.M8C;
import p000X.O2Y;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FBACPSecurityKeySignInActivity extends FbFragmentActivity implements InterfaceC33671cR {
    public final AbstractC10740Re A00 = registerForActivityResult(new C0S5(), new C48852Nc9(this, 3));
    public final String A01 = "FBACPSecurityKeySignInActivity";

    public static final JSONObject A1A(AuthenticatorAssertionResponse authenticatorAssertionResponse) throws JSONException {
        String strA03 = AbstractC29151Hw.A02.A03(authenticatorAssertionResponse.A01.A05());
        String strEncodeToString = Base64.encodeToString(authenticatorAssertionResponse.A02.A05(), 2);
        String strEncodeToString2 = Base64.encodeToString(authenticatorAssertionResponse.A03.A05(), 2);
        byte[] bArrA1Z = AbstractC44814L6t.A1Z(authenticatorAssertionResponse.A04);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("authenticator_data", strEncodeToString);
        jSONObjectA15.put("client_data_json", strA03);
        jSONObjectA15.put("signature", strEncodeToString2);
        String string = bArrA1Z != null ? bArrA1Z.toString() : null;
        if (string == null) {
            string = "";
        }
        jSONObjectA15.put("user_handle", string);
        String strA032 = AbstractC29151Hw.A03.A03(authenticatorAssertionResponse.A00.A05());
        C24750yX.A0F(strA032);
        String strA01 = AbstractC22352AkD.A0y(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR).A01(AbstractC22352AkD.A0y("/").A01(strA032, "_"), "");
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        jSONObjectA152.put("credential_id", strA01);
        jSONObjectA152.put("raw_id", strA01);
        jSONObjectA152.put("type", "public-key");
        jSONObjectA152.put("response", jSONObjectA15);
        return jSONObjectA152;
    }

    public static final void A1B(FBACPSecurityKeySignInActivity fBACPSecurityKeySignInActivity, Integer num, String str) {
        Intent intentA03 = AbstractC76803hP.A03();
        AbstractC21730s9.A00.A00(fBACPSecurityKeySignInActivity, intentA03, 0);
        intentA03.putExtra("extra_result_error_code", num);
        intentA03.putExtra("extra_result_error_message", str);
        fBACPSecurityKeySignInActivity.finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("extra_challenge");
        String stringExtra2 = intent.getStringExtra("extra_rpid");
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("extra_allow_credentials");
        if (stringExtra == null || stringExtra2 == null || stringArrayListExtra == null) {
            C18960nH.A0E(this.A01, "Unable to create the PublicKeyCredentialRequestOptions missing parameters");
            A1B(this, null, "Unable to create the PublicKeyCredentialRequestOptions missing parameters");
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<String> it = stringArrayListExtra.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (strA0h.length() != 0) {
                Parcelable.Creator creator = PublicKeyCredentialDescriptor.CREATOR;
                arrayListA0t.add(new PublicKeyCredentialDescriptor(Base64.decode(strA0h, 10), PublicKeyCredentialType.A01.toString(), null));
            }
        }
        if (arrayListA0t.isEmpty() || stringExtra2.length() == 0 || stringExtra.length() == 0) {
            C18960nH.A0E(this.A01, "Unable to create the PublicKeyCredentialRequestOptions empty parameters");
            A1B(this, null, "Unable to create the PublicKeyCredentialRequestOptions empty parameters");
            return;
        }
        byte[] bArrA1Z = AbstractC44812L6r.A1Z(stringExtra);
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = new PublicKeyCredentialRequestOptions();
        publicKeyCredentialRequestOptions.A00 = null;
        C1ZW.A02(bArrA1Z);
        publicKeyCredentialRequestOptions.A09 = bArrA1Z;
        publicKeyCredentialRequestOptions.A04 = null;
        publicKeyCredentialRequestOptions.A07 = stringExtra2;
        publicKeyCredentialRequestOptions.A08 = arrayListA0t;
        publicKeyCredentialRequestOptions.A05 = null;
        publicKeyCredentialRequestOptions.A02 = null;
        publicKeyCredentialRequestOptions.A06 = null;
        publicKeyCredentialRequestOptions.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        M8C m8c = new M8C(this);
        LGG lggA00 = LGF.A00();
        O2Y o2y = new O2Y();
        o2y.A00 = m8c;
        o2y.A01 = publicKeyCredentialRequestOptions;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = o2y;
        lggA00.A00 = 5408;
        AnonymousClass416 anonymousClass416A00 = AbstractC63332tk.A00(m8c, lggA00.A01(), 0);
        C49900O3c c49900O3c = new C49900O3c(this, 1);
        Executor executor = C41O.A00;
        anonymousClass416A00.A0B(c49900O3c, executor);
        anonymousClass416A00.A03(new C49906O3o(new ECa(this, 49), 4), executor);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws C0FX {
        AbstractC08940Hq.A00(this);
        AbstractC21730s9.A00.A00(this, AbstractC76803hP.A03(), 0);
        finish();
    }
}

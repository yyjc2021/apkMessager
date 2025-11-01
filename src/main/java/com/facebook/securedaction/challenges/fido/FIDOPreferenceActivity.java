package com.facebook.securedaction.challenges.fido;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Base64;
import android.widget.Button;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C06T;
import p000X.C1E6;
import p000X.C1O9;
import p000X.C272118f;
import p000X.C33511cA;
import p000X.C33561cF;
import p000X.C33571cG;
import p000X.C45827Lkp;
import p000X.C47378Mh9;
import p000X.C47981MrW;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.InterfaceC33531cC;
import p000X.LFk;
import p000X.M8C;
import p000X.ViewOnClickListenerC48815NbS;

/* loaded from: classes9.dex */
public class FIDOPreferenceActivity extends FbFragmentActivity {
    public Context A00;
    public Button A01;
    public Button A02;
    public FbUserSession A03;
    public C47981MrW A04;
    public M8C A05;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A03 = AbstractC36438HSt.A0Z(this);
        setContentView(C01932._name_removed__res_0x7f1e0224);
        Button button = (Button) A2e(R.id._name_removed__res_0x7f0b085d);
        this.A02 = button;
        this.A00 = button.getContext();
        C47981MrW c47981MrW = new C47981MrW();
        c47981MrW.A00 = (C47378Mh9) AbstractC272018e.A05(132823);
        c47981MrW.A01 = (ExecutorService) C272118f.A01(16421);
        this.A04 = c47981MrW;
        Context context = this.A00;
        C33511cA c33511cA = M8C.A00;
        this.A05 = new M8C(context, InterfaceC33531cC.A00, c33511cA, new C33561cF(Looper.getMainLooper(), new C33571cG()));
        if (this.A04 != null) {
            ViewOnClickListenerC48815NbS viewOnClickListenerC48815NbSA00 = ViewOnClickListenerC48815NbS.A00(this, 59);
            Button button2 = this.A02;
            if (button2 != null) {
                button2.setOnClickListener(viewOnClickListenerC48815NbSA00);
            }
        }
        Button button3 = (Button) A2e(R.id._name_removed__res_0x7f0b085a);
        this.A01 = button3;
        if (this.A05 == null || this.A04 == null) {
            return;
        }
        ViewOnClickListenerC48815NbS viewOnClickListenerC48815NbSA002 = ViewOnClickListenerC48815NbS.A00(this, 60);
        if (button3 != null) {
            button3.setOnClickListener(viewOnClickListenerC48815NbSA002);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        byte[] byteArrayExtra;
        AuthenticatorAssertionResponse authenticatorAssertionResponse;
        byte[] byteArrayExtra2;
        byte[] byteArrayExtra3;
        AuthenticatorAttestationResponse authenticatorAttestationResponse;
        C47981MrW c47981MrW = this.A04;
        if (i == 0) {
            FbUserSession fbUserSession = this.A03;
            AnonymousClass066.A00(fbUserSession);
            if (intent == null) {
                return;
            }
            if (i2 == -1 && !intent.hasExtra("FIDO2_ERROR_EXTRA")) {
                if (intent.hasExtra("FIDO2_ERROR_EXTRA") || (byteArrayExtra3 = intent.getByteArrayExtra("FIDO2_RESPONSE_EXTRA")) == null || (authenticatorAttestationResponse = (AuthenticatorAttestationResponse) SafeParcelableSerializer.A00(AuthenticatorAttestationResponse.CREATOR, byteArrayExtra3)) == null) {
                    return;
                }
                String strEncodeToString = Base64.encodeToString(authenticatorAttestationResponse.A00.A05(), 2);
                byte[] bArrA05 = authenticatorAttestationResponse.A01.A05();
                Charset charset = StandardCharsets.UTF_8;
                String strEncodeToString2 = Base64.encodeToString(new String(bArrA05, charset).getBytes(charset), 2);
                new String(authenticatorAttestationResponse.A01.A05(), charset);
                String strEncodeToString3 = Base64.encodeToString(authenticatorAttestationResponse.A02.A05(), 2);
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "webauthn.create", "type");
                C06T.A00(c06tA0Q, strEncodeToString, "credential_id");
                C06T.A00(c06tA0Q, strEncodeToString, "raw_id");
                C06T.A00(c06tA0Q, strEncodeToString2, "client_data_json");
                C06T.A00(c06tA0Q, strEncodeToString3, "attestation_object");
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C1E6.A0E(LFk.A00(c47981MrW, 48), C1O9.A02(fbUserSession).A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45827Lkp.class, "FIDOPARegisterMutation", null, null, "fbandroid", -1213621508, 0, 2836605236L, 2836605236L, false, true))), c47981MrW.A01);
                return;
            }
        } else {
            if (i != 1) {
                return;
            }
            AnonymousClass066.A00(this.A03);
            if (intent == null) {
                return;
            }
            if (i2 == -1 && !intent.hasExtra("FIDO2_ERROR_EXTRA")) {
                if (intent.hasExtra("FIDO2_ERROR_EXTRA") || (byteArrayExtra = intent.getByteArrayExtra("FIDO2_RESPONSE_EXTRA")) == null || (authenticatorAssertionResponse = (AuthenticatorAssertionResponse) SafeParcelableSerializer.A00(AuthenticatorAssertionResponse.CREATOR, byteArrayExtra)) == null) {
                    return;
                }
                Base64.encodeToString(authenticatorAssertionResponse.A00.A05(), 2);
                new String(authenticatorAssertionResponse.A01.A05(), StandardCharsets.UTF_8);
                Base64.encodeToString(authenticatorAssertionResponse.A03.A05(), 2);
                return;
            }
        }
        if (!intent.hasExtra("FIDO2_ERROR_EXTRA") || (byteArrayExtra2 = intent.getByteArrayExtra("FIDO2_ERROR_EXTRA")) == null) {
            return;
        }
        SafeParcelableSerializer.A00(AuthenticatorErrorResponse.CREATOR, byteArrayExtra2);
    }
}

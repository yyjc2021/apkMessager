package com.google.android.gms.fido.fido2.api.common;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class RequestOptions extends AbstractSafeParcelable {
    public static void A00(PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions, String str) {
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptionsA01 = PublicKeyCredentialCreationOptions.A01(new JSONObject(str));
        publicKeyCredentialCreationOptions.A03 = publicKeyCredentialCreationOptionsA01.A03;
        publicKeyCredentialCreationOptions.A04 = publicKeyCredentialCreationOptionsA01.A04;
        publicKeyCredentialCreationOptions.A0B = publicKeyCredentialCreationOptionsA01.A0B;
        publicKeyCredentialCreationOptions.A09 = publicKeyCredentialCreationOptionsA01.A09;
        publicKeyCredentialCreationOptions.A06 = publicKeyCredentialCreationOptionsA01.A06;
        publicKeyCredentialCreationOptions.A0A = publicKeyCredentialCreationOptionsA01.A0A;
        publicKeyCredentialCreationOptions.A02 = publicKeyCredentialCreationOptionsA01.A02;
        publicKeyCredentialCreationOptions.A07 = publicKeyCredentialCreationOptionsA01.A07;
        publicKeyCredentialCreationOptions.A05 = publicKeyCredentialCreationOptionsA01.A05;
        publicKeyCredentialCreationOptions.A00 = publicKeyCredentialCreationOptionsA01.A00;
        publicKeyCredentialCreationOptions.A01 = publicKeyCredentialCreationOptionsA01.A01;
        publicKeyCredentialCreationOptions.A08 = str;
    }
}

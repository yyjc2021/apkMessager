package p000X;

import com.google.android.gms.common.Feature;

/* renamed from: X.MlY, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47629MlY {
    public static final Feature A00;
    public static final Feature A01;
    public static final Feature A02;
    public static final Feature A03;
    public static final Feature A04;
    public static final Feature A05;
    public static final Feature A06;
    public static final Feature A07;
    public static final Feature A08;
    public static final Feature A09;
    public static final Feature[] A0A;

    static {
        Feature featureA0X = AbstractC44810L6p.A0X("auth_api_credentials_begin_sign_in", 9L);
        A00 = featureA0X;
        Feature featureA0X2 = AbstractC44810L6p.A0X("auth_api_credentials_sign_out", 2L);
        A01 = featureA0X2;
        Feature featureA0X3 = AbstractC44810L6p.A0X("auth_api_credentials_authorize", 1L);
        A02 = featureA0X3;
        Feature featureA0X4 = AbstractC44810L6p.A0X("auth_api_credentials_revoke_access", 1L);
        A03 = featureA0X4;
        Feature featureA0X5 = AbstractC44810L6p.A0X("auth_api_credentials_save_password", 4L);
        A04 = featureA0X5;
        Feature featureA0X6 = AbstractC44810L6p.A0X("auth_api_credentials_get_sign_in_intent", 6L);
        A05 = featureA0X6;
        Feature featureA0X7 = AbstractC44810L6p.A0X("auth_api_credentials_save_account_linking_token", 3L);
        A06 = featureA0X7;
        Feature featureA0X8 = AbstractC44810L6p.A0X("auth_api_credentials_get_phone_number_hint_intent", 3L);
        A07 = featureA0X8;
        Feature featureA0X9 = AbstractC44810L6p.A0X("auth_api_credentials_verify_with_google", 1L);
        A08 = featureA0X9;
        Feature featureA0X10 = AbstractC44810L6p.A0X("auth_api_credentials_credential_provider", 1L);
        A09 = featureA0X10;
        A0A = new Feature[]{featureA0X, featureA0X2, featureA0X3, featureA0X4, featureA0X5, featureA0X6, featureA0X7, featureA0X8, featureA0X9, featureA0X10};
    }
}

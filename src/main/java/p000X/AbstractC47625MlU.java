package p000X;

import com.google.android.gms.common.Feature;

/* renamed from: X.MlU, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47625MlU {
    public static final Feature A00;
    public static final Feature A01;
    public static final Feature A02;
    public static final Feature A03;
    public static final Feature A04;
    public static final Feature[] A05;

    static {
        Feature featureA0X = AbstractC44810L6p.A0X("sms_code_autofill", 2L);
        A00 = featureA0X;
        Feature featureA0X2 = AbstractC44810L6p.A0X("sms_code_browser", 2L);
        A01 = featureA0X2;
        Feature featureA0X3 = AbstractC44810L6p.A0X("sms_retrieve", 1L);
        A02 = featureA0X3;
        Feature featureA0X4 = AbstractC44810L6p.A0X("user_consent", 3L);
        A03 = featureA0X4;
        Feature featureA0X5 = AbstractC44810L6p.A0X("missed_call_retriever", 2L);
        A04 = featureA0X5;
        A05 = new Feature[]{featureA0X, featureA0X2, featureA0X3, featureA0X4, featureA0X5};
    }
}

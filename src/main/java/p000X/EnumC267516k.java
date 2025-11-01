package p000X;

/* renamed from: X.16k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC267516k {
    RSA_PKCS_1_5("RSA", new String[]{"SHA-256"}, 0),
    RSA("RSA", new String[]{"SHA-256"}, 1),
    EC("EC", new String[]{"SHA-256"}, 2);

    public final String mJCASignatureName;
    public final String mKeyPairGeneratorAlgorithmName;
    public final String[] mSupportedDigestAlgorithmNames;

    EnumC267516k(String str, String[] strArr, int i) {
        this.mJCASignatureName = str;
        this.mKeyPairGeneratorAlgorithmName = str;
        this.mSupportedDigestAlgorithmNames = strArr;
    }
}

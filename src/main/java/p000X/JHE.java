package p000X;

import com.facebook.privacy.e2ee.EncryptedBlob;

/* loaded from: classes8.dex */
public abstract class JHE {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "Upgrade";
            case 2:
                return "Generate";
            default:
                return AbstractC22351AkC.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        }
    }
}

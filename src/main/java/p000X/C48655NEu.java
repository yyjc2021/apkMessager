package p000X;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.util.List;

/* renamed from: X.NEu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48655NEu {
    public NEt A00;
    public String A01;

    public static final C48643NDz A00(C48655NEu c48655NEu, Integer num, String str, String str2, List list, boolean z) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        PublicKey publicKeyA01;
        C24750yX.A0J(str2, num);
        boolean zEqualsIgnoreCase = "BIO".equalsIgnoreCase(str);
        NEt nEt = c48655NEu.A00;
        if (nEt == null) {
            throw AnonymousClass001.A0O();
        }
        String str3 = c48655NEu.A01;
        C24750yX.A0G(str3, 1);
        KeyPair keyPairA01 = nEt.A01(num, z ? AbstractC10760Rg.A0Z(str3, str2) : str2, zEqualsIgnoreCase);
        C24750yX.A0C(keyPairA01);
        PublicKey publicKey = keyPairA01.getPublic();
        C24750yX.A0C(publicKey);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(publicKey.getEncoded());
        String strA16 = AbstractC44812L6r.A16(messageDigest.digest());
        synchronized (c48655NEu) {
            String str4 = c48655NEu.A01;
            C24750yX.A0G(str4, 1);
            String strA0Z = z ? AbstractC10760Rg.A0Z(str4, str2) : str2;
            publicKeyA01 = c48655NEu.A01(strA0Z);
            if (publicKeyA01 == null) {
                throw AbstractC44815L6u.A0m(strA0Z, new Object[]{strA0Z});
            }
        }
        return C48643NDz.A01(num, str, strA16, AbstractC44811L6q.A0n(publicKeyA01.getEncoded(), 2), AbstractC44812L6r.A16(publicKeyA01.getEncoded()), str2, list);
    }

    private final synchronized PublicKey A01(String str) {
        Certificate certificate;
        NEt nEt = this.A00;
        if (nEt == null) {
            throw AnonymousClass001.A0O();
        }
        certificate = nEt.A01.getCertificate(str);
        return certificate != null ? certificate.getPublicKey() : null;
    }

    public final C48643NDz A02(Integer num, String str, String str2, List list, boolean z) throws NoSuchAlgorithmException, KeyStoreException {
        C24750yX.A0J(list, num);
        String str3 = this.A01;
        C24750yX.A0G(str3, 1);
        PublicKey publicKeyA01 = A01(z ? AbstractC10760Rg.A0Z(str3, str) : str);
        if (publicKeyA01 == null) {
            throw AbstractC44815L6u.A0m(str, new Object[]{str});
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(publicKeyA01.getEncoded());
        return C48643NDz.A01(num, str2, AbstractC44812L6r.A16(messageDigest.digest()), AbstractC44811L6q.A0n(publicKeyA01.getEncoded(), 2), AbstractC44812L6r.A16(publicKeyA01.getEncoded()), str, list);
    }
}

package p000X;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.spec.ECGenParameterSpec;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class L8Z {
    public final String A00;
    public final KeyPair A01;
    public final InterfaceC17960lN A02;

    public L8Z(OYA oya, String str) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        C24750yX.A0G(oya, 1);
        this.A02 = C17980lP.A00;
        if (str != null) {
            this.A01 = oya.Av4(str);
            this.A00 = str;
            return;
        }
        List listAYc = oya.AYc();
        if (listAYc.isEmpty()) {
            String strValueOf = String.valueOf(this.A02.now());
            this.A00 = strValueOf;
            BigInteger bigInteger = AbstractC44842L8c.A05;
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
            if (keyPairGenerator == null) {
                throw new NoSuchAlgorithmException("Could not get instance of KeyPairGenerator for algorithm EC.");
            }
            keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            C24750yX.A0C(keyPairGenerateKeyPair);
            oya.AKg(strValueOf, keyPairGenerateKeyPair);
            this.A01 = keyPairGenerateKeyPair;
            return;
        }
        Number number = (Number) AbstractC12100Xa.A0J(listAYc);
        if (number.longValue() + L8m.A00 > this.A02.now()) {
            String string = number.toString();
            this.A01 = oya.Av4(string);
            this.A00 = string;
            return;
        }
        String strValueOf2 = String.valueOf(this.A02.now());
        this.A00 = strValueOf2;
        BigInteger bigInteger2 = AbstractC44842L8c.A05;
        KeyPairGenerator keyPairGenerator2 = KeyPairGenerator.getInstance("EC");
        if (keyPairGenerator2 == null) {
            throw new NoSuchAlgorithmException("Could not get instance of KeyPairGenerator for algorithm EC.");
        }
        keyPairGenerator2.initialize(new ECGenParameterSpec("secp256r1"));
        KeyPair keyPairGenerateKeyPair2 = keyPairGenerator2.generateKeyPair();
        C24750yX.A0C(keyPairGenerateKeyPair2);
        oya.AKg(strValueOf2, keyPairGenerateKeyPair2);
        this.A01 = keyPairGenerateKeyPair2;
        List listAYc2 = oya.AYc();
        while (listAYc2.size() > 5) {
            Iterator it = listAYc2.iterator();
            if (!it.hasNext()) {
                throw AnonymousClass001.A14();
            }
            Comparable comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
            oya.ANZ(comparable.toString());
            listAYc2.remove(comparable);
        }
    }
}

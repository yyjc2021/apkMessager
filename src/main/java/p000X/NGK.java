package p000X;

import android.security.keystore.KeyGenParameterSpec;
import androidx.core.view.inputmethod.EditorInfoCompat;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.MGF1ParameterSpec;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public abstract class NGK {
    public static final C48460N6a A02 = new C48460N6a();
    public static final C0K4 A03 = AnonymousClass016.A01(OOT.A00);
    public final String A00;
    public final KeyPair A01;

    public NGK(String str, Function1 function1, int i, boolean z) {
        KeyPair keyPair;
        C24750yX.A0G(str, 1);
        this.A00 = str;
        synchronized (A02) {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
            C24750yX.A0C(keyPairGenerator);
            if (z && C48460N6a.A00().containsAlias(str)) {
                C48460N6a.A00().deleteEntry(str);
            }
            if (!C48460N6a.A00().containsAlias(str)) {
                KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(str, i);
                function1.invoke(builder);
                builder.setKeySize(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                KeyGenParameterSpec keyGenParameterSpecBuild = builder.build();
                C24750yX.A0C(keyGenParameterSpecBuild);
                keyPairGenerator.initialize(keyGenParameterSpecBuild);
                C24750yX.A0C(keyPairGenerator.generateKeyPair());
            }
            KeyStore keyStoreA00 = C48460N6a.A00();
            PublicKey publicKey = keyStoreA00.getCertificate(str).getPublicKey();
            KeyStore.Entry entry = keyStoreA00.getEntry(str, null);
            C24750yX.A0K(entry, "null cannot be cast to non-null type java.security.KeyStore.PrivateKeyEntry");
            keyPair = new KeyPair(publicKey, ((KeyStore.PrivateKeyEntry) entry).getPrivateKey());
        }
        this.A01 = keyPair;
    }

    public final String A00(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        PrivateKey privateKey = this.A01.getPrivate();
        C24750yX.A0C(privateKey);
        List listA0M = AbstractC18130li.A0M(str, new char[]{'.'}, 0);
        if (listA0M.size() != 5) {
            throw new SecurityException("JWE format is invalid");
        }
        String strA0w = C18N.A0w(listA0M, 0);
        String strA0w2 = C18N.A0w(listA0M, 1);
        String strA0w3 = C18N.A0w(listA0M, 2);
        String strA0w4 = C18N.A0w(listA0M, 3);
        String strA0w5 = C18N.A0w(listA0M, 4);
        byte[] bArrA1b = AbstractC44810L6p.A1b(strA0w2, 8);
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPPadding");
        C24750yX.A0C(cipher);
        cipher.init(2, privateKey, new OAEPParameterSpec("SHA-1", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT));
        byte[] bArrDoFinal = cipher.doFinal(bArrA1b);
        C24750yX.A0C(bArrDoFinal);
        byte[] bArrA1b2 = AbstractC44810L6p.A1b(strA0w4, 8);
        byte[] bArrA1Z = AbstractC93744aC.A1Z(strA0w, AnonymousClass062.A01);
        byte[] bArrA1b3 = AbstractC44810L6p.A1b(strA0w3, 8);
        byte[] bArrA1b4 = AbstractC44810L6p.A1b(strA0w5, 8);
        if (bArrA1b4.length * 8 != 128) {
            throw new SecurityException("Tag size is invalid");
        }
        Cipher cipher2 = Cipher.getInstance("AES/GCM/NoPadding");
        cipher2.init(2, AbstractC44810L6p.A11(bArrDoFinal), new GCMParameterSpec(128, bArrA1b3));
        cipher2.updateAAD(bArrA1Z);
        cipher2.update(bArrA1b2);
        byte[] bArrDoFinal2 = cipher2.doFinal(bArrA1b4);
        C24750yX.A0C(bArrDoFinal2);
        return AbstractC44810L6p.A0v(bArrDoFinal2);
    }

    public final String A01(byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        C24750yX.A0G(bArr, 0);
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initSign(this.A01.getPrivate());
        signature.update(bArr);
        byte[] bArrSign = signature.sign();
        C24750yX.A0C(bArrSign);
        return AbstractC44812L6r.A16(bArrSign);
    }

    public final byte[] A02() {
        byte[] encoded = this.A01.getPublic().getEncoded();
        C24750yX.A0C(encoded);
        return encoded;
    }
}

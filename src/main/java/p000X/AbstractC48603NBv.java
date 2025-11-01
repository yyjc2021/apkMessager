package p000X;

import android.content.Context;
import android.util.Base64;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyStore;
import javax.crypto.Cipher;
import kotlin.jvm.functions.Function0;

/* renamed from: X.NBv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48603NBv {
    public static KeyPair A00;
    public static KeyStore A01;
    public static Cipher A02;

    public static final Object A00(Function0 function0) {
        try {
            return function0.invoke();
        } catch (GeneralSecurityException e) {
            C18960nH.A0H("CryptographyUtil", "Security Exception:", e);
            return null;
        }
    }

    public static final String A01(Context context, String str) {
        KeyPair keyPair;
        Cipher cipher;
        C24750yX.A0G(context, 0);
        if (A01 == null || A00 == null || A02 == null) {
            KeyStore keyStore = (KeyStore) A00(OOQ.A00);
            if (keyStore != null) {
                A01 = keyStore;
            }
            if (A01 != null) {
                Cipher cipher2 = (Cipher) A00(OOR.A00);
                if (cipher2 != null) {
                    A02 = cipher2;
                }
                KeyPair keyPair2 = (KeyPair) A00(new C50368OOe(context, 8));
                if (keyPair2 != null) {
                    A00 = keyPair2;
                }
            }
        }
        if (A01 == null || (keyPair = A00) == null || (cipher = A02) == null) {
            C18960nH.A0E("CryptographyUtil", "isCryptographyInitialized is false");
            return str;
        }
        cipher.init(2, keyPair.getPrivate());
        byte[] bArrDecode = Base64.decode(str, 0);
        Cipher cipher3 = A02;
        if (cipher3 == null) {
            C24750yX.A0O("cipher");
            throw C0RU.createAndThrow();
        }
        byte[] bArrDoFinal = cipher3.doFinal(bArrDecode);
        C24750yX.A0F(bArrDoFinal);
        return AbstractC44810L6p.A0v(bArrDoFinal);
    }
}

package p000X;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NyL implements OYA {
    public static volatile NyL A01;
    public Context A00;

    public static final SharedPreferencesC54106QpJ A00(Context context) throws KeyStoreException {
        KeyStoreException keyStoreException;
        C24750yX.A0G(context, 0);
        try {
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build();
            C24750yX.A0C(keyGenParameterSpecBuild);
            C48387N1z c48387N1z = new C48387N1z(context);
            c48387N1z.A00(keyGenParameterSpecBuild);
            try {
                return SharedPreferencesC54106QpJ.A00(context, Ma0.A00(c48387N1z), "hpke_key_storage");
            } catch (IOException e) {
                throw new KeyStoreException(e);
            } catch (NullPointerException e2) {
                throw new KeyStoreException(e2);
            } catch (GeneralSecurityException e22) {
                throw new KeyStoreException(e22);
            } finally {
            }
        } catch (IOException e222) {
            throw new KeyStoreException(e222);
        } catch (NullPointerException e2222) {
            throw new KeyStoreException(e2222);
        } catch (GeneralSecurityException e22222) {
            throw new KeyStoreException(e22222);
        } finally {
        }
    }

    @Override // p000X.OYA
    public synchronized void AKg(String str, KeyPair keyPair) {
        try {
            SharedPreferencesC54106QpJ sharedPreferencesC54106QpJA00 = A00(this.A00);
            if (sharedPreferencesC54106QpJA00.contains(AbstractC10760Rg.A0Z("pk_", str)) || sharedPreferencesC54106QpJA00.contains(AbstractC10760Rg.A0Z("sk_", str))) {
                throw new KeyStoreException("KeyAlias already exists in store. The entry must be explicitly deleted before overwriting it.");
            }
            String strEncodeToString = Base64.encodeToString(((ECPublicKey) keyPair.getPublic()).getEncoded(), 0);
            sharedPreferencesC54106QpJA00.edit().putString(AbstractC10760Rg.A0Z("pk_", str), strEncodeToString).putString(AbstractC10760Rg.A0Z("sk_", str), Base64.encodeToString(((ECPrivateKey) keyPair.getPrivate()).getEncoded(), 0)).apply();
        } catch (IllegalArgumentException | SecurityException | GeneralSecurityException e) {
            throw new KeyStoreException(e);
        }
    }

    @Override // p000X.OYA
    public synchronized void ANZ(String str) {
        try {
            A00(this.A00).edit().remove(AbstractC10760Rg.A0Z("pk_", str)).remove(AbstractC10760Rg.A0Z("sk_", str)).apply();
        } catch (IllegalArgumentException | SecurityException | GeneralSecurityException e) {
            throw new KeyStoreException(e);
        }
    }

    @Override // p000X.OYA
    public List AYc() throws KeyStoreException {
        try {
            Set setKeySet = A00(this.A00).getAll().keySet();
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                try {
                    if (strA0h.startsWith("pk_")) {
                        C18N.A1R(hashSetA0x, Long.parseLong(strA0h.substring(3)));
                    } else if (strA0h.startsWith("sk_")) {
                        C18N.A1R(hashSetA0x, Long.parseLong(strA0h.substring(3)));
                    }
                } catch (NumberFormatException unused) {
                }
            }
            return AnonymousClass001.A0v(hashSetA0x);
        } catch (IllegalArgumentException | SecurityException | GeneralSecurityException e) {
            throw new KeyStoreException(e);
        }
    }

    @Override // p000X.OYA
    public KeyPair Av4(String str) throws MLc, NoSuchAlgorithmException, KeyStoreException {
        try {
            SharedPreferencesC54106QpJ sharedPreferencesC54106QpJA00 = A00(this.A00);
            String string = sharedPreferencesC54106QpJA00.getString(AbstractC10760Rg.A0Z("pk_", str), null);
            String string2 = sharedPreferencesC54106QpJA00.getString(AbstractC10760Rg.A0Z("sk_", str), null);
            if (string == null || string2 == null) {
                String strA0k = AbstractC10760Rg.A0k("Key specified by keyAlias: ", str, " does not exist in EncryptedSharedPreferences");
                C24750yX.A0G(strA0k, 1);
                throw new MLc(strA0k);
            }
            try {
                byte[] bArrDecode = Base64.decode(string, 0);
                KeyFactory keyFactory = KeyFactory.getInstance("EC");
                return new KeyPair(keyFactory.generatePublic(new X509EncodedKeySpec(bArrDecode)), keyFactory.generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(string2, 0))));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
                throw new KeyStoreException(e);
            }
        } catch (IllegalArgumentException | SecurityException | GeneralSecurityException e2) {
            throw new KeyStoreException(e2);
        }
    }
}

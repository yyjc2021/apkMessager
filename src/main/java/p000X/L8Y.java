package p000X;

import android.content.Context;
import android.util.Base64;
import com.facebook.pushlite.hpke.JsonKeypair;
import java.io.File;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyStoreException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class L8Y implements OYA {
    public final Context A00;

    public L8Y(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    public static File A00(L8Y l8y) {
        return new File(AbstractC28831Gk.A00(l8y.A00).AZT(null, 269765033), "hpke.json");
    }

    @Override // p000X.OYA
    public synchronized void AKg(String str, KeyPair keyPair) {
        try {
            File fileAZT = AbstractC28831Gk.A00(this.A00).AZT(null, 269765033);
            List listA0g = AbstractC12100Xa.A0g(C17700kr.A00);
            File fileA0F = AnonymousClass001.A0F(fileAZT, "hpke.json");
            if (!fileA0F.exists()) {
                fileA0F.createNewFile();
            } else if (fileA0F.length() > 0) {
                listA0g = (List) C5I4.A03.A00(C0KJ.A00(fileA0F, AnonymousClass062.A05), new C2WP(C44841L8a.A00));
            }
            if (!(listA0g instanceof Collection) || !listA0g.isEmpty()) {
                Iterator it = listA0g.iterator();
                while (it.hasNext()) {
                    if (C24750yX.areEqual(((JsonKeypair) it.next()).A00, str)) {
                        throw new KeyStoreException("KeyAlias already exists in store. The entry must be explicitly deleted before overwriting it.");
                    }
                }
            }
            PublicKey publicKey = keyPair.getPublic();
            C24750yX.A0K(publicKey, AbstractC93724aA.A00(1447));
            String strEncodeToString = Base64.encodeToString(((ECPublicKey) publicKey).getEncoded(), 0);
            PrivateKey privateKey = keyPair.getPrivate();
            C24750yX.A0K(privateKey, "null cannot be cast to non-null type java.security.interfaces.ECPrivateKey");
            String strEncodeToString2 = Base64.encodeToString(((ECPrivateKey) privateKey).getEncoded(), 0);
            C24750yX.A0F(strEncodeToString);
            C24750yX.A0F(strEncodeToString2);
            listA0g.add(new JsonKeypair(str, strEncodeToString, strEncodeToString2));
            C0KJ.A01(fileA0F, C5I4.A03.A01(listA0g, new C2WP(C44841L8a.A00)), AnonymousClass062.A05);
        } catch (Exception e) {
            throw new KeyStoreException(AbstractC10760Rg.A1C("Error creating keypair in file: ", e));
        }
    }

    @Override // p000X.OYA
    public synchronized void ANZ(String str) {
        C24750yX.A0G(str, 0);
        try {
            File fileA00 = A00(this);
            if (fileA00.exists() && fileA00.length() != 0) {
                C5I5 c5i5 = C5I4.A03;
                Charset charset = AnonymousClass062.A05;
                String strA00 = C0KJ.A00(fileA00, charset);
                C44841L8a c44841L8a = C44841L8a.A00;
                List list = (List) c5i5.A00(strA00, new C2WP(c44841L8a));
                list.removeIf(new C50220OHg((Function1) new C22373AkZ(str, 24), 3));
                C0KJ.A01(fileA00, c5i5.A01(list, new C2WP(c44841L8a)), charset);
            }
        } catch (Exception e) {
            throw new KeyStoreException(AbstractC10760Rg.A1C("Error deleting keypair from file: ", e));
        }
    }

    @Override // p000X.OYA
    public List AYc() throws KeyStoreException {
        try {
            File fileA00 = A00(this);
            if (!fileA00.exists() || fileA00.length() == 0) {
                return C17700kr.A00;
            }
            List list = (List) C5I4.A03.A00(C0KJ.A00(fileA00, AnonymousClass062.A05), new C2WP(C44841L8a.A00));
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    arrayListA0t.add(Long.valueOf(Long.parseLong(((JsonKeypair) it.next()).A00)));
                } catch (NumberFormatException unused) {
                }
            }
            return arrayListA0t;
        } catch (Exception e) {
            throw new KeyStoreException(AbstractC10760Rg.A1C("Error getting all key registration times: ", e));
        }
    }

    @Override // p000X.OYA
    public KeyPair Av4(String str) throws Exception {
        C24750yX.A0G(str, 0);
        try {
            File fileA00 = A00(this);
            if (!fileA00.exists() || fileA00.length() == 0) {
                String strA0k = AbstractC10760Rg.A0k("Keystore is empty or non-existent: ", str, " does not exist in CaskKeystore");
                C24750yX.A0G(strA0k, 1);
                throw new MLc(strA0k);
            }
            Iterator itA10 = AbstractC22353AkE.A10(C5I4.A03.A00(C0KJ.A00(fileA00, AnonymousClass062.A05), new C2WP(C44841L8a.A00)));
            while (itA10.hasNext()) {
                JsonKeypair jsonKeypair = (JsonKeypair) itA10.next();
                if (C24750yX.areEqual(jsonKeypair.A00, str)) {
                    byte[] bArrA1b = AbstractC44810L6p.A1b(jsonKeypair.A02, 0);
                    KeyFactory keyFactory = KeyFactory.getInstance("EC");
                    return new KeyPair(keyFactory.generatePublic(new X509EncodedKeySpec(bArrA1b)), keyFactory.generatePrivate(new PKCS8EncodedKeySpec(AbstractC44810L6p.A1b(jsonKeypair.A01, 0))));
                }
            }
            String strA0k2 = AbstractC10760Rg.A0k("Key specified by keyAlias: ", str, " does not exist in CaskKeystore");
            C24750yX.A0G(strA0k2, 1);
            throw new MLc(strA0k2);
        } catch (Exception e) {
            if (e instanceof MLc) {
                throw e;
            }
            throw new KeyStoreException(AbstractC10760Rg.A1C("Error getting keypair from file: ", e));
        }
    }
}

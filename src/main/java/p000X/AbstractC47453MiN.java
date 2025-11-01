package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.MiN */
/* loaded from: classes9.dex */
public abstract class AbstractC47453MiN {
    public static final void A00(M7W m7w, C48366N0i c48366N0i, NM7 nm7, String str, byte[] bArr, int i) throws NoSuchAlgorithmException, KeyStoreException, CertificateEncodingException {
        String strA16;
        AbstractC165637oT.A11(0, c48366N0i, str, m7w);
        C24750yX.A0G(nm7, 5);
        byte[] bArrA02 = m7w.A02();
        AbstractC48713NMm abstractC48713NMm = AbstractC48713NMm.$redex_init_class;
        byte[] bArrA1a = AbstractC44813L6s.A1a(bArrA02);
        C24750yX.A0C(bArrA1a);
        C5I4 c5i4 = NBK.A00;
        String strA162 = AbstractC44812L6r.A16(bArrA1a);
        String strA163 = AbstractC44812L6r.A16(m7w.A02());
        String str2 = i != -257 ? "Unknown" : "RSA256";
        if (bArr != null) {
            byte[] bArrA1a2 = AbstractC44813L6s.A1a(bArr);
            C24750yX.A0C(bArrA1a2);
            strA16 = AbstractC44812L6r.A16(bArrA1a2);
        } else {
            strA16 = null;
        }
        Certificate[] certificateChain = C48460N6a.A00().getCertificateChain(m7w.A00);
        C24750yX.A0C(certificateChain);
        ArrayList arrayListA0u = AnonymousClass001.A0u(certificateChain.length);
        for (Certificate certificate : certificateChain) {
            byte[] encoded = certificate.getEncoded();
            C24750yX.A0C(encoded);
            arrayListA0u.add(AbstractC44812L6r.A16(encoded));
        }
        List list = c48366N0i.A01;
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(173);
        c58472jeA0H.A0A("action_type", AbstractC47454MiO.A00(C0RG.A00));
        c58472jeA0H.A0A("algorithm", str2);
        c58472jeA0H.A0A("credential_id", strA162);
        c58472jeA0H.A0A("external_user_id_hash", strA16);
        c58472jeA0H.A0A(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY, strA163);
        String strA0Z = null;
        if (AbstractC22352AkD.A0y("^http(s)?:\\/\\/(www\\.)?\\w+(\\.\\w+)+$").A08(str)) {
            strA0Z = str;
        } else if (AbstractC22352AkD.A0y("^(www\\.)?\\w+(\\.\\w+)+$").A08(str)) {
            strA0Z = AbstractC10760Rg.A0Z("https://", str);
        }
        c58472jeA0H.A0A("origin", strA0Z);
        c58472jeA0H.A0B("certificates", arrayListA0u);
        list.add(c58472jeA0H);
        c48366N0i.A00(C49373Nmx.A00, new C49378Nn2(bArr, nm7, str, 1));
    }
}

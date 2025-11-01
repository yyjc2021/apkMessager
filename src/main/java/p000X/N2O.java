package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.base.Optional;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* loaded from: classes9.dex */
public final class N2O {
    public static final C28051Cd A05 = C18N.A0S(AbstractC28041Cc.A03, "p2p_fingerprint_nonce/");
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public C47300Mfn A04;

    public void A00(String str) {
        C48376N0u c48376N0u = (C48376N0u) this.A02.get();
        if (str == null) {
            MR5 mr5 = c48376N0u.A02;
            C48c c48cEdit = mr5.A00.edit();
            c48cEdit.Co4(C18N.A0S(mr5.A01, "nonce_key/"));
            c48cEdit.commit();
            return;
        }
        c48376N0u.A01();
        try {
            Cipher cipher = (Cipher) AbstractC272018e.A05(132328);
            C48685NKi c48685NKi = c48376N0u.A03;
            C48685NKi.A00(c48685NKi);
            PublicKey publicKeyGeneratePublic = c48376N0u.A05.generatePublic(new X509EncodedKeySpec(c48685NKi.A01.getCertificate("fingerprint_nonce_keystore_alias").getPublicKey().getEncoded()));
            if (publicKeyGeneratePublic != null) {
                cipher.init(1, publicKeyGeneratePublic);
                String strA07 = C111865Md.A04(cipher.doFinal(C111865Md.A03(str).A0F())).A07();
                MR5 mr52 = c48376N0u.A02;
                C48c c48cEdit2 = mr52.A00.edit();
                c48cEdit2.CkF(C18N.A0S(mr52.A01, "nonce_key/"), strA07);
                c48cEdit2.commit();
            }
        } catch (GeneralSecurityException e) {
            C18960nH.A0C(C48376N0u.class, "Failed to write value for %s", "nonce_key/", e);
            throw C18N.A0r(StringFormatUtil.formatStrLocaleSafe("Failed to put. key=%s, value=%s", "nonce_key/", str), e);
        }
    }

    public boolean A01(FbUserSession fbUserSession) {
        try {
            if (C48685NKi.A01((C48685NKi) this.A00.get(), fbUserSession)) {
                return true;
            }
        } catch (KeyStoreException unused) {
        }
        MR5 mr5 = ((C48376N0u) this.A02.get()).A02;
        return Optional.fromNullable(AbstractC44813L6s.A0b(mr5.A01, mr5.A00, "nonce_key/")).isPresent();
    }
}

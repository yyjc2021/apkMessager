package p000X;

import android.os.Bundle;
import com.facebook.privacy.e2ee.EncryptedBlob;
import java.security.GeneralSecurityException;
import java.security.Signature;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LK6 extends AbstractC57294Skh {
    public final /* synthetic */ LLs A00;
    public final /* synthetic */ OXA A01;
    public final /* synthetic */ MPX A02;
    public final /* synthetic */ C48643NDz A03;

    public LK6(LLs lLs, OXA oxa, MPX mpx, C48643NDz c48643NDz) {
        this.A00 = lLs;
        this.A01 = oxa;
        this.A02 = mpx;
        this.A03 = c48643NDz;
    }

    @Override // p000X.AbstractC57294Skh
    public void A00() {
        OXA oxa = this.A01;
        OKA oka = new OKA("A biometric is valid but not recognized.");
        oka.code = EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        oxa.BqU(oka);
        C95914eP.A09().A04.Beu("verify_biometric_fail", NHS.A02(this.A02.A00));
    }

    @Override // p000X.AbstractC57294Skh
    public void A01(int i, CharSequence charSequence) {
        OXA oxa = this.A01;
        OKA oka = new OKA(charSequence.toString());
        oka.code = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        oxa.BqU(oka);
        C95914eP.A09().A04.Beu("verify_biometric_fail", NHS.A02(this.A02.A00));
    }

    @Override // p000X.AbstractC57294Skh
    public void A02(C57118Sel c57118Sel) {
        Signature signatureA00;
        C95914eP.A09().A04.Beu("verify_biometric", NHS.A02(this.A02.A00));
        C58563TSr c58563TSr = c57118Sel.A01;
        if (c58563TSr == null || (signatureA00 = c58563TSr.A00) == null) {
            try {
                signatureA00 = LLs.A00(this.A00, this.A03);
            } catch (GeneralSecurityException unused) {
                signatureA00 = null;
            }
        }
        OXA oxa = this.A01;
        Bundle bundle = Bundle.EMPTY;
        C48643NDz c48643NDz = this.A03;
        MT7 mt7 = new MT7();
        mt7.A00 = bundle;
        mt7.A01 = c48643NDz;
        mt7.A02 = signatureA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        oxa.BqV(mt7);
    }
}

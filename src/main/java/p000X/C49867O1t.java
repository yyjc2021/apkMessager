package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import java.security.Signature;
import java.security.SignatureException;
import redex.C$StoreFenceHelper;

/* renamed from: X.O1t, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49867O1t implements OVE {
    public final /* synthetic */ LLs A00;
    public final /* synthetic */ MPX A01;

    public C49867O1t(LLs lLs, MPX mpx) {
        this.A00 = lLs;
        this.A01 = mpx;
    }

    @Override // p000X.OVE
    public void DAp(C48643NDz c48643NDz, C48365N0g c48365N0g, byte[] bArr) throws SignatureException {
        try {
            LLs lLs = this.A00;
            Signature signatureA00 = LLs.A00(lLs, c48643NDz);
            if (!c48643NDz.A04.equalsIgnoreCase("BIO")) {
                C06D.A02(signatureA00);
                C24750yX.A0G(signatureA00, 0);
                signatureA00.update(bArr);
                byte[] bArrSign = signatureA00.sign();
                C24750yX.A0C(bArrSign);
                c48365N0g.A00(AbstractC44812L6r.A16(AbstractC47411Mhg.A00(bArrSign)), null);
                return;
            }
            O1Y o1y = new O1Y(this, c48643NDz, c48365N0g, bArr);
            MPX mpx = this.A01;
            Bundle bundle = mpx.A00;
            String string = bundle.getString("PAYMENT_TYPE");
            String strA01 = AbstractC48731NOc.A01(bundle, 1);
            int iA04 = lLs.A00.A04(15);
            if (iA04 != 0) {
                OKA oka = new OKA();
                oka.code = iA04;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                o1y.BqU(oka);
                return;
            }
            String strA02 = AbstractC48731NOc.A02(bundle, 1);
            if (TextUtils.isEmpty(strA02)) {
                strA02 = "VERIFY_BIO";
            }
            Bundle bundleA0G = C18N.A0G();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C06D.A02(string);
            bundleA0G.putString("BUNDLE_KEY_PAYMENT_TYPE", string);
            C06D.A02(strA01);
            bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_TYPE", strA01);
            bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", strA02);
            lLs.A08.A00.A03.execute(new RunnableC50180OFo(signatureA00 != null ? new C58563TSr(signatureA00) : null, AbstractC47144Md4.A00(bundleA0G), lLs, o1y, mpx, c48643NDz));
        } catch (Exception e) {
            c48365N0g.A00(null, e);
        }
    }
}

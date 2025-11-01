package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.auth.pin.params.VerifyFingerprintNonceParams;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.NpP */
/* loaded from: classes9.dex */
public final class C49496NpP implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "VerifyFingerprintNonceMethod";
    public C30851Pw A00;
    public InterfaceC76673fl A01;

    public static final C49496NpP A00(C45U c45u) {
        C49496NpP c49496NpP = new C49496NpP();
        c49496NpP.A01 = c45u.BBz();
        c49496NpP.A00 = AbstractC44812L6r.A0P();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49496NpP;
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        List listAsList = Arrays.asList(new BasicNameValuePair("nonce", ((VerifyFingerprintNonceParams) obj).A00), new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(this.A00)));
        String str = ((FbUserSessionImpl) ECI.A0F(this.A01)).A00;
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "verify_fingerprint_nonce_method");
        ECH.A1H(c864640tA0G, StringFormatUtil.formatStrLocaleSafe("%s/%s", str, "p2p_verify_touch_id_nonces"), listAsList);
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0h.A0G("success");
        Preconditions.checkNotNull(abstractC38141kxA0G, "Expected response in the form of {\"success\": true} but was %s", abstractC38141kxA0h);
        return Boolean.valueOf(abstractC38141kxA0G.A0R());
    }
}

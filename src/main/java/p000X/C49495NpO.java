package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.NpO */
/* loaded from: classes9.dex */
public final class C49495NpO implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "DisableFingerprintNonceMethod";
    public C30851Pw A00;
    public InterfaceC76673fl A01;

    public static final C49495NpO A00(C45U c45u) {
        C49495NpO c49495NpO = new C49495NpO();
        c49495NpO.A01 = c45u.BBz();
        c49495NpO.A00 = AbstractC44812L6r.A0P();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49495NpO;
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        List listSingletonList = Collections.singletonList(new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(this.A00)));
        String str = ((FbUserSessionImpl) ECI.A0F(this.A01)).A00;
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "disable_fingerprint_nonce_method");
        ECH.A1H(c864640tA0G, StringFormatUtil.formatStrLocaleSafe("%s/%s", str, "p2p_disable_touch_id_nonces"), listSingletonList);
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

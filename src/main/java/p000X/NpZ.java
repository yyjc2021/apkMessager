package p000X;

import android.content.Context;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.auth.pin.params.CreateFingerprintNonceParams;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NpZ implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "CreateFingerprintNonceMethod";
    public Context A00;
    public C30851Pw A01;
    public InterfaceC76673fl A02;
    public C48685NKi A03;
    public NOr A04;

    public static final NpZ A00(C45U c45u) {
        NpZ npZ = new NpZ();
        npZ.A02 = c45u.BBz();
        C30851Pw c30851PwA0P = AbstractC44812L6r.A0P();
        C48685NKi c48685NKi = (C48685NKi) AbstractC272018e.A06(132324);
        NOr nOr = (NOr) AbstractC272018e.A06(132039);
        Context contextA03 = ECH.A03();
        npZ.A01 = c30851PwA0P;
        npZ.A03 = c48685NKi;
        npZ.A04 = nOr;
        npZ.A00 = contextA03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return npZ;
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("pin", ((CreateFingerprintNonceParams) obj).A00));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(this.A01)));
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s/%s", ((FbUserSessionImpl) ECI.A0F(this.A02)).A00, "p2p_gen_touch_id_nonces");
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0F = strLocaleSafe;
        ECF.A1P(c864640tA0G, "create_fingerprint_nonce_method");
        c864640tA0G.A0J = arrayListA0t;
        return AbstractC44811L6q.A0B(c864640tA0G);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0G = ECG.A0h(c867842a).A0G("nonce");
        Preconditions.checkNotNull(abstractC38141kxA0G, "Expected response in the form of {\"nonce\": \"token\"} but was %s", c867842a.A01());
        return abstractC38141kxA0G.A0L();
    }
}

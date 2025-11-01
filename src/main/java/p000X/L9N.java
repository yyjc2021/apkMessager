package p000X;

import com.facebook.auth.protocol.PreviouslyAuthenticatedNonceFacebookCredentials;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class L9N implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "MsgrSetPreviouslyAuthenticatedNonceMethod";
    public InterfaceC12750aj A00;
    public final C30851Pw A01;

    public L9N() {
        C44818L6z c44818L6z = new C44818L6z(this, 5);
        C30851Pw c30851PwA0P = AbstractC44812L6r.A0P();
        this.A00 = c44818L6z;
        this.A01 = c30851PwA0P;
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        L9M l9m = (L9M) obj;
        String str = l9m.A00;
        if (str == null || str.isEmpty()) {
            str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("machine_id", str));
        String strA0j = AbstractC44810L6p.A0j(this.A01);
        String string = Long.toString(AnonymousClass001.A06());
        arrayListA0t.add(new BasicNameValuePair("device_id", strA0j));
        arrayListA0t.add(new BasicNameValuePair("client_action_time", string));
        String strA0k = l9m.A01;
        if (strA0k == null) {
            strA0k = AbstractC44811L6q.A0k(this.A00);
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("/%d/previouslyauthenticatedsetnonce", C18O.A0c(strA0k));
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "set_previously_authenticated_nonce");
        return AbstractC44813L6s.A0E(c864640tA0G, strLocaleSafe, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        String strA0J = C0FA.A0J(abstractC38141kxA01.A0G("id"), null);
        int iA02 = C0FA.A02(abstractC38141kxA01.A0G("time"), 0);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kxA01, "nonce", null);
        PreviouslyAuthenticatedNonceFacebookCredentials previouslyAuthenticatedNonceFacebookCredentials = new PreviouslyAuthenticatedNonceFacebookCredentials();
        previouslyAuthenticatedNonceFacebookCredentials.mNonce = strA0q;
        previouslyAuthenticatedNonceFacebookCredentials.mUserId = strA0J;
        previouslyAuthenticatedNonceFacebookCredentials.mTime = iA02;
        return previouslyAuthenticatedNonceFacebookCredentials;
    }
}

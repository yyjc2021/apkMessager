package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.credentials.NonceCredentials;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Npc */
/* loaded from: classes9.dex */
public final class C49503Npc implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthenticateNonceMethod";
    public final Context A00;
    public final C99164kC A01;
    public final C48281MyY A06 = (C48281MyY) AbstractC272018e.A05(131245);
    public final N06 A02 = AbstractC44812L6r.A0J();
    public final C48340Mzb A04 = AbstractC44812L6r.A0R();
    public final C0M4 A05 = AbstractC44811L6q.A0F();
    public final C30841Pv A03 = AbstractC44812L6r.A0O();

    public C49503Npc() {
        Context contextA00 = AbstractC272018e.A00();
        this.A00 = contextA00;
        this.A01 = AbstractC44812L6r.A0I(contextA00);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MTK mtk = (MTK) obj;
        NonceCredentials nonceCredentials = mtk.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("meta_inf_fbmeta", AbstractC44811L6q.A0W(this.A01)));
        arrayListA0t.add(new BasicNameValuePair("adid", this.A04.A00()));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A05)));
        arrayListA0t.add(new BasicNameValuePair("email", nonceCredentials.A04));
        arrayListA0t.add(new BasicNameValuePair("password", nonceCredentials.A06));
        String strA04 = this.A03.A04(C1QL.A0Q);
        if (strA04 != null) {
            arrayListA0t.add(new BasicNameValuePair("family_device_id", strA04));
        }
        arrayListA0t.add(new BasicNameValuePair("pin", nonceCredentials.A07));
        String str = nonceCredentials.A00.mServerValue;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("credentials_type", str));
        }
        if (mtk.A03) {
            arrayListA0t.add(new BasicNameValuePair("generate_session_cookies", ConstantsKt.CAMERA_ID_BACK));
        }
        String str2 = mtk.A02;
        arrayListA0t.add(str2 != null ? new BasicNameValuePair("machine_id", str2) : new BasicNameValuePair("generate_machine_id", ConstantsKt.CAMERA_ID_BACK));
        String str3 = mtk.A01;
        if (str3 != null) {
            arrayListA0t.add(new BasicNameValuePair("auth_secure_device_id", str3));
        }
        String str4 = nonceCredentials.A02;
        if (str4 != null) {
            arrayListA0t.add(new BasicNameValuePair("device_guid", str4));
        }
        String str5 = nonceCredentials.A09;
        if (str5 != null) {
            arrayListA0t.add(new BasicNameValuePair("signed_nonce", str5));
        }
        String str6 = nonceCredentials.A05;
        if (str6 != null) {
            arrayListA0t.add(new BasicNameValuePair("key_certs", str6));
        }
        String str7 = nonceCredentials.A08;
        if (str7 != null) {
            arrayListA0t.add(new BasicNameValuePair("proxy_name", str7));
        }
        String str8 = nonceCredentials.A03;
        if (str8 != null) {
            arrayListA0t.add(new BasicNameValuePair("signed_device_data", str8));
        }
        C48281MyY c48281MyY = this.A06;
        if (!TextUtils.isEmpty(c48281MyY.A00())) {
            arrayListA0t.add(new BasicNameValuePair("advertiser_id", c48281MyY.A00()));
        }
        C864640t c864640tA0F = AbstractC44813L6s.A0F(new BasicNameValuePair("currently_logged_in_userid", ((FbUserSessionImpl) AbstractC93754aD.A0N(this.A00)).A00), arrayListA0t);
        c864640tA0F.A0C = "graph.facebook.com/";
        return AbstractC44813L6s.A0E(c864640tA0F, "auth/login", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        MTK mtk = (MTK) obj;
        c867842a.A03();
        String str = mtk.A00.A04;
        return this.A02.A00(c867842a.A01(), str, AnonymousClass001.A0X(this), mtk.A03);
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Npa */
/* loaded from: classes9.dex */
public final class C49501Npa implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AlohaAuthenticateSsoMethod";
    public final Context A00;
    public final C99164kC A01;
    public final C0L4 A03 = AbstractC44811L6q.A05();
    public final N06 A02 = AbstractC44812L6r.A0J();
    public final C48340Mzb A05 = AbstractC44812L6r.A0R();
    public final C30851Pw A04 = AbstractC44812L6r.A0P();

    public C49501Npa() {
        Context contextA00 = AbstractC272018e.A00();
        this.A00 = contextA00;
        this.A01 = AbstractC44812L6r.A0I(contextA00);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MVY mvy = (MVY) obj;
        String str = mvy.A00;
        String strAZO = str;
        if (str == null) {
            strAZO = this.A03.AZO();
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("meta_inf_fbmeta", AbstractC44811L6q.A0W(this.A01)));
        arrayListA0t.add(new BasicNameValuePair("adid", this.A05.A00()));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(this.A04)));
        arrayListA0t.add(new BasicNameValuePair("access_token", mvy.A04));
        arrayListA0t.add(new BasicNameValuePair("new_app_id", strAZO));
        arrayListA0t.add(new BasicNameValuePair("proxy_user_id", mvy.A06));
        arrayListA0t.add(new BasicNameValuePair("proxy_signed_proxy_user_id", mvy.A05));
        if (mvy.A07) {
            arrayListA0t.add(new BasicNameValuePair("generate_session_cookies", ConstantsKt.CAMERA_ID_BACK));
        }
        String str2 = mvy.A03;
        arrayListA0t.add(str2 != null ? new BasicNameValuePair("machine_id", str2) : new BasicNameValuePair("generate_machine_id", ConstantsKt.CAMERA_ID_BACK));
        String str3 = mvy.A02;
        if (str3 != null) {
            arrayListA0t.add(new BasicNameValuePair("software_device_access_token", str3));
        }
        C864640t c864640tA0F = AbstractC44813L6s.A0F(new BasicNameValuePair("currently_logged_in_userid", ((FbUserSessionImpl) AbstractC93754aD.A0N(this.A00)).A00), arrayListA0t);
        c864640tA0F.A0F = "auth/create_session_for_app";
        c864640tA0F.A0A = str;
        c864640tA0F.A0B = mvy.A01;
        c864640tA0F.A0L = true;
        c864640tA0F.A0J = arrayListA0t;
        return AbstractC44812L6r.A0U(c864640tA0F, C0RG.A01);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return this.A02.A00(c867842a.A01(), null, AnonymousClass001.A0X(this), ((MVY) obj).A07);
    }
}

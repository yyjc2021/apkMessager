package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.credentials.DeviceBasedLoginCredentials;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Npf */
/* loaded from: classes9.dex */
public final class C49506Npf implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthenticateDBLMethod";
    public final Context A00;
    public final C99164kC A01;
    public final N06 A02;
    public final C30841Pv A03;
    public final C30851Pw A04;
    public final C48340Mzb A05;
    public final C0M4 A06 = C271918d.A00(131803);
    public final C48281MyY A07;

    public C49506Npf() {
        Context contextA00 = AbstractC272018e.A00();
        this.A00 = contextA00;
        N06 n06A0J = AbstractC44812L6r.A0J();
        C48340Mzb c48340MzbA0R = AbstractC44812L6r.A0R();
        C30851Pw c30851PwA0P = AbstractC44812L6r.A0P();
        C99164kC c99164kCA0I = AbstractC44812L6r.A0I(contextA00);
        C30841Pv c30841PvA0O = AbstractC44812L6r.A0O();
        C48281MyY c48281MyY = (C48281MyY) AbstractC272018e.A05(131245);
        this.A02 = n06A0J;
        this.A05 = c48340MzbA0R;
        this.A04 = c30851PwA0P;
        this.A01 = c99164kCA0I;
        this.A03 = c30841PvA0O;
        this.A07 = c48281MyY;
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MUD mud = (MUD) obj;
        DeviceBasedLoginCredentials deviceBasedLoginCredentials = mud.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("meta_inf_fbmeta", AbstractC44811L6q.A0W(this.A01)));
        arrayListA0t.add(new BasicNameValuePair("adid", this.A05.A00()));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        C30851Pw c30851Pw = this.A04;
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(c30851Pw)));
        arrayListA0t.add(new BasicNameValuePair("email", deviceBasedLoginCredentials.A01));
        arrayListA0t.add(new BasicNameValuePair("password", deviceBasedLoginCredentials.A02));
        arrayListA0t.add(new BasicNameValuePair("generate_analytics_claim", ConstantsKt.CAMERA_ID_BACK));
        String strA04 = this.A03.A04(C1QL.A0O);
        if (strA04 != null) {
            arrayListA0t.add(new BasicNameValuePair("family_device_id", strA04));
        }
        arrayListA0t.add(new BasicNameValuePair("pin", deviceBasedLoginCredentials.A03));
        String str = deviceBasedLoginCredentials.A00.mServerValue;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("credentials_type", str));
        }
        String str2 = mud.A01;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair("auth_secure_device_id", str2));
        }
        if (mud.A04) {
            arrayListA0t.add(new BasicNameValuePair("generate_session_cookies", ConstantsKt.CAMERA_ID_BACK));
        }
        String str3 = mud.A02;
        if (str3 != null) {
            arrayListA0t.add(new BasicNameValuePair(Property.SYMBOL_Z_ORDER_SOURCE, str3));
        }
        String str4 = mud.A03;
        arrayListA0t.add(str4 != null ? new BasicNameValuePair("machine_id", str4) : new BasicNameValuePair("generate_machine_id", ConstantsKt.CAMERA_ID_BACK));
        ((C48323MzH) this.A06.get()).A00(AbstractC44810L6p.A0j(c30851Pw), arrayListA0t);
        C48281MyY c48281MyY = this.A07;
        if (!TextUtils.isEmpty(c48281MyY.A00())) {
            arrayListA0t.add(new BasicNameValuePair("advertiser_id", c48281MyY.A00()));
        }
        C864640t c864640tA0F = AbstractC44813L6s.A0F(new BasicNameValuePair("currently_logged_in_userid", ((FbUserSessionImpl) AbstractC93754aD.A0N(this.A00)).A00), arrayListA0t);
        c864640tA0F.A0C = "graph.facebook.com/";
        return AbstractC44813L6s.A0E(c864640tA0F, "auth/login", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        MUD mud = (MUD) obj;
        c867842a.A03();
        String str = mud.A00.A01;
        return this.A02.A00(c867842a.A01(), str, AnonymousClass001.A0X(this), mud.A04);
    }
}

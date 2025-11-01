package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Npg */
/* loaded from: classes9.dex */
public final class C49507Npg implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthenticateSsoMethod";
    public final Context A00;
    public final C99164kC A01;
    public final C48281MyY A08 = (C48281MyY) AbstractC272018e.A05(131245);
    public final C0L4 A03 = AbstractC44811L6q.A05();
    public final N06 A02 = AbstractC44812L6r.A0J();
    public final C48340Mzb A04 = AbstractC44812L6r.A0R();
    public final C0M4 A07 = AbstractC44811L6q.A0F();
    public final C0M4 A05 = C271818c.A00(65570);
    public final C0M4 A06 = C271918d.A00(131803);

    public C49507Npg() {
        Context contextA00 = AbstractC272018e.A00();
        this.A00 = contextA00;
        this.A01 = AbstractC44812L6r.A0I(contextA00);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String str;
        C48156Muq c48156Muq = (C48156Muq) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("meta_inf_fbmeta", AbstractC44811L6q.A0W(this.A01)));
        arrayListA0t.add(new BasicNameValuePair("adid", this.A04.A00()));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        C0M4 c0m4 = this.A07;
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(c0m4)));
        arrayListA0t.add(new BasicNameValuePair("access_token", c48156Muq.A04));
        String str2 = ConstantsKt.CAMERA_ID_BACK;
        arrayListA0t.add(new BasicNameValuePair("generate_analytics_claim", ConstantsKt.CAMERA_ID_BACK));
        String strA04 = ((C30841Pv) this.A05.get()).A04(C1QL.A0S);
        if (strA04 != null) {
            arrayListA0t.add(new BasicNameValuePair("family_device_id", strA04));
        }
        String strAZO = c48156Muq.A03;
        if (strAZO == null) {
            strAZO = this.A03.AZO();
        }
        arrayListA0t.add(new BasicNameValuePair("new_app_id", strAZO));
        if (c48156Muq.A05) {
            arrayListA0t.add(new BasicNameValuePair("generate_session_cookies", ConstantsKt.CAMERA_ID_BACK));
        }
        String str3 = c48156Muq.A02;
        if (str3 != null) {
            str = "machine_id";
            str2 = str3;
        } else {
            str = "generate_machine_id";
        }
        arrayListA0t.add(new BasicNameValuePair(str, str2));
        String str4 = c48156Muq.A00;
        if (str4 != null) {
            arrayListA0t.add(new BasicNameValuePair("auth_secure_device_id", str4));
        }
        String str5 = c48156Muq.A01;
        if (str5 != null) {
            arrayListA0t.add(new BasicNameValuePair(Property.SYMBOL_Z_ORDER_SOURCE, str5));
        }
        C48281MyY c48281MyY = this.A08;
        if (!TextUtils.isEmpty(c48281MyY.A00())) {
            arrayListA0t.add(new BasicNameValuePair("advertiser_id", c48281MyY.A00()));
        }
        ((C48323MzH) this.A06.get()).A00(AbstractC44812L6r.A12(c0m4), arrayListA0t);
        C864640t c864640tA0F = AbstractC44813L6s.A0F(new BasicNameValuePair("currently_logged_in_userid", ((FbUserSessionImpl) AbstractC93754aD.A0N(this.A00)).A00), arrayListA0t);
        c864640tA0F.A0J = arrayListA0t;
        c864640tA0F.A06 = C0RG.A01;
        c864640tA0F.A02();
        c864640tA0F.A0F = "auth/create_session_for_app";
        c864640tA0F.A0L = true;
        return c864640tA0F.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return this.A02.A00(c867842a.A01(), null, AnonymousClass001.A0X(this), ((C48156Muq) obj).A05);
    }
}

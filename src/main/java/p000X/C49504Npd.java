package p000X;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import com.facebook.auth.credentials.OpenIDLoginCredentials;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.openidconnect.model.OpenIDCredential;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Npd */
/* loaded from: classes9.dex */
public final class C49504Npd implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthenticateOpenIDMethod";
    public final C48281MyY A06 = (C48281MyY) AbstractC272018e.A05(131245);
    public final N06 A01 = AbstractC44812L6r.A0J();
    public final C48340Mzb A03 = AbstractC44812L6r.A0R();
    public final C0M4 A05 = AbstractC44811L6q.A0F();
    public final C30841Pv A02 = AbstractC44812L6r.A0O();
    public final C0M4 A04 = C271918d.A00(131803);
    public final Context A00 = AbstractC272018e.A00();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MVZ mvz = (MVZ) obj;
        OpenIDLoginCredentials openIDLoginCredentials = mvz.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("adid", this.A03.A00()));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        C0M4 c0m4 = this.A05;
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(c0m4)));
        arrayListA0t.add(new BasicNameValuePair("email", openIDLoginCredentials.A02));
        arrayListA0t.add(new BasicNameValuePair("password", "OPENID"));
        String strA04 = this.A02.A04(C1QL.A0R);
        if (strA04 != null) {
            arrayListA0t.add(new BasicNameValuePair("family_device_id", strA04));
        }
        Integer num = mvz.A02;
        if (num == null) {
            num = C0RG.A0C;
        }
        arrayListA0t.add(new BasicNameValuePair("openid_flow", NHP.A01(num)));
        OpenIDCredential openIDCredential = openIDLoginCredentials.A01;
        arrayListA0t.add(new BasicNameValuePair("openid_provider", "google"));
        arrayListA0t.add(new BasicNameValuePair("openid_token", openIDCredential.A02));
        arrayListA0t.add(new BasicNameValuePair("openid_tokens", AbstractC44814L6t.A0q(mvz.A06)));
        String str = openIDLoginCredentials.A00.mServerValue;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("credentials_type", str));
        }
        if (mvz.A07) {
            arrayListA0t.add(new BasicNameValuePair("generate_session_cookies", ConstantsKt.CAMERA_ID_BACK));
        }
        String str2 = mvz.A04;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair(Property.SYMBOL_Z_ORDER_SOURCE, str2));
        }
        String str3 = mvz.A05;
        arrayListA0t.add(str3 != null ? new BasicNameValuePair("machine_id", str3) : new BasicNameValuePair("generate_machine_id", ConstantsKt.CAMERA_ID_BACK));
        String str4 = mvz.A03;
        if (str4 != null) {
            arrayListA0t.add(new BasicNameValuePair("auth_secure_device_id", str4));
        }
        Location location = mvz.A00;
        if (location != null) {
            arrayListA0t.add(new BasicNameValuePair("login_latitude", String.valueOf(location.getLatitude())));
            arrayListA0t.add(new BasicNameValuePair("login_longitude", String.valueOf(location.getLongitude())));
            arrayListA0t.add(new BasicNameValuePair("login_location_accuracy_m", String.valueOf(location.getAccuracy())));
            arrayListA0t.add(new BasicNameValuePair("login_location_timestamp_ms", String.valueOf(location.getTime())));
        }
        ((C48323MzH) this.A04.get()).A00(AbstractC44812L6r.A12(c0m4), arrayListA0t);
        C48281MyY c48281MyY = this.A06;
        if (!TextUtils.isEmpty(c48281MyY.A00())) {
            arrayListA0t.add(new BasicNameValuePair("advertiser_id", c48281MyY.A00()));
        }
        return AbstractC44813L6s.A0E(AbstractC44813L6s.A0F(new BasicNameValuePair("currently_logged_in_userid", ((FbUserSessionImpl) AbstractC93754aD.A0N(this.A00)).A00), arrayListA0t), "auth/login", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        MVZ mvz = (MVZ) obj;
        c867842a.A03();
        String str = mvz.A01.A02;
        return this.A01.A00(c867842a.A01(), str, AnonymousClass001.A0X(this), mvz.A07);
    }
}

package p000X;

import com.facebook.auth.credentials.BrowserToNativeSSOCredentials;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.NpS */
/* loaded from: classes9.dex */
public final class C49499NpS implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthenticateNativeSSOMethod";
    public final C0M4 A01 = C271918d.A00(131617);
    public final C0M4 A02 = AbstractC44811L6q.A0F();
    public final C0M4 A00 = C271918d.A00(131144);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MTJ mtj = (MTJ) obj;
        BrowserToNativeSSOCredentials browserToNativeSSOCredentials = mtj.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("email", browserToNativeSSOCredentials.A02));
        arrayListA0t.add(new BasicNameValuePair("password", browserToNativeSSOCredentials.A01));
        C0M4 c0m4 = this.A02;
        C30851Pw.A00((C30851Pw) c0m4.get());
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(c0m4)));
        String str = browserToNativeSSOCredentials.A00.mServerValue;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("credentials_type", str));
        }
        C0M4 c0m42 = this.A00;
        ((C0L4) c0m42.get()).AZO();
        arrayListA0t.add(new BasicNameValuePair("app_id", ((C0L4) c0m42.get()).AZO()));
        String str2 = mtj.A02;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair(Property.SYMBOL_Z_ORDER_SOURCE, str2));
        }
        if (mtj.A03) {
            arrayListA0t.add(new BasicNameValuePair("generate_session_cookies", ConstantsKt.CAMERA_ID_BACK));
        }
        String str3 = mtj.A01;
        if (str3 != null) {
            arrayListA0t.add(new BasicNameValuePair("auth_secure_device_id", str3));
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "authenticate");
        c864640tA0G.A0C = "graph.facebook.com/";
        return AbstractC44813L6s.A0E(c864640tA0G, "auth/login", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return ((N06) this.A01.get()).A00(c867842a.A01(), null, AnonymousClass001.A0X(this), ((MTJ) obj).A03);
    }
}

package p000X;

import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.credentials.RoomGuestCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class NpV implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "RoomGuestUserAuthenticateMethod";
    public final C0M4 A02 = C271918d.A00(131803);
    public final C0M4 A01 = C271918d.A00(131507);
    public final C0M4 A03 = AbstractC44811L6q.A0F();
    public final C0M4 A00 = C271818c.A00(65570);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C46826MRq c46826MRq = (C46826MRq) obj;
        RoomGuestCredentials roomGuestCredentials = c46826MRq.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("adid", ((C48340Mzb) this.A01.get()).A00()));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        C0M4 c0m4 = this.A03;
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(c0m4)));
        arrayListA0t.add(new BasicNameValuePair("email", roomGuestCredentials.A02));
        arrayListA0t.add(new BasicNameValuePair("password", roomGuestCredentials.A03));
        arrayListA0t.add(new BasicNameValuePair("generate_analytics_claim", ConstantsKt.CAMERA_ID_BACK));
        arrayListA0t.add(new BasicNameValuePair("cpl", String.valueOf(true)));
        String strA04 = ((C30841Pv) this.A00.get()).A04(C1QL.A2s);
        if (strA04 != null) {
            arrayListA0t.add(new BasicNameValuePair("family_device_id", strA04));
        }
        arrayListA0t.add(new BasicNameValuePair("guest_name", roomGuestCredentials.A00));
        arrayListA0t.add(new BasicNameValuePair("room_link_uri", roomGuestCredentials.A01));
        arrayListA0t.add(new BasicNameValuePair("credentials_type", MaW.A00(((PasswordCredentials) roomGuestCredentials).A01)));
        String str = c46826MRq.A02;
        arrayListA0t.add(str != null ? new BasicNameValuePair("machine_id", str) : new BasicNameValuePair("generate_machine_id", ConstantsKt.CAMERA_ID_BACK));
        String str2 = c46826MRq.A01;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair("auth_secure_device_id", str2));
        }
        ((C48323MzH) this.A02.get()).A00(AbstractC44812L6r.A12(c0m4), arrayListA0t);
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "authenticate");
        return AbstractC44813L6s.A0E(c864640tA0G, "auth/login", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        String str = ((C46826MRq) obj).A00.A02;
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        String strA0J = C0FA.A0J(abstractC38141kxA01.A0G("uid"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kxA01, "access_token", null);
        String strA0J2 = C0FA.A0J(abstractC38141kxA01.A0G("user_storage_key"), "");
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA01, "user_storage_key_prev", "");
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA01, "machine_id", null);
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA01, "secret", null);
        String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA01, "session_key", null);
        return new AuthenticationResultImpl(new FacebookCredentials(strA0J, strA0q, null, null, null, strA0q4, strA0q5, str, AbstractC93744aC.A0q(abstractC38141kxA01, "analytics_claim", null), true), C0FA.A04(abstractC38141kxA01.A0G("confirmed")), strA0J, strA0q3, strA0J2, strA0q2);
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.credentials.TwoFactorCredentials;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Npb */
/* loaded from: classes9.dex */
public final class C49502Npb implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AlohaAuthenticateMethod";
    public final Context A00;
    public final LFt A01;
    public final C99164kC A02;
    public final N06 A03 = AbstractC44812L6r.A0J();
    public final C48340Mzb A06 = AbstractC44812L6r.A0R();
    public final C30851Pw A05 = AbstractC44812L6r.A0P();
    public final C30841Pv A04 = AbstractC44812L6r.A0O();

    public C49502Npb() {
        Context contextA00 = AbstractC272018e.A00();
        this.A00 = contextA00;
        this.A02 = AbstractC44812L6r.A0I(contextA00);
        this.A01 = (LFt) AbstractC272018e.A07(contextA00, 114784);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MVX mvx = (MVX) obj;
        PasswordCredentials passwordCredentials = mvx.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("meta_inf_fbmeta", AbstractC44811L6q.A0W(this.A02)));
        arrayListA0t.add(new BasicNameValuePair("adid", this.A06.A00()));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(this.A05)));
        arrayListA0t.add(new BasicNameValuePair("email", passwordCredentials.A02));
        arrayListA0t.add(new BasicNameValuePair("password", passwordCredentials.A03));
        arrayListA0t.add(new BasicNameValuePair("cpl", String.valueOf(true)));
        arrayListA0t.add(new BasicNameValuePair("proxy_user_id", mvx.A05));
        arrayListA0t.add(new BasicNameValuePair("proxy_signed_proxy_user_id", mvx.A04));
        String str = mvx.A03;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("software_device_access_token", str));
        }
        String strA04 = this.A04.A04(C1QL.A0J);
        if (strA04 != null) {
            arrayListA0t.add(new BasicNameValuePair("family_device_id", strA04));
        }
        LFt lFt = this.A01;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        int i = 0;
        do {
            String strA08 = ((C51Y) lFt.A03.get()).A08(i);
            if (!AbstractC29281Ij.A0A(strA08)) {
                arrayListA0t2.add(strA08);
            }
            i++;
        } while (i < 2);
        if (!arrayListA0t2.isEmpty()) {
            arrayListA0t.add(new BasicNameValuePair("sim_serials", AbstractC44814L6t.A0q(arrayListA0t2)));
        }
        Integer num = passwordCredentials.A01;
        String strA00 = MaW.A00(num);
        if (strA00 != null) {
            arrayListA0t.add(new BasicNameValuePair("credentials_type", strA00));
        }
        if (mvx.A07) {
            arrayListA0t.add(new BasicNameValuePair("generate_session_cookies", ConstantsKt.CAMERA_ID_BACK));
        }
        String str2 = mvx.A06;
        arrayListA0t.add(str2 != null ? new BasicNameValuePair("machine_id", str2) : new BasicNameValuePair("generate_machine_id", ConstantsKt.CAMERA_ID_BACK));
        if ((num == C0RG.A0I || num == C0RG.A0M || num == C0RG.A0N || num == C0RG.A0j) && (passwordCredentials instanceof TwoFactorCredentials)) {
            TwoFactorCredentials twoFactorCredentials = (TwoFactorCredentials) passwordCredentials;
            arrayListA0t.add(new BasicNameValuePair("twofactor_code", twoFactorCredentials.A01));
            arrayListA0t.add(new BasicNameValuePair("userid", twoFactorCredentials.A02));
            arrayListA0t.add(new BasicNameValuePair("first_factor", twoFactorCredentials.A00));
        }
        C864640t c864640tA0F = AbstractC44813L6s.A0F(new BasicNameValuePair("currently_logged_in_userid", ((FbUserSessionImpl) AbstractC93754aD.A0N(this.A00)).A00), arrayListA0t);
        c864640tA0F.A0F = "method/auth.login";
        c864640tA0F.A0A = mvx.A01;
        c864640tA0F.A0B = mvx.A02;
        c864640tA0F.A0J = arrayListA0t;
        return AbstractC44812L6r.A0U(c864640tA0F, C0RG.A01);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        MVX mvx = (MVX) obj;
        c867842a.A03();
        String str = mvx.A00.A02;
        return this.A03.A00(c867842a.A01(), str, AnonymousClass001.A0X(this), mvx.A07);
    }
}

package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.credentials.TwoFactorCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Nph */
/* loaded from: classes9.dex */
public final class C49508Nph implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthenticateMethod";
    public final Context A00;
    public final LFt A01;
    public final C99164kC A02;
    public final C0M4 A09 = C271918d.A00(131803);
    public final C48281MyY A0C = (C48281MyY) AbstractC272018e.A05(131245);
    public final N06 A03 = AbstractC44812L6r.A0J();
    public final C48340Mzb A05 = AbstractC44812L6r.A0R();
    public final C0M4 A0A = AbstractC44811L6q.A0F();
    public final C30841Pv A04 = AbstractC44812L6r.A0O();
    public final C0M4 A08 = ECG.A0M();
    public final C0M4 A06 = C271818c.A00(49161);
    public final C0M4 A0B = C271818c.A00(49240);
    public final C0M4 A07 = C271818c.A00(131804);

    public C49508Nph() {
        Context contextA00 = AbstractC272018e.A00();
        this.A00 = contextA00;
        this.A02 = AbstractC44812L6r.A0I(contextA00);
        this.A01 = (LFt) AbstractC272018e.A07(contextA00, 114784);
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x027d  */
    @Override // p000X.InterfaceC93664a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C48187MvZ c48187MvZ = (C48187MvZ) obj;
        PasswordCredentials passwordCredentials = c48187MvZ.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("adid", this.A05.A00()));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        C0M4 c0m4 = this.A0A;
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(c0m4)));
        arrayListA0t.add(new BasicNameValuePair("email", passwordCredentials.A02));
        arrayListA0t.add(new BasicNameValuePair("password", passwordCredentials.A03));
        arrayListA0t.add(new BasicNameValuePair("generate_analytics_claim", ConstantsKt.CAMERA_ID_BACK));
        arrayListA0t.add(new BasicNameValuePair("community_id", c48187MvZ.A03));
        String str = c48187MvZ.A06;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair(C18M.A00(2132), str));
        }
        String str2 = c48187MvZ.A04;
        if (!TextUtils.isEmpty(str2)) {
            arrayListA0t.add(new BasicNameValuePair("idp_sid", str2));
        }
        arrayListA0t.add(new BasicNameValuePair("cpl", String.valueOf(true)));
        int i = passwordCredentials.A00;
        if (i > 0) {
            arrayListA0t.add(new BasicNameValuePair("try_num", String.valueOf(i)));
        }
        String strA04 = this.A04.A04(C1QL.A0P);
        if (strA04 != null) {
            arrayListA0t.add(new BasicNameValuePair("family_device_id", strA04));
        }
        arrayListA0t.add(new BasicNameValuePair("secure_family_device_id", ""));
        LFt lFt = this.A01;
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        int i2 = 0;
        do {
            String strA08 = ((C51Y) lFt.A03.get()).A08(i2);
            if (!AbstractC29281Ij.A0A(strA08)) {
                arrayListA0t2.add(strA08);
            }
            i2++;
        } while (i2 < 2);
        if (!arrayListA0t2.isEmpty()) {
            arrayListA0t.add(new BasicNameValuePair("sim_serials", AbstractC44814L6t.A0q(arrayListA0t2)));
        }
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(this.A00);
        Integer num = passwordCredentials.A01;
        String strA00 = MaW.A00(num);
        if (strA00 != null) {
            if (passwordCredentials instanceof TwoFactorCredentials) {
                strA00 = MaW.A00(C0RG.A0I);
            }
            arrayListA0t.add(new BasicNameValuePair("credentials_type", strA00));
        }
        if (!AbstractC29281Ij.A0A("") && !AbstractC29281Ij.A0A("")) {
            arrayListA0t.add(new BasicNameValuePair("fb4a_shared_phone_cpl_experiment", ""));
            arrayListA0t.add(new BasicNameValuePair("fb4a_shared_phone_cpl_group", ""));
        }
        if (c48187MvZ.A08) {
            arrayListA0t.add(new BasicNameValuePair("generate_session_cookies", ConstantsKt.CAMERA_ID_BACK));
        }
        String str3 = c48187MvZ.A05;
        if (str3 != null) {
            arrayListA0t.add(new BasicNameValuePair(Property.SYMBOL_Z_ORDER_SOURCE, str3));
        }
        String str4 = c48187MvZ.A07;
        arrayListA0t.add(str4 != null ? new BasicNameValuePair("machine_id", str4) : new BasicNameValuePair("generate_machine_id", ConstantsKt.CAMERA_ID_BACK));
        String str5 = c48187MvZ.A01;
        if (str5 != null) {
            arrayListA0t.add(new BasicNameValuePair("auth_secure_device_id", str5));
        }
        String str6 = c48187MvZ.A02;
        if (str6 != null) {
            arrayListA0t.add(new BasicNameValuePair("code_verifier", str6));
        }
        ((C48323MzH) this.A09.get()).A00(AbstractC44812L6r.A12(c0m4), arrayListA0t);
        C0M4 c0m42 = this.A08;
        if (C18N.A1X(C18N.A0N(c0m42), 18296826969066422L)) {
            try {
                arrayListA0t.add(new BasicNameValuePair("meta_inf_fbmeta", this.A02.A03(((C1Ed) c0m42.get()).Ac4(18296826969000885L), ((C1Ed) c0m42.get()).Ac4(18296826969131959L))));
            } catch (Exception unused) {
            }
        } else {
            arrayListA0t.add(new BasicNameValuePair("meta_inf_fbmeta", AbstractC44811L6q.A0W(this.A02)));
        }
        if ((num == C0RG.A0I || num == C0RG.A0N || num == C0RG.A0j) && (passwordCredentials instanceof TwoFactorCredentials)) {
            TwoFactorCredentials twoFactorCredentials = (TwoFactorCredentials) passwordCredentials;
            arrayListA0t.add(new BasicNameValuePair("twofactor_code", twoFactorCredentials.A01));
            arrayListA0t.add(new BasicNameValuePair("userid", twoFactorCredentials.A02));
            arrayListA0t.add(new BasicNameValuePair("first_factor", twoFactorCredentials.A00));
        }
        C48281MyY c48281MyY = this.A0C;
        if (!TextUtils.isEmpty(c48281MyY.A00())) {
            arrayListA0t.add(new BasicNameValuePair("advertiser_id", c48281MyY.A00()));
        }
        if (!C97454hG.A00((C97454hG) this.A06.get())) {
            NKn nKn = (NKn) this.A07.get();
            if (NKn.A00(nKn) && !NKn.A01(nKn) && NKn.A00(nKn) && !NKn.A01(nKn) && ((C44955LEa) nKn.A01.get()).A03(MJG.A0V, true) == 2) {
                C57261Sjt c57261SjtA08 = AbstractC36435HSq.A13(this.A0B).A08(fbUserSessionA0N, "login");
                arrayListA0t.add(new BasicNameValuePair("encrypted_msisdn", c57261SjtA08 != null ? c57261SjtA08.A02 : ""));
            }
        }
        return AbstractC44813L6s.A0E(AbstractC44813L6s.A0F(new BasicNameValuePair("currently_logged_in_userid", ((FbUserSessionImpl) fbUserSessionA0N).A00), arrayListA0t), "auth/login", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C48187MvZ c48187MvZ = (C48187MvZ) obj;
        c867842a.A03();
        String str = c48187MvZ.A00.A02;
        return this.A03.A00(c867842a.A01(), str, AnonymousClass001.A0X(this), c48187MvZ.A08);
    }
}

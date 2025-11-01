package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.8CE */
/* loaded from: classes5.dex */
public final class C8CE extends C4I1 {
    public final C1Ae A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final InterfaceC90234Iy A04;

    public C8CE(C1Ae c1Ae) {
        this.A00 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A01 = C273318u.A03(interfaceC76673fl, 66978);
        this.A02 = C273318u.A03(interfaceC76673fl, 66892);
        this.A04 = (InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl, 65552);
        this.A03 = C273518x.A00(16421);
    }

    @Override // p000X.C4I1
    public void A05() {
        FbUserSession fbUserSession = C19p.A07;
        C175468Ha c175468Ha = (C175468Ha) AbstractC29061Hl.A05(this.A00.A00.A00, C1BN.A06(this.A04), 66472);
        c175468Ha.A0G.clear();
        c175468Ha.A0H.clear();
    }

    @Override // p000X.C4I1
    public void A0B(String str, byte[] bArr) throws JSONException, NumberFormatException {
        C35261ff c35261ff;
        String str2;
        String string;
        String string2;
        String string3;
        C205409oo c205409oo = (C205409oo) C273418w.A0D(this.A01);
        Charset charsetForName = Charset.forName("UTF-8");
        C24750yX.A0C(charsetForName);
        try {
            JSONObject jSONObjectA18 = C18N.A18(new String(bArr, charsetForName));
            long j = -1;
            long j2 = (!jSONObjectA18.has("effect_id") || (string3 = jSONObjectA18.getString("effect_id")) == null || string3.length() == 0) ? -1L : Long.parseLong(string3);
            int iOptInt = jSONObjectA18.optInt("m_u", 1);
            if (jSONObjectA18.has("previous_effect_id") && (string2 = jSONObjectA18.getString("previous_effect_id")) != null && string2.length() != 0) {
                j = Long.parseLong(string2);
            }
            String string4 = jSONObjectA18.has("user_id") ? jSONObjectA18.getString("user_id") : "";
            if (jSONObjectA18.has("effect_name")) {
                jSONObjectA18.getString("effect_name");
            }
            if (jSONObjectA18.has("effect_thumbnail_uri") && (string = jSONObjectA18.getString("effect_thumbnail_uri")) != null && string.length() != 0) {
                C0C4.A04(string);
            }
            if (jSONObjectA18.has("effect_crypto_hash")) {
                jSONObjectA18.getString("effect_crypto_hash");
            }
            C24750yX.A0F(string4);
            C24750yX.A0G(string4, 4);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(this.A04);
            if (string4.equals(AbstractC93744aC.A0f(this.A00, 66270))) {
                return;
            }
            C273418w.A0G(this.A02);
            C24750yX.A0G(fbUserSessionA06, 0);
            if (C209689yP.A00(fbUserSessionA06, str)) {
                C273418w.A0E(this.A03).execute(new AVS(fbUserSessionA06, this, str, string4, iOptInt, j, j2));
            }
        } catch (NumberFormatException unused) {
            c35261ff = (C35261ff) C273418w.A0D(c205409oo.A00);
            str2 = "rtc_android_peer_effect_changed_id_parse_error";
            c35261ff.A01(str2);
        } catch (JSONException unused2) {
            c35261ff = (C35261ff) C273418w.A0D(c205409oo.A00);
            str2 = "rtc_android_peer_effect_json_parse_error";
            c35261ff.A01(str2);
        }
    }
}

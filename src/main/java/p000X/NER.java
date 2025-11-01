package p000X;

import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NER {
    public static final NER A00 = new NER();

    public final C46076Lpd A00(String str) throws JSONException {
        try {
            try {
                JSONObject jSONObjectA18 = C18N.A18(AbstractC44815L6u.A0k(str, 0));
                if (jSONObjectA18.getInt("v") == 5) {
                    String strA0r = AbstractC44810L6p.A0r("erc", jSONObjectA18);
                    String string = jSONObjectA18.getString("pkid");
                    JSONObject jSONObjectA13 = AbstractC44810L6p.A13("drvspec", jSONObjectA18);
                    try {
                        C44961LEk c44961LEkA00 = AbstractC44960LEj.A00(AbstractC44810L6p.A0r("root_scope", jSONObjectA13));
                        if (c44961LEkA00 == null) {
                            C18960nH.A0E("DerivationSpec", "Failed to parse derivation spec: root_scope is null");
                            return null;
                        }
                        C44961LEk c44961LEkA002 = AbstractC44960LEj.A00(AbstractC44810L6p.A0r("root_rotatable_scope", jSONObjectA13));
                        if (c44961LEkA002 == null) {
                            C18960nH.A0E("DerivationSpec", "Failed to parse derivation spec: root_rotatable_scope is null");
                            return null;
                        }
                        C44961LEk c44961LEkA003 = AbstractC44960LEj.A00(AbstractC44810L6p.A0r("root_stored_scope", jSONObjectA13));
                        if (c44961LEkA003 == null) {
                            C18960nH.A0E("DerivationSpec", "Failed to parse derivation spec: root_stored_scope is null");
                            return null;
                        }
                        C44961LEk c44961LEkA004 = AbstractC44960LEj.A00(AbstractC44810L6p.A0r("use_case_scope", jSONObjectA13));
                        if (c44961LEkA004 == null) {
                            C18960nH.A0E("DerivationSpec", "Failed to parse derivation spec: use_case_scope is null");
                            return null;
                        }
                        C44961LEk c44961LEkA005 = AbstractC44960LEj.A00(AbstractC44810L6p.A0r("salt", jSONObjectA13));
                        if (c44961LEkA005 == null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Failed to parse derivation spec: ");
                            sbA0k.append(c44961LEkA005);
                            C18960nH.A0E("DerivationSpec", AnonymousClass001.A0e(" is null", sbA0k));
                            return null;
                        }
                        C46075Lpc c46075Lpc = new C46075Lpc();
                        c46075Lpc.A01 = c44961LEkA00;
                        c46075Lpc.A00 = c44961LEkA002;
                        c46075Lpc.A02 = c44961LEkA003;
                        c46075Lpc.A04 = c44961LEkA004;
                        c46075Lpc.A03 = c44961LEkA005;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C44961LEk c44961LEkA006 = AbstractC44960LEj.A00(jSONObjectA18.getString("prf"));
                        if (c44961LEkA006 != null) {
                            C46090Lpv c46090Lpv = new C46090Lpv();
                            c46090Lpv.A00 = c44961LEkA006;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C24750yX.A0F(string);
                            C24750yX.A0G(string, 3);
                            C46076Lpd c46076Lpd = new C46076Lpd();
                            c46076Lpd.A00 = 5;
                            c46076Lpd.A03 = strA0r;
                            c46076Lpd.A04 = string;
                            c46076Lpd.A02 = c46090Lpv;
                            c46076Lpd.A01 = c46075Lpc;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c46076Lpd;
                        }
                    } catch (JSONException e) {
                        C18960nH.A0H("DerivationSpec", "Failed to parse derivation spec", e);
                    }
                }
            } catch (JSONException unused) {
            }
            return null;
        } catch (IllegalArgumentException unused2) {
            return null;
        }
    }
}

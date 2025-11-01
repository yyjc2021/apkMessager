package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Jrb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41912Jrb {
    public FbSharedPreferences A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public int A0E;
    public int A0F;
    public String A0G;
    public String A0H;

    public AbstractC41912Jrb(C58462jc c58462jc, FbSharedPreferences fbSharedPreferences) {
        this.A00 = fbSharedPreferences;
        this.A02 = AbstractC36437HSs.A12(c58462jc, 2083788458);
        this.A0H = AbstractC36437HSs.A12(c58462jc, 1332059137);
        this.A0F = c58462jc.getIntValue(115180);
        this.A0E = c58462jc.getIntValue(-1677107199);
        String strA0q = c58462jc.A0q();
        this.A0D = strA0q == null ? "" : strA0q;
        this.A06 = AbstractC36437HSs.A12(c58462jc, 507156368);
        this.A07 = AbstractC36437HSs.A12(c58462jc, -1458021726);
        this.A0G = AbstractC36437HSs.A12(c58462jc, -1458021725);
        this.A0C = AbstractC36437HSs.A12(c58462jc, 740313396);
        this.A04 = AbstractC36437HSs.A12(c58462jc, 2097666357);
        this.A05 = AbstractC36437HSs.A12(c58462jc, -2010541977);
        this.A09 = AbstractC36437HSs.A12(c58462jc, 1932263261);
        this.A08 = AbstractC36437HSs.A12(c58462jc, 1172382924);
        this.A0B = AbstractC36437HSs.A12(c58462jc, 1687144399);
        this.A0A = AbstractC36437HSs.A12(c58462jc, 1836357822);
        this.A01 = AbstractC36437HSs.A12(c58462jc, 544498023);
        this.A03 = AbstractC36437HSs.A12(c58462jc, -804235987);
    }

    public static C28051Cd A01(C48c c48c, C28051Cd c28051Cd, AbstractC41912Jrb abstractC41912Jrb, String str) {
        c48c.CkF(c28051Cd, str);
        return abstractC41912Jrb.A02();
    }

    public C28051Cd A02() {
        if (this instanceof C39297Ilb) {
            return C18N.A0T(C18O.A0N().A0Q);
        }
        if (this instanceof C39298Ilc) {
            return C18N.A0T(C18O.A0N().A0F);
        }
        if (this instanceof C39299Ild) {
            return C18N.A0T(C18O.A0N().A0D);
        }
        AbstractC93744aC.A17(((C39300Ile) this).A00);
        return C18N.A0T(C18O.A0N().A03);
    }

    public String A03(String str) {
        return this.A00.BGI(C18N.A0S(A02(), str), "");
    }

    public void A04(C48c c48c) {
        c48c.Ck8(C18N.A0S(A01(c48c, C18N.A0S(A01(c48c, C18N.A0S(A02(), "campaign_id_key"), this, this.A02), "type_key"), this, this.A0H), "ttl_key"), this.A0F);
        c48c.Ck8(C18N.A0S(A02(), "delay_interval_key"), this.A0E);
        c48c.CkF(C18N.A0S(A01(c48c, C18N.A0S(A01(c48c, C18N.A0S(A01(c48c, C18N.A0S(A01(c48c, C18N.A0S(A01(c48c, C18N.A0S(A01(c48c, C18N.A0S(A01(c48c, C18N.A0S(A01(c48c, C18N.A0S(A01(c48c, C18N.A0S(A01(c48c, C18N.A0S(A01(c48c, C18N.A0S(A01(c48c, C18N.A0S(A02(), "title_key"), this, this.A0D), "description_text_key"), this, this.A06), "description_text2_key"), this, this.A07), "description_text3_key"), this, this.A0G), "terms_and_conditions_text_key"), this, this.A0C), "clickable_link_text_key"), this, this.A04), "clickable_link_url_key"), this, this.A05), "primary_button_text_key"), this, this.A09), "primary_button_intent_key"), this, this.A08), "secondary_button_text_key"), this, this.A0B), "secondary_button_intent_key"), this, this.A0A), "back_button_behavior"), this, this.A01), "campaign_token_to_refresh_type_key"), this.A03);
    }

    public AbstractC41912Jrb(FbSharedPreferences fbSharedPreferences) {
        this.A00 = fbSharedPreferences;
        this.A02 = A03("campaign_id_key");
        this.A0H = A03("type_key");
        this.A0F = this.A00.Atr(C18N.A0S(A02(), "ttl_key"), 0);
        this.A0E = this.A00.Atr(C18N.A0S(A02(), "delay_interval_key"), 0);
        this.A0D = A03("title_key");
        this.A06 = A03("description_text_key");
        this.A07 = A03("description_text2_key");
        this.A0G = A03("description_text3_key");
        this.A0C = A03("terms_and_conditions_text_key");
        this.A04 = A03("clickable_link_text_key");
        this.A05 = A03("clickable_link_url_key");
        this.A09 = A03("primary_button_text_key");
        this.A08 = A03("primary_button_intent_key");
        this.A0B = A03("secondary_button_text_key");
        this.A0A = A03("secondary_button_intent_key");
        this.A01 = A03("back_button_behavior");
        this.A03 = A03("campaign_token_to_refresh_type_key");
    }
}

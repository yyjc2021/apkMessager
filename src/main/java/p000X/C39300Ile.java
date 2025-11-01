package p000X;

import android.content.Context;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Ile */
/* loaded from: classes8.dex */
public final class C39300Ile extends AbstractC41912Jrb {
    public Context A00;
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

    public C39300Ile(Context context, C58462jc c58462jc, FbSharedPreferences fbSharedPreferences) {
        super(c58462jc, fbSharedPreferences);
        this.A0B = "";
        this.A04 = "";
        this.A05 = "";
        this.A06 = "";
        this.A0A = "";
        this.A08 = "";
        this.A02 = "";
        this.A01 = "";
        this.A09 = "";
        this.A07 = "";
        this.A03 = "";
        this.A0C = "";
        this.A00 = context;
        String strA0q = c58462jc.A0q();
        this.A0B = strA0q == null ? "" : strA0q;
        String strA0t = c58462jc.A0t(507156368);
        this.A04 = strA0t == null ? "" : strA0t;
        String strA0t2 = c58462jc.A0t(-1458021726);
        this.A05 = strA0t2 == null ? "" : strA0t2;
        String strA0t3 = c58462jc.A0t(-1458021725);
        this.A06 = strA0t3 == null ? "" : strA0t3;
        String strA0t4 = c58462jc.A0t(740313396);
        this.A0A = strA0t4 == null ? "" : strA0t4;
        String strA0t5 = c58462jc.A0t(1932263261);
        this.A08 = strA0t5 == null ? "" : strA0t5;
        String strA0t6 = c58462jc.A0t(1687144399);
        this.A02 = strA0t6 == null ? "" : strA0t6;
        String strA0t7 = c58462jc.A0t(544498023);
        this.A01 = strA0t7 == null ? "" : strA0t7;
        String strA0i = c58462jc.A0i();
        this.A09 = strA0i == null ? "" : strA0i;
        String strA0t8 = c58462jc.A0t(-877823861);
        this.A07 = strA0t8 == null ? "" : strA0t8;
        String strA0t9 = c58462jc.A0t(2097666357);
        this.A03 = strA0t9 == null ? "" : strA0t9;
        String typeName = c58462jc.getTypeName();
        this.A0C = typeName == null ? "" : typeName;
    }

    public static C39300Ile A00(Context context, FbSharedPreferences fbSharedPreferences) {
        C39300Ile c39300Ile = new C39300Ile(fbSharedPreferences);
        c39300Ile.A0B = "";
        c39300Ile.A04 = "";
        c39300Ile.A05 = "";
        c39300Ile.A06 = "";
        c39300Ile.A0A = "";
        c39300Ile.A08 = "";
        c39300Ile.A02 = "";
        c39300Ile.A01 = "";
        c39300Ile.A09 = "";
        c39300Ile.A07 = "";
        c39300Ile.A03 = "";
        c39300Ile.A0C = "";
        c39300Ile.A00 = context;
        c39300Ile.A0B = c39300Ile.A03("title_key");
        c39300Ile.A04 = c39300Ile.A03("description_text_key");
        c39300Ile.A05 = c39300Ile.A03("description_text2_key");
        c39300Ile.A06 = c39300Ile.A03("description_text3_key");
        c39300Ile.A0A = c39300Ile.A03("terms_and_conditions_text_key");
        c39300Ile.A02 = c39300Ile.A03("secondary_button_text_key");
        c39300Ile.A01 = c39300Ile.A03("back_button_behavior");
        c39300Ile.A09 = c39300Ile.A03("subtitle_key");
        c39300Ile.A08 = c39300Ile.A03("primary_button_text_key");
        c39300Ile.A07 = c39300Ile.A03("image_url_key");
        c39300Ile.A03 = c39300Ile.A03("clickable_link_text_key");
        c39300Ile.A0C = c39300Ile.A03("optin_type_name_key");
        return c39300Ile;
    }

    public void A05() {
        C48c c48cEdit = super.A00.edit();
        super.A04(c48cEdit);
        C4JC c4jc = (C4JC) C18O.A0N().A03.getValue();
        c48cEdit.CkF(C18N.A0S(c4jc, "title_key"), this.A0B);
        c48cEdit.CkF(C18N.A0S(c4jc, "description_text_key"), this.A04);
        c48cEdit.CkF(C18N.A0S(c4jc, "description_text2_key"), this.A05);
        c48cEdit.CkF(C18N.A0S(c4jc, "description_text3_key"), this.A06);
        c48cEdit.CkF(C18N.A0S(c4jc, "terms_and_conditions_text_key"), this.A0A);
        c48cEdit.CkF(C18N.A0S(c4jc, "secondary_button_text_key"), this.A02);
        c48cEdit.CkF(C18N.A0S(c4jc, "back_button_behavior"), this.A01);
        c48cEdit.CkF(C18N.A0S(c4jc, "subtitle_key"), this.A09);
        c48cEdit.CkF(C18N.A0S(c4jc, "primary_button_text_key"), this.A08);
        c48cEdit.CkF(C18N.A0S(c4jc, "image_url_key"), this.A07);
        c48cEdit.CkF(C18N.A0S(c4jc, "clickable_link_text_key"), this.A03);
        c48cEdit.CkF(C18N.A0S(c4jc, "optin_type_name_key"), this.A0C);
        if (C18N.A1X(C1CO.A08(), 36310632788329501L)) {
            c48cEdit.commitImmediately();
        } else {
            c48cEdit.commit();
        }
    }
}

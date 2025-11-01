package p000X;

import android.content.Context;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ilc */
/* loaded from: classes8.dex */
public final class C39298Ilc extends AbstractC41912Jrb {
    public Context A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;

    public void A05() {
        C48c c48cEdit = super.A00.edit();
        super.A04(c48cEdit);
        C4JC c4jc = (C4JC) C18O.A0N().A0F.getValue();
        c48cEdit.CkF(C18N.A0S(c4jc, "image_url_key"), this.A08);
        c48cEdit.CkF(C18N.A0S(c4jc, "facepile_text_key"), this.A07);
        C48c c48cPutBoolean = c48cEdit.putBoolean(C18N.A0S(c4jc, "should_show_confirmation_key"), this.A09);
        c48cPutBoolean.CkF(C18N.A0S(c4jc, "confirmation_title_key"), this.A06);
        c48cPutBoolean.CkF(C18N.A0S(c4jc, "confirmation_description_key"), this.A03);
        c48cPutBoolean.CkF(C18N.A0S(c4jc, "confirmation_primary_button_text_key"), this.A04);
        c48cPutBoolean.CkF(C18N.A0S(c4jc, "confirmation_secondary_button_text_key"), this.A05);
        c48cPutBoolean.CkF(C18N.A0S(c4jc, "confirmation_back_button_behavior_key"), this.A02);
        c48cEdit.CkF(C18N.A0S(c4jc, "facepile_profile_picture_urls_key"), AbstractC42371tb.A01(this.A01));
        c48cEdit.commit();
    }
}

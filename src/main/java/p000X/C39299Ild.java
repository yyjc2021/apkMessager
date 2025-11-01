package p000X;

import android.content.Context;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.io.IOException;

/* renamed from: X.Ild */
/* loaded from: classes8.dex */
public final class C39299Ild extends AbstractC41912Jrb {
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
    public boolean A0A;

    public static C39299Ild A00(Context context, FbSharedPreferences fbSharedPreferences) {
        AbstractC93744aC.A17(context);
        C39299Ild c39299Ild = new C39299Ild(fbSharedPreferences);
        c39299Ild.A00 = context;
        c39299Ild.A08 = c39299Ild.A03("subtitle_key");
        c39299Ild.A03 = c39299Ild.A03("image_url_key");
        FbSharedPreferences fbSharedPreferences2 = ((AbstractC41912Jrb) c39299Ild).A00;
        c39299Ild.A0A = fbSharedPreferences2.Ac7(C18N.A0S(c39299Ild.A02(), "should_use_default_image_key"), false);
        c39299Ild.A02 = c39299Ild.A03("facepile_text_key");
        c39299Ild.A05 = c39299Ild.A03("primary_button_step_key");
        c39299Ild.A04 = c39299Ild.A03("primary_button_action_key");
        c39299Ild.A07 = c39299Ild.A03("secondary_button_step_key");
        c39299Ild.A06 = c39299Ild.A03("secondary_button_action_key");
        c39299Ild.A09 = fbSharedPreferences2.Ac7(C18N.A0S(c39299Ild.A02(), "secondary_button_override_back_only_key"), false);
        c39299Ild.A01 = ImmutableList.m410of();
        try {
            c39299Ild.A01 = AbstractC42371tb.A00(c39299Ild.A03("facepile_profile_picture_urls_key"));
            return c39299Ild;
        } catch (IOException e) {
            C18960nH.A06(C39299Ild.class, "Failed to read zero optin facepile URLs from shared prefs", e);
            return c39299Ild;
        }
    }

    public void A05() {
        C48c c48cEdit = super.A00.edit();
        super.A04(c48cEdit);
        C4JC c4jc = (C4JC) C18O.A0N().A0D.getValue();
        c48cEdit.CkF(C18N.A0S(c4jc, "subtitle_key"), this.A08);
        c48cEdit.CkF(C18N.A0S(c4jc, "image_url_key"), this.A03);
        C48c c48cPutBoolean = c48cEdit.putBoolean(C18N.A0S(c4jc, "should_use_default_image_key"), this.A0A);
        c48cPutBoolean.CkF(C18N.A0S(c4jc, "facepile_text_key"), this.A02);
        c48cPutBoolean.CkF(C18N.A0S(c4jc, "primary_button_step_key"), this.A05);
        c48cPutBoolean.CkF(C18N.A0S(c4jc, "primary_button_action_key"), this.A04);
        c48cPutBoolean.CkF(C18N.A0S(c4jc, "secondary_button_step_key"), this.A07);
        c48cPutBoolean.CkF(C18N.A0S(c4jc, "secondary_button_action_key"), this.A06);
        c48cPutBoolean.putBoolean(C18N.A0S(c4jc, "secondary_button_override_back_only_key"), this.A09);
        c48cEdit.CkF(C18N.A0S(c4jc, "facepile_profile_picture_urls_key"), AbstractC42371tb.A01(this.A01));
        c48cEdit.commit();
    }
}

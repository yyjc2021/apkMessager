package p000X;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.Nlp */
/* loaded from: classes9.dex */
public final class C49310Nlp implements OWD {
    public LSt A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.OWD
    public void C08() {
        C42028Ju8 c42028Ju8 = (C42028Ju8) C273418w.A0D(this.A01);
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMap);
        C62112rg c62112rgA0A = C18O.A0A(C42028Ju8.A01(c42028Ju8), "avatar_profile_picture_exit");
        if (c62112rgA0A.isSampled()) {
            C41600JkG c41600JkG = c42028Ju8.A02;
            String str = c41600JkG.A00;
            if (str == null) {
                str = c41600JkG.A01;
            }
            c62112rgA0A.A7f(AbstractC36434HSp.A00(5), str);
            c62112rgA0A.A6Z("screen_impressions", C42028Ju8.A03(immutableMap));
            c62112rgA0A.A6Z("screen_time_spent", C42028Ju8.A03(immutableMap));
            c62112rgA0A.A5N(AbstractC36434HSp.A00(320), Boolean.valueOf(c42028Ju8.A08));
            c62112rgA0A.A7f("surface", "avatar_profile_picture_loading");
            c62112rgA0A.A7f("mechanism", AbstractC22351AkC.A00(57));
            c62112rgA0A.A7f("referrer_mechanism", c42028Ju8.A06);
            c62112rgA0A.A7f("referrer_surface", c42028Ju8.A07);
            c62112rgA0A.A6Z("poses_number_times_selected", C42028Ju8.A03(immutableMap));
            c62112rgA0A.A6Z("backgrounds_number_times_selected", C42028Ju8.A03(immutableMap));
            c62112rgA0A.A0J("max_characters_typed");
            c62112rgA0A.A0E("has_clicked_expiration_time_button");
            c62112rgA0A.A7f("flow_type", "default");
            c62112rgA0A.A7f("editor_type", "native");
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.OWD
    public void CJN() {
        C273418w.A0G(this.A02);
    }
}

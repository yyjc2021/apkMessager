package p000X;

import com.facebook.messaging.montage.model.art.ArtPickerCategory;

/* renamed from: X.9vn */
/* loaded from: classes5.dex */
public final class C208659vn {
    public final C0M4 A00 = AbstractC93744aC.A0G();

    public ArtPickerCategory A00(C58462jc c58462jc) {
        ArtPickerCategory artPickerCategory;
        HT4 ht4;
        String strA0m = c58462jc.A0m();
        if (strA0m == null) {
            strA0m = "";
        }
        String strA0t = c58462jc.A0t(-1308851074);
        if (strA0t == null) {
            strA0t = "";
        }
        C8I3 c8i3A00 = C8I3.A00(c58462jc.A0t(2064980278));
        C58462jc c58462jcA0K = C18N.A0K(c58462jc, -1307788907, 2027240176);
        if (c58462jcA0K == null || (ht4 = (HT4) c58462jcA0K.A0S(C58462jc.class, 1494711466)) == null) {
            artPickerCategory = new ArtPickerCategory(c8i3A00, strA0m, strA0t, "", "", false, true);
        } else {
            String strA0t2 = ht4.A0t(-77796550);
            if (strA0t2 == null) {
                strA0t2 = "";
            }
            String strA0t3 = c58462jcA0K.A0t(1974038984);
            if (strA0t3 == null) {
                strA0t3 = "";
            }
            artPickerCategory = new ArtPickerCategory(c8i3A00, strA0m, strA0t, strA0t2, strA0t3, ht4.getBooleanValue(-1575811850), true);
        }
        if (artPickerCategory.A00 == C8I3.UNKNOWN) {
            C18N.A0I(this.A00).DBI("montage_art_artpickercategory_section_intent", AbstractC10760Rg.A0Z("Unknown section intent: ", c58462jc.A0t(2064980278)));
        }
        return artPickerCategory;
    }
}

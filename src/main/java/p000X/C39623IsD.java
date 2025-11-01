package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import java.io.IOException;

/* renamed from: X.IsD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39623IsD extends AbstractC37436Hqc {
    public static final String __redex_internal_original_name = "ImagineTopicalResultsFragment";
    public final C0K4 A00;

    public C39623IsD() {
        C43747KkV c43747KkV = new C43747KkV(this, 41);
        C0K4 c0k4A00 = C43747KkV.A00(C0RG.A0C, new C43747KkV(this, 38), 39);
        this.A00 = AbstractC22352AkD.A0C(new C43747KkV(c0k4A00, 40), c43747KkV, C43751KkZ.A00(null, c0k4A00, 39), AbstractC93734aB.A1G(C37447Hqo.class));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, IOException, IllegalArgumentException {
        Parcelable.Creator creator;
        int iA02 = C0DX.A02(-983244381);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Object obj = SpotlightItem.class.getDeclaredField("CREATOR").get(null);
            if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
                throw AbstractC22361AkM.A0i(SpotlightItem.class);
            }
            Parcelable parcelableA0I = AbstractC22358AkJ.A0I(bundle2, creator, SpotlightItem.class, "spotlight_item");
            if (parcelableA0I == null) {
                throw AnonymousClass001.A0P("Args was not set correctly for ImagineTopicalResultsFragment. Ensure the Fragment is initialized using ImagineTopicalResultsFragment.Args()");
            }
            SpotlightItem spotlightItem = (SpotlightItem) parcelableA0I;
            if (spotlightItem != null) {
                ((C37447Hqo) this.A00.getValue()).A00(spotlightItem);
            }
        }
        C0DX.A08(463365177, iA02);
    }
}

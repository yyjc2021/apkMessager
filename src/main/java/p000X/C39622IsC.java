package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.io.IOException;

/* renamed from: X.IsC */
/* loaded from: classes8.dex */
public final class C39622IsC extends AbstractC37436Hqc {
    public static final String __redex_internal_original_name = "ImagineResultsFragment";
    public final C0K4 A00;

    public C39622IsC() {
        C43747KkV c43747KkV = new C43747KkV(this, 37);
        C0K4 c0k4A00 = C43747KkV.A00(C0RG.A0C, new C43747KkV(this, 34), 35);
        this.A00 = AbstractC22352AkD.A0C(new C43747KkV(c0k4A00, 36), c43747KkV, C43751KkZ.A00(null, c0k4A00, 38), AbstractC93734aB.A1G(C37457Hr2.class));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, IOException, IllegalArgumentException {
        ImagineSuggestion imagineSuggestion;
        Parcelable.Creator creator;
        Parcelable.Creator creator2;
        int iA02 = C0DX.A02(508530076);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        ImagineGeneratedMedia imagineGeneratedMedia = null;
        if (bundle2 != null) {
            Object obj = ImagineSuggestion.class.getDeclaredField("CREATOR").get(null);
            if (!(obj instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) obj) == null) {
                throw AbstractC22361AkM.A0i(ImagineSuggestion.class);
            }
            imagineSuggestion = (ImagineSuggestion) AbstractC22358AkJ.A0I(bundle2, creator2, ImagineSuggestion.class, "suggestion");
        } else {
            imagineSuggestion = null;
        }
        Bundle bundle3 = this.mArguments;
        String string = bundle3 != null ? bundle3.getString("prompt") : null;
        if (imagineSuggestion != null) {
            ((C37457Hr2) this.A00.getValue()).A02(imagineSuggestion);
        } else if (string != null) {
            C37457Hr2 c37457Hr2 = (C37457Hr2) this.A00.getValue();
            Bundle bundle4 = this.mArguments;
            if (bundle4 != null) {
                Object obj2 = ImagineGeneratedMedia.class.getDeclaredField("CREATOR").get(null);
                if (!(obj2 instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj2) == null) {
                    throw AbstractC22361AkM.A0i(ImagineGeneratedMedia.class);
                }
                imagineGeneratedMedia = (ImagineGeneratedMedia) AbstractC22358AkJ.A0I(bundle4, creator, ImagineGeneratedMedia.class, "passthrough_image");
            }
            c37457Hr2.A01(imagineGeneratedMedia, string);
        }
        C0DX.A08(1121032671, iA02);
    }
}

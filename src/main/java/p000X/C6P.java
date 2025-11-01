package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C6P extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "AvatarUsabilitySettingFragment";
    public FbUserSession A00;
    public final C273418w A01 = AbstractC22354AkF.A0C();
    public final C0K4 A03 = C22445All.A00(this, 27);
    public final C0K4 A05 = C22445All.A00(this, 28);
    public final C0K4 A04 = AnonymousClass016.A01(C29260Dpl.A00);
    public final C26765CjC A02 = new C26765CjC(this);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -668726269);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-164767366, iA05);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-2036502167);
        super.onDestroyView();
        C23121AxX c23121AxX = (C23121AxX) this.A05.getValue();
        CL5 cl5 = (CL5) c23121AxX.A00.getValue();
        if (cl5 == null) {
            cl5 = CL5.A05;
        }
        boolean zA1X = AbstractC93744aC.A1X(c23121AxX.A05, cl5);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "avatar_privacy_settings_screen_exit");
        if (c62112rgA0A.isSampled()) {
            AbstractC22361AkM.A17(c62112rgA0A);
            c62112rgA0A.A5N("setting_updated", Boolean.valueOf(zA1X));
            c62112rgA0A.A7f("setting_at_exit", C27686Czv.A00(cl5));
            c62112rgA0A.Beo();
        }
        C0DX.A08(744511333, iA02);
    }
}

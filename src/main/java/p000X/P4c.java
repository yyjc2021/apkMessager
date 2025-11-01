package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes10.dex */
public final class P4c extends P4f {
    public static final String __redex_internal_original_name = "XMDSPhotoReviewFragment";

    @Override // p000X.P4f, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1492209184);
        C24750yX.A0G(layoutInflater, 0);
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(C01932._name_removed__res_0x7f1e081c, viewGroup, false);
        this.A0B = (FrameLayout) layoutInflater.inflate(C01932._name_removed__res_0x7f1e0645, viewGroup2, false);
        C0DX.A08(547932977, iA02);
        return viewGroup2;
    }
}

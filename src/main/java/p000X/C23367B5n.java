package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.TravelDrawerFolderKey;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.B5n, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23367B5n extends C62082rd implements C4IY {
    public static final String __redex_internal_original_name = "TravelFragment";

    @Override // p000X.C4IY
    public DrawerFolderKey Akf() {
        return new TravelDrawerFolderKey("travelDrawerFolderKey");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(634908088);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e07d0, viewGroup, false);
        C0DX.A08(2010977662, iA02);
        return viewInflate;
    }
}

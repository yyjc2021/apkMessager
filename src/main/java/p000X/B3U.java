package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$color.C01872;
import com.google.common.base.Preconditions;

/* loaded from: classes6.dex */
public final class B3U extends C62082rd {
    public static final String __redex_internal_original_name = "FriendsSubTabPlaceholderFragment";

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1336095412);
        View view = new View(layoutInflater.getContext());
        Context context = getContext();
        Preconditions.checkNotNull(context);
        AbstractC165617oR.A11(viewGroup, context.getColor(C01872._name_removed__res_0x7f1802b4));
        C0DX.A08(1340468746, iA02);
        return view;
    }
}

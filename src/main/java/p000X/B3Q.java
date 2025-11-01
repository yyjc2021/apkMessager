package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3Q extends C62082rd {
    public static final String __redex_internal_original_name = "MetaAiThreadingChatsFragment";

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2028964207);
        Context contextRequireContext = requireContext();
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(contextRequireContext);
        AbstractC22359AkK.A19(lithoViewA0N);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(contextRequireContext);
        C24750yX.A0G(migColorSchemeA0Y, 1);
        C24076BZx c24076BZx = new C24076BZx();
        c24076BZx.A00 = migColorSchemeA0Y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0N.A10(c24076BZx);
        C0DX.A08(-1631178510, iA02);
        return lithoViewA0N;
    }
}

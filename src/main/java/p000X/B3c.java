package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.CustomViewPager;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3c extends C62082rd {
    public static final String __redex_internal_original_name = "MetaAiThreadingHistoryFragment";
    public CustomViewPager A00;
    public CG4 A01;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1807471716);
        Context contextRequireContext = requireContext();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextRequireContext);
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setOrientation(1);
        AbstractC22355AkG.A15(linearLayout, -1);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(contextRequireContext);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(contextRequireContext);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C26u c26uA00 = C26D.A00(c41681s6A0L);
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this, 68);
        C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(this, 31);
        C24750yX.A0H(migColorSchemeA0Y, 1, c45761zkA0O);
        C24326Bdz c24326Bdz = new C24326Bdz();
        c24326Bdz.A01 = migColorSchemeA0Y;
        c24326Bdz.A00 = c45761zkA0O;
        c24326Bdz.A02 = c22615AoZA0w;
        c24326Bdz.A03 = c22433AlXA0v;
        lithoViewA0N.A10(AbstractC165617oR.A0G(c26uA00, c24326Bdz));
        lithoViewA0N.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
        List listA0D = AbstractC061004r.A0D(EnumC25938CKk.values());
        CG4 cg4 = new CG4(c0x0A0C);
        cg4.A00 = listA0D;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = cg4;
        CustomViewPager customViewPager = new CustomViewPager(contextRequireContext);
        customViewPager.setId(View.generateViewId());
        customViewPager.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        customViewPager.A02 = false;
        customViewPager.A0T(this.A01);
        this.A00 = customViewPager;
        linearLayout.addView(lithoViewA0N);
        linearLayout.addView(this.A00);
        C0DX.A08(466923619, iA02);
        return linearLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-932041983);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(1035884342, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        CustomViewPager customViewPager;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (bundle != null || (customViewPager = this.A00) == null) {
            return;
        }
        customViewPager.A0M(0);
    }
}

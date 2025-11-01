package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.components.ContourView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ieo */
/* loaded from: classes8.dex */
public final class ViewOnLayoutChangeListenerC39016Ieo extends C39017Iep implements View.OnLayoutChangeListener {
    public static final String __redex_internal_original_name = "ChameleonCaptureOverlayFragment";
    public LithoView A00;

    @Override // p000X.C39017Iep, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1118064367);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0188, false);
        C39023Iev c39023Iev = new C39023Iev(requireContext(), null);
        AbstractC36436HSr.A17(c39023Iev);
        this.A0C = c39023Iev;
        ViewGroup viewGroup2 = (ViewGroup) viewA0F;
        viewGroup2.addView(this.A0C, new C125605vf(-1, -1));
        View viewFindViewById = viewGroup2.findViewById(R.id._name_removed__res_0x7f0b09d1);
        LithoView lithoView = new LithoView(requireContext());
        C187868si c187868si = new C187868si(this, 24);
        EnumC36988Hgc enumC36988Hgc = EnumC36988Hgc.A05;
        C38407IKe c38407IKe = new C38407IKe();
        c38407IKe.A00 = enumC36988Hgc;
        c38407IKe.A01 = c187868si;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c38407IKe);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC165597oP.A00(211));
        int iIndexOfChild = viewGroup2.indexOfChild(viewFindViewById);
        lithoView.setId(viewFindViewById.getId());
        viewGroup2.removeView(viewFindViewById);
        viewGroup2.addView(lithoView, iIndexOfChild, layoutParams);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.findViewById(R.id._name_removed__res_0x7f0b08a5);
        LithoView lithoView2 = new LithoView(requireContext());
        C187868si c187868si2 = new C187868si(this, 25);
        C38407IKe c38407IKe2 = new C38407IKe();
        c38407IKe2.A00 = enumC36988Hgc;
        c38407IKe2.A01 = c187868si2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView2.A10(c38407IKe2);
        AbstractC36436HSr.A17(lithoView2);
        FrameLayout.LayoutParams layoutParamsA0a = AbstractC36437HSs.A0a();
        layoutParamsA0a.gravity = 1;
        viewGroup3.addView(lithoView2, layoutParamsA0a);
        this.A00 = lithoView2;
        C0DX.A08(663743632, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        TextView textView;
        int iA02 = C0DX.A02(984020000);
        ContourView contourView = this.A0A;
        if (contourView != null && (textView = contourView.A0A) != null) {
            textView.removeOnLayoutChangeListener(this);
        }
        this.A00 = null;
        super.onDestroyView();
        C0DX.A08(772891614, iA02);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C24750yX.A0G(view, 0);
        LithoView lithoView = this.A00;
        if (lithoView == null || view.getY() == lithoView.getY()) {
            return;
        }
        lithoView.setY(view.getY());
    }

    @Override // p000X.C39017Iep, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        ContourView contourView = this.A0A;
        if (contourView == null || (textView = contourView.A0A) == null) {
            return;
        }
        textView.addOnLayoutChangeListener(this);
    }
}

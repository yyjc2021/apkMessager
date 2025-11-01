package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.List;

/* renamed from: X.FDp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32379FDp extends AbstractC32375FDl {
    public static final String __redex_internal_original_name = "XMDSSelfieReviewFragment";
    public FrameLayout A00;
    public List A01;
    public View A02;
    public FDt A03;
    public boolean A04;

    public static final void A01(View.OnClickListener onClickListener, C32379FDp c32379FDp) {
        FragmentActivity activity = c32379FDp.getActivity();
        if (activity != null) {
            View view = c32379FDp.A02;
            if (view instanceof ViewGroup) {
                C24750yX.A0K(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) view;
                List list = c32379FDp.A01;
                C24750yX.A0F(list);
                list.clear();
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        childAt.setVisibility(8);
                        List list2 = c32379FDp.A01;
                        C24750yX.A0F(list2);
                        list2.add(childAt);
                    }
                }
                if (c32379FDp.A03 == null) {
                    FDt fDt = new FDt(activity);
                    Context context = fDt.getContext();
                    LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e081a, (ViewGroup) fDt, true);
                    C24750yX.A0C(context);
                    ECL.A0E(context, fDt, R.id._name_removed__res_0x7f0b1390);
                    c32379FDp.A03 = fDt;
                    ECI.A0C(fDt, R.id._name_removed__res_0x7f0b1392).setText(AbstractC22354AkF.A0x(c32379FDp, 2132032599));
                    FDt fDt2 = c32379FDp.A03;
                    C24750yX.A0F(fDt2);
                    ECI.A0C(fDt2, R.id._name_removed__res_0x7f0b1391).setText(AbstractC22354AkF.A0x(c32379FDp, 2132032598));
                    FDt fDt3 = c32379FDp.A03;
                    C24750yX.A0F(fDt3);
                    String strA0x = AbstractC22354AkF.A0x(c32379FDp, 2132032597);
                    TextView textViewA0C = ECI.A0C(fDt3, R.id._name_removed__res_0x7f0b138f);
                    textViewA0C.setText(strA0x);
                    textViewA0C.setOnClickListener(onClickListener);
                }
                FDt fDt4 = c32379FDp.A03;
                C24750yX.A0F(fDt4);
                C37302Hmr c37302Hmr = new C37302Hmr(activity, fDt4, AbstractC41984JtF.A01(activity, R.attr._name_removed__res_0x7f040b8f), false);
                FDt fDt5 = c32379FDp.A03;
                C24750yX.A0F(fDt5);
                String strA0x2 = AbstractC22354AkF.A0x(c32379FDp, 2132032596);
                ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA00 = ViewOnClickListenerC34509Gah.A00(c37302Hmr, 60);
                TextView textViewA0C2 = ECI.A0C(fDt5, R.id._name_removed__res_0x7f0b138d);
                textViewA0C2.setText(strA0x2);
                textViewA0C2.setOnClickListener(viewOnClickListenerC34509GahA00);
                FrameLayout frameLayout = c32379FDp.A00;
                C24750yX.A0F(frameLayout);
                frameLayout.addView(c37302Hmr);
                c37302Hmr.A00 = ViewOnClickListenerC34509Gah.A00(c32379FDp, 61);
                FrameLayout frameLayout2 = c32379FDp.A00;
                C24750yX.A0F(frameLayout2);
                frameLayout2.setVisibility(0);
                c37302Hmr.A01();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-366565908);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e081f, viewGroup, false);
        C0DX.A08(-1073349018, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1138933569);
        this.A00 = null;
        this.A02 = null;
        this.A01 = null;
        this.A03 = null;
        super.onDestroyView();
        C0DX.A08(-228358260, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A04 = bundle2.getBoolean(AbstractC50862Ofx.A00(91));
        }
        ImageView imageView = (ImageView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0bf4);
        C41788JnZ c41788JnZ = ((AbstractC39022Ieu) this).A00;
        imageView.setImageDrawable(c41788JnZ != null ? c41788JnZ.A02(requireContext()) : null);
        ViewOnClickListenerC34509Gah.A02(imageView, this, 54);
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b032b);
        C24750yX.A0C(viewRequireViewById);
        ViewOnClickListenerC34509Gah.A02(viewRequireViewById, this, 55);
        if (this.A04) {
            this.A02 = view;
            this.A00 = (FrameLayout) view.requireViewById(R.id._name_removed__res_0x7f0b138e);
            this.A01 = AnonymousClass001.A0t();
            View viewRequireViewById2 = view.requireViewById(R.id._name_removed__res_0x7f0b0bf6);
            C24750yX.A0C(viewRequireViewById2);
            viewRequireViewById2.setVisibility(0);
            ViewOnClickListenerC34509Gah.A02(viewRequireViewById2, this, 57);
            ViewOnClickListenerC34509Gah.A02(imageView, this, 59);
        }
    }
}

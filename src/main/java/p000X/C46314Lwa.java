package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbEditText;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbTextView;

/* renamed from: X.Lwa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46314Lwa extends LSh implements InterfaceC44536KyI {
    public static final String __redex_internal_original_name = "DDInputCodeFragment";
    public TextWatcher A00;
    public FbEditText A01;
    public FbLinearLayout A02;
    public HU6 A03;
    public FbTextView A04;

    private final void A01() {
        View view = this.mView;
        if (view != null) {
            this.A04 = AbstractC36435HSq.A0z(view, R.id._name_removed__res_0x7f0b07d7);
            this.A02 = (FbLinearLayout) view.findViewById(R.id._name_removed__res_0x7f0b048e);
            this.A01 = (FbEditText) view.findViewById(R.id._name_removed__res_0x7f0b0655);
            ECI.A0C(view, R.id._name_removed__res_0x7f0b0656).setText(super.A00.A09);
        }
    }

    private final void A02() {
        if (super.A00 == null || getContext() == null) {
            return;
        }
        A01();
        AbstractC93754aD.A17(this.A04);
        FbLinearLayout fbLinearLayout = this.A02;
        if (fbLinearLayout != null) {
            Drawable background = fbLinearLayout.getBackground();
            C24750yX.A0K(background, AbstractC36434HSp.A00(1));
            ((GradientDrawable) background).setStroke((int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f19002f), AbstractC22353AkE.A03(getContext(), EnumC41571rt.A0c));
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1N(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        C24750yX.A0G(layoutInflater, 0);
        super.A1N(bundle, layoutInflater, view, viewGroup);
        if (this.mView != null) {
            A01();
            FbLinearLayout fbLinearLayout = this.A02;
            if (fbLinearLayout != null && this.A01 != null) {
                fbLinearLayout.setOnClickListener(new K07(this, 18));
            }
        }
        A02();
    }

    public final void A1X() {
        if (super.A00 == null || getContext() == null) {
            return;
        }
        A01();
        FbTextView fbTextView = this.A04;
        if (fbTextView != null) {
            fbTextView.setVisibility(0);
            FbTextView fbTextView2 = this.A04;
            C24750yX.A0F(fbTextView2);
            AbstractC36436HSr.A14(AbstractC93744aC.A05(this), fbTextView2, 2132023858);
        }
        FbLinearLayout fbLinearLayout = this.A02;
        if (fbLinearLayout != null) {
            Drawable background = fbLinearLayout.getBackground();
            C24750yX.A0K(background, AbstractC36434HSp.A00(1));
            ((GradientDrawable) background).setStroke((int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f19002f), AbstractC22353AkE.A03(getContext(), EnumC41571rt.A0z));
        }
        FbEditText fbEditText = this.A01;
        if (fbEditText != null) {
            fbEditText.setText("");
        }
    }

    public final void A1Y(String str) {
        C24750yX.A0G(str, 0);
        if (super.A00 == null || getContext() == null) {
            return;
        }
        A01();
        FbTextView fbTextView = this.A04;
        if (fbTextView != null) {
            fbTextView.setVisibility(0);
            FbTextView fbTextView2 = this.A04;
            C24750yX.A0F(fbTextView2);
            fbTextView2.setText(str);
        }
        FbLinearLayout fbLinearLayout = this.A02;
        if (fbLinearLayout != null) {
            Drawable background = fbLinearLayout.getBackground();
            C24750yX.A0K(background, AbstractC36434HSp.A00(1));
            int dimension = (int) AbstractC93744aC.A05(this).getDimension(C01882._name_removed__res_0x7f19002f);
            Context context = getContext();
            C24750yX.A0F(context);
            ((GradientDrawable) background).setStroke(dimension, context.getColor(C01872._name_removed__res_0x7f1801f0));
        }
        FbEditText fbEditText = this.A01;
        if (fbEditText != null) {
            fbEditText.setText("");
        }
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV8() {
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV9(int i) {
    }

    @Override // p000X.InterfaceC44536KyI
    public void CVA(int i) {
        A02();
    }

    @Override // p000X.LSh, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TextView textViewA0D;
        int iA02 = C0DX.A02(619029857);
        C24750yX.A0G(layoutInflater, 0);
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (viewOnCreateView != null && this.A00 != null && (textViewA0D = ECF.A0D(viewOnCreateView, R.id._name_removed__res_0x7f0b0655)) != null) {
            textViewA0D.addTextChangedListener(this.A00);
            textViewA0D.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new InputFilter.LengthFilter(4)});
            textViewA0D.setTextIsSelectable(false);
            textViewA0D.setInputType(145);
        }
        View viewA00 = AbstractC47007Maa.A00(getActivity());
        if (viewA00 != null) {
            HU6 hu6 = new HU6(viewA00, false);
            this.A03 = hu6;
            hu6.A04(this);
        }
        C0DX.A08(166845830, iA02);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-165316072);
        HU6 hu6 = this.A03;
        if (hu6 != null) {
            hu6.A05(this);
        }
        this.A01 = null;
        this.A02 = null;
        this.A04 = null;
        super.onDestroyView();
        C0DX.A08(490939910, iA02);
    }
}

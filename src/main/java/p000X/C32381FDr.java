package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.FDr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public class C32381FDr extends AbstractC32374FDk {
    public static final String __redex_internal_original_name = "DefaultSelfieTimeoutFragment";
    public FrameLayout A00;
    public View A01;
    public Button A02;
    public TextView A03;
    public TextView A04;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(55663143);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0192, viewGroup, false);
        C0DX.A08(917204088, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1670561543);
        super.onDestroyView();
        this.A04 = null;
        this.A03 = null;
        this.A01 = null;
        this.A00 = null;
        this.A02 = null;
        C0DX.A08(-1014098089, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        ImageView imageView = (ImageView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0bf4);
        C41788JnZ c41788JnZ = ((AbstractC39022Ieu) this).A00;
        imageView.setImageDrawable(c41788JnZ != null ? c41788JnZ.A02(requireContext()) : null);
        ViewOnClickListenerC34509Gah.A02(imageView, this, 49);
        this.A01 = view.requireViewById(R.id._name_removed__res_0x7f0b09d1);
        this.A00 = (FrameLayout) view.requireViewById(R.id._name_removed__res_0x7f0b08a8);
        ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA00 = ViewOnClickListenerC34509Gah.A00(this, 51);
        View view2 = this.A01;
        if (view2 != null) {
            view2.setOnClickListener(viewOnClickListenerC34509GahA00);
        }
        this.A04 = (TextView) view.requireViewById(R.id._name_removed__res_0x7f0b17be);
        this.A03 = (TextView) view.requireViewById(R.id._name_removed__res_0x7f0b17b8);
        TextView textView = this.A04;
        C24750yX.A0F(textView);
        TextView textView2 = this.A03;
        C24750yX.A0F(textView2);
        JFI.A00(textView, textView2);
        Button button = (Button) view.requireViewById(R.id._name_removed__res_0x7f0b0327);
        this.A02 = button;
        if (button != null) {
            ViewOnClickListenerC34509Gah.A02(button, this, 50);
        }
    }
}

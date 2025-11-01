package p000X;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.FDn */
/* loaded from: classes7.dex */
public final class C32377FDn extends P4e {
    public static final String __redex_internal_original_name = "XMDSPermissionsFragment";
    public Button A00;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1562989461);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e081b, viewGroup, false);
        C0DX.A08(1137842974, iA02);
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        Drawable drawableA03;
        Drawable drawableA032;
        C24750yX.A0G(view, 0);
        Button button = (Button) view.requireViewById(R.id._name_removed__res_0x7f0b031b);
        this.A00 = button;
        if (button == null) {
            C24750yX.A0O("btnCameraAccessAllow");
            throw C0RU.createAndThrow();
        }
        ViewOnClickListenerC34509Gah.A02(button.requireViewById(R.id._name_removed__res_0x7f0b031b), this, 53);
        ImageView imageView = (ImageView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0c05);
        ImageView imageView2 = (ImageView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0c06);
        ImageView imageView3 = (ImageView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0c07);
        C41788JnZ c41788JnZ = ((AbstractC39022Ieu) this).A00;
        Drawable drawableA033 = null;
        if (c41788JnZ != null) {
            drawableA03 = c41788JnZ.A04().A03(AbstractC93734aB.A0B(view), SY2.A4e);
        } else {
            drawableA03 = null;
        }
        imageView.setImageDrawable(drawableA03);
        C41788JnZ c41788JnZ2 = ((AbstractC39022Ieu) this).A00;
        if (c41788JnZ2 != null) {
            drawableA032 = c41788JnZ2.A04().A03(AbstractC93734aB.A0B(view), SY2.AIo);
            if (drawableA032 != null) {
                drawableA032.setColorFilter(new PorterDuffColorFilter(requireContext().getColor(C01872._name_removed__res_0x7f180003), PorterDuff.Mode.SRC_ATOP));
            } else {
                drawableA032 = null;
            }
        }
        imageView2.setImageDrawable(drawableA032);
        C41788JnZ c41788JnZ3 = ((AbstractC39022Ieu) this).A00;
        if (c41788JnZ3 != null) {
            drawableA033 = c41788JnZ3.A04().A03(AbstractC93734aB.A0B(view), SY2.AHO);
        }
        imageView3.setImageDrawable(drawableA033);
    }
}

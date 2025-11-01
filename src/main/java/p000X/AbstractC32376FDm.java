package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.FDm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC32376FDm extends P4e {
    public static final String __redex_internal_original_name = "BasePermissionsFragment";
    public Button A00;

    public CharSequence A01() {
        CharSequence text = getText(R.string._name_removed__res_0x7f140171);
        C24750yX.A0C(text);
        return text;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(161117750);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e018d, viewGroup, false);
        C0DX.A08(-543807253, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        Button button = (Button) view.requireViewById(R.id._name_removed__res_0x7f0b031b);
        this.A00 = button;
        if (button == null) {
            C24750yX.A0O("btnCameraAccessAllow");
            throw C0RU.createAndThrow();
        }
        ViewOnClickListenerC34509Gah.A02(button.requireViewById(R.id._name_removed__res_0x7f0b031b), this, 29);
        ECI.A0C(view, R.id._name_removed__res_0x7f0b17aa).setText(A01());
        ImageView imageView = (ImageView) view.findViewById(R.id._name_removed__res_0x7f0b0bf4);
        if (imageView != null) {
            Context contextRequireContext = requireContext();
            C41788JnZ c41788JnZ = ((AbstractC39022Ieu) this).A00;
            if (c41788JnZ != null) {
                imageView.setImageDrawable(c41788JnZ.A02(contextRequireContext));
            }
            ViewOnClickListenerC34509Gah.A02(imageView, this, 30);
        }
    }
}

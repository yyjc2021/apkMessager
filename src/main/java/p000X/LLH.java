package p000X;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes9.dex */
public final class LLH extends Fragment {
    public static final String __redex_internal_original_name = "SafeBrowsingWarningFragment";
    public N0Q A00;
    public boolean A01;
    public boolean A02;

    private final void A01() {
        View viewFindViewById;
        ViewGroup.LayoutParams layoutParams;
        Resources resourcesA05;
        int i;
        Configuration configuration;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b137e)) == null) {
            return;
        }
        Resources resources = viewFindViewById.getResources();
        if (resources == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 1) {
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = AbstractC93744aC.A05(this).getDimensionPixelSize(2132344848);
            }
            layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            resourcesA05 = AbstractC93744aC.A05(this);
            i = 2132344848;
        } else {
            ViewGroup.LayoutParams layoutParams3 = viewFindViewById.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.height = AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19008f);
            }
            layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            resourcesA05 = AbstractC93744aC.A05(this);
            i = C01882._name_removed__res_0x7f19008f;
        }
        layoutParams.width = resourcesA05.getDimensionPixelSize(i);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        A01();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1243002921);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e06ea, viewGroup, false);
        C24750yX.A0C(viewInflate);
        C0DX.A08(1737024814, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        view.setBackgroundColor(view.getContext().getColor(C01872._name_removed__res_0x7f180003));
        ImageView imageViewA0k = AbstractC36435HSq.A0k(view, R.id._name_removed__res_0x7f0b137e);
        A01();
        if (this.A02 && imageViewA0k != null) {
            imageViewA0k.setImageResource(C01903.safe_browsing_warning_image);
        }
        if (this.A01) {
            ECF.A0D(view, R.id._name_removed__res_0x7f0b137b).setText(AbstractC93744aC.A05(this).getText(R.string._name_removed__res_0x7f14000c));
        }
        TextView textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b1378);
        if (textViewA0D != null) {
            C44995LIq c44995LIq = new C44995LIq(this, 1);
            Resources resourcesA05 = AbstractC93744aC.A05(this);
            C24750yX.A0C(resourcesA05);
            C0DK c0dk = new C0DK(resourcesA05);
            boolean z = this.A01;
            Resources resourcesA052 = AbstractC93744aC.A05(this);
            int i = R.string._name_removed__res_0x7f140132;
            if (z) {
                i = R.string._name_removed__res_0x7f14000b;
            }
            c0dk.A03(resourcesA052.getText(i));
            c0dk.A06(c44995LIq, "[[Learn-More]]", AbstractC93744aC.A05(this).getString(R.string._name_removed__res_0x7f14013a), 33);
            AbstractC44813L6s.A0t(textViewA0D, c0dk);
            AbstractC36439HSu.A1E(textViewA0D);
        }
        ViewOnClickListenerC48818NbV.A01(view.findViewById(R.id._name_removed__res_0x7f0b1374), this, 37);
        ViewOnClickListenerC48818NbV.A01(view.findViewById(R.id._name_removed__res_0x7f0b1373), this, 36);
        view.findViewById(R.id._name_removed__res_0x7f0b1372).setOnClickListener(ViewOnClickListenerC48810NbN.A00);
    }
}

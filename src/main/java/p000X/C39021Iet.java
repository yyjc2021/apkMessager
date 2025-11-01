package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.viewpager.widget.ViewPager;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.List;

/* renamed from: X.Iet */
/* loaded from: classes8.dex */
public final class C39021Iet extends AbstractC39019Ier {
    public static final String __redex_internal_original_name = "DefaultSelfieOnboardingFragment";
    public Button A00;
    public ImageView A01;
    public LinearLayout A02;
    public ProgressBar A03;
    public ViewPager A04;
    public List A05;

    public C39021Iet(int i) {
    }

    public static final void A01(C39021Iet c39021Iet, int i) {
        List list = c39021Iet.A05;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                List list2 = c39021Iet.A05;
                C24750yX.A0F(list2);
                Object obj = ((J64) list2.get(i2)).A03;
                if (obj instanceof InterfaceC44464Kx6) {
                    InterfaceC44464Kx6 interfaceC44464Kx6 = (InterfaceC44464Kx6) obj;
                    if (i2 == i) {
                        interfaceC44464Kx6.CeO();
                    } else {
                        interfaceC44464Kx6.C8L();
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1068244338);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e06ee, viewGroup, false);
        C0DX.A08(1399951470, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(210034080);
        super.onResume();
        ViewPager viewPager = this.A04;
        C24750yX.A0F(viewPager);
        if (viewPager.getVisibility() == 0) {
            ViewPager viewPager2 = this.A04;
            C24750yX.A0F(viewPager2);
            A01(this, viewPager2.A0I());
        }
        C0DX.A08(-223469823, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C24750yX.A0G(view, 0);
        AbstractC165617oR.A11(view, AbstractC41984JtF.A01(AbstractC93734aB.A0B(view), R.attr._name_removed__res_0x7f040ba2));
        this.A03 = (ProgressBar) view.findViewById(R.id._name_removed__res_0x7f0b10fa);
        ViewPager viewPager = (ViewPager) view.requireViewById(R.id._name_removed__res_0x7f0b0fd0);
        this.A04 = viewPager;
        C24750yX.A0F(viewPager);
        viewPager.A0N(2);
        this.A02 = (LinearLayout) view.requireViewById(R.id._name_removed__res_0x7f0b0fcf);
        Button button = (Button) view.requireViewById(R.id._name_removed__res_0x7f0b0323);
        this.A00 = button;
        C24750yX.A0F(button);
        AbstractC41984JtF.A04(button);
        ViewPager viewPager2 = this.A04;
        C24750yX.A0F(viewPager2);
        viewPager2.setVisibility(8);
        LinearLayout linearLayout = this.A02;
        C24750yX.A0F(linearLayout);
        linearLayout.setVisibility(8);
        this.A01 = AbstractC36436HSr.A0Q(view, R.id._name_removed__res_0x7f0b0bf4);
        Context context = getContext();
        if (((AbstractC39022Ieu) this).A00 != null && context != null) {
            ImageView imageView = this.A01;
            C24750yX.A0F(imageView);
            C41788JnZ c41788JnZ = ((AbstractC39022Ieu) this).A00;
            C24750yX.A0F(c41788JnZ);
            imageView.setImageDrawable(c41788JnZ.A02(context));
        }
        C53032Yd.A01(new C36496HVp(this, 1), C53032Yd.A03(new CallableC36721Hc9(this, 11), C53032Yd.A0C), C53032Yd.A0B);
    }

    public C39021Iet() {
    }
}

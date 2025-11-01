package p000X;

import android.app.AlertDialog;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.ScaleGestureDetector;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.facebook.orca.R;
import com.facebook.smartcapture.view.BaseSelfieCaptureActivity;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HVp */
/* loaded from: classes8.dex */
public final class C36496HVp implements InterfaceC75533dD {

    /* renamed from: $t */
    public final int f2135$t;
    public final Object A00;

    public C36496HVp(Object obj, int i) {
        this.f2135$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC75533dD
    public /* bridge */ /* synthetic */ Object DEs(C53032Yd c53032Yd) {
        switch (this.f2135$t) {
            case 0:
                RunnableC36495HVo runnableC36495HVo = (RunnableC36495HVo) this.A00;
                C64752wX c64752wX = runnableC36495HVo.A00;
                if ((c64752wX != null && c64752wX.A00.A00()) || c53032Yd.A08()) {
                    runnableC36495HVo.A03.A00();
                    break;
                } else {
                    boolean zA09 = c53032Yd.A09();
                    C54082b7 c54082b7 = runnableC36495HVo.A03;
                    if (!zA09) {
                        c54082b7.A02(c53032Yd.A07());
                        break;
                    } else {
                        c54082b7.A01(c53032Yd.A06());
                        break;
                    }
                }
                break;
            case 1:
                C24750yX.A0G(c53032Yd, 0);
                if (!c53032Yd.A09() && !c53032Yd.A08() && c53032Yd.A07() != null) {
                    C39021Iet c39021Iet = (C39021Iet) this.A00;
                    c39021Iet.A05 = (List) c53032Yd.A07();
                    AbstractC93754aD.A17(c39021Iet.A03);
                    ViewPager viewPager = c39021Iet.A04;
                    C24750yX.A0F(viewPager);
                    viewPager.setVisibility(0);
                    LinearLayout linearLayout = c39021Iet.A02;
                    C24750yX.A0F(linearLayout);
                    linearLayout.setVisibility(0);
                    List list = c39021Iet.A05;
                    AbstractC22357AkI.A1P(list);
                    C37619Hts c37619Hts = new C37619Hts();
                    c37619Hts.A00 = list;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ViewPager viewPager2 = c39021Iet.A04;
                    C24750yX.A0F(viewPager2);
                    viewPager2.A0T(c37619Hts);
                    ViewPager viewPager3 = c39021Iet.A04;
                    C24750yX.A0F(viewPager3);
                    viewPager3.A0U(new LMO(c39021Iet, 3));
                    Button button = c39021Iet.A00;
                    C24750yX.A0F(button);
                    K0A.A02(button, c39021Iet, c37619Hts, 71);
                    ImageView imageView = c39021Iet.A01;
                    C24750yX.A0F(imageView);
                    K07.A01(imageView, c39021Iet, 44);
                    break;
                } else {
                    Fragment fragment = (Fragment) this.A00;
                    FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
                    boolean z = fragmentActivityRequireActivity instanceof HMC;
                    ContextThemeWrapper contextThemeWrapper = fragmentActivityRequireActivity;
                    if (z) {
                        contextThemeWrapper = new ContextThemeWrapper(fragmentActivityRequireActivity, ((BaseSelfieCaptureActivity) ((HMC) fragmentActivityRequireActivity)).A2e().A00);
                    }
                    new AlertDialog.Builder(contextThemeWrapper).setTitle(R.string._name_removed__res_0x7f140169).setMessage(R.string._name_removed__res_0x7f140168).setPositiveButton(R.string._name_removed__res_0x7f14016d, DialogInterfaceOnClickListenerC42096JvP.A00(fragment, 34)).setNegativeButton(R.string._name_removed__res_0x7f140141, DialogInterfaceOnClickListenerC42096JvP.A00(fragment, 35)).show();
                    break;
                }
                break;
            default:
                C24750yX.A0G(c53032Yd, 0);
                P4f p4f = (P4f) this.A00;
                ImageView imageView2 = p4f.A0D;
                C24750yX.A0F(imageView2);
                imageView2.setImageDrawable((Drawable) c53032Yd.A07());
                ImageView imageView3 = p4f.A0D;
                C24750yX.A0F(imageView3);
                imageView3.animate().alpha(1.0f).withEndAction(new RNP(p4f)).start();
                LinearLayout linearLayout2 = p4f.A0J;
                C24750yX.A0F(linearLayout2);
                linearLayout2.animate().alpha(1.0f).start();
                FrameLayout frameLayout = p4f.A0B;
                C24750yX.A0F(frameLayout);
                frameLayout.post(new RNQ(p4f));
                p4f.A07 = new ScaleGestureDetector(p4f.requireContext(), new C51376Orw(p4f));
                FrameLayout frameLayout2 = p4f.A0B;
                C24750yX.A0F(frameLayout2);
                frameLayout2.setOnTouchListener(new ViewOnTouchListenerC54173Qxf(p4f, 3));
                break;
        }
        return null;
    }
}

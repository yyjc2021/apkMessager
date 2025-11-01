package p000X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.litho.LithoView;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.orca.R;
import com.facebook.rtc.localmediashare.p106ui.LocalMediaShareMirrorView;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hu6 */
/* loaded from: classes8.dex */
public final class C37631Hu6 extends AbstractC52837PuG {

    /* renamed from: $t */
    public final int f2221$t;
    public final Object A00;

    public C37631Hu6(Object obj, int i) {
        this.f2221$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC52837PuG
    public void A01(int i) {
        String str;
        LithoView lithoViewA0R;
        RecyclerView recyclerView;
        C44C c44cA0m;
        View view;
        switch (this.f2221$t) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.A00;
                viewPager2.clearFocus();
                if (viewPager2.hasFocus()) {
                    viewPager2.A04.requestFocus(2);
                    return;
                }
                return;
            case 1:
                MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) this.A00;
                C23179AyX c23179AyX = msgrQuicksnapViewerFragment.A04;
                str = "adapter";
                if (c23179AyX != null) {
                    C23934BRl c23934BRl = (C23934BRl) AbstractC36437HSs.A10(c23179AyX, i);
                    C24750yX.A0F(c23934BRl);
                    MsgrQuicksnapViewerFragment.A0A(msgrQuicksnapViewerFragment, c23934BRl);
                    MsgrQuicksnapViewerFragment.A0B(msgrQuicksnapViewerFragment, c23934BRl);
                    C23179AyX c23179AyX2 = msgrQuicksnapViewerFragment.A04;
                    if (c23179AyX2 != null) {
                        if (i != c23179AyX2.getItemCount() - 1) {
                            if (msgrQuicksnapViewerFragment.A04 != null) {
                                if (i != r0.getItemCount() - 2) {
                                    return;
                                }
                            }
                        }
                        boolean z = c23934BRl.A01 == CJ1.A03;
                        View view2 = msgrQuicksnapViewerFragment.mView;
                        if (view2 == null || (lithoViewA0R = AbstractC22352AkD.A0R(view2, R.id._name_removed__res_0x7f0b0051)) == null) {
                            return;
                        }
                        lithoViewA0R.A11(MsgrQuicksnapViewerFragment.A06(msgrQuicksnapViewerFragment, z));
                        return;
                    }
                }
                break;
            default:
                LocalMediaShareMirrorView localMediaShareMirrorView = (LocalMediaShareMirrorView) this.A00;
                ViewPager2 viewPager22 = localMediaShareMirrorView.A00;
                if (viewPager22 != null) {
                    View childAt = viewPager22.getChildAt(0);
                    if ((childAt instanceof RecyclerView) && (recyclerView = (RecyclerView) childAt) != null && (c44cA0m = recyclerView.A0m(i, false)) != null && (view = c44cA0m.A0I) != null) {
                        ((AbstractC39237Ik9) view).A04();
                    }
                    C37527HsM c37527HsM = localMediaShareMirrorView.A04;
                    if (c37527HsM.A04.size() > i) {
                        C38289IEz c38289IEz = (C38289IEz) c37527HsM.A04.get(i);
                        C207739tU c207739tU = (C207739tU) C273418w.A0D(localMediaShareMirrorView.A03);
                        C23943BRu c23943BRu = new C23943BRu(c38289IEz.A00, c38289IEz.A06);
                        String str2 = AbstractC79973nY.A02(C8J1.A01(localMediaShareMirrorView)).A04;
                        C24750yX.A0G(str2, 1);
                        Number number = (Number) c207739tU.A02.get(C18N.A17(str2, c23943BRu));
                        if (number != null) {
                            c207739tU.A01.markerPoint(592456016, number.intValue(), "loading_rendered");
                        }
                    }
                    Function1 function1 = AbstractC79973nY.A02(C8J1.A01(localMediaShareMirrorView)).A00;
                    boolean z2 = !localMediaShareMirrorView.A01;
                    C185308nZ c185308nZ = new C185308nZ();
                    c185308nZ.A00 = i;
                    c185308nZ.A01 = z2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function1.invoke(c185308nZ);
                    return;
                }
                str = "imageViewPager";
                break;
                break;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

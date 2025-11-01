package p000X;

import android.graphics.drawable.Animatable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;

/* loaded from: classes8.dex */
public abstract class JFM {
    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(GridLayoutManager gridLayoutManager, RecyclerView recyclerView, J7X j7x, boolean z) {
        boolean z2;
        if (recyclerView == null || gridLayoutManager == null) {
            return false;
        }
        int iA1r = gridLayoutManager.A1r();
        int iA1t = gridLayoutManager.A1t();
        int iA0V = gridLayoutManager.A0V();
        boolean z3 = true;
        for (int i = 0; i < iA0V; i++) {
            View viewA0g = gridLayoutManager.A0g(i);
            if (viewA0g != null) {
                int iA04 = RecyclerView.A04(viewA0g);
                if (!z || recyclerView.getVisibility() != 0 || iA1r > iA04 || iA04 > iA1t) {
                    z2 = false;
                } else {
                    z2 = true;
                    if (j7x != null) {
                        j7x.A00(i);
                    }
                }
                C44C c44cA0n = recyclerView.A0n(viewA0g);
                if (c44cA0n instanceof AbstractC39260Iki) {
                    AbstractC39260Iki abstractC39260Iki = (AbstractC39260Iki) c44cA0n;
                    if ((abstractC39260Iki instanceof C39065Ifb) || ((abstractC39260Iki instanceof C39066Ifc) && ("webp".equals(null) || "keyframes".equals(null)))) {
                        AbstractC39260Iki abstractC39260Iki2 = (AbstractC39260Iki) c44cA0n;
                        if (abstractC39260Iki2 instanceof C39065Ifb) {
                            LottieAnimationView lottieAnimationView = ((C39065Ifb) abstractC39260Iki2).A01;
                            if (z2) {
                                lottieAnimationView.A05();
                            } else {
                                lottieAnimationView.A02 = false;
                                lottieAnimationView.A08.A06();
                            }
                        } else if (abstractC39260Iki2 instanceof C39066Ifc) {
                            Object drawable = ((C39066Ifc) abstractC39260Iki2).A02.getDrawable();
                            C24750yX.A0C(drawable);
                            if (drawable instanceof C7n7) {
                                Object objAXc = ((C7n7) drawable).AXc();
                                if (objAXc instanceof Animatable) {
                                    JFQ.A00((Animatable) objAXc, z2);
                                } else if (z2) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                }
            }
        }
        return z3;
    }
}

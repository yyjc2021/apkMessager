package p000X;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import com.meta.metaai.aistudio.immersivethread.view.NetworkImageView;
import com.meta.metaai.aistudio.immersivethread.view.StackedMediaView;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class D8V {
    public View A00;
    public View A01;
    public CKO A02;
    public CKO A03;
    public CKO A04;
    public StackedMediaView A05;
    public ConcurrentLinkedQueue A06;
    public Function1 A07;
    public boolean A08;

    public static final void A00(D8V d8v) {
        D5Z d5z = (D5Z) d8v.A06.peek();
        if (d5z == null) {
            d8v.A08 = false;
            return;
        }
        if (d8v.A01.getHeight() == 0) {
            d8v.A01.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC27930DFd(d8v, 3));
            return;
        }
        C43757Kkf c43757Kkf = new C43757Kkf(d8v, 41);
        if (d5z.A08) {
            A02(d8v, d5z, new HU8(45, c43757Kkf, d5z, d8v));
        } else {
            A01(d8v, d5z, new HU8(44, c43757Kkf, d5z, d8v));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(D8V d8v, D5Z d5z, Function0 function0) {
        ViewPropertyAnimator viewPropertyAnimatorA04;
        d8v.A08 = true;
        CKO cko = d5z.A03;
        NetworkImageView networkImageView = d8v.A05.A02;
        long jA01 = 0;
        if (d8v.A03 != cko && networkImageView.getVisibility() == 0) {
            d8v.A03 = cko;
            switch (cko.ordinal()) {
                case 1:
                case 7:
                    jA01 = DB2.A02(networkImageView, C29641Dvw.A00);
                    break;
                case 2:
                    C29643Dvy c29643Dvy = C29643Dvy.A00;
                    Interpolator interpolator = DB2.A00;
                    C24750yX.A0G(c29643Dvy, 3);
                    DB2.A05(networkImageView);
                    ViewPropertyAnimator viewPropertyAnimatorWithEndAction = AbstractC22363AkO.A0B(networkImageView.animate().x(0.0f).y(0.0f).alpha(1.0f), 1.25f).setDuration(1200L).setInterpolator(DB2.A00).withEndAction(new RunnableC28682Df5(c29643Dvy));
                    C24750yX.A0C(viewPropertyAnimatorWithEndAction);
                    viewPropertyAnimatorWithEndAction.start();
                    jA01 = 1200;
                    break;
                case 3:
                    C29636Dvr c29636Dvr = C29636Dvr.A00;
                    Interpolator interpolator2 = DB2.A00;
                    C24750yX.A0G(c29636Dvr, 1);
                    ViewPropertyAnimator viewPropertyAnimatorA042 = DB2.A04(networkImageView, c29636Dvr);
                    if (viewPropertyAnimatorA042 == null) {
                        jA01 = 0;
                        break;
                    } else {
                        viewPropertyAnimatorA042.start();
                        jA01 = 500;
                        break;
                    }
                case 4:
                    Interpolator interpolator3 = DB2.A00;
                    networkImageView.setAlpha(0.0f);
                    break;
                case 5:
                    jA01 = DB2.A00(networkImageView, d8v.A01, C29638Dvt.A00);
                    break;
                case 6:
                    jA01 = DB2.A01(networkImageView, C29640Dvv.A00);
                    break;
            }
        }
        long jA012 = 0;
        if (d8v.A04 != cko) {
            View view = d8v.A00;
            if (view.getVisibility() == 0) {
                CKO cko2 = d8v.A04;
                boolean z = false;
                boolean z2 = true;
                if (cko2 != CKO.A02) {
                    z2 = false;
                    if (cko2 == null) {
                        z = true;
                    }
                }
                d8v.A04 = cko;
                switch (cko.ordinal()) {
                    case 1:
                        if (z2) {
                            C29634Dvp c29634Dvp = C29634Dvp.A00;
                            Interpolator interpolator4 = DB2.A00;
                            C24750yX.A0G(c29634Dvp, 1);
                            viewPropertyAnimatorA04 = DB2.A03(view, c29634Dvp);
                            if (viewPropertyAnimatorA04 != null) {
                                jA012 = 0;
                                break;
                            } else {
                                viewPropertyAnimatorA04.start();
                                jA012 = 500;
                                break;
                            }
                        }
                        break;
                    case 3:
                        C29636Dvr c29636Dvr2 = C29636Dvr.A00;
                        Interpolator interpolator5 = DB2.A00;
                        C24750yX.A0G(c29636Dvr2, 1);
                        viewPropertyAnimatorA04 = DB2.A04(view, c29636Dvr2);
                        if (viewPropertyAnimatorA04 != null) {
                        }
                        break;
                    case 4:
                        Interpolator interpolator6 = DB2.A00;
                        view.setAlpha(0.0f);
                        break;
                    case 5:
                        View view2 = d8v.A01;
                        if (!z) {
                            jA012 = DB2.A00(view, view2, C29638Dvt.A00);
                            break;
                        } else {
                            C29639Dvu c29639Dvu = C29639Dvu.A00;
                            Interpolator interpolator7 = DB2.A00;
                            C24750yX.A0H(view2, 1, c29639Dvu);
                            view.post(new KXE(view, view2, c29639Dvu));
                            jA012 = 0;
                            break;
                        }
                    case 6:
                        jA012 = DB2.A01(view, C29640Dvv.A00);
                        break;
                    case 7:
                        jA012 = DB2.A02(view, C29641Dvw.A00);
                        break;
                }
            }
        }
        CKO cko3 = d5z.A02;
        C23053Aw8 c23053Aw8 = d8v.A05.A01;
        long jA02 = 0;
        if (d8v.A02 != cko3 && c23053Aw8.getVisibility() == 0) {
            d8v.A02 = cko3;
            int iOrdinal = cko3.ordinal();
            if (iOrdinal == 7) {
                jA02 = DB2.A02(c23053Aw8, C29641Dvw.A00);
            } else if (iOrdinal == 3) {
                C29636Dvr c29636Dvr3 = C29636Dvr.A00;
                Interpolator interpolator8 = DB2.A00;
                C24750yX.A0G(c29636Dvr3, 1);
                ViewPropertyAnimator viewPropertyAnimatorA043 = DB2.A04(c23053Aw8, c29636Dvr3);
                if (viewPropertyAnimatorA043 != null) {
                    viewPropertyAnimatorA043.start();
                    jA02 = 500;
                } else {
                    jA02 = 0;
                }
            } else if (iOrdinal == 1) {
            }
        }
        d8v.A01.postDelayed(new RunnableC28675Dey(function0), Math.max(jA01, Math.max(jA02, jA012)));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(D8V d8v, D5Z d5z, Function0 function0) {
        Number numberA0Z;
        int i;
        StackedMediaView stackedMediaView = d8v.A05;
        C27629Cyv c27629Cyv = d5z.A00;
        C27629Cyv c27629Cyv2 = d5z.A01;
        String str = c27629Cyv2 != null ? c27629Cyv2.A01 : null;
        C36646Hav c36646Hav = new C36646Hav(24, d8v, function0);
        E3H e3h = E3H.A00;
        C24750yX.A0G(e3h, 3);
        C23053Aw8 c23053Aw8 = stackedMediaView.A01;
        c23053Aw8.A05 = c36646Hav;
        c23053Aw8.A04 = e3h;
        c23053Aw8.setVisibility(c27629Cyv != null ? 0 : 8);
        NetworkImageView networkImageView = stackedMediaView.A02;
        networkImageView.setVisibility(str == null ? 8 : 0);
        if (c27629Cyv != null) {
            C40871JVx c40871JVx = c23053Aw8.A02;
            String str2 = c27629Cyv.A01;
            if (c40871JVx.A00(str2)) {
                Function1 function1 = c23053Aw8.A05;
                if (function1 != null) {
                    function1.invoke(c27629Cyv);
                }
            } else {
                List list = c23053Aw8.A03;
                C37301Hmq c37301Hmq = (C37301Hmq) list.get(c23053Aw8.A00);
                C03R c03r = c40871JVx.A00;
                if (c03r != null) {
                    boolean z = c03r.second != null;
                    c40871JVx.A00 = C18N.A17(Long.valueOf(AnonymousClass001.A06()), str2);
                    int i2 = (c23053Aw8.A00 + 1) % 2;
                    C37301Hmq c37301Hmq2 = (C37301Hmq) list.get(i2);
                    if (z) {
                        c37301Hmq.A02 = null;
                        c37301Hmq.A01 = null;
                        c37301Hmq2.A02 = new C22829AsN(i2, 17, c37301Hmq, c23053Aw8, c37301Hmq2);
                        c37301Hmq2.A00(c27629Cyv);
                        c37301Hmq2.A01 = c23053Aw8.A04;
                        i = 500;
                        numberA0Z = Integer.valueOf(i);
                    } else {
                        c37301Hmq.setAlpha(1.0f);
                        c37301Hmq.A02 = c23053Aw8.A05;
                        c37301Hmq.A01 = c23053Aw8.A04;
                        c37301Hmq.A00(c27629Cyv);
                    }
                }
            }
            i = 0;
            numberA0Z = Integer.valueOf(i);
        } else {
            numberA0Z = C18O.A0Z();
        }
        networkImageView.A02(str);
        numberA0Z.longValue();
    }
}

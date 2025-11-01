package com.facebook.widget.touch;

import android.view.View;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;
import java.util.Set;
import p000X.AbstractC186008pI;
import p000X.AbstractC36436HSr;
import p000X.AbstractC40271J7q;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C37246Hlg;
import p000X.C39271Il0;
import p000X.C39272Il1;
import p000X.C42035JuG;
import p000X.EnumC39713Iti;
import p000X.I0K;
import p000X.InterfaceC44231KtD;

/* loaded from: classes8.dex */
public abstract class ViewDragHelper$Callback {
    public void A00(View view) {
        if (this instanceof C39271Il0) {
            C24750yX.A0G(view, 0);
            SlidingViewGroup slidingViewGroup = ((C39271Il0) this).A00;
            AbstractC40271J7q abstractC40271J7q = slidingViewGroup.A07;
            if (abstractC40271J7q != null) {
                abstractC40271J7q.A00(view, slidingViewGroup.getHeight());
            }
            Set<View> set = slidingViewGroup.A0Q;
            if (!set.isEmpty()) {
                slidingViewGroup.A0E = true;
                for (View view2 : set) {
                    if (!slidingViewGroup.A0S.contains(view2)) {
                        AbstractC186008pI.A00(view2);
                    }
                }
                slidingViewGroup.A0E = false;
            }
            Set set2 = slidingViewGroup.A0R;
            if (!set2.isEmpty()) {
                set.addAll(set2);
                set2.clear();
            }
            Set set3 = slidingViewGroup.A0S;
            if (set3.isEmpty()) {
                return;
            }
            set.removeAll(set3);
            set3.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0099 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(View view, float f) {
        InterfaceC44231KtD interfaceC44231KtDA00;
        float f2;
        int i;
        int i2;
        int iB6c;
        int iB6c2;
        if (!(this instanceof C39271Il0)) {
            C37246Hlg c37246Hlg = ((C39272Il1) this).A00;
            c37246Hlg.A03 = view.getTop() + c37246Hlg.A0B.A0A((int) f);
            C37246Hlg.A00(c37246Hlg);
            if (c37246Hlg.A0D) {
                c37246Hlg.A08.A08(AbstractC36436HSr.A04(c37246Hlg, -f));
                return;
            }
            float fAbs = Math.abs(f);
            float f3 = c37246Hlg.A02;
            C42035JuG c42035JuG = c37246Hlg.A0B;
            if (fAbs >= f3) {
                int height = c37246Hlg.getHeight();
                if (!c42035JuG.A0C) {
                    throw AnonymousClass001.A0P("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
                }
                int xVelocity = (int) c42035JuG.A08.getXVelocity(c42035JuG.A02);
                int yVelocity = (int) c42035JuG.A08.getYVelocity(c42035JuG.A02);
                c42035JuG.A0B.fling(c42035JuG.A09.getLeft(), c42035JuG.A09.getTop(), xVelocity, yVelocity, 0, 0, Integer.MIN_VALUE, height);
                c42035JuG.A05 = yVelocity >= 0 ? height : Integer.MIN_VALUE;
                c42035JuG.A0D(2);
            } else {
                c42035JuG.A0E(c37246Hlg.A03, -1);
            }
            c37246Hlg.postInvalidateOnAnimation();
            return;
        }
        SlidingViewGroup slidingViewGroup = ((C39271Il0) this).A00;
        C42035JuG c42035JuG2 = slidingViewGroup.A0A;
        if (c42035JuG2 != null) {
            int height2 = slidingViewGroup.getHeight();
            int top = view.getTop() + c42035JuG2.A0A((int) f);
            EnumC39713Iti enumC39713Iti = slidingViewGroup.A09;
            if (enumC39713Iti != null) {
                top = enumC39713Iti instanceof I0K ? height2 - top : top + view.getMeasuredHeight();
            }
            InterfaceC44231KtD interfaceC44231KtD = slidingViewGroup.A06;
            if (interfaceC44231KtD == null) {
                interfaceC44231KtDA00 = SlidingViewGroup.A00(view, slidingViewGroup, top, height2);
                if (interfaceC44231KtDA00 == null) {
                    return;
                }
            } else if (top > interfaceC44231KtD.B6c(view, height2)) {
                f2 = slidingViewGroup.A01;
                interfaceC44231KtDA00 = null;
                if (slidingViewGroup.A0I != null) {
                    int iB6c3 = interfaceC44231KtD.B6c(view, height2);
                    InterfaceC44231KtD[] interfaceC44231KtDArr = slidingViewGroup.A0I;
                    i = Integer.MAX_VALUE;
                    if (interfaceC44231KtDArr != null) {
                        for (InterfaceC44231KtD interfaceC44231KtD2 : interfaceC44231KtDArr) {
                            if (interfaceC44231KtD2 != null && (iB6c2 = interfaceC44231KtD2.B6c(view, height2) - iB6c3) > 0 && iB6c2 < i) {
                                interfaceC44231KtDA00 = interfaceC44231KtD2;
                                i = iB6c2;
                            }
                        }
                        if (interfaceC44231KtDA00 != null) {
                            i2 = top - iB6c3;
                            if (i2 < i * f2) {
                            }
                        }
                    }
                }
                interfaceC44231KtDA00 = SlidingViewGroup.A00(view, slidingViewGroup, top, height2);
                if (interfaceC44231KtDA00 == null) {
                }
            } else {
                if (top < interfaceC44231KtD.B6c(view, height2)) {
                    f2 = slidingViewGroup.A00;
                    interfaceC44231KtDA00 = null;
                    if (slidingViewGroup.A0I != null) {
                        int iB6c4 = interfaceC44231KtD.B6c(view, height2);
                        InterfaceC44231KtD[] interfaceC44231KtDArr2 = slidingViewGroup.A0I;
                        i = Integer.MAX_VALUE;
                        if (interfaceC44231KtDArr2 != null) {
                            for (InterfaceC44231KtD interfaceC44231KtD3 : interfaceC44231KtDArr2) {
                                if (interfaceC44231KtD3 != null && (iB6c = iB6c4 - interfaceC44231KtD3.B6c(view, height2)) > 0 && iB6c < i) {
                                    interfaceC44231KtDA00 = interfaceC44231KtD3;
                                    i = iB6c;
                                }
                            }
                            if (interfaceC44231KtDA00 != null) {
                                i2 = iB6c4 - top;
                                if (i2 < i * f2) {
                                }
                            }
                        }
                    }
                }
                interfaceC44231KtDA00 = SlidingViewGroup.A00(view, slidingViewGroup, top, height2);
                if (interfaceC44231KtDA00 == null) {
                }
            }
            InterfaceC44231KtD interfaceC44231KtD4 = slidingViewGroup.A06;
            if (interfaceC44231KtD4 != null) {
                interfaceC44231KtD4.B6c(view, height2);
                interfaceC44231KtDA00.B6c(view, height2);
            }
            slidingViewGroup.A06 = interfaceC44231KtDA00;
            int iB6c5 = interfaceC44231KtDA00.B6c(view, height2);
            if (enumC39713Iti != null) {
                iB6c5 = enumC39713Iti instanceof I0K ? height2 - iB6c5 : iB6c5 - view.getMeasuredHeight();
            }
            try {
                c42035JuG2.A0E(iB6c5, slidingViewGroup.A02);
                slidingViewGroup.postInvalidateOnAnimation();
            } catch (NullPointerException unused) {
            }
        }
    }
}

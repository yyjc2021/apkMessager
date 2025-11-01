package p000X;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public abstract class JBA {
    public int A00() {
        if (!(this instanceof C37421HqM)) {
            return 0;
        }
        BottomSheetBehavior bottomSheetBehavior = ((C37421HqM) this).A00;
        return bottomSheetBehavior.A0R ? bottomSheetBehavior.A0C : bottomSheetBehavior.A04;
    }

    public int A01(View view, int i) {
        int width;
        if (this instanceof C37421HqM) {
            return view.getLeft();
        }
        C37422HqN c37422HqN = (C37422HqN) this;
        boolean zA1P = AnonymousClass001.A1P(view.getLayoutDirection(), 1);
        int i2 = c37422HqN.A02.A02;
        int width2 = c37422HqN.A01;
        if (i2 != 0) {
            width2 -= view.getWidth();
            width = view.getWidth() + c37422HqN.A01;
        } else if (zA1P) {
            width2 -= view.getWidth();
            width = c37422HqN.A01;
        } else {
            width = view.getWidth() + width2;
        }
        return Math.min(Math.max(width2, i), width);
    }

    public int A02(View view, int i) {
        if (!(this instanceof C37421HqM)) {
            return view.getTop();
        }
        BottomSheetBehavior bottomSheetBehavior = ((C37421HqM) this).A00;
        int iA08 = bottomSheetBehavior.A08();
        int i2 = bottomSheetBehavior.A0R ? bottomSheetBehavior.A0C : bottomSheetBehavior.A04;
        return i < iA08 ? iA08 : i > i2 ? i2 : i;
    }

    public void A03(int i) {
        if (this instanceof C37421HqM) {
            C37421HqM c37421HqM = (C37421HqM) this;
            if (i == 1) {
                BottomSheetBehavior bottomSheetBehavior = c37421HqM.A00;
                if (bottomSheetBehavior.A0O) {
                    bottomSheetBehavior.A0C(1);
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC44362KvQ interfaceC44362KvQ = ((C37422HqN) this).A02.A04;
        if (interfaceC44362KvQ != null) {
            C42012Jtl c42012JtlA00 = C42012Jtl.A00();
            InterfaceC44153Krx interfaceC44153Krx = ((C42708KIc) interfaceC44362KvQ).A00.A0E;
            if (i != 0) {
                c42012JtlA00.A05(interfaceC44153Krx);
            } else {
                c42012JtlA00.A06(interfaceC44153Krx);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0065, code lost:
    
        if (r1 < p000X.AbstractC36435HSq.A0D(r0, r6)) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0067, code lost:
    
        r6 = r4.A08();
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x009c, code lost:
    
        if (r1 >= p000X.AbstractC36435HSq.A0D(r3, r2)) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x009e, code lost:
    
        r6 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x00aa, code lost:
    
        if (r3 < p000X.AbstractC36435HSq.A0D(r3, r4.A04)) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x00bd, code lost:
    
        if (r1 < p000X.AbstractC36435HSq.A0D(r3, r2)) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0019, code lost:
    
        if (r0 > r6) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(View view, float f, float f2) {
        int i;
        boolean z;
        InterfaceC44362KvQ interfaceC44362KvQ;
        int top;
        int iA08;
        int i2;
        if (!(this instanceof C37421HqM)) {
            C37422HqN c37422HqN = (C37422HqN) this;
            c37422HqN.A00 = -1;
            int width = view.getWidth();
            if (f != 0.0f) {
                boolean zA1P = AnonymousClass001.A1P(view.getLayoutDirection(), 1);
                if (c37422HqN.A02.A02 == 2 || (!zA1P ? f <= 0.0f : f >= 0.0f)) {
                    int left = view.getLeft();
                    int i3 = c37422HqN.A01;
                    i = i3 + width;
                    if (left < i3) {
                        i = i3 - width;
                    }
                    z = true;
                } else {
                    i = c37422HqN.A01;
                    z = false;
                }
            } else {
                if (Math.abs(view.getLeft() - c37422HqN.A01) >= AbstractC36435HSq.A0A(AbstractC36435HSq.A04(view), 0.5f)) {
                }
            }
            SwipeDismissBehavior swipeDismissBehavior = c37422HqN.A02;
            if (swipeDismissBehavior.A03.A0F(i, view.getTop())) {
                view.postOnAnimation(new KXA(view, swipeDismissBehavior, z));
                return;
            } else {
                if (!z || (interfaceC44362KvQ = swipeDismissBehavior.A04) == null) {
                    return;
                }
                interfaceC44362KvQ.C0z(view);
                return;
            }
        }
        int i4 = 6;
        BottomSheetBehavior bottomSheetBehavior = ((C37421HqM) this).A00;
        if (f2 < 0.0f) {
            if (!bottomSheetBehavior.A0P) {
                int top2 = view.getTop();
                iA08 = bottomSheetBehavior.A08;
            }
            iA08 = bottomSheetBehavior.A06;
        } else {
            if (bottomSheetBehavior.A0R && bottomSheetBehavior.A0J(view, f2)) {
                if ((Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) && view.getTop() <= (bottomSheetBehavior.A0C + bottomSheetBehavior.A08()) / 2) {
                    if (!bottomSheetBehavior.A0P) {
                        int iA0D = AbstractC36435HSq.A0D(view.getTop(), bottomSheetBehavior.A08());
                        int top3 = view.getTop();
                        iA08 = bottomSheetBehavior.A08;
                    }
                    iA08 = bottomSheetBehavior.A06;
                } else {
                    iA08 = bottomSheetBehavior.A0C;
                    i4 = 5;
                }
                bottomSheetBehavior.A0F(view, i4, iA08, true);
            }
            if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                top = view.getTop();
                if (!bottomSheetBehavior.A0P) {
                    iA08 = bottomSheetBehavior.A08;
                    if (top < iA08) {
                    }
                    bottomSheetBehavior.A0F(view, i4, iA08, true);
                } else {
                    iA08 = bottomSheetBehavior.A06;
                    int iA0D2 = AbstractC36435HSq.A0D(top, iA08);
                    i2 = bottomSheetBehavior.A04;
                }
            } else {
                if (bottomSheetBehavior.A0P) {
                    iA08 = bottomSheetBehavior.A04;
                    i4 = 4;
                    bottomSheetBehavior.A0F(view, i4, iA08, true);
                }
                top = view.getTop();
                iA08 = bottomSheetBehavior.A08;
            }
            int iA0D3 = AbstractC36435HSq.A0D(top, iA08);
            i2 = bottomSheetBehavior.A04;
        }
        i4 = 3;
        bottomSheetBehavior.A0F(view, i4, iA08, true);
    }

    public void A05(View view, int i, int i2) {
        if (this instanceof C37421HqM) {
            ((C37421HqM) this).A00.A0A(i2);
            return;
        }
        C37422HqN c37422HqN = (C37422HqN) this;
        float f = c37422HqN.A01;
        float fA04 = AbstractC36435HSq.A04(view);
        SwipeDismissBehavior swipeDismissBehavior = c37422HqN.A02;
        float f2 = f + (fA04 * swipeDismissBehavior.A01);
        float fA042 = c37422HqN.A01 + (AbstractC36435HSq.A04(view) * swipeDismissBehavior.A00);
        float f3 = i;
        if (f3 <= f2) {
            view.setAlpha(1.0f);
        } else if (f3 >= fA042) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(AbstractC36437HSs.A01(0.0f, 1.0f - ((f3 - f2) / (fA042 - f2)), 1.0f));
        }
    }

    public boolean A06(View view, int i) {
        boolean z;
        WeakReference weakReference;
        WeakReference weakReference2;
        View viewA0h;
        if (this instanceof C37421HqM) {
            BottomSheetBehavior bottomSheetBehavior = ((C37421HqM) this).A00;
            int i2 = bottomSheetBehavior.A0G;
            z = false;
            if (i2 != 1 && !bottomSheetBehavior.A0X && ((i2 != 3 || bottomSheetBehavior.A03 != i || (weakReference2 = bottomSheetBehavior.A0L) == null || (viewA0h = AbstractC36435HSq.A0h(weakReference2)) == null || !AbstractC22354AkF.A1Z(viewA0h)) && (weakReference = bottomSheetBehavior.A0M) != null && weakReference.get() == view)) {
                return true;
            }
        } else {
            C37422HqN c37422HqN = (C37422HqN) this;
            int i3 = c37422HqN.A00;
            if (i3 != -1 && i3 != i) {
                return false;
            }
            z = true;
            if (!(c37422HqN.A02 instanceof BaseTransientBottomBar$Behavior ? view instanceof AbstractC37304Hmt : true)) {
                return false;
            }
        }
        return z;
    }
}

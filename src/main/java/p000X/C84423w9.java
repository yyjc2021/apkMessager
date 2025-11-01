package p000X;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.HashMap;

/* renamed from: X.3w9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C84423w9 implements InterfaceC93214Yh {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public ConstraintLayout A06;
    public final /* synthetic */ ConstraintLayout A07;

    public C84423w9(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.A07 = constraintLayout;
        this.A06 = constraintLayout2;
    }

    public static void A00(ConstraintLayout constraintLayout) {
        constraintLayout.A0A = null;
        constraintLayout.A00 = -1;
        constraintLayout.A0D = new HashMap();
        constraintLayout.A07 = new SparseArray();
        constraintLayout.A09 = new C84423w9(constraintLayout, constraintLayout);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cc, code lost:
    
        if (r6 == r3) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cc  */
    @Override // p000X.InterfaceC93214Yh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Bjq(C91044Mv c91044Mv, C84313vy c84313vy) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int baseline;
        int iMax;
        int iMax2;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        int i3 = 0;
        if (c91044Mv.A0R != 8) {
            if (c91044Mv.A0h != null) {
                ConstraintLayout constraintLayout = this.A07;
                Integer num = c84313vy.A06;
                Integer num2 = c84313vy.A07;
                int i4 = c84313vy.A00;
                int i5 = c84313vy.A05;
                int i6 = this.A04 + this.A02;
                int i7 = this.A05;
                View view = (View) c91044Mv.A0m;
                int iIntValue = num.intValue();
                if (iIntValue != 0) {
                    if (iIntValue == 1) {
                        i = this.A01;
                        i2 = -2;
                    } else if (iIntValue == 3) {
                        i = this.A01;
                        C84293vw c84293vw = c91044Mv.A0e;
                        int i8 = c84293vw != null ? c84293vw.A02 : 0;
                        C84293vw c84293vw2 = c91044Mv.A0f;
                        if (c84293vw2 != null) {
                            i8 += c84293vw2.A02;
                        }
                        i7 += i8;
                        i2 = -1;
                    } else if (iIntValue != 2) {
                        iMakeMeasureSpec = 0;
                    } else {
                        iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.A01, i7, -2);
                        boolean z7 = c91044Mv.A0H == 1;
                        int i9 = c84313vy.A01;
                        if (i9 == 1 || i9 == 2) {
                            boolean z8 = view.getMeasuredHeight() == c91044Mv.A06();
                            if (c84313vy.A01 == 2 || !z7 || z8 || c91044Mv.A0T()) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c91044Mv.A07(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                            }
                        }
                    }
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i, i7, i2);
                } else {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                }
                int iIntValue2 = num2.intValue();
                if (iIntValue2 == 0) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                } else if (iIntValue2 == 1) {
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.A00, i6, -2);
                } else if (iIntValue2 == 3) {
                    int i10 = this.A00;
                    int i11 = c91044Mv.A0e != null ? c91044Mv.A0g.A02 : 0;
                    if (c91044Mv.A0f != null) {
                        i11 += c91044Mv.A0a.A02;
                    }
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, i6 + i11, -1);
                } else if (iIntValue2 != 2) {
                    iMakeMeasureSpec2 = 0;
                } else {
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.A00, i6, -2);
                    boolean z9 = c91044Mv.A0G == 1;
                    int i12 = c84313vy.A01;
                    if (i12 == 1 || i12 == 2) {
                        boolean z10 = view.getMeasuredWidth() == c91044Mv.A07();
                        if (c84313vy.A01 == 2 || !z9 || z10 || c91044Mv.A0U()) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c91044Mv.A06(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                        }
                    }
                }
                C91044Mv c91044Mv2 = c91044Mv.A0h;
                if (c91044Mv2 != null && (constraintLayout.A05 & 256) == 256 && view.getMeasuredWidth() == c91044Mv.A07() && view.getMeasuredWidth() < c91044Mv2.A07() && view.getMeasuredHeight() == c91044Mv.A06() && view.getMeasuredHeight() < c91044Mv2.A06() && view.getBaseline() == c91044Mv.A08 && !c91044Mv.A0S()) {
                    int i13 = c91044Mv.A0E;
                    int iA07 = c91044Mv.A07();
                    if (i13 != iMakeMeasureSpec) {
                        int mode = View.MeasureSpec.getMode(i13);
                        int mode2 = View.MeasureSpec.getMode(iMakeMeasureSpec);
                        int size = View.MeasureSpec.getSize(iMakeMeasureSpec);
                        if (mode2 == 1073741824 && ((mode == Integer.MIN_VALUE || mode == 0) && iA07 == size)) {
                        }
                    }
                    int i14 = c91044Mv.A0F;
                    int iA06 = c91044Mv.A06();
                    if (i14 != iMakeMeasureSpec2) {
                        int mode3 = View.MeasureSpec.getMode(i14);
                        int mode4 = View.MeasureSpec.getMode(iMakeMeasureSpec2);
                        int size2 = View.MeasureSpec.getSize(iMakeMeasureSpec2);
                        if (mode4 == 1073741824) {
                            if (mode3 != Integer.MIN_VALUE) {
                                if (mode3 == 0) {
                                }
                            }
                        }
                    }
                    c84313vy.A04 = c91044Mv.A07();
                    c84313vy.A03 = c91044Mv.A06();
                    i3 = c91044Mv.A08;
                }
                Integer num3 = C0RG.A0C;
                boolean z11 = num == num3;
                boolean z12 = num2 == num3;
                Integer num4 = C0RG.A0N;
                if (num2 != num4) {
                    z = num2 == C0RG.A00;
                }
                if (num != num4) {
                    z2 = num == C0RG.A00;
                }
                if (z11) {
                    z3 = c91044Mv.A01 > 0.0f;
                }
                if (z12) {
                    z4 = c91044Mv.A01 > 0.0f;
                }
                if (view != null) {
                    C125605vf c125605vf = (C125605vf) view.getLayoutParams();
                    int i15 = c84313vy.A01;
                    if (i15 == 1 || i15 == 2 || !z11 || c91044Mv.A0H != 0 || !z12 || c91044Mv.A0G != 0) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        c91044Mv.A0E = iMakeMeasureSpec;
                        c91044Mv.A0F = iMakeMeasureSpec2;
                        c91044Mv.A0r = false;
                        int measuredWidth = view.getMeasuredWidth();
                        int measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        int i16 = c91044Mv.A0L;
                        iMax = i16 > 0 ? Math.max(i16, measuredWidth) : measuredWidth;
                        int i17 = c91044Mv.A0J;
                        if (i17 > 0) {
                            iMax = Math.min(i17, iMax);
                        }
                        int i18 = c91044Mv.A0K;
                        iMax2 = i18 > 0 ? Math.max(i18, measuredHeight) : measuredHeight;
                        int i19 = c91044Mv.A0I;
                        if (i19 > 0) {
                            iMax2 = Math.min(i19, iMax2);
                        }
                        if ((constraintLayout.A05 & 1) != 1) {
                            if (z3 && z) {
                                iMax = (int) ((iMax2 * c91044Mv.A01) + 0.5f);
                            } else if (z4 && z2) {
                                iMax2 = (int) ((iMax / c91044Mv.A01) + 0.5f);
                            }
                        }
                        if (measuredWidth != iMax || measuredHeight != iMax2) {
                            if (measuredWidth != iMax) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                            }
                            if (measuredHeight != iMax2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            c91044Mv.A0E = iMakeMeasureSpec;
                            c91044Mv.A0F = iMakeMeasureSpec2;
                            c91044Mv.A0r = false;
                            iMax = view.getMeasuredWidth();
                            iMax2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                        z5 = false;
                        if (baseline != -1) {
                        }
                        if (iMax != c84313vy.A00) {
                            z6 = iMax2 != c84313vy.A05;
                        }
                        c84313vy.A09 = z6;
                        if (c125605vf.A17) {
                            if (z5) {
                            }
                            c84313vy.A04 = iMax;
                            c84313vy.A03 = iMax2;
                            c84313vy.A08 = z5;
                            c84313vy.A02 = baseline;
                            return;
                        }
                        z5 = true;
                        if (baseline != -1 && c91044Mv.A08 != baseline) {
                            c84313vy.A09 = true;
                        }
                        c84313vy.A04 = iMax;
                        c84313vy.A03 = iMax2;
                        c84313vy.A08 = z5;
                        c84313vy.A02 = baseline;
                        return;
                    }
                    baseline = 0;
                    iMax = 0;
                    iMax2 = 0;
                    z5 = true;
                    if (iMax != c84313vy.A00) {
                    }
                    c84313vy.A09 = z6;
                    if (c125605vf.A17) {
                    }
                    if (baseline != -1) {
                        c84313vy.A09 = true;
                    }
                    c84313vy.A04 = iMax;
                    c84313vy.A03 = iMax2;
                    c84313vy.A08 = z5;
                    c84313vy.A02 = baseline;
                    return;
                }
                return;
            }
            return;
        }
        c84313vy.A04 = 0;
        c84313vy.A03 = 0;
        c84313vy.A02 = i3;
    }
}

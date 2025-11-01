package p000X;

import android.graphics.Rect;
import android.view.View;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.LithoView;
import java.util.List;

/* renamed from: X.3Is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70013Is {
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0157, code lost:
    
        if (com.facebook.analytics.dsp.point.DspPointContextHelper.A00(r16, r15, r33, r34, r35, r38, r39) != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0159, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(C53566QOi c53566QOi, C56162f3 c56162f3, C52713Ps5 c52713Ps5, C3H4 c3h4, C51062Nr c51062Nr, LithoView lithoView, float f, float f2) {
        String str;
        C42051so c42051so;
        NMA nma;
        C42051so c42051so2;
        C89744Gn c89744Gn;
        String str2;
        C24750yX.A0J(lithoView, c51062Nr);
        if (lithoView.getVisibility() == 0) {
            int i = c51062Nr.A01;
            if (i != 0) {
                int[] iArr = new int[2];
                lithoView.getLocationOnScreen(iArr);
                Rect rectA00 = c51062Nr.A00();
                int i2 = iArr[0];
                int i3 = i2 + rectA00.left;
                int i4 = i2 + rectA00.right;
                int i5 = iArr[1];
                int i6 = i5 + rectA00.top;
                int i7 = i5 + rectA00.bottom;
                if (f > i3) {
                    boolean z = f < ((float) i4);
                    if (f2 > i6) {
                        boolean z2 = f2 < ((float) i7);
                        if (c56162f3.A08 && rectA00.width() == 0) {
                            if (z2) {
                            }
                        } else if (c56162f3.A07 && rectA00.height() == 0) {
                            z2 = z;
                            if (z2) {
                            }
                        } else if (z && z2) {
                            if (c56162f3.A01 && i == 0 && (str2 = c51062Nr.A07.A0a) != null && c56162f3.A00.contains(str2)) {
                                return false;
                            }
                            String strA00 = C03T.A00(c51062Nr.A03().getClass());
                            C24750yX.A0C(strA00);
                            if (i == 0) {
                                str = c51062Nr.A07.A0a;
                                if (str != null) {
                                    strA00 = AbstractC10760Rg.A0b(strA00, str, ':');
                                }
                            } else {
                                str = null;
                            }
                            Rect rectA002 = c51062Nr.A00();
                            BaseMountingView baseMountingViewA02 = c51062Nr.A02();
                            int[] iArr2 = new int[2];
                            if (baseMountingViewA02 != null) {
                                baseMountingViewA02.getLocationOnScreen(iArr2);
                            }
                            int i8 = iArr2[0] + rectA002.left;
                            int i9 = rectA002.top + iArr2[1];
                            int iWidth = rectA002.width();
                            int iHeight = rectA002.height();
                            C2H3 c2h3 = c51062Nr.A06;
                            C42051so c42051so3 = c2h3.A03().A0M;
                            float f3 = c42051so3 != null ? c42051so3.A00 : 1.0f;
                            C56162f3 c56162f32 = c52713Ps5.A02;
                            boolean z3 = c56162f32.A06;
                            if (c51062Nr.A01() == null) {
                                c51062Nr.A04().size();
                            }
                            C24750yX.A0G(strA00, 0);
                            C53566QOi c53566QOi2 = new C53566QOi(c53566QOi, null, null, strA00, str, null, f3, i8, i9, iWidth, iHeight, 0, z3);
                            c52713Ps5.A06.add(c53566QOi2);
                            if (i == 0 && (c42051so2 = c2h3.A03().A0M) != null && (c89744Gn = c42051so2.A0K) != null) {
                                c52713Ps5.A03 = (String) AbstractC12100Xa.A0a(C18O.A0w(C24750yX.A03(c89744Gn), "@", 0), 0);
                            }
                            NMA nma2 = (NMA) c2h3.A00.A0M(NMA.class);
                            if (nma2 != null && nma2 != (nma = c52713Ps5.A00) && (nma == null || !c56162f32.A03 || NL4.A00(nma2).size() != 0)) {
                                c52713Ps5.A00 = nma2;
                            }
                            View viewA01 = c51062Nr.A01();
                            if (viewA01 == null) {
                                List listA04 = c51062Nr.A04();
                                int iA05 = AnonymousClass001.A05(listA04);
                                if (iA05 >= 0) {
                                    while (true) {
                                        int i10 = iA05 - 1;
                                        if (!A00(c53566QOi2, c56162f3, c52713Ps5, c3h4, (C51062Nr) listA04.get(iA05), lithoView, f, f2)) {
                                            if (i10 < 0) {
                                                break;
                                            }
                                            iA05 = i10;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                if (i == 0 && (c42051so = c2h3.A03().A0M) != null && c42051so.A0K != null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}

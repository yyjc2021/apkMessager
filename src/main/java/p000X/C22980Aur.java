package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Aur, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22980Aur {
    public static final C22980Aur A00 = new C22980Aur();

    public static final int A00(HTZ htz) {
        C24750yX.A0G(htz, 0);
        HTZ htzB0l = htz.B0l(132);
        if (htzB0l == null || htzB0l.A05 != 16372) {
            return 1;
        }
        return htzB0l.getInt(35, 1);
    }

    public static final ArrayList A01(List list, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        C24750yX.A0G(list, 0);
        ArrayList arrayListA0r = C18O.A0r(list);
        Iterator it = list.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            HTZ htz = (HTZ) it.next();
            int iA00 = ((A03(htz) ? i5 : A00(htz)) + i7) - 1;
            boolean z2 = i != 1 ? i7 == 0 : i6 == 0;
            boolean z3 = i != 1 ? i6 == 0 : i7 == 0;
            boolean z4 = i != 1 ? i6 == i4 + (-1) : iA00 == i5 + (-1);
            boolean z5 = i != 1 ? iA00 == i5 + (-1) : i6 == i4 + (-1);
            double d = i5;
            double d2 = i2 / d;
            double d3 = i3 / d;
            int iA002 = z3 ? 0 : i == 1 ? C09670Ly.A00(i7 * d2) : i2 / 2;
            int iA003 = z2 ? 0 : i == 0 ? C09670Ly.A00(i7 * d3) : i3 / 2;
            int iA004 = z4 ? 0 : i == 1 ? i2 - C09670Ly.A00((iA00 + 1) * d2) : i2 / 2;
            int iA005 = z5 ? 0 : i == 0 ? i3 - C09670Ly.A00((iA00 + 1) * d3) : i3 / 2;
            arrayListA0r.add(!z ? new Rect(iA002, iA003, iA004, iA005) : new Rect(iA004, iA003, iA002, iA005));
            i7 = iA00 + 1;
        }
        return arrayListA0r;
    }

    public static final C03R A02(Rect rect, Float f, int[] iArr, int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        int iA00;
        int iA002;
        C24750yX.A0G(rect, 6);
        int i6 = i3 + i2;
        int i7 = 0;
        while (i2 < i6) {
            i7 += iArr[i2];
            i2++;
        }
        if (i == 1) {
            i4 = rect.left;
            i5 = rect.right;
        } else {
            i4 = rect.top;
            i5 = rect.bottom;
        }
        int i8 = i7 - (i4 + i5);
        if (f == null || z) {
            iA00 = AbstractC44311x6.A00;
        } else {
            int iFloatValue = (int) (i8 * f.floatValue());
            int i9 = AbstractC44311x6.A00;
            iA00 = AbstractC22355AkG.A00(iFloatValue);
        }
        if (i == 0) {
            iA002 = iA00;
            iA00 = AbstractC22355AkG.A00(i8);
        } else {
            iA002 = AbstractC22355AkG.A00(i8);
        }
        return C18O.A0y(Integer.valueOf(iA002), iA00);
    }

    public static final boolean A03(HTZ htz) {
        C24750yX.A0G(htz, 0);
        HTZ htzB0l = htz.B0l(132);
        if (htzB0l == null || htzB0l.A05 != 16372) {
            return false;
        }
        return htzB0l.getBoolean(36, false);
    }

    public static final int[] A04(int i, int i2) {
        int i3;
        int[] iArr = new int[i2];
        int i4 = i / i2;
        int i5 = i % i2;
        int i6 = 0;
        for (int i7 = 0; i7 < i2; i7++) {
            i6 += i5;
            if (i6 <= 0 || i2 - i6 >= i5) {
                i3 = i4;
            } else {
                i3 = i4 + 1;
                i6 -= i2;
            }
            iArr[i7] = i3;
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7 A[PHI: r0
      0x00d7: PHI (r0v32 int) = (r0v30 int), (r0v35 int) binds: [B:40:0x00d4, B:34:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C22981Aus A05(Context context, HTZ htz) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer numValueOf;
        Integer numValueOf2;
        int i;
        Rect rect;
        HTZ htzB0l = htz.B0l(94);
        if (htzB0l == null) {
            throw AnonymousClass001.A0L("GridCommonUtils: grid layout config should be defined");
        }
        int iA00 = AbstractC22864Asw.A00(htz);
        int i2 = htzB0l.A05;
        if (i2 == 16373) {
            num = C0RG.A00;
        } else {
            if (i2 != 16483) {
                throw AbstractC10760Rg.A03("GridCommonUtils: Grid type is unknown for style ", i2);
            }
            num = C0RG.A01;
        }
        int iIntValue = num.intValue();
        int i3 = htzB0l.getInt(iIntValue != 0 ? 40 : 41, -1);
        if (i3 <= 0) {
            AbstractC36971HgL.A02("GridCommonUtils", AbstractC10760Rg.A0V("Specified span count must be greater than 0, received: ", i3));
            i3 = 1;
        }
        if (iIntValue != 0) {
            num2 = 36;
            num3 = 35;
        } else {
            num2 = 38;
            num3 = 36;
        }
        int iIntValue2 = num2.intValue();
        int iIntValue3 = num3.intValue();
        int iA002 = (int) AbstractC36540HXt.A00(htzB0l, 0.0f, iIntValue2);
        int iA003 = (int) AbstractC36540HXt.A00(htzB0l, 0.0f, iIntValue3);
        if (iA00 == 1) {
            numValueOf = Integer.valueOf(iA003);
            numValueOf2 = Integer.valueOf(iA002);
        } else {
            numValueOf = Integer.valueOf(iA002);
            numValueOf2 = Integer.valueOf(iA003);
        }
        int iIntValue4 = numValueOf.intValue();
        int iIntValue5 = numValueOf2.intValue();
        HTZ htzB0l2 = htzB0l.B0l(iIntValue != 0 ? 38 : 40);
        if (htzB0l2 == null) {
            rect = new Rect();
        } else {
            int iA004 = (int) AbstractC36540HXt.A00(htzB0l2, 0.0f, 42);
            int iA005 = (int) AbstractC36540HXt.A00(htzB0l2, 0.0f, 40);
            int iA006 = (int) AbstractC36540HXt.A00(htzB0l2, 0.0f, 41);
            int iA007 = (int) AbstractC36540HXt.A00(htzB0l2, 0.0f, 35);
            int iA008 = (int) AbstractC36540HXt.A00(htzB0l2, 0.0f, 36);
            int iA009 = (int) AbstractC36540HXt.A00(htzB0l2, 0.0f, 38);
            if (AbstractC36983HgX.A00(context)) {
                i = iA006;
                if (iA006 == 0) {
                    i = iA008;
                }
                if (iA004 == 0) {
                    iA004 = iA009;
                }
                rect = new Rect(i, iA005, iA004, iA007);
            } else {
                i = iA004;
                if (iA004 == 0) {
                    i = iA008;
                }
                iA004 = iA006;
                if (iA006 == 0) {
                }
                rect = new Rect(i, iA005, iA004, iA007);
            }
        }
        return new C22981Aus(rect, htzB0l, AbstractC22354AkF.A0t(C24750yX.areEqual(htzB0l.getString(49), "match_largest") ? 1 : 0), iA00, i3, iIntValue4, iIntValue5);
    }

    public final ArrayList A06(List list, int i) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            HTZ htz = (HTZ) list.get(i3);
            int iA00 = A03(htz) ? i : A00(htz);
            if (i2 + iA00 > i) {
                arrayListA0t.add(AbstractC12100Xa.A0m(arrayListA0t2));
                arrayListA0t2.clear();
                arrayListA0t2.add(htz);
                i2 = iA00;
            } else {
                arrayListA0t2.add(htz);
                i2 += iA00;
            }
            if (i3 == list.size() - 1) {
                arrayListA0t.add(AbstractC12100Xa.A0m(arrayListA0t2));
            }
        }
        return arrayListA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C03R A07(Rect rect, List list, int i, int i2, int i3) {
        int i4;
        Integer numValueOf;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (i3 == 1) {
            if (mode == 0) {
                throw AnonymousClass001.A0P("GridCommonUtils: Width should be specified for vertical grid collection");
            }
        } else if (mode2 == 0) {
            throw AnonymousClass001.A0P("TAG: Height should be specified for horizontal grid collection");
        }
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            i4 = i3 == 1 ? size : -1;
        }
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = (mode2 == 1073741824 || i3 == 0) ? size2 : -1;
        if (i4 != -1 && i5 != -1) {
            numValueOf = Integer.valueOf(i4);
            break;
        }
        int i6 = rect.left + rect.right;
        int i7 = rect.top + rect.bottom;
        int size3 = list.size();
        for (int i8 = 0; i8 < size3; i8++) {
            List list2 = (List) list.get(i8);
            int size4 = list2.size();
            int iMax = 0;
            int iMax2 = 0;
            for (int i9 = 0; i9 < size4; i9++) {
                C22983Auu c22983Auu = (C22983Auu) list2.get(i9);
                Rect rect2 = c22983Auu.A00;
                C2IB c2ib = ((C36667HbG) c22983Auu.A01.A00.A00()).A01;
                int iA01 = c2ib.A01() + rect2.left + rect2.right;
                int iA00 = c2ib.A00() + rect2.top + rect2.bottom;
                iMax = Math.max(iMax, iA01);
                iMax2 = Math.max(iMax2, iA00);
            }
            i6 += iMax;
            i7 += iMax2;
            if (i3 == 0) {
                if (mode == Integer.MIN_VALUE && i6 >= size) {
                    i4 = size;
                }
            } else if (mode2 == Integer.MIN_VALUE && i7 >= size2) {
                i5 = size2;
            }
            if (i4 != -1 && i5 != -1) {
                numValueOf = Integer.valueOf(i4);
                break;
            }
        }
        if (i3 != 1) {
            if (i4 != -1) {
            }
            numValueOf = Integer.valueOf(i6);
        } else if (i5 == -1) {
            i5 = i7;
        }
        i6 = i4;
        numValueOf = Integer.valueOf(i6);
        return C18O.A0y(numValueOf, i5);
    }
}

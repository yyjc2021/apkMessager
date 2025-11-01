package p000X;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jti */
/* loaded from: classes8.dex */
public final class C42009Jti {
    public static final C42009Jti A00 = new C42009Jti();
    public static final List A02 = AbstractC16250gj.A1H(46, 40, 48, 59, 58, 57);
    public static final List A01 = AbstractC16250gj.A1H(35, 49);
    public static final List A04 = AbstractC16250gj.A1H(45, 38, 52, 69, 68);
    public static final List A03 = AbstractC16250gj.A1H(44, 36, 50);

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0092, code lost:
    
        if (p000X.C24750yX.areEqual(r10.getString(38), r11.getString(38)) != false) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final HTZ A00(C42009Jti c42009Jti, C118825ig c118825ig, HTZ htz, HTZ htz2, float f, float f2, float f3, int i) {
        HTZ htzB0l;
        HTZ htzA01;
        Object objA00;
        Object objPrevious;
        HTZ htzA00;
        HTZ htzB0l2 = htz.B0l(i);
        Object obj = null;
        if (htzB0l2 != null && (htzB0l = htz2.B0l(i)) != null) {
            int i2 = htzB0l2.A05;
            int i3 = htzB0l.A05;
            if (i2 == i3) {
                J7B j7b = new J7B();
                j7b.A00 = htzB0l;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (i3 == 13318) {
                    j7b.A00(35, A03(htzB0l2, htzB0l, f, 35));
                } else if (i3 != 13322) {
                    if (i3 == 13330) {
                        objA00 = A00(c42009Jti, c118825ig, htzB0l2, htzB0l, f, f2, f3, 35);
                    } else if (i3 == 13332) {
                        List listAeZ = htzB0l2.AeZ(35);
                        C24750yX.A0C(listAeZ);
                        ListIterator listIterator = listAeZ.listIterator(listAeZ.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                objPrevious = null;
                                break;
                            }
                            objPrevious = listIterator.previous();
                            if (C24750yX.areEqual(((HTZ) objPrevious).getString(36), "default")) {
                                break;
                            }
                        }
                        HTZ htz3 = (HTZ) objPrevious;
                        List listAeZ2 = htzB0l.AeZ(35);
                        C24750yX.A0C(listAeZ2);
                        ListIterator listIterator2 = listAeZ2.listIterator(listAeZ2.size());
                        while (true) {
                            if (!listIterator2.hasPrevious()) {
                                break;
                            }
                            Object objPrevious2 = listIterator2.previous();
                            if (C24750yX.areEqual(((HTZ) objPrevious2).getString(36), "default")) {
                                obj = objPrevious2;
                                break;
                            }
                        }
                        HTZ htz4 = (HTZ) obj;
                        if (htz3 != null && htz4 != null && (htzA00 = A00(c42009Jti, c118825ig, htz3, htz4, f, f2, f3, 35)) != null) {
                            HTZ htzA07 = htz4.A07();
                            htzA07.A06.put(35, htzA00);
                            objA00 = C24750yX.A07(htzA07);
                        }
                    } else if (i3 != 13340) {
                        if (i3 != 15775) {
                            if (i3 == 16526 && C24750yX.areEqual(htzB0l2.getString(43), htzB0l.getString(43))) {
                                float fMin = Math.min(f2, f3);
                                j7b.A00(35, A02(htzB0l2, htzB0l, f, fMin, 35));
                                j7b.A00(42, A02(htzB0l2, htzB0l, f, fMin, 42));
                                j7b.A00(38, A02(htzB0l2, htzB0l, f, f2, 38));
                                j7b.A00(40, A02(htzB0l2, htzB0l, f, f3, 40));
                                j7b.A00(41, A01(c118825ig, htzB0l2, htzB0l, f, 41));
                                htzA01 = A01(c118825ig, htzB0l2, htzB0l, f, 36);
                            }
                        }
                        j7b.A00(36, htzA01);
                    } else {
                        objA00 = A01(c118825ig, htzB0l2, htzB0l, f, 35);
                    }
                    j7b.A00(35, objA00);
                } else if (C24750yX.areEqual(htzB0l2.getString(40), htzB0l.getString(40))) {
                    HTZ htzA012 = A01(c118825ig, htzB0l2, htzB0l, f, 35);
                    HTZ htzA013 = A01(c118825ig, htzB0l2, htzB0l, f, 38);
                    htzA01 = A01(c118825ig, htzB0l2, htzB0l, f, 36);
                    j7b.A00(35, htzA012);
                    j7b.A00(38, htzA013);
                    j7b.A00(36, htzA01);
                }
                return j7b.A01;
            }
        }
        return null;
    }

    public static final HTZ A01(C118825ig c118825ig, HTZ htz, HTZ htz2, float f, int i) {
        HTZ htzB0l = htz.B0l(i);
        HTZ htzB0l2 = htz2.B0l(i);
        if (htzB0l2 != null) {
            int i2 = c118825ig.A05 ? 35 : 36;
            String strA03 = A03(htzB0l, htzB0l2, f, i2);
            if (strA03 != null) {
                HTZ htzA07 = htzB0l2.A07();
                htzA07.A06.put(i2, strA03);
                return htzA07;
            }
        }
        return null;
    }

    public static final String A02(HTZ htz, HTZ htz2, float f, float f2, int i) {
        float fA00 = AbstractC36540HXt.A00(htz, 0.0f, i);
        float fA002 = AbstractC36540HXt.A00(htz2, 0.0f, i);
        if (fA00 == fA002) {
            return null;
        }
        float f3 = (fA00 + (f * (fA002 - fA00))) / f2;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(f3);
        return AnonymousClass001.A0e("px", sbA0k);
    }

    public static final String A03(HTZ htz, HTZ htz2, float f, int i) {
        String string = htz != null ? htz.getString(i) : null;
        String string2 = htz2.getString(i);
        if (C24750yX.areEqual(string, string2)) {
            return null;
        }
        int iA08 = 0;
        try {
            iA08 = AbstractC22737Aql.A08(string, 0);
        } catch (C39712Ith unused) {
            AbstractC36971HgL.A02("FlexboxSharedElementTransitionAnimator", AbstractC10760Rg.A0Z("Failed to parse color value: ", string));
        }
        int[] iArr = {Color.alpha(iA08), Color.red(iA08), Color.green(iA08), Color.blue(iA08)};
        int iA082 = 0;
        try {
            iA082 = AbstractC22737Aql.A08(string2, 0);
        } catch (C39712Ith unused2) {
            AbstractC36971HgL.A02("FlexboxSharedElementTransitionAnimator", AbstractC10760Rg.A0Z("Failed to parse color value: ", string2));
        }
        int[] iArr2 = {Color.alpha(iA082), Color.red(iA082), Color.green(iA082), Color.blue(iA082)};
        C066307b c066307b = new C066307b(0, 3);
        ArrayList arrayListA1R = AnonymousClass177.A1R(c066307b);
        Iterator it = c066307b.iterator();
        while (it.hasNext()) {
            int i2 = (int) (iArr[AbstractC22352AkD.A03(it)] + ((iArr2[r0] - r2) * f));
            if (i2 < 0) {
                i2 = 0;
            } else if (i2 > 255) {
                i2 = 255;
            }
            AnonymousClass001.A1J(arrayListA1R, i2);
        }
        return AbstractC93744aC.A0v("#%02x%02x%02x%02x", Arrays.copyOf(new Object[]{arrayListA1R.get(0), arrayListA1R.get(1), arrayListA1R.get(2), arrayListA1R.get(3)}, 4));
    }
}

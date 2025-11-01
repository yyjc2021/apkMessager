package p000X;

import android.content.Context;
import android.view.View;

/* renamed from: X.AuR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22954AuR {
    public static final int A00(double d) {
        if (Double.isNaN(d) || d <= AbstractC14570dp.A00(0)) {
            return 0;
        }
        if (d < AbstractC14570dp.A00(-1)) {
            return d <= 2.147483647E9d ? (int) d : ((int) (d - 2.147483647E9d)) + Integer.MAX_VALUE;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C22952AuP A01(HTZ htz, int i, int i2, int i3) {
        String string;
        String string2;
        C0SZ c0sz;
        int i4 = i != 0 ? i2 : 0;
        if (i3 != 1) {
            if (htz != null) {
                string = htz.getString(46);
            }
            if (i3 != 1) {
                if (htz != null) {
                    string2 = htz.getString(45);
                }
                c0sz = new C0SZ(0);
                if (string == null) {
                }
                return new C22952AuP(string2 != null ? A06(string2, null, i4) : null, c0sz.A00);
            }
            if (htz != null) {
                string2 = htz.getString(44);
            }
            c0sz = new C0SZ(0);
            if (string == null) {
            }
            return new C22952AuP(string2 != null ? A06(string2, null, i4) : null, c0sz.A00);
            string2 = null;
            c0sz = new C0SZ(0);
            if (string == null) {
            }
            return new C22952AuP(string2 != null ? A06(string2, null, i4) : null, c0sz.A00);
        }
        if (htz != null) {
            string = htz.getString(48);
            string2 = htz.getString(45);
            c0sz = new C0SZ(0);
            if (string == null && (c0sz = A06(string, c0sz, i4)) == null) {
                throw C18N.A0j();
            }
            return new C22952AuP(string2 != null ? A06(string2, null, i4) : null, c0sz.A00);
        }
        string = null;
        if (i3 != 1) {
        }
        string2 = null;
        c0sz = new C0SZ(0);
        if (string == null) {
        }
        return new C22952AuP(string2 != null ? A06(string2, null, i4) : null, c0sz.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C22952AuP A02(HTZ htz, int i, int i2, int i3) {
        String string;
        String string2;
        C0SZ c0sz;
        int i4 = i != 0 ? i2 : 0;
        if (i3 != 1) {
            if (htz != null) {
                string = htz.getString(48);
            }
            if (i3 != 1) {
                if (htz != null) {
                    string2 = htz.getString(44);
                }
                c0sz = new C0SZ(0);
                if (string == null) {
                }
                return new C22952AuP(string2 != null ? A06(string2, null, i4) : null, c0sz.A00);
            }
            if (htz != null) {
                string2 = htz.getString(45);
            }
            c0sz = new C0SZ(0);
            if (string == null) {
            }
            return new C22952AuP(string2 != null ? A06(string2, null, i4) : null, c0sz.A00);
            string2 = null;
            c0sz = new C0SZ(0);
            if (string == null) {
            }
            return new C22952AuP(string2 != null ? A06(string2, null, i4) : null, c0sz.A00);
        }
        if (htz != null) {
            string = htz.getString(46);
            string2 = htz.getString(44);
            c0sz = new C0SZ(0);
            if (string == null && (c0sz = A06(string, c0sz, i4)) == null) {
                throw C18N.A0j();
            }
            return new C22952AuP(string2 != null ? A06(string2, null, i4) : null, c0sz.A00);
        }
        string = null;
        if (i3 != 1) {
        }
        string2 = null;
        c0sz = new C0SZ(0);
        if (string == null) {
        }
        return new C22952AuP(string2 != null ? A06(string2, null, i4) : null, c0sz.A00);
    }

    public static final C36667HbG A03(C22953AuQ c22953AuQ, C49632Go c49632Go, HTZ htz, C41973Jsq c41973Jsq, long j, boolean z) {
        if (c41973Jsq == null) {
            C36667HbG c36667HbGA00 = c22953AuQ.A00(htz, z);
            C36653Hb2 c36653Hb2 = C36667HbG.A04;
            Context context = c49632Go.A04;
            C36652Hb1 c36652Hb1 = new C36652Hb1(htz, null, null);
            Object obj = c49632Go.A05;
            return c36653Hb2.A02(context, c36667HbGA00, c36652Hb1, obj, AbstractC36654Hb3.A00((C118825ig) obj), c49632Go.A03, j);
        }
        C36667HbG c36667HbGA002 = c22953AuQ.A00(htz, z);
        Object obj2 = c49632Go.A05;
        if (obj2 == null) {
            throw AnonymousClass001.A0O();
        }
        C36667HbG c36667HbGA01 = AbstractC41833JqD.A01(c36667HbGA002, (C118825ig) obj2, htz, c41973Jsq, j);
        C24750yX.A0K(c36667HbGA01, "null cannot be cast to non-null type com.facebook.rendercore.RenderResult<kotlin.Any?, com.instagram.common.bloks.BloksContext>");
        return c36667HbGA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C36819Hdn A04(C22953AuQ c22953AuQ, C49632Go c49632Go, HTZ htz, HTZ htz2, int i, int i2, int i3, boolean z) {
        String string;
        C0SZ c0szA05;
        String string2;
        C0SZ c0sz;
        C22952AuP c22952AuP;
        int i4;
        C0SZ c0sz2;
        C22952AuP c22952AuP2;
        String string3;
        Float fA01;
        int iA00;
        C0SZ c0szA06;
        Float fA012;
        C0SZ c0szA062;
        HTZ htzA00 = AbstractC22956AuT.A00(htz);
        if (htzA00 == null || (string = htzA00.getString(42)) == null) {
            string = htz2.getString(100);
        }
        EnumC25910CJi enumC25910CJi = EnumC25910CJi.STRETCH;
        EnumC25910CJi enumC25910CJiA00 = AbstractC22844Asc.A00(enumC25910CJi, string);
        HTZ htzA002 = AbstractC22956AuT.A00(htz);
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        C22952AuP c22952AuPA01 = A01(htzA002, mode, size, i);
        C0SZ c0sz3 = null;
        if (htzA002 == null || (fA012 = AbstractC22956AuT.A01(htzA002)) == null) {
            c0szA05 = A05(c22952AuPA01, htzA002, mode, size, i);
            if (c0szA05 != null) {
                int iA01 = c22952AuPA01.A01(c0szA05.A00);
                c22952AuP = new C22952AuP(new C0SZ(iA01), iA01);
            } else {
                if (htzA002 == null || (string2 = htzA002.getString(42)) == null) {
                    string2 = htz2.getString(100);
                }
                if (AbstractC22844Asc.A00(enumC25910CJi, string2) == enumC25910CJi && z && mode != 0) {
                    c0szA05 = new C0SZ(size);
                    int iA012 = c22952AuPA01.A01(c0szA05.A00);
                    c22952AuP = new C22952AuP(new C0SZ(iA012), iA012);
                } else {
                    int i5 = c22952AuPA01.A00;
                    C0SZ c0sz4 = c22952AuPA01.A01;
                    if (c0sz4 != null) {
                        int i6 = c0sz4.A00;
                        C0SZ c0sz5 = new C0SZ(i5);
                        C0SZ c0sz6 = new C0SZ(i6);
                        if (c0sz6.compareTo(c0sz5) < 0) {
                            c0sz6 = c0sz5;
                        }
                        c0sz = new C0SZ(c0sz6.A00);
                    } else {
                        c0sz = mode != 0 ? new C0SZ(size) : null;
                    }
                    c22952AuP = new C22952AuP(c0sz, i5);
                }
            }
        } else {
            float fFloatValue = fA012.floatValue();
            C22952AuP c22952AuPA02 = A02(htzA002, mode2, size2, i);
            int i7 = mode2 != 0 ? size2 : 0;
            String string4 = htzA002.getString(i == 1 ? 35 : 41);
            if (string4 != null && (c0szA062 = A06(string4, null, i7)) != null) {
                int iA013 = c22952AuPA02.A01(c0szA062.A00);
                c0szA05 = new C0SZ(C09670Ly.A00(i == 1 ? fFloatValue * AbstractC14570dp.A00(iA013) : AbstractC14570dp.A00(iA013) / fFloatValue));
            }
            int iA0122 = c22952AuPA01.A01(c0szA05.A00);
            c22952AuP = new C22952AuP(new C0SZ(iA0122), iA0122);
        }
        HTZ htzA003 = AbstractC22956AuT.A00(htz);
        int mode3 = View.MeasureSpec.getMode(i2);
        int size3 = View.MeasureSpec.getSize(i2);
        C22952AuP c22952AuPA022 = A02(htzA003, mode3, size3, i);
        int i8 = mode3 != 0 ? size3 : 0;
        if (i == 1) {
            if (htzA003 != null) {
                i4 = 35;
                string3 = htzA003.getString(i4);
                if (string3 != null || (c0szA06 = A06(string3, null, i8)) == null) {
                    fA01 = AbstractC22956AuT.A01(htzA003);
                    if (fA01 != null) {
                        float fFloatValue2 = fA01.floatValue();
                        if (c22952AuP.A02()) {
                            iA00 = C09670Ly.A00(i == 1 ? AbstractC14570dp.A00(c22952AuP.A00) / fFloatValue2 : fFloatValue2 * AbstractC14570dp.A00(c22952AuP.A00));
                        }
                    }
                } else {
                    iA00 = c22952AuPA022.A01(c0szA06.A00);
                }
                int iA014 = c22952AuPA022.A01(new C0SZ(iA00).A00);
                c22952AuP2 = new C22952AuP(new C0SZ(iA014), iA014);
            }
            int i9 = c22952AuPA022.A00;
            c0sz2 = c22952AuPA022.A01;
            if (c0sz2 != null) {
                int i10 = c0sz2.A00;
                C0SZ c0sz7 = new C0SZ(i9);
                C0SZ c0sz8 = new C0SZ(i10);
                if (c0sz8.compareTo(c0sz7) < 0) {
                    c0sz8 = c0sz7;
                }
                c0sz3 = new C0SZ(c0sz8.A00);
            }
            c22952AuP2 = new C22952AuP(c0sz3, i9);
        } else {
            if (htzA003 != null) {
                i4 = 41;
                string3 = htzA003.getString(i4);
                if (string3 != null) {
                    fA01 = AbstractC22956AuT.A01(htzA003);
                    if (fA01 != null) {
                    }
                }
            }
            int i92 = c22952AuPA022.A00;
            c0sz2 = c22952AuPA022.A01;
            if (c0sz2 != null) {
            }
            c22952AuP2 = new C22952AuP(c0sz3, i92);
        }
        HTZ htzA004 = AbstractC22956AuT.A00(htz);
        Float fA013 = htzA004 != null ? AbstractC22956AuT.A01(htzA004) : null;
        if (c22952AuP2.A02() && c22952AuP.A02() && fA013 != null) {
            double dA00 = AbstractC14570dp.A00(c22952AuP2.A00);
            double dFloatValue = fA013.floatValue();
            int iA015 = A01(htzA004, View.MeasureSpec.getMode(i3), View.MeasureSpec.getSize(i3), i).A01(C09670Ly.A00(i == 1 ? dA00 * dFloatValue : dA00 / dFloatValue));
            c22952AuP = new C22952AuP(new C0SZ(iA015), iA015);
        }
        C22952AuP c22952AuP3 = c22952AuP2;
        if (i == 1) {
            c22952AuP3 = c22952AuP;
            c22952AuP = c22952AuP2;
        }
        CallableC22955AuS callableC22955AuS = new CallableC22955AuS(c22953AuQ, c22952AuP3, c22952AuP, enumC25910CJiA00, c49632Go, htz, (C41973Jsq) HYU.A00.A01(), i, i2, i3, z);
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        return new C36819Hdn(null, callableC22955AuS, AbstractC49512Gc.A04(0, 0, 0, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0SZ A05(C22952AuP c22952AuP, HTZ htz, int i, int i2, int i3) {
        int i4;
        String string;
        int i5 = i != 0 ? i2 : 0;
        if (i3 == 1) {
            if (htz != null) {
                i4 = 41;
                string = htz.getString(i4);
                if (string != null) {
                    C0SZ c0szA06 = A06(string, null, i5);
                    return c0szA06 != null ? new C0SZ(c22952AuP.A01(c0szA06.A00)) : c0szA06;
                }
            }
        } else if (htz != null) {
            i4 = 35;
            string = htz.getString(i4);
            if (string != null) {
            }
        }
        return null;
    }

    public static final C0SZ A06(String str, C0SZ c0sz, int i) throws NumberFormatException {
        try {
            C22960AuX c22960AuXA0A = AbstractC22737Aql.A0A(str);
            float f = c22960AuXA0A.A00;
            int iIntValue = c22960AuXA0A.A01.intValue();
            return iIntValue != 1 ? iIntValue != 0 ? c0sz : new C0SZ(A00(f)) : new C0SZ(A00((f * i) / 100.0d));
        } catch (C39712Ith unused) {
            AbstractC36971HgL.A02("ListCollectionMeasureV2Helper", AbstractC10760Rg.A0Z("Collection: Failed to parse dimension string: ", str));
            return c0sz;
        }
    }
}

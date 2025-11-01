package p000X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes10.dex */
public final class R82 implements InterfaceC55913RsF {
    public int A00;
    public int A01;
    public int A02;
    public C53992Qki A03;
    public C53992Qki A04;
    public C53992Qki A05;
    public C53992Qki A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C53467QIr A00(List list, List list2, List list3, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        HashSet hashSetA0x;
        C53992Qki c53992QkiA01;
        C53992Qki c53992QkiA012;
        C53992Qki c53992Qki;
        List listA02 = list2;
        List<C53992Qki> listA022 = list;
        C53992Qki c53992Qki2 = new C53992Qki(Math.max(i, i2), Math.min(i, i2));
        int i7 = this.A01;
        if (i7 > 0) {
            float f = i7;
            i4 = (int) (0.8f * f);
            i3 = (int) (f * 1.2f);
        } else {
            i3 = 3145728;
            i4 = 0;
        }
        ArrayList arrayListA02 = A02(list3, i3);
        if (list != null) {
            listA022 = A02(listA022, 10485760);
        }
        if (list2 != null) {
            listA02 = A02(listA02, 2097152);
        }
        if (listA022 != null) {
            int iA00 = this.A00;
            if (iA00 <= 0) {
                iA00 = C53992Qki.A00(c53992Qki2);
            }
            i5 = 0;
            if (iA00 > 0) {
                Iterator it = listA022.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C53992Qki c53992Qki3 = (C53992Qki) it.next();
                    C53992Qki c53992QkiA013 = AbstractC53610QSu.A01(c53992Qki3, c53992Qki2);
                    if (c53992QkiA013 != null) {
                        c53992Qki3 = c53992QkiA013;
                    }
                    int iA002 = C53992Qki.A00(c53992Qki3);
                    if (iA002 > i5) {
                        i5 = iA002;
                        if (iA002 >= iA00) {
                            i5 = iA00;
                            break;
                        }
                    }
                }
            }
        } else {
            i5 = 0;
        }
        int i8 = this.A02;
        boolean z = this.A07;
        if (i4 != 0) {
            double dA00 = AbstractC53610QSu.A00(c53992Qki2.A02, c53992Qki2.A01);
            double dSqrt = Math.sqrt(i4 / dA00);
            c53992Qki2 = new C53992Qki((int) (dA00 * dSqrt), (int) dSqrt);
        }
        C53992Qki c53992QkiA014 = null;
        if (i5 > 0 && listA022 != null) {
            i6 = (int) (i5 * 0.85d);
            if (z) {
                hashSetA0x = AnonymousClass001.A0x();
                for (C53992Qki c53992Qki4 : listA022) {
                    C53992Qki c53992Qki5 = c53992Qki4;
                    C53992Qki c53992QkiA015 = AbstractC53610QSu.A01(c53992Qki4, c53992Qki2);
                    if (c53992QkiA015 != null) {
                        c53992Qki5 = c53992QkiA015;
                    }
                    if (C53992Qki.A00(c53992Qki5) >= i6) {
                        hashSetA0x.add(Double.valueOf(AbstractC53610QSu.A00(c53992Qki4.A02, c53992Qki4.A01)));
                    }
                }
            }
            c53992QkiA01 = A01(c53992Qki2, arrayListA02, hashSetA0x, 0.0d);
            if (c53992QkiA01 != null && (c53992QkiA01 = A01(c53992Qki2, arrayListA02, null, 0.0d)) == null) {
                throw AnonymousClass001.A0T("Could not calculate preview size.");
            }
            double dA002 = AbstractC53610QSu.A00(c53992QkiA01.A02, c53992QkiA01.A01);
            if (listA022 == null) {
                if (i5 > 0) {
                    double dSqrt2 = Math.sqrt(i6 / dA002);
                    c53992Qki2 = new C53992Qki((int) (dA002 * dSqrt2), (int) dSqrt2);
                }
                c53992QkiA012 = A01(c53992Qki2, listA022, null, dA002);
            } else {
                c53992QkiA012 = null;
            }
            if (listA02 != null) {
                if (i8 == 0) {
                    c53992QkiA014 = A01(c53992QkiA01, listA02, null, dA002);
                } else {
                    double d = 0.0d;
                    if (dA002 != 0.0d) {
                        int i9 = 0;
                        for (int i10 = 0; i10 < listA02.size(); i10++) {
                            C53992Qki c53992Qki6 = (C53992Qki) listA02.get(i10);
                            int i11 = c53992Qki6.A02;
                            int i12 = c53992Qki6.A01;
                            int i13 = i11 * i12;
                            double dA003 = AbstractC53610QSu.A00(i11, i12);
                            int iA0D = AbstractC36435HSq.A0D(i8, i13);
                            double dA004 = AbstractC50863Ofy.A00(dA002, dA003);
                            if (c53992QkiA014 != null) {
                                double d2 = i13;
                                if (((int) (d2 * dA004)) + iA0D < ((int) (d2 * d)) + i9) {
                                    c53992QkiA014 = c53992Qki6;
                                    d = dA004;
                                    i9 = iA0D;
                                }
                            }
                        }
                    }
                }
            }
            this.A04 = c53992QkiA01;
            this.A03 = c53992QkiA012;
            this.A05 = c53992QkiA014;
            c53992Qki = this.A06;
            if (c53992Qki == null) {
                c53992Qki = c53992QkiA014;
            }
            return new C53467QIr(c53992QkiA01, c53992QkiA012, c53992Qki);
        }
        i6 = 0;
        hashSetA0x = null;
        c53992QkiA01 = A01(c53992Qki2, arrayListA02, hashSetA0x, 0.0d);
        if (c53992QkiA01 != null) {
        }
        double dA0022 = AbstractC53610QSu.A00(c53992QkiA01.A02, c53992QkiA01.A01);
        if (listA022 == null) {
        }
        if (listA02 != null) {
        }
        this.A04 = c53992QkiA01;
        this.A03 = c53992QkiA012;
        this.A05 = c53992QkiA014;
        c53992Qki = this.A06;
        if (c53992Qki == null) {
        }
        return new C53467QIr(c53992QkiA01, c53992QkiA012, c53992Qki);
    }

    public static C53992Qki A01(C53992Qki c53992Qki, List list, Set set, double d) {
        double dA00 = d;
        C53992Qki c53992Qki2 = null;
        int i = c53992Qki.A02;
        int i2 = c53992Qki.A01;
        int iMax = Math.max(i, i2);
        int iMin = Math.min(i, i2);
        if (d <= 0.0d) {
            dA00 = AbstractC53610QSu.A00(i, i2);
        }
        Iterator it = list.iterator();
        double d2 = Double.MAX_VALUE;
        boolean z = false;
        while (it.hasNext()) {
            C53992Qki c53992Qki3 = (C53992Qki) it.next();
            int i3 = c53992Qki3.A02;
            int i4 = c53992Qki3.A01;
            int iMax2 = Math.max(i3, i4);
            int iMin2 = Math.min(i3, i4);
            double dA002 = AbstractC53610QSu.A00(i3, i4);
            if (set == null || set.isEmpty() || set.contains(Double.valueOf(dA002))) {
                if (iMax2 == iMax && iMin2 == iMin && AbstractC50863Ofy.A00(dA002, dA00) <= 0.001d) {
                    return c53992Qki3;
                }
                double dA003 = AbstractC50863Ofy.A00(dA00, dA002);
                double d3 = dA003 - d2;
                if (d3 <= 0.001d) {
                    if (Math.abs(d3) > 0.001d) {
                        d2 = dA003;
                        c53992Qki2 = null;
                        z = false;
                    }
                    if (iMax2 < iMax || iMin2 < iMin) {
                        if (!z && (c53992Qki2 == null || Long.signum((i3 * i4) - (c53992Qki2.A02 * c53992Qki2.A01)) > 0)) {
                            c53992Qki2 = c53992Qki3;
                        }
                    } else if (!z) {
                        c53992Qki2 = c53992Qki3;
                        z = true;
                    } else if (c53992Qki2 != null && Long.signum((i3 * i4) - (c53992Qki2.A02 * c53992Qki2.A01)) < 0) {
                        c53992Qki2 = c53992Qki3;
                    }
                }
            }
        }
        return c53992Qki2;
    }

    public static ArrayList A02(List list, int i) {
        ArrayList arrayListA0r = C18O.A0r(list);
        C53992Qki c53992Qki = null;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C53992Qki c53992Qki2 = (C53992Qki) list.get(i2);
            if (C53992Qki.A00(c53992Qki2) <= i) {
                arrayListA0r.add(c53992Qki2);
            }
            if (c53992Qki == null || C53992Qki.A00(c53992Qki2) < C53992Qki.A00(c53992Qki)) {
                c53992Qki = c53992Qki2;
            }
        }
        if (arrayListA0r.isEmpty() && c53992Qki != null) {
            arrayListA0r.add(c53992Qki);
        }
        return arrayListA0r;
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr AfA(PfD pfD, PfD pfD2, List list, List list2, List list3, int i, int i2, int i3) {
        return A00(list, list2, list3, i, i2);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr B5Q(List list, List list2, int i, int i2, int i3) {
        return A00(list, null, list2, i, i2);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr B76(List list, int i, int i2, int i3) {
        return A00(null, null, list, i, i2);
    }

    @Override // p000X.InterfaceC55913RsF
    public C53467QIr BNM(List list, List list2, int i, int i2, int i3) {
        return A00(null, list, list2, i, i2);
    }
}

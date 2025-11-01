package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Tbv */
/* loaded from: classes11.dex */
public final class C58744Tbv implements UA9 {
    public final C59557TsM A00;
    public final List A01;
    public final List A02;
    public final C0K4 A03;
    public final C0K4 A04;

    /* JADX WARN: Code restructure failed: missing block: B:152:0x0070, code lost:
    
        throw p000X.AnonymousClass001.A0L(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C58744Tbv(C59557TsM c59557TsM, TNE tne, U6H u6h, InterfaceC60178UCi interfaceC60178UCi, List list) {
        String str;
        int length;
        String strSubstring;
        ?? A0r;
        String str2;
        List list2;
        this.A00 = c59557TsM;
        this.A02 = list;
        Integer num = C0RG.A0C;
        this.A04 = AnonymousClass016.A00(num, C59819TyB.A00(this, 33));
        this.A03 = AnonymousClass016.A00(num, C59819TyB.A00(this, 34));
        C58740Tbr c58740Tbr = tne.A00;
        C59557TsM c59557TsM2 = TIw.A00;
        List list3 = c59557TsM.A02;
        List listA0s = (list3 == null || (listA0s = AbstractC12100Xa.A0s(list3, new C56262RzE(5))) == null) ? C17700kr.A00 : listA0s;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C06E c06e = new C06E();
        int size = listA0s.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= size) {
                while (true) {
                    str = c59557TsM.A00;
                    length = str.length();
                    if (i2 > length || c06e.isEmpty()) {
                        break;
                    }
                    TSL tsl = (TSL) c06e.A0R();
                    Object obj = tsl.A02;
                    int i3 = tsl.A00;
                    TSL.A00(obj, arrayListA0t, i2, i3);
                    i2 = i3;
                    while (!c06e.isEmpty() && i3 == ((TSL) c06e.A0R()).A00) {
                        c06e.removeLast();
                    }
                }
                if (i2 < length) {
                    TSL.A00(c58740Tbr, arrayListA0t, i2, length);
                }
                if (arrayListA0t.isEmpty()) {
                    arrayListA0t.add(new TSL(c58740Tbr, "", 0, 0));
                }
                ArrayList arrayListA0m = AbstractC56224RyX.A0m(arrayListA0t);
                int size2 = arrayListA0t.size();
                int iA09 = 0;
                while (iA09 < size2) {
                    TSL tsl2 = (TSL) arrayListA0t.get(iA09);
                    int i4 = tsl2.A01;
                    int i5 = tsl2.A00;
                    if (i4 != i5) {
                        strSubstring = str.substring(i4, i5);
                        C24750yX.A0C(strSubstring);
                    } else {
                        strSubstring = "";
                    }
                    if (i4 == i5 || (list2 = c59557TsM.A01) == null) {
                        A0r = C17700kr.A00;
                    } else {
                        if (i4 != 0 || i5 < length) {
                            A0r = C18O.A0r(list2);
                            int size3 = list2.size();
                            for (int i6 = 0; i6 < size3; i6++) {
                                Object obj2 = list2.get(i6);
                                TSL tsl3 = (TSL) obj2;
                                if ((!(tsl3.A02 instanceof C58740Tbr)) && TSL.A01(tsl3, i4, i5)) {
                                    TSL tsl4 = (TSL) obj2;
                                    A0r.add(new TSL(tsl4.A02, tsl4.A03, AbstractC066207a.A02(tsl4.A01, i4, i5) - i4, AbstractC066207a.A02(tsl4.A00, i4, i5) - i4));
                                }
                            }
                        } else {
                            A0r = C18O.A0r(list2);
                            int size4 = list2.size();
                            for (int i7 = 0; i7 < size4; i7++) {
                                Object obj3 = list2.get(i7);
                                if (!(((TSL) obj3).A02 instanceof C58740Tbr)) {
                                    A0r.add(obj3);
                                }
                            }
                        }
                    }
                    C59557TsM c59557TsM3 = new C59557TsM(strSubstring, (List) A0r);
                    C58740Tbr c58740Tbr2 = (C58740Tbr) tsl2.A02;
                    c58740Tbr2 = c58740Tbr2.A03 == Integer.MIN_VALUE ? new C58740Tbr(c58740Tbr2.A05, c58740Tbr2.A06, c58740Tbr2.A07, c58740Tbr2.A08, c58740Tbr2.A02, c58740Tbr.A03, c58740Tbr2.A01, c58740Tbr2.A00, c58740Tbr2.A04) : c58740Tbr2;
                    String str3 = c59557TsM3.A00;
                    TNE tne2 = new TNE(tne.A00.A00(c58740Tbr2), tne.A02);
                    List list4 = c59557TsM3.A01;
                    list4 = list4 == null ? C17700kr.A00 : list4;
                    List list5 = this.A02;
                    int i8 = tsl2.A01;
                    int i9 = tsl2.A00;
                    ArrayList arrayListA0r = C18O.A0r(list5);
                    int size5 = list5.size();
                    for (int i10 = 0; i10 < size5; i10++) {
                        Object obj4 = list5.get(i10);
                        if (TSL.A01((TSL) obj4, i8, i9)) {
                            TSL tsl5 = (TSL) obj4;
                            if (i8 > tsl5.A01 || tsl5.A00 > i9) {
                                str2 = "placeholder can not overlap with paragraph.";
                            } else {
                                TSL.A00(tsl5.A02, arrayListA0r, tsl5.A01 - i8, tsl5.A00 - i8);
                            }
                        }
                    }
                    C58745Tbw c58745Tbw = new C58745Tbw(tne2, u6h, interfaceC60178UCi, str3, list4, arrayListA0r);
                    Sl7 sl7 = new Sl7();
                    sl7.A02 = c58745Tbw;
                    sl7.A01 = i8;
                    sl7.A00 = i9;
                    iA09 = ECK.A09(sl7, arrayListA0m, iA09);
                }
                this.A01 = arrayListA0m;
                return;
            }
            TSL tsl6 = (TSL) listA0s.get(i);
            C58740Tbr c58740TbrA00 = c58740Tbr.A00((C58740Tbr) tsl6.A02);
            int i11 = tsl6.A01;
            int i12 = tsl6.A00;
            if (i11 > i12) {
                str2 = "Reversed range is not supported";
                break;
            }
            while (i2 < i11 && !c06e.isEmpty()) {
                TSL tsl7 = (TSL) c06e.A0R();
                int i13 = tsl7.A00;
                Object obj5 = tsl7.A02;
                if (i11 < i13) {
                    TSL.A00(obj5, arrayListA0t, i2, i11);
                    i2 = i11;
                } else {
                    TSL.A00(obj5, arrayListA0t, i2, i13);
                    i2 = i13;
                    while (!c06e.isEmpty() && i13 == ((TSL) c06e.A0R()).A00) {
                        c06e.removeLast();
                    }
                }
            }
            if (i2 < i11) {
                TSL.A00(c58740Tbr, arrayListA0t, i2, i11);
                i2 = i11;
            }
            TSL tsl8 = (TSL) c06e.A0S();
            if (tsl8 != null) {
                int i14 = tsl8.A01;
                if (i14 == i11 && tsl8.A00 == i12) {
                    c06e.removeLast();
                } else {
                    int i15 = tsl8.A00;
                    if (i14 == i15) {
                        TSL.A00(tsl8.A02, arrayListA0t, i14, i15);
                        c06e.removeLast();
                    } else if (i15 < i12) {
                        throw new IllegalArgumentException();
                    }
                }
                c58740TbrA00 = ((C58740Tbr) tsl8.A02).A00(c58740TbrA00);
            }
            c06e.add(new TSL(c58740TbrA00, "", i11, i12));
            i++;
        }
    }

    @Override // p000X.UA9
    public boolean ArB() {
        List list = this.A01;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((Sl7) list.get(i)).A02.ArB()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.UA9
    public float Ay1() {
        return C18N.A00(this.A03.getValue());
    }

    @Override // p000X.UA9
    public float B0U() {
        return C18N.A00(this.A04.getValue());
    }
}

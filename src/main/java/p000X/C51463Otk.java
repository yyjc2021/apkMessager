package p000X;

import com.google.common.collect.NaturalOrdering;
import com.google.common.collect.ReverseNaturalOrdering;
import java.util.Comparator;

/* renamed from: X.Otk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51463Otk extends C7B0 implements Comparable {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public static int A00(C51463Otk c51463Otk, C51463Otk c51463Otk2) {
        AbstractC119365jy abstractC119365jyA04 = AbstractC119365jy.A00.A04(c51463Otk.A08, c51463Otk2.A08);
        Integer numValueOf = Integer.valueOf(c51463Otk.A00);
        Integer numValueOf2 = Integer.valueOf(c51463Otk2.A00);
        Comparator comparator = NaturalOrdering.A02;
        ReverseNaturalOrdering reverseNaturalOrdering = ReverseNaturalOrdering.A00;
        AbstractC119365jy abstractC119365jyA03 = abstractC119365jyA04.A03(numValueOf, numValueOf2, reverseNaturalOrdering);
        int i = c51463Otk.A01;
        AbstractC119365jy abstractC119365jyA01 = abstractC119365jyA03.A01(i, c51463Otk2.A01);
        int i2 = c51463Otk.A02;
        AbstractC119365jy abstractC119365jyA042 = abstractC119365jyA01.A01(i2, c51463Otk2.A02).A04(c51463Otk.A06, c51463Otk2.A06);
        Boolean boolValueOf = Boolean.valueOf(c51463Otk.A07);
        Boolean boolValueOf2 = Boolean.valueOf(c51463Otk2.A07);
        if (i != 0) {
            comparator = reverseNaturalOrdering;
        }
        AbstractC119365jy abstractC119365jyA012 = abstractC119365jyA042.A03(boolValueOf, boolValueOf2, comparator).A01(c51463Otk.A03, c51463Otk2.A03);
        if (i2 == 0) {
            abstractC119365jyA012 = abstractC119365jyA012.A05(c51463Otk.A05, c51463Otk2.A05);
        }
        return abstractC119365jyA012.A00();
    }

    @Override // p000X.C7B0
    public int A01() {
        return this.A04;
    }

    @Override // p000X.C7B0
    public /* bridge */ /* synthetic */ boolean A02(C7B0 c7b0) {
        return false;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return A00(this, (C51463Otk) obj);
    }
}

package p000X;

import java.util.Comparator;

/* renamed from: X.Kaf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43197Kaf implements Comparator {
    public String A00;
    public String A01;

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        J8V j8v = (J8V) obj;
        J8V j8v2 = (J8V) obj2;
        boolean zA0Q = C24750yX.A0Q(0, j8v, j8v2);
        EnumC39775Iui enumC39775Iui = j8v.A00;
        int iOrdinal = enumC39775Iui.ordinal();
        EnumC39775Iui enumC39775Iui2 = j8v2.A00;
        int iOrdinal2 = enumC39775Iui2.ordinal();
        if (iOrdinal >= iOrdinal2) {
            if (iOrdinal <= iOrdinal2) {
                EnumC39775Iui enumC39775Iui3 = EnumC39775Iui.A03;
                if (enumC39775Iui != enumC39775Iui3 || enumC39775Iui2 != enumC39775Iui3) {
                    return 0;
                }
                String str = j8v.A02;
                String str2 = this.A01;
                if (!C24750yX.areEqual(str, str2)) {
                    String str3 = j8v2.A02;
                    if (!C24750yX.areEqual(str3, str2)) {
                        String str4 = this.A00;
                        if (!C24750yX.areEqual(str, str4)) {
                            if (!C24750yX.areEqual(str3, str4)) {
                                return j8v.A01.compareTo(j8v2.A01);
                            }
                        }
                    }
                }
            }
            return zA0Q ? 1 : 0;
        }
        return -1;
    }
}

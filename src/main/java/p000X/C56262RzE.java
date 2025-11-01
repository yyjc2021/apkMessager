package p000X;

import java.util.Comparator;

/* renamed from: X.RzE */
/* loaded from: classes11.dex */
public final class C56262RzE implements Comparator {

    /* renamed from: $t */
    public final int f3277$t;

    public C56262RzE(int i) {
        this.f3277$t = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer numA0r;
        int iA01;
        switch (this.f3277$t) {
            case 0:
                return C24750yX.A00(((C57120Sen) obj2).A00, ((C57120Sen) obj).A00);
            case 1:
                return C24750yX.A00(((TZO) ((U7O) obj)).A01, ((TZO) ((U7O) obj2)).A01);
            case 2:
                C58734Tbl c58734Tbl = (C58734Tbl) obj;
                C58734Tbl c58734Tbl2 = (C58734Tbl) obj2;
                int iA00 = C24750yX.A00(c58734Tbl.A00, c58734Tbl2.A00);
                return iA00 == 0 ? C24750yX.A00(c58734Tbl.hashCode(), c58734Tbl2.hashCode()) : iA00;
            case 3:
                C56445S6u c56445S6u = ((C58734Tbl) obj).A0Y.A06;
                float f = c56445S6u.A02;
                C56445S6u c56445S6u2 = ((C58734Tbl) obj2).A0Y.A06;
                float f2 = c56445S6u2.A02;
                return f == f2 ? C24750yX.A00(c56445S6u.A03, c56445S6u2.A03) : Float.compare(f, f2);
            case 4:
            case 5:
                numA0r = Integer.valueOf(((TSL) obj).A01);
                iA01 = ((TSL) obj2).A01;
                break;
            case 6:
                C03R c03r = (C03R) obj;
                C03R c03r2 = (C03R) obj2;
                return (AbstractC22356AkH.A04(c03r) - AbstractC22357AkI.A04(c03r)) - (AbstractC22356AkH.A04(c03r2) - AbstractC22357AkI.A04(c03r2));
            case 7:
                numA0r = Integer.valueOf(((UBS) obj).B8T().BCV());
                iA01 = ((UBS) obj2).B8T().BCV();
                break;
            case 8:
                return C06B.A00((Integer) ((C03R) obj).second, (Integer) ((C03R) obj2).second);
            case 9:
                C79S c79s = (C79S) obj;
                C79S c79s2 = (C79S) obj2;
                int i = c79s.A00;
                int i2 = c79s2.A00;
                if (i > i2) {
                    return -1;
                }
                if (i < i2) {
                    return 1;
                }
                return Integer.valueOf(c79s.hashCode()).compareTo(Integer.valueOf(c79s2.hashCode()));
            case 10:
                numA0r = ECH.A0r((Number) obj2);
                iA01 = AnonymousClass001.A01(obj);
                break;
            default:
                return 0;
        }
        return C06B.A00(numA0r, Integer.valueOf(iA01));
    }
}

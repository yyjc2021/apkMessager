package p000X;

import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class BT5 extends C0JW {

    /* renamed from: $t */
    public final int f1100$t;
    public boolean A00;
    public boolean A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BT5(int i) {
        this();
        this.f1100$t = i;
        if (i != 0) {
        } else {
            this(15, false);
        }
    }

    public boolean equals(Object obj) {
        switch (this.f1100$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BT5)) {
                    return false;
                }
                BT5 bt5 = (BT5) obj;
                return bt5.f1100$t == 0 && C24750yX.areEqual(this.A02, bt5.A02) && C24750yX.areEqual(this.A03, bt5.A03) && this.A01 == bt5.A01 && this.A00 == bt5.A00;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BT5)) {
                    return false;
                }
                BT5 bt52 = (BT5) obj;
                return bt52.f1100$t == 1 && this.A00 == bt52.A00 && this.A03 == bt52.A03 && this.A01 == bt52.A01 && C24750yX.areEqual(this.A02, bt52.A02);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA01;
        int iHashCode;
        switch (this.f1100$t) {
            case 0:
                iA01 = AbstractC56782gY.A01(AnonymousClass002.A03(this.A03, C18N.A06(this.A02)), this.A01);
                iHashCode = AbstractC56782gY.A02(this.A00);
                break;
            case 1:
                int iA06 = AbstractC93734aB.A06(this.A00);
                int iA012 = AnonymousClass001.A01(this.A03);
                iA01 = AbstractC56782gY.A01(AbstractC93754aD.A05(1 != iA012 ? "DEFAULT" : "SEMI_CIRCLE", iA012, iA06), this.A01);
                iHashCode = this.A02.hashCode();
                break;
            default:
                return super.hashCode();
        }
        return iA01 + iHashCode;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BT5(int i, boolean z) {
        this((List) C17700kr.A00, (Map) C05A.A0E(), (i & 4) != 0 ? false : z, false);
        this.f1100$t = 0;
    }

    public BT5(AbstractC51872Rq abstractC51872Rq, Integer num, boolean z, boolean z2) {
        this.f1100$t = 1;
        C24750yX.A0G(num, 2);
        this.A00 = z;
        this.A03 = num;
        this.A01 = z2;
        this.A02 = abstractC51872Rq;
    }

    public BT5(List list, Map map, boolean z, boolean z2) {
        this.f1100$t = 0;
        this.A02 = map;
        this.A03 = list;
        this.A01 = z;
        this.A00 = z2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BT5() {
        this((AbstractC51872Rq) new C123295rH(new AbstractC51872Rq[0]), C0RG.A00, true, false);
        this.f1100$t = 1;
    }
}

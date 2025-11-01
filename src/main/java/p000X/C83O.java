package p000X;

import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.83O, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C83O extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public C83O() {
        super("EvenWidthAutoStackLayout");
    }

    public static C83P A05(C41681s6 c41681s6) {
        return new C83P(c41681s6, new C83O());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C1GB c1gb;
        List<C1GB> listReverse = this.A04;
        int i3 = this.A01;
        int i4 = this.A00;
        int i5 = this.A03;
        int i6 = this.A02;
        boolean z = this.A05;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(listReverse, 3);
        int[] iArrA00 = C83Q.A00(c41681s6, listReverse);
        int size = View.MeasureSpec.getSize(i);
        int size2 = listReverse.size();
        int iFloor = (int) Math.floor(((size - (i3 * 2)) - ((size2 - 1) * i4)) / size2);
        int length = iArrA00.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                C2GK c2gkA05 = C2GI.A05(c41681s6);
                c2gkA05.A0q(100.0f);
                c2gkA05.A01.A00 = i4;
                c2gkA05.A20(AnonymousClass277.HORIZONTAL, i3);
                c2gkA05.A20(AnonymousClass277.VERTICAL, i5);
                for (C1GB c1gb2 : listReverse) {
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A01.A0q((1.0f / listReverse.size()) * 100.0f);
                    anonymousClass273A01.A2P(c1gb2);
                    c2gkA05.A2P(anonymousClass273A01.A00);
                }
                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                    c2gkA05.A0D();
                }
                c1gb = c2gkA05.A01;
            } else if (iArrA00[i7] > iFloor) {
                if (z) {
                    listReverse = ImmutableList.copyOf((Collection) listReverse).reverse();
                }
                C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s6);
                c22790ArhA05.A0T();
                c22790ArhA05.A01.A00 = i6;
                c22790ArhA05.A20(AnonymousClass277.HORIZONTAL, i3);
                c22790ArhA05.A20(AnonymousClass277.VERTICAL, i5);
                for (C1GB c1gb3 : listReverse) {
                    AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                    anonymousClass273A00.A0K();
                    anonymousClass273A00.A2P(c1gb3);
                    c22790ArhA05.A2Q(anonymousClass273A00.A00);
                }
                c22790ArhA05.A0D();
                c1gb = c22790ArhA05.A01;
            } else {
                i7++;
            }
        }
        C24750yX.A0C(c1gb);
        return c1gb;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A04, Boolean.valueOf(this.A05), Integer.valueOf(this.A02), Integer.valueOf(this.A03)};
    }
}

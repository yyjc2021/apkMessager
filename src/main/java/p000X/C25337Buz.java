package p000X;

import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Buz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25337Buz extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A03;

    public C25337Buz() {
        super("MigNuxButtonLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C1GB c1gb = this.A01;
        C1GB c1gb2 = this.A03;
        C1GB c1gb3 = this.A02;
        int i3 = this.A00;
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) c1gb, (Object) c1gb2, (Object) c1gb3);
        int[] iArrA00 = C83Q.A00(c41681s6, immutableListM413of);
        int size = View.MeasureSpec.getSize(i);
        int size2 = immutableListM413of.size();
        int iFloor = (int) Math.floor((size - ((size2 - 1) * i3)) / size2);
        for (int i4 : iArrA00) {
            if (i4 > iFloor) {
                C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s6);
                c22790ArhA05.A0T();
                c22790ArhA05.A01.A00 = 0;
                c22790ArhA05.A20(AnonymousClass277.HORIZONTAL, 0);
                c22790ArhA05.A20(AnonymousClass277.VERTICAL, 0);
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A0K();
                c22790ArhA05.A2Q(AbstractC22352AkD.A0S(c1gb, anonymousClass273A01));
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A012.A0K();
                return C22790Arh.A06(AbstractC22352AkD.A0S(c1gb2, anonymousClass273A012), c22790ArhA05);
            }
        }
        C2GK c2gkA05 = C2GI.A05(c41681s6);
        c2gkA05.A0T();
        c2gkA05.A01.A00 = i3;
        c2gkA05.A20(AnonymousClass277.HORIZONTAL, 0);
        c2gkA05.A20(AnonymousClass277.VERTICAL, 0);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A013.A0q(50.0f);
        c2gkA05.A2P(AbstractC22352AkD.A0S(c1gb3, anonymousClass273A013));
        AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A014.A0q(50.0f);
        c2gkA05.A2P(AbstractC22352AkD.A0S(c1gb, anonymousClass273A014));
        c2gkA05.A0D();
        return c2gkA05.A01;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), 0, this.A01, this.A02, this.A03, 0, 0};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25337Buz c25337Buz = (C25337Buz) super.makeShallowCopy();
        c25337Buz.A01 = AbstractC22356AkH.A0L(c25337Buz.A01);
        c25337Buz.A02 = AbstractC22356AkH.A0L(c25337Buz.A02);
        C1GB c1gb = c25337Buz.A03;
        c25337Buz.A03 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c25337Buz;
    }
}

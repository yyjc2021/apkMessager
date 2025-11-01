package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class IUO extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC39793Iv0 A02;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;
    public static final EnumC39793Iv0 A06 = EnumC39793Iv0.A02;
    public static final CallerContext A05 = CallerContext.A0B("GeoCardSpec");

    public IUO() {
        super("GeoCard");
        this.A00 = -1;
        this.A02 = A06;
        this.A04 = true;
        this.A01 = -1;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A08(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AbstractC93754aD.A1K(c41681s6, this.A02);
        C24750yX.A0C(AbstractC165607oQ.A09(c41681s6));
        AbstractC40582JJy.A01.A00();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, Integer.valueOf(this.A00), this.A03, this.A02, Boolean.valueOf(this.A04), Integer.valueOf(this.A01)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        IUO iuo = (IUO) super.makeShallowCopy();
        iuo.A03 = AbstractC93754aD.A0R(iuo.A03);
        return iuo;
    }
}

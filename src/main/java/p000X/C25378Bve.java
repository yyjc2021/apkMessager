package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

@Deprecated
/* renamed from: X.Bve, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25378Bve extends AbstractC63432tz {
    public static final CallerContext A02 = CallerContext.A0B("MigSegmentedControlNetworkImageTabComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    public C25378Bve() {
        super("MigSegmentedControlNetworkImageTabComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A01;
        CharSequence charSequence = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C53E c53eA06 = C53C.A06(c41681s6);
        AbstractC165617oR.A18(c53eA06, AbstractC165627oS.A0Q());
        c53eA06.A2T(A02);
        c53eA06.A2L(charSequence);
        c53eA06.A0a(28.0f);
        AbstractC165617oR.A1C(c53eA06, EnumC45451zD.A09);
        if (str != null) {
            AbstractC22361AkM.A12(C0C4.A04(str), c53eA06);
        }
        C53C c53cA0F = AbstractC22352AkD.A0F(c53eA06);
        C24750yX.A0F(c53cA0F);
        return c53cA0F;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}

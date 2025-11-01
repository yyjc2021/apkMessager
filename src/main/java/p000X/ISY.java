package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class ISY extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39922Ix5 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C41716JmM A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC39848Ivt A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39842Ivn A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39843Ivo A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public ISY() {
        super("GeoPrivateTextComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A08(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence = this.A05;
        C41716JmM c41716JmM = this.A01;
        EnumC39843Ivo enumC39843Ivo = this.A04;
        EnumC39842Ivn enumC39842Ivn = this.A03;
        EnumC39922Ix5 enumC39922Ix5 = this.A00;
        c41681s6.A0L(AbstractC38279IEo.class);
        AbstractC22363AkO.A1U(charSequence, c41716JmM, enumC39843Ivo, enumC39842Ivn);
        C24750yX.A0G(enumC39922Ix5, 5);
        C40837JUo c40837JUo = AbstractC40582JJy.A01;
        AbstractC165607oQ.A1O(c41681s6);
        AbstractC40582JJy.A04.getValue();
        throw AnonymousClass001.A0R("getTextSizeAttrs");
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A00, this.A02, Boolean.valueOf(this.A06), C18N.A0g(), this.A05, this.A03, this.A01, this.A04};
    }
}

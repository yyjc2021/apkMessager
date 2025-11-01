package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.ISb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38609ISb extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CallerContext A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC84623wX A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39831Ivc A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39831Ivc A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    public C38609ISb() {
        super("GeoPrivateMediaItemComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A08(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A01;
        CallerContext callerContext = this.A02;
        String str = this.A06;
        InterfaceC84623wX interfaceC84623wX = this.A03;
        c41681s6.A0L(AbstractC38279IEo.class);
        C18Q.A0W(fbUserSession, callerContext, str);
        C24750yX.A0G(interfaceC84623wX, 12);
        C40837JUo c40837JUo = AbstractC40582JJy.A01;
        AbstractC165607oQ.A1O(c41681s6);
        AbstractC40582JJy.A04.getValue();
        throw AnonymousClass001.A0R("getStaticBackgroundAttrs");
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, null, this.A02, this.A01, null, null, this.A04, null, AbstractC22355AkG.A0o(), C18N.A0g(), null, this.A06, Integer.valueOf(this.A00), this.A05, null, this.A03, this.A07, null};
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class ISB extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    public ISB() {
        super("QuicksilverCloseButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -513663253) {
            C48412N3v c48412N3v = (C48412N3v) C272118f.A01(132789);
            if (c48412N3v.A00() != null) {
                c48412N3v.A06();
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        return new C24961BoE(this.A00, SY2.ADS, c41681s6.A0E(ISB.class, "QuicksilverCloseButtonComponent", -513663253), c41681s6.A0C.getString(2132023017));
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}

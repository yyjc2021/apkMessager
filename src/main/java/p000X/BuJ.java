package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class BuJ extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    @Deprecated
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    @Deprecated
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29V A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29V A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29T A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29T A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A09;

    public BuJ() {
        super("MigSectionHeaderTextColumn");
        this.A00 = 2;
        this.A01 = 1;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A02;
        CharSequence charSequence = this.A09;
        C29T c29t = this.A06;
        C29V c29v = this.A04;
        C29T c29t2 = this.A05;
        C29V c29v2 = this.A03;
        MigColorScheme migColorScheme = this.A07;
        CharSequence charSequence2 = this.A08;
        int i = this.A01;
        int i2 = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        AbstractC22363AkO.A1V(charSequence, c29t, c29v, c29t2, c29v2);
        C24750yX.A0G(migColorScheme, 7);
        if (i <= 0) {
            throw AnonymousClass001.A0L("Title max lines must be larger than 0");
        }
        if (i2 <= 0) {
            throw AnonymousClass001.A0L("Subtitle max lines must be larger than 0");
        }
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0K();
        c26uA00.A0G();
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, charSequence, false);
        c2heA0i.A2o(c29t);
        c2heA0i.A2n(c29v);
        c2heA0i.A2p(migColorScheme);
        c2heA0i.A2g(i);
        c2heA0i.A2D(zA0Q);
        c26uA00.A2O(c2heA0i);
        if (charSequence2 != null && charSequence2.length() != 0) {
            C2HE c2heA0i2 = AbstractC22359AkK.A0i(c41681s6, charSequence2, false);
            c2heA0i2.A2o(c29t2);
            c2heA0i2.A2n(c29v2);
            c2heA0i2.A2p(migColorScheme);
            c2heA0i2.A2g(i2);
            c26uA00.A2O(c2heA0i2);
        }
        C26T c26t = c26uA00.A00;
        C24750yX.A0C(c26t);
        return c26t;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A02, this.A08, Integer.valueOf(this.A00), this.A03, this.A05, this.A09, Integer.valueOf(this.A01), this.A04, this.A06};
    }
}

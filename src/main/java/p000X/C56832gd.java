package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

@Deprecated
/* renamed from: X.2gd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56832gd extends AbstractC63432tz {
    public static final CallerContext A0C = CallerContext.A0B("MigFacepileSpec");

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C56812gb A08;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C56832gd() {
        super("MigFacepile");
        this.A00 = -1;
        this.A01 = 0;
        this.A02 = 3;
        this.A0A = false;
        this.A03 = -1;
        this.A04 = -1;
        this.A05 = -1;
        this.A0B = false;
    }

    public static C56842ge A05(C41681s6 c41681s6) {
        return new C56842ge(c41681s6, new C56832gd());
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A09, this.A07, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A06, Integer.valueOf(this.A02), Boolean.valueOf(this.A0A), Integer.valueOf(this.A03), Integer.valueOf(this.A04), Integer.valueOf(this.A05), Boolean.valueOf(this.A0B), this.A08};
    }
}

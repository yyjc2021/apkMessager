package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

@Deprecated
/* renamed from: X.2gf */
/* loaded from: classes2.dex */
public final class C56852gf extends AbstractC63432tz {
    public static final CallerContext A0F = CallerContext.A0B("MigUriProfileSpec");
    public static final EnumC53302Zg A0G;
    public static final EnumC53302Zg A0H;
    public static final EnumC53342Zk A0I;
    public static final EnumC53342Zk A0J;
    public static final ImmutableList A0K;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CallerContext A01;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C53292Zf A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53302Zg A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53302Zg A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53342Zk A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53342Zk A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = TraceFieldType.Uri)
    public List A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    static {
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        A0I = enumC53342Zk;
        A0J = enumC53342Zk;
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        A0H = enumC53302Zg;
        A0G = enumC53302Zg;
        A0K = ImmutableList.m410of();
    }

    public C56852gf() {
        super("MigUriProfile");
        this.A06 = A0I;
        this.A09 = A0K;
        this.A04 = A0H;
        this.A00 = 0;
        this.A07 = A0J;
        this.A05 = A0G;
        this.A0D = Collections.emptyList();
    }

    public static C57392hg A05(C41681s6 c41681s6) {
        return new C57392hg(c41681s6, new C56852gf());
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A0B, this.A08, this.A0A, this.A09, Boolean.valueOf(this.A0E), C18N.A0g(), this.A01, this.A03, this.A02, this.A04, this.A0C, Integer.valueOf(this.A00), this.A07, this.A05, this.A0D};
    }
}

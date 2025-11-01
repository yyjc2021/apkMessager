package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bv8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25346Bv8 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A04;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A05;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27772D3i A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27644CzF A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CXl A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A0B;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0J;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0K;

    public C25346Bv8() {
        super("ThemeCustomizationPickerComponent");
        this.A0E = false;
        this.A0F = false;
        this.A0I = false;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C25594Bz8 c25594Bz8;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == -143478346) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            CYO cyo = ((C27062CoD) obj).A00;
            C25346Bv8 c25346Bv8 = (C25346Bv8) c4aq;
            ThreadThemeInfo threadThemeInfo = c25346Bv8.A0B;
            CXl cXl = c25346Bv8.A0A;
            Drawable drawable = c25346Bv8.A00;
            Drawable drawable2 = c25346Bv8.A02;
            ImmutableList immutableList = c25346Bv8.A0C;
            C27772D3i c27772D3i = c25346Bv8.A07;
            ThreadKey threadKey = c25346Bv8.A08;
            boolean z = c25346Bv8.A0G;
            boolean z2 = c25346Bv8.A0H;
            boolean z3 = c25346Bv8.A0J;
            C27644CzF c27644CzF = c25346Bv8.A09;
            boolean z4 = c25346Bv8.A0K;
            String str = c25346Bv8.A0D;
            boolean z5 = c25346Bv8.A0F;
            boolean z6 = c25346Bv8.A0I;
            boolean z7 = c25346Bv8.A0E;
            C24750yX.A0G(c41681s6, 0);
            AbstractC22363AkO.A1V(cXl, drawable, drawable2, immutableList, c27772D3i);
            C24750yX.A0G(cyo, 17);
            int i2 = cyo.A00;
            if (z2) {
                AbstractC22352AkD.A1I(c41681s6);
                C25597BzB c25597BzB = new C25597BzB();
                c25597BzB.A04 = threadThemeInfo;
                c25597BzB.A05 = immutableList;
                c25597BzB.A03 = cXl;
                c25597BzB.A00 = c27772D3i;
                c25597BzB.A01 = threadKey;
                c25597BzB.A02 = c27644CzF;
                c25597BzB.A09 = z;
                c25597BzB.A0B = z3;
                c25597BzB.A0C = z4;
                c25597BzB.A08 = z5;
                c25597BzB.A0A = z6;
                c25597BzB.A06 = str;
                c25597BzB.A07 = z7;
                c25594Bz8 = c25597BzB;
            } else {
                AbstractC22352AkD.A1I(c41681s6);
                C25594Bz8 c25594Bz82 = new C25594Bz8();
                c25594Bz82.A07 = threadThemeInfo;
                c25594Bz82.A06 = cyo;
                c25594Bz82.A01 = drawable;
                c25594Bz82.A02 = drawable2;
                c25594Bz82.A08 = immutableList;
                c25594Bz82.A05 = cXl;
                c25594Bz82.A03 = c27772D3i;
                c25594Bz82.A00 = cyo.A02;
                c25594Bz82.A04 = threadKey;
                c25594Bz8 = c25594Bz82;
            }
            return new C24962BoF(c25594Bz8, i2, cyo.A02, false);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A04;
        Drawable drawable = this.A01;
        C1GB c1gb2 = this.A06;
        C1GB c1gb3 = this.A05;
        boolean z = this.A0H;
        boolean z2 = this.A0E;
        C18Q.A0J(0, c41681s6, c1gb, drawable, c1gb2);
        C24750yX.A0G(c1gb3, 5);
        C195309Jd c195309JdA05 = C196889Ph.A05(c41681s6);
        c195309JdA05.A2P(c1gb);
        c195309JdA05.A01.A02 = drawable;
        c195309JdA05.A02.set(2);
        c195309JdA05.A01.A07 = c41681s6.A0D(C25346Bv8.class, "ThemeCustomizationPickerComponent", -143478346);
        c195309JdA05.A2Q(c1gb2);
        c195309JdA05.A01.A05 = c1gb3.makeShallowCopy();
        c195309JdA05.A02.set(1);
        C196889Ph c196889Ph = c195309JdA05.A01;
        c196889Ph.A09 = z;
        c196889Ph.A08 = z2;
        if (z) {
            c196889Ph.A01 = C01882._name_removed__res_0x7f1900ad;
        }
        C196889Ph c196889PhA2N = c195309JdA05.A2N();
        C24750yX.A0C(c196889PhA2N);
        return c196889PhA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0D, this.A04, this.A0B, this.A09, this.A03, Boolean.valueOf(this.A0E), Boolean.valueOf(this.A0F), Boolean.valueOf(this.A0G), Boolean.valueOf(this.A0H), Boolean.valueOf(this.A0I), Boolean.valueOf(this.A0J), Boolean.valueOf(this.A0K), this.A00, this.A05, this.A01, this.A02, this.A07, this.A0A, this.A0C, this.A08, this.A06};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25346Bv8 c25346Bv8 = (C25346Bv8) super.makeShallowCopy();
        c25346Bv8.A04 = AbstractC22356AkH.A0L(c25346Bv8.A04);
        c25346Bv8.A05 = AbstractC22356AkH.A0L(c25346Bv8.A05);
        C1GB c1gb = c25346Bv8.A06;
        c25346Bv8.A06 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c25346Bv8;
    }
}

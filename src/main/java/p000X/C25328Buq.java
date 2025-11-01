package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Buq */
/* loaded from: classes6.dex */
public final class C25328Buq extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A02;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    public C25328Buq() {
        super("GlyphButtonTouchExpansionWrapper");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A01;
        int i2 = this.A00;
        C1GB c1gb = this.A03;
        Drawable drawable = this.A02;
        String str = this.A06;
        CharSequence charSequence = this.A05;
        C89744Gn c89744Gn = this.A04;
        if (i2 <= 0) {
            C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb, c41681s6);
            c2goA0e.A28(str);
            c2goA0e.A1Q(drawable);
            c2goA0e.A1a(c89744Gn);
            c2goA0e.A2L(charSequence);
            return c2goA0e.A2N();
        }
        int i3 = i + i2;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0G();
        anonymousClass273A012.A1Q(drawable);
        anonymousClass273A012.A0R();
        anonymousClass273A012.A1J(i3);
        anonymousClass273A012.A19(i3);
        anonymousClass273A012.A22(AnonymousClass277.LEFT, -(i3 / 4));
        anonymousClass273A012.A28(str);
        anonymousClass273A012.A2L(charSequence);
        anonymousClass273A012.A1a(c89744Gn);
        AbstractC22352AkD.A1K(anonymousClass273A012, anonymousClass273A01);
        return AbstractC22352AkD.A0S(c1gb, anonymousClass273A01);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A02, this.A04, this.A05, this.A03, Integer.valueOf(this.A00), Integer.valueOf(this.A01)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25328Buq c25328Buq = (C25328Buq) super.makeShallowCopy();
        c25328Buq.A03 = AbstractC93754aD.A0R(c25328Buq.A03);
        return c25328Buq;
    }
}

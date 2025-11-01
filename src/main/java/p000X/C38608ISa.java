package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.ISa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38608ISa extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A04;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A05;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A06;

    public C38608ISa() {
        super("SnippetBadge");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass277 anonymousClass277;
        C4KA c4ka;
        C1GB c1gb = this.A05;
        int i = this.A03;
        Drawable drawable = this.A04;
        int i2 = this.A02;
        float f = this.A01;
        float f2 = this.A00;
        C1GB c1gb2 = this.A06;
        C24750yX.A0G(c41681s6, 0);
        if (i == 0) {
            C4KA c4kaA00 = AbstractC474926y.A00(c41681s6);
            anonymousClass277 = AnonymousClass277.END;
            c4ka = c4kaA00;
        } else if (i == 1) {
            C4KA c4kaA002 = C26D.A00(c41681s6);
            anonymousClass277 = AnonymousClass277.BOTTOM;
            c4ka = c4kaA002;
        } else if (i == 2) {
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A00.A05 = true;
            anonymousClass277 = AnonymousClass277.START;
            c4ka = anonymousClass273A00;
        } else if (i == 3) {
            C26u c26uA00 = C26D.A00(c41681s6);
            c26uA00.A00.A05 = true;
            anonymousClass277 = AnonymousClass277.TOP;
            c4ka = c26uA00;
        }
        c4ka.A2Q(C28u.FLEX_START);
        c4ka.A2S(EnumC49622Gn.CENTER);
        c4ka.A2R(C28u.CENTER);
        if (i == 2 && c1gb2 != null) {
            c4ka.A2P(c1gb2);
        }
        if (drawable != null) {
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c41681s6, 0);
            c49312FhA0g.A20(anonymousClass277, i2);
            if (f != -1.0f) {
                c49312FhA0g.A0p(f);
            }
            if (f2 != -1.0f) {
                c49312FhA0g.A0a(f2);
            }
            c4ka.A2P(c49312FhA0g.A2N());
        }
        c4ka.A2P(c1gb);
        C1GB c1gbA2N = c4ka.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, Float.valueOf(this.A00), Integer.valueOf(this.A02), Float.valueOf(this.A01), Integer.valueOf(this.A03), this.A05, this.A06};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C38608ISa c38608ISa = (C38608ISa) super.makeShallowCopy();
        c38608ISa.A05 = AbstractC22356AkH.A0L(c38608ISa.A05);
        C1GB c1gb = c38608ISa.A06;
        c38608ISa.A06 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c38608ISa;
    }
}

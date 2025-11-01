package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Py, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197059Py extends AbstractC63432tz {
    public static final CallerContext A07 = CallerContext.A0B("NameBadgeSpec");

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

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    public C197059Py() {
        super("NameBadge");
    }

    public static C9J6 A05(C41681s6 c41681s6) {
        C197059Py c197059Py = new C197059Py();
        C9J6 c9j6 = new C9J6(c197059Py, c41681s6, 0, 0);
        c9j6.A03 = new String[]{"text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c9j6.A02 = bitSetA1D;
        c9j6.A01 = c197059Py;
        c9j6.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9j6;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass273 anonymousClass273A00;
        AnonymousClass277 anonymousClass277;
        C1GB c1gb = this.A05;
        int i = this.A03;
        Drawable drawable = this.A04;
        int i2 = this.A02;
        float f = this.A01;
        float f2 = this.A00;
        String str = this.A06;
        C24750yX.A0G(c41681s6, 0);
        if (i != 0) {
            anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A00.A05 = true;
            anonymousClass277 = AnonymousClass277.START;
        } else {
            anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass277 = AnonymousClass277.END;
        }
        anonymousClass273A00.A0L();
        anonymousClass273A00.A2Q(C28u.FLEX_START);
        anonymousClass273A00.A2S(EnumC49622Gn.CENTER);
        anonymousClass273A00.A2R(C28u.CENTER);
        if (drawable != null) {
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c41681s6, 0);
            c49312FhA0g.A20(anonymousClass277, i2);
            c49312FhA0g.A2L(str);
            if (f != -1.0f) {
                c49312FhA0g.A0p(f);
            }
            if (f2 != -1.0f) {
                c49312FhA0g.A0a(f2);
            }
            anonymousClass273A00.A2P(c49312FhA0g.A2N());
        }
        anonymousClass273A00.A2P(c1gb);
        C1GB c1gbA2N = anonymousClass273A00.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A06, this.A04, Float.valueOf(this.A00), Integer.valueOf(this.A02), null, Float.valueOf(this.A01), Integer.valueOf(this.A03), this.A05};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C197059Py c197059Py = (C197059Py) super.makeShallowCopy();
        c197059Py.A05 = AbstractC93754aD.A0R(c197059Py.A05);
        return c197059Py;
    }
}

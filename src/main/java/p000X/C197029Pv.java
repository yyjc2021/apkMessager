package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pv */
/* loaded from: classes5.dex */
public final class C197029Pv extends AbstractC63432tz {
    public static final EnumC49622Gn A04 = EnumC49622Gn.CENTER;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC49622Gn A03;

    public C197029Pv() {
        super("ImageWithText");
        this.A03 = A04;
    }

    public static C195059Ic A05(C41681s6 c41681s6, int i) {
        C197029Pv c197029Pv = new C197029Pv();
        C195059Ic c195059Ic = new C195059Ic(c197029Pv, c41681s6, 0, i);
        c195059Ic.A03 = new String[]{"text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c195059Ic.A02 = bitSetA1D;
        c195059Ic.A00 = c197029Pv;
        c195059Ic.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195059Ic;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A02;
        EnumC49622Gn enumC49622Gn = this.A03;
        Drawable drawable = this.A01;
        int i = this.A00;
        C18O.A1L(c41681s6, 0, enumC49622Gn);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
        anonymousClass273A00.A0L();
        anonymousClass273A00.A2Q(C28u.FLEX_START);
        anonymousClass273A00.A2S(enumC49622Gn);
        anonymousClass273A00.A2R(C28u.CENTER);
        if (drawable != null) {
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c41681s6, 0);
            c49312FhA0g.A0L();
            c49312FhA0g.A20(anonymousClass277, i);
            anonymousClass273A00.A2O(c49312FhA0g);
        }
        anonymousClass273A00.A2P(c1gb);
        C1GB c1gbA2N = anonymousClass273A00.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, Integer.valueOf(this.A00), this.A03, AbstractC93734aB.A10(), this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C197029Pv c197029Pv = (C197029Pv) super.makeShallowCopy();
        c197029Pv.A02 = AbstractC93754aD.A0R(c197029Pv.A02);
        return c197029Pv;
    }
}

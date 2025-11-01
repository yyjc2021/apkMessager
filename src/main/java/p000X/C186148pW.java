package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.8pW */
/* loaded from: classes5.dex */
public final class C186148pW extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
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
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CallerContext A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A08;

    public C186148pW() {
        super("ProfilePhoto");
    }

    public static C186158pX A05(C41681s6 c41681s6) {
        C186148pW c186148pW = new C186148pW();
        C186158pX c186158pX = new C186158pX(c186148pW, c41681s6, 0, 0);
        c186158pX.A03 = new String[]{"callerContext", "url"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c186158pX.A02 = bitSetA1D;
        c186158pX.A00 = c186148pW;
        c186158pX.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c186158pX;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C127185yz c127185yz;
        String str = this.A08;
        CallerContext callerContext = this.A07;
        int i = this.A05;
        int i2 = this.A03;
        Drawable drawable = this.A06;
        int i3 = this.A00;
        int i4 = this.A02;
        int i5 = this.A01;
        int i6 = this.A04;
        C24750yX.A0G(c41681s6, 0);
        if (i2 == i / 2) {
            c127185yz = new C127185yz();
            c127185yz.A05 = true;
        } else {
            if (i2 <= 0) {
                c127185yz = null;
                C53V c53vA01 = AbstractC1282962h.A01(c127185yz, false);
                JZA jzaA00 = AbstractC1282962h.A00(c127185yz);
                C53G c53gA0E = AbstractC165607oQ.A0E();
                ((HTF) c53gA0E).A05 = c53vA01;
                ((HTF) c53gA0E).A04 = jzaA00;
                c53gA0E.A01(null);
                ((HTF) c53gA0E).A07 = C8AF.A00(i6);
                c53gA0E.A07(drawable);
                c53gA0E.A0M = true;
                Uri uriA04 = str != null ? C0C4.A04(str) : null;
                C53E c53eA06 = C53C.A06(c41681s6);
                c53eA06.A2P(uriA04);
                c53eA06.A2T(callerContext);
                AbstractC165617oR.A18(c53eA06, c53gA0E);
                c53eA06.A2Q(null);
                c53eA06.A1J(i);
                c53eA06.A19(i);
                c53eA06.A2A(AbstractC22351AkC.A00(693));
                return AbstractC165617oR.A0E(c53eA06);
            }
            float f = i2;
            c127185yz = new C127185yz();
            c127185yz.A00(f);
        }
        c127185yz.A06 = false;
        c127185yz.A02(i4, i3);
        float f2 = i5;
        C0CO.A05(f2 >= 0.0f, AbstractC36434HSp.A00(420));
        c127185yz.A01 = f2;
        C53V c53vA012 = AbstractC1282962h.A01(c127185yz, false);
        JZA jzaA002 = AbstractC1282962h.A00(c127185yz);
        C53G c53gA0E2 = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E2).A05 = c53vA012;
        ((HTF) c53gA0E2).A04 = jzaA002;
        c53gA0E2.A01(null);
        ((HTF) c53gA0E2).A07 = C8AF.A00(i6);
        c53gA0E2.A07(drawable);
        c53gA0E2.A0M = true;
        if (str != null) {
        }
        C53E c53eA062 = C53C.A06(c41681s6);
        c53eA062.A2P(uriA04);
        c53eA062.A2T(callerContext);
        AbstractC165617oR.A18(c53eA062, c53gA0E2);
        c53eA062.A2Q(null);
        c53eA062.A1J(i);
        c53eA062.A19(i);
        c53eA062.A2A(AbstractC22351AkC.A00(693));
        return AbstractC165617oR.A0E(c53eA062);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A07, null, Integer.valueOf(this.A03), null, false, Integer.valueOf(this.A04), this.A06, 0, null, null, false, Integer.valueOf(this.A05), this.A08};
    }
}

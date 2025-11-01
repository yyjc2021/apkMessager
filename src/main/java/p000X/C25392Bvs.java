package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bvs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25392Bvs extends AbstractC63432tz {
    public static final CallerContext A05 = CallerContext.A0B("QuicksilverStartScreenLoadingSpec");

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C25392Bvs() {
        super("QuicksilverStartScreenLoading");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C2HE c2heA00;
        String str = this.A01;
        float f = this.A00;
        String str2 = this.A02;
        String str3 = this.A03;
        boolean z = this.A04;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, str);
        Context contextA00 = C41681s6.A00(c41681s6);
        C27801Bb c27801Bb = new C27801Bb(contextA00, 115095);
        C2HE c2heA002 = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2V();
        c26uA01.A2U();
        Resources resources = contextA00.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f19000d);
        int i = C01882._name_removed__res_0x7f190044;
        if (z) {
            i = C01882._name_removed__res_0x7f19000f;
        }
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(i);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2V();
        c26uA012.A2U();
        C53E c53eA06 = C53C.A06(c41681s6);
        AbstractC22358AkJ.A19(c53eA06, AbstractC165607oQ.A0E(), C53V.A05);
        c53eA06.A2T(A05);
        AbstractC22354AkF.A1G(c53eA06, str);
        c53eA06.A1J(dimensionPixelOffset2);
        c53eA06.A19(dimensionPixelOffset2);
        c26uA012.A2O(c53eA06);
        C25338Bv0 c25338Bv0 = new C25338Bv0();
        BYW byw = new BYW(c25338Bv0, c41681s6, 0, 0);
        byw.A03 = new String[]{"backgroundStrokeColor", "color", "progress", "stroke"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        byw.A02 = bitSetA1D;
        byw.A01 = c25338Bv0;
        byw.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25338Bv0.A03 = dimensionPixelOffset;
        bitSetA1D.set(3);
        c25338Bv0.A02 = -1;
        bitSetA1D.set(zA0Q ? 1 : 0);
        c25338Bv0.A01 = z ? -16777216 : -1;
        bitSetA1D.set(0);
        c25338Bv0.A00 = f;
        bitSetA1D.set(2);
        byw.A0R();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        byw.A22(anonymousClass277, (-dimensionPixelOffset) / 2);
        int i2 = dimensionPixelOffset + dimensionPixelOffset2;
        byw.A1J(i2);
        byw.A19(i2);
        c26uA012.A2O(byw);
        c26uA012.A1z(anonymousClass277, C01882._name_removed__res_0x7f19000e);
        c26uA01.A2O(c26uA012);
        if (str2 == null) {
            c2heA00 = null;
        } else {
            c2heA00 = C27747D2i.A00(c27801Bb, c41681s6);
            c2heA00.A2q(str2);
            c2heA00.A2d();
            c2heA00.A2T();
            c2heA00.A1L(C01882._name_removed__res_0x7f190014);
        }
        c26uA01.A2O(c2heA00);
        if (str3 != null) {
            c2heA002 = C27747D2i.A00(c27801Bb, c41681s6);
            c2heA002.A2q(str3);
            c2heA002.A2o(C29T.A0E);
            c2heA002.A2n(C29V.A0A);
            c2heA002.A1L(C01882._name_removed__res_0x7f190014);
        }
        c26uA01.A2O(c2heA002);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, Boolean.valueOf(this.A04), Float.valueOf(this.A00), this.A02, this.A03};
    }
}

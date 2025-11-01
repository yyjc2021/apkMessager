package p000X;

import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.inject.FbInjector;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;

/* renamed from: X.2Zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53462Zw extends AbstractC63432tz {
    public static final int A0I = C53472Zx.A0U;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Path A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CallerContext A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C53512a1 A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53622aC A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53562a6 A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    public C53462Zw() {
        super("UserTileComponent");
        this.A04 = A0I;
    }

    public static C53482Zy A05(C41681s6 c41681s6, int i) {
        return new C53482Zy(c41681s6, new C53462Zw(), i);
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(Long.toString(0L)));
        return c45111yWA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0177  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C53602aA c53602aA;
        boolean zEquals;
        long j;
        C53512a1 c53512a1 = this.A0B;
        boolean z = this.A0G;
        int i = this.A03;
        boolean z2 = this.A0F;
        int i2 = this.A05;
        int i3 = this.A04;
        boolean z3 = this.A0H;
        Drawable drawable = this.A09;
        EnumC53562a6 enumC53562a6 = this.A0D;
        int i4 = this.A06;
        float f = this.A01;
        Typeface typeface = this.A08;
        float f2 = this.A00;
        C53622aC c53622aC = this.A0C;
        Path path = this.A07;
        int i5 = this.A02;
        String str = this.A0E;
        CallerContext callerContext = this.A0A;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(c41681s6.A0C, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552));
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (callerContext != null) {
            String strA0G = callerContext.A0G();
            if (strA0G.equals("SenderTileSpec")) {
                j = 36320601392104035L;
            } else {
                if (!strA0G.equals("MigFacepileSpec") && !strA0G.equals("MigProfileImageSpec")) {
                    if (strA0G.equals("MigSingleProfileImageSpec")) {
                        j = 36320601392300644L;
                    } else if (strA0G.equals("MigUriProfileSpec")) {
                        j = 36320601392366181L;
                    } else {
                        zEquals = strA0G.equals("GroupThreadTileComponent");
                        if (!zEquals) {
                            ((C1c5) C272118f.A01(66025)).A00();
                            AnonymousClass333 anonymousClass333A05 = C57712iE.A05(c41681s6);
                            C57712iE c57712iE = anonymousClass333A05.A01;
                            c57712iE.A09 = fbUserSessionA06;
                            BitSet bitSet = anonymousClass333A05.A02;
                            bitSet.set(0);
                            c57712iE.A0B = c53512a1;
                            bitSet.set(1);
                            c57712iE.A0F = z;
                            c57712iE.A0E = z2;
                            c57712iE.A04 = i2;
                            c57712iE.A03 = i3;
                            c57712iE.A00 = f2;
                            C53612aB c53612aB = c53622aC != null ? new C53612aB(c53622aC) : C53612aB.A0C;
                            C57712iE c57712iE2 = anonymousClass333A05.A01;
                            c57712iE2.A0C = c53612aB;
                            c57712iE2.A02 = i5;
                            c57712iE2.A06 = path;
                            c57712iE2.A08 = drawable;
                            c57712iE2.A0D = enumC53562a6;
                            c57712iE2.A05 = i4;
                            c57712iE2.A01 = f;
                            c57712iE2.A07 = typeface;
                            c57712iE2.A0A = callerContext;
                            c53602aA = anonymousClass333A05;
                            if (z) {
                                int i6 = C01882._name_removed__res_0x7f190008;
                                if (i > 0) {
                                    i6 = i;
                                }
                                anonymousClass333A05.A1P(i6);
                                anonymousClass333A05.A16(C01903.user_tile_circular_border);
                                c53602aA = anonymousClass333A05;
                            }
                        }
                    }
                }
                C53602aA c53602aA2 = new C53602aA(c41681s6, new C53592a9());
                C53592a9 c53592a9 = c53602aA2.A01;
                c53592a9.A09 = fbUserSessionA06;
                BitSet bitSet2 = c53602aA2.A02;
                bitSet2.set(0);
                c53592a9.A0A = c53512a1;
                bitSet2.set(1);
                c53592a9.A0F = z;
                c53592a9.A0E = z2;
                c53592a9.A04 = i2;
                c53592a9.A03 = i3;
                c53592a9.A0G = z3;
                c53592a9.A08 = drawable;
                c53592a9.A0C = enumC53562a6;
                c53592a9.A05 = i4;
                c53592a9.A01 = f;
                c53592a9.A07 = typeface;
                c53592a9.A00 = f2;
                c53592a9.A0B = c53622aC == null ? new C53612aB(c53622aC) : C53612aB.A0C;
                c53592a9.A02 = i5;
                c53592a9.A06 = path;
                c53602aA2.A2A("user_tile");
                c53592a9.A0D = str;
                c53602aA = c53602aA2;
                if (z) {
                    int i7 = C01882._name_removed__res_0x7f190008;
                    if (i > 0) {
                        i7 = i;
                    }
                    c53602aA2.A1P(i7);
                    c53602aA2.A16(C01903.user_tile_circular_border);
                    c53602aA = c53602aA2;
                }
            }
            zEquals = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j);
            if (!zEquals) {
                C53602aA c53602aA22 = new C53602aA(c41681s6, new C53592a9());
                C53592a9 c53592a92 = c53602aA22.A01;
                c53592a92.A09 = fbUserSessionA06;
                BitSet bitSet22 = c53602aA22.A02;
                bitSet22.set(0);
                c53592a92.A0A = c53512a1;
                bitSet22.set(1);
                c53592a92.A0F = z;
                c53592a92.A0E = z2;
                c53592a92.A04 = i2;
                c53592a92.A03 = i3;
                c53592a92.A0G = z3;
                c53592a92.A08 = drawable;
                c53592a92.A0C = enumC53562a6;
                c53592a92.A05 = i4;
                c53592a92.A01 = f;
                c53592a92.A07 = typeface;
                c53592a92.A00 = f2;
                c53592a92.A0B = c53622aC == null ? new C53612aB(c53622aC) : C53612aB.A0C;
                c53592a92.A02 = i5;
                c53592a92.A06 = path;
                c53602aA22.A2A("user_tile");
                c53592a92.A0D = str;
                c53602aA = c53602aA22;
                if (z) {
                }
            }
        }
        return c53602aA.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A0F), Integer.valueOf(this.A02), this.A0C, Integer.valueOf(this.A03), 0, Boolean.valueOf(this.A0G), this.A0E, this.A0A, this.A07, Integer.valueOf(this.A04), this.A09, null, null, this.A0B, Boolean.valueOf(this.A0H), Float.valueOf(this.A00), Integer.valueOf(this.A05), this.A0D, Integer.valueOf(this.A06), Float.valueOf(this.A01), this.A08, null, null};
    }
}

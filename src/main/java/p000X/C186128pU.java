package p000X;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.8pU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186128pU extends AbstractC63432tz {
    public static final ColorDrawable A0C = new ColorDrawable(0);
    public static final List A0D = Collections.emptyList();
    public static final List A0E = Collections.emptyList();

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
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CallerContext A07;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A08;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "faceUri")
    public List A09;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "face")
    public List A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.BOOL)
    public boolean A0B;

    public C186128pU() {
        super("Facepile");
        this.A00 = -1;
        this.A01 = Integer.MIN_VALUE;
        this.A03 = 4;
        this.A09 = A0E;
        this.A0A = A0D;
        this.A0B = true;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1828344308 && i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        boolean z;
        int size;
        AnonymousClass273 anonymousClass273A01;
        C9IZ c9iz;
        CallerContext callerContext = this.A07;
        List list = this.A0A;
        List list2 = this.A09;
        int i = this.A04;
        int i2 = this.A02;
        int i3 = this.A05;
        boolean z2 = this.A0B;
        C1GB c1gb = this.A08;
        int i4 = this.A03;
        int i5 = this.A00;
        int dimensionPixelSize = this.A01;
        int i6 = this.A06;
        C0NH c0nhA0D = C18O.A0D();
        if (i4 < 0) {
            throw AnonymousClass001.A0L("faceCount cannot be < 0");
        }
        if (list.size() > 0 && list2.size() > 0) {
            throw AnonymousClass001.A0L("only pass in faces or faceUris");
        }
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        if (dimensionPixelSize == Integer.MIN_VALUE) {
            dimensionPixelSize = resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190008);
        }
        int dimensionPixelSize2 = resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190019);
        if (list2.size() > list.size()) {
            z = true;
            size = list2.size();
        } else {
            z = false;
            size = list.size();
        }
        int iMax = Math.max(0, size);
        int i7 = (!z2 || (iMax <= i4 && 0 <= size)) ? 0 : 1;
        int iMin = Math.min(Math.min(iMax, i4) - i7, size);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A00.A05 = false;
        anonymousClass273A012.A0L();
        C28u c28u = C28u.FLEX_START;
        anonymousClass273A012.A2Q(c28u);
        if (i7 != 0) {
            if (c1gb == null) {
                C196709Op c196709Op = new C196709Op();
                c9iz = new C9IZ(c196709Op, c41681s6, 0, 0);
                c9iz.A03 = new String[]{"size"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                c9iz.A02 = bitSetA1D;
                c9iz.A00 = c196709Op;
                c9iz.A01 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c196709Op.A01 = i;
                bitSetA1D.set(0);
                c196709Op.A00 = iMax - iMin;
                c196709Op.A02 = AnonymousClass001.A1O(i2);
            } else {
                c9iz = null;
            }
            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2Q(c28u);
            anonymousClass273A01.A2V();
            anonymousClass273A01.A2U();
            anonymousClass273A01.A1Q(null);
            anonymousClass273A01.A19(i);
            anonymousClass273A01.A1H(i);
            anonymousClass273A01.A2P(c1gb);
            anonymousClass273A01.A2P(c9iz == null ? null : c9iz.A2N());
            if (i3 != 0) {
                anonymousClass273A01.A1y(AnonymousClass277.START, i3);
            }
        } else {
            anonymousClass273A01 = null;
        }
        for (int i8 = 0; i8 < iMin; i8++) {
            if (!z) {
                if (list.get(i8) != null) {
                    list.get(i8);
                    throw AnonymousClass001.A0R("url");
                }
                C09E c09eA01 = C09D.A01("facepileSpec", "Null URL for Facepile!");
                c09eA01.A00 = 1;
                c09eA01.A05 = true;
                c0nhA0D.DBH(new C09D(c09eA01));
            }
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            C1287564u c1287564u = new C1287564u(c41681s6);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
            c1287564u.A08(anonymousClass277, 0);
            c1287564u.A0A(anonymousClass277, 0);
            c1287564u.A04(i / 2);
            anonymousClass273A013.A1U(c1287564u.A01());
            C186158pX c186158pXA05 = C186148pW.A05(c41681s6);
            c186158pXA05.A2P(callerContext);
            if (!z) {
                list.get(i8);
                throw AnonymousClass001.A0R("accessibilityLabel");
            }
            c186158pXA05.A2L(null);
            c186158pXA05.A2Q(list2.get(i8).toString());
            ColorDrawable colorDrawable = A0C;
            C186148pW c186148pW = c186158pXA05.A00;
            c186148pW.A06 = colorDrawable;
            c186148pW.A05 = i;
            c186148pW.A03 = i2;
            c186148pW.A00 = i5;
            c186148pW.A02 = dimensionPixelSize;
            c186148pW.A01 = dimensionPixelSize2;
            c186158pXA05.A1R(null);
            c186158pXA05.A1a(null);
            c186158pXA05.A00.A04 = i6;
            anonymousClass273A013.A2O(c186158pXA05);
            if (i8 > 0 && i3 != 0) {
                anonymousClass273A013.A1y(AnonymousClass277.START, i3);
            }
            anonymousClass273A012.A2O(anonymousClass273A013);
        }
        if (anonymousClass273A01 != null) {
            anonymousClass273A012.A2P(anonymousClass273A01.A00);
        }
        return anonymousClass273A012.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Integer numValueOf = Integer.valueOf(this.A00);
        Integer numValueOf2 = Integer.valueOf(this.A01);
        CallerContext callerContext = this.A07;
        Integer numValueOf3 = Integer.valueOf(this.A02);
        Integer numValueOf4 = Integer.valueOf(this.A03);
        Integer numValueOf5 = Integer.valueOf(this.A04);
        Integer numValueOf6 = Integer.valueOf(this.A05);
        List list = this.A09;
        List list2 = this.A0A;
        Integer numA10 = AbstractC93734aB.A10();
        return new Object[]{numValueOf, Integer.MIN_VALUE, numValueOf2, callerContext, null, numValueOf3, numValueOf4, numValueOf5, numValueOf6, list, list2, numA10, numA10, null, null, this.A08, Integer.valueOf(this.A06), null, null, C18N.A0g(), Boolean.valueOf(this.A0B), numA10};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C186128pU c186128pU = (C186128pU) super.makeShallowCopy();
        c186128pU.A08 = AbstractC93754aD.A0R(c186128pU.A08);
        return c186128pU;
    }
}

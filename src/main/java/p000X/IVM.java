package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public final class IVM extends AbstractC63432tz {
    public static final C28u A0A;
    public static final C28u A0B;
    public static final C28u A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C28u A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C28u A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C28u A07;

    @Comparable(type = 6)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "child")
    public List A08;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "customVerticalMargin")
    public List A09;

    static {
        C28u c28u = C28u.FLEX_START;
        A0A = c28u;
        A0C = c28u;
        A0B = C28u.CENTER;
    }

    public IVM() {
        super("ImageBlockLayout");
        this.A05 = A0A;
        this.A08 = Collections.emptyList();
        this.A06 = A0B;
        this.A00 = 0;
        this.A01 = 0;
        this.A09 = null;
        this.A07 = A0C;
    }

    public static C38388IJl A05(C41681s6 c41681s6) {
        IVM ivm = new IVM();
        C38388IJl c38388IJl = new C38388IJl(ivm, c41681s6, 0, 0);
        c38388IJl.A00 = ivm;
        c38388IJl.A01 = c41681s6;
        return c38388IJl;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2GO c2goA0e;
        boolean z;
        int iA06;
        int size;
        C1GB c1gb = this.A04;
        C28u c28u = this.A07;
        int i = this.A02;
        List list = this.A08;
        C28u c28u2 = this.A06;
        int i2 = this.A00;
        int i3 = this.A01;
        List list2 = this.A09;
        C1GB c1gb2 = this.A03;
        C28u c28u3 = this.A05;
        C24750yX.A0H(c41681s6, 0, c28u);
        AbstractC93744aC.A1L(c28u2, 5, c28u3);
        C2GO c2goA0e2 = null;
        if (c1gb == null) {
            c2goA0e = null;
        } else {
            c2goA0e = AbstractC165607oQ.A0e(c1gb, c41681s6);
            c2goA0e.A1o(c28u);
            c2goA0e.A1y(AnonymousClass277.START, i2);
            c2goA0e.A1y(AnonymousClass277.VERTICAL, i3);
            c2goA0e.A0L();
            if (i > 0) {
                c2goA0e.A1J(i);
                c2goA0e.A19(i);
            }
        }
        if (list2 == null || list2.isEmpty()) {
            z = true;
            iA06 = 0;
            size = 0;
        } else {
            z = false;
            iA06 = AbstractC93754aD.A06(list2, 0);
            size = list2.size();
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0Y(1.0f);
        c26uA01.A0Z(1.0f);
        c26uA01.A1o(c28u2);
        c26uA01.A1y(AnonymousClass277.HORIZONTAL, i2);
        c26uA01.A1y(AnonymousClass277.VERTICAL, i3);
        if (list != null) {
            int size2 = list.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size2; i5++) {
                if (z) {
                    c26uA01.A2P((C1GB) list.get(i5));
                } else {
                    C2GO c2goA00 = C2GL.A00(c41681s6);
                    c2goA00.A2P((C1GB) list.get(i5));
                    c2goA00.A1y(AnonymousClass277.TOP, iA06);
                    c26uA01.A2O(c2goA00);
                    if (i4 + 1 < size) {
                        i4++;
                        iA06 = AbstractC93754aD.A06(list2, i4);
                    }
                }
            }
        }
        if (c1gb2 != null) {
            c2goA0e2 = AbstractC165607oQ.A0e(c1gb2, c41681s6);
            c2goA0e2.A1o(c28u3);
            c2goA0e2.A0L();
        }
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2O(c2goA0e);
        anonymousClass273A00.A2O(c26uA01);
        anonymousClass273A00.A2O(c2goA0e2);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, 0, this.A05, this.A08, this.A06, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A09, this.A04, Integer.valueOf(this.A02), this.A07};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        IVM ivm = (IVM) super.makeShallowCopy();
        ivm.A03 = AbstractC22356AkH.A0L(ivm.A03);
        C1GB c1gb = ivm.A04;
        ivm.A04 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return ivm;
    }
}

package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.5mr */
/* loaded from: classes4.dex */
public final class C120885mr extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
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

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4FK A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4CK A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC88834Ce A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC52182Sx A08;

    @Comparable(type = 15)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC874845h A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44603KzN A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC118555i8 A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C120855mo A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A0I;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "onScrollListener")
    public List A0J;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0K;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0L;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0M;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0N;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0O;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Q;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0R;
    public static final InterfaceC44603KzN A0T = new C2SW().ACS();
    public static final C4FK A0S = new C51992Sc();

    public C120885mr() {
        super("CollectionRecycler");
        this.A0L = true;
        this.A0M = true;
        this.A0N = true;
        this.A0O = true;
        this.A05 = A0S;
        this.A0J = Collections.emptyList();
        this.A0A = A0T;
    }

    @Override // p000X.AbstractC63432tz
    public void A0U(C41681s6 c41681s6) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C121065n9 c121065n9 = (C121065n9) anonymousClass260A0I.A00();
        C4A9 c4a9 = c121065n9.A01;
        C52072Sm c52072Sm = c121065n9.A03;
        C18P.A1I(c4a9, c52072Sm);
        c4a9.AO1();
        c52072Sm.A00();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1873243140) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C41681s6 c41681s6 = c89744Gn.A00.A00;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C44481xR c44481xR = ((C121065n9) anonymousClass260A0I.A00()).A00;
        C24750yX.A0G(c44481xR, 1);
        c44481xR.A0M();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0088  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        ArrayList arrayList;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C121065n9 c121065n9 = (C121065n9) anonymousClass260A0I.A00();
        AbstractC874845h abstractC874845h = this.A09;
        List list = this.A0J;
        Boolean bool = this.A0E;
        Boolean bool2 = this.A0D;
        Boolean bool3 = this.A0F;
        C4CK c4ck = this.A06;
        C4FK c51992Sc = this.A05;
        Integer num = this.A0G;
        int i = this.A03;
        int i2 = this.A01;
        int i3 = this.A04;
        int i4 = this.A00;
        boolean z2 = this.A0K;
        boolean z3 = this.A0R;
        boolean z4 = this.A0M;
        boolean z5 = this.A0N;
        boolean z6 = this.A0O;
        boolean z7 = this.A0L;
        int i5 = this.A02;
        Integer num2 = this.A0H;
        Integer num3 = this.A0I;
        InterfaceC118555i8 interfaceC118555i8 = this.A0B;
        InterfaceC88834Ce interfaceC88834Ce = this.A07;
        boolean z8 = this.A0P;
        InterfaceC44603KzN interfaceC44603KzN = this.A0A;
        boolean z9 = this.A0Q;
        C873844v c873844v = c121065n9.A02;
        C4A9 c4a9 = c121065n9.A01;
        C44481xR c44481xR = c121065n9.A00;
        C24750yX.A0G(interfaceC44603KzN, 27);
        C24750yX.A0G(c4a9, 33);
        C24750yX.A0G(c44481xR, 34);
        c44481xR.A0R(abstractC874845h);
        if (interfaceC44603KzN.B3a() != 0) {
            z = z8;
        }
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        Integer num4 = interfaceC44603KzN.B95().A03;
        if (num4 == null) {
            num4 = anonymousClass050.A07;
        }
        if (C24750yX.areEqual(c51992Sc, A0S)) {
            c51992Sc = (anonymousClass050.A0V && anonymousClass050.A07 == C0RG.A00) ? new C51992Sc() : null;
        }
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
        boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : true;
        C22532AnB c22532AnB = z ? new C22532AnB(13, c41681s6, c44481xR) : null;
        List listA07 = c4ck != null ? C24750yX.A07(c4ck) : null;
        if (list != null) {
            arrayList = new ArrayList();
            AbstractC12100Xa.A13(list, arrayList);
        } else {
            arrayList = null;
        }
        return new C52202Sz(null, c51992Sc, interfaceC88834Ce, interfaceC44603KzN.BES(), null, c4a9, interfaceC118555i8, c873844v, num4, num2, listA07, arrayList, c22532AnB, i, i3, i2, i4, num3 != null ? num3.intValue() : -16777216, i5, -1, num != null ? num.intValue() : 0, zBooleanValue, zBooleanValue2, zBooleanValue3, z2, z3, z4, z5, z6, z7, z, z9);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C121065n9();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C121065n9 c121065n9 = (C121065n9) abstractC64162vT;
        AbstractC874845h abstractC874845h = this.A09;
        InterfaceC44603KzN interfaceC44603KzN = this.A0A;
        AbstractC52182Sx abstractC52182Sx = this.A08;
        C120855mo c120855mo = this.A0C;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93754aD.A1M(abstractC874845h, interfaceC44603KzN);
        C2SY c2syB95 = interfaceC44603KzN.B95();
        C52072Sm c52072Sm = new C52072Sm();
        C44121wm c44121wm = new C44121wm();
        AnonymousClass476 anonymousClass476Avq = interfaceC44603KzN.Avq(c41681s6);
        C24750yX.A0C(anonymousClass476Avq);
        c44121wm.A03 = anonymousClass476Avq;
        c44121wm.A01 = abstractC52182Sx;
        C44241wy c44241wy = c2syB95.A02;
        C24750yX.A0C(c44241wy);
        c44121wm.A05 = c44241wy;
        c44121wm.A06 = c52072Sm;
        C44471xQ c44471xQ = new C44471xQ(c44121wm.A00(c41681s6), c2syB95.A01);
        C44101wk c44101wk = new C44101wk(c41681s6);
        String str = abstractC874845h.A0D;
        if (str == null) {
            str = "";
        }
        final C44481xR c44481xR = new C44481xR(c44101wk, c44471xQ, c2syB95.A00, str, false, false, c2syB95.A04);
        if (c120855mo != null) {
            C121115nE c121115nE = new C121115nE();
            c121115nE.A00 = c44481xR;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c120855mo.A01 = c121115nE;
        }
        C873844v c873844v = new C873844v();
        if (c120855mo != null) {
            c120855mo.A00 = c873844v;
        }
        c44471xQ.A00.A0Z.A01(new C44Y() { // from class: X.5nF
            @Override // p000X.C44Y
            public final void DKS(int i, int i2, int i3, int i4, int i5) {
                c44481xR.A0O(i, i2, i3, i4, i5);
            }
        });
        c121065n9.A00 = c44481xR;
        c121065n9.A01 = c44471xQ;
        c121065n9.A02 = c873844v;
        c121065n9.A03 = c52072Sm;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[34];
        System.arraycopy(new Object[]{null, Boolean.valueOf(this.A0Q), Integer.valueOf(this.A03), this.A08, Integer.valueOf(this.A04), this.A0B, Boolean.valueOf(this.A0R)}, C18O.A1X(new Object[]{Integer.valueOf(this.A00), this.A0D, this.A0E, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Boolean.valueOf(this.A0K), Boolean.valueOf(this.A0L), Boolean.valueOf(this.A0M), Boolean.valueOf(this.A0N), Boolean.valueOf(this.A0O), this.A05, this.A06, this.A07, this.A0C, this.A0F, null, null, this.A0J, this.A0G, Boolean.valueOf(this.A0P), this.A0A, null, this.A0H, this.A0I, null, this.A09, null}, objArr) ? 1 : 0, objArr, 27, 7);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C120885mr c120885mr = (C120885mr) super.makeShallowCopy();
        AbstractC874845h abstractC874845h = c120885mr.A09;
        c120885mr.A09 = abstractC874845h != null ? abstractC874845h.A0k(false) : null;
        return c120885mr;
    }
}

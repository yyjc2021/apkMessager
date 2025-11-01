package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2SV */
/* loaded from: classes2.dex */
public final class C2SV extends AbstractC63432tz {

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
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4JF A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4FK A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC88834Ce A0A;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0B;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0C;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0D;
    public C89744Gn A0E;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0F;
    public C52052Sj A0G;
    public C52052Sj A0H;
    public C52052Sj A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC52182Sx A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4If A0K;

    @Comparable(type = 15)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC874845h A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52082Sn A0M;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44603KzN A0N;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC118555i8 A0O;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A0P;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0Q;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A0R;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "itemDecoration")
    public List A0S;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "onScrollListener")
    public List A0T;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0U;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0V;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0W;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0X;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Y;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Z;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0a;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0b;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0c;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0d;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0e;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0f;
    public static final InterfaceC44603KzN A0h = new C2SW().ACS();
    public static final C4FK A0g = new C51992Sc();

    public C2SV() {
        super("RecyclerCollectionComponent");
        this.A0U = false;
        this.A0V = true;
        this.A0W = true;
        this.A0a = true;
        this.A0b = true;
        this.A0c = true;
        this.A09 = A0g;
        this.A0S = Collections.emptyList();
        this.A0d = true;
        this.A0T = Collections.emptyList();
        this.A03 = 0;
        this.A0N = A0h;
        this.A04 = -1;
        this.A05 = -12425294;
        this.A0e = false;
    }

    public static C2Sd A05(C41681s6 c41681s6) {
        return new C2Sd(c41681s6, new C2SV());
    }

    public static void A06(C41681s6 c41681s6, C44481xR c44481xR, boolean z) {
        C1GB c1gb = c41681s6.A02;
        C89744Gn c89744Gn = c1gb == null ? null : ((C2SV) c1gb).A0E;
        if (z && c89744Gn != null && AnonymousClass001.A1U(c89744Gn.A00(new C3DU()))) {
            return;
        }
        c44481xR.A0M();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00c4  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(final C41681s6 c41681s6) {
        boolean z;
        boolean z2;
        C2GO c2goA00;
        C1GB c1gb;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C52062Sk c52062Sk = (C52062Sk) anonymousClass260A0I.A00();
        AbstractC874845h abstractC874845h = this.A0L;
        C1GB c1gb2 = this.A0D;
        C1GB c1gb3 = this.A0B;
        C1GB c1gb4 = this.A0C;
        List list = this.A0T;
        C4If c4If = this.A0K;
        boolean z3 = this.A0W;
        boolean z4 = this.A0V;
        boolean z5 = this.A0d;
        List list2 = this.A0S;
        C4FK c51992Sc = this.A09;
        int i = this.A04;
        int i2 = this.A03;
        C4JF c4jf = this.A08;
        int i3 = this.A02;
        int i4 = this.A06;
        int i5 = this.A07;
        int i6 = this.A00;
        C89744Gn c89744Gn = this.A0F;
        boolean z6 = this.A0f;
        boolean z7 = this.A0b;
        boolean z8 = this.A0c;
        int i7 = this.A01;
        Integer num = this.A0P;
        int i8 = this.A05;
        InterfaceC118555i8 interfaceC118555i8 = this.A0O;
        InterfaceC88834Ce interfaceC88834Ce = this.A0A;
        boolean z9 = this.A0e;
        boolean z10 = this.A0X;
        InterfaceC44603KzN interfaceC44603KzN = this.A0N;
        final boolean z11 = this.A0Z;
        boolean z12 = c52062Sk.A08;
        C52082Sn c52082Sn = c52062Sk.A04;
        AnonymousClass476 anonymousClass476 = c52062Sk.A06;
        EnumC52112Sq enumC52112Sq = c52062Sk.A02;
        C4A9 c4a9 = c52062Sk.A05;
        final C44481xR c44481xR = c52062Sk.A01;
        C52102Sp c52102Sp = c52062Sk.A03;
        AbstractC36968HgI abstractC36968HgI = c52062Sk.A00;
        c52102Sp.A00 = c4If;
        if (z12 && z9) {
            c44481xR.A0S(abstractC874845h);
        } else {
            if (c41681s6.A02 != null) {
                c41681s6.A0R(new C52122Sr(new Object[]{true}, Integer.MIN_VALUE));
            }
            c44481xR.A0R(abstractC874845h);
        }
        EnumC52112Sq enumC52112Sq2 = EnumC52112Sq.ERROR;
        if (enumC52112Sq == enumC52112Sq2) {
            z = c1gb4 == null;
        }
        EnumC52112Sq enumC52112Sq3 = EnumC52112Sq.EMPTY;
        if ((enumC52112Sq == enumC52112Sq3 && c1gb3 == null) || z) {
            return null;
        }
        if (interfaceC44603KzN.B3a() != 0) {
            z2 = z10 ? false : true;
        }
        C2SY c2syB95 = interfaceC44603KzN.B95();
        C44241wy c44241wy = c2syB95.A02;
        AnonymousClass050 anonymousClass050 = c44241wy.A04;
        if (anonymousClass050 == null) {
            anonymousClass050 = c41681s6.A03.A01;
        }
        Integer num2 = c2syB95.A03;
        if (num2 == null) {
            num2 = anonymousClass050.A07;
        }
        boolean z13 = !c44241wy.A0E && c44241wy.A07 == EnumC44251wz.A04;
        if (A0g == c51992Sc) {
            c51992Sc = new C51992Sc();
        }
        ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
        arrayList.add(new AbstractC89334Eq(c52082Sn, anonymousClass476) { // from class: X.2Sy
            public final C52082Sn A00;
            public final AnonymousClass476 A01;

            public C52192Sy(C52082Sn c52082Sn2, AnonymousClass476 anonymousClass4762) {
                this.A00 = c52082Sn2;
                this.A01 = anonymousClass4762;
            }

            @Override // p000X.AbstractC89334Eq
            public void A07(RecyclerView recyclerView, int i9, int i10) {
                this.A00.A06(this.A01);
            }
        });
        C29X c29x = C29X.A02;
        C29X c29xA00 = c29x.A00(c89744Gn != null ? new C29X(null, new C61692qy(C0RG.A04, new C61792r9(c89744Gn, 3), 2)) : c29x);
        C61672qw c61672qw = new C61672qw(C0RG.A0C, 0.0f, 1);
        if (c29xA00 == c29x) {
            c29xA00 = null;
        }
        C29X c29x2 = new C29X(c29xA00, c61672qw);
        if (z13) {
            c29x2 = new C29X(new C29X(c29x2, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), new C61682qx(C0RG.A01, 1, 9221401712017801216L));
        }
        C52202Sz c52202Sz = new C52202Sz(c4jf, c51992Sc, interfaceC88834Ce, abstractC36968HgI, c29x2, c4a9, interfaceC118555i8, c52082Sn2, num2, num, list2, arrayList, z2 ? new Function0() { // from class: X.2wk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C2SV.A06(c41681s6, c44481xR, z11);
                return C0Es.A00;
            }
        } : null, i3, i5, i4, i6, i8, i7, i, i2, z3, z4, z5, false, z6, z7, z8, true, true, z2, false);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0Z(0.0f);
        c26uA01.A2Q(C28u.FLEX_START);
        c26uA01.A2P(c52202Sz);
        if (enumC52112Sq != EnumC52112Sq.LOADING) {
            if (enumC52112Sq == enumC52112Sq3) {
                c2goA00 = C2GL.A00(c41681s6);
                c1gb = c1gb3;
            } else if (enumC52112Sq == enumC52112Sq2) {
                c2goA00 = C2GL.A00(c41681s6);
                c1gb = c1gb4;
            }
            c2goA00.A2P(c1gb);
            c2goA00.A0Z(0.0f);
            c2goA00.A0R();
            c2goA00.A0Q();
            c26uA01.A2O(c2goA00);
        } else if (c1gb2 != null) {
            c2goA00 = C2GL.A00(c41681s6);
            c1gb = c1gb2;
            c2goA00.A2P(c1gb);
            c2goA00.A0Z(0.0f);
            c2goA00.A0R();
            c2goA00.A0Q();
            c26uA01.A2O(c2goA00);
        }
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C52062Sk();
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A0I;
        if (c52052Sj != null) {
            c52052Sj.A00 = c41681s6;
            c52052Sj.A01 = this;
            c44501xT.A02(c52052Sj);
        }
        C52052Sj c52052Sj2 = this.A0H;
        if (c52052Sj2 != null) {
            c52052Sj2.A00 = c41681s6;
            c52052Sj2.A01 = this;
            c44501xT.A02(c52052Sj2);
        }
        C52052Sj c52052Sj3 = this.A0G;
        if (c52052Sj3 != null) {
            c52052Sj3.A00 = c41681s6;
            c52052Sj3.A01 = this;
            c44501xT.A02(c52052Sj3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0127  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        boolean z;
        C52062Sk c52062Sk = (C52062Sk) abstractC64162vT;
        AbstractC874845h abstractC874845h = this.A0L;
        InterfaceC44603KzN interfaceC44603KzN = this.A0N;
        C52082Sn c52082Sn = this.A0M;
        boolean z2 = this.A0U;
        boolean z3 = this.A0Y;
        boolean z4 = this.A0Z;
        String str = this.A0Q;
        boolean z5 = this.A0a;
        AbstractC52182Sx abstractC52182Sx = this.A0J;
        List list = this.A0R;
        C2SY c2syB95 = interfaceC44603KzN.B95();
        AnonymousClass476 anonymousClass476Avq = interfaceC44603KzN.Avq(c41681s6);
        C44241wy c44241wy = c2syB95.A02;
        AnonymousClass050 anonymousClass050 = c44241wy.A04;
        if (anonymousClass050 == null) {
            anonymousClass050 = c41681s6.A03.A01;
        }
        C52072Sm c52072Sm = new C52072Sm();
        C44121wm c44121wm = new C44121wm();
        boolean z6 = c44241wy.A0B;
        boolean z7 = c44241wy.A0A;
        InterfaceC78163k8 interfaceC78163k8 = c44241wy.A06;
        Integer num = c44241wy.A09;
        boolean z8 = c44241wy.A0D;
        boolean z9 = c44241wy.A0C;
        int i = c44241wy.A01;
        float f = c44241wy.A00;
        InterfaceC78173k9 interfaceC78173k9 = c44241wy.A05;
        Boolean bool = c44241wy.A08;
        boolean z10 = c44241wy.A0E;
        EnumC44251wz enumC44251wz = c44241wy.A07;
        int i2 = c44241wy.A02;
        int i3 = c44241wy.A03;
        AnonymousClass050 anonymousClass050A00 = AnonymousClass050.A00(null, anonymousClass050, null, null, null, null, null, null, null, null, null, -1, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        boolean z11 = anonymousClass050A00.A0S;
        C77983jn c77983jn = anonymousClass050A00.A02;
        AbstractC63052tF abstractC63052tF = anonymousClass050A00.A04;
        C4MR c4mr = anonymousClass050A00.A01;
        Integer num2 = anonymousClass050A00.A06;
        boolean z12 = anonymousClass050A00.A0a;
        String str2 = anonymousClass050A00.A09;
        AbstractC77993jo abstractC77993jo = anonymousClass050A00.A03;
        boolean z13 = anonymousClass050A00.A00;
        boolean z14 = anonymousClass050A00.A0B;
        boolean z15 = anonymousClass050A00.A0G;
        boolean z16 = anonymousClass050A00.A0C;
        boolean z17 = anonymousClass050A00.A0V;
        Integer num3 = anonymousClass050A00.A07;
        boolean z18 = anonymousClass050A00.A0H;
        Function1 function1 = anonymousClass050A00.A0A;
        boolean z19 = anonymousClass050A00.A0Y;
        boolean z20 = anonymousClass050A00.A0I;
        boolean z21 = anonymousClass050A00.A0P;
        boolean z22 = anonymousClass050A00.A0J;
        boolean z23 = anonymousClass050A00.A0L;
        if (z5) {
            z = anonymousClass050.A0O;
        }
        if (str2 == null && abstractC77993jo != null) {
            str2 = StrictModeDI.empty;
        }
        c44121wm.A05 = new C44241wy(AnonymousClass050.A00(c4mr, anonymousClass050A00, c77983jn, abstractC77993jo, abstractC63052tF, num2, num3, null, null, str2, function1, -368869370, 55, z11, false, z14, z, z12, z13, z15, false, false, false, z16, z17, z18, z19, false, z20, z21, false, false, false, false, false, z22, false, false, z23), interfaceC78173k9, interfaceC78163k8, enumC44251wz, bool, num, f, i, i2, i3, z6, z7, z8, z9, z10);
        C24750yX.A0G(anonymousClass476Avq, 0);
        c44121wm.A03 = anonymousClass476Avq;
        c44121wm.A01 = abstractC52182Sx;
        c44121wm.A06 = c52072Sm;
        if (list != null) {
            c44121wm.A07 = list;
        }
        C44471xQ c44471xQ = new C44471xQ(c44121wm.A00(c41681s6), c2syB95.A01);
        C44101wk c44101wk = new C44101wk(c41681s6);
        AbstractC36968HgI abstractC36968HgIBES = interfaceC44603KzN.BES();
        if (str == null || str.equals("")) {
            str = abstractC874845h.A0D;
        }
        if (str == null) {
            str = "";
        }
        C44481xR c44481xR = new C44481xR(c44101wk, c44471xQ, c2syB95.A00, str, z2, z3, c2syB95.A04);
        if (c52082Sn == null) {
            c52082Sn = new C52082Sn();
        }
        c52082Sn.A03 = c44481xR;
        c52082Sn.A02 = interfaceC44603KzN.BET();
        C52102Sp c52102Sp = new C52102Sp(c41681s6, c52082Sn, z4);
        c44481xR.A01 = c52102Sp;
        c44471xQ.A00.A0Z.A01(new C62362s6(c44481xR, 0));
        EnumC52112Sq enumC52112Sq = z4 ? EnumC52112Sq.LOADED : EnumC52112Sq.LOADING;
        if (abstractC36968HgIBES != null) {
            c52062Sk.A00 = abstractC36968HgIBES;
        }
        c52062Sk.A01 = c44481xR;
        c52062Sk.A03 = c52102Sp;
        c52062Sk.A05 = c44471xQ;
        c52062Sk.A02 = enumC52112Sq;
        c52062Sk.A04 = c52082Sn;
        c52062Sk.A06 = anonymousClass476Avq;
        c52062Sk.A07 = c52072Sm;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[50];
        List list = this.A0R;
        Boolean boolValueOf = Boolean.valueOf(this.A0U);
        Integer numValueOf = Integer.valueOf(this.A00);
        Boolean boolValueOf2 = Boolean.valueOf(this.A0V);
        Boolean boolValueOf3 = Boolean.valueOf(this.A0W);
        Boolean boolValueOf4 = Boolean.valueOf(this.A0X);
        C4JF c4jf = this.A08;
        C1GB c1gb = this.A0B;
        C1GB c1gb2 = this.A0C;
        C52082Sn c52082Sn = this.A0M;
        Integer numValueOf2 = Integer.valueOf(this.A01);
        Boolean boolValueOf5 = Boolean.valueOf(this.A0Y);
        Boolean boolValueOf6 = Boolean.valueOf(this.A0Z);
        Boolean boolValueOf7 = Boolean.valueOf(this.A0a);
        Boolean boolA0K = AnonymousClass001.A0K();
        boolean zA1X = C18O.A1X(new Object[]{list, false, boolValueOf, numValueOf, boolValueOf2, boolValueOf3, false, boolValueOf4, c4jf, c1gb, c1gb2, c52082Sn, numValueOf2, boolValueOf5, false, boolValueOf6, boolValueOf7, boolA0K, Boolean.valueOf(this.A0b), Boolean.valueOf(this.A0c), boolA0K, this.A09, this.A0S, this.A0A, Integer.valueOf(this.A02), this.A0K, this.A0D}, objArr);
        System.arraycopy(new Object[]{Boolean.valueOf(this.A0d), null, null, this.A0T, Integer.valueOf(this.A03), this.A0N, null, this.A0F, Integer.valueOf(this.A04), this.A0P, Integer.valueOf(this.A05), Integer.valueOf(this.A06), Integer.valueOf(zA1X ? 1 : 0), this.A0L, this.A0Q, null, Boolean.valueOf(this.A0e), false, this.A0J, null, Integer.valueOf(this.A07), this.A0O, Boolean.valueOf(this.A0f)}, zA1X ? 1 : 0, objArr, 27, 23);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C2SV c2sv = (C2SV) super.makeShallowCopy();
        C1GB c1gb = c2sv.A0B;
        c2sv.A0B = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c2sv.A0C;
        c2sv.A0C = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        C1GB c1gb3 = c2sv.A0D;
        c2sv.A0D = c1gb3 != null ? c1gb3.makeShallowCopy() : null;
        AbstractC874845h abstractC874845h = c2sv.A0L;
        c2sv.A0L = abstractC874845h != null ? abstractC874845h.A0k(false) : null;
        return c2sv;
    }
}

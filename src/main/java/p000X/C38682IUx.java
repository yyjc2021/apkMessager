package p000X;

import android.text.Layout;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38682IUx extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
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

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A06;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A07;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A08;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC52182Sx A0A;

    @Comparable(type = 15)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC874845h A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52082Sn A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44603KzN A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C112265Nr A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2GD A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0G;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "onScrollListener")
    public List A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0J;
    public static final InterfaceC44603KzN A0L = C2SV.A0h;
    public static final C4FK A0K = C2SV.A0g;
    public static final C2GD A0M = C2GD.ABSOLUTE;

    public C38682IUx() {
        super("ResponseStateComponent");
        this.A0I = true;
        this.A05 = A0K;
        this.A0H = Collections.emptyList();
        this.A0D = A0L;
        this.A02 = -1;
        this.A0F = A0M;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        IX4 ix4 = (IX4) AbstractC165617oR.A0K(c41681s6);
        c45111yWA00.A03(InterfaceC140006gt.class, null);
        c45111yWA00.A03(AbstractC52182Sx.class, this.A0A);
        c45111yWA00.A03(C52082Sn.class, ix4.A01);
        return c45111yWA00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        InterfaceC140006gt interfaceC140006gtA02;
        switch (c89744Gn.A01) {
            case -1873243140:
                return C18N.A0g();
            case -1423543958:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                int i = ((C29451Jk) obj).A00;
                C57162hE c57162hE = ((IX4) AbstractC165617oR.A0K(c41681s6)).A00;
                if (i != 1 && i != 3 && i != 4) {
                    return null;
                }
                if (c41681s6.A02 != null) {
                    AbstractC22364AkP.A10(c41681s6, true);
                }
                C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -238194236, c57162hE);
                if (eventTrigger != null) {
                    JLC jlc = new JLC();
                    jlc.A00 = 1;
                    AbstractC165617oR.A1N(eventTrigger, jlc);
                    return null;
                }
                return null;
            case -1126547906:
                c89744Gn.A00.A00.A0L(C4N1.class);
                C272118f.A01(49371);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -714058481:
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                int i2 = ((JOY) obj).A00;
                boolean z = ((IX4) c41681s62.A0J(AbstractC165617oR.A0K(c41681s62))).A05;
                C4N1 c4n1 = (C4N1) c41681s62.A0L(C4N1.class);
                C29441Jj c29441Jj = (C29441Jj) C272118f.A01(16551);
                C139996gs c139996gs = (C139996gs) C272118f.A01(49371);
                if (i2 == 0 && (interfaceC140006gtA02 = c139996gs.A02(c4n1)) != null) {
                    interfaceC140006gtA02.markerPoint("LAYOUT_BEFORE_INSERT");
                    interfaceC140006gtA02.Bib("layout_before_insert_enabled", z);
                    int markerId = interfaceC140006gtA02.getMarkerId();
                    C89744Gn c89744GnA0E = c41681s62.A0E(C38682IUx.class, "ResponseStateComponent", -1423543958);
                    C06D.A05(AnonymousClass001.A1N(markerId), "Marker is empty");
                    C40164J3d c40164J3d = new C40164J3d();
                    c40164J3d.A01 = c89744GnA0E;
                    c40164J3d.A00 = markerId;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (c29441Jj.A05) {
                        c29441Jj.A04.execute(new KVE(c40164J3d, c29441Jj));
                        return null;
                    }
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x007f  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        ImmutableList.Builder builderA0x;
        C2GO c2goA0e;
        IX4 ix4 = (IX4) AbstractC165617oR.A0K(c41681s6);
        AbstractC874845h abstractC874845h = this.A0B;
        C112265Nr c112265Nr = this.A0E;
        List listBuild = this.A0H;
        boolean z2 = this.A0I;
        C4FK c4fk = this.A05;
        int i = this.A02;
        int i2 = this.A01;
        int i3 = this.A03;
        int i4 = this.A04;
        int i5 = this.A00;
        C89744Gn c89744Gn = this.A09;
        boolean z3 = this.A0J;
        String str = this.A0G;
        C1GB c1gb = this.A06;
        C1GB c1gb2 = this.A08;
        C1GB c1gb3 = this.A07;
        AbstractC52182Sx abstractC52182Sx = this.A0A;
        C2GD c2gd = this.A0F;
        c41681s6.A0L(C4N1.class);
        InterfaceC44603KzN interfaceC44603KzN = ix4.A02;
        c41681s6.A0L(C142556le.class);
        C52082Sn c52082Sn = ix4.A01;
        Runnable runnable = ix4.A03;
        C57162hE c57162hE = ix4.A00;
        boolean z4 = ix4.A06;
        Object objA01 = C28231Dh.A01(c41681s6.A0C, 83184);
        C272118f.A01(49371);
        if (c112265Nr != null) {
            z = c112265Nr.A04 == null;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0L();
        c26uA01.A2Q(C28u.FLEX_START);
        if (objA01 != null) {
            builderA0x = AbstractC93734aB.A0x();
            builderA0x.add(objA01);
            if (listBuild != null && !listBuild.isEmpty()) {
                builderA0x.addAll(listBuild);
            }
        } else {
            builderA0x = null;
        }
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        C2SV c2sv = c2SdA05.A01;
        c2sv.A0U = true;
        c2sv.A0Y = false;
        c2sv.A0Z = true;
        c2SdA05.A2W(abstractC874845h);
        if (builderA0x != null) {
            listBuild = builderA0x.build();
        }
        c2SdA05.A2Z(listBuild);
        c2sv.A0W = z2;
        c2sv.A0V = true;
        c2sv.A0d = true;
        c2SdA05.A2P(c4fk);
        c2sv.A04 = i;
        c2sv.A03 = 0;
        c2sv.A02 = i2;
        c2sv.A06 = i3;
        c2sv.A07 = i4;
        c2sv.A00 = i5;
        c2SdA05.A2V(c89744Gn);
        c2sv.A0f = false;
        c2sv.A01 = 0;
        c2sv.A0P = null;
        c2sv.A05 = -12425294;
        c2sv.A0O = null;
        c2SdA05.A2a(z3);
        c2SdA05.A2Y(interfaceC44603KzN);
        c2sv.A0Q = str;
        c2SdA05.A2X(c52082Sn);
        c2sv.A0E = c41681s6.A0E(C38682IUx.class, "ResponseStateComponent", -1873243140);
        c2SdA05.A1l(c41681s6.A0C(C38682IUx.class, "ResponseStateComponent"));
        c2sv.A0a = true;
        c2sv.A0e = false;
        c2SdA05.A27("ResponseStateComponentViewTag");
        c2sv.A0J = abstractC52182Sx;
        c2SdA05.A29("trigger_tag");
        c2SdA05.A1m(c57162hE);
        C2GO c2goA00 = C2GL.A00(c41681s6);
        c2goA00.A2P(c2SdA05.A2N());
        c2goA00.A0L();
        c2goA00.A25(c2gd);
        c2goA00.A0Q();
        c26uA01.A2O(c2goA00);
        if (c112265Nr != null && c112265Nr.A02 == 2 && !z3 && z4) {
            c52082Sn.A03();
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(false), Process.WAIT_RESULT_STOPPED);
            }
        }
        if (z) {
            if (c112265Nr == null) {
                if (c1gb3 == null) {
                    C38354IId c38354IIdA05 = IVD.A05(c41681s6);
                    c38354IIdA05.A01.A01 = ((AbstractC88894Cm) c38354IIdA05).A02.A0C(2132023194);
                    BitSet bitSet = c38354IIdA05.A02;
                    bitSet.set(0);
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    IVD ivd = c38354IIdA05.A01;
                    ivd.A00 = alignment;
                    ivd.A02 = runnable;
                    AbstractC88894Cm.A05(bitSet, c38354IIdA05.A03, 1);
                    c38354IIdA05.A0D();
                    c1gb3 = c38354IIdA05.A01;
                }
                c2goA0e = AbstractC165607oQ.A0e(c1gb3, c41681s6);
                c2goA0e.A0L();
                c2goA0e.A25(c2gd);
                c2goA0e.A1l(c41681s6.A0E(C38682IUx.class, "ResponseStateComponent", -1126547906));
                c2goA0e.A0Q();
                c26uA01.A2O(c2goA0e);
            } else {
                int i6 = c112265Nr.A02;
                if (i6 == 0 || i6 == 1) {
                    if (c1gb2 == null) {
                        C1287364s c1287364sA05 = C1287264r.A05(c41681s6);
                        c1287364sA05.A0D();
                        c1gb2 = c1287364sA05.A01;
                    }
                    if (C18N.A1X(C1CO.A03(), 72341993888030835L)) {
                        IT6 it6 = new IT6();
                        C38355IIe c38355IIe = new C38355IIe(it6, c41681s6, 0, 0);
                        c38355IIe.A03 = new String[]{"componentType", "loadingComponent"};
                        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
                        c38355IIe.A02 = bitSetA1D;
                        c38355IIe.A01 = it6;
                        c38355IIe.A00 = c41681s6;
                        bitSetA1D.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        it6.A00 = AbstractC165627oS.A0U(c1gb2);
                        c38355IIe.A02.set(1);
                        c38355IIe.A1f(c41681s6.A09(IT6.class, "TTRCAwareLoadingComponent"));
                        c38355IIe.A01.A01 = "response_state_loading";
                        BitSet bitSet2 = c38355IIe.A02;
                        bitSet2.set(0);
                        AbstractC88894Cm.A05(bitSet2, c38355IIe.A03, 2);
                        c38355IIe.A0D();
                        c1gb2 = c38355IIe.A01;
                    }
                    c2goA0e = AbstractC165607oQ.A0e(c1gb2, c41681s6);
                    c2goA0e.A1f(c41681s6.A09(IT6.class, "TTRCAwareLoadingComponent"));
                } else {
                    if (c112265Nr.A05 == null) {
                        if (c1gb == null) {
                            C38354IId c38354IIdA052 = IVD.A05(c41681s6);
                            c38354IIdA052.A01.A01 = ((AbstractC88894Cm) c38354IIdA052).A02.A0C(2132022091);
                            BitSet bitSet3 = c38354IIdA052.A02;
                            bitSet3.set(0);
                            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                            IVD ivd2 = c38354IIdA052.A01;
                            ivd2.A00 = alignment2;
                            ivd2.A02 = runnable;
                            AbstractC88894Cm.A05(bitSet3, c38354IIdA052.A03, 1);
                            c38354IIdA052.A0D();
                            c1gb = c38354IIdA052.A01;
                        }
                        c2goA0e = AbstractC165607oQ.A0e(c1gb, c41681s6);
                    }
                    if (c1gb3 == null) {
                    }
                    c2goA0e = AbstractC165607oQ.A0e(c1gb3, c41681s6);
                    c2goA0e.A0L();
                    c2goA0e.A25(c2gd);
                    c2goA0e.A1l(c41681s6.A0E(C38682IUx.class, "ResponseStateComponent", -1126547906));
                    c2goA0e.A0Q();
                    c26uA01.A2O(c2goA0e);
                }
                c2goA0e.A0L();
                c2goA0e.A25(c2gd);
                c2goA0e.A0Q();
                c26uA01.A2O(c2goA0e);
            }
        }
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IX4();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IX4 ix4 = (IX4) abstractC64162vT;
        C1287464t c1287464t = new C1287464t();
        C52082Sn c52082Sn = this.A0C;
        InterfaceC44603KzN interfaceC44603KzNACS = this.A0D;
        C2SY c2sy = (C2SY) c41681s6.A0L(C2SY.class);
        if (c52082Sn == null) {
            c52082Sn = new C52082Sn();
        }
        c1287464t.A00 = c52082Sn;
        KT9 kt9 = new KT9(c1287464t);
        if (c2sy != null) {
            C2SY c2syB95 = interfaceC44603KzNACS.B95();
            InterfaceC873444p interfaceC873444p = c2syB95.A00;
            boolean zA1S = AnonymousClass001.A1S(interfaceC873444p);
            C44241wy c44241wy = c2syB95.A02;
            Integer num = c2syB95.A03;
            boolean z = c2sy.A04;
            boolean z2 = c2sy.A01;
            if (!zA1S) {
                interfaceC873444p = c2sy.A00;
            }
            C47X c47xA3p = interfaceC44603KzNACS.A3p();
            if (c44241wy == null) {
                c44241wy = new C44241wy();
            }
            c47xA3p.Clj(new C2SY(c44241wy, interfaceC873444p, num, z2, z));
            interfaceC44603KzNACS = c47xA3p.ACS();
        }
        C57162hE c57162hE = new C57162hE();
        String strA0e = C18O.A0e();
        Object obj = c1287464t.A00;
        if (obj != null) {
            ix4.A01 = (C52082Sn) obj;
        }
        ix4.A03 = kt9;
        ix4.A06 = false;
        ix4.A05 = false;
        if (interfaceC44603KzNACS != null) {
            ix4.A02 = interfaceC44603KzNACS;
        }
        ix4.A00 = c57162hE;
        if (strA0e != null) {
            ix4.A04 = strA0e;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[41];
        Integer numValueOf = Integer.valueOf(this.A00);
        Boolean boolA0K = AnonymousClass001.A0K();
        System.arraycopy(new Object[]{null, -12425294, this.A0E, Integer.valueOf(this.A03), 0, this.A0B, this.A0G, false, this.A0A, Integer.valueOf(this.A04), null, null, false, this.A0F}, C18O.A1X(new Object[]{numValueOf, boolA0K, Boolean.valueOf(this.A0I), Boolean.valueOf(this.A0J), this.A06, this.A07, this.A0C, false, 0, false, false, boolA0K, this.A05, null, null, Integer.valueOf(this.A01), this.A08, false, boolA0K, null, this.A0H, 0, this.A0D, null, null, this.A09, Integer.valueOf(this.A02)}, objArr) ? 1 : 0, objArr, 27, 14);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C38682IUx c38682IUx = (C38682IUx) super.makeShallowCopy();
        c38682IUx.A06 = AbstractC22356AkH.A0L(c38682IUx.A06);
        c38682IUx.A07 = AbstractC22356AkH.A0L(c38682IUx.A07);
        c38682IUx.A08 = AbstractC22356AkH.A0L(c38682IUx.A08);
        AbstractC874845h abstractC874845h = c38682IUx.A0B;
        c38682IUx.A0B = abstractC874845h != null ? abstractC874845h.A0k(false) : null;
        return c38682IUx;
    }
}

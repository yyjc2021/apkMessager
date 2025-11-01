package p000X;

import android.content.Context;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.IXj */
/* loaded from: classes8.dex */
public final class C38746IXj extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    public InterfaceC140006gt A03;

    @Comparable(type = 13)
    public ViewerContext A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PaginableList A05;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A06;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A07;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A08;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A09;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0A;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0B;
    public C52052Sj A0C;
    public C52052Sj A0D;
    public C52052Sj A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC36982HgW A0F;

    @Comparable(type = 13)
    public C4N1 A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0J;

    public C38746IXj() {
        super("GraphQLPaginationSection");
        this.A0H = true;
        this.A0I = false;
        this.A00 = 1;
        this.A0J = false;
        this.A01 = 5;
        this.A02 = 10;
    }

    public static void A00(C57162hE c57162hE, C44101wk c44101wk) {
        C52052Sj c52052SjA0G = AbstractC90174Ip.A0G(c57162hE, c44101wk, 388289342);
        if (c52052SjA0G != null) {
            AbstractC165617oR.A1N(c52052SjA0G, new JDA());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x025f  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        JRH jrh;
        short s;
        int iHashCode;
        QuickPerformanceLogger quickPerformanceLogger;
        String strA00;
        TimeUnit timeUnit;
        String str;
        int i = c89744Gn.A01;
        if (i == -647927820) {
            C40807JTi c40807JTi = (C40807JTi) obj;
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C44101wk c44101wk = (C44101wk) c1gf.A00;
            String str2 = c40807JTi.A05;
            Integer num = c40807JTi.A03;
            long j = c40807JTi.A01;
            int i2 = c40807JTi.A00;
            String str3 = c40807JTi.A04;
            Exception exc = c40807JTi.A02;
            C38746IXj c38746IXj = (C38746IXj) c4aq;
            IX1 ix1 = (IX1) super.A03;
            PaginableList paginableList = c38746IXj.A05;
            int i3 = c38746IXj.A01;
            int i4 = c38746IXj.A02;
            boolean z = c38746IXj.A0H;
            C4N1 c4n1 = c38746IXj.A0G;
            int i5 = ix1.A00;
            JYA jya = ix1.A01;
            JLB jlb = ix1.A04;
            C2TX c2tx = (C2TX) C272118f.A01(16795);
            if (exc != null) {
                int iHashCode2 = str2.hashCode();
                String message = exc.getMessage();
                Preconditions.checkNotNull(message);
                C24750yX.A0G(message, 2);
                jya.A04.markerAnnotate(i5, iHashCode2, "exception", message);
                InterfaceC140006gt interfaceC140006gt = jya.A02;
                if (interfaceC140006gt != null) {
                    interfaceC140006gt.Bia(AbstractC10760Rg.A0Z("pagination_", "exception"), message);
                }
            }
            int size = paginableList == null ? 0 : paginableList.list.size();
            int iIntValue = num.intValue();
            String string = XplatRemoteAsset.UNKNOWN;
            switch (iIntValue) {
                case 0:
                    int iHashCode3 = str2.hashCode();
                    QuickPerformanceLogger quickPerformanceLogger2 = jya.A04;
                    if (!quickPerformanceLogger2.isMarkerOn(i5, iHashCode3)) {
                        quickPerformanceLogger2.markerStart(i5, iHashCode3, j, TimeUnit.MILLISECONDS);
                    }
                    quickPerformanceLogger2.markerPoint(i5, iHashCode3, "fetch_request_start", j, TimeUnit.MILLISECONDS);
                    quickPerformanceLogger2.markerAnnotate(i5, iHashCode3, AnonymousClass000.A00(46), iHashCode3);
                    JYA.A00(jya, "fetch_request_start");
                    str = c4n1 != null ? c4n1.A03 : null;
                    String strA02 = c2tx.A02();
                    if (c2tx.A00().isPresent()) {
                        string = c2tx.A00().get().toString();
                    }
                    C24750yX.A0G(string, 9);
                    QuickPerformanceLogger quickPerformanceLogger3 = jya.A04;
                    C24750yX.A0G(quickPerformanceLogger3, 0);
                    quickPerformanceLogger3.markerAnnotate(i5, iHashCode3, "page_size", i4);
                    quickPerformanceLogger3.markerAnnotate(i5, iHashCode3, "at_stream", false);
                    quickPerformanceLogger3.markerAnnotate(i5, iHashCode3, "tail_load_offset", i3);
                    quickPerformanceLogger3.markerAnnotate(i5, iHashCode3, "page_number", i2);
                    quickPerformanceLogger3.markerAnnotate(i5, iHashCode3, "start_list_size", size);
                    if (str != null) {
                        quickPerformanceLogger3.markerAnnotate(i5, iHashCode3, AbstractC93724aA.A00(16), str);
                    }
                    quickPerformanceLogger3.markerAnnotate(i5, iHashCode3, "navigation_module", strA02);
                    quickPerformanceLogger3.markerAnnotate(i5, iHashCode3, "navigation_endpoint", string);
                    quickPerformanceLogger3.markerAnnotate(i5, iHashCode3, "auto_paginate", z);
                    if (c44101wk.A0V() != null) {
                        c44101wk.A0V();
                        break;
                    }
                    break;
                case 1:
                    int iHashCode4 = str2.hashCode();
                    QuickPerformanceLogger quickPerformanceLogger4 = jya.A04;
                    TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                    quickPerformanceLogger4.markerPoint(i5, iHashCode4, "fetch_request_end", j, timeUnit2);
                    quickPerformanceLogger4.markerPoint(i5, iHashCode4, "data_propagation_start", j, timeUnit2);
                    JYA.A00(jya, "fetch_request_end");
                    JRH jrh2 = jlb.A00;
                    jrh2.A01.markerPoint(1012337920, jrh2.A00, "fetch_request_end", j, timeUnit2);
                    if (c44101wk.A0V() != null) {
                    }
                    break;
                case 2:
                    jya.A02(i5, str2.hashCode(), j, str3);
                    JRH jrh3 = jlb.A00;
                    if (str3 != null) {
                        jrh3.A01.markerAnnotate(1012337920, jrh3.A00, "fail_message", str3);
                    }
                    JRH.A00(jrh3, j, (short) 3);
                    if (c44101wk.A0V() != null) {
                    }
                    break;
                case 3:
                    int iHashCode5 = str2.hashCode();
                    QuickPerformanceLogger quickPerformanceLogger5 = jya.A04;
                    TimeUnit timeUnit3 = TimeUnit.MILLISECONDS;
                    quickPerformanceLogger5.markerPoint(i5, iHashCode5, "capped_interrupted", j, timeUnit3);
                    JRH jrh4 = jlb.A00;
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = jrh4.A01;
                    int i6 = jrh4.A00;
                    if (!lightweightQuickPerformanceLogger.isMarkerOn(1012337920, i6, false)) {
                        lightweightQuickPerformanceLogger.markerStart(1012337920, i6, j, timeUnit3);
                        String str4 = jrh4.A02;
                        if (str4 == null) {
                            str4 = AbstractC56282fG.A00;
                            jrh4.A02 = str4;
                        }
                        if (str4 != null) {
                            jrh4.A01.markerAnnotate(1012337920, jrh4.A00, "surface_session_id", str4);
                        }
                    }
                    str = c4n1 != null ? c4n1.A03 : null;
                    String strA022 = c2tx.A02();
                    if (c2tx.A00().isPresent()) {
                        string = c2tx.A00().get().toString();
                    }
                    C24750yX.A0G(string, 7);
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = jrh4.A01;
                    int i7 = jrh4.A00;
                    lightweightQuickPerformanceLogger2.markerAnnotate(1012337920, i7, "page_size", i4);
                    lightweightQuickPerformanceLogger2.markerAnnotate(1012337920, i7, "at_stream", false);
                    lightweightQuickPerformanceLogger2.markerAnnotate(1012337920, i7, "tail_load_offset", i3);
                    lightweightQuickPerformanceLogger2.markerAnnotate(1012337920, i7, "page_number", i2);
                    lightweightQuickPerformanceLogger2.markerAnnotate(1012337920, i7, "start_list_size", size);
                    lightweightQuickPerformanceLogger2.markerAnnotate(1012337920, i7, ECE.A00(557), size == 0);
                    if (str != null) {
                        lightweightQuickPerformanceLogger2.markerAnnotate(1012337920, i7, AbstractC93724aA.A00(16), str);
                    }
                    lightweightQuickPerformanceLogger2.markerAnnotate(1012337920, i7, "navigation_module", strA022);
                    lightweightQuickPerformanceLogger2.markerAnnotate(1012337920, i7, "navigation_endpoint", string);
                    if (c44101wk.A0V() != null) {
                    }
                    break;
                case 4:
                    iHashCode = str2.hashCode();
                    quickPerformanceLogger = jya.A04;
                    strA00 = AnonymousClass000.A00(239);
                    timeUnit = TimeUnit.MILLISECONDS;
                    quickPerformanceLogger.markerPoint(i5, iHashCode, strA00, j, timeUnit);
                    JYA.A00(jya, strA00);
                    break;
                case 5:
                    iHashCode = str2.hashCode();
                    quickPerformanceLogger = jya.A04;
                    timeUnit = TimeUnit.MILLISECONDS;
                    quickPerformanceLogger.markerPoint(i5, iHashCode, "data_propagation_end", j, timeUnit);
                    strA00 = "data_render_start";
                    quickPerformanceLogger.markerPoint(i5, iHashCode, strA00, j, timeUnit);
                    JYA.A00(jya, strA00);
                    break;
                case 6:
                    JRH jrh5 = jlb.A00;
                    jrh5.A01.markerAnnotate(1012337920, jrh5.A00, "end_list_size", size);
                    JRH.A00(jrh5, j, (short) 2);
                    jya.A04.markerPoint(i5, str2.hashCode(), "data_render_end", j, TimeUnit.MILLISECONDS);
                    JYA.A00(jya, "data_render_end");
                    if (c44101wk.A0V() != null) {
                    }
                    break;
                case 7:
                    jya.A01(i5, str2.hashCode(), j, str3);
                    jrh = jlb.A00;
                    if (str3 != null) {
                        jrh.A01.markerAnnotate(1012337920, jrh.A00, "end_reason", str3);
                    }
                    s = 4;
                    JRH.A00(jrh, j, s);
                    break;
                case 8:
                    int iHashCode6 = str2.hashCode();
                    jya.A04.markerAnnotate(i5, iHashCode6, "end_list_size", size);
                    jya.A04.markerEnd(i5, iHashCode6, (short) 2, j, TimeUnit.MILLISECONDS);
                    JYA.A00(jya, "marker_end");
                    jrh = jlb.A00;
                    jrh.A01.markerPoint(1012337920, jrh.A00, "END");
                    jrh.A01.markerAnnotate(1012337920, jrh.A00, "end_list_size", size);
                    s = 2;
                    JRH.A00(jrh, j, s);
                    break;
            }
        } else if (i == 308181934) {
            String str5 = ((JLA) obj).A00;
            IX1 ix12 = (IX1) super.A03;
            JYA jya2 = ix12.A01;
            int i8 = ix12.A00;
            if (str5 != null) {
                jya2.A04.markerAnnotate(i8, str5.hashCode(), "is_visible", true);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0R(C52052Sj c52052Sj) {
        int i = c52052Sj.A02;
        if (i == -684146657) {
            C52052Sj c52052SjA0G = AbstractC90174Ip.A0G(((IX1) ((AbstractC874845h) c52052Sj.A01).A03).A02, (C44101wk) c52052Sj.A00, -153942713);
            if (c52052SjA0G != null) {
                AbstractC165617oR.A1N(c52052SjA0G, new JD9());
                return null;
            }
        } else if (i == -323305309) {
            C52052Sj c52052SjA0G2 = AbstractC90174Ip.A0G(((IX1) ((AbstractC874845h) c52052Sj.A01).A03).A02, (C44101wk) c52052Sj.A00, 2111713739);
            if (c52052SjA0G2 != null) {
                AbstractC165617oR.A1N(c52052SjA0G2, new JD9());
                return null;
            }
        } else if (i == 388289342) {
            C52052Sj c52052SjA0G3 = AbstractC90174Ip.A0G(((IX1) ((AbstractC874845h) c52052Sj.A01).A03).A02, (C44101wk) c52052Sj.A00, 1954813542);
            if (c52052SjA0G3 != null) {
                AbstractC165617oR.A1N(c52052SjA0G3, new JDA());
            }
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        IX1 ix1 = (IX1) abstractC64162vT;
        IX1 ix12 = (IX1) abstractC64162vT2;
        ix12.A02 = ix1.A02;
        ix12.A00 = ix1.A00;
        ix12.A03 = ix1.A03;
        ix12.A01 = ix1.A01;
        ix12.A04 = ix1.A04;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0V(C45111yW c45111yW) {
        if (c45111yW != null) {
            this.A0G = (C4N1) c45111yW.A01(C4N1.class);
            this.A03 = (InterfaceC140006gt) c45111yW.A01(InterfaceC140006gt.class);
            this.A04 = (ViewerContext) c45111yW.A01(ViewerContext.class);
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        IX1 ix1 = (IX1) super.A03;
        InterfaceC140006gt interfaceC140006gt = this.A03;
        Object objA05 = AbstractC272018e.A05(132711);
        AbstractC272018e.A05(132710);
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        C24750yX.A0G(quickPerformanceLogger, 1);
        JYA jya = new JYA();
        jya.A04 = quickPerformanceLogger;
        jya.A02 = interfaceC140006gt;
        jya.A05 = Collections.synchronizedMap(AnonymousClass001.A0w());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C57162hE c57162hE = new C57162hE();
        Object objA01 = C272118f.A01(115329);
        ix1.A00 = 1012343311;
        ix1.A01 = jya;
        ix1.A02 = c57162hE;
        if (objA05 != null) {
            ix1.A03 = (InterfaceC44612KzW) objA05;
        }
        if (objA01 != null) {
            ix1.A04 = (JLB) objA01;
        }
    }

    @Override // p000X.AbstractC90174Ip
    public boolean A0h(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        return true;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        IX1 ix1 = (IX1) super.A03;
        PaginableList paginableList = this.A05;
        EnumC36982HgW enumC36982HgW = this.A0F;
        C89744Gn c89744Gn = this.A0A;
        C89744Gn c89744Gn2 = this.A0B;
        C89744Gn c89744Gn3 = this.A08;
        C89744Gn c89744Gn4 = this.A07;
        C89744Gn c89744GnA0E = this.A09;
        C1GB c1gb = this.A06;
        boolean z = this.A0H;
        boolean z2 = this.A0I;
        boolean z3 = this.A0J;
        int i = this.A01;
        int i2 = this.A00;
        int i3 = this.A02;
        ViewerContext viewerContext = this.A04;
        C57162hE c57162hE = ix1.A02;
        InterfaceC44612KzW interfaceC44612KzW = ix1.A03;
        HTL htlA0H = AbstractC22355AkG.A0H(429);
        AbstractC36438HSt.A1Q(c44101wk);
        Context context = c44101wk.A0C;
        C49363Nmn c49363NmnA0E = paginableList != null ? htlA0H.A0E(context, AbstractC22358AkJ.A0N(context), viewerContext, paginableList) : null;
        C38747IXk c38747IXk = new C38747IXk();
        c38747IXk.A0E = c49363NmnA0E;
        c38747IXk.A0D = enumC36982HgW;
        ((AbstractC874845h) c38747IXk).A02 = c57162hE;
        c38747IXk.A07 = c89744Gn;
        c38747IXk.A08 = c89744Gn2;
        c38747IXk.A05 = c89744Gn3;
        c38747IXk.A04 = c89744Gn4;
        c38747IXk.A0L = z3;
        c38747IXk.A03 = AbstractC165627oS.A0U(c1gb);
        if (c89744GnA0E == null) {
            c89744GnA0E = AbstractC90174Ip.A0E(c44101wk, C38746IXj.class, "GraphQLPaginationSection", -647927820);
        }
        c38747IXk.A06 = c89744GnA0E;
        c38747IXk.A09 = AbstractC90174Ip.A0E(c44101wk, C38746IXj.class, "GraphQLPaginationSection", 308181934);
        c38747IXk.A0J = z;
        c38747IXk.A00 = i2;
        c38747IXk.A0K = z2;
        c38747IXk.A01 = i;
        c38747IXk.A02 = i3;
        c38747IXk.A0F = interfaceC44612KzW;
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C52052Sj c52052SjA0H = c38747IXk.A0C;
        if (c52052SjA0H == null) {
            c52052SjA0H = AbstractC90174Ip.A0H(c38747IXk, c44101wk, 1954813542);
        }
        c38747IXk.A0C = c52052SjA0H;
        C52052Sj c52052SjA0H2 = c38747IXk.A0A;
        if (c52052SjA0H2 == null) {
            c52052SjA0H2 = AbstractC90174Ip.A0H(c38747IXk, c44101wk, -153942713);
        }
        c38747IXk.A0A = c52052SjA0H2;
        C52052Sj c52052SjA0H3 = c38747IXk.A0B;
        if (c52052SjA0H3 == null) {
            c52052SjA0H3 = AbstractC90174Ip.A0H(c38747IXk, c44101wk, 2111713739);
        }
        c38747IXk.A0B = c52052SjA0H3;
        c45131yYA0W.A01(c38747IXk);
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new IX1();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        C38746IXj c38746IXj = (C38746IXj) super.A0k(z);
        c38746IXj.A06 = AbstractC93754aD.A0R(c38746IXj.A06);
        if (!z) {
            ((AbstractC874845h) c38746IXj).A03 = new IX1();
        }
        return c38746IXj;
    }

    @Override // p000X.AbstractC874845h
    public void A0l(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A0E, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0C, this, c44501xT);
        C52052Sj c52052Sj = this.A0D;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C38746IXj c38746IXj = (C38746IXj) abstractC874845h;
                if (this.A0H == c38746IXj.A0H) {
                    EnumC36982HgW enumC36982HgW = this.A0F;
                    EnumC36982HgW enumC36982HgW2 = c38746IXj.A0F;
                    if (enumC36982HgW != null) {
                        if (enumC36982HgW.equals(enumC36982HgW2)) {
                        }
                    } else if (enumC36982HgW2 != null) {
                        return false;
                    }
                    if (this.A0I == c38746IXj.A0I && this.A00 == c38746IXj.A00 && this.A0J == c38746IXj.A0J) {
                        C89744Gn c89744Gn = this.A07;
                        C89744Gn c89744Gn2 = c38746IXj.A07;
                        if (c89744Gn != null) {
                            if (!c89744Gn.isEquivalentTo(c89744Gn2)) {
                                return false;
                            }
                        } else if (c89744Gn2 != null) {
                            return false;
                        }
                        C89744Gn c89744Gn3 = this.A08;
                        C89744Gn c89744Gn4 = c38746IXj.A08;
                        if (c89744Gn3 != null) {
                            if (!c89744Gn3.isEquivalentTo(c89744Gn4)) {
                                return false;
                            }
                        } else if (c89744Gn4 != null) {
                            return false;
                        }
                        C1GB c1gb = this.A06;
                        C1GB c1gb2 = c38746IXj.A06;
                        if (c1gb != null) {
                            if (!C82753sd.A05(c1gb, c1gb2, z)) {
                                return false;
                            }
                        } else if (c1gb2 != null) {
                            return false;
                        }
                        if (this.A01 == c38746IXj.A01 && this.A02 == c38746IXj.A02) {
                            PaginableList paginableList = this.A05;
                            PaginableList paginableList2 = c38746IXj.A05;
                            if (paginableList != null) {
                                if (!paginableList.equals(paginableList2)) {
                                    return false;
                                }
                            } else if (paginableList2 != null) {
                                return false;
                            }
                            C89744Gn c89744Gn5 = this.A09;
                            C89744Gn c89744Gn6 = c38746IXj.A09;
                            if (c89744Gn5 != null) {
                                if (!c89744Gn5.isEquivalentTo(c89744Gn6)) {
                                    return false;
                                }
                            } else if (c89744Gn6 != null) {
                                return false;
                            }
                            C89744Gn c89744Gn7 = this.A0A;
                            C89744Gn c89744Gn8 = c38746IXj.A0A;
                            if (c89744Gn7 != null) {
                                if (!c89744Gn7.isEquivalentTo(c89744Gn8)) {
                                    return false;
                                }
                            } else if (c89744Gn8 != null) {
                                return false;
                            }
                            C89744Gn c89744Gn9 = this.A0B;
                            C89744Gn c89744Gn10 = c38746IXj.A0B;
                            if (c89744Gn9 != null) {
                                if (!c89744Gn9.isEquivalentTo(c89744Gn10)) {
                                    return false;
                                }
                            } else if (c89744Gn10 != null) {
                                return false;
                            }
                            C4N1 c4n1 = this.A0G;
                            C4N1 c4n12 = c38746IXj.A0G;
                            if (c4n1 != null) {
                                if (!c4n1.equals(c4n12)) {
                                    return false;
                                }
                            } else if (c4n12 != null) {
                                return false;
                            }
                            InterfaceC140006gt interfaceC140006gt = this.A03;
                            InterfaceC140006gt interfaceC140006gt2 = c38746IXj.A03;
                            if (interfaceC140006gt != null) {
                                if (!interfaceC140006gt.equals(interfaceC140006gt2)) {
                                    return false;
                                }
                            } else if (interfaceC140006gt2 != null) {
                                return false;
                            }
                            ViewerContext viewerContext = this.A04;
                            ViewerContext viewerContext2 = c38746IXj.A04;
                            if (viewerContext != null) {
                                if (!viewerContext.equals(viewerContext2)) {
                                    return false;
                                }
                            } else if (viewerContext2 != null) {
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}

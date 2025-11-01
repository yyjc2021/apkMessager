package p000X;

import android.content.res.Configuration;
import android.content.res.Resources;

/* renamed from: X.KZe */
/* loaded from: classes8.dex */
public final class RunnableC43134KZe implements Runnable {
    public static final String __redex_internal_original_name = "FDSListCell$AbstractBuilder$onBuild$$inlined$tracePoint$2";
    public final /* synthetic */ I1F A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ AbstractC88894Cm A03;
    public final /* synthetic */ AbstractC88894Cm A04;
    public final /* synthetic */ AbstractC88894Cm A05;
    public final /* synthetic */ C03G A06;

    public RunnableC43134KZe(I1F i1f, C40334JAd c40334JAd, C41797Jnk c41797Jnk, AbstractC88894Cm abstractC88894Cm, AbstractC88894Cm abstractC88894Cm2, AbstractC88894Cm abstractC88894Cm3, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A06 = c03g;
        this.A00 = i1f;
        this.A01 = c40334JAd;
        this.A04 = abstractC88894Cm;
        this.A03 = abstractC88894Cm2;
        this.A05 = abstractC88894Cm3;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00af A[Catch: all -> 0x0139, TryCatch #0 {all -> 0x0139, blocks: (B:50:0x0000, B:52:0x0017, B:53:0x0019, B:55:0x0051, B:56:0x0055, B:61:0x006d, B:62:0x006f, B:64:0x0073, B:65:0x007a, B:66:0x007f, B:68:0x00ab, B:77:0x00c4, B:79:0x00d5, B:80:0x00d9, B:82:0x00e1, B:84:0x0118, B:85:0x011c, B:88:0x0127, B:89:0x0135, B:70:0x00af, B:76:0x00c2, B:74:0x00b6), top: B:94:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c2 A[Catch: all -> 0x0139, TryCatch #0 {all -> 0x0139, blocks: (B:50:0x0000, B:52:0x0017, B:53:0x0019, B:55:0x0051, B:56:0x0055, B:61:0x006d, B:62:0x006f, B:64:0x0073, B:65:0x007a, B:66:0x007f, B:68:0x00ab, B:77:0x00c4, B:79:0x00d5, B:80:0x00d9, B:82:0x00e1, B:84:0x0118, B:85:0x011c, B:88:0x0127, B:89:0x0135, B:70:0x00af, B:76:0x00c2, B:74:0x00b6), top: B:94:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5 A[Catch: all -> 0x0139, TryCatch #0 {all -> 0x0139, blocks: (B:50:0x0000, B:52:0x0017, B:53:0x0019, B:55:0x0051, B:56:0x0055, B:61:0x006d, B:62:0x006f, B:64:0x0073, B:65:0x007a, B:66:0x007f, B:68:0x00ab, B:77:0x00c4, B:79:0x00d5, B:80:0x00d9, B:82:0x00e1, B:84:0x0118, B:85:0x011c, B:88:0x0127, B:89:0x0135, B:70:0x00af, B:76:0x00c2, B:74:0x00b6), top: B:94:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e1 A[Catch: all -> 0x0139, TryCatch #0 {all -> 0x0139, blocks: (B:50:0x0000, B:52:0x0017, B:53:0x0019, B:55:0x0051, B:56:0x0055, B:61:0x006d, B:62:0x006f, B:64:0x0073, B:65:0x007a, B:66:0x007f, B:68:0x00ab, B:77:0x00c4, B:79:0x00d5, B:80:0x00d9, B:82:0x00e1, B:84:0x0118, B:85:0x011c, B:88:0x0127, B:89:0x0135, B:70:0x00af, B:76:0x00c2, B:74:0x00b6), top: B:94:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0123  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        C41921Jrm c41921JrmA00;
        C40159J2y c40159J2y;
        EnumC41571rt enumC41571rt;
        C37939I1j c37939I1j;
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "render_text_pairing");
            C03G c03g = this.A06;
            I1F i1f = this.A00;
            C41681s6 c41681s6 = ((AbstractC37931I1b) i1f).A04;
            I1A i1aA00 = AbstractC40400JCr.A00(c41681s6);
            EnumC39791Iuy enumC39791Iuy = this.A01.A02;
            if (enumC39791Iuy == null) {
                enumC39791Iuy = EnumC39791Iuy.A04;
            }
            i1aA00.A00 = enumC39791Iuy;
            C37935I1f c37935I1f = new C37935I1f();
            c37935I1f.A02 = i1f.A09.A02;
            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
            Configuration configuration = resourcesA09.getConfiguration();
            C24750yX.A0C(configuration);
            C37938I1i c37938I1i = i1f.A09;
            ((JSV) c37935I1f).A00 = JCP.A00(configuration, ((AbstractC41680Jlf) c37938I1i).A00);
            c37935I1f.A01 = c37938I1i.A01;
            i1aA00.A0s(new C37938I1i(c37935I1f));
            C40878JWg c40878JWg = new C40878JWg();
            AbstractC88894Cm abstractC88894Cm = this.A04;
            c40878JWg.A01 = abstractC88894Cm != null ? abstractC88894Cm.A2N() : null;
            C40159J2y c40159J2y2 = i1f.A04;
            c40878JWg.A03 = EnumC49622Gn.SPACE_BETWEEN;
            i1aA00.A02 = c40878JWg;
            i1aA00.A0B = i1f.A09.A00;
            EnumC41571rt enumC41571rt2 = c40159J2y2 != null ? c40159J2y2.A01 : null;
            boolean z = i1f.A0E;
            if (enumC41571rt2 == null) {
                if (!z) {
                    c41921JrmA00 = C41921Jrm.A00();
                    c41921JrmA00.A06(EnumC41571rt.A0e);
                }
                C37934I1e c37934I1e = new C37934I1e();
                c37934I1e.A02 = i1f.A08.A02;
                i1aA00.A0r(new C37937I1h(c37934I1e));
                C41921Jrm c41921JrmA002 = C41921Jrm.A00();
                Configuration configuration2 = resourcesA09.getConfiguration();
                C24750yX.A0C(configuration2);
                c41921JrmA002.A01 = JCP.A00(configuration2, i1f.A08.A00);
                c40159J2y = i1f.A04;
                if (c40159J2y != null || (enumC41571rt = c40159J2y.A00) == null) {
                    enumC41571rt = !i1f.A0E ? null : EnumC41571rt.A0e;
                }
                c41921JrmA002.A06(enumC41571rt);
                C41921Jrm.A01(c41921JrmA002, i1aA00.A0G);
                C40878JWg c40878JWg2 = new C40878JWg();
                AbstractC88894Cm abstractC88894Cm2 = this.A03;
                c40878JWg2.A00 = abstractC88894Cm2 == null ? abstractC88894Cm2.A2N() : null;
                i1aA00.A01 = c40878JWg2;
                c37939I1j = i1f.A0A;
                if (c37939I1j != null) {
                    C37936I1g c37936I1g = new C37936I1g();
                    c37936I1g.A02 = c37939I1j.A02;
                    Configuration configuration3 = resourcesA09.getConfiguration();
                    C24750yX.A0C(configuration3);
                    C37939I1j c37939I1j2 = i1f.A0A;
                    ((JSV) c37936I1g).A00 = JCP.A00(configuration3, ((AbstractC41680Jlf) c37939I1j2).A00);
                    c37936I1g.A00 = c37939I1j2.A00;
                    c37936I1g.A01 = c37939I1j2.A01;
                    c37936I1g.A03 = c37939I1j2.A03;
                    i1aA00.A0t(new C37939I1j(c37936I1g));
                    C40878JWg c40878JWg3 = new C40878JWg();
                    AbstractC88894Cm abstractC88894Cm3 = this.A05;
                    c40878JWg3.A00 = abstractC88894Cm3 != null ? abstractC88894Cm3.A2N() : null;
                    i1aA00.A03 = c40878JWg3;
                    if (!i1f.A0E) {
                        C41921Jrm c41921JrmA003 = C41921Jrm.A00();
                        c41921JrmA003.A06(EnumC41571rt.A0e);
                        C41921Jrm.A01(c41921JrmA003, i1aA00.A0I);
                    }
                }
                AbstractC36438HSt.A1K(c41797Jnk, i1aA00, "render_text_pairing", c03g);
            }
            c41921JrmA00 = C41921Jrm.A00();
            c41921JrmA00.A06(enumC41571rt2);
            C41921Jrm.A01(c41921JrmA00, i1aA00.A0H);
            C37934I1e c37934I1e2 = new C37934I1e();
            c37934I1e2.A02 = i1f.A08.A02;
            i1aA00.A0r(new C37937I1h(c37934I1e2));
            C41921Jrm c41921JrmA0022 = C41921Jrm.A00();
            Configuration configuration22 = resourcesA09.getConfiguration();
            C24750yX.A0C(configuration22);
            c41921JrmA0022.A01 = JCP.A00(configuration22, i1f.A08.A00);
            c40159J2y = i1f.A04;
            if (c40159J2y != null) {
                if (!i1f.A0E) {
                }
            }
            c41921JrmA0022.A06(enumC41571rt);
            C41921Jrm.A01(c41921JrmA0022, i1aA00.A0G);
            C40878JWg c40878JWg22 = new C40878JWg();
            AbstractC88894Cm abstractC88894Cm22 = this.A03;
            c40878JWg22.A00 = abstractC88894Cm22 == null ? abstractC88894Cm22.A2N() : null;
            i1aA00.A01 = c40878JWg22;
            c37939I1j = i1f.A0A;
            if (c37939I1j != null) {
            }
            AbstractC36438HSt.A1K(c41797Jnk, i1aA00, "render_text_pairing", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "render_text_pairing");
            throw th;
        }
    }
}

package p000X;

import com.facebook.api.feedtype.FeedType;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exw */
/* loaded from: classes7.dex */
public final class C32036Exw extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC38141kx A02;

    public C32036Exw() {
        super("LoggingComponent");
        this.A00 = -2;
    }

    public static C31789EtQ A05(C41681s6 c41681s6) {
        C32036Exw c32036Exw = new C32036Exw();
        C31789EtQ c31789EtQ = new C31789EtQ(c32036Exw, c41681s6, 0, 0);
        c31789EtQ.A03 = new String[]{"childComponent", "trackingCode"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c31789EtQ.A02 = bitSetA1D;
        c31789EtQ.A00 = c32036Exw;
        c31789EtQ.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31789EtQ;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0L() {
        return this.A01;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(NMA.class, ((C32084Eyi) AbstractC165617oR.A0K(c41681s6)).A00);
        c45111yWA00.A03(FeedType.class, null);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C32084Eyi c32084Eyi = (C32084Eyi) AbstractC165617oR.A0K(c41681s6);
        C1GB c1gb = this.A01;
        AbstractC38141kx abstractC38141kx = this.A02;
        AbstractC38141kx abstractC38141kx2 = c32084Eyi.A01;
        NMA nma = c32084Eyi.A00;
        if (nma != null && abstractC38141kx2 != abstractC38141kx) {
            nma.A05(abstractC38141kx);
        }
        C2GO c2goA00 = C2GL.A00(c41681s6);
        c2goA00.A2P(c1gb);
        return c2goA00.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32084Eyi();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        NMA nma;
        C32084Eyi c32084Eyi = (C32084Eyi) abstractC64162vT;
        AbstractC38141kx abstractC38141kx = this.A02;
        NMA nma2 = (NMA) c41681s6.A0L(NMA.class);
        NMA nma3 = null;
        C273418w c273418wA00 = C273318u.A00(101265);
        if (nma2 != null && nma2.A00 != null) {
            nma3 = nma2;
        }
        if (nma3 != null) {
            nma = new NMA(nma3.A03, nma3, nma3.A00, "LC");
        } else {
            nma = new NMA(new C47645Mlo((Ft6) C273418w.A0D(c273418wA00)), null, abstractC38141kx, "LC");
        }
        nma.A05(abstractC38141kx);
        if (abstractC38141kx != null) {
            c32084Eyi.A01 = abstractC38141kx;
        }
        c32084Eyi.A00 = nma;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, null, null, this.A02, null, null, Integer.valueOf(this.A00), C18N.A0g()};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C32036Exw c32036Exw = (C32036Exw) super.makeShallowCopy();
        C1GB c1gb = c32036Exw.A01;
        c32036Exw.A01 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c32036Exw;
    }
}

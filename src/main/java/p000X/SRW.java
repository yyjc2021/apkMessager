package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class SRW extends AbstractC57151Sh4 {
    public boolean A00;
    public final TRs A01;

    public SRW(TRs tRs) {
        C58400TDc c58400TDc = tRs.A03;
        C1ZW.A02(c58400TDc);
        U75 u75 = tRs.A04;
        C1ZW.A02(c58400TDc);
        super.A01 = c58400TDc;
        this.A02 = AnonymousClass001.A0t();
        C58539TMk c58539TMk = new C58539TMk();
        C1ZW.A02(u75);
        c58539TMk.A05 = this;
        c58539TMk.A06 = u75;
        c58539TMk.A03 = 1800000L;
        c58539TMk.A04 = 3024000000L;
        c58539TMk.A08 = AnonymousClass001.A0w();
        c58539TMk.A07 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58539TMk.A0A = true;
        super.A00 = c58539TMk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = tRs;
    }
}

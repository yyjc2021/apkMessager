package p000X;

import com.facebook.graphservice.interfaces.Summary;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hft */
/* loaded from: classes8.dex */
public final class C36943Hft {
    public ENZ A00;
    public final long A02;
    public final C36946Hfw A07;
    public final C0M4 A04 = C271818c.A00(49371);
    public final C0M4 A05 = C271818c.A00(115505);
    public final C0M4 A03 = C271818c.A00(49375);
    public final C36945Hfv A06 = new C36945Hfv();
    public boolean A01 = false;

    public C36943Hft() {
        this.A02 = ((C0Js) C272118f.A01(65750)).now();
        this.A07 = new C36946Hfw();
    }

    public static J36 A00(C36791HdL c36791HdL) {
        C152567Br c152567Br;
        if (c36791HdL == null || (c152567Br = c36791HdL.A06) == null || c152567Br.A00() == null) {
            return null;
        }
        String strA00 = c152567Br.A00();
        J36 j36 = new J36();
        j36.A00 = strA00;
        j36.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j36;
    }

    public static void A01(InterfaceC140006gt interfaceC140006gt, J36 j36, C36791HdL c36791HdL, C139996gs c139996gs, long j, long j2) {
        InterfaceC140006gt interfaceC140006gtA01;
        C4N1 c4n1 = c36791HdL.A05;
        if (c4n1 != null && (interfaceC140006gtA01 = c139996gs.A01(C139996gs.A00(c4n1, "hot"))) != null) {
            interfaceC140006gtA01.DD5("hot");
        }
        Summary summary = c36791HdL.A04;
        String str = "LOCAL";
        if (summary != null) {
            String str2 = summary.source;
            if (str2.equals("cache")) {
                str = "CACHE";
            } else if (str2.equals("network")) {
                str = "NETWORK";
            }
        }
        InterfaceC140006gt interfaceC140006gtA02 = c139996gs.A02(c4n1);
        if (interfaceC140006gtA02 != null) {
            interfaceC140006gtA02.Bia("datafetch_prefetch_source", str);
        }
        interfaceC140006gt.CiN(summary, j36.A00, j, j2, c36791HdL.A01(), c36791HdL.A0A);
    }

    public static void A02(InterfaceC140006gt interfaceC140006gt, J36 j36, C36791HdL c36791HdL, C36943Hft c36943Hft, long j, boolean z, boolean z2) {
        C36946Hfw c36946Hfw = c36943Hft.A07;
        AtomicBoolean atomicBoolean = c36946Hfw.A02;
        if (!atomicBoolean.get()) {
            C40215J5e c40215J5e = new C40215J5e();
            c40215J5e.A01 = interfaceC140006gt;
            c40215J5e.A02 = j36;
            c40215J5e.A03 = z;
            c40215J5e.A04 = z2;
            c40215J5e.A00 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c36946Hfw.A00 = c40215J5e;
            ConcurrentMap concurrentMap = c36946Hfw.A01;
            interfaceC140006gt.BiY("loading_components_count", concurrentMap.size());
            if (concurrentMap.isEmpty() && c36946Hfw.A00 != null && atomicBoolean.compareAndSet(false, true)) {
                C40215J5e c40215J5e2 = c36946Hfw.A00;
                c40215J5e2.A01.Bib("final_loading_completion", true);
                InterfaceC140006gt interfaceC140006gt2 = c40215J5e2.A01;
                interfaceC140006gt2.BiY("final_loading_components_count", concurrentMap.size());
                C36945Hfv c36945Hfv = new C36945Hfv();
                C36945Hfv.A00(interfaceC140006gt2, null, EnumC36982HgW.FROM_NETWORK, c40215J5e2.A02, c36945Hfv, c40215J5e2.A00, c40215J5e2.A03, c40215J5e2.A04);
            }
        }
        if (!c36791HdL.A09 || c36791HdL.A01 == -1) {
            return;
        }
        interfaceC140006gt.CkP(j36.A00);
    }

    public void A03(InterfaceC140006gt interfaceC140006gt, ENZ enz) {
        C36791HdL c36791HdL = enz.A03;
        C139996gs c139996gs = (C139996gs) this.A04.get();
        if (interfaceC140006gt == null && c36791HdL != null) {
            interfaceC140006gt = c139996gs.A02(c36791HdL.A05);
        }
        J36 j36A00 = A00(c36791HdL);
        if (interfaceC140006gt != null) {
            Throwable th = enz.A05;
            if (th != null && enz.A02 == null) {
                interfaceC140006gt.ATA(th.getMessage());
            } else if (j36A00 != null) {
                this.A06.A02(interfaceC140006gt, AbstractC41114JcN.A00(enz), j36A00);
            }
        }
    }
}

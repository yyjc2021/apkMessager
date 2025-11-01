package p000X;

import com.facebook.quicklog.healthcounters.data.MarkerHealthCounter;
import com.facebook.quicklog.healthcounters.data.MarkerHealthCounterReport;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* renamed from: X.R8h, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54499R8h implements InterfaceC55700Rn1 {
    public final C1RR A00;
    public final Function0 A01;

    public C54499R8h(C1RR c1rr, Function0 function0) {
        C24750yX.A0G(c1rr, 1);
        this.A00 = c1rr;
        this.A01 = function0;
    }

    @Override // p000X.InterfaceC55700Rn1
    public void DJi() {
        MarkerHealthCounterReport markerHealthCounterReport = (MarkerHealthCounterReport) this.A01.invoke();
        if (markerHealthCounterReport.counters.isEmpty() && markerHealthCounterReport.lossCount == 0) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(this.A00.A00, "qpl_health_counters");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("d", Long.valueOf(markerHealthCounterReport.lossCount));
            c62112rgA0A.A7f("u", UUID.randomUUID().toString());
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (MarkerHealthCounter markerHealthCounter : markerHealthCounterReport.counters) {
                C51606OwC c51606OwC = new C51606OwC();
                c51606OwC.A05("i", Integer.valueOf(markerHealthCounter.markerId));
                c51606OwC.A06("d", C18N.A0l(markerHealthCounter.droppedCount));
                c51606OwC.A06("e", C18N.A0l(markerHealthCounter.endCount));
                c51606OwC.A06(OG9.__redex_internal_original_name, C18N.A0l(markerHealthCounter.logToFalcoCount));
                c51606OwC.A06(MDo.__redex_internal_original_name, C18N.A0l(markerHealthCounter.sampledCount));
                c51606OwC.A06(MDp.__redex_internal_original_name, C18N.A0l(markerHealthCounter.startCount));
                arrayListA0t.add(c51606OwC);
            }
            c62112rgA0A.A7u("c", arrayListA0t);
            c62112rgA0A.Beo();
        }
    }
}

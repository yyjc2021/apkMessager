package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.storage.bigfoot.apps.fbapps.FBAppsAvailableSpaceMonitor;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NF8 {
    public final C0M4 A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;

    public NF8(int i) {
    }

    public Map A00() {
        C0M4 c0m4 = this.A02;
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
        HashMap mapA0w = AnonymousClass001.A0w();
        boolean z = true;
        try {
            quickPerformanceLoggerA0V.markerStart(44236804);
            QuickPerformanceLogger quickPerformanceLoggerA0V2 = C18N.A0V(c0m4);
            try {
                quickPerformanceLoggerA0V2.markerStart(44236801);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Context contextA00 = FbInjector.A00();
                AbstractC93744aC.A17(FbInjector.A00());
                C0M4 c0m42 = this.A00;
                if (C18N.A1X(C1CO.A09(c0m42), 36311921263710302L)) {
                    arrayListA0t.add((FBAppsAvailableSpaceMonitor) C272118f.A01(49425));
                }
                AbstractC272018e.A05(164298);
                M1V m1v = new M1V(contextA00);
                C24750yX.A0G(contextA00, 1);
                MYJ myj = new MYJ();
                myj.A04 = m1v;
                myj.A00 = 2L;
                myj.A01 = AbstractC22353AkE.A08(contextA00);
                myj.A08 = AnonymousClass001.A0w();
                myj.A03 = ECG.A0M();
                myj.A02 = AbstractC22352AkD.A0J(contextA00, 49202);
                myj.A00 = 2L;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                O0M o0m = new O0M();
                o0m.A01 = "filetree";
                o0m.A00 = myj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(o0m);
                O0I o0i = new O0I();
                o0i.A00 = contextA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(o0i);
                c0m42.get();
                String strA0v = C18N.A0v(AbstractC93764aE.A0K(), 36874871216931272L);
                String[] strArrSplit = O0L.A02;
                if (!AbstractC44814L6t.A1Y(strA0v)) {
                    strArrSplit = strA0v.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                }
                C24750yX.A0G(strArrSplit, 2);
                O0L o0l = new O0L();
                o0l.A00 = contextA00;
                o0l.A01 = strArrSplit;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(o0l);
                O0J o0j = new O0J();
                o0j.A00 = contextA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(o0j);
                if (C18N.A1X(C1CO.A09(c0m42), 36311921263579228L)) {
                    Map mapA00 = myj.A00();
                    O0K o0k = new O0K();
                    o0k.A00 = contextA00;
                    o0k.A01 = mapA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(o0k);
                }
                quickPerformanceLoggerA0V2.markerEnd(44236801, (short) 2);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    OX4 ox4 = (OX4) it.next();
                    String strBcz = ox4.Bcz();
                    quickPerformanceLoggerA0V.markerPoint(44236804, AbstractC10760Rg.A0Z("start_", strBcz));
                    if (mapA0w.containsKey(strBcz)) {
                        AbstractC17300kB.A07("FBBigFoot", AbstractC10760Rg.A0Z("Provider keys must be unique. Conflict on key: ", strBcz));
                    } else {
                        try {
                            try {
                                HashMap mapCjV = ox4.CjV();
                                if (mapCjV != null && !mapCjV.isEmpty()) {
                                    mapA0w.put(strBcz, mapCjV);
                                }
                                quickPerformanceLoggerA0V.markerPoint(44236804, AbstractC10760Rg.A0Z("end_", strBcz));
                            } catch (Exception e) {
                                z = false;
                                C18N.A0I(this.A03).softReport("FBBigFoot", "Failed gathering footprint information", e);
                                Map mapEmptyMap = Collections.emptyMap();
                                quickPerformanceLoggerA0V.markerPoint(44236804, AbstractC10760Rg.A0Z("end_", strBcz));
                                quickPerformanceLoggerA0V.markerEnd(44236804, (short) 3);
                                return mapEmptyMap;
                            }
                        } catch (Throwable th) {
                            quickPerformanceLoggerA0V.markerPoint(44236804, AbstractC10760Rg.A0Z("end_", strBcz));
                            throw th;
                        }
                    }
                }
                quickPerformanceLoggerA0V.markerEnd(44236804, (short) 2);
                return mapA0w;
            } catch (Throwable th2) {
                quickPerformanceLoggerA0V2.markerEnd(44236801, (short) 2);
                throw th2;
            }
        } catch (Throwable th3) {
            quickPerformanceLoggerA0V.markerEnd(44236804, z ? (short) 2 : (short) 3);
            throw th3;
        }
    }

    public NF8() {
        this.A01 = AbstractC36436HSr.A0Y();
        this.A02 = AbstractC36436HSr.A0X();
        this.A03 = AbstractC93744aC.A0G();
        this.A00 = C271918d.A00(49202);
    }
}

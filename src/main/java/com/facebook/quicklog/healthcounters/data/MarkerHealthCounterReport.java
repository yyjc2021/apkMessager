package com.facebook.quicklog.healthcounters.data;

import java.util.List;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class MarkerHealthCounterReport extends C0JW {
    public final List counters;
    public final long lossCount;

    public MarkerHealthCounterReport(List list, long j) {
        C24750yX.A0G(list, 1);
        this.counters = list;
        this.lossCount = j;
    }

    public static /* synthetic */ MarkerHealthCounterReport copy$default(MarkerHealthCounterReport markerHealthCounterReport, List list, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            list = markerHealthCounterReport.counters;
        }
        if ((i & 2) != 0) {
            j = markerHealthCounterReport.lossCount;
        }
        C24750yX.A0G(list, 0);
        return new MarkerHealthCounterReport(list, j);
    }

    public final List component1() {
        return this.counters;
    }

    public final long component2() {
        return this.lossCount;
    }

    public final MarkerHealthCounterReport copy(List list, long j) {
        C24750yX.A0G(list, 0);
        return new MarkerHealthCounterReport(list, j);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MarkerHealthCounterReport) {
                MarkerHealthCounterReport markerHealthCounterReport = (MarkerHealthCounterReport) obj;
                if (!C24750yX.areEqual(this.counters, markerHealthCounterReport.counters) || this.lossCount != markerHealthCounterReport.lossCount) {
                }
            }
            return false;
        }
        return true;
    }

    public final List getCounters() {
        return this.counters;
    }

    public final long getLossCount() {
        return this.lossCount;
    }

    public int hashCode() {
        return C18N.A06(this.counters) + C18O.A00(this.lossCount);
    }

    public String toString() {
        return super.toString();
    }
}

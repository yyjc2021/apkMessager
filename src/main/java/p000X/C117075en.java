package p000X;

import java.util.HashMap;
import java.util.Set;

/* renamed from: X.5en, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117075en implements InterfaceC164197lk {
    public Set A00;

    @Override // p000X.InterfaceC164197lk
    public HashMap AGm(int i) {
        C118525i5 c118525i5;
        long jA00;
        HashMap map = new HashMap();
        long j = 0;
        long j2 = 0;
        for (EnumC117085eo enumC117085eo : this.A00) {
            synchronized (enumC117085eo.mSurfaceValues) {
                c118525i5 = (C118525i5) enumC117085eo.mSurfaceValues.remove(Integer.valueOf(i));
            }
            if (c118525i5 != null) {
                C0G0 c0g0 = c118525i5.A00.A02;
                String strA00 = c0g0.A00();
                if (c0g0 == C0G0.A08) {
                    C10460Pt c10460Pt = c118525i5.A00;
                    C10460Pt c10460Pt2 = c118525i5.A01;
                    if (c10460Pt2 != null && C10460Pt.A00(c10460Pt2, c10460Pt) == c10460Pt2) {
                        c10460Pt = c10460Pt2;
                    }
                    C10460Pt c10460Pt3 = c118525i5.A02;
                    if (c10460Pt3 != null && C10460Pt.A00(c10460Pt3, c10460Pt) == c10460Pt3) {
                        c10460Pt = c10460Pt3;
                    }
                    if (c10460Pt.A00 <= 4194304) {
                        jA00 = 0;
                    }
                } else {
                    C10460Pt c10460Pt4 = c118525i5.A01;
                    long j3 = c10460Pt4 != null ? c10460Pt4.A00 : -1L;
                    long j4 = c118525i5.A00.A00;
                    j += j3 - j4;
                    jA00 = enumC117085eo.A00() - j4;
                    j2 += jA00;
                }
                String strA0k = AbstractC10760Rg.A0k("worst_", strA00, "_kb");
                C10460Pt c10460Pt5 = c118525i5.A00;
                C10460Pt c10460Pt6 = c118525i5.A01;
                if (c10460Pt6 != null && C10460Pt.A00(c10460Pt6, c10460Pt5) == c10460Pt6) {
                    c10460Pt5 = c10460Pt6;
                }
                C10460Pt c10460Pt7 = c118525i5.A02;
                if (c10460Pt7 != null && C10460Pt.A00(c10460Pt7, c10460Pt5) == c10460Pt7) {
                    c10460Pt5 = c10460Pt7;
                }
                map.put(strA0k, Long.valueOf(c10460Pt5.A00));
                String strA0k2 = AbstractC10760Rg.A0k("start_", strA00, "_kb");
                long j5 = c118525i5.A00.A00;
                map.put(strA0k2, Long.valueOf(j5));
                String strA0k3 = AbstractC10760Rg.A0k("end_", strA00, "_kb");
                C10460Pt c10460Pt8 = c118525i5.A01;
                map.put(strA0k3, Long.valueOf(c10460Pt8 != null ? c10460Pt8.A00 : -1L));
                String strA0k4 = AbstractC10760Rg.A0k("accum_", strA00, "_kb");
                C10460Pt c10460Pt9 = c118525i5.A01;
                map.put(strA0k4, Long.valueOf((c10460Pt9 != null ? c10460Pt9.A00 : -1L) - j5));
                map.put(AbstractC10760Rg.A0k("accum_", strA00, "_after_exit_kb"), Long.valueOf(jA00));
            }
        }
        map.put("total_surface_accum_kb", Long.valueOf(j));
        map.put("total_surface_accum_after_exit_kb", Long.valueOf(j2));
        return map;
    }

    @Override // p000X.InterfaceC164197lk
    public void ARz(int i) {
        for (EnumC117085eo enumC117085eo : this.A00) {
            C10460Pt c10460Pt = new C10460Pt(enumC117085eo.mMemoryTimelineMetric, enumC117085eo.A00());
            C118525i5 c118525i5 = new C118525i5();
            c118525i5.A00 = c10460Pt;
            synchronized (enumC117085eo.mSurfaceValues) {
                HashMap map = enumC117085eo.mSurfaceValues;
                Integer numValueOf = Integer.valueOf(i);
                map.put(numValueOf, c118525i5);
                enumC117085eo.mEnteredSurfaceIds.add(numValueOf);
            }
        }
    }

    @Override // p000X.InterfaceC164197lk
    public void ASo(int i) {
        C118525i5 c118525i5;
        for (EnumC117085eo enumC117085eo : this.A00) {
            synchronized (enumC117085eo.mSurfaceValues) {
                HashMap map = enumC117085eo.mSurfaceValues;
                Integer numValueOf = Integer.valueOf(i);
                c118525i5 = (C118525i5) map.get(numValueOf);
                enumC117085eo.mEnteredSurfaceIds.remove(numValueOf);
            }
            if (c118525i5 != null) {
                c118525i5.A01 = new C10460Pt(enumC117085eo.mMemoryTimelineMetric, enumC117085eo.A00());
            }
        }
    }
}

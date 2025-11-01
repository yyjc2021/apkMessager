package p000X;

import android.util.LruCache;
import com.facebook.memorytimeline.MemoryTimeline;
import java.util.HashMap;

/* renamed from: X.5es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117125es implements InterfaceC164197lk {
    public int A00;
    public LruCache A01;
    public LruCache A02;
    public MemoryTimeline A03;

    @Override // p000X.InterfaceC164197lk
    public HashMap AGm(int i) {
        C10460Pt c10460Pt;
        C10470Pv c10470PvA00 = C80833p0.A00(EnumC10440Pr.A00, (C80833p0) this.A03, this.A00, false);
        HashMap map = new HashMap();
        LruCache lruCache = this.A01;
        Integer numValueOf = Integer.valueOf(i);
        C10470Pv c10470Pv = (C10470Pv) lruCache.remove(numValueOf);
        C10470Pv c10470Pv2 = (C10470Pv) this.A02.remove(numValueOf);
        if (c10470Pv != null && c10470Pv2 != null) {
            HashMap map2 = new HashMap();
            for (C10460Pt c10460Pt2 : c10470Pv2.A00) {
                map2.put(c10460Pt2.A02, c10460Pt2);
            }
            HashMap map3 = new HashMap();
            for (C10460Pt c10460Pt3 : c10470PvA00.A00) {
                map3.put(c10460Pt3.A02, c10460Pt3);
            }
            for (C10460Pt c10460Pt4 : c10470Pv.A00) {
                C0G0 c0g0 = c10460Pt4.A02;
                if (c0g0 != C0G0.A0X && c0g0 != C0G0.A08 && c0g0 != C0G0.A0u && (c10460Pt = (C10460Pt) map2.get(c0g0)) != null) {
                    String strA0x = AbstractC10760Rg.A0x("_", c0g0.A00(), "_", C0QY.A00(c0g0.A01));
                    long j = c10460Pt4.A00;
                    long j2 = c10460Pt.A00;
                    map.put(AbstractC10760Rg.A0Z("start", strA0x), Long.valueOf(j));
                    map.put(AbstractC10760Rg.A0Z("end", strA0x), Long.valueOf(j2));
                    map.put(AbstractC10760Rg.A0Z("accum", strA0x), Long.valueOf(j2 - j));
                    C10460Pt c10460Pt5 = (C10460Pt) map3.get(c0g0);
                    if (c10460Pt5 != null) {
                        map.put(AbstractC10760Rg.A0Z("after", strA0x), Long.valueOf(c10460Pt5.A00 - j2));
                    }
                }
            }
        }
        return map;
    }

    @Override // p000X.InterfaceC164197lk
    public void ARz(int i) {
        MemoryTimeline memoryTimeline = this.A03;
        this.A01.put(Integer.valueOf(i), C80833p0.A00(EnumC10440Pr.A01, (C80833p0) memoryTimeline, this.A00, false));
    }

    @Override // p000X.InterfaceC164197lk
    public void ASo(int i) {
        MemoryTimeline memoryTimeline = this.A03;
        this.A02.put(Integer.valueOf(i), C80833p0.A00(EnumC10440Pr.A02, (C80833p0) memoryTimeline, this.A00, false));
    }
}

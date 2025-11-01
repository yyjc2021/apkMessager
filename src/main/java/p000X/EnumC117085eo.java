package p000X;

import android.os.Debug;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.memorytimeline.MemoryTimeline;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: X.5eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class EnumC117085eo implements InterfaceC24070ws {
    public static final EnumC117085eo A00;
    public static final EnumC117085eo A01;
    public static final EnumC117085eo A02;
    public final C0G0 mMemoryTimelineMetric;
    public final HashMap mSurfaceValues = AnonymousClass001.A0w();
    public final HashSet mEnteredSurfaceIds = AnonymousClass001.A0x();

    static {
        final C0G0 c0g0 = C0G0.A0X;
        A01 = new EnumC117085eo(c0g0) { // from class: X.5ep
            @Override // p000X.InterfaceC24070ws
            public int BAU() {
                return 1;
            }
        };
        final C0G0 c0g02 = C0G0.A0u;
        A02 = new EnumC117085eo(c0g02) { // from class: X.5eq
            @Override // p000X.InterfaceC24070ws
            public int BAU() {
                return 4;
            }
        };
        final C0G0 c0g03 = C0G0.A08;
        A00 = new EnumC117085eo(c0g03) { // from class: X.5er
            @Override // p000X.InterfaceC24070ws
            public int BAU() {
                return 8;
            }
        };
    }

    public EnumC117085eo(C0G0 c0g0, String str, int i) {
        this.mMemoryTimelineMetric = c0g0;
    }

    public long A00() {
        long jFreeMemory;
        if (this instanceof C117115er) {
            long[] jArr = new long[1];
            AbstractC17930lJ.A01("/proc/self/statm", C80713oo.A02, jArr);
            return jArr[0] * C80713oo.A01;
        }
        if (this instanceof C117105eq) {
            jFreeMemory = Debug.getNativeHeapAllocatedSize();
        } else {
            Runtime runtime = Runtime.getRuntime();
            jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
        }
        return jFreeMemory / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
    }

    @Override // p000X.InterfaceC24070ws
    public void C3b(C0QZ c0qz) {
    }

    @Override // p000X.InterfaceC24070ws
    public void CHT(MemoryTimeline memoryTimeline, C10470Pv c10470Pv) {
        C10460Pt c10460Pt;
        for (C10460Pt c10460Pt2 : c10470Pv.A00) {
            if (this.mMemoryTimelineMetric.equals(c10460Pt2.A02)) {
                synchronized (this.mSurfaceValues) {
                    Iterator it = this.mEnteredSurfaceIds.iterator();
                    while (it.hasNext()) {
                        C118525i5 c118525i5 = (C118525i5) this.mSurfaceValues.get((Integer) it.next());
                        if (c118525i5 != null && ((c10460Pt = c118525i5.A02) == null || C10460Pt.A00(c10460Pt, c10460Pt2) == c10460Pt2)) {
                            c118525i5.A02 = c10460Pt2;
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC24070ws
    public boolean DLO() {
        return true;
    }
}

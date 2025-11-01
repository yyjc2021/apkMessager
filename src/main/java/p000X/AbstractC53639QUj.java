package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.QUj */
/* loaded from: classes10.dex */
public abstract class AbstractC53639QUj {
    public static final int A00 = (int) TimeUnit.MICROSECONDS.convert(10, TimeUnit.MILLISECONDS);

    public static final float A00(List list, TimeUnit timeUnit, long j, boolean z) {
        float fPow;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            float f = 1.0f;
            while (it.hasNext()) {
                MediaEffect mediaEffect = (MediaEffect) it.next();
                if (mediaEffect instanceof P6T) {
                    P6T p6t = (P6T) mediaEffect;
                    if (p6t.A01.isEmpty()) {
                        fPow = p6t.A00;
                    } else {
                        TreeMap treeMap = p6t.A01;
                        C24750yX.A0K(treeMap, "null cannot be cast to non-null type java.util.TreeMap<kotlin.Long, com.facebook.videolite.transcoder.base.composition.effects.audio.VolumeEffect.VolumeKeyframe>");
                        float f2 = p6t.A00;
                        C24750yX.A0G(treeMap, 1);
                        Long lValueOf = Long.valueOf(j);
                        Object objFloorKey = treeMap.floorKey(lValueOf);
                        if (objFloorKey == null) {
                            objFloorKey = treeMap.firstKey();
                        }
                        Object objHigherKey = treeMap.higherKey(lValueOf);
                        if (objHigherKey == null) {
                            objHigherKey = treeMap.lastKey();
                        }
                        treeMap.get(objFloorKey);
                        treeMap.get(objHigherKey);
                        treeMap.get(objHigherKey);
                        C24750yX.areEqual(objFloorKey, objHigherKey);
                        fPow = f2 * 1.0f;
                    }
                } else if (mediaEffect instanceof P6N) {
                    P6N p6n = (P6N) mediaEffect;
                    if (((int) (p6n.A01 * 100.0f)) / 100.0f > 1.0f || ((int) (p6n.A00 * 100.0f)) / 100.0f > 1.0f) {
                        C51764P1g c51764P1g = p6n.A02;
                        if (c51764P1g == null) {
                            throw AnonymousClass001.A0L("Must provide the timeRange for fade effects.");
                        }
                        TimeUnit timeUnit2 = TimeUnit.MICROSECONDS;
                        long jA02 = c51764P1g.A02(timeUnit2);
                        long jA01 = c51764P1g.A01(timeUnit2);
                        long jConvert = timeUnit2.convert(j, timeUnit);
                        float f3 = p6n.A00;
                        float f4 = p6n.A01;
                        float fLog10 = f3 == 0.0f ? -40.0f : f3 <= 0.0f ? Float.NEGATIVE_INFINITY : ((float) Math.log10(f3)) * 20.0f;
                        double dLog10 = (((fLog10 - r10) / (jA01 - jA02)) * (jConvert - jA02)) + (f4 == 0.0f ? -40.0f : f4 <= 0.0f ? Float.NEGATIVE_INFINITY : ((float) Math.log10(f4)) * 20.0f);
                        fPow = (float) ((dLog10 == Double.NEGATIVE_INFINITY ? 0.0d : Math.pow(10.0d, dLog10 * 0.05d)) / Math.max(f4, f3));
                    } else {
                        C51764P1g c51764P1g2 = p6n.A02;
                        if (c51764P1g2 == null) {
                            throw AnonymousClass001.A0L("Must provide the timeRange for fade effects.");
                        }
                        TimeUnit timeUnit3 = TimeUnit.MICROSECONDS;
                        long jA022 = c51764P1g2.A02(timeUnit3);
                        long jA012 = c51764P1g2.A01(timeUnit3);
                        long jConvert2 = timeUnit3.convert(j, timeUnit);
                        int i = A00;
                        float f5 = p6n.A00;
                        float f6 = p6n.A01;
                        float f7 = f5 - f6;
                        float fAbs = ((float) (Math.abs(f7) / (((int) (jA012 - jA022)) / i))) * (((int) Math.abs(jConvert2 - jA022)) / i);
                        fPow = f7 >= 0.0f ? f6 + fAbs : f6 - fAbs;
                    }
                } else {
                    fPow = 1.0f;
                }
                f *= fPow;
            }
            if (z || f <= 1.0f) {
                return f;
            }
        }
        return 1.0f;
    }
}

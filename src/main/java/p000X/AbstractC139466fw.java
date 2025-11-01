package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.AbstractMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.6fw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC139466fw {
    public static final ConcurrentHashMap A00 = new ConcurrentHashMap();
    public static final AwakeTimeSinceBootClock A01;

    static {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C24750yX.A0C(awakeTimeSinceBootClock);
        A01 = awakeTimeSinceBootClock;
    }

    public static final void A00(EnumC139456fv enumC139456fv, String str) {
        long jNow = A01.now();
        ConcurrentHashMap concurrentHashMap = A00;
        if (!concurrentHashMap.containsKey(enumC139456fv)) {
            concurrentHashMap.put(enumC139456fv, new ConcurrentHashMap());
        }
        AbstractMap abstractMap = (AbstractMap) concurrentHashMap.get(enumC139456fv);
        if (abstractMap != null) {
            Number number = (Number) abstractMap.get(str);
            if (number == null || jNow <= number.longValue()) {
                abstractMap.put(str, Long.valueOf(jNow));
                if (abstractMap.size() > 200) {
                    Set setKeySet = abstractMap.keySet();
                    C24750yX.A0C(setKeySet);
                    abstractMap.remove(AbstractC12100Xa.A0N(setKeySet));
                }
            }
        }
    }
}

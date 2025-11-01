package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.18k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC272618k {
    public static final ConcurrentHashMap A00 = new ConcurrentHashMap(500);

    @NeverInline
    public static Integer A00(Integer num) {
        ConcurrentHashMap concurrentHashMap = A00;
        concurrentHashMap.putIfAbsent(num, num);
        return (Integer) concurrentHashMap.get(num);
    }
}

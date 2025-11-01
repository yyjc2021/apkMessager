package p000X;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.11j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C254711j {
    public Context A00;
    public C071709r A01;
    public ConcurrentHashMap A02;

    public C11L A00(Class cls, String str) {
        Object objA02 = null;
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i >= 3) {
                C18960nH.A0O("SystemServiceManager", "Cannot get system service after MAX_RETRIES: %s", cls.getName());
                break;
            }
            ConcurrentHashMap concurrentHashMap = this.A02;
            objA02 = concurrentHashMap.get(cls);
            if (objA02 == null && (objA02 = this.A01.A02(this.A00, cls, str)) != null) {
                concurrentHashMap.putIfAbsent(cls, objA02);
            }
            i = i2;
            if (objA02 != null) {
                break;
            }
        }
        return C11L.A00(objA02);
    }
}

package p000X;

import com.facebook.mobileconfig.MobileConfigCxxLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.4hB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC97404hB {
    public static MobileConfigCxxLogger A00;
    public static final Set A01 = Collections.newSetFromMap(new ConcurrentHashMap());

    @NeverInline
    public static void A00(String str, String str2) {
        if (A00 != null) {
            Set set = A01;
            if (set.contains("DiskCorruptionError")) {
                return;
            }
            set.add("DiskCorruptionError");
            if (A00 != null) {
                C74713be c74713be = new C74713be("DiskCorruptionError", str, str2);
                A00.logEvent(C18M.A00(1811), c74713be);
            }
        }
    }
}

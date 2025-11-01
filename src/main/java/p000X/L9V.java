package p000X;

import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public abstract class L9V {
    public static final boolean A02;
    public static final AtomicReference A01 = new AtomicReference();
    public static final Map A00 = new ConcurrentHashMap();

    static {
        boolean z;
        Properties properties = System.getProperties();
        if (properties.containsKey("rx2.purge-enabled")) {
            z = Boolean.parseBoolean(properties.getProperty("rx2.purge-enabled"));
            if (z) {
            }
            A02 = z;
        }
        z = true;
        if (properties.containsKey("rx2.purge-period-seconds")) {
            try {
                Integer.parseInt(properties.getProperty("rx2.purge-period-seconds"));
            } catch (NumberFormatException unused) {
            }
        }
        A02 = z;
    }
}

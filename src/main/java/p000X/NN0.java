package p000X;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NN0 {
    public static final NN0 A01 = new NN0(true);
    public static volatile NN0 A02;
    public final Map A00;

    public NN0(boolean z) {
        this.A00 = Collections.emptyMap();
    }

    public static NN0 A00() {
        NN0 nn0A00;
        NN0 nn0 = A02;
        if (nn0 != null) {
            return nn0;
        }
        synchronized (NN0.class) {
            nn0A00 = A02;
            if (nn0A00 == null) {
                nn0A00 = AbstractC48461N6b.A00();
                A02 = nn0A00;
            }
        }
        return nn0A00;
    }

    public NN0() {
        this.A00 = AnonymousClass001.A0w();
    }
}

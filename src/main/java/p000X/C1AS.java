package p000X;

import java.util.logging.Logger;

/* renamed from: X.1AS */
/* loaded from: classes2.dex */
public abstract class C1AS {
    public static final C1AS $redex_init_class = null;

    static {
        synchronized (C1AT.class) {
            if (!C1AT.A00.getAndSet(true)) {
                Logger.getLogger(C1AV.class.getName()).addHandler(C1AT.A01);
            }
        }
    }
}

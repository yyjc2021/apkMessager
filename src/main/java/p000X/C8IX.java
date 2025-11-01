package p000X;

import androidx.window.extensions.WindowExtensionsProvider;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.8IX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8IX {
    static {
        Map map = C08O.A03;
        AbstractC069208n.A01(C8IX.class);
    }

    @NeverInline
    public static final int A00() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return 0;
        }
    }
}

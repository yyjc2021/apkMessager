package p000X;

import android.app.ActivityManager;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class AYB extends C0RQ implements Function0 {
    public static final AYB A00 = new AYB();

    public AYB() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Object systemService = C21071A1d.A00.getSystemService("activity");
        if (systemService instanceof ActivityManager) {
            return systemService;
        }
        return null;
    }
}

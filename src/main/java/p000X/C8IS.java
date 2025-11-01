package p000X;

import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8IS */
/* loaded from: classes5.dex */
public final class C8IS extends C0RQ implements Function0 {
    public static final C8IS A00 = new C8IS();

    public C8IS() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        WindowLayoutComponent windowLayoutComponentA01;
        try {
            ClassLoader classLoader = C8IQ.class.getClassLoader();
            if (classLoader == null || (windowLayoutComponentA01 = new C8IV(new C8IU(classLoader), classLoader).A01()) == null) {
                return null;
            }
            C8IU c8iu = new C8IU(classLoader);
            int iA00 = C8IX.A00();
            return iA00 >= 2 ? new C21103A8k(windowLayoutComponentA01) : iA00 == 1 ? new C21104A8l(c8iu, windowLayoutComponentA01) : new C21102A8j();
        } catch (Throwable unused) {
            C8IR c8ir = C8IR.A02;
            return null;
        }
    }
}

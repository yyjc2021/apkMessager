package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.0zO */
/* loaded from: classes.dex */
public final class C0zO extends C0RQ implements Function0 {
    public static final C0zO A00 = new C0zO();

    public C0zO() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        try {
            Class cls = (Class) C0zQ.A00.getValue();
            if (cls != null) {
                return cls.getMethod("stop", null);
            }
        } catch (Exception unused) {
        }
        return null;
    }
}

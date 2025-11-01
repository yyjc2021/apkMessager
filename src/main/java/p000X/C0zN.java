package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.0zN */
/* loaded from: classes.dex */
public final class C0zN extends C0RQ implements Function0 {
    public static final C0zN A00 = new C0zN();

    public C0zN() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        try {
            Class cls = (Class) C0zQ.A00.getValue();
            if (cls != null) {
                return cls.getMethod("start", InterfaceC12730ah.class);
            }
        } catch (Exception unused) {
        }
        return null;
    }
}

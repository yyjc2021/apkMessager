package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.0Qt, reason: invalid class name */
/* loaded from: classes.dex */
public abstract /* synthetic */ class C0Qt {
    public static final InterfaceC17500kW A00(InterfaceC17500kW interfaceC17500kW, final long j) {
        if (j >= 0) {
            return j == 0 ? interfaceC17500kW : new C10670Qw(new C10660Qv(null, new Function1() { // from class: X.0Qu
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Long.valueOf(j);
                }
            }, interfaceC17500kW));
        }
        throw AnonymousClass001.A0L("Debounce timeout should not be negative");
    }
}

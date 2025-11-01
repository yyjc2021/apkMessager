package p000X;

import java.util.function.UnaryOperator;

/* renamed from: X.Dit, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28918Dit implements UnaryOperator {
    public final /* synthetic */ C4D0 A00;

    public C28918Dit(C4D0 c4d0) {
        this.A00 = c4d0;
    }

    @Override // java.util.function.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        AbstractC22357AkI.A1V((InterfaceC880948m) obj);
        return this.A00.getCoroutineContext().get(InterfaceC880948m.A00);
    }
}

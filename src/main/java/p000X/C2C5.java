package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.2C5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2C5 extends C4MX {
    public final Function1 A00;

    public C2C5(Function1 function1) {
        this.A00 = function1;
    }

    @Override // p000X.C4MX
    public void A06(Throwable th) {
        this.A00.invoke(th);
    }

    @Override // p000X.C4MX
    public boolean A07() {
        return false;
    }
}

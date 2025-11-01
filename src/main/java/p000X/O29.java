package p000X;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class O29 implements C4H9 {
    public final /* synthetic */ M8O A00;
    public final /* synthetic */ M8F A01;
    public final /* synthetic */ AtomicReference A02;

    public O29(M8O m8o, M8F m8f, AtomicReference atomicReference) {
        this.A01 = m8f;
        this.A02 = atomicReference;
        this.A00 = m8o;
    }

    @Override // p000X.C44r
    public final void BxP(Bundle bundle) {
        Object obj = this.A02.get();
        C1ZW.A02(obj);
        L7H l7h = (L7H) obj;
        l7h.A06(new MAq(AbstractC47610MlF.A01, l7h)).A05(new O2O(l7h, this.A00, this.A01, true));
    }

    @Override // p000X.C44r
    public final void Bxf(int i) {
    }
}

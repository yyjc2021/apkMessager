package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class EMN implements HOF {
    public final /* synthetic */ Function1 A00;

    public EMN(Function1 function1) {
        this.A00 = function1;
    }

    @Override // p000X.HOF
    public final void BUk(Object obj) {
        this.A00.invoke(obj);
    }
}

package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.TZl */
/* loaded from: classes11.dex */
public final class C58612TZl implements UA7 {
    public Function1 A00;
    public U7T A01;

    @Override // p000X.UA7
    public void onAbandoned() {
    }

    @Override // p000X.UA7
    public void onForgotten() {
        U7T u7t = this.A01;
        if (u7t != null) {
            u7t.dispose();
        }
        this.A01 = null;
    }

    @Override // p000X.UA7
    public void onRemembered() {
        this.A01 = (U7T) this.A00.invoke(TUE.A00);
    }
}

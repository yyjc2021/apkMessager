package p000X;

import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class H87 implements C4LW {
    public WeakReference A00;

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C0U1 c0u1;
        if (obj == null || (c0u1 = (C0U1) this.A00.get()) == null) {
            return;
        }
        c0u1.accept(obj);
    }
}

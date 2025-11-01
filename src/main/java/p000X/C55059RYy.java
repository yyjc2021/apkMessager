package p000X;

import java.lang.ref.WeakReference;

/* renamed from: X.RYy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55059RYy implements InterfaceC23460v8 {
    public WeakReference A00 = AbstractC93734aB.A1C(null);

    @Override // p000X.InterfaceC23460v8
    public Object BMe(C0K8 c0k8) {
        return this.A00.get();
    }

    @Override // p000X.InterfaceC23460v8
    public void D61(Object obj, C0K8 c0k8) {
        this.A00 = AbstractC93734aB.A1C(obj);
    }
}

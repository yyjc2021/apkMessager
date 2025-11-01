package p000X;

/* loaded from: classes8.dex */
public final class K93 implements InterfaceC88644Bd {
    public final /* synthetic */ C40211J4z A00;

    public K93(C40211J4z c40211J4z) {
        this.A00 = c40211J4z;
    }

    @Override // p000X.InterfaceC88644Bd
    public /* bridge */ /* synthetic */ void C3s(Object obj, boolean z) {
        C40211J4z c40211J4z = this.A00;
        synchronized (c40211J4z) {
            if (z) {
                c40211J4z.A03.add(obj);
            } else {
                c40211J4z.A03.remove(obj);
            }
        }
    }
}

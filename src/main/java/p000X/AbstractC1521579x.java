package p000X;

/* renamed from: X.79x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1521579x implements InterfaceC461320w {
    public final int A00;
    public final Object A01;

    public AbstractC1521579x(Object key, int hash) {
        this.A01 = key;
        this.A00 = hash;
    }

    @Override // p000X.InterfaceC461320w
    public final int ArC() {
        return this.A00;
    }

    @Override // p000X.InterfaceC461320w
    public InterfaceC461320w B1t() {
        return null;
    }

    @Override // p000X.InterfaceC461320w
    public final Object getKey() {
        return this.A01;
    }
}

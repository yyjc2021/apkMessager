package p000X;

/* loaded from: classes8.dex */
public final class HXX {
    public final InterfaceC44374Kvc A00;
    public volatile Object A01;

    public HXX(InterfaceC44374Kvc interfaceC44374Kvc) {
        this.A00 = interfaceC44374Kvc;
    }

    public Object A00() {
        if (this.A01 == null) {
            synchronized (this) {
                if (this.A01 == null) {
                    this.A01 = this.A00.get();
                }
            }
        }
        return this.A01;
    }
}

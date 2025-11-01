package p000X;

/* loaded from: classes10.dex */
public final class PNZ extends AbstractC882449f {
    public PNZ A00;
    public PNZ A01;
    public PNZ A02;
    public PNZ A03;
    public Object A04;
    public Object A05;

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public Object getKey() {
        return this.A04;
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public Object getValue() {
        return this.A05;
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public Object setValue(Object newValue) {
        Object obj = this.A05;
        this.A05 = newValue;
        return obj;
    }
}

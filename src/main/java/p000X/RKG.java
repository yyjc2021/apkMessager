package p000X;

/* loaded from: classes10.dex */
public final class RKG implements Comparable {
    public final InterfaceC56006RuA A00;
    public final Object A01;
    public final /* synthetic */ C53929Qj8 A02;

    public RKG(InterfaceC56006RuA interfaceC56006RuA, C53929Qj8 c53929Qj8, Object obj) {
        this.A02 = c53929Qj8;
        this.A00 = interfaceC56006RuA;
        this.A01 = obj;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.A02.A0B.compare(this.A01, ((RKG) obj).A01);
    }
}

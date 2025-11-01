package p000X;

/* loaded from: classes8.dex */
public final class KAA implements InterfaceC44260Kth {
    public int A00;
    public C40889JWs A01;

    @Override // p000X.InterfaceC44260Kth
    public void requestPermission() {
        C40889JWs c40889JWs = this.A01;
        if (AbstractC41084Jbt.A00(c40889JWs.A03, c40889JWs.A04) != 0) {
            AbstractC10740Re abstractC10740Re = c40889JWs.A01;
            if (abstractC10740Re == null) {
                throw AnonymousClass001.A0P("Launcher has not been initialized");
            }
            abstractC10740Re.A02(c40889JWs.A04);
        }
    }
}

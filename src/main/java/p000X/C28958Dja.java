package p000X;

/* renamed from: X.Dja, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28958Dja implements InterfaceC17470kT {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C10700Qz A01;
    public final /* synthetic */ InterfaceC17470kT A02;

    public C28958Dja(C10700Qz c10700Qz, InterfaceC17470kT interfaceC17470kT, long j) {
        this.A01 = c10700Qz;
        this.A00 = j;
        this.A02 = interfaceC17470kT;
    }

    @Override // p000X.InterfaceC17470kT
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C10700Qz c10700Qz = this.A01;
        if (jCurrentTimeMillis - c10700Qz.element >= this.A00) {
            c10700Qz.element = jCurrentTimeMillis;
            Object objEmit = this.A02.emit(obj, interfaceC09350Kg);
            if (objEmit == C0AY.A02) {
                return objEmit;
            }
        }
        return C0Es.A00;
    }
}

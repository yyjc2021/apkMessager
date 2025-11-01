package p000X;

/* renamed from: X.QyZ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final /* synthetic */ class C54221QyZ implements InterfaceC56100Rvq {
    public final /* synthetic */ int A00;
    public final /* synthetic */ QJN A01;
    public final /* synthetic */ C53494QKb A02;
    public final /* synthetic */ C53858QhV A03;

    public /* synthetic */ C54221QyZ(QJN qjn, C53494QKb c53494QKb, C53858QhV c53858QhV, int i) {
        this.A03 = c53858QhV;
        this.A01 = qjn;
        this.A02 = c53494QKb;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC56100Rvq
    public final void accept(Object obj) {
        C53858QhV c53858QhV = this.A03;
        QJN qjn = this.A01;
        C53494QKb c53494QKb = this.A02;
        int i = this.A00;
        C53863Qha c53863Qha = (C53863Qha) obj;
        if (C53863Qha.A01(c53863Qha, c53858QhV.A01, c53858QhV.A00)) {
            C53858QhV c53858QhV2 = c53863Qha.A01;
            C53858QhV.A01(new C54221QyZ(qjn, C53863Qha.A00(c53494QKb), c53858QhV2, i), c53858QhV2);
        }
    }
}

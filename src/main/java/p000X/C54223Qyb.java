package p000X;

import java.io.IOException;

/* renamed from: X.Qyb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final /* synthetic */ class C54223Qyb implements InterfaceC56100Rvq {
    public final /* synthetic */ QJN A00;
    public final /* synthetic */ C53494QKb A01;
    public final /* synthetic */ C53858QhV A02;
    public final /* synthetic */ IOException A03;
    public final /* synthetic */ boolean A04;

    public /* synthetic */ C54223Qyb(QJN qjn, C53494QKb c53494QKb, C53858QhV c53858QhV, IOException iOException, boolean z) {
        this.A02 = c53858QhV;
        this.A00 = qjn;
        this.A01 = c53494QKb;
        this.A03 = iOException;
        this.A04 = z;
    }

    @Override // p000X.InterfaceC56100Rvq
    public final void accept(Object obj) {
        C53858QhV c53858QhV = this.A02;
        QJN qjn = this.A00;
        C53494QKb c53494QKb = this.A01;
        IOException iOException = this.A03;
        boolean z = this.A04;
        C53863Qha c53863Qha = (C53863Qha) obj;
        if (C53863Qha.A01(c53863Qha, c53858QhV.A01, c53858QhV.A00)) {
            C53858QhV c53858QhV2 = c53863Qha.A01;
            C53858QhV.A01(new C54223Qyb(qjn, C53863Qha.A00(c53494QKb), c53858QhV2, iOException, z), c53858QhV2);
        }
    }
}

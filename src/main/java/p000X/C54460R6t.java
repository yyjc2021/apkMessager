package p000X;

/* renamed from: X.R6t, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54460R6t implements InterfaceC55688Rmp {
    public final /* synthetic */ R4H A00;

    public C54460R6t(R4H r4h) {
        this.A00 = r4h;
    }

    @Override // p000X.InterfaceC55688Rmp
    public void CIt(int i, int i2, int i3, int i4) {
        int i5 = i3 % 180;
        R4H r4h = this.A00;
        QKn qKn = (QKn) C273418w.A0D(r4h.A0D);
        if (i5 == 0) {
            qKn.A04 = i;
            ((QKn) C273418w.A0D(r4h.A0D)).A03 = i2;
        } else {
            qKn.A04 = i2;
            ((QKn) C273418w.A0D(r4h.A0D)).A03 = i;
        }
        R4H.A04(r4h);
    }
}

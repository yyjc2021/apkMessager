package p000X;

/* renamed from: X.R6u, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54461R6u implements InterfaceC55688Rmp {
    public final /* synthetic */ R4I A00;

    public C54461R6u(R4I r4i) {
        this.A00 = r4i;
    }

    @Override // p000X.InterfaceC55688Rmp
    public void CIt(int i, int i2, int i3, int i4) {
        int i5 = i3 % 180;
        R4I r4i = this.A00;
        if (i5 == 0) {
            r4i.A04 = i;
            r4i.A03 = i2;
        } else {
            r4i.A04 = i2;
            r4i.A03 = i;
        }
        R4I.A05(r4i);
    }
}

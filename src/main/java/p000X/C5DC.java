package p000X;

/* renamed from: X.5DC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5DC implements E7D {
    public int A00;
    public int A01;
    public int A02;

    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        C24750yX.A0G(e7d, 0);
        if (!C24750yX.A0T(e7d, this)) {
            return false;
        }
        C5DC c5dc = (C5DC) e7d;
        return this.A02 == c5dc.A02 && this.A01 == c5dc.A01 && this.A00 == c5dc.A00;
    }
}

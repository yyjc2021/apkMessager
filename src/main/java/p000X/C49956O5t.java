package p000X;

/* renamed from: X.O5t, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49956O5t implements InterfaceC50496OVj {

    /* renamed from: $t */
    public final int f3015$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C49956O5t(C118825ig c118825ig, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, int i) {
        this.f3015$t = i;
        switch (i) {
            case 0:
            case 2:
                this.A00 = interfaceC44543KyP;
                this.A01 = c118825ig;
                this.A02 = c36624HaZ;
                break;
            case 1:
            default:
                this.A02 = interfaceC44543KyP;
                this.A00 = c118825ig;
                this.A01 = c36624HaZ;
                break;
        }
    }

    @Override // p000X.InterfaceC50496OVj
    public final boolean Bqo() {
        switch (this.f3015$t) {
            case 0:
                AbstractC44810L6p.A1H(AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), this.A01), (InterfaceC44543KyP) this.A00, this.A02);
                break;
            case 1:
                AbstractC44810L6p.A1H(AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), this.A00), (InterfaceC44543KyP) this.A02, this.A01);
                break;
            default:
                AbstractC44810L6p.A1H(AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), this.A01), (InterfaceC44543KyP) this.A00, this.A02);
                break;
        }
        return true;
    }
}

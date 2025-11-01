package p000X;

/* renamed from: X.9C8 */
/* loaded from: classes5.dex */
public final class C9C8 extends C9C9 implements InterfaceC22299AjM {
    public int A00;

    public void A00(int i) {
        int i2 = 4;
        int i3 = (i + 4) % 4;
        if (i3 == 0) {
            i2 = 0;
        } else if (i3 != 1) {
            if (i3 == 2) {
                i2 = 8;
            } else if (i3 != 3) {
                return;
            } else {
                i2 = 16;
            }
        }
        this.A00 = i2;
    }

    @Override // p000X.InterfaceC22299AjM
    public Integer ApZ() {
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC22299AjM
    public int BBr() {
        return this.A00;
    }
}

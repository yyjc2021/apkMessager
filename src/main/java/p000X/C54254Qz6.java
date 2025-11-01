package p000X;

/* renamed from: X.Qz6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54254Qz6 implements InterfaceC55898Rs0 {
    public final InterfaceC132456Ky A00 = InterfaceC132456Ky.A00;

    @Override // p000X.InterfaceC55898Rs0
    public int BKj() {
        return 5;
    }

    @Override // p000X.InterfaceC55898Rs0
    public int DED(C132756Mc c132756Mc) {
        int i;
        if (this.A00.DEF(c132756Mc)) {
            i = 2;
            if (c132756Mc.A07 == 0) {
                i = 4;
            }
        } else {
            i = 0;
        }
        return i | 0 | 128;
    }

    @Override // p000X.InterfaceC55898Rs0
    public int DEI() {
        return 0;
    }

    @Override // p000X.InterfaceC55898Rs0
    public String getName() {
        return "MetadataRendererCapabilities";
    }
}

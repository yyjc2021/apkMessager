package p000X;

/* renamed from: X.DWd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28360DWd implements InterfaceC30097E8j {
    public final /* synthetic */ B6C A00;

    public C28360DWd(B6C b6c) {
        this.A00 = b6c;
    }

    @Override // p000X.InterfaceC30097E8j
    public void BdB(C0X0 c0x0, String str, boolean z) {
        B6C b6c = this.A00;
        Cx0 cx0 = b6c.keyboardInsetManager;
        if (cx0 != null) {
            cx0.A00(new C29114DnN(c0x0, b6c, str, 1, z));
        }
    }
}

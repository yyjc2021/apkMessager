package p000X;

/* renamed from: X.Hfs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36942Hfs implements InterfaceC44375Kvd {
    public HTZ A00;
    public final InterfaceC44379Kvh A01;

    public C36942Hfs(InterfaceC44379Kvh interfaceC44379Kvh) {
        this.A01 = interfaceC44379Kvh;
    }

    @Override // p000X.InterfaceC44375Kvd
    public boolean DL2(HTZ htz) {
        if (!this.A01.DEn(htz)) {
            return false;
        }
        this.A00 = htz;
        return true;
    }
}

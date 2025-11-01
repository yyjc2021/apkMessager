package p000X;

/* renamed from: X.2ki */
/* loaded from: classes2.dex */
public final class C58812ki implements InterfaceC75663dQ {
    public final C0M4 A00 = new C271818c(65727);

    @Override // p000X.InterfaceC75663dQ
    public boolean DG6() {
        try {
            C20050pB.loadLibrary("fb");
            C20050pB.loadLibrary("liger");
            return true;
        } catch (Throwable th) {
            C18N.A0I(this.A00).softReport("Liger.loadLibrary", th.getMessage(), th);
            return false;
        }
    }
}

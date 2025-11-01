package p000X;

/* renamed from: X.0gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16360gx implements InterfaceC17550kb {
    public int A00;
    public InterfaceC17550kb[] A01;

    @Override // p000X.InterfaceC17550kb
    public boolean Cld(UnsatisfiedLinkError unsatisfiedLinkError, C15G[] c15gArr) {
        int i;
        InterfaceC17550kb[] interfaceC17550kbArr;
        do {
            i = this.A00;
            interfaceC17550kbArr = this.A01;
            if (i >= interfaceC17550kbArr.length) {
                return false;
            }
            this.A00 = i + 1;
        } while (!interfaceC17550kbArr[i].Cld(unsatisfiedLinkError, c15gArr));
        return true;
    }
}

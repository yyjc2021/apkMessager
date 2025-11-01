package p000X;

/* renamed from: X.HfL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36911HfL implements InterfaceC44379Kvh {
    public final InterfaceC44379Kvh A00;

    public C36911HfL(InterfaceC44379Kvh interfaceC44379Kvh) {
        this.A00 = interfaceC44379Kvh;
    }

    @Override // p000X.InterfaceC44379Kvh
    public boolean DEn(HTZ htz) {
        HY8 hy8A00 = AbstractC36539HXs.A00();
        int i = htz.A05;
        for (int i2 : hy8A00.B6T(i)) {
            for (HTZ htz2 : htz.AeZ(i2)) {
                if (htz2 != null && this.A00.DEn(htz2)) {
                    return true;
                }
            }
        }
        for (int i3 : AbstractC36539HXs.A00().BGb(i)) {
            HTZ htzB0l = htz.B0l(i3);
            if (htzB0l != null && this.A00.DEn(htzB0l)) {
                return true;
            }
        }
        return false;
    }
}

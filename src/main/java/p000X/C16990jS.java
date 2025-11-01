package p000X;

/* renamed from: X.0jS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16990jS implements Comparable {
    public final int A00;
    public final InterfaceC17040jX A01;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int i = this.A00;
        int i2 = ((C16990jS) obj).A00;
        if (i == i2) {
            return 0;
        }
        return i > i2 ? 1 : -1;
    }

    public C16990jS(InterfaceC17040jX interfaceC17040jX, int i) {
        this.A01 = interfaceC17040jX;
        this.A00 = i;
    }
}

package p000X;

/* renamed from: X.8yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190868yj {
    public int A00;
    public C83R A01 = null;
    public final int A02;

    public C190868yj(int i, int i2) {
        this.A02 = i;
        this.A00 = i2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('[');
        sbA0k.append(this.A02);
        sbA0k.append("...");
        sbA0k.append(this.A00);
        sbA0k.append(' ');
        C83R c83r = this.A01;
        sbA0k.append(c83r != null ? c83r.A01 : null);
        return AnonymousClass001.A0e("] ", sbA0k);
    }
}

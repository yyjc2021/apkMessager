package p000X;

/* renamed from: X.2NA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2NA {
    public final byte A00;
    public final int A01;
    public final long A02;
    public final Object A03;

    public C2NA(Object obj, byte b, int i, long j) {
        this.A01 = i;
        this.A02 = j;
        this.A00 = b;
        this.A03 = obj;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Params{mType=");
        sbA0k.append(this.A01);
        sbA0k.append(", mId=");
        sbA0k.append(this.A02);
        sbA0k.append(", mFlags=");
        sbA0k.append((int) this.A00);
        sbA0k.append(", mValue=");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0f(sbA0k);
    }
}

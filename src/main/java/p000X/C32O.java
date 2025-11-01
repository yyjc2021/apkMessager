package p000X;

/* renamed from: X.32O, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C32O extends C4FN {
    public String A00;
    public boolean A01;

    @Override // p000X.C4LQ, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A01 = true;
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public int getHeight() {
        return -1;
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public int getSizeInBytes() {
        String str = this.A00;
        if (str != null) {
            return str.length();
        }
        return 0;
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public int getWidth() {
        return -1;
    }

    @Override // p000X.C4LQ
    public boolean isClosed() {
        return this.A01;
    }
}

package p000X;

import java.io.ByteArrayOutputStream;

/* renamed from: X.0m0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18310m0 extends ByteArrayOutputStream {
    @Override // java.io.ByteArrayOutputStream
    public byte[] toByteArray() {
        int i = ((ByteArrayOutputStream) this).count;
        byte[] bArr = ((ByteArrayOutputStream) this).buf;
        return i != bArr.length ? super.toByteArray() : bArr;
    }

    public C18310m0(int i) {
        super(i);
    }
}

package p000X;

import com.google.common.base.Preconditions;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.MEq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46543MEq extends FilterInputStream {
    public long A00;
    public long A01;

    public C46543MEq(InputStream in, long limit) {
        super(in);
        this.A01 = -1L;
        Preconditions.checkNotNull(in);
        Preconditions.checkArgument(C18O.A1S((limit > 0L ? 1 : (limit == 0L ? 0 : -1))), "limit must be non-negative");
        this.A00 = limit;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return (int) Math.min(((FilterInputStream) this).in.available(), this.A00);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int readLimit) {
        ((FilterInputStream) this).in.mark(readLimit);
        this.A01 = this.A00;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] b, int off, int len) throws IOException {
        long j = this.A00;
        if (j == 0) {
            return -1;
        }
        int i = ((FilterInputStream) this).in.read(b, off, (int) Math.min(len, j));
        if (i != -1) {
            this.A00 -= i;
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw AnonymousClass001.A0H("Mark not supported");
        }
        if (this.A01 == -1) {
            throw AnonymousClass001.A0H("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.A00 = this.A01;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long n) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(Math.min(n, this.A00));
        this.A00 -= jSkip;
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.A00 == 0) {
            return -1;
        }
        int i = ((FilterInputStream) this).in.read();
        if (i != -1) {
            this.A00--;
        }
        return i;
    }
}

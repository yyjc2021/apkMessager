package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.Rac, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55121Rac implements InterfaceC56220RyO {
    public boolean A00;
    public final C5MX A01 = new C5MX();
    public final InterfaceC56201Ry2 A02;

    public C55121Rac(InterfaceC56201Ry2 interfaceC56201Ry2) {
        this.A02 = interfaceC56201Ry2;
    }

    public static void A00(C55121Rac c55121Rac) {
        if (c55121Rac.A00) {
            throw AbstractC50865Og0.A0j();
        }
        C5MX c5mx = c55121Rac.A01;
        long j = c5mx.A00;
        if (j != 0) {
            C111835Ma c111835Ma = c5mx.A01.A03;
            if (c111835Ma.A00 < 8192 && c111835Ma.A04) {
                j -= r1 - c111835Ma.A01;
            }
            if (j > 0) {
                c55121Rac.A02.DM8(c5mx, j);
            }
        }
    }

    @Override // p000X.InterfaceC56220RyO
    public C5MX ACN() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56201Ry2
    public C5MT DEx() {
        return this.A02.DEx();
    }

    @Override // p000X.InterfaceC56201Ry2
    public void DM8(C5MX c5mx, long j) {
        if (this.A00) {
            throw AbstractC50865Og0.A0j();
        }
        this.A01.DM8(c5mx, j);
        A00(this);
    }

    @Override // p000X.InterfaceC56220RyO
    public void DM9(byte[] bArr) {
        if (this.A00) {
            throw AbstractC50865Og0.A0j();
        }
        C5MX c5mx = this.A01;
        if (bArr == null) {
            throw AnonymousClass001.A0L("source == null");
        }
        c5mx.A0I(bArr, bArr.length);
        A00(this);
    }

    @Override // p000X.InterfaceC56220RyO
    public void DME(int i) {
        if (this.A00) {
            throw AbstractC50865Og0.A0j();
        }
        this.A01.DME(i);
        A00(this);
    }

    @Override // p000X.InterfaceC56220RyO
    public void DMN(long j) {
        if (this.A00) {
            throw AbstractC50865Og0.A0j();
        }
        this.A01.DMN(j);
        A00(this);
    }

    @Override // p000X.InterfaceC56220RyO
    public void DMP(int i) {
        if (this.A00) {
            throw AbstractC50865Og0.A0j();
        }
        this.A01.DMP(i);
        A00(this);
    }

    @Override // p000X.InterfaceC56220RyO
    public void DMY(int i) {
        if (this.A00) {
            throw AbstractC50865Og0.A0j();
        }
        this.A01.DMY(i);
        A00(this);
    }

    @Override // p000X.InterfaceC56220RyO
    public void DMf(String str) {
        if (this.A00) {
            throw AbstractC50865Og0.A0j();
        }
        this.A01.A0G(str, 0, str.length());
        A00(this);
    }

    @Override // p000X.InterfaceC56201Ry2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws Throwable {
        if (this.A00) {
            return;
        }
        try {
            C5MX c5mx = this.A01;
            long j = c5mx.A00;
            if (j > 0) {
                this.A02.DM8(c5mx, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.A02.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.A00 = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p000X.InterfaceC56220RyO, p000X.InterfaceC56201Ry2, java.io.Flushable
    public void flush() {
        if (this.A00) {
            throw AbstractC50865Og0.A0j();
        }
        C5MX c5mx = this.A01;
        long j = c5mx.A00;
        if (j > 0) {
            this.A02.DM8(c5mx, j);
        }
        this.A02.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("buffer(");
        return AbstractC50864Ofz.A15(this.A02, sbA0k);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (this.A00) {
            throw AbstractC50865Og0.A0j();
        }
        int iWrite = this.A01.write(byteBuffer);
        A00(this);
        return iWrite;
    }
}

package p000X;

import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.2bG */
/* loaded from: classes2.dex */
public final class C54172bG extends OutputStream {
    public int A00;
    public C2D2 A01;
    public final C4GQ A02;

    public C54172bG(C4GQ c4gq, int i) throws Throwable {
        if (i <= 0) {
            throw C18N.A0k();
        }
        this.A02 = c4gq;
        this.A00 = 0;
        this.A01 = C2D2.A00(C2D2.A05, c4gq, c4gq.get(i));
    }

    public C54292bT A00() {
        if (!C2D2.A06(this.A01)) {
            throw new C74493bF();
        }
        C2D2 c2d2 = this.A01;
        if (c2d2 != null) {
            return new C54292bT(c2d2, this.A00);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C2D2.A04(this.A01);
        this.A01 = null;
        this.A00 = -1;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    public C54172bG() {
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            if (C2D2.A06(this.A01)) {
                int i3 = this.A00 + i2;
                if (C2D2.A06(this.A01)) {
                    C2D2 c2d2 = this.A01;
                    if (c2d2 != null) {
                        if (i3 > ((C4JE) c2d2.A09()).getSize()) {
                            C4GQ c4gq = this.A02;
                            C4JE c4je = (C4JE) c4gq.get(i3);
                            C2D2 c2d22 = this.A01;
                            if (c2d22 != null) {
                                C4JE c4je2 = (C4JE) c2d22.A09();
                                C24750yX.A0F(c4je);
                                c4je2.copy(0, c4je, 0, this.A00);
                                C2D2 c2d23 = this.A01;
                                C24750yX.A0F(c2d23);
                                c2d23.close();
                                this.A01 = C2D2.A00(C2D2.A05, c4gq, c4je);
                            } else {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                        }
                        C2D2 c2d24 = this.A01;
                        if (c2d24 != null) {
                            ((C4JE) c2d24.A09()).write(this.A00, bArr, i, i2);
                            this.A00 += i2;
                            return;
                        }
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                throw new C74493bF();
            }
            throw new C74493bF();
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC10760Rg.A0s("length=", "; regionStart=", "; regionLength=", bArr.length, i, i2));
    }
}

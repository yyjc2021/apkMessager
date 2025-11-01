package p000X;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.Ohb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50955Ohb implements InterfaceC55851Rr3 {
    public long A00;
    public long A01;
    public long A02;
    public C6OB A03;
    public PcR A04;
    public File A05;
    public OutputStream A06;
    public final InterfaceC165007nB A07;

    public C50955Ohb(InterfaceC165007nB interfaceC165007nB) {
        this.A07 = interfaceC165007nB;
    }

    private void A00() throws IOException {
        OutputStream outputStream = this.A06;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            OutputStream outputStream2 = this.A06;
            if (outputStream2 != null) {
                try {
                    outputStream2.close();
                } catch (IOException unused) {
                }
            }
            this.A06 = null;
            File file = this.A05;
            this.A05 = null;
            this.A07.AH0(file, this.A02);
        } catch (Throwable th) {
            OutputStream outputStream3 = this.A06;
            if (outputStream3 != null) {
                try {
                    outputStream3.close();
                } catch (IOException unused2) {
                }
            }
            this.A06 = null;
            File file2 = this.A05;
            this.A05 = null;
            file2.delete();
            throw th;
        }
    }

    private void A01(C6OB c6ob) {
        long j = c6ob.A03;
        File fileDC8 = this.A07.DC8(c6ob.A08, c6ob.A04 + this.A00, j != -1 ? Math.min(j - this.A00, this.A01) : -1L);
        this.A05 = fileDC8;
        FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileDC8);
        PcR pcR = this.A04;
        if (pcR == null) {
            pcR = new PcR(fileOutputStreamA0b, 20480);
            this.A04 = pcR;
        } else {
            pcR.A00(fileOutputStreamA0b);
        }
        this.A06 = pcR;
        this.A02 = 0L;
    }

    @Override // p000X.InterfaceC55851Rr3
    public void CfE(C6OB c6ob) throws PMG {
        AbstractC116205dI.A01(c6ob.A08);
        if (c6ob.A03 == -1 && (c6ob.A00 & 2) == 2) {
            this.A03 = null;
            return;
        }
        this.A03 = c6ob;
        this.A01 = (c6ob.A00 & 4) == 4 ? 5242880L : Long.MAX_VALUE;
        this.A00 = 0L;
        try {
            A01(c6ob);
        } catch (IOException e) {
            throw new PMG(e);
        }
    }

    @Override // p000X.InterfaceC55851Rr3
    public void close() throws PMG {
        if (this.A03 != null) {
            try {
                A00();
            } catch (IOException e) {
                throw new PMG(e);
            }
        }
    }

    @Override // p000X.InterfaceC55851Rr3
    public void write(byte[] bArr, int i, int i2) throws IOException {
        C6OB c6ob = this.A03;
        if (c6ob != null) {
            int i3 = 0;
            while (i3 < i2) {
                try {
                    if (this.A02 == this.A01) {
                        A00();
                        A01(c6ob);
                    }
                    int iA09 = AbstractC50863Ofy.A09(i2 - i3, this.A01 - this.A02);
                    this.A06.write(bArr, i + i3, iA09);
                    i3 += iA09;
                    long j = iA09;
                    this.A02 += j;
                    this.A00 += j;
                } catch (IOException e) {
                    throw new PMG(e);
                }
            }
        }
    }
}

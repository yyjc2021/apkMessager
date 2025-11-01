package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.channels.FileChannel;

/* renamed from: X.05T */
/* loaded from: classes.dex */
public final class C05T implements C05S {
    public static final C05U A0C = new C05U();
    public static final Integer A0D = C0RG.A00;
    public int A00;
    public int A01;
    public int A02 = 1;
    public IntBuffer A03;
    public C05V A04;
    public C05V A05;
    public C062205d A06;
    public C05Z A07;
    public final int A08;
    public final int A09;
    public final InterfaceC12750aj A0A;
    public final InterfaceC12750aj A0B;

    private final synchronized void A05(RandomAccessFile randomAccessFile, long j) {
        int i = ((int) j) + 16;
        int i2 = this.A09;
        int i3 = i2 + i;
        try {
            randomAccessFile.seek(j);
            randomAccessFile.writeInt(4);
            randomAccessFile.writeInt(i3);
            randomAccessFile.writeInt(-1);
            randomAccessFile.writeInt(-1);
            FileChannel channel = randomAccessFile.getChannel();
            FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
            this.A03 = channel.map(mapMode, j, 16L).asIntBuffer();
            if (i2 > 0) {
                this.A07 = new C05Z(randomAccessFile.getChannel().map(mapMode, i, i2));
            }
            int i4 = this.A08;
            if (i4 > 0) {
                this.A06 = new C062205d(randomAccessFile.getChannel().map(FileChannel.MapMode.READ_WRITE, i3, i4));
            }
        } catch (IOException unused) {
        }
        C05Z c05z = this.A07;
        if (c05z != null) {
            c05z.A00 = new C05h(new AnonymousClass108() { // from class: X.05g
                public C062505g() {
                }

                @Override // p000X.AnonymousClass108
                public final void ClT(int i5, int i6) {
                    InterfaceC25060zl interfaceC25060zl;
                    C05T c05t = this.A00;
                    C05T.A04(c05t, i6 & 134217727, (i6 & 2013265920) >>> 27);
                    InterfaceC12750aj interfaceC12750aj = c05t.A0A;
                    if (interfaceC12750aj == null || (interfaceC25060zl = (InterfaceC25060zl) interfaceC12750aj.get()) == null) {
                        return;
                    }
                    interfaceC25060zl.CqX(i5, 4, (c05t.A09 / 12) / 3, c05t.A08);
                }
            });
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnA(int i, int i2) {
        C05Z c05z = this.A07;
        if (c05z != null && (i != 0 || i2 != 0)) {
            int iA00 = c05z.A00(i, i2);
            if (iA00 != 0) {
                A04(this, iA00 & 134217727, (iA00 & 2013265920) >>> 27);
            }
            A01(i, i2);
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public void CnB(int i, int i2, String str, long j) {
        C062205d c062205d;
        C24750yX.A0G(str, 2);
        if (i == 0 && i2 == 0) {
            return;
        }
        synchronized (this) {
            int iA00 = A00(i, i2, str);
            if (iA00 == -1 || (c062205d = this.A06) == null) {
                return;
            }
            int iA002 = c062205d.A00(str, String.valueOf(j), iA00 & 134217727, (((iA00 & 2013265920) >>> 27) & 15) | 16);
            InterfaceC12750aj interfaceC12750aj = this.A0A;
            if (interfaceC12750aj == null || (iA002 & 2) == 0) {
                return;
            }
            ((InterfaceC25060zl) interfaceC12750aj.get()).CqZ(i, str, "point name");
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnC(int i, int i2, boolean z) {
        C05Z c05z = this.A07;
        if (c05z != null && (i != 0 || i2 != 0)) {
            int i3 = this.A02 + 1;
            this.A02 = i3;
            if ((2013265920 & i3) != 0) {
                this.A02 = 1;
                i3 = 1;
            }
            if (z) {
                i3 |= Integer.MIN_VALUE;
            }
            c05z.A01(i, i2, i3);
            A02(i, i2, z);
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnD() {
        C05V c05v;
        C05Z c05z = this.A07;
        if (c05z != null) {
            C062105c c062105c = c05z.A01;
            ByteBuffer byteBuffer = c062105c.A04;
            byteBuffer.position(0);
            int i = 0;
            do {
                int i2 = 0;
                while (true) {
                    int i3 = c062105c.A01;
                    if (i2 >= i3) {
                        break;
                    }
                    int i4 = c062105c.A00;
                    byteBuffer.position(((i * i3) + i2) * i4);
                    AnonymousClass100 anonymousClass100 = c062105c.A02;
                    anonymousClass100.Cko(byteBuffer);
                    if (!anonymousClass100.isEmpty()) {
                        AnonymousClass101 anonymousClass101 = c062105c.A03;
                        anonymousClass101.Cko(byteBuffer);
                        int i5 = ((C062005b) anonymousClass101).A00;
                        if ((Integer.MIN_VALUE & i5) != 0) {
                            A04(this, i5 & 134217727, (i5 & 2013265920) >>> 27);
                            int iPosition = byteBuffer.position();
                            byteBuffer.position(((i * i3) + i2) * i4);
                            byteBuffer.put(c062105c.A05);
                            byteBuffer.position(iPosition);
                        }
                    }
                    i2++;
                }
                i++;
            } while (i < 3);
            if (this.A04 != null && (c05v = this.A05) != null) {
                this.A01 = 0;
                c05v.A00 = 0;
                IntBuffer intBuffer = this.A03;
                if (intBuffer != null) {
                    intBuffer.put(2, this.A00);
                }
            }
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnE(int i, int i2, boolean z) {
        C05Z c05z = this.A07;
        if (c05z != null && (i != 0 || i2 != 0)) {
            int iA00 = c05z.A00(i, i2);
            if (iA00 != 0) {
                int i3 = iA00 & 134217727;
                int i4 = (iA00 & 2013265920) >>> 27;
                C05Z c05z2 = this.A07;
                if (c05z2 != null) {
                    int i5 = i3 | (i4 << 27);
                    if (z) {
                        i5 |= Integer.MIN_VALUE;
                    }
                    c05z2.A01(i, i2, i5);
                }
            }
            A01(i, i2);
            A02(i, i2, z);
        }
    }

    private final int A00(int i, int i2, String str) {
        int i3;
        InterfaceC25060zl interfaceC25060zl;
        C05Z c05z = this.A07;
        int i4 = -1;
        if (c05z != null) {
            C061905a c061905a = c05z.A02;
            c061905a.A01 = i;
            c061905a.A00 = i2;
            C062105c c062105c = c05z.A01;
            C062005b c062005b = c05z.A03;
            if (c062105c.A03(c061905a, c062005b) && (i3 = c062005b.A00) != 0) {
                int i5 = (2013265920 & i3) >>> 27;
                if (i5 >= 10) {
                    InterfaceC12750aj interfaceC12750aj = this.A0A;
                    if (interfaceC12750aj != null && (interfaceC25060zl = (InterfaceC25060zl) interfaceC12750aj.get()) != null) {
                        interfaceC25060zl.CqW(i, str, "exceeded number of annotations/points per event");
                    }
                } else {
                    i4 = (i3 & 134217727) | ((i5 + 1) << 27);
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        i4 |= Integer.MIN_VALUE;
                    }
                    C05Z c05z2 = this.A07;
                    if (c05z2 != null) {
                        c05z2.A01(i, i2, i4);
                        return i4;
                    }
                }
            }
        }
        return i4;
    }

    private final void A01(int i, int i2) {
        C05V c05v;
        C05V c05v2 = this.A04;
        if (c05v2 == null || (c05v = this.A05) == null) {
            return;
        }
        if (c05v.A01(i, i2)) {
            this.A01--;
        }
        if (c05v2.A01(i, i2)) {
            this.A00--;
        }
        IntBuffer intBuffer = this.A03;
        if (intBuffer != null) {
            intBuffer.put(2, this.A00 + this.A01);
        }
    }

    private final void A02(int i, int i2, boolean z) {
        C05V c05v;
        C05V c05v2 = this.A04;
        if (c05v2 == null || (c05v = this.A05) == null) {
            return;
        }
        if (z) {
            this.A01++;
            c05v.A00(i, i2);
        } else {
            this.A00++;
            c05v2.A00(i, i2);
        }
        IntBuffer intBuffer = this.A03;
        if (intBuffer != null) {
            intBuffer.put(2, this.A00 + this.A01);
        }
    }

    private final void A03(int i, String str, int i2) {
        InterfaceC12750aj interfaceC12750aj = this.A0A;
        if (interfaceC12750aj != null) {
            if ((i2 & 2) != 0) {
                ((InterfaceC25060zl) interfaceC12750aj.get()).CqZ(i, str, "annotation key");
            }
            if ((i2 & 4) != 0) {
                ((InterfaceC25060zl) interfaceC12750aj.get()).CqZ(i, str, "annotation value");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C05T c05t, int i, int i2) {
        if (c05t.A06 != null) {
            while (i2 > 0) {
                C062205d c062205d = c05t.A06;
                if (c062205d != null) {
                    C062305e c062305e = c062205d.A00;
                    c062305e.A01 = i;
                    c062305e.A00 = i2 & 15;
                    if (!c062205d.A02.A04(c062305e, c062205d.A01)) {
                        C062205d c062205d2 = c05t.A06;
                        if (c062205d2 != null) {
                            C062305e c062305e2 = c062205d2.A00;
                            c062305e2.A01 = i;
                            c062305e2.A00 = (i2 & 15) | 16;
                            c062205d2.A02.A04(c062305e2, c062205d2.A01);
                        }
                    }
                }
                i2--;
            }
        }
    }

    @Override // p000X.C05S
    public long BFt() {
        return (this.A07 != null ? this.A09 : 0) + 16 + (this.A06 != null ? this.A08 : 0);
    }

    @Override // p000X.C05S
    public Integer BFv() {
        return A0D;
    }

    @Override // p000X.C05S
    public int BFw() {
        return 4;
    }

    @Override // p000X.InterfaceC09760Mm
    public void Cn7(int i, int i2, String str, int i3) {
        C062205d c062205d;
        if ((i == 0 && i2 == 0) || str == null) {
            return;
        }
        synchronized (this) {
            int iA00 = A00(i, i2, str);
            if (iA00 == -1 || (c062205d = this.A06) == null) {
                return;
            }
            int i4 = iA00 & 134217727;
            int i5 = ((iA00 & 2013265920) >>> 27) & 15;
            if (i4 == 0) {
                throw AnonymousClass001.A0L("EventId 0 is reserved for internal purpose and can't be used");
            }
            C062305e c062305e = c062205d.A00;
            c062305e.A01 = i4;
            c062305e.A00 = i5;
            C062405f c062405f = c062205d.A01;
            int iA002 = C062405f.A00(c062405f, str);
            c062405f.A02 = -1;
            c062405f.A00 = i3;
            c062205d.A02.A02(c062305e, c062405f, null);
            A03(i, str, iA002);
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public void Cn8(int i, int i2, String str, String str2) {
        C062205d c062205d;
        if ((i == 0 && i2 == 0) || str == null) {
            return;
        }
        synchronized (this) {
            int iA00 = A00(i, i2, str);
            if (iA00 == -1 || (c062205d = this.A06) == null) {
                return;
            }
            int i3 = iA00 & 134217727;
            int i4 = ((iA00 & 2013265920) >>> 27) & 15;
            if (str2 == null) {
                str2 = StrictModeDI.empty;
            }
            A03(i, str, c062205d.A00(str, str2, i3, i4));
        }
    }

    public C05T(InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, int i, int i2, boolean z) {
        this.A09 = i * 3 * 12;
        this.A08 = i2 * 3 * 110;
        this.A0A = interfaceC12750aj;
        this.A0B = interfaceC12750aj2;
        if (z) {
            this.A05 = new C05V();
            this.A04 = new C05V();
        }
    }

    @Override // p000X.C05S
    public void BU5(File file, String str) throws IOException {
        C24750yX.A0I(file, str);
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(AbstractC10760Rg.A0k(file.getAbsolutePath(), "/qpl_v4_", str), "rw");
            try {
                A05(randomAccessFile, 0L);
                randomAccessFile.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    @Override // p000X.C05S
    public void BU6(RandomAccessFile randomAccessFile, long j) {
        A05(randomAccessFile, j);
    }

    @Override // p000X.InterfaceC09760Mm
    public void Cn9(int i, int i2) {
        CnA(i, i2);
    }

    @Override // p000X.InterfaceC09760Mm
    public void D3k(C0N2 c0n2) {
    }
}

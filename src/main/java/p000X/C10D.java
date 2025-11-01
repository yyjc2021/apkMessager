package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.10D */
/* loaded from: classes.dex */
public final class C10D implements C05S {
    public static final Integer A0C = C0RG.A00;
    public IntBuffer A03;
    public C062205d A04;
    public C05Z A05;
    public final int A06;
    public final int A07;
    public final C05V A08;
    public final C05V A09;
    public final InterfaceC12750aj A0A;
    public final InterfaceC12750aj A0B;
    public int A02 = 1;
    public int A00 = 0;
    public int A01 = 0;

    public C10D(InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, int i, int i2, boolean z) {
        C05V c05v;
        this.A07 = i * 3 * 12;
        this.A06 = i2 * 3 * 110;
        this.A0A = interfaceC12750aj;
        this.A0B = interfaceC12750aj2;
        if (z) {
            this.A09 = new C05V();
            c05v = new C05V();
        } else {
            c05v = null;
            this.A09 = null;
        }
        this.A08 = c05v;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.10D) */
    public static synchronized void A04(C10D c10d, int i, int i2) {
        synchronized (c10d) {
            if (c10d.A04 != null) {
                while (i2 > 0) {
                    C062205d c062205d = c10d.A04;
                    C062305e c062305e = c062205d.A00;
                    c062305e.A01 = i;
                    c062305e.A00 = i2;
                    c062205d.A02.A04(c062305e, c062205d.A01);
                    i2--;
                }
            }
        }
    }

    private synchronized void A05(RandomAccessFile randomAccessFile, long j) {
        int i = ((int) j) + 16;
        int i2 = this.A07;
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
                this.A05 = new C05Z(randomAccessFile.getChannel().map(mapMode, i, i2));
            }
            int i4 = this.A06;
            if (i4 > 0) {
                this.A04 = new C062205d(randomAccessFile.getChannel().map(FileChannel.MapMode.READ_WRITE, i3, i4));
            }
        } catch (IOException unused) {
        }
        C05Z c05z = this.A05;
        if (c05z != null) {
            c05z.A00 = new C05h(new AnonymousClass108() { // from class: X.10B
                @Override // p000X.AnonymousClass108
                public final void ClT(int i5, int i6) {
                    C10D c10d = this.A00;
                    C10D.A04(c10d, i6 & 268435455, (i6 & 1879048192) >>> 28);
                    InterfaceC12750aj interfaceC12750aj = c10d.A0A;
                    if (interfaceC12750aj != null) {
                        ((InterfaceC25060zl) interfaceC12750aj.get()).CqX(i5, 3, (c10d.A07 / 12) / 3, c10d.A06);
                    }
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x0132, code lost:
    
        r11 = r11 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C064105z[] A06(C063605u c063605u, RandomAccessFile randomAccessFile, long j, long j2) {
        c063605u.A08 = 3;
        AtomicInteger atomicInteger = new AtomicInteger();
        AtomicInteger atomicInteger2 = new AtomicInteger();
        try {
            randomAccessFile.seek(j);
            if (randomAccessFile.readInt() != 4) {
                return new C064105z[0];
            }
            int i = randomAccessFile.readInt();
            int i2 = randomAccessFile.readInt();
            int i3 = ((int) j) + 16;
            long j3 = i - i3;
            MappedByteBuffer map = j3 > 0 ? randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, i3, j3) : null;
            long j4 = i;
            long j5 = j2 - j4;
            MappedByteBuffer map2 = j5 > 0 ? randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, j4, j5) : null;
            HashMap mapA0w = AnonymousClass001.A0w();
            if (map != null) {
                C062105c c062105c = new C05Z(map).A01;
                int i4 = 0;
                do {
                    int i5 = 0;
                    while (true) {
                        int i6 = c062105c.A01;
                        if (i5 >= i6) {
                            break;
                        }
                        ByteBuffer byteBuffer = c062105c.A04;
                        byteBuffer.position(((i4 * i6) + i5) * c062105c.A00);
                        AnonymousClass100 anonymousClass100 = c062105c.A02;
                        anonymousClass100.Cko(byteBuffer);
                        if (!anonymousClass100.isEmpty()) {
                            AnonymousClass101 anonymousClass101 = c062105c.A03;
                            anonymousClass101.Cko(byteBuffer);
                            C061905a c061905a = (C061905a) anonymousClass100;
                            int i7 = c061905a.A01;
                            int i8 = c061905a.A00;
                            int i9 = ((C062005b) anonymousClass101).A00;
                            int i10 = (1879048192 & i9) >>> 28;
                            mapA0w.put(Integer.valueOf(i9 & 268435455), new C064105z(i7, i8, i10));
                            atomicInteger.addAndGet(i10);
                        }
                        i5++;
                    }
                    i4++;
                } while (i4 < 3);
            }
            if (map2 != null) {
                C062105c c062105c2 = new C062205d(map2).A02;
                int i11 = 0;
                do {
                    int i12 = 0;
                    while (true) {
                        int i13 = c062105c2.A01;
                        if (i12 >= i13) {
                            break;
                        }
                        ByteBuffer byteBuffer2 = c062105c2.A04;
                        byteBuffer2.position(((i11 * i13) + i12) * c062105c2.A00);
                        AnonymousClass100 anonymousClass1002 = c062105c2.A02;
                        anonymousClass1002.Cko(byteBuffer2);
                        if (!anonymousClass1002.isEmpty()) {
                            AnonymousClass101 anonymousClass1012 = c062105c2.A03;
                            anonymousClass1012.Cko(byteBuffer2);
                            C062305e c062305e = (C062305e) anonymousClass1002;
                            C062405f c062405f = (C062405f) anonymousClass1012;
                            Object objA01 = c062405f.A01();
                            if (objA01 instanceof String) {
                                int i14 = c062305e.A01;
                                String str = new String(c062405f.A03, 0, c062405f.A01, StandardCharsets.UTF_8);
                                String str2 = (String) objA01;
                                C064105z c064105z = (C064105z) mapA0w.get(Integer.valueOf(i14));
                                if (c064105z != null) {
                                    c064105z.A04(str, str2);
                                    atomicInteger2.incrementAndGet();
                                }
                            } else {
                                if (!(objA01 instanceof Integer)) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    AnonymousClass001.A1D(objA01, "Unsupported annotation type: ", sbA0k);
                                    throw AnonymousClass001.A0q(sbA0k.toString());
                                }
                                int i15 = c062305e.A01;
                                String str3 = new String(c062405f.A03, 0, c062405f.A01, StandardCharsets.UTF_8);
                                int iA02 = AnonymousClass001.A02(objA01);
                                C064105z c064105z2 = (C064105z) mapA0w.get(Integer.valueOf(i15));
                                if (c064105z2 != null) {
                                    c064105z2.A02(str3, iA02);
                                    atomicInteger2.incrementAndGet();
                                }
                            }
                        }
                        i12++;
                    }
                } while (i11 < 3);
            }
            Iterator itA11 = AnonymousClass001.A11(mapA0w);
            while (itA11.hasNext()) {
                ((C064105z) itA11.next()).A01();
            }
            c063605u.A0C = true;
            C064105z[] c064105zArr = (C064105z[]) mapA0w.values().toArray(new C064105z[0]);
            int length = c064105zArr.length;
            c063605u.A03 = length;
            if (i2 != -1) {
                c063605u.A02 = i2 - length;
            }
            c063605u.A04 = length;
            c063605u.A05 = length;
            c063605u.A09 = -1;
            c063605u.A07 = atomicInteger.get();
            c063605u.A01 = atomicInteger2.get();
            int i16 = -1;
            for (C064105z c064105z3 : c064105zArr) {
                if (i16 != c064105z3.A07) {
                    c063605u.A06++;
                }
                i16 = c064105z3.A07;
            }
            int i17 = 0;
            int i18 = 1;
            for (C064105z c064105z4 : c064105zArr) {
                if (c064105z4.A07 == i17) {
                    i18++;
                } else if (i17 != 0) {
                    c063605u.A01(i17, i18);
                    i18 = 1;
                }
                i17 = c064105z4.A07;
            }
            c063605u.A01(i17, i18);
            return c064105zArr;
        } catch (Throwable th) {
            C063605u.A00(c063605u, th);
            return new C064105z[0];
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void Cn7(int i, int i2, String str, int i3) {
        C062205d c062205d;
        if ((i != 0 || i2 != 0) && str != null) {
            int iA00 = A00(i, i2, str);
            if (iA00 != -1 && (c062205d = this.A04) != null) {
                int i4 = iA00 & 268435455;
                int i5 = (iA00 & 1879048192) >>> 28;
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
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void Cn8(int i, int i2, String str, String str2) {
        C062205d c062205d;
        if ((i != 0 || i2 != 0) && str != null) {
            if (str2 == null) {
                str2 = StrictModeDI.empty;
            }
            int iA00 = A00(i, i2, str);
            if (iA00 != -1 && (c062205d = this.A04) != null) {
                A03(i, str, c062205d.A00(str, str2, iA00 & 268435455, (iA00 & 1879048192) >>> 28));
            }
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnA(int i, int i2) {
        C05Z c05z = this.A05;
        if (c05z != null && (i != 0 || i2 != 0)) {
            int iA00 = c05z.A00(i, i2);
            if (iA00 != 0) {
                A04(this, iA00 & 268435455, (iA00 & 1879048192) >>> 28);
            }
            A01(i, i2);
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnC(int i, int i2, boolean z) {
        C05Z c05z = this.A05;
        if (c05z != null && (i != 0 || i2 != 0)) {
            int i3 = this.A02 + 1;
            this.A02 = i3;
            if ((1879048192 & i3) != 0) {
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
        C05Z c05z = this.A05;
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
                            A04(this, i5 & 268435455, (i5 & 1879048192) >>> 28);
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
            if (this.A08 != null && (c05v = this.A09) != null) {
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
        C05Z c05z = this.A05;
        if (c05z != null && (i != 0 || i2 != 0)) {
            int iA00 = c05z.A00(i, i2);
            if (iA00 != 0) {
                int i3 = iA00 & 268435455;
                int i4 = (iA00 & 1879048192) >>> 28;
                C05Z c05z2 = this.A05;
                int i5 = i3 | (i4 << 28);
                if (z) {
                    i5 |= Integer.MIN_VALUE;
                }
                c05z2.A01(i, i2, i5);
            }
            A01(i, i2);
            A02(i, i2, z);
        }
    }

    private int A00(int i, int i2, String str) {
        int i3;
        C05Z c05z = this.A05;
        if (c05z != null) {
            C061905a c061905a = c05z.A02;
            c061905a.A01 = i;
            c061905a.A00 = i2;
            C062105c c062105c = c05z.A01;
            C062005b c062005b = c05z.A03;
            if (c062105c.A03(c061905a, c062005b) && (i3 = c062005b.A00) != 0) {
                int i4 = (1879048192 & i3) >>> 28;
                if (i4 < 5) {
                    int i5 = (i3 & 268435455) | ((i4 + 1) << 28);
                    if (AnonymousClass001.A1N(i3 & Integer.MIN_VALUE)) {
                        i5 |= Integer.MIN_VALUE;
                    }
                    this.A05.A01(i, i2, i5);
                    return i5;
                }
                InterfaceC12750aj interfaceC12750aj = this.A0A;
                if (interfaceC12750aj != null) {
                    ((InterfaceC25060zl) interfaceC12750aj.get()).CqW(i, str, "exceeded number of annotations per event");
                }
            }
        }
        return -1;
    }

    private void A01(int i, int i2) {
        C05V c05v;
        C05V c05v2 = this.A08;
        if (c05v2 == null || (c05v = this.A09) == null) {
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

    private void A02(int i, int i2, boolean z) {
        C05V c05v;
        C05V c05v2 = this.A08;
        if (c05v2 == null || (c05v = this.A09) == null) {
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

    private void A03(int i, String str, int i2) {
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

    @Override // p000X.C05S
    public long BFt() {
        return (this.A05 != null ? this.A07 : 0) + 16 + (this.A04 != null ? this.A06 : 0);
    }

    @Override // p000X.C05S
    public Integer BFv() {
        return A0C;
    }

    @Override // p000X.C05S
    public int BFw() {
        return 3;
    }

    @Override // p000X.C05S
    public void BU5(File file, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(AbstractC10760Rg.A0x(file.getAbsolutePath(), "/", "qpl_v3_", str), "rw");
            try {
                A05(randomAccessFile, 0L);
                randomAccessFile.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public void CnB(int i, int i2, String str, long j) {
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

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
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0E9 */
/* loaded from: classes.dex */
public final class C0E9 implements C05S {
    public static final Integer A0C = C0RG.A00;
    public IntBuffer A03;
    public C0EB A04;
    public C0EC A05;
    public final int A06;
    public final int A07;
    public final C05V A08;
    public final C05V A09;
    public final InterfaceC12750aj A0A;
    public final InterfaceC12750aj A0B;
    public int A02 = 1;
    public int A00 = 0;
    public int A01 = 0;

    private synchronized void A04(RandomAccessFile randomAccessFile, long j) {
        int i = ((int) j) + 16;
        int i2 = this.A07;
        int i3 = i2 + i;
        try {
            randomAccessFile.seek(j);
            randomAccessFile.writeInt(3);
            randomAccessFile.writeInt(i3);
            randomAccessFile.writeInt(-1);
            randomAccessFile.writeInt(-1);
            FileChannel channel = randomAccessFile.getChannel();
            FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
            this.A03 = channel.map(mapMode, j, 16L).asIntBuffer();
            if (i2 > 0) {
                this.A04 = new C0EB(randomAccessFile.getChannel().map(mapMode, i, i2));
            }
            int i4 = this.A06;
            if (i4 > 12) {
                this.A05 = new C0EC(i4, randomAccessFile.getChannel().map(FileChannel.MapMode.READ_WRITE, i3, i4));
            }
        } catch (IOException unused) {
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void Cn7(int i, int i2, String str, int i3) {
        C0EC c0ec;
        int iA00 = A00(i, i2, str);
        if (iA00 != -1 && (c0ec = this.A05) != null) {
            ByteBuffer byteBuffer = C0EC.A04;
            byteBuffer.position(0);
            byteBuffer.putInt(i3);
            A03(i, str, C0EC.A00(c0ec, str, byteBuffer.array(), iA00, 1));
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void Cn8(int i, int i2, String str, String str2) {
        C0EC c0ec;
        int iA00 = A00(i, i2, str);
        if (iA00 != -1 && (c0ec = this.A05) != null) {
            if (str2 == null) {
                str2 = StrictModeDI.empty;
            }
            A03(i, str, C0EC.A00(c0ec, str, str2.getBytes(), iA00, 0));
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnA(int i, int i2) {
        C0EB c0eb = this.A04;
        if (c0eb != null) {
            c0eb.A02(i, i2);
            A01(i, i2);
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnC(int i, int i2, boolean z) {
        InterfaceC12750aj interfaceC12750aj;
        C0EB c0eb = this.A04;
        if (c0eb != null) {
            int i3 = this.A02 + 1;
            this.A02 = i3;
            if ((1879048192 & i3) != 0) {
                this.A02 = 1;
                i3 = 1;
            }
            if (z) {
                i3 |= Integer.MIN_VALUE;
            }
            int iA03 = c0eb.A03(i, i2, i3);
            if (iA03 != 0 && (interfaceC12750aj = this.A0A) != null) {
                ((InterfaceC25060zl) interfaceC12750aj.get()).CqX(iA03, 2, ((this.A07 / 4) / 3) / 2, this.A06);
            }
            A02(i, i2, z);
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnD() {
        C05V c05v;
        C0EB c0eb = this.A04;
        if (c0eb != null) {
            IntBuffer intBuffer = c0eb.A01;
            intBuffer.position(0);
            int i = 0;
            do {
                int i2 = 0;
                while (true) {
                    int i3 = c0eb.A00;
                    if (i2 >= i3) {
                        break;
                    }
                    int i4 = intBuffer.get();
                    intBuffer.get();
                    int i5 = intBuffer.get();
                    if (i4 != 0 && i5 != 0 && (i5 & Integer.MIN_VALUE) != 0) {
                        int iPosition = intBuffer.position();
                        intBuffer.position(((i * i3) + i2) * 3);
                        intBuffer.put(C0EB.A02);
                        intBuffer.position(iPosition);
                    }
                    i2++;
                }
                i++;
            } while (i < 2);
            if (this.A08 != null && (c05v = this.A09) != null) {
                this.A01 = 0;
                c05v.A00 = 0;
                IntBuffer intBuffer2 = this.A03;
                if (intBuffer2 != null) {
                    intBuffer2.put(2, this.A00);
                }
            }
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnE(int i, int i2, boolean z) {
        C0EB c0eb = this.A04;
        if (c0eb != null) {
            int iA02 = c0eb.A02(i, i2);
            if (iA02 != 0) {
                int i3 = iA02 & 268435455;
                int i4 = (iA02 & 1879048192) >>> 28;
                C0EB c0eb2 = this.A04;
                int i5 = i3 | (i4 << 28);
                if (z) {
                    i5 |= Integer.MIN_VALUE;
                }
                c0eb2.A03(i, i2, i5);
            }
            A01(i, i2);
            A02(i, i2, z);
        }
    }

    private int A00(int i, int i2, String str) {
        C0EB c0eb = this.A04;
        if (c0eb != null) {
            int i3 = 0;
            while (true) {
                int iA01 = ((c0eb.A00 * i3) + C0EB.A01(c0eb, i, i2, i3)) * 3;
                IntBuffer intBuffer = c0eb.A01;
                intBuffer.position(iA01);
                int i4 = intBuffer.get();
                int i5 = intBuffer.get();
                if (i != i4 || i2 != i5) {
                    i3++;
                    if (i3 >= 2) {
                        break;
                    }
                } else {
                    int i6 = intBuffer.get();
                    if (i6 != 0) {
                        int i7 = (1879048192 & i6) >>> 28;
                        if (i7 < 5) {
                            int i8 = i6 & 268435455;
                            boolean z = (i6 & Integer.MIN_VALUE) != 0;
                            C0EB c0eb2 = this.A04;
                            int i9 = ((i7 + 1) << 28) | i8;
                            if (z) {
                                i9 |= Integer.MIN_VALUE;
                            }
                            c0eb2.A03(i, i2, i9);
                            return i8;
                        }
                        InterfaceC12750aj interfaceC12750aj = this.A0A;
                        if (interfaceC12750aj != null) {
                            ((InterfaceC25060zl) interfaceC12750aj.get()).CqW(i, str, "exceeded number of annotations per event");
                        }
                    }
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

    public static C064105z[] A05(C063605u c063605u, RandomAccessFile randomAccessFile, long j, long j2) {
        c063605u.A08 = 2;
        AtomicInteger atomicInteger = new AtomicInteger();
        AtomicInteger atomicInteger2 = new AtomicInteger();
        try {
            randomAccessFile.seek(j);
            if (randomAccessFile.readInt() != 3) {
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
            HashMap map3 = new HashMap();
            if (map != null) {
                C0EB c0eb = new C0EB(map);
                IntBuffer intBuffer = c0eb.A01;
                intBuffer.position(0);
                int i4 = 0;
                do {
                    for (int i5 = 0; i5 < c0eb.A00; i5++) {
                        int i6 = intBuffer.get();
                        int i7 = intBuffer.get();
                        int i8 = intBuffer.get();
                        if (i6 != 0 && i8 != 0) {
                            int i9 = (1879048192 & i8) >>> 28;
                            map3.put(Integer.valueOf(i8 & 268435455), new C064105z(i6, i7, i9));
                            atomicInteger.addAndGet(i9);
                        }
                    }
                    i4++;
                } while (i4 < 2);
            }
            if (map2 != null) {
                ByteBuffer byteBuffer = C0EC.A04;
                C0EE c0ee = new C0EE();
                try {
                    int i10 = map2.getInt();
                    int i11 = map2.getInt();
                    int i12 = map2.getInt();
                    boolean z = i11 < 0;
                    int iAbs = Math.abs(i11);
                    if (z) {
                        loop2: while (true) {
                            map2.position(iAbs);
                            while (map2.position() + 4 <= i12) {
                                int i13 = map2.getInt();
                                if (i13 == 0) {
                                    break;
                                }
                                int iA00 = c0ee.A00(map2) % 4;
                                if (iA00 != 0) {
                                    map2.position((map2.position() + 4) - iA00);
                                }
                                String str = new String(c0ee.A01);
                                int i14 = c0ee.A00;
                                if (i14 == 0) {
                                    String str2 = new String(c0ee.A02);
                                    C064105z c064105z = (C064105z) map3.get(Integer.valueOf(i13));
                                    if (c064105z != null) {
                                        c064105z.A04(str, str2);
                                        atomicInteger2.incrementAndGet();
                                    }
                                } else {
                                    if (i14 != 1) {
                                        throw AnonymousClass001.A0T(AbstractC10760Rg.A0V("Unsupported type: ", i14));
                                    }
                                    byte[] bArr = c0ee.A02;
                                    ByteBuffer byteBuffer2 = C0EC.A04;
                                    byteBuffer2.position(0);
                                    byteBuffer2.put(bArr);
                                    byteBuffer2.position(0);
                                    int i15 = byteBuffer2.getInt();
                                    C064105z c064105z2 = (C064105z) map3.get(Integer.valueOf(i13));
                                    if (c064105z2 != null) {
                                        c064105z2.A02(str, i15);
                                        atomicInteger2.incrementAndGet();
                                    }
                                }
                            }
                            map2.position(12);
                            iAbs = map2.limit() - 1;
                        }
                    }
                    while (map2.position() < i10) {
                        int i16 = map2.getInt();
                        if (i16 == 0) {
                            map2.position(map2.limit() - 1);
                        } else {
                            int iA002 = c0ee.A00(map2) % 4;
                            if (iA002 != 0) {
                                map2.position((map2.position() + 4) - iA002);
                            }
                            String str3 = new String(c0ee.A01);
                            int i17 = c0ee.A00;
                            if (i17 == 0) {
                                String str4 = new String(c0ee.A02);
                                C064105z c064105z3 = (C064105z) map3.get(Integer.valueOf(i16));
                                if (c064105z3 != null) {
                                    c064105z3.A04(str3, str4);
                                    atomicInteger2.incrementAndGet();
                                }
                            } else {
                                if (i17 != 1) {
                                    throw AnonymousClass001.A0T(AbstractC10760Rg.A0V("Unsupported type: ", i17));
                                }
                                byte[] bArr2 = c0ee.A02;
                                ByteBuffer byteBuffer3 = C0EC.A04;
                                byteBuffer3.position(0);
                                byteBuffer3.put(bArr2);
                                byteBuffer3.position(0);
                                int i18 = byteBuffer3.getInt();
                                C064105z c064105z4 = (C064105z) map3.get(Integer.valueOf(i16));
                                if (c064105z4 != null) {
                                    c064105z4.A02(str3, i18);
                                    atomicInteger2.incrementAndGet();
                                }
                            }
                        }
                    }
                } catch (IOException unused) {
                }
            }
            Iterator it = map3.values().iterator();
            while (it.hasNext()) {
                ((C064105z) it.next()).A01();
            }
            c063605u.A0C = true;
            C064105z[] c064105zArr = (C064105z[]) map3.values().toArray(new C064105z[0]);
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
            int i19 = -1;
            for (C064105z c064105z5 : c064105zArr) {
                if (i19 != c064105z5.A07) {
                    c063605u.A06++;
                }
                i19 = c064105z5.A07;
            }
            int i20 = 0;
            int i21 = 1;
            for (C064105z c064105z6 : c064105zArr) {
                if (c064105z6.A07 == i20) {
                    i21++;
                } else if (i20 != 0) {
                    c063605u.A01(i20, i21);
                    i21 = 1;
                }
                i20 = c064105z6.A07;
            }
            c063605u.A01(i20, i21);
            return c064105zArr;
        } catch (Throwable th) {
            C063605u.A00(c063605u, th);
            return new C064105z[0];
        }
    }

    @Override // p000X.C05S
    public long BFt() {
        return (this.A04 != null ? this.A07 : 0) + 16 + (this.A05 != null ? this.A06 : 0);
    }

    @Override // p000X.C05S
    public Integer BFv() {
        return A0C;
    }

    @Override // p000X.C05S
    public int BFw() {
        return 2;
    }

    public C0E9(InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, int i, int i2, boolean z) {
        C05V c05v;
        this.A07 = i * 2 * 3 * 4;
        this.A06 = i2;
        this.A0A = interfaceC12750aj;
        this.A0B = interfaceC12750aj2;
        if (z) {
            this.A09 = new C05V();
            c05v = new C05V();
        } else {
            c05v = null;
        }
        this.A08 = c05v;
    }

    @Override // p000X.C05S
    public void BU5(File file, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(AbstractC10760Rg.A0x(file.getAbsolutePath(), "/", "qpl_v2_", str), "rw");
            try {
                A04(randomAccessFile, 0L);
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
        A04(randomAccessFile, j);
    }

    @Override // p000X.InterfaceC09760Mm
    public void Cn9(int i, int i2) {
        CnA(i, i2);
    }

    @Override // p000X.InterfaceC09760Mm
    public void D3k(C0N2 c0n2) {
    }
}

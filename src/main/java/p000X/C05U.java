package p000X;

import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.05U, reason: invalid class name */
/* loaded from: classes.dex */
public final class C05U {
    /* JADX WARN: Code restructure failed: missing block: B:55:0x014f, code lost:
    
        r8 = r8 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C064105z[] A00(C063605u c063605u, RandomAccessFile randomAccessFile, long j, long j2) {
        c063605u.A08 = 4;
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
            HashMap map3 = new HashMap();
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
                            int i10 = (2013265920 & i9) >>> 27;
                            map3.put(Integer.valueOf(i9 & 134217727), new C064105z(i7, i8, i10));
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
                                int i15 = c062305e.A00;
                                String str = new String(c062405f.A03, 0, c062405f.A01, StandardCharsets.UTF_8);
                                String str2 = (String) objA01;
                                C064105z c064105z = (C064105z) map3.get(Integer.valueOf(i14));
                                boolean z = (i15 & 16) != 0;
                                if (c064105z != null) {
                                    if (z) {
                                        Long lA0g = AbstractC18180ln.A0g(str2);
                                        c064105z.A03(str, lA0g != null ? lA0g.longValue() : 0L);
                                    } else {
                                        c064105z.A04(str, str2);
                                    }
                                    atomicInteger2.incrementAndGet();
                                }
                            } else {
                                if (!(objA01 instanceof Integer)) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    AnonymousClass001.A1D(objA01, "Unsupported annotation type: ", sbA0k);
                                    throw AnonymousClass001.A0q(sbA0k.toString());
                                }
                                int i16 = c062305e.A01;
                                String str3 = new String(c062405f.A03, 0, c062405f.A01, StandardCharsets.UTF_8);
                                int iA02 = AnonymousClass001.A02(objA01);
                                C064105z c064105z2 = (C064105z) map3.get(Integer.valueOf(i16));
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
            int i17 = -1;
            for (C064105z c064105z3 : c064105zArr) {
                if (i17 != c064105z3.A07) {
                    c063605u.A06++;
                }
                i17 = c064105z3.A07;
            }
            int i18 = 0;
            int i19 = 1;
            for (C064105z c064105z4 : c064105zArr) {
                if (c064105z4.A07 == i18) {
                    i19++;
                } else if (i18 != 0) {
                    c063605u.A01(i18, i19);
                    i19 = 1;
                }
                i18 = c064105z4.A07;
            }
            c063605u.A01(i18, i19);
            return c064105zArr;
        } catch (Throwable th) {
            C063605u.A00(c063605u, th);
            return new C064105z[0];
        }
    }
}

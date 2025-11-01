package p000X;

import android.os.StrictMode;
import android.util.Log;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.soloader.MinElf$ElfError;
import com.facebook.soloader.SoLoaderULErrorFactory;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedByInterruptException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0uW */
/* loaded from: classes.dex */
public final class C23090uW {
    public static List A00;
    public static Map A01;
    public static byte[] A02;
    public static volatile boolean A05;
    public static final ReentrantReadWriteLock A04 = new ReentrantReadWriteLock();
    public static final HashSet A03 = new HashSet<String>() { // from class: X.0uo
        {
            add("libEGL.so");
            add("libGLESv2.so");
            add("libGLESv3.so");
            add("libOpenSLES.so");
            add("libandroid.so");
            add("libc.so");
            add("libdl.so");
            add("libjnigraphics.so");
            add("liblog.so");
            add("libm.so");
            add("libstdc++.so");
            add("libz.so");
        }
    };

    public static long A00(InterfaceC09360Ki interfaceC09360Ki, ByteBuffer byteBuffer, long j) {
        A04(interfaceC09360Ki, byteBuffer, 4, j);
        return byteBuffer.getInt() & KeyPairVersion.UINT32MAX;
    }

    public static void A04(InterfaceC09360Ki interfaceC09360Ki, ByteBuffer byteBuffer, int i, long j) {
        int iCki;
        byteBuffer.position(0);
        byteBuffer.limit(i);
        while (byteBuffer.remaining() > 0 && (iCki = interfaceC09360Ki.Cki(byteBuffer, j)) != -1) {
            j += iCki;
        }
        if (byteBuffer.remaining() > 0) {
            throw new MinElf$ElfError("ELF file truncated");
        }
        byteBuffer.position(0);
    }

    public static String A01(int i) {
        byte[] bArr;
        if (i >= A00.size()) {
            return null;
        }
        int iA01 = AnonymousClass001.A01(A00.get(i));
        int i2 = iA01;
        while (true) {
            bArr = A02;
            if (i2 >= bArr.length || bArr[i2] <= 32) {
                break;
            }
            i2++;
        }
        int i3 = (i2 - iA01) + 6;
        char[] cArr = new char[i3];
        cArr[0] = 'l';
        cArr[1] = 'i';
        cArr[2] = 'b';
        for (int i4 = 0; i4 < i3 - 6; i4++) {
            cArr[i4 + 3] = (char) bArr[iA01 + i4];
        }
        cArr[i3 - 3] = '.';
        cArr[i3 - 2] = 's';
        cArr[i3 - 1] = 'o';
        return new String(cArr);
    }

    public static void A02(int i, int i2) {
        List list = A00;
        Integer numValueOf = Integer.valueOf(i2);
        list.add(numValueOf);
        Map map = A01;
        Integer numValueOf2 = Integer.valueOf(i);
        List arrayList = (List) map.get(numValueOf2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            A01.put(numValueOf2, arrayList);
        }
        arrayList.add(numValueOf);
    }

    public static String[] A05(InterfaceC09360Ki interfaceC09360Ki) {
        long jA00;
        short s;
        long jA002;
        long j;
        long jA003;
        long jA004;
        long j2;
        long jA005;
        long jA006;
        long jA007;
        long jA008;
        long jA009;
        long jA0010;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jA0011 = A00(interfaceC09360Ki, byteBufferAllocate, 0L);
        if (jA0011 != 1179403647) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("file is not ELF: magic is 0x");
            sbA0k.append(Long.toHexString(jA0011));
            sbA0k.append(", it should be ");
            sbA0k.append(Long.toHexString(1179403647L));
            sbA0k.append(", file size: ");
            sbA0k.append(interfaceC09360Ki.size());
            throw new MinElf$ElfError(sbA0k.toString());
        }
        A04(interfaceC09360Ki, byteBufferAllocate, 1, 4L);
        boolean z = ((short) (byteBufferAllocate.get() & 255)) == 1;
        A04(interfaceC09360Ki, byteBufferAllocate, 1, 5L);
        if (((short) (byteBufferAllocate.get() & 255)) == 2) {
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        }
        if (z) {
            jA00 = A00(interfaceC09360Ki, byteBufferAllocate, 28L);
            A04(interfaceC09360Ki, byteBufferAllocate, 2, 44L);
            s = 65535;
            jA002 = byteBufferAllocate.getShort() & 65535;
            j = 42;
        } else {
            A04(interfaceC09360Ki, byteBufferAllocate, 8, 32L);
            jA00 = byteBufferAllocate.getLong();
            A04(interfaceC09360Ki, byteBufferAllocate, 2, 56L);
            s = 65535;
            jA002 = byteBufferAllocate.getShort() & 65535;
            j = 54;
        }
        A04(interfaceC09360Ki, byteBufferAllocate, 2, j);
        int i = byteBufferAllocate.getShort() & s;
        if (jA002 == QplEventsProvider.ACTION_ID_MASK) {
            if (z) {
                jA0010 = A00(interfaceC09360Ki, byteBufferAllocate, 32L) + 28;
            } else {
                A04(interfaceC09360Ki, byteBufferAllocate, 8, 40L);
                jA0010 = byteBufferAllocate.getLong() + 44;
            }
            jA002 = A00(interfaceC09360Ki, byteBufferAllocate, jA0010);
        }
        long j3 = jA00;
        long j4 = 0;
        while (true) {
            if (j4 >= jA002) {
                break;
            }
            if (A00(interfaceC09360Ki, byteBufferAllocate, j3) == 2) {
                if (z) {
                    jA003 = A00(interfaceC09360Ki, byteBufferAllocate, j3 + 4);
                } else {
                    A04(interfaceC09360Ki, byteBufferAllocate, 8, j3 + 8);
                    jA003 = byteBufferAllocate.getLong();
                }
                if (jA003 != 0) {
                    long j5 = jA003;
                    long jA0012 = 0;
                    int i2 = 0;
                    do {
                        if (z) {
                            jA004 = A00(interfaceC09360Ki, byteBufferAllocate, j5);
                        } else {
                            A04(interfaceC09360Ki, byteBufferAllocate, 8, j5);
                            jA004 = byteBufferAllocate.getLong();
                        }
                        if (jA004 == 1) {
                            if (i2 == Integer.MAX_VALUE) {
                                throw new MinElf$ElfError("malformed DT_NEEDED section");
                            }
                            i2++;
                        } else if (jA004 == 5) {
                            if (z) {
                                jA0012 = A00(interfaceC09360Ki, byteBufferAllocate, j5 + 4);
                            } else {
                                A04(interfaceC09360Ki, byteBufferAllocate, 8, j5 + 8);
                                jA0012 = byteBufferAllocate.getLong();
                            }
                        }
                        j2 = 16;
                        j5 += z ? 8L : 16L;
                    } while (jA004 != 0);
                    if (jA0012 == 0) {
                        throw new MinElf$ElfError("Dynamic section string-table not found");
                    }
                    int i3 = 0;
                    while (true) {
                        if (i3 >= jA002) {
                            break;
                        }
                        if (A00(interfaceC09360Ki, byteBufferAllocate, jA00) == 1) {
                            if (z) {
                                jA005 = A00(interfaceC09360Ki, byteBufferAllocate, jA00 + 8);
                                jA006 = A00(interfaceC09360Ki, byteBufferAllocate, jA00 + 20);
                            } else {
                                A04(interfaceC09360Ki, byteBufferAllocate, 8, jA00 + j2);
                                jA005 = byteBufferAllocate.getLong();
                                A04(interfaceC09360Ki, byteBufferAllocate, 8, jA00 + 40);
                                jA006 = byteBufferAllocate.getLong();
                            }
                            if (jA005 <= jA0012 && jA0012 < jA006 + jA005) {
                                if (z) {
                                    jA007 = A00(interfaceC09360Ki, byteBufferAllocate, jA00 + 4);
                                } else {
                                    A04(interfaceC09360Ki, byteBufferAllocate, 8, jA00 + 8);
                                    jA007 = byteBufferAllocate.getLong();
                                }
                                long j6 = jA007 + (jA0012 - jA005);
                                if (j6 != 0) {
                                    String[] strArr = new String[i2];
                                    int i4 = 0;
                                    do {
                                        if (z) {
                                            jA008 = A00(interfaceC09360Ki, byteBufferAllocate, jA003);
                                        } else {
                                            A04(interfaceC09360Ki, byteBufferAllocate, 8, jA003);
                                            jA008 = byteBufferAllocate.getLong();
                                        }
                                        if (jA008 == 1) {
                                            if (z) {
                                                jA009 = A00(interfaceC09360Ki, byteBufferAllocate, jA003 + 4);
                                            } else {
                                                A04(interfaceC09360Ki, byteBufferAllocate, 8, jA003 + 8);
                                                jA009 = byteBufferAllocate.getLong();
                                            }
                                            long j7 = jA009 + j6;
                                            StringBuilder sb = new StringBuilder();
                                            while (true) {
                                                long j8 = 1 + j7;
                                                A04(interfaceC09360Ki, byteBufferAllocate, 1, j7);
                                                short s2 = (short) (byteBufferAllocate.get() & 255);
                                                if (s2 == 0) {
                                                    break;
                                                }
                                                sb.append((char) s2);
                                                j7 = j8;
                                            }
                                            strArr[i4] = sb.toString();
                                            if (i4 == Integer.MAX_VALUE) {
                                                throw new MinElf$ElfError("malformed DT_NEEDED section");
                                            }
                                            i4++;
                                        }
                                        jA003 += z ? 8L : 16L;
                                    } while (jA008 != 0);
                                    if (i4 == i2) {
                                        return strArr;
                                    }
                                    throw new MinElf$ElfError("malformed DT_NEEDED section");
                                }
                            }
                        }
                        jA00 += i;
                        i3++;
                        j2 = 16;
                    }
                    throw new MinElf$ElfError("did not find file offset of DT_STRTAB table");
                }
            } else {
                j3 += i;
                j4++;
            }
        }
        throw new MinElf$ElfError("ELF file does not contain dynamic linking information");
    }

    /* JADX WARN: Code restructure failed: missing block: B:165:0x00db, code lost:
    
        if (r4 == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x00dd, code lost:
    
        r0 = A01(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x00e1, code lost:
    
        if (r0 == null) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x00e3, code lost:
    
        r3.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x00ea, code lost:
    
        if (r3.isEmpty() != false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ec, code lost:
    
        r0 = p000X.AnonymousClass001.A1b(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] A06(InterfaceC09360Ki interfaceC09360Ki, String str) {
        String[] strArrA1b;
        String[] strArrA05;
        int i;
        StringBuilder sbA0k;
        byte b;
        AbstractC264515f.A01("soloader.NativeDeps.getDependencies[", str, "]");
        InterfaceC21510rm[] interfaceC21510rmArrA1Y = AnonymousClass001.A1Y(AbstractC17680kp.A00);
        if (interfaceC21510rmArrA1Y != null) {
            for (InterfaceC21510rm interfaceC21510rm : interfaceC21510rmArrA1Y) {
                interfaceC21510rm.C7t();
            }
        }
        try {
            try {
                try {
                    if (A05) {
                        String str2 = str;
                        if (A05) {
                            int length = str.length();
                            if (length <= 6) {
                                sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Invalid soName: ");
                            } else {
                                int i2 = 3;
                                int iCodePointAt = 5381;
                                while (true) {
                                    i = length - 3;
                                    if (i2 >= i) {
                                        break;
                                    }
                                    iCodePointAt = str.codePointAt(i2) + (iCodePointAt << 5) + iCodePointAt;
                                    i2++;
                                }
                                List list = (List) A01.get(Integer.valueOf(iCodePointAt));
                                if (list != null) {
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        int iIntValue = ((Integer) it.next()).intValue();
                                        int i3 = 3;
                                        for (int i4 = iIntValue; i3 < i && i4 < A02.length && (str.codePointAt(i3) & 255) == A02[i4]; i4++) {
                                            i3++;
                                        }
                                        if (i3 == i) {
                                            if (iIntValue != -1) {
                                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                int i5 = (iIntValue + length) - 6;
                                                int i6 = 0;
                                                boolean z = false;
                                                while (true) {
                                                    byte[] bArr = A02;
                                                    if (i5 >= bArr.length || (b = bArr[i5]) == 10) {
                                                        break;
                                                    }
                                                    if (b == 32) {
                                                        if (z) {
                                                            String strA01 = A01(i6);
                                                            if (strA01 == null) {
                                                                break;
                                                            }
                                                            arrayListA0t.add(strA01);
                                                            i6 = 0;
                                                            z = false;
                                                        } else {
                                                            continue;
                                                        }
                                                        i5++;
                                                    } else {
                                                        if (b < 48 || b > 57) {
                                                            break;
                                                        }
                                                        i6 = (i6 * 10) + (b - 48);
                                                        z = true;
                                                        i5++;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    strArrA1b = null;
                                }
                                sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Couldn't find ");
                                sbA0k.append(str);
                                str2 = " in native deps file";
                            }
                            Log.w("SoLoader[NativeDeps]", AnonymousClass001.A0e(str2, sbA0k));
                            strArrA1b = null;
                        } else {
                            strArrA1b = null;
                        }
                    } else {
                        strArrA1b = null;
                    }
                    if (strArrA1b != null) {
                        return strArrA1b;
                    }
                    Log.w("SoLoader[NativeDeps]", AbstractC10760Rg.A0k("Falling back to custom ELF parsing when loading ", str, ", this can be slow"));
                    if (interfaceC09360Ki instanceof C00V) {
                        C00V c00v = (C00V) interfaceC09360Ki;
                        int i7 = 0;
                        while (true) {
                            try {
                                strArrA05 = A05(c00v);
                                break;
                            } catch (ClosedByInterruptException e) {
                                i7++;
                                if (i7 > 4) {
                                    throw e;
                                }
                                Thread.interrupted();
                                Log.e("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e);
                                FileInputStream fileInputStream = new FileInputStream(c00v.A00);
                                c00v.A01 = fileInputStream;
                                c00v.A02 = fileInputStream.getChannel();
                            }
                        }
                    } else {
                        strArrA05 = A05(interfaceC09360Ki);
                    }
                    return strArrA05;
                } catch (Error | RuntimeException e2) {
                    throw e2;
                }
            } catch (MinElf$ElfError e3) {
                throw SoLoaderULErrorFactory.create(str, e3);
            }
        } finally {
            AbstractC17680kp.A01(null);
            AbstractC264515f.A00();
        }
    }

    @NeverInline
    public static void A03(StrictMode.ThreadPolicy threadPolicy, InterfaceC09360Ki interfaceC09360Ki, String str, int i) {
        String[] strArrA06 = A06(interfaceC09360Ki, str);
        Arrays.toString(strArrA06);
        for (String str2 : strArrA06) {
            if (!str2.startsWith("/") && !A03.contains(str2)) {
                C20050pB.A07(threadPolicy, str2, i);
            }
        }
    }
}

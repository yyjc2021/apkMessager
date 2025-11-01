package v2signature;

import com.facebook.privacy.e2ee.KeyPairVersion;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18O;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class V2SignatureUtils {

    public class ZipSections {
        public long A00;
        public long A01;
        public long A02;
        public ByteBuffer A03;
    }

    public static ByteBuffer A00(RandomAccessFile randomAccessFile, int i, long j) throws IOException {
        long length = randomAccessFile.length();
        if (j < 0 || j >= length) {
            throw AbstractC93754aD.A0k("offset: ", j);
        }
        if (i >= 0) {
            long j2 = i;
            if (j2 <= length) {
                if (j2 + j <= length) {
                    byte[] bArr = new byte[i];
                    randomAccessFile.seek(j);
                    randomAccessFile.read(bArr, 0, i);
                    return ByteBuffer.wrap(bArr);
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Exceed the boundary of file, offset : ");
                sbA0k.append(j);
                sbA0k.append(", length: ");
                sbA0k.append(i);
                sbA0k.append(", file size: ");
                sbA0k.append(length);
                throw C18O.A0R(sbA0k);
            }
        }
        throw AbstractC10760Rg.A03("length: ", i);
    }

    public static ZipSections A01(RandomAccessFile randomAccessFile) throws ZipFormatException {
        ZipSection zipSectionA02;
        if (randomAccessFile.length() < 22 || ((zipSectionA02 = A02(randomAccessFile, 0)) == null && (zipSectionA02 = A02(randomAccessFile, 65535)) == null)) {
            throw new ZipFormatException("ZIP End of Central Directory record not found");
        }
        ByteBuffer byteBuffer = zipSectionA02.A01;
        long j = zipSectionA02.A00;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        A04(byteBuffer);
        long j2 = byteBuffer.getInt(byteBuffer.position() + 16) & KeyPairVersion.UINT32MAX;
        if (j2 > j) {
            throw new ZipFormatException(AbstractC10760Rg.A0j("ZIP Central Directory start offset out of range: ", ". ZIP End of Central Directory offset: ", j2, j));
        }
        A04(byteBuffer);
        long j3 = byteBuffer.getInt(byteBuffer.position() + 12) & KeyPairVersion.UINT32MAX;
        long j4 = j2 + j3;
        if (j4 > j) {
            throw new ZipFormatException(AbstractC10760Rg.A0j("ZIP Central Directory overlaps with End of Central Directory. CD end: ", ", EoCD start: ", j4, j));
        }
        A04(byteBuffer);
        byteBuffer.getShort(byteBuffer.position() + 10);
        ZipSections zipSections = new ZipSections();
        zipSections.A00 = j2;
        zipSections.A01 = j3;
        zipSections.A02 = j;
        zipSections.A03 = byteBuffer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return zipSections;
    }

    public static ZipSection A02(RandomAccessFile randomAccessFile, int i) throws IOException {
        long length = randomAccessFile.length();
        if (length >= 22) {
            int iA09 = AbstractC50863Ofy.A09(i, length - 22) + 22;
            long j = length - iA09;
            ByteBuffer byteBufferA00 = A00(randomAccessFile, iA09, j);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferA00.order(byteOrder);
            A04(byteBufferA00);
            int iCapacity = byteBufferA00.capacity();
            if (iCapacity >= 22) {
                int iMin = Math.min(iCapacity - 22, 65535);
                int i2 = iCapacity - 22;
                int i3 = 0;
                while (true) {
                    if (i3 > iMin) {
                        break;
                    }
                    int i4 = i2 - i3;
                    if (byteBufferA00.getInt(i4) != 101010256 || (byteBufferA00.getShort(i4 + 20) & 65535) != i3) {
                        i3++;
                    } else if (i4 != -1) {
                        byteBufferA00.position(i4);
                        ByteBuffer byteBufferSlice = byteBufferA00.slice();
                        byteBufferSlice.order(byteOrder);
                        ZipSection zipSection = new ZipSection();
                        zipSection.A01 = byteBufferSlice;
                        zipSection.A00 = j + i4;
                        return zipSection;
                    }
                }
            }
        }
        return null;
    }

    public static ZipSection A03(RandomAccessFile randomAccessFile, ZipSections zipSections) throws IOException, V2SignatureNotFoundException {
        long j = zipSections.A00;
        long j2 = zipSections.A01 + j;
        long j3 = zipSections.A02;
        if (j2 != j3) {
            throw new V2SignatureNotFoundException(AbstractC10760Rg.A0j("ZIP Central Directory is not immediately followed by End of Central Directory. CD end: ", ", EoCD start: ", j2, j3));
        }
        if (j < 32) {
            throw new V2SignatureNotFoundException(AbstractC10760Rg.A0W("APK too small for APK Signing Block. ZIP Central Directory offset: ", j));
        }
        ByteBuffer byteBufferA00 = A00(randomAccessFile, 24, j - 24);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferA00.order(byteOrder);
        if (byteBufferA00.getLong(8) != 2334950737559900225L || byteBufferA00.getLong(16) != 3617552046287187010L) {
            throw new V2SignatureNotFoundException("No APK Signing Block before ZIP Central Directory");
        }
        long j4 = byteBufferA00.getLong(0);
        if (j4 < byteBufferA00.capacity() || j4 > 2147483639) {
            throw new V2SignatureNotFoundException(AbstractC10760Rg.A0W("APK Signing Block size out of range: ", j4));
        }
        int i = (int) (8 + j4);
        long j5 = j - i;
        if (j5 < 0) {
            throw new V2SignatureNotFoundException(AbstractC10760Rg.A0W("APK Signing Block offset out of range: ", j5));
        }
        ByteBuffer byteBufferA002 = A00(randomAccessFile, 8, j5);
        byteBufferA002.order(byteOrder);
        long j6 = byteBufferA002.getLong(0);
        if (j6 != j4) {
            throw new V2SignatureNotFoundException(AbstractC10760Rg.A0j("APK Signing Block sizes in header and footer do not match: ", " vs ", j6, j4));
        }
        ByteBuffer byteBufferA003 = A00(randomAccessFile, i, j5);
        ZipSection zipSection = new ZipSection();
        zipSection.A01 = byteBufferA003;
        zipSection.A00 = j5;
        return zipSection;
    }

    public static void A04(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw AnonymousClass001.A0L("ByteBuffer byte order must be little endian");
        }
    }

    public static boolean A05(String str) throws IOException {
        try {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
                try {
                    A06(A03(randomAccessFile, A01(randomAccessFile)), 1896449818);
                    try {
                        randomAccessFile.close();
                        return true;
                    } catch (IOException unused) {
                        return true;
                    }
                } catch (IOException | V2SignatureNotFoundException | V2TargetIDNotFoundException | ZipFormatException unused2) {
                    randomAccessFile.close();
                    return false;
                } catch (Throwable th) {
                    try {
                        randomAccessFile.close();
                        throw th;
                    } catch (IOException unused3) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (IOException | V2SignatureNotFoundException | V2TargetIDNotFoundException | ZipFormatException unused4) {
            return false;
        }
    }

    public static byte[] A06(ZipSection zipSection, int i) throws ZipFormatException, V2TargetIDNotFoundException {
        ByteBuffer byteBuffer = zipSection.A01;
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBuffer.order(byteOrder);
        byteBuffer.position(8);
        ByteBuffer byteBufferA0y = AbstractC50863Ofy.A0y(byteBuffer, byteBuffer.capacity() - 24);
        byteBufferA0y.order(byteOrder);
        int i2 = 0;
        while (byteBufferA0y.hasRemaining()) {
            i2++;
            if (byteBufferA0y.remaining() < 8) {
                break;
            }
            long j = byteBufferA0y.getLong();
            if (j < 4 || j > 2147483647L) {
                StringBuilder sbA0n = AnonymousClass001.A0n("APK Signing Block entry #");
                sbA0n.append(i2);
                sbA0n.append(" size out of range: ");
                throw new ZipFormatException(AbstractC50863Ofy.A0u(sbA0n, j));
            }
            int i3 = (int) j;
            int iPosition = byteBufferA0y.position() + i3;
            if (i3 > byteBufferA0y.remaining()) {
                throw new ZipFormatException(AbstractC10760Rg.A0s("APK Signing Block entry #", " size out of range: ", ", available: ", i2, i3, byteBufferA0y.remaining()));
            }
            if (byteBufferA0y.getInt() == i) {
                ByteBuffer byteBufferA0y2 = AbstractC50863Ofy.A0y(byteBufferA0y, Math.min((byteBufferA0y.position() + i3) - 4, byteBufferA0y.capacity()));
                int iCapacity = byteBufferA0y2.capacity();
                int i4 = 0;
                while (true) {
                    if (i4 >= byteBufferA0y2.capacity()) {
                        break;
                    }
                    if (byteBufferA0y2.get(i4) == 0) {
                        iCapacity = i4;
                        break;
                    }
                    i4++;
                }
                byte[] bArr = new byte[iCapacity];
                for (int i5 = 0; i5 < iCapacity; i5++) {
                    bArr[i5] = byteBufferA0y2.get(i5);
                }
                return bArr;
            }
            byteBufferA0y.position(iPosition);
        }
        throw new V2TargetIDNotFoundException(AbstractC10760Rg.A0i("ID ", "not found", i));
    }
}

package p000X;

import android.util.Pair;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.QoR, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54089QoR {
    public static final ImmutableList A00 = ImmutableList.m422of((byte) -66, (byte) 122, (byte) -49, (byte) -53, (byte) -105, (byte) -87, (byte) 66, (byte) -24, (byte) -100, (byte) 113, (byte) -103, (byte) -108, (byte) -111, (byte) -29, (byte) -81, (byte) -84);

    public static long A00(long j, long j2) {
        return Util.A0F(RoundingMode.HALF_UP, j, j2, 1000000L);
    }

    public static Pair A01(C132756Mc c132756Mc) {
        String str = c132756Mc.A0W;
        AbstractC116205dI.A03(str, "Codec string is null for Dolby Vision format.");
        List listSplitToList = Splitter.m408on('.').splitToList(str);
        if (listSplitToList.size() < 3) {
            AbstractC116545dq.A04("Boxes", AbstractC10760Rg.A0Z("Invalid Dolby Vision codec string: ", str));
            return null;
        }
        return Pair.create(Integer.valueOf(Integer.parseInt(C18N.A0w(listSplitToList, 1))), Integer.valueOf(Integer.parseInt(C18N.A0w(listSplitToList, 2))));
    }

    public static QI6 A02(C132756Mc c132756Mc) {
        int i;
        int i2;
        char[] cArr = C6OJ.A03;
        QI6 qi6A00 = QI6.A00(AbstractC50865Og0.A0P((byte[]) AbstractC53412Zr.A05(c132756Mc.A0c)));
        if (qi6A00 != null || c132756Mc.A0W == null) {
            return qi6A00;
        }
        Pair pairA01 = A01(c132756Mc);
        AbstractC116205dI.A03(pairA01, "Dolby Vision profile and level is not found.");
        int iA07 = AbstractC50864Ofz.A07(pairA01);
        int iA06 = AbstractC50864Ofz.A06(pairA01);
        byte[] bArr = new byte[24];
        if (iA07 != 8) {
            i = 0;
            if (iA07 == 9) {
                i = 2;
                i2 = 1;
            }
            bArr[0] = 1;
            bArr[1] = 0;
            byte b = (byte) ((iA07 & StringTreeSet.OFFSET_BASE_ENCODING) << 1);
            bArr[2] = b;
            AbstractC50863Ofy.A1C(b | ((iA06 >> 5) & 1), bArr, 2);
            byte b2 = (byte) ((iA06 & 31) << 3);
            bArr[3] = b2;
            byte b3 = (byte) (b2 | 4);
            bArr[3] = b3;
            byte b4 = b3;
            bArr[3] = b4;
            bArr[3] = (byte) (b4 | 1);
            byte b5 = (byte) (i << 4);
            bArr[4] = b5;
            bArr[4] = (byte) (b5 | (i2 << 2));
            return QI6.A00(AbstractC50865Og0.A0P(bArr));
        }
        i = 4;
        i2 = 0;
        bArr[0] = 1;
        bArr[1] = 0;
        byte b6 = (byte) ((iA07 & StringTreeSet.OFFSET_BASE_ENCODING) << 1);
        bArr[2] = b6;
        AbstractC50863Ofy.A1C(b6 | ((iA06 >> 5) & 1), bArr, 2);
        byte b22 = (byte) ((iA06 & 31) << 3);
        bArr[3] = b22;
        byte b32 = (byte) (b22 | 4);
        bArr[3] = b32;
        byte b42 = b32;
        bArr[3] = b42;
        bArr[3] = (byte) (b42 | 1);
        byte b52 = (byte) (i << 4);
        bArr[4] = b52;
        bArr[4] = (byte) (b52 | (i2 << 2));
        return QI6.A00(AbstractC50865Og0.A0P(bArr));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String A03(C132756Mc c132756Mc) {
        String str;
        String str2 = c132756Mc.A0b;
        AbstractC116205dI.A01(str2);
        switch (str2.hashCode()) {
            case -1851077871:
                if (str2.equals("video/dolby-vision")) {
                    QI6 qi6A02 = A02(c132756Mc);
                    AbstractC116205dI.A03(qi6A02, AbstractC10760Rg.A0Z("Dolby Vision Initialization data is not found for format: %s", str2));
                    int i = qi6A02.A00;
                    if (i == 5) {
                        return "dvh1";
                    }
                    if (i == 8) {
                        return "hvc1";
                    }
                    if (i != 9) {
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A0F(i, "Unsupported profile ", " for format: ", str2));
                    }
                    return "avc1";
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
            case -1664118616:
                if (str2.equals("video/3gpp")) {
                    return "s263";
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
            case -1662735862:
                if (str2.equals("video/av01")) {
                    return "av01";
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
            case -1662541442:
                if (str2.equals("video/hevc")) {
                    return "hvc1";
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
            case -1606874997:
                if (str2.equals("audio/amr-wb")) {
                    return "sawb";
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
            case -1003765268:
                str = "audio/vorbis";
                break;
            case -53558318:
                str = "audio/mp4a-latm";
                break;
            case 187094639:
                if (str2.equals("audio/raw")) {
                    int i2 = c132756Mc.A0H;
                    if (i2 == 2) {
                        return "sowt";
                    }
                    if (i2 == 268435456) {
                        return "twos";
                    }
                    throw AbstractC10760Rg.A03("Unsupported PCM encoding: ", i2);
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
            case 1187890754:
                if (str2.equals("video/mp4v-es")) {
                    return "mp4v-es";
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
            case 1331836563:
                if (str2.equals("video/apv")) {
                    return "apv1";
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
            case 1331836730:
                if (str2.equals("video/avc")) {
                    return "avc1";
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
            case 1503095341:
                if (str2.equals("audio/3gpp")) {
                    return "samr";
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
            case 1504891608:
                if (str2.equals("audio/opus")) {
                    return "Opus";
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
            case 1599127257:
                if (str2.equals("video/x-vnd.on2.vp9")) {
                    return "vp09";
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
            default:
                throw AbstractC10760Rg.A04("Unsupported format: ", str2);
        }
        if (str2.equals(str)) {
            return "mp4a";
        }
        throw AbstractC10760Rg.A04("Unsupported format: ", str2);
    }

    public static ByteBuffer A04() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Charset charset = StandardCharsets.UTF_8;
        arrayListA0t.add(ByteBuffer.wrap("isom".getBytes(charset)));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(131072);
        byteBufferAllocate.flip();
        arrayListA0t.add(byteBufferAllocate);
        int i = 0;
        String[] strArr = {"isom", "iso2", "mp41"};
        do {
            arrayListA0t.add(ByteBuffer.wrap(strArr[i].getBytes(charset)));
            i++;
        } while (i < 3);
        return AbstractC53810Qbk.A01("ftyp", arrayListA0t);
    }

    public static ByteBuffer A05(int i) {
        ArrayDeque arrayDequeA11 = AbstractC50863Ofy.A11();
        int i2 = 0;
        while (true) {
            arrayDequeA11.push(Byte.valueOf((byte) (i2 | (i & StringTreeSet.OFFSET_BASE_ENCODING))));
            i >>= 7;
            if (i <= 0) {
                break;
            }
            i2 = 128;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(arrayDequeA11.size());
        while (!arrayDequeA11.isEmpty()) {
            byteBufferAllocate.put(((Number) arrayDequeA11.removeFirst()).byteValue());
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ByteBuffer A06(C132756Mc c132756Mc) {
        List list = c132756Mc.A0c;
        AbstractC116205dI.A07(C18O.A1U(list.size(), 2), "csd-0 and/or csd-1 not found in the format for avcC box.");
        byte[] bArrA1X = AbstractC50863Ofy.A1X(list, 0);
        AbstractC116205dI.A07(C18O.A1T(bArrA1X.length), "csd-0 is empty for avcC box.");
        byte[] bArrA1X2 = AbstractC50863Ofy.A1X(list, 1);
        AbstractC116205dI.A07(C18O.A1T(bArrA1X2.length), "csd-1 is empty for avcC box.");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrA1X);
        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArrA1X2);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferWrap.limit() + byteBufferWrap2.limit() + 200);
        byteBufferAllocate.put((byte) 1);
        ImmutableList immutableListA01 = AbstractC53809Qbj.A01(byteBufferWrap);
        AbstractC116205dI.A07(AnonymousClass001.A1P(immutableListA01.size(), 1), "SPS data not found in csd0 for avcC box.");
        ByteBuffer byteBuffer = (ByteBuffer) immutableListA01.get(0);
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr);
        byteBuffer.rewind();
        C52723PsG c52723PsGA06 = AbstractC54069Qnd.A06(bArr, 1, iRemaining);
        byteBufferAllocate.put((byte) c52723PsGA06.A0A);
        byteBufferAllocate.put((byte) c52723PsGA06.A06);
        byteBufferAllocate.put((byte) c52723PsGA06.A08);
        byteBufferAllocate.put((byte) -1);
        byteBufferAllocate.put((byte) -31);
        byteBufferAllocate.putShort((short) byteBuffer.remaining());
        byteBufferAllocate.put(byteBuffer);
        byteBuffer.rewind();
        ImmutableList immutableListA012 = AbstractC53809Qbj.A01(byteBufferWrap2);
        AbstractC116205dI.A08(AnonymousClass001.A1P(immutableListA012.size(), 1), "PPS data not found in csd1.");
        byteBufferAllocate.put((byte) 1);
        ByteBuffer byteBuffer2 = (ByteBuffer) immutableListA012.get(0);
        byteBufferAllocate.putShort((short) byteBuffer2.remaining());
        byteBufferAllocate.put(byteBuffer2);
        byteBuffer2.rewind();
        byteBufferAllocate.flip();
        return AbstractC53810Qbk.A00("avcC", byteBufferAllocate);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ByteBuffer A07(C132756Mc c132756Mc) throws NumberFormatException {
        ByteBuffer byteBufferA10;
        int i;
        int i2;
        int iA00;
        ByteBuffer byteBufferAllocate;
        String str;
        String str2;
        ByteBuffer byteBufferWrap;
        byte b;
        Byte bValueOf;
        String str3 = c132756Mc.A0b;
        AbstractC116205dI.A01(str3);
        int iHashCode = str3.hashCode();
        switch (iHashCode) {
            case -1851077871:
                if (str3.equals("video/dolby-vision")) {
                    List list = c132756Mc.A0c;
                    AbstractC116205dI.A07(AbstractC165607oQ.A1b(list), "csd is not found in the format for dolby vision");
                    byte[] bArr = (byte[]) AbstractC53412Zr.A05(list);
                    QI6 qi6A02 = A02(c132756Mc);
                    AbstractC116205dI.A03(qi6A02, "Dolby vision codec is not supported.");
                    int i3 = qi6A02.A00;
                    ByteBuffer byteBufferA08 = i3 <= 8 ? A08(c132756Mc) : A06(c132756Mc);
                    AbstractC116205dI.A07(C18O.A1T(bArr.length), "csd is empty for dovi box.");
                    return AbstractC53810Qbk.A02(byteBufferA08, AbstractC53810Qbk.A00(i3 > 7 ? "dvvC" : "dvcC", ByteBuffer.wrap(bArr)));
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case -1664118616:
                if (str3.equals("video/3gpp")) {
                    byteBufferAllocate = ByteBuffer.allocate(7);
                    AbstractC50866Og1.A1R("    ", byteBufferAllocate);
                    byteBufferAllocate.put((byte) 0);
                    Pair pairA00 = CodecSpecificDataUtil.A00(c132756Mc);
                    if (pairA00 == null) {
                        Integer numA0m = AbstractC36436HSr.A0m();
                        pairA00 = new Pair(numA0m, numA0m);
                    }
                    byteBufferAllocate.put(((Number) pairA00.second).byteValue());
                    byteBufferAllocate.put(((Number) pairA00.first).byteValue());
                    byteBufferAllocate.flip();
                    str = "d263";
                    return AbstractC53810Qbk.A00(str, byteBufferAllocate);
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case -1662735862:
                if (str3.equals("video/av01")) {
                    return AbstractC53810Qbk.A00("av1C", ByteBuffer.wrap(AbstractC50863Ofy.A1X(c132756Mc.A0c, 0)));
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case -1662541442:
                if (str3.equals("video/hevc")) {
                    return A08(c132756Mc);
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case -1606874997:
                if (str3.equals("audio/amr-wb")) {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(200);
                    AbstractC50866Og1.A1R("    ", byteBufferAllocate2);
                    byteBufferAllocate2.put((byte) 0);
                    byteBufferAllocate2.putShort((short) -31745);
                    byteBufferAllocate2.put((byte) 0);
                    byteBufferAllocate2.put((byte) 1);
                    byteBufferAllocate2.flip();
                    return AbstractC53810Qbk.A00("damr", byteBufferAllocate2);
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case -1003765268:
                str2 = "audio/vorbis";
                if (str3.equals(str2)) {
                    List list2 = c132756Mc.A0c;
                    AbstractC116205dI.A07(!list2.isEmpty(), "csd-0 not found in the format for esds box.");
                    byte[] bArrA1X = AbstractC50863Ofy.A1X(list2, 0);
                    AbstractC116205dI.A07(C18O.A1T(bArrA1X.length), "csd-0 is empty for esds box.");
                    boolean zEquals = str3.equals("audio/vorbis");
                    if (zEquals) {
                        AbstractC116205dI.A07(AbstractC165627oS.A1W(list2.size(), 1), "csd-1 should contain setup header for Vorbis.");
                        byte[] bArrA1X2 = AbstractC50863Ofy.A1X(list2, 0);
                        int length = bArrA1X2.length;
                        int i4 = (length / 255) + 1;
                        byte[] bArr2 = new byte[i4];
                        Arrays.fill(bArr2, (byte) -1);
                        bArr2[i4 - 1] = (byte) (length % 255);
                        byte[] bArrA1X3 = AbstractC50863Ofy.A1X(list2, 1);
                        int length2 = bArrA1X3.length;
                        AbstractC116205dI.A07(length2 > 0, "csd-1 should be present and contain setup header for Vorbis.");
                        byteBufferWrap = ByteBuffer.allocate(i4 + length + length2 + 2);
                        byteBufferWrap.put((byte) 2);
                        byteBufferWrap.put(bArr2);
                        byteBufferWrap.put((byte) 0);
                        byteBufferWrap.put(bArrA1X2);
                        byteBufferWrap.put(bArrA1X3);
                        byteBufferWrap.flip();
                    } else {
                        byteBufferWrap = ByteBuffer.wrap(bArrA1X);
                    }
                    int i5 = c132756Mc.A0I;
                    int i6 = c132756Mc.A04;
                    boolean zA09 = AbstractC116985ea.A09(str3);
                    int iRemaining = byteBufferWrap.remaining();
                    ByteBuffer byteBufferA05 = A05(iRemaining);
                    ByteBuffer byteBufferA052 = A05(byteBufferA05.remaining() + iRemaining + 14);
                    ByteBuffer byteBufferA053 = A05(byteBufferA05.remaining() + iRemaining + byteBufferA052.remaining() + 21);
                    byteBufferAllocate = AbstractC50865Og0.A10(iRemaining + 200, 0);
                    byteBufferAllocate.put((byte) 3);
                    byteBufferAllocate.put(byteBufferA053);
                    byteBufferAllocate.putShort((short) 0);
                    byteBufferAllocate.put(zA09 ? (byte) 31 : (byte) 0);
                    byteBufferAllocate.put((byte) 4);
                    byteBufferAllocate.put(byteBufferA052);
                    switch (iHashCode) {
                        case -1003765268:
                            if (zEquals) {
                                b = -35;
                                bValueOf = Byte.valueOf(b);
                                break;
                            }
                            bValueOf = null;
                            break;
                        case -53558318:
                            if (str3.equals("audio/mp4a-latm")) {
                                b = 64;
                                bValueOf = Byte.valueOf(b);
                                break;
                            }
                            bValueOf = null;
                            break;
                        case 1187890754:
                            if (str3.equals("video/mp4v-es")) {
                                b = 32;
                                bValueOf = Byte.valueOf(b);
                                break;
                            }
                            bValueOf = null;
                            break;
                        default:
                            bValueOf = null;
                            break;
                    }
                    AbstractC116205dI.A01(bValueOf);
                    byteBufferAllocate.put(bValueOf.byteValue());
                    byteBufferAllocate.put((byte) ((zA09 ? 16 : 20) | 1));
                    byteBufferAllocate.putShort((short) (((zA09 ? 96000 : 768) >> 8) & 65535));
                    byteBufferAllocate.put((byte) 0);
                    if (i5 == -1) {
                        i5 = 0;
                    }
                    byteBufferAllocate.putInt(i5);
                    byteBufferAllocate.putInt(i6 != -1 ? i6 : 0);
                    byteBufferAllocate.put((byte) 5);
                    byteBufferAllocate.put(byteBufferA05);
                    byteBufferAllocate.put(byteBufferWrap);
                    byteBufferWrap.rewind();
                    byteBufferAllocate.put((byte) 6);
                    byteBufferAllocate.put((byte) 1);
                    byteBufferAllocate.put((byte) 2);
                    byteBufferAllocate.flip();
                    str = "esds";
                    return AbstractC53810Qbk.A00(str, byteBufferAllocate);
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case -53558318:
                str2 = "audio/mp4a-latm";
                if (str3.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case 187094639:
                if (str3.equals("audio/raw")) {
                    return ByteBuffer.allocate(0);
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case 1187890754:
                str2 = "video/mp4v-es";
                if (str3.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case 1331836563:
                if (str3.equals("video/apv")) {
                    List list3 = c132756Mc.A0c;
                    AbstractC116205dI.A07(!list3.isEmpty(), "csd-0 is not found in the format for avpC box");
                    byte[] bArrA1X4 = AbstractC50863Ofy.A1X(list3, 0);
                    int length3 = bArrA1X4.length;
                    AbstractC116205dI.A07(length3 > 0, "csd-0 is empty for avpC box.");
                    byteBufferAllocate = AbstractC50865Og0.A10(length3 + 4, 0);
                    byteBufferAllocate.put(bArrA1X4);
                    byteBufferAllocate.flip();
                    str = "apvC";
                    return AbstractC53810Qbk.A00(str, byteBufferAllocate);
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case 1331836730:
                if (str3.equals("video/avc")) {
                    return A06(c132756Mc);
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case 1503095341:
                if (str3.equals("audio/3gpp")) {
                    ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(200);
                    AbstractC50866Og1.A1R("    ", byteBufferAllocate3);
                    byteBufferAllocate3.put((byte) 0);
                    byteBufferAllocate3.putShort((short) -32257);
                    byteBufferAllocate3.put((byte) 0);
                    byteBufferAllocate3.put((byte) 1);
                    byteBufferAllocate3.flip();
                    return AbstractC53810Qbk.A00("damr", byteBufferAllocate3);
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case 1504891608:
                if (str3.equals("audio/opus")) {
                    List list4 = c132756Mc.A0c;
                    AbstractC116205dI.A07(!list4.isEmpty(), "csd-0 not found in the format for dOps box.");
                    byte[] bArrA1X5 = AbstractC50863Ofy.A1X(list4, 0);
                    int length4 = bArrA1X5.length;
                    AbstractC116205dI.A07(length4 >= 8, "As csd0 contains 'OpusHead' in first 8 bytes, csd0 length should be greater than 8");
                    byteBufferAllocate = ByteBuffer.allocate(length4);
                    byteBufferAllocate.put(bArrA1X5, 8, length4 - 8);
                    byteBufferAllocate.flip();
                    str = "dOps";
                    return AbstractC53810Qbk.A00(str, byteBufferAllocate);
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            case 1599127257:
                if (str3.equals("video/x-vnd.on2.vp9")) {
                    List list5 = c132756Mc.A0c;
                    int i7 = 1;
                    AbstractC116205dI.A07(!list5.isEmpty(), "csd-0 is not found in the format for vpcC box");
                    byte[] bArrA1X6 = AbstractC50863Ofy.A1X(list5, 0);
                    int length5 = bArrA1X6.length;
                    AbstractC116205dI.A07(AbstractC165627oS.A1W(length5, 3), "csd-0 for vp9 is invalid.");
                    if (C1TD.A02(bArrA1X6) == 16777216) {
                        byteBufferA10 = ByteBuffer.wrap(bArrA1X6);
                    } else {
                        byteBufferA10 = AbstractC50865Og0.A10(200, EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
                        C133286Oe c133286Oe = c132756Mc.A0S;
                        if (c133286Oe == null || (i = c133286Oe.A02) == -1) {
                            i = 0;
                        }
                        byte b2 = 0;
                        byte b3 = 0;
                        byte b4 = 10;
                        byte b5 = 8;
                        for (int i8 = 0; i8 < length5; i8 += 3) {
                            byte b6 = bArrA1X6[i8];
                            int i9 = i8 + 2;
                            if (b6 == 1) {
                                b2 = bArrA1X6[i9];
                            } else if (b6 == 2) {
                                b4 = bArrA1X6[i9];
                            } else if (b6 == 3) {
                                b5 = bArrA1X6[i9];
                            } else if (b6 == 4) {
                                b3 = bArrA1X6[i9];
                            }
                        }
                        ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(3);
                        byteBufferAllocate4.put(b2);
                        byteBufferAllocate4.put(b4);
                        byteBufferAllocate4.put((byte) (i | (b5 << 4) | (b3 << 1)));
                        byteBufferAllocate4.flip();
                        byteBufferA10.put(byteBufferAllocate4);
                        if (c133286Oe != null) {
                            int i10 = c133286Oe.A03;
                            if (i10 != 2) {
                                i7 = 9;
                                if (i10 != 6) {
                                    i7 = 1;
                                }
                            } else {
                                i7 = 5;
                            }
                            iA00 = C133286Oe.A00(c133286Oe.A04);
                            if (i10 != 2) {
                                i2 = 9;
                                if (i10 != 6) {
                                    i2 = 1;
                                }
                            } else {
                                i2 = 6;
                            }
                        } else {
                            i2 = 1;
                            iA00 = 1;
                        }
                        byteBufferA10.put((byte) i7);
                        byteBufferA10.put((byte) iA00);
                        byteBufferA10.put((byte) i2);
                        byteBufferA10.putShort((short) 0);
                        byteBufferA10.flip();
                    }
                    return AbstractC53810Qbk.A00("vpcC", byteBufferA10);
                }
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
            default:
                throw AbstractC10760Rg.A04("Unsupported format: ", str3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ByteBuffer A08(C132756Mc c132756Mc) {
        List list = c132756Mc.A0c;
        AbstractC116205dI.A07(!list.isEmpty(), "csd-0 not found in the format for hvcC box.");
        byte[] bArrA1X = AbstractC50863Ofy.A1X(list, 0);
        AbstractC116205dI.A07(C18O.A1T(bArrA1X.length), "csd-0 is empty for hvcC box.");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrA1X);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferWrap.limit() + 200);
        ImmutableList immutableListA01 = AbstractC53809Qbj.A01(byteBufferWrap);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i = 0; i < immutableListA01.size(); i++) {
            ByteBuffer byteBuffer = (ByteBuffer) immutableListA01.get(i);
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(byteBuffer.limit());
            int i2 = 0;
            for (int i3 = 0; i3 < byteBuffer.limit(); i3++) {
                if (byteBuffer.get(i3) != 3 || i2 < 2) {
                    byteBufferAllocate2.put(byteBuffer.get(i3));
                }
                i2++;
                if (byteBuffer.get(i3) != 0) {
                    i2 = 0;
                }
            }
            byteBufferAllocate2.flip();
            arrayListA0t.add(byteBufferAllocate2);
        }
        byteBufferAllocate.put((byte) 1);
        ByteBuffer byteBuffer2 = (ByteBuffer) arrayListA0t.get(0);
        if (byteBuffer2.get(byteBuffer2.position()) != 64) {
            throw AnonymousClass001.A0L("First NALU in csd-0 is not the VPS.");
        }
        byteBufferAllocate.put(byteBuffer2.get(6));
        byteBufferAllocate.putInt(byteBuffer2.getInt(7));
        byteBufferAllocate.putInt(byteBuffer2.getInt(11));
        byteBufferAllocate.putShort(byteBuffer2.getShort(15));
        byteBufferAllocate.put(byteBuffer2.get(17));
        byteBufferAllocate.putShort((short) -4096);
        byteBufferAllocate.put((byte) -4);
        ByteBuffer byteBuffer3 = (ByteBuffer) immutableListA01.get(1);
        int iRemaining = byteBuffer3.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer3.get(bArr);
        byteBuffer3.rewind();
        C52727PsL c52727PsLA05 = AbstractC54069Qnd.A05(null, bArr, 0, iRemaining);
        byte b = (byte) (c52727PsLA05.A03 | 252);
        byte b2 = (byte) (c52727PsLA05.A02 | 248);
        byte b3 = (byte) (c52727PsLA05.A01 | 248);
        byteBufferAllocate.put(b);
        byteBufferAllocate.put(b2);
        byteBufferAllocate.put(b3);
        byteBufferAllocate.putShort((short) 0);
        byteBufferAllocate.put((byte) 15);
        byteBufferAllocate.put((byte) immutableListA01.size());
        for (int i4 = 0; i4 < immutableListA01.size(); i4++) {
            ByteBuffer byteBuffer4 = (ByteBuffer) immutableListA01.get(i4);
            byteBufferAllocate.put((byte) ((byteBuffer4.get(0) >> 1) & 63));
            byteBufferAllocate.putShort((short) 1);
            byteBufferAllocate.putShort((short) byteBuffer4.limit());
            byteBufferAllocate.put(byteBuffer4);
        }
        byteBufferAllocate.flip();
        return AbstractC53810Qbk.A00("hvcC", byteBufferAllocate);
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ByteBuffer A09(QO5 qo5, List list, int i, boolean z) {
        ByteBuffer byteBufferA00;
        ByteBuffer byteBufferA01;
        ByteBuffer byteBufferAllocate;
        ByteBuffer byteBufferAllocate2;
        String str;
        ByteBuffer byteBufferA002;
        int i2;
        ByteBuffer byteBufferA012;
        String str2;
        String str3;
        int[] iArr;
        ByteBuffer byteBufferAllocate3;
        long jA00;
        ByteBuffer byteBufferAllocate4;
        int i3;
        int i4;
        ByteBuffer byteBufferAllocate5;
        C54202QyG c54202QyG = qo5.A02;
        int i5 = (int) c54202QyG.A00;
        int i6 = (int) c54202QyG.A01;
        long jMin = Long.MAX_VALUE;
        for (int i7 = 0; i7 < list.size(); i7++) {
            QQC qqc = (QQC) list.get(i7);
            if (!qqc.A09.isEmpty()) {
                jMin = Math.min(((QJF) qqc.A09.get(0)).A02, jMin);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = -9223372036854775807L;
        }
        int length = 0;
        if (!z && jMin == -9223372036854775807L) {
            return ByteBuffer.allocate(0);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        long jMax = 0;
        int i8 = 1;
        int i9 = 0;
        while (true) {
            int i10 = i9;
            if (i10 >= list.size()) {
                ByteBuffer byteBufferA10 = AbstractC50865Og0.A10(200, 0);
                byteBufferA10.putInt(i5);
                byteBufferA10.putInt(i6);
                byteBufferA10.putInt(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                byteBufferA10.putInt((int) A00(jMax, 10000L));
                byteBufferA10.putInt(65536);
                byteBufferA10.putShort((short) 256);
                byteBufferA10.putShort((short) 0);
                byteBufferA10.putInt(0);
                byteBufferA10.putInt(0);
                int[] iArr2 = {65536, 0, 0, 0, 65536, 0, 0, 0, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING};
                int i11 = 0;
                do {
                    byteBufferA10.putInt(iArr2[i11]);
                    i11++;
                } while (i11 < 9);
                int i12 = 0;
                do {
                    byteBufferA10.putInt(0);
                    i12++;
                } while (i12 < 6);
                byteBufferA10.putInt(i8);
                byteBufferA10.flip();
                ByteBuffer byteBufferA003 = AbstractC53810Qbk.A00("mvhd", byteBufferA10);
                C54197QyB c54197QyB = qo5.A00;
                if (c54197QyB == null) {
                    byteBufferA00 = ByteBuffer.allocate(0);
                } else {
                    String str4 = String.format(Locale.US, "%+.4f%+.4f/", Float.valueOf(c54197QyB.A00), Float.valueOf(c54197QyB.A01));
                    ByteBuffer byteBufferAllocate6 = ByteBuffer.allocate(str4.length() + 2 + 2);
                    byteBufferAllocate6.putShort((short) (byteBufferAllocate6.capacity() - 4));
                    byteBufferAllocate6.putShort((short) 5575);
                    AbstractC50866Og1.A1R(str4, byteBufferAllocate6);
                    AbstractC116205dI.A06(byteBufferAllocate6.limit() == byteBufferAllocate6.capacity());
                    byteBufferAllocate6.flip();
                    ByteBuffer byteBufferAllocate7 = ByteBuffer.allocate(byteBufferAllocate6.remaining() + 4 + 4);
                    byteBufferAllocate7.putInt(byteBufferAllocate6.remaining() + 4 + 4);
                    byteBufferAllocate7.put(new byte[]{-87, 120, 121, 122}, 0, 4);
                    byteBufferAllocate7.put(byteBufferAllocate6);
                    byteBufferAllocate7.flip();
                    byteBufferA00 = AbstractC53810Qbk.A00("udta", byteBufferAllocate7);
                }
                Set set = qo5.A03;
                if (set.isEmpty()) {
                    byteBufferA01 = ByteBuffer.allocate(0);
                } else {
                    ByteBuffer byteBufferA0A = A0A("mdta", "");
                    ArrayList arrayListA02 = AbstractC29301Ir.A02(set);
                    int length2 = 0;
                    for (int i13 = 0; i13 < arrayListA02.size(); i13++) {
                        length2 += ((C54208QyM) arrayListA02.get(i13)).A02.length() + 8;
                    }
                    ByteBuffer byteBufferA102 = AbstractC50865Og0.A10(length2 + 8, 0);
                    byteBufferA102.putInt(arrayListA02.size());
                    for (int i14 = 0; i14 < arrayListA02.size(); i14++) {
                        byteBufferA102.put(AbstractC53810Qbk.A00("mdta", ByteBuffer.wrap(AbstractC50863Ofy.A1W(((C54208QyM) arrayListA02.get(i14)).A02))));
                    }
                    byteBufferA102.flip();
                    ByteBuffer byteBufferA004 = AbstractC53810Qbk.A00(PublicKeyStoreImplKt.DEVICE_TO_DEVICE_KEYS_VALUE, byteBufferA102);
                    ArrayList arrayListA022 = AbstractC29301Ir.A02(set);
                    int i15 = 0;
                    for (int i16 = 0; i16 < arrayListA022.size(); i16++) {
                        length += ((C54208QyM) arrayListA022.get(i16)).A03.length + 16 + 8;
                    }
                    ByteBuffer byteBufferAllocate8 = ByteBuffer.allocate(length);
                    while (i15 < arrayListA022.size()) {
                        int i17 = i15 + 1;
                        C54208QyM c54208QyM = (C54208QyM) arrayListA022.get(i15);
                        byte[] bArr = c54208QyM.A03;
                        ByteBuffer byteBufferAllocate9 = ByteBuffer.allocate(bArr.length + 8);
                        byteBufferAllocate9.putInt(c54208QyM.A01);
                        byteBufferAllocate9.putInt(c54208QyM.A00);
                        byteBufferAllocate9.put(bArr);
                        byteBufferAllocate9.flip();
                        ByteBuffer byteBufferA005 = AbstractC53810Qbk.A00("data", byteBufferAllocate9);
                        byteBufferAllocate8.putInt(byteBufferA005.remaining() + 8);
                        byteBufferAllocate8.putInt(i17);
                        byteBufferAllocate8.put(byteBufferA005);
                        i15 = i17;
                    }
                    byteBufferAllocate8.flip();
                    byteBufferA01 = AbstractC53810Qbk.A01("meta", Arrays.asList(byteBufferA0A, byteBufferA004, AbstractC53810Qbk.A00("ilst", byteBufferAllocate8)));
                }
                ArrayList arrayListA15 = ECG.A15(byteBufferA003);
                arrayListA15.add(byteBufferA00);
                arrayListA15.add(byteBufferA01);
                arrayListA15.addAll(arrayListA0t);
                if (z) {
                    arrayListA15.add(AbstractC53810Qbk.A01("mvex", arrayListA0t2));
                }
                return AbstractC53810Qbk.A01("moov", arrayListA15);
            }
            QQC qqc2 = (QQC) list.get(i10);
            if (z || !qqc2.A09.isEmpty()) {
                C132756Mc c132756McA0O = qqc2.A04;
                if (AbstractC57752iI.A00(c132756McA0O.A0b, "video/av01") && c132756McA0O.A0c.isEmpty()) {
                    C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756McA0O);
                    byte[] bArr2 = qqc2.A02;
                    AbstractC116205dI.A01(bArr2);
                    c133136NoA0N.A0a = ImmutableList.m411of((Object) bArr2);
                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0N);
                }
                String str5 = c132756McA0O.A0a;
                String iSO3Language = str5;
                if (str5 == null) {
                    iSO3Language = null;
                } else {
                    Locale localeForLanguageTag = Locale.forLanguageTag(iSO3Language);
                    if (!localeForLanguageTag.getISO3Language().isEmpty()) {
                        iSO3Language = localeForLanguageTag.getISO3Language();
                    }
                }
                ArrayList arrayListA0C = A0C(qqc2.A09, qqc2.A00(), i, qqc2.A00);
                long jA0D = 0;
                for (int i18 = 0; i18 < arrayListA0C.size(); i18++) {
                    jA0D += AbstractC50864Ofz.A0D(arrayListA0C, i18);
                }
                long j = qqc2.A09.isEmpty() ? 0L : ((QJF) qqc2.A09.get(0)).A02;
                long jA0F = Util.A0F(RoundingMode.HALF_UP, jA0D, 1000000L, qqc2.A00());
                if (j < 0) {
                    jA0F -= Math.abs(j);
                }
                String str6 = c132756McA0O.A0b;
                int iA00 = AbstractC116985ea.A00(str6);
                ByteBuffer byteBufferAllocate10 = ByteBuffer.allocate((arrayListA0C.size() * 8) + 200);
                byteBufferAllocate10.putInt(0);
                int iPosition = byteBufferAllocate10.position();
                byteBufferAllocate10.putInt(0);
                long j2 = -1;
                int i19 = 0;
                int iPosition2 = -1;
                for (int i20 = 0; i20 < arrayListA0C.size(); i20++) {
                    int iA0D = AbstractC50864Ofz.A0D(arrayListA0C, i20);
                    if (j2 != iA0D) {
                        j2 = iA0D;
                        iPosition2 = byteBufferAllocate10.position();
                        byteBufferAllocate10.putInt(1);
                        byteBufferAllocate10.putInt(iA0D);
                        i19++;
                    } else {
                        byteBufferAllocate10.putInt(iPosition2, byteBufferAllocate10.getInt(iPosition2) + 1);
                    }
                }
                byteBufferAllocate10.putInt(iPosition, i19);
                byteBufferAllocate10.flip();
                ByteBuffer byteBufferA006 = AbstractC53810Qbk.A00("stts", byteBufferAllocate10);
                if (AbstractC116985ea.A09(str6)) {
                    ArrayList arrayListA0D = A0D(qqc2.A09, arrayListA0C, qqc2.A00());
                    if (arrayListA0D.isEmpty()) {
                        byteBufferAllocate = ByteBuffer.allocate(0);
                    } else {
                        ByteBuffer byteBufferAllocate11 = ByteBuffer.allocate((arrayListA0D.size() * 2 * 4) + 8);
                        byteBufferAllocate11.putInt(EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
                        int iPosition3 = byteBufferAllocate11.position();
                        byteBufferAllocate11.putInt(0);
                        int i21 = 0;
                        int i22 = -1;
                        int iPosition4 = -1;
                        for (int i23 = 0; i23 < arrayListA0D.size(); i23++) {
                            int iA0D2 = AbstractC50864Ofz.A0D(arrayListA0D, i23);
                            if (i22 != iA0D2) {
                                iPosition4 = byteBufferAllocate11.position();
                                byteBufferAllocate11.putInt(1);
                                byteBufferAllocate11.putInt(iA0D2);
                                i21++;
                                i22 = iA0D2;
                            } else {
                                byteBufferAllocate11.putInt(iPosition4, byteBufferAllocate11.getInt(iPosition4) + 1);
                            }
                        }
                        byteBufferAllocate11.putInt(iPosition3, i21);
                        byteBufferAllocate11.flip();
                        byteBufferAllocate = AbstractC53810Qbk.A00("ctts", byteBufferAllocate11);
                    }
                    List list2 = qqc2.A09;
                    ByteBuffer byteBufferAllocate12 = ByteBuffer.allocate((list2.size() * 4) + 200);
                    byteBufferAllocate12.putInt(0);
                    byteBufferAllocate12.putInt(0);
                    byteBufferAllocate12.putInt(list2.size());
                    for (int i24 = 0; i24 < list2.size(); i24++) {
                        byteBufferAllocate12.putInt(((QJF) list2.get(i24)).A01);
                    }
                    byteBufferAllocate12.flip();
                    ByteBuffer byteBufferA007 = AbstractC53810Qbk.A00("stsz", byteBufferAllocate12);
                    List list3 = qqc2.A08;
                    ByteBuffer byteBufferAllocate13 = ByteBuffer.allocate((list3.size() * 12) + 200);
                    byteBufferAllocate13.putInt(0);
                    int iPosition5 = byteBufferAllocate13.position();
                    byteBufferAllocate13.putInt(0);
                    int i25 = 0;
                    int i26 = -1;
                    int i27 = 1;
                    for (int i28 = 0; i28 < list3.size(); i28++) {
                        int iA06 = AbstractC93754aD.A06(list3, i28);
                        if (iA06 != i26) {
                            byteBufferAllocate13.putInt(i27);
                            byteBufferAllocate13.putInt(iA06);
                            byteBufferAllocate13.putInt(1);
                            i25++;
                            i26 = iA06;
                        }
                        i27++;
                    }
                    byteBufferAllocate13.putInt(iPosition5, i25);
                    byteBufferAllocate13.flip();
                    ByteBuffer byteBufferA008 = AbstractC53810Qbk.A00("stsc", byteBufferAllocate13);
                    List list4 = qqc2.A07;
                    int size = list4.size();
                    if (z) {
                        byteBufferAllocate2 = AbstractC50865Og0.A10((size * 4) + 8, 0);
                        byteBufferAllocate2.putInt(list4.size());
                        for (int i29 = 0; i29 < list4.size(); i29++) {
                            long jA08 = ECI.A08(list4, i29);
                            AbstractC116205dI.A08(ECH.A1Z((jA08 > KeyPairVersion.UINT32MAX ? 1 : (jA08 == KeyPairVersion.UINT32MAX ? 0 : -1))), "Only 32-bit chunk offset is allowed");
                            byteBufferAllocate2.putInt((int) jA08);
                        }
                        byteBufferAllocate2.flip();
                        str = "stco";
                    } else {
                        byteBufferAllocate2 = ByteBuffer.allocate((size * 2 * 4) + 8);
                        byteBufferAllocate2.putInt(0);
                        byteBufferAllocate2.putInt(list4.size());
                        for (int i30 = 0; i30 < list4.size(); i30++) {
                            byteBufferAllocate2.putLong(ECI.A08(list4, i30));
                        }
                        byteBufferAllocate2.flip();
                        str = "co64";
                    }
                    ByteBuffer byteBufferA009 = AbstractC53810Qbk.A00(str, byteBufferAllocate2);
                    if (iA00 == -1 || iA00 == 5) {
                        ByteBuffer byteBufferA103 = AbstractC50865Og0.A10(200, 0);
                        byteBufferA103.flip();
                        byteBufferA002 = AbstractC53810Qbk.A00("nmhd", byteBufferA103);
                        ByteBuffer byteBufferAllocate14 = ByteBuffer.allocate(200);
                        AbstractC116205dI.A01(str6);
                        byte[] bArrA1W = AbstractC50863Ofy.A1W(str6);
                        byteBufferAllocate14.put(bArrA1W);
                        byteBufferAllocate14.put((byte) 0);
                        byteBufferAllocate14.put(bArrA1W);
                        byteBufferAllocate14.put((byte) 0);
                        byteBufferAllocate14.flip();
                        i2 = 3;
                        byteBufferA012 = AbstractC53810Qbk.A01("stbl", Arrays.asList(A0B(AbstractC53810Qbk.A00("mett", byteBufferAllocate14)), byteBufferA006, byteBufferA007, byteBufferA008, byteBufferA009));
                        str2 = "meta";
                        str3 = "MetaHandle";
                    } else {
                        if (iA00 == 1) {
                            ByteBuffer byteBufferA104 = AbstractC50865Og0.A10(200, 0);
                            byteBufferA104.putShort((short) 0);
                            byteBufferA104.putShort((short) 0);
                            byteBufferA104.flip();
                            byteBufferA002 = AbstractC53810Qbk.A00("smhd", byteBufferA104);
                            String strA03 = A03(c132756McA0O);
                            ByteBuffer byteBufferA07 = A07(c132756McA0O);
                            ByteBuffer byteBufferA105 = AbstractC50865Og0.A10(byteBufferA07.remaining() + 200, 0);
                            byteBufferA105.putShort((short) 0);
                            byteBufferA105.putShort((short) 1);
                            byteBufferA105.putInt(0);
                            byteBufferA105.putInt(0);
                            byteBufferA105.putShort((short) c132756McA0O.A06);
                            byteBufferA105.putShort((short) 16);
                            byteBufferA105.putShort((short) 0);
                            byteBufferA105.putShort((short) 0);
                            byteBufferA105.putInt(c132756McA0O.A0L << 16);
                            byteBufferA105.put(byteBufferA07);
                            byteBufferA105.flip();
                            byteBufferA012 = AbstractC53810Qbk.A01("stbl", Arrays.asList(A0B(AbstractC53810Qbk.A00(strA03, byteBufferA105)), byteBufferA006, byteBufferA007, byteBufferA008, byteBufferA009));
                            str2 = "soun";
                            str3 = "SoundHandle";
                        } else {
                            if (iA00 != 2) {
                                throw AnonymousClass001.A0L("Unsupported track type");
                            }
                            ByteBuffer byteBufferA106 = AbstractC50865Og0.A10(200, 0);
                            byteBufferA106.putShort((short) 0);
                            byteBufferA106.putShort((short) 0);
                            byteBufferA106.putShort((short) 0);
                            byteBufferA106.putShort((short) 0);
                            byteBufferA106.flip();
                            byteBufferA002 = AbstractC53810Qbk.A00("vmhd", byteBufferA106);
                            ByteBuffer byteBufferA072 = A07(c132756McA0O);
                            String strA032 = A03(c132756McA0O);
                            ByteBuffer byteBufferA107 = AbstractC50865Og0.A10(byteBufferA072.limit() + 200, 0);
                            byteBufferA107.putShort((short) 0);
                            byteBufferA107.putShort((short) 1);
                            byteBufferA107.putShort((short) 0);
                            byteBufferA107.putShort((short) 0);
                            byteBufferA107.putInt(0);
                            byteBufferA107.putInt(0);
                            byteBufferA107.putInt(0);
                            int i31 = c132756McA0O.A0Q;
                            byteBufferA107.putShort(i31 != -1 ? (short) i31 : (short) 0);
                            int i32 = c132756McA0O.A0D;
                            byteBufferA107.putShort(i32 != -1 ? (short) i32 : (short) 0);
                            byteBufferA107.putInt(4718592);
                            byteBufferA107.putInt(4718592);
                            byteBufferA107.putInt(0);
                            byteBufferA107.putShort((short) 1);
                            byteBufferA107.putLong(0L);
                            byteBufferA107.putLong(0L);
                            byteBufferA107.putLong(0L);
                            byteBufferA107.putLong(0L);
                            byteBufferA107.putShort((short) 24);
                            byteBufferA107.putShort((short) -1);
                            byteBufferA107.put(byteBufferA072);
                            C133286Oe c133286Oe = c132756McA0O.A0S;
                            if (c133286Oe != null && strA032.equals("vp09")) {
                                byte[] bArr3 = c133286Oe.A06;
                                if (bArr3 != null) {
                                    ByteBuffer byteBufferA108 = AbstractC50865Og0.A10(200, 0);
                                    byteBufferA108.put(bArr3);
                                    byteBufferA108.flip();
                                    byteBufferAllocate5 = AbstractC53810Qbk.A00("SmDm", byteBufferA108);
                                } else {
                                    byteBufferAllocate5 = ByteBuffer.allocate(0);
                                }
                                byteBufferA107.put(byteBufferAllocate5);
                            }
                            ByteBuffer byteBufferAllocate15 = ByteBuffer.allocate(8);
                            byteBufferAllocate15.putInt(65536);
                            byteBufferAllocate15.putInt(65536);
                            byteBufferAllocate15.rewind();
                            byteBufferA107.put(AbstractC53810Qbk.A00("pasp", byteBufferAllocate15));
                            if (c133286Oe != null) {
                                ByteBuffer byteBufferAllocate16 = ByteBuffer.allocate(20);
                                byteBufferAllocate16.put((byte) 110);
                                byteBufferAllocate16.put((byte) 99);
                                byteBufferAllocate16.put((byte) 108);
                                byteBufferAllocate16.put((byte) 120);
                                int i33 = c133286Oe.A03;
                                if (i33 != 2) {
                                    i3 = 9;
                                    if (i33 != 6) {
                                        i3 = 1;
                                    }
                                } else {
                                    i3 = 5;
                                }
                                short s = (short) i3;
                                short sA00 = (short) C133286Oe.A00(c133286Oe.A04);
                                if (i33 != 2) {
                                    i4 = 9;
                                    if (i33 != 6) {
                                        i4 = 1;
                                    }
                                } else {
                                    i4 = 6;
                                }
                                short s2 = (short) i4;
                                byte b = c133286Oe.A02 == 1 ? (byte) -128 : (byte) 0;
                                byteBufferAllocate16.putShort(s);
                                byteBufferAllocate16.putShort(sA00);
                                byteBufferAllocate16.putShort(s2);
                                byteBufferAllocate16.put(b);
                                byteBufferAllocate16.flip();
                                byteBufferA107.put(AbstractC53810Qbk.A00("colr", byteBufferAllocate16));
                            }
                            byteBufferA107.flip();
                            ByteBuffer byteBufferA0B = A0B(AbstractC53810Qbk.A00(strA032, byteBufferA107));
                            List list5 = qqc2.A09;
                            ByteBuffer byteBufferAllocate17 = ByteBuffer.allocate((list5.size() * 4) + 200);
                            byteBufferAllocate17.putInt(0);
                            int iPosition6 = byteBufferAllocate17.position();
                            byteBufferAllocate17.putInt(list5.size());
                            int i34 = 0;
                            int i35 = 1;
                            for (int i36 = 0; i36 < list5.size(); i36++) {
                                if ((((QJF) list5.get(i36)).A00 & 1) > 0) {
                                    byteBufferAllocate17.putInt(i35);
                                    i34++;
                                }
                                i35++;
                            }
                            byteBufferAllocate17.putInt(iPosition6, i34);
                            byteBufferAllocate17.flip();
                            byteBufferA012 = AbstractC53810Qbk.A01("stbl", Arrays.asList(byteBufferA0B, byteBufferA006, byteBufferAllocate, byteBufferA007, byteBufferA008, byteBufferA009, AbstractC53810Qbk.A00("stss", byteBufferAllocate17)));
                            str2 = "vide";
                            str3 = "VideoHandle";
                        }
                        i2 = 3;
                    }
                    int i37 = qo5.A01.A00;
                    ByteBuffer byteBufferAllocate18 = ByteBuffer.allocate(200);
                    byteBufferAllocate18.putInt(7);
                    byteBufferAllocate18.putInt(i5);
                    byteBufferAllocate18.putInt(i6);
                    byteBufferAllocate18.putInt(i8);
                    byteBufferAllocate18.putInt(0);
                    byteBufferAllocate18.putInt((int) A00(jA0F, 10000L));
                    byteBufferAllocate18.putInt(0);
                    byteBufferAllocate18.putInt(0);
                    byteBufferAllocate18.putInt(0);
                    byteBufferAllocate18.putShort(AbstractC116985ea.A05(str6) ? (short) 256 : (short) 0);
                    byteBufferAllocate18.putShort((short) 0);
                    if (i37 != 0) {
                        int i38 = 65536;
                        if (i37 == 90) {
                            iArr = new int[9];
                            iArr[0] = 0;
                            iArr[1] = 65536;
                            iArr[2] = 0;
                            i38 = -65536;
                        } else if (i37 == 180) {
                            iArr = new int[9];
                            iArr[0] = -65536;
                            iArr[1] = 0;
                            iArr[2] = 0;
                            iArr[i2] = 0;
                            iArr[4] = -65536;
                            iArr[5] = 0;
                            iArr[6] = 0;
                            iArr[7] = 0;
                            iArr[8] = 1073741824;
                        } else {
                            if (i37 != 270) {
                                throw AbstractC10760Rg.A03("invalid orientation ", i37);
                            }
                            iArr = new int[9];
                            iArr[0] = 0;
                            iArr[1] = -65536;
                            iArr[2] = 0;
                        }
                        iArr[i2] = i38;
                        iArr[4] = 0;
                        iArr[5] = 0;
                        iArr[6] = 0;
                        iArr[7] = 0;
                        iArr[8] = 1073741824;
                    } else {
                        iArr = new int[]{65536, 0, 0, 0, 65536, 0, 0, 0, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING};
                    }
                    byte[] bArr4 = new byte[36];
                    int iA08 = 0;
                    int iA082 = 0;
                    do {
                        int i39 = iArr[iA08];
                        int i40 = iA082 + 1;
                        int iA083 = AbstractC50863Ofy.A08(i39 >> 24, bArr4, iA082, i40);
                        int iA084 = AbstractC50863Ofy.A08(i39 >> 16, bArr4, i40, iA083);
                        iA082 = AbstractC50863Ofy.A08(i39 >> 8, bArr4, iA083, iA084);
                        iA08 = AbstractC50863Ofy.A08(i39, bArr4, iA084, iA08);
                    } while (iA08 < 9);
                    byteBufferAllocate18.put(bArr4);
                    int i41 = c132756McA0O.A0Q;
                    if (i41 == -1) {
                        i41 = 0;
                    }
                    int i42 = c132756McA0O.A0D;
                    int i43 = i42 != -1 ? i42 : 0;
                    byteBufferAllocate18.putInt(i41 << 16);
                    byteBufferAllocate18.putInt(i43 << 16);
                    byteBufferAllocate18.flip();
                    ByteBuffer byteBufferA0010 = AbstractC53810Qbk.A00("tkhd", byteBufferAllocate18);
                    long jA002 = qqc2.A00();
                    if (jMin > 0) {
                        j -= jMin;
                    }
                    if (j != 0) {
                        ByteBuffer byteBufferAllocate19 = ByteBuffer.allocate(50);
                        byteBufferAllocate19.putInt(EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
                        if (j > 0) {
                            byteBufferAllocate19.putInt(2);
                            long jA003 = A00(j, 10000L);
                            ByteBuffer byteBufferAllocate20 = ByteBuffer.allocate(20);
                            byteBufferAllocate20.putLong(jA003);
                            byteBufferAllocate20.putLong(-1L);
                            byteBufferAllocate20.putShort((short) 1);
                            byteBufferAllocate20.putShort((short) 0);
                            byteBufferAllocate20.flip();
                            byteBufferAllocate19.put(byteBufferAllocate20);
                            long jA004 = A00(jA0F, 10000L);
                            byteBufferAllocate4 = ByteBuffer.allocate(20);
                            byteBufferAllocate4.putLong(jA004);
                            jA00 = 0;
                        } else {
                            byteBufferAllocate19.putInt(1);
                            long jA005 = A00(jA0F, 10000L);
                            jA00 = A00(Math.abs(j), jA002);
                            byteBufferAllocate4 = ByteBuffer.allocate(20);
                            byteBufferAllocate4.putLong(jA005);
                        }
                        byteBufferAllocate4.putLong(jA00);
                        byteBufferAllocate4.putShort((short) 1);
                        byteBufferAllocate4.putShort((short) 0);
                        byteBufferAllocate4.flip();
                        byteBufferAllocate19.put(byteBufferAllocate4);
                        byteBufferAllocate19.flip();
                        byteBufferAllocate3 = AbstractC53810Qbk.A00("edts", AbstractC53810Qbk.A00("elst", byteBufferAllocate19));
                    } else {
                        byteBufferAllocate3 = ByteBuffer.allocate(0);
                    }
                    int iA002 = qqc2.A00();
                    ByteBuffer byteBufferA109 = AbstractC50865Og0.A10(200, 0);
                    byteBufferA109.putInt(i5);
                    byteBufferA109.putInt(i6);
                    byteBufferA109.putInt(iA002);
                    byteBufferA109.putInt((int) jA0D);
                    if (iSO3Language != null) {
                        byte[] bArrA1W2 = AbstractC50863Ofy.A1W(iSO3Language);
                        short s3 = bArrA1W2.length == i2 ? (short) (((bArrA1W2[2] & 31) + ((bArrA1W2[1] & 31) << 5) + ((bArrA1W2[0] & 31) << 10)) & 32767) : (short) 0;
                        byteBufferA109.putShort(s3);
                        byteBufferA109.putShort((short) 0);
                        byteBufferA109.flip();
                        ByteBuffer byteBufferA0011 = AbstractC53810Qbk.A00("mdhd", byteBufferA109);
                        ByteBuffer byteBufferA0A2 = A0A(str2, str3);
                        ByteBuffer byteBufferA1010 = AbstractC50865Og0.A10(4, 1);
                        byteBufferA1010.flip();
                        ByteBuffer[] byteBufferArr = {AbstractC53810Qbk.A00("url ", byteBufferA1010)};
                        ByteBuffer byteBufferA1011 = AbstractC50865Og0.A10(8, 0);
                        byteBufferA1011.putInt(1);
                        byteBufferA1011.flip();
                        ArrayList arrayListA152 = ECG.A15(byteBufferA1011);
                        Collections.addAll(arrayListA152, byteBufferArr);
                        arrayListA0t.add(AbstractC53810Qbk.A01("trak", Arrays.asList(byteBufferA0010, byteBufferAllocate3, AbstractC53810Qbk.A01("mdia", Arrays.asList(byteBufferA0011, byteBufferA0A2, AbstractC53810Qbk.A01("minf", Arrays.asList(byteBufferA002, AbstractC53810Qbk.A00("dinf", AbstractC53810Qbk.A01("dref", arrayListA152)), byteBufferA012)))))));
                        jMax = Math.max(jMax, jA0F);
                        ByteBuffer byteBufferA1012 = AbstractC50865Og0.A10(24, 0);
                        byteBufferA1012.putInt(i8);
                        byteBufferA1012.putInt(1);
                        byteBufferA1012.putInt(0);
                        byteBufferA1012.putInt(0);
                        byteBufferA1012.putInt(0);
                        byteBufferA1012.flip();
                        arrayListA0t2.add(AbstractC53810Qbk.A00("trex", byteBufferA1012));
                        i8++;
                    }
                }
            }
            i9++;
        }
    }

    public static ByteBuffer A0A(String str, String str2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(200);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putInt(0);
        Charset charset = StandardCharsets.UTF_8;
        byteBufferAllocate.put(str.getBytes(charset));
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.put(str2.getBytes(charset));
        byteBufferAllocate.put((byte) 0);
        byteBufferAllocate.flip();
        return AbstractC53810Qbk.A00("hdlr", byteBufferAllocate);
    }

    public static ByteBuffer A0B(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.limit() + 200);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putInt(1);
        byteBufferAllocate.put(byteBuffer);
        byteBufferAllocate.flip();
        return AbstractC53810Qbk.A00("stsd", byteBufferAllocate);
    }

    public static ArrayList A0C(List list, int i, int i2, long j) {
        long jA00;
        ArrayList arrayListA0r = C18O.A0r(list);
        ArrayList arrayListA0r2 = C18O.A0r(list);
        if (list.isEmpty()) {
            return arrayListA0r2;
        }
        long j2 = 0;
        int i3 = 0;
        boolean z = false;
        while (i3 < list.size()) {
            long j3 = ((QJF) list.get(i3)).A02;
            C18N.A1R(arrayListA0r, j3);
            if (j3 < j2) {
                z = true;
            }
            i3++;
            j2 = j3;
        }
        if (z) {
            Collections.sort(arrayListA0r);
        }
        long jA07 = AnonymousClass001.A07(arrayListA0r.get(0));
        int i4 = 1;
        while (i4 < arrayListA0r.size()) {
            long jA072 = AnonymousClass001.A07(arrayListA0r.get(i4));
            long jA002 = A00(jA072 - jA07, i);
            AbstractC116205dI.A08(ECH.A1Z((jA002 > 2147483647L ? 1 : (jA002 == 2147483647L ? 0 : -1))), "Only 32-bit sample duration is allowed");
            AnonymousClass001.A1J(arrayListA0r2, (int) jA002);
            i4++;
            jA07 = jA072;
        }
        if (j != -9223372036854775807L) {
            long j4 = i;
            jA00 = A00(j, j4) - A00(jA07, j4);
            AbstractC116205dI.A08(jA00 <= 2147483647L, "Only 32-bit sample duration is allowed");
        } else {
            jA00 = -1;
        }
        int i5 = (int) jA00;
        int iA01 = 0;
        if (i2 == 0) {
            i5 = iA01;
        } else if (i5 == -1) {
            if (arrayListA0r2.size() >= 2) {
                iA01 = AnonymousClass001.A01(AbstractC53412Zr.A05(arrayListA0r2));
            }
            i5 = iA01;
        }
        AnonymousClass001.A1J(arrayListA0r2, i5);
        return arrayListA0r2;
    }

    public static ArrayList A0D(List list, List list2, int i) {
        ArrayList arrayListA0r = C18O.A0r(list);
        if (!list.isEmpty()) {
            boolean z = false;
            long j = ((QJF) list.get(0)).A02;
            long jA06 = 0;
            long j2 = 0;
            int i2 = 0;
            boolean z2 = false;
            while (i2 < list.size()) {
                long j3 = ((QJF) list.get(i2)).A02 - j;
                long jA00 = A00(j3, i) - jA06;
                if (jA00 <= 2147483647L) {
                    z = true;
                }
                AbstractC116205dI.A08(z, "Only 32-bit composition offset is allowed");
                jA06 += AbstractC93754aD.A06(list2, i2);
                AnonymousClass001.A1J(arrayListA0r, (int) jA00);
                if (j3 < j2) {
                    z2 = true;
                }
                i2++;
                j2 = j3;
                z = false;
            }
            if (!z2) {
                arrayListA0r.clear();
            }
        }
        return arrayListA0r;
    }
}

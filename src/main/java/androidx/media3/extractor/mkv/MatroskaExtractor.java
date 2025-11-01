package androidx.media3.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import p000X.AbstractC10760Rg;
import p000X.AbstractC116205dI;
import p000X.AbstractC116545dq;
import p000X.AbstractC116985ea;
import p000X.AbstractC133326Oi;
import p000X.AbstractC51151Ol2;
import p000X.AbstractC57752iI;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C132756Mc;
import p000X.C133136No;
import p000X.C133266Ob;
import p000X.C133286Oe;
import p000X.C133346Ok;
import p000X.C133386Oo;
import p000X.C152217Ae;
import p000X.C157907ap;
import p000X.C18P;
import p000X.C51123OkT;
import p000X.C53514QKz;
import p000X.C53588QQb;
import p000X.C54306R0a;
import p000X.C54307R0b;
import p000X.C6O0;
import p000X.C6OG;
import p000X.C6OJ;
import p000X.C6OK;
import p000X.C6OR;
import p000X.C6OS;
import p000X.C6OT;
import p000X.C7B7;
import p000X.C7Pi;
import p000X.InterfaceC161277gr;
import p000X.InterfaceC161287gs;
import p000X.InterfaceC164077lX;
import p000X.InterfaceC164687mb;
import p000X.InterfaceC55965RtN;
import p000X.InterfaceC56081RvW;
import p000X.InterfaceC56107Rw7;
import p000X.QE0;
import p000X.QR7;
import p000X.R0S;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MatroskaExtractor implements InterfaceC164687mb {
    public static final Map A0v;
    public byte A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public long A0N;
    public long A0O;
    public C53588QQb A0P;
    public C53588QQb A0Q;
    public C7B7 A0R;
    public C157907ap A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public int[] A0c;
    public ByteBuffer A0d;
    public boolean A0e;
    public final SparseArray A0f;
    public final C6OJ A0g;
    public final C6OJ A0h;
    public final C6OJ A0i;
    public final C6OJ A0j;
    public final C6OJ A0k;
    public final C6OS A0l;
    public final boolean A0m;
    public final C6OJ A0n;
    public final C6OJ A0o;
    public final C6OJ A0p;
    public final C6OJ A0q;
    public final C6OJ A0r;
    public final InterfaceC161287gs A0s;
    public final InterfaceC56081RvW A0t;
    public final boolean A0u;
    public static final byte[] A0z = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] A0x = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
    public static final byte[] A0y = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    public static final byte[] A10 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
    public static final UUID A0w = new UUID(72057594037932032L, -9223371306706625679L);

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        A0v = Collections.unmodifiableMap(map);
    }

    @Deprecated
    public MatroskaExtractor(int i) {
        this(new C6OR(), InterfaceC56081RvW.A00, i | 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static int A00(InterfaceC56107Rw7 interfaceC56107Rw7, C157907ap c157907ap, MatroskaExtractor matroskaExtractor, int i, boolean z) throws C152217Ae {
        byte[] bArr;
        ?? r2;
        int iCtI;
        int iCtI2;
        int i2;
        String str = c157907ap.A0f;
        if ("S_TEXT/UTF8".equals(str)) {
            bArr = A0z;
        } else if ("S_TEXT/ASS".equals(str) || "S_TEXT/SSA".equals(str)) {
            bArr = A0y;
        } else {
            if (!"S_TEXT/WEBVTT".equals(str)) {
                InterfaceC55965RtN interfaceC55965RtN = c157907ap.A0d;
                r2 = 0;
                r2 = 0;
                if (!matroskaExtractor.A0V) {
                    if (c157907ap.A0l) {
                        matroskaExtractor.A02 &= -1073741825;
                        if (!matroskaExtractor.A0Y) {
                            C6OJ c6oj = matroskaExtractor.A0h;
                            interfaceC56107Rw7.readFully(c6oj.A02, 0, 1);
                            matroskaExtractor.A08++;
                            byte b = c6oj.A02[0];
                            if ((b & 128) == 128) {
                                throw C152217Ae.A00("Extension bit is set in signal byte");
                            }
                            matroskaExtractor.A00 = b;
                            matroskaExtractor.A0Y = true;
                        }
                        int i3 = matroskaExtractor.A00;
                        if ((i3 & 1) == 1) {
                            boolean zA1P = AnonymousClass001.A1P(i3 & 2, 2);
                            matroskaExtractor.A02 |= Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                            if (!matroskaExtractor.A0W) {
                                C6OJ c6oj2 = matroskaExtractor.A0n;
                                interfaceC56107Rw7.readFully(c6oj2.A02, 0, 8);
                                matroskaExtractor.A08 += 8;
                                matroskaExtractor.A0W = true;
                                C6OJ c6oj3 = matroskaExtractor.A0h;
                                c6oj3.A02[0] = (byte) ((zA1P ? 128 : 0) | 8);
                                c6oj3.A0X(0);
                                interfaceC55965RtN.CtK(c6oj3, 1, 1);
                                matroskaExtractor.A09++;
                                c6oj2.A0X(0);
                                interfaceC55965RtN.CtK(c6oj2, 8, 1);
                                matroskaExtractor.A09 += 8;
                            }
                            if (zA1P) {
                                if (!matroskaExtractor.A0X) {
                                    C6OJ c6oj4 = matroskaExtractor.A0h;
                                    interfaceC56107Rw7.readFully(c6oj4.A02, 0, 1);
                                    matroskaExtractor.A08++;
                                    c6oj4.A0X(0);
                                    matroskaExtractor.A0B = c6oj4.A0B();
                                    matroskaExtractor.A0X = true;
                                }
                                int i4 = matroskaExtractor.A0B * 4;
                                C6OJ c6oj5 = matroskaExtractor.A0h;
                                c6oj5.A0V(i4);
                                interfaceC56107Rw7.readFully(c6oj5.A02, 0, i4);
                                matroskaExtractor.A08 += i4;
                                short s = (short) ((matroskaExtractor.A0B / 2) + 1);
                                int i5 = (s * 6) + 2;
                                ByteBuffer byteBuffer = matroskaExtractor.A0d;
                                if (byteBuffer == null || byteBuffer.capacity() < i5) {
                                    matroskaExtractor.A0d = ByteBuffer.allocate(i5);
                                }
                                matroskaExtractor.A0d.position(0);
                                matroskaExtractor.A0d.putShort(s);
                                int i6 = 0;
                                int i7 = 0;
                                while (true) {
                                    i2 = matroskaExtractor.A0B;
                                    if (i6 >= i2) {
                                        break;
                                    }
                                    int iA0E = c6oj5.A0E();
                                    int i8 = i6 % 2;
                                    ByteBuffer byteBuffer2 = matroskaExtractor.A0d;
                                    int i9 = iA0E - i7;
                                    if (i8 == 0) {
                                        byteBuffer2.putShort((short) i9);
                                    } else {
                                        byteBuffer2.putInt(i9);
                                    }
                                    i6++;
                                    i7 = iA0E;
                                }
                                int i10 = (i - matroskaExtractor.A08) - i7;
                                int i11 = i2 % 2;
                                ByteBuffer byteBuffer3 = matroskaExtractor.A0d;
                                if (i11 == 1) {
                                    byteBuffer3.putInt(i10);
                                } else {
                                    byteBuffer3.putShort((short) i10);
                                    matroskaExtractor.A0d.putInt(0);
                                }
                                C6OJ c6oj6 = matroskaExtractor.A0o;
                                c6oj6.A0Z(matroskaExtractor.A0d.array(), i5);
                                interfaceC55965RtN.CtK(c6oj6, i5, 1);
                                matroskaExtractor.A09 += i5;
                            }
                        }
                    } else {
                        byte[] bArr2 = c157907ap.A0q;
                        if (bArr2 != null) {
                            matroskaExtractor.A0g.A0Z(bArr2, bArr2.length);
                        }
                    }
                    if (!"A_OPUS".equals(c157907ap.A0f) ? c157907ap.A0P > 0 : z) {
                        matroskaExtractor.A02 |= 268435456;
                        matroskaExtractor.A0k.A0V(0);
                        int i12 = (matroskaExtractor.A0g.A00 + i) - matroskaExtractor.A08;
                        C6OJ c6oj7 = matroskaExtractor.A0h;
                        c6oj7.A0V(4);
                        byte[] bArr3 = c6oj7.A02;
                        bArr3[0] = (byte) ((i12 >> 24) & 255);
                        bArr3[1] = (byte) ((i12 >> 16) & 255);
                        bArr3[2] = (byte) ((i12 >> 8) & 255);
                        bArr3[3] = (byte) (i12 & 255);
                        interfaceC55965RtN.CtK(c6oj7, 4, 2);
                        matroskaExtractor.A09 += 4;
                    }
                    matroskaExtractor.A0V = true;
                }
                C6OJ c6oj8 = matroskaExtractor.A0g;
                int i13 = c6oj8.A00;
                int i14 = i + i13;
                String str2 = c157907ap.A0f;
                if (!"V_MPEG4/ISO/AVC".equals(str2) && !"V_MPEGH/ISO/HEVC".equals(str2)) {
                    QR7 qr7 = c157907ap.A0e;
                    if (qr7 != null) {
                        AbstractC116205dI.A06(i13 == 0);
                        qr7.A00(interfaceC56107Rw7);
                    }
                    while (true) {
                        int i15 = matroskaExtractor.A08;
                        if (i15 >= i14) {
                            break;
                        }
                        int i16 = i14 - i15;
                        int iA05 = c6oj8.A05();
                        if (iA05 > 0) {
                            iCtI2 = Math.min(i16, iA05);
                            interfaceC55965RtN.CtJ(c6oj8, iCtI2);
                        } else {
                            iCtI2 = interfaceC55965RtN.CtI(interfaceC56107Rw7, i16, false);
                        }
                        matroskaExtractor.A08 += iCtI2;
                        matroskaExtractor.A09 += iCtI2;
                    }
                } else {
                    C6OJ c6oj9 = matroskaExtractor.A0p;
                    byte[] bArr4 = c6oj9.A02;
                    bArr4[0] = 0;
                    bArr4[1] = 0;
                    bArr4[2] = 0;
                    int i17 = c157907ap.A0S;
                    int i18 = 4 - i17;
                    while (matroskaExtractor.A08 < i14) {
                        int i19 = matroskaExtractor.A0A;
                        int iA052 = c6oj8.A05();
                        if (i19 == 0) {
                            int iMin = Math.min(i17, iA052);
                            interfaceC56107Rw7.readFully(bArr4, i18 + iMin, i17 - iMin);
                            if (iMin > 0) {
                                c6oj8.A0a(bArr4, i18, iMin);
                            }
                            matroskaExtractor.A08 += i17;
                            c6oj9.A0X(0);
                            matroskaExtractor.A0A = c6oj9.A0E();
                            C6OJ c6oj10 = matroskaExtractor.A0q;
                            c6oj10.A0X(0);
                            interfaceC55965RtN.CtJ(c6oj10, 4);
                            matroskaExtractor.A09 += 4;
                        } else {
                            if (iA052 > 0) {
                                iCtI = Math.min(i19, iA052);
                                interfaceC55965RtN.CtJ(c6oj8, iCtI);
                            } else {
                                iCtI = interfaceC55965RtN.CtI(interfaceC56107Rw7, i19, false);
                            }
                            matroskaExtractor.A08 += iCtI;
                            matroskaExtractor.A09 += iCtI;
                            matroskaExtractor.A0A -= iCtI;
                        }
                    }
                }
                if ("A_VORBIS".equals(c157907ap.A0f)) {
                    C6OJ c6oj11 = matroskaExtractor.A0r;
                    c6oj11.A0X(0);
                    interfaceC55965RtN.CtJ(c6oj11, 4);
                    matroskaExtractor.A09 += 4;
                }
                int i20 = matroskaExtractor.A09;
                matroskaExtractor.A08 = r2;
                matroskaExtractor.A09 = r2;
                matroskaExtractor.A0A = r2;
                matroskaExtractor.A0V = r2;
                matroskaExtractor.A0Y = r2;
                matroskaExtractor.A0X = r2;
                matroskaExtractor.A0B = r2;
                matroskaExtractor.A00 = r2;
                matroskaExtractor.A0W = r2;
                matroskaExtractor.A0g.A0V(r2);
                return i20;
            }
            bArr = A10;
        }
        int length = bArr.length;
        int i21 = length + i;
        C6OJ c6oj12 = matroskaExtractor.A0j;
        byte[] bArr5 = c6oj12.A02;
        r2 = 0;
        if (bArr5.length < i21) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i21 + i);
            c6oj12.A0Z(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr5, 0, length);
        }
        interfaceC56107Rw7.readFully(c6oj12.A02, length, i);
        c6oj12.A0X(0);
        c6oj12.A0W(i21);
        int i202 = matroskaExtractor.A09;
        matroskaExtractor.A08 = r2;
        matroskaExtractor.A09 = r2;
        matroskaExtractor.A0A = r2;
        matroskaExtractor.A0V = r2;
        matroskaExtractor.A0Y = r2;
        matroskaExtractor.A0X = r2;
        matroskaExtractor.A0B = r2;
        matroskaExtractor.A00 = r2;
        matroskaExtractor.A0W = r2;
        matroskaExtractor.A0g.A0V(r2);
        return i202;
    }

    public static long A01(MatroskaExtractor matroskaExtractor, long j) throws C152217Ae {
        long j2 = matroskaExtractor.A0O;
        if (j2 != -9223372036854775807L) {
            return Util.A0F(RoundingMode.DOWN, j, j2, 1000L);
        }
        throw C152217Ae.A00("Can't scale timecode prior to timecodeScale being set.");
    }

    public static C157907ap A02(MatroskaExtractor matroskaExtractor, int i) throws C152217Ae {
        A05(matroskaExtractor, i);
        return matroskaExtractor.A0S;
    }

    public static void A03(InterfaceC56107Rw7 interfaceC56107Rw7, MatroskaExtractor matroskaExtractor, int i) {
        C6OJ c6oj = matroskaExtractor.A0h;
        if (c6oj.A00 < i) {
            int length = c6oj.A02.length;
            if (length < i) {
                c6oj.A0U(Math.max(length * 2, i));
            }
            byte[] bArr = c6oj.A02;
            int i2 = c6oj.A00;
            interfaceC56107Rw7.readFully(bArr, i2, i - i2);
            c6oj.A0W(i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(C157907ap c157907ap, MatroskaExtractor matroskaExtractor, int i, int i2, int i3, long j) {
        int i4;
        byte[] bArrA07;
        int i5;
        String str;
        int i6;
        String str2;
        int i7 = i2;
        QR7 qr7 = c157907ap.A0e;
        if (qr7 != null) {
            qr7.A02(c157907ap.A0c, c157907ap.A0d, i, i7, i3, j);
        } else {
            String str3 = c157907ap.A0f;
            if ("S_TEXT/UTF8".equals(str3) || "S_TEXT/ASS".equals(str3) || "S_TEXT/SSA".equals(str3) || "S_TEXT/WEBVTT".equals(str3)) {
                if (matroskaExtractor.A03 > 1) {
                    str2 = "Skipping subtitle sample in laced block.";
                } else {
                    long j2 = matroskaExtractor.A0D;
                    if (j2 != -9223372036854775807L) {
                        C6OJ c6oj = matroskaExtractor.A0j;
                        byte[] bArr = c6oj.A02;
                        switch (str3.hashCode()) {
                            case 738597099:
                                str = "S_TEXT/ASS";
                                if (str3.equals(str)) {
                                    bArrA07 = A07("%01d:%02d:%02d:%02d", j2, 10000L);
                                    i5 = 21;
                                    System.arraycopy(bArrA07, 0, bArr, i5, bArrA07.length);
                                    i6 = c6oj.A01;
                                    while (true) {
                                        if (i6 < c6oj.A00) {
                                            if (c6oj.A02[i6] == 0) {
                                                c6oj.A0W(i6);
                                            } else {
                                                i6++;
                                            }
                                        }
                                    }
                                    c157907ap.A0d.CtJ(c6oj, c6oj.A00);
                                    i7 = i2 + c6oj.A00;
                                    break;
                                }
                                throw new IllegalArgumentException();
                            case 738614379:
                                str = "S_TEXT/SSA";
                                if (str3.equals(str)) {
                                }
                                throw new IllegalArgumentException();
                            case 1045209816:
                                if (str3.equals("S_TEXT/WEBVTT")) {
                                    i4 = 2;
                                    if (2 - i4 == 0) {
                                        bArrA07 = A07("%02d:%02d:%02d,%03d", j2, 1000L);
                                        i5 = 19;
                                    } else {
                                        bArrA07 = A07("%02d:%02d:%02d.%03d", j2, 1000L);
                                        i5 = 25;
                                    }
                                    System.arraycopy(bArrA07, 0, bArr, i5, bArrA07.length);
                                    i6 = c6oj.A01;
                                    while (true) {
                                        if (i6 < c6oj.A00) {
                                        }
                                        i6++;
                                    }
                                    c157907ap.A0d.CtJ(c6oj, c6oj.A00);
                                    i7 = i2 + c6oj.A00;
                                    break;
                                }
                                throw new IllegalArgumentException();
                            case 1422270023:
                                if (str3.equals("S_TEXT/UTF8")) {
                                    i4 = 3;
                                    if (2 - i4 == 0) {
                                    }
                                    System.arraycopy(bArrA07, 0, bArr, i5, bArrA07.length);
                                    i6 = c6oj.A01;
                                    while (true) {
                                        if (i6 < c6oj.A00) {
                                        }
                                        i6++;
                                    }
                                    c157907ap.A0d.CtJ(c6oj, c6oj.A00);
                                    i7 = i2 + c6oj.A00;
                                    break;
                                }
                                throw new IllegalArgumentException();
                            default:
                                throw new IllegalArgumentException();
                        }
                    }
                    str2 = "Skipping subtitle sample with no duration.";
                }
                AbstractC116545dq.A04("MatroskaExtractor", str2);
            }
            if ((268435456 & i) != 0) {
                int i8 = matroskaExtractor.A03;
                C6OJ c6oj2 = matroskaExtractor.A0k;
                if (i8 > 1) {
                    c6oj2.A0V(0);
                } else {
                    int i9 = c6oj2.A00;
                    c157907ap.A0d.CtK(c6oj2, i9, 2);
                    i7 += i9;
                }
            }
            c157907ap.A0d.CtS(c157907ap.A0c, i, i7, i3, j);
        }
        matroskaExtractor.A0e = true;
    }

    public static void A05(MatroskaExtractor matroskaExtractor, int i) throws C152217Ae {
        if (matroskaExtractor.A0S == null) {
            throw C152217Ae.A00(AbstractC10760Rg.A0i("Element ", " must be in a TrackEntry", i));
        }
    }

    public static void A06(ByteBuffer byteBuffer, float f) {
        byteBuffer.putShort((short) ((f * 50000.0f) + 0.5f));
    }

    public static byte[] A07(String str, long j, long j2) {
        AbstractC116205dI.A05(AnonymousClass001.A1N((j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1))));
        int i = (int) (j / 3600000000L);
        long j3 = j - ((i * 3600) * 1000000);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - ((i2 * 60) * 1000000);
        int i3 = (int) (j4 / 1000000);
        return String.format(Locale.US, str, AbstractC93764aE.A1L(i, i2, i3, (int) ((j4 - (i3 * 1000000)) / j2))).getBytes(StandardCharsets.UTF_8);
    }

    @Override // p000X.InterfaceC164687mb
    public /* synthetic */ InterfaceC164687mb BLo() {
        return this;
    }

    @Override // p000X.InterfaceC164687mb
    public final void BTG(C7B7 c7b7) {
        if (this.A0u) {
            InterfaceC56081RvW interfaceC56081RvW = this.A0t;
            R0S r0s = new R0S();
            r0s.A01 = c7b7;
            r0s.A02 = interfaceC56081RvW;
            r0s.A00 = new SparseArray();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c7b7 = r0s;
        }
        this.A0R = c7b7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:259:0x05dd, code lost:
    
        if (r10.A0K() == r17.getLeastSignificantBits()) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x0a3c, code lost:
    
        if (r1 == 2) goto L637;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0a3f, code lost:
    
        if (r1 == 3) goto L750;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x0a41, code lost:
    
        if (r1 == 4) goto L520;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x0a43, code lost:
    
        r0 = r6.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x0a49, code lost:
    
        if (r0 == 4) goto L492;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x0a4d, code lost:
    
        if (r0 == 8) goto L492;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x0a4f, code lost:
    
        r3 = p000X.AnonymousClass001.A0k();
        r2 = "Invalid float size: ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x0a64, code lost:
    
        r9 = (int) r0;
        r11 = 0;
        r28.readFully(r6.A06, 0, r9);
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x0a6f, code lost:
    
        if (r11 >= r9) goto L923;
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x0a71, code lost:
    
        r2 = (r2 << 8) | (r12[r11] & 255);
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x0a7d, code lost:
    
        if (r9 != 4) goto L504;
     */
    /* JADX WARN: Code restructure failed: missing block: B:496:0x0a7f, code lost:
    
        r0 = java.lang.Float.intBitsToFloat((int) r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x0a85, code lost:
    
        r7 = ((p000X.C6OT) r7).A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x0a8b, code lost:
    
        if (r8 == 181) goto L519;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0a8f, code lost:
    
        if (r8 == 17545) goto L518;
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x0a91, code lost:
    
        switch(r8) {
            case 21969: goto L508;
            case 21970: goto L509;
            case 21971: goto L510;
            case 21972: goto L511;
            case 21973: goto L512;
            case 21974: goto L513;
            case 21975: goto L514;
            case 21976: goto L515;
            case 21977: goto L516;
            case 21978: goto L517;
            default: goto L502;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x0a94, code lost:
    
        switch(r8) {
            case 30323: goto L505;
            case 30324: goto L506;
            case 30325: goto L507;
            default: goto L764;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x0a99, code lost:
    
        r0 = java.lang.Double.longBitsToDouble(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x0a9e, code lost:
    
        A02(r7, r8).A0A = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0aa7, code lost:
    
        A02(r7, r8).A08 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x0ab0, code lost:
    
        A02(r7, r8).A09 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x0ab9, code lost:
    
        A02(r7, r8).A06 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x0ac2, code lost:
    
        A02(r7, r8).A07 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x0acb, code lost:
    
        A02(r7, r8).A04 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x0ad4, code lost:
    
        A02(r7, r8).A05 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x0add, code lost:
    
        A02(r7, r8).A02 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x0ae6, code lost:
    
        A02(r7, r8).A03 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x0aef, code lost:
    
        A02(r7, r8).A0B = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x0af8, code lost:
    
        A02(r7, r8).A0C = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0b01, code lost:
    
        A02(r7, r8).A00 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x0b0a, code lost:
    
        A02(r7, r8).A01 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x0b13, code lost:
    
        r7.A0I = (long) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x0b18, code lost:
    
        A02(r7, 181).A0V = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x0b21, code lost:
    
        r12 = (int) r6.A02;
        r7 = ((p000X.C6OT) r7).A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x0b2c, code lost:
    
        if (r8 == 161) goto L556;
     */
    /* JADX WARN: Code restructure failed: missing block: B:522:0x0b2e, code lost:
    
        if (r8 == 163) goto L556;
     */
    /* JADX WARN: Code restructure failed: missing block: B:524:0x0b32, code lost:
    
        if (r8 == 165) goto L546;
     */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x0b36, code lost:
    
        if (r8 == 16877) goto L541;
     */
    /* JADX WARN: Code restructure failed: missing block: B:528:0x0b3a, code lost:
    
        if (r8 == 16981) goto L540;
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x0b3e, code lost:
    
        if (r8 == 18402) goto L554;
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x0b42, code lost:
    
        if (r8 == 21419) goto L553;
     */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x0b46, code lost:
    
        if (r8 == 25506) goto L539;
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x0b4a, code lost:
    
        if (r8 != 30322) goto L861;
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x0b4c, code lost:
    
        r1 = new byte[r12];
        A02(r7, r8).A0p = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x0b54, code lost:
    
        r28.readFully(r1, 0, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:539:0x0b5b, code lost:
    
        r1 = new byte[r12];
        A02(r7, r8).A0n = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x0b64, code lost:
    
        r1 = new byte[r12];
        A02(r7, r8).A0q = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:541:0x0b6d, code lost:
    
        r2 = A02(r7, 16877);
        r1 = r2.A0F;
     */
    /* JADX WARN: Code restructure failed: missing block: B:542:0x0b76, code lost:
    
        if (r1 == 1685485123) goto L545;
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x0b7b, code lost:
    
        if (r1 != 1685480259) goto L555;
     */
    /* JADX WARN: Code restructure failed: missing block: B:545:0x0b7d, code lost:
    
        r1 = new byte[r12];
        r2.A0o = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:547:0x0b84, code lost:
    
        if (r7.A05 != 2) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x0b86, code lost:
    
        r2 = (p000X.C157907ap) r7.A0f.get(r7.A06);
     */
    /* JADX WARN: Code restructure failed: missing block: B:549:0x0b92, code lost:
    
        if (r7.A01 != 4) goto L555;
     */
    /* JADX WARN: Code restructure failed: missing block: B:551:0x0b9c, code lost:
    
        if ("V_VP9".equals(r2.A0f) == false) goto L555;
     */
    /* JADX WARN: Code restructure failed: missing block: B:552:0x0b9e, code lost:
    
        r0 = r7.A0k;
        r0.A0V(r12);
        r1 = r0.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x0ba6, code lost:
    
        r3 = r7.A0i;
        java.util.Arrays.fill(r3.A02, (byte) 0);
        r28.readFully(r3.A02, 4 - r12, r12);
        r3.A0X(0);
        r7.A0C = (int) r3.A0L();
     */
    /* JADX WARN: Code restructure failed: missing block: B:554:0x0bc2, code lost:
    
        r3 = new byte[r12];
        r28.readFully(r3, 0, r12);
        r2 = A02(r7, 18402);
        r1 = new p000X.C133386Oo();
        r1.A01 = 1;
        r1.A03 = r3;
        r1.A02 = 0;
        r1.A00 = 0;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r2.A0c = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:555:0x0be0, code lost:
    
        ((p000X.C6OG) r28).DB6(r12, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:557:0x0bed, code lost:
    
        if (r7.A05 != 0) goto L559;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x0bef, code lost:
    
        r3 = r7.A0l;
        r7.A06 = (int) r3.A00(r28, 8, false, true);
        r7.A07 = r3.A00;
        r7.A0D = -9223372036854775807L;
        r7.A05 = 1;
        r7.A0h.A0V(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:559:0x0c0e, code lost:
    
        r0 = (p000X.C157907ap) r7.A0f.get(r7.A06);
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x0c1c, code lost:
    
        if (r0 != null) goto L563;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x0c1e, code lost:
    
        ((p000X.C6OG) r28).DB6(r12 - r7.A07, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0c28, code lost:
    
        r7.A05 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:0x0c2c, code lost:
    
        p000X.AbstractC116205dI.A01(r0.A0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x0c33, code lost:
    
        if (r7.A05 != 1) goto L579;
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x0c35, code lost:
    
        A03(r28, r7, 3);
        r11 = r7.A0h;
        r3 = (r11.A02[2] & 6) >> 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:566:0x0c46, code lost:
    
        if (r3 != 0) goto L588;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x0c48, code lost:
    
        r7.A03 = 1;
        r1 = r7.A0c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x0c4c, code lost:
    
        if (r1 != null) goto L585;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x0c4e, code lost:
    
        r1 = new int[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x0c50, code lost:
    
        r7.A0c = r1;
        r1[0] = (r12 - r7.A07) - 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:571:0x0c58, code lost:
    
        r0 = r11.A02;
        r7.A0F = r7.A0G + A01(r7, (r0[0] << 8) | (r0[1] & 255));
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x0c70, code lost:
    
        if (r0.A0X == 2) goto L577;
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x0c74, code lost:
    
        if (r8 != 163) goto L584;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x0c7d, code lost:
    
        if ((r11.A02[2] & 128) != 128) goto L584;
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x0c7f, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x0c80, code lost:
    
        r7.A02 = r0;
        r7.A05 = 2;
        r7.A04 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x0c88, code lost:
    
        if (r8 != 163) goto L634;
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x0c8a, code lost:
    
        r1 = r7.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x0c8e, code lost:
    
        if (r1 >= r7.A03) goto L934;
     */
    /* JADX WARN: Code restructure failed: missing block: B:583:0x0c90, code lost:
    
        A04(r0, r7, r7.A02, A00(r28, r0, r7, r7.A0c[r1], false), 0, ((r7.A04 * r0.A0K) / com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) + r7.A0F);
        r7.A04++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x0cb9, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x0cbc, code lost:
    
        if (r1.length >= 1) goto L570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x0cbe, code lost:
    
        r1 = new int[java.lang.Math.max(0, 1)];
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x0cc5, code lost:
    
        r13 = 4;
        A03(r28, r7, 4);
        r2 = (r11.A02[3] & 255) + 1;
        r7.A03 = r2;
        r1 = r7.A0c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x0cd6, code lost:
    
        if (r1 != null) goto L594;
     */
    /* JADX WARN: Code restructure failed: missing block: B:590:0x0cd8, code lost:
    
        r1 = new int[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:591:0x0cda, code lost:
    
        r7.A0c = r1;
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:592:0x0cdd, code lost:
    
        if (r3 != 2) goto L597;
     */
    /* JADX WARN: Code restructure failed: missing block: B:593:0x0cdf, code lost:
    
        java.util.Arrays.fill(r1, 0, r2, ((r12 - r7.A07) - 4) / r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:594:0x0ce9, code lost:
    
        r0 = r1.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:595:0x0cea, code lost:
    
        if (r0 >= r2) goto L591;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x0cec, code lost:
    
        r1 = new int[java.lang.Math.max(r0 * 2, r2)];
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x0cf5, code lost:
    
        if (r3 != 1) goto L606;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x0cf7, code lost:
    
        r3 = 0;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:599:0x0cf9, code lost:
    
        r2 = r7.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x0cfd, code lost:
    
        if (r3 >= (r2 - 1)) goto L924;
     */
    /* JADX WARN: Code restructure failed: missing block: B:601:0x0cff, code lost:
    
        r0[r3] = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:602:0x0d01, code lost:
    
        r13 = r13 + 1;
        A03(r28, r7, r13);
        r2 = r11.A02[r13 - 1] & 255;
        r0 = r7.A0c;
        r1 = r0[r3] + r2;
        r0[r3] = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:603:0x0d16, code lost:
    
        if (r2 == 255) goto L926;
     */
    /* JADX WARN: Code restructure failed: missing block: B:604:0x0d18, code lost:
    
        r10 = r10 + r1;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x0d1c, code lost:
    
        r0[r2 - 1] = ((r12 - r7.A07) - r13) - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x0d26, code lost:
    
        if (r3 != 3) goto L862;
     */
    /* JADX WARN: Code restructure failed: missing block: B:607:0x0d28, code lost:
    
        r15 = 0;
        r21 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:608:0x0d2b, code lost:
    
        r2 = r7.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x0d2f, code lost:
    
        if (r15 >= (r2 - 1)) goto L927;
     */
    /* JADX WARN: Code restructure failed: missing block: B:610:0x0d31, code lost:
    
        r1[r15] = 0;
        r13 = r13 + 1;
        A03(r28, r7, r13);
        r1 = r11.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:611:0x0d40, code lost:
    
        if (r1[r13 - 1] == 0) goto L863;
     */
    /* JADX WARN: Code restructure failed: missing block: B:612:0x0d42, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x0d43, code lost:
    
        r2 = 1 << (7 - r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x0d4c, code lost:
    
        if ((r1[r13 - 1] & r2) == 0) goto L626;
     */
    /* JADX WARN: Code restructure failed: missing block: B:615:0x0d4e, code lost:
    
        r1 = r13 - 1;
        r13 = r13 + r10;
        A03(r28, r7, r13);
        r19 = r1 + 1;
        r2 = (r11.A02[r1] & 255) & (r2 ^ (-1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:617:0x0d65, code lost:
    
        if (r19 >= r13) goto L933;
     */
    /* JADX WARN: Code restructure failed: missing block: B:618:0x0d67, code lost:
    
        r19 = r19 + 1;
        r2 = (r2 << 8) | (r0[r1] & 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:619:0x0d71, code lost:
    
        if (r15 <= 0) goto L621;
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x0d73, code lost:
    
        r2 = r2 - ((1 << ((r10 * 7) + 6)) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x0d83, code lost:
    
        if (r2 < (-2147483648L)) goto L864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:624:0x0d8a, code lost:
    
        if (r2 > 2147483647L) goto L865;
     */
    /* JADX WARN: Code restructure failed: missing block: B:626:0x0d8d, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:627:0x0d91, code lost:
    
        if (r10 < 8) goto L932;
     */
    /* JADX WARN: Code restructure failed: missing block: B:628:0x0d93, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:629:0x0d95, code lost:
    
        r0 = (int) r2;
        r1 = r7.A0c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:630:0x0d98, code lost:
    
        if (r15 == 0) goto L929;
     */
    /* JADX WARN: Code restructure failed: missing block: B:631:0x0d9a, code lost:
    
        r0 = r0 + r1[r15 - 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:632:0x0d9f, code lost:
    
        r1[r15] = r0;
        r21 = r21 + r0;
        r15 = r15 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:633:0x0da6, code lost:
    
        r1[r2 - 1] = ((r12 - r7.A07) - r13) - r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:634:0x0db1, code lost:
    
        r8 = r7.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:635:0x0db5, code lost:
    
        if (r8 >= r7.A03) goto L935;
     */
    /* JADX WARN: Code restructure failed: missing block: B:636:0x0db7, code lost:
    
        r3 = r7.A0c;
        r3[r8] = A00(r28, r0, r7, r3[r8], true);
        r7.A04++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:637:0x0dcc, code lost:
    
        r0 = r6.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:638:0x0dd0, code lost:
    
        if (r0 > 8) goto L866;
     */
    /* JADX WARN: Code restructure failed: missing block: B:639:0x0dd2, code lost:
    
        r10 = (int) r0;
        r11 = 0;
        r28.readFully(r6.A06, 0, r10);
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:640:0x0ddd, code lost:
    
        if (r11 >= r10) goto L938;
     */
    /* JADX WARN: Code restructure failed: missing block: B:641:0x0ddf, code lost:
    
        r0 = (r0 << 8) | (r12[r11] & 255);
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:642:0x0deb, code lost:
    
        r7 = ((p000X.C6OT) r7).A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:643:0x0df3, code lost:
    
        if (r8 == 20529) goto L743;
     */
    /* JADX WARN: Code restructure failed: missing block: B:645:0x0df9, code lost:
    
        if (r8 == 20530) goto L740;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x0dfb, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x0dfd, code lost:
    
        switch(r8) {
            case 131: goto L703;
            case 136: goto L704;
            case 155: goto L669;
            case 159: goto L708;
            case 176: goto L709;
            case 179: goto L664;
            case 186: goto L710;
            case 215: goto L711;
            case 231: goto L670;
            case 238: goto L671;
            case 241: goto L672;
            case 251: goto L679;
            case 16871: goto L712;
            case 16980: goto L725;
            case 17029: goto L728;
            case 17143: goto L734;
            case 18401: goto L737;
            case 18408: goto L746;
            case 21420: goto L680;
            case 21432: goto L681;
            case 21680: goto L713;
            case 21682: goto L714;
            case 21690: goto L715;
            case 21930: goto L716;
            case 21938: goto L691;
            case 21998: goto L720;
            case 22186: goto L721;
            case 22203: goto L722;
            case 25188: goto L723;
            case 30114: goto L692;
            case 30321: goto L693;
            case 2352003: goto L724;
            case 2807729: goto L702;
            default: goto L648;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:649:0x0e01, code lost:
    
        switch(r8) {
            case 21945: goto L651;
            case 21946: goto L656;
            case 21947: goto L659;
            case 21948: goto L662;
            case 21949: goto L663;
            default: goto L764;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:651:0x0e06, code lost:
    
        A05(r7, r8);
        r2 = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:652:0x0e0a, code lost:
    
        if (r2 == 1) goto L655;
     */
    /* JADX WARN: Code restructure failed: missing block: B:653:0x0e0c, code lost:
    
        if (r2 != 2) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:654:0x0e0e, code lost:
    
        r7.A0S.A0H = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:655:0x0e14, code lost:
    
        r7.A0S.A0H = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:656:0x0e1a, code lost:
    
        A05(r7, r8);
        r1 = p000X.C133286Oe.A02((int) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:657:0x0e22, code lost:
    
        if (r1 == (-1)) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:658:0x0e24, code lost:
    
        r7.A0S.A0J = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:659:0x0e2a, code lost:
    
        r3 = A02(r7, r8);
        r3.A0k = true;
        r0 = p000X.C133286Oe.A01((int) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:660:0x0e35, code lost:
    
        if (r0 == (-1)) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:661:0x0e37, code lost:
    
        r3.A0I = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:662:0x0e3b, code lost:
    
        A02(r7, r8).A0Q = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:663:0x0e44, code lost:
    
        A02(r7, r8).A0R = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:664:0x0e4d, code lost:
    
        r3 = r7.A0Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:665:0x0e4f, code lost:
    
        if (r3 == null) goto L867;
     */
    /* JADX WARN: Code restructure failed: missing block: B:667:0x0e53, code lost:
    
        if (r7.A0P == null) goto L868;
     */
    /* JADX WARN: Code restructure failed: missing block: B:668:0x0e55, code lost:
    
        r3.A01(A01(r7, r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:669:0x0e5e, code lost:
    
        r7.A0D = A01(r7, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:670:0x0e66, code lost:
    
        r7.A0G = A01(r7, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:671:0x0e6e, code lost:
    
        r7.A01 = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:673:0x0e75, code lost:
    
        if (r7.A0a != false) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:675:0x0e79, code lost:
    
        if (r7.A0Q == null) goto L869;
     */
    /* JADX WARN: Code restructure failed: missing block: B:676:0x0e7b, code lost:
    
        r2 = r7.A0P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:677:0x0e7d, code lost:
    
        if (r2 == null) goto L870;
     */
    /* JADX WARN: Code restructure failed: missing block: B:678:0x0e7f, code lost:
    
        r2.A01(r0);
        r7.A0a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:679:0x0e86, code lost:
    
        r7.A0T = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:680:0x0e8a, code lost:
    
        r7.A0K = r0 + r7.A0M;
     */
    /* JADX WARN: Code restructure failed: missing block: B:681:0x0e91, code lost:
    
        r2 = (int) r0;
        A05(r7, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:682:0x0e95, code lost:
    
        if (r2 == 0) goto L690;
     */
    /* JADX WARN: Code restructure failed: missing block: B:683:0x0e97, code lost:
    
        if (r2 == 1) goto L689;
     */
    /* JADX WARN: Code restructure failed: missing block: B:684:0x0e99, code lost:
    
        if (r2 == 3) goto L688;
     */
    /* JADX WARN: Code restructure failed: missing block: B:686:0x0e9d, code lost:
    
        if (r2 != 15) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:687:0x0e9f, code lost:
    
        r7.A0S.A0W = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:688:0x0ea5, code lost:
    
        r7.A0S.A0W = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:689:0x0eab, code lost:
    
        r7.A0S.A0W = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:690:0x0eb1, code lost:
    
        r7.A0S.A0W = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:691:0x0eb7, code lost:
    
        r3 = A02(r7, r8);
        r3.A0k = true;
        r3.A0E = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:692:0x0ec2, code lost:
    
        r7.A0E = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:693:0x0ec6, code lost:
    
        A05(r7, r8);
        r2 = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:694:0x0eca, code lost:
    
        if (r2 == 0) goto L701;
     */
    /* JADX WARN: Code restructure failed: missing block: B:695:0x0ecc, code lost:
    
        if (r2 == 1) goto L700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:696:0x0ece, code lost:
    
        if (r2 == 2) goto L699;
     */
    /* JADX WARN: Code restructure failed: missing block: B:697:0x0ed0, code lost:
    
        if (r2 != 3) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:698:0x0ed2, code lost:
    
        r7.A0S.A0U = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:699:0x0ed8, code lost:
    
        r7.A0S.A0U = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:700:0x0ede, code lost:
    
        r7.A0S.A0U = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:701:0x0ee4, code lost:
    
        r7.A0S.A0U = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:702:0x0eea, code lost:
    
        r7.A0O = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:703:0x0eee, code lost:
    
        A02(r7, r8).A0X = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:704:0x0ef7, code lost:
    
        r3 = A02(r7, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:705:0x0efd, code lost:
    
        if (r0 != 1) goto L707;
     */
    /* JADX WARN: Code restructure failed: missing block: B:706:0x0eff, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:707:0x0f00, code lost:
    
        r3.A0i = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:708:0x0f04, code lost:
    
        A02(r7, r8).A0G = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:709:0x0f0d, code lost:
    
        A02(r7, r8).A0Y = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:710:0x0f16, code lost:
    
        A02(r7, r8).A0O = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:711:0x0f1f, code lost:
    
        A02(r7, r8).A0T = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:712:0x0f28, code lost:
    
        A02(r7, r8).A0F = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:713:0x0f31, code lost:
    
        A02(r7, r8).A0N = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:714:0x0f3a, code lost:
    
        A02(r7, r8).A0M = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:715:0x0f43, code lost:
    
        A02(r7, r8).A0L = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:716:0x0f4c, code lost:
    
        r3 = A02(r7, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:717:0x0f52, code lost:
    
        if (r0 != 1) goto L719;
     */
    /* JADX WARN: Code restructure failed: missing block: B:718:0x0f54, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:719:0x0f55, code lost:
    
        r3.A0j = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:720:0x0f59, code lost:
    
        A02(r7, r8).A0P = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:721:0x0f62, code lost:
    
        A02(r7, r8).A0Z = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:722:0x0f6a, code lost:
    
        A02(r7, r8).A0a = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:723:0x0f72, code lost:
    
        A02(r7, r8).A0D = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:724:0x0f7b, code lost:
    
        A02(r7, r8).A0K = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:726:0x0f88, code lost:
    
        if (r0 == 3) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:727:0x0f8a, code lost:
    
        r3 = p000X.AnonymousClass001.A0k();
        r2 = "ContentCompAlgo ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:729:0x0f93, code lost:
    
        if (r0 < 1) goto L872;
     */
    /* JADX WARN: Code restructure failed: missing block: B:731:0x0f99, code lost:
    
        if (r0 > 2) goto L873;
     */
    /* JADX WARN: Code restructure failed: missing block: B:733:0x0f9c, code lost:
    
        r3 = p000X.AnonymousClass001.A0k();
        r2 = "DocTypeReadVersion ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:735:0x0fa5, code lost:
    
        if (r0 == 1) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:736:0x0fa7, code lost:
    
        r3 = p000X.AnonymousClass001.A0k();
        r2 = "EBMLReadVersion ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:738:0x0fb2, code lost:
    
        if (r0 == 5) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:739:0x0fb4, code lost:
    
        r3 = p000X.AnonymousClass001.A0k();
        r2 = "ContentEncAlgo ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:741:0x0fbd, code lost:
    
        if (r0 == 1) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:742:0x0fbf, code lost:
    
        r3 = p000X.AnonymousClass001.A0k();
        r2 = "ContentEncodingScope ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:744:0x0fca, code lost:
    
        if (r0 == 0) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:745:0x0fcc, code lost:
    
        r3 = p000X.AnonymousClass001.A0k();
        r2 = "ContentEncodingOrder ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:747:0x0fd5, code lost:
    
        if (r0 == 1) goto L764;
     */
    /* JADX WARN: Code restructure failed: missing block: B:748:0x0fd7, code lost:
    
        r3 = p000X.AnonymousClass001.A0k();
        r2 = "AESSettingsCipherMode ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:749:0x0fdd, code lost:
    
        p000X.AbstractC93744aC.A1Q(r2, " not supported", r3, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:780:0x1068, code lost:
    
        r3 = p000X.AnonymousClass001.A0k();
        r2 = "Invalid integer size: ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:819:0x1126, code lost:
    
        r0 = "EBML lacing sample size out of range.";
     */
    /* JADX WARN: Code restructure failed: missing block: B:820:0x1129, code lost:
    
        r0 = "No valid varint length mask found";
     */
    /* JADX WARN: Code restructure failed: missing block: B:821:0x112c, code lost:
    
        r1 = p000X.AnonymousClass001.A0k();
        r1.append("Unexpected lacing value: ");
        r1.append(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:822:0x1139, code lost:
    
        r1 = p000X.AnonymousClass001.A0k();
        r1.append("Unexpected id: ");
        r1.append(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:823:0x1145, code lost:
    
        r0 = r1.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:825:0x114d, code lost:
    
        throw p000X.C152217Ae.A00(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:827:0x115a, code lost:
    
        throw p000X.C152217Ae.A00(p000X.AbstractC10760Rg.A0i("Element ", " must be in a Cues", r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:829:0x1167, code lost:
    
        throw p000X.C152217Ae.A00(p000X.AbstractC10760Rg.A0i("Element ", " must be in a Cues", r8));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0813  */
    /* JADX WARN: Type inference failed for: r2v142, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v152, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v162, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v166, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v168, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v185, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v191, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v194, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC164687mb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Ckf(InterfaceC56107Rw7 interfaceC56107Rw7, C6O0 c6o0) throws C152217Ae, EOFException, InterruptedIOException {
        InterfaceC161277gr interfaceC161277gr;
        int i;
        char c;
        StringBuilder sbA0k;
        String str;
        int i2;
        String str2;
        String str3;
        boolean zEquals;
        char c2;
        String str4;
        int iA05;
        StringBuilder sbA0k2;
        String str5;
        int i3;
        ImmutableList immutableList;
        Pair pair;
        int i4;
        String str6;
        ImmutableList immutableList2;
        ImmutableList immutableListM412of;
        ImmutableList immutableList3;
        ImmutableList immutableListSingletonList;
        byte[] bArr;
        C133136No c133136No;
        int i5;
        int iA01;
        byte[] bArr2;
        int i6;
        String str7;
        QE0 qe0A00;
        InterfaceC164077lX c54306R0a;
        int i7;
        int i8 = 0;
        this.A0e = false;
        while (!this.A0e) {
            C6OR c6or = (C6OR) this.A0s;
            AbstractC116205dI.A02(c6or.A03);
            while (true) {
                ArrayDeque arrayDeque = c6or.A05;
                C7Pi c7Pi = (C7Pi) arrayDeque.peek();
                if (c7Pi == null || ((C6OG) interfaceC56107Rw7).A02 < c7Pi.A01) {
                    int i9 = c6or.A01;
                    if (i9 == 0) {
                        long jA00 = c6or.A04.A00(interfaceC56107Rw7, 4, true, false);
                        if (jA00 == -2) {
                            C6OG c6og = (C6OG) interfaceC56107Rw7;
                            int i10 = 0;
                            c6og.A01 = 0;
                            while (true) {
                                byte[] bArr3 = c6or.A06;
                                interfaceC56107Rw7.Cgq(bArr3, 0, 4);
                                byte b = bArr3[0];
                                while (true) {
                                    long[] jArr = C6OS.A03;
                                    if (i10 < 8) {
                                        long j = b;
                                        long j2 = jArr[i10] & j;
                                        i10++;
                                        if (j2 != 0) {
                                            if (i10 != -1 && i10 <= 4) {
                                                long j3 = j & 255;
                                                for (int i11 = 1; i11 < i10; i11++) {
                                                    j3 = (j3 << 8) | (bArr3[i11] & 255);
                                                }
                                                i2 = (int) j3;
                                                if (i2 == 357149030 || i2 == 524531317 || i2 == 475249515 || i2 == 374648427) {
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = 0;
                                c6og.DB6(1, false);
                            }
                            c6og.DB6(i10, false);
                            jA00 = i2;
                        }
                        if (jA00 != -1) {
                            c6or.A00 = (int) jA00;
                            c6or.A01 = 1;
                            i9 = 1;
                        } else {
                            while (true) {
                                SparseArray sparseArray = this.A0f;
                                if (i8 >= sparseArray.size()) {
                                    return -1;
                                }
                                C157907ap c157907ap = (C157907ap) sparseArray.valueAt(i8);
                                AbstractC116205dI.A01(c157907ap.A0d);
                                QR7 qr7 = c157907ap.A0e;
                                if (qr7 != null) {
                                    qr7.A01(c157907ap.A0c, c157907ap.A0d);
                                }
                                i8++;
                            }
                        }
                    }
                    if (i9 == 1) {
                        c6or.A02 = c6or.A04.A00(interfaceC56107Rw7, 8, false, true);
                        c6or.A01 = 2;
                    }
                    interfaceC161277gr = c6or.A03;
                    i = c6or.A00;
                    switch (i) {
                        case 131:
                        case 136:
                        case 155:
                        case 159:
                        case 176:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 238:
                        case 241:
                        case 251:
                        case 16871:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21938:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 21998:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 30114:
                        case 30321:
                        case 2352003:
                        case 2807729:
                            c = 2;
                            break;
                        case 134:
                        case 17026:
                        case 21358:
                        case 2274716:
                            break;
                        case 160:
                        case 166:
                        case 174:
                        case 183:
                        case 187:
                        case 224:
                        case 225:
                        case 16868:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30113:
                        case 30320:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            long j4 = ((C6OG) interfaceC56107Rw7).A02;
                            long j5 = c6or.A02 + j4;
                            C7Pi c7Pi2 = new C7Pi();
                            c7Pi2.A00 = i;
                            c7Pi2.A01 = j5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayDeque.push(c7Pi2);
                            InterfaceC161277gr interfaceC161277gr2 = c6or.A03;
                            int i12 = c6or.A00;
                            long j6 = c6or.A02;
                            MatroskaExtractor matroskaExtractor = ((C6OT) interfaceC161277gr2).A00;
                            C7B7 c7b7 = matroskaExtractor.A0R;
                            AbstractC116205dI.A02(c7b7);
                            if (i12 != 160) {
                                if (i12 != 174) {
                                    if (i12 != 187) {
                                        if (i12 != 19899) {
                                            if (i12 != 20533) {
                                                if (i12 != 21968) {
                                                    if (i12 != 408125543) {
                                                        if (i12 != 475249515) {
                                                            if (i12 == 524531317 && !matroskaExtractor.A0b) {
                                                                if (!matroskaExtractor.A0m || matroskaExtractor.A0H == -1) {
                                                                    c7b7.CuU(new C54306R0a(matroskaExtractor.A0J));
                                                                    matroskaExtractor.A0b = true;
                                                                    break;
                                                                } else {
                                                                    matroskaExtractor.A0Z = true;
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            matroskaExtractor.A0Q = new C53588QQb();
                                                            matroskaExtractor.A0P = new C53588QQb();
                                                            break;
                                                        }
                                                    } else {
                                                        long j7 = matroskaExtractor.A0M;
                                                        if (j7 != -1 && j7 != j4) {
                                                            throw C152217Ae.A00("Multiple Segment elements not supported");
                                                        }
                                                        matroskaExtractor.A0M = j4;
                                                        matroskaExtractor.A0N = j6;
                                                        break;
                                                    }
                                                } else {
                                                    A02(matroskaExtractor, 21968).A0k = true;
                                                    break;
                                                }
                                            } else {
                                                A02(matroskaExtractor, 20533).A0l = true;
                                                break;
                                            }
                                        } else {
                                            matroskaExtractor.A0C = -1;
                                            matroskaExtractor.A0K = -1L;
                                            break;
                                        }
                                    } else {
                                        matroskaExtractor.A0a = false;
                                        break;
                                    }
                                } else {
                                    C157907ap c157907ap2 = new C157907ap();
                                    matroskaExtractor.A0S = c157907ap2;
                                    c157907ap2.A0m = matroskaExtractor.A0U;
                                    break;
                                }
                            } else {
                                matroskaExtractor.A0T = false;
                                matroskaExtractor.A0E = 0L;
                                break;
                            }
                            break;
                        case 161:
                        case 163:
                        case 165:
                        case 16877:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            break;
                        case 181:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                        case 30323:
                        case 30324:
                        case 30325:
                            c = 5;
                            break;
                        default:
                            ((C6OG) interfaceC56107Rw7).DB6((int) c6or.A02, false);
                            c6or.A01 = 0;
                    }
                } else {
                    InterfaceC161277gr interfaceC161277gr3 = c6or.A03;
                    int i13 = ((C7Pi) arrayDeque.pop()).A00;
                    MatroskaExtractor matroskaExtractor2 = ((C6OT) interfaceC161277gr3).A00;
                    C7B7 c7b72 = matroskaExtractor2.A0R;
                    AbstractC116205dI.A02(c7b72);
                    if (i13 != 160) {
                        if (i13 == 174) {
                            C157907ap c157907ap3 = matroskaExtractor2.A0S;
                            AbstractC116205dI.A02(c157907ap3);
                            String str8 = c157907ap3.A0f;
                            if (str8 == null) {
                                str2 = "CodecId is missing in TrackEntry element";
                                throw new C152217Ae(str2, null, 1, true);
                            }
                            int iHashCode = str8.hashCode();
                            switch (iHashCode) {
                                case -2095576542:
                                    str3 = "V_MPEG4/ISO/AP";
                                    if (str8.equals(str3)) {
                                        int i14 = c157907ap3.A0T;
                                        switch (iHashCode) {
                                            case -2095576542:
                                                zEquals = str8.equals("V_MPEG4/ISO/AP");
                                                c2 = 0;
                                                if (!zEquals) {
                                                    c2 = '\uffff';
                                                    break;
                                                }
                                                break;
                                            case -2095575984:
                                                zEquals = str8.equals("V_MPEG4/ISO/SP");
                                                c2 = 1;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -1985379776:
                                                zEquals = str8.equals("A_MS/ACM");
                                                c2 = 2;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -1784763192:
                                                zEquals = str8.equals("A_TRUEHD");
                                                c2 = 3;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -1730367663:
                                                zEquals = str8.equals("A_VORBIS");
                                                c2 = 4;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -1482641358:
                                                zEquals = str8.equals("A_MPEG/L2");
                                                c2 = 5;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -1482641357:
                                                zEquals = str8.equals("A_MPEG/L3");
                                                c2 = 6;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -1373388978:
                                                zEquals = str8.equals("V_MS/VFW/FOURCC");
                                                c2 = 7;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -933872740:
                                                zEquals = str8.equals("S_DVBSUB");
                                                c2 = '\b';
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -538363189:
                                                zEquals = str8.equals("V_MPEG4/ISO/ASP");
                                                c2 = '\t';
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -538363109:
                                                zEquals = str8.equals("V_MPEG4/ISO/AVC");
                                                c2 = '\n';
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -425012669:
                                                zEquals = str8.equals("S_VOBSUB");
                                                c2 = 11;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -356037306:
                                                zEquals = str8.equals("A_DTS/LOSSLESS");
                                                c2 = '\f';
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 62923557:
                                                zEquals = str8.equals("A_AAC");
                                                c2 = '\r';
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 62923603:
                                                zEquals = str8.equals("A_AC3");
                                                c2 = 14;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 62927045:
                                                zEquals = str8.equals("A_DTS");
                                                c2 = 15;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 82318131:
                                                zEquals = str8.equals("V_AV1");
                                                c2 = 16;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 82338133:
                                                zEquals = str8.equals("V_VP8");
                                                c2 = 17;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 82338134:
                                                zEquals = str8.equals("V_VP9");
                                                c2 = 18;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 99146302:
                                                zEquals = str8.equals("S_HDMV/PGS");
                                                c2 = 19;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 444813526:
                                                zEquals = str8.equals("V_THEORA");
                                                c2 = 20;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 542569478:
                                                zEquals = str8.equals("A_DTS/EXPRESS");
                                                c2 = 21;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 635596514:
                                                zEquals = str8.equals("A_PCM/FLOAT/IEEE");
                                                c2 = 22;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 725948237:
                                                zEquals = str8.equals("A_PCM/INT/BIG");
                                                c2 = 23;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 725957860:
                                                zEquals = str8.equals("A_PCM/INT/LIT");
                                                c2 = 24;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 738597099:
                                                zEquals = str8.equals("S_TEXT/ASS");
                                                c2 = 25;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 738614379:
                                                zEquals = str8.equals("S_TEXT/SSA");
                                                c2 = 26;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 855502857:
                                                zEquals = str8.equals("V_MPEGH/ISO/HEVC");
                                                c2 = 27;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1045209816:
                                                zEquals = str8.equals("S_TEXT/WEBVTT");
                                                c2 = 28;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1422270023:
                                                zEquals = str8.equals("S_TEXT/UTF8");
                                                c2 = 29;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1809237540:
                                                zEquals = str8.equals("V_MPEG2");
                                                c2 = 30;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1950749482:
                                                zEquals = str8.equals("A_EAC3");
                                                c2 = 31;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1950789798:
                                                zEquals = str8.equals("A_FLAC");
                                                c2 = ' ';
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1951062397:
                                                zEquals = str8.equals("A_OPUS");
                                                c2 = '!';
                                                if (!zEquals) {
                                                }
                                                break;
                                        }
                                        String str9 = ". Setting mimeType to ";
                                        String str10 = "audio/raw";
                                        C133286Oe c133286OeA00 = null;
                                        switch (c2) {
                                            case 0:
                                            case 1:
                                            case '\t':
                                                byte[] bArr4 = c157907ap3.A0n;
                                                str10 = "video/mp4v-es";
                                                immutableListSingletonList = bArr4 == null ? null : Collections.singletonList(bArr4);
                                                str4 = null;
                                                immutableListM412of = immutableListSingletonList;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null && (qe0A00 = QE0.A00(new C6OJ(bArr))) != null) {
                                                    str4 = qe0A00.A00;
                                                    str10 = "video/dolby-vision";
                                                }
                                                int i15 = 0;
                                                int i16 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                    c133136No.A04 = c157907ap3.A0G;
                                                    c133136No.A0J = c157907ap3.A0V;
                                                    c133136No.A0F = iA05;
                                                    i5 = 1;
                                                } else if (AbstractC116985ea.A09(str10)) {
                                                    if (c157907ap3.A0M == 0) {
                                                        int i17 = c157907ap3.A0N;
                                                        iA01 = -1;
                                                        if (i17 == -1) {
                                                            i17 = c157907ap3.A0Y;
                                                        }
                                                        c157907ap3.A0N = i17;
                                                        int i18 = c157907ap3.A0L;
                                                        if (i18 == -1) {
                                                            i18 = c157907ap3.A0O;
                                                        }
                                                        c157907ap3.A0L = i18;
                                                    } else {
                                                        iA01 = -1;
                                                    }
                                                    float f = (c157907ap3.A0N == iA01 || (i6 = c157907ap3.A0L) == iA01) ? -1.0f : (c157907ap3.A0O * r12) / (c157907ap3.A0Y * i6);
                                                    if (c157907ap3.A0k) {
                                                        if (c157907ap3.A06 == -1.0f || c157907ap3.A07 == -1.0f || c157907ap3.A04 == -1.0f || c157907ap3.A05 == -1.0f || c157907ap3.A02 == -1.0f || c157907ap3.A03 == -1.0f || c157907ap3.A0B == -1.0f || c157907ap3.A0C == -1.0f || c157907ap3.A00 == -1.0f || c157907ap3.A01 == -1.0f) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = new byte[25];
                                                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
                                                            byteBufferOrder.put((byte) 0);
                                                            byteBufferOrder.putShort((short) ((c157907ap3.A06 * 50000.0f) + 0.5f));
                                                            A06(byteBufferOrder, c157907ap3.A07);
                                                            A06(byteBufferOrder, c157907ap3.A04);
                                                            A06(byteBufferOrder, c157907ap3.A05);
                                                            A06(byteBufferOrder, c157907ap3.A02);
                                                            A06(byteBufferOrder, c157907ap3.A03);
                                                            A06(byteBufferOrder, c157907ap3.A0B);
                                                            A06(byteBufferOrder, c157907ap3.A0C);
                                                            byteBufferOrder.putShort((short) (c157907ap3.A00 + 0.5f));
                                                            byteBufferOrder.putShort((short) (c157907ap3.A01 + 0.5f));
                                                            byteBufferOrder.putShort((short) c157907ap3.A0Q);
                                                            byteBufferOrder.putShort((short) c157907ap3.A0R);
                                                        }
                                                        C51123OkT c51123OkT = new C51123OkT();
                                                        c51123OkT.A02 = c157907ap3.A0I;
                                                        c51123OkT.A01 = c157907ap3.A0H;
                                                        c51123OkT.A03 = c157907ap3.A0J;
                                                        c51123OkT.A05 = bArr2;
                                                        int i19 = c157907ap3.A0E;
                                                        c51123OkT.A04 = i19;
                                                        c51123OkT.A00 = i19;
                                                        c133286OeA00 = c51123OkT.A00();
                                                    }
                                                    String str11 = c157907ap3.A0h;
                                                    if (str11 != null) {
                                                        Map map = A0v;
                                                        if (map.containsKey(str11)) {
                                                            iA01 = AnonymousClass001.A01(map.get(c157907ap3.A0h));
                                                        }
                                                    }
                                                    if (c157907ap3.A0U == 0 && Float.compare(c157907ap3.A0A, 0.0f) == 0 && Float.compare(c157907ap3.A08, 0.0f) == 0) {
                                                        float f2 = c157907ap3.A09;
                                                        if (Float.compare(f2, 0.0f) != 0) {
                                                            if (Float.compare(f2, 90.0f) == 0) {
                                                                i15 = 90;
                                                            } else if (Float.compare(f2, -180.0f) == 0 || Float.compare(f2, 180.0f) == 0) {
                                                                i15 = 180;
                                                            } else {
                                                                i15 = 270;
                                                                if (Float.compare(f2, -90.0f) != 0) {
                                                                }
                                                            }
                                                        }
                                                        c133136No.A0O = c157907ap3.A0Y;
                                                        c133136No.A0B = c157907ap3.A0O;
                                                        c133136No.A01 = f;
                                                        c133136No.A0I = i15;
                                                        c133136No.A0d = c157907ap3.A0p;
                                                        c133136No.A0L = c157907ap3.A0W;
                                                        c133136No.A0Q = c133286OeA00;
                                                        i5 = 2;
                                                    } else {
                                                        i15 = iA01;
                                                        c133136No.A0O = c157907ap3.A0Y;
                                                        c133136No.A0B = c157907ap3.A0O;
                                                        c133136No.A01 = f;
                                                        c133136No.A0I = i15;
                                                        c133136No.A0d = c157907ap3.A0p;
                                                        c133136No.A0L = c157907ap3.A0W;
                                                        c133136No.A0Q = c133286OeA00;
                                                        i5 = 2;
                                                    }
                                                } else {
                                                    if (!"application/x-subrip".equals(str10) && !"text/x-ssa".equals(str10) && !"text/vtt".equals(str10) && !"application/vobsub".equals(str10) && !"application/pgs".equals(str10) && !"application/dvbsubs".equals(str10)) {
                                                        throw new C152217Ae("Unexpected MIME type.", null, 1, true);
                                                    }
                                                    i5 = 3;
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null && !A0v.containsKey(str7)) {
                                                    c133136No.A0X = c157907ap3.A0h;
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i16;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP;
                                                interfaceC55965RtNDFP.AVT(c132756Mc);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 2:
                                                char[] cArr = C6OJ.A03;
                                                C6OJ c6oj = new C6OJ(C157907ap.A00(c157907ap3, str8));
                                                try {
                                                    int iA09 = c6oj.A09();
                                                    if (iA09 != 1) {
                                                        if (iA09 == 65534) {
                                                            c6oj.A0X(24);
                                                            long jA0K = c6oj.A0K();
                                                            UUID uuid = A0w;
                                                            if (jA0K == uuid.getMostSignificantBits()) {
                                                                break;
                                                            }
                                                        }
                                                        sbA0k2 = AnonymousClass001.A0k();
                                                        str9 = "Non-PCM MS/ACM is unsupported. Setting mimeType to ";
                                                        AbstractC116545dq.A04("MatroskaExtractor", C18P.A0n(str9, "audio/x-unknown", sbA0k2));
                                                        immutableListM412of = null;
                                                        str4 = null;
                                                        str10 = "audio/x-unknown";
                                                        iA05 = -1;
                                                        immutableList2 = immutableListM412of;
                                                        i3 = -1;
                                                        immutableList = immutableList2;
                                                        bArr = c157907ap3.A0o;
                                                        if (bArr != null) {
                                                            str4 = qe0A00.A00;
                                                            str10 = "video/dolby-vision";
                                                            break;
                                                        }
                                                        int i152 = 0;
                                                        int i162 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                        c133136No = new C133136No();
                                                        if (!AbstractC116985ea.A05(str10)) {
                                                        }
                                                        str7 = c157907ap3.A0h;
                                                        if (str7 != null) {
                                                            c133136No.A0X = c157907ap3.A0h;
                                                            break;
                                                        }
                                                        c133136No.A0W = Integer.toString(i14);
                                                        c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                        c133136No.A02(str10);
                                                        c133136No.A0C = i3;
                                                        c133136No.A0Y = c157907ap3.A0g;
                                                        c133136No.A0K = i162;
                                                        c133136No.A0a = immutableList;
                                                        c133136No.A0U = str4;
                                                        c133136No.A00(c157907ap3.A0b);
                                                        C132756Mc c132756Mc2 = new C132756Mc(c133136No);
                                                        InterfaceC55965RtN interfaceC55965RtNDFP2 = c7b72.DFP(c157907ap3.A0T, i5);
                                                        c157907ap3.A0d = interfaceC55965RtNDFP2;
                                                        interfaceC55965RtNDFP2.AVT(c132756Mc2);
                                                        matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                        break;
                                                    }
                                                    iA05 = Util.A05(ByteOrder.LITTLE_ENDIAN, c157907ap3.A0D);
                                                    if (iA05 == 0) {
                                                        sbA0k2 = AnonymousClass001.A0k();
                                                        str5 = "Unsupported PCM bit depth: ";
                                                        sbA0k2.append(str5);
                                                        i4 = c157907ap3.A0D;
                                                        sbA0k2.append(i4);
                                                        AbstractC116545dq.A04("MatroskaExtractor", C18P.A0n(str9, "audio/x-unknown", sbA0k2));
                                                        immutableListM412of = null;
                                                        str4 = null;
                                                        str10 = "audio/x-unknown";
                                                        iA05 = -1;
                                                        immutableList2 = immutableListM412of;
                                                        i3 = -1;
                                                        immutableList = immutableList2;
                                                        bArr = c157907ap3.A0o;
                                                        if (bArr != null) {
                                                        }
                                                        int i1522 = 0;
                                                        int i1622 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                        c133136No = new C133136No();
                                                        if (!AbstractC116985ea.A05(str10)) {
                                                        }
                                                        str7 = c157907ap3.A0h;
                                                        if (str7 != null) {
                                                        }
                                                        c133136No.A0W = Integer.toString(i14);
                                                        c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                        c133136No.A02(str10);
                                                        c133136No.A0C = i3;
                                                        c133136No.A0Y = c157907ap3.A0g;
                                                        c133136No.A0K = i1622;
                                                        c133136No.A0a = immutableList;
                                                        c133136No.A0U = str4;
                                                        c133136No.A00(c157907ap3.A0b);
                                                        C132756Mc c132756Mc22 = new C132756Mc(c133136No);
                                                        InterfaceC55965RtN interfaceC55965RtNDFP22 = c7b72.DFP(c157907ap3.A0T, i5);
                                                        c157907ap3.A0d = interfaceC55965RtNDFP22;
                                                        interfaceC55965RtNDFP22.AVT(c132756Mc22);
                                                        matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                    }
                                                    immutableList2 = null;
                                                    str4 = null;
                                                    i3 = -1;
                                                    immutableList = immutableList2;
                                                    bArr = c157907ap3.A0o;
                                                    if (bArr != null) {
                                                    }
                                                    int i15222 = 0;
                                                    int i16222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                    c133136No = new C133136No();
                                                    if (!AbstractC116985ea.A05(str10)) {
                                                    }
                                                    str7 = c157907ap3.A0h;
                                                    if (str7 != null) {
                                                    }
                                                    c133136No.A0W = Integer.toString(i14);
                                                    c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                    c133136No.A02(str10);
                                                    c133136No.A0C = i3;
                                                    c133136No.A0Y = c157907ap3.A0g;
                                                    c133136No.A0K = i16222;
                                                    c133136No.A0a = immutableList;
                                                    c133136No.A0U = str4;
                                                    c133136No.A00(c157907ap3.A0b);
                                                    C132756Mc c132756Mc222 = new C132756Mc(c133136No);
                                                    InterfaceC55965RtN interfaceC55965RtNDFP222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                    c157907ap3.A0d = interfaceC55965RtNDFP222;
                                                    interfaceC55965RtNDFP222.AVT(c132756Mc222);
                                                    matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                } catch (ArrayIndexOutOfBoundsException unused) {
                                                    throw new C152217Ae("Error parsing MS/ACM codec private", null, 1, true);
                                                }
                                                break;
                                            case 3:
                                                c157907ap3.A0e = new QR7();
                                                str10 = "audio/true-hd";
                                                immutableListM412of = null;
                                                str4 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i152222 = 0;
                                                int i162222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i162222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc2222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP2222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP2222;
                                                interfaceC55965RtNDFP2222.AVT(c132756Mc2222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 4:
                                                byte[] bArrA00 = C157907ap.A00(c157907ap3, str8);
                                                try {
                                                    if (bArrA00[0] != 2) {
                                                        throw new C152217Ae("Error parsing vorbis codec private", null, 1, true);
                                                    }
                                                    int i20 = 1;
                                                    int i21 = 0;
                                                    while (true) {
                                                        int i22 = bArrA00[i20];
                                                        if ((i22 & 255) != 255) {
                                                            int i23 = i20 + 1;
                                                            int i24 = i21 + (i22 & 255);
                                                            int i25 = 0;
                                                            while (true) {
                                                                int i26 = bArrA00[i23];
                                                                if ((i26 & 255) != 255) {
                                                                    int i27 = i23 + 1;
                                                                    int i28 = i25 + (i26 & 255);
                                                                    if (bArrA00[i27] != 1) {
                                                                        throw new C152217Ae("Error parsing vorbis codec private", null, 1, true);
                                                                    }
                                                                    byte[] bArr5 = new byte[i24];
                                                                    System.arraycopy(bArrA00, i27, bArr5, 0, i24);
                                                                    int i29 = i27 + i24;
                                                                    if (bArrA00[i29] != 3) {
                                                                        throw new C152217Ae("Error parsing vorbis codec private", null, 1, true);
                                                                    }
                                                                    int i30 = i29 + i28;
                                                                    if (bArrA00[i30] != 5) {
                                                                        throw new C152217Ae("Error parsing vorbis codec private", null, 1, true);
                                                                    }
                                                                    int length = bArrA00.length - i30;
                                                                    byte[] bArr6 = new byte[length];
                                                                    System.arraycopy(bArrA00, i30, bArr6, 0, length);
                                                                    ?? A0u = AnonymousClass001.A0u(2);
                                                                    A0u.add(bArr5);
                                                                    A0u.add(bArr6);
                                                                    str10 = "audio/vorbis";
                                                                    str4 = null;
                                                                    iA05 = -1;
                                                                    i3 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                                                                    immutableList = A0u;
                                                                    bArr = c157907ap3.A0o;
                                                                    if (bArr != null) {
                                                                    }
                                                                    int i1522222 = 0;
                                                                    int i1622222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                                    c133136No = new C133136No();
                                                                    if (!AbstractC116985ea.A05(str10)) {
                                                                    }
                                                                    str7 = c157907ap3.A0h;
                                                                    if (str7 != null) {
                                                                    }
                                                                    c133136No.A0W = Integer.toString(i14);
                                                                    c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                                    c133136No.A02(str10);
                                                                    c133136No.A0C = i3;
                                                                    c133136No.A0Y = c157907ap3.A0g;
                                                                    c133136No.A0K = i1622222;
                                                                    c133136No.A0a = immutableList;
                                                                    c133136No.A0U = str4;
                                                                    c133136No.A00(c157907ap3.A0b);
                                                                    C132756Mc c132756Mc22222 = new C132756Mc(c133136No);
                                                                    InterfaceC55965RtN interfaceC55965RtNDFP22222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                                    c157907ap3.A0d = interfaceC55965RtNDFP22222;
                                                                    interfaceC55965RtNDFP22222.AVT(c132756Mc22222);
                                                                    matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                                    break;
                                                                } else {
                                                                    i25 += 255;
                                                                    i23++;
                                                                }
                                                            }
                                                        } else {
                                                            i21 += 255;
                                                            i20++;
                                                        }
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused2) {
                                                    throw new C152217Ae("Error parsing vorbis codec private", null, 1, true);
                                                }
                                                break;
                                            case 5:
                                                str10 = "audio/mpeg-L2";
                                                immutableList = null;
                                                str4 = null;
                                                iA05 = -1;
                                                i3 = 4096;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i15222222 = 0;
                                                int i16222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i16222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP222222;
                                                interfaceC55965RtNDFP222222.AVT(c132756Mc222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 6:
                                                str10 = "audio/mpeg";
                                                immutableList = null;
                                                str4 = null;
                                                iA05 = -1;
                                                i3 = 4096;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i152222222 = 0;
                                                int i162222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i162222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc2222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP2222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP2222222;
                                                interfaceC55965RtNDFP2222222.AVT(c132756Mc2222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 7:
                                                char[] cArr2 = C6OJ.A03;
                                                C6OJ c6oj2 = new C6OJ(C157907ap.A00(c157907ap3, str8));
                                                try {
                                                    c6oj2.A0Y(16);
                                                    long jA0J = c6oj2.A0J();
                                                    if (jA0J == 1482049860) {
                                                        pair = new Pair("video/divx", null);
                                                    } else if (jA0J == 859189832) {
                                                        pair = new Pair("video/3gpp", null);
                                                    } else if (jA0J == 826496599) {
                                                        int i31 = c6oj2.A01 + 20;
                                                        byte[] bArr7 = c6oj2.A02;
                                                        while (true) {
                                                            int length2 = bArr7.length;
                                                            if (i31 >= length2 - 4) {
                                                                throw new C152217Ae("Failed to find FourCC VC1 initialization data", null, 1, true);
                                                            }
                                                            if (bArr7[i31] == 0 && bArr7[i31 + 1] == 0 && bArr7[i31 + 2] == 1 && bArr7[i31 + 3] == 15) {
                                                                pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr7, i31, length2)));
                                                            } else {
                                                                i31++;
                                                            }
                                                        }
                                                    } else {
                                                        AbstractC116545dq.A04("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                        pair = new Pair("video/x-unknown", null);
                                                    }
                                                    str10 = (String) pair.first;
                                                    immutableListSingletonList = (List) pair.second;
                                                    str4 = null;
                                                    immutableListM412of = immutableListSingletonList;
                                                    iA05 = -1;
                                                    immutableList2 = immutableListM412of;
                                                    i3 = -1;
                                                    immutableList = immutableList2;
                                                    bArr = c157907ap3.A0o;
                                                    if (bArr != null) {
                                                    }
                                                    int i1522222222 = 0;
                                                    int i1622222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                    c133136No = new C133136No();
                                                    if (!AbstractC116985ea.A05(str10)) {
                                                    }
                                                    str7 = c157907ap3.A0h;
                                                    if (str7 != null) {
                                                    }
                                                    c133136No.A0W = Integer.toString(i14);
                                                    c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                    c133136No.A02(str10);
                                                    c133136No.A0C = i3;
                                                    c133136No.A0Y = c157907ap3.A0g;
                                                    c133136No.A0K = i1622222222;
                                                    c133136No.A0a = immutableList;
                                                    c133136No.A0U = str4;
                                                    c133136No.A00(c157907ap3.A0b);
                                                    C132756Mc c132756Mc22222222 = new C132756Mc(c133136No);
                                                    InterfaceC55965RtN interfaceC55965RtNDFP22222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                    c157907ap3.A0d = interfaceC55965RtNDFP22222222;
                                                    interfaceC55965RtNDFP22222222.AVT(c132756Mc22222222);
                                                    matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                    break;
                                                } catch (ArrayIndexOutOfBoundsException unused3) {
                                                    throw new C152217Ae("Error parsing FourCC private data", null, 1, true);
                                                }
                                                break;
                                            case '\b':
                                                byte[] bArr8 = new byte[4];
                                                System.arraycopy(C157907ap.A00(c157907ap3, str8), 0, bArr8, 0, 4);
                                                str10 = "application/dvbsubs";
                                                immutableListSingletonList = ImmutableList.m411of((Object) bArr8);
                                                str4 = null;
                                                immutableListM412of = immutableListSingletonList;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i15222222222 = 0;
                                                int i16222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i16222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP222222222;
                                                interfaceC55965RtNDFP222222222.AVT(c132756Mc222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case '\n':
                                                char[] cArr3 = C6OJ.A03;
                                                C133266Ob c133266ObA00 = C133266Ob.A00(new C6OJ(C157907ap.A00(c157907ap3, str8)));
                                                ?? r2 = c133266ObA00.A09;
                                                c157907ap3.A0S = c133266ObA00.A07;
                                                str4 = c133266ObA00.A08;
                                                str10 = "video/avc";
                                                immutableList3 = r2;
                                                iA05 = -1;
                                                i3 = -1;
                                                immutableList = immutableList3;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i152222222222 = 0;
                                                int i162222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i162222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc2222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP2222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP2222222222;
                                                interfaceC55965RtNDFP2222222222.AVT(c132756Mc2222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 11:
                                                str4 = null;
                                                str10 = "application/vobsub";
                                                immutableListM412of = ImmutableList.m411of((Object) C157907ap.A00(c157907ap3, str8));
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1522222222222 = 0;
                                                int i1622222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i1622222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc22222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP22222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP22222222222;
                                                interfaceC55965RtNDFP22222222222.AVT(c132756Mc22222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case '\f':
                                                str10 = "audio/vnd.dts.hd";
                                                immutableListM412of = null;
                                                str4 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i15222222222222 = 0;
                                                int i16222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i16222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP222222222222;
                                                interfaceC55965RtNDFP222222222222.AVT(c132756Mc222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case '\r':
                                                ?? SingletonList = Collections.singletonList(C157907ap.A00(c157907ap3, str8));
                                                C133346Ok c133346OkA01 = AbstractC133326Oi.A01(c157907ap3.A0n);
                                                c157907ap3.A0V = c133346OkA01.A01;
                                                c157907ap3.A0G = c133346OkA01.A00;
                                                str4 = c133346OkA01.A02;
                                                str10 = "audio/mp4a-latm";
                                                immutableListM412of = SingletonList;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i152222222222222 = 0;
                                                int i162222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i162222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc2222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP2222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP2222222222222;
                                                interfaceC55965RtNDFP2222222222222.AVT(c132756Mc2222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 14:
                                                str10 = "audio/ac3";
                                                immutableListM412of = null;
                                                str4 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1522222222222222 = 0;
                                                int i1622222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i1622222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc22222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP22222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP22222222222222;
                                                interfaceC55965RtNDFP22222222222222.AVT(c132756Mc22222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 15:
                                            case 21:
                                                str10 = "audio/vnd.dts";
                                                immutableListM412of = null;
                                                str4 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i15222222222222222 = 0;
                                                int i16222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i16222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP222222222222222;
                                                interfaceC55965RtNDFP222222222222222.AVT(c132756Mc222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 16:
                                                byte[] bArr9 = c157907ap3.A0n;
                                                str10 = "video/av01";
                                                immutableListSingletonList = bArr9 == null ? null : ImmutableList.m411of((Object) bArr9);
                                                str4 = null;
                                                immutableListM412of = immutableListSingletonList;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i152222222222222222 = 0;
                                                int i162222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i162222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc2222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP2222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP2222222222222222;
                                                interfaceC55965RtNDFP2222222222222222.AVT(c132756Mc2222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 17:
                                                str10 = "video/x-vnd.on2.vp8";
                                                immutableListM412of = null;
                                                str4 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1522222222222222222 = 0;
                                                int i1622222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i1622222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc22222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP22222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP22222222222222222;
                                                interfaceC55965RtNDFP22222222222222222.AVT(c132756Mc22222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 18:
                                                byte[] bArr10 = c157907ap3.A0n;
                                                str10 = "video/x-vnd.on2.vp9";
                                                immutableListSingletonList = bArr10 == null ? null : ImmutableList.m411of((Object) bArr10);
                                                str4 = null;
                                                immutableListM412of = immutableListSingletonList;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i15222222222222222222 = 0;
                                                int i16222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i16222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP222222222222222222;
                                                interfaceC55965RtNDFP222222222222222222.AVT(c132756Mc222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 19:
                                                str10 = "application/pgs";
                                                immutableListM412of = null;
                                                str4 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i152222222222222222222 = 0;
                                                int i162222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i162222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc2222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP2222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP2222222222222222222;
                                                interfaceC55965RtNDFP2222222222222222222.AVT(c132756Mc2222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 20:
                                                str10 = "video/x-unknown";
                                                immutableListM412of = null;
                                                str4 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1522222222222222222222 = 0;
                                                int i1622222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i1622222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc22222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP22222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP22222222222222222222;
                                                interfaceC55965RtNDFP22222222222222222222.AVT(c132756Mc22222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 22:
                                                i4 = c157907ap3.A0D;
                                                if (i4 == 32) {
                                                    immutableList2 = null;
                                                    str4 = null;
                                                    iA05 = 4;
                                                    i3 = -1;
                                                    immutableList = immutableList2;
                                                    bArr = c157907ap3.A0o;
                                                    if (bArr != null) {
                                                    }
                                                    int i15222222222222222222222 = 0;
                                                    int i16222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                    c133136No = new C133136No();
                                                    if (!AbstractC116985ea.A05(str10)) {
                                                    }
                                                    str7 = c157907ap3.A0h;
                                                    if (str7 != null) {
                                                    }
                                                    c133136No.A0W = Integer.toString(i14);
                                                    c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                    c133136No.A02(str10);
                                                    c133136No.A0C = i3;
                                                    c133136No.A0Y = c157907ap3.A0g;
                                                    c133136No.A0K = i16222222222222222222222;
                                                    c133136No.A0a = immutableList;
                                                    c133136No.A0U = str4;
                                                    c133136No.A00(c157907ap3.A0b);
                                                    C132756Mc c132756Mc222222222222222222222 = new C132756Mc(c133136No);
                                                    InterfaceC55965RtN interfaceC55965RtNDFP222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                    c157907ap3.A0d = interfaceC55965RtNDFP222222222222222222222;
                                                    interfaceC55965RtNDFP222222222222222222222.AVT(c132756Mc222222222222222222222);
                                                    matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                    break;
                                                } else {
                                                    sbA0k2 = AnonymousClass001.A0k();
                                                    str6 = "Unsupported floating point PCM bit depth: ";
                                                    sbA0k2.append(str6);
                                                    sbA0k2.append(i4);
                                                    AbstractC116545dq.A04("MatroskaExtractor", C18P.A0n(str9, "audio/x-unknown", sbA0k2));
                                                    immutableListM412of = null;
                                                    str4 = null;
                                                    str10 = "audio/x-unknown";
                                                    iA05 = -1;
                                                    immutableList2 = immutableListM412of;
                                                    i3 = -1;
                                                    immutableList = immutableList2;
                                                    bArr = c157907ap3.A0o;
                                                    if (bArr != null) {
                                                    }
                                                    int i152222222222222222222222 = 0;
                                                    int i162222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                    c133136No = new C133136No();
                                                    if (!AbstractC116985ea.A05(str10)) {
                                                    }
                                                    str7 = c157907ap3.A0h;
                                                    if (str7 != null) {
                                                    }
                                                    c133136No.A0W = Integer.toString(i14);
                                                    c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                    c133136No.A02(str10);
                                                    c133136No.A0C = i3;
                                                    c133136No.A0Y = c157907ap3.A0g;
                                                    c133136No.A0K = i162222222222222222222222;
                                                    c133136No.A0a = immutableList;
                                                    c133136No.A0U = str4;
                                                    c133136No.A00(c157907ap3.A0b);
                                                    C132756Mc c132756Mc2222222222222222222222 = new C132756Mc(c133136No);
                                                    InterfaceC55965RtN interfaceC55965RtNDFP2222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                    c157907ap3.A0d = interfaceC55965RtNDFP2222222222222222222222;
                                                    interfaceC55965RtNDFP2222222222222222222222.AVT(c132756Mc2222222222222222222222);
                                                    matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                }
                                                break;
                                            case 23:
                                                i4 = c157907ap3.A0D;
                                                if (i4 == 8) {
                                                    immutableList2 = null;
                                                    str4 = null;
                                                    iA05 = 3;
                                                } else if (i4 == 16) {
                                                    immutableList2 = null;
                                                    str4 = null;
                                                    iA05 = 268435456;
                                                } else if (i4 == 24) {
                                                    immutableList2 = null;
                                                    str4 = null;
                                                    iA05 = 1342177280;
                                                } else if (i4 == 32) {
                                                    immutableList2 = null;
                                                    str4 = null;
                                                    iA05 = 1610612736;
                                                } else {
                                                    sbA0k2 = AnonymousClass001.A0k();
                                                    str6 = "Unsupported big endian PCM bit depth: ";
                                                    sbA0k2.append(str6);
                                                    sbA0k2.append(i4);
                                                    AbstractC116545dq.A04("MatroskaExtractor", C18P.A0n(str9, "audio/x-unknown", sbA0k2));
                                                    immutableListM412of = null;
                                                    str4 = null;
                                                    str10 = "audio/x-unknown";
                                                    iA05 = -1;
                                                    immutableList2 = immutableListM412of;
                                                }
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1522222222222222222222222 = 0;
                                                int i1622222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i1622222222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc22222222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP22222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP22222222222222222222222;
                                                interfaceC55965RtNDFP22222222222222222222222.AVT(c132756Mc22222222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 24:
                                                iA05 = Util.A05(ByteOrder.LITTLE_ENDIAN, c157907ap3.A0D);
                                                if (iA05 == 0) {
                                                    sbA0k2 = AnonymousClass001.A0k();
                                                    str5 = "Unsupported little endian PCM bit depth: ";
                                                    sbA0k2.append(str5);
                                                    i4 = c157907ap3.A0D;
                                                    sbA0k2.append(i4);
                                                    AbstractC116545dq.A04("MatroskaExtractor", C18P.A0n(str9, "audio/x-unknown", sbA0k2));
                                                    immutableListM412of = null;
                                                    str4 = null;
                                                    str10 = "audio/x-unknown";
                                                    iA05 = -1;
                                                    immutableList2 = immutableListM412of;
                                                    i3 = -1;
                                                    immutableList = immutableList2;
                                                    bArr = c157907ap3.A0o;
                                                    if (bArr != null) {
                                                    }
                                                    int i15222222222222222222222222 = 0;
                                                    int i16222222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                    c133136No = new C133136No();
                                                    if (!AbstractC116985ea.A05(str10)) {
                                                    }
                                                    str7 = c157907ap3.A0h;
                                                    if (str7 != null) {
                                                    }
                                                    c133136No.A0W = Integer.toString(i14);
                                                    c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                    c133136No.A02(str10);
                                                    c133136No.A0C = i3;
                                                    c133136No.A0Y = c157907ap3.A0g;
                                                    c133136No.A0K = i16222222222222222222222222;
                                                    c133136No.A0a = immutableList;
                                                    c133136No.A0U = str4;
                                                    c133136No.A00(c157907ap3.A0b);
                                                    C132756Mc c132756Mc222222222222222222222222 = new C132756Mc(c133136No);
                                                    InterfaceC55965RtN interfaceC55965RtNDFP222222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                    c157907ap3.A0d = interfaceC55965RtNDFP222222222222222222222222;
                                                    interfaceC55965RtNDFP222222222222222222222222.AVT(c132756Mc222222222222222222222222);
                                                    matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                    break;
                                                }
                                                immutableList2 = null;
                                                str4 = null;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i152222222222222222222222222 = 0;
                                                int i162222222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i162222222222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc2222222222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP2222222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP2222222222222222222222222;
                                                interfaceC55965RtNDFP2222222222222222222222222.AVT(c132756Mc2222222222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 25:
                                            case 26:
                                                str4 = null;
                                                str10 = "text/x-ssa";
                                                immutableListM412of = ImmutableList.m412of((Object) A0x, (Object) C157907ap.A00(c157907ap3, str8));
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1522222222222222222222222222 = 0;
                                                int i1622222222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i1622222222222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc22222222222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP22222222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP22222222222222222222222222;
                                                interfaceC55965RtNDFP22222222222222222222222222.AVT(c132756Mc22222222222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 27:
                                                char[] cArr4 = C6OJ.A03;
                                                C53514QKz c53514QKzA00 = C53514QKz.A00(new C6OJ(C157907ap.A00(c157907ap3, str8)), null, false);
                                                ?? r22 = c53514QKzA00.A0E;
                                                c157907ap3.A0S = c53514QKzA00.A0A;
                                                str4 = c53514QKzA00.A0D;
                                                str10 = "video/hevc";
                                                immutableList3 = r22;
                                                iA05 = -1;
                                                i3 = -1;
                                                immutableList = immutableList3;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i15222222222222222222222222222 = 0;
                                                int i16222222222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i16222222222222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc222222222222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP222222222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP222222222222222222222222222;
                                                interfaceC55965RtNDFP222222222222222222222222222.AVT(c132756Mc222222222222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 28:
                                                immutableListM412of = null;
                                                str4 = null;
                                                str10 = "text/vtt";
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i152222222222222222222222222222 = 0;
                                                int i162222222222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i162222222222222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc2222222222222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP2222222222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP2222222222222222222222222222;
                                                interfaceC55965RtNDFP2222222222222222222222222222.AVT(c132756Mc2222222222222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 29:
                                                str10 = "application/x-subrip";
                                                immutableListM412of = null;
                                                str4 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1522222222222222222222222222222 = 0;
                                                int i1622222222222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i1622222222222222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc22222222222222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP22222222222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP22222222222222222222222222222;
                                                interfaceC55965RtNDFP22222222222222222222222222222.AVT(c132756Mc22222222222222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 30:
                                                str10 = "video/mpeg2";
                                                immutableListM412of = null;
                                                str4 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i15222222222222222222222222222222 = 0;
                                                int i16222222222222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i16222222222222222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc222222222222222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP222222222222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP222222222222222222222222222222;
                                                interfaceC55965RtNDFP222222222222222222222222222222.AVT(c132756Mc222222222222222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case 31:
                                                str10 = "audio/eac3";
                                                immutableListM412of = null;
                                                str4 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i152222222222222222222222222222222 = 0;
                                                int i162222222222222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i162222222222222222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc2222222222222222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP2222222222222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP2222222222222222222222222222222;
                                                interfaceC55965RtNDFP2222222222222222222222222222222.AVT(c132756Mc2222222222222222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case ' ':
                                                str10 = "audio/flac";
                                                immutableListSingletonList = Collections.singletonList(C157907ap.A00(c157907ap3, str8));
                                                str4 = null;
                                                immutableListM412of = immutableListSingletonList;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i3 = -1;
                                                immutableList = immutableList2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1522222222222222222222222222222222 = 0;
                                                int i1622222222222222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i1622222222222222222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc22222222222222222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP22222222222222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP22222222222222222222222222222222;
                                                interfaceC55965RtNDFP22222222222222222222222222222222.AVT(c132756Mc22222222222222222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                                ?? A0u2 = AnonymousClass001.A0u(3);
                                                A0u2.add(C157907ap.A00(c157907ap3, str8));
                                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                                ByteBuffer byteBufferOrder2 = byteBufferAllocate.order(byteOrder);
                                                byteBufferOrder2.putLong(c157907ap3.A0Z);
                                                A0u2.add(byteBufferOrder2.array());
                                                ByteBuffer byteBufferOrder3 = ByteBuffer.allocate(8).order(byteOrder);
                                                byteBufferOrder3.putLong(c157907ap3.A0a);
                                                A0u2.add(byteBufferOrder3.array());
                                                str10 = "audio/opus";
                                                str4 = null;
                                                iA05 = -1;
                                                i3 = 5760;
                                                immutableList = A0u2;
                                                bArr = c157907ap3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i15222222222222222222222222222222222 = 0;
                                                int i16222222222222222222222222222222222 = (c157907ap3.A0i ? 1 : 0) | (c157907ap3.A0j ? 2 : 0);
                                                c133136No = new C133136No();
                                                if (!AbstractC116985ea.A05(str10)) {
                                                }
                                                str7 = c157907ap3.A0h;
                                                if (str7 != null) {
                                                }
                                                c133136No.A0W = Integer.toString(i14);
                                                c133136No.A01(!c157907ap3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136No.A02(str10);
                                                c133136No.A0C = i3;
                                                c133136No.A0Y = c157907ap3.A0g;
                                                c133136No.A0K = i16222222222222222222222222222222222;
                                                c133136No.A0a = immutableList;
                                                c133136No.A0U = str4;
                                                c133136No.A00(c157907ap3.A0b);
                                                C132756Mc c132756Mc222222222222222222222222222222222 = new C132756Mc(c133136No);
                                                InterfaceC55965RtN interfaceC55965RtNDFP222222222222222222222222222222222 = c7b72.DFP(c157907ap3.A0T, i5);
                                                c157907ap3.A0d = interfaceC55965RtNDFP222222222222222222222222222222222;
                                                interfaceC55965RtNDFP222222222222222222222222222222222.AVT(c132756Mc222222222222222222222222222222222);
                                                matroskaExtractor2.A0f.put(c157907ap3.A0T, c157907ap3);
                                                break;
                                            default:
                                                throw new C152217Ae("Unrecognized codec identifier.", null, 1, true);
                                        }
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case -2095575984:
                                    str3 = "V_MPEG4/ISO/SP";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case -1985379776:
                                    str3 = "A_MS/ACM";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case -1784763192:
                                    str3 = "A_TRUEHD";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case -1730367663:
                                    str3 = "A_VORBIS";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case -1482641358:
                                    str3 = "A_MPEG/L2";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case -1482641357:
                                    str3 = "A_MPEG/L3";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case -1373388978:
                                    str3 = "V_MS/VFW/FOURCC";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case -933872740:
                                    str3 = "S_DVBSUB";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case -538363189:
                                    str3 = "V_MPEG4/ISO/ASP";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case -538363109:
                                    str3 = "V_MPEG4/ISO/AVC";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case -425012669:
                                    str3 = "S_VOBSUB";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case -356037306:
                                    str3 = "A_DTS/LOSSLESS";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 62923557:
                                    str3 = "A_AAC";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 62923603:
                                    str3 = "A_AC3";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 62927045:
                                    str3 = "A_DTS";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 82318131:
                                    str3 = "V_AV1";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 82338133:
                                    str3 = "V_VP8";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 82338134:
                                    str3 = "V_VP9";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 99146302:
                                    str3 = "S_HDMV/PGS";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 444813526:
                                    str3 = "V_THEORA";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 542569478:
                                    str3 = "A_DTS/EXPRESS";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 635596514:
                                    str3 = "A_PCM/FLOAT/IEEE";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 725948237:
                                    str3 = "A_PCM/INT/BIG";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 725957860:
                                    str3 = "A_PCM/INT/LIT";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 738597099:
                                    str3 = "S_TEXT/ASS";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 738614379:
                                    str3 = "S_TEXT/SSA";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 855502857:
                                    str3 = "V_MPEGH/ISO/HEVC";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 1045209816:
                                    str3 = "S_TEXT/WEBVTT";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 1422270023:
                                    str3 = "S_TEXT/UTF8";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 1809237540:
                                    str3 = "V_MPEG2";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 1950749482:
                                    str3 = "A_EAC3";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 1950789798:
                                    str3 = "A_FLAC";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                case 1951062397:
                                    str3 = "A_OPUS";
                                    if (str8.equals(str3)) {
                                    }
                                    matroskaExtractor2.A0S = null;
                                    break;
                                default:
                                    matroskaExtractor2.A0S = null;
                                    break;
                            }
                        } else {
                            if (i13 == 19899) {
                                int i32 = matroskaExtractor2.A0C;
                                if (i32 != -1) {
                                    long j8 = matroskaExtractor2.A0K;
                                    if (j8 != -1) {
                                        if (i32 == 475249515) {
                                            matroskaExtractor2.A0H = j8;
                                        }
                                    }
                                }
                                str2 = "Mandatory element SeekID or SeekPosition not found";
                                throw new C152217Ae(str2, null, 1, true);
                            }
                            if (i13 == 25152) {
                                C157907ap c157907apA02 = A02(matroskaExtractor2, i13);
                                if (c157907apA02.A0l) {
                                    C133386Oo c133386Oo = c157907apA02.A0c;
                                    if (c133386Oo == null) {
                                        str2 = "Encrypted Track found but ContentEncKeyID was not found";
                                        throw new C152217Ae(str2, null, 1, true);
                                    }
                                    c157907apA02.A0b = new DrmInitData(new DrmInitData.SchemeData(null, "video/webm", AbstractC51151Ol2.A03, c133386Oo.A03));
                                }
                            } else if (i13 == 28032) {
                                C157907ap c157907apA022 = A02(matroskaExtractor2, i13);
                                if (c157907apA022.A0l && c157907apA022.A0q != null) {
                                    str2 = "Combining encryption and compression is not supported";
                                    throw new C152217Ae(str2, null, 1, true);
                                }
                            } else if (i13 == 357149030) {
                                if (matroskaExtractor2.A0O == -9223372036854775807L) {
                                    matroskaExtractor2.A0O = 1000000L;
                                }
                                long j9 = matroskaExtractor2.A0I;
                                if (j9 != -9223372036854775807L) {
                                    matroskaExtractor2.A0J = A01(matroskaExtractor2, j9);
                                }
                            } else if (i13 == 374648427) {
                                if (matroskaExtractor2.A0f.size() == 0) {
                                    str2 = "No valid tracks were found";
                                    throw new C152217Ae(str2, null, 1, true);
                                }
                                c7b72.ARX();
                            } else if (i13 == 475249515) {
                                if (!matroskaExtractor2.A0b) {
                                    C53588QQb c53588QQb = matroskaExtractor2.A0Q;
                                    C53588QQb c53588QQb2 = matroskaExtractor2.A0P;
                                    if (matroskaExtractor2.A0M == -1 || matroskaExtractor2.A0J == -9223372036854775807L || c53588QQb == null || (i7 = c53588QQb.A00) == 0 || c53588QQb2 == null || c53588QQb2.A00 != i7) {
                                        c54306R0a = new C54306R0a(matroskaExtractor2.A0J);
                                    } else {
                                        int[] iArrCopyOf = new int[i7];
                                        long[] jArrCopyOf = new long[i7];
                                        long[] jArrCopyOf2 = new long[i7];
                                        long[] jArrCopyOf3 = new long[i7];
                                        int i33 = 0;
                                        for (int i34 = 0; i34 < i7; i34++) {
                                            jArrCopyOf3[i34] = c53588QQb.A00(i34);
                                            jArrCopyOf[i34] = matroskaExtractor2.A0M + c53588QQb2.A00(i34);
                                        }
                                        while (true) {
                                            int i35 = i7 - 1;
                                            if (i33 < i35) {
                                                int i36 = i33 + 1;
                                                iArrCopyOf[i33] = (int) (jArrCopyOf[i36] - jArrCopyOf[i33]);
                                                jArrCopyOf2[i33] = jArrCopyOf3[i36] - jArrCopyOf3[i33];
                                                i33 = i36;
                                            } else {
                                                while (i35 > 0 && jArrCopyOf3[i35] > matroskaExtractor2.A0J) {
                                                    i35--;
                                                }
                                                iArrCopyOf[i35] = (int) ((matroskaExtractor2.A0M + matroskaExtractor2.A0N) - jArrCopyOf[i35]);
                                                jArrCopyOf2[i35] = matroskaExtractor2.A0J - jArrCopyOf3[i35];
                                                if (i35 < i35) {
                                                    AbstractC116545dq.A04("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration");
                                                    int i37 = i35 + 1;
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i37);
                                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i37);
                                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i37);
                                                    jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i37);
                                                }
                                                c54306R0a = new C54307R0b(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                                            }
                                        }
                                    }
                                    c7b72.CuU(c54306R0a);
                                    matroskaExtractor2.A0b = true;
                                }
                                matroskaExtractor2.A0Q = null;
                                matroskaExtractor2.A0P = null;
                            }
                        }
                    } else if (matroskaExtractor2.A05 == 2) {
                        C157907ap c157907ap4 = (C157907ap) matroskaExtractor2.A0f.get(matroskaExtractor2.A06);
                        AbstractC116205dI.A01(c157907ap4.A0d);
                        if (matroskaExtractor2.A0E > 0 && "A_OPUS".equals(c157907ap4.A0f)) {
                            C6OJ c6oj3 = matroskaExtractor2.A0k;
                            ByteBuffer byteBufferOrder4 = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferOrder4.putLong(matroskaExtractor2.A0E);
                            byte[] bArrArray = byteBufferOrder4.array();
                            c6oj3.A0Z(bArrArray, bArrArray.length);
                        }
                        int i38 = 0;
                        for (int i39 = 0; i39 < matroskaExtractor2.A03; i39++) {
                            i38 += matroskaExtractor2.A0c[i39];
                        }
                        for (int i40 = 0; i40 < matroskaExtractor2.A03; i40++) {
                            long j10 = ((c157907ap4.A0K * i40) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) + matroskaExtractor2.A0F;
                            int i41 = matroskaExtractor2.A02;
                            if (i40 == 0 && !matroskaExtractor2.A0T) {
                                i41 |= 1;
                            }
                            int i42 = matroskaExtractor2.A0c[i40];
                            i38 -= i42;
                            A04(c157907ap4, matroskaExtractor2, i41, i42, i38, j10);
                        }
                        matroskaExtractor2.A05 = 0;
                    }
                }
            }
            long j11 = c6or.A02;
            if (j11 > 2147483647L) {
                sbA0k = AnonymousClass001.A0k();
                String str12 = "String element size: ";
                sbA0k.append(str12);
                sbA0k.append(j11);
                throw C152217Ae.A00(sbA0k.toString());
            }
            int i43 = (int) j11;
            if (i43 == 0) {
                str = "";
            } else {
                byte[] bArr11 = new byte[i43];
                interfaceC56107Rw7.readFully(bArr11, 0, i43);
                while (i43 > 0) {
                    int i44 = i43 - 1;
                    if (bArr11[i44] == 0) {
                        i43 = i44;
                    } else {
                        str = new String(bArr11, 0, i43);
                    }
                }
                str = new String(bArr11, 0, i43);
            }
            MatroskaExtractor matroskaExtractor3 = ((C6OT) interfaceC161277gr).A00;
            if (i == 134) {
                A02(matroskaExtractor3, 134).A0f = str;
            } else if (i == 17026) {
                if (!"webm".equals(str) && !"matroska".equals(str)) {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("DocType ");
                    sbA0k.append(str);
                    sbA0k.append(" not supported");
                    throw C152217Ae.A00(sbA0k.toString());
                }
                matroskaExtractor3.A0U = AbstractC57752iI.A00(str, "webm");
            } else if (i == 21358) {
                A02(matroskaExtractor3, 21358).A0h = str;
            } else if (i == 2274716) {
                A02(matroskaExtractor3, 2274716).A0g = str;
            }
            c6or.A01 = 0;
            long j12 = ((C6OG) interfaceC56107Rw7).A02;
            if (this.A0Z) {
                this.A0L = j12;
                c6o0.A00 = this.A0H;
                this.A0Z = false;
                return 1;
            }
            if (this.A0b) {
                long j13 = this.A0L;
                if (j13 != -1) {
                    c6o0.A00 = j13;
                    this.A0L = -1L;
                    return 1;
                }
            }
        }
        return 0;
    }

    @Override // p000X.InterfaceC164687mb
    public void CuT(long j, long j2) {
        this.A0G = -9223372036854775807L;
        int i = 0;
        this.A05 = 0;
        C6OR c6or = (C6OR) this.A0s;
        c6or.A01 = 0;
        c6or.A05.clear();
        C6OS c6os = c6or.A04;
        c6os.A01 = 0;
        c6os.A00 = 0;
        C6OS c6os2 = this.A0l;
        c6os2.A01 = 0;
        c6os2.A00 = 0;
        this.A08 = 0;
        this.A09 = 0;
        this.A0A = 0;
        this.A0V = false;
        this.A0Y = false;
        this.A0X = false;
        this.A0B = 0;
        this.A00 = (byte) 0;
        this.A0W = false;
        this.A0g.A0V(0);
        while (true) {
            SparseArray sparseArray = this.A0f;
            if (i >= sparseArray.size()) {
                return;
            }
            QR7 qr7 = ((C157907ap) sparseArray.valueAt(i)).A0e;
            if (qr7 != null) {
                qr7.A01 = false;
                qr7.A00 = 0;
            }
            i++;
        }
    }

    @Override // p000X.InterfaceC164687mb
    public final boolean DBE(InterfaceC56107Rw7 interfaceC56107Rw7) throws EOFException, InterruptedIOException {
        C6OJ c6oj = new C6OJ(8);
        C6OG c6og = (C6OG) interfaceC56107Rw7;
        long j = c6og.A04;
        long j2 = OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
        if (j != -1 && j <= OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) {
            j2 = j;
        }
        int i = (int) j2;
        interfaceC56107Rw7.Cgq(c6oj.A02, 0, 4);
        long jA0L = c6oj.A0L();
        int i2 = 4;
        while (true) {
            if (jA0L != 440786851) {
                i2++;
                if (i2 == i) {
                    break;
                }
                interfaceC56107Rw7.Cgq(c6oj.A02, 0, 1);
                jA0L = ((jA0L << 8) & (-256)) | (c6oj.A02[0] & 255);
            } else {
                int i3 = 0;
                interfaceC56107Rw7.Cgq(c6oj.A02, 0, 1);
                byte[] bArr = c6oj.A02;
                int i4 = bArr[0] & 255;
                if (i4 != 0) {
                    int i5 = 128;
                    int i6 = 0;
                    while ((i4 & i5) == 0) {
                        i5 >>= 1;
                        i6++;
                    }
                    int i7 = i4 & (i5 ^ (-1));
                    interfaceC56107Rw7.Cgq(bArr, 1, i6);
                    while (i3 < i6) {
                        i3++;
                        i7 = (c6oj.A02[i3] & 255) + (i7 << 8);
                    }
                    int i8 = i2 + i6 + 1;
                    long j3 = i7;
                    long j4 = i8;
                    if (j3 == Long.MIN_VALUE || (j != -1 && j4 + j3 >= j)) {
                        return false;
                    }
                    while (true) {
                        long j5 = i8;
                        long j6 = j4 + j3;
                        if (j5 < j6) {
                            int i9 = 0;
                            interfaceC56107Rw7.Cgq(c6oj.A02, 0, 1);
                            byte[] bArr2 = c6oj.A02;
                            int i10 = bArr2[0] & 255;
                            if (i10 == 0) {
                                break;
                            }
                            int i11 = 128;
                            int i12 = 0;
                            while ((i10 & i11) == 0) {
                                i11 >>= 1;
                                i12++;
                            }
                            int i13 = i10 & (i11 ^ (-1));
                            interfaceC56107Rw7.Cgq(bArr2, 1, i12);
                            while (i9 < i12) {
                                i9++;
                                i13 = (c6oj.A02[i9] & 255) + (i13 << 8);
                            }
                            int i14 = i8 + i12 + 1;
                            if (i13 == Long.MIN_VALUE) {
                                break;
                            }
                            int i15 = 0;
                            interfaceC56107Rw7.Cgq(c6oj.A02, 0, 1);
                            byte[] bArr3 = c6oj.A02;
                            int i16 = bArr3[0] & 255;
                            if (i16 == 0) {
                                break;
                            }
                            int i17 = 128;
                            int i18 = 0;
                            while ((i16 & i17) == 0) {
                                i17 >>= 1;
                                i18++;
                            }
                            int i19 = i16 & (i17 ^ (-1));
                            interfaceC56107Rw7.Cgq(bArr3, 1, i18);
                            while (i15 < i18) {
                                i15++;
                                i19 = (c6oj.A02[i15] & 255) + (i19 << 8);
                            }
                            i8 = i14 + i18 + 1;
                            long j7 = i19;
                            if (j7 < 0 || j7 > 2147483647L) {
                                break;
                            }
                            if (j7 != 0) {
                                int i20 = (int) j7;
                                c6og.A03(i20, false);
                                i8 += i20;
                            }
                        } else if (j5 == j6) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC164687mb
    public final void release() {
    }

    public MatroskaExtractor(InterfaceC161287gs interfaceC161287gs, InterfaceC56081RvW interfaceC56081RvW, int i) {
        this.A0M = -1L;
        this.A0O = -9223372036854775807L;
        this.A0I = -9223372036854775807L;
        this.A0J = -9223372036854775807L;
        this.A0H = -1L;
        this.A0L = -1L;
        this.A0G = -9223372036854775807L;
        this.A0s = interfaceC161287gs;
        ((C6OR) interfaceC161287gs).A03 = new C6OT(this);
        this.A0t = interfaceC56081RvW;
        this.A0m = AnonymousClass001.A1O(i & 1);
        this.A0u = (i & 2) == 0;
        this.A0l = new C6OS();
        this.A0f = new SparseArray();
        this.A0h = new C6OJ(4);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(-1);
        this.A0r = new C6OJ(byteBufferAllocate.array());
        this.A0i = new C6OJ(4);
        this.A0q = new C6OJ(C6OK.A02);
        this.A0p = new C6OJ(4);
        this.A0g = new C6OJ();
        this.A0j = new C6OJ();
        this.A0n = new C6OJ(8);
        this.A0o = new C6OJ();
        this.A0k = new C6OJ();
        this.A0c = new int[1];
    }

    public MatroskaExtractor(InterfaceC56081RvW interfaceC56081RvW) {
        this(new C6OR(), interfaceC56081RvW, 0);
    }

    public MatroskaExtractor(InterfaceC56081RvW interfaceC56081RvW, int i) {
        this(new C6OR(), interfaceC56081RvW, i);
    }

    @Deprecated
    public MatroskaExtractor() {
        this(new C6OR(), InterfaceC56081RvW.A00, 2);
    }
}

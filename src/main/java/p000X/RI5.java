package p000X;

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
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RI5 implements InterfaceC55963RtL {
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
    public InterfaceC56085Rva A0R;
    public C53693QXc A0S;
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
    public final C53701QYc A0l;
    public final boolean A0m;
    public final C6OJ A0n;
    public final C6OJ A0o;
    public final C6OJ A0p;
    public final C6OJ A0q;
    public final C6OJ A0r;
    public final QKd A0s;
    public final InterfaceC56086Rvb A0t;
    public final boolean A0u;
    public static final byte[] A0z = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] A0x = AbstractC50863Ofy.A1W("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    public static final byte[] A0y = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    public static final byte[] A10 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
    public static final UUID A0w = new UUID(72057594037932032L, -9223371306706625679L);

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("htc_video_rotA-000", AbstractC93734aB.A10());
        mapA0w.put("htc_video_rotA-090", 90);
        mapA0w.put("htc_video_rotA-180", 180);
        mapA0w.put("htc_video_rotA-270", 270);
        A0v = Collections.unmodifiableMap(mapA0w);
    }

    @Deprecated
    public RI5(int i) {
        this(new QKd(), InterfaceC56086Rvb.A00, i | 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static int A00(InterfaceC56108Rw8 interfaceC56108Rw8, C53693QXc c53693QXc, RI5 ri5, int i, boolean z) throws C152217Ae {
        byte[] bArr;
        ?? r2;
        int iCtI;
        int iCtI2;
        int i2;
        String str = c53693QXc.A0f;
        if ("S_TEXT/UTF8".equals(str)) {
            bArr = A0z;
        } else if ("S_TEXT/ASS".equals(str) || "S_TEXT/SSA".equals(str)) {
            bArr = A0y;
        } else {
            if (!"S_TEXT/WEBVTT".equals(str)) {
                InterfaceC56102Rvs interfaceC56102Rvs = c53693QXc.A0d;
                r2 = 0;
                r2 = 0;
                if (!ri5.A0V) {
                    if (c53693QXc.A0l) {
                        ri5.A02 &= -1073741825;
                        if (!ri5.A0Y) {
                            C6OJ c6oj = ri5.A0h;
                            interfaceC56108Rw8.readFully(c6oj.A02, 0, 1);
                            ri5.A08++;
                            byte b = c6oj.A02[0];
                            if ((b & 128) == 128) {
                                throw C152217Ae.A00(AbstractC93724aA.A00(675));
                            }
                            ri5.A00 = b;
                            ri5.A0Y = true;
                        }
                        int i3 = ri5.A00;
                        if ((i3 & 1) == 1) {
                            boolean zA1P = AnonymousClass001.A1P(i3 & 2, 2);
                            ri5.A02 |= Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                            if (!ri5.A0W) {
                                C6OJ c6oj2 = ri5.A0n;
                                interfaceC56108Rw8.readFully(c6oj2.A02, 0, 8);
                                ri5.A08 += 8;
                                ri5.A0W = true;
                                C6OJ c6oj3 = ri5.A0h;
                                c6oj3.A02[0] = (byte) ((zA1P ? 128 : 0) | 8);
                                c6oj3.A0X(0);
                                interfaceC56102Rvs.CtK(c6oj3, 1, 1);
                                ri5.A09++;
                                c6oj2.A0X(0);
                                interfaceC56102Rvs.CtK(c6oj2, 8, 1);
                                ri5.A09 += 8;
                            }
                            if (zA1P) {
                                if (!ri5.A0X) {
                                    C6OJ c6oj4 = ri5.A0h;
                                    interfaceC56108Rw8.readFully(c6oj4.A02, 0, 1);
                                    ri5.A08++;
                                    ri5.A0B = AbstractC50865Og0.A09(c6oj4, 0);
                                    ri5.A0X = true;
                                }
                                int i4 = ri5.A0B * 4;
                                C6OJ c6oj5 = ri5.A0h;
                                c6oj5.A0V(i4);
                                interfaceC56108Rw8.readFully(c6oj5.A02, 0, i4);
                                ri5.A08 += i4;
                                short s = (short) ((ri5.A0B / 2) + 1);
                                int i5 = (s * 6) + 2;
                                ByteBuffer byteBuffer = ri5.A0d;
                                if (byteBuffer == null || byteBuffer.capacity() < i5) {
                                    ri5.A0d = ByteBuffer.allocate(i5);
                                }
                                ri5.A0d.position(0);
                                ri5.A0d.putShort(s);
                                int i6 = 0;
                                int i7 = 0;
                                while (true) {
                                    i2 = ri5.A0B;
                                    if (i6 >= i2) {
                                        break;
                                    }
                                    int iA0E = c6oj5.A0E();
                                    int i8 = i6 % 2;
                                    ByteBuffer byteBuffer2 = ri5.A0d;
                                    int i9 = iA0E - i7;
                                    if (i8 == 0) {
                                        byteBuffer2.putShort((short) i9);
                                    } else {
                                        byteBuffer2.putInt(i9);
                                    }
                                    i6++;
                                    i7 = iA0E;
                                }
                                int i10 = (i - ri5.A08) - i7;
                                int i11 = i2 % 2;
                                ByteBuffer byteBuffer3 = ri5.A0d;
                                if (i11 == 1) {
                                    byteBuffer3.putInt(i10);
                                } else {
                                    byteBuffer3.putShort((short) i10);
                                    ri5.A0d.putInt(0);
                                }
                                C6OJ c6oj6 = ri5.A0o;
                                c6oj6.A0Z(ri5.A0d.array(), i5);
                                interfaceC56102Rvs.CtK(c6oj6, i5, 1);
                                ri5.A09 += i5;
                            }
                        }
                    } else {
                        byte[] bArr2 = c53693QXc.A0q;
                        if (bArr2 != null) {
                            ri5.A0g.A0Z(bArr2, bArr2.length);
                        }
                    }
                    if (!"A_OPUS".equals(c53693QXc.A0f) ? c53693QXc.A0P > 0 : z) {
                        ri5.A02 |= 268435456;
                        ri5.A0k.A0V(0);
                        int i12 = (ri5.A0g.A00 + i) - ri5.A08;
                        C6OJ c6oj7 = ri5.A0h;
                        c6oj7.A0V(4);
                        byte[] bArr3 = c6oj7.A02;
                        AbstractC50863Ofy.A1C(i12 >> 24, bArr3, 0);
                        AbstractC50863Ofy.A1C(i12 >> 16, bArr3, 1);
                        AbstractC50863Ofy.A1C(i12 >> 8, bArr3, 2);
                        bArr3[3] = (byte) (i12 & 255);
                        interfaceC56102Rvs.CtK(c6oj7, 4, 2);
                        ri5.A09 += 4;
                    }
                    ri5.A0V = true;
                }
                C6OJ c6oj8 = ri5.A0g;
                int i13 = c6oj8.A00;
                int i14 = i + i13;
                String str2 = c53693QXc.A0f;
                if (!"V_MPEG4/ISO/AVC".equals(str2) && !"V_MPEGH/ISO/HEVC".equals(str2)) {
                    QRA qra = c53693QXc.A0e;
                    if (qra != null) {
                        AbstractC116205dI.A06(i13 == 0);
                        qra.A00(interfaceC56108Rw8);
                    }
                    while (true) {
                        int i15 = ri5.A08;
                        if (i15 >= i14) {
                            break;
                        }
                        int i16 = i14 - i15;
                        int iA05 = c6oj8.A05();
                        if (iA05 > 0) {
                            iCtI2 = Math.min(i16, iA05);
                            interfaceC56102Rvs.CtJ(c6oj8, iCtI2);
                        } else {
                            iCtI2 = interfaceC56102Rvs.CtI(interfaceC56108Rw8, i16, false);
                        }
                        ri5.A08 += iCtI2;
                        ri5.A09 += iCtI2;
                    }
                } else {
                    C6OJ c6oj9 = ri5.A0p;
                    byte[] bArr4 = c6oj9.A02;
                    bArr4[0] = 0;
                    bArr4[1] = 0;
                    bArr4[2] = 0;
                    int i17 = c53693QXc.A0S;
                    int i18 = 4 - i17;
                    while (ri5.A08 < i14) {
                        int i19 = ri5.A0A;
                        int iA052 = c6oj8.A05();
                        if (i19 == 0) {
                            int iMin = Math.min(i17, iA052);
                            interfaceC56108Rw8.readFully(bArr4, i18 + iMin, i17 - iMin);
                            if (iMin > 0) {
                                c6oj8.A0a(bArr4, i18, iMin);
                            }
                            ri5.A08 += i17;
                            ri5.A0A = AbstractC50865Og0.A0A(c6oj9, 0);
                            C6OJ c6oj10 = ri5.A0q;
                            c6oj10.A0X(0);
                            interfaceC56102Rvs.CtJ(c6oj10, 4);
                            ri5.A09 += 4;
                        } else {
                            if (iA052 > 0) {
                                iCtI = Math.min(i19, iA052);
                                interfaceC56102Rvs.CtJ(c6oj8, iCtI);
                            } else {
                                iCtI = interfaceC56102Rvs.CtI(interfaceC56108Rw8, i19, false);
                            }
                            ri5.A08 += iCtI;
                            ri5.A09 += iCtI;
                            ri5.A0A -= iCtI;
                        }
                    }
                }
                if ("A_VORBIS".equals(c53693QXc.A0f)) {
                    C6OJ c6oj11 = ri5.A0r;
                    c6oj11.A0X(0);
                    interfaceC56102Rvs.CtJ(c6oj11, 4);
                    ri5.A09 += 4;
                }
                int i20 = ri5.A09;
                ri5.A08 = r2;
                ri5.A09 = r2;
                ri5.A0A = r2;
                ri5.A0V = r2;
                ri5.A0Y = r2;
                ri5.A0X = r2;
                ri5.A0B = r2;
                ri5.A00 = r2;
                ri5.A0W = r2;
                ri5.A0g.A0V(r2);
                return i20;
            }
            bArr = A10;
        }
        int length = bArr.length;
        int i21 = length + i;
        C6OJ c6oj12 = ri5.A0j;
        byte[] bArr5 = c6oj12.A02;
        r2 = 0;
        if (bArr5.length < i21) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i21 + i);
            c6oj12.A0Z(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr5, 0, length);
        }
        interfaceC56108Rw8.readFully(c6oj12.A02, length, i);
        c6oj12.A0X(0);
        c6oj12.A0W(i21);
        int i202 = ri5.A09;
        ri5.A08 = r2;
        ri5.A09 = r2;
        ri5.A0A = r2;
        ri5.A0V = r2;
        ri5.A0Y = r2;
        ri5.A0X = r2;
        ri5.A0B = r2;
        ri5.A00 = r2;
        ri5.A0W = r2;
        ri5.A0g.A0V(r2);
        return i202;
    }

    public static long A01(RI5 ri5, long j) throws C152217Ae {
        long j2 = ri5.A0O;
        if (j2 != -9223372036854775807L) {
            return Util.A0F(RoundingMode.DOWN, j, j2, 1000L);
        }
        throw C152217Ae.A00(AbstractC93724aA.A00(610));
    }

    public static C53693QXc A02(RI5 ri5, int i) throws C152217Ae {
        A05(ri5, i);
        return ri5.A0S;
    }

    public static void A03(InterfaceC56108Rw8 interfaceC56108Rw8, RI5 ri5, int i) {
        C6OJ c6oj = ri5.A0h;
        if (c6oj.A00 < i) {
            int length = c6oj.A02.length;
            if (length < i) {
                c6oj.A0U(Math.max(length * 2, i));
            }
            byte[] bArr = c6oj.A02;
            int i2 = c6oj.A00;
            interfaceC56108Rw8.readFully(bArr, i2, i - i2);
            c6oj.A0W(i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(C53693QXc c53693QXc, RI5 ri5, int i, int i2, int i3, long j) {
        int i4;
        byte[] bArrA07;
        int i5;
        String str;
        int i6;
        int i7;
        int i8 = i2;
        QRA qra = c53693QXc.A0e;
        if (qra != null) {
            qra.A02(c53693QXc.A0c, c53693QXc.A0d, i, i8, i3, j);
        } else {
            String str2 = c53693QXc.A0f;
            if ("S_TEXT/UTF8".equals(str2) || "S_TEXT/ASS".equals(str2) || "S_TEXT/SSA".equals(str2) || "S_TEXT/WEBVTT".equals(str2)) {
                if (ri5.A03 > 1) {
                    i7 = 846;
                } else {
                    long j2 = ri5.A0D;
                    if (j2 != -9223372036854775807L) {
                        C6OJ c6oj = ri5.A0j;
                        byte[] bArr = c6oj.A02;
                        switch (str2.hashCode()) {
                            case 738597099:
                                str = "S_TEXT/ASS";
                                if (str2.equals(str)) {
                                    bArrA07 = A07(AbstractC93724aA.A00(511), j2, 10000L);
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
                                    c53693QXc.A0d.CtJ(c6oj, c6oj.A00);
                                    i8 = i2 + c6oj.A00;
                                    break;
                                }
                                throw AbstractC50863Ofy.A0f();
                            case 738614379:
                                str = "S_TEXT/SSA";
                                if (str2.equals(str)) {
                                }
                                throw AbstractC50863Ofy.A0f();
                            case 1045209816:
                                if (str2.equals("S_TEXT/WEBVTT")) {
                                    i4 = 2;
                                    if (2 - i4 == 0) {
                                        bArrA07 = A07(AbstractC93724aA.A00(512), j2, 1000L);
                                        i5 = 19;
                                    } else {
                                        bArrA07 = A07(AbstractC93724aA.A00(513), j2, 1000L);
                                        i5 = 25;
                                    }
                                    System.arraycopy(bArrA07, 0, bArr, i5, bArrA07.length);
                                    i6 = c6oj.A01;
                                    while (true) {
                                        if (i6 < c6oj.A00) {
                                        }
                                        i6++;
                                    }
                                    c53693QXc.A0d.CtJ(c6oj, c6oj.A00);
                                    i8 = i2 + c6oj.A00;
                                    break;
                                }
                                throw AbstractC50863Ofy.A0f();
                            case 1422270023:
                                if (str2.equals("S_TEXT/UTF8")) {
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
                                    c53693QXc.A0d.CtJ(c6oj, c6oj.A00);
                                    i8 = i2 + c6oj.A00;
                                    break;
                                }
                                throw AbstractC50863Ofy.A0f();
                            default:
                                throw AbstractC50863Ofy.A0f();
                        }
                    }
                    i7 = 847;
                }
                AbstractC116545dq.A04("MatroskaExtractor", AbstractC93724aA.A00(i7));
            }
            if ((268435456 & i) != 0) {
                int i9 = ri5.A03;
                C6OJ c6oj2 = ri5.A0k;
                if (i9 > 1) {
                    c6oj2.A0V(0);
                } else {
                    int i10 = c6oj2.A00;
                    c53693QXc.A0d.CtK(c6oj2, i10, 2);
                    i8 += i10;
                }
            }
            c53693QXc.A0d.CtU(c53693QXc.A0c, i, i8, i3, j);
        }
        ri5.A0e = true;
    }

    public static void A05(RI5 ri5, int i) throws C152217Ae {
        if (ri5.A0S == null) {
            throw C152217Ae.A00(AbstractC10760Rg.A0i("Element ", AbstractC93724aA.A00(509), i));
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
        return AbstractC50863Ofy.A1W(String.format(Locale.US, str, AbstractC93764aE.A1L(i, i2, i3, (int) ((j4 - (i3 * 1000000)) / j2))));
    }

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public final void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        if (this.A0u) {
            interfaceC56085Rva = new RIE(interfaceC56085Rva, this.A0t);
        }
        this.A0R = interfaceC56085Rva;
    }

    /* JADX WARN: Code restructure failed: missing block: B:1197:0x05db, code lost:
    
        if (r14.A0K() == r1.getLeastSignificantBits()) goto L1198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1415:0x0a3b, code lost:
    
        if (r1 == 2) goto L1573;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1417:0x0a3e, code lost:
    
        if (r1 == 3) goto L1686;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1418:0x0a40, code lost:
    
        if (r1 == 4) goto L1455;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1419:0x0a42, code lost:
    
        r0 = r6.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1420:0x0a48, code lost:
    
        if (r0 == 4) goto L1427;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1422:0x0a4c, code lost:
    
        if (r0 == 8) goto L1427;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1423:0x0a4e, code lost:
    
        r4 = p000X.AnonymousClass001.A0k();
        r2 = 737;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1427:0x0a67, code lost:
    
        r8 = (int) r0;
        r10 = 0;
        r28.readFully(r6.A06, 0, r8);
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1428:0x0a72, code lost:
    
        if (r10 >= r8) goto L1860;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1429:0x0a74, code lost:
    
        r2 = (r2 << 8) | (r12[r10] & 255);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1430:0x0a80, code lost:
    
        if (r8 != 4) goto L1439;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1431:0x0a82, code lost:
    
        r0 = java.lang.Float.intBitsToFloat((int) r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1432:0x0a88, code lost:
    
        r8 = r9.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1433:0x0a8c, code lost:
    
        if (r7 == 181) goto L1454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1435:0x0a90, code lost:
    
        if (r7 == 17545) goto L1453;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1436:0x0a92, code lost:
    
        switch(r7) {
            case 21969: goto L1443;
            case 21970: goto L1444;
            case 21971: goto L1445;
            case 21972: goto L1446;
            case 21973: goto L1447;
            case 21974: goto L1448;
            case 21975: goto L1449;
            case 21976: goto L1450;
            case 21977: goto L1451;
            case 21978: goto L1452;
            default: goto L1437;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:1437:0x0a95, code lost:
    
        switch(r7) {
            case 30323: goto L1440;
            case 30324: goto L1441;
            case 30325: goto L1442;
            default: goto L1700;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:1439:0x0a9a, code lost:
    
        r0 = java.lang.Double.longBitsToDouble(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1440:0x0a9f, code lost:
    
        A02(r8, r7).A0A = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1441:0x0aa8, code lost:
    
        A02(r8, r7).A08 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1442:0x0ab1, code lost:
    
        A02(r8, r7).A09 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1443:0x0aba, code lost:
    
        A02(r8, r7).A06 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1444:0x0ac3, code lost:
    
        A02(r8, r7).A07 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1445:0x0acc, code lost:
    
        A02(r8, r7).A04 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1446:0x0ad5, code lost:
    
        A02(r8, r7).A05 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1447:0x0ade, code lost:
    
        A02(r8, r7).A02 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1448:0x0ae7, code lost:
    
        A02(r8, r7).A03 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1449:0x0af0, code lost:
    
        A02(r8, r7).A0B = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1450:0x0af9, code lost:
    
        A02(r8, r7).A0C = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1451:0x0b02, code lost:
    
        A02(r8, r7).A00 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1452:0x0b0b, code lost:
    
        A02(r8, r7).A01 = (float) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1453:0x0b14, code lost:
    
        r8.A0I = (long) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1454:0x0b19, code lost:
    
        A02(r8, 181).A0V = (int) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1455:0x0b22, code lost:
    
        r12 = (int) r6.A02;
        r9 = r9.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1456:0x0b2b, code lost:
    
        if (r7 == 161) goto L1491;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1457:0x0b2d, code lost:
    
        if (r7 == 163) goto L1491;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1459:0x0b31, code lost:
    
        if (r7 == 165) goto L1481;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1461:0x0b35, code lost:
    
        if (r7 == 16877) goto L1476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1463:0x0b39, code lost:
    
        if (r7 == 16981) goto L1475;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1465:0x0b3d, code lost:
    
        if (r7 == 18402) goto L1489;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1467:0x0b41, code lost:
    
        if (r7 == 21419) goto L1488;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1469:0x0b45, code lost:
    
        if (r7 == 25506) goto L1474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1471:0x0b49, code lost:
    
        if (r7 != 30322) goto L1791;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1472:0x0b4b, code lost:
    
        r1 = new byte[r12];
        A02(r9, r7).A0p = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1473:0x0b53, code lost:
    
        r28.readFully(r1, 0, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1474:0x0b5a, code lost:
    
        r1 = new byte[r12];
        A02(r9, r7).A0n = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1475:0x0b63, code lost:
    
        r1 = new byte[r12];
        A02(r9, r7).A0q = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1476:0x0b6c, code lost:
    
        r2 = A02(r9, 16877);
        r1 = r2.A0F;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1477:0x0b75, code lost:
    
        if (r1 == 1685485123) goto L1480;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1479:0x0b7a, code lost:
    
        if (r1 != 1685480259) goto L1490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1480:0x0b7c, code lost:
    
        r1 = new byte[r12];
        r2.A0o = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1482:0x0b83, code lost:
    
        if (r9.A05 != 2) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1483:0x0b85, code lost:
    
        r2 = (p000X.C53693QXc) r9.A0f.get(r9.A06);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1484:0x0b91, code lost:
    
        if (r9.A01 != 4) goto L1490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1486:0x0b9b, code lost:
    
        if ("V_VP9".equals(r2.A0f) == false) goto L1490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1487:0x0b9d, code lost:
    
        r0 = r9.A0k;
        r0.A0V(r12);
        r1 = r0.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1488:0x0ba5, code lost:
    
        r3 = r9.A0i;
        java.util.Arrays.fill(r3.A02, (byte) 0);
        r28.readFully(r3.A02, 4 - r12, r12);
        r3.A0X(0);
        r9.A0C = (int) r3.A0L();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1489:0x0bc1, code lost:
    
        r3 = new byte[r12];
        r28.readFully(r3, 0, r12);
        r2 = A02(r9, 18402);
        r1 = new p000X.C52826Pu5();
        r1.A01 = 1;
        r1.A03 = r3;
        r1.A02 = 0;
        r1.A00 = 0;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r2.A0c = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1490:0x0bdf, code lost:
    
        r28.DB5(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1492:0x0bea, code lost:
    
        if (r9.A05 != 0) goto L1494;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1493:0x0bec, code lost:
    
        r3 = r9.A0l;
        r9.A06 = (int) r3.A00(r28, 8, false, true);
        r9.A07 = r3.A00;
        r9.A0D = -9223372036854775807L;
        r9.A05 = 1;
        r9.A0h.A0V(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1494:0x0c0b, code lost:
    
        r0 = (p000X.C53693QXc) r9.A0f.get(r9.A06);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1495:0x0c19, code lost:
    
        if (r0 != null) goto L1498;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1496:0x0c1b, code lost:
    
        r28.DB5(r12 - r9.A07);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1497:0x0c23, code lost:
    
        r9.A05 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1498:0x0c27, code lost:
    
        p000X.AbstractC116205dI.A01(r0.A0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1499:0x0c2e, code lost:
    
        if (r9.A05 != 1) goto L1514;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1500:0x0c30, code lost:
    
        A03(r28, r9, 3);
        r10 = r9.A0h;
        r3 = (r10.A02[2] & 6) >> 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1501:0x0c41, code lost:
    
        if (r3 != 0) goto L1523;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1502:0x0c43, code lost:
    
        r9.A03 = 1;
        r1 = r9.A0c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1503:0x0c47, code lost:
    
        if (r1 != null) goto L1520;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1504:0x0c49, code lost:
    
        r1 = new int[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:1505:0x0c4b, code lost:
    
        r9.A0c = r1;
        r1[0] = (r12 - r9.A07) - 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1506:0x0c53, code lost:
    
        r0 = r10.A02;
        r9.A0F = r9.A0G + A01(r9, (r0[0] << 8) | (r0[1] & 255));
     */
    /* JADX WARN: Code restructure failed: missing block: B:1507:0x0c6b, code lost:
    
        if (r0.A0X == 2) goto L1512;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1509:0x0c6f, code lost:
    
        if (r7 != 163) goto L1519;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1511:0x0c78, code lost:
    
        if ((r10.A02[2] & 128) != 128) goto L1519;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1512:0x0c7a, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1513:0x0c7b, code lost:
    
        r9.A02 = r0;
        r9.A05 = 2;
        r9.A04 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1515:0x0c83, code lost:
    
        if (r7 != 163) goto L1570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1516:0x0c85, code lost:
    
        r1 = r9.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1517:0x0c89, code lost:
    
        if (r1 >= r9.A03) goto L1871;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1518:0x0c8b, code lost:
    
        A04(r0, r9, r9.A02, A00(r28, r0, r9, r9.A0c[r1], false), 0, ((r9.A04 * r0.A0K) / com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) + r9.A0F);
        r9.A04++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1519:0x0cb3, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1521:0x0cb6, code lost:
    
        if (r1.length >= 1) goto L1505;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1522:0x0cb8, code lost:
    
        r1 = new int[java.lang.Math.max(0, 1)];
     */
    /* JADX WARN: Code restructure failed: missing block: B:1523:0x0cbf, code lost:
    
        r13 = 4;
        A03(r28, r9, 4);
        r2 = (r10.A02[3] & 255) + 1;
        r9.A03 = r2;
        r1 = r9.A0c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1524:0x0cd0, code lost:
    
        if (r1 != null) goto L1529;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1525:0x0cd2, code lost:
    
        r1 = new int[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:1526:0x0cd4, code lost:
    
        r9.A0c = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1527:0x0cd6, code lost:
    
        if (r3 != 2) goto L1532;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1528:0x0cd8, code lost:
    
        java.util.Arrays.fill(r1, 0, r2, ((r12 - r9.A07) - 4) / r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1529:0x0ce2, code lost:
    
        r0 = r1.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1530:0x0ce3, code lost:
    
        if (r0 >= r2) goto L1526;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1531:0x0ce5, code lost:
    
        r1 = new int[java.lang.Math.max(r0 * 2, r2)];
     */
    /* JADX WARN: Code restructure failed: missing block: B:1532:0x0cee, code lost:
    
        if (r3 != 1) goto L1541;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1533:0x0cf0, code lost:
    
        r3 = 0;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1534:0x0cf2, code lost:
    
        r2 = r9.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1535:0x0cf6, code lost:
    
        if (r3 >= (r2 - 1)) goto L1861;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1536:0x0cf8, code lost:
    
        r1[r3] = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1537:0x0cfa, code lost:
    
        r13 = r13 + 1;
        A03(r28, r9, r13);
        r2 = r10.A02[r13 - 1] & 255;
        r1 = r9.A0c;
        r0 = r1[r3] + r2;
        r1[r3] = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1538:0x0d0f, code lost:
    
        if (r2 == 255) goto L1863;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1539:0x0d11, code lost:
    
        r11 = r11 + r0;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1540:0x0d15, code lost:
    
        r2 = r2 - 1;
        r12 = ((r12 - r9.A07) - r13) - r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1541:0x0d1d, code lost:
    
        if (r3 != 3) goto L1792;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1542:0x0d1f, code lost:
    
        r15 = 0;
        r20 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1543:0x0d22, code lost:
    
        r2 = r9.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1544:0x0d26, code lost:
    
        if (r15 >= (r2 - 1)) goto L1864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1545:0x0d28, code lost:
    
        r1[r15] = 0;
        r13 = r13 + 1;
        A03(r28, r9, r13);
        r1 = r10.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1546:0x0d37, code lost:
    
        if (r1[r13 - 1] == 0) goto L1793;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1547:0x0d39, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1548:0x0d3a, code lost:
    
        r2 = 1 << (7 - r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1549:0x0d43, code lost:
    
        if ((r1[r13 - 1] & r2) == 0) goto L1561;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1550:0x0d45, code lost:
    
        r1 = r13 - 1;
        r13 = r13 + r11;
        A03(r28, r9, r13);
        r18 = r1 + 1;
        r2 = (r10.A02[r1] & 255) & (r2 ^ (-1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:1552:0x0d5c, code lost:
    
        if (r18 >= r13) goto L1870;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1553:0x0d5e, code lost:
    
        r18 = r18 + 1;
        r2 = (r2 << 8) | (r0[r1] & 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1554:0x0d68, code lost:
    
        if (r15 <= 0) goto L1556;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1555:0x0d6a, code lost:
    
        r2 = r2 - ((1 << ((r11 * 7) + 6)) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1557:0x0d7a, code lost:
    
        if (r2 < (-2147483648L)) goto L1794;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1559:0x0d81, code lost:
    
        if (r2 > 2147483647L) goto L1795;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1561:0x0d84, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1562:0x0d88, code lost:
    
        if (r11 < 8) goto L1869;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1563:0x0d8a, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1564:0x0d8c, code lost:
    
        r11 = (int) r2;
        r1 = r9.A0c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1565:0x0d8f, code lost:
    
        if (r15 == 0) goto L1866;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1566:0x0d91, code lost:
    
        r11 = r11 + r1[r15 - 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:1567:0x0d96, code lost:
    
        r1[r15] = r11;
        r20 = r20 + r11;
        r15 = r15 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1568:0x0d9d, code lost:
    
        r2 = r2 - 1;
        r12 = ((r12 - r9.A07) - r13) - r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1569:0x0da4, code lost:
    
        r1[r2] = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1570:0x0da8, code lost:
    
        r7 = r9.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1571:0x0dac, code lost:
    
        if (r7 >= r9.A03) goto L1872;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1572:0x0dae, code lost:
    
        r3 = r9.A0c;
        r3[r7] = A00(r28, r0, r9, r3[r7], true);
        r9.A04++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1573:0x0dc3, code lost:
    
        r0 = r6.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1574:0x0dc7, code lost:
    
        if (r0 > 8) goto L1796;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1575:0x0dc9, code lost:
    
        r10 = (int) r0;
        r11 = 0;
        r28.readFully(r6.A06, 0, r10);
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1576:0x0dd4, code lost:
    
        if (r11 >= r10) goto L1875;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1577:0x0dd6, code lost:
    
        r2 = (r2 << 8) | (r12[r11] & 255);
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1578:0x0de2, code lost:
    
        r9 = r9.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1579:0x0de8, code lost:
    
        if (r7 == 20529) goto L1679;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1581:0x0dee, code lost:
    
        if (r7 == 20530) goto L1676;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1582:0x0df0, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1583:0x0df2, code lost:
    
        switch(r7) {
            case 131: goto L1639;
            case 136: goto L1640;
            case 155: goto L1605;
            case 159: goto L1644;
            case 176: goto L1645;
            case 179: goto L1600;
            case 186: goto L1646;
            case 215: goto L1647;
            case 231: goto L1606;
            case 238: goto L1607;
            case 241: goto L1608;
            case 251: goto L1615;
            case 16871: goto L1648;
            case 16980: goto L1661;
            case 17029: goto L1664;
            case 17143: goto L1670;
            case 18401: goto L1673;
            case 18408: goto L1682;
            case 21420: goto L1616;
            case 21432: goto L1617;
            case 21680: goto L1649;
            case 21682: goto L1650;
            case 21690: goto L1651;
            case 21930: goto L1652;
            case 21938: goto L1627;
            case 21998: goto L1656;
            case 22186: goto L1657;
            case 22203: goto L1658;
            case 25188: goto L1659;
            case 30114: goto L1628;
            case 30321: goto L1629;
            case 2352003: goto L1660;
            case 2807729: goto L1638;
            default: goto L1584;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:1585:0x0df6, code lost:
    
        switch(r7) {
            case 21945: goto L1587;
            case 21946: goto L1592;
            case 21947: goto L1595;
            case 21948: goto L1598;
            case 21949: goto L1599;
            default: goto L1700;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:1587:0x0dfb, code lost:
    
        A05(r9, r7);
        r0 = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1588:0x0dff, code lost:
    
        if (r0 == 1) goto L1591;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1589:0x0e01, code lost:
    
        if (r0 != 2) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1590:0x0e03, code lost:
    
        r9.A0S.A0H = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1591:0x0e09, code lost:
    
        r9.A0S.A0H = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1592:0x0e0f, code lost:
    
        A05(r9, r7);
        r1 = p000X.C133286Oe.A02((int) r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1593:0x0e17, code lost:
    
        if (r1 == (-1)) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1594:0x0e19, code lost:
    
        r9.A0S.A0J = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1595:0x0e1f, code lost:
    
        r1 = A02(r9, r7);
        r1.A0k = true;
        r0 = p000X.C133286Oe.A01((int) r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1596:0x0e2a, code lost:
    
        if (r0 == (-1)) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1597:0x0e2c, code lost:
    
        r1.A0I = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1598:0x0e30, code lost:
    
        A02(r9, r7).A0Q = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1599:0x0e39, code lost:
    
        A02(r9, r7).A0R = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1600:0x0e42, code lost:
    
        r8 = r9.A0Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1601:0x0e44, code lost:
    
        if (r8 == null) goto L1797;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1603:0x0e48, code lost:
    
        if (r9.A0P == null) goto L1798;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1604:0x0e4a, code lost:
    
        r8.A01(A01(r9, r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:1605:0x0e53, code lost:
    
        r9.A0D = A01(r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1606:0x0e5b, code lost:
    
        r9.A0G = A01(r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1607:0x0e63, code lost:
    
        r9.A01 = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1609:0x0e6a, code lost:
    
        if (r9.A0a != false) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1611:0x0e6e, code lost:
    
        if (r9.A0Q == null) goto L1799;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1612:0x0e70, code lost:
    
        r0 = r9.A0P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1613:0x0e72, code lost:
    
        if (r0 == null) goto L1800;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1614:0x0e74, code lost:
    
        r0.A01(r2);
        r9.A0a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1615:0x0e7b, code lost:
    
        r9.A0T = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1616:0x0e7f, code lost:
    
        r9.A0K = r2 + r9.A0M;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1617:0x0e86, code lost:
    
        r1 = (int) r2;
        A05(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1618:0x0e8a, code lost:
    
        if (r1 == 0) goto L1626;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1619:0x0e8c, code lost:
    
        if (r1 == 1) goto L1625;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1620:0x0e8e, code lost:
    
        if (r1 == 3) goto L1624;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1622:0x0e92, code lost:
    
        if (r1 != 15) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1623:0x0e94, code lost:
    
        r9.A0S.A0W = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1624:0x0e9a, code lost:
    
        r9.A0S.A0W = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1625:0x0ea0, code lost:
    
        r9.A0S.A0W = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1626:0x0ea6, code lost:
    
        r9.A0S.A0W = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1627:0x0eac, code lost:
    
        r1 = A02(r9, r7);
        r1.A0k = true;
        r1.A0E = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1628:0x0eb7, code lost:
    
        r9.A0E = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1629:0x0ebb, code lost:
    
        A05(r9, r7);
        r0 = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1630:0x0ebf, code lost:
    
        if (r0 == 0) goto L1637;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1631:0x0ec1, code lost:
    
        if (r0 == 1) goto L1636;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1632:0x0ec3, code lost:
    
        if (r0 == 2) goto L1635;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1633:0x0ec5, code lost:
    
        if (r0 != 3) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1634:0x0ec7, code lost:
    
        r9.A0S.A0U = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1635:0x0ecd, code lost:
    
        r9.A0S.A0U = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1636:0x0ed3, code lost:
    
        r9.A0S.A0U = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1637:0x0ed9, code lost:
    
        r9.A0S.A0U = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1638:0x0edf, code lost:
    
        r9.A0O = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1639:0x0ee3, code lost:
    
        A02(r9, r7).A0X = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1640:0x0eec, code lost:
    
        r1 = A02(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1641:0x0ef2, code lost:
    
        if (r2 != 1) goto L1643;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1642:0x0ef4, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1643:0x0ef5, code lost:
    
        r1.A0i = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1644:0x0ef9, code lost:
    
        A02(r9, r7).A0G = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1645:0x0f02, code lost:
    
        A02(r9, r7).A0Y = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1646:0x0f0b, code lost:
    
        A02(r9, r7).A0O = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1647:0x0f14, code lost:
    
        A02(r9, r7).A0T = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1648:0x0f1d, code lost:
    
        A02(r9, r7).A0F = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1649:0x0f26, code lost:
    
        A02(r9, r7).A0N = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1650:0x0f2f, code lost:
    
        A02(r9, r7).A0M = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1651:0x0f38, code lost:
    
        A02(r9, r7).A0L = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1652:0x0f41, code lost:
    
        r1 = A02(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1653:0x0f47, code lost:
    
        if (r2 != 1) goto L1655;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1654:0x0f49, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1655:0x0f4a, code lost:
    
        r1.A0j = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1656:0x0f4e, code lost:
    
        A02(r9, r7).A0P = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1657:0x0f57, code lost:
    
        A02(r9, r7).A0Z = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1658:0x0f5f, code lost:
    
        A02(r9, r7).A0a = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1659:0x0f67, code lost:
    
        A02(r9, r7).A0D = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1660:0x0f70, code lost:
    
        A02(r9, r7).A0K = (int) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1662:0x0f7d, code lost:
    
        if (r2 == 3) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1663:0x0f7f, code lost:
    
        r4 = p000X.AnonymousClass001.A0k();
        r0 = 627;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1665:0x0f88, code lost:
    
        if (r2 < 1) goto L1802;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1667:0x0f8e, code lost:
    
        if (r2 > 2) goto L1803;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1669:0x0f91, code lost:
    
        r4 = p000X.AnonymousClass001.A0k();
        r0 = 645;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1671:0x0f9a, code lost:
    
        if (r2 == 1) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1672:0x0f9c, code lost:
    
        r4 = p000X.AnonymousClass001.A0k();
        r0 = 649;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1674:0x0fa7, code lost:
    
        if (r2 == 5) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1675:0x0fa9, code lost:
    
        r4 = p000X.AnonymousClass001.A0k();
        r0 = 628;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1677:0x0fb2, code lost:
    
        if (r2 == 1) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1678:0x0fb4, code lost:
    
        r4 = p000X.AnonymousClass001.A0k();
        r0 = 630;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1680:0x0fbf, code lost:
    
        if (r2 == 0) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1681:0x0fc1, code lost:
    
        r4 = p000X.AnonymousClass001.A0k();
        r0 = 629;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1683:0x0fca, code lost:
    
        if (r2 == 1) goto L1700;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1684:0x0fcc, code lost:
    
        r4 = p000X.AnonymousClass001.A0k();
        r0 = 568;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1685:0x0fd2, code lost:
    
        r4.append(p000X.AbstractC93724aA.A00(r0));
        r4.append(r2);
        r4.append(" not supported");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1716:0x1064, code lost:
    
        r4 = p000X.AnonymousClass001.A0k();
        r2 = 741;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1755:0x1134, code lost:
    
        r0 = 648;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1756:0x1137, code lost:
    
        r0 = 266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1757:0x1139, code lost:
    
        r0 = p000X.AbstractC93724aA.A00(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1758:0x113e, code lost:
    
        r1 = p000X.AnonymousClass001.A0k();
        r1.append(p000X.AbstractC93724aA.A00(885));
        r1.append(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1759:0x114f, code lost:
    
        r1 = p000X.AnonymousClass001.A0k();
        r1.append(p000X.AbstractC93724aA.A00(884));
        r1.append(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1760:0x115f, code lost:
    
        r0 = r1.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1762:0x1167, code lost:
    
        throw p000X.C152217Ae.A00(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1764:0x1174, code lost:
    
        throw p000X.C152217Ae.A00(p000X.AbstractC10760Rg.A0i("Element ", " must be in a Cues", r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:1766:0x1181, code lost:
    
        throw p000X.C152217Ae.A00(p000X.AbstractC10760Rg.A0i("Element ", " must be in a Cues", r7));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1052:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:1054:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:1217:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:1222:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:1225:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:1230:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:1232:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:1233:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:1296:0x0812  */
    /* JADX WARN: Type inference failed for: r2v161, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v171, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v177, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v180, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v182, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v197, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v203, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v206, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws C152217Ae {
        C53418QGj c53418QGj;
        int i;
        char c;
        StringBuilder sbA0k;
        String str;
        int i2;
        int i3;
        int i4;
        String str2;
        boolean zEquals;
        char c2;
        String str3;
        int iA05;
        StringBuilder sbA0k2;
        int i5;
        int i6;
        ImmutableList immutableList;
        Pair pairA0e;
        int i7;
        int i8;
        ImmutableList immutableList2;
        ImmutableList immutableListM412of;
        ImmutableList immutableList3;
        ImmutableList immutableListSingletonList;
        byte[] bArr;
        C133136No c133136NoA0M;
        int i9;
        int iA0A;
        byte[] bArr2;
        int i10;
        String str4;
        QI6 qi6A00;
        InterfaceC55891Rrs ris;
        int i11;
        int i12 = 0;
        this.A0e = false;
        while (!this.A0e) {
            QKd qKd = this.A0s;
            AbstractC116205dI.A02(qKd.A03);
            while (true) {
                ArrayDeque arrayDeque = qKd.A05;
                C52503PoV c52503PoV = (C52503PoV) arrayDeque.peek();
                if (c52503PoV == null || interfaceC56108Rw8.B6d() < c52503PoV.A01) {
                    int i13 = qKd.A01;
                    if (i13 == 0) {
                        long jA00 = qKd.A04.A00(interfaceC56108Rw8, 4, true, false);
                        if (jA00 == -2) {
                            interfaceC56108Rw8.Cs1();
                            while (true) {
                                byte[] bArr3 = qKd.A06;
                                interfaceC56108Rw8.Cgq(bArr3, 0, 4);
                                byte b = bArr3[0];
                                i2 = 0;
                                while (true) {
                                    long[] jArr = C53701QYc.A03;
                                    if (i2 < 8) {
                                        long j = b;
                                        long j2 = jArr[i2] & j;
                                        i2++;
                                        if (j2 != 0) {
                                            if (i2 != -1 && i2 <= 4) {
                                                long j3 = j & 255;
                                                for (int i14 = 1; i14 < i2; i14++) {
                                                    j3 = (j3 << 8) | (bArr3[i14] & 255);
                                                }
                                                i3 = (int) j3;
                                                if (i3 == 357149030 || i3 == 524531317 || i3 == 475249515 || i3 == 374648427) {
                                                }
                                            }
                                        }
                                    }
                                }
                                interfaceC56108Rw8.DB5(1);
                            }
                            interfaceC56108Rw8.DB5(i2);
                            jA00 = i3;
                        }
                        if (jA00 != -1) {
                            qKd.A00 = (int) jA00;
                            qKd.A01 = 1;
                            i13 = 1;
                        } else {
                            while (true) {
                                SparseArray sparseArray = this.A0f;
                                if (i12 >= sparseArray.size()) {
                                    return -1;
                                }
                                C53693QXc c53693QXc = (C53693QXc) sparseArray.valueAt(i12);
                                AbstractC116205dI.A01(c53693QXc.A0d);
                                QRA qra = c53693QXc.A0e;
                                if (qra != null) {
                                    qra.A01(c53693QXc.A0c, c53693QXc.A0d);
                                }
                                i12++;
                            }
                        }
                    }
                    if (i13 == 1) {
                        qKd.A02 = qKd.A04.A00(interfaceC56108Rw8, 8, false, true);
                        qKd.A01 = 2;
                    }
                    c53418QGj = qKd.A03;
                    i = qKd.A00;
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
                            long jB6d = interfaceC56108Rw8.B6d();
                            long j4 = qKd.A02 + jB6d;
                            C52503PoV c52503PoV2 = new C52503PoV();
                            c52503PoV2.A00 = i;
                            c52503PoV2.A01 = j4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayDeque.push(c52503PoV2);
                            C53418QGj c53418QGj2 = qKd.A03;
                            int i15 = qKd.A00;
                            long j5 = qKd.A02;
                            RI5 ri5 = c53418QGj2.A00;
                            InterfaceC56085Rva interfaceC56085Rva = ri5.A0R;
                            AbstractC116205dI.A02(interfaceC56085Rva);
                            if (i15 != 160) {
                                if (i15 != 174) {
                                    if (i15 != 187) {
                                        if (i15 != 19899) {
                                            if (i15 != 20533) {
                                                if (i15 != 21968) {
                                                    if (i15 != 408125543) {
                                                        if (i15 != 475249515) {
                                                            if (i15 == 524531317 && !ri5.A0b) {
                                                                if (!ri5.A0m || ri5.A0H == -1) {
                                                                    interfaceC56085Rva.CuW(new RIS(ri5.A0J));
                                                                    ri5.A0b = true;
                                                                    break;
                                                                } else {
                                                                    ri5.A0Z = true;
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            ri5.A0Q = new C53588QQb();
                                                            ri5.A0P = new C53588QQb();
                                                            break;
                                                        }
                                                    } else {
                                                        long j6 = ri5.A0M;
                                                        if (j6 != -1 && j6 != jB6d) {
                                                            throw C152217Ae.A00(AbstractC93724aA.A00(798));
                                                        }
                                                        ri5.A0M = jB6d;
                                                        ri5.A0N = j5;
                                                        break;
                                                    }
                                                } else {
                                                    A02(ri5, 21968).A0k = true;
                                                    break;
                                                }
                                            } else {
                                                A02(ri5, 20533).A0l = true;
                                                break;
                                            }
                                        } else {
                                            ri5.A0C = -1;
                                            ri5.A0K = -1L;
                                            break;
                                        }
                                    } else {
                                        ri5.A0a = false;
                                        break;
                                    }
                                } else {
                                    C53693QXc c53693QXc2 = new C53693QXc();
                                    ri5.A0S = c53693QXc2;
                                    c53693QXc2.A0m = ri5.A0U;
                                    break;
                                }
                            } else {
                                ri5.A0T = false;
                                ri5.A0E = 0L;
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
                            interfaceC56108Rw8.DB5((int) qKd.A02);
                            qKd.A01 = 0;
                    }
                } else {
                    C53418QGj c53418QGj3 = qKd.A03;
                    int i16 = ((C52503PoV) arrayDeque.pop()).A00;
                    RI5 ri52 = c53418QGj3.A00;
                    InterfaceC56085Rva interfaceC56085Rva2 = ri52.A0R;
                    AbstractC116205dI.A02(interfaceC56085Rva2);
                    if (i16 != 160) {
                        if (i16 == 174) {
                            C53693QXc c53693QXc3 = ri52.A0S;
                            AbstractC116205dI.A02(c53693QXc3);
                            String str5 = c53693QXc3.A0f;
                            if (str5 == null) {
                                i4 = 621;
                                throw new C152217Ae(AbstractC93724aA.A00(i4), null, 1, true);
                            }
                            int iHashCode = str5.hashCode();
                            switch (iHashCode) {
                                case -2095576542:
                                    str2 = "V_MPEG4/ISO/AP";
                                    if (str5.equals(str2)) {
                                        int i17 = c53693QXc3.A0T;
                                        switch (iHashCode) {
                                            case -2095576542:
                                                zEquals = str5.equals("V_MPEG4/ISO/AP");
                                                c2 = 0;
                                                if (!zEquals) {
                                                    c2 = '\uffff';
                                                    break;
                                                }
                                                break;
                                            case -2095575984:
                                                zEquals = str5.equals("V_MPEG4/ISO/SP");
                                                c2 = 1;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -1985379776:
                                                zEquals = str5.equals("A_MS/ACM");
                                                c2 = 2;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -1784763192:
                                                zEquals = str5.equals("A_TRUEHD");
                                                c2 = 3;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -1730367663:
                                                zEquals = str5.equals("A_VORBIS");
                                                c2 = 4;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -1482641358:
                                                zEquals = str5.equals("A_MPEG/L2");
                                                c2 = 5;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -1482641357:
                                                zEquals = str5.equals("A_MPEG/L3");
                                                c2 = 6;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -1373388978:
                                                zEquals = str5.equals("V_MS/VFW/FOURCC");
                                                c2 = 7;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -933872740:
                                                zEquals = str5.equals("S_DVBSUB");
                                                c2 = '\b';
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -538363189:
                                                zEquals = str5.equals("V_MPEG4/ISO/ASP");
                                                c2 = '\t';
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -538363109:
                                                zEquals = str5.equals("V_MPEG4/ISO/AVC");
                                                c2 = '\n';
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -425012669:
                                                zEquals = str5.equals("S_VOBSUB");
                                                c2 = 11;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case -356037306:
                                                zEquals = str5.equals("A_DTS/LOSSLESS");
                                                c2 = '\f';
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 62923557:
                                                zEquals = str5.equals("A_AAC");
                                                c2 = '\r';
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 62923603:
                                                zEquals = str5.equals("A_AC3");
                                                c2 = 14;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 62927045:
                                                zEquals = str5.equals("A_DTS");
                                                c2 = 15;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 82318131:
                                                zEquals = str5.equals("V_AV1");
                                                c2 = 16;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 82338133:
                                                zEquals = str5.equals("V_VP8");
                                                c2 = 17;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 82338134:
                                                zEquals = str5.equals("V_VP9");
                                                c2 = 18;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 99146302:
                                                zEquals = str5.equals("S_HDMV/PGS");
                                                c2 = 19;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 444813526:
                                                zEquals = str5.equals("V_THEORA");
                                                c2 = 20;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 542569478:
                                                zEquals = str5.equals("A_DTS/EXPRESS");
                                                c2 = 21;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 635596514:
                                                zEquals = str5.equals("A_PCM/FLOAT/IEEE");
                                                c2 = 22;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 725948237:
                                                zEquals = str5.equals("A_PCM/INT/BIG");
                                                c2 = 23;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 725957860:
                                                zEquals = str5.equals("A_PCM/INT/LIT");
                                                c2 = 24;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 738597099:
                                                zEquals = str5.equals("S_TEXT/ASS");
                                                c2 = 25;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 738614379:
                                                zEquals = str5.equals("S_TEXT/SSA");
                                                c2 = 26;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 855502857:
                                                zEquals = str5.equals("V_MPEGH/ISO/HEVC");
                                                c2 = 27;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1045209816:
                                                zEquals = str5.equals("S_TEXT/WEBVTT");
                                                c2 = 28;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1422270023:
                                                zEquals = str5.equals("S_TEXT/UTF8");
                                                c2 = 29;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1809237540:
                                                zEquals = str5.equals("V_MPEG2");
                                                c2 = 30;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1950749482:
                                                zEquals = str5.equals("A_EAC3");
                                                c2 = 31;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1950789798:
                                                zEquals = str5.equals("A_FLAC");
                                                c2 = ' ';
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1951062397:
                                                zEquals = str5.equals("A_OPUS");
                                                c2 = '!';
                                                if (!zEquals) {
                                                }
                                                break;
                                        }
                                        String strA00 = AbstractC93724aA.A00(551);
                                        String str6 = "audio/raw";
                                        String strA002 = AbstractC93724aA.A00(974);
                                        C133286Oe c133286OeA00 = null;
                                        switch (c2) {
                                            case 0:
                                            case 1:
                                            case '\t':
                                                byte[] bArr4 = c53693QXc3.A0n;
                                                str6 = "video/mp4v-es";
                                                immutableListSingletonList = bArr4 == null ? null : Collections.singletonList(bArr4);
                                                str3 = null;
                                                immutableListM412of = immutableListSingletonList;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null && (qi6A00 = QI6.A00(AbstractC50865Og0.A0P(bArr))) != null) {
                                                    str3 = qi6A00.A01;
                                                    str6 = "video/dolby-vision";
                                                }
                                                int i18 = 0;
                                                int iA02 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                    c133136NoA0M.A04 = c53693QXc3.A0G;
                                                    c133136NoA0M.A0J = c53693QXc3.A0V;
                                                    c133136NoA0M.A0F = iA05;
                                                    i9 = 1;
                                                } else if (AbstractC116985ea.A09(str6)) {
                                                    if (c53693QXc3.A0M == 0) {
                                                        int i19 = c53693QXc3.A0N;
                                                        iA0A = -1;
                                                        if (i19 == -1) {
                                                            i19 = c53693QXc3.A0Y;
                                                        }
                                                        c53693QXc3.A0N = i19;
                                                        int i20 = c53693QXc3.A0L;
                                                        if (i20 == -1) {
                                                            i20 = c53693QXc3.A0O;
                                                        }
                                                        c53693QXc3.A0L = i20;
                                                    } else {
                                                        iA0A = -1;
                                                    }
                                                    float f = (c53693QXc3.A0N == iA0A || (i10 = c53693QXc3.A0L) == iA0A) ? -1.0f : (c53693QXc3.A0O * r12) / (c53693QXc3.A0Y * i10);
                                                    if (c53693QXc3.A0k) {
                                                        if (c53693QXc3.A06 == -1.0f || c53693QXc3.A07 == -1.0f || c53693QXc3.A04 == -1.0f || c53693QXc3.A05 == -1.0f || c53693QXc3.A02 == -1.0f || c53693QXc3.A03 == -1.0f || c53693QXc3.A0B == -1.0f || c53693QXc3.A0C == -1.0f || c53693QXc3.A00 == -1.0f || c53693QXc3.A01 == -1.0f) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = new byte[25];
                                                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
                                                            byteBufferOrder.put((byte) 0);
                                                            byteBufferOrder.putShort((short) ((c53693QXc3.A06 * 50000.0f) + 0.5f));
                                                            A06(byteBufferOrder, c53693QXc3.A07);
                                                            A06(byteBufferOrder, c53693QXc3.A04);
                                                            A06(byteBufferOrder, c53693QXc3.A05);
                                                            A06(byteBufferOrder, c53693QXc3.A02);
                                                            A06(byteBufferOrder, c53693QXc3.A03);
                                                            A06(byteBufferOrder, c53693QXc3.A0B);
                                                            A06(byteBufferOrder, c53693QXc3.A0C);
                                                            byteBufferOrder.putShort((short) (c53693QXc3.A00 + 0.5f));
                                                            byteBufferOrder.putShort((short) (c53693QXc3.A01 + 0.5f));
                                                            byteBufferOrder.putShort((short) c53693QXc3.A0Q);
                                                            byteBufferOrder.putShort((short) c53693QXc3.A0R);
                                                        }
                                                        C51123OkT c51123OkT = new C51123OkT();
                                                        c51123OkT.A02 = c53693QXc3.A0I;
                                                        c51123OkT.A01 = c53693QXc3.A0H;
                                                        c51123OkT.A03 = c53693QXc3.A0J;
                                                        c51123OkT.A05 = bArr2;
                                                        int i21 = c53693QXc3.A0E;
                                                        c51123OkT.A04 = i21;
                                                        c51123OkT.A00 = i21;
                                                        c133286OeA00 = c51123OkT.A00();
                                                    }
                                                    String str7 = c53693QXc3.A0h;
                                                    if (str7 != null) {
                                                        Map map = A0v;
                                                        if (map.containsKey(str7)) {
                                                            iA0A = AbstractC50866Og1.A0A(c53693QXc3.A0h, map);
                                                        }
                                                    }
                                                    if (c53693QXc3.A0U == 0 && Float.compare(c53693QXc3.A0A, 0.0f) == 0 && Float.compare(c53693QXc3.A08, 0.0f) == 0) {
                                                        float f2 = c53693QXc3.A09;
                                                        if (Float.compare(f2, 0.0f) != 0) {
                                                            if (Float.compare(f2, 90.0f) == 0) {
                                                                i18 = 90;
                                                            } else if (Float.compare(f2, -180.0f) == 0 || Float.compare(f2, 180.0f) == 0) {
                                                                i18 = 180;
                                                            } else {
                                                                i18 = 270;
                                                                if (Float.compare(f2, -90.0f) != 0) {
                                                                }
                                                            }
                                                        }
                                                        c133136NoA0M.A0O = c53693QXc3.A0Y;
                                                        c133136NoA0M.A0B = c53693QXc3.A0O;
                                                        c133136NoA0M.A01 = f;
                                                        c133136NoA0M.A0I = i18;
                                                        c133136NoA0M.A0d = c53693QXc3.A0p;
                                                        c133136NoA0M.A0L = c53693QXc3.A0W;
                                                        c133136NoA0M.A0Q = c133286OeA00;
                                                        i9 = 2;
                                                    } else {
                                                        i18 = iA0A;
                                                        c133136NoA0M.A0O = c53693QXc3.A0Y;
                                                        c133136NoA0M.A0B = c53693QXc3.A0O;
                                                        c133136NoA0M.A01 = f;
                                                        c133136NoA0M.A0I = i18;
                                                        c133136NoA0M.A0d = c53693QXc3.A0p;
                                                        c133136NoA0M.A0L = c53693QXc3.A0W;
                                                        c133136NoA0M.A0Q = c133286OeA00;
                                                        i9 = 2;
                                                    }
                                                } else {
                                                    if (!"application/x-subrip".equals(str6) && !"text/x-ssa".equals(str6) && !"text/vtt".equals(str6) && !"application/vobsub".equals(str6) && !"application/pgs".equals(str6) && !"application/dvbsubs".equals(str6)) {
                                                        throw new C152217Ae(AbstractC93724aA.A00(879), null, 1, true);
                                                    }
                                                    i9 = 3;
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null && !A0v.containsKey(str4)) {
                                                    c133136NoA0M.A0X = c53693QXc3.A0h;
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA02;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ;
                                                interfaceC56102RvsDFQ.AVT(c132756McA0O);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 2:
                                                char[] cArr = C6OJ.A03;
                                                C6OJ c6ojA0P = AbstractC50865Og0.A0P(C53693QXc.A00(c53693QXc3, str5));
                                                try {
                                                    int iA09 = c6ojA0P.A09();
                                                    if (iA09 != 1) {
                                                        if (iA09 == 65534) {
                                                            c6ojA0P.A0X(24);
                                                            long jA0K = c6ojA0P.A0K();
                                                            UUID uuid = A0w;
                                                            if (jA0K == uuid.getMostSignificantBits()) {
                                                                break;
                                                            }
                                                        }
                                                        sbA0k2 = AnonymousClass001.A0k();
                                                        strA00 = AbstractC93724aA.A00(806);
                                                        AbstractC116545dq.A04("MatroskaExtractor", C18P.A0n(strA00, strA002, sbA0k2));
                                                        immutableListM412of = null;
                                                        str3 = null;
                                                        str6 = strA002;
                                                        iA05 = -1;
                                                        immutableList2 = immutableListM412of;
                                                        i6 = -1;
                                                        immutableList = immutableList2;
                                                        bArr = c53693QXc3.A0o;
                                                        if (bArr != null) {
                                                            str3 = qi6A00.A01;
                                                            str6 = "video/dolby-vision";
                                                            break;
                                                        }
                                                        int i182 = 0;
                                                        int iA022 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                        c133136NoA0M = AbstractC50863Ofy.A0M();
                                                        if (!AbstractC116985ea.A05(str6)) {
                                                        }
                                                        str4 = c53693QXc3.A0h;
                                                        if (str4 != null) {
                                                            c133136NoA0M.A0X = c53693QXc3.A0h;
                                                            break;
                                                        }
                                                        c133136NoA0M.A0W = Integer.toString(i17);
                                                        c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                        c133136NoA0M.A02(str6);
                                                        c133136NoA0M.A0C = i6;
                                                        c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                        c133136NoA0M.A0K = iA022;
                                                        c133136NoA0M.A0a = immutableList;
                                                        c133136NoA0M.A0U = str3;
                                                        c133136NoA0M.A00(c53693QXc3.A0b);
                                                        C132756Mc c132756McA0O2 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                        InterfaceC56102Rvs interfaceC56102RvsDFQ2 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                        c53693QXc3.A0d = interfaceC56102RvsDFQ2;
                                                        interfaceC56102RvsDFQ2.AVT(c132756McA0O2);
                                                        ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                        break;
                                                    }
                                                    iA05 = Util.A05(ByteOrder.LITTLE_ENDIAN, c53693QXc3.A0D);
                                                    if (iA05 == 0) {
                                                        sbA0k2 = AnonymousClass001.A0k();
                                                        i5 = 895;
                                                        sbA0k2.append(AbstractC93724aA.A00(i5));
                                                        i7 = c53693QXc3.A0D;
                                                        sbA0k2.append(i7);
                                                        AbstractC116545dq.A04("MatroskaExtractor", C18P.A0n(strA00, strA002, sbA0k2));
                                                        immutableListM412of = null;
                                                        str3 = null;
                                                        str6 = strA002;
                                                        iA05 = -1;
                                                        immutableList2 = immutableListM412of;
                                                        i6 = -1;
                                                        immutableList = immutableList2;
                                                        bArr = c53693QXc3.A0o;
                                                        if (bArr != null) {
                                                        }
                                                        int i1822 = 0;
                                                        int iA0222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                        c133136NoA0M = AbstractC50863Ofy.A0M();
                                                        if (!AbstractC116985ea.A05(str6)) {
                                                        }
                                                        str4 = c53693QXc3.A0h;
                                                        if (str4 != null) {
                                                        }
                                                        c133136NoA0M.A0W = Integer.toString(i17);
                                                        c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                        c133136NoA0M.A02(str6);
                                                        c133136NoA0M.A0C = i6;
                                                        c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                        c133136NoA0M.A0K = iA0222;
                                                        c133136NoA0M.A0a = immutableList;
                                                        c133136NoA0M.A0U = str3;
                                                        c133136NoA0M.A00(c53693QXc3.A0b);
                                                        C132756Mc c132756McA0O22 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                        InterfaceC56102Rvs interfaceC56102RvsDFQ22 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                        c53693QXc3.A0d = interfaceC56102RvsDFQ22;
                                                        interfaceC56102RvsDFQ22.AVT(c132756McA0O22);
                                                        ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                    }
                                                    immutableList2 = null;
                                                    str3 = null;
                                                    i6 = -1;
                                                    immutableList = immutableList2;
                                                    bArr = c53693QXc3.A0o;
                                                    if (bArr != null) {
                                                    }
                                                    int i18222 = 0;
                                                    int iA02222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                                    if (!AbstractC116985ea.A05(str6)) {
                                                    }
                                                    str4 = c53693QXc3.A0h;
                                                    if (str4 != null) {
                                                    }
                                                    c133136NoA0M.A0W = Integer.toString(i17);
                                                    c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                    c133136NoA0M.A02(str6);
                                                    c133136NoA0M.A0C = i6;
                                                    c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                    c133136NoA0M.A0K = iA02222;
                                                    c133136NoA0M.A0a = immutableList;
                                                    c133136NoA0M.A0U = str3;
                                                    c133136NoA0M.A00(c53693QXc3.A0b);
                                                    C132756Mc c132756McA0O222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                    InterfaceC56102Rvs interfaceC56102RvsDFQ222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                    c53693QXc3.A0d = interfaceC56102RvsDFQ222;
                                                    interfaceC56102RvsDFQ222.AVT(c132756McA0O222);
                                                    ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                } catch (ArrayIndexOutOfBoundsException unused) {
                                                    throw new C152217Ae(AbstractC93724aA.A00(657), null, 1, true);
                                                }
                                                break;
                                            case 3:
                                                c53693QXc3.A0e = new QRA();
                                                str6 = "audio/true-hd";
                                                immutableListM412of = null;
                                                str3 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i182222 = 0;
                                                int iA022222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA022222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O2222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ2222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ2222;
                                                interfaceC56102RvsDFQ2222.AVT(c132756McA0O2222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 4:
                                                byte[] bArrA00 = C53693QXc.A00(c53693QXc3, str5);
                                                String strA003 = AbstractC93724aA.A00(659);
                                                try {
                                                    if (bArrA00[0] != 2) {
                                                        throw new C152217Ae(strA003, null, 1, true);
                                                    }
                                                    int i22 = 1;
                                                    int i23 = 0;
                                                    while (true) {
                                                        int i24 = bArrA00[i22];
                                                        if ((i24 & 255) != 255) {
                                                            int i25 = i22 + 1;
                                                            int i26 = i23 + (i24 & 255);
                                                            int i27 = 0;
                                                            while (true) {
                                                                int i28 = bArrA00[i25];
                                                                if ((i28 & 255) != 255) {
                                                                    int i29 = i25 + 1;
                                                                    int i30 = i27 + (i28 & 255);
                                                                    if (bArrA00[i29] != 1) {
                                                                        throw new C152217Ae(strA003, null, 1, true);
                                                                    }
                                                                    byte[] bArr5 = new byte[i26];
                                                                    System.arraycopy(bArrA00, i29, bArr5, 0, i26);
                                                                    int i31 = i29 + i26;
                                                                    if (bArrA00[i31] != 3) {
                                                                        throw new C152217Ae(strA003, null, 1, true);
                                                                    }
                                                                    int i32 = i31 + i30;
                                                                    if (bArrA00[i32] != 5) {
                                                                        throw new C152217Ae(strA003, null, 1, true);
                                                                    }
                                                                    int length = bArrA00.length - i32;
                                                                    byte[] bArr6 = new byte[length];
                                                                    System.arraycopy(bArrA00, i32, bArr6, 0, length);
                                                                    ?? A0u = AnonymousClass001.A0u(2);
                                                                    A0u.add(bArr5);
                                                                    A0u.add(bArr6);
                                                                    str6 = "audio/vorbis";
                                                                    str3 = null;
                                                                    iA05 = -1;
                                                                    i6 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                                                                    immutableList = A0u;
                                                                    bArr = c53693QXc3.A0o;
                                                                    if (bArr != null) {
                                                                    }
                                                                    int i1822222 = 0;
                                                                    int iA0222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                                                    if (!AbstractC116985ea.A05(str6)) {
                                                                    }
                                                                    str4 = c53693QXc3.A0h;
                                                                    if (str4 != null) {
                                                                    }
                                                                    c133136NoA0M.A0W = Integer.toString(i17);
                                                                    c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                                    c133136NoA0M.A02(str6);
                                                                    c133136NoA0M.A0C = i6;
                                                                    c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                                    c133136NoA0M.A0K = iA0222222;
                                                                    c133136NoA0M.A0a = immutableList;
                                                                    c133136NoA0M.A0U = str3;
                                                                    c133136NoA0M.A00(c53693QXc3.A0b);
                                                                    C132756Mc c132756McA0O22222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                                    InterfaceC56102Rvs interfaceC56102RvsDFQ22222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                                    c53693QXc3.A0d = interfaceC56102RvsDFQ22222;
                                                                    interfaceC56102RvsDFQ22222.AVT(c132756McA0O22222);
                                                                    ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                                    break;
                                                                } else {
                                                                    i27 += 255;
                                                                    i25++;
                                                                }
                                                            }
                                                        } else {
                                                            i23 += 255;
                                                            i22++;
                                                        }
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused2) {
                                                    throw new C152217Ae(strA003, null, 1, true);
                                                }
                                                break;
                                            case 5:
                                                str6 = "audio/mpeg-L2";
                                                immutableList = null;
                                                str3 = null;
                                                iA05 = -1;
                                                i6 = 4096;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i18222222 = 0;
                                                int iA02222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA02222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ222222;
                                                interfaceC56102RvsDFQ222222.AVT(c132756McA0O222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 6:
                                                str6 = "audio/mpeg";
                                                immutableList = null;
                                                str3 = null;
                                                iA05 = -1;
                                                i6 = 4096;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i182222222 = 0;
                                                int iA022222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA022222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O2222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ2222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ2222222;
                                                interfaceC56102RvsDFQ2222222.AVT(c132756McA0O2222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 7:
                                                char[] cArr2 = C6OJ.A03;
                                                C6OJ c6ojA0P2 = AbstractC50865Og0.A0P(C53693QXc.A00(c53693QXc3, str5));
                                                try {
                                                    c6ojA0P2.A0Y(16);
                                                    long jA0J = c6ojA0P2.A0J();
                                                    if (jA0J == 1482049860) {
                                                        pairA0e = AbstractC36435HSq.A0e("video/divx", null);
                                                    } else if (jA0J == 859189832) {
                                                        pairA0e = AbstractC36435HSq.A0e("video/3gpp", null);
                                                    } else if (jA0J == 826496599) {
                                                        int i33 = c6ojA0P2.A01 + 20;
                                                        byte[] bArr7 = c6ojA0P2.A02;
                                                        while (true) {
                                                            int length2 = bArr7.length;
                                                            if (i33 >= length2 - 4) {
                                                                throw new C152217Ae(AbstractC93724aA.A00(686), null, 1, true);
                                                            }
                                                            if (bArr7[i33] == 0 && bArr7[i33 + 1] == 0 && bArr7[i33 + 2] == 1 && bArr7[i33 + 3] == 15) {
                                                                pairA0e = AbstractC36435HSq.A0e("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr7, i33, length2)));
                                                            } else {
                                                                i33++;
                                                            }
                                                        }
                                                    } else {
                                                        AbstractC116545dq.A04("MatroskaExtractor", AbstractC93724aA.A00(890));
                                                        pairA0e = AbstractC36435HSq.A0e("video/x-unknown", null);
                                                    }
                                                    str6 = (String) pairA0e.first;
                                                    immutableListSingletonList = (List) pairA0e.second;
                                                    str3 = null;
                                                    immutableListM412of = immutableListSingletonList;
                                                    iA05 = -1;
                                                    immutableList2 = immutableListM412of;
                                                    i6 = -1;
                                                    immutableList = immutableList2;
                                                    bArr = c53693QXc3.A0o;
                                                    if (bArr != null) {
                                                    }
                                                    int i1822222222 = 0;
                                                    int iA0222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                                    if (!AbstractC116985ea.A05(str6)) {
                                                    }
                                                    str4 = c53693QXc3.A0h;
                                                    if (str4 != null) {
                                                    }
                                                    c133136NoA0M.A0W = Integer.toString(i17);
                                                    c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                    c133136NoA0M.A02(str6);
                                                    c133136NoA0M.A0C = i6;
                                                    c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                    c133136NoA0M.A0K = iA0222222222;
                                                    c133136NoA0M.A0a = immutableList;
                                                    c133136NoA0M.A0U = str3;
                                                    c133136NoA0M.A00(c53693QXc3.A0b);
                                                    C132756Mc c132756McA0O22222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                    InterfaceC56102Rvs interfaceC56102RvsDFQ22222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                    c53693QXc3.A0d = interfaceC56102RvsDFQ22222222;
                                                    interfaceC56102RvsDFQ22222222.AVT(c132756McA0O22222222);
                                                    ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                    break;
                                                } catch (ArrayIndexOutOfBoundsException unused3) {
                                                    throw new C152217Ae(AbstractC93724aA.A00(656), null, 1, true);
                                                }
                                                break;
                                            case '\b':
                                                byte[] bArr8 = new byte[4];
                                                System.arraycopy(C53693QXc.A00(c53693QXc3, str5), 0, bArr8, 0, 4);
                                                str6 = "application/dvbsubs";
                                                immutableListSingletonList = ImmutableList.m411of((Object) bArr8);
                                                str3 = null;
                                                immutableListM412of = immutableListSingletonList;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i18222222222 = 0;
                                                int iA02222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA02222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ222222222;
                                                interfaceC56102RvsDFQ222222222.AVT(c132756McA0O222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case '\n':
                                                char[] cArr3 = C6OJ.A03;
                                                C53510QKv c53510QKvA00 = C53510QKv.A00(AbstractC50865Og0.A0P(C53693QXc.A00(c53693QXc3, str5)));
                                                ?? r2 = c53510QKvA00.A0B;
                                                c53693QXc3.A0S = c53510QKvA00.A08;
                                                str3 = c53510QKvA00.A0A;
                                                str6 = "video/avc";
                                                immutableList3 = r2;
                                                iA05 = -1;
                                                i6 = -1;
                                                immutableList = immutableList3;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i182222222222 = 0;
                                                int iA022222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA022222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O2222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ2222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ2222222222;
                                                interfaceC56102RvsDFQ2222222222.AVT(c132756McA0O2222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 11:
                                                str3 = null;
                                                str6 = "application/vobsub";
                                                immutableListM412of = ImmutableList.m411of((Object) C53693QXc.A00(c53693QXc3, str5));
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1822222222222 = 0;
                                                int iA0222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA0222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O22222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ22222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ22222222222;
                                                interfaceC56102RvsDFQ22222222222.AVT(c132756McA0O22222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case '\f':
                                                str6 = "audio/vnd.dts.hd";
                                                immutableListM412of = null;
                                                str3 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i18222222222222 = 0;
                                                int iA02222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA02222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ222222222222;
                                                interfaceC56102RvsDFQ222222222222.AVT(c132756McA0O222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case '\r':
                                                ?? SingletonList = Collections.singletonList(C53693QXc.A00(c53693QXc3, str5));
                                                C52564PpX c52564PpXA01 = AbstractC53838Qh3.A01(new C133336Oj(c53693QXc3.A0n), false);
                                                c53693QXc3.A0V = c52564PpXA01.A01;
                                                c53693QXc3.A0G = c52564PpXA01.A00;
                                                str3 = c52564PpXA01.A02;
                                                str6 = "audio/mp4a-latm";
                                                immutableListM412of = SingletonList;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i182222222222222 = 0;
                                                int iA022222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA022222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O2222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ2222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ2222222222222;
                                                interfaceC56102RvsDFQ2222222222222.AVT(c132756McA0O2222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 14:
                                                str6 = "audio/ac3";
                                                immutableListM412of = null;
                                                str3 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1822222222222222 = 0;
                                                int iA0222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA0222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O22222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ22222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ22222222222222;
                                                interfaceC56102RvsDFQ22222222222222.AVT(c132756McA0O22222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 15:
                                            case 21:
                                                str6 = "audio/vnd.dts";
                                                immutableListM412of = null;
                                                str3 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i18222222222222222 = 0;
                                                int iA02222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA02222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ222222222222222;
                                                interfaceC56102RvsDFQ222222222222222.AVT(c132756McA0O222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 16:
                                                byte[] bArr9 = c53693QXc3.A0n;
                                                str6 = "video/av01";
                                                immutableListSingletonList = bArr9 == null ? null : ImmutableList.m411of((Object) bArr9);
                                                str3 = null;
                                                immutableListM412of = immutableListSingletonList;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i182222222222222222 = 0;
                                                int iA022222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA022222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O2222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ2222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ2222222222222222;
                                                interfaceC56102RvsDFQ2222222222222222.AVT(c132756McA0O2222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 17:
                                                str6 = "video/x-vnd.on2.vp8";
                                                immutableListM412of = null;
                                                str3 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1822222222222222222 = 0;
                                                int iA0222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA0222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O22222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ22222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ22222222222222222;
                                                interfaceC56102RvsDFQ22222222222222222.AVT(c132756McA0O22222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 18:
                                                byte[] bArr10 = c53693QXc3.A0n;
                                                str6 = "video/x-vnd.on2.vp9";
                                                immutableListSingletonList = bArr10 == null ? null : ImmutableList.m411of((Object) bArr10);
                                                str3 = null;
                                                immutableListM412of = immutableListSingletonList;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i18222222222222222222 = 0;
                                                int iA02222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA02222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ222222222222222222;
                                                interfaceC56102RvsDFQ222222222222222222.AVT(c132756McA0O222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 19:
                                                str6 = "application/pgs";
                                                immutableListM412of = null;
                                                str3 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i182222222222222222222 = 0;
                                                int iA022222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA022222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O2222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ2222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ2222222222222222222;
                                                interfaceC56102RvsDFQ2222222222222222222.AVT(c132756McA0O2222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 20:
                                                str6 = "video/x-unknown";
                                                immutableListM412of = null;
                                                str3 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1822222222222222222222 = 0;
                                                int iA0222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA0222222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O22222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ22222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ22222222222222222222;
                                                interfaceC56102RvsDFQ22222222222222222222.AVT(c132756McA0O22222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 22:
                                                i7 = c53693QXc3.A0D;
                                                if (i7 == 32) {
                                                    immutableList2 = null;
                                                    str3 = null;
                                                    iA05 = 4;
                                                    i6 = -1;
                                                    immutableList = immutableList2;
                                                    bArr = c53693QXc3.A0o;
                                                    if (bArr != null) {
                                                    }
                                                    int i18222222222222222222222 = 0;
                                                    int iA02222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                                    if (!AbstractC116985ea.A05(str6)) {
                                                    }
                                                    str4 = c53693QXc3.A0h;
                                                    if (str4 != null) {
                                                    }
                                                    c133136NoA0M.A0W = Integer.toString(i17);
                                                    c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                    c133136NoA0M.A02(str6);
                                                    c133136NoA0M.A0C = i6;
                                                    c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                    c133136NoA0M.A0K = iA02222222222222222222222;
                                                    c133136NoA0M.A0a = immutableList;
                                                    c133136NoA0M.A0U = str3;
                                                    c133136NoA0M.A00(c53693QXc3.A0b);
                                                    C132756Mc c132756McA0O222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                    InterfaceC56102Rvs interfaceC56102RvsDFQ222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                    c53693QXc3.A0d = interfaceC56102RvsDFQ222222222222222222222;
                                                    interfaceC56102RvsDFQ222222222222222222222.AVT(c132756McA0O222222222222222222222);
                                                    ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                    break;
                                                } else {
                                                    sbA0k2 = AnonymousClass001.A0k();
                                                    i8 = 899;
                                                    sbA0k2.append(AbstractC93724aA.A00(i8));
                                                    sbA0k2.append(i7);
                                                    AbstractC116545dq.A04("MatroskaExtractor", C18P.A0n(strA00, strA002, sbA0k2));
                                                    immutableListM412of = null;
                                                    str3 = null;
                                                    str6 = strA002;
                                                    iA05 = -1;
                                                    immutableList2 = immutableListM412of;
                                                    i6 = -1;
                                                    immutableList = immutableList2;
                                                    bArr = c53693QXc3.A0o;
                                                    if (bArr != null) {
                                                    }
                                                    int i182222222222222222222222 = 0;
                                                    int iA022222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                                    if (!AbstractC116985ea.A05(str6)) {
                                                    }
                                                    str4 = c53693QXc3.A0h;
                                                    if (str4 != null) {
                                                    }
                                                    c133136NoA0M.A0W = Integer.toString(i17);
                                                    c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                    c133136NoA0M.A02(str6);
                                                    c133136NoA0M.A0C = i6;
                                                    c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                    c133136NoA0M.A0K = iA022222222222222222222222;
                                                    c133136NoA0M.A0a = immutableList;
                                                    c133136NoA0M.A0U = str3;
                                                    c133136NoA0M.A00(c53693QXc3.A0b);
                                                    C132756Mc c132756McA0O2222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                    InterfaceC56102Rvs interfaceC56102RvsDFQ2222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                    c53693QXc3.A0d = interfaceC56102RvsDFQ2222222222222222222222;
                                                    interfaceC56102RvsDFQ2222222222222222222222.AVT(c132756McA0O2222222222222222222222);
                                                    ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                }
                                                break;
                                            case 23:
                                                i7 = c53693QXc3.A0D;
                                                if (i7 == 8) {
                                                    immutableList2 = null;
                                                    str3 = null;
                                                    iA05 = 3;
                                                } else if (i7 == 16) {
                                                    immutableList2 = null;
                                                    str3 = null;
                                                    iA05 = 268435456;
                                                } else if (i7 == 24) {
                                                    immutableList2 = null;
                                                    str3 = null;
                                                    iA05 = 1342177280;
                                                } else if (i7 == 32) {
                                                    immutableList2 = null;
                                                    str3 = null;
                                                    iA05 = 1610612736;
                                                } else {
                                                    sbA0k2 = AnonymousClass001.A0k();
                                                    i8 = 898;
                                                    sbA0k2.append(AbstractC93724aA.A00(i8));
                                                    sbA0k2.append(i7);
                                                    AbstractC116545dq.A04("MatroskaExtractor", C18P.A0n(strA00, strA002, sbA0k2));
                                                    immutableListM412of = null;
                                                    str3 = null;
                                                    str6 = strA002;
                                                    iA05 = -1;
                                                    immutableList2 = immutableListM412of;
                                                }
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1822222222222222222222222 = 0;
                                                int iA0222222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA0222222222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O22222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ22222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ22222222222222222222222;
                                                interfaceC56102RvsDFQ22222222222222222222222.AVT(c132756McA0O22222222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 24:
                                                iA05 = Util.A05(ByteOrder.LITTLE_ENDIAN, c53693QXc3.A0D);
                                                if (iA05 == 0) {
                                                    sbA0k2 = AnonymousClass001.A0k();
                                                    i5 = 900;
                                                    sbA0k2.append(AbstractC93724aA.A00(i5));
                                                    i7 = c53693QXc3.A0D;
                                                    sbA0k2.append(i7);
                                                    AbstractC116545dq.A04("MatroskaExtractor", C18P.A0n(strA00, strA002, sbA0k2));
                                                    immutableListM412of = null;
                                                    str3 = null;
                                                    str6 = strA002;
                                                    iA05 = -1;
                                                    immutableList2 = immutableListM412of;
                                                    i6 = -1;
                                                    immutableList = immutableList2;
                                                    bArr = c53693QXc3.A0o;
                                                    if (bArr != null) {
                                                    }
                                                    int i18222222222222222222222222 = 0;
                                                    int iA02222222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                                    if (!AbstractC116985ea.A05(str6)) {
                                                    }
                                                    str4 = c53693QXc3.A0h;
                                                    if (str4 != null) {
                                                    }
                                                    c133136NoA0M.A0W = Integer.toString(i17);
                                                    c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                    c133136NoA0M.A02(str6);
                                                    c133136NoA0M.A0C = i6;
                                                    c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                    c133136NoA0M.A0K = iA02222222222222222222222222;
                                                    c133136NoA0M.A0a = immutableList;
                                                    c133136NoA0M.A0U = str3;
                                                    c133136NoA0M.A00(c53693QXc3.A0b);
                                                    C132756Mc c132756McA0O222222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                    InterfaceC56102Rvs interfaceC56102RvsDFQ222222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                    c53693QXc3.A0d = interfaceC56102RvsDFQ222222222222222222222222;
                                                    interfaceC56102RvsDFQ222222222222222222222222.AVT(c132756McA0O222222222222222222222222);
                                                    ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                    break;
                                                }
                                                immutableList2 = null;
                                                str3 = null;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i182222222222222222222222222 = 0;
                                                int iA022222222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA022222222222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O2222222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ2222222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ2222222222222222222222222;
                                                interfaceC56102RvsDFQ2222222222222222222222222.AVT(c132756McA0O2222222222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 25:
                                            case 26:
                                                str3 = null;
                                                str6 = "text/x-ssa";
                                                immutableListM412of = ImmutableList.m412of((Object) A0x, (Object) C53693QXc.A00(c53693QXc3, str5));
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1822222222222222222222222222 = 0;
                                                int iA0222222222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA0222222222222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O22222222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ22222222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ22222222222222222222222222;
                                                interfaceC56102RvsDFQ22222222222222222222222222.AVT(c132756McA0O22222222222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 27:
                                                char[] cArr4 = C6OJ.A03;
                                                QL2 ql2A00 = QL2.A00(AbstractC50865Og0.A0P(C53693QXc.A00(c53693QXc3, str5)), null, false);
                                                ?? r22 = ql2A00.A0E;
                                                c53693QXc3.A0S = ql2A00.A0A;
                                                str3 = ql2A00.A0D;
                                                str6 = "video/hevc";
                                                immutableList3 = r22;
                                                iA05 = -1;
                                                i6 = -1;
                                                immutableList = immutableList3;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i18222222222222222222222222222 = 0;
                                                int iA02222222222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA02222222222222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O222222222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ222222222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ222222222222222222222222222;
                                                interfaceC56102RvsDFQ222222222222222222222222222.AVT(c132756McA0O222222222222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 28:
                                                immutableListM412of = null;
                                                str3 = null;
                                                str6 = "text/vtt";
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i182222222222222222222222222222 = 0;
                                                int iA022222222222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA022222222222222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O2222222222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ2222222222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ2222222222222222222222222222;
                                                interfaceC56102RvsDFQ2222222222222222222222222222.AVT(c132756McA0O2222222222222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 29:
                                                str6 = "application/x-subrip";
                                                immutableListM412of = null;
                                                str3 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1822222222222222222222222222222 = 0;
                                                int iA0222222222222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA0222222222222222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O22222222222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ22222222222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ22222222222222222222222222222;
                                                interfaceC56102RvsDFQ22222222222222222222222222222.AVT(c132756McA0O22222222222222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 30:
                                                str6 = "video/mpeg2";
                                                immutableListM412of = null;
                                                str3 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i18222222222222222222222222222222 = 0;
                                                int iA02222222222222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA02222222222222222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O222222222222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ222222222222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ222222222222222222222222222222;
                                                interfaceC56102RvsDFQ222222222222222222222222222222.AVT(c132756McA0O222222222222222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case 31:
                                                str6 = "audio/eac3";
                                                immutableListM412of = null;
                                                str3 = null;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i182222222222222222222222222222222 = 0;
                                                int iA022222222222222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA022222222222222222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O2222222222222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ2222222222222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ2222222222222222222222222222222;
                                                interfaceC56102RvsDFQ2222222222222222222222222222222.AVT(c132756McA0O2222222222222222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case ' ':
                                                str6 = "audio/flac";
                                                immutableListSingletonList = Collections.singletonList(C53693QXc.A00(c53693QXc3, str5));
                                                str3 = null;
                                                immutableListM412of = immutableListSingletonList;
                                                iA05 = -1;
                                                immutableList2 = immutableListM412of;
                                                i6 = -1;
                                                immutableList = immutableList2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i1822222222222222222222222222222222 = 0;
                                                int iA0222222222222222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA0222222222222222222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O22222222222222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ22222222222222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ22222222222222222222222222222222;
                                                interfaceC56102RvsDFQ22222222222222222222222222222222.AVT(c132756McA0O22222222222222222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                                ?? A0u2 = AnonymousClass001.A0u(3);
                                                A0u2.add(C53693QXc.A00(c53693QXc3, str5));
                                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                                ByteBuffer byteBufferOrder2 = byteBufferAllocate.order(byteOrder);
                                                byteBufferOrder2.putLong(c53693QXc3.A0Z);
                                                A0u2.add(byteBufferOrder2.array());
                                                ByteBuffer byteBufferOrder3 = ByteBuffer.allocate(8).order(byteOrder);
                                                byteBufferOrder3.putLong(c53693QXc3.A0a);
                                                A0u2.add(byteBufferOrder3.array());
                                                str6 = "audio/opus";
                                                str3 = null;
                                                iA05 = -1;
                                                i6 = 5760;
                                                immutableList = A0u2;
                                                bArr = c53693QXc3.A0o;
                                                if (bArr != null) {
                                                }
                                                int i18222222222222222222222222222222222 = 0;
                                                int iA02222222222222222222222222222222222 = (c53693QXc3.A0i ? 1 : 0) | AbstractC36437HSs.A02(c53693QXc3.A0j ? 1 : 0);
                                                c133136NoA0M = AbstractC50863Ofy.A0M();
                                                if (!AbstractC116985ea.A05(str6)) {
                                                }
                                                str4 = c53693QXc3.A0h;
                                                if (str4 != null) {
                                                }
                                                c133136NoA0M.A0W = Integer.toString(i17);
                                                c133136NoA0M.A01(!c53693QXc3.A0m ? "video/webm" : "video/x-matroska");
                                                c133136NoA0M.A02(str6);
                                                c133136NoA0M.A0C = i6;
                                                c133136NoA0M.A0Y = c53693QXc3.A0g;
                                                c133136NoA0M.A0K = iA02222222222222222222222222222222222;
                                                c133136NoA0M.A0a = immutableList;
                                                c133136NoA0M.A0U = str3;
                                                c133136NoA0M.A00(c53693QXc3.A0b);
                                                C132756Mc c132756McA0O222222222222222222222222222222222 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                InterfaceC56102Rvs interfaceC56102RvsDFQ222222222222222222222222222222222 = interfaceC56085Rva2.DFQ(c53693QXc3.A0T, i9);
                                                c53693QXc3.A0d = interfaceC56102RvsDFQ222222222222222222222222222222222;
                                                interfaceC56102RvsDFQ222222222222222222222222222222222.AVT(c132756McA0O222222222222222222222222222222222);
                                                ri52.A0f.put(c53693QXc3.A0T, c53693QXc3);
                                                break;
                                            default:
                                                throw new C152217Ae(AbstractC93724aA.A00(892), null, 1, true);
                                        }
                                    }
                                    ri52.A0S = null;
                                    break;
                                case -2095575984:
                                    str2 = "V_MPEG4/ISO/SP";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case -1985379776:
                                    str2 = "A_MS/ACM";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case -1784763192:
                                    str2 = "A_TRUEHD";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case -1730367663:
                                    str2 = "A_VORBIS";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case -1482641358:
                                    str2 = "A_MPEG/L2";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case -1482641357:
                                    str2 = "A_MPEG/L3";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case -1373388978:
                                    str2 = "V_MS/VFW/FOURCC";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case -933872740:
                                    str2 = "S_DVBSUB";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case -538363189:
                                    str2 = "V_MPEG4/ISO/ASP";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case -538363109:
                                    str2 = "V_MPEG4/ISO/AVC";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case -425012669:
                                    str2 = "S_VOBSUB";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case -356037306:
                                    str2 = "A_DTS/LOSSLESS";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 62923557:
                                    str2 = "A_AAC";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 62923603:
                                    str2 = "A_AC3";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 62927045:
                                    str2 = "A_DTS";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 82318131:
                                    str2 = "V_AV1";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 82338133:
                                    str2 = "V_VP8";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 82338134:
                                    str2 = "V_VP9";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 99146302:
                                    str2 = "S_HDMV/PGS";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 444813526:
                                    str2 = "V_THEORA";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 542569478:
                                    str2 = "A_DTS/EXPRESS";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 635596514:
                                    str2 = "A_PCM/FLOAT/IEEE";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 725948237:
                                    str2 = "A_PCM/INT/BIG";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 725957860:
                                    str2 = "A_PCM/INT/LIT";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 738597099:
                                    str2 = "S_TEXT/ASS";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 738614379:
                                    str2 = "S_TEXT/SSA";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 855502857:
                                    str2 = "V_MPEGH/ISO/HEVC";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 1045209816:
                                    str2 = "S_TEXT/WEBVTT";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 1422270023:
                                    str2 = "S_TEXT/UTF8";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 1809237540:
                                    str2 = "V_MPEG2";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 1950749482:
                                    str2 = "A_EAC3";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 1950789798:
                                    str2 = "A_FLAC";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                case 1951062397:
                                    str2 = "A_OPUS";
                                    if (str5.equals(str2)) {
                                    }
                                    ri52.A0S = null;
                                    break;
                                default:
                                    ri52.A0S = null;
                                    break;
                            }
                        } else {
                            if (i16 == 19899) {
                                int i34 = ri52.A0C;
                                if (i34 != -1) {
                                    long j7 = ri52.A0K;
                                    if (j7 != -1) {
                                        if (i34 == 475249515) {
                                            ri52.A0H = j7;
                                        }
                                    }
                                }
                                i4 = 775;
                                throw new C152217Ae(AbstractC93724aA.A00(i4), null, 1, true);
                            }
                            if (i16 == 25152) {
                                C53693QXc c53693QXcA02 = A02(ri52, i16);
                                if (c53693QXcA02.A0l) {
                                    C52826Pu5 c52826Pu5 = c53693QXcA02.A0c;
                                    if (c52826Pu5 == null) {
                                        i4 = 653;
                                        throw new C152217Ae(AbstractC93724aA.A00(i4), null, 1, true);
                                    }
                                    c53693QXcA02.A0b = new DrmInitData(new DrmInitData.SchemeData(null, "video/webm", AbstractC51151Ol2.A03, c52826Pu5.A03));
                                }
                            } else if (i16 == 28032) {
                                C53693QXc c53693QXcA022 = A02(ri52, i16);
                                if (c53693QXcA022.A0l && c53693QXcA022.A0q != null) {
                                    i4 = 622;
                                    throw new C152217Ae(AbstractC93724aA.A00(i4), null, 1, true);
                                }
                            } else if (i16 == 357149030) {
                                if (ri52.A0O == -9223372036854775807L) {
                                    ri52.A0O = 1000000L;
                                }
                                long j8 = ri52.A0I;
                                if (j8 != -9223372036854775807L) {
                                    ri52.A0J = A01(ri52, j8);
                                }
                            } else if (i16 == 374648427) {
                                if (ri52.A0f.size() == 0) {
                                    i4 = 805;
                                    throw new C152217Ae(AbstractC93724aA.A00(i4), null, 1, true);
                                }
                                interfaceC56085Rva2.ARX();
                            } else if (i16 == 475249515) {
                                if (!ri52.A0b) {
                                    C53588QQb c53588QQb = ri52.A0Q;
                                    C53588QQb c53588QQb2 = ri52.A0P;
                                    if (ri52.A0M == -1 || ri52.A0J == -9223372036854775807L || c53588QQb == null || (i11 = c53588QQb.A00) == 0 || c53588QQb2 == null || c53588QQb2.A00 != i11) {
                                        ris = new RIS(ri52.A0J);
                                    } else {
                                        int[] iArrCopyOf = new int[i11];
                                        long[] jArrCopyOf = new long[i11];
                                        long[] jArrCopyOf2 = new long[i11];
                                        long[] jArrCopyOf3 = new long[i11];
                                        int i35 = 0;
                                        for (int i36 = 0; i36 < i11; i36++) {
                                            jArrCopyOf3[i36] = c53588QQb.A00(i36);
                                            jArrCopyOf[i36] = ri52.A0M + c53588QQb2.A00(i36);
                                        }
                                        while (true) {
                                            int i37 = i11 - 1;
                                            if (i35 < i37) {
                                                int i38 = i35 + 1;
                                                iArrCopyOf[i35] = (int) (jArrCopyOf[i38] - jArrCopyOf[i35]);
                                                jArrCopyOf2[i35] = jArrCopyOf3[i38] - jArrCopyOf3[i35];
                                                i35 = i38;
                                            } else {
                                                while (i37 > 0 && jArrCopyOf3[i37] > ri52.A0J) {
                                                    i37--;
                                                }
                                                iArrCopyOf[i37] = (int) ((ri52.A0M + ri52.A0N) - jArrCopyOf[i37]);
                                                jArrCopyOf2[i37] = ri52.A0J - jArrCopyOf3[i37];
                                                if (i37 < i37) {
                                                    AbstractC116545dq.A04("MatroskaExtractor", AbstractC93724aA.A00(644));
                                                    int i39 = i37 + 1;
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i39);
                                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i39);
                                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i39);
                                                    jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i39);
                                                }
                                                ris = new RIR(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                                            }
                                        }
                                    }
                                    interfaceC56085Rva2.CuW(ris);
                                    ri52.A0b = true;
                                }
                                ri52.A0Q = null;
                                ri52.A0P = null;
                            }
                        }
                    } else if (ri52.A05 == 2) {
                        C53693QXc c53693QXc4 = (C53693QXc) ri52.A0f.get(ri52.A06);
                        AbstractC116205dI.A01(c53693QXc4.A0d);
                        if (ri52.A0E > 0 && "A_OPUS".equals(c53693QXc4.A0f)) {
                            C6OJ c6oj = ri52.A0k;
                            ByteBuffer byteBufferOrder4 = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferOrder4.putLong(ri52.A0E);
                            byte[] bArrArray = byteBufferOrder4.array();
                            c6oj.A0Z(bArrArray, bArrArray.length);
                        }
                        int i40 = 0;
                        for (int i41 = 0; i41 < ri52.A03; i41++) {
                            i40 += ri52.A0c[i41];
                        }
                        for (int i42 = 0; i42 < ri52.A03; i42++) {
                            long j9 = ((c53693QXc4.A0K * i42) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) + ri52.A0F;
                            int i43 = ri52.A02;
                            if (i42 == 0 && !ri52.A0T) {
                                i43 |= 1;
                            }
                            int i44 = ri52.A0c[i42];
                            i40 -= i44;
                            A04(c53693QXc4, ri52, i43, i44, i40, j9);
                        }
                        ri52.A05 = 0;
                    }
                }
            }
            long j10 = qKd.A02;
            if (j10 > 2147483647L) {
                sbA0k = AnonymousClass001.A0k();
                int i45 = 854;
                sbA0k.append(AbstractC93724aA.A00(i45));
                sbA0k.append(j10);
                throw C152217Ae.A00(sbA0k.toString());
            }
            int i46 = (int) j10;
            if (i46 == 0) {
                str = "";
            } else {
                byte[] bArr11 = new byte[i46];
                interfaceC56108Rw8.readFully(bArr11, 0, i46);
                while (i46 > 0) {
                    int i47 = i46 - 1;
                    if (bArr11[i47] == 0) {
                        i46 = i47;
                    } else {
                        str = new String(bArr11, 0, i46);
                    }
                }
                str = new String(bArr11, 0, i46);
            }
            RI5 ri53 = c53418QGj.A00;
            if (i == 134) {
                A02(ri53, 134).A0f = str;
            } else if (i == 17026) {
                if (!"webm".equals(str) && !"matroska".equals(str)) {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("DocType ");
                    sbA0k.append(str);
                    sbA0k.append(" not supported");
                    throw C152217Ae.A00(sbA0k.toString());
                }
                ri53.A0U = AbstractC57752iI.A00(str, "webm");
            } else if (i == 21358) {
                A02(ri53, 21358).A0h = str;
            } else if (i == 2274716) {
                A02(ri53, 2274716).A0g = str;
            }
            qKd.A01 = 0;
            long jB6d2 = interfaceC56108Rw8.B6d();
            if (this.A0Z) {
                this.A0L = jB6d2;
                c53417QGi.A00 = this.A0H;
                this.A0Z = false;
                return 1;
            }
            if (this.A0b) {
                long j11 = this.A0L;
                if (j11 != -1) {
                    c53417QGi.A00 = j11;
                    this.A0L = -1L;
                    return 1;
                }
            }
        }
        return 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        this.A0G = -9223372036854775807L;
        int i = 0;
        this.A05 = 0;
        QKd qKd = this.A0s;
        qKd.A01 = 0;
        qKd.A05.clear();
        C53701QYc c53701QYc = qKd.A04;
        c53701QYc.A01 = 0;
        c53701QYc.A00 = 0;
        C53701QYc c53701QYc2 = this.A0l;
        c53701QYc2.A01 = 0;
        c53701QYc2.A00 = 0;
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
            QRA qra = ((C53693QXc) sparseArray.valueAt(i)).A0e;
            if (qra != null) {
                qra.A01 = false;
                qra.A00 = 0;
            }
            i++;
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public final boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        C6OJ c6ojA0R = AbstractC50863Ofy.A0R(8);
        long length = interfaceC56108Rw8.getLength();
        long j = OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
        if (length != -1 && length <= OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) {
            j = length;
        }
        int i = (int) j;
        interfaceC56108Rw8.Cgq(c6ojA0R.A02, 0, 4);
        long jA0L = c6ojA0R.A0L();
        int i2 = 4;
        while (true) {
            if (jA0L != 440786851) {
                i2++;
                if (i2 == i) {
                    break;
                }
                InterfaceC56108Rw8.A01(c6ojA0R, interfaceC56108Rw8, 1);
                jA0L = ((jA0L << 8) & (-256)) | (c6ojA0R.A02[0] & 255);
            } else {
                int i3 = 0;
                interfaceC56108Rw8.Cgq(c6ojA0R.A02, 0, 1);
                byte[] bArr = c6ojA0R.A02;
                int i4 = bArr[0] & 255;
                if (i4 != 0) {
                    int i5 = 128;
                    int i6 = 0;
                    while ((i4 & i5) == 0) {
                        i5 >>= 1;
                        i6++;
                    }
                    int i7 = i4 & (i5 ^ (-1));
                    interfaceC56108Rw8.Cgq(bArr, 1, i6);
                    while (i3 < i6) {
                        i3++;
                        i7 = (c6ojA0R.A02[i3] & 255) + (i7 << 8);
                    }
                    int i8 = i2 + i6 + 1;
                    long j2 = i7;
                    long j3 = i8;
                    if (j2 == Long.MIN_VALUE || (length != -1 && j3 + j2 >= length)) {
                        return false;
                    }
                    while (true) {
                        long j4 = i8;
                        long j5 = j3 + j2;
                        if (j4 < j5) {
                            int i9 = 0;
                            interfaceC56108Rw8.Cgq(c6ojA0R.A02, 0, 1);
                            byte[] bArr2 = c6ojA0R.A02;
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
                            interfaceC56108Rw8.Cgq(bArr2, 1, i12);
                            while (i9 < i12) {
                                i9++;
                                i13 = (c6ojA0R.A02[i9] & 255) + (i13 << 8);
                            }
                            int i14 = i8 + i12 + 1;
                            if (i13 == Long.MIN_VALUE) {
                                break;
                            }
                            int i15 = 0;
                            interfaceC56108Rw8.Cgq(c6ojA0R.A02, 0, 1);
                            byte[] bArr3 = c6ojA0R.A02;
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
                            interfaceC56108Rw8.Cgq(bArr3, 1, i18);
                            while (i15 < i18) {
                                i15++;
                                i19 = (c6ojA0R.A02[i15] & 255) + (i19 << 8);
                            }
                            i8 = i14 + i18 + 1;
                            long j6 = i19;
                            if (j6 < 0 || j6 > 2147483647L) {
                                break;
                            }
                            if (j6 != 0) {
                                int i20 = (int) j6;
                                interfaceC56108Rw8.A81(i20);
                                i8 += i20;
                            }
                        } else if (j4 == j5) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC55963RtL
    public final void release() {
    }

    public RI5(QKd qKd, InterfaceC56086Rvb interfaceC56086Rvb, int i) {
        this.A0M = -1L;
        this.A0O = -9223372036854775807L;
        this.A0I = -9223372036854775807L;
        this.A0J = -9223372036854775807L;
        this.A0H = -1L;
        this.A0L = -1L;
        this.A0G = -9223372036854775807L;
        this.A0s = qKd;
        qKd.A03 = new C53418QGj(this);
        this.A0t = interfaceC56086Rvb;
        this.A0m = AnonymousClass001.A1O(i & 1);
        this.A0u = (i & 2) == 0;
        this.A0l = new C53701QYc();
        this.A0f = AbstractC36435HSq.A0f();
        this.A0h = AbstractC50863Ofy.A0R(4);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(-1);
        this.A0r = AbstractC50865Og0.A0P(byteBufferAllocate.array());
        this.A0i = AbstractC50863Ofy.A0R(4);
        this.A0q = AbstractC50865Og0.A0P(AbstractC54069Qnd.A01);
        this.A0p = AbstractC50863Ofy.A0R(4);
        this.A0g = AbstractC50863Ofy.A0Q();
        this.A0j = AbstractC50863Ofy.A0Q();
        this.A0n = AbstractC50863Ofy.A0R(8);
        this.A0o = AbstractC50863Ofy.A0Q();
        this.A0k = AbstractC50863Ofy.A0Q();
        this.A0c = new int[1];
    }

    public RI5(InterfaceC56086Rvb interfaceC56086Rvb, int i) {
        this(new QKd(), interfaceC56086Rvb, i);
    }

    public RI5(InterfaceC56086Rvb interfaceC56086Rvb) {
        this(new QKd(), interfaceC56086Rvb, 0);
    }

    @Deprecated
    public RI5() {
        this(new QKd(), InterfaceC56086Rvb.A00, 2);
    }
}

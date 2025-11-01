package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R0q implements InterfaceC165197nW {
    public byte A00;
    public byte A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public C6OJ A0D;
    public C53724QZl A0E;
    public C51493OuE A0F;
    public ArrayList A0G;
    public List A0H;
    public List A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public final ArrayDeque A0M = AbstractC50863Ofy.A11();
    public final ArrayDeque A0N;
    public final ArrayDeque A0O;
    public static final int[] A0R = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] A0Q = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] A0V = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] A0P = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 105, 106, 107, MinidumpReader.MODULE_FULL_SIZE, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, 121, 122, 231, 247, 209, 241, 9632};
    public static final int[] A0S = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    public static final int[] A0T = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    public static final int[] A0U = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] A0W = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    public R0q() {
        int i = 0;
        int i2 = 0;
        do {
            this.A0M.add(new C51493OuE(1));
            i2++;
        } while (i2 < 10);
        this.A0N = AbstractC50863Ofy.A11();
        do {
            ArrayDeque arrayDeque = this.A0N;
            C54248Qz0 c54248Qz0 = new C54248Qz0(this);
            C51495OuG c51495OuG = new C51495OuG();
            c51495OuG.A00 = c54248Qz0;
            arrayDeque.add(c51495OuG);
            i++;
        } while (i < 2);
        this.A0O = AbstractC50863Ofy.A11();
        this.A09 = -9223372036854775807L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private ArrayList A00() {
        ArrayList arrayList = this.A0G;
        int size = arrayList.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            C53730QZt c53730QZtA01 = ((C53724QZl) arrayList.get(i)).A01(Integer.MIN_VALUE);
            arrayListA0u.add(c53730QZtA01);
            if (c53730QZtA01 != null) {
                iMin = Math.min(iMin, c53730QZtA01.A08);
            }
        }
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(size);
        for (int i2 = 0; i2 < size; i2++) {
            C53730QZt c53730QZtA012 = (C53730QZt) arrayListA0u.get(i2);
            if (c53730QZtA012 != null) {
                if (c53730QZtA012.A08 != iMin) {
                    c53730QZtA012 = ((C53724QZl) arrayList.get(i2)).A01(iMin);
                    AbstractC116205dI.A01(c53730QZtA012);
                }
                arrayListA0u2.add(c53730QZtA012);
            }
        }
        return arrayListA0u2;
    }

    public static void A01(R0q r0q) {
        C53724QZl c53724QZl = r0q.A0E;
        c53724QZl.A00 = r0q.A02;
        c53724QZl.A06.clear();
        c53724QZl.A07.clear();
        c53724QZl.A05.setLength(0);
        c53724QZl.A03 = 15;
        c53724QZl.A02 = 0;
        c53724QZl.A04 = 0;
        ArrayList arrayList = r0q.A0G;
        arrayList.clear();
        arrayList.add(r0q.A0E);
    }

    public static void A02(R0q r0q, int i) {
        int i2 = r0q.A02;
        if (i2 == i) {
            return;
        }
        r0q.A02 = i;
        if (i != 3) {
            A01(r0q);
            if (i2 == 3 || i == 1 || i == 0) {
                r0q.A0H = Collections.emptyList();
                return;
            }
            return;
        }
        int i3 = 0;
        while (true) {
            ArrayList arrayList = r0q.A0G;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((C53724QZl) arrayList.get(i3)).A00 = 3;
            i3++;
        }
    }

    @Override // p000X.InterfaceC164667mZ
    public /* bridge */ /* synthetic */ Object ANj() {
        AbstractC116205dI.A06(AnonymousClass001.A1T(this.A0F));
        ArrayDeque arrayDeque = this.A0M;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        C51493OuE c51493OuE = (C51493OuE) arrayDeque.pollFirst();
        this.A0F = c51493OuE;
        return c51493OuE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019e A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x010d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0107 A[PHI: r6
      0x0107: PHI (r6v14 boolean) = (r6v3 boolean), (r6v2 boolean), (r6v2 boolean) binds: [B:106:0x019e, B:104:0x0199, B:64:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018e  */
    @Override // p000X.InterfaceC164667mZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object ANp() {
        C6KI c6ki;
        AbstractC50902Ogg abstractC50902Ogg;
        int i;
        C53724QZl c53724QZl;
        char c;
        StringBuilder sb;
        AbstractC51497OuI abstractC51497OuI;
        ArrayDeque arrayDeque = this.A0N;
        if (!arrayDeque.isEmpty()) {
            while (true) {
                ArrayDeque arrayDeque2 = this.A0O;
                if (!arrayDeque2.isEmpty() && ((C6KI) arrayDeque2.peek()).A00 <= this.A0A) {
                    c6ki = (C6KI) arrayDeque2.poll();
                    if (c6ki.A00(4)) {
                        AbstractC50902Ogg abstractC50902Ogg2 = (AbstractC50902Ogg) arrayDeque.pollFirst();
                        abstractC50902Ogg2.A00 |= 4;
                        abstractC50902Ogg = abstractC50902Ogg2;
                    } else {
                        ByteBuffer byteBuffer = c6ki.A01;
                        AbstractC116205dI.A01(byteBuffer);
                        C6OJ c6oj = this.A0D;
                        c6oj.A0Z(byteBuffer.array(), byteBuffer.limit());
                        boolean z = false;
                        while (true) {
                            int iA05 = c6oj.A05();
                            int i2 = this.A05;
                            if (iA05 >= i2) {
                                int iA0B = i2 == 2 ? -4 : c6oj.A0B();
                                int iA0B2 = c6oj.A0B();
                                int iA0B3 = c6oj.A0B();
                                if ((iA0B & 2) == 0 && (iA0B & 1) == this.A07) {
                                    byte b = (byte) (iA0B2 & StringTreeSet.OFFSET_BASE_ENCODING);
                                    byte b2 = (byte) (iA0B3 & StringTreeSet.OFFSET_BASE_ENCODING);
                                    if (b != 0 || b2 != 0) {
                                        boolean z2 = this.A0J;
                                        if ((iA0B & 4) == 4) {
                                            boolean[] zArr = A0W;
                                            if (zArr[iA0B2]) {
                                                boolean z3 = zArr[iA0B3];
                                                this.A0J = z3;
                                                boolean z4 = false;
                                                if (!z3 || (b & 240) != 16) {
                                                    this.A0L = false;
                                                    if (z3) {
                                                        if (1 <= b || b > 15) {
                                                            if ((b & 246) == 20) {
                                                                if (b2 != 32 && b2 != 47) {
                                                                    switch (b2) {
                                                                        default:
                                                                            switch (b2) {
                                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                                                                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                                                                    this.A0K = z4;
                                                                                    break;
                                                                            }
                                                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                                                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                                                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                                                            break;
                                                                    }
                                                                } else {
                                                                    z4 = true;
                                                                    this.A0K = z4;
                                                                }
                                                            }
                                                            if (this.A0K) {
                                                                int i3 = b & 224;
                                                                if (i3 == 0) {
                                                                    this.A04 = (b >> 3) & 1;
                                                                }
                                                                if (this.A04 == this.A06) {
                                                                    if (i3 == 0) {
                                                                        int i4 = b & 247;
                                                                        if (i4 == 17 && (b2 & 240) == 48) {
                                                                            c53724QZl = this.A0E;
                                                                            c = (char) A0S[b2 & 15];
                                                                        } else {
                                                                            int i5 = b & 246;
                                                                            if (i5 == 18 && (b2 & 224) == 32) {
                                                                                this.A0E.A02();
                                                                                c53724QZl = this.A0E;
                                                                                c = (char) ((b & 1) == 0 ? A0T : A0U)[b2 & 31];
                                                                            } else {
                                                                                if (i4 == 17 && (b2 & 240) == 32) {
                                                                                    C53724QZl c53724QZl2 = this.A0E;
                                                                                    StringBuilder sb2 = c53724QZl2.A05;
                                                                                    if (sb2.length() < 32) {
                                                                                        sb2.append(' ');
                                                                                    }
                                                                                    boolean zA1P = AnonymousClass001.A1P(b2 & 1, 1);
                                                                                    List list = c53724QZl2.A06;
                                                                                    int length = sb2.length();
                                                                                    C52520Pon c52520Pon = new C52520Pon();
                                                                                    c52520Pon.A01 = (b2 >> 1) & 7;
                                                                                    c52520Pon.A02 = zA1P;
                                                                                    c52520Pon.A00 = length;
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    list.add(c52520Pon);
                                                                                } else if ((b & 240) == 16 && (b2 & 192) == 64) {
                                                                                    int i6 = A0R[b & 7];
                                                                                    if ((b2 & 32) != 0) {
                                                                                        i6++;
                                                                                    }
                                                                                    C53724QZl c53724QZl3 = this.A0E;
                                                                                    if (i6 != c53724QZl3.A03) {
                                                                                        if (this.A02 != 1 && (!c53724QZl3.A06.isEmpty() || !c53724QZl3.A07.isEmpty() || c53724QZl3.A05.length() != 0)) {
                                                                                            C53724QZl c53724QZl4 = new C53724QZl(this.A02, this.A03);
                                                                                            this.A0E = c53724QZl4;
                                                                                            this.A0G.add(c53724QZl4);
                                                                                        }
                                                                                        c53724QZl3 = this.A0E;
                                                                                        c53724QZl3.A03 = i6;
                                                                                    }
                                                                                    boolean zA1P2 = AnonymousClass001.A1P(b2 & 16, 16);
                                                                                    boolean z5 = (b2 & 1) == 1;
                                                                                    int i7 = (b2 >> 1) & 7;
                                                                                    int i8 = i7;
                                                                                    if (zA1P2) {
                                                                                        i8 = 8;
                                                                                    }
                                                                                    List list2 = c53724QZl3.A06;
                                                                                    int length2 = c53724QZl3.A05.length();
                                                                                    C52520Pon c52520Pon2 = new C52520Pon();
                                                                                    c52520Pon2.A01 = i8;
                                                                                    c52520Pon2.A02 = z5;
                                                                                    c52520Pon2.A00 = length2;
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    list2.add(c52520Pon2);
                                                                                    if (zA1P2) {
                                                                                        this.A0E.A02 = A0Q[i7];
                                                                                    }
                                                                                } else if (i4 == 23 && b2 >= 33 && b2 <= 35) {
                                                                                    this.A0E.A04 = b2 - 32;
                                                                                } else if (i5 == 20 && (b2 & 240) == 32) {
                                                                                    if (b2 == 32) {
                                                                                        A02(this, 2);
                                                                                    } else if (b2 != 41) {
                                                                                        switch (b2) {
                                                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                                                                                A02(this, 1);
                                                                                                this.A03 = 2;
                                                                                                this.A0E.A01 = 2;
                                                                                                break;
                                                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                                                                                A02(this, 1);
                                                                                                this.A03 = 3;
                                                                                                this.A0E.A01 = 3;
                                                                                                break;
                                                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                                                                                A02(this, 1);
                                                                                                this.A03 = 4;
                                                                                                this.A0E.A01 = 4;
                                                                                                break;
                                                                                            default:
                                                                                                int i9 = this.A02;
                                                                                                if (i9 != 0) {
                                                                                                    if (b2 == 33) {
                                                                                                        this.A0E.A02();
                                                                                                        break;
                                                                                                    } else {
                                                                                                        switch (b2) {
                                                                                                            case 44:
                                                                                                                this.A0H = Collections.emptyList();
                                                                                                                int i10 = this.A02;
                                                                                                                if (i10 == 1 || i10 == 3) {
                                                                                                                    A01(this);
                                                                                                                    break;
                                                                                                                }
                                                                                                            case 45:
                                                                                                                if (i9 == 1) {
                                                                                                                    C53724QZl c53724QZl5 = this.A0E;
                                                                                                                    if (!c53724QZl5.A06.isEmpty() || !c53724QZl5.A07.isEmpty() || c53724QZl5.A05.length() != 0) {
                                                                                                                        C53724QZl c53724QZl6 = this.A0E;
                                                                                                                        List list3 = c53724QZl6.A07;
                                                                                                                        list3.add(C53724QZl.A00(c53724QZl6));
                                                                                                                        c53724QZl6.A05.setLength(0);
                                                                                                                        c53724QZl6.A06.clear();
                                                                                                                        int iMin = Math.min(c53724QZl6.A01, c53724QZl6.A03);
                                                                                                                        while (list3.size() >= iMin) {
                                                                                                                            list3.remove(0);
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    }
                                                                                                                }
                                                                                                                break;
                                                                                                            case 47:
                                                                                                                this.A0H = A00();
                                                                                                                A01(this);
                                                                                                                break;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                break;
                                                                                        }
                                                                                    } else {
                                                                                        A02(this, 3);
                                                                                    }
                                                                                }
                                                                                z = true;
                                                                            }
                                                                        }
                                                                        sb = c53724QZl.A05;
                                                                        if (sb.length() < 32) {
                                                                            sb.append(c);
                                                                        }
                                                                        z = true;
                                                                    } else {
                                                                        c53724QZl = this.A0E;
                                                                        int[] iArr = A0P;
                                                                        char c2 = (char) iArr[(b & 127) - 32];
                                                                        StringBuilder sb3 = c53724QZl.A05;
                                                                        if (sb3.length() < 32) {
                                                                            sb3.append(c2);
                                                                        }
                                                                        if ((b2 & 224) != 0) {
                                                                            c = (char) iArr[(b2 & 127) - 32];
                                                                            sb = c53724QZl.A05;
                                                                            if (sb.length() < 32) {
                                                                            }
                                                                        }
                                                                        z = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else if (z2) {
                                                        A01(this);
                                                        z = true;
                                                    }
                                                } else if (this.A0L && this.A00 == b && this.A01 == b2) {
                                                    this.A0L = false;
                                                } else {
                                                    this.A0L = true;
                                                    this.A00 = b;
                                                    this.A01 = b2;
                                                    if (1 <= b) {
                                                        if ((b & 246) == 20) {
                                                        }
                                                        if (this.A0K) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (z && ((i = this.A02) == 1 || i == 3)) {
                                    this.A0H = A00();
                                    this.A08 = this.A0A;
                                }
                                List list4 = this.A0H;
                                if (list4 != this.A0I) {
                                    this.A0I = list4;
                                    AbstractC116205dI.A01(list4);
                                    C54317R0l c54317R0l = new C54317R0l();
                                    c54317R0l.A00 = list4;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    AbstractC51497OuI abstractC51497OuI2 = (AbstractC51497OuI) arrayDeque.pollFirst();
                                    long j = c6ki.A00;
                                    ((AbstractC51498OuJ) abstractC51497OuI2).A00 = j;
                                    abstractC51497OuI2.A01 = c54317R0l;
                                    abstractC51497OuI2.A00 = j;
                                    abstractC50902Ogg = abstractC51497OuI2;
                                } else {
                                    c6ki.A01();
                                    this.A0M.add(c6ki);
                                }
                            }
                        }
                    }
                }
            }
            c6ki.A01();
            this.A0M.add(c6ki);
            return abstractC50902Ogg;
        }
        long j2 = this.A0C;
        if (j2 == -9223372036854775807L) {
            return null;
        }
        long j3 = this.A08;
        if (j3 == -9223372036854775807L || this.A0A - j3 < j2 || (abstractC51497OuI = (AbstractC51497OuI) arrayDeque.pollFirst()) == null) {
            return null;
        }
        List listEmptyList = Collections.emptyList();
        this.A0H = listEmptyList;
        this.A08 = -9223372036854775807L;
        this.A0I = listEmptyList;
        AbstractC116205dI.A01(listEmptyList);
        C54317R0l c54317R0l2 = new C54317R0l();
        c54317R0l2.A00 = listEmptyList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        long j4 = this.A0A;
        ((AbstractC51498OuJ) abstractC51497OuI).A00 = j4;
        abstractC51497OuI.A01 = c54317R0l2;
        abstractC51497OuI.A00 = j4;
        return abstractC51497OuI;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    @Override // p000X.InterfaceC164667mZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void CkW(Object obj) {
        ArrayDeque arrayDeque;
        C51494OuF c51494OuF = (C51494OuF) obj;
        AbstractC116205dI.A05(C18O.A1W(c51494OuF, this.A0F));
        C51493OuE c51493OuE = (C51493OuE) c51494OuF;
        if (!c51493OuE.A00(4)) {
            long j = ((C6KI) c51493OuE).A00;
            if (j != Long.MIN_VALUE) {
                long j2 = this.A09;
                if (j2 == -9223372036854775807L || j >= j2) {
                    long j3 = this.A0B;
                    this.A0B = 1 + j3;
                    C6KI c6ki = C6KI.$redex_init_class;
                    c51493OuE.A00 = j3;
                    arrayDeque = this.A0O;
                } else {
                    c51493OuE.A01();
                    arrayDeque = this.A0M;
                }
            }
        }
        arrayDeque.add(c51493OuE);
        this.A0F = null;
    }

    @Override // p000X.InterfaceC164667mZ
    public final void D2O(long j) {
        this.A09 = j;
    }

    @Override // p000X.InterfaceC165197nW
    public void D3D(long j) {
        this.A0A = j;
    }

    @Override // p000X.InterfaceC164667mZ
    public void flush() {
        this.A0B = 0L;
        this.A0A = 0L;
        while (true) {
            ArrayDeque arrayDeque = this.A0O;
            if (arrayDeque.isEmpty()) {
                break;
            }
            C6KI c6ki = (C6KI) arrayDeque.poll();
            c6ki.A01();
            this.A0M.add(c6ki);
        }
        C51493OuE c51493OuE = this.A0F;
        if (c51493OuE != null) {
            c51493OuE.A01();
            this.A0M.add(c51493OuE);
            this.A0F = null;
        }
        this.A0H = null;
        this.A0I = null;
        A02(this, 0);
        this.A03 = 4;
        this.A0E.A01 = 4;
        A01(this);
        this.A0J = false;
        this.A0L = false;
        this.A00 = (byte) 0;
        this.A01 = (byte) 0;
        this.A04 = 0;
        this.A0K = true;
        this.A08 = -9223372036854775807L;
    }

    @Override // p000X.InterfaceC164667mZ
    public void release() {
    }
}

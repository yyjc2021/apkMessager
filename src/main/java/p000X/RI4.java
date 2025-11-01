package p000X;

import android.util.Pair;
import android.util.SparseArray;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.Util;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RI4 implements InterfaceC55963RtL {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public C6OJ A0D;
    public ImmutableList A0E;
    public InterfaceC56085Rva A0F;
    public C52889PvB A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public InterfaceC56102Rvs[] A0K;
    public InterfaceC56102Rvs[] A0L;
    public final int A0M;
    public final SparseArray A0N;
    public final C6OJ A0O;
    public final C6OJ A0P;
    public final C6OJ A0Q;
    public final C6OJ A0R;
    public final C6OJ A0S;
    public final QZi A0T;
    public final C53415QGg A0U;
    public final InterfaceC56102Rvs A0V;
    public final QI9 A0W;
    public final ArrayDeque A0X;
    public final ArrayDeque A0Y;
    public final List A0Z;
    public final byte[] A0a;
    public final InterfaceC56086Rvb A0b;
    public static final byte[] A0d = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final C132756Mc A0c = AbstractC50863Ofy.A0P(AbstractC50863Ofy.A0M(), "application/x-emsg");

    public RI4(InterfaceC56102Rvs interfaceC56102Rvs, InterfaceC56086Rvb interfaceC56086Rvb, List list, int i) {
        this.A0b = interfaceC56086Rvb;
        this.A0M = i;
        this.A0Z = Collections.unmodifiableList(list);
        this.A0V = interfaceC56102Rvs;
        this.A0W = new QI9();
        this.A0O = AbstractC50863Ofy.A0R(16);
        this.A0Q = AbstractC50865Og0.A0P(AbstractC54069Qnd.A01);
        this.A0P = AbstractC50863Ofy.A0R(6);
        this.A0R = AbstractC50863Ofy.A0Q();
        byte[] bArr = new byte[16];
        this.A0a = bArr;
        this.A0S = AbstractC50865Og0.A0P(bArr);
        this.A0X = AbstractC50863Ofy.A11();
        this.A0Y = AbstractC50863Ofy.A11();
        this.A0N = AbstractC36435HSq.A0f();
        this.A0E = ImmutableList.m410of();
        this.A08 = -9223372036854775807L;
        this.A0A = -9223372036854775807L;
        this.A0C = -9223372036854775807L;
        this.A0F = InterfaceC56085Rva.A00;
        this.A0L = new InterfaceC56102Rvs[0];
        this.A0K = new InterfaceC56102Rvs[0];
        this.A0T = new QZi(new InterfaceC55765Rp0() { // from class: X.RH3
            @Override // p000X.InterfaceC55765Rp0
            public final void AHx(C6OJ c6oj, long j) {
                AbstractC53619QTk.A00(c6oj, this.A00.A0K, j);
            }
        });
        this.A0U = new C53415QGg();
        this.A0B = -1L;
    }

    public static Pair A00(C6OJ c6oj, long j) throws C152217Ae {
        long jA0M;
        long jA0M2;
        int iA0C = AbstractC50865Og0.A0C(c6oj, 8);
        byte[] bArr = AbstractC54027QmX.A00;
        int i = (iA0C >> 24) & 255;
        c6oj.A0Y(4);
        long jA0L = c6oj.A0L();
        if (i == 0) {
            jA0M = c6oj.A0L();
            jA0M2 = c6oj.A0L();
        } else {
            jA0M = c6oj.A0M();
            jA0M2 = c6oj.A0M();
        }
        long j2 = j + jA0M2;
        long jA0D = Util.A0D(jA0M, jA0L);
        int iA0A = AbstractC50863Ofy.A0A(c6oj, 2);
        int[] iArr = new int[iA0A];
        long[] jArr = new long[iA0A];
        long[] jArr2 = new long[iA0A];
        long[] jArr3 = new long[iA0A];
        long jA0D2 = jA0D;
        for (int i2 = 0; i2 < iA0A; i2++) {
            int iA06 = c6oj.A06();
            if ((Integer.MIN_VALUE & iA06) != 0) {
                throw C152217Ae.A00("Unhandled indirect reference");
            }
            long jA0L2 = c6oj.A0L();
            iArr[i2] = iA06 & Integer.MAX_VALUE;
            jArr[i2] = j2;
            jArr3[i2] = jA0D2;
            jA0M += jA0L2;
            jA0D2 = Util.A0D(jA0M, jA0L);
            jArr2[i2] = jA0D2 - jArr3[i2];
            c6oj.A0Y(4);
            j2 += iArr[i2];
        }
        return Pair.create(Long.valueOf(jA0D), new RIR(iArr, jArr, jArr2, jArr3));
    }

    public static DrmInitData A01(List list) {
        UUID uuid;
        int size = list.size();
        ArrayList arrayListA0t = null;
        for (int i = 0; i < size; i++) {
            Pbe pbe = (Pbe) list.get(i);
            if (((QMm) pbe).A00 == 1886614376) {
                if (arrayListA0t == null) {
                    arrayListA0t = AnonymousClass001.A0t();
                }
                byte[] bArr = pbe.A00.A02;
                C52623PqU c52623PqUA00 = AbstractC53286QAn.A00(bArr);
                if (c52623PqUA00 == null || (uuid = c52623PqUA00.A01) == null) {
                    AbstractC116545dq.A04("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayListA0t.add(new DrmInitData.SchemeData(null, "video/mp4", uuid, bArr));
                }
            }
        }
        if (arrayListA0t == null) {
            return null;
        }
        DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) arrayListA0t.toArray(new DrmInitData.SchemeData[0]);
        DrmInitData drmInitData = new DrmInitData();
        drmInitData.A01 = null;
        AbstractC50866Og1.A1B(drmInitData, schemeDataArr);
        return drmInitData;
    }

    public static void A02(C6OJ c6oj, QLA qla, int i) throws C152217Ae {
        int iA0C = AbstractC50865Og0.A0C(c6oj, i + 8);
        byte[] bArr = AbstractC54027QmX.A00;
        int i2 = iA0C & 16777215;
        if ((i2 & 1) != 0) {
            throw C152217Ae.A01("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean zA1N = AnonymousClass001.A1N(i2 & 2);
        int iA0E = c6oj.A0E();
        if (iA0E == 0) {
            Arrays.fill(qla.A0E, 0, qla.A00, false);
            return;
        }
        int i3 = qla.A00;
        if (iA0E != i3) {
            throw C152217Ae.A00(AbstractC10760Rg.A0C(iA0E, i3, "Senc sample count ", " is different from fragment sample count"));
        }
        Arrays.fill(qla.A0E, 0, iA0E, zA1N);
        int iA05 = c6oj.A05();
        C6OJ c6oj2 = qla.A0G;
        c6oj2.A0V(iA05);
        qla.A07 = true;
        qla.A09 = true;
        c6oj.A0a(c6oj2.A02, 0, c6oj2.A00);
        c6oj2.A0X(0);
        qla.A09 = false;
    }

    public static long[] A03(long[]... arrays) {
        long length = 0;
        for (long[] jArr : arrays) {
            length += jArr.length;
        }
        int i = (int) length;
        Preconditions.checkArgument(AnonymousClass001.A1O((length > i ? 1 : (length == i ? 0 : -1))), C18M.A00(2157), length);
        long[] jArr2 = new long[i];
        int length2 = 0;
        for (long[] jArr3 : arrays) {
            System.arraycopy(jArr3, 0, jArr2, length2, jArr3.length);
            length2 += jArr3.length;
        }
        return jArr2;
    }

    @Override // p000X.InterfaceC55963RtL
    public /* bridge */ /* synthetic */ List BEZ() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        int i = this.A0M;
        if ((i & 32) == 0) {
            interfaceC56085Rva = new RIE(interfaceC56085Rva, this.A0b);
        }
        this.A0F = interfaceC56085Rva;
        this.A02 = 0;
        this.A00 = 0;
        InterfaceC56102Rvs[] interfaceC56102RvsArr = new InterfaceC56102Rvs[2];
        this.A0L = interfaceC56102RvsArr;
        InterfaceC56102Rvs interfaceC56102Rvs = this.A0V;
        int i2 = 0;
        int i3 = 0;
        if (interfaceC56102Rvs != null) {
            i3 = 1;
            interfaceC56102RvsArr[0] = interfaceC56102Rvs;
        }
        int i4 = i & 4;
        int i5 = 100;
        if (i4 != 0) {
            interfaceC56102RvsArr[i3] = interfaceC56085Rva.DFQ(100, 5);
            i3++;
            i5 = 101;
        }
        InterfaceC56102Rvs[] interfaceC56102RvsArr2 = this.A0L;
        if (i3 > interfaceC56102RvsArr2.length) {
            AbstractC116205dI.A05(false);
            throw C0RU.createAndThrow();
        }
        InterfaceC56102Rvs[] interfaceC56102RvsArr3 = (InterfaceC56102Rvs[]) Arrays.copyOf(interfaceC56102RvsArr2, i3);
        this.A0L = interfaceC56102RvsArr3;
        for (InterfaceC56102Rvs interfaceC56102Rvs2 : interfaceC56102RvsArr3) {
            interfaceC56102Rvs2.AVT(A0c);
        }
        List list = this.A0Z;
        InterfaceC56102Rvs[] interfaceC56102RvsArr4 = new InterfaceC56102Rvs[list.size()];
        this.A0K = interfaceC56102RvsArr4;
        while (i2 < interfaceC56102RvsArr4.length) {
            InterfaceC56102Rvs interfaceC56102RvsDFQ = this.A0F.DFQ(i5, 3);
            interfaceC56102RvsDFQ.AVT((C132756Mc) list.get(i2));
            interfaceC56102RvsArr4 = this.A0K;
            interfaceC56102RvsArr4[i2] = interfaceC56102RvsDFQ;
            i2++;
            i5++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:1274:0x0b75, code lost:
    
        if (r50.A02 != 3) goto L1311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1276:0x0b79, code lost:
    
        if (r7.A0C != false) goto L1303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1277:0x0b7b, code lost:
    
        r1 = r7.A0A.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1278:0x0b7f, code lost:
    
        r50.A06 = r1[r7.A01];
        r5 = r7.A0A.A03.A08.A0b;
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1279:0x0b95, code lost:
    
        if (p000X.AbstractC57752iI.A00(r5, "video/avc") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1280:0x0b97, code lost:
    
        r0 = r50.A0M & 64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1281:0x0b9b, code lost:
    
        if (r0 == 0) goto L1302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1282:0x0b9d, code lost:
    
        r50.A0I = !r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1283:0x0ba5, code lost:
    
        if (r7.A01 >= r7.A03) goto L1304;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1284:0x0ba7, code lost:
    
        r51.DB5(r50.A06);
        r0 = r7.A02();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1285:0x0bb0, code lost:
    
        if (r0 == null) goto L1294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1286:0x0bb2, code lost:
    
        r5 = r7.A09;
        r2 = r5.A0G;
        r0 = r0.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1287:0x0bb8, code lost:
    
        if (r0 == 0) goto L1289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1288:0x0bba, code lost:
    
        r2.A0Y(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1289:0x0bbd, code lost:
    
        r1 = r7.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1290:0x0bc1, code lost:
    
        if (r5.A07 == false) goto L1294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1292:0x0bc7, code lost:
    
        if (r5.A0E[r1] == false) goto L1294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1293:0x0bc9, code lost:
    
        r2.A0Y(r2.A0G() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1295:0x0bd6, code lost:
    
        if (r7.A05() != false) goto L1297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1296:0x0bd8, code lost:
    
        r50.A0G = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1297:0x0bdc, code lost:
    
        r50.A02 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1298:0x0be0, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1300:0x0be8, code lost:
    
        if (p000X.AbstractC57752iI.A00(r5, "video/hevc") == false) goto L1302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1301:0x0bea, code lost:
    
        r0 = r50.A0M & 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1302:0x0bef, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1303:0x0bf1, code lost:
    
        r1 = r7.A09.A0A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1305:0x0bfc, code lost:
    
        if (r7.A0A.A03.A02 != 1) goto L1307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1306:0x0bfe, code lost:
    
        r50.A06 -= 8;
        r51.DB5(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1307:0x0c08, code lost:
    
        r1 = "audio/ac4".equals(r7.A0A.A03.A08.A0b);
        r0 = r50.A06;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1308:0x0c18, code lost:
    
        if (r1 == false) goto L1370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1309:0x0c1a, code lost:
    
        r50.A04 = r7.A01(r0, 7);
        r0 = r50.A06;
        r1 = r50.A0S;
        p000X.AbstractC50867Og2.A0s(r1, r0);
        r7.A07.CtJ(r1, 7);
        r1 = r50.A04 + 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1310:0x0c31, code lost:
    
        r50.A04 = r1;
        r50.A06 += r1;
        r50.A02 = 4;
        r50.A05 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1311:0x0c3c, code lost:
    
        r1 = r7.A0A;
        r13 = r1.A03;
        r5 = r7.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1312:0x0c44, code lost:
    
        if (r7.A0C != false) goto L1369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1313:0x0c46, code lost:
    
        r16 = r1.A07[r7.A01];
     */
    /* JADX WARN: Code restructure failed: missing block: B:1314:0x0c4c, code lost:
    
        r10 = r13.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1315:0x0c4e, code lost:
    
        if (r10 == 0) goto L1371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1316:0x0c50, code lost:
    
        r9 = r50.A0P;
        r8 = r9.A02;
        r8[0] = 0;
        r8[1] = 0;
        r8[2] = 0;
        r19 = 4 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1317:0x0c5c, code lost:
    
        r0 = r50.A04;
        r1 = r50.A06;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1318:0x0c60, code lost:
    
        if (r0 >= r1) goto L1533;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1319:0x0c62, code lost:
    
        r1 = r50.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1320:0x0c64, code lost:
    
        if (r1 != 0) goto L1534;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1322:0x0c69, code lost:
    
        if (r50.A0K.length > 0) goto L1325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1324:0x0c6d, code lost:
    
        if (r50.A0I != false) goto L1353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1325:0x0c6f, code lost:
    
        r6 = p000X.AbstractC54069Qnd.A00(r13.A08);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1326:0x0c7c, code lost:
    
        if ((r10 + r6) > (r50.A06 - r50.A04)) goto L1353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1327:0x0c7e, code lost:
    
        r51.readFully(r8, r19, r10 + r6);
        r0 = p000X.AbstractC50865Og0.A0C(r9, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1328:0x0c89, code lost:
    
        if (r0 < 0) goto L1535;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1329:0x0c8b, code lost:
    
        r50.A05 = r0 - r6;
        r0 = r50.A0Q;
        r0.A0X(0);
        r5.CtJ(r0, 4);
        r50.A04 += 4;
        r50.A06 += r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1330:0x0ca5, code lost:
    
        if (r50.A0K.length <= 0) goto L1352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1331:0x0ca7, code lost:
    
        if (r6 <= 0) goto L1352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1332:0x0ca9, code lost:
    
        r14 = r13.A08;
        r18 = r8[4];
        r1 = r14.A0b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1333:0x0cb6, code lost:
    
        if (p000X.AbstractC57752iI.A00(r1, "video/avc") != false) goto L1336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1335:0x0cbe, code lost:
    
        if (p000X.AbstractC116985ea.A0B(r14.A0W, "video/avc") == false) goto L1338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1337:0x0cc3, code lost:
    
        if ((r18 & 31) == 6) goto L1344;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1339:0x0ccc, code lost:
    
        if (p000X.AbstractC57752iI.A00(r1, "video/hevc") != false) goto L1342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1341:0x0cd4, code lost:
    
        if (p000X.AbstractC116985ea.A0B(r14.A0W, "video/hevc") == false) goto L1352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1343:0x0cdb, code lost:
    
        if (((r18 & 126) >> 1) != 39) goto L1352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1344:0x0cdd, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1345:0x0cde, code lost:
    
        r50.A0J = r0;
        r5.CtJ(r9, r6);
        r50.A04 += r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1346:0x0ce8, code lost:
    
        if (r6 <= 0) goto L1541;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1348:0x0cec, code lost:
    
        if (r50.A0I != false) goto L1542;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1350:0x0cf4, code lost:
    
        if (p000X.AbstractC54069Qnd.A07(r13.A08, r8, r6) == false) goto L1543;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1351:0x0cf6, code lost:
    
        r50.A0I = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1352:0x0cfa, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1353:0x0cfc, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1355:0x0d00, code lost:
    
        if (r50.A0J == false) goto L1368;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1356:0x0d02, code lost:
    
        r15 = r50.A0R;
        r15.A0V(r1);
        r51.readFully(r15.A02, 0, r1);
        r5.CtJ(r15, r50.A05);
        r14 = r50.A05;
        r0 = p000X.AbstractC54069Qnd.A01(r15.A02, r15.A00);
        r15.A0X(0);
        r15.A0W(r0);
        r1 = r13.A08.A0F;
        r6 = r50.A0T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1357:0x0d28, code lost:
    
        if (r1 != (-1)) goto L1365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1359:0x0d2c, code lost:
    
        if (r6.A00 == 0) goto L1361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1360:0x0d2e, code lost:
    
        r6.A01(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1361:0x0d31, code lost:
    
        r6.A02(r15, r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1362:0x0d3c, code lost:
    
        if ((r7.A00() & 4) == 0) goto L1364;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1363:0x0d3e, code lost:
    
        p000X.QZi.A00(r6, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1364:0x0d41, code lost:
    
        r50.A04 += r14;
        r50.A05 -= r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1366:0x0d4f, code lost:
    
        if (r6.A00 == r1) goto L1361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1367:0x0d51, code lost:
    
        r6.A01(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1368:0x0d55, code lost:
    
        r14 = r5.CtI(r51, r1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1369:0x0d5a, code lost:
    
        r16 = r7.A09.A0C[r7.A01];
     */
    /* JADX WARN: Code restructure failed: missing block: B:1370:0x0d64, code lost:
    
        r1 = r7.A01(r0, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1371:0x0d6a, code lost:
    
        r0 = r50.A04;
        r1 = r50.A06;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1372:0x0d6e, code lost:
    
        if (r0 >= r1) goto L1549;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1373:0x0d70, code lost:
    
        r50.A04 += r5.CtI(r51, r1 - r0, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1374:0x0d7b, code lost:
    
        r10 = r7.A00();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1375:0x0d81, code lost:
    
        if (r50.A0I != false) goto L1377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1376:0x0d83, code lost:
    
        r10 = r10 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1377:0x0d86, code lost:
    
        r0 = r7.A02();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1378:0x0d8a, code lost:
    
        if (r0 == null) goto L1389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1379:0x0d8c, code lost:
    
        r0 = r0.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1380:0x0d8e, code lost:
    
        r5.CtU(r0, r10, r1, 0, r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1381:0x0d97, code lost:
    
        r1 = r50.A0Y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1382:0x0d9d, code lost:
    
        if (r1.isEmpty() != false) goto L1545;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1383:0x0d9f, code lost:
    
        r1 = (p000X.C52567Ppa) r1.removeFirst();
        r0 = r50.A03;
        r10 = r1.A00;
        r50.A03 = r0 - r10;
        r5 = r1.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1384:0x0db0, code lost:
    
        if (r1.A02 == false) goto L1386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1385:0x0db2, code lost:
    
        r5 = r5 + r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1386:0x0db4, code lost:
    
        r9 = r50.A0L;
        r8 = r9.length;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1387:0x0db8, code lost:
    
        if (r1 >= r8) goto L1548;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1388:0x0dba, code lost:
    
        r9[r1].CtU(null, 1, r10, r50.A03, r5);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1389:0x0dce, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1391:0x0dd4, code lost:
    
        if (r7.A05() != false) goto L1297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1392:0x0dd6, code lost:
    
        r50.A0G = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1395:0x0dea, code lost:
    
        throw p000X.C152217Ae.A00("Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1409:0x0e72, code lost:
    
        r1.append(r0);
        r1.append(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1411:0x0e80, code lost:
    
        throw p000X.C152217Ae.A00(r1.toString());
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1111:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:1129:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:1132:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:1158:0x092a  */
    /* JADX WARN: Removed duplicated region for block: B:1166:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:1168:0x0960  */
    /* JADX WARN: Removed duplicated region for block: B:1172:0x096e  */
    /* JADX WARN: Removed duplicated region for block: B:1183:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:1188:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:1191:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:1209:0x0a1d  */
    /* JADX WARN: Removed duplicated region for block: B:1425:0x03ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1433:0x0b07 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1494:0x099d A[EDGE_INSN: B:1494:0x099d->B:1184:0x099d BREAK  A[LOOP:8: B:1170:0x0966->B:1177:0x0989], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:885:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:916:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:996:0x0499  */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws IOException {
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        int i3;
        long jB6d;
        int i4;
        String strA04;
        String strA042;
        long jA0D;
        long jA0D2;
        long jA0I;
        long jA0L;
        C52567Ppa c52567Ppa;
        ArrayDeque arrayDeque;
        Object objValueAt;
        Object objValueAt2;
        QK3 qk3;
        Pbe pbeA01;
        Pbe pbeA012;
        C6OJ c6oj;
        int i5;
        List list;
        int size;
        int i6;
        int iA07;
        String str;
        int iA0E;
        StringBuilder sbA0k;
        String str2;
        int i7;
        long j;
        int i8;
        boolean z;
        int iA06;
        int iA062;
        long[] jArr3;
        int iA0A;
        long jB6d2;
        long j2;
        long j3;
        boolean z2;
        loop0: while (true) {
            int i9 = this.A02;
            if (i9 == 0) {
                if (this.A00 == 0) {
                    C6OJ c6oj2 = this.A0O;
                    if (!interfaceC56108Rw8.Ckv(c6oj2.A02, 0, 8, true)) {
                        long j4 = this.A0B;
                        if (j4 == -1) {
                            QZi.A00(this.A0T, 0);
                            return -1;
                        }
                        c53417QGi.A00 = j4;
                        this.A0B = -1L;
                        InterfaceC56085Rva interfaceC56085Rva = this.A0F;
                        C53415QGg c53415QGg = this.A0U;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                        Iterator itA0u = C18O.A0u(c53415QGg.A00);
                        while (itA0u.hasNext()) {
                            RIR rir = (RIR) itA0u.next();
                            arrayListA0t.add(rir.A01);
                            arrayListA0t2.add(rir.A03);
                            arrayListA0t3.add(rir.A02);
                            arrayListA0t4.add(rir.A04);
                        }
                        interfaceC56085Rva.CuW(new RIR(C1TD.A05((int[][]) arrayListA0t.toArray(new int[arrayListA0t.size()][])), A03((long[][]) arrayListA0t2.toArray(new long[arrayListA0t2.size()][])), A03((long[][]) arrayListA0t3.toArray(new long[arrayListA0t3.size()][])), A03((long[][]) arrayListA0t4.toArray(new long[arrayListA0t4.size()][]))));
                        return 1;
                    }
                    this.A00 = 8;
                    c6oj2.A0X(0);
                    this.A07 = c6oj2.A0L();
                    this.A01 = c6oj2.A06();
                }
                long j5 = this.A07;
                if (j5 != 1) {
                    if (j5 == 0) {
                        long length = interfaceC56108Rw8.getLength();
                        if (length == -1) {
                            ArrayDeque arrayDeque2 = this.A0X;
                            if (!arrayDeque2.isEmpty()) {
                                length = ((Pbf) arrayDeque2.peek()).A00;
                            }
                        }
                        if (length != -1) {
                            jB6d2 = (length - interfaceC56108Rw8.B6d()) + this.A00;
                        }
                    }
                    j2 = this.A07;
                    j3 = this.A00;
                    if (j2 >= j3) {
                        str = "Atom size less than header length (unsupported).";
                        break;
                    }
                    if (this.A0B == -1) {
                        long jB6d3 = interfaceC56108Rw8.B6d() - j3;
                        int i10 = this.A01;
                        if ((i10 == 1836019558 || i10 == 1835295092) && !this.A0H) {
                            InterfaceC56085Rva interfaceC56085Rva2 = this.A0F;
                            long j6 = this.A08;
                            RIS ris = new RIS();
                            ris.A00 = j6;
                            C53745QaB c53745QaB = jB6d3 == 0 ? C53745QaB.A02 : new C53745QaB(0L, jB6d3);
                            ris.A01 = new C53740Qa6(c53745QaB, c53745QaB);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            interfaceC56085Rva2.CuW(ris);
                            this.A0H = true;
                        }
                        int i11 = this.A01;
                        if (i11 == 1836019558) {
                            SparseArray sparseArray = this.A0N;
                            int size2 = sparseArray.size();
                            for (int i12 = 0; i12 < size2; i12++) {
                                QLA qla = ((C52889PvB) sparseArray.valueAt(i12)).A09;
                                qla.A02 = jB6d3;
                                qla.A03 = jB6d3;
                            }
                        } else {
                            C6OJ c6ojA0R = null;
                            if (i11 == 1835295092) {
                                this.A0G = null;
                                this.A09 = jB6d3 + this.A07;
                                i3 = 2;
                                this.A02 = i3;
                            } else if (i11 != 1836019574 && i11 != 1953653099 && i11 != 1835297121 && i11 != 1835626086 && i11 != 1937007212 && i11 != 1953653094 && i11 != 1836475768 && i11 != 1701082227) {
                                if (i11 != 1751411826 && i11 != 1835296868 && i11 != 1836476516 && i11 != 1936286840 && i11 != 1937011556 && i11 != 1937011827 && i11 != 1668576371 && i11 != 1937011555 && i11 != 1937011578 && i11 != 1937013298 && i11 != 1937007471 && i11 != 1668232756 && i11 != 1937011571 && i11 != 1952867444 && i11 != 1952868452 && i11 != 1953196132 && i11 != 1953654136 && i11 != 1953658222 && i11 != 1886614376 && i11 != 1935763834 && i11 != 1935763823 && i11 != 1936027235 && i11 != 1970628964 && i11 != 1935828848 && i11 != 1936158820 && i11 != 1701606260 && i11 != 1835362404) {
                                    z2 = false;
                                    if (i11 == 1701671783) {
                                    }
                                    if (!z2) {
                                        if (this.A00 != 8) {
                                            str = "Leaf atom defines extended atom size (unsupported).";
                                            break;
                                        }
                                        long j7 = this.A07;
                                        if (j7 > 2147483647L) {
                                            str = "Leaf atom with length > 2147483647 (unsupported).";
                                            break;
                                        }
                                        c6ojA0R = AbstractC50863Ofy.A0R((int) j7);
                                        System.arraycopy(this.A0O.A02, 0, c6ojA0R.A02, 0, 8);
                                        this.A0D = c6ojA0R;
                                        this.A02 = 1;
                                    } else {
                                        if (this.A07 > 2147483647L) {
                                            str = "Skipping atom with length > 2147483647 (unsupported).";
                                            break;
                                        }
                                        this.A0D = c6ojA0R;
                                        this.A02 = 1;
                                    }
                                }
                                z2 = true;
                                if (!z2) {
                                }
                            }
                        }
                        jB6d = (interfaceC56108Rw8.B6d() + this.A07) - 8;
                        this.A0X.push(new Pbf(i11, jB6d));
                        if (this.A07 == this.A00) {
                            while (true) {
                                arrayDeque = this.A0X;
                                if (!arrayDeque.isEmpty()) {
                                    break;
                                    break;
                                }
                                break;
                            }
                            this.A02 = 0;
                            this.A00 = 0;
                        }
                    } else if (this.A01 == 1936286840) {
                        C6OJ c6oj3 = this.A0S;
                        c6oj3.A0V((int) j2);
                        System.arraycopy(this.A0O.A02, 0, c6oj3.A02, 0, 8);
                        interfaceC56108Rw8.readFully(c6oj3.A02, 8, (int) (this.A07 - this.A00));
                        Pair pairA00 = A00(c6oj3, interfaceC56108Rw8.B55());
                        C53415QGg c53415QGg2 = this.A0U;
                        RIR rir2 = (RIR) pairA00.second;
                        long[] jArr4 = rir2.A04;
                        if (jArr4.length > 0) {
                            Map map = c53415QGg2.A00;
                            if (!map.containsKey(Long.valueOf(jArr4[0]))) {
                                map.put(Long.valueOf(jArr4[0]), rir2);
                            }
                        }
                    } else {
                        interfaceC56108Rw8.DB6((int) (j2 - j3), true);
                    }
                    this.A02 = 0;
                    this.A00 = 0;
                } else {
                    C6OJ c6oj4 = this.A0O;
                    interfaceC56108Rw8.readFully(c6oj4.A02, 8, 8);
                    this.A00 += 8;
                    jB6d2 = c6oj4.A0M();
                }
                this.A07 = jB6d2;
                j2 = this.A07;
                j3 = this.A00;
                if (j2 >= j3) {
                }
            } else if (i9 == 1) {
                int i13 = (int) (this.A07 - this.A00);
                C6OJ c6oj5 = this.A0D;
                if (c6oj5 != null) {
                    interfaceC56108Rw8.readFully(c6oj5.A02, 8, i13);
                    int i14 = this.A01;
                    Pbe pbe = new Pbe();
                    ((QMm) pbe).A00 = i14;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    pbe.A00 = c6oj5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ArrayDeque arrayDeque3 = this.A0X;
                    if (arrayDeque3.isEmpty()) {
                        int i15 = ((QMm) pbe).A00;
                        if (i15 == 1936286840) {
                            Pair pairA002 = A00(pbe.A00, interfaceC56108Rw8.B6d());
                            C53415QGg c53415QGg3 = this.A0U;
                            RIR rir3 = (RIR) pairA002.second;
                            long[] jArr5 = rir3.A04;
                            if (jArr5.length > 0) {
                                Map map2 = c53415QGg3.A00;
                                if (!map2.containsKey(Long.valueOf(jArr5[0]))) {
                                    map2.put(Long.valueOf(jArr5[0]), rir3);
                                }
                            }
                            if (!this.A0H) {
                                this.A0C = AnonymousClass001.A07(pairA002.first);
                                this.A0F.CuW((InterfaceC55891Rrs) pairA002.second);
                                this.A0H = true;
                            }
                        } else if (i15 == 1701671783) {
                            C6OJ c6oj6 = pbe.A00;
                            if (this.A0L.length != 0) {
                                int iA0C = AbstractC50865Og0.A0C(c6oj6, 8);
                                byte[] bArr = AbstractC54027QmX.A00;
                                int i16 = (iA0C >> 24) & 255;
                                if (i16 == 0) {
                                    i4 = 0;
                                    strA04 = C6OJ.A04(c6oj6);
                                    AbstractC116205dI.A01(strA04);
                                    strA042 = C6OJ.A04(c6oj6);
                                    AbstractC116205dI.A01(strA042);
                                    long jA0L2 = c6oj6.A0L();
                                    jA0D = Util.A0D(c6oj6.A0L(), jA0L2);
                                    long j8 = this.A0C;
                                    jA0D2 = j8 != -9223372036854775807L ? j8 + jA0D : -9223372036854775807L;
                                    jA0I = AbstractC50866Og1.A0I(c6oj6, jA0L2);
                                    jA0L = c6oj6.A0L();
                                } else if (i16 != 1) {
                                    AbstractC116545dq.A04("FragmentedMp4Extractor", AbstractC10760Rg.A0V("Skipping unsupported emsg version: ", i16));
                                } else {
                                    long jA0L3 = c6oj6.A0L();
                                    jA0D2 = Util.A0D(c6oj6.A0M(), jA0L3);
                                    jA0I = AbstractC50866Og1.A0I(c6oj6, jA0L3);
                                    jA0L = c6oj6.A0L();
                                    i4 = 0;
                                    strA04 = C6OJ.A04(c6oj6);
                                    AbstractC116205dI.A01(strA04);
                                    strA042 = C6OJ.A04(c6oj6);
                                    AbstractC116205dI.A01(strA042);
                                    jA0D = -9223372036854775807L;
                                }
                                int iA05 = c6oj6.A05();
                                byte[] bArr2 = new byte[iA05];
                                c6oj6.A0a(bArr2, i4, iA05);
                                C132756Mc c132756Mc = AbstractC54206QyK.A00;
                                QI9 qi9 = this.A0W;
                                ByteArrayOutputStream byteArrayOutputStream = qi9.A00;
                                byteArrayOutputStream.reset();
                                try {
                                    DataOutputStream dataOutputStream = qi9.A01;
                                    dataOutputStream.writeBytes(strA04);
                                    dataOutputStream.writeByte(i4);
                                    if (strA042 == null) {
                                        strA042 = "";
                                    }
                                    dataOutputStream.writeBytes(strA042);
                                    dataOutputStream.writeByte(i4);
                                    dataOutputStream.writeLong(jA0I);
                                    dataOutputStream.writeLong(jA0L);
                                    dataOutputStream.write(bArr2);
                                    dataOutputStream.flush();
                                    C6OJ c6ojA0P = AbstractC50865Og0.A0P(byteArrayOutputStream.toByteArray());
                                    int iA052 = c6ojA0P.A05();
                                    for (InterfaceC56102Rvs interfaceC56102Rvs : this.A0L) {
                                        c6ojA0P.A0X(i4);
                                        interfaceC56102Rvs.CtJ(c6ojA0P, iA052);
                                    }
                                    ArrayDeque arrayDeque4 = this.A0Y;
                                    if (jA0D2 == -9223372036854775807L) {
                                        c52567Ppa = new C52567Ppa();
                                        c52567Ppa.A01 = jA0D;
                                        c52567Ppa.A02 = true;
                                    } else if (arrayDeque4.isEmpty()) {
                                        for (InterfaceC56102Rvs interfaceC56102Rvs2 : this.A0L) {
                                            interfaceC56102Rvs2.CtU(null, 1, iA052, i4, jA0D2);
                                        }
                                    } else {
                                        c52567Ppa = new C52567Ppa();
                                        c52567Ppa.A01 = jA0D2;
                                        c52567Ppa.A02 = i4;
                                    }
                                    c52567Ppa.A00 = iA052;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = i4;
                                    arrayDeque4.addLast(c52567Ppa);
                                    this.A03 += iA052;
                                } catch (IOException e) {
                                    throw AnonymousClass001.A0U(e);
                                }
                            }
                        }
                    } else {
                        ((Pbf) arrayDeque3.peek()).A02.add(pbe);
                    }
                } else {
                    interfaceC56108Rw8.DB5(i13);
                }
                jB6d = interfaceC56108Rw8.B6d();
                while (true) {
                    arrayDeque = this.A0X;
                    if (!arrayDeque.isEmpty() || ((Pbf) arrayDeque.peek()).A00 != jB6d) {
                        break;
                    }
                    Pbf pbf = (Pbf) arrayDeque.pop();
                    int i17 = ((QMm) pbf).A00;
                    if (i17 == 1836019574) {
                        int i18 = 0;
                        DrmInitData drmInitDataA01 = A01(pbf.A02);
                        Pbf pbfA00 = pbf.A00(1836475768);
                        AbstractC116205dI.A01(pbfA00);
                        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
                        List list2 = pbfA00.A02;
                        int size3 = list2.size();
                        long jA0H = -9223372036854775807L;
                        for (int i19 = 0; i19 < size3; i19++) {
                            Pbe pbe2 = (Pbe) list2.get(i19);
                            if (((QMm) pbe2).A00 == 1953654136) {
                                C6OJ c6oj7 = pbe2.A00;
                                int iA0C2 = AbstractC50865Og0.A0C(c6oj7, 12);
                                int iA063 = c6oj7.A06() - 1;
                                int iA064 = c6oj7.A06();
                                int iA065 = c6oj7.A06();
                                int iA066 = c6oj7.A06();
                                Integer numValueOf = Integer.valueOf(iA0C2);
                                C52622PqT c52622PqT = new C52622PqT();
                                c52622PqT.A02 = iA063;
                                c52622PqT.A00 = iA064;
                                c52622PqT.A03 = iA065;
                                c52622PqT.A01 = iA066;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                Pair pairCreate = Pair.create(numValueOf, c52622PqT);
                                sparseArrayA0f.put(AbstractC50864Ofz.A07(pairCreate), pairCreate.second);
                            } else if (((QMm) pbe2).A00 == 1835362404) {
                                C6OJ c6oj8 = pbe2.A00;
                                int iA0C3 = AbstractC50865Og0.A0C(c6oj8, 8);
                                byte[] bArr3 = AbstractC54027QmX.A00;
                                jA0H = AbstractC50866Og1.A0H(c6oj8, (iA0C3 >> 24) & 255);
                            }
                        }
                        ArrayList arrayListA03 = AbstractC54027QmX.A03(drmInitDataA01, new C54617RDz(this, 6), pbf, new QYW(), jA0H, false);
                        int size4 = arrayListA03.size();
                        SparseArray sparseArray2 = this.A0N;
                        if (sparseArray2.size() == 0) {
                            String strA00 = AbstractC53285QAm.A00(arrayListA03);
                            while (i18 < size4) {
                                QOX qox = (QOX) arrayListA03.get(i18);
                                C52798PtY c52798PtY = qox.A03;
                                InterfaceC56102Rvs interfaceC56102RvsDFQ = this.A0F.DFQ(i18, c52798PtY.A03);
                                long j9 = c52798PtY.A04;
                                int i20 = c52798PtY.A00;
                                if (sparseArrayA0f.size() == 1) {
                                    objValueAt = sparseArrayA0f.valueAt(0);
                                } else {
                                    objValueAt = sparseArrayA0f.get(i20);
                                    AbstractC116205dI.A01(objValueAt);
                                }
                                C52622PqT c52622PqT2 = (C52622PqT) objValueAt;
                                C52889PvB c52889PvB = new C52889PvB();
                                c52889PvB.A07 = interfaceC56102RvsDFQ;
                                c52889PvB.A0A = qox;
                                c52889PvB.A08 = c52622PqT2;
                                c52889PvB.A0B = strA00;
                                c52889PvB.A09 = new QLA();
                                c52889PvB.A06 = AbstractC50863Ofy.A0Q();
                                c52889PvB.A05 = AbstractC50863Ofy.A0R(1);
                                c52889PvB.A04 = AbstractC50863Ofy.A0Q();
                                c52889PvB.A04(c52622PqT2, qox);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                sparseArray2.put(i20, c52889PvB);
                                this.A08 = Math.max(this.A08, j9);
                                i18++;
                            }
                            this.A0F.ARX();
                        } else {
                            AbstractC116205dI.A06(sparseArray2.size() == size4);
                            while (i18 < size4) {
                                QOX qox2 = (QOX) arrayListA03.get(i18);
                                int i21 = qox2.A03.A00;
                                C52889PvB c52889PvB2 = (C52889PvB) sparseArray2.get(i21);
                                if (sparseArrayA0f.size() == 1) {
                                    objValueAt2 = sparseArrayA0f.valueAt(0);
                                } else {
                                    objValueAt2 = sparseArrayA0f.get(i21);
                                    AbstractC116205dI.A01(objValueAt2);
                                }
                                c52889PvB2.A04((C52622PqT) objValueAt2, qox2);
                                i18++;
                            }
                        }
                    } else if (i17 == 1836019558) {
                        SparseArray sparseArray3 = this.A0N;
                        byte[] bArr4 = this.A0a;
                        List list3 = pbf.A01;
                        int size5 = list3.size();
                        for (int i22 = 0; i22 < size5; i22++) {
                            Pbf pbf2 = (Pbf) list3.get(i22);
                            if (((QMm) pbf2).A00 == 1953653094) {
                                Pbe pbeA013 = pbf2.A01(1952868452);
                                AbstractC116205dI.A01(pbeA013);
                                C6OJ c6oj9 = pbeA013.A00;
                                int iA0C4 = AbstractC50865Og0.A0C(c6oj9, 8);
                                byte[] bArr5 = AbstractC54027QmX.A00;
                                int i23 = iA0C4 & 16777215;
                                C52889PvB c52889PvB3 = (C52889PvB) sparseArray3.get(c6oj9.A06());
                                if (c52889PvB3 == null) {
                                    continue;
                                } else {
                                    if ((i23 & 1) != 0) {
                                        long jA0M = c6oj9.A0M();
                                        QLA qla2 = c52889PvB3.A09;
                                        qla2.A03 = jA0M;
                                        qla2.A02 = jA0M;
                                    }
                                    C52622PqT c52622PqT3 = c52889PvB3.A08;
                                    int iA067 = (i23 & 2) != 0 ? c6oj9.A06() - 1 : c52622PqT3.A02;
                                    int iA068 = (i23 & 8) != 0 ? c6oj9.A06() : c52622PqT3.A00;
                                    int iA069 = (i23 & 16) != 0 ? c6oj9.A06() : c52622PqT3.A03;
                                    int iA0610 = (i23 & 32) != 0 ? c6oj9.A06() : c52622PqT3.A01;
                                    QLA qla3 = c52889PvB3.A09;
                                    C52622PqT c52622PqT4 = new C52622PqT();
                                    c52622PqT4.A02 = iA067;
                                    c52622PqT4.A00 = iA068;
                                    c52622PqT4.A03 = iA069;
                                    c52622PqT4.A01 = iA0610;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    qla3.A05 = c52622PqT4;
                                    long j10 = qla3.A04;
                                    boolean z3 = qla3.A08;
                                    c52889PvB3.A03();
                                    c52889PvB3.A0C = true;
                                    Pbe pbeA014 = pbf2.A01(1952867444);
                                    if (pbeA014 != null) {
                                        C6OJ c6oj10 = pbeA014.A00;
                                        qla3.A04 = AbstractC50866Og1.A07(c6oj10) == 1 ? c6oj10.A0M() : c6oj10.A0L();
                                        qla3.A08 = true;
                                    } else {
                                        qla3.A04 = j10;
                                        qla3.A08 = z3;
                                    }
                                    List list4 = pbf2.A02;
                                    int size6 = list4.size();
                                    int i24 = 0;
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < size6; i27++) {
                                        Pbe pbe3 = (Pbe) list4.get(i27);
                                        if (((QMm) pbe3).A00 == 1953658222 && (iA0A = AbstractC50865Og0.A0A(pbe3.A00, 12)) > 0) {
                                            i26 += iA0A;
                                            i25++;
                                        }
                                    }
                                    c52889PvB3.A02 = 0;
                                    c52889PvB3.A00 = 0;
                                    c52889PvB3.A01 = 0;
                                    QLA qla4 = c52889PvB3.A09;
                                    qla4.A01 = i25;
                                    qla4.A00 = i26;
                                    if (qla4.A0B.length < i25) {
                                        qla4.A0D = new long[i25];
                                        qla4.A0B = new int[i25];
                                    }
                                    if (qla4.A0A.length < i26) {
                                        int i28 = (i26 * AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS) / 100;
                                        qla4.A0A = new int[i28];
                                        qla4.A0C = new long[i28];
                                        qla4.A0F = new boolean[i28];
                                        qla4.A0E = new boolean[i28];
                                    }
                                    int i29 = 0;
                                    int i30 = 0;
                                    while (true) {
                                        int i31 = i24;
                                        if (i31 < size6) {
                                            Pbe pbe4 = (Pbe) list4.get(i31);
                                            if (((QMm) pbe4).A00 == 1953658222) {
                                                int i32 = i29 + 1;
                                                C6OJ c6oj11 = pbe4.A00;
                                                int iA0C5 = AbstractC50865Og0.A0C(c6oj11, 8) & 16777215;
                                                C52798PtY c52798PtY2 = c52889PvB3.A0A.A03;
                                                QLA qla5 = c52889PvB3.A09;
                                                C52622PqT c52622PqT5 = qla5.A05;
                                                qla5.A0B[i29] = c6oj11.A0E();
                                                long[] jArr6 = qla5.A0D;
                                                long j11 = qla5.A03;
                                                jArr6[i29] = j11;
                                                if ((iA0C5 & 1) != 0) {
                                                    jArr6[i29] = j11 + c6oj11.A06();
                                                }
                                                boolean zA1N = AnonymousClass001.A1N(iA0C5 & 4);
                                                int i33 = c52622PqT5.A01;
                                                int iA0611 = i33;
                                                if (zA1N) {
                                                    iA0611 = c6oj11.A06();
                                                }
                                                boolean zA1N2 = AnonymousClass001.A1N(iA0C5 & 256);
                                                boolean zA1N3 = AnonymousClass001.A1N(iA0C5 & 512);
                                                boolean zA1N4 = AnonymousClass001.A1N(iA0C5 & 1024);
                                                boolean zA1N5 = AnonymousClass001.A1N(iA0C5 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                                                long[] jArr7 = c52798PtY2.A09;
                                                if (jArr7 == null || jArr7.length != 1 || (jArr3 = c52798PtY2.A0A) == null) {
                                                    j = 0;
                                                    int[] iArr = qla5.A0A;
                                                    long[] jArr8 = qla5.A0C;
                                                    boolean[] zArr = qla5.A0F;
                                                    i8 = i30 + qla5.A0B[i29];
                                                    long j12 = c52798PtY2.A07;
                                                    long j13 = qla5.A04;
                                                    while (i30 < i8) {
                                                        iA0E = zA1N2 ? c6oj11.A06() : c52622PqT5.A00;
                                                        if (iA0E < 0) {
                                                            sbA0k = AnonymousClass001.A0k();
                                                            str2 = "Unexpected negative value: ";
                                                            break loop0;
                                                        }
                                                        int iA0612 = zA1N3 ? c6oj11.A06() : c52622PqT5.A03;
                                                        if (iA0612 < 0) {
                                                            sbA0k = AnonymousClass001.A0k();
                                                            sbA0k.append("Unexpected negative value: ");
                                                            sbA0k.append(iA0612);
                                                            break loop0;
                                                        }
                                                        if (zA1N4) {
                                                            iA06 = c6oj11.A06();
                                                            z = zA1N;
                                                        } else if (i30 == 0) {
                                                            z = true;
                                                            iA06 = iA0611;
                                                            if (!zA1N) {
                                                                z = zA1N;
                                                                iA06 = i33;
                                                            }
                                                        }
                                                        if (zA1N5) {
                                                            iA062 = c6oj11.A06();
                                                            zA1N5 = true;
                                                        } else {
                                                            zA1N5 = false;
                                                            iA062 = 0;
                                                        }
                                                        jArr8[i30] = Util.A0D((iA062 + j13) - j, j12);
                                                        if (!qla5.A08) {
                                                            jArr8[i30] = jArr8[i30] + c52889PvB3.A0A.A02;
                                                        }
                                                        iArr[i30] = iA0612;
                                                        zArr[i30] = AnonymousClass001.A1O((iA06 >> 16) & 1);
                                                        j13 += iA0E;
                                                        i30++;
                                                        zA1N = z;
                                                    }
                                                    qla5.A04 = j13;
                                                    i30 = i8;
                                                    i29 = i32;
                                                } else {
                                                    long j14 = jArr7[0];
                                                    if (j14 == 0 || Util.A0D(j14, c52798PtY2.A06) + Util.A0D(jArr3[0], c52798PtY2.A07) >= c52798PtY2.A04) {
                                                        j = c52798PtY2.A0A[0];
                                                    }
                                                    int[] iArr2 = qla5.A0A;
                                                    long[] jArr82 = qla5.A0C;
                                                    boolean[] zArr2 = qla5.A0F;
                                                    i8 = i30 + qla5.A0B[i29];
                                                    long j122 = c52798PtY2.A07;
                                                    long j132 = qla5.A04;
                                                    while (i30 < i8) {
                                                    }
                                                    qla5.A04 = j132;
                                                    i30 = i8;
                                                    i29 = i32;
                                                }
                                            }
                                            i24++;
                                        } else {
                                            C52798PtY c52798PtY3 = c52889PvB3.A0A.A03;
                                            C52622PqT c52622PqT6 = qla3.A05;
                                            AbstractC116205dI.A01(c52622PqT6);
                                            int i34 = c52622PqT6.A02;
                                            QK3[] qk3Arr = c52798PtY3.A0B;
                                            QK3 qk32 = qk3Arr == null ? null : qk3Arr[i34];
                                            Pbe pbeA015 = pbf2.A01(1935763834);
                                            if (pbeA015 != null) {
                                                AbstractC116205dI.A01(qk32);
                                                C6OJ c6oj12 = pbeA015.A00;
                                                int i35 = qk32.A00;
                                                if ((AbstractC50865Og0.A0C(c6oj12, 8) & 16777215 & 1) == 1) {
                                                    c6oj12.A0Y(8);
                                                }
                                                int iA0B = c6oj12.A0B();
                                                int iA0E2 = c6oj12.A0E();
                                                iA0E = qla3.A00;
                                                if (iA0E2 > iA0E) {
                                                    sbA0k = AnonymousClass001.A0k();
                                                    sbA0k.append("Saiz sample count ");
                                                    sbA0k.append(iA0E2);
                                                    str2 = " is greater than fragment sample count";
                                                    break loop0;
                                                }
                                                if (iA0B == 0) {
                                                    boolean[] zArr3 = qla3.A0E;
                                                    i7 = 0;
                                                    for (int i36 = 0; i36 < iA0E2; i36++) {
                                                        int iA0B2 = c6oj12.A0B();
                                                        i7 += iA0B2;
                                                        zArr3[i36] = AbstractC165627oS.A1W(iA0B2, i35);
                                                    }
                                                } else {
                                                    boolean z4 = iA0B > i35;
                                                    i7 = iA0B * iA0E2;
                                                    Arrays.fill(qla3.A0E, 0, iA0E2, z4);
                                                }
                                                Arrays.fill(qla3.A0E, iA0E2, qla3.A00, false);
                                                if (i7 > 0) {
                                                    qla3.A0G.A0V(i7);
                                                    qla3.A07 = true;
                                                    qla3.A09 = true;
                                                }
                                                pbeA01 = pbf2.A01(1935763823);
                                                if (pbeA01 != null) {
                                                    C6OJ c6oj13 = pbeA01.A00;
                                                    int iA0C6 = AbstractC50865Og0.A0C(c6oj13, 8);
                                                    if ((iA0C6 & 16777215 & 1) == 1) {
                                                        c6oj13.A0Y(8);
                                                    }
                                                    iA0E = c6oj13.A0E();
                                                    if (iA0E != 1) {
                                                        sbA0k = AnonymousClass001.A0k();
                                                        str2 = "Unexpected saio entry count: ";
                                                        break loop0;
                                                    }
                                                    qla3.A02 += AbstractC50866Og1.A0H(c6oj13, (iA0C6 >> 24) & 255);
                                                }
                                                pbeA012 = pbf2.A01(1936027235);
                                                if (pbeA012 != null) {
                                                    A02(pbeA012.A00, qla3, 0);
                                                }
                                                String str3 = qk32 == null ? qk32.A02 : null;
                                                byte[] bArr6 = null;
                                                c6oj = null;
                                                C6OJ c6oj14 = null;
                                                i5 = 0;
                                                while (true) {
                                                    list = pbf2.A02;
                                                    if (i5 < list.size()) {
                                                        break;
                                                    }
                                                    Pbe pbe5 = (Pbe) list.get(i5);
                                                    C6OJ c6oj15 = pbe5.A00;
                                                    if (((QMm) pbe5).A00 == 1935828848) {
                                                        if (AbstractC50865Og0.A0C(c6oj15, 12) == 1936025959) {
                                                            c6oj = c6oj15;
                                                        }
                                                    } else if (((QMm) pbe5).A00 == 1936158820 && AbstractC50865Og0.A0C(c6oj15, 12) == 1936025959) {
                                                        c6oj14 = c6oj15;
                                                    }
                                                    i5++;
                                                }
                                                if (c6oj != null && c6oj14 != null) {
                                                    iA07 = AbstractC50866Og1.A07(c6oj);
                                                    c6oj.A0Y(4);
                                                    if (iA07 == 1) {
                                                        c6oj.A0Y(4);
                                                    }
                                                    if (c6oj.A06() == 1) {
                                                        str = "Entry count in sbgp != 1 (unsupported).";
                                                        break loop0;
                                                    }
                                                    int iA072 = AbstractC50866Og1.A07(c6oj14);
                                                    c6oj14.A0Y(4);
                                                    if (iA072 == 1) {
                                                        if (c6oj14.A0L() == 0) {
                                                            str = "Variable length description in sgpd found (unsupported)";
                                                            break loop0;
                                                        }
                                                    } else if (iA072 >= 2) {
                                                        c6oj14.A0Y(4);
                                                    }
                                                    if (c6oj14.A0L() != 1) {
                                                        str = "Entry count in sgpd != 1 (unsupported).";
                                                        break loop0;
                                                    }
                                                    int iA0B3 = AbstractC50863Ofy.A0B(c6oj14, 1);
                                                    int i37 = (iA0B3 & 240) >> 4;
                                                    int i38 = iA0B3 & 15;
                                                    if (c6oj14.A0B() == 1) {
                                                        int iA0B4 = c6oj14.A0B();
                                                        byte[] bArr7 = new byte[16];
                                                        c6oj14.A0a(bArr7, 0, 16);
                                                        if (iA0B4 == 0) {
                                                            int iA0B5 = c6oj14.A0B();
                                                            bArr6 = new byte[iA0B5];
                                                            c6oj14.A0a(bArr6, 0, iA0B5);
                                                        }
                                                        qla3.A07 = true;
                                                        qla3.A06 = new QK3(str3, bArr7, bArr6, iA0B4, i37, i38, true);
                                                    }
                                                }
                                                List list5 = pbf2.A02;
                                                size = list5.size();
                                                for (i6 = 0; i6 < size; i6++) {
                                                    Pbe pbe6 = (Pbe) list5.get(i6);
                                                    if (((QMm) pbe6).A00 == 1970628964) {
                                                        C6OJ c6oj16 = pbe6.A00;
                                                        c6oj16.A0X(8);
                                                        c6oj16.A0a(bArr4, 0, 16);
                                                        if (Arrays.equals(bArr4, A0d)) {
                                                            A02(c6oj16, qla3, 16);
                                                        }
                                                    }
                                                }
                                            } else {
                                                pbeA01 = pbf2.A01(1935763823);
                                                if (pbeA01 != null) {
                                                }
                                                pbeA012 = pbf2.A01(1936027235);
                                                if (pbeA012 != null) {
                                                }
                                                if (qk32 == null) {
                                                }
                                                byte[] bArr62 = null;
                                                c6oj = null;
                                                C6OJ c6oj142 = null;
                                                i5 = 0;
                                                while (true) {
                                                    list = pbf2.A02;
                                                    if (i5 < list.size()) {
                                                    }
                                                    i5++;
                                                }
                                                if (c6oj != null) {
                                                    iA07 = AbstractC50866Og1.A07(c6oj);
                                                    c6oj.A0Y(4);
                                                    if (iA07 == 1) {
                                                    }
                                                    if (c6oj.A06() == 1) {
                                                    }
                                                }
                                                List list52 = pbf2.A02;
                                                size = list52.size();
                                                while (i6 < size) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        DrmInitData drmInitDataA012 = A01(pbf.A02);
                        if (drmInitDataA012 != null) {
                            int size7 = sparseArray3.size();
                            for (int i39 = 0; i39 < size7; i39++) {
                                C52889PvB c52889PvB4 = (C52889PvB) sparseArray3.valueAt(i39);
                                C52798PtY c52798PtY4 = c52889PvB4.A0A.A03;
                                int i40 = c52889PvB4.A09.A05.A02;
                                QK3[] qk3Arr2 = c52798PtY4.A0B;
                                DrmInitData drmInitDataA00 = drmInitDataA012.A00((qk3Arr2 == null || (qk3 = qk3Arr2[i40]) == null) ? null : qk3.A02);
                                C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c52889PvB4.A0A.A03.A08);
                                c133136NoA0N.A01(c52889PvB4.A0B);
                                c133136NoA0N.A00(drmInitDataA00);
                                c52889PvB4.A07.AVT(AbstractC50863Ofy.A0O(c133136NoA0N));
                            }
                        }
                        long j15 = this.A0A;
                        if (j15 != -9223372036854775807L) {
                            int size8 = sparseArray3.size();
                            for (int i41 = 0; i41 < size8; i41++) {
                                C52889PvB c52889PvB5 = (C52889PvB) sparseArray3.valueAt(i41);
                                int i42 = c52889PvB5.A01;
                                while (true) {
                                    QLA qla6 = c52889PvB5.A09;
                                    if (i42 >= qla6.A00 || qla6.A0C[i42] > j15) {
                                        break;
                                    }
                                    if (qla6.A0F[i42]) {
                                        c52889PvB5.A03 = i42;
                                    }
                                    i42++;
                                }
                            }
                            this.A0A = -9223372036854775807L;
                        }
                    } else if (!arrayDeque.isEmpty()) {
                        ((Pbf) arrayDeque.peek()).A01.add(pbf);
                    }
                }
                this.A02 = 0;
                this.A00 = 0;
            } else if (i9 != 2) {
                C52889PvB c52889PvB6 = this.A0G;
                if (c52889PvB6 != null) {
                    break;
                }
                SparseArray sparseArray4 = this.A0N;
                int size9 = sparseArray4.size();
                c52889PvB6 = null;
                long j16 = Long.MAX_VALUE;
                for (int i43 = 0; i43 < size9; i43++) {
                    C52889PvB c52889PvB7 = (C52889PvB) sparseArray4.valueAt(i43);
                    if ((c52889PvB7.A0C || c52889PvB7.A01 != c52889PvB7.A0A.A01) && (!c52889PvB7.A0C || c52889PvB7.A02 != c52889PvB7.A09.A01)) {
                        if (c52889PvB7.A0C) {
                            jArr2 = c52889PvB7.A09.A0D;
                            i2 = c52889PvB7.A02;
                        } else {
                            jArr2 = c52889PvB7.A0A.A06;
                            i2 = c52889PvB7.A01;
                        }
                        long j17 = jArr2[i2];
                        if (j17 < j16) {
                            c52889PvB6 = c52889PvB7;
                            j16 = j17;
                        }
                    }
                }
                if (c52889PvB6 == null) {
                    int iB6d = (int) (this.A09 - interfaceC56108Rw8.B6d());
                    if (iB6d < 0) {
                        throw new C152217Ae("Offset to end of mdat was negative.", null, 1, true);
                    }
                    interfaceC56108Rw8.DB5(iB6d);
                    this.A02 = 0;
                    this.A00 = 0;
                } else {
                    if (c52889PvB6.A0C) {
                        jArr = c52889PvB6.A09.A0D;
                        i = c52889PvB6.A02;
                    } else {
                        jArr = c52889PvB6.A0A.A06;
                        i = c52889PvB6.A01;
                    }
                    int iB6d2 = (int) (jArr[i] - interfaceC56108Rw8.B6d());
                    if (iB6d2 < 0) {
                        AbstractC116545dq.A04("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                        iB6d2 = 0;
                    }
                    interfaceC56108Rw8.DB5(iB6d2);
                    this.A0G = c52889PvB6;
                }
            } else {
                SparseArray sparseArray5 = this.A0N;
                int size10 = sparseArray5.size();
                long j18 = Long.MAX_VALUE;
                C52889PvB c52889PvB8 = null;
                for (int i44 = 0; i44 < size10; i44++) {
                    QLA qla7 = ((C52889PvB) sparseArray5.valueAt(i44)).A09;
                    if (qla7.A09 && qla7.A02 < j18) {
                        j18 = qla7.A02;
                        c52889PvB8 = (C52889PvB) sparseArray5.valueAt(i44);
                    }
                }
                if (c52889PvB8 == null) {
                    i3 = 3;
                    this.A02 = i3;
                } else {
                    int iB6d3 = (int) (j18 - interfaceC56108Rw8.B6d());
                    if (iB6d3 < 0) {
                        throw new C152217Ae("Offset to encryption data was negative.", null, 1, true);
                    }
                    interfaceC56108Rw8.DB5(iB6d3);
                    QLA qla8 = c52889PvB8.A09;
                    C6OJ c6oj17 = qla8.A0G;
                    interfaceC56108Rw8.readFully(c6oj17.A02, 0, c6oj17.A00);
                    c6oj17.A0X(0);
                    qla8.A09 = false;
                }
            }
        }
        throw C152217Ae.A01(str);
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        SparseArray sparseArray = this.A0N;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((C52889PvB) sparseArray.valueAt(i)).A03();
        }
        this.A0Y.clear();
        this.A03 = 0;
        this.A0T.A03.clear();
        this.A0A = j2;
        this.A0X.clear();
        this.A02 = 0;
        this.A00 = 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        Rl2 rl2A00 = AbstractC53653QUy.A00(interfaceC56108Rw8, true, false);
        this.A0E = rl2A00 != null ? ImmutableList.m411of((Object) rl2A00) : ImmutableList.m410of();
        return rl2A00 == null;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }

    @Deprecated
    public RI4() {
        this(null, InterfaceC56086Rvb.A00, ImmutableList.m410of(), 32);
    }
}

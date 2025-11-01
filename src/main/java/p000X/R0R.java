package p000X;

import android.util.Pair;
import android.util.SparseArray;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.Util;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R0R implements InterfaceC164687mb {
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
    public C6OJ A0C;
    public C7B7 A0D;
    public C52884Pv6 A0E;
    public boolean A0F;
    public boolean A0G;
    public InterfaceC55965RtN[] A0H;
    public InterfaceC55965RtN[] A0I;
    public final int A0J;
    public final SparseArray A0K;
    public final C6OJ A0L;
    public final C6OJ A0M;
    public final C6OJ A0N;
    public final C6OJ A0O;
    public final C6OJ A0P;
    public final InterfaceC55965RtN A0Q;
    public final C6OP A0R;
    public final ArrayDeque A0S;
    public final ArrayDeque A0T;
    public final List A0U;
    public final byte[] A0V;
    public static final byte[] A0X = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final C132756Mc A0W = AbstractC50863Ofy.A0P(AbstractC50863Ofy.A0M(), "application/x-emsg");

    public R0R(InterfaceC55965RtN interfaceC55965RtN, List list, int i) {
        this.A0J = i;
        this.A0U = Collections.unmodifiableList(list);
        this.A0Q = interfaceC55965RtN;
        this.A0R = new C6OP();
        this.A0L = AbstractC50863Ofy.A0R(16);
        this.A0O = AbstractC50865Og0.A0P(C6OK.A02);
        this.A0N = AbstractC50863Ofy.A0R(5);
        this.A0M = AbstractC50863Ofy.A0Q();
        byte[] bArr = new byte[16];
        this.A0V = bArr;
        this.A0P = AbstractC50865Og0.A0P(bArr);
        this.A0S = AbstractC50863Ofy.A11();
        this.A0T = AbstractC50863Ofy.A11();
        this.A0K = AbstractC36435HSq.A0f();
        this.A08 = -9223372036854775807L;
        this.A0A = -9223372036854775807L;
        this.A0B = -9223372036854775807L;
        this.A0D = C7B7.A00;
        this.A0I = new InterfaceC55965RtN[0];
        this.A0H = new InterfaceC55965RtN[0];
    }

    public static DrmInitData A00(List list) {
        UUID uuid;
        int size = list.size();
        ArrayList arrayListA0t = null;
        for (int i = 0; i < size; i++) {
            C51420Ot2 c51420Ot2 = (C51420Ot2) list.get(i);
            if (((QMJ) c51420Ot2).A00 == 1886614376) {
                if (arrayListA0t == null) {
                    arrayListA0t = AnonymousClass001.A0t();
                }
                byte[] bArr = c51420Ot2.A00.A02;
                C52577Ppk c52577PpkA00 = QSb.A00(bArr);
                if (c52577PpkA00 == null || (uuid = c52577PpkA00.A01) == null) {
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

    public static void A01(C6OJ c6oj, QL9 ql9, int i) throws C152217Ae {
        int iA0C = AbstractC50865Og0.A0C(c6oj, i + 8);
        byte[] bArr = Ok1.A00;
        int i2 = iA0C & 16777215;
        if ((i2 & 1) != 0) {
            throw C152217Ae.A01("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean zA1N = AnonymousClass001.A1N(i2 & 2);
        int iA0E = c6oj.A0E();
        if (iA0E == 0) {
            Arrays.fill(ql9.A0E, 0, ql9.A00, false);
            return;
        }
        int i3 = ql9.A00;
        if (iA0E != i3) {
            throw C152217Ae.A00(AbstractC10760Rg.A0C(iA0E, i3, "Senc sample count ", " is different from fragment sample count"));
        }
        Arrays.fill(ql9.A0E, 0, iA0E, zA1N);
        int iA05 = c6oj.A05();
        C6OJ c6oj2 = ql9.A0G;
        c6oj2.A0V(iA05);
        ql9.A07 = true;
        ql9.A09 = true;
        c6oj.A0a(c6oj2.A02, 0, c6oj2.A00);
        c6oj2.A0X(0);
        ql9.A09 = false;
    }

    @Override // p000X.InterfaceC164687mb
    public /* synthetic */ InterfaceC164687mb BLo() {
        return this;
    }

    @Override // p000X.InterfaceC164687mb
    public void BTG(C7B7 c7b7) {
        this.A0D = c7b7;
        this.A02 = 0;
        this.A00 = 0;
        InterfaceC55965RtN[] interfaceC55965RtNArr = new InterfaceC55965RtN[2];
        this.A0I = interfaceC55965RtNArr;
        InterfaceC55965RtN interfaceC55965RtN = this.A0Q;
        int i = 0;
        int i2 = 0;
        if (interfaceC55965RtN != null) {
            i2 = 1;
            interfaceC55965RtNArr[0] = interfaceC55965RtN;
        }
        int i3 = 100;
        if ((this.A0J & 4) != 0) {
            interfaceC55965RtNArr[i2] = c7b7.DFP(100, 5);
            i2++;
            i3 = 101;
        }
        InterfaceC55965RtN[] interfaceC55965RtNArr2 = this.A0I;
        if (i2 > interfaceC55965RtNArr2.length) {
            AbstractC116205dI.A05(false);
            throw C0RU.createAndThrow();
        }
        InterfaceC55965RtN[] interfaceC55965RtNArr3 = (InterfaceC55965RtN[]) Arrays.copyOf(interfaceC55965RtNArr2, i2);
        this.A0I = interfaceC55965RtNArr3;
        for (InterfaceC55965RtN interfaceC55965RtN2 : interfaceC55965RtNArr3) {
            interfaceC55965RtN2.AVT(A0W);
        }
        List list = this.A0U;
        InterfaceC55965RtN[] interfaceC55965RtNArr4 = new InterfaceC55965RtN[list.size()];
        this.A0H = interfaceC55965RtNArr4;
        while (i < interfaceC55965RtNArr4.length) {
            InterfaceC55965RtN interfaceC55965RtNDFP = this.A0D.DFP(i3, 3);
            interfaceC55965RtNDFP.AVT((C132756Mc) list.get(i));
            interfaceC55965RtNArr4 = this.A0H;
            interfaceC55965RtNArr4[i] = interfaceC55965RtNDFP;
            i++;
            i3++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:1314:0x0b12, code lost:
    
        if (r50.A02 != 3) goto L1343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1316:0x0b16, code lost:
    
        if (r8.A0B != false) goto L1335;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1317:0x0b18, code lost:
    
        r0 = r8.A0A.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1318:0x0b1c, code lost:
    
        r3 = r8.A01;
        r4 = r0[r3];
        r50.A06 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1319:0x0b24, code lost:
    
        if (r3 >= r8.A03) goto L1336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1320:0x0b26, code lost:
    
        ((p000X.C6OG) r51).DB6(r4, false);
        r0 = r8.A01();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1321:0x0b31, code lost:
    
        if (r0 == null) goto L1330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1322:0x0b33, code lost:
    
        r4 = r8.A09;
        r3 = r4.A0G;
        r0 = r0.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1323:0x0b39, code lost:
    
        if (r0 == 0) goto L1325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1324:0x0b3b, code lost:
    
        r3.A0Y(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1325:0x0b3e, code lost:
    
        r1 = r8.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1326:0x0b42, code lost:
    
        if (r4.A07 == false) goto L1330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1328:0x0b48, code lost:
    
        if (r4.A0E[r1] == false) goto L1330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1329:0x0b4a, code lost:
    
        r3.A0Y(r3.A0G() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1331:0x0b57, code lost:
    
        if (r8.A03() != false) goto L1333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1332:0x0b59, code lost:
    
        r50.A0E = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1333:0x0b5d, code lost:
    
        r50.A02 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1334:0x0b5f, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1335:0x0b60, code lost:
    
        r0 = r8.A09.A0A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1337:0x0b6b, code lost:
    
        if (r8.A0A.A03.A02 != 1) goto L1339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1338:0x0b6d, code lost:
    
        r50.A06 = r4 - 8;
        ((p000X.C6OG) r51).DB6(8, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1339:0x0b79, code lost:
    
        r3 = "audio/ac4".equals(r8.A0A.A03.A08.A0b);
        r0 = r50.A06;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1340:0x0b89, code lost:
    
        if (r3 == false) goto L1451;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1341:0x0b8b, code lost:
    
        r50.A04 = r8.A00(r0, 7);
        r0 = r50.A06;
        r3 = r50.A0P;
        p000X.AbstractC50867Og2.A0s(r3, r0);
        r8.A07.CtJ(r3, 7);
        r3 = r50.A04 + 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1342:0x0ba2, code lost:
    
        r50.A04 = r3;
        r50.A06 += r3;
        r50.A02 = 4;
        r50.A05 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1343:0x0bad, code lost:
    
        r3 = r8.A0A;
        r0 = r3.A03;
        r12 = r8.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1344:0x0bb7, code lost:
    
        if (r8.A0B != false) goto L1450;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1345:0x0bb9, code lost:
    
        r29 = r3.A07[r8.A01];
     */
    /* JADX WARN: Code restructure failed: missing block: B:1346:0x0bbf, code lost:
    
        r3 = r0.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1347:0x0bc3, code lost:
    
        if (r3 == 0) goto L1452;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1348:0x0bc5, code lost:
    
        r0 = r50.A0N;
        r13 = r0.A02;
        r13[0] = 0;
        r13[1] = 0;
        r13[2] = 0;
        r22 = r3 + 1;
        r21 = 4 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1350:0x0bd9, code lost:
    
        if (r50.A04 >= r50.A06) goto L1622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1351:0x0bdb, code lost:
    
        r3 = r50.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1352:0x0bdd, code lost:
    
        if (r3 != 0) goto L1623;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1353:0x0bdf, code lost:
    
        r51.readFully(r13, r21, r22);
        r0 = p000X.AbstractC50865Og0.A0C(r0, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1354:0x0bee, code lost:
    
        if (r0 < 1) goto L1624;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1355:0x0bf0, code lost:
    
        r50.A05 = r0 - 1;
        r0 = r50.A0O;
        r0.A0X(0);
        r12.CtJ(r0, 4);
        r12.CtJ(r0, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1356:0x0c04, code lost:
    
        if (r50.A0H.length <= 0) goto L1367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1357:0x0c06, code lost:
    
        r3 = r0.A08.A0b;
        r4 = r13[4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:1358:0x0c15, code lost:
    
        if ("video/avc".equals(r3) == false) goto L1361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1360:0x0c1a, code lost:
    
        if ((r4 & 31) == 6) goto L1365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1362:0x0c23, code lost:
    
        if ("video/hevc".equals(r3) == false) goto L1367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1364:0x0c2a, code lost:
    
        if (((r4 & 126) >> 1) != 39) goto L1367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1365:0x0c2c, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1366:0x0c2d, code lost:
    
        r50.A0G = r0;
        r50.A04 += 5;
        r50.A06 += r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1367:0x0c3c, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1369:0x0c40, code lost:
    
        if (r50.A0G == false) goto L1448;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1370:0x0c42, code lost:
    
        r11 = r50.A0M;
        r11.A0V(r3);
        r51.readFully(r11.A02, 0, r3);
        r12.CtJ(r11, r50.A05);
        r20 = r50.A05;
        r10 = r11.A02;
        r6 = r11.A00;
        r17 = p000X.C6OK.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1371:0x0c5d, code lost:
    
        monitor-enter(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1372:0x0c5e, code lost:
    
        r3 = 0;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1373:0x0c60, code lost:
    
        if (r3 < r6) goto L1377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1374:0x0c62, code lost:
    
        r6 = r6 - r5;
        r4 = 0;
        r3 = 0;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1375:0x0c66, code lost:
    
        if (r4 >= r5) goto L1639;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1376:0x0c68, code lost:
    
        r0 = p000X.C6OK.A00[r4] - r1;
        java.lang.System.arraycopy(r10, r1, r10, r3, r0);
        r3 = r3 + r0;
        r16 = r3 + 1;
        r10[r3] = 0;
        r3 = r16 + 1;
        r10[r16] = 0;
        r1 = r1 + (r0 + 3);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1378:0x0c81, code lost:
    
        if (r3 >= (r6 - 2)) goto L1634;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1380:0x0c85, code lost:
    
        if (r10[r3] != 0) goto L1636;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1382:0x0c8b, code lost:
    
        if (r10[r3 + 1] != 0) goto L1637;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1384:0x0c91, code lost:
    
        if (r10[r3 + 2] != 3) goto L1638;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1386:0x0c94, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1387:0x0c97, code lost:
    
        r3 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1388:0x0c98, code lost:
    
        if (r3 >= r6) goto L1632;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1389:0x0c9a, code lost:
    
        r1 = p000X.C6OK.A00;
        r0 = r1.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1390:0x0c9d, code lost:
    
        if (r0 > r5) goto L1392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1391:0x0c9f, code lost:
    
        r1 = java.util.Arrays.copyOf(r1, r0 * 2);
        p000X.C6OK.A00 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1392:0x0ca7, code lost:
    
        r1[r5] = r3;
        r3 = r3 + 3;
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1393:0x0caf, code lost:
    
        java.lang.System.arraycopy(r10, r1, r10, r3, r6 - r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1394:0x0cb4, code lost:
    
        monitor-exit(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1395:0x0cb5, code lost:
    
        r11.A0X("video/hevc".equals(r0.A08.A0b) ? 1 : 0);
        r11.A0W(r6);
        r0 = r50.A0H;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1397:0x0cd0, code lost:
    
        if (r11.A05() <= 1) goto L1641;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1398:0x0cd2, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1400:0x0cd7, code lost:
    
        if (r11.A05() != 0) goto L1445;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1401:0x0cd9, code lost:
    
        r3 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1402:0x0cda, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1404:0x0cdf, code lost:
    
        if (r11.A05() != 0) goto L1442;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1405:0x0ce1, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1406:0x0ce2, code lost:
    
        r6 = r11.A01 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1407:0x0ce6, code lost:
    
        if (r1 == (-1)) goto L1440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1409:0x0cec, code lost:
    
        if (r1 > r11.A05()) goto L1440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1410:0x0cee, code lost:
    
        if (r3 != 4) goto L1643;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1412:0x0cf2, code lost:
    
        if (r1 < 8) goto L1644;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1413:0x0cf4, code lost:
    
        r0 = r11.A0B();
        r5 = r11.A0G();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1414:0x0cfe, code lost:
    
        if (r5 != 49) goto L1439;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1415:0x0d00, code lost:
    
        r3 = r11.A06();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1416:0x0d04, code lost:
    
        r16 = r11.A0B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1417:0x0d0a, code lost:
    
        if (r5 != 47) goto L1419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1418:0x0d0c, code lost:
    
        r11.A0Y(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1420:0x0d11, code lost:
    
        if (r0 != 181) goto L1425;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1421:0x0d13, code lost:
    
        if (r5 == 49) goto L1423;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1422:0x0d15, code lost:
    
        if (r5 != 47) goto L1425;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1423:0x0d17, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1424:0x0d1a, code lost:
    
        if (r16 == 3) goto L1426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1425:0x0d1c, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1426:0x0d1d, code lost:
    
        if (r5 != 49) goto L1430;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1428:0x0d22, code lost:
    
        if (r3 != 1195456820) goto L1645;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1429:0x0d24, code lost:
    
        r1 = r1 & true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1430:0x0d26, code lost:
    
        if (r1 == false) goto L1646;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1431:0x0d28, code lost:
    
        r1 = r11.A0B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1432:0x0d2e, code lost:
    
        if ((r1 & 64) == 0) goto L1647;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1433:0x0d30, code lost:
    
        r11.A0Y(1);
        r5 = (r1 & 31) * 3;
        r4 = r11.A01;
        r3 = r0.length;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1434:0x0d3d, code lost:
    
        if (r1 >= r3) goto L1648;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1435:0x0d3f, code lost:
    
        r0 = r0[r1];
        r11.A0X(r4);
        r0.CtJ(r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1436:0x0d4e, code lost:
    
        if (r29 == (-9223372036854775807L)) goto L1656;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1437:0x0d50, code lost:
    
        r0.CtS(null, 1, r5, 0, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1438:0x0d5d, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1439:0x0d60, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1440:0x0d62, code lost:
    
        p000X.AbstractC116545dq.A04("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
        r6 = r11.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1441:0x0d6b, code lost:
    
        r11.A0X(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1442:0x0d70, code lost:
    
        r4 = r11.A0B();
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1443:0x0d77, code lost:
    
        if (r4 == 255) goto L1654;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1445:0x0d7b, code lost:
    
        r1 = r11.A0B();
        r3 = r3 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1446:0x0d82, code lost:
    
        if (r1 == 255) goto L1651;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1448:0x0d86, code lost:
    
        r20 = r12.CtI(r51, r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1449:0x0d8c, code lost:
    
        r50.A04 += r20;
        r50.A05 -= r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1450:0x0d9a, code lost:
    
        r29 = r8.A09.A0C[r8.A01];
     */
    /* JADX WARN: Code restructure failed: missing block: B:1451:0x0da4, code lost:
    
        r3 = r8.A00(r0, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1452:0x0daa, code lost:
    
        r0 = r50.A04;
        r1 = r50.A06;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1453:0x0dae, code lost:
    
        if (r0 >= r1) goto L1661;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1454:0x0db0, code lost:
    
        r50.A04 += r12.CtI(r51, r1 - r0, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1456:0x0dbf, code lost:
    
        if (r8.A0B != false) goto L1480;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1457:0x0dc1, code lost:
    
        r26 = r8.A0A.A04[r8.A01];
     */
    /* JADX WARN: Code restructure failed: missing block: B:1458:0x0dc9, code lost:
    
        r1 = r8.A01();
        r26 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1459:0x0dcd, code lost:
    
        if (r1 == null) goto L1461;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1460:0x0dcf, code lost:
    
        r26 = (r26 == true ? 1 : 0) | com.facebook.media.attachment.Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1461:0x0dd3, code lost:
    
        if (r1 == null) goto L1479;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1462:0x0dd5, code lost:
    
        r3 = r1.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1463:0x0dd7, code lost:
    
        r26 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1464:0x0ddd, code lost:
    
        if (p000X.AbstractC116625dy.A02(p000X.EnumC116615dx.A1M) != false) goto L1470;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1465:0x0ddf, code lost:
    
        r0 = r50.A0E;
        r26 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1466:0x0de1, code lost:
    
        if (r0 == null) goto L1470;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1467:0x0de3, code lost:
    
        r26 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1468:0x0df1, code lost:
    
        if ("application/x-mp4-vtt".equals(r0.A0A.A03.A08.A0b) == false) goto L1470;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1469:0x0df3, code lost:
    
        r26 = (r26 == true ? 1 : 0) | 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1470:0x0df5, code lost:
    
        r12.CtS(r3, r26, r50.A06, 0, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1471:0x0e02, code lost:
    
        r1 = r50.A0T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1472:0x0e08, code lost:
    
        if (r1.isEmpty() != false) goto L1657;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1473:0x0e0a, code lost:
    
        r3 = (p000X.C52519Pom) r1.removeFirst();
        r0 = r50.A03;
        r10 = r3.A00;
        r50.A03 = r0 - r10;
        r0 = r3.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1474:0x0e1b, code lost:
    
        if (r3.A02 == false) goto L1476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1475:0x0e1d, code lost:
    
        r0 = r0 + r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1476:0x0e1f, code lost:
    
        r6 = r50.A0I;
        r5 = r6.length;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1477:0x0e23, code lost:
    
        if (r4 >= r5) goto L1660;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1478:0x0e25, code lost:
    
        r6[r4].CtS(null, 1, r10, r50.A03, r0);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1479:0x0e39, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1480:0x0e3b, code lost:
    
        r26 = p000X.AnonymousClass001.A1N(r8.A09.A0F[r8.A01] ? 1 : 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1482:0x0e4c, code lost:
    
        if (r8.A03() != false) goto L1333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1483:0x0e4e, code lost:
    
        r50.A0E = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1485:0x0e5c, code lost:
    
        r1 = "Invalid NAL length";
     */
    /* JADX WARN: Code restructure failed: missing block: B:1487:0x0e64, code lost:
    
        throw p000X.AbstractC50864Ofz.A0Y(r1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1497:0x0e98, code lost:
    
        r1.append(r0);
        r1.append(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1499:0x0ea6, code lost:
    
        throw p000X.C152217Ae.A00(r1.toString());
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1115:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:1133:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:1136:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:1162:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:1170:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:1172:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:1176:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:1187:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:1192:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:1195:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:1213:0x0822  */
    /* JADX WARN: Removed duplicated region for block: B:1513:0x018a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1533:0x0aae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1583:0x07a2 A[EDGE_INSN: B:1583:0x07a2->B:1188:0x07a2 BREAK  A[LOOP:7: B:1174:0x076a->B:1181:0x078d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:885:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:914:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:991:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:994:0x0255  */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // p000X.InterfaceC164687mb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckf(InterfaceC56107Rw7 interfaceC56107Rw7, C6O0 c6o0) throws C152217Ae, EOFException, InterruptedIOException {
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        int i3;
        C6OG c6og;
        long j;
        int i4;
        String strA04;
        String strA042;
        long jA0D;
        long jA0D2;
        long jA0I;
        long jA0L;
        C52519Pom c52519Pom;
        long jA0M;
        long jA0M2;
        String str;
        ArrayDeque arrayDeque;
        Object objValueAt;
        Object objValueAt2;
        C133256Oa c133256Oa;
        C51420Ot2 c51420Ot2A01;
        C51420Ot2 c51420Ot2A012;
        C6OJ c6oj;
        int i5;
        List list;
        int size;
        int i6;
        int iA07;
        int iA0E;
        StringBuilder sbA0k;
        String str2;
        int i7;
        long j2;
        int i8;
        boolean z;
        int iA06;
        int iA062;
        long[] jArr3;
        int iA0A;
        long jA0M3;
        long j3;
        long j4;
        boolean z2;
        loop0: while (true) {
            int i9 = this.A02;
            if (i9 == 0) {
                i3 = 1;
                if (this.A00 == 0) {
                    C6OJ c6oj2 = this.A0L;
                    if (!interfaceC56107Rw7.Ckv(c6oj2.A02, 0, 8, true)) {
                        return -1;
                    }
                    this.A00 = 8;
                    c6oj2.A0X(0);
                    this.A07 = c6oj2.A0L();
                    this.A01 = c6oj2.A06();
                }
                long j5 = this.A07;
                if (j5 != 1) {
                    if (j5 == 0) {
                        C6OG c6og2 = (C6OG) interfaceC56107Rw7;
                        long j6 = c6og2.A04;
                        if (j6 == -1) {
                            ArrayDeque arrayDeque2 = this.A0S;
                            if (!arrayDeque2.isEmpty()) {
                                j6 = ((C51421Ot3) arrayDeque2.peek()).A00;
                            }
                        }
                        if (j6 != -1) {
                            jA0M3 = (j6 - c6og2.A02) + this.A00;
                        }
                    }
                    j3 = this.A07;
                    j4 = this.A00;
                    if (j3 >= j4) {
                        str = "Atom size less than header length (unsupported).";
                        break;
                    }
                    C6OG c6og3 = (C6OG) interfaceC56107Rw7;
                    long j7 = c6og3.A02 - j4;
                    int i10 = this.A01;
                    if ((i10 == 1836019558 || i10 == 1835295092) && !this.A0F) {
                        C7B7 c7b7 = this.A0D;
                        long j8 = this.A08;
                        C54306R0a c54306R0a = new C54306R0a();
                        c54306R0a.A00 = j8;
                        C53741Qa7 c53741Qa7 = j7 == 0 ? C53741Qa7.A02 : new C53741Qa7(0L, j7);
                        c54306R0a.A01 = new C157267Zd(c53741Qa7, c53741Qa7);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c7b7.CuU(c54306R0a);
                        this.A0F = true;
                    }
                    int i11 = this.A01;
                    if (i11 == 1836019558) {
                        SparseArray sparseArray = this.A0K;
                        int size2 = sparseArray.size();
                        for (int i12 = 0; i12 < size2; i12++) {
                            QL9 ql9 = ((C52884Pv6) sparseArray.valueAt(i12)).A09;
                            ql9.A02 = j7;
                            ql9.A03 = j7;
                        }
                    } else {
                        C6OJ c6ojA0R = null;
                        if (i11 == 1835295092) {
                            this.A0E = null;
                            this.A09 = j7 + this.A07;
                            this.A02 = 2;
                        } else if (i11 != 1836019574 && i11 != 1953653099 && i11 != 1835297121 && i11 != 1835626086 && i11 != 1937007212 && i11 != 1953653094 && i11 != 1836475768 && i11 != 1701082227) {
                            if (i11 == 1751411826 || i11 == 1835296868 || i11 == 1836476516 || i11 == 1936286840 || i11 == 1937011556 || i11 == 1937011827 || i11 == 1668576371 || i11 == 1937011555 || i11 == 1937011578 || i11 == 1937013298 || i11 == 1937007471 || i11 == 1668232756 || i11 == 1937011571 || i11 == 1952867444 || i11 == 1952868452 || i11 == 1953196132 || i11 == 1953654136 || i11 == 1953658222 || i11 == 1886614376 || i11 == 1935763834 || i11 == 1935763823 || i11 == 1936027235 || i11 == 1970628964 || i11 == 1935828848 || i11 == 1936158820 || i11 == 1701606260 || i11 == 1835362404) {
                                z2 = true;
                                if (!z2) {
                                    if (this.A00 != 8) {
                                        str = "Leaf atom defines extended atom size (unsupported).";
                                        break;
                                    }
                                    long j9 = this.A07;
                                    if (j9 > 2147483647L) {
                                        str = "Leaf atom with length > 2147483647 (unsupported).";
                                        break;
                                    }
                                    c6ojA0R = AbstractC50863Ofy.A0R((int) j9);
                                    System.arraycopy(this.A0L.A02, 0, c6ojA0R.A02, 0, 8);
                                    this.A0C = c6ojA0R;
                                } else {
                                    if (this.A07 > 2147483647L) {
                                        str = "Skipping atom with length > 2147483647 (unsupported).";
                                        break;
                                    }
                                    this.A0C = c6ojA0R;
                                }
                                this.A02 = i3;
                            } else {
                                z2 = false;
                                if (i11 == 1701671783) {
                                }
                                if (!z2) {
                                }
                                this.A02 = i3;
                            }
                        }
                    }
                    j = (c6og3.A02 + this.A07) - 8;
                    this.A0S.push(new C51421Ot3(i11, j));
                    if (this.A07 != this.A00) {
                        this.A02 = 0;
                        this.A00 = 0;
                    } else {
                        while (true) {
                            arrayDeque = this.A0S;
                            if (!arrayDeque.isEmpty()) {
                                break;
                                break;
                            }
                            break;
                        }
                        this.A02 = 0;
                        this.A00 = 0;
                    }
                } else {
                    C6OJ c6oj3 = this.A0L;
                    interfaceC56107Rw7.readFully(c6oj3.A02, 8, 8);
                    this.A00 += 8;
                    jA0M3 = c6oj3.A0M();
                }
                this.A07 = jA0M3;
                j3 = this.A07;
                j4 = this.A00;
                if (j3 >= j4) {
                }
            } else if (i9 == 1) {
                int i13 = ((int) this.A07) - this.A00;
                C6OJ c6oj4 = this.A0C;
                if (c6oj4 != null) {
                    interfaceC56107Rw7.readFully(c6oj4.A02, 8, i13);
                    int i14 = this.A01;
                    C51420Ot2 c51420Ot2 = new C51420Ot2();
                    ((QMJ) c51420Ot2).A00 = i14;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c51420Ot2.A00 = c6oj4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C6OG c6og4 = (C6OG) interfaceC56107Rw7;
                    c6og = c6og4;
                    long j10 = c6og4.A02;
                    ArrayDeque arrayDeque3 = this.A0S;
                    if (arrayDeque3.isEmpty()) {
                        int i15 = ((QMJ) c51420Ot2).A00;
                        if (i15 == 1936286840) {
                            C6OJ c6oj5 = c51420Ot2.A00;
                            int iA0C = AbstractC50865Og0.A0C(c6oj5, 8);
                            byte[] bArr = Ok1.A00;
                            int i16 = (iA0C >> 24) & 255;
                            c6oj5.A0Y(4);
                            long jA0L2 = c6oj5.A0L();
                            if (i16 == 0) {
                                jA0M = c6oj5.A0L();
                                jA0M2 = c6oj5.A0L();
                            } else {
                                jA0M = c6oj5.A0M();
                                jA0M2 = c6oj5.A0M();
                            }
                            long j11 = j10 + jA0M2;
                            long jA0D3 = Util.A0D(jA0M, jA0L2);
                            int iA0A2 = AbstractC50863Ofy.A0A(c6oj5, 2);
                            int[] iArr = new int[iA0A2];
                            long[] jArr4 = new long[iA0A2];
                            long[] jArr5 = new long[iA0A2];
                            long[] jArr6 = new long[iA0A2];
                            long jA0D4 = jA0D3;
                            for (int i17 = 0; i17 < iA0A2; i17++) {
                                int iA063 = c6oj5.A06();
                                if ((iA063 & Integer.MIN_VALUE) != 0) {
                                    throw C152217Ae.A00("Unhandled indirect reference");
                                }
                                long jA0L3 = c6oj5.A0L();
                                iArr[i17] = iA063 & Integer.MAX_VALUE;
                                jArr4[i17] = j11;
                                jArr6[i17] = jA0D4;
                                jA0M += jA0L3;
                                jA0D4 = Util.A0D(jA0M, jA0L2);
                                jArr5[i17] = jA0D4 - jArr6[i17];
                                c6oj5.A0Y(4);
                                j11 += iArr[i17];
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jA0D3), new C54307R0b(iArr, jArr4, jArr5, jArr6));
                            this.A0B = AnonymousClass001.A07(pairCreate.first);
                            this.A0D.CuU((InterfaceC164077lX) pairCreate.second);
                            this.A0F = true;
                        } else if (i15 == 1701671783) {
                            C6OJ c6oj6 = c51420Ot2.A00;
                            if (this.A0I.length != 0) {
                                int iA0C2 = AbstractC50865Og0.A0C(c6oj6, 8);
                                byte[] bArr2 = Ok1.A00;
                                int i18 = (iA0C2 >> 24) & 255;
                                if (i18 == 0) {
                                    i4 = 0;
                                    strA04 = C6OJ.A04(c6oj6);
                                    AbstractC116205dI.A01(strA04);
                                    strA042 = C6OJ.A04(c6oj6);
                                    AbstractC116205dI.A01(strA042);
                                    long jA0L4 = c6oj6.A0L();
                                    jA0D = Util.A0D(c6oj6.A0L(), jA0L4);
                                    long j12 = this.A0B;
                                    jA0D2 = j12 != -9223372036854775807L ? j12 + jA0D : -9223372036854775807L;
                                    jA0I = AbstractC50866Og1.A0I(c6oj6, jA0L4);
                                    jA0L = c6oj6.A0L();
                                } else if (i18 != 1) {
                                    AbstractC116545dq.A04("FragmentedMp4Extractor", AbstractC10760Rg.A0V("Skipping unsupported emsg version: ", i18));
                                } else {
                                    long jA0L5 = c6oj6.A0L();
                                    jA0D2 = Util.A0D(c6oj6.A0M(), jA0L5);
                                    jA0I = AbstractC50866Og1.A0I(c6oj6, jA0L5);
                                    jA0L = c6oj6.A0L();
                                    i4 = 0;
                                    strA04 = C6OJ.A04(c6oj6);
                                    AbstractC116205dI.A01(strA04);
                                    strA042 = C6OJ.A04(c6oj6);
                                    AbstractC116205dI.A01(strA042);
                                    jA0D = -9223372036854775807L;
                                }
                                int iA05 = c6oj6.A05();
                                byte[] bArr3 = new byte[iA05];
                                c6oj6.A0a(bArr3, i4, iA05);
                                C54209QyN c54209QyN = new C54209QyN();
                                c54209QyN.A02 = strA04;
                                c54209QyN.A03 = strA042;
                                c54209QyN.A00 = jA0I;
                                c54209QyN.A01 = jA0L;
                                c54209QyN.A04 = bArr3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = i4;
                                C6OJ c6ojA0P = AbstractC50865Og0.A0P(this.A0R.A00(c54209QyN));
                                int iA052 = c6ojA0P.A05();
                                for (InterfaceC55965RtN interfaceC55965RtN : this.A0I) {
                                    c6ojA0P.A0X(i4);
                                    interfaceC55965RtN.CtJ(c6ojA0P, iA052);
                                }
                                ArrayDeque arrayDeque4 = this.A0T;
                                if (jA0D2 == -9223372036854775807L) {
                                    c52519Pom = new C52519Pom();
                                    c52519Pom.A01 = jA0D;
                                    c52519Pom.A02 = true;
                                } else if (arrayDeque4.isEmpty()) {
                                    for (InterfaceC55965RtN interfaceC55965RtN2 : this.A0I) {
                                        interfaceC55965RtN2.CtS(null, 1, iA052, i4, jA0D2);
                                    }
                                } else {
                                    c52519Pom = new C52519Pom();
                                    c52519Pom.A01 = jA0D2;
                                    c52519Pom.A02 = i4;
                                }
                                c52519Pom.A00 = iA052;
                                C$StoreFenceHelper.DUMMY_VOLATILE = i4;
                                arrayDeque4.addLast(c52519Pom);
                                this.A03 += iA052;
                            }
                        }
                    } else {
                        ((C51421Ot3) arrayDeque3.peek()).A02.add(c51420Ot2);
                    }
                } else {
                    C6OG c6og5 = (C6OG) interfaceC56107Rw7;
                    c6og = c6og5;
                    c6og5.DB6(i13, false);
                }
                j = c6og.A02;
                while (true) {
                    arrayDeque = this.A0S;
                    if (!arrayDeque.isEmpty() || ((C51421Ot3) arrayDeque.peek()).A00 != j) {
                        break;
                    }
                    C51421Ot3 c51421Ot3 = (C51421Ot3) arrayDeque.pop();
                    int i19 = ((QMJ) c51421Ot3).A00;
                    if (i19 == 1836019574) {
                        int i20 = 0;
                        DrmInitData drmInitDataA00 = A00(c51421Ot3.A02);
                        C51421Ot3 c51421Ot3A00 = c51421Ot3.A00(1836475768);
                        AbstractC116205dI.A01(c51421Ot3A00);
                        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
                        List list2 = c51421Ot3A00.A02;
                        int size3 = list2.size();
                        long jA0H = -9223372036854775807L;
                        for (int i21 = 0; i21 < size3; i21++) {
                            C51420Ot2 c51420Ot22 = (C51420Ot2) list2.get(i21);
                            if (((QMJ) c51420Ot22).A00 == 1953654136) {
                                C6OJ c6oj7 = c51420Ot22.A00;
                                int iA0C3 = AbstractC50865Og0.A0C(c6oj7, 12);
                                int iA064 = c6oj7.A06() - 1;
                                int iA065 = c6oj7.A06();
                                int iA066 = c6oj7.A06();
                                int iA067 = c6oj7.A06();
                                Integer numValueOf = Integer.valueOf(iA0C3);
                                C52576Ppj c52576Ppj = new C52576Ppj();
                                c52576Ppj.A02 = iA064;
                                c52576Ppj.A00 = iA065;
                                c52576Ppj.A03 = iA066;
                                c52576Ppj.A01 = iA067;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                Pair pairCreate2 = Pair.create(numValueOf, c52576Ppj);
                                sparseArrayA0f.put(AbstractC50864Ofz.A07(pairCreate2), pairCreate2.second);
                            } else if (((QMJ) c51420Ot22).A00 == 1835362404) {
                                C6OJ c6oj8 = c51420Ot22.A00;
                                int iA0C4 = AbstractC50865Og0.A0C(c6oj8, 8);
                                byte[] bArr4 = Ok1.A00;
                                jA0H = AbstractC50866Og1.A0H(c6oj8, (iA0C4 >> 24) & 255);
                            }
                        }
                        ArrayList arrayListA03 = Ok1.A03(drmInitDataA00, c51421Ot3, new C6OX(), new C54617RDz(this, 0), jA0H, false);
                        int size4 = arrayListA03.size();
                        SparseArray sparseArray2 = this.A0K;
                        if (sparseArray2.size() != 0) {
                            AbstractC116205dI.A06(sparseArray2.size() == size4);
                            while (i20 < size4) {
                                C133316Oh c133316Oh = (C133316Oh) arrayListA03.get(i20);
                                int i22 = c133316Oh.A03.A00;
                                C52884Pv6 c52884Pv6 = (C52884Pv6) sparseArray2.get(i22);
                                if (sparseArrayA0f.size() == 1) {
                                    objValueAt = sparseArrayA0f.valueAt(0);
                                } else {
                                    objValueAt = sparseArrayA0f.get(i22);
                                    AbstractC116205dI.A01(objValueAt);
                                }
                                c52884Pv6.A0A = c133316Oh;
                                c52884Pv6.A08 = (C52576Ppj) objValueAt;
                                c52884Pv6.A07.AVT(c133316Oh.A03.A08);
                                c52884Pv6.A02();
                                i20++;
                            }
                        } else {
                            while (i20 < size4) {
                                C133316Oh c133316Oh2 = (C133316Oh) arrayListA03.get(i20);
                                C133296Of c133296Of = c133316Oh2.A03;
                                InterfaceC55965RtN interfaceC55965RtNDFP = this.A0D.DFP(i20, c133296Of.A03);
                                long j13 = c133296Of.A04;
                                interfaceC55965RtNDFP.AQB(j13);
                                int i23 = c133296Of.A00;
                                if (sparseArrayA0f.size() == 1) {
                                    objValueAt2 = sparseArrayA0f.valueAt(0);
                                } else {
                                    objValueAt2 = sparseArrayA0f.get(i23);
                                    AbstractC116205dI.A01(objValueAt2);
                                }
                                C52576Ppj c52576Ppj2 = (C52576Ppj) objValueAt2;
                                C52884Pv6 c52884Pv62 = new C52884Pv6();
                                c52884Pv62.A07 = interfaceC55965RtNDFP;
                                c52884Pv62.A0A = c133316Oh2;
                                c52884Pv62.A08 = c52576Ppj2;
                                c52884Pv62.A09 = new QL9();
                                c52884Pv62.A06 = AbstractC50863Ofy.A0Q();
                                c52884Pv62.A05 = AbstractC50863Ofy.A0R(1);
                                c52884Pv62.A04 = AbstractC50863Ofy.A0Q();
                                c52884Pv62.A0A = c133316Oh2;
                                c52884Pv62.A08 = c52576Ppj2;
                                interfaceC55965RtNDFP.AVT(c133316Oh2.A03.A08);
                                c52884Pv62.A02();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                sparseArray2.put(i23, c52884Pv62);
                                this.A08 = Math.max(this.A08, j13);
                                i20++;
                            }
                            this.A0D.ARX();
                        }
                    } else if (i19 == 1836019558) {
                        SparseArray sparseArray3 = this.A0K;
                        byte[] bArr5 = this.A0V;
                        List list3 = c51421Ot3.A01;
                        int size5 = list3.size();
                        for (int i24 = 0; i24 < size5; i24++) {
                            C51421Ot3 c51421Ot32 = (C51421Ot3) list3.get(i24);
                            if (((QMJ) c51421Ot32).A00 == 1953653094) {
                                C51420Ot2 c51420Ot2A013 = c51421Ot32.A01(1952868452);
                                AbstractC116205dI.A01(c51420Ot2A013);
                                C6OJ c6oj9 = c51420Ot2A013.A00;
                                int iA0C5 = AbstractC50865Og0.A0C(c6oj9, 8);
                                byte[] bArr6 = Ok1.A00;
                                int i25 = iA0C5 & 16777215;
                                C52884Pv6 c52884Pv63 = (C52884Pv6) sparseArray3.get(c6oj9.A06());
                                if (c52884Pv63 == null) {
                                    continue;
                                } else {
                                    if ((i25 & 1) != 0) {
                                        long jA0M4 = c6oj9.A0M();
                                        QL9 ql92 = c52884Pv63.A09;
                                        ql92.A03 = jA0M4;
                                        ql92.A02 = jA0M4;
                                    }
                                    C52576Ppj c52576Ppj3 = c52884Pv63.A08;
                                    int iA068 = (i25 & 2) != 0 ? c6oj9.A06() - 1 : c52576Ppj3.A02;
                                    int iA069 = (i25 & 8) != 0 ? c6oj9.A06() : c52576Ppj3.A00;
                                    int iA0610 = (i25 & 16) != 0 ? c6oj9.A06() : c52576Ppj3.A03;
                                    int iA0611 = (i25 & 32) != 0 ? c6oj9.A06() : c52576Ppj3.A01;
                                    QL9 ql93 = c52884Pv63.A09;
                                    C52576Ppj c52576Ppj4 = new C52576Ppj();
                                    c52576Ppj4.A02 = iA068;
                                    c52576Ppj4.A00 = iA069;
                                    c52576Ppj4.A03 = iA0610;
                                    c52576Ppj4.A01 = iA0611;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    ql93.A05 = c52576Ppj4;
                                    long j14 = ql93.A04;
                                    boolean z3 = ql93.A08;
                                    c52884Pv63.A02();
                                    c52884Pv63.A0B = true;
                                    C51420Ot2 c51420Ot2A014 = c51421Ot32.A01(1952867444);
                                    if (c51420Ot2A014 != null) {
                                        C6OJ c6oj10 = c51420Ot2A014.A00;
                                        ql93.A04 = AbstractC50866Og1.A07(c6oj10) == 1 ? c6oj10.A0M() : c6oj10.A0L();
                                        ql93.A08 = true;
                                    } else {
                                        ql93.A04 = j14;
                                        ql93.A08 = z3;
                                    }
                                    List list4 = c51421Ot32.A02;
                                    int size6 = list4.size();
                                    int i26 = 0;
                                    int i27 = 0;
                                    int i28 = 0;
                                    for (int i29 = 0; i29 < size6; i29++) {
                                        C51420Ot2 c51420Ot23 = (C51420Ot2) list4.get(i29);
                                        if (((QMJ) c51420Ot23).A00 == 1953658222 && (iA0A = AbstractC50865Og0.A0A(c51420Ot23.A00, 12)) > 0) {
                                            i28 += iA0A;
                                            i27++;
                                        }
                                    }
                                    c52884Pv63.A02 = 0;
                                    c52884Pv63.A00 = 0;
                                    c52884Pv63.A01 = 0;
                                    ql93.A01 = i27;
                                    ql93.A00 = i28;
                                    if (ql93.A0B.length < i27) {
                                        ql93.A0D = new long[i27];
                                        ql93.A0B = new int[i27];
                                    }
                                    if (ql93.A0A.length < i28) {
                                        int i30 = (i28 * AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS) / 100;
                                        ql93.A0A = new int[i30];
                                        ql93.A0C = new long[i30];
                                        ql93.A0F = new boolean[i30];
                                        ql93.A0E = new boolean[i30];
                                    }
                                    int i31 = 0;
                                    int i32 = 0;
                                    while (true) {
                                        int i33 = i26;
                                        if (i33 < size6) {
                                            C51420Ot2 c51420Ot24 = (C51420Ot2) list4.get(i33);
                                            if (((QMJ) c51420Ot24).A00 == 1953658222) {
                                                int i34 = i31 + 1;
                                                C6OJ c6oj11 = c51420Ot24.A00;
                                                int iA0C6 = AbstractC50865Og0.A0C(c6oj11, 8) & 16777215;
                                                C133296Of c133296Of2 = c52884Pv63.A0A.A03;
                                                C52576Ppj c52576Ppj5 = ql93.A05;
                                                ql93.A0B[i31] = c6oj11.A0E();
                                                long[] jArr7 = ql93.A0D;
                                                long j15 = ql93.A03;
                                                jArr7[i31] = j15;
                                                if ((iA0C6 & 1) != 0) {
                                                    jArr7[i31] = j15 + c6oj11.A06();
                                                }
                                                boolean zA1N = AnonymousClass001.A1N(iA0C6 & 4);
                                                int i35 = c52576Ppj5.A01;
                                                int iA0612 = i35;
                                                if (zA1N) {
                                                    iA0612 = c6oj11.A06();
                                                }
                                                boolean zA1N2 = AnonymousClass001.A1N(iA0C6 & 256);
                                                boolean zA1N3 = AnonymousClass001.A1N(iA0C6 & 512);
                                                boolean zA1N4 = AnonymousClass001.A1N(iA0C6 & 1024);
                                                boolean zA1N5 = AnonymousClass001.A1N(iA0C6 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                                                long[] jArr8 = c133296Of2.A09;
                                                if (jArr8 == null || jArr8.length != 1 || (jArr3 = c133296Of2.A0A) == null) {
                                                    j2 = 0;
                                                    int[] iArr2 = ql93.A0A;
                                                    long[] jArr9 = ql93.A0C;
                                                    boolean[] zArr = ql93.A0F;
                                                    i8 = i32 + ql93.A0B[i31];
                                                    long j16 = c133296Of2.A07;
                                                    long j17 = ql93.A04;
                                                    while (i32 < i8) {
                                                        iA0E = zA1N2 ? c6oj11.A06() : c52576Ppj5.A00;
                                                        if (iA0E < 0) {
                                                            sbA0k = AnonymousClass001.A0k();
                                                            str2 = "Unexpected negative value: ";
                                                            break loop0;
                                                        }
                                                        int iA0613 = zA1N3 ? c6oj11.A06() : c52576Ppj5.A03;
                                                        if (iA0613 < 0) {
                                                            sbA0k = AnonymousClass001.A0k();
                                                            sbA0k.append("Unexpected negative value: ");
                                                            sbA0k.append(iA0613);
                                                            break loop0;
                                                        }
                                                        if (zA1N4) {
                                                            iA06 = c6oj11.A06();
                                                            z = zA1N;
                                                        } else if (i32 == 0) {
                                                            z = true;
                                                            iA06 = iA0612;
                                                            if (!zA1N) {
                                                                z = zA1N;
                                                                iA06 = i35;
                                                            }
                                                        }
                                                        if (zA1N5) {
                                                            iA062 = c6oj11.A06();
                                                            zA1N5 = true;
                                                        } else {
                                                            zA1N5 = false;
                                                            iA062 = 0;
                                                        }
                                                        jArr9[i32] = Util.A0D((iA062 + j17) - j2, j16);
                                                        if (!ql93.A08) {
                                                            jArr9[i32] = jArr9[i32] + c52884Pv63.A0A.A02;
                                                        }
                                                        iArr2[i32] = iA0613;
                                                        zArr[i32] = AnonymousClass001.A1O((iA06 >> 16) & 1);
                                                        j17 += iA0E;
                                                        i32++;
                                                        zA1N = z;
                                                    }
                                                    ql93.A04 = j17;
                                                    i32 = i8;
                                                    i31 = i34;
                                                } else {
                                                    long j18 = jArr8[0];
                                                    if (j18 == 0 || Util.A0D(j18 + jArr3[0], c133296Of2.A06) >= c133296Of2.A04) {
                                                        j2 = c133296Of2.A0A[0];
                                                    }
                                                    int[] iArr22 = ql93.A0A;
                                                    long[] jArr92 = ql93.A0C;
                                                    boolean[] zArr2 = ql93.A0F;
                                                    i8 = i32 + ql93.A0B[i31];
                                                    long j162 = c133296Of2.A07;
                                                    long j172 = ql93.A04;
                                                    while (i32 < i8) {
                                                    }
                                                    ql93.A04 = j172;
                                                    i32 = i8;
                                                    i31 = i34;
                                                }
                                            }
                                            i26++;
                                        } else {
                                            C133296Of c133296Of3 = c52884Pv63.A0A.A03;
                                            C52576Ppj c52576Ppj6 = ql93.A05;
                                            AbstractC116205dI.A01(c52576Ppj6);
                                            int i36 = c52576Ppj6.A02;
                                            C133256Oa[] c133256OaArr = c133296Of3.A0B;
                                            C133256Oa c133256Oa2 = c133256OaArr == null ? null : c133256OaArr[i36];
                                            C51420Ot2 c51420Ot2A015 = c51421Ot32.A01(1935763834);
                                            if (c51420Ot2A015 != null) {
                                                AbstractC116205dI.A01(c133256Oa2);
                                                C6OJ c6oj12 = c51420Ot2A015.A00;
                                                int i37 = c133256Oa2.A00;
                                                if ((AbstractC50865Og0.A0C(c6oj12, 8) & 16777215 & 1) == 1) {
                                                    c6oj12.A0Y(8);
                                                }
                                                int iA0B = c6oj12.A0B();
                                                int iA0E2 = c6oj12.A0E();
                                                iA0E = ql93.A00;
                                                if (iA0E2 > iA0E) {
                                                    sbA0k = AnonymousClass001.A0k();
                                                    sbA0k.append("Saiz sample count ");
                                                    sbA0k.append(iA0E2);
                                                    str2 = " is greater than fragment sample count";
                                                    break loop0;
                                                }
                                                if (iA0B == 0) {
                                                    boolean[] zArr3 = ql93.A0E;
                                                    i7 = 0;
                                                    for (int i38 = 0; i38 < iA0E2; i38++) {
                                                        int iA0B2 = c6oj12.A0B();
                                                        i7 += iA0B2;
                                                        zArr3[i38] = AbstractC165627oS.A1W(iA0B2, i37);
                                                    }
                                                } else {
                                                    boolean z4 = iA0B > i37;
                                                    i7 = iA0B * iA0E2;
                                                    Arrays.fill(ql93.A0E, 0, iA0E2, z4);
                                                }
                                                Arrays.fill(ql93.A0E, iA0E2, ql93.A00, false);
                                                if (i7 > 0) {
                                                    ql93.A0G.A0V(i7);
                                                    ql93.A07 = true;
                                                    ql93.A09 = true;
                                                }
                                                c51420Ot2A01 = c51421Ot32.A01(1935763823);
                                                if (c51420Ot2A01 != null) {
                                                    C6OJ c6oj13 = c51420Ot2A01.A00;
                                                    int iA0C7 = AbstractC50865Og0.A0C(c6oj13, 8);
                                                    if ((iA0C7 & 16777215 & 1) == 1) {
                                                        c6oj13.A0Y(8);
                                                    }
                                                    iA0E = c6oj13.A0E();
                                                    if (iA0E != 1) {
                                                        sbA0k = AnonymousClass001.A0k();
                                                        str2 = "Unexpected saio entry count: ";
                                                        break loop0;
                                                    }
                                                    ql93.A02 += AbstractC50866Og1.A0H(c6oj13, (iA0C7 >> 24) & 255);
                                                }
                                                c51420Ot2A012 = c51421Ot32.A01(1936027235);
                                                if (c51420Ot2A012 != null) {
                                                    A01(c51420Ot2A012.A00, ql93, 0);
                                                }
                                                String str3 = c133256Oa2 == null ? c133256Oa2.A02 : null;
                                                byte[] bArr7 = null;
                                                c6oj = null;
                                                C6OJ c6oj14 = null;
                                                i5 = 0;
                                                while (true) {
                                                    list = c51421Ot32.A02;
                                                    if (i5 < list.size()) {
                                                        break;
                                                    }
                                                    C51420Ot2 c51420Ot25 = (C51420Ot2) list.get(i5);
                                                    C6OJ c6oj15 = c51420Ot25.A00;
                                                    if (((QMJ) c51420Ot25).A00 == 1935828848) {
                                                        if (AbstractC50865Og0.A0C(c6oj15, 12) == 1936025959) {
                                                            c6oj = c6oj15;
                                                        }
                                                    } else if (((QMJ) c51420Ot25).A00 == 1936158820 && AbstractC50865Og0.A0C(c6oj15, 12) == 1936025959) {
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
                                                    int i39 = (iA0B3 & 240) >> 4;
                                                    int i40 = iA0B3 & 15;
                                                    if (c6oj14.A0B() == 1) {
                                                        int iA0B4 = c6oj14.A0B();
                                                        byte[] bArr8 = new byte[16];
                                                        c6oj14.A0a(bArr8, 0, 16);
                                                        if (iA0B4 == 0) {
                                                            int iA0B5 = c6oj14.A0B();
                                                            bArr7 = new byte[iA0B5];
                                                            c6oj14.A0a(bArr7, 0, iA0B5);
                                                        }
                                                        ql93.A07 = true;
                                                        ql93.A06 = new C133256Oa(str3, bArr8, bArr7, iA0B4, i39, i40, true);
                                                    }
                                                }
                                                List list5 = c51421Ot32.A02;
                                                size = list5.size();
                                                for (i6 = 0; i6 < size; i6++) {
                                                    C51420Ot2 c51420Ot26 = (C51420Ot2) list5.get(i6);
                                                    if (((QMJ) c51420Ot26).A00 == 1970628964) {
                                                        C6OJ c6oj16 = c51420Ot26.A00;
                                                        c6oj16.A0X(8);
                                                        c6oj16.A0a(bArr5, 0, 16);
                                                        if (Arrays.equals(bArr5, A0X)) {
                                                            A01(c6oj16, ql93, 16);
                                                        }
                                                    }
                                                }
                                            } else {
                                                c51420Ot2A01 = c51421Ot32.A01(1935763823);
                                                if (c51420Ot2A01 != null) {
                                                }
                                                c51420Ot2A012 = c51421Ot32.A01(1936027235);
                                                if (c51420Ot2A012 != null) {
                                                }
                                                if (c133256Oa2 == null) {
                                                }
                                                byte[] bArr72 = null;
                                                c6oj = null;
                                                C6OJ c6oj142 = null;
                                                i5 = 0;
                                                while (true) {
                                                    list = c51421Ot32.A02;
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
                                                List list52 = c51421Ot32.A02;
                                                size = list52.size();
                                                while (i6 < size) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        DrmInitData drmInitDataA002 = A00(c51421Ot3.A02);
                        if (drmInitDataA002 != null) {
                            int size7 = sparseArray3.size();
                            for (int i41 = 0; i41 < size7; i41++) {
                                C52884Pv6 c52884Pv64 = (C52884Pv6) sparseArray3.valueAt(i41);
                                C133296Of c133296Of4 = c52884Pv64.A0A.A03;
                                int i42 = c52884Pv64.A09.A05.A02;
                                C133256Oa[] c133256OaArr2 = c133296Of4.A0B;
                                DrmInitData drmInitDataA003 = drmInitDataA002.A00((c133256OaArr2 == null || (c133256Oa = c133256OaArr2[i42]) == null) ? null : c133256Oa.A02);
                                C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c52884Pv64.A0A.A03.A08);
                                c133136NoA0N.A00(drmInitDataA003);
                                c52884Pv64.A07.AVT(AbstractC50863Ofy.A0O(c133136NoA0N));
                            }
                        }
                        long j19 = this.A0A;
                        if (j19 != -9223372036854775807L) {
                            int size8 = sparseArray3.size();
                            for (int i43 = 0; i43 < size8; i43++) {
                                C52884Pv6 c52884Pv65 = (C52884Pv6) sparseArray3.valueAt(i43);
                                int i44 = c52884Pv65.A01;
                                while (true) {
                                    QL9 ql94 = c52884Pv65.A09;
                                    if (i44 >= ql94.A00 || ql94.A0C[i44] > j19) {
                                        break;
                                    }
                                    if (ql94.A0F[i44]) {
                                        c52884Pv65.A03 = i44;
                                    }
                                    i44++;
                                }
                            }
                            this.A0A = -9223372036854775807L;
                        }
                    } else if (!arrayDeque.isEmpty()) {
                        ((C51421Ot3) arrayDeque.peek()).A01.add(c51421Ot3);
                    }
                }
                this.A02 = 0;
                this.A00 = 0;
            } else if (i9 != 2) {
                C52884Pv6 c52884Pv66 = this.A0E;
                if (c52884Pv66 != null) {
                    break;
                }
                SparseArray sparseArray4 = this.A0K;
                int size9 = sparseArray4.size();
                c52884Pv66 = null;
                long j20 = Long.MAX_VALUE;
                for (int i45 = 0; i45 < size9; i45++) {
                    C52884Pv6 c52884Pv67 = (C52884Pv6) sparseArray4.valueAt(i45);
                    if ((c52884Pv67.A0B || c52884Pv67.A01 != c52884Pv67.A0A.A01) && (!c52884Pv67.A0B || c52884Pv67.A02 != c52884Pv67.A09.A01)) {
                        if (c52884Pv67.A0B) {
                            jArr2 = c52884Pv67.A09.A0D;
                            i2 = c52884Pv67.A02;
                        } else {
                            jArr2 = c52884Pv67.A0A.A06;
                            i2 = c52884Pv67.A01;
                        }
                        long j21 = jArr2[i2];
                        if (j21 < j20) {
                            c52884Pv66 = c52884Pv67;
                            j20 = j21;
                        }
                    }
                }
                if (c52884Pv66 == null) {
                    C6OG c6og6 = (C6OG) interfaceC56107Rw7;
                    int i46 = (int) (this.A09 - c6og6.A02);
                    if (i46 < 0) {
                        String str4 = "Offset to end of mdat was negative.";
                        break;
                    }
                    c6og6.DB6(i46, false);
                    this.A02 = 0;
                    this.A00 = 0;
                } else {
                    if (c52884Pv66.A0B) {
                        jArr = c52884Pv66.A09.A0D;
                        i = c52884Pv66.A02;
                    } else {
                        jArr = c52884Pv66.A0A.A06;
                        i = c52884Pv66.A01;
                    }
                    C6OG c6og7 = (C6OG) interfaceC56107Rw7;
                    int i47 = (int) (jArr[i] - c6og7.A02);
                    if (i47 < 0) {
                        AbstractC116545dq.A04("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                        i47 = 0;
                    }
                    c6og7.DB6(i47, false);
                    this.A0E = c52884Pv66;
                }
            } else {
                SparseArray sparseArray5 = this.A0K;
                int size10 = sparseArray5.size();
                long j22 = Long.MAX_VALUE;
                C52884Pv6 c52884Pv68 = null;
                for (int i48 = 0; i48 < size10; i48++) {
                    QL9 ql95 = ((C52884Pv6) sparseArray5.valueAt(i48)).A09;
                    if (ql95.A09 && ql95.A02 < j22) {
                        j22 = ql95.A02;
                        c52884Pv68 = (C52884Pv6) sparseArray5.valueAt(i48);
                    }
                }
                if (c52884Pv68 == null) {
                    i3 = 3;
                    this.A02 = i3;
                } else {
                    C6OG c6og8 = (C6OG) interfaceC56107Rw7;
                    int i49 = (int) (j22 - c6og8.A02);
                    if (i49 < 0) {
                        throw AbstractC50864Ofz.A0Y("Offset to encryption data was negative.", null);
                    }
                    c6og8.DB6(i49, false);
                    QL9 ql96 = c52884Pv68.A09;
                    C6OJ c6oj17 = ql96.A0G;
                    interfaceC56107Rw7.readFully(c6oj17.A02, 0, c6oj17.A00);
                    c6oj17.A0X(0);
                    ql96.A09 = false;
                }
            }
        }
        throw C152217Ae.A01(str);
    }

    @Override // p000X.InterfaceC164687mb
    public void CuT(long j, long j2) {
        SparseArray sparseArray = this.A0K;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((C52884Pv6) sparseArray.valueAt(i)).A02();
        }
        this.A0T.clear();
        this.A03 = 0;
        this.A0A = j2;
        this.A0S.clear();
        this.A02 = 0;
        this.A00 = 0;
    }

    @Override // p000X.InterfaceC164687mb
    public boolean DBE(InterfaceC56107Rw7 interfaceC56107Rw7) {
        return C6OU.A00(interfaceC56107Rw7, true) == null;
    }

    @Override // p000X.InterfaceC164687mb
    public void release() {
    }

    public R0R() {
        this(null, Collections.emptyList(), 0);
    }
}

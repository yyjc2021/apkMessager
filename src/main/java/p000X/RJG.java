package p000X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.facebook.common.dextricks.Constants;
import com.facebook.forker.Process;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RJG implements InterfaceC55844Rqr {
    public final int A00;
    public final /* synthetic */ RI1 A04;
    public final C133336Oj A03 = new C133336Oj(new byte[5]);
    public final SparseArray A01 = AbstractC36435HSq.A0f();
    public final SparseIntArray A02 = new SparseIntArray();

    public RJG(RI1 ri1, int i) {
        this.A04 = ri1;
        this.A00 = i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x006f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024c  */
    @Override // p000X.InterfaceC55844Rqr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHt(C6OJ c6oj) {
        C52781PtH c52781PtH;
        InterfaceC55947Rt1 rja;
        Object rji;
        RJD rjd;
        String str;
        int iA00;
        int i;
        if (c6oj.A0B() == 2) {
            RI1 ri1 = this.A04;
            QS1 qs1 = (QS1) ri1.A0E.get(0);
            if ((c6oj.A0B() & 128) != 0) {
                int iA0A = AbstractC50863Ofy.A0A(c6oj, 1);
                c6oj.A0Y(3);
                C133336Oj c133336Oj = this.A03;
                c6oj.A0a(c133336Oj.A03, 0, 2);
                c133336Oj.A06(0);
                c133336Oj.A07(3);
                ri1.A01 = c133336Oj.A03(13);
                c6oj.A0a(c133336Oj.A03, 0, 2);
                c133336Oj.A06(0);
                c133336Oj.A07(4);
                c6oj.A0Y(c133336Oj.A03(12));
                SparseArray sparseArray = this.A01;
                sparseArray.clear();
                SparseIntArray sparseIntArray = this.A02;
                sparseIntArray.clear();
                int iA05 = c6oj.A05();
                while (iA05 > 0) {
                    c6oj.A0a(c133336Oj.A03, 0, 5);
                    c133336Oj.A06(0);
                    int iA03 = c133336Oj.A03(8);
                    int iA08 = AbstractC50865Og0.A08(c133336Oj, 3, 13);
                    int iA082 = AbstractC50865Og0.A08(c133336Oj, 4, 12);
                    int i2 = c6oj.A01;
                    int i3 = i2 + iA082;
                    String strTrim = null;
                    ArrayList arrayListA0t = null;
                    int i4 = -1;
                    int iA0B = 0;
                    while (c6oj.A01 < i3) {
                        int iA0B2 = c6oj.A0B();
                        int iA0B3 = c6oj.A01 + c6oj.A0B();
                        if (iA0B3 <= i3) {
                            if (iA0B2 == 5) {
                                long jA0L = c6oj.A0L();
                                if (jA0L == 1094921523) {
                                    i4 = 129;
                                } else if (jA0L == 1161904947) {
                                    i4 = 135;
                                } else if (jA0L == 1094921524) {
                                    i4 = 172;
                                } else if (jA0L == 1212503619) {
                                    i4 = 36;
                                }
                            } else if (iA0B2 != 106) {
                                if (iA0B2 != 122) {
                                    if (iA0B2 == 127) {
                                        int iA0B4 = c6oj.A0B();
                                        if (iA0B4 != 21) {
                                            if (iA0B4 == 14) {
                                                i4 = 136;
                                            } else if (iA0B4 == 33) {
                                                i4 = 139;
                                            }
                                        }
                                    } else if (iA0B2 == 123) {
                                        i4 = 138;
                                    } else if (iA0B2 == 10) {
                                        strTrim = c6oj.A0Q(StandardCharsets.UTF_8, 3).trim();
                                        iA0B = c6oj.A0B();
                                    } else if (iA0B2 == 89) {
                                        arrayListA0t = AnonymousClass001.A0t();
                                        while (c6oj.A01 < iA0B3) {
                                            String strTrim2 = c6oj.A0Q(StandardCharsets.UTF_8, 3).trim();
                                            c6oj.A0B();
                                            byte[] bArr = new byte[4];
                                            c6oj.A0a(bArr, 0, 4);
                                            C52507PoZ c52507PoZ = new C52507PoZ();
                                            c52507PoZ.A00 = strTrim2;
                                            c52507PoZ.A01 = bArr;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA0t.add(c52507PoZ);
                                        }
                                        i4 = 89;
                                    } else if (iA0B2 == 111) {
                                        i4 = 257;
                                    }
                                }
                            }
                            c6oj.A0Y(iA0B3 - c6oj.A01);
                        } else {
                            c6oj.A0X(i3);
                            byte[] bArrCopyOfRange = Arrays.copyOfRange(c6oj.A02, i2, i3);
                            c52781PtH = new C52781PtH();
                            c52781PtH.A01 = i4;
                            c52781PtH.A02 = strTrim;
                            c52781PtH.A00 = iA0B;
                            c52781PtH.A03 = arrayListA0t != null ? Collections.emptyList() : Collections.unmodifiableList(arrayListA0t);
                            c52781PtH.A04 = bArrCopyOfRange;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (iA03 != 6 || iA03 == 5) {
                                iA03 = c52781PtH.A01;
                            }
                            iA05 -= iA082 + 5;
                            if (ri1.A09.get(iA08)) {
                                C53969Qk6 c53969Qk6 = ri1.A0C;
                                if (iA03 == 2) {
                                    rja = new RJA(C53969Qk6.A01(c53969Qk6, c52781PtH), "video/mp2t");
                                    rji = new RJI(rja);
                                    sparseIntArray.put(iA08, iA08);
                                    sparseArray.put(iA08, rji);
                                } else {
                                    if (iA03 == 3 || iA03 == 4) {
                                        rja = new RJ7(c52781PtH.A02, c52781PtH.A00(), "video/mp2t");
                                    } else {
                                        if (iA03 != 21) {
                                            rji = null;
                                            if (iA03 != 27) {
                                                if (iA03 == 36) {
                                                    C52775PtB c52775PtBA00 = C53969Qk6.A00(c53969Qk6, c52781PtH);
                                                    RJD rjd2 = new RJD();
                                                    rjd2.A08 = c52775PtBA00;
                                                    rjd2.A09 = "video/mp2t";
                                                    rjd2.A0A = new boolean[3];
                                                    rjd2.A07 = new C53601QQz(32);
                                                    rjd2.A05 = new C53601QQz(33);
                                                    rjd2.A03 = new C53601QQz(34);
                                                    rjd2.A04 = new C53601QQz(39);
                                                    rjd2.A06 = new C53601QQz(40);
                                                    rjd2.A00 = -9223372036854775807L;
                                                    rjd2.A01 = AbstractC50863Ofy.A0Q();
                                                    rjd = rjd2;
                                                } else if (iA03 == 45) {
                                                    RJB rjb = new RJB();
                                                    rjb.A0G = "video/mp2t";
                                                    rjb.A07 = 0;
                                                    rjb.A0D = new C6OJ(new byte[15], 2);
                                                    rjb.A0B = new C133336Oj();
                                                    rjb.A0C = AbstractC50863Ofy.A0Q();
                                                    rjb.A0F = new QJE();
                                                    rjb.A05 = Process.WAIT_RESULT_STOPPED;
                                                    rjb.A06 = -1;
                                                    rjb.A0A = -1L;
                                                    rjb.A0L = true;
                                                    rjb.A0K = true;
                                                    rjb.A00 = -9.223372036854776E18d;
                                                    rjb.A01 = -9.223372036854776E18d;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    rji = new RJI(rjb);
                                                } else if (iA03 == 89) {
                                                    List list = c52781PtH.A03;
                                                    RJ1 rj1 = new RJ1();
                                                    rj1.A03 = list;
                                                    rj1.A02 = "video/mp2t";
                                                    rj1.A05 = new InterfaceC56102Rvs[list.size()];
                                                    rj1.A01 = -9223372036854775807L;
                                                    rjd = rj1;
                                                } else if (iA03 == 172) {
                                                    rja = new RJ6(c52781PtH.A02, c52781PtH.A00(), "video/mp2t");
                                                } else if (iA03 == 257) {
                                                    String strA00 = AbstractC93724aA.A00(AppLinksTransportProvider.DATAX_OUTGOING_MTU);
                                                    RJE rje = new RJE();
                                                    C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                                                    c133136NoA0M.A01("video/mp2t");
                                                    rje.A00 = AbstractC50863Ofy.A0P(c133136NoA0M, strA00);
                                                    rji = new RJH(rje);
                                                } else if (iA03 == 138) {
                                                    str = c52781PtH.A02;
                                                    iA00 = c52781PtH.A00();
                                                    i = 4096;
                                                    RJ9 rj9 = new RJ9();
                                                    rj9.A0B = AbstractC50865Og0.A0P(new byte[i]);
                                                    rj9.A05 = 0;
                                                    rj9.A09 = -9223372036854775807L;
                                                    rj9.A0G = new AtomicInteger();
                                                    rj9.A01 = -1;
                                                    rj9.A07 = -1;
                                                    rj9.A0F = str;
                                                    rj9.A03 = iA00;
                                                    rj9.A0D = "video/mp2t";
                                                    rjd = rj9;
                                                } else if (iA03 != 139) {
                                                    switch (iA03) {
                                                        case 15:
                                                            rji = new RJI(new RJC(false, c52781PtH.A02, c52781PtH.A00(), "video/mp2t"));
                                                            break;
                                                        case 16:
                                                            C52827Pu6 c52827Pu6A01 = C53969Qk6.A01(c53969Qk6, c52781PtH);
                                                            RJ4 rj4 = new RJ4();
                                                            rj4.A04 = c52827Pu6A01;
                                                            rj4.A05 = "video/mp2t";
                                                            rj4.A06 = new boolean[4];
                                                            QOI qoi = new QOI();
                                                            qoi.A04 = new byte[128];
                                                            rj4.A02 = qoi;
                                                            rj4.A00 = -9223372036854775807L;
                                                            rj4.A03 = new C53601QQz(178);
                                                            rj4.A01 = AbstractC50863Ofy.A0Q();
                                                            rjd = rj4;
                                                            break;
                                                        case 17:
                                                            String str2 = c52781PtH.A02;
                                                            int iA002 = c52781PtH.A00();
                                                            RJ3 rj3 = new RJ3();
                                                            rj3.A0G = str2;
                                                            rj3.A04 = iA002;
                                                            rj3.A0E = "video/mp2t";
                                                            C6OJ c6ojA0R = AbstractC50863Ofy.A0R(1024);
                                                            rj3.A0B = c6ojA0R;
                                                            rj3.A0A = new C133336Oj(c6ojA0R.A02);
                                                            rj3.A08 = -9223372036854775807L;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            rji = new RJI(rj3);
                                                            break;
                                                        default:
                                                            switch (iA03) {
                                                                case 128:
                                                                    break;
                                                                case 129:
                                                                    rja = new RJ5(c52781PtH.A02, c52781PtH.A00(), "video/mp2t");
                                                                    break;
                                                                case 130:
                                                                    break;
                                                                default:
                                                                    switch (iA03) {
                                                                        case 134:
                                                                            RJE rje2 = new RJE();
                                                                            C133136No c133136NoA0M2 = AbstractC50863Ofy.A0M();
                                                                            c133136NoA0M2.A01("video/mp2t");
                                                                            rje2.A00 = AbstractC50863Ofy.A0P(c133136NoA0M2, "application/x-scte35");
                                                                            rji = new RJH(rje2);
                                                                            break;
                                                                    }
                                                            }
                                                    }
                                                } else {
                                                    str = c52781PtH.A02;
                                                    iA00 = c52781PtH.A00();
                                                    i = 5408;
                                                    RJ9 rj92 = new RJ9();
                                                    rj92.A0B = AbstractC50865Og0.A0P(new byte[i]);
                                                    rj92.A05 = 0;
                                                    rj92.A09 = -9223372036854775807L;
                                                    rj92.A0G = new AtomicInteger();
                                                    rj92.A01 = -1;
                                                    rj92.A07 = -1;
                                                    rj92.A0F = str;
                                                    rj92.A03 = iA00;
                                                    rj92.A0D = "video/mp2t";
                                                    rjd = rj92;
                                                }
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                rja = rjd;
                                            } else {
                                                C52775PtB c52775PtBA002 = C53969Qk6.A00(c53969Qk6, c52781PtH);
                                                RJ8 rj8 = new RJ8();
                                                rj8.A06 = c52775PtBA002;
                                                rj8.A07 = "video/mp2t";
                                                rj8.A09 = new boolean[3];
                                                rj8.A05 = new C53601QQz(7);
                                                rj8.A03 = new C53601QQz(8);
                                                rj8.A04 = new C53601QQz(6);
                                                rj8.A00 = -9223372036854775807L;
                                                rj8.A01 = AbstractC50863Ofy.A0Q();
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                rji = new RJI(rj8);
                                            }
                                        } else {
                                            RJ2 rj2 = new RJ2();
                                            rj2.A02 = "video/mp2t";
                                            rj2.A01 = AbstractC50863Ofy.A0R(10);
                                            rj2.A00 = -9223372036854775807L;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            rji = new RJI(rj2);
                                        }
                                        sparseIntArray.put(iA08, iA08);
                                        sparseArray.put(iA08, rji);
                                    }
                                    rji = new RJI(rja);
                                    sparseIntArray.put(iA08, iA08);
                                    sparseArray.put(iA08, rji);
                                }
                            }
                        }
                    }
                    c6oj.A0X(i3);
                    byte[] bArrCopyOfRange2 = Arrays.copyOfRange(c6oj.A02, i2, i3);
                    c52781PtH = new C52781PtH();
                    c52781PtH.A01 = i4;
                    c52781PtH.A02 = strTrim;
                    c52781PtH.A00 = iA0B;
                    c52781PtH.A03 = arrayListA0t != null ? Collections.emptyList() : Collections.unmodifiableList(arrayListA0t);
                    c52781PtH.A04 = bArrCopyOfRange2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (iA03 != 6) {
                        iA03 = c52781PtH.A01;
                    }
                    iA05 -= iA082 + 5;
                    if (ri1.A09.get(iA08)) {
                    }
                }
                int size = sparseIntArray.size();
                for (int i5 = 0; i5 < size; i5++) {
                    int iKeyAt = sparseIntArray.keyAt(i5);
                    int iValueAt = sparseIntArray.valueAt(i5);
                    ri1.A09.put(iKeyAt, true);
                    ri1.A0A.put(iValueAt, true);
                    InterfaceC55894Rrv interfaceC55894Rrv = (InterfaceC55894Rrv) sparseArray.valueAt(i5);
                    if (interfaceC55894Rrv != null) {
                        interfaceC55894Rrv.BTE(qs1, ri1.A03, new C53979QkH(iA0A, iKeyAt, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED));
                        ri1.A08.put(iValueAt, interfaceC55894Rrv);
                    }
                }
                ri1.A08.remove(this.A00);
                ri1.A02 = 0;
                ri1.A03.ARX();
                ri1.A06 = true;
            }
        }
    }

    @Override // p000X.InterfaceC55844Rqr
    public void BTE(QS1 qs1, InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
    }
}

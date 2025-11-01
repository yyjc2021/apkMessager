package p000X;

import android.util.Pair;
import android.util.SparseBooleanArray;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.QzE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54260QzE implements InterfaceC55964RtM, InterfaceC164407m7 {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public C132756Mc A04;
    public C132756Mc A05;
    public C6KV A06;
    public C53877Qho A07;
    public Exception A08;
    public String A09;
    public final C6LS A0A;
    public final InterfaceC55928Rse A0B;
    public final Map A0C;
    public final InterfaceC161197gj A0D;
    public final Map A0E;
    public final boolean A0F;

    public C54260QzE(InterfaceC161197gj interfaceC161197gj, boolean z) {
        this.A0D = interfaceC161197gj;
        this.A0F = z;
        C6N9 c6n9 = new C6N9();
        this.A0B = c6n9;
        this.A0C = AnonymousClass001.A0w();
        this.A0E = AnonymousClass001.A0w();
        this.A07 = C53877Qho.A0e;
        this.A0A = new C6LS();
        this.A06 = C6KV.A03;
        c6n9.A02 = this;
    }

    public static List A00(int i) {
        return i != 0 ? new ArrayList() : Collections.emptyList();
    }

    private boolean A01(C6NM c6nm, String str, int i) {
        return c6nm.A00.A00.get(i) && this.A0B.ABT(c6nm.A00(i), str);
    }

    @Override // p000X.InterfaceC164407m7
    public void BoE(String str) {
        Object obj = this.A0C.get(str);
        AbstractC116205dI.A01(obj);
        C54047Qn2 c54047Qn2 = (C54047Qn2) obj;
        c54047Qn2.A0O = true;
        c54047Qn2.A0P = false;
    }

    @Override // p000X.InterfaceC55964RtM
    public void Br2(C6NK c6nk, int i, long j) {
        this.A02 = i;
        this.A01 = j;
    }

    @Override // p000X.InterfaceC55964RtM
    public void C1o(C6NK c6nk, C6O3 c6o3) {
        int i = c6o3.A02;
        if (i == 2 || i == 0) {
            this.A05 = c6o3.A05;
        } else if (i == 1) {
            this.A04 = c6o3.A05;
        }
    }

    @Override // p000X.InterfaceC55964RtM
    public void C2F(Exception exc) {
        this.A08 = exc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    @Override // p000X.InterfaceC55964RtM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C3i(InterfaceC165017nC interfaceC165017nC, C6NM c6nm) {
        boolean z;
        Ot0 ot0;
        long j;
        long j2;
        C132756Mc c132756Mc;
        C132756Mc c132756Mc2;
        char c;
        C132726Lz c132726Lz;
        SparseBooleanArray sparseBooleanArray = c6nm.A00.A00;
        if (sparseBooleanArray.size() != 0) {
            for (int i = 0; i < sparseBooleanArray.size(); i++) {
                int size = sparseBooleanArray.size();
                if (i < 0 || i >= size) {
                    AbstractC116205dI.A00(i, size);
                }
                int iKeyAt = sparseBooleanArray.keyAt(i);
                C6NK c6nkA00 = c6nm.A00(iKeyAt);
                if (iKeyAt == 0) {
                    this.A0B.DJC(c6nkA00);
                } else {
                    InterfaceC55928Rse interfaceC55928Rse = this.A0B;
                    if (iKeyAt == 11) {
                        interfaceC55928Rse.DJB(c6nkA00, this.A00);
                    } else {
                        interfaceC55928Rse.DJ9(c6nkA00);
                    }
                }
            }
            Map map = this.A0C;
            Iterator itA0v = C18O.A0v(map);
            while (itA0v.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0v);
                C6NK c6nk = null;
                boolean zABT = false;
                for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
                    int size2 = sparseBooleanArray.size();
                    if (i2 < 0 || i2 >= size2) {
                        AbstractC116205dI.A00(i2, size2);
                    }
                    C6NK c6nkA002 = c6nm.A00(sparseBooleanArray.keyAt(i2));
                    boolean zABT2 = this.A0B.ABT(c6nkA002, strA0h);
                    if (c6nk == null || ((zABT2 && !zABT) || (zABT2 == zABT && c6nkA002.A04 > c6nk.A04))) {
                        c6nk = c6nkA002;
                        zABT = zABT2;
                    }
                }
                AbstractC116205dI.A01(c6nk);
                if (!zABT && (c132726Lz = c6nk.A09) != null && c132726Lz.A00()) {
                    Timeline timeline = c6nk.A07;
                    Object obj = c132726Lz.A04;
                    C6LS c6ls = this.A0A;
                    timeline.A0B(c6ls, obj);
                    c6nk = new C6NK(timeline, timeline, new C132726Lz(obj, -1, -1, c132726Lz.A00, c132726Lz.A03), c6nk.A08, c6nk.A01, c6nk.A00, c6nk.A04, Util.A0C(c6ls.A02), c6nk.A02, c6nk.A05);
                    zABT = this.A0B.ABT(c6nk, strA0h);
                }
                Pair pairCreate = Pair.create(c6nk, Boolean.valueOf(zABT));
                C54047Qn2 c54047Qn2 = (C54047Qn2) map.get(strA0h);
                boolean zA01 = A01(c6nm, strA0h, 11);
                A01(c6nm, strA0h, 1018);
                boolean zA012 = A01(c6nm, strA0h, 1011);
                boolean zA013 = A01(c6nm, strA0h, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                boolean zA014 = A01(c6nm, strA0h, 10);
                if (!A01(c6nm, strA0h, 1003)) {
                    z = A01(c6nm, strA0h, 1024);
                }
                boolean zA015 = A01(c6nm, strA0h, 1006);
                boolean zA016 = A01(c6nm, strA0h, 1004);
                boolean zA017 = A01(c6nm, strA0h, 25);
                C6NK c6nk2 = (C6NK) pairCreate.first;
                boolean zA1U = AnonymousClass001.A1U(pairCreate.second);
                long j3 = strA0h.equals(this.A09) ? this.A03 : -9223372036854775807L;
                if (zA014) {
                    C132586Ll c132586Ll = (C132586Ll) interfaceC165017nC;
                    C132586Ll.A0E(c132586Ll);
                    ot0 = c132586Ll.A0G.A06;
                } else {
                    ot0 = null;
                }
                Exception exc = z ? this.A08 : null;
                if (zA015) {
                    j = this.A02;
                    j2 = this.A01;
                } else {
                    j = 0;
                    j2 = 0;
                }
                if (zA016) {
                    c132756Mc = this.A05;
                    c132756Mc2 = this.A04;
                } else {
                    c132756Mc = null;
                    c132756Mc2 = null;
                }
                C6KV c6kv = zA017 ? this.A06 : null;
                if (j3 != -9223372036854775807L) {
                    C54047Qn2.A06(c54047Qn2, c6nk2.A04, j3);
                    c54047Qn2.A0P = true;
                }
                if (interfaceC165017nC.B67() != 2) {
                    c54047Qn2.A0P = false;
                }
                int iB67 = interfaceC165017nC.B67();
                if (iB67 == 1 || iB67 == 4 || zA01) {
                    c54047Qn2.A0O = false;
                }
                if (ot0 != null) {
                    c54047Qn2.A0L = true;
                    c54047Qn2.A02++;
                    if (c54047Qn2.A0Q) {
                        List list = c54047Qn2.A0G;
                        C52809Ptl c52809Ptl = new C52809Ptl();
                        c52809Ptl.A00 = c6nk2;
                        c52809Ptl.A01 = ot0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        list.add(c52809Ptl);
                    }
                } else {
                    C132586Ll c132586Ll2 = (C132586Ll) interfaceC165017nC;
                    C132586Ll.A0E(c132586Ll2);
                    if (c132586Ll2.A0G.A06 == null) {
                        c54047Qn2.A0L = false;
                    }
                }
                if (c54047Qn2.A0N && !c54047Qn2.A0O) {
                    C132586Ll c132586Ll3 = (C132586Ll) interfaceC165017nC;
                    C132586Ll.A0E(c132586Ll3);
                    C132656Ls c132656Ls = c132586Ll3.A0G.A0A.A01;
                    if (!c132656Ls.A00(2)) {
                        C54047Qn2.A02(null, c6nk2, c54047Qn2);
                    }
                    if (!c132656Ls.A00(1)) {
                        C54047Qn2.A01(null, c6nk2, c54047Qn2);
                    }
                }
                if (c132756Mc != null) {
                    C54047Qn2.A02(c132756Mc, c6nk2, c54047Qn2);
                }
                if (c132756Mc2 != null) {
                    C54047Qn2.A01(c132756Mc2, c6nk2, c54047Qn2);
                }
                C132756Mc c132756Mc3 = c54047Qn2.A0E;
                if (c132756Mc3 != null && c132756Mc3.A0D == -1 && c6kv != null) {
                    C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc3);
                    c133136NoA0N.A0O = c6kv.A02;
                    c133136NoA0N.A0B = c6kv.A01;
                    C54047Qn2.A02(AbstractC50863Ofy.A0O(c133136NoA0N), c6nk2, c54047Qn2);
                }
                if (zA013) {
                    c54047Qn2.A0R = true;
                }
                if (zA012) {
                    c54047Qn2.A05++;
                }
                c54047Qn2.A09 = c54047Qn2.A09;
                c54047Qn2.A07 += j;
                c54047Qn2.A06 += j2;
                if (exc != null) {
                    c54047Qn2.A04++;
                    if (c54047Qn2.A0Q) {
                        List list2 = c54047Qn2.A0I;
                        C52809Ptl c52809Ptl2 = new C52809Ptl();
                        c52809Ptl2.A00 = c6nk2;
                        c52809Ptl2.A01 = exc;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        list2.add(c52809Ptl2);
                    }
                }
                int iB672 = interfaceC165017nC.B67();
                if (c54047Qn2.A0P && c54047Qn2.A0N) {
                    c = 5;
                } else if (c54047Qn2.A0L) {
                    c = '\r';
                } else if (c54047Qn2.A0N) {
                    char c2 = 14;
                    if (c54047Qn2.A0O) {
                        c = c2;
                    } else {
                        c = 4;
                        if (iB672 == 4) {
                            c = 11;
                        } else if (iB672 == 2) {
                            int i3 = c54047Qn2.A01;
                            if (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 14) {
                                c = 2;
                            } else if (interfaceC165017nC.B5x()) {
                                c = 6;
                                if (interfaceC165017nC.B68() != 0) {
                                    c = '\n';
                                }
                            } else {
                                c = 7;
                            }
                        } else {
                            c2 = 3;
                            if (iB672 != 3) {
                                c = (iB672 != 1 || c54047Qn2.A01 == 0) ? c54047Qn2.A01 : '\f';
                            } else if (interfaceC165017nC.B5x()) {
                                if (interfaceC165017nC.B68() != 0) {
                                    c2 = '\t';
                                }
                                c = c2;
                            }
                        }
                    }
                } else {
                    c = c54047Qn2.A0R;
                }
                C132586Ll c132586Ll4 = (C132586Ll) interfaceC165017nC;
                C132586Ll.A0E(c132586Ll4);
                float f = c132586Ll4.A0G.A04.A01;
                if (c54047Qn2.A01 != c || c54047Qn2.A00 != f) {
                    long j4 = c6nk2.A04;
                    C54047Qn2.A06(c54047Qn2, j4, zA1U ? c6nk2.A03 : -9223372036854775807L);
                    C54047Qn2.A05(c54047Qn2, j4);
                    C54047Qn2.A04(c54047Qn2, j4);
                }
                c54047Qn2.A00 = f;
                if (c54047Qn2.A01 != c) {
                    C54047Qn2.A03(c6nk2, c54047Qn2, c);
                }
            }
            this.A05 = null;
            this.A04 = null;
            this.A09 = null;
            if (sparseBooleanArray.get(1028)) {
                this.A0B.AUe(c6nm.A00(1028));
            }
        }
    }

    @Override // p000X.InterfaceC55964RtM
    public void CCH(C6O3 c6o3, IOException iOException) {
        this.A08 = iOException;
    }

    @Override // p000X.InterfaceC55964RtM
    public /* synthetic */ void CKx(C52294Pk8 c52294Pk8) {
    }

    @Override // p000X.InterfaceC55964RtM
    public void CLG(C7TR c7tr, int i) {
        String str;
        if (this.A09 == null) {
            C6N9 c6n9 = (C6N9) this.A0B;
            synchronized (c6n9) {
                str = c6n9.A03;
            }
            this.A09 = str;
            this.A03 = c7tr.A05;
        }
        this.A00 = i;
    }

    @Override // p000X.InterfaceC164407m7
    public void CTf(C6NK c6nk, String str) {
        Object obj = this.A0C.get(str);
        AbstractC116205dI.A01(obj);
        ((C54047Qn2) obj).A0N = true;
    }

    @Override // p000X.InterfaceC164407m7
    public void CTh(C6NK c6nk, String str) {
        boolean z = this.A0F;
        C54047Qn2 c54047Qn2 = new C54047Qn2();
        c54047Qn2.A0Q = z;
        c54047Qn2.A0S = new long[16];
        c54047Qn2.A0J = A00(z ? 1 : 0);
        c54047Qn2.A0H = A00(z ? 1 : 0);
        c54047Qn2.A0K = A00(z ? 1 : 0);
        c54047Qn2.A0F = A00(z ? 1 : 0);
        c54047Qn2.A0G = A00(z ? 1 : 0);
        c54047Qn2.A0I = A00(z ? 1 : 0);
        boolean z2 = false;
        c54047Qn2.A01 = 0;
        c54047Qn2.A08 = c6nk.A04;
        c54047Qn2.A0A = -9223372036854775807L;
        c54047Qn2.A0D = -9223372036854775807L;
        C132726Lz c132726Lz = c6nk.A09;
        if (c132726Lz != null && c132726Lz.A00()) {
            z2 = true;
        }
        c54047Qn2.A0M = z2;
        c54047Qn2.A0B = -1L;
        c54047Qn2.A0C = -1L;
        c54047Qn2.A03 = -1;
        c54047Qn2.A00 = 1.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0C.put(str, c54047Qn2);
        this.A0E.put(str, c6nk);
    }

    @Override // p000X.InterfaceC164407m7
    public void CTk(C6NK c6nk, String str, boolean z) {
        Object objRemove = this.A0C.remove(str);
        AbstractC116205dI.A01(objRemove);
        C54047Qn2 c54047Qn2 = (C54047Qn2) objRemove;
        AbstractC116205dI.A01(this.A0E.remove(str));
        long j = str.equals(this.A09) ? this.A03 : -9223372036854775807L;
        int i = 11;
        if (c54047Qn2.A01 != 11 && !z) {
            i = 15;
        }
        long j2 = c6nk.A04;
        C54047Qn2.A06(c54047Qn2, j2, j);
        C54047Qn2.A05(c54047Qn2, j2);
        C54047Qn2.A04(c54047Qn2, j2);
        C54047Qn2.A03(c6nk, c54047Qn2, i);
        this.A07 = C53877Qho.A00(this.A07, c54047Qn2.A07(true));
    }
}

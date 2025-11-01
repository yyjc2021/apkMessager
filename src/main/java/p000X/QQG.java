package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes10.dex */
public abstract class QQG {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public InterfaceC56085Rva A06;
    public InterfaceC56102Rvs A07;
    public InterfaceC55893Rru A08;
    public boolean A0A;
    public boolean A0B;
    public final QO4 A0C = new QO4();
    public QIA A09 = new QIA();

    public boolean A01(C6OJ c6oj, QIA qia, long j) {
        C133136No c133136NoA0N;
        if (!(this instanceof PcQ)) {
            PcO pcO = (PcO) this;
            byte[] bArr = c6oj.A02;
            Qj0 qj0 = pcO.A00;
            if (qj0 == null) {
                Qj0 qj02 = new Qj0(bArr, 17);
                pcO.A00 = qj02;
                C133136No c133136NoA0N2 = AbstractC50863Ofy.A0N(qj02.A03(null, Arrays.copyOfRange(bArr, 9, c6oj.A00)));
                c133136NoA0N2.A01("audio/ogg");
                qia.A00 = AbstractC50863Ofy.A0O(c133136NoA0N2);
                return true;
            }
            byte b = bArr[0];
            if ((b & 127) != 3) {
                if (b != -1) {
                    return true;
                }
                C54687RIl c54687RIl = pcO.A01;
                if (c54687RIl != null) {
                    c54687RIl.A00 = j;
                    qia.A01 = c54687RIl;
                }
                AbstractC116205dI.A01(qia.A00);
                return false;
            }
            C52502PoU c52502PoUA00 = AbstractC53282QAj.A00(c6oj);
            Qj0 qj0A04 = qj0.A04(c52502PoUA00);
            pcO.A00 = qj0A04;
            C54687RIl c54687RIl2 = new C54687RIl();
            c54687RIl2.A03 = qj0A04;
            c54687RIl2.A02 = c52502PoUA00;
            c54687RIl2.A00 = -1L;
            c54687RIl2.A01 = -1L;
            pcO.A01 = c54687RIl2;
            return true;
        }
        PcQ pcQ = (PcQ) this;
        if (PcQ.A00(c6oj, PcQ.A02)) {
            byte[] bArrCopyOf = Arrays.copyOf(c6oj.A02, c6oj.A00);
            int i = bArrCopyOf[9] & 255;
            ArrayList arrayListA00 = AbstractC53283QAk.A00(bArrCopyOf);
            if (qia.A00 != null) {
                return true;
            }
            c133136NoA0N = AbstractC50863Ofy.A0M();
            c133136NoA0N.A01("audio/ogg");
            c133136NoA0N.A02("audio/opus");
            c133136NoA0N.A04 = i;
            c133136NoA0N.A0J = 48000;
            c133136NoA0N.A0a = arrayListA00;
        } else {
            boolean zA00 = PcQ.A00(c6oj, PcQ.A01);
            C132756Mc c132756Mc = qia.A00;
            if (!zA00) {
                AbstractC116205dI.A02(c132756Mc);
                return false;
            }
            AbstractC116205dI.A02(c132756Mc);
            if (pcQ.A00) {
                return true;
            }
            pcQ.A00 = true;
            c6oj.A0Y(8);
            C6OY c6oyA00 = AbstractC53808Qbi.A00(ImmutableList.copyOf(AbstractC53808Qbi.A01(c6oj, false, false).A00));
            if (c6oyA00 == null) {
                return true;
            }
            C132756Mc c132756Mc2 = qia.A00;
            c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc2);
            C6OY c6oy = c132756Mc2.A0U;
            if (c6oy != null) {
                c6oyA00 = c6oyA00.A00(c6oy.A01);
            }
            c133136NoA0N.A0S = c6oyA00;
        }
        qia.A00 = AbstractC50863Ofy.A0O(c133136NoA0N);
        return true;
    }

    public void A02(boolean z) {
        int i;
        if (z) {
            this.A09 = new QIA();
            this.A04 = 0L;
            i = 0;
        } else {
            i = 1;
        }
        this.A01 = i;
        this.A05 = -1L;
        this.A02 = 0L;
    }
}

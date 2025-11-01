package p000X;

import android.net.Uri;
import android.os.Looper;
import androidx.media3.common.Timeline;
import com.google.common.base.Supplier;
import java.util.Map;

/* renamed from: X.6N0 */
/* loaded from: classes4.dex */
public final class C6N0 extends AbstractC51019Oid implements InterfaceC161777hf {
    public long A00;
    public InterfaceC55897Rrz A01;
    public Supplier A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final int A06;
    public final C132496Lc A07;
    public final C6LV A08;
    public final InterfaceC55596RlJ A09;
    public final C6N3 A0A;
    public final InterfaceC161767he A0B;
    public final InterfaceC55610RlX A0C;

    public C6N0(C6LV c6lv, InterfaceC55596RlJ interfaceC55596RlJ, C6N3 c6n3, InterfaceC161767he interfaceC161767he, InterfaceC55610RlX interfaceC55610RlX, Supplier supplier, int i) {
        C132496Lc c132496Lc = c6lv.A03;
        if (c132496Lc == null) {
            AbstractC116205dI.A01(c132496Lc);
            throw C0RU.createAndThrow();
        }
        this.A07 = c132496Lc;
        this.A08 = c6lv;
        this.A09 = interfaceC55596RlJ;
        this.A0B = interfaceC161767he;
        this.A0A = c6n3 == null ? C6N3.A00 : c6n3;
        this.A0C = interfaceC55610RlX;
        this.A06 = i;
        this.A04 = true;
        this.A00 = -9223372036854775807L;
        this.A02 = supplier;
    }

    private void A00() {
        final Timeline c6mx = new C6MX(this.A08, this.A00, this.A05, this.A03);
        if (this.A04) {
            c6mx = new C7AS(c6mx) { // from class: X.6Nd
                @Override // p000X.C7AS, androidx.media3.common.Timeline
                public C6LS A0E(C6LS c6ls, int i, boolean z) {
                    super.A0E(c6ls, i, z);
                    c6ls.A06 = true;
                    return c6ls;
                }

                @Override // p000X.C7AS, androidx.media3.common.Timeline
                public C6LW A0F(C6LW c6lw, int i, long j) {
                    super.A0F(c6lw, i, j);
                    c6lw.A0E = true;
                    return c6lw;
                }
            };
        }
        A0A(c6mx);
    }

    @Override // p000X.AbstractC51019Oid
    public void A0B() {
    }

    @Override // p000X.AbstractC51019Oid
    public void A0C(InterfaceC55897Rrz interfaceC55897Rrz) {
        this.A01 = interfaceC55897Rrz;
        C6N3 c6n3 = this.A0A;
        c6n3.CiR();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            C6M5 c6m5 = super.A00;
            if (c6m5 != null) {
                c6n3.D32(looperMyLooper, c6m5);
                A00();
                return;
            }
            AbstractC116205dI.A02(c6m5);
        } else {
            AbstractC116205dI.A01(looperMyLooper);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56006RuA
    public InterfaceC165217nY ALM(C132726Lz c132726Lz, InterfaceC163387kN interfaceC163387kN, long j) {
        InterfaceC56106Rw6 interfaceC56106Rw6AJw = this.A09.AJw();
        InterfaceC55897Rrz interfaceC55897Rrz = this.A01;
        if (interfaceC55897Rrz != null) {
            interfaceC56106Rw6AJw.A7p(interfaceC55897Rrz);
        }
        Map map = C133126Nn.A0e;
        C132496Lc c132496Lc = this.A07;
        Uri uri = c132496Lc.A01;
        C133146Np c133146NpALV = this.A0B.ALV();
        C6N3 c6n3 = this.A0A;
        C6N2 c6n2 = new C6N2(c132726Lz, super.A03.A02, 0);
        InterfaceC55610RlX interfaceC55610RlX = this.A0C;
        C6N1 c6n1 = new C6N1(c132726Lz, super.A04.A02, 0, 0L);
        String str = c132496Lc.A05;
        int i = this.A06;
        Supplier supplier = this.A02;
        return new C133126Nn(uri, interfaceC56106Rw6AJw, c6n2, c6n3, c6n1, c133146NpALV, this, interfaceC163387kN, interfaceC55610RlX, supplier != null ? (InterfaceExecutorC165587oO) supplier.get() : null, str, i);
    }

    @Override // p000X.InterfaceC56006RuA
    public C6LV AyV() {
        return this.A08;
    }

    @Override // p000X.InterfaceC56006RuA
    public void Bjk() {
    }

    @Override // p000X.InterfaceC161777hf
    public void CVJ(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.A00;
        }
        if (!this.A04 && this.A00 == j && this.A05 == z && this.A03 == z2) {
            return;
        }
        this.A00 = j;
        this.A05 = z;
        this.A03 = z2;
        this.A04 = false;
        A00();
    }

    @Override // p000X.InterfaceC56006RuA
    public void Cmz(InterfaceC165217nY interfaceC165217nY) {
        C133126Nn c133126Nn = (C133126Nn) interfaceC165217nY;
        if (c133126Nn.A0E) {
            for (C133216Nw c133216Nw : c133126Nn.A0H) {
                c133216Nw.A09();
            }
        }
        c133126Nn.A0T.A02(c133126Nn);
        c133126Nn.A0M.removeCallbacksAndMessages(null);
        c133126Nn.A05 = null;
        c133126Nn.A0F = true;
    }
}

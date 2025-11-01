package p000X;

import android.net.Uri;
import android.os.Looper;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Pby */
/* loaded from: classes10.dex */
public final class C52124Pby extends RHS {
    public int A00;
    public long A01;
    public C132756Mc A02;
    public C6LV A03;
    public InterfaceC55766Rp1 A04;
    public InterfaceC56091Rvg A05;
    public C53414QGf A06;
    public Rl1 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    private void A00() {
        C6LV c6lv;
        C6LV c6lv2 = C51419Ot1.A08;
        long j = this.A01;
        boolean z = this.A0A;
        boolean z2 = this.A09;
        synchronized (this) {
            c6lv = this.A03;
        }
        Timeline c51419Ot1 = new C51419Ot1(c6lv, j, z, z2);
        if (this.A08) {
            c51419Ot1 = new Pc2(c51419Ot1, this);
        }
        A02(c51419Ot1);
    }

    @Override // p000X.RHS
    public void A03() {
        InterfaceC56091Rvg interfaceC56091Rvg = this.A05;
        Looper looperMyLooper = Looper.myLooper();
        AbstractC116205dI.A01(looperMyLooper);
        QQp qQp = super.A01;
        AbstractC116205dI.A02(qQp);
        interfaceC56091Rvg.D33(looperMyLooper, qQp);
        interfaceC56091Rvg.CiR();
        A00();
    }

    @Override // p000X.RHS
    public void A04() {
        this.A05.release();
    }

    public void A05(InterfaceC55891Rrs interfaceC55891Rrs, long j, boolean z) {
        if (j == -9223372036854775807L) {
            j = this.A01;
        }
        boolean zBb5 = interfaceC55891Rrs.Bb5();
        if (!this.A08 && this.A01 == j && this.A0A == zBb5 && this.A09 == z) {
            return;
        }
        this.A01 = j;
        this.A0A = zBb5;
        this.A09 = z;
        this.A08 = false;
        A00();
    }

    @Override // p000X.InterfaceC55962RtK
    public InterfaceC56198Rxz ALN(C52830Pu9 c52830Pu9, C52620PqR c52620PqR, long j) {
        C6LV c6lv;
        InterfaceC56105Rw5 interfaceC56105Rw5AJy = this.A04.AJy();
        synchronized (this) {
            c6lv = this.A03;
        }
        C132496Lc c132496Lc = c6lv.A03;
        AbstractC116205dI.A01(c132496Lc);
        Map map = RIF.A0e;
        Uri uri = c132496Lc.A01;
        C53414QGf c53414QGf = this.A06;
        AbstractC116205dI.A02(super.A01);
        InterfaceC55842Rqp interfaceC55842Rqp = c53414QGf.A00;
        C52562PpV c52562PpV = new C52562PpV();
        c52562PpV.A02 = interfaceC55842Rqp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC56091Rvg interfaceC56091Rvg = this.A05;
        CopyOnWriteArrayList copyOnWriteArrayList = super.A03.A02;
        QRm qRm = new QRm();
        qRm.A02 = copyOnWriteArrayList;
        qRm.A00 = 0;
        qRm.A01 = c52830Pu9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Rl1 rl1 = this.A07;
        C53858QhV c53858QhVA00 = C53858QhV.A00(c52830Pu9, super.A04, 0);
        String str = c132496Lc.A05;
        int i = this.A00;
        C132756Mc c132756Mc = this.A02;
        long jA0B = Util.A0B(c132496Lc.A00);
        final RIF rif = new RIF();
        rif.A06 = uri;
        rif.A0A = interfaceC56105Rw5AJy;
        rif.A0C = interfaceC56091Rvg;
        rif.A0B = qRm;
        rif.A0J = rl1;
        rif.A0F = c53858QhVA00;
        rif.A0H = this;
        rif.A0I = c52620PqR;
        rif.A0P = str;
        rif.A02 = i;
        rif.A08 = c132756Mc;
        rif.A0K = new QZW("ProgressiveMediaPeriod");
        rif.A0D = c52562PpV;
        rif.A05 = jA0B;
        rif.A09 = new C6JR();
        rif.A0N = new Runnable() { // from class: X.ROr
            public static final String __redex_internal_original_name = "ProgressiveMediaPeriod$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                RIF.A02(rif);
            }
        };
        rif.A0O = new Runnable() { // from class: X.ROs
            public static final String __redex_internal_original_name = "ProgressiveMediaPeriod$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                RIF rif2 = rif;
                if (rif2.A0W) {
                    return;
                }
                InterfaceC56197Rxy interfaceC56197Rxy = rif2.A0E;
                AbstractC116205dI.A01(interfaceC56197Rxy);
                interfaceC56197Rxy.ByK();
            }
        };
        rif.A07 = Util.A0H(null);
        rif.A0X = new C52818Ptw[0];
        rif.A0Y = new C54676RIa[0];
        rif.A04 = -9223372036854775807L;
        rif.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rif;
    }

    @Override // p000X.InterfaceC55962RtK
    public void Bjk() {
    }

    @Override // p000X.InterfaceC55962RtK
    public void Cn0(InterfaceC56198Rxz interfaceC56198Rxz) {
        long jA00;
        RIF rif = (RIF) interfaceC56198Rxz;
        if (rif.A0V) {
            for (C54676RIa c54676RIa : rif.A0Y) {
                C53981QkJ c53981QkJ = c54676RIa.A0Q;
                synchronized (c54676RIa) {
                    int i = c54676RIa.A02;
                    jA00 = i == 0 ? -1L : C54676RIa.A00(c54676RIa, i);
                }
                c53981QkJ.A04(jA00);
                InterfaceC55890Rrr interfaceC55890Rrr = c54676RIa.A09;
                if (interfaceC55890Rrr != null) {
                    interfaceC55890Rrr.Cmk(c54676RIa.A0O);
                    c54676RIa.A09 = null;
                    c54676RIa.A07 = null;
                }
            }
        }
        rif.A0K.A00(rif);
        rif.A07.removeCallbacksAndMessages(null);
        rif.A0E = null;
        rif.A0W = true;
    }
}

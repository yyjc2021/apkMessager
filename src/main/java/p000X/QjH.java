package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QjH {
    public static final Map A0I = AbstractC44812L6r.A1D();
    public Handler A00;
    public Handler A01;
    public final int A02;
    public final Context A03;
    public final QEF A04;
    public final C8DN A05;
    public final C8DN A06;
    public final QH2 A07;
    public final InterfaceC55681Rmi A08;
    public final C54130Qpt A09;
    public final C8F9 A0A = AbstractC50863Ofy.A0U();
    public final Object A0B = AnonymousClass001.A0S();
    public final boolean A0C;
    public final boolean A0D;
    public volatile Looper A0E;
    public volatile InterfaceC55992Rtt A0F;
    public volatile boolean A0G;
    public volatile boolean A0H;

    public QjH(Context context, Looper looper, Looper looper2, QEF qef, C8DN c8dn, QH2 qh2, InterfaceC55681Rmi interfaceC55681Rmi) {
        this.A03 = context;
        this.A07 = qh2;
        int iA01 = AnonymousClass001.A01(AbstractC50864Ofz.A0t(qh2, QH2.A09, AbstractC165607oQ.A11()));
        this.A02 = iA01;
        this.A05 = C8DM.A02(AbstractC50864Ofz.A0t(qh2, QH2.A02, QX0.A05), iA01);
        this.A06 = c8dn;
        this.A04 = qef;
        this.A00 = new Handler(looper);
        this.A0E = looper;
        this.A01 = looper2 != null ? new Handler(looper2) : null;
        this.A0C = AnonymousClass001.A1U(AbstractC50864Ofz.A0t(qh2, QH2.A01, C18N.A0g()));
        this.A0D = AnonymousClass001.A1U(AbstractC50864Ofz.A0t(qh2, QH2.A0B, AnonymousClass001.A0K()));
        Looper looper3 = (Looper) qh2.A00.get(QH2.A0C);
        C54130Qpt c54130Qpt = new C54130Qpt();
        c54130Qpt.A01 = looper3;
        c54130Qpt.A00 = AbstractC50864Ofz.A0U(c54130Qpt, looper3);
        c54130Qpt.A04 = AnonymousClass001.A0w();
        c54130Qpt.A03 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c54130Qpt;
        this.A08 = interfaceC55681Rmi;
    }

    public static void A00(QjH qjH) {
        InterfaceC55992Rtt interfaceC55992Rtt = qjH.A0F;
        if (interfaceC55992Rtt != null) {
            try {
                List list = qjH.A0A.A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((InterfaceC55910RsC) list.get(i)).AO1();
                }
                interfaceC55992Rtt.release();
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public InterfaceC55992Rtt A01() {
        InterfaceC55992Rtt interfaceC55992Rtt;
        synchronized (this.A0B) {
            QjH qjH = (QjH) A0I.get(Looper.myLooper());
            interfaceC55992Rtt = qjH != null ? qjH.A0F : null;
            AnonymousClass066.A00(interfaceC55992Rtt);
        }
        return interfaceC55992Rtt;
    }

    public void A02() {
        if (!this.A0D || this.A0H) {
            return;
        }
        synchronized (this.A0B) {
            this.A0H = true;
        }
    }

    public void A03(InterfaceC55910RsC interfaceC55910RsC) {
        Object obj = this.A0B;
        C8F9 c8f9 = this.A0A;
        if (interfaceC55910RsC != null) {
            synchronized (obj) {
                try {
                } finally {
                }
                if (!c8f9.A00.contains(interfaceC55910RsC)) {
                    interfaceC55910RsC.BTP(this);
                    InterfaceC55992Rtt interfaceC55992Rtt = this.A0F;
                    if (interfaceC55992Rtt != null && A05()) {
                        interfaceC55910RsC.AAP(interfaceC55992Rtt);
                    }
                    c8f9.A01(interfaceC55910RsC);
                }
            }
        }
    }

    public void A04(InterfaceC55910RsC interfaceC55910RsC) {
        Object obj = this.A0B;
        C8F9 c8f9 = this.A0A;
        if (interfaceC55910RsC != null) {
            synchronized (obj) {
                try {
                } finally {
                }
                if (c8f9.A02(interfaceC55910RsC) && this.A0F != null) {
                    interfaceC55910RsC.AO1();
                }
            }
        }
    }

    public boolean A05() {
        boolean z;
        synchronized (this.A0B) {
            z = this.A0F != null && (!this.A0H || this.A0E == Looper.myLooper());
        }
        return z;
    }
}

package p000X;

import android.content.Context;
import android.media.MediaFormat;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* renamed from: X.PvC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52890PvC {
    public int A00;
    public long A01;
    public long A02;
    public Context A03;
    public MediaFormat A04;
    public C53917Qif A05;
    public C53733QZw A06;
    public InterfaceC56077RvR A07;
    public C53926Qj3 A08;
    public InterfaceC55875RrU A09;
    public InterfaceC56022RuS A0A;
    public InterfaceC55918RsM A0B;
    public C52400Pmg A0C;
    public QZ6 A0D;
    public InterfaceC55826RqM A0E;
    public List A0F;
    public Map A0G;
    public Map A0H;
    public Map A0I;
    public boolean A0J;

    public final void A00() {
        C52400Pmg c52400Pmg = this.A0C;
        if (c52400Pmg == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int i = c52400Pmg.A00;
        for (int i2 = 0; i2 < i; i2 = 1) {
            Object objA0h = AbstractC93744aC.A0h(this.A0G, i2);
            if (objA0h == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ((InterfaceC56009RuD) objA0h).flush();
        }
    }

    public final void A01() {
        C52400Pmg c52400Pmg = this.A0C;
        if (c52400Pmg == null) {
            throw AnonymousClass001.A0O();
        }
        int i = c52400Pmg.A00;
        for (int i2 = 0; i2 < i; i2 = 1) {
            InterfaceC56009RuD interfaceC56009RuD = (InterfaceC56009RuD) AbstractC93744aC.A0h(this.A0G, i2);
            if (interfaceC56009RuD != null) {
                interfaceC56009RuD.DAr();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0037 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A02() {
        RBL rbl;
        QZR qzr = new QZR();
        C52400Pmg c52400Pmg = this.A0C;
        if (c52400Pmg == null) {
            throw AnonymousClass001.A0O();
        }
        int i = c52400Pmg.A00;
        for (int i2 = 0; i2 < i; i2 = 1) {
            InterfaceC56009RuD interfaceC56009RuD = (InterfaceC56009RuD) AbstractC93744aC.A0h(this.A0G, i2);
            if (interfaceC56009RuD != null) {
                try {
                    interfaceC56009RuD.cancel();
                } catch (Throwable th) {
                    QZR.A00(qzr, th);
                }
                rbl = (RBL) AbstractC93744aC.A0h(this.A0H, i2);
                if (rbl == null) {
                    try {
                        try {
                            RBL.A02(rbl, true);
                        } catch (IOException | RuntimeException unused) {
                        }
                        rbl.A0K = false;
                    } catch (Throwable th2) {
                        QZR.A00(qzr, th2);
                    }
                }
            } else {
                rbl = (RBL) AbstractC93744aC.A0h(this.A0H, i2);
                if (rbl == null) {
                }
            }
        }
        this.A0H.clear();
        this.A0G.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A03() {
        InterfaceC56009RuD interfaceC56009RuD;
        QZR qzr = new QZR();
        C52400Pmg c52400Pmg = this.A0C;
        if (c52400Pmg == null) {
            throw AnonymousClass001.A0O();
        }
        int i = c52400Pmg.A00;
        for (int i2 = 0; i2 < i; i2 = 1) {
            RBL rbl = (RBL) AbstractC93744aC.A0h(this.A0H, i2);
            if (rbl == null || !rbl.A0K) {
                interfaceC56009RuD = (InterfaceC56009RuD) AbstractC93744aC.A0h(this.A0G, i2);
                if (interfaceC56009RuD == null) {
                    try {
                        interfaceC56009RuD.release();
                    } catch (Throwable th) {
                        QZR.A00(qzr, th);
                    }
                }
            } else {
                this.A08.A0e = true;
                try {
                    rbl.stop();
                } catch (Throwable th2) {
                    QZR.A00(qzr, th2);
                }
                interfaceC56009RuD = (InterfaceC56009RuD) AbstractC93744aC.A0h(this.A0G, i2);
                if (interfaceC56009RuD == null) {
                }
            }
        }
        this.A0H.clear();
        this.A0G.clear();
        qzr.A02();
    }

    public final void A04(long j) {
        InterfaceC56009RuD interfaceC56009RuD = (InterfaceC56009RuD) AbstractC93744aC.A0h(this.A0G, 0);
        if (interfaceC56009RuD != null) {
            interfaceC56009RuD.Cpy(j);
            C52400Pmg c52400Pmg = this.A0C;
            if (c52400Pmg == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int i = c52400Pmg.A00;
            for (int i2 = 0; i2 < i; i2 = 1) {
                this.A0D.A0E.A2H();
                Object objA0h = AbstractC93744aC.A0h(this.A0G, i2);
                if (objA0h == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ((InterfaceC56009RuD) objA0h).AP3(j);
            }
        }
    }

    public final void A05(AbstractC52795PtV abstractC52795PtV, int i) {
        C52400Pmg c52400Pmg = this.A0C;
        if (c52400Pmg == null) {
            throw AnonymousClass001.A0O();
        }
        int i2 = c52400Pmg.A00;
        for (int i3 = 0; i3 < i2; i3 = 1) {
            InterfaceC56009RuD interfaceC56009RuD = (InterfaceC56009RuD) AbstractC93744aC.A0h(this.A0G, i3);
            if (interfaceC56009RuD != null) {
                interfaceC56009RuD.DBm(abstractC52795PtV, i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A06() {
        C52400Pmg c52400Pmg = this.A0C;
        if (c52400Pmg == null) {
            throw AnonymousClass001.A0O();
        }
        int i = c52400Pmg.A00;
        boolean z = true;
        for (int i2 = 0; i2 < i; i2 = 1) {
            InterfaceC56009RuD interfaceC56009RuD = (InterfaceC56009RuD) AbstractC93744aC.A0h(this.A0G, i2);
            if (interfaceC56009RuD != null) {
                if (z) {
                    z = true;
                    if (!interfaceC56009RuD.BVw()) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }
}

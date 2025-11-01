package p000X;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QSD {
    public Object A00;
    public C53830Qgu A01;
    public RK7 A02;
    public RK6 A03;
    public QON A04;
    public QOG A05;
    public QQ9 A06;
    public C55484Rie A07;
    public QOO A08;
    public C55496Riq A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    /* JADX WARN: Removed duplicated region for block: B:21:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static IOException A00(IOException iOException, QSD qsd, boolean z) throws IOException {
        Socket socketA03;
        boolean z2;
        synchronized (qsd.A08) {
            if (z) {
                if (qsd.A05 != null) {
                    throw AnonymousClass001.A0P("cannot release connection while it is in use");
                }
            }
            socketA03 = null;
            if (qsd.A07 != null && qsd.A05 == null && (z || qsd.A0C)) {
                socketA03 = qsd.A03();
            }
            if (qsd.A0C) {
                z2 = qsd.A05 == null;
            }
        }
        AbstractC54088QoN.A09(socketA03);
        if (!z2 || !qsd.A09.A09()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public IOException A01(IOException iOException) {
        synchronized (this.A08) {
            this.A0C = true;
        }
        return A00(iOException, this, false);
    }

    public IOException A02(IOException iOException, QOG qog, boolean z, boolean z2) {
        boolean z3;
        synchronized (this.A08) {
            QOG qog2 = this.A05;
            if (qog != qog2) {
                return iOException;
            }
            boolean z4 = true;
            if (z) {
                z3 = !this.A0A;
                this.A0A = true;
            } else {
                z3 = false;
            }
            if (z2) {
                if (!this.A0B) {
                    z3 = true;
                }
                this.A0B = true;
            }
            if (this.A0A && this.A0B && z3) {
                qog2.A04.AHp().A03++;
                this.A05 = null;
            } else {
                z4 = false;
            }
            return z4 ? A00(iOException, this, false) : iOException;
        }
    }

    public Socket A03() {
        int size = this.A07.A07.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (((Reference) this.A07.A07.get(i)).get() != this) {
                i++;
            } else if (i != -1) {
                C55484Rie c55484Rie = this.A07;
                c55484Rie.A07.remove(i);
                this.A07 = null;
                if (!c55484Rie.A07.isEmpty()) {
                    return null;
                }
                c55484Rie.A04 = System.nanoTime();
                QOO qoo = this.A08;
                if (c55484Rie.A0F || qoo.A00 == 0) {
                    qoo.A03.remove(c55484Rie);
                    return c55484Rie.A06;
                }
                qoo.notifyAll();
                return null;
            }
        }
        throw AbstractC50863Ofy.A0g();
    }

    public void A04() {
        QOG qog;
        C55484Rie c55484Rie;
        synchronized (this.A08) {
            this.A0D = true;
            qog = this.A05;
            QQ9 qq9 = this.A06;
            if (qq9 == null || (c55484Rie = qq9.A04) == null) {
                c55484Rie = this.A07;
            }
        }
        if (qog != null) {
            qog.A04.cancel();
        } else if (c55484Rie != null) {
            AbstractC54088QoN.A09(c55484Rie.A05);
        }
    }

    public void A05() {
        synchronized (this.A08) {
            if (this.A0C) {
                throw AbstractC50863Ofy.A0g();
            }
            this.A05 = null;
        }
    }

    public void A06(C55484Rie c55484Rie) {
        if (this.A07 != null) {
            throw AbstractC50863Ofy.A0g();
        }
        this.A07 = c55484Rie;
        List list = c55484Rie.A07;
        Object obj = this.A00;
        RcY rcY = new RcY(this);
        rcY.A00 = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(rcY);
    }

    public boolean A07() {
        boolean z;
        synchronized (this.A08) {
            z = this.A0D;
        }
        return z;
    }
}

package p000X;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

/* renamed from: X.Qb3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53781Qb3 {
    public long A00;
    public long A01 = 0;
    public IOException A02;
    public PfW A03;
    public boolean A04;
    public final int A05;
    public final Deque A06;
    public final RJX A07;
    public final C55126Rah A08;
    public final C55130Ral A09;
    public final C55494Rio A0A;
    public final C55494Rio A0B;

    public C53781Qb3(Qm5 qm5, RJX rjx, int i, boolean z, boolean z2) {
        ArrayDeque arrayDequeA11 = AbstractC50863Ofy.A11();
        this.A06 = arrayDequeA11;
        this.A0A = new C55494Rio(this);
        this.A0B = new C55494Rio(this);
        this.A05 = i;
        this.A07 = rjx;
        this.A00 = rjx.A0K.A00();
        C55130Ral c55130Ral = new C55130Ral(this, rjx.A0J.A00());
        this.A09 = c55130Ral;
        C55126Rah c55126Rah = new C55126Rah(this);
        this.A08 = c55126Rah;
        c55130Ral.A02 = z2;
        c55126Rah.A01 = z;
        if (qm5 != null) {
            arrayDequeA11.add(qm5);
        }
        if (this.A07.A0L == AnonymousClass001.A1P(this.A05 & 1, 1)) {
            if (qm5 != null) {
                throw AnonymousClass001.A0P("locally-initiated streams shouldn't have headers yet");
            }
        } else if (qm5 == null) {
            throw AnonymousClass001.A0P("remotely-initiated streams should have headers");
        }
    }

    private boolean A00(IOException iOException, PfW pfW) {
        synchronized (this) {
            if (this.A03 != null || (this.A09.A02 && this.A08.A01)) {
                return false;
            }
            this.A03 = pfW;
            this.A02 = iOException;
            notifyAll();
            this.A07.A03(this.A05);
            return true;
        }
    }

    public C55126Rah A01() {
        synchronized (this) {
            if (!this.A04) {
                if (this.A07.A0L != ((this.A05 & 1) == 1)) {
                    throw AnonymousClass001.A0P("reply before requesting the sink");
                }
            }
        }
        return this.A08;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02() {
        boolean z;
        boolean zA07;
        synchronized (this) {
            C55130Ral c55130Ral = this.A09;
            if (c55130Ral.A02 || !c55130Ral.A01) {
                z = false;
                zA07 = A07();
            } else {
                C55126Rah c55126Rah = this.A08;
                if (c55126Rah.A01 || c55126Rah.A00) {
                    z = true;
                }
                zA07 = A07();
            }
        }
        if (z) {
            A04(null, PfW.CANCEL);
        } else {
            if (zA07) {
                return;
            }
            this.A07.A03(this.A05);
        }
    }

    public void A03() throws IOException {
        C55126Rah c55126Rah = this.A08;
        if (c55126Rah.A00) {
            throw AnonymousClass001.A0H("stream closed");
        }
        if (c55126Rah.A01) {
            throw AnonymousClass001.A0H("stream finished");
        }
        PfW pfW = this.A03;
        if (pfW != null) {
            IOException iOException = this.A02;
            if (iOException != null) {
                throw iOException;
            }
            throw new C52148Pcz(pfW);
        }
    }

    public void A04(IOException iOException, PfW pfW) {
        if (A00(iOException, pfW)) {
            RJX rjx = this.A07;
            rjx.A0H.A03(pfW, this.A05);
        }
    }

    public void A05(Qm5 qm5, boolean z) {
        boolean zA07;
        synchronized (this) {
            if (this.A04 && z) {
                this.A09.A00 = qm5;
            } else {
                this.A04 = true;
                this.A06.add(qm5);
                if (z) {
                }
                zA07 = A07();
                notifyAll();
            }
            this.A09.A02 = true;
            zA07 = A07();
            notifyAll();
        }
        if (zA07) {
            return;
        }
        this.A07.A03(this.A05);
    }

    public void A06(PfW pfW) {
        if (A00(null, pfW)) {
            this.A07.A06(pfW, this.A05);
        }
    }

    public synchronized boolean A07() {
        if (this.A03 == null) {
            C55130Ral c55130Ral = this.A09;
            if (c55130Ral.A02 || c55130Ral.A01) {
                C55126Rah c55126Rah = this.A08;
                if (c55126Rah.A01 || c55126Rah.A00) {
                    if (this.A04) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}

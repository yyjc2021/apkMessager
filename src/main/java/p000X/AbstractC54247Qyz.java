package p000X;

import java.util.ArrayDeque;

/* renamed from: X.Qyz */
/* loaded from: classes10.dex */
public abstract class AbstractC54247Qyz implements InterfaceC164667mZ {
    public int A00;
    public int A01;
    public int A02;
    public AbstractC52278Pjl A04;
    public C6KI A05;
    public boolean A06;
    public boolean A07;
    public final C6KI[] A0B;
    public final AbstractC51498OuJ[] A0C;
    public final Thread A0D;
    public final Object A08 = AnonymousClass001.A0S();
    public long A03 = -9223372036854775807L;
    public final ArrayDeque A09 = AbstractC50863Ofy.A11();
    public final ArrayDeque A0A = AbstractC50863Ofy.A11();

    public AbstractC54247Qyz(C6KI[] c6kiArr, AbstractC51498OuJ[] abstractC51498OuJArr) {
        this.A0B = c6kiArr;
        this.A00 = c6kiArr.length;
        for (int i = 0; i < this.A00; i++) {
            this.A0B[i] = this instanceof AbstractC51439OtM ? new C51494OuF(1) : new C6KI(1);
        }
        this.A0C = abstractC51498OuJArr;
        int length = abstractC51498OuJArr.length;
        this.A01 = length;
        for (int i2 = 0; i2 < length; i2++) {
            abstractC51498OuJArr[i2] = this instanceof AbstractC51439OtM ? new C51496OuH((AbstractC51439OtM) this) : new C51437OtK((C51438OtL) this);
        }
        C55192RcE c55192RcE = new C55192RcE(this);
        this.A0D = c55192RcE;
        c55192RcE.start();
    }

    @Override // p000X.InterfaceC164667mZ
    /* renamed from: A01 */
    public final AbstractC51498OuJ ANp() {
        synchronized (this.A08) {
            AbstractC52278Pjl abstractC52278Pjl = this.A04;
            if (abstractC52278Pjl != null) {
                throw abstractC52278Pjl;
            }
            ArrayDeque arrayDeque = this.A0A;
            if (arrayDeque.isEmpty()) {
                return null;
            }
            return (AbstractC51498OuJ) arrayDeque.removeFirst();
        }
    }

    @Override // p000X.InterfaceC164667mZ
    public /* bridge */ /* synthetic */ Object ANj() {
        C6KI c6ki;
        synchronized (this.A08) {
            AbstractC52278Pjl abstractC52278Pjl = this.A04;
            if (abstractC52278Pjl != null) {
                throw abstractC52278Pjl;
            }
            AbstractC116205dI.A06(AnonymousClass001.A1T(this.A05));
            int i = this.A00;
            if (i == 0) {
                c6ki = null;
            } else {
                C6KI[] c6kiArr = this.A0B;
                int i2 = i - 1;
                this.A00 = i2;
                c6ki = c6kiArr[i2];
            }
            this.A05 = c6ki;
        }
        return c6ki;
    }

    @Override // p000X.InterfaceC164667mZ
    /* renamed from: CkT */
    public final void CkW(C6KI c6ki) {
        Object obj = this.A08;
        synchronized (obj) {
            AbstractC52278Pjl abstractC52278Pjl = this.A04;
            if (abstractC52278Pjl != null) {
                throw abstractC52278Pjl;
            }
            AbstractC116205dI.A05(C18O.A1W(c6ki, this.A05));
            ArrayDeque arrayDeque = this.A09;
            arrayDeque.addLast(c6ki);
            if (!arrayDeque.isEmpty() && this.A01 > 0) {
                obj.notify();
            }
            this.A05 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x000f  */
    @Override // p000X.InterfaceC164667mZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D2O(long j) {
        synchronized (this.A08) {
            if (this.A00 != this.A0B.length) {
                boolean z = this.A06;
                AbstractC116205dI.A06(z);
                this.A03 = j;
            }
        }
    }

    @Override // p000X.InterfaceC164667mZ
    public final void flush() {
        synchronized (this.A08) {
            this.A06 = true;
            this.A02 = 0;
            C6KI c6ki = this.A05;
            if (c6ki != null) {
                c6ki.A01();
                C6KI[] c6kiArr = this.A0B;
                int i = this.A00;
                this.A00 = i + 1;
                c6kiArr[i] = c6ki;
                this.A05 = null;
            }
            while (true) {
                ArrayDeque arrayDeque = this.A09;
                if (arrayDeque.isEmpty()) {
                    break;
                }
                C6KI c6ki2 = (C6KI) arrayDeque.removeFirst();
                c6ki2.A01();
                C6KI[] c6kiArr2 = this.A0B;
                int i2 = this.A00;
                this.A00 = i2 + 1;
                c6kiArr2[i2] = c6ki2;
            }
            while (true) {
                ArrayDeque arrayDeque2 = this.A0A;
                if (!arrayDeque2.isEmpty()) {
                    ((AbstractC51498OuJ) arrayDeque2.removeFirst()).A02();
                }
            }
        }
    }

    @Override // p000X.InterfaceC164667mZ
    public void release() throws InterruptedException {
        Object obj = this.A08;
        synchronized (obj) {
            this.A07 = true;
            obj.notify();
        }
        try {
            this.A0D.join();
        } catch (InterruptedException unused) {
            AnonymousClass001.A16();
        }
    }
}

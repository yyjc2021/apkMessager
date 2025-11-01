package androidx.room.coroutines;

import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC103134ru;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16950jO;
import p000X.AbstractC22810u3;
import p000X.AbstractC42931uZ;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C07720Bz;
import p000X.C09H;
import p000X.C09O;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RU;
import p000X.C18160ll;
import p000X.C18O;
import p000X.C22460Am0;
import p000X.C24750yX;
import p000X.C42911uX;
import p000X.C4GC;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC50857OfT;
import p000X.OIC;
import p000X.OQZ;
import p000X.OXN;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Pool {
    public int A00;
    public boolean A01;
    public final int A02;
    public final C07720Bz A03;
    public final Function0 A04;
    public final OIC[] A05;
    public final ReentrantLock A06 = new ReentrantLock();
    public final OXN A07;

    public Pool(Function0 function0, int i) {
        this.A02 = i;
        this.A04 = function0;
        this.A05 = new OIC[i];
        int i2 = AbstractC42931uZ.A00;
        this.A07 = new OQZ(i);
        this.A03 = new C07720Bz(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        Pool pool;
        if (C22460Am0.A02(11, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 11);
            }
        }
        Object obj = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            OXN oxn = this.A07;
            c22460Am0.A01 = this;
            c22460Am0.A00 = 1;
            if (oxn.A3m(c22460Am0) == c0ay) {
                return c0ay;
            }
            pool = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            pool = (Pool) c22460Am0.A01;
            C0AX.A01(obj);
        }
        try {
            ReentrantLock reentrantLock = pool.A06;
            reentrantLock.lock();
            try {
                if (pool.A01) {
                    AbstractC103134ru.A01("Connection pool is closed");
                    throw C0RU.createAndThrow();
                }
                C07720Bz c07720Bz = pool.A03;
                if (AnonymousClass001.A1P(c07720Bz.A01, c07720Bz.A02) && pool.A00 < pool.A02) {
                    InterfaceC50857OfT interfaceC50857OfT = (InterfaceC50857OfT) pool.A04.invoke();
                    C42911uX c42911uX = new C42911uX();
                    C24750yX.A0G(interfaceC50857OfT, 1);
                    OIC oic = new OIC();
                    oic.A00 = interfaceC50857OfT;
                    oic.A03 = c42911uX;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    OIC[] oicArr = pool.A05;
                    int i3 = pool.A00;
                    pool.A00 = i3 + 1;
                    oicArr[i3] = oic;
                    c07720Bz.A01(oic);
                }
                return (OIC) c07720Bz.A00();
            } finally {
                reentrantLock.unlock();
            }
        } catch (Throwable th) {
            pool.A07.release();
            throw th;
        }
    }

    public final void A01() {
        ReentrantLock reentrantLock = this.A06;
        reentrantLock.lock();
        try {
            this.A01 = true;
            for (OIC oic : this.A05) {
                if (oic != null) {
                    oic.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void A02(OIC oic) {
        ReentrantLock reentrantLock = this.A06;
        reentrantLock.lock();
        try {
            this.A03.A01(oic);
            reentrantLock.unlock();
            this.A07.release();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void A03(StringBuilder sb) {
        ReentrantLock reentrantLock = this.A06;
        reentrantLock.lock();
        try {
            C09H c09hA1O = AbstractC16950jO.A1O();
            C07720Bz c07720Bz = this.A03;
            int i = (c07720Bz.A02 - c07720Bz.A01) & c07720Bz.A00;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (i3 >= 0) {
                    int i4 = c07720Bz.A02;
                    int i5 = c07720Bz.A01;
                    int i6 = c07720Bz.A00;
                    if (i3 < ((i4 - i5) & i6)) {
                        Object obj = c07720Bz.A03[i6 & (i5 + i3)];
                        C24750yX.A0F(obj);
                        c09hA1O.add(obj);
                    }
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            C09H c09hA1P = AbstractC16950jO.A1P(c09hA1O);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append('\t');
            sbA0k.append(super.toString());
            sbA0k.append(" (");
            AnonymousClass001.A1H(sb, sbA0k);
            sb.append(AbstractC10760Rg.A0i(AnonymousClass000.A00(214), ", ", this.A02));
            sb.append(AbstractC10760Rg.A0i("permits=", ", ", Math.max(C4GC.A02.get(this.A07), 0)));
            sb.append(AbstractC10760Rg.A0I(c09hA1P.size(), "queue=(size=", ")[", C18O.A0j(", ", c09hA1P, null), "], "));
            sb.append(")");
            sb.append('\n');
            OIC[] oicArr = this.A05;
            int length = oicArr.length;
            int i7 = 0;
            while (i2 < length) {
                OIC oic = oicArr[i2];
                int i8 = i7 + 1;
                sb.append(AbstractC10760Rg.A0F(i7 + 1, "\t\t[", "] - ", oic != null ? oic.toString() : null));
                sb.append('\n');
                if (oic != null) {
                    InterfaceC09530Lf interfaceC09530Lf = oic.A02;
                    if (interfaceC09530Lf == null && oic.A01 == null) {
                        sb.append("\t\tStatus: Free connection");
                        sb.append('\n');
                    } else {
                        sb.append("\t\tStatus: Acquired connection");
                        sb.append('\n');
                        if (interfaceC09530Lf != null) {
                            sb.append(AnonymousClass001.A0Z(interfaceC09530Lf, "\t\tCoroutine: ", AnonymousClass001.A0k()));
                            sb.append('\n');
                        }
                        Throwable th = oic.A01;
                        if (th != null) {
                            sb.append("\t\tAcquired:");
                            sb.append('\n');
                            Iterator it = AbstractC12100Xa.A0o(C09O.A03(new C18160ll(AbstractC22810u3.A00(th), 3)), 1).iterator();
                            while (it.hasNext()) {
                                AbstractC93764aE.A17("\t\t", AnonymousClass001.A0h(it), sb);
                                sb.append('\n');
                            }
                        }
                    }
                }
                i2++;
                i7 = i8;
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}

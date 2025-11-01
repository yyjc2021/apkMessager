package p000X;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6F7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6F7 extends AbstractC29761Kr {
    public int A00;
    public int A01;
    public Throwable A02;
    public ArrayList A03;
    public Map A04;
    public AtomicInteger A05;
    public final /* synthetic */ C6F6 A06;

    public C6F7(C6F6 c6f6) {
        this.A06 = c6f6;
        if (c6f6.A01) {
            return;
        }
        A03();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.6F7) */
    public static synchronized C4AG A01(C6F7 c6f7) {
        C4AG c4agA02;
        synchronized (c6f7) {
            c4agA02 = A02(c6f7, c6f7.A00);
        }
        return c4agA02;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.6F7) */
    public static synchronized C4AG A02(C6F7 c6f7, int i) {
        C4AG c4ag;
        synchronized (c6f7) {
            ArrayList arrayList = c6f7.A03;
            c4ag = (arrayList == null || i >= arrayList.size()) ? null : (C4AG) arrayList.get(i);
        }
        return c4ag;
    }

    private void A03() {
        if (this.A05 == null) {
            synchronized (this) {
                if (this.A05 == null) {
                    this.A05 = new AtomicInteger(0);
                    List list = this.A06.A00;
                    int size = list.size();
                    this.A01 = size;
                    this.A00 = size;
                    this.A03 = new ArrayList(size);
                    for (final int i = 0; i < size; i++) {
                        C4AG c4ag = (C4AG) ((InterfaceC90384Js) list.get(i)).get();
                        this.A03.add(c4ag);
                        c4ag.DDv(new AnonymousClass495(i) { // from class: X.6F8
                            public int A00;

                            {
                                this.A00 = i;
                            }

                            @Override // p000X.AnonymousClass495
                            public void BtJ(C4AG c4ag2) {
                            }

                            @Override // p000X.AnonymousClass495
                            public void C4U(C4AG c4ag2) {
                                C6F7.A04(c4ag2, this.A01, this.A00);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:47:0x0070  */
                            @Override // p000X.AnonymousClass495
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public void CHJ(C4AG c4ag2) {
                                Throwable th;
                                C4AG c4ag3;
                                if (!c4ag2.BRo()) {
                                    if (c4ag2.BXc()) {
                                        C6F7.A04(c4ag2, this.A01, this.A00);
                                        return;
                                    }
                                    return;
                                }
                                C6F7 c6f7 = this.A01;
                                int i2 = this.A00;
                                boolean zBXc = c4ag2.BXc();
                                int i3 = i2;
                                synchronized (c6f7) {
                                    int i4 = c6f7.A00;
                                    if (c4ag2 == C6F7.A02(c6f7, i2) && i2 != c6f7.A00) {
                                        if (C6F7.A01(c6f7) == null || (zBXc && i2 < c6f7.A00)) {
                                            c6f7.A00 = i2;
                                        } else {
                                            i3 = i4;
                                        }
                                        while (i4 > i3) {
                                            synchronized (c6f7) {
                                                ArrayList arrayList = c6f7.A03;
                                                c4ag3 = null;
                                                if (arrayList != null && i4 < arrayList.size()) {
                                                    c4ag3 = (C4AG) arrayList.set(i4, null);
                                                }
                                            }
                                            if (c4ag3 != null) {
                                                c4ag3.AGF();
                                            }
                                            i4--;
                                        }
                                    }
                                }
                                if (c4ag2 == C6F7.A01(c6f7)) {
                                    if (i2 == 0) {
                                        boolean z = c4ag2.BXc();
                                        c6f7.A08(null, ((AbstractC29761Kr) c4ag2).A04, z);
                                    }
                                }
                                if (c6f7.A05.incrementAndGet() != c6f7.A01 || (th = c6f7.A02) == null) {
                                    return;
                                }
                                c6f7.A09(th, c6f7.A04);
                            }

                            @Override // p000X.AnonymousClass495
                            public void CN0(C4AG c4ag2) {
                                if (this.A00 == 0) {
                                    this.A01.A05(c4ag2.B7m());
                                }
                            }
                        }, C85753z1.A00);
                        if (c4ag.BRo()) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void A04(C4AG c4ag, C6F7 c6f7, int i) {
        Throwable th;
        C4AG c4ag2 = c4ag;
        synchronized (c6f7) {
            if (c4ag != A01(c6f7)) {
                if (c4ag == A02(c6f7, i)) {
                    ArrayList arrayList = c6f7.A03;
                    c4ag2 = null;
                    if (arrayList != null && i < arrayList.size()) {
                        c4ag2 = (C4AG) arrayList.set(i, null);
                    }
                }
                if (c4ag2 != null) {
                    c4ag2.AGF();
                }
            }
        }
        if (i == 0) {
            c6f7.A02 = c4ag.Anr();
            c6f7.A04 = ((AbstractC29761Kr) c4ag).A04;
        }
        if (c6f7.A05.incrementAndGet() != c6f7.A01 || (th = c6f7.A02) == null) {
            return;
        }
        c6f7.A09(th, c6f7.A04);
    }

    @Override // p000X.AbstractC29761Kr, p000X.C4AG
    public boolean AGF() {
        if (this.A06.A01) {
            A03();
        }
        synchronized (this) {
            if (!super.AGF()) {
                return false;
            }
            ArrayList arrayList = this.A03;
            this.A03 = null;
            if (arrayList == null) {
                return true;
            }
            for (int i = 0; i < arrayList.size(); i++) {
                C4AG c4ag = (C4AG) arrayList.get(i);
                if (c4ag != null) {
                    c4ag.AGF();
                }
            }
            return true;
        }
    }

    @Override // p000X.AbstractC29761Kr, p000X.C4AG
    public synchronized Object BAr() {
        C4AG c4agA01;
        if (this.A06.A01) {
            A03();
        }
        c4agA01 = A01(this);
        return c4agA01 != null ? c4agA01.BAr() : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    @Override // p000X.AbstractC29761Kr, p000X.C4AG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean BRo() {
        boolean z;
        if (this.A06.A01) {
            A03();
        }
        C4AG c4agA01 = A01(this);
        if (c4agA01 != null) {
            z = c4agA01.BRo();
        }
        return z;
    }
}

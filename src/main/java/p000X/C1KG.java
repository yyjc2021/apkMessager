package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.1KG */
/* loaded from: classes2.dex */
public final class C1KG extends C4I6 {
    public long A00;
    public long A01;
    public long A02;
    public C70353Kq A03;
    public TN0 A04;
    public TN0 A05;
    public TN0 A06;
    public TN0 A07;
    public TN0 A08;
    public TN0 A09;
    public TN0 A0A;
    public TN0 A0B;
    public TN0 A0C;
    public TN0 A0D;
    public TN0 A0E;
    public TN0 A0F;
    public TN0 A0G;
    public TN0 A0H;
    public TSC A0I;
    public TSC A0J;
    public TSC A0K;
    public AtomicInteger A0L;
    public AtomicLong A0M;
    public AtomicLong A0N;
    public boolean A0O;
    public int[] A0P;
    public int[] A0Q;
    public final int A0R;
    public final C0M4 A0S;
    public final C0M4 A0T;
    public final C0M4 A0U;
    public final C0M4 A0V;
    public final boolean A0W;
    public final boolean A0X;

    public C1KG() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A0U = c273418wA00;
        C271818c c271818c = new C271818c(65750);
        this.A0V = c271818c;
        this.A0T = new C271818c(65727);
        this.A0S = new C271818c(164001);
        this.A0O = true;
        C0M4 c0m4 = c273418wA00.A00;
        this.A0R = (int) ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AxI(36592322499445511L);
        boolean zAc5 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac5(36310847523063372L, false);
        this.A0X = zAc5;
        boolean zAc52 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac5(36310847522473545L, false);
        this.A0W = zAc52;
        if (zAc52) {
            this.A0I = new TSC((C0Js) c271818c.get());
            this.A0J = new TSC((C0Js) c271818c.get());
            this.A0K = new TSC((C0Js) c271818c.get());
            this.A03 = new C70353Kq();
            int[] iArr = T9L.A01;
            this.A0B = new TN0(iArr);
            this.A05 = new TN0(iArr);
            this.A0A = new TN0(iArr);
            this.A0H = new TN0(iArr);
            this.A0F = new TN0(iArr);
            this.A0G = new TN0(iArr);
            this.A0C = new TN0(iArr);
            this.A08 = new TN0(iArr);
            this.A0D = new TN0(iArr);
            this.A09 = new TN0(iArr);
            this.A06 = new TN0(iArr);
            this.A04 = new TN0(iArr);
            int[] iArr2 = T9L.A00;
            this.A0E = new TN0(iArr2);
            this.A07 = new TN0(iArr2);
            this.A0L = new AtomicInteger();
            this.A0N = new AtomicLong(((C0Js) c271818c.get()).now());
            this.A0M = new AtomicLong();
            if (zAc5) {
                this.A0P = new int[]{25952257, 44826634, 44826637, 44826636, 44826635};
            }
        }
    }

    public static final int A00(int[] iArr, int i) {
        Object next;
        Iterator it = new C066307b(0, iArr.length - 1).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (iArr[AnonymousClass001.A01(next)] == i) {
                break;
            }
        }
        Number number = (Number) next;
        if (number != null) {
            return number.intValue();
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01(InterfaceC09780Mr interfaceC09780Mr) {
        TN0 tn0;
        TN0 tn02;
        TN0 tn03;
        int markerId = interfaceC09780Mr.getMarkerId();
        if (interfaceC09780Mr.AvJ() != 2) {
            if (markerId == 24444929) {
                this.A0O = true;
                return;
            }
            return;
        }
        int iAkm = interfaceC09780Mr.Akm();
        if (markerId != 24444929) {
            if (markerId != 44826629) {
                switch (markerId) {
                    case 44826634:
                    case 44826635:
                    case 44826636:
                    case 44826637:
                        tn03 = this.A07;
                        break;
                    default:
                        tn03 = this.A0E;
                        break;
                }
            } else {
                this.A0F.A00(iAkm);
                int andSet = this.A0L.getAndSet(0);
                tn03 = this.A0G;
                iAkm += andSet;
            }
            tn03.A00(iAkm);
            return;
        }
        String strAZB = interfaceC09780Mr.AZB("touch_phase");
        if (strAZB != null) {
            boolean zEquals = strAZB.equals("touch_down");
            boolean zEquals2 = strAZB.equals("touch_up");
            if (!zEquals) {
                if (zEquals2) {
                    tn0 = this.A0D;
                }
                long jB10 = interfaceC09780Mr.B10();
                long jAvW = interfaceC09780Mr.AvW();
                if (this.A0X) {
                    long j = this.A02;
                    if (j >= jB10 && j <= jAvW) {
                        if (zEquals) {
                            tn02 = this.A08;
                        } else if (zEquals2) {
                            tn02 = this.A09;
                        }
                        tn02.A00(iAkm);
                    }
                }
                this.A0O = true;
                long j2 = this.A01;
                this.A06.A00((int) (jAvW - j2));
                this.A01 = Math.max(jAvW, j2);
            }
            tn0 = this.A0C;
            tn0.A00(iAkm);
            long jB102 = interfaceC09780Mr.B10();
            long jAvW2 = interfaceC09780Mr.AvW();
            if (this.A0X) {
            }
            this.A0O = true;
            long j22 = this.A01;
            this.A06.A00((int) (jAvW2 - j22));
            this.A01 = Math.max(jAvW2, j22);
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public AnonymousClass055 getListenerMarkers() throws NumberFormatException {
        if (!this.A0W) {
            return AnonymousClass055.A03;
        }
        int[] iArrA00 = this.A0Q;
        if (iArrA00 == null) {
            int[] iArrA05 = {44826629, 24444929, 44826629, 44826626, 44826627, 44826625, 3997722};
            C1BN.A0B();
            if (this.A0X) {
                iArrA05 = C1TD.A05(iArrA05, this.A0P);
            }
            String[] strArrSplit = ((MobileConfigUnsafeContext) C18N.A0N(this.A0U)).BGE(36873797476221141L, "").split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            C56262fE c56262fE = new C56262fE(strArrSplit.length);
            for (String str : strArrSplit) {
                if (!str.trim().isEmpty()) {
                    try {
                        c56262fE.A00.A08(Integer.parseInt(str), c56262fE);
                    } catch (NumberFormatException e) {
                        C18N.A0I(this.A0T).softReport("StallImpactTracker", "Parse error for QPL ids", e);
                    }
                }
            }
            for (int i : iArrA05) {
                c56262fE.A00.A08(i, c56262fE);
            }
            iArrA00 = c56262fE.A00();
            this.A0Q = iArrA00;
        }
        return new AnonymousClass055(iArrA00, null);
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "stall_tracker";
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerDrop(InterfaceC09780Mr interfaceC09780Mr) {
        A01(interfaceC09780Mr);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0015 A[SYNTHETIC] */
    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        C69733Hc c69733HcA00;
        C69733Hc c69733Hc;
        TSC tsc;
        TLD tldA01;
        TLD tld;
        int markerId = interfaceC09780Mr.getMarkerId();
        int iAtq = interfaceC09780Mr.Atq();
        if (markerId == 44826629) {
            long jA0E = C18P.A0E(this.A0V) - this.A0N.get();
            if (jA0E > 0) {
                this.A0L.set((int) jA0E);
            }
        } else if (markerId != 44826634) {
            switch (markerId) {
                case 44826625:
                    tsc = this.A0J;
                    do {
                        tldA01 = TSC.A01(tsc);
                        if (!tldA01.A04) {
                            break;
                        } else {
                            tld = new TLD(tldA01);
                            tld.A04 = true;
                        }
                    } while (!C1GT.A00(tsc.A00, tldA01, tld));
                case 44826626:
                    tsc = this.A0I;
                    do {
                        tldA01 = TSC.A01(tsc);
                        if (!tldA01.A04) {
                        }
                    } while (!C1GT.A00(tsc.A00, tldA01, tld));
                    break;
                case 44826627:
                    C70353Kq c70353Kq = this.A03;
                    do {
                        c69733HcA00 = C70353Kq.A00(c70353Kq);
                        if (A00(c69733HcA00.A01, iAtq) >= 0) {
                            break;
                        } else {
                            c69733Hc = new C69733Hc();
                            int[] iArr = c69733HcA00.A01;
                            C24750yX.A0G(iArr, 0);
                            int length = iArr.length;
                            int[] iArr2 = new int[length + 1];
                            System.arraycopy(iArr, 0, iArr2, 0, length);
                            iArr2[length] = iAtq;
                            c69733Hc.A01 = iArr2;
                            c69733Hc.A00 = c69733HcA00.A00 + 1;
                        }
                    } while (!C1GT.A00(c70353Kq.A00, c69733HcA00, c69733Hc));
            }
        } else {
            this.A0M.set(C18P.A0E(this.A0V));
        }
        int markerId2 = interfaceC09780Mr.getMarkerId();
        if (this.A0X) {
            int[] iArr3 = this.A0P;
            int length2 = iArr3.length;
            int i = 0;
            while (true) {
                if (i < length2) {
                    if (iArr3[i] == markerId2) {
                        this.A02 = interfaceC09780Mr.B10();
                    } else {
                        i++;
                    }
                }
            }
        }
        if (interfaceC09780Mr.getMarkerId() == 24444929 && this.A0O) {
            this.A01 = Math.max(interfaceC09780Mr.B10(), this.A01);
            this.A0O = false;
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        C69733Hc c69733HcA00;
        C69733Hc c69733Hc;
        TSC tsc;
        int markerId = interfaceC09780Mr.getMarkerId();
        int iAtq = interfaceC09780Mr.Atq();
        if (markerId != 3997722) {
            if (markerId != 44826634) {
                switch (markerId) {
                    case 44826625:
                        tsc = this.A0J;
                        tsc.A03(false);
                        break;
                    case 44826626:
                        tsc = this.A0I;
                        tsc.A03(false);
                        break;
                    case 44826627:
                        C70353Kq c70353Kq = this.A03;
                        do {
                            c69733HcA00 = C70353Kq.A00(c70353Kq);
                            int iA00 = A00(c69733HcA00.A01, iAtq);
                            if (iA00 < 0) {
                                break;
                            } else {
                                c69733Hc = new C69733Hc();
                                int[] iArr = c69733HcA00.A01;
                                C24750yX.A0G(iArr, 0);
                                int length = iArr.length - 1;
                                int[] iArr2 = new int[length];
                                System.arraycopy(iArr, 0, iArr2, 0, length);
                                if (iA00 < length) {
                                    iArr2[iA00] = iArr[length];
                                }
                                c69733Hc.A01 = iArr2;
                                c69733Hc.A00 = c69733HcA00.A00 + 1;
                            }
                        } while (!C1GT.A00(c70353Kq.A00, c69733HcA00, c69733Hc));
                }
            }
            A01(interfaceC09780Mr);
        }
        this.A0I.A03(false);
        this.A0K.A03(false);
        this.A0J.A03(false);
        this.A0M.set(0L);
        A01(interfaceC09780Mr);
    }
}

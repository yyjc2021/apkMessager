package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.2iA */
/* loaded from: classes2.dex */
public final class C57672iA {
    public C45R A00;
    public int A01;
    public AtomicReference A02;
    public boolean A03;
    public final List A04;
    public final AtomicReference A05;
    public final double[] A06;

    public C57672iA() {
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        C24750yX.A0C(listSynchronizedList);
        this.A04 = listSynchronizedList;
        this.A05 = new AtomicReference(EnumC57652i8.A07);
        this.A06 = new double[7];
    }

    private final EnumC57652i8 A00() {
        C45R c45r = this.A00;
        if (c45r != null) {
            double dAal = c45r.Aal();
            double[] dArr = this.A06;
            double dAxJ = dArr[0];
            if (dAxJ == 0.0d) {
                dAxJ = ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36591819987681454L, 100000L);
                dArr[0] = dAxJ;
            }
            if (dAal > dAxJ) {
                return EnumC57652i8.A02;
            }
            C45R c45r2 = this.A00;
            if (c45r2 != null) {
                double dAal2 = c45r2.Aal();
                double dAxJ2 = dArr[1];
                if (dAxJ2 == 0.0d) {
                    dAxJ2 = ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36591819987419306L, 1000L);
                    dArr[1] = dAxJ2;
                }
                if (dAal2 > dAxJ2) {
                    return EnumC57652i8.A06;
                }
                C45R c45r3 = this.A00;
                if (c45r3 != null) {
                    double dAal3 = c45r3.Aal();
                    double dAxJ3 = dArr[2];
                    if (dAxJ3 == 0.0d) {
                        dAxJ3 = ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36591819987484843L, 500L);
                        dArr[2] = dAxJ3;
                    }
                    if (dAal3 > dAxJ3) {
                        return EnumC57652i8.A05;
                    }
                    C45R c45r4 = this.A00;
                    if (c45r4 != null) {
                        double dAal4 = c45r4.Aal();
                        double dAxJ4 = dArr[3];
                        if (dAxJ4 == 0.0d) {
                            dAxJ4 = ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36591819987550380L, 250L);
                            dArr[3] = dAxJ4;
                        }
                        if (dAal4 > dAxJ4) {
                            return EnumC57652i8.A04;
                        }
                        C45R c45r5 = this.A00;
                        if (c45r5 != null) {
                            if (c45r5.Aal() > 0.0d) {
                                return EnumC57652i8.A03;
                            }
                        }
                    }
                }
            }
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        return EnumC57652i8.A07;
    }

    public final void A01(FbUserSession fbUserSession, double d) {
        C24750yX.A0G(fbUserSession, 0);
        if (d > 1.0d) {
            synchronized (this) {
                C45R c45r = this.A00;
                if (c45r == null) {
                    double[] dArr = this.A06;
                    final double dAxJ = dArr[4];
                    if (dAxJ == 0.0d) {
                        dAxJ = ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36591819987157158L, 0L) * 0.01d;
                        dArr[4] = dAxJ;
                    }
                    c45r = new C45R(dAxJ) { // from class: X.3zT
                        public double A00 = -1.0d;
                        public final double A01;

                        {
                            this.A01 = dAxJ;
                        }

                        @Override // p000X.C45R
                        public void A6f(double d2) {
                            double d3 = this.A00;
                            if (d3 > 0.0d) {
                                double d4 = this.A01;
                                d2 = (d3 * (1.0d - d4)) + (d4 * d2);
                            }
                            this.A00 = d2;
                        }

                        @Override // p000X.C45R
                        public double Aal() {
                            return this.A00;
                        }

                        @Override // p000X.C45R
                        public void reset() {
                            this.A00 = -1.0d;
                        }
                    };
                    this.A00 = c45r;
                }
                c45r.A6f(d);
                if (this.A03) {
                    this.A01++;
                    EnumC57652i8 enumC57652i8A00 = A00();
                    AtomicReference atomicReference = this.A02;
                    if (atomicReference != null) {
                        if (enumC57652i8A00 != atomicReference.get()) {
                            this.A03 = false;
                            this.A01 = 1;
                        }
                        int i = this.A01;
                        double[] dArr2 = this.A06;
                        double dAxJ2 = dArr2[5];
                        if (dAxJ2 == 0.0d) {
                            dAxJ2 = ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36591819987026084L, 15L);
                            dArr2[5] = dAxJ2;
                        }
                        if (i >= ((int) dAxJ2)) {
                            this.A03 = false;
                            this.A01 = 1;
                            AtomicReference atomicReference2 = this.A05;
                            AtomicReference atomicReference3 = this.A02;
                            if (atomicReference3 != null) {
                                atomicReference2.set(atomicReference3.get());
                                for (C4C5 c4c5 : this.A04) {
                                    Object obj = atomicReference2.get();
                                    C24750yX.A0C(obj);
                                    c4c5.CBP((EnumC57652i8) obj);
                                }
                            }
                        }
                    }
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                if (this.A05.get() != A00()) {
                    this.A03 = true;
                    this.A02 = new AtomicReference(A00());
                }
            }
        }
    }
}

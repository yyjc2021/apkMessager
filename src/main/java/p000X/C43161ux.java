package p000X;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.1ux */
/* loaded from: classes2.dex */
public final class C43161ux implements InterfaceC88844Cg {
    public Object A00 = AbstractC43131uu.A0D;
    public C42811uK A01;
    public final /* synthetic */ C43121ut A02;

    public C43161ux(C43121ut c43121ut) {
        this.A02 = c43121ut;
    }

    public Object A00() throws Throwable {
        Object obj = this.A00;
        C0AO c0ao = AbstractC43131uu.A0D;
        if (obj == c0ao) {
            throw AnonymousClass001.A0P("`hasNext()` has not been invoked");
        }
        this.A00 = c0ao;
        if (obj != AbstractC43131uu.A04) {
            return obj;
        }
        C43121ut c43121ut = this.A02;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C43121ut.A05;
        Throwable thA0o = C18O.A0o(c43121ut);
        if (thA0o == null) {
            thA0o = new C74733bg("Channel was closed");
        }
        StackTraceElement stackTraceElement = AbstractC69363Fl.A00;
        throw thA0o;
    }

    public Object A01(InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        boolean z;
        Object obj = this.A00;
        boolean z2 = true;
        if (obj == AbstractC43131uu.A0D || obj == AbstractC43131uu.A04) {
            C43121ut c43121ut = this.A02;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C43121ut.A08;
            C43141uv c43141uv = (C43141uv) atomicReferenceFieldUpdater.get(c43121ut);
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = C43121ut.A04;
                if (C43121ut.A0I(c43121ut, atomicLongFieldUpdater.get(c43121ut), true)) {
                    this.A00 = AbstractC43131uu.A04;
                    Throwable thA0o = C18O.A0o(c43121ut);
                    if (thA0o != null) {
                        StackTraceElement stackTraceElement = AbstractC69363Fl.A00;
                        throw thA0o;
                    }
                    z2 = false;
                } else {
                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = C43121ut.A03;
                    long andIncrement = atomicLongFieldUpdater2.getAndIncrement(c43121ut);
                    long j = AbstractC43131uu.A01;
                    long j2 = andIncrement / j;
                    int i = (int) (andIncrement % j);
                    if (((AbstractC878247c) c43141uv).A00 != j2) {
                        C43141uv c43141uvA05 = C43121ut.A05(c43121ut, c43141uv, j2);
                        if (c43141uvA05 != null) {
                            c43141uv = c43141uvA05;
                        } else {
                            continue;
                        }
                    }
                    Object objA01 = C43121ut.A01(null, c43121ut, c43141uv, i, andIncrement);
                    C0AO c0ao = AbstractC43131uu.A0H;
                    if (objA01 == c0ao) {
                        throw AnonymousClass001.A0P(ECE.A00(214));
                    }
                    C0AO c0ao2 = AbstractC43131uu.A08;
                    if (objA01 != c0ao2) {
                        C0AO c0ao3 = AbstractC43131uu.A0I;
                        if (objA01 == c0ao3) {
                            C42811uK c42811uKA00 = AbstractC43171uy.A00(C0AV.A02(interfaceC09350Kg));
                            try {
                                this.A01 = c42811uKA00;
                                Object objA012 = C43121ut.A01(this, c43121ut, c43141uv, i, andIncrement);
                                if (objA012 == c0ao) {
                                    BUs(c43141uv, i);
                                } else {
                                    if (objA012 == c0ao2) {
                                        if (andIncrement < c43121ut.A0K()) {
                                            c43141uv.A01();
                                        }
                                        C43141uv c43141uv2 = (C43141uv) atomicReferenceFieldUpdater.get(c43121ut);
                                        while (true) {
                                            if (C43121ut.A0I(c43121ut, atomicLongFieldUpdater.get(c43121ut), true)) {
                                                C42811uK c42811uK = this.A01;
                                                C24750yX.A0F(c42811uK);
                                                this.A01 = null;
                                                this.A00 = AbstractC43131uu.A04;
                                                Throwable thA0o2 = C18O.A0o(c43121ut);
                                                c42811uK.resumeWith(thA0o2 == null ? C18N.A0g() : new C0AK(thA0o2));
                                            } else {
                                                long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(c43121ut);
                                                long j3 = andIncrement2 / j;
                                                int i2 = (int) (andIncrement2 % j);
                                                if (((AbstractC878247c) c43141uv2).A00 != j3) {
                                                    C43141uv c43141uvA052 = C43121ut.A05(c43121ut, c43141uv2, j3);
                                                    if (c43141uvA052 != null) {
                                                        c43141uv2 = c43141uvA052;
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                                Object objA013 = C43121ut.A01(this, c43121ut, c43141uv2, i2, andIncrement2);
                                                if (objA013 == c0ao) {
                                                    C43161ux c43161ux = this instanceof InterfaceC88844Cg ? this : null;
                                                    if (c43161ux != null) {
                                                        c43161ux.BUs(c43141uv2, i2);
                                                    }
                                                } else if (objA013 == c0ao2) {
                                                    if (andIncrement2 < c43121ut.A0K()) {
                                                        c43141uv2.A01();
                                                    }
                                                } else {
                                                    if (objA013 == c0ao3) {
                                                        throw AnonymousClass001.A0P("unexpected");
                                                    }
                                                    c43141uv2.A01();
                                                    this.A00 = objA013;
                                                    this.A01 = null;
                                                    z = true;
                                                }
                                            }
                                        }
                                    } else {
                                        c43141uv.A01();
                                        this.A00 = objA012;
                                        this.A01 = null;
                                        z = true;
                                    }
                                    c42811uKA00.CsY(z, null);
                                }
                                return c42811uKA00.A0F();
                            } catch (Throwable th) {
                                c42811uKA00.A0I();
                                throw th;
                            }
                        }
                        c43141uv.A01();
                        this.A00 = objA01;
                    } else if (andIncrement < c43121ut.A0K()) {
                        c43141uv.A01();
                    }
                }
            }
        }
        return Boolean.valueOf(z2);
    }

    @Override // p000X.InterfaceC88844Cg
    public void BUs(AbstractC878247c abstractC878247c, int i) {
        C42811uK c42811uK = this.A01;
        if (c42811uK != null) {
            c42811uK.BUs(abstractC878247c, i);
        }
    }
}

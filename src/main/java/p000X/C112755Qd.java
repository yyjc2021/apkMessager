package p000X;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112755Qd extends AbstractC29761Kr {
    public int A00;
    public C4AG[] A01;

    public static C112755Qd A01(C4AG... c4agArr) {
        C0CO.A02(c4agArr);
        C0CO.A04(C18O.A1T(c4agArr.length));
        final C112755Qd c112755Qd = new C112755Qd();
        c112755Qd.A01 = c4agArr;
        c112755Qd.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        for (C4AG c4ag : c4agArr) {
            if (c4ag != null) {
                c4ag.DDv(new AnonymousClass495() { // from class: X.5Qe
                    public boolean A00 = false;

                    @Override // p000X.AnonymousClass495
                    public void BtJ(C4AG c4ag2) {
                        this.A01.A07(new CancellationException());
                    }

                    @Override // p000X.AnonymousClass495
                    public void C4U(C4AG c4ag2) {
                        C112755Qd c112755Qd2 = this.A01;
                        Throwable thAnr = c4ag2.Anr();
                        if (thAnr == null) {
                            thAnr = new Throwable("Unknown failure cause");
                        }
                        c112755Qd2.A07(thAnr);
                    }

                    @Override // p000X.AnonymousClass495
                    public void CHJ(C4AG c4ag2) {
                        boolean z;
                        if (c4ag2.BXc()) {
                            synchronized (this) {
                                if (this.A00) {
                                    return;
                                }
                                this.A00 = true;
                                C112755Qd c112755Qd2 = this.A01;
                                synchronized (c112755Qd2) {
                                    int i = c112755Qd2.A00 + 1;
                                    c112755Qd2.A00 = i;
                                    z = i == c112755Qd2.A01.length;
                                }
                                if (z) {
                                    c112755Qd2.A08(null, null, true);
                                }
                            }
                        }
                    }

                    @Override // p000X.AnonymousClass495
                    public void CN0(C4AG c4ag2) {
                        C112755Qd c112755Qd2 = this.A01;
                        C4AG[] c4agArr2 = c112755Qd2.A01;
                        int length = c4agArr2.length;
                        float fB7m = 0.0f;
                        for (C4AG c4ag3 : c4agArr2) {
                            fB7m += c4ag3.B7m();
                        }
                        c112755Qd2.A05(fB7m / length);
                    }
                }, C85753z1.A00);
            }
        }
        return c112755Qd;
    }

    @Override // p000X.AbstractC29761Kr, p000X.C4AG
    public boolean AGF() {
        if (!super.AGF()) {
            return false;
        }
        for (C4AG c4ag : this.A01) {
            c4ag.AGF();
        }
        return true;
    }

    @Override // p000X.AbstractC29761Kr, p000X.C4AG
    public /* bridge */ /* synthetic */ Object BAr() {
        synchronized (this) {
            if (!BRo()) {
                return null;
            }
            C4AG[] c4agArr = this.A01;
            ArrayList arrayListA0u = AnonymousClass001.A0u(c4agArr.length);
            for (C4AG c4ag : c4agArr) {
                arrayListA0u.add((C2D2) c4ag.BAr());
            }
            return arrayListA0u;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    @Override // p000X.AbstractC29761Kr, p000X.C4AG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean BRo() {
        boolean z;
        if (!isClosed()) {
            z = this.A00 == this.A01.length;
        }
        return z;
    }
}

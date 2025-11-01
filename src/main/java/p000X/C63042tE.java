package p000X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.2tE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63042tE extends C45I {

    /* renamed from: $t */
    public final int f217$t;
    public final Object A00;

    public C63042tE(Object obj, int i) {
        this.f217$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C45I
    public void A02(Object obj) {
        switch (this.f217$t) {
            case 0:
                return;
            case 1:
                C36061h6 c36061h6 = (C36061h6) obj;
                C24750yX.A0G(c36061h6, 0);
                C36051h5 c36051h5 = (C36051h5) this.A00;
                c36051h5.A03 = c36061h6;
                c36051h5.A00 = null;
                C4G2 c4g2 = c36051h5.A01;
                if (c4g2 != null) {
                    c4g2.CHR(null, c36061h6);
                    C36061h6 c36061h62 = c36051h5.A03;
                    if (c36061h62 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c4g2.CCl(null, c36061h62);
                    return;
                }
                return;
            default:
                ((C56552fx) this.A00).A00 = null;
                return;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        switch (this.f217$t) {
            case 0:
                C18960nH.A0A(C27911Bm.class, "Task failed.", th, C18N.A1Z());
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C18960nH.A06(C36051h5.class, "ContactsLoader.onNonCancellationFailure", th);
                C36051h5 c36051h5 = (C36051h5) this.A00;
                c36051h5.A07.softReport("ContactsLoader", "onNonCancellationFailure", th);
                c36051h5.A00 = null;
                C4G2 c4g2 = c36051h5.A01;
                if (c4g2 != null) {
                    c4g2.CCM(null, th);
                    break;
                }
                break;
            default:
                C24750yX.A0G(th, 0);
                ((C56552fx) this.A00).A00 = null;
                break;
        }
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        if (this.f217$t == 0) {
            C27911Bm c27911Bm = (C27911Bm) this.A00;
            ReentrantLock reentrantLock = c27911Bm.A0O;
            reentrantLock.lock();
            try {
                c27911Bm.A05 = true;
                c27911Bm.A0N.signalAll();
            } finally {
                reentrantLock.unlock();
            }
        }
    }
}

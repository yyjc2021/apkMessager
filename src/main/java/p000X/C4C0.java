package p000X;

import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.4C0 */
/* loaded from: classes3.dex */
public abstract class C4C0 {
    public final Set A01 = new C0SN(0);
    public C42271tO A00 = C42271tO.A02;

    public void A02() {
    }

    public void A03(FbUserSession fbUserSession, C4FL c4fl) {
        Set set = this.A01;
        if (set.remove(c4fl) && set.isEmpty()) {
            A07(fbUserSession);
        }
    }

    public final void A04(FbUserSession fbUserSession, C4FL c4fl) {
        Set set = this.A01;
        boolean zIsEmpty = set.isEmpty();
        set.add(c4fl);
        if (zIsEmpty) {
            A06(fbUserSession);
        }
    }

    public final void A05(C42271tO c42271tO) {
        if (Looper.myLooper() != Looper.getMainLooper() || this.A00.equals(c42271tO)) {
            return;
        }
        this.A00 = c42271tO;
        Iterator it = new C0SN(this.A01).iterator();
        while (it.hasNext()) {
            ((C4FL) it.next()).Br1();
        }
    }

    public void A06(FbUserSession fbUserSession) {
        C80373oC c80373oC = (C80373oC) this;
        C24750yX.A0G(fbUserSession, 0);
        ((C124005sf) c80373oC.A02.A00.get()).A08(fbUserSession, c80373oC.A03);
    }

    public void A07(FbUserSession fbUserSession) {
        ((C124005sf) ((C80373oC) this).A02.A00.get()).A07();
    }
}

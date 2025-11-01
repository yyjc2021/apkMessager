package p000X;

import android.app.Activity;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* renamed from: X.3S7 */
/* loaded from: classes2.dex */
public final class C3S7 implements HRH {
    public C34231dc A00;

    @Override // p000X.HRH
    public void AFw(EnumC28021Bz enumC28021Bz) {
        C24750yX.A0G(enumC28021Bz, 0);
        C34231dc c34231dc = this.A00;
        if (c34231dc.A0H != null) {
            if (c34231dc.A0X != enumC28021Bz) {
                c34231dc.A0X = enumC28021Bz;
                C7BL c7bl = c34231dc.A0a;
                if (c7bl != null) {
                    c7bl.A04(enumC28021Bz);
                }
            }
            c34231dc.A0H = null;
            c34231dc.A0U = null;
            c34231dc.A0T = null;
            c34231dc.A0J = null;
            C34231dc.A0M(c34231dc, "thread_view_clear");
            if (c34231dc.A0p) {
                c34231dc.A1Y();
            }
            c34231dc.A0b.A1l(true, true, false);
        }
    }

    @Override // p000X.HRH
    public ThreadKey BIw() {
        return this.A00.A0H;
    }

    @Override // p000X.HRH
    public Fragment BJG() {
        return this.A00;
    }

    @Override // p000X.HRH
    public void BSQ() {
        Window window;
        C34231dc c34231dc = this.A00;
        try {
            AbstractC11930Wj abstractC11930Wj = c34231dc.mHost;
            C24750yX.A0B(abstractC11930Wj);
            c34231dc.A0t = false;
            c34231dc.A0v = false;
            Object objA04 = abstractC11930Wj.A04();
            if (!(objA04 instanceof Activity) || (window = ((Activity) objA04).getWindow()) == null) {
                return;
            }
            window.setSoftInputMode(2);
        } catch (Exception unused) {
        }
    }

    @Override // p000X.HRH
    public boolean BW1() {
        C6SR c6sr = this.A00.A0b;
        return c6sr == null || c6sr.A0a.A20();
    }

    @Override // p000X.HRH
    public boolean Bqr() {
        return this.A00.Bqr();
    }

    @Override // p000X.HRH
    public void CW8() {
        C6SR c6sr = this.A00.A0b;
        if (c6sr != null) {
            C136086Zo c136086Zo = (C136086Zo) c6sr.A3A.get();
            FbUserSession fbUserSession = c6sr.A0F;
            AnonymousClass066.A00(fbUserSession);
            c136086Zo.A05(fbUserSession, true);
        }
    }

    @Override // p000X.HRH
    public void CZa() {
        this.A00.A1Y();
    }

    @Override // p000X.HRH
    public void CZn() {
        this.A00.A1Z();
    }

    @Override // p000X.HRH
    public void CxU(C141106is c141106is) {
        C34231dc c34231dc = this.A00;
        c34231dc.A0M = c141106is;
        C6SR c6sr = c34231dc.A0b;
        if (c6sr != null) {
            c6sr.A0i = c141106is;
            C136646ar c136646ar = c6sr.A0a;
            if (c136646ar != null) {
                C137246bx c137246bx = c136646ar.A09;
                if (c137246bx == null) {
                    c137246bx = new C137246bx();
                    c136646ar.A09 = c137246bx;
                }
                c137246bx.A00 = c141106is;
            }
        }
    }

    @Override // p000X.HRH
    public void D0k(G8J g8j) {
        this.A00.A0a = new ENB(g8j, 2);
    }

    @Override // p000X.HRH
    public void D2H(HNH hnh) {
    }

    @Override // p000X.HRH
    public void D4d() {
        this.A00.A1c(true);
    }

    @Override // p000X.HRH
    public void D5O(ThreadViewParams threadViewParams) {
        this.A00.A1b(threadViewParams);
    }

    @Override // p000X.HRH
    public void DLq(boolean z) {
        C34231dc c34231dc = this.A00;
        c34231dc.A0v = z;
        C34231dc.A0G(c34231dc);
    }
}

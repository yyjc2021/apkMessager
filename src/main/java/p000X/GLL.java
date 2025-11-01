package p000X;

import android.content.Context;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.R;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class GLL {
    public Context A00;
    public FbUserSession A01;
    public C1CI A02;
    public C475727j A03;
    public C0M4 A04;
    public C32743Fag A05;
    public C34677GdV A06;
    public FKO A07;
    public C33814FwA A08;
    public C33815FwB A09;
    public C30606EVx A0A;
    public C32924Fex A0B;
    public MailboxCallback A0C;
    public Set A0D;
    public Set A0E;
    public Set A0F;
    public Set A0G;
    public Executor A0H;

    public static final int A00(GLL gll) {
        C30606EVx c30606EVx = gll.A0A;
        C30601EVp c30601EVp = c30606EVx.A07;
        int size = c30601EVp != null ? c30601EVp.A0N.size() : 0;
        return gll.A07 == FKO.A02 ? size : c30606EVx.A00 - size;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(GLL gll, List list) {
        Set set;
        C30601EVp c30601EVp;
        ProgressBar progressBar;
        List listA0t = list == null ? AnonymousClass001.A0t() : list;
        FKO fko = gll.A07;
        FKO fko2 = FKO.A02;
        if (fko == fko2) {
            C34677GdV c34677GdV = gll.A06;
            if (c34677GdV.A02()) {
                C0SN c0snA0A = AbstractC93744aC.A0A();
                c0snA0A.addAll(listA0t);
                c0snA0A.addAll(c34677GdV.A08);
                c0snA0A.removeAll(c34677GdV.A09);
                listA0t.clear();
                listA0t.addAll(c0snA0A);
            }
        }
        if (fko != FKO.A03) {
            if (fko == fko2) {
                listA0t.addAll(gll.A0F);
                set = gll.A0G;
            }
            listA0t.removeAll(set);
            C30606EVx c30606EVx = gll.A0A;
            ECI.A1M(c30606EVx.A0D);
            if (list == null) {
                list = C17700kr.A00;
            }
            c30601EVp = c30606EVx.A07;
            if (c30601EVp == null) {
                c30601EVp.A1Z(C30606EVx.A01(c30606EVx, list));
            } else if (c30606EVx.isAdded()) {
                C0X0 c0x0A0C = AbstractC22355AkG.A0C(c30606EVx);
                C30601EVp c30601EVp2 = (C30601EVp) c0x0A0C.A0a("neue_contact_picker_fragment");
                c30606EVx.A07 = c30601EVp2;
                if (c30601EVp2 == null) {
                    C30601EVp c30601EVpA02 = C30601EVp.A02(AbstractC33222Fly.A00(FL0.MONTAGE_AUDIENCE, C30606EVx.A01(c30606EVx, list), true, false, true, true, false));
                    C0A7 c0a7A0F = ECF.A0F(c0x0A0C);
                    c0a7A0F.A0P(c30601EVpA02, R.id._name_removed__res_0x7f0b056e);
                    c0a7A0F.A07();
                    c30606EVx.A07 = c30601EVpA02;
                }
                C30606EVx.A02(c30606EVx);
                C30601EVp c30601EVp3 = c30606EVx.A07;
                if (c30601EVp3 != null) {
                    c30601EVp3.A0G = new C35238Gnx(c30606EVx, 1);
                    c30601EVp3.A01 = ViewOnClickListenerC34510Gai.A00(c30606EVx, 59);
                    c30601EVp3.A0H = new C35240Gnz(c30606EVx);
                    c30601EVp3.A04 = new EXl(c30606EVx, 6);
                }
            }
            progressBar = c30606EVx.A03;
            if (progressBar != null) {
                C24750yX.A0O("loadingIndicator");
                throw C0RU.createAndThrow();
            }
            progressBar.setVisibility(8);
            return;
        }
        C34677GdV c34677GdV2 = gll.A06;
        if (!c34677GdV2.A06.isEmpty() || !c34677GdV2.A07.isEmpty()) {
            C0SN c0snA0A2 = AbstractC93744aC.A0A();
            c0snA0A2.addAll(listA0t);
            c0snA0A2.addAll(c34677GdV2.A06);
            c0snA0A2.removeAll(c34677GdV2.A07);
            listA0t.clear();
            listA0t.addAll(c0snA0A2);
        }
        listA0t.addAll(gll.A0D);
        set = gll.A0E;
        listA0t.removeAll(set);
        C30606EVx c30606EVx2 = gll.A0A;
        ECI.A1M(c30606EVx2.A0D);
        if (list == null) {
        }
        c30601EVp = c30606EVx2.A07;
        if (c30601EVp == null) {
        }
        progressBar = c30606EVx2.A03;
        if (progressBar != null) {
        }
    }

    public void A02() {
        this.A0F.clear();
        this.A0G.clear();
        this.A0D.clear();
        this.A0E.clear();
    }

    public void A03() {
        ProgressBar progressBar = this.A0A.A03;
        if (progressBar == null) {
            C24750yX.A0O("loadingIndicator");
            throw C0RU.createAndThrow();
        }
        progressBar.setVisibility(8);
        AbstractC165617oR.A1T(ECF.A10(this.A04), 2132029019);
        this.A08.A00.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A04() {
        Set set;
        if (C18O.A1W(this.A07, FKO.A02)) {
            if (this.A0F.isEmpty()) {
                set = this.A0G;
                if (!set.isEmpty()) {
                    return false;
                }
            }
        } else if (this.A0D.isEmpty()) {
            set = this.A0E;
            if (!set.isEmpty()) {
            }
        }
        return true;
    }
}

package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ax4 */
/* loaded from: classes6.dex */
public final class C23098Ax4 extends AndroidViewModel {
    public Application A00;
    public FbUserSession A01;
    public C273418w A02;
    public String A03;
    public C0K4 A04;
    public C0WC A05;
    public C0WC A06;
    public C0WF A07;
    public C0WF A08;

    public static final void A00(C23098Ax4 c23098Ax4, Boolean bool, InterfaceC60216UDy interfaceC60216UDy, boolean z, boolean z2) {
        C24750yX.A0G(interfaceC60216UDy, 2);
        C0WC c0wc = c23098Ax4.A06;
        do {
        } while (!c0wc.AH4(c0wc.getValue(), new BTG(interfaceC60216UDy, 8, z, z2, bool != null ? bool.booleanValue() : ((BTG) c23098Ax4.A08.getValue()).A01)));
        AbstractC22357AkI.A0Q(c23098Ax4.A02).A0H(z);
        if (C18N.A1X(C1CO.A08(), 36324896359340003L)) {
            C0WC c0wc2 = c23098Ax4.A05;
            C23891BPs c23891BPs = new C23891BPs();
            c23891BPs.A00 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22356AkH.A1U(c0wc2, c23891BPs);
        }
    }

    public final void A01() {
        Object value;
        BTG btg;
        C0WC c0wc = this.A06;
        ArrayList arrayListA0r = AbstractC22352AkD.A0r(((BTG) c0wc.getValue()).A00);
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0r);
        Iterator it = arrayListA0r.iterator();
        while (it.hasNext()) {
            C23944BRv c23944BRv = (C23944BRv) it.next();
            String str = c23944BRv.A01;
            String str2 = c23944BRv.A02;
            arrayListA1R.add(new C23944BRv(str, str2, C24750yX.A0Q(0, str, str2) ? 1 : 0, false));
        }
        do {
            value = c0wc.getValue();
            btg = (BTG) value;
        } while (!c0wc.AH4(value, BTG.A00(TSj.A00(arrayListA1R), btg.A02, btg.A03, btg.A04, btg.A01)));
    }
}

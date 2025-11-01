package p000X;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ax7 */
/* loaded from: classes6.dex */
public final class C23100Ax7 extends AndroidViewModel {
    public Application A00;
    public FbUserSession A01;
    public C273418w A02;
    public CWw A03;
    public C27490Cvz A04;
    public String A05;
    public C0WC A06;
    public C0WC A07;
    public C0WC A08;
    public InterfaceC880948m A09;

    public static final List A00(C23100Ax7 c23100Ax7, List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BRS brs = (BRS) it.next();
            long j = brs.A01;
            String str = brs.A0A;
            Uri uri = brs.A02;
            String str2 = brs.A09;
            String str3 = brs.A0B;
            String str4 = brs.A06;
            Integer numValueOf = Integer.valueOf(brs.A00);
            Integer num = brs.A04;
            boolean z = brs.A0E;
            boolean zA1H = AbstractC22357AkI.A0P(c23100Ax7.A02).A1H(c23100Ax7.A01);
            arrayListA0t.add(new C23940BRr(uri, brs.A03, numValueOf, num, str, str2, str3, str4, null, brs.A05, brs.A0D, brs.A0C, brs.A08, j, z, zA1H));
        }
        return arrayListA0t;
    }

    public final void A01(LifecycleOwner lifecycleOwner) {
        Object value;
        BRA bra;
        C0WC c0wc = this.A07;
        do {
            value = c0wc.getValue();
            BRA bra2 = (BRA) value;
            boolean z = bra2.A05;
            boolean z2 = bra2.A04;
            String str = bra2.A00;
            List list = bra2.A01;
            List list2 = bra2.A02;
            C18P.A1K(list, list2);
            bra = new BRA();
            bra.A03 = true;
            bra.A05 = z;
            bra.A04 = z2;
            bra.A00 = str;
            bra.A01 = list;
            bra.A02 = list2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!c0wc.AH4(value, bra));
        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22390Akq(lifecycleOwner, this, null, 25), ViewModelKt.getViewModelScope(this), 2);
    }

    public final void A02(LifecycleOwner lifecycleOwner, String str) {
        Object value;
        BRB brb;
        C24750yX.A0G(str, 0);
        String strA0r = AbstractC93744aC.A0r(str);
        if (strA0r.length() <= 0 || strA0r.equals(this.A05)) {
            return;
        }
        this.A05 = AbstractC93744aC.A0r(str);
        InterfaceC880948m interfaceC880948m = this.A09;
        if (interfaceC880948m != null && interfaceC880948m.BV1()) {
            InterfaceC880948m interfaceC880948m2 = this.A09;
            if (interfaceC880948m2 != null) {
                interfaceC880948m2.ADv(null);
            }
            this.A09 = null;
        }
        DAQ daq = DAQ.A05;
        String str2 = this.A05;
        if (!C24750yX.areEqual(DAQ.A00, str2 == null ? "" : str2)) {
            daq.A05(C0RG.A0C, DAQ.A00);
            DAQ.A00 = str2;
            DAQ.A00(283779930);
        }
        C0WC c0wc = this.A08;
        do {
            value = c0wc.getValue();
            BRB brb2 = (BRB) value;
            boolean z = brb2.A04;
            boolean z2 = brb2.A03;
            boolean z3 = brb2.A05;
            String str3 = brb2.A00;
            List list = brb2.A01;
            C24750yX.A0G(list, 5);
            brb = new BRB();
            brb.A02 = true;
            brb.A04 = z;
            brb.A03 = z2;
            brb.A05 = z3;
            brb.A00 = str3;
            brb.A01 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!c0wc.AH4(value, brb));
        this.A09 = AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), C29053DmF.A01(this, lifecycleOwner, str, null, 2), ViewModelKt.getViewModelScope(this), 2);
    }
}

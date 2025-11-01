package p000X;

import android.app.Application;
import android.net.Uri;
import android.text.SpannableString;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ax6 */
/* loaded from: classes6.dex */
public final class C23099Ax6 extends AndroidViewModel {
    public Application A00;
    public FbUserSession A01;
    public C273418w A02;
    public CWw A03;
    public MigColorScheme A04;
    public String A05;
    public C0WC A06;
    public C0WC A07;

    public static final C23940BRr A00(BRS brs, C23099Ax6 c23099Ax6) {
        long j = brs.A01;
        String str = brs.A0A;
        Uri uri = brs.A02;
        String str2 = brs.A09;
        String str3 = brs.A0B;
        String str4 = brs.A06;
        Integer numValueOf = Integer.valueOf(brs.A00);
        String str5 = brs.A07;
        Integer num = brs.A04;
        boolean z = brs.A0E;
        boolean zA1H = AbstractC22357AkI.A0P(c23099Ax6.A02).A1H(c23099Ax6.A01);
        return new C23940BRr(uri, brs.A03, numValueOf, num, str, str2, str3, str4, str5, brs.A05, brs.A0D, brs.A0C, brs.A08, j, z, zA1H);
    }

    public final void A01() {
        Object value;
        BRN brnA00;
        CWw cWw = this.A03;
        cWw.A02.A03();
        cWw.A01.A00 = null;
        C0WC c0wc = this.A07;
        do {
            value = c0wc.getValue();
            BRN brn = (BRN) value;
            C17700kr c17700kr = C17700kr.A00;
            String str = brn.A02;
            String str2 = brn.A01;
            boolean z = brn.A08;
            boolean z2 = brn.A06;
            boolean z3 = brn.A07;
            boolean z4 = brn.A0B;
            boolean z5 = brn.A0A;
            boolean z6 = brn.A09;
            SpannableString spannableString = brn.A00;
            boolean z7 = brn.A04;
            C18O.A1K(str, 0, str2);
            C24750yX.A0G(c17700kr, 11);
            brnA00 = BRN.A00(str, str2, z, z2, z3);
            brnA00.A0B = z4;
            brnA00.A0A = z5;
            brnA00.A09 = z6;
            brnA00.A00 = spannableString;
            brnA00.A05 = false;
            brnA00.A04 = z7;
            brnA00.A03 = c17700kr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!c0wc.AH4(value, brnA00));
    }

    public final void A02(LifecycleOwner lifecycleOwner) {
        Object value;
        BRN brnA00;
        C0WC c0wc = this.A07;
        do {
            value = c0wc.getValue();
            BRN brn = (BRN) value;
            String str = brn.A02;
            String str2 = brn.A01;
            boolean z = brn.A08;
            boolean z2 = brn.A06;
            boolean z3 = brn.A07;
            boolean z4 = brn.A0B;
            boolean z5 = brn.A0A;
            boolean z6 = brn.A09;
            SpannableString spannableString = brn.A00;
            boolean z7 = brn.A04;
            List list = brn.A03;
            C24750yX.A0G(str, 0);
            AbstractC165617oR.A1V(str2, 1, list);
            brnA00 = BRN.A00(str, str2, z, z2, z3);
            brnA00.A0B = z4;
            brnA00.A0A = z5;
            brnA00.A09 = z6;
            brnA00.A00 = spannableString;
            brnA00.A05 = true;
            brnA00.A04 = z7;
            brnA00.A03 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!c0wc.AH4(value, brnA00));
        AbstractC42681u7.A02(null, null, new C22390Akq(lifecycleOwner, this, null, 17), ViewModelKt.getViewModelScope(this), 3);
    }
}

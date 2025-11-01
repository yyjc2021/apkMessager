package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Optional;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Ff9 {
    public FbUserSession A00;
    public C0M4 A01;
    public C33721FuV A02;
    public C56333S1c A03;
    public FiZ A04;
    public Optional A05;

    public UB0 A00(Context context, SUL sul) {
        int iOrdinal = sul.ordinal();
        if (iOrdinal == 5) {
            this.A01.get();
            FbUserSession fbUserSession = this.A00;
            boolean zA0V = C24750yX.A0V(context, fbUserSession);
            F01 f01 = new F01(context);
            f01.setId(R.id._name_removed__res_0x7f0b0e63);
            f01.A00 = fbUserSession;
            f01.A02 = new EN4(f01, zA0V ? 1 : 0);
            f01.A05 = new GnK(f01);
            f01.A07 = new GnR(f01);
            f01.A03 = AbstractC22354AkF.A0G();
            f01.A06 = new GnO(f01);
            f01.A0T(C01932._name_removed__res_0x7f1e0423);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            f01.A04 = this.A02;
            return f01;
        }
        if (iOrdinal == 2) {
            FbUserSession fbUserSession2 = this.A00;
            F02 f02 = new F02(context);
            f02.setId(R.id._name_removed__res_0x7f0b0e63);
            f02.A0B = new C35540Gu3(f02);
            f02.A06 = new EN4(f02, 0);
            f02.A07 = C271818c.A00(16691);
            f02.A02 = new C34546GbJ(f02, 0);
            f02.A01 = new C34546GbJ(f02, 1);
            f02.A05 = new C34810Gfh(f02, 2);
            f02.A08 = C271918d.A00(67794);
            f02.A03 = fbUserSession2;
            C02M.A05("ThreadViewFragmentBubbleContentView", 2046690275);
            try {
                f02.A0T(C01932._name_removed__res_0x7f1e0423);
                f02.A00 = AbstractC07540Bh.A02(f02, R.id._name_removed__res_0x7f0b0717);
                C02M.A00(139732798);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                f02.A09 = this.A02;
                return f02;
            } catch (Throwable th) {
                C02M.A00(702936984);
                throw th;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 3) {
                F03 f03 = new F03(context);
                f03.setId(R.id._name_removed__res_0x7f0b0e63);
                f03.A0T(C01932._name_removed__res_0x7f1e0422);
                View viewFindViewById = f03.findViewById(R.id._name_removed__res_0x7f0b0fc9);
                C0CO.A02(viewFindViewById);
                viewFindViewById.setTag(R.id._name_removed__res_0x7f0b08ba, true);
                f03.A00 = this.A03;
                return f03;
            }
            if (iOrdinal == 4) {
                F04 f04 = new F04(context);
                f04.setId(R.id._name_removed__res_0x7f0b0e63);
                f04.A0T(C01932._name_removed__res_0x7f1e0421);
                f04.A00 = this.A03;
                return f04;
            }
        } else if (this.A05.orNull() != null) {
            C24750yX.A0G(context, 1);
            F05 f05 = new F05(context);
            f05.setId(R.id._name_removed__res_0x7f0b0e63);
            f05.A0C = C273518x.A00(68049);
            f05.A07 = C273318u.A01(context, 65788);
            f05.A0F = C273318u.A00(68230);
            f05.A0D = C273518x.A00(99852);
            f05.A08 = C273318u.A00(16656);
            f05.A09 = C273318u.A00(67440);
            f05.A0B = C273318u.A00(68110);
            f05.A0A = C273518x.A00(83029);
            f05.A0E = C273318u.A01(context, 67045);
            f05.A0G = C273318u.A00(67247);
            f05.A0I = new ENG(context, f05, (C4Di) C273418w.A0D(f05.A07));
            C33891cx c33891cx = new C33891cx();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("defer_init", false);
            c33891cx.setArguments(bundleA0G);
            f05.A0J = c33891cx;
            f05.A06 = new EN4(f05, 3);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            f05.A0H = this.A03;
            return f05;
        }
        return null;
    }
}

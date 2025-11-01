package p000X;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.time.Instant;

/* loaded from: classes6.dex */
public final class Aws extends AndroidViewModel {
    public Application A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    public final void A00(Bundle bundle, CIp cIp) {
        if (bundle == null) {
            int iOrdinal = cIp.ordinal();
            DMU dmuA0T = AbstractC22357AkI.A0T(this.A06);
            FbUserSession fbUserSession = this.A02;
            if (iOrdinal != 0) {
                EnumC25999CMt enumC25999CMt = EnumC25999CMt.A05;
                C24750yX.A0G(fbUserSession, 0);
                DMU.A01(fbUserSession, dmuA0T, enumC25999CMt, null, null);
                AbstractC22357AkI.A0T(this.A06).A0D("DEFAULT_EB_REQUESTED", ConstantsKt.CAMERA_ID_BACK);
                C22F c22fA0U = AbstractC22356AkH.A0U(this.A05);
                FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(c22fA0U);
                C28061Ce c28061Ce = C1DM.A5p;
                int i = 0;
                int iAtr = fbSharedPreferencesA03.Atr(AbstractC462821t.A00(c22fA0U, c28061Ce), 0);
                String str = ((C1GO) C273418w.A0D(c22fA0U.A00)).A01;
                FbSharedPreferences fbSharedPreferencesA032 = C22F.A03(c22fA0U);
                C28061Ce c28061Ce2 = C1DM.A5q;
                String strBGH = fbSharedPreferencesA032.BGH(AbstractC462821t.A00(c22fA0U, c28061Ce2));
                if (str != null && str.equals(strBGH)) {
                    i = 1;
                }
                AbstractC22357AkI.A0T(this.A06).A0B("IMPRESSION_COUNT", iAtr + (i ^ 1));
                if (i != 0) {
                    AbstractC22357AkI.A0T(this.A06).A09("DEFAULT_EB_UPSELL_IMPRESSION_SHOWN_IN_CURRENT_SESSION");
                }
                C22F c22fA0U2 = AbstractC22356AkH.A0U(this.A05);
                String str2 = ((C1GO) C273418w.A0D(c22fA0U2.A00)).A01;
                String strBGH2 = C22F.A03(c22fA0U2).BGH(AbstractC462821t.A00(c22fA0U2, c28061Ce2));
                if (str2 == null || strBGH2 == null || !strBGH2.equals(str2)) {
                    int iAtr2 = C22F.A03(c22fA0U2).Atr(AbstractC462821t.A00(c22fA0U2, c28061Ce), 0) + 1;
                    C48c c48cA02 = C22F.A02(c22fA0U2);
                    c48cA02.Ck8(AbstractC462821t.A00(c22fA0U2, c28061Ce), iAtr2);
                    c48cA02.commitImmediately();
                    C48c c48cA022 = C22F.A02(c22fA0U2);
                    c48cA022.CkF(AbstractC462821t.A00(c22fA0U2, c28061Ce2), str2);
                    c48cA022.commitImmediately();
                    C28061Ce c28061Ce3 = C1DM.A5o;
                    C28061Ce c28061CeA00 = AbstractC462821t.A00(c22fA0U2, c28061Ce3);
                    if (!C22F.A03(c22fA0U2).BRj(c28061CeA00) || Instant.ofEpochMilli(C18O.A06(C22F.A03(c22fA0U2), c28061CeA00)) == null) {
                        InterfaceC17960lN interfaceC17960lNA00 = C22F.A00(c22fA0U2);
                        C24750yX.A0G(interfaceC17960lNA00, 0);
                        Instant instantOfEpochMilli = Instant.ofEpochMilli(interfaceC17960lNA00.now());
                        C24750yX.A0C(instantOfEpochMilli);
                        C48c c48cA023 = C22F.A02(c22fA0U2);
                        c48cA023.CkB(AbstractC462821t.A00(c22fA0U2, c28061Ce3), instantOfEpochMilli.toEpochMilli());
                        c48cA023.commitImmediately();
                    }
                }
                C22F.A03(c22fA0U2).Atr(AbstractC462821t.A00(c22fA0U2, c28061Ce), 0);
            } else {
                EnumC25999CMt enumC25999CMt2 = EnumC25999CMt.A04;
                C24750yX.A0G(fbUserSession, 0);
                DMU.A01(fbUserSession, dmuA0T, enumC25999CMt2, null, null);
                AbstractC22357AkI.A0T(this.A06).A09("DEFAULT_EB_UPSELL_IMPRESSION");
                AbstractC22357AkI.A0T(this.A06).A0D("DEFAULT_EB_REQUESTED", ConstantsKt.CAMERA_ID_FRONT);
                AbstractC22357AkI.A0T(this.A06).A0B("IMPRESSION_COUNT", ((int) AbstractC22356AkH.A0U(this.A05).A0A()) + 1);
                C22F c22fA0U3 = AbstractC22356AkH.A0U(this.A05);
                long jA0A = c22fA0U3.A0A() + 1;
                C48c c48cA024 = C22F.A02(c22fA0U3);
                c48cA024.CkB(AbstractC462821t.A00(c22fA0U3, C1DM.A5u), jA0A);
                c48cA024.commitImmediately();
                c22fA0U3.A0A();
                InterfaceC17960lN interfaceC17960lNA002 = C22F.A00(c22fA0U3);
                C24750yX.A0G(interfaceC17960lNA002, 0);
                Instant instantOfEpochMilli2 = Instant.ofEpochMilli(interfaceC17960lNA002.now());
                C24750yX.A0C(instantOfEpochMilli2);
                C48c c48cA025 = C22F.A02(c22fA0U3);
                c48cA025.CkB(AbstractC462821t.A00(c22fA0U3, C1DM.A5w), instantOfEpochMilli2.toEpochMilli());
                c48cA025.commitImmediately();
            }
            ((C77473il) C273418w.A0D(this.A03)).A00();
        }
    }
}

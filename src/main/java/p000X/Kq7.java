package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class Kq7 extends AbstractC37439Hqf {
    public static final String __redex_internal_original_name = "MsgrThirdPartyOAuthDebugFragment";

    public Kq7(int i) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C24750yX.A0G(view, 0);
        List listA1H = AbstractC16250gj.A1H("1187819425717021, Amazon BwP", "9864048170275012, Mercado Libre", "1895670801286852, Shein", "1023491279980889, Spotify", "504910018845826, Microsoft calendar", "621332870257820, Microsoft email");
        HV9 hv9 = new HV9(this, 11);
        J5R j5r = new J5R();
        j5r.A01 = "Select/enter OAuth integration ID";
        j5r.A02 = listA1H;
        j5r.A00 = "Launch OAuth Linking";
        j5r.A03 = hv9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0D(C24750yX.A07(AbstractC37439Hqf.A0A(j5r, null)));
    }

    public Kq7() {
    }
}

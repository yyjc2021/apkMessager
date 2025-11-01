package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public abstract class FiO {
    public static final User A00(PlatformSearchUserData platformSearchUserData) {
        C24750yX.A0G(platformSearchUserData, 0);
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A04(platformSearchUserData.A05);
        c1cpA0g.A0S = ((PlatformSearchData) platformSearchUserData).A01;
        c1cpA0g.A1O = platformSearchUserData.A06;
        c1cpA0g.A0h = ((PlatformSearchData) platformSearchUserData).A02;
        c1cpA0g.A1b = true;
        c1cpA0g.A1d = ((PlatformSearchData) platformSearchUserData).A00 == EnumC32446FKo.A04;
        c1cpA0g.A0P = C1CR.A08;
        c1cpA0g.A0p = platformSearchUserData.A01;
        return ECF.A11(c1cpA0g);
    }
}

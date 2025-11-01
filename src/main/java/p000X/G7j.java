package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;

/* loaded from: classes7.dex */
public final class G7j {
    public final C0M4 A00 = C271918d.A00(67698);

    public EnumC51172Oe A00(PlatformSearchData platformSearchData) {
        FbUserSession fbUserSessionA01 = C1BN.A01();
        if (platformSearchData.A00.ordinal() == 2) {
            return EnumC51172Oe.A0H;
        }
        EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
        if (!(platformSearchData instanceof PlatformSearchUserData)) {
            return enumC51172Oe;
        }
        PlatformSearchUserData platformSearchUserData = (PlatformSearchUserData) platformSearchData;
        if (!platformSearchUserData.A07) {
            return enumC51172Oe;
        }
        EnumC51172Oe enumC51172Oe2 = EnumC51172Oe.A01;
        this.A00.get();
        C8VF.A00(fbUserSessionA01, C0RG.A01, platformSearchUserData.A05);
        return enumC51172Oe2;
    }
}

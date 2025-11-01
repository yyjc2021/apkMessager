package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.communitycreation.navigation.impl.CommunityCreationNavigationImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class Cv7 {
    public C26711CiK A00;

    public static Cv7 A00(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C4CP c4cp) {
        C26711CiK c26711CiK = (C26711CiK) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_communitycreation_navigation_CommunityCreationNavigationInterfaceSpec", "Navigation", new Object[]{context, interfaceC875145m, fbUserSession, c4cp});
        Cv7 cv7 = new Cv7();
        cv7.A00 = c26711CiK;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cv7;
    }

    public void A01(String str, Function0 function0) {
        C27343Ct2 c27343Ct2 = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c27343Ct2.A06;
        c1ye.A05("messaging.communitymessaging.communitycreation.navigation.CommunityCreationNavigationInterfaceSpec", "navigateToNux");
        try {
            if (C27343Ct2.A00(c27343Ct2)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.communitycreation.navigation.impl.CommunityCreationNavigationImplementation", "navigateToNux");
                try {
                    try {
                        CommunityCreationNavigationImplementation communityCreationNavigationImplementation = c27343Ct2.A04;
                        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(communityCreationNavigationImplementation.A03);
                        boolean zEquals = str.equals("community_creation_ia_inbox_folders");
                        c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, D0D.A01(str), null, null, null, null, "community_create_button", zEquals ? "ia_inbox" : "omnipicker", AbstractC76793hO.A00(214), "messenger", null, zEquals ? C18O.A0x("section", "messenger_standalone_communities") : null));
                        InterfaceC875145m interfaceC875145m = communityCreationNavigationImplementation.A02;
                        C4CP c4cp = communityCreationNavigationImplementation.A05;
                        Bundle bundleA0C = AbstractC22356AkH.A0C(interfaceC875145m, 0);
                        bundleA0C.putString("community_creation_nux_entry_point", str);
                        C23371B5r c23371B5r = new C23371B5r();
                        c23371B5r.setArguments(bundleA0C);
                        AbstractC22352AkD.A17(c23371B5r, interfaceC875145m, C23371B5r.__redex_internal_original_name);
                        c23371B5r.A03 = c4cp;
                        c23371B5r.A05 = function0;
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}

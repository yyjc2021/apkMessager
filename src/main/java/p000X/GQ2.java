package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.newfriendbump.bottomsheet.turnonupsell.NewFriendBumpTurnOnUpsellBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes7.dex */
public final class GQ2 {
    public static final GQ2 A00 = new GQ2();

    public static final void A00(C0X0 c0x0, FbUserSession fbUserSession, DrawerFolderKey drawerFolderKey) {
        C24750yX.A0G(fbUserSession, 1);
        if ((drawerFolderKey instanceof FolderNameDrawerFolderKey) && ((FolderNameDrawerFolderKey) drawerFolderKey).A00 == EnumC28011By.A0J && C18N.A1X(ECF.A0w(66945), 72341349643328327L)) {
            A00.A01(c0x0, C39E.LEFT_NAV, "");
        }
    }

    public final void A01(C0X0 c0x0, C39E c39e, String str) {
        GQW gqw = (GQW) C272118f.A01(99605);
        C271818c c271818cA00 = C271818c.A00(66945);
        C28051Cd c28051Cd = GQW.A08;
        if (C273418w.A0B(gqw.A02).Ac7(C1DM.A3K, true)) {
            return;
        }
        c271818cA00.get();
        if (C18N.A1X(C1CO.A03(), 2378184358857218889L)) {
            c271818cA00.get();
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(gqw.A02);
            C28051Cd c28051Cd2 = GQW.A08;
            if (fbSharedPreferencesA0B.Atr(c28051Cd2, 0) >= C18N.A08(C1CO.A03(), 72622824619246758L) || gqw.A00 >= C18N.A08(C1CO.A03(), 72622824619312295L)) {
                return;
            }
            c271818cA00.get();
            if (C18N.A1X(C1CO.A03(), 72341349643459400L)) {
                CHG chg = MigBottomSheetDialogFragment.A00;
                Bundle bundleA00 = AbstractC071909t.A00(AbstractC22356AkH.A1b("arg_other_recipient_id", str, C18N.A17("arg_entrypoint", c39e)));
                NewFriendBumpTurnOnUpsellBottomSheetFragment newFriendBumpTurnOnUpsellBottomSheetFragment = new NewFriendBumpTurnOnUpsellBottomSheetFragment();
                newFriendBumpTurnOnUpsellBottomSheetFragment.setArguments(bundleA00);
                newFriendBumpTurnOnUpsellBottomSheetFragment.A0x(c0x0, "NewFriendBumpTurnOnUpsellBottomSheetFragment");
                GQW gqw2 = (GQW) C272118f.A01(99605);
                C18O.A1H(C273418w.A0B(gqw2.A02).edit(), c28051Cd2, C273418w.A0B(gqw2.A02).Atr(c28051Cd2, 0));
                gqw2.A00++;
                AbstractC272018e.A05(99588);
                C82653sT.A03(c39e, str);
            }
        }
    }
}

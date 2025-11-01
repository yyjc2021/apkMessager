package p000X;

import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.SpecialDrawerFolderKey;

/* loaded from: classes7.dex */
public final class GI6 {
    public final C273418w A00 = C273518x.A00(98348);
    public final C273418w A01 = C273318u.A00(99711);

    public static final C2GH A00(BRJ brj) {
        DrawerFolderKey drawerFolderKey = brj.A03;
        if (!(drawerFolderKey instanceof FolderNameDrawerFolderKey)) {
            if (!(drawerFolderKey instanceof SpecialDrawerFolderKey)) {
                return null;
            }
            Integer num = ((SpecialDrawerFolderKey) drawerFolderKey).A00;
            Fi5 fi5 = Fi5.$redex_init_class;
            if (num.intValue() == 0) {
                return C2GH.MARKETPLACE;
            }
            return null;
        }
        EnumC28011By enumC28011By = ((FolderNameDrawerFolderKey) drawerFolderKey).A00;
        Fi5 fi52 = Fi5.$redex_init_class;
        int iOrdinal = enumC28011By.ordinal();
        if (iOrdinal == 1) {
            return C2GH.CHATS;
        }
        if (iOrdinal == 2) {
            return C2GH.MESSAGE_REQUESTS;
        }
        return null;
    }
}

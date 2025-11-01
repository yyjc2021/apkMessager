package p000X;

import com.facebook.messaging.navigation.home.drawer.model.AiCreationDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.C0160x78af752d;
import com.facebook.messaging.navigation.home.drawer.model.C0161x3417c634;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DiscoverPublicChannelsDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.PublicChannelsInvitesDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.SpecialDrawerFolderKey;

/* renamed from: X.GJd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34346GJd {
    public static final C34346GJd A00 = new C34346GJd();

    public final Integer A00(DrawerFolderKey drawerFolderKey) {
        if (drawerFolderKey instanceof FolderNameDrawerFolderKey) {
            EnumC28011By enumC28011By = ((FolderNameDrawerFolderKey) drawerFolderKey).A00;
            AbstractC33216Fls abstractC33216Fls = AbstractC33216Fls.$redex_init_class;
            switch (enumC28011By.ordinal()) {
                case 1:
                    return C0RG.A09;
                case 2:
                    return C0RG.A02;
                case 4:
                    return C0RG.A01;
                case 16:
                    return C0RG.A0N;
                case 25:
                    return C0RG.A1G;
                case 36:
                    return C0RG.A04;
                default:
                    return C0RG.A03;
            }
        }
        if (drawerFolderKey instanceof AiHomeDrawerFolderKey) {
            return C0RG.A0C;
        }
        if (drawerFolderKey instanceof AiCreationDrawerFolderKey) {
            return C0RG.A0j;
        }
        if (drawerFolderKey instanceof SpecialDrawerFolderKey) {
            Integer num = ((SpecialDrawerFolderKey) drawerFolderKey).A00;
            AbstractC33216Fls abstractC33216Fls2 = AbstractC33216Fls.$redex_init_class;
            if (num.intValue() == 0) {
                return C0RG.A1O;
            }
            throw C18N.A16();
        }
        if (!(drawerFolderKey instanceof DiscoverPublicChannelsDrawerFolderKey) && !(drawerFolderKey instanceof PublicChannelsInvitesDrawerFolderKey) && !(drawerFolderKey instanceof CommunityDrawerFolderKey)) {
            if (drawerFolderKey instanceof HM5) {
                if (!(drawerFolderKey instanceof C0161x3417c634)) {
                    if (drawerFolderKey instanceof C0160x78af752d) {
                        return C0RG.A0Y;
                    }
                    throw C18N.A16();
                }
            }
            return C0RG.A03;
        }
        return C0RG.A0N;
    }
}

package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class EDC {
    public static final void A00(C2GJ c2gj, C2GN c2gn, C2GH c2gh, int i) {
        if (!C18N.A1X(C1CO.A08(), 36318677246687270L) || i <= 0) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1709));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(c2gh, C18M.A00(329));
            c62112rgA0A.A5q(c2gn, C18M.A00(330));
            c62112rgA0A.A6X("badge_count", C18N.A0l(i));
            c62112rgA0A.A5q(c2gj, "badge_surface");
            c62112rgA0A.Beo();
        }
    }

    public final void A01(C2GJ c2gj, C2GH c2gh, C42271tO c42271tO) {
        C24750yX.A0G(c2gh, 1);
        String str = c42271tO.A01;
        A00(c2gj, (C24750yX.areEqual(str, "RED_WITH_TEXT") || C24750yX.areEqual(str, C18M.A00(24))) ? C2GN.COUNT : C2GN.BINARY, c2gh, c42271tO.A00);
    }

    public final void A02(C2GJ c2gj, Map map) {
        FOF fof;
        if (C18N.A1X(C1CO.A08(), 36318677246687270L)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1710));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A5q(c2gj, "badge_surface");
                ArrayList arrayListA11 = ECH.A11(map);
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    C2GH c2gh = (C2GH) entryA13.getKey();
                    C2GP c2gp = (C2GP) entryA13.getValue();
                    switch (c2gh.ordinal()) {
                        case 1:
                            fof = FOF.CALLS;
                            break;
                        case 2:
                            fof = FOF.CHATS;
                            break;
                        case 3:
                            fof = FOF.DRAWER;
                            break;
                        case 4:
                            fof = FOF.FB_ENTRY_POINT;
                            break;
                        case 5:
                            fof = FOF.INBOX_PROFILE_IMAGE;
                            break;
                        case 6:
                            fof = FOF.MARKETPLACE;
                            break;
                        case 7:
                            fof = FOF.MESSAGE_REQUESTS;
                            break;
                        case 8:
                            fof = FOF.SETTINGS;
                            break;
                        case 9:
                            fof = FOF.STORIES;
                            break;
                        case 10:
                            fof = FOF.SWITCH_ACCOUNT;
                            break;
                        case 11:
                            fof = FOF.IA_CHANNELS_FOLDER;
                            break;
                        case 12:
                        case 13:
                        default:
                            fof = FOF.UNKNOWN;
                            break;
                        case 14:
                            fof = FOF.PEOPLE_TAB_UNREAD_STORIES;
                            break;
                    }
                    int iOrdinal = c2gp.A01.ordinal();
                    int i = c2gp.A00;
                    AbstractC22356AkH.A1V(fof, iOrdinal == 1 ? String.valueOf(i) : i > 0 ? "true" : "false", arrayListA11);
                }
                c62112rgA0A.A6Z("badge_data", C05A.A08(arrayListA11));
                c62112rgA0A.Beo();
            }
        }
    }
}

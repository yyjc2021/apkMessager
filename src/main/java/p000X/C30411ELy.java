package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.navigation.home.drawer.model.C0160x78af752d;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.ShortcutFolderKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.ELy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30411ELy implements C4A8 {
    public final /* synthetic */ AbstractC140106h3 A00;

    public C30411ELy(AbstractC140106h3 abstractC140106h3) {
        this.A00 = abstractC140106h3;
    }

    @Override // p000X.C4A8
    public void Bhh(List list) {
        FO8 fo8;
        DrawerFolderKey drawerFolderKey;
        Object next;
        C30452ENs c30452ENs;
        HeterogeneousMap heterogeneousMap;
        AbstractC140106h3 abstractC140106h3 = this.A00;
        FolderNameDrawerFolderKey folderNameDrawerFolderKey = AbstractC140106h3.A0U;
        FbUserSession fbUserSession = abstractC140106h3.A00;
        if (fbUserSession != null) {
            if (C18N.A1X(ECF.A0w(99777), 2378185823441003696L)) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    C30452ENs c30452ENs2 = (C30452ENs) ((C51802Rf) next).A05;
                    if ((c30452ENs2 != null ? c30452ENs2.A00.A03 : null) instanceof HM5) {
                        break;
                    }
                }
                C51802Rf c51802Rf = (C51802Rf) next;
                if (c51802Rf != null && (c30452ENs = (C30452ENs) c51802Rf.A05) != null && (heterogeneousMap = c30452ENs.A00.A04) != null && heterogeneousMap.A00(C23974BVp.A01) != null) {
                    C32701FYi c32701FYi = (C32701FYi) C1C7.A05(fbUserSession, 82692);
                    C273418w.A0E(c32701FYi.A02).execute(new RunnableC36027HBv(c32701FYi, 1));
                }
            }
            if (abstractC140106h3.A00 != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    C30452ENs c30452ENs3 = (C30452ENs) ((C51802Rf) it2.next()).A05;
                    if (c30452ENs3 != null && (drawerFolderKey = c30452ENs3.A00.A03) != null) {
                        arrayListA0t.add(drawerFolderKey);
                    }
                }
                ArrayList<ShortcutFolderKey> arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj : arrayListA0t) {
                    if (obj instanceof ShortcutFolderKey) {
                        arrayListA0t2.add(obj);
                    }
                }
                if (arrayListA0t2.isEmpty()) {
                    return;
                }
                GRh gRh = (GRh) C272118f.A01(101295);
                CNR cnr = CNR.ONE_PX_IMPRESSION;
                FOJ foj = FOJ.MENU_MAIN_PAGE;
                FOJ fojA00 = AbstractC33218Flu.A00(C0RG.A0H);
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t2);
                for (ShortcutFolderKey shortcutFolderKey : arrayListA0t2) {
                    C24750yX.A0G(shortcutFolderKey, 0);
                    EnumC32465FLh enumC32465FLh = shortcutFolderKey.A00;
                    AbstractC33215Flr abstractC33215Flr = AbstractC33215Flr.$redex_init_class;
                    switch (enumC32465FLh.ordinal()) {
                        case 0:
                            fo8 = FO8.MARKETPLACE_FB_SHORTCUT;
                            break;
                        case 1:
                            fo8 = FO8.VIDEO_FB_SHORTCUT;
                            break;
                        case 2:
                            fo8 = FO8.GROUPS_FB_SHORTCUT;
                            break;
                        case 3:
                            fo8 = FO8.GAMES_FB_SHORTCUT;
                            break;
                        case 4:
                            fo8 = FO8.DATING_FB_SHORTCUT;
                            break;
                        case 5:
                            fo8 = FO8.EVENTS_FB_SHORTCUT;
                            break;
                        default:
                            throw C18N.A16();
                    }
                    arrayListA1R.add(fo8);
                }
                C30588ETp c30588ETp = new C30588ETp();
                ECF.A1M(foj, c30588ETp);
                ECH.A1D(FOC.FACEBOOK_SHORTCUTS, fojA00, c30588ETp, "minor_surface");
                C30586ETn c30586ETn = new C30586ETn();
                C30587ETo c30587ETo = new C30587ETo();
                c30587ETo.A07("id", (String) gRh.A00.get());
                c30586ETn.A02(c30587ETo, "menu_session");
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "msgr_menu_event_impression");
                if (c62112rgA0A.isSampled() && C18N.A1X(C1CO.A03(), 72342814227178671L)) {
                    c62112rgA0A.A5q(cnr, "event_type");
                    c62112rgA0A.A7h(c30588ETp, "surface");
                    c62112rgA0A.A7h(c30586ETn, "action_context");
                    c62112rgA0A.A7u("fb_shortcuts", arrayListA1R);
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0134 A[Catch: all -> 0x014b, TRY_LEAVE, TryCatch #0 {all -> 0x014b, blocks: (B:29:0x00b0, B:30:0x00b6, B:32:0x00bc, B:34:0x00c9, B:36:0x00cd, B:38:0x00dd, B:40:0x00e5, B:42:0x00fc, B:44:0x0105, B:46:0x010b, B:58:0x012c, B:60:0x0134, B:56:0x0126, B:63:0x0143, B:64:0x014a), top: B:71:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0153  */
    @Override // p000X.C4A8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bm2(C51802Rf c51802Rf) {
        Object next;
        boolean z;
        boolean z2;
        C22724AqU c22724AqUA0S;
        CommunityMessagingLoggerModel communityMessagingLoggerModel;
        C23974BVp c23974BVp;
        C30452ENs c30452ENs = (C30452ENs) c51802Rf.A05;
        if (c30452ENs != null) {
            BRJ brj = c30452ENs.A00;
            if (!(brj.A03 instanceof CommunityDrawerFolderKey) || (c23974BVp = (C23974BVp) brj.A04.A00(C23974BVp.A01)) == null || c23974BVp.A00 == null) {
                DrawerFolderKey drawerFolderKey = brj.A03;
                String str = "fbUserSession";
                if (drawerFolderKey instanceof CommunityDrawerFolderKey) {
                    C24750yX.A0K(drawerFolderKey, AbstractC93724aA.A00(187));
                    CommunityDrawerFolderKey communityDrawerFolderKey = (CommunityDrawerFolderKey) drawerFolderKey;
                    AbstractC140106h3 abstractC140106h3 = this.A00;
                    FSV fsv = abstractC140106h3.A06;
                    if (fsv == null) {
                        str = "communitiesListImpressionLogger";
                    } else if (abstractC140106h3.A00 != null) {
                        Long lValueOf = Long.valueOf(communityDrawerFolderKey.A00);
                        String str2 = communityDrawerFolderKey.A02;
                        c22724AqUA0S = AbstractC22357AkI.A0S(fsv.A00);
                        communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, AbstractC93754aD.A0s(lValueOf), str2, null, null, "community_item", "communities_list", "community_list_row_rendered", "ia_inbox", null, null);
                        c22724AqUA0S.A02(communityMessagingLoggerModel);
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (drawerFolderKey instanceof C0160x78af752d) {
                    AbstractC140106h3 abstractC140106h32 = this.A00;
                    FSV fsv2 = abstractC140106h32.A06;
                    if (fsv2 != null) {
                        if (abstractC140106h32.A00 != null) {
                            c22724AqUA0S = AbstractC22357AkI.A0S(fsv2.A00);
                            communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, null, null, null, null, AbstractC22351AkC.A00(509), "communities_list", "community_creation_entry_point_rendered", "ia_inbox", null, null);
                            c22724AqUA0S.A02(communityMessagingLoggerModel);
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
            } else {
                HashMap map = this.A00.A0E;
                DrawerFolderKey drawerFolderKey2 = brj.A03;
                if (!map.containsKey(drawerFolderKey2)) {
                    map.put(drawerFolderKey2, brj);
                }
            }
        }
        AbstractC140106h3 abstractC140106h33 = this.A00;
        FolderNameDrawerFolderKey folderNameDrawerFolderKey = AbstractC140106h3.A0U;
        C02M.A05("HomeDrawerFragmentBase.maybeEndDrawerLoad", -716083511);
        try {
            Iterator it = abstractC140106h33.A0F.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Integer num = ((BRK) next).A02;
                if (num == C0RG.A00 || num == C0RG.A0C) {
                    break;
                }
            }
            BRK brk = (BRK) next;
            C34331dm c34331dm = (C34331dm) C273418w.A0D(abstractC140106h33.A0K);
            FbUserSession fbUserSession = abstractC140106h33.A00;
            if (fbUserSession != null) {
                if (!c34331dm.A03(fbUserSession, 66) || C18N.A1X(C22937Au9.A01((C22937Au9) C273418w.A0D(abstractC140106h33.A0L)), 36323118243008393L)) {
                    z2 = false;
                    if (brk == null || !z) {
                        z2 = true;
                        if (brk != null || brk.A01 == C0RG.A01) {
                        }
                        C02M.A00(1620549503);
                        return;
                    }
                    EM2 em2A1Y = abstractC140106h33.A1Y();
                    if (abstractC140106h33.A00 != null) {
                        EM2.A00(em2A1Y, "", (short) 2, !z2);
                        C02M.A00(1620549503);
                        return;
                    }
                } else {
                    C273418w.A0G(abstractC140106h33.A0N);
                    if (abstractC140106h33.A00 != null) {
                        if (!C124205t1.A00()) {
                            z = ((C41121qz) C273418w.A0D(abstractC140106h33.A0M)).A00();
                            z2 = false;
                            if (brk == null) {
                            }
                            z2 = true;
                            if (brk != null) {
                            }
                            EM2 em2A1Y2 = abstractC140106h33.A1Y();
                            if (abstractC140106h33.A00 != null) {
                            }
                        }
                    }
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        } catch (Throwable th) {
            C02M.A00(-1188740675);
            throw th;
        }
    }

    @Override // p000X.C4A8
    public void Bm4(C51802Rf c51802Rf) {
    }

    @Override // p000X.C4A8
    public void D0Q(boolean z) {
    }

    @Override // p000X.C4A8
    public void DII(AnonymousClass033 anonymousClass033, boolean z) {
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DiscoverPublicChannelsDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerSnippetInfo;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.PublicChannelsInvitesDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.SpecialDrawerFolderKey;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.6h2 */
/* loaded from: classes4.dex */
public final class C140096h2 implements C4M3 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public Map A04;

    public static final String A00(DrawerFolderKey drawerFolderKey) {
        if (drawerFolderKey instanceof FolderNameDrawerFolderKey) {
            EnumC28011By enumC28011By = ((FolderNameDrawerFolderKey) drawerFolderKey).A00;
            AbstractC33217Flt abstractC33217Flt = AbstractC33217Flt.$redex_init_class;
            int iOrdinal = enumC28011By.ordinal();
            return iOrdinal != 1 ? iOrdinal != 4 ? iOrdinal != 2 ? iOrdinal == 25 ? "friend_requests" : "inbox_ia_screen" : "message_requests" : "archive" : "chats";
        }
        if (drawerFolderKey instanceof CommunityDrawerFolderKey) {
            return "community";
        }
        if (drawerFolderKey instanceof DiscoverPublicChannelsDrawerFolderKey) {
            return C18M.A00(245);
        }
        if (drawerFolderKey instanceof PublicChannelsInvitesDrawerFolderKey) {
            return C18M.A00(549);
        }
        if (drawerFolderKey instanceof AiHomeDrawerFolderKey) {
            return "ai_studio";
        }
        if (!(drawerFolderKey instanceof SpecialDrawerFolderKey)) {
            return "inbox_ia_screen";
        }
        Integer num = ((SpecialDrawerFolderKey) drawerFolderKey).A00;
        AbstractC33217Flt abstractC33217Flt2 = AbstractC33217Flt.$redex_init_class;
        if (num.intValue() == 0) {
            return "marketplace";
        }
        throw C18N.A16();
    }

    public static final LinkedHashMap A01(FbUserSession fbUserSession, BRJ brj) {
        String str;
        LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("left_nav", "2"));
        Context contextA00 = FbInjector.A00();
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 67855);
        DrawerFolderKey drawerFolderKey = brj.A03;
        boolean z = drawerFolderKey instanceof CommunityDrawerFolderKey;
        if (z) {
            C24750yX.A0K(drawerFolderKey, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey");
            CommunityDrawerFolderKey communityDrawerFolderKey = (CommunityDrawerFolderKey) drawerFolderKey;
            long j = communityDrawerFolderKey.A00;
            linkedHashMapA07.put("community_id", String.valueOf(j));
            String str2 = communityDrawerFolderKey.A02;
            linkedHashMapA07.put("group_id", str2);
            boolean zA02 = C1289065j.A02(str2);
            Object obj = ConstantsKt.CAMERA_ID_FRONT;
            if (zA02) {
                obj = ConstantsKt.CAMERA_ID_BACK;
            }
            linkedHashMapA07.put("is_smc", obj);
            C0M4 c0m4 = c273418wA02.A00;
            linkedHashMapA07.put(AbstractC165597oP.A00(230), (((C52712Wn) c0m4.get()).A00(9, j) && ((C52712Wn) c0m4.get()).A00(12, j)) ? "admod" : "member");
        }
        if (z) {
            HeterogeneousMap heterogeneousMap = brj.A04;
            AnonymousClass289 anonymousClass289 = C23974BVp.A01;
            C23974BVp c23974BVp = (C23974BVp) heterogeneousMap.A00(anonymousClass289);
            if (c23974BVp == null || c23974BVp.A00 == null) {
                linkedHashMapA07.put("has_new_badge", ConstantsKt.CAMERA_ID_FRONT);
            } else {
                C23974BVp c23974BVp2 = (C23974BVp) heterogeneousMap.A00(anonymousClass289);
                boolean zAreEqual = C24750yX.areEqual(c23974BVp2 != null ? c23974BVp2.A00 : null, contextA00.getString(2132029066));
                Object obj2 = ConstantsKt.CAMERA_ID_FRONT;
                if (zAreEqual) {
                    obj2 = ConstantsKt.CAMERA_ID_BACK;
                }
                linkedHashMapA07.put("has_new_badge", obj2);
                Integer num = brj.A05;
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (iIntValue != 0) {
                        str = iIntValue > 0 ? "member_new_badge" : "new_community_badge";
                    }
                    linkedHashMapA07.put(str, ConstantsKt.CAMERA_ID_BACK);
                }
            }
        }
        Integer num2 = brj.A05;
        if (num2 == null || num2.intValue() != 0) {
            linkedHashMapA07.put("has_chats", ConstantsKt.CAMERA_ID_BACK);
        } else {
            linkedHashMapA07.put("has_chats", ConstantsKt.CAMERA_ID_FRONT);
        }
        List list = brj.A07;
        if (list != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj3 : list) {
                DrawerSnippetInfo drawerSnippetInfo = (DrawerSnippetInfo) obj3;
                if (drawerSnippetInfo.A02 && drawerSnippetInfo.A00 == C0RG.A0Y) {
                    arrayListA0t.add(obj3);
                }
            }
            if (!arrayListA0t.isEmpty()) {
                linkedHashMapA07.put("pending_member_requests", ConstantsKt.CAMERA_ID_BACK);
            }
        }
        return linkedHashMapA07;
    }

    public static final void A02(String str, String str2, String str3, String str4, Map map, long j) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "messengerinboxfolderaction");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("action", str);
            c62112rgA00.A7f("event", str3);
            c62112rgA00.A6Z("extra", map);
            c62112rgA00.A6X("business_account_user", 0L);
            c62112rgA00.A6X("multiple_account_user", 0L);
            c62112rgA00.A6X("marketplace_user", 0L);
            c62112rgA00.A6X("badge_count", Long.valueOf(j));
            c62112rgA00.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str2);
            c62112rgA00.A7f("surface", "messenger");
            c62112rgA00.A7f("folder", str4);
            c62112rgA00.Beo();
        }
    }

    public final void A03(String str, String str2) {
        A02(str, str2, "ia_drawer_open", "inbox_ia_screen", C05A.A0E(), 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:276:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x018a  */
    @Override // p000X.C4M3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bhg(Collection collection) throws NumberFormatException {
        CommunityDrawerFolderKey communityDrawerFolderKey;
        String str;
        C30452ENs c30452ENs;
        HeterogeneousMap heterogeneousMap;
        BVr bVr;
        boolean z;
        HeterogeneousMap heterogeneousMap2;
        C23973BVo c23973BVo;
        HeterogeneousMap heterogeneousMap3;
        HeterogeneousMap heterogeneousMap4;
        C23974BVp c23974BVp;
        C30452ENs c30452ENs2;
        HeterogeneousMap heterogeneousMap5;
        C23973BVo c23973BVo2;
        C24750yX.A0G(collection, 0);
        FbUserSession fbUserSession = this.A00;
        ArrayList<C51802Rf> arrayListA0t = AnonymousClass001.A0t();
        Iterator it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C30452ENs c30452ENs3 = (C30452ENs) ((C51802Rf) next).A05;
            if (!((c30452ENs3 != null ? c30452ENs3.A00.A03 : null) instanceof CommunityDrawerFolderKey)) {
                arrayListA0t.add(next);
            }
        }
        LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("left_nav", "2"));
        for (C51802Rf c51802Rf : arrayListA0t) {
            if (c51802Rf != null && (c30452ENs2 = (C30452ENs) c51802Rf.A05) != null) {
                String strA00 = A00(c30452ENs2.A00.A03);
                if (!strA00.equals("inbox_ia_screen")) {
                    C30452ENs c30452ENs4 = (C30452ENs) c51802Rf.A05;
                    AbstractC93734aB.A1S((c30452ENs4 == null || (heterogeneousMap5 = c30452ENs4.A00.A04) == null || (c23973BVo2 = (C23973BVo) heterogeneousMap5.A00(C23973BVo.A01)) == null) ? C18O.A0Z() : Integer.valueOf(c23973BVo2.A00), strA00, linkedHashMapA07);
                }
            }
        }
        A02("impression", "inbox_ia", "folder_list_rendered", "inbox_ia_screen", linkedHashMapA07, 0L);
        ArrayList<C51802Rf> arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj : collection) {
            C30452ENs c30452ENs5 = (C30452ENs) ((C51802Rf) obj).A05;
            if ((c30452ENs5 != null ? c30452ENs5.A00.A03 : null) instanceof CommunityDrawerFolderKey) {
                arrayListA0t2.add(obj);
            }
        }
        LinkedHashMap linkedHashMapA072 = C05A.A07(AbstractC93754aD.A1b("left_nav", "2"));
        for (C51802Rf c51802Rf2 : arrayListA0t2) {
            C30452ENs c30452ENs6 = (C30452ENs) c51802Rf2.A05;
            if ((c30452ENs6 != null ? c30452ENs6.A00.A03 : null) instanceof CommunityDrawerFolderKey) {
                DrawerFolderKey drawerFolderKey = c30452ENs6 != null ? c30452ENs6.A00.A03 : null;
                C24750yX.A0K(drawerFolderKey, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey");
                CommunityDrawerFolderKey communityDrawerFolderKey2 = (CommunityDrawerFolderKey) drawerFolderKey;
                C30452ENs c30452ENs7 = (C30452ENs) c51802Rf2.A05;
                LinkedHashMap linkedHashMapA04 = c30452ENs7 != null ? C05A.A04(A01(fbUserSession, c30452ENs7.A00)) : null;
                C30452ENs c30452ENs8 = (C30452ENs) c51802Rf2.A05;
                if (c30452ENs8 == null || (heterogeneousMap3 = c30452ENs8.A00.A04) == null) {
                    z = false;
                    C30452ENs c30452ENs9 = (C30452ENs) c51802Rf2.A05;
                    String string = ((c30452ENs9 == null || (heterogeneousMap2 = c30452ENs9.A00.A04) == null || (c23973BVo = (C23973BVo) heterogeneousMap2.A00(C23973BVo.A01)) == null) ? 0L : Integer.valueOf(c23973BVo.A00)).toString();
                    if (linkedHashMapA04 != null) {
                        C30452ENs c30452ENs10 = (C30452ENs) c51802Rf2.A05;
                        if (c30452ENs10 == null) {
                            if (z) {
                                string = "member_new_badge";
                            }
                            linkedHashMapA04.put("badge_value", string);
                        } else {
                            BRJ brj = c30452ENs10.A00;
                            Integer num = brj.A05;
                            if (num == null || num.intValue() != 0 || z) {
                                Integer num2 = brj.A05;
                                if (num2 == null || num2.intValue() != 0) {
                                }
                            } else {
                                string = "Empty";
                            }
                            linkedHashMapA04.put("badge_value", string);
                        }
                    }
                    String strValueOf = String.valueOf(communityDrawerFolderKey2.A00);
                    C5I5 c5i5 = C5I4.A03;
                    C5IV c5iv = C5IV.A01;
                    linkedHashMapA072.put(strValueOf, c5i5.A01(linkedHashMapA04, AbstractC53297QAy.A00(new C111075It(c5iv, c5iv))));
                } else {
                    AnonymousClass289 anonymousClass289 = C23974BVp.A01;
                    C23974BVp c23974BVp2 = (C23974BVp) heterogeneousMap3.A00(anonymousClass289);
                    if (c23974BVp2 != null && c23974BVp2.A00 != null) {
                        z = true;
                        C30452ENs c30452ENs11 = (C30452ENs) c51802Rf2.A05;
                        if (c30452ENs11 == null || (heterogeneousMap4 = c30452ENs11.A00.A04) == null || (c23974BVp = (C23974BVp) heterogeneousMap4.A00(anonymousClass289)) == null || (string = c23974BVp.A00) == null) {
                            throw AnonymousClass001.A0O();
                        }
                    }
                    if (linkedHashMapA04 != null) {
                    }
                    String strValueOf2 = String.valueOf(communityDrawerFolderKey2.A00);
                    C5I5 c5i52 = C5I4.A03;
                    C5IV c5iv2 = C5IV.A01;
                    linkedHashMapA072.put(strValueOf2, c5i52.A01(linkedHashMapA04, AbstractC53297QAy.A00(new C111075It(c5iv2, c5iv2))));
                }
            }
        }
        A02("impression", "inbox_ia", "community_list_rendered", "inbox_ia_screen", linkedHashMapA072, 0L);
        ArrayList<C51802Rf> arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj2 : collection) {
            C30452ENs c30452ENs12 = (C30452ENs) ((C51802Rf) obj2).A05;
            if (((c30452ENs12 == null || (heterogeneousMap = c30452ENs12.A00.A04) == null || (bVr = (BVr) heterogeneousMap.A00(BVr.A06)) == null) ? null : bVr.A01) == EnumC182918jA.A03) {
                arrayListA0t3.add(obj2);
            }
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        for (C51802Rf c51802Rf3 : arrayListA0t3) {
            DrawerFolderKey drawerFolderKey2 = null;
            if (c51802Rf3 != null && (c30452ENs = (C30452ENs) c51802Rf3.A05) != null) {
                drawerFolderKey2 = c30452ENs.A00.A03;
            }
            if ((drawerFolderKey2 instanceof CommunityDrawerFolderKey) && (communityDrawerFolderKey = (CommunityDrawerFolderKey) drawerFolderKey2) != null && (str = communityDrawerFolderKey.A02) != null) {
                builder.add((Object) str);
            }
        }
        A02("impression", "inbox_ia", "community_invite_list_rendered", "inbox_ia_screen", C18O.A0x("group_id", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, C1C4.A01(builder), null)), 0L);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            C51802Rf c51802Rf4 = (C51802Rf) it2.next();
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(97));
            if (c62112rgA0A.isSampled()) {
                C30452ENs c30452ENs13 = (C30452ENs) c51802Rf4.A05;
                if ((c30452ENs13 != null ? c30452ENs13.A00.A03 : null) instanceof CommunityDrawerFolderKey) {
                    DrawerFolderKey drawerFolderKey3 = c30452ENs13 != null ? c30452ENs13.A00.A03 : null;
                    C24750yX.A0K(drawerFolderKey3, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey");
                    CommunityDrawerFolderKey communityDrawerFolderKey3 = (CommunityDrawerFolderKey) drawerFolderKey3;
                    long j = Long.parseLong(communityDrawerFolderKey3.A02);
                    Long lValueOf = Long.valueOf(communityDrawerFolderKey3.A00);
                    boolean zA01 = C1289065j.A01(lValueOf, j);
                    C127065yn c127065yn = new C127065yn();
                    c127065yn.A01(C2KN.A0G, "major_surface");
                    c127065yn.A01(zA01 ? C2KO.A0d : C2KO.A0c, "minor_surface");
                    C127075yo c127075yo = new C127075yo();
                    c127075yo.A06("id", lValueOf);
                    C127085yp c127085yp = new C127085yp();
                    c127085yp.A02(c127075yo, "community");
                    c62112rgA0A.A0B();
                    c62112rgA0A.A7h(c127065yn, "surface");
                    c62112rgA0A.A7h(c127085yp, "target");
                    c62112rgA0A.A5N("is_smc", Boolean.valueOf(zA01));
                    c62112rgA0A.Beo();
                }
            }
        }
        if (((C37601jo) C273418w.A0D(this.A02)).A03(fbUserSession)) {
            ((C22833AsR) C273418w.A0D(this.A03)).A06(null, null, C2KN.A0G, C2KO.A0i, C2KS.A0C, C2KL.ONE_PX_IMPRESSION, null, null, "friend_requests", null, null);
        }
        if (((C34781ei) C272118f.A01(67762)).A16(fbUserSession)) {
            D9J d9j = (D9J) AbstractC272018e.A05(82349);
            C273418w.A0G(this.A01);
            d9j.A08(C34831en.A00() ? C2ON.A0d : C2ON.A0Y);
        }
    }
}

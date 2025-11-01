package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecAccountSelection;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.model.CommunityRule;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseDurationBottomSheetFragment;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonBottomSheetFragment;
import com.facebook.messaging.communitymessaging.plugins.memberlistitem.blockedmembersrowitem.BlockedMembersRowItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.polls.votersdataprovider.CommunityMessagingVotersDataProviderImplementation;
import com.facebook.messaging.friending.jewel.bottomsheet.JewelFriendRequestActionsBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import java.util.Collection;
import java.util.HashMap;

/* renamed from: X.AuW */
/* loaded from: classes6.dex */
public final class C22959AuW implements UBW {

    /* renamed from: $t */
    public final int f1029$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C22959AuW(C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP, int i) {
        this.f1029$t = i;
        switch (i) {
            case 0:
            case 1:
                this.A00 = htz;
                this.A02 = interfaceC44543KyP;
                this.A01 = c118825ig;
                break;
            case 2:
                this.A01 = htz;
                this.A02 = interfaceC44543KyP;
                this.A00 = c118825ig;
                break;
            default:
                this.A02 = htz;
                this.A01 = interfaceC44543KyP;
                this.A00 = c118825ig;
                break;
        }
    }

    @Override // p000X.UBW
    public final void onClick(View view) throws NumberFormatException {
        C22724AqU c22724AqUA0S;
        CommunityMessagingLoggerModel communityMessagingLoggerModel;
        User user;
        FbUserSession fbUserSession;
        EnumC81693qi enumC81693qi;
        switch (this.f1029$t) {
            case 0:
                HTZ htz = (HTZ) this.A00;
                AbstractC22360AkL.A1M(htz, AbstractC22355AkG.A0k(htz), (InterfaceC44543KyP) this.A02, this.A01);
                return;
            case 1:
                HTZ htz2 = (HTZ) this.A00;
                AbstractC22360AkL.A1M(htz2, AbstractC22355AkG.A0k(htz2), (InterfaceC44543KyP) this.A02, this.A01);
                return;
            case 2:
                HTZ htz3 = (HTZ) this.A01;
                AbstractC22360AkL.A1M(htz3, AbstractC22355AkG.A0k(htz3), (InterfaceC44543KyP) this.A02, this.A00);
                return;
            case 3:
                HTZ htz4 = (HTZ) this.A02;
                AbstractC22360AkL.A1M(htz4, AbstractC22355AkG.A0k(htz4), (InterfaceC44543KyP) this.A01, this.A00);
                return;
            case 4:
                HTZ htz5 = (HTZ) this.A02;
                AbstractC22360AkL.A1M(htz5, AbstractC22355AkG.A0k(htz5), (InterfaceC44543KyP) this.A01, this.A00);
                return;
            case 5:
                HTZ htz6 = (HTZ) this.A02;
                AbstractC22360AkL.A1M(htz6, AbstractC22355AkG.A0k(htz6), (InterfaceC44543KyP) this.A01, this.A00);
                return;
            case 6:
                C46203LtD c46203LtD = (C46203LtD) this.A00;
                FragmentActivity activity = c46203LtD.getActivity();
                if (activity != null) {
                    AccountCandidateModel accountCandidateModel = (AccountCandidateModel) this.A01;
                    c46203LtD.A00 = accountCandidateModel;
                    accountCandidateModel.A03();
                    String str = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46203LtD).A02).A06;
                    HTL htl = (HTL) c46203LtD.A03.get();
                    FbUserSession fbUserSession2 = c46203LtD.A01;
                    AnonymousClass066.A00(fbUserSession2);
                    OZR ozr = c46203LtD.A07;
                    Integer num = C0RG.A15;
                    Integer num2 = C0RG.A00;
                    NNZ nnzA0F = htl.A0F(activity, fbUserSession2, ozr, num, num2, str, "", AbstractC44809L6o.A00(532));
                    AnonymousClass066.A00(c46203LtD.A01);
                    nnzA0F.A03();
                    ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46203LtD).A02).A02 = c46203LtD.A00;
                    c46203LtD.A1b(EnumC46585MGs.A0I);
                    int size = ImmutableList.copyOf((Collection) ((AccountLoginSegueRecAccountSelection) ((AbstractC44967LEr) c46203LtD).A02).A00).size();
                    int iA02 = AbstractC22352AkD.A02(this.A02);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put(NHM.A00(num2), String.valueOf(size));
                    mapA0w.put(NHM.A00(C0RG.A09), String.valueOf(iA02));
                    C0M4 c0m4 = c46203LtD.A02;
                    NPK npk = (NPK) c0m4.get();
                    AnonymousClass066.A00(c46203LtD.A01);
                    npk.A0O(EnumC46611MHt.A2T, mapA0w);
                    NPK npk2 = (NPK) c0m4.get();
                    AnonymousClass066.A00(c46203LtD.A01);
                    npk2.A0O(EnumC46611MHt.A2U, AnonymousClass001.A0w());
                    return;
                }
                return;
            case 7:
                Context contextA09 = AbstractC22359AkK.A09(this.A01);
                C24317Bdq c24317Bdq = (C24317Bdq) this.A02;
                MigColorScheme migColorScheme = c24317Bdq.A02;
                String str2 = c24317Bdq.A01.A06;
                if (str2 == null) {
                    str2 = "";
                }
                AbstractC26244CaF.A00(contextA09, migColorScheme, null, str2, c24317Bdq.A03);
                return;
            case 8:
                ((C24580Bi5) this.A02).A05.invoke(AbstractC22353AkE.A0A(this.A00), this.A01);
                return;
            case 9:
                C2JG c2jg = (C2JG) this.A00;
                if (AbstractC165627oS.A1Y(c2jg)) {
                    c2jg.A05(C29797Dye.A00);
                    C24478BgR c24478BgR = (C24478BgR) this.A02;
                    FbUserSession fbUserSession3 = c24478BgR.A01;
                    C27515CwX c27515CwX = (C27515CwX) AbstractC29061Hl.A06(fbUserSession3, 82464);
                    c27515CwX.A02.add(new C26774CjL(c2jg));
                    AbstractC165607oQ.A1O(((C479229a) this.A01).A06);
                    c27515CwX.A01(fbUserSession3, c24478BgR.A03, "OPT_IN_HUB");
                    return;
                }
                c2jg.A05(C29795Dyc.A00);
                C24478BgR c24478BgR2 = (C24478BgR) this.A02;
                FbUserSession fbUserSession4 = c24478BgR2.A01;
                C27514CwW c27514CwW = (C27514CwW) AbstractC29061Hl.A06(fbUserSession4, 82465);
                c27514CwW.A02.add(new C26773CjK(c2jg));
                AbstractC165607oQ.A1O(((C479229a) this.A01).A06);
                c27514CwW.A01(fbUserSession4, c24478BgR2.A03);
                return;
            case 10:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                CommunityRule communityRule = (CommunityRule) this.A02;
                C26779CjQ c26779CjQ = (C26779CjQ) this.A01;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22352AkD.A0U(new Object[]{communityRule, c26779CjQ}, 3), "updateState:MuteMemberOptionsLayout.handleRuleToggleChange");
                    return;
                }
                return;
            case 11:
                CHG chg = MigBottomSheetDialogFragment.A00;
                C24807Blk c24807Blk = (C24807Blk) this.A02;
                C0X0 c0x0 = c24807Blk.A01;
                Object objA0n = AbstractC22352AkD.A0n(this.A01);
                Object obj = this.A00;
                long j = c24807Blk.A00;
                AbstractC93764aE.A13(c0x0, objA0n, obj);
                Bundle bundleA00 = AbstractC071909t.A00(C18N.A17("current_selected_duration", objA0n), C18N.A17("duration_listener", obj), C18N.A17("group_id", Long.valueOf(j)));
                PauseDurationBottomSheetFragment pauseDurationBottomSheetFragment = new PauseDurationBottomSheetFragment();
                pauseDurationBottomSheetFragment.setArguments(bundleA00);
                pauseDurationBottomSheetFragment.A0x(c0x0, "PauseDurationBottomSheet");
                return;
            case 12:
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C0X0 c0x02 = ((C24807Blk) this.A02).A01;
                Object objA0n2 = AbstractC22352AkD.A0n(this.A00);
                Object obj2 = this.A01;
                AbstractC93764aE.A13(c0x02, objA0n2, obj2);
                Bundle bundleA002 = AbstractC071909t.A00(AbstractC22356AkH.A1b("reason_listener", obj2, C18N.A17("initial_reason_text", objA0n2)));
                PauseReasonBottomSheetFragment pauseReasonBottomSheetFragment = new PauseReasonBottomSheetFragment();
                pauseReasonBottomSheetFragment.setArguments(bundleA002);
                pauseReasonBottomSheetFragment.A0x(c0x02, "PauseReasonBottomSheetFragment");
                return;
            case 13:
                C24750yX.A0G(view, 0);
                ((UBW) this.A00).onClick(view);
                BlockedMembersRowItemImplementation blockedMembersRowItemImplementation = (BlockedMembersRowItemImplementation) this.A02;
                FbUserSession fbUserSession5 = blockedMembersRowItemImplementation.A01;
                CommunityExtraData communityExtraData = (CommunityExtraData) this.A01;
                EnumC28011By enumC28011By = blockedMembersRowItemImplementation.A03;
                if (enumC28011By != null) {
                    AbstractC33039Fiv abstractC33039Fiv = AbstractC33039Fiv.$redex_init_class;
                    int iOrdinal = enumC28011By.ordinal();
                    if (iOrdinal == 16) {
                        c22724AqUA0S = AbstractC22357AkI.A0S(blockedMembersRowItemImplementation.A02);
                        communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, String.valueOf(communityExtraData.A00), communityExtraData.A07, null, null, "blocked_from_group_tab", "community_member_list", "render_community_blocked_list", "messenger", null, null);
                    } else {
                        if (iOrdinal != 17) {
                            return;
                        }
                        c22724AqUA0S = AbstractC22357AkI.A0S(blockedMembersRowItemImplementation.A02);
                        String strValueOf = String.valueOf(communityExtraData.A00);
                        String str3 = communityExtraData.A07;
                        ThreadSummary threadSummary = blockedMembersRowItemImplementation.A04;
                        if (threadSummary == null) {
                            throw AnonymousClass001.A0O();
                        }
                        String strA0g = C18O.A0g(threadSummary.A0i);
                        C28565Dct c28565Dct = blockedMembersRowItemImplementation.A05;
                        communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, strValueOf, str3, strA0g, (c28565Dct == null || (user = c28565Dct.A03) == null) ? null : user.A17, "banned_from_chat_list", "chat_member_list", "render_banned_chat_members", null, null, AbstractC26305CbE.A00(blockedMembersRowItemImplementation.A00, fbUserSession5, threadSummary));
                    }
                    c22724AqUA0S.A03(communityMessagingLoggerModel);
                    return;
                }
                return;
            case 14:
                CommunityMessagingVotersDataProviderImplementation communityMessagingVotersDataProviderImplementation = (CommunityMessagingVotersDataProviderImplementation) this.A02;
                FbUserSession fbUserSession6 = (FbUserSession) this.A00;
                UserKey userKey = (UserKey) this.A01;
                C24750yX.A0F(userKey);
                Context context = communityMessagingVotersDataProviderImplementation.A00;
                ((C8VI) C273318u.A05(context, 65790)).A02(context, communityMessagingVotersDataProviderImplementation.A01, fbUserSession6, communityMessagingVotersDataProviderImplementation.A03, communityMessagingVotersDataProviderImplementation.A04, AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), userKey.f3830id), null, new ContextualProfileLoggingData(null, RegularImmutableMap.A03, "cm_poll_votes", "", false));
                return;
            case 15:
                C24499Bgm c24499Bgm = (C24499Bgm) this.A02;
                C26893ClH c26893ClH = c24499Bgm.A03;
                int iAs9 = ((InterfaceC36411HRl) this.A00).As9();
                long j2 = c24499Bgm.A01;
                JewelFriendRequestActionsBottomSheetFragment jewelFriendRequestActionsBottomSheetFragment = c26893ClH.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                C271918d c271918dA00 = C271918d.A00(82507);
                if (iAs9 == 61) {
                    c271918dA00.get();
                    DAB.A00(jewelFriendRequestActionsBottomSheetFragment.fbUserSession, C22388Ako.A00(jewelFriendRequestActionsBottomSheetFragment, 74), 11, j2);
                } else if (iAs9 == 62) {
                    c271918dA00.get();
                    DAB.A02(jewelFriendRequestActionsBottomSheetFragment.fbUserSession, C22388Ako.A00(jewelFriendRequestActionsBottomSheetFragment, 75), 11, j2);
                } else if (iAs9 == 72) {
                    G8N g8n = (G8N) AbstractC22356AkH.A0l(jewelFriendRequestActionsBottomSheetFragment, 82513);
                    FbUserSession fbUserSession7 = jewelFriendRequestActionsBottomSheetFragment.fbUserSession;
                    String str4 = ((FbUserSessionImpl) fbUserSession7).A00;
                    Context contextRequireContext = jewelFriendRequestActionsBottomSheetFragment.requireContext();
                    String strValueOf2 = String.valueOf(j2);
                    g8n.A01(contextRequireContext, fbUserSession7, strValueOf2, str4, AbstractC29281Ij.A06("_", "messenger_profile", str4, strValueOf2));
                } else if (iAs9 == 84) {
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("FriendRequestsHomeComposeFragment.friend_requests_folder_entry_point", "JEWEL_NOTIFICATION");
                    C23377B5y c23377B5y = new C23377B5y();
                    c23377B5y.setArguments(bundleA0G);
                    c23377B5y.A02 = new C27136CpS(jewelFriendRequestActionsBottomSheetFragment, j2);
                    InterfaceC875145m interfaceC875145m = jewelFriendRequestActionsBottomSheetFragment.A01;
                    if (interfaceC875145m != null) {
                        interfaceC875145m.DA5(c23377B5y, C23377B5y.__redex_internal_original_name);
                    }
                }
                jewelFriendRequestActionsBottomSheetFragment.A0z();
                C26912Clb c26912Clb = (C26912Clb) this.A01;
                if (iAs9 == 61) {
                    fbUserSession = c24499Bgm.A02;
                    enumC81693qi = EnumC81693qi.A0V;
                } else if (iAs9 == 62) {
                    fbUserSession = c24499Bgm.A02;
                    enumC81693qi = EnumC81693qi.A0d;
                } else if (iAs9 == 72) {
                    fbUserSession = c24499Bgm.A02;
                    enumC81693qi = EnumC81693qi.A1Q;
                } else {
                    if (iAs9 != 84) {
                        return;
                    }
                    fbUserSession = c24499Bgm.A02;
                    enumC81693qi = EnumC81693qi.A1b;
                }
                C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "messenger_friending_event");
                if (c62112rgA0A.isSampled()) {
                    C23279B0l c23279B0l = new C23279B0l();
                    c23279B0l.A01(enumC81693qi, "type");
                    C23280B0m c23280B0m = new C23280B0m();
                    AbstractC22355AkG.A18(C2KS.A06, c23280B0m, c23279B0l);
                    c62112rgA0A.A0C();
                    C62112rg.A01(c26912Clb.A00, c23280B0m, c62112rgA0A);
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            case 16:
                C1289265n c1289265n = (C1289265n) this.A01;
                C51S c51s = (C51S) this.A00;
                UserKey userKey2 = ((User) this.A02).A0n;
                C24750yX.A0C(userKey2);
                ThreadKey threadKeyA00 = C51S.A00(c51s, userKey2);
                C24750yX.A0F(threadKeyA00);
                c1289265n.A05(threadKeyA00, null, EnumC28021Bz.A05, "active_status_settings");
                return;
            case 17:
                C27835D8s c27835D8s = (C27835D8s) this.A02;
                ((GC1) C273418w.A0D(c27835D8s.A00)).A00((FbUserSession) this.A01, ECE.A00(243));
                C27835D8s.A01((Context) this.A00, c27835D8s);
                return;
            case 18:
                C27835D8s.A01((Context) this.A00, (C27835D8s) this.A02);
                return;
            case 19:
                C27610CyY c27610CyY = (C27610CyY) this.A02;
                FbUserSession fbUserSession8 = (FbUserSession) this.A00;
                c27610CyY.A06 = (CYW) this.A01;
                C27610CyY.A00(fbUserSession8, c27610CyY);
                return;
            default:
                C2JG c2jg2 = (C2JG) this.A01;
                C24653BjG c24653BjG = (C24653BjG) this.A02;
                c2jg2.A05(new C22477AmH(42, c24653BjG, this.A00));
                C22369AkV.A02(CO7.A0O, Long.valueOf(c24653BjG.A01.A04), 354, 178, 3);
                return;
        }
    }

    public C22959AuW(int i, Object obj, Object obj2, Object obj3) {
        this.f1029$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
    }
}

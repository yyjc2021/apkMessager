package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.activitytab.trendingchannels.CommunityChatInfoBottomSheetFragment;
import com.facebook.messaging.channels.pause.model.PauseDuration;
import com.facebook.messaging.channels.pause.model.PausedReasonEnum;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.directadd.aboutcommunity.AboutCommunityFragment;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.DirectAddDisclosureBottomSheetFragment;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.model.DisclosureBottomSheetParentSurface;
import com.facebook.messaging.communitymessaging.drawer.plugins.drawerfoldermetadataprovider.custombadgetextmetadataprovider.CustomBadgeTextMetadataProviderImplementation;
import com.facebook.messaging.communitymessaging.invitelink.CommunityMessagingInviteLinkJoinBottomSheetFragment;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheet;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheetParams;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseDurationController;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonController;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PausedReasonData;
import com.facebook.messaging.communitymessaging.plugins.channellist.clickhandler.unjoined.UnjoinedChannelClickImplementation;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.chatcaptaintabemptystate.ChatCaptainTabEmptyStateConfigImplementation;
import com.facebook.messaging.communitymessaging.plugins.participation.secondarydata.ParticipationSecondaryDataImplementation;
import com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.suggestedcommunitychatsheaderviewbinder.SuggestedCommunityChatsHeaderViewBinderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AoB */
/* loaded from: classes6.dex */
public final class C22592AoB extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f980$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22592AoB(Object obj, int i) {
        super(0);
        this.f980$t = i;
        this.A00 = obj;
    }

    public static C22592AoB A00(Object obj, int i) {
        return new C22592AoB(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:293:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x040b  */
    /* JADX WARN: Type inference failed for: r1v34, types: [com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.DirectAddDisclosureBottomSheetFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment] */
    /* JADX WARN: Type inference failed for: r1v67, types: [com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment] */
    /* JADX WARN: Type inference failed for: r1v74, types: [X.09Z] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Parcelable parcelable;
        Uri uriA04;
        C22724AqU c22724AqUA0S;
        CommunityMessagingLoggerModel communityMessagingLoggerModel;
        AboutCommunityFragment aboutCommunityFragment;
        CO8 co8;
        String str;
        String str2;
        CO8 co82;
        Integer num;
        C09Z c09z;
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData;
        AboutCommunityFragment aboutCommunityFragment2;
        String str3;
        InterfaceC875145m interfaceC875145m;
        switch (this.f980$t) {
            case 0:
                return AbstractC22358AkJ.A0u(((C48562By) this.A00).A06, 114883);
            case 1:
                return AbstractC165617oR.A0l((Fragment) this.A00, 66204);
            case 2:
                C48562By c48562By = (C48562By) this.A00;
                C113475Ty c113475Ty = new C113475Ty((C113465Tw) c48562By.A0D.getValue());
                c113475Ty.A09(C48562By.A0G);
                c113475Ty.A05 = true;
                c113475Ty.A0A(c48562By.A08);
                return c113475Ty;
            case 3:
                return AbstractC22359AkK.A0K().A00(((Fragment) this.A00).getContext());
            case 4:
                ((Future) this.A00).cancel(false);
                return C0Es.A00;
            case 5:
                AboutCommunityFragment aboutCommunityFragment3 = (AboutCommunityFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C27744D2f c27744D2f = (C27744D2f) C273418w.A0D(aboutCommunityFragment3.A00);
                AbstractC22356AkH.A1J(aboutCommunityFragment3);
                c22724AqUA0S = AbstractC22357AkI.A0S(c27744D2f.A00);
                communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, null, null, null, null, "got_it", "about_this_community_bottom_sheet", "about_community_bottom_sheet_got_it", "direct_add_disclosure_bottom_sheet", null, null);
                aboutCommunityFragment = aboutCommunityFragment3;
                c22724AqUA0S.A03(communityMessagingLoggerModel);
                aboutCommunityFragment2 = aboutCommunityFragment;
                aboutCommunityFragment2.A0z();
                return C0Es.A00;
            case 6:
                AboutCommunityFragment aboutCommunityFragment4 = (AboutCommunityFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C27744D2f c27744D2f2 = (C27744D2f) C273418w.A0D(aboutCommunityFragment4.A00);
                AbstractC22356AkH.A1J(aboutCommunityFragment4);
                AbstractC22357AkI.A0S(c27744D2f2.A00).A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "visit_help_center", "about_this_community_bottom_sheet", "about_community_bottom_sheet_visit_help_center", "direct_add_disclosure_bottom_sheet", null, null));
                AbstractC22359AkK.A0d().A0L(aboutCommunityFragment4.requireContext(), AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/685507703461811?ref=ipl"), aboutCommunityFragment4.fbUserSession, EnumC93794aH.A1V);
                return C0Es.A00;
            case 7:
                ?? r1 = (DirectAddDisclosureBottomSheetFragment) this.A00;
                C27392CuF c27392CuF = DirectAddDisclosureBottomSheetFragment.A0C;
                C27744D2f c27744D2f3 = (C27744D2f) C273418w.A0D(r1.A08);
                FbUserSession fbUserSession = r1.fbUserSession;
                String strValueOf = String.valueOf(r1.A00);
                DisclosureBottomSheetParentSurface disclosureBottomSheetParentSurface = r1.A03;
                if (disclosureBottomSheetParentSurface == null) {
                    str = "disclosureBottomSheetParentSurface";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0G(fbUserSession, 0);
                int iOrdinal = disclosureBottomSheetParentSurface.ordinal();
                if (iOrdinal == 0) {
                    co8 = CO8.A04;
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    co8 = CO8.A0m;
                }
                c22724AqUA0S = AbstractC22357AkI.A0S(c27744D2f3.A00);
                communityMessagingLoggerModel = new CommunityMessagingLoggerModel(co8, null, strValueOf, null, null, null, "got_it", "direct_add_disclosure_bottom_sheet", "accept_direct_add_disclosure_bottom_sheet", null, null, null);
                aboutCommunityFragment = r1;
                c22724AqUA0S.A03(communityMessagingLoggerModel);
                aboutCommunityFragment2 = aboutCommunityFragment;
                aboutCommunityFragment2.A0z();
                return C0Es.A00;
            case 8:
                DirectAddDisclosureBottomSheetFragment directAddDisclosureBottomSheetFragment = (DirectAddDisclosureBottomSheetFragment) this.A00;
                C27392CuF c27392CuF2 = DirectAddDisclosureBottomSheetFragment.A0C;
                C27744D2f c27744D2f4 = (C27744D2f) C273418w.A0D(directAddDisclosureBottomSheetFragment.A08);
                FbUserSession fbUserSession2 = directAddDisclosureBottomSheetFragment.fbUserSession;
                String strValueOf2 = String.valueOf(directAddDisclosureBottomSheetFragment.A00);
                DisclosureBottomSheetParentSurface disclosureBottomSheetParentSurface2 = directAddDisclosureBottomSheetFragment.A03;
                str2 = "disclosureBottomSheetParentSurface";
                if (disclosureBottomSheetParentSurface2 != null) {
                    C24750yX.A0G(fbUserSession2, 0);
                    int iOrdinal2 = disclosureBottomSheetParentSurface2.ordinal();
                    if (iOrdinal2 == 0) {
                        co82 = CO8.A04;
                    } else {
                        if (iOrdinal2 != 1) {
                            throw C18N.A16();
                        }
                        co82 = CO8.A0m;
                    }
                    AbstractC22357AkI.A0S(c27744D2f4.A00).A03(new CommunityMessagingLoggerModel(co82, null, strValueOf2, null, null, null, "leave_community", "direct_add_disclosure_bottom_sheet", "leave_community_from_direct_add_disclosure_bottom_sheet", null, null, null));
                    DisclosureBottomSheetParentSurface disclosureBottomSheetParentSurface3 = directAddDisclosureBottomSheetFragment.A03;
                    if (disclosureBottomSheetParentSurface3 != null) {
                        int iOrdinal3 = disclosureBottomSheetParentSurface3.ordinal();
                        if (iOrdinal3 == 0) {
                            num = C0RG.A00;
                        } else {
                            if (iOrdinal3 != 1) {
                                throw C18N.A16();
                            }
                            num = C0RG.A01;
                        }
                        DL2 dl2 = new DL2(directAddDisclosureBottomSheetFragment);
                        Context contextRequireContext = directAddDisclosureBottomSheetFragment.requireContext();
                        FbUserSession fbUserSession3 = directAddDisclosureBottomSheetFragment.fbUserSession;
                        C0X0 parentFragmentManager = directAddDisclosureBottomSheetFragment.getParentFragmentManager();
                        MigColorScheme migColorSchemeA1U = directAddDisclosureBottomSheetFragment.A1U();
                        long j = directAddDisclosureBottomSheetFragment.A00;
                        AbstractC93764aE.A0k(1, fbUserSession3, migColorSchemeA1U, num);
                        AbstractC272018e.A05(68401);
                        C273418w c273418wA00 = C273518x.A00(82095);
                        int i = num.intValue() != 0 ? 2132024649 : 2132024650;
                        C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorSchemeA1U);
                        c23061AwO.A0M(i);
                        AbstractC22354AkF.A11(contextRequireContext, c23061AwO, 2132024652);
                        c23061AwO.A0G(new DialogInterfaceOnClickListenerC27864DBb(1, j, dl2, fbUserSession3, c273418wA00, contextRequireContext), contextRequireContext.getString(2132024651));
                        c23061AwO.A0E(new DialogInterfaceOnClickListenerC27864DBb(2, j, contextRequireContext, parentFragmentManager, fbUserSession3, c273418wA00), contextRequireContext.getString(2132024653));
                        c23061AwO.A0F(new GTY(0, j, fbUserSession3, c273418wA00), contextRequireContext.getString(2132024648));
                        c23061AwO.A03();
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 9:
                BT1 bt1 = (BT1) ((C25016Bp7) this.A00).A02.A00;
                if (bt1 == null) {
                    return null;
                }
                C273418w c273418wA002 = C273518x.A00(16782);
                try {
                    uriA04 = C0C4.A04(bt1.A00);
                } catch (SecurityException | UnsupportedOperationException unused) {
                    uriA04 = null;
                }
                String str4 = bt1.A01;
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(str4);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                if (uriA04 == null || uriA042 == null) {
                    return null;
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.add((Object) uriA04);
                builder.add((Object) uriA042);
                ImmutableList immutableListBuild = builder.build();
                C51162Od c51162Od = new C51162Od();
                c51162Od.A03 = (C51182Of) C273418w.A0D(c273418wA002);
                AbstractC93754aD.A1J(immutableListBuild);
                c51162Od.A06 = immutableListBuild;
                return c51162Od.A00();
            case 10:
                CB2 cb2 = ((C25648C0d) this.A00).A02;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = cb2.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                if (C22570Anp.A01(interfaceExecutorC879147rARm, cb2, new C22756Ar7(cb2, interfaceExecutorC879147rARm), mailboxFutureImplA04, 49)) {
                    return mailboxFutureImplA04;
                }
                mailboxFutureImplA04.cancel(false);
                return mailboxFutureImplA04;
            case 11:
                CustomBadgeTextMetadataProviderImplementation customBadgeTextMetadataProviderImplementation = (CustomBadgeTextMetadataProviderImplementation) this.A00;
                Context context = customBadgeTextMetadataProviderImplementation.A00;
                FbUserSession fbUserSession4 = customBadgeTextMetadataProviderImplementation.A01;
                C18P.A1I(context, fbUserSession4);
                DPD dpd = new DPD();
                dpd.A00 = context;
                dpd.A01 = fbUserSession4;
                dpd.A02 = C23974BVp.A01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dpd;
            case 12:
                C27616Cyg c27616Cyg = (C27616Cyg) this.A00;
                return ((C27563Cxd) C273418w.A0D(c27616Cyg.A07)).A01(c27616Cyg.A0A);
            case 13:
                C23360B5g.A01((C23360B5g) this.A00);
                return C0Es.A00;
            case 14:
                C25663C0v.A03((C25663C0v) this.A00);
                return C0Es.A00;
            case 15:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle == null || (parcelable = bundle.getParcelable("thread_key")) == null) {
                    throw C18N.A0j();
                }
                return parcelable;
            case 16:
            case 17:
                c09z = (C09Z) this.A00;
                c09z.A10();
                return C0Es.A00;
            case 18:
                CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment = (CommunityMessagingInviteLinkJoinBottomSheetFragment) this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                C27849D9s c27849D9s = (C27849D9s) C273418w.A0D(communityMessagingInviteLinkJoinBottomSheetFragment.A07);
                CommunityMessagingInviteLinkData communityMessagingInviteLinkData2 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                if (communityMessagingInviteLinkData2 == null) {
                    str = "inviteLinkData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                c27849D9s.A03(communityMessagingInviteLinkJoinBottomSheetFragment.A00, communityMessagingInviteLinkData2, communityMessagingInviteLinkJoinBottomSheetFragment.A04, C0RG.A00, 1L);
                c09z = communityMessagingInviteLinkJoinBottomSheetFragment;
                c09z.A10();
                return C0Es.A00;
            case 19:
                CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment2 = (CommunityMessagingInviteLinkJoinBottomSheetFragment) this.A00;
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                if (communityMessagingInviteLinkJoinBottomSheetFragment2.A05 != null) {
                    FbUserSession fbUserSession5 = communityMessagingInviteLinkJoinBottomSheetFragment2.fbUserSession;
                    if (fbUserSession5 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    AnonymousClass299 anonymousClass299 = (AnonymousClass299) C1C7.A02(null, fbUserSession5, 67865);
                    ThreadSummary threadSummary = communityMessagingInviteLinkJoinBottomSheetFragment2.A05;
                    C24750yX.A0K(threadSummary, "null cannot be cast to non-null type com.facebook.messaging.model.threads.ThreadSummary");
                    anonymousClass299.A02(null, threadSummary, true);
                }
                communityMessagingInviteLinkJoinBottomSheetFragment2.A10();
                EA6 ea6 = communityMessagingInviteLinkJoinBottomSheetFragment2.A01;
                if (ea6 != null) {
                    ea6.CAk();
                }
                return C0Es.A00;
            case 20:
                CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment3 = (CommunityMessagingInviteLinkJoinBottomSheetFragment) this.A00;
                CHG chg5 = MigBottomSheetDialogFragment.A00;
                C27849D9s c27849D9s2 = (C27849D9s) C273418w.A0D(communityMessagingInviteLinkJoinBottomSheetFragment3.A07);
                CommunityMessagingInviteLinkData communityMessagingInviteLinkData3 = communityMessagingInviteLinkJoinBottomSheetFragment3.A03;
                str2 = "inviteLinkData";
                if (communityMessagingInviteLinkData3 != null) {
                    c27849D9s2.A04(communityMessagingInviteLinkJoinBottomSheetFragment3.A00, communityMessagingInviteLinkData3, communityMessagingInviteLinkJoinBottomSheetFragment3.A04, true);
                    CommunityMessagingInviteLinkData communityMessagingInviteLinkData4 = communityMessagingInviteLinkJoinBottomSheetFragment3.A03;
                    if (communityMessagingInviteLinkData4 != null) {
                        if (communityMessagingInviteLinkData4.A0O && communityMessagingInviteLinkData4.A03 == FLX.A02) {
                            C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                            CommunityMessagingInviteLinkData communityMessagingInviteLinkData5 = communityMessagingInviteLinkJoinBottomSheetFragment3.A03;
                            if (communityMessagingInviteLinkData5 != null) {
                                String strValueOf3 = String.valueOf(communityMessagingInviteLinkData5.A0C);
                                CommunityMessagingInviteLinkData communityMessagingInviteLinkData6 = communityMessagingInviteLinkJoinBottomSheetFragment3.A03;
                                if (communityMessagingInviteLinkData6 != null) {
                                    c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, strValueOf3, communityMessagingInviteLinkData6.A0G, String.valueOf(communityMessagingInviteLinkData6.A0A), null, null, "request_to_participate_bottom_sheet", "request_to_participate_bottom_sheet_rendered", null, null, C18O.A0x("member_join_request_enabled", ConstantsKt.CAMERA_ID_BACK)));
                                    C84103vV c84103vV = (C84103vV) C273418w.A0D(communityMessagingInviteLinkJoinBottomSheetFragment3.A08);
                                    communityMessagingInviteLinkData = communityMessagingInviteLinkJoinBottomSheetFragment3.A03;
                                    if (communityMessagingInviteLinkData != null) {
                                    }
                                }
                            }
                        } else {
                            C84103vV c84103vV2 = (C84103vV) C273418w.A0D(communityMessagingInviteLinkJoinBottomSheetFragment3.A08);
                            communityMessagingInviteLinkData = communityMessagingInviteLinkJoinBottomSheetFragment3.A03;
                            if (communityMessagingInviteLinkData != null) {
                                MarkerEditor markerEditorWithMarker = C84103vV.A00(c84103vV2).withMarker(231285116);
                                markerEditorWithMarker.annotate(AbstractC76793hO.A00(524), String.valueOf(communityMessagingInviteLinkData.A0G));
                                markerEditorWithMarker.annotate(AbstractC76793hO.A00(523), String.valueOf(communityMessagingInviteLinkData.A0C));
                                markerEditorWithMarker.markerEditingCompleted();
                                C84103vV.A00(c84103vV2).markerEnd(231285116, (short) 2);
                                return C0Es.A00;
                            }
                        }
                        throw C0RU.createAndThrow();
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 21:
                CtW ctW = ((C32734FaJ) this.A00).A04;
                if (ctW != null) {
                    C30229EEa c30229EEa = ctW.A07;
                    C30246EEu c30246EEu = ctW.A0A;
                    InterfaceC36423HSd interfaceC36423HSd = ctW.A09;
                    Context context2 = ctW.A05;
                    C30229EEa.A0M(c30229EEa, interfaceC36423HSd, c30246EEu);
                    C5TV c5tv = c30229EEa.A0A;
                    if (c5tv == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c5tv.A0C(c30246EEu.A08);
                    FN5 fn5 = ctW.A08;
                    int i2 = ctW.A00;
                    int i3 = ctW.A02;
                    int i4 = ctW.A01;
                    int i5 = ctW.A04;
                    int i6 = ctW.A03;
                    ThreadSummary threadSummary2 = ctW.A06;
                    C1072752b c1072752b = c30229EEa.A0C;
                    if (c1072752b == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ImmutableList immutableListA01 = C1072752b.A01(c1072752b, threadSummary2, true);
                    C24750yX.A0C(immutableListA01);
                    C30229EEa.A0G(new C31755Es2(context2, null, threadSummary2, fn5, interfaceC36423HSd, c30246EEu, immutableListA01, null, i2, i3, i4, i5, i6, 0, false), c30229EEa, EnumC28021Bz.A25);
                    c30229EEa.mFragmentManager.A0v();
                    C30229EEa.A08(context2, c30229EEa, AbstractC93744aC.A06(c30229EEa.A15).getString(2132020347), 0);
                }
                return C0Es.A00;
            case 22:
            case 23:
            default:
                ((DAS) this.A00).A04.DDQ();
                return C0Es.A00;
            case 24:
                Fragment fragment = (Fragment) this.A00;
                FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
                Context contextRequireContext2 = fragment.requireContext();
                DGO dgo = new DGO();
                dgo.A00 = contextRequireContext2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new ViewModelProvider(fragmentActivityRequireActivity, dgo).get(C30460EOi.class);
            case 25:
                return Boolean.valueOf(((C24758Bkx) this.A00).A05);
            case 26:
                ((C24832Bm9) this.A00).A01.CGu();
                return C0Es.A00;
            case 27:
                return Boolean.valueOf(((C24832Bm9) this.A00).A03);
            case 28:
                ?? r12 = (PauseChatBottomSheet) this.A00;
                C26331Cbi c26331Cbi = PauseChatBottomSheet.A05;
                PauseChatBottomSheetParams pauseChatBottomSheetParams = r12.A01;
                if (pauseChatBottomSheetParams == null) {
                    str2 = "pauseChatBottomSheetParams";
                    C24750yX.A0O(str2);
                } else {
                    PauseDuration pauseDuration = r12.A00;
                    if (pauseDuration != null) {
                        C03R c03rA17 = C18N.A17("pause_chat_duration", AbstractC10760Rg.A09('h', pauseDuration.durationHr));
                        PausedReasonData pausedReasonData = r12.A04;
                        str2 = "currentReason";
                        if (pausedReasonData != null) {
                            PausedReasonEnum pausedReasonEnum = pausedReasonData.A00;
                            PauseChatBottomSheet.A06(pauseChatBottomSheetParams, "pause_chat_bottom_sheet", "pause_chat", "pause_chat_confirmed", AbstractC165637oT.A0z("pause_reason_enum", pausedReasonEnum.value, c03rA17, C18N.A17("has_reason_added", pausedReasonEnum != PausedReasonEnum.A04 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT)));
                            C27436Cv4 c27436Cv4 = (C27436Cv4) AbstractC272018e.A05(82694);
                            FbUserSession fbUserSession6 = r12.fbUserSession;
                            PauseChatBottomSheetParams pauseChatBottomSheetParams2 = r12.A01;
                            if (pauseChatBottomSheetParams2 != null) {
                                ThreadKey threadKey = pauseChatBottomSheetParams2.A01;
                                PauseDuration pauseDuration2 = r12.A00;
                                if (pauseDuration2 != null) {
                                    PausedReasonData pausedReasonData2 = r12.A04;
                                    if (pausedReasonData2 != null) {
                                        c27436Cv4.A00(fbUserSession6, pauseDuration2, threadKey, pausedReasonData2.A00.value);
                                        aboutCommunityFragment2 = r12;
                                        aboutCommunityFragment2.A0z();
                                        return C0Es.A00;
                                    }
                                } else {
                                    str2 = "currentDuration";
                                }
                            }
                        }
                        C24750yX.A0O(str2);
                    }
                }
                throw C0RU.createAndThrow();
            case 29:
                ((PauseDurationController) this.A00).A00 = null;
                return C0Es.A00;
            case 30:
                ((PauseReasonController) this.A00).A00 = null;
                return C0Es.A00;
            case 31:
                return ((C24807Blk) this.A00).A03;
            case 32:
                return ((C24807Blk) this.A00).A06;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                aboutCommunityFragment2 = (C09Z) this.A00;
                aboutCommunityFragment2.A0z();
                return C0Es.A00;
            case 34:
                return ((C24485BgY) this.A00).A01;
            case 36:
                return ((C25035BpQ) this.A00).A02;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                MigColorScheme migColorScheme = ((C24668BjV) this.A00).A04;
                return new int[]{migColorScheme.B7L(), migColorScheme.Aw7()};
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new int[]{((C24668BjV) this.A00).A04.B7L()};
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                UnjoinedChannelClickImplementation unjoinedChannelClickImplementation = (UnjoinedChannelClickImplementation) this.A00;
                C27838D8y c27838D8y = (C27838D8y) C273418w.A0D(unjoinedChannelClickImplementation.A06);
                InterfaceC88804Cb interfaceC88804Cb = unjoinedChannelClickImplementation.A07;
                C29B c29b = unjoinedChannelClickImplementation.A08;
                c27838D8y.A03(interfaceC88804Cb, c29b, EnumC28021Bz.A0d, null, c29b.A01.A06);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ChatCaptainTabEmptyStateConfigImplementation chatCaptainTabEmptyStateConfigImplementation = (ChatCaptainTabEmptyStateConfigImplementation) this.A00;
                ParcelableSecondaryData parcelableSecondaryData = chatCaptainTabEmptyStateConfigImplementation.A05;
                Long l = null;
                CommunityExtraData communityExtraDataA0a = parcelableSecondaryData != null ? AbstractC22358AkJ.A0a(parcelableSecondaryData) : null;
                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                Context context3 = chatCaptainTabEmptyStateConfigImplementation.A00;
                C0X0 c0x0 = chatCaptainTabEmptyStateConfigImplementation.A01;
                N3I n3i = new N3I(AbstractC76793hO.A00(406));
                n3i.A02("group_id", communityExtraDataA0a != null ? communityExtraDataA0a.A07 : null);
                n3i.A02("community_id", String.valueOf(communityExtraDataA0a != null ? Long.valueOf(communityExtraDataA0a.A00) : null));
                n3i.A02("thread_id", String.valueOf(communityExtraDataA0a != null ? communityExtraDataA0a.A05 : null));
                n3i.A02("entrypoint", "messenger_community_messaging:chat_host_no_hosts_list");
                n3i.A02(AbstractC165597oP.A00(77), "chat_host_member_list_entry_point");
                c44827L7jA06.A0A(context3, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, n3i.A00(), 85, 85);
                C22724AqU c22724AqUA0S2 = AbstractC22357AkI.A0S(chatCaptainTabEmptyStateConfigImplementation.A04);
                String strValueOf4 = String.valueOf(communityExtraDataA0a != null ? Long.valueOf(communityExtraDataA0a.A00) : null);
                if (communityExtraDataA0a != null) {
                    str3 = communityExtraDataA0a.A07;
                    l = communityExtraDataA0a.A05;
                } else {
                    str3 = null;
                }
                c22724AqUA0S2.A03(new CommunityMessagingLoggerModel(null, Pj8.A0T, strValueOf4, str3, String.valueOf(l), null, "invite_host_button", "no_chat_hosts_list", "render_member_list_to_invite_as_host", null, null, null));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ((Function1) this.A00).invoke(EnumC25953CKz.A03);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return AbstractC29061Hl.A06(((ParticipationSecondaryDataImplementation) this.A00).A03, 100309);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                new CommunityChatInfoBottomSheetFragment().A0x(((SuggestedCommunityChatsHeaderViewBinderImplementation) this.A00).A01, "CommunityChatInfoBottomSheetFragment");
                return C0Es.A00;
            case 44:
                return AbstractC22356AkH.A0j(AbstractC22353AkE.A0E(this.A00), "community_id");
            case 45:
                return AbstractC22355AkG.A0m(AbstractC22353AkE.A0E(this.A00), "data_reset");
            case 46:
                return AbstractC22356AkH.A0j(AbstractC22353AkE.A0E(this.A00), "thread_key");
            case 47:
                B4G b4g = (B4G) this.A00;
                C27619Cyk c27619Cyk = (C27619Cyk) C273418w.A0D(b4g.A06);
                FbUserSession fbUserSession7 = b4g.A00;
                if (fbUserSession7 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                c27619Cyk.A01(fbUserSession7, AbstractC22358AkJ.A0C(b4g.A07));
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                B3o b3o = (B3o) this.A00;
                InterfaceC875145m interfaceC875145m2 = b3o.A00;
                if (interfaceC875145m2 != null && interfaceC875145m2.Baj() && (interfaceC875145m = b3o.A00) != null) {
                    interfaceC875145m.Coh("suggested_community_chat_fragment_tag");
                }
                return C0Es.A00;
            case 49:
                return AbstractC22352AkD.A07((Fragment) this.A00, R.id._name_removed__res_0x7f0b0bd6);
        }
    }
}

package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.preference.Preference;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.avatar.socialstickers.model.DisclaimerTriggerSource;
import com.facebook.messaging.business.plugins.suggestedreply.bottomsheet.SuggestedReplyBadSuggestionReasonsBottomSheet;
import com.facebook.messaging.channels.pause.model.PausedReasonEnum;
import com.facebook.messaging.communitymessaging.adminactions.blockmemberoptions.BlockMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PausedReasonData;
import com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.channeleditingoperation.ChatChannelCreationImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.createorsuggestchatentrypointviewbinder.CreateOrSuggestChatEntryPointViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.folderaccessorycomponents.communityinviteaccessorycomponent.CommunityInviteAccessoryComponentImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberlistitem.bannedmemberscountlistitem.BannedMembersCountListItemImplementation;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.data.viewdata.threadsettings.magicwords.MagicWordsViewData;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.messaging.media.send.MediaMessageFactory;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aqe */
/* loaded from: classes6.dex */
public final class C22732Aqe extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1009$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22732Aqe(C2JG c2jg, C2JG c2jg2, C24807Blk c24807Blk, int i) {
        super(1);
        this.f1009$t = i;
        if (21 - i != 0) {
            this.A01 = c2jg;
            this.A02 = c24807Blk;
            this.A00 = c2jg2;
        } else {
            this.A00 = c2jg;
            this.A02 = c24807Blk;
            this.A01 = c2jg2;
        }
    }

    private final void A00() {
        C24670BjX c24670BjX = (C24670BjX) this.A02;
        FbUserSession fbUserSession = c24670BjX.A02;
        C41681s6 c41681s6 = ((C479229a) this.A01).A06;
        QuickReplyItem quickReplyItem = c24670BjX.A04;
        int i = c24670BjX.A00;
        C2JG c2jg = (C2JG) this.A00;
        Context context = c41681s6.A0C;
        C95F c95f = (C95F) AbstractC165607oQ.A13(context, 69135);
        C30405ELp c30405ELp = (C30405ELp) AbstractC165607oQ.A13(context, 101011);
        ThreadKey threadKey = c24670BjX.A05;
        c95f.A00(context, fbUserSession, null, QuickReplyLoggingType.A03, quickReplyItem, threadKey, null, i, AnonymousClass001.A07(c2jg.A00()), true);
        InterfaceC165037nE interfaceC165037nE = c24670BjX.A06;
        C24750yX.A0G(interfaceC165037nE, 1);
        DLZ dlz = new DLZ();
        dlz.A00 = interfaceC165037nE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30405ELp.A01(c24670BjX.A01, fbUserSession, dlz, quickReplyItem, threadKey, threadKey);
    }

    /* JADX WARN: Removed duplicated region for block: B:400:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0328 A[PHI: r0 r3
      0x0328: PHI (r0v306 kotlin.jvm.functions.Function1) = (r0v222 kotlin.jvm.functions.Function1), (r0v311 kotlin.jvm.functions.Function1) binds: [B:446:0x0318, B:358:0x00c1] A[DONT_GENERATE, DONT_INLINE]
      0x0328: PHI (r3v77 java.lang.Object) = (r3v63 java.lang.Object), (r3v81 java.lang.Object) binds: [B:446:0x0318, B:358:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x03ae  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Resources.NotFoundException, CP4 {
        ListenableFuture listenableFutureA01;
        Uri uri;
        String mimeType;
        ThreadKey threadKey;
        boolean zA1a;
        String str;
        String str2;
        Preference preferenceA0A;
        Object obj2;
        Object obj3;
        Object obj4;
        int i;
        DEO deo;
        ListenableFuture listenableFutureA00;
        C28534DcO c28534DcOA00;
        Executor executorA0E;
        User user;
        C24591BiG c24591BiG;
        InterfaceC881248q interfaceC881248q;
        ChatChannelCreationImplementation chatChannelCreationImplementation;
        short s;
        String str3;
        PausedReasonEnum pausedReasonEnum;
        Object pausedReasonData;
        Function1 function1;
        String strA0q;
        C2JG c2jg;
        Function1 function12;
        String str4;
        boolean z;
        Function1 function13;
        switch (this.f1009$t) {
            case 0:
                C95R c95r = (C95R) this.A02;
                C207629tF c207629tF = (C207629tF) AbstractC22352AkD.A0n(this.A00);
                C24750yX.A0G(c207629tF, 1);
                c95r.A00.BqH(c207629tF);
                return C0Es.A00;
            case 1:
                C95R c95r2 = (C95R) this.A02;
                C207629tF c207629tF2 = (C207629tF) AbstractC22352AkD.A0n(this.A00);
                C24750yX.A0G(c207629tF2, 1);
                c95r2.A00.BqG(c207629tF2);
                return C0Es.A00;
            case 2:
                function13 = ((C24966BoJ) this.A02).A03;
                function13.invoke(this.A01);
                return C0Es.A00;
            case 3:
                function13 = ((C24968BoL) this.A02).A03;
                function13.invoke(this.A01);
                return C0Es.A00;
            case 4:
                C24750yX.A0G(obj, 0);
                EnumC25888CIi enumC25888CIi = EnumC25888CIi.A03;
                Object obj5 = this.A02;
                if (obj == enumC25888CIi) {
                    int[] iArr = C25169Bra.A06;
                    zA1a = AbstractC165627oS.A1a(((C25169Bra) obj5).A04);
                } else {
                    C25169Bra c25169Bra = (C25169Bra) obj5;
                    int[] iArr2 = C25169Bra.A06;
                    if (C18N.A1X(C1CO.A0B(c25169Bra.A00, 0), 36326468317371507L)) {
                        D8w d8w = D8w.A00;
                        Context contextA0A = AbstractC22353AkE.A0A(this.A01);
                        String str5 = c25169Bra.A03;
                        C24750yX.A0G(str5, 1);
                        if (str5.equals(((FbUserSessionImpl) AbstractC93764aE.A08(contextA0A)).A00)) {
                            d8w.A01(contextA0A, str5, "profile_coin_flip", "coin_flip_click");
                        } else {
                            String strA0i = C18P.A0i();
                            AbstractC26286Cav.A00(contextA0A, "profile_coin_flip", "coin_flip_click");
                            ((C42028Ju8) C28231Dh.A01(contextA0A, 115562)).A0D("friend", "profile_coin_flip", "coin_flip_click", strA0i);
                            Map mapA0D = C05A.A0D(C18N.A17("friend_id", Long.valueOf(Long.parseLong(str5))), C18N.A17("friend_oc_id", Long.valueOf(Long.parseLong(str5))), C18N.A17("is_pet_expected", null), C18N.A17("logging_parameters", AbstractC165637oT.A10("mechanism", "coin_flip_click", C18N.A17("session_id", strA0i), C18N.A17("viewer_type", "friend"), C18N.A17("surface", "profile_coin_flip"))), C18N.A17("on_dismiss", null), C18N.A17("screen_type", null), C18N.A17("server_logging_parameters", AbstractC165637oT.A0z("mechanism", "coin_flip_click", C18N.A17("viewer_type", "friend"), C18N.A17("surface", "profile_coin_flip"))));
                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                            if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
                                throw AbstractC165607oQ.A0z();
                            }
                            LinkedHashMap linkedHashMapA102 = C18N.A10();
                            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                            while (itA10.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHD.A00);
                            }
                            new C48944Ndo(true, "com.bloks.www.screen_query.avatar_bridges_viewer_friend_view", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(contextA0A, L7U.A00(LG4.A0Y, LG4.A0a, LFq.A04, EnumC44982LFw.A06, null, EnumC39955Ixc.A02, C0RG.A0C, true, false, false), AbstractC22362AkN.A0u(contextA0A));
                        }
                    }
                    zA1a = false;
                }
                return Boolean.valueOf(zA1a);
            case 5:
                C141366jS c141366jS = (C141366jS) obj;
                if (c141366jS != null) {
                    C141246jD c141246jD = (C141246jD) this.A02;
                    boolean z2 = c141366jS.A05;
                    c141246jD.A01 = z2;
                    if (!z2 && c141366jS.A08) {
                        ThreadKey threadKey2 = (ThreadKey) this.A00;
                        if (ThreadKey.A0q(threadKey2)) {
                            pausedReasonData = this.A01;
                            if (c141366jS.A06) {
                                if (!(pausedReasonData instanceof DisclaimerTriggerSource.StickerSend)) {
                                    z = pausedReasonData instanceof DisclaimerTriggerSource.StickerReceive;
                                }
                                function1 = c141246jD.A00;
                                if (function1 != null) {
                                    function1.invoke(pausedReasonData);
                                }
                            } else {
                                z = pausedReasonData instanceof DisclaimerTriggerSource.StickerTrayOpen;
                            }
                            if (z) {
                                function1 = c141246jD.A00;
                                if (function1 != null) {
                                }
                            }
                        } else if (threadKey2.A12()) {
                            pausedReasonData = this.A01;
                            if (!(pausedReasonData instanceof DisclaimerTriggerSource.StickerTrayOpen)) {
                                z = pausedReasonData instanceof DisclaimerTriggerSource.StickerSend;
                                if (z) {
                                }
                            }
                            function1 = c141246jD.A00;
                            if (function1 != null) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 6:
                C44871L9k c44871L9k = (C44871L9k) obj;
                if (c44871L9k != null) {
                    Object obj6 = c44871L9k.A00.get(0);
                    C24750yX.A0K(obj6, "null cannot be cast to non-null type kotlin.String");
                    if (C24750yX.areEqual(obj6, "continue")) {
                        C27267Crf c27267Crf = (C27267Crf) this.A00;
                        C48c c48cA0A = C273418w.A0A(((C26768CjF) C273418w.A0D(c27267Crf.A01.A00)).A00);
                        C28061Ce c28061CeA03 = C28061Ce.A01.A03(C1DM.A6s, C18P.A0Y().A17);
                        AbstractC22359AkK.A1Q(c48cA0A, C28061Ce.A00(c28061CeA03, c28061CeA03));
                        c27267Crf.A02.invoke();
                        str4 = "CLICK_INTERSTITIAL_CONTINUE";
                        GET.A00(str4);
                    }
                }
                return C0Es.A00;
            case 7:
                C44871L9k c44871L9k2 = (C44871L9k) obj;
                if (c44871L9k2 != null) {
                    Object obj7 = c44871L9k2.A00.get(0);
                    C24750yX.A0K(obj7, "null cannot be cast to non-null type kotlin.String");
                    C27267Crf c27267Crf2 = (C27267Crf) this.A00;
                    C24750yX.A0G(obj7, 0);
                    c27267Crf2.A03.invoke(obj7);
                    str4 = "CLICK_PRIVACY_POLICY";
                    GET.A00(str4);
                }
                return C0Es.A00;
            case 8:
                C44871L9k c44871L9k3 = (C44871L9k) obj;
                if (c44871L9k3 != null) {
                    Object obj8 = c44871L9k3.A00.get(0);
                    C24750yX.A0K(obj8, "null cannot be cast to non-null type kotlin.String");
                    String str6 = (String) obj8;
                    C140926iV c140926iVA0d = AbstractC22359AkK.A0d();
                    try {
                        Uri uriA04 = C0C4.A04(str6);
                        if (uriA04 != null) {
                            c140926iVA0d.A0L((Context) this.A00, uriA04, (FbUserSession) this.A01, EnumC93794aH.A0j);
                            str4 = "CLICK_BROWSER_SETTING";
                            GET.A00(str4);
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                return C0Es.A00;
            case 9:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                C34442GSc c34442GSc = (C34442GSc) this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = (Context) this.A00;
                C24750yX.A0F(context);
                if (threadSummary != null) {
                    return c34442GSc.A02(context, fbUserSession, threadSummary);
                }
                throw AnonymousClass001.A0P("ThreadSummary is null or empty");
            case 10:
                c2jg = (C2JG) this.A00;
                function12 = C21776AaD.A00;
                c2jg.A06(function12);
                return C0Es.A00;
            case 11:
                c2jg = (C2JG) this.A00;
                function12 = C21777AaE.A00;
                c2jg.A06(function12);
                return C0Es.A00;
            case 12:
            case 13:
                C24939Bns c24939Bns = (C24939Bns) this.A02;
                Object obj9 = this.A00;
                C27223Cqs c27223Cqs = c24939Bns.A01;
                C24750yX.A0G(obj9, 0);
                SuggestedReplyBadSuggestionReasonsBottomSheet suggestedReplyBadSuggestionReasonsBottomSheet = c27223Cqs.A02;
                CHG chg = MigBottomSheetDialogFragment.A00;
                AbstractC22361AkM.A1Q(obj9, suggestedReplyBadSuggestionReasonsBottomSheet.A02);
                suggestedReplyBadSuggestionReasonsBottomSheet.A1d().A11(SuggestedReplyBadSuggestionReasonsBottomSheet.A06(c27223Cqs.A01, suggestedReplyBadSuggestionReasonsBottomSheet));
                return C0Es.A00;
            case 14:
                if (AnonymousClass001.A1U(obj)) {
                    BlockMemberOptionsBottomSheetFragment blockMemberOptionsBottomSheetFragment = (BlockMemberOptionsBottomSheetFragment) this.A02;
                    C26300Cb9 c26300Cb9 = BlockMemberOptionsBottomSheetFragment.A07;
                    D8d d8d = blockMemberOptionsBottomSheetFragment.A02;
                    str2 = "adminActionsUiHelper";
                    if (d8d != null) {
                        FragmentActivity fragmentActivityRequireActivity = blockMemberOptionsBottomSheetFragment.requireActivity();
                        MigColorScheme migColorScheme = blockMemberOptionsBottomSheetFragment.A03;
                        if (migColorScheme != null) {
                            long j = blockMemberOptionsBottomSheetFragment.A00;
                            boolean z3 = ((C194979Hm) this.A00).A01;
                            if (AnonymousClass001.A1N((blockMemberOptionsBottomSheetFragment.A01 > 0L ? 1 : (blockMemberOptionsBottomSheetFragment.A01 == 0L ? 0 : -1))) && z3) {
                                User user2 = blockMemberOptionsBottomSheetFragment.A04;
                                if (user2 != null) {
                                    strA0q = AbstractC22356AkH.A0q(blockMemberOptionsBottomSheetFragment, user2.A0a.firstName, 2132019237);
                                    C24750yX.A0F(strA0q);
                                    d8d.A02(fragmentActivityRequireActivity, migColorScheme, strA0q, AnonymousClass001.A1N((blockMemberOptionsBottomSheetFragment.A01 > 0L ? 1 : (blockMemberOptionsBottomSheetFragment.A01 == 0L ? 0 : -1))));
                                    if (blockMemberOptionsBottomSheetFragment.A02 != null) {
                                    }
                                }
                                C24750yX.A0O("user");
                                throw C0RU.createAndThrow();
                            }
                            int i2 = C1289065j.A00.A03(j) ? 2132019240 : 2132019239;
                            User user3 = blockMemberOptionsBottomSheetFragment.A04;
                            if (user3 != null) {
                                strA0q = AbstractC22356AkH.A0q(blockMemberOptionsBottomSheetFragment, user3.A0a.firstName, i2);
                                C24750yX.A0C(strA0q);
                                d8d.A02(fragmentActivityRequireActivity, migColorScheme, strA0q, AnonymousClass001.A1N((blockMemberOptionsBottomSheetFragment.A01 > 0L ? 1 : (blockMemberOptionsBottomSheetFragment.A01 == 0L ? 0 : -1))));
                                if (blockMemberOptionsBottomSheetFragment.A02 != null) {
                                    InterfaceC875145m interfaceC875145m = (InterfaceC875145m) this.A01;
                                    C0X0 parentFragmentManager = blockMemberOptionsBottomSheetFragment.getParentFragmentManager();
                                    if (interfaceC875145m == null || !interfaceC875145m.Baj()) {
                                        AbstractC22359AkK.A1D(blockMemberOptionsBottomSheetFragment, parentFragmentManager);
                                    } else {
                                        interfaceC875145m.Coh("BlockMemberOptionsFragment");
                                    }
                                }
                            }
                            C24750yX.A0O("user");
                            throw C0RU.createAndThrow();
                        }
                        str2 = "colorScheme";
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 15:
                CommunityExtraData communityExtraData = (CommunityExtraData) obj;
                CVF cvf = (CVF) this.A02;
                C23116AxS c23116AxSA0N = ((HTL) C273418w.A0D(cvf.A03)).A0N((Context) AbstractC93744aC.A0f(cvf.A01, 66026), (FbUserSession) this.A00, AbstractC22355AkG.A05(communityExtraData.A00, Long.parseLong(communityExtraData.A07)));
                cvf.A05 = c23116AxSA0N;
                str2 = "memberListResource";
                c23116AxSA0N.A03((BTQ) this.A01, null, null, CommunityMemberListSource.A0M.value, false);
                C23116AxS c23116AxS = cvf.A05;
                if (c23116AxS != null) {
                    c23116AxS.A02();
                    C23116AxS c23116AxS2 = cvf.A05;
                    if (c23116AxS2 != null) {
                        return c23116AxS2;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 16:
                LithoView lithoView = ((DQI) this.A00).A00.A00;
                if (lithoView == null) {
                    str2 = "lithoView";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                View viewFindViewWithTag = lithoView.findViewWithTag("titlebar_view_tag");
                ArrayList<View> arrayListA0t = AnonymousClass001.A0t();
                if (viewFindViewWithTag != null) {
                    viewFindViewWithTag.addChildrenForAccessibility(arrayListA0t);
                }
                View view = (View) AbstractC12100Xa.A0V(arrayListA0t);
                if (view != null) {
                    view.sendAccessibilityEvent(8);
                }
                return C0Es.A00;
            case 17:
                C25065Bpu.A05(((C25065Bpu) this.A02).A02, (C57162hE) AbstractC22352AkD.A0n(this.A00), (C2H4) this.A01);
                return C0Es.A00;
            case 18:
                if (((ChannelCreationViewState) obj).A00.ordinal() == 1) {
                    C34820Gfu c34820Gfu = (C34820Gfu) this.A01;
                    if (c34820Gfu != null) {
                        c34820Gfu.ABM();
                    }
                } else {
                    C30604EVu c30604EVu = (C30604EVu) this.A02;
                    GJP gjp = C30604EVu.A0d;
                    c30604EVu.A04 = null;
                    C34820Gfu c34820Gfu2 = (C34820Gfu) this.A01;
                    if (c34820Gfu2 != null) {
                        c34820Gfu2.DDQ();
                    }
                    E7N e7n = (E7N) this.A00;
                    if (e7n != null) {
                        e7n.C61();
                    }
                }
                return C0Es.A00;
            case 19:
                C2QO c2qo = (C2QO) obj;
                C24482BgV c24482BgV = (C24482BgV) this.A02;
                C479229a c479229a = (C479229a) this.A01;
                FbUserSession fbUserSession2 = c24482BgV.A01;
                C41681s6 c41681s6 = c479229a.A06;
                Object obj10 = c2qo.A01;
                C24750yX.A0B(obj10);
                CTo cTo = (CTo) obj10;
                C22408Al8 c22408Al8A08 = C22408Al8.A08(this.A00, c2qo, 28);
                AbstractC272018e.A05(82103);
                C29Y c29y = C29X.A02;
                C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A0C, new C22419AlJ(12, c24482BgV, fbUserSession2, c41681s6, cTo, c22408Al8A08));
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                Drawable drawableA07 = AbstractC480029j.A07(c2h4A0V, cTo.A00);
                C29X c29xA00 = C61672qw.A00(null, C0RG.A00, 100.0f, 0);
                ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
                C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA07, c2h4A0V.A00, 0);
                AbstractC22357AkI.A19(scaleType, c29xA00, c49312FhA0g);
                AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g);
                C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                AbstractC165607oQ.A1S(c2heA05, c2h4A0V, cTo.A03);
                MigColorScheme migColorScheme2 = c24482BgV.A02;
                c2heA05.A2p(migColorScheme2);
                c2heA05.A2U();
                c2heA05.A2a();
                c2heA05.A2Q();
                c2heA05.A0s(32.0f);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
                c2heA05.A0O();
                EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                AbstractC165617oR.A1G(c2heA05, enumC45451zD);
                C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s6, c2h4A0V, c2heA05, 0);
                AbstractC165607oQ.A1S(c2heA0e, c2h4A0V, cTo.A02);
                c2heA0e.A2p(migColorScheme2);
                c2heA0e.A2V();
                c2heA0e.A2W();
                c2heA0e.A2Q();
                c2heA0e.A1t(anonymousClass277, 24.0f);
                c2heA0e.A0O();
                AbstractC165617oR.A1G(c2heA0e, enumC45451zD);
                AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
                return AbstractC22354AkF.A0d(C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y), AbstractC22352AkD.A0X());
            case 20:
                ThreadSummary threadSummary2 = (ThreadSummary) obj;
                return (threadSummary2 == null || (threadKey = threadSummary2.A0g) == null) ? ((CVG) this.A02).A03 : ((C30392ELa) C273418w.A0D(((C177708Wo) AbstractC29061Hl.A04((Context) this.A00, (AnonymousClass473) this.A01, 67866)).A03)).A01(threadKey);
            case 21:
                C24750yX.A0G(obj, 0);
                AbstractC22352AkD.A1U(this.A00, obj);
                ((C24807Blk) this.A02).A0A.invoke(obj, AbstractC22352AkD.A0n(this.A01), EnumC25893CIn.A02);
                return C0Es.A00;
            case 22:
                C24750yX.A0G(obj, 0);
                AbstractC22352AkD.A1U(this.A01, obj);
                ((C24807Blk) this.A02).A0A.invoke(AbstractC22352AkD.A0n(this.A00), obj, EnumC25893CIn.A03);
                return C0Es.A00;
            case 23:
                Set set = (Set) obj;
                C24750yX.A0G(set, 0);
                if (!set.isEmpty()) {
                    Object objA0N = AbstractC12100Xa.A0N(set);
                    PausedReasonEnum[] pausedReasonEnumArrValues = PausedReasonEnum.values();
                    int length = pausedReasonEnumArrValues.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            pausedReasonEnum = pausedReasonEnumArrValues[i3];
                            if (!C24750yX.areEqual(pausedReasonEnum.value, objA0N)) {
                                i3++;
                            }
                        } else {
                            pausedReasonEnum = PausedReasonEnum.A04;
                        }
                    }
                    String strA0c = AnonymousClass001.A0c(objA0N, (Map) this.A01);
                    if (strA0c == null) {
                        strA0c = "";
                    }
                    pausedReasonData = new PausedReasonData(pausedReasonEnum, strA0c);
                    AbstractC22352AkD.A1U(this.A00, pausedReasonData);
                    function1 = ((C25035BpQ) this.A02).A05;
                    function1.invoke(pausedReasonData);
                }
                return C0Es.A00;
            case 24:
                CommunityMessagingThreadSummary communityMessagingThreadSummary = (CommunityMessagingThreadSummary) obj;
                ((C34820Gfu) this.A01).DDQ();
                boolean z4 = communityMessagingThreadSummary.A07;
                if (z4) {
                    chatChannelCreationImplementation = (ChatChannelCreationImplementation) this.A02;
                    if (!chatChannelCreationImplementation.A06 || (str3 = communityMessagingThreadSummary.A05) == null) {
                        chatChannelCreationImplementation.A05.CXq(null);
                    } else {
                        C27348Ct8 c27348Ct8 = (C27348Ct8) this.A00;
                        if (c27348Ct8 != null) {
                            ((C22724AqU) c27348Ct8.A00.get()).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(c27348Ct8.A04), c27348Ct8.A06, str3, null, "channel_creation_sheet", "messenger", "thread_open", null, null, null));
                        }
                        E9M e9m = chatChannelCreationImplementation.A05;
                        C273418w.A0G(chatChannelCreationImplementation.A04);
                        e9m.CXq(ThreadKey.A05(Long.parseLong(str3)));
                    }
                } else {
                    String strA0t = communityMessagingThreadSummary.A04;
                    if (strA0t == null) {
                        strA0t = C18N.A0t(((ChatChannelCreationImplementation) this.A02).A00, 2132021124);
                    }
                    String strA0t2 = communityMessagingThreadSummary.A02;
                    if (strA0t2 == null) {
                        strA0t2 = C18N.A0t(((ChatChannelCreationImplementation) this.A02).A00, 2132021123);
                    }
                    chatChannelCreationImplementation = (ChatChannelCreationImplementation) this.A02;
                    chatChannelCreationImplementation.A05.C4c(strA0t, strA0t2);
                }
                C27348Ct8 c27348Ct82 = (C27348Ct8) this.A00;
                if (c27348Ct82 != null) {
                    Integer num = communityMessagingThreadSummary.A01;
                    if (z4) {
                        s = 2;
                    } else {
                        C273418w.A0G(chatChannelCreationImplementation.A03);
                        if (num != null) {
                            s = 4;
                            if (num.intValue() != 3370006) {
                                s = 3;
                            }
                        }
                    }
                    ((Cxj) c27348Ct82.A01.get()).A00(num, s);
                }
                return C0Es.A00;
            case 25:
                CreateOrSuggestChatEntryPointViewBinderImplementation createOrSuggestChatEntryPointViewBinderImplementation = (CreateOrSuggestChatEntryPointViewBinderImplementation) this.A02;
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                SIR sir = (SIR) this.A00;
                AbstractC272018e.A05(82555);
                boolean z5 = sir.A03;
                AbstractC22357AkI.A0S(createOrSuggestChatEntryPointViewBinderImplementation.A03).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(sir.A00), String.valueOf(sir.A01), null, null, z5 ? "chat_create_button" : "chat_suggest_button", "channel_list", z5 ? "render_chat_creation_sheet" : "render_chat_suggestion_bottom_sheet", "messenger", null, null));
                boolean z6 = sir.A03;
                InterfaceC875145m interfaceC875145m2 = createOrSuggestChatEntryPointViewBinderImplementation.A02;
                Context context2 = createOrSuggestChatEntryPointViewBinderImplementation.A00;
                String strValueOf = String.valueOf(sir.A01);
                long j2 = sir.A00;
                if (z6) {
                    C27553CxM.A00(fbUserSession3, D03.A00(context2, interfaceC875145m2, null, null, "channel_list", "chat_create_button", "messenger_community_messaging:channel_list", strValueOf, "CREATION_CLASSIC", j2), false);
                } else {
                    D03.A00(context2, interfaceC875145m2, null, null, "channel_list", "chat_suggest_button", "messenger_community_messaging:channel_list", strValueOf, "CHAT_SUGGESTION", j2).A01(fbUserSession3);
                }
                return C0Es.A00;
            case 26:
            case 27:
            default:
                c24591BiG = (C24591BiG) this.A02;
                interfaceC881248q = (C2H4) this.A01;
                FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                AbstractC272018e.A05(82445);
                CXX cxxA00 = D04.A00(interfaceC881248q.AgU().A0C, c24591BiG.A02, null, null, null, null);
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(CO8.A0B, null, null, null, null, null, "update_image_button", "community_creation_sheet_guided", "render_community_image_picker", null, null, null));
                cxxA00.A00(fbUserSession4, new DL1(c24591BiG), c24591BiG.A05, "community_creation_sheet_guided").show();
                return C0Es.A00;
            case 28:
                c24591BiG = (C24591BiG) this.A02;
                interfaceC881248q = (InterfaceC881248q) this.A01;
                FbUserSession fbUserSession42 = (FbUserSession) this.A00;
                AbstractC272018e.A05(82445);
                CXX cxxA002 = D04.A00(interfaceC881248q.AgU().A0C, c24591BiG.A02, null, null, null, null);
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(CO8.A0B, null, null, null, null, null, "update_image_button", "community_creation_sheet_guided", "render_community_image_picker", null, null, null));
                cxxA002.A00(fbUserSession42, new DL1(c24591BiG), c24591BiG.A05, "community_creation_sheet_guided").show();
                return C0Es.A00;
            case 29:
                CommunityInviteAccessoryComponentImplementation communityInviteAccessoryComponentImplementation = (CommunityInviteAccessoryComponentImplementation) this.A02;
                FbUserSession fbUserSession5 = communityInviteAccessoryComponentImplementation.A00;
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                BVr bVr = (BVr) this.A01;
                C26960CmO c26960CmO = communityInviteAccessoryComponentImplementation.A01;
                Long lValueOf = Long.valueOf(bVr.A00);
                LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("group_id", String.valueOf(C18O.A0c(bVr.A05))));
                linkedHashMapA07.put("community_id", String.valueOf(lValueOf));
                C7U2.A00("community_row_accept_button", "accept_community_invite", linkedHashMapA07);
                C22560Anf c22560Anf = c26960CmO.A00;
                AbstractC26325Cbc.A00(contextA03, AbstractC22352AkD.A09(c22560Anf), fbUserSession5, bVr, CommunityMessagingJoinFlowEntrypoint.A0D);
                c22560Anf.A1k();
                return C0Es.A00;
            case 30:
                FbUserSession fbUserSession6 = ((CommunityInviteAccessoryComponentImplementation) this.A02).A00;
                AbstractC165607oQ.A1O((C41681s6) this.A00);
                BVr bVr2 = (BVr) this.A01;
                long j3 = bVr2.A00;
                Long lA0c = C18O.A0c(bVr2.A05);
                C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(fbUserSession6, 65699);
                Long lValueOf2 = Long.valueOf(j3);
                LinkedHashMap linkedHashMapA072 = C05A.A07(AbstractC93754aD.A1b("group_id", String.valueOf(lA0c)));
                linkedHashMapA072.put("community_id", String.valueOf(lValueOf2));
                C7U2.A00("community_row_decline_button", "decline_community_invite", linkedHashMapA072);
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(lValueOf2), null, null, null, "community_row", "community_and_chat_join_sheet", "invite_declined", null, null, null));
                c52742Wq.A09(null, j3);
                return C0Es.A00;
            case 31:
                A00();
                return C0Es.A00;
            case 32:
                ((C2JG) this.A00).A03(Long.valueOf(((C0Js) C272118f.A01(65750)).now()));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C24188Bbl c24188Bbl = (C24188Bbl) this.A02;
                InterfaceC881248q interfaceC881248q2 = (InterfaceC881248q) this.A01;
                C4N c4n = c24188Bbl.A01;
                String strValueOf2 = String.valueOf(c4n.A00);
                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, Pj8.A0R, null, String.valueOf(c4n.A01), null, null, null, "channel_list", "click_review_queue_upsell", null, null, null));
                Context contextA08 = AbstractC22356AkH.A08(interfaceC881248q2);
                N3I n3i = new N3I("com.bloks.www.messenger.cm.cwb.admod_review");
                n3i.A02("community_id", strValueOf2);
                c44827L7jA06.A0B(contextA08, n3i.A00());
                return C0Es.A00;
            case 34:
                AbstractC272018e.A05(83070);
                if (((Boolean) obj).booleanValue()) {
                    View view2 = (View) this.A01;
                    BannedMembersCountListItemImplementation bannedMembersCountListItemImplementation = (BannedMembersCountListItemImplementation) this.A02;
                    MigColorScheme migColorScheme3 = bannedMembersCountListItemImplementation.A06;
                    Context context3 = bannedMembersCountListItemImplementation.A00;
                    C28565Dct c28565Dct = bannedMembersCountListItemImplementation.A05;
                    D8d.A01(view2, migColorScheme3, AbstractC165627oS.A14(context3, (c28565Dct == null || (user = c28565Dct.A03) == null) ? null : user.A0a.firstName, 2132019080));
                } else {
                    D8d.A00(((BannedMembersCountListItemImplementation) this.A02).A00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                DownloadedMedia downloadedMedia = (DownloadedMedia) obj;
                C137236bs c137236bs = (C137236bs) ((Reference) this.A00).get();
                if (c137236bs == null) {
                    return null;
                }
                InputContentInfoCompat inputContentInfoCompat = (InputContentInfoCompat) this.A01;
                if (downloadedMedia == null || (uri = downloadedMedia.A00) == null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Error downloading commit content uri ");
                    sbA0k.append(inputContentInfoCompat.getContentUri());
                    sbA0k.append(", media result ");
                    C18960nH.A0E("PhotoMessageConverter", AnonymousClass001.A0e(downloadedMedia != null ? AbstractC33147Fkk.A00(downloadedMedia.A01) : "n/a", sbA0k));
                    return null;
                }
                if (inputContentInfoCompat.getDescription().getMimeTypeCount() > 0) {
                    mimeType = inputContentInfoCompat.getDescription().getMimeType(0);
                    if (mimeType == null) {
                        throw AnonymousClass001.A0O();
                    }
                } else {
                    mimeType = "";
                }
                C148316vo c148316vo = (C148316vo) C273318u.A05(c137236bs.A00, 82801);
                C118365ha c118365ha = new C118365ha();
                if (!c148316vo.A00(c118365ha)) {
                    return null;
                }
                C130776Dg c130776Dg = new C130776Dg();
                c130776Dg.A0K = AbstractC18130li.A0V(mimeType, "gif", false);
                c130776Dg.A0F = mimeType;
                c130776Dg.A01(uri.toString());
                c118365ha.A00 = AbstractC93734aB.A0y(new Photo(c130776Dg));
                return c118365ha;
            case 36:
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                ImmutableList immutableList = (ImmutableList) obj;
                Collection collection = (Collection) this.A01;
                if (AbstractC68803Dd.A00(immutableList, collection).isEmpty()) {
                    ListenableFuture listenableFutureA09 = C1E6.A09(immutableList);
                    C24750yX.A0F(listenableFutureA09);
                    return listenableFutureA09;
                }
                C22491AmV c22491AmV = (C22491AmV) C273418w.A0D(((C57082h2) this.A02).A04);
                FbUserSession fbUserSession7 = (FbUserSession) this.A00;
                ImmutableList immutableListA00 = AbstractC68803Dd.A00(immutableList, collection);
                C24750yX.A0G(fbUserSession7, 0);
                C273418w.A07(c22491AmV.A01).A00();
                if (immutableListA00.isEmpty()) {
                    listenableFutureA01 = C1E6.A09(ImmutableList.m410of());
                    C24750yX.A0F(listenableFutureA01);
                } else {
                    C84793wt c84793wtA00 = ((EEH) C273418w.A0D(c22491AmV.A04)).A00(fbUserSession7, C22491AmV.A06, immutableListA00);
                    AbstractC93734aB.A1N(c84793wtA00, 827233804892197L);
                    C1OB c1obA02 = C1O9.A02(fbUserSession7);
                    AbstractC93734aB.A1N(c84793wtA00, 827233804892197L);
                    listenableFutureA01 = C2AA.A01(new C28510Dc0((Function1) new C29706Dwz(13, immutableListA00, c22491AmV), 1), c1obA02.A06(c84793wtA00));
                }
                return C2AA.A01(new C28510Dc0((Function1) C29963E3e.A00(immutableList, 18), 2), listenableFutureA01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C41681s6 c41681s6A0R = AbstractC22353AkE.A0R(this.A01);
                C57162hE c57162hE = (C57162hE) this.A00;
                C25503Bxf.A06(c41681s6A0R, c57162hE);
                String str7 = ((C24726BkR) this.A02).A04;
                if (str7 == null) {
                    str7 = "";
                }
                C25503Bxf.A07(c41681s6A0R, c57162hE, str7);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C149636y2 c149636y2 = (C149636y2) obj;
                InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) this.A00;
                if (interfaceC12750aj == null) {
                    Preconditions.checkNotNull(interfaceC12750aj);
                    throw C0RU.createAndThrow();
                }
                c149636y2.A0B = interfaceC12750aj;
                C25695C4q c25695C4q = (C25695C4q) this.A02;
                c149636y2.A03((C149666y5) c25695C4q.A12.getValue());
                c149636y2.A02(new C142436lS(((C125525vW) AbstractC165617oR.A0o(this.A01)).A05(c25695C4q.A0a, c25695C4q.A11() ? null : AbstractC22421AlL.A1Z), C55249Rdz.A00));
                c149636y2.A01(c25695C4q.A06);
                c149636y2.A04 = c25695C4q.A0k;
                c149636y2.A02 = c25695C4q.A0K();
                c149636y2.A09 = c25695C4q.A0r;
                return new C149696y8(c149636y2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return C25185Brq.A05((C2JG) this.A01, (C113975Wi) this.A00, (C25185Brq) this.A02) ? EnumC25940CKm.A02 : EnumC25940CKm.A03;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Runnable runnableA10 = AbstractC22359AkK.A10(this.A00);
                if (runnableA10 != null) {
                    ((C24351BeO) this.A02).A00.removeCallbacks(runnableA10);
                }
                ((C2JG) this.A01).A04(AbstractC93734aB.A10());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Runnable runnableA102 = AbstractC22359AkK.A10(this.A01);
                if (runnableA102 != null) {
                    ((C24351BeO) this.A02).A00.postDelayed(runnableA102, C18N.A0B(C131156Fa.A00((C131156Fa) this.A00), 36604520205655272L));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ThreadKey threadKeyA0V = AbstractC22356AkH.A0V(obj);
                C27859DAp c27859DAp = (C27859DAp) this.A02;
                listenableFutureA00 = c27859DAp.A07().A01(threadKeyA0V, (MailboxCallback) this.A00);
                c28534DcOA00 = C28534DcO.A00(this.A01, 27);
                executorA0E = C27859DAp.A01(c27859DAp);
                C1E6.A0E(c28534DcOA00, listenableFutureA00, executorA0E);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (AnonymousClass001.A1U(obj)) {
                    CR9 cr9 = (CR9) AbstractC165617oR.A0o(this.A00);
                    Object obj11 = this.A01;
                    C24750yX.A0G(obj11, 0);
                    cr9.A00.add(obj11);
                }
                MagicWordsViewData magicWordsViewData = (MagicWordsViewData) this.A02;
                magicWordsViewData.A05.removeSource(magicWordsViewData.A02);
                DGL.A01(magicWordsViewData.A03, magicWordsViewData.A05, new C22395Akv(magicWordsViewData, 30), 52);
                return C0Es.A00;
            case 44:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C135746Ya c135746Ya = (C135746Ya) this.A02;
                C6YX c6yx = c135746Ya.A04;
                List list = (List) this.A00;
                long size = list.size();
                Collection collection2 = (Collection) this.A01;
                if (zA1U) {
                    c6yx.A00(collection2, size);
                    C6YW c6yw = c135746Ya.A06;
                    ThreadKey threadKeyBIw = c6yw.A06.BIw();
                    if (threadKeyBIw != null) {
                        MediaMessageFactory mediaMessageFactory = (MediaMessageFactory) C273418w.A0D(c6yw.A03);
                        FbUserSession fbUserSession8 = c6yw.A01;
                        Context context4 = c6yw.A00;
                        C5QV c5qv = C5QV.A0e;
                        ImmutableMap immutableMap = RegularImmutableMap.A03;
                        C24750yX.A0C(immutableMap);
                        Capabilities capabilitiesBIo = c6yw.A04.BIo();
                        int iA04 = AbstractC22358AkJ.A04(context4);
                        C24750yX.A0G(capabilitiesBIo, 7);
                        listenableFutureA00 = MediaMessageFactory.A00(context4, fbUserSession8, c5qv, mediaMessageFactory, threadKeyBIw, null, null, capabilitiesBIo, immutableMap, immutableMap, null, null, list, iA04);
                        C273418w.A0J(mediaMessageFactory.A0I, new EGA(9, c5qv, mediaMessageFactory, fbUserSession8), listenableFutureA00);
                        c28534DcOA00 = C28534DcO.A00(c6yw, 30);
                        executorA0E = C273418w.A0E(c6yw.A02);
                        C1E6.A0E(c28534DcOA00, listenableFutureA00, executorA0E);
                    }
                } else {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(collection2, 2), AbstractC93724aA.A00(1062));
                    if (c62112rgA0A.isSampled() && ((InterfaceC165107nL) c6yx.A01.getValue()).BRi(c6yx.A02) && C18N.A1X(C1CO.A08(), 2342159405832875072L)) {
                        c62112rgA0A.A7f("drag_type", "drag_drop_not_send");
                        c62112rgA0A.A6X(AbstractC93724aA.A00(167), Long.valueOf(size));
                        c62112rgA0A.A7f("mime_type", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, collection2, null));
                        c62112rgA0A.Beo();
                    }
                }
                return C0Es.A00;
            case 45:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Show Encrypted Backups NUX");
                preferenceA0A.setSummary("Resets NUX state and start the flow");
                deo = new DEO((Context) this.A00, (FbUserSession) this.A01, (C27382Cty) this.A02, 1);
                preferenceA0A.setOnPreferenceClickListener(deo);
                return C0Es.A00;
            case 46:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Reset blockstore start up job flag");
                preferenceA0A.setSummary("Reset all flags for block store startup job");
                deo = new DEO((Context) this.A00, (FbUserSession) this.A01, (C27382Cty) this.A02, 3);
                preferenceA0A.setOnPreferenceClickListener(deo);
                return C0Es.A00;
            case 47:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Generate one-time code");
                preferenceA0A.setSummary("Generates a code on a trusted device");
                obj2 = this.A00;
                obj3 = this.A02;
                obj4 = this.A01;
                i = 4;
                deo = new DEO(i, obj4, obj2, obj3);
                preferenceA0A.setOnPreferenceClickListener(deo);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Enter one-time code");
                preferenceA0A.setSummary("Enter the code on a new (untrusted) device");
                obj2 = this.A00;
                obj3 = this.A02;
                obj4 = this.A01;
                i = 5;
                deo = new DEO(i, obj4, obj2, obj3);
                preferenceA0A.setOnPreferenceClickListener(deo);
                return C0Es.A00;
            case 49:
                C27033Cnj c27033Cnj = (C27033Cnj) obj;
                C24750yX.A0G(c27033Cnj, 0);
                C24809Blm c24809Blm = (C24809Blm) this.A02;
                InterfaceC881248q interfaceC881248q3 = (InterfaceC881248q) this.A01;
                String str8 = c27033Cnj.A00;
                C2JG c2jg2 = (C2JG) this.A00;
                if (str8 == null) {
                    str8 = "";
                }
                c2jg2.A03(str8);
                C26834CkJ c26834CkJ = c24809Blm.A04;
                Context contextA082 = AbstractC22356AkH.A08(interfaceC881248q3);
                C23096Ax2 c23096Ax2 = c26834CkJ.A00.A01;
                if (c23096Ax2 == null) {
                    str2 = "viewModel";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                if (str8.length() == 6 && (str = AbstractC22357AkI.A0U(c23096Ax2.A04).A02) != null) {
                    c23096Ax2.A06.A01(c23096Ax2.A09 ? "HIGH_FRICTION_PIN_REMINDER_ENTRY_ATTEMPT" : "LOW_FRICTION_PIN_REMINDER_ENTRY_ATTEMPT");
                    C0WC c0wc = c23096Ax2.A07;
                    BSO bso = (BSO) c0wc.getValue();
                    AbstractC22356AkH.A1U(c0wc, new BSO(bso.A00, true, bso.A02, 0));
                    C27992DHo.A00(TUy.A05((TUy) C273418w.A0D(c23096Ax2.A05), str8, str), contextA082, c23096Ax2, 19);
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22732Aqe(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f1009$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationRequestStatus;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItem;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItemKey;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItemUriIcon;
import com.facebook.messaging.communitymessaging.events.extension.eventrsvp.viewdata.uimodel.EventRsvpState;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityCreationStatus;
import com.facebook.messaging.communitymessaging.plugins.adminactions.promotetomoderatorinvitationbanner.PromoteToModeratorInvitationBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitymessagingdisabling.communitymessagingdisablingbanner.CommunityMessagingDisablingBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.insights.insightsdashboardentrypointitemsupplier.InsightsDashboardEntryPointItemSupplierImplementation;
import com.facebook.messaging.data.repository.sharedmedia.SharedMediaDataModel;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.data.repository.user.UserDataModel;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.memberlist.model.Member;
import com.facebook.messaging.qrcode.fragments.bottomsheetfragment.QrCodeBottomSheetFragment;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.sharedcontent.plugins.links.tabcontent.SharedLinksTabContentImplementation;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.pages.app.commshub.suggestions.model.ContextualSuggestionModel;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.widget.CustomViewPager;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.ephemeralitytype.EphemeralityTypeMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGJ implements Observer {

    /* renamed from: $t */
    public final int f1208$t;
    public final Object A00;

    @NeverInline
    public DGJ(Object obj, int i) {
        this.f1208$t = i;
        this.A00 = obj;
    }

    public static Object A00(DGJ dgj, Object obj) {
        C24750yX.A0G(obj, 0);
        return dgj.A00;
    }

    public static void A01(LifecycleOwner lifecycleOwner, LiveData liveData, Object obj, int i) {
        liveData.observe(lifecycleOwner, new DGJ(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:485:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:792:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:896:? A[RETURN, SYNTHETIC] */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        B63 b63;
        C134896Ul c134896Ul;
        String str;
        ChannelCreationViewState channelCreationViewStateA01;
        String string;
        ImmutableMap immutableMapM424of;
        HeterogeneousMap heterogeneousMapB06;
        EphemeralityTypeMetadata ephemeralityTypeMetadata;
        DAT dat;
        CommunityCreationState communityCreationStateA00;
        LiveData liveData;
        String str2;
        EnumC25958CLe enumC25958CLe;
        String str3;
        InterfaceC88964Cw interfaceC88964Cw;
        String str4;
        C22724AqU c22724AqUA0a;
        CommunityMessagingLoggerModel communityMessagingLoggerModel;
        LithoView lithoView;
        C1GB c25164BrV;
        C23327B3w c23327B3w;
        LithoView lithoView2;
        User user;
        B64 b64;
        InterfaceC30151EAl interfaceC30151EAl;
        C1GB c1gbA0P;
        C1GB c25164BrV2;
        LithoView lithoViewA1d;
        Activity activity;
        Window window;
        switch (this.f1208$t) {
            case 0:
                View view = (View) obj;
                view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC36505HWd(view, this, 0));
                return;
            case 1:
                CPH cph = (CPH) obj;
                C24750yX.A0G(cph, 0);
                C27807D5h c27807D5h = (C27807D5h) this.A00;
                ChannelCreationViewState channelCreationViewStateA02 = c27807D5h.A02();
                if (cph instanceof C25652C0h) {
                    channelCreationViewStateA01 = ChannelCreationViewState.A01(ChannelCreationRequestStatus.A03, channelCreationViewStateA02, null, null, null, null, Long.valueOf(((C25652C0h) cph).A00), null, null, null, null, null, null, null, null, 212991, false, false);
                } else if (cph instanceof C25653C0i) {
                    C25653C0i c25653C0i = (C25653C0i) cph;
                    Long l = c25653C0i.A00;
                    if (l == null || (string = l.toString()) == null) {
                        string = "";
                    }
                    C22724AqU c22724AqU = (C22724AqU) AbstractC93744aC.A0f(c27807D5h.A03, 83048);
                    ChannelCreationViewState channelCreationViewStateA022 = c27807D5h.A02();
                    c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(channelCreationViewStateA022.A04), channelCreationViewStateA022.A09, string, null, "channel_creation_sheet", "messenger", "thread_open", null, null, null));
                    channelCreationViewStateA01 = ChannelCreationViewState.A01(ChannelCreationRequestStatus.A05, channelCreationViewStateA02, null, null, null, null, null, l, null, null, null, null, null, c25653C0i.A01, null, 49151, false, false);
                } else {
                    if (!(cph instanceof C25654C0j)) {
                        throw C18N.A16();
                    }
                    channelCreationViewStateA01 = ChannelCreationViewState.A01(ChannelCreationRequestStatus.A02, channelCreationViewStateA02, null, null, null, null, null, null, null, null, null, null, null, null, null, 245759, false, false);
                }
                C27807D5h.A01(channelCreationViewStateA01, c27807D5h);
                return;
            case 2:
                BTS bts = (BTS) obj;
                B4M b4m = (B4M) A00(this, bts);
                b4m.A01 = bts;
                B4M.A01(b4m);
                return;
            case 3:
                Community community = (Community) obj;
                C24750yX.A0G(community, 0);
                String str5 = community.A0X;
                C23334B4e c23334B4e = (C23334B4e) this.A00;
                if (C24750yX.areEqual(str5, c23334B4e.A0B)) {
                    return;
                }
                C34820Gfu c34820Gfu = c23334B4e.A03;
                if (c34820Gfu == null) {
                    str = "dialogBasedProgressIndicator";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                c34820Gfu.DDQ();
                c23334B4e.A0B = str5;
                ((C93814aK) c23334B4e.A0M.getValue()).A05(-1);
                return;
            case 4:
                DAT.A03((DAT) this.A00, AbstractC22355AkG.A0x(obj));
                return;
            case 5:
                CPI cpi = (CPI) obj;
                C24750yX.A0G(cpi, 0);
                dat = (DAT) this.A00;
                CommunityCreationState communityCreationStateA01 = DAT.A01(dat);
                if (cpi instanceof C25655C0k) {
                    if (communityCreationStateA01 == null) {
                        return;
                    } else {
                        communityCreationStateA00 = CommunityCreationState.A00(null, communityCreationStateA01, CommunityCreationStatus.A05, null, null, null, Long.valueOf(((C25655C0k) cpi).A00), null, null, null, null, null, null, null, null, null, null, 131053, false);
                    }
                } else if (cpi instanceof C0l) {
                    dat.A04();
                    if (communityCreationStateA01 == null) {
                        return;
                    }
                    C0l c0l = (C0l) cpi;
                    communityCreationStateA00 = CommunityCreationState.A00(null, communityCreationStateA01, CommunityCreationStatus.A06, null, null, Long.valueOf(c0l.A00), null, c0l.A01, null, null, null, null, null, null, c0l.A02, null, null, 65493, false);
                } else {
                    if (!(cpi instanceof C0m)) {
                        throw C18N.A16();
                    }
                    dat.A04();
                    if (communityCreationStateA01 == null) {
                        return;
                    } else {
                        communityCreationStateA00 = CommunityCreationState.A00(null, communityCreationStateA01, CommunityCreationStatus.A03, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131069, false);
                    }
                }
                DAT.A02(communityCreationStateA00, dat);
                return;
            case 6:
                String str6 = (String) obj;
                C24750yX.A0G(str6, 0);
                dat = (DAT) this.A00;
                CommunityCreationState communityCreationStateA012 = DAT.A01(dat);
                if (communityCreationStateA012 == null || communityCreationStateA012.A0C != null) {
                    return;
                }
                communityCreationStateA00 = CommunityCreationState.A00(null, communityCreationStateA012, null, null, null, null, null, null, null, null, null, null, str6, null, null, null, null, 131007, false);
                DAT.A02(communityCreationStateA00, dat);
                return;
            case 7:
                List<Community> listA0x = AbstractC22355AkG.A0x(obj);
                C23373B5u c23373B5u = (C23373B5u) this.A00;
                ImmutableList immutableList = c23373B5u.A05;
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Iterator<E> it = immutableList.iterator();
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj2 : listA0x) {
                            int i3 = i + 1;
                            if (i >= 0) {
                                Community community2 = (Community) obj2;
                                Integer numValueOf = Integer.valueOf(community2.A05);
                                if (AbstractC181028fT.A00(numValueOf) == EnumC182918jA.A04 || AbstractC181028fT.A00(numValueOf) == EnumC182918jA.A06) {
                                    long jA0B = AbstractC22357AkI.A0B(community2);
                                    String str7 = community2.A0T;
                                    C24750yX.A0C(str7);
                                    CommunityItemKey communityItemKey = new CommunityItemKey();
                                    communityItemKey.A00 = jA0B;
                                    communityItemKey.A01 = str7;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    CommunityItem communityItem = (CommunityItem) linkedHashMapA10.get(communityItemKey);
                                    String str8 = community2.A0X;
                                    C24750yX.A0C(str8);
                                    CommunityItemUriIcon communityItemUriIcon = new CommunityItemUriIcon();
                                    communityItemUriIcon.A00 = str8;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    String str9 = community2.A0W;
                                    C24750yX.A0C(str9);
                                    arrayListA0t.add(new CommunityItem(communityItemUriIcon, communityItemKey, community2.A0J, str9, communityItem != null ? communityItem.A00 : community2.A0a));
                                    if (communityItem == null) {
                                        C18N.A1N(communityItemKey, linkedHashMapA102, i);
                                    }
                                }
                                i = i3;
                            }
                        }
                        if (arrayListA0t.size() > 1) {
                            C0VB.A02(arrayListA0t, new C22903Atb(arrayListA0t, linkedHashMapA102, 3));
                        }
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) arrayListA0t);
                        C24750yX.A0C(immutableListCopyOf);
                        c23373B5u.A05 = immutableListCopyOf;
                        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0x);
                        for (Community community3 : listA0x) {
                            long jA0B2 = AbstractC22357AkI.A0B(community3);
                            String str10 = community3.A0T;
                            C24750yX.A0C(str10);
                            CommunityItemKey communityItemKey2 = new CommunityItemKey();
                            communityItemKey2.A00 = jA0B2;
                            communityItemKey2.A01 = str10;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            String str11 = community3.A0X;
                            C24750yX.A0C(str11);
                            CommunityItemUriIcon communityItemUriIcon2 = new CommunityItemUriIcon();
                            communityItemUriIcon2.A00 = str11;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            String str12 = community3.A0W;
                            C24750yX.A0C(str12);
                            arrayListA1R.add(new CommunityItem(communityItemUriIcon2, communityItemKey2, community3.A0J, str12, community3.A0a));
                        }
                        c23373B5u.A06 = AbstractC07670Bu.A00(arrayListA1R);
                        C23373B5u.A02(c23373B5u);
                        return;
                    }
                    Object next = it.next();
                    int i4 = i2 + 1;
                    if (i2 >= 0) {
                        CommunityItem communityItem2 = (CommunityItem) next;
                        CommunityItemKey communityItemKey3 = communityItem2.A02;
                        linkedHashMapA10.put(communityItemKey3, communityItem2);
                        C18N.A1N(communityItemKey3, linkedHashMapA102, i2);
                        i2 = i4;
                    }
                }
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            case 8:
                ThreadSummary threadSummaryA0j = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j != null) {
                    C27780D3w c27780D3w = C27780D3w.A00;
                    C28437DaX c28437DaX = (C28437DaX) this.A00;
                    c27780D3w.A00(c28437DaX.A07.BjJ(), new DL4(c28437DaX, 2), threadSummaryA0j, c28437DaX.A02, C18O.A0g(c28437DaX.A05), ((C208329um) C273418w.A0D(c28437DaX.A04)).A00());
                    liveData = c28437DaX.A00;
                    if (liveData == null) {
                        return;
                    }
                    liveData.removeObserver(this);
                    return;
                }
                return;
            case 9:
                BQZ bqz = (BQZ) obj;
                if (bqz != null) {
                    C27224Cqt c27224Cqt = (C27224Cqt) this.A00;
                    c27224Cqt.A01 = bqz;
                    C27581Cxz c27581Cxz = c27224Cqt.A00;
                    str2 = "uiModel";
                    if (c27581Cxz != null) {
                        String str13 = bqz.A07;
                        C24750yX.A0G(str13, 0);
                        EventRsvpState eventRsvpStateA00 = c27581Cxz.A00();
                        CLH clh = eventRsvpStateA00.A00;
                        CLH clh2 = eventRsvpStateA00.A01;
                        C24750yX.A0G(clh, 1);
                        c27581Cxz.A01(new EventRsvpState(clh, clh2, str13));
                        C27581Cxz c27581Cxz2 = c27224Cqt.A00;
                        if (c27581Cxz2 != null) {
                            CLH clh3 = bqz.A04;
                            C24750yX.A0G(clh3, 0);
                            EventRsvpState eventRsvpStateA002 = c27581Cxz2.A00();
                            String str14 = eventRsvpStateA002.A02;
                            CLH clh4 = eventRsvpStateA002.A01;
                            C24750yX.A0G(str14, 0);
                            c27581Cxz2.A01(new EventRsvpState(clh3, clh4, str14));
                            return;
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return;
            case 10:
                Community community4 = (Community) obj;
                C24750yX.A0G(community4, 0);
                Boolean bool = community4.A0O;
                if (bool != null) {
                    PromoteToModeratorInvitationBannerImplementation promoteToModeratorInvitationBannerImplementation = (PromoteToModeratorInvitationBannerImplementation) this.A00;
                    if (!bool.booleanValue()) {
                        if (promoteToModeratorInvitationBannerImplementation.A0B) {
                            promoteToModeratorInvitationBannerImplementation.A0B = false;
                            interfaceC88964Cw = promoteToModeratorInvitationBannerImplementation.A07;
                            str4 = "cm_channel_list_moderator_invite_banner";
                            interfaceC88964Cw.Br8(str4);
                            return;
                        }
                        return;
                    }
                    promoteToModeratorInvitationBannerImplementation.A0B = true;
                    promoteToModeratorInvitationBannerImplementation.A07.CrY("cm_channel_list_moderator_invite_banner", null, false);
                    c22724AqUA0a = AbstractC165627oS.A0a();
                    ThreadKey threadKey = promoteToModeratorInvitationBannerImplementation.A08.A01;
                    if (threadKey != null) {
                        long jA0w = threadKey.A0w();
                        if (Long.valueOf(jA0w) != null) {
                            communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, String.valueOf(jA0w), null, null, null, null, AbstractC165597oP.A00(569), "invite_to_be_moderator_rendered", "channel_list", null, null);
                            c22724AqUA0a.A02(communityMessagingLoggerModel);
                            return;
                        }
                    }
                    throw AnonymousClass001.A0O();
                }
                return;
            case 11:
                liveData = (LiveData) this.A00;
                liveData.removeObserver(this);
                return;
            case 12:
                Community community5 = (Community) obj;
                C24750yX.A0G(community5, 0);
                CommunityMessagingDisablingBannerImplementation communityMessagingDisablingBannerImplementation = (CommunityMessagingDisablingBannerImplementation) this.A00;
                communityMessagingDisablingBannerImplementation.A0D = community5.A0T;
                Long l2 = community5.A0P;
                if (community5.A0K != EnumC50832Ma.A03) {
                    interfaceC88964Cw = communityMessagingDisablingBannerImplementation.A08;
                    str4 = "cm_group_disabling_banner";
                    interfaceC88964Cw.Br8(str4);
                    return;
                }
                if (l2 != null) {
                    long jLongValue = l2.longValue();
                    String strA0y = jLongValue > C273418w.A00(communityMessagingDisablingBannerImplementation.A05) ? AbstractC22354AkF.A0y((C78543ks) C273418w.A0D(communityMessagingDisablingBannerImplementation.A07), C0RG.A07, jLongValue) : "";
                    communityMessagingDisablingBannerImplementation.A0C = strA0y;
                    communityMessagingDisablingBannerImplementation.A08.CrY("cm_group_disabling_banner", null, false);
                    c22724AqUA0a = AbstractC22357AkI.A0S(communityMessagingDisablingBannerImplementation.A06);
                    communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, communityMessagingDisablingBannerImplementation.A0B, communityMessagingDisablingBannerImplementation.A0D, null, null, "surface_impression", "cm_offboarding_channel_list_banner", null, "channel_list", null, null);
                }
                c22724AqUA0a.A02(communityMessagingLoggerModel);
                return;
            case 13:
                List listA0x2 = AbstractC22355AkG.A0x(obj);
                InsightsDashboardEntryPointItemSupplierImplementation insightsDashboardEntryPointItemSupplierImplementation = (InsightsDashboardEntryPointItemSupplierImplementation) this.A00;
                ThreadKey threadKey2 = insightsDashboardEntryPointItemSupplierImplementation.A08.A02;
                Long lA0j = threadKey2 != null ? AbstractC165617oR.A0j(threadKey2) : null;
                C273418w.A0G(insightsDashboardEntryPointItemSupplierImplementation.A05);
                if (lA0j == null) {
                    throw C18N.A0j();
                }
                long jLongValue2 = lA0j.longValue();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj3 : listA0x2) {
                    BQW bqw = (BQW) obj3;
                    if (bqw.A00 != 1 && bqw.A01 == jLongValue2) {
                        arrayListA0t2.add(obj3);
                    }
                }
                AtomicReference atomicReference = insightsDashboardEntryPointItemSupplierImplementation.A0A;
                int size = arrayListA0t2.size();
                C23919BQw c23919BQw = (C23919BQw) atomicReference.get();
                int i5 = c23919BQw != null ? c23919BQw.A01 : 0;
                C23919BQw c23919BQw2 = new C23919BQw();
                c23919BQw2.A00 = size;
                c23919BQw2.A01 = i5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (C1GT.A00(atomicReference, atomicReference.get(), c23919BQw2)) {
                    insightsDashboardEntryPointItemSupplierImplementation.A07.A00(AbstractC56223RyW.A00(21), "onSubscribe");
                    return;
                }
                return;
            case 14:
                B69.A05((B69) this.A00);
                return;
            case 15:
                U9T u9t = (U9T) obj;
                B69.A06((B69) A00(this, u9t), u9t);
                return;
            case 16:
                UserDataModel userDataModel = (UserDataModel) obj;
                C23112AxO c23112AxO = (C23112AxO) A00(this, userDataModel);
                C23112AxO.A01(c23112AxO, userDataModel);
                C23112AxO.A00(c23112AxO);
                return;
            case 17:
                SharedMediaDataModel sharedMediaDataModel = (SharedMediaDataModel) obj;
                C26196CYc c26196CYc = (C26196CYc) A00(this, sharedMediaDataModel);
                MediatorLiveData mediatorLiveData = c26196CYc.A03;
                ImmutableMap immutableMap = (ImmutableMap) mediatorLiveData.getValue();
                synchronized (c26196CYc) {
                    if (immutableMap == null) {
                        immutableMapM424of = ImmutableMap.m424of((Object) sharedMediaDataModel.A02, (Object) sharedMediaDataModel);
                    } else {
                        HashMap map = new HashMap(immutableMap);
                        map.put(sharedMediaDataModel.A02, sharedMediaDataModel);
                        immutableMapM424of = ImmutableMap.copyOf((Map) map);
                    }
                    mediatorLiveData.setValue(immutableMapM424of);
                }
                return;
            case 18:
                AbstractC26036CPf abstractC26036CPf = (AbstractC26036CPf) obj;
                CER cer = (CER) A00(this, abstractC26036CPf);
                if (abstractC26036CPf instanceof C4H) {
                    FbUserSession fbUserSession = cer.A02;
                    List list = ((C4H) abstractC26036CPf).A00;
                    MigColorScheme migColorScheme = cer.A07;
                    String str15 = cer.A09;
                    AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, str15);
                    C24370Beh c24370Beh = new C24370Beh();
                    c24370Beh.A00 = fbUserSession;
                    c24370Beh.A03 = list;
                    c24370Beh.A01 = migColorScheme;
                    c24370Beh.A02 = str15;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    LithoView lithoView3 = cer.A05;
                    if (lithoView3 != null) {
                        lithoView3.A10(c24370Beh);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                C03R c03r = (C03R) obj;
                if (c03r != null) {
                    B6A.A05((B6A) this.A00, (User) c03r.first);
                    return;
                }
                return;
            case 20:
                Capabilities capabilities = (Capabilities) obj;
                B6A b6a = (B6A) A00(this, capabilities);
                ImmutableList immutableList2 = B6A.A0Z;
                C273418w.A0G(b6a.A0P);
                b6a.A0D = capabilities;
                B6A.A03(b6a);
                return;
            case 21:
                if (AnonymousClass001.A1U(obj)) {
                    AbstractC22352AkD.A1T(this.A00);
                    return;
                }
                return;
            case 22:
                MemoryPresendViewerFragment.A0C((MemoryPresendViewerFragment) this.A00);
                return;
            case 23:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C23147Axz c23147Axz = (C23147Axz) A00(this, threadSummaryDataModel);
                c23147Axz.A00.removeObserver(this);
                ThreadSummary threadSummary = threadSummaryDataModel.A00;
                int iA07 = threadSummary != null ? (int) AbstractC93734aB.A07(threadSummary.A0F) : 0;
                Integer num = null;
                Integer num2 = (threadSummary == null || (heterogeneousMapB06 = threadSummary.B06()) == null || (ephemeralityTypeMetadata = (EphemeralityTypeMetadata) heterogeneousMapB06.A00(EphemeralityTypeMetadata.A01)) == null) ? null : ephemeralityTypeMetadata.A00;
                if (iA07 > 0) {
                    int iA00 = AbstractC113385To.A00(C0RG.A0C);
                    if (num2 == null || num2.intValue() != iA00) {
                        num2 = null;
                        num = num2;
                    } else {
                        C273418w.A0G(c23147Axz.A04);
                        if (!C113375Tn.A01(c23147Axz.A02)) {
                        }
                        num = num2;
                    }
                }
                new BTF(num, iA07, 7);
                C0WC c0wc = c23147Axz.A08;
                c0wc.getValue();
                c0wc.DG3(new BTF(num, iA07, 7));
                return;
            case 24:
                boolean zA1U = AnonymousClass001.A1U(obj);
                b63 = (B63) this.A00;
                b63.A09 = zA1U;
                c134896Ul = b63.A07;
                str = "messengerContactRowMenuHelper";
                if (c134896Ul != null) {
                    C28225DQx c28225DQx = new C28225DQx(b63, 1);
                    C0X0 c0x0 = b63.mFragmentManager;
                    c134896Ul.A04 = null;
                    c134896Ul.A03 = c28225DQx;
                    c134896Ul.A00 = c0x0;
                    c134896Ul.A05 = null;
                    LithoView lithoView4 = b63.A03;
                    if (lithoView4 == null) {
                        str = "lithoView";
                    } else {
                        FbUserSession fbUserSession2 = b63.A01;
                        if (fbUserSession2 == null) {
                            str = "fbUserSession";
                        } else {
                            C28260DSg c28260DSgA00 = C28260DSg.A00(b63, 18);
                            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b63.A0C);
                            ThreadKey threadKey3 = b63.A04;
                            if (threadKey3 == null) {
                                str = "threadKey";
                            } else {
                                InterfaceC875145m interfaceC875145m = b63.A02;
                                if (interfaceC875145m == null) {
                                    str = "contentViewManager";
                                } else {
                                    InterfaceC30070E7h interfaceC30070E7h = b63.A0G;
                                    List list2 = b63.A08;
                                    int i6 = b63.A00;
                                    boolean z = b63.A09;
                                    E9W e9w = b63.A0H;
                                    C134896Ul c134896Ul2 = b63.A07;
                                    if (c134896Ul2 != null) {
                                        C0X0 parentFragmentManager = b63.getParentFragmentManager();
                                        C45J c45j = b63.A0J;
                                        AbstractC89334Eq abstractC89334Eq = b63.A0B;
                                        EnumC28011By enumC28011By = EnumC28011By.A0S;
                                        InterfaceC30071E7i interfaceC30071E7i = b63.A0I;
                                        List listA1H = AbstractC16250gj.A1H(2132020423, 2132020422);
                                        C29Y c29y = C29X.A02;
                                        AbstractC22361AkM.A0y(3, interfaceC30070E7h, list2, migColorSchemeA0o);
                                        AbstractC165617oR.A1X(e9w, 9, c45j);
                                        C24863Bme c24863Bme = new C24863Bme();
                                        c24863Bme.A03 = fbUserSession2;
                                        c24863Bme.A0J = c28260DSgA00;
                                        c24863Bme.A09 = interfaceC30070E7h;
                                        c24863Bme.A0N = list2;
                                        c24863Bme.A0I = migColorSchemeA0o;
                                        c24863Bme.A0R = true;
                                        c24863Bme.A00 = i6;
                                        c24863Bme.A0U = z;
                                        c24863Bme.A0A = e9w;
                                        c24863Bme.A0H = c134896Ul2;
                                        c24863Bme.A0V = false;
                                        c24863Bme.A01 = parentFragmentManager;
                                        c24863Bme.A04 = interfaceC875145m;
                                        c24863Bme.A0E = threadKey3;
                                        c24863Bme.A0G = c45j;
                                        c24863Bme.A0P = listA1H;
                                        c24863Bme.A06 = null;
                                        c24863Bme.A0M = null;
                                        c24863Bme.A02 = abstractC89334Eq;
                                        c24863Bme.A0S = true;
                                        c24863Bme.A0D = enumC28011By;
                                        c24863Bme.A0T = false;
                                        c24863Bme.A0F = null;
                                        c24863Bme.A0W = true;
                                        c24863Bme.A08 = null;
                                        c24863Bme.A0K = null;
                                        c24863Bme.A0C = interfaceC30071E7i;
                                        c24863Bme.A0B = null;
                                        c24863Bme.A0X = false;
                                        c24863Bme.A0O = null;
                                        c24863Bme.A07 = null;
                                        c24863Bme.A0L = null;
                                        c24863Bme.A0Q = null;
                                        c24863Bme.A05 = c29y;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c25164BrV = c24863Bme;
                                        lithoView = lithoView4;
                                        lithoView.A11(c25164BrV);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 25:
                List listA0x3 = AbstractC22355AkG.A0x(obj);
                b63 = (B63) this.A00;
                b63.A08 = listA0x3;
                c134896Ul = b63.A07;
                str = "messengerContactRowMenuHelper";
                if (c134896Ul != null) {
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 26:
                List<Member> list3 = (List) obj;
                C24750yX.A0G(list3, 0);
                CXU cxu = (CXU) this.A00;
                ImmutableList.Builder builder = ImmutableList.builder();
                for (Member member : list3) {
                    C28908Dij c28908Dij = C28565Dct.A0B;
                    C1CP c1cpA0g = AbstractC22352AkD.A0g();
                    c1cpA0g.A04(String.valueOf(member.A00));
                    c1cpA0g.A0v = member.A03;
                    c1cpA0g.A1H = member.A04;
                    c1cpA0g.A0w = member.A02;
                    c1cpA0g.A1W = "user";
                    c1cpA0g.A0P = C1CR.A03;
                    c1cpA0g.A03(C0RG.A01);
                    c1cpA0g.A1q = member.A09;
                    c1cpA0g.A0h = new PicSquare(new PicSquareUrlWithSize(50, member.A05), null, null);
                    builder.add((Object) new C28565Dct(cxu.A02, member.A08 ? C2MG.A05 : C2MG.A04, new User(c1cpA0g), null, null, member.A04, null, 0L, false, member.A09, false));
                }
                AbstractC22357AkI.A0G(cxu.A01).A00((MutableLiveData) cxu.A06.getValue(), C1C4.A01(builder));
                return;
            case 27:
                CPI cpi2 = (CPI) obj;
                B54 b54 = (B54) A00(this, cpi2);
                if (b54.A08) {
                    if (cpi2 instanceof C0l) {
                        long j = ((C0l) cpi2).A00;
                        B54.A03(b54);
                        C122035or c122035or = (C122035or) C272118f.A01(98402);
                        String strValueOf = String.valueOf(j);
                        AbstractC10200Or.A09(b54.requireContext(), c122035or.A08(strValueOf, String.valueOf(-j), "redirect_after_omnipicker_public_chat_creation"));
                        AbstractC33252FmS.A00(b54.getParentFragmentManager(), null, C0RG.A0Y, null, null, strValueOf);
                        return;
                    }
                    if (!(cpi2 instanceof C0m)) {
                        if (!(cpi2 instanceof C25655C0k)) {
                            throw C18N.A16();
                        }
                        b54.A06 = Long.valueOf(((C25655C0k) cpi2).A00);
                        return;
                    }
                    B54.A03(b54);
                    Context contextRequireContext = b54.requireContext();
                    Resources resources = contextRequireContext.getResources();
                    AbstractC272018e.A05(68401);
                    C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(contextRequireContext, b54.A0A);
                    AbstractC22355AkG.A14(resources, c23061AwOA0U, 2132029522);
                    AbstractC22354AkF.A13(resources, c23061AwOA0U, 2132023214);
                    c23061AwOA0U.A0G(DD2.A00, resources.getString(2132029486));
                    AbstractC22355AkG.A17(c23061AwOA0U);
                    return;
                }
                return;
            case 28:
                BSf bSf = (BSf) obj;
                QrCodeBottomSheetFragment qrCodeBottomSheetFragment = (QrCodeBottomSheetFragment) A00(this, bSf);
                CHG chg = MigBottomSheetDialogFragment.A00;
                lithoViewA1d = qrCodeBottomSheetFragment.A1d();
                c25164BrV2 = new C25164BrV(qrCodeBottomSheetFragment.fbUserSession, new C22713AqE(qrCodeBottomSheetFragment, 7), new C28185DPj(qrCodeBottomSheetFragment), bSf, qrCodeBottomSheetFragment.A1U());
                lithoViewA1d.A10(c25164BrV2);
                return;
            case 29:
                BSf bSf2 = (BSf) obj;
                QrCodeFragment qrCodeFragment = (QrCodeFragment) A00(this, bSf2);
                LithoView lithoView5 = qrCodeFragment.A01;
                if (lithoView5 != null) {
                    FbUserSession fbUserSession3 = qrCodeFragment.A00;
                    if (fbUserSession3 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    c25164BrV = new C25164BrV(fbUserSession3, null, new C28186DPk(qrCodeFragment), bSf2, AbstractC22361AkM.A0V(qrCodeFragment));
                    lithoView = lithoView5;
                    lithoView.A11(c25164BrV);
                    return;
                }
                return;
            case 30:
                ThreadSummary threadSummaryA0j2 = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j2 != null) {
                    DaY daY = (DaY) this.A00;
                    daY.A01 = threadSummaryA0j2;
                    liveData = daY.A00;
                    if (liveData == null) {
                    }
                    liveData.removeObserver(this);
                    return;
                }
                return;
            case 31:
                BQJ bqj = (BQJ) obj;
                if (bqj == null || (lithoView2 = (c23327B3w = (C23327B3w) this.A00).A00) == null) {
                    return;
                }
                FbUserSession fbUserSession4 = c23327B3w.A02;
                MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(c23327B3w.A03);
                C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(c23327B3w, MinidumpReader.MODULE_FULL_SIZE);
                C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(c23327B3w, 109);
                C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(c23327B3w, 55);
                C22615AoZ c22615AoZA0w3 = AbstractC22352AkD.A0w(c23327B3w, 110);
                C22615AoZ c22615AoZA0w4 = AbstractC22352AkD.A0w(c23327B3w, 111);
                C18P.A1I(fbUserSession4, migColorSchemeA0o2);
                C24740Bkf c24740Bkf = new C24740Bkf();
                c24740Bkf.A00 = fbUserSession4;
                c24740Bkf.A02 = migColorSchemeA0o2;
                c24740Bkf.A01 = bqj;
                c24740Bkf.A07 = c22433AlXA0v;
                c24740Bkf.A05 = c22615AoZA0w;
                c24740Bkf.A03 = c22615AoZA0w2;
                c24740Bkf.A04 = c22615AoZA0w3;
                c24740Bkf.A06 = c22615AoZA0w4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoViewA1d = lithoView2;
                c25164BrV2 = c24740Bkf;
                lithoViewA1d.A10(c25164BrV2);
                return;
            case 32:
                BT6 bt6 = (BT6) obj;
                C24750yX.A0G(bt6, 0);
                B68 b68 = (B68) this.A00;
                ThreadKey threadKey4 = (ThreadKey) bt6.A01;
                Object obj4 = bt6.A02;
                List list4 = (List) bt6.A00;
                String str16 = threadKey4.A15() ? "Advanced_Crypto_One_To_One" : "All";
                Context contextRequireContext2 = b68.requireContext();
                C41681s6 c41681s6 = b68.A01;
                if (c41681s6 != null) {
                    C27465CvZ c27465CvZ = new C27465CvZ(b68);
                    AbstractC89334Eq abstractC89334Eq2 = b68.A0E;
                    C0X0 childFragmentManager = b68.getChildFragmentManager();
                    CZT czt = b68.A06;
                    if (czt == null) {
                        str2 = "logger";
                    } else {
                        CKB ckb = b68.A05;
                        if (ckb == null) {
                            str2 = "entryPoint";
                        } else {
                            FbUserSession fbUserSession5 = b68.A00;
                            if (fbUserSession5 == null) {
                                str2 = "fbUserSession";
                            } else {
                                C26730Cid c26730Cid = (C26730Cid) C1Y5.A00("com_facebook_messaging_sharedcontent_plugins_interfaces_tabcontent_SharedContentTabContentInterfaceSpec", str16, new Object[]{contextRequireContext2, c41681s6, list4, c27465CvZ, threadKey4, obj4, abstractC89334Eq2, childFragmentManager, czt, ckb, fbUserSession5, b68.mView});
                                CRW crw = new CRW();
                                crw.A00 = c26730Cid;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                b68.A07 = crw;
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                Iterator it2 = list4.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        EnumC25958CLe enumC25958CLe2 = (EnumC25958CLe) it2.next();
                                        int iBHg = crw.A00.A00.BHg(enumC25958CLe2.finderKey);
                                        EnumC34131dQ enumC34131dQ = enumC25958CLe2.iconName;
                                        MigColorScheme migColorScheme2 = b68.A0A;
                                        if (migColorScheme2 == null) {
                                            str2 = "colorScheme";
                                        } else {
                                            C24750yX.A0G(enumC34131dQ, 3);
                                            C26157CUn c26157CUn = new C26157CUn();
                                            c26157CUn.A03 = enumC25958CLe2;
                                            c26157CUn.A00 = iBHg;
                                            c26157CUn.A01 = enumC34131dQ;
                                            c26157CUn.A04 = migColorScheme2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            builder2.add((Object) c26157CUn);
                                        }
                                    } else {
                                        b68.A0C = C1C4.A01(builder2);
                                        if (b68.requireArguments().getBoolean("is_cutover_thread")) {
                                            InterfaceC30151EAl interfaceC30151EAl2 = b68.A08;
                                            if (interfaceC30151EAl2 != null) {
                                                interfaceC30151EAl2.Cr9(2132033079);
                                            }
                                        } else {
                                            B68.A07(b68, list4);
                                        }
                                        InterfaceC30151EAl interfaceC30151EAl3 = b68.A08;
                                        if (interfaceC30151EAl3 != null) {
                                            interfaceC30151EAl3.D4c(false);
                                        }
                                        C37628Hu1 c37628Hu1 = (C37628Hu1) AbstractC272018e.A05(115414);
                                        C41681s6 c41681s62 = b68.A01;
                                        if (c41681s62 != null) {
                                            DQV dqv = new DQV();
                                            dqv.A00 = c41681s62;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c37628Hu1.A00 = dqv;
                                            c37628Hu1.A06();
                                            c37628Hu1.A0J(b68.A0C);
                                            b68.A03 = AbstractC22357AkI.A0J(b68, R.id._name_removed__res_0x7f0b1474);
                                            b68.A02 = AbstractC22357AkI.A0J(b68, R.id._name_removed__res_0x7f0b1473);
                                            LMO lmo = new LMO(b68, 0);
                                            CustomViewPager customViewPager = (CustomViewPager) AbstractC22352AkD.A07(b68, R.id._name_removed__res_0x7f0b1475);
                                            b68.A0B = customViewPager;
                                            if (customViewPager != null) {
                                                customViewPager.A0T(c37628Hu1);
                                            }
                                            CustomViewPager customViewPager2 = b68.A0B;
                                            if (customViewPager2 != null) {
                                                customViewPager2.A0U(lmo);
                                            }
                                            CustomViewPager customViewPager3 = b68.A0B;
                                            if (customViewPager3 != null) {
                                                customViewPager3.A02 = false;
                                            }
                                            B68.A03(b68);
                                            CRW crw2 = b68.A07;
                                            str2 = "tabContentInterface";
                                            if (crw2 != null) {
                                                crw2.A00.A00.DDu(b68.getViewLifecycleOwner());
                                                C26157CUn c26157CUnA01 = B68.A01(b68);
                                                if (c26157CUnA01 == null || (enumC25958CLe = c26157CUnA01.A03) == null || (str3 = enumC25958CLe.finderKey) == null) {
                                                    return;
                                                }
                                                CRW crw3 = b68.A07;
                                                if (crw3 != null) {
                                                    crw3.A00.A00.D8A(str3, b68.requireArguments().getBoolean("is_cutover_thread"));
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                                str2 = "componentContext";
                            }
                        }
                    }
                    C24750yX.A0O(str2);
                } else {
                    str2 = "componentContext";
                    C24750yX.A0O(str2);
                }
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                liveData = ((SharedLinksTabContentImplementation) this.A00).A08.A02;
                liveData.removeObserver(this);
                return;
            case 34:
                UserDataModel userDataModel2 = (UserDataModel) obj;
                if (!"SUCCESS".equals(userDataModel2.A02) || (user = userDataModel2.A00) == null || (interfaceC30151EAl = (b64 = (B64) this.A00).A03) == null) {
                    return;
                }
                interfaceC30151EAl.CrA(AbstractC22356AkH.A0q(b64, user.A0a.firstName, 2132034394));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                List listA0x4 = AbstractC22355AkG.A0x(obj);
                C25716C6n c25716C6n = (C25716C6n) this.A00;
                c25716C6n.A0H = listA0x4.contains("username");
                c25716C6n.A1d();
                return;
            case 36:
                ContextualSuggestionModel contextualSuggestionModel = (ContextualSuggestionModel) obj;
                C24750yX.A0G(contextualSuggestionModel, 0);
                C27360CtO c27360CtO = (C27360CtO) this.A00;
                if (c27360CtO.A02 == null) {
                    str2 = "lithoView";
                } else {
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    C24750yX.A0F(immutableListM410of);
                    if (immutableListM410of.isEmpty()) {
                        c1gbA0P = AbstractC22352AkD.A0P();
                    } else {
                        C26775CjM c26775CjM = c27360CtO.A03;
                        if (c26775CjM == null) {
                            str2 = "dismissEventListener";
                        } else {
                            ImmutableList immutableListM413of = ImmutableList.m413of((Object) c26775CjM, (Object) immutableListM410of.get(0), (Object) immutableListM410of.get(1));
                            C24750yX.A0F(immutableListM413of);
                            C24750yX.A0G(immutableListM413of, 1);
                            C26085CRd c26085CRd = new C26085CRd();
                            ImmutableMap.Builder builder3 = new ImmutableMap.Builder();
                            C4GG c4ggA0e = C18N.A0e(immutableListM413of);
                            while (c4ggA0e.hasNext()) {
                                builder3.put(C26543CfR.class, c4ggA0e.next());
                            }
                            c26085CRd.A00 = builder3.build();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            FbUserSession fbUserSession6 = c27360CtO.A01;
                            str2 = "fbUserSession";
                            if (fbUserSession6 != null) {
                                long jA06 = AbstractC22355AkG.A06(fbUserSession6);
                                IMG img = new IMG();
                                img.A01 = fbUserSession6;
                                img.A03 = contextualSuggestionModel;
                                img.A02 = c26085CRd;
                                img.A00 = jA06;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c1gbA0P = img;
                            }
                        }
                    }
                    LithoView lithoView6 = c27360CtO.A02;
                    str2 = "lithoView";
                    if (lithoView6 != null) {
                        lithoView6.A10(c1gbA0P);
                        Observer observer = c27360CtO.A00;
                        if (observer == null) {
                            return;
                        }
                        LithoView lithoView7 = c27360CtO.A02;
                        if (lithoView7 != null) {
                            observer.onChanged(lithoView7);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            default:
                C61622qr c61622qr = (C61622qr) obj;
                if (c61622qr != null) {
                    C28418DaA c28418DaA = (C28418DaA) this.A00;
                    Context context = c28418DaA.A00;
                    if (!(context instanceof Activity) || (activity = (Activity) context) == null || (window = activity.getWindow()) == null) {
                        return;
                    }
                    Number number = (Number) c61622qr.A01;
                    if (number != null) {
                        int iIntValue = number.intValue();
                        Integer num3 = c28418DaA.A07;
                        if (num3 != null) {
                            iIntValue = num3.intValue();
                        }
                        C43411vV.A02(window, iIntValue);
                    }
                    Number number2 = (Number) c61622qr.A00;
                    if (number2 != null) {
                        int iIntValue2 = number2.intValue();
                        Integer num4 = c28418DaA.A07;
                        if (num4 != null) {
                            iIntValue2 = num4.intValue();
                        }
                        AbstractC43401vU.A03(window, iIntValue2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

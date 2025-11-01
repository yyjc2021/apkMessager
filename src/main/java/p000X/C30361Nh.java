package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.netchecker.NetChecker;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.attachments.OtherAttachmentData;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedReliabilityLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.creation.newgroupchat.model.CreatePublicChatParams;
import com.facebook.messaging.publicchats.creation.newgroupchat.model.CreatePublicChatResult;
import com.facebook.messaging.service.model.AddMembersResult;
import com.facebook.messaging.service.model.DeleteThreadParams;
import com.facebook.messaging.service.model.DeleteThreadsParams;
import com.facebook.messaging.service.model.EditDisplayNameParams;
import com.facebook.messaging.service.model.EditPasswordParams;
import com.facebook.messaging.service.model.EditPasswordResult;
import com.facebook.messaging.service.model.EditUsernameParams;
import com.facebook.messaging.service.model.FetchMessagesContextParams;
import com.facebook.messaging.service.model.FetchMessagesContextResult;
import com.facebook.messaging.service.model.FetchMoreMessagesParams;
import com.facebook.messaging.service.model.FetchMoreMessagesResult;
import com.facebook.messaging.service.model.FetchMoreRecentMessagesParams;
import com.facebook.messaging.service.model.FetchMoreRecentMessagesResult;
import com.facebook.messaging.service.model.FetchMoreThreadsParams;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadsParams;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.facebook.messaging.service.model.SendMessageByRecipientsParams;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummaryResult;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummarySaveParams;
import com.facebook.messaging.service.model.virtualfolders.FetchMoreVirtualFolderThreadsParams;
import com.facebook.messaging.service.model.virtualfolders.FetchVirtualFolderThreadsParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mqtt.service.ipc.IMqttXplatService;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.systrace.Systrace;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.TigonErrorException;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.google.common.base.Absent;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1Nh */
/* loaded from: classes2.dex */
public final class C30361Nh extends AbstractC89044Df implements CallerContextable {
    public static final String __redex_internal_original_name = "WebServiceHandler";
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C0M4 A0R;
    public C0M4 A0S;
    public C0M4 A0T;
    public InterfaceC12750aj A0U;

    public static OperationResult A00(CallerContext callerContext, EnumC28011By enumC28011By, FetchMoreVirtualFolderThreadsParams fetchMoreVirtualFolderThreadsParams, C34443GSd c34443GSd) {
        long j = fetchMoreVirtualFolderThreadsParams.A01;
        int i = fetchMoreVirtualFolderThreadsParams.A00;
        OperationResult operationResultA01 = OperationResult.A01(c34443GSd.A07(callerContext, new FetchMoreThreadsParams(EnumC28211Dd.A02, enumC28011By, EnumC28201Db.A02, null, EnumC57382hd.A0E, -1, i, j, -1L)));
        A07(operationResultA01);
        return operationResultA01;
    }

    public static OperationResult A01(C1NL c1nl, FetchMoreThreadsParams fetchMoreThreadsParams) {
        return OperationResult.A05(((C34443GSd) C1C7.A04(c1nl.A01, 100323)).A07(c1nl.A02, fetchMoreThreadsParams));
    }

    private C863740i A02(FbUserSession fbUserSession) {
        C863740i c863740i = new C863740i();
        c863740i.A00(((C54492bp) this.A0K.get()).A00(fbUserSession));
        return c863740i;
    }

    public static final C30361Nh A03(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C30361Nh c30361Nh = new C30361Nh((InterfaceC36387HQm) C1C7.A04(fbUserSession, 98369));
        c30361Nh.A02 = new C271918d(100912);
        c30361Nh.A03 = new C271818c(65736);
        c30361Nh.A0F = new C271818c(66918);
        c30361Nh.A0D = new C271918d(100874);
        c30361Nh.A0J = new C271918d(100840);
        c30361Nh.A0B = new C271918d(100843);
        c30361Nh.A0A = new C271918d(100841);
        c30361Nh.A0M = new C271918d(100871);
        c30361Nh.A0N = new C271918d(100903);
        c30361Nh.A0P = new C271918d(100867);
        c30361Nh.A0Q = new C271918d(100873);
        c30361Nh.A0E = new C271918d(FbInjector.A00(), 66964);
        c30361Nh.A0O = new C271918d(100875);
        c30361Nh.A0R = new C271918d(100876);
        c30361Nh.A01 = new C271918d(100870);
        c30361Nh.A0I = new C271918d(100869);
        c30361Nh.A0G = new C271918d(FbInjector.A00(), 98764);
        c30361Nh.A0C = new C271918d(FbInjector.A00(), 148418);
        c30361Nh.A0L = new C271818c(100398);
        c30361Nh.A0T = new C271818c(100207);
        c30361Nh.A04 = new C271918d(FbInjector.A00(), 100443);
        c30361Nh.A08 = new C271918d(FbInjector.A00(), 100911);
        c30361Nh.A0K = new C271818c(66076);
        c30361Nh.A07 = new C271818c(99900);
        c30361Nh.A0S = new C271918d(FbInjector.A00(), 98725);
        c30361Nh.A0H = new C271818c(131141);
        c30361Nh.A05 = new C271918d(FbInjector.A00(), 98798);
        c30361Nh.A06 = new C271918d(FbInjector.A00(), 98724);
        c30361Nh.A09 = new C271918d(FbInjector.A00(), 98742);
        c30361Nh.A00 = fbUserSession;
        c30361Nh.A0U = new C62302s0(c30361Nh, 24);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c30361Nh;
    }

    public static C34443GSd A04(C1NL c1nl) {
        return (C34443GSd) C1C7.A04(c1nl.A01, 100323);
    }

    public static void A05() {
        ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595213011192474L);
    }

    public static void A06(C1NL c1nl, C5RA c5ra, C0M4 c0m4, C30361Nh c30361Nh, Object obj) {
        c5ra.A00((InterfaceC93664a3) c0m4.get(), c30361Nh.A02(c1nl.A01), obj);
    }

    public static void A07(OperationResult operationResult) {
        Bundle bundle = operationResult.resultDataBundle;
        if (bundle != null) {
            bundle.putString(Property.SYMBOL_Z_ORDER_SOURCE, "web");
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A09(C4G0 c4g0, C1NL c1nl) {
        return OperationResult.A05(((C5RA) this.A03.get()).A00((InterfaceC93664a3) this.A01.get(), A02(c1nl.A01), c1nl.A00.getParcelable("addAdminsToGroupParams")));
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0A(C4G0 c4g0, C1NL c1nl) throws TigonErrorException {
        Parcelable parcelable = c1nl.A00.getParcelable("addMembersParams");
        if (this.A0H.get() == C02P.A0Q) {
            C69933Ig c69933Ig = (C69933Ig) this.A02.get();
            if (c69933Ig.A06.A00(c69933Ig.A05, parcelable) != null) {
                return OperationResult.A05(new AddMembersResult(c69933Ig.A01, c69933Ig.A00));
            }
        }
        C69933Ig c69933Ig2 = (C69933Ig) this.A02.get();
        C863740i c863740iA02 = A02(c1nl.A01);
        CallerContext callerContextA06 = CallerContext.A06(getClass());
        int i = 0;
        do {
            try {
                C43O c43o = new C43O(c69933Ig2.A03.A00);
                c43o.A02(new C43S(TriState.UNSET, c69933Ig2.A07, parcelable, null, "add-members"));
                c43o.A00(callerContextA06, c863740iA02, "addMembers");
                ImmutableCollection immutableCollection = (ImmutableCollection) c43o.A06.get("add-members");
                ImmutableList immutableListM410of = ImmutableList.m410of();
                if (immutableCollection != null) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG it = immutableCollection.iterator();
                    while (it.hasNext()) {
                        builder.add((Object) new UserFbidIdentifier(AnonymousClass001.A0h(it)));
                    }
                    immutableListM410of = builder.build();
                }
                return OperationResult.A05(new AddMembersResult(immutableListM410of, i));
            } catch (TigonErrorException e) {
                if (!c69933Ig2.A02.A0R() || i == 2) {
                    throw e;
                }
                i++;
            }
        } while (i < 3);
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b7 A[PHI: r6 r7
      0x01b7: PHI (r6v3 java.lang.String) = (r6v2 java.lang.String), (r6v8 java.lang.String) binds: [B:108:0x01b4, B:96:0x0165] A[DONT_GENERATE, DONT_INLINE]
      0x01b7: PHI (r7v3 X.HT4) = (r7v2 X.HT4), (r7v7 X.HT4) binds: [B:108:0x01b4, B:96:0x0165] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01bb A[PHI: r5 r6 r7
      0x01bb: PHI (r5v4 java.lang.Integer) = (r5v3 java.lang.Integer), (r5v7 java.lang.Integer) binds: [B:111:0x01b8, B:99:0x017e] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r6v4 java.lang.String) = (r6v3 java.lang.String), (r6v7 java.lang.String) binds: [B:111:0x01b8, B:99:0x017e] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r7v4 X.HT4) = (r7v3 X.HT4), (r7v6 X.HT4) binds: [B:111:0x01b8, B:99:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0167  */
    @Override // p000X.AbstractC89044Df
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0B(C4G0 c4g0, C1NL c1nl) {
        HT4 ht4A0J;
        String strA0t;
        Integer numValueOf;
        String strA0t2;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        TreeJNI treeJNIA0L;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        CommunityMessagingThreadSummarySaveParams communityMessagingThreadSummarySaveParams = (CommunityMessagingThreadSummarySaveParams) c1nl.A00.getParcelable("CommunityMessagingThreadSummarySaveParams");
        Preconditions.checkNotNull(communityMessagingThreadSummarySaveParams);
        this.A06.get();
        FbUserSession fbUserSession = c1nl.A01;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, communityMessagingThreadSummarySaveParams);
        C58472je c58472je = new C58472je(MinidumpReader.MODULE_FULL_SIZE);
        c58472je.A0A("name", communityMessagingThreadSummarySaveParams.A0D);
        c58472je.A0A("description", communityMessagingThreadSummarySaveParams.A0A);
        c58472je.A0A("thread_image_emoji", communityMessagingThreadSummarySaveParams.A0B);
        c58472je.A0B("thread_image_gradient", communityMessagingThreadSummarySaveParams.A04);
        MessengerApprovalMode messengerApprovalModeA00 = communityMessagingThreadSummarySaveParams.A00();
        String strA0j = null;
        c58472je.A0A("approval_mode", messengerApprovalModeA00 != null ? messengerApprovalModeA00.name() : null);
        MessengerJoinRequestApprovalSetting messengerJoinRequestApprovalSettingA01 = communityMessagingThreadSummarySaveParams.A01();
        c58472je.A0A(AbstractC50862Ofx.A00(93), messengerJoinRequestApprovalSettingA01 != null ? messengerJoinRequestApprovalSettingA01.name() : null);
        EZI ezi = new EZI(6);
        ezi.A0A("fb_group_id", communityMessagingThreadSummarySaveParams.A0C);
        ezi.A0B("participants", AnonymousClass001.A0t());
        ezi.A06(c58472je, "thread_settings");
        ezi.A0A("entry_point", communityMessagingThreadSummarySaveParams.A09);
        Long l = communityMessagingThreadSummarySaveParams.A07;
        ezi.A0A(AbstractC22351AkC.A00(462), l != null ? l.toString() : null);
        CommunityChannelPrivacyType communityChannelPrivacyType = communityMessagingThreadSummarySaveParams.A00;
        switch (communityChannelPrivacyType == null ? -1 : communityChannelPrivacyType.ordinal()) {
            case -1:
            case 0:
                break;
            case 1:
                ezi.A0A("channel_type", "ADMIN_AND_MODS_ONLY");
                break;
            case 2:
                ezi.A0A("channel_type", "ADMIN_AND_MODS_ONLY");
                break;
            case 3:
                ezi.A0A("channel_type", "SUPPORTERS_ONLY");
                break;
            case 4:
                ezi.A0A("channel_type", "PRIVATE");
                break;
            case 5:
                ezi.A0A("channel_type", "BROADCAST");
                break;
            case 6:
                ezi.A0A("channel_type", "ANNOUNCEMENT");
                break;
            default:
                throw C18N.A16();
        }
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A01(ezi, "input");
        C84803wu c84803wu = new C84803wu(C668831e.class, "GroupsChatsCreateMutation", null, "input", "fbandroid", 216805785, 192, 3699607011L, 3699607011L, false, zA0Q);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        C99824lL c99824lL = new C99824lL(c84803wu);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        c99824lL.A07 = new C53582a8(347118707389453L);
        HT4 ht4 = (HT4) ((AbstractC1519679d) c1obA02.A05(c99824lL, C1081055s.A01).get()).A03;
        if (ht4 != null) {
            ht4A0J = C18N.A0J(ht4, C668731d.class, -1947790204, -1318975122);
            if (ht4A0J != null && (ht4A0J4 = C18N.A0J(ht4A0J, C668631c.class, -874443254, 1020952576)) != null && (ht4A0J5 = C18N.A0J(ht4A0J4, C668531b.class, -1184643414, 1577723723)) != null) {
                strA0t = ht4A0J5.A0t(1930607596);
            }
            treeJNIA0L = ht4A0J.A0L(96784904, C668431a.class, 1977956608);
            if (treeJNIA0L != null) {
                numValueOf = null;
                if (ht4A0J == null) {
                    strA0t2 = null;
                    if (ht4A0J != null) {
                        ht4A0J2 = C18N.A0J(ht4A0J, C668431a.class, 96784904, 1977956608);
                        if (ht4A0J2 != null) {
                            strA0j = ht4A0J2.A0j();
                        }
                    }
                }
                CommunityMessagingThreadSummaryResult communityMessagingThreadSummaryResult = new CommunityMessagingThreadSummaryResult();
                communityMessagingThreadSummaryResult.A01 = numValueOf;
                communityMessagingThreadSummaryResult.A02 = strA0j;
                communityMessagingThreadSummaryResult.A03 = strA0t2;
                communityMessagingThreadSummaryResult.A00 = null;
                communityMessagingThreadSummaryResult.A04 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                OperationResult operationResultA05 = OperationResult.A05(communityMessagingThreadSummaryResult);
                A07(operationResultA05);
                return operationResultA05;
            }
            numValueOf = Integer.valueOf(treeJNIA0L.getIntValue(3059181));
            ht4A0J3 = C18N.A0J(ht4A0J, C668431a.class, 96784904, 1977956608);
            if (ht4A0J3 == null) {
                strA0t2 = ht4A0J3.A0t(-1857640538);
            }
            ht4A0J2 = C18N.A0J(ht4A0J, C668431a.class, 96784904, 1977956608);
            if (ht4A0J2 != null) {
            }
            CommunityMessagingThreadSummaryResult communityMessagingThreadSummaryResult2 = new CommunityMessagingThreadSummaryResult();
            communityMessagingThreadSummaryResult2.A01 = numValueOf;
            communityMessagingThreadSummaryResult2.A02 = strA0j;
            communityMessagingThreadSummaryResult2.A03 = strA0t2;
            communityMessagingThreadSummaryResult2.A00 = null;
            communityMessagingThreadSummaryResult2.A04 = strA0t;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            OperationResult operationResultA052 = OperationResult.A05(communityMessagingThreadSummaryResult2);
            A07(operationResultA052);
            return operationResultA052;
        }
        ht4A0J = null;
        strA0t = null;
        if (ht4A0J != null) {
            treeJNIA0L = ht4A0J.A0L(96784904, C668431a.class, 1977956608);
            if (treeJNIA0L != null) {
            }
            ht4A0J3 = C18N.A0J(ht4A0J, C668431a.class, 96784904, 1977956608);
            if (ht4A0J3 == null) {
            }
            ht4A0J2 = C18N.A0J(ht4A0J, C668431a.class, 96784904, 1977956608);
            if (ht4A0J2 != null) {
            }
        }
        CommunityMessagingThreadSummaryResult communityMessagingThreadSummaryResult22 = new CommunityMessagingThreadSummaryResult();
        communityMessagingThreadSummaryResult22.A01 = numValueOf;
        communityMessagingThreadSummaryResult22.A02 = strA0j;
        communityMessagingThreadSummaryResult22.A03 = strA0t2;
        communityMessagingThreadSummaryResult22.A00 = null;
        communityMessagingThreadSummaryResult22.A04 = strA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        OperationResult operationResultA0522 = OperationResult.A05(communityMessagingThreadSummaryResult22);
        A07(operationResultA0522);
        return operationResultA0522;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0C(C4G0 c4g0, C1NL c1nl) throws Exception {
        String strA00;
        CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) c1nl.A00.getParcelable("CreateCustomizableGroupParams");
        C0M4 c0m4 = this.A08;
        C3LB c3lb = (C3LB) c0m4.get();
        FbUserSession fbUserSession = c1nl.A01;
        Object objA00 = c3lb.A0E.A00(c3lb.A0D, createCustomizableGroupParams);
        if (objA00 == null) {
            C3LB c3lb2 = (C3LB) c0m4.get();
            long jA00 = AbstractC09130Jc.A00();
            C0M4 c0m42 = c3lb2.A0A;
            C3LX c3lx = (C3LX) c0m42.get();
            FbNetworkManager fbNetworkManager = c3lb2.A01;
            boolean zA0R = fbNetworkManager.A0R();
            Integer num = C0RG.A01;
            c3lx.A03(createCustomizableGroupParams, num, zA0R);
            C0M4 c0m43 = c3lb2.A09;
            CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger = (CreateGroupAggregatedLatencyLogger) c0m43.get();
            long j = createCustomizableGroupParams.A00;
            createGroupAggregatedLatencyLogger.A01(fbUserSession, j);
            C0M4 c0m44 = c3lb2.A02;
            ((CreateGroupAggregatedReliabilityLogger) c0m44.get()).A02(fbUserSession, num, j);
            C0M4 c0m45 = c3lb2.A03;
            long jA0D = C18P.A0D(c0m45);
            boolean zA0R2 = fbNetworkManager.A0R();
            try {
                if (Platform.stringIsNullOrEmpty(createCustomizableGroupParams.A0C) || !createCustomizableGroupParams.A0M) {
                    C32740Fac c32740Fac = (C32740Fac) c3lb2.A05.get();
                    C24750yX.A0G(fbUserSession, 0);
                    EZI ezi = new EZI(38);
                    ezi.A0A("actor_id", (String) AbstractC272018e.A08(null, c32740Fac.A02.A00.A00, 66270));
                    ImmutableList immutableListA05 = createCustomizableGroupParams.A05();
                    C24750yX.A0C(immutableListA05);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    ImmutableList.Builder builder = ImmutableList.builder();
                    String str = (String) AbstractC272018e.A08(null, c32740Fac.A02.A00.A00, 66270);
                    hashSetA0x.add(str);
                    C58472je c58472je = new C58472je(78);
                    c58472je.A0A("fbid", str);
                    builder.add((Object) c58472je);
                    ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA05);
                    Iterator<E> it = immutableListA05.iterator();
                    while (it.hasNext()) {
                        arrayListA1S.add(C18N.A0Z(it).A17);
                    }
                    List listA0q = AbstractC12100Xa.A0q(arrayListA1S, hashSetA0x);
                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0q);
                    Iterator it2 = listA0q.iterator();
                    while (it2.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it2);
                        C58472je c58472je2 = new C58472je(78);
                        c58472je2.A0A("fbid", strA0h);
                        arrayListA1S2.add(c58472je2);
                    }
                    builder.addAll(arrayListA1S2);
                    ezi.A0B("participants", C1C4.A01(builder));
                    C58472je c58472je3 = new C58472je(MinidumpReader.MODULE_FULL_SIZE);
                    String str2 = createCustomizableGroupParams.A0E;
                    if (str2 != null && str2.length() != 0) {
                        c58472je3.A0A("name", str2);
                    }
                    String str3 = createCustomizableGroupParams.A0D;
                    if (str3 != null && str3.length() != 0) {
                        c58472je3.A0A("description", str3);
                    }
                    TriState triStateA03 = createCustomizableGroupParams.A03();
                    if (triStateA03.isSet()) {
                        c58472je3.A0A("approval_mode", triStateA03.asBoolean() ? "APPROVALS" : "OPEN");
                    }
                    TriState triStateA01 = createCustomizableGroupParams.A01();
                    if (triStateA01.isSet()) {
                        c58472je3.A0A("joinable_mode", triStateA01.asBoolean() ? "JOINABLE" : "PRIVATE");
                    }
                    TriState triStateA00 = createCustomizableGroupParams.A00();
                    if (triStateA00.isSet()) {
                        c58472je3.A0A("discoverable_mode", triStateA00.asBoolean() ? "DISCOVERABLE" : "HIDDEN");
                    }
                    TriState triStateA02 = createCustomizableGroupParams.A02();
                    if (triStateA02.isSet()) {
                        c58472je3.A0A(AbstractC76793hO.A00(235), triStateA02.asBoolean() ? "VIDEO_ROOM" : "NON_VIDEO_ROOM");
                    }
                    MediaResource mediaResource = createCustomizableGroupParams.A08;
                    if (mediaResource != null) {
                        ListenableFuture listenableFutureSubmit = MoreExecutors.listeningDecorator((ExecutorService) C273418w.A0D(c32740Fac.A03)).submit(new LA0(2, fbUserSession, c32740Fac, mediaResource));
                        C24750yX.A0C(listenableFutureSubmit);
                        try {
                            C53928Qj7 c53928Qj7 = (C53928Qj7) listenableFutureSubmit.get();
                            if (c53928Qj7 != null) {
                                c58472je3.A0A("thread_image_file_handle", c53928Qj7.A05);
                            }
                        } catch (InterruptedException | ExecutionException e) {
                            C18960nH.A0S("CreateGroupGraphQLMutator", e, "Unable to upload messenger thread photo.");
                        }
                    }
                    ezi.A06(c58472je3, "thread_settings");
                    ezi.A0A("fb_group_id", createCustomizableGroupParams.A0C);
                    ezi.A0A("thread_suggestion_source", createCustomizableGroupParams.A0G);
                    ezi.A0A("thread_suggestion_source_name", createCustomizableGroupParams.A0I);
                    ezi.A0A("thread_suggestion_source_ent_id", createCustomizableGroupParams.A0H);
                    ImmutableList immutableListA04 = createCustomizableGroupParams.A04();
                    C24750yX.A0C(immutableListA04);
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    ArrayList arrayListA1S3 = AnonymousClass177.A1S(immutableListA04);
                    Iterator<E> it3 = immutableListA04.iterator();
                    while (it3.hasNext()) {
                        User userA0Z = C18N.A0Z(it3);
                        C58472je c58472je4 = new C58472je(12);
                        c58472je4.A0A("fbid", userA0Z.A0n.f3830id);
                        arrayListA1S3.add(c58472je4);
                    }
                    builder2.addAll(arrayListA1S3);
                    ezi.A0B("room_co_creators", C1C4.A01(builder2));
                    ezi.A07(AbstractC76793hO.A00(97), Boolean.valueOf(createCustomizableGroupParams.A0N));
                    ezi.A07("return_blocked_participants", true);
                    ezi.A0A(AbstractC93724aA.A00(299), String.valueOf(jA00));
                    long j2 = createCustomizableGroupParams.A00;
                    if (j2 != 0) {
                        ezi.A0A("offline_threading_id", String.valueOf(j2));
                    }
                    String str4 = createCustomizableGroupParams.A0B;
                    if (str4 != null && str4.length() != 0) {
                        ezi.A0A("entry_point", str4);
                    }
                    C30646EZg c30646EZg = new C30646EZg();
                    ((C34443GSd) C1C7.A01(null, c32740Fac.A02.A00.A00, fbUserSession, 100323)).A0C(c30646EZg, ImmutableList.m410of(), true, false, 20);
                    c30646EZg.A02(ezi, "input");
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    C99824lL c99824lL = new C99824lL(c30646EZg);
                    c99824lL.A07 = new C53582a8(303646520704038L);
                    Object obj = ((AbstractC1519679d) c1obA02.A05(c99824lL, C1081055s.A01).get()).A03;
                    if (obj != null) {
                        C58462jc c58462jcA0K = C18N.A0K((C58462jc) obj, -1956999195, -1079237672);
                        ImmutableList immutableListA1K = c58462jcA0K.A1K(-544080109, 793310818);
                        if (C0DB.A00(immutableListA1K)) {
                            ImmutableList.Builder builder3 = ImmutableList.builder();
                            C4GG it4 = immutableListA1K.iterator();
                            while (it4.hasNext()) {
                                builder3.add((Object) ((C48332Ba) C1C7.A01(null, c3lb2.A0C, fbUserSession, 65744)).A00(C18N.A0a(((C58462jc) it4.next()).A0m())));
                            }
                            ImmutableList immutableListBuild = builder3.build();
                            C24750yX.A0G(immutableListBuild, 1);
                            FQG fqg = new FQG("[1545041] Create group cant message users exception");
                            fqg.cannotMessageUsers = immutableListBuild;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            throw fqg;
                        }
                        C58462jc c58462jcA0K2 = C18N.A0K(c58462jcA0K, -874443254, 1517090099);
                        if (c58462jcA0K2 != null) {
                            User user = (User) AbstractC272018e.A08(null, c3lb2.A0C, 69404);
                            C0M4 c0m46 = c3lb2.A07;
                            objA00 = ((GT3) c0m46.get()).A0C(fbUserSession, c58462jcA0K2, ((GT3) c0m46.get()).A09(c58462jcA0K2, user), user);
                            ((CreateGroupAggregatedReliabilityLogger) c0m44.get()).A03(fbUserSession, num, j);
                            ((CreateGroupAggregatedLatencyLogger) c0m43.get()).A02(fbUserSession, j);
                            ((C3LX) c0m42.get()).A01(createCustomizableGroupParams, null, null, num, 0, C18P.A0D(c0m45) - jA0D, zA0R2);
                        }
                    }
                }
                throw new FQO(createCustomizableGroupParams, null, "ThreadInfo was null");
            } catch (Exception e2) {
                ((CreateGroupAggregatedReliabilityLogger) c0m44.get()).A00(fbUserSession, C3LB.A00(e2), j);
                ((GQB) c3lb2.A08.get()).A01(e2, String.valueOf(j), "", C3LB.A00(e2), jA00, false);
                C3LX c3lx2 = (C3LX) c0m42.get();
                long jA0D2 = C18P.A0D(c0m45) - jA0D;
                String strValueOf = String.valueOf(createCustomizableGroupParams.A00);
                String strValueOf2 = String.valueOf(jA0D2);
                String string = e2.getClass().toString();
                String message = e2.getMessage();
                String strA002 = C3LX.A00(c3lx2);
                String strValueOf3 = String.valueOf(zA0R2);
                String strA003 = C3DY.A00(num);
                NetChecker netChecker = c3lx2.A01;
                HashMap mapA00 = C82863sq.A00("offline_threading_id", strValueOf, "send_time_delta", strValueOf2, "error_class", string, "error_message", message, "current_time", strA002, "network_connected", strValueOf3, "network_channel", strA003, "netcheck_state", String.valueOf(netChecker.A0C), "last_netcheck_time", String.valueOf(netChecker.A0B));
                C02Q c02q = c3lx2.A02.A01;
                C02Q c02q2 = C02Q.PUBLIC;
                String strA004 = AnonymousClass000.A00(10);
                if (c02q == c02q2) {
                    if (e2.getCause() instanceof NullPointerException) {
                        strA00 = AbstractC059703u.A00(e2.getCause());
                    }
                    c3lx2.A00.A06("create_group_request", "failed", null, null, null, mapA00);
                    throw e2;
                }
                strA00 = AbstractC059703u.A00(e2);
                mapA00.put(strA004, strA00);
                c3lx2.A00.A06("create_group_request", "failed", null, null, null, mapA00);
                throw e2;
            }
        }
        CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger2 = (CreateGroupAggregatedLatencyLogger) this.A07.get();
        long j3 = createCustomizableGroupParams.A00;
        C24750yX.A0G(fbUserSession, 0);
        createGroupAggregatedLatencyLogger2.A03.A03(FL8.A0A, AbstractC34250GEt.A00(String.valueOf(j3)));
        return OperationResult.A05(objA00);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0D(C4G0 c4g0, C1NL c1nl) throws C682639h {
        throw new C682639h(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0E(C4G0 c4g0, C1NL c1nl) throws C682639h {
        throw new C682639h(c1nl);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // p000X.AbstractC89044Df
    public OperationResult A0F(C4G0 c4g0, C1NL c1nl) {
        HT4 ht4A0J;
        int i;
        String strA0t;
        HT4 ht4A0J2;
        String strA0t2;
        C69533Gf c69533Gf;
        Class cls;
        int i2;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        String strA0t3;
        HT4 ht4A0J5;
        CreatePublicChatParams createPublicChatParams = (CreatePublicChatParams) c1nl.A00.getParcelable("CreatePublicChatParams");
        Preconditions.checkNotNull(createPublicChatParams);
        C32694FXg c32694FXg = (C32694FXg) this.A09.get();
        FbUserSession fbUserSession = c1nl.A01;
        ?? A0Q = C24750yX.A0Q(0, fbUserSession, createPublicChatParams);
        if (createPublicChatParams.A07) {
            EZI ezi = new EZI(34);
            ezi.A0A("thread_name", createPublicChatParams.A05);
            ezi.A0B("recipients", createPublicChatParams.A00);
            ezi.A0A("entry_point", createPublicChatParams.A02);
            ezi.A0A("offline_threading_id", createPublicChatParams.A03);
            ezi.A07("should_pin_to_featured_card", Boolean.valueOf(createPublicChatParams.A08));
            ezi.A07("should_pin_to_msgr_inbox", Boolean.valueOf(createPublicChatParams.A09));
            String str = createPublicChatParams.A04;
            if (str != null) {
                ImmutableList immutableList = createPublicChatParams.A01;
                if (immutableList.size() > A0Q) {
                    ezi.A0A("image_emoji", str);
                    ezi.A0B("image_gradient", immutableList);
                }
            }
            ht4A0J = null;
            GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
            graphQlQueryParamSet.A01(ezi, "input");
            i = 0;
            ListenableFuture listenableFutureA05 = C1O9.A02(fbUserSession).A05(AbstractC62142rk.A00(graphQlQueryParamSet, new C84803wu(AnonymousClass323.class, "CreatePublicBroadcastChatMutation", null, "input", "fbandroid", -1391869295, 384, 2599343441L, 2599343441L, false, A0Q)), C1081055s.A01);
            C179708cY c179708cY = (C179708cY) C273418w.A0D(c32694FXg.A02);
            if (C179708cY.A00(c179708cY).isMarkerOn(946999519)) {
                C179708cY.A00(c179708cY).markerPoint(946999519, "channel_create_mutation_start");
            }
            HT4 ht4 = (HT4) ((AbstractC1519679d) listenableFutureA05.get()).A03;
            strA0t = null;
            if (ht4 != null && (ht4A0J5 = C18N.A0J(ht4, AnonymousClass322.class, -949677121, 1527132108)) != null) {
                ht4A0J = C18N.A0J(ht4A0J5, AnonymousClass321.class, -874443254, 58787940);
            }
            C179708cY c179708cY2 = (C179708cY) C273418w.A0D(c32694FXg.A02);
            if (C179708cY.A00(c179708cY2).isMarkerOn(946999519)) {
                C179708cY.A00(c179708cY2).markerPoint(946999519, "channel_create_mutation_end");
            }
            if (ht4A0J == null || (ht4A0J4 = C18N.A0J(ht4A0J, AnonymousClass320.class, -1184643414, -300301469)) == null || (strA0t3 = ht4A0J4.A0t(1930607596)) == null) {
                throw AnonymousClass001.A0P("received threadid must not be null!");
            }
            c69533Gf = new C69533Gf();
            c69533Gf.A00 = strA0t3;
            cls = C670731z.class;
            i2 = -1035625779;
        } else {
            EZI ezi2 = new EZI(35);
            ezi2.A0A("thread_name", createPublicChatParams.A05);
            ezi2.A0B("recipients", createPublicChatParams.A00);
            ezi2.A0A("entry_point", createPublicChatParams.A02);
            ezi2.A0A("offline_threading_id", createPublicChatParams.A03);
            ezi2.A07("is_admin_approval_enabled", Boolean.valueOf(createPublicChatParams.A06));
            String str2 = createPublicChatParams.A04;
            if (str2 != null) {
                ImmutableList immutableList2 = createPublicChatParams.A01;
                if (immutableList2.size() > A0Q) {
                    ezi2.A0A("image_emoji", str2);
                    ezi2.A0B("image_gradient", immutableList2);
                }
            }
            ht4A0J = null;
            GraphQlQueryParamSet graphQlQueryParamSet2 = new GraphQlQueryParamSet();
            graphQlQueryParamSet2.A01(ezi2, "input");
            i = 0;
            ListenableFuture listenableFutureA052 = C1O9.A02(fbUserSession).A05(AbstractC62142rk.A00(graphQlQueryParamSet2, new C84803wu(AnonymousClass328.class, "CreatePublicChatMutation", null, "input", "fbandroid", 327498188, 384, 1006786834L, 1006786834L, false, A0Q)), C1081055s.A01);
            C179708cY c179708cY3 = (C179708cY) C273418w.A0D(c32694FXg.A02);
            if (C179708cY.A00(c179708cY3).isMarkerOn(946999519)) {
                C179708cY.A00(c179708cY3).markerPoint(946999519, "channel_create_mutation_start");
            }
            HT4 ht42 = (HT4) ((AbstractC1519679d) listenableFutureA052.get()).A03;
            strA0t = null;
            if (ht42 != null && (ht4A0J3 = C18N.A0J(ht42, AnonymousClass327.class, 2123856203, -1557066151)) != null) {
                ht4A0J = C18N.A0J(ht4A0J3, AnonymousClass326.class, -874443254, 598862186);
            }
            C179708cY c179708cY4 = (C179708cY) C273418w.A0D(c32694FXg.A02);
            if (C179708cY.A00(c179708cY4).isMarkerOn(946999519)) {
                C179708cY.A00(c179708cY4).markerPoint(946999519, "channel_create_mutation_end");
            }
            if (ht4A0J == null || (ht4A0J2 = C18N.A0J(ht4A0J, AnonymousClass325.class, -1184643414, 1123618822)) == null || (strA0t2 = ht4A0J2.A0t(1930607596)) == null) {
                throw AnonymousClass001.A0P("received threadid must not be null!");
            }
            c69533Gf = new C69533Gf();
            c69533Gf.A00 = strA0t2;
            cls = AnonymousClass324.class;
            i2 = 1463627671;
        }
        HT4 ht4A0J6 = C18N.A0J(ht4A0J, cls, 380434302, i2);
        if (ht4A0J6 != null) {
            strA0t = ht4A0J6.A0t(3321850);
        }
        CreatePublicChatResult createPublicChatResult = new CreatePublicChatResult();
        createPublicChatResult.A00 = strA0t;
        createPublicChatResult.A01 = c69533Gf.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = i;
        OperationResult operationResultA05 = OperationResult.A05(createPublicChatResult);
        A07(operationResultA05);
        return operationResultA05;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0G(C4G0 c4g0, C1NL c1nl) throws FQP {
        long jNow;
        C82823sl c82823sl;
        String str;
        String strA00;
        C82873sr c82873sr;
        C0Js c0Js;
        SendMessageByRecipientsParams sendMessageByRecipientsParams = (SendMessageByRecipientsParams) c1nl.A00.getParcelable("createThreadParams");
        try {
            GQN gqn = (GQN) C1C7.A04(c1nl.A01, 100397);
            Message message = sendMessageByRecipientsParams.A00;
            C35231fb c35231fb = gqn.A0D;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            ArrayListMultimap arrayListMultimap = new ArrayListMultimap();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG it = C4IA.A01(message).iterator();
            while (it.hasNext()) {
                MediaResource mediaResource = (MediaResource) it.next();
                C5VO c5vo = mediaResource.A0R;
                if (c5vo == C5VO.A04) {
                    i++;
                } else if (c5vo == C5VO.A0G) {
                    i3++;
                } else if (c5vo == C5VO.A0I) {
                    i5++;
                }
                arrayListMultimap.Cjv(c5vo, mediaResource.A0P);
                String str2 = mediaResource.A0y;
                if (str2 == null) {
                    str2 = XplatRemoteAsset.UNKNOWN;
                }
                arrayListA0t.add(str2);
            }
            SentShareAttachment sentShareAttachment = message.A0S;
            if (sentShareAttachment != null) {
                length = (sentShareAttachment.A01 == FLS.A05 ? 1 : 0) + message.A19.toArray().length;
            }
            String str3 = message.A1w;
            if (!Platform.stringIsNullOrEmpty(str3)) {
                if (C5x9.A04(str3)) {
                    i2 = 1;
                } else {
                    i4 = 1;
                }
            }
            long jA00 = C35231fb.A00(message, c35231fb);
            ImmutableListMultimap.A02(arrayListMultimap);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
            try {
                c82823sl = gqn.A0F;
                Integer num = C0RG.A01;
                C24750yX.A0G(num, 2);
                C82863sq c82863sq = c82823sl.A02;
                str = message.A1q;
                String strA02 = C82823sl.A02(c82823sl);
                strA00 = C3DY.A00(num);
                HashMap mapA00 = C82863sq.A00("offline_threading_id", str, "current_time", strA02, "channel", strA00);
                AbstractC126435xG.A01("total_attachment_size", mapA00, jA00);
                AbstractC126435xG.A01("photo_attachment_count", mapA00, i3);
                AbstractC126435xG.A01("video_attachment_count", mapA00, i5);
                AbstractC126435xG.A01("audio_attachment_count", mapA00, i);
                AbstractC126435xG.A01("sticker_attachment_count", mapA00, i4);
                AbstractC126435xG.A01("like_attachment_count", mapA00, i2);
                AbstractC126435xG.A01("share_attachment_count", mapA00, length);
                if (!immutableListCopyOf.isEmpty()) {
                    mapA00.put("attachment_mime_type_list", C82823sl.A04(immutableListCopyOf));
                }
                c82863sq.A01(mapA00);
                c82873sr = c82823sl.A01;
                c82873sr.A0C("msg_create_thread_attempted", mapA00);
                c0Js = gqn.A04;
                jNow = c0Js.now();
            } catch (Throwable th) {
                th = th;
                jNow = Long.MAX_VALUE;
            }
            try {
                C34638Gco c34638Gco = (C34638Gco) gqn.A0A.get();
                C43O c43o = new C43O(c34638Gco.A03.A00);
                C34925Ghe c34925Ghe = c34638Gco.A0D;
                TriState triState = TriState.UNSET;
                c43o.A02(new C43S(triState, c34925Ghe, sendMessageByRecipientsParams, null, "create-thread"));
                c43o.A02(new C43S(triState, c34638Gco.A0F, new FetchThreadParams(EnumC28211Dd.A02, null, new ThreadCriteria("{result=create-thread:$.thread_fbid}", C17700kr.A00), null, 20, 0L, false, false, false, false, false), "create-thread", "fetch-thread"));
                c43o.A01(CallerContext.A06(c34638Gco.getClass()), AbstractC76793hO.A00(148));
                FetchThreadResult fetchThreadResult = (FetchThreadResult) c43o.A06.get("fetch-thread");
                ThreadKey threadKey = fetchThreadResult.A05.A0i;
                long jNow2 = c0Js.now() - jNow;
                C24750yX.A0G(threadKey, 0);
                HashMap mapA002 = C82863sq.A00("offline_threading_id", str, "sent_timestamp_ms", String.valueOf(message.A04), "send_time_delta", String.valueOf(jNow2), "total_attachment_size", String.valueOf(jA00), "current_time", C82823sl.A02(c82823sl), "channel", strA00);
                C82823sl.A06(threadKey, mapA002);
                c82873sr.A08("create_thread", "success", mapA002);
                return OperationResult.A05(fetchThreadResult);
            } catch (Throwable th2) {
                th = th2;
                FQP fqpA00 = ((C34355GJq) gqn.A09.get()).A00(message, EnumC114265Ym.UNKNOWN, "create_thread_via_graph", th);
                C82823sl c82823sl2 = gqn.A0F;
                long jNow3 = gqn.A04.now() - jNow;
                Integer num2 = C0RG.A01;
                C18O.A1M(fqpA00, 3, num2);
                c82823sl2.A01.A06("create_thread", "failed", null, null, null, C82863sq.A00("offline_threading_id", message.A1q, "sent_timestamp_ms", String.valueOf(message.A04), "send_time_delta", String.valueOf(jNow3), "error_type", fqpA00.failedMessage.A08().A02.toString(), "error_message", fqpA00.getMessage(), "total_attachment_size", String.valueOf(jA00), "current_time", C82823sl.A02(c82823sl2), "channel", C3DY.A00(num2)));
                throw fqpA00;
            }
        } catch (Throwable th3) {
            throw ((C34355GJq) this.A0L.get()).A00(sendMessageByRecipientsParams.A00, EnumC114265Ym.UNKNOWN, "create_thread", th3);
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0H(C4G0 c4g0, C1NL c1nl) {
        A06(c1nl, (C5RA) this.A03.get(), this.A0A, this, c1nl.A00.getParcelable("DeleteMessagesParams"));
        return OperationResult.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC89044Df
    public OperationResult A0I(C4G0 c4g0, C1NL c1nl) {
        ImmutableList immutableList = ((DeleteThreadsParams) c1nl.A00.getParcelable("deleteThreadsParams")).A00;
        C43O c43o = new C43O(((C5RA) this.A03.get()).A00);
        boolean z = false;
        for (int i = 0; i < immutableList.size(); i++) {
            if (!ThreadKey.A0s((ThreadKey) immutableList.get(i))) {
                InterfaceC93664a3 interfaceC93664a3 = (InterfaceC93664a3) this.A0B.get();
                ThreadKey threadKey = (ThreadKey) immutableList.get(i);
                DeleteThreadParams deleteThreadParams = new DeleteThreadParams();
                deleteThreadParams.A00 = threadKey;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c43o.A02(new C43S(TriState.UNSET, interfaceC93664a3, deleteThreadParams, null, AbstractC10760Rg.A0V("thread-key-", i)));
                z = true;
            }
        }
        if (z) {
            c43o.A00(CallerContext.A06(getClass()), A02(c1nl.A01), "deleteThreads");
        }
        return OperationResult.A00;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0J(C4G0 c4g0, C1NL c1nl) {
        return OperationResult.A05(((C32913Feg) this.A04.get()).A00(c1nl.A01, ((EditDisplayNameParams) c1nl.A00.getParcelable("editDisplayNameParams")).A00));
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0K(C4G0 c4g0, C1NL c1nl) {
        EditPasswordParams editPasswordParams = (EditPasswordParams) c1nl.A00.getParcelable("editPasswordParams");
        this.A0C.get();
        FbUserSession fbUserSession = c1nl.A01;
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        C84803wu c84803wu = new C84803wu() { // from class: X.31V
        };
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C06T c06tA02 = anonymousClass067.A02();
        C06T.A00(c06tA02, str, "actor_id");
        String str2 = editPasswordParams.A00;
        String strA00 = AbstractC22351AkC.A00(29);
        C06T c06tA022 = anonymousClass067.A02();
        C06T.A00(c06tA022, str2, strA00);
        c06tA02.A0I(c06tA022, "password_old");
        String str3 = editPasswordParams.A01;
        C06T c06tA023 = anonymousClass067.A02();
        C06T.A00(c06tA023, str3, strA00);
        c06tA02.A0I(c06tA023, "password_new");
        String str4 = editPasswordParams.A02;
        C06T c06tA024 = anonymousClass067.A02();
        C06T.A00(c06tA024, str4, strA00);
        c06tA02.A0I(c06tA024, "password_confirm");
        GraphQlQueryParamSet.A00(c06tA02, ((C84783ws) c84803wu).A00, "input");
        Preconditions.checkNotNull(C1O9.A02(fbUserSession).A05(new C99824lL(c84803wu), C1081055s.A01).get(), "Edit password result must not be null");
        EditPasswordResult editPasswordResult = new EditPasswordResult();
        editPasswordResult.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return OperationResult.A05(editPasswordResult);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0L(C4G0 c4g0, C1NL c1nl) {
        return OperationResult.A05(((C58419TEl) this.A0G.get()).A01(c1nl.A01, ((EditUsernameParams) c1nl.A00.getParcelable("editUsernameParams")).A00));
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0M(C4G0 c4g0, C1NL c1nl) {
        FetchThreadResult fetchThreadResultA00;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        C113095Sc c113095Sc;
        ThreadSummary threadSummaryA0A;
        String strA0k;
        String strA0n;
        Parcelable parcelable = c1nl.A00.getParcelable("fetchThreadParams");
        Preconditions.checkNotNull(parcelable);
        FetchThreadParams fetchThreadParams = (FetchThreadParams) parcelable;
        C32688FWh c32688FWh = (C32688FWh) this.A05.get();
        FbUserSession fbUserSession = c1nl.A01;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, fetchThreadParams);
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        ThreadKey threadKeyA00 = fetchThreadParams.A05.A00();
        if (threadKeyA00 == null) {
            throw AnonymousClass001.A0O();
        }
        graphQlQueryParamSet.A06("thread_id", C18O.A0g(threadKeyA00));
        C84783ws c84783ws = new C84783ws(C669931r.class, null, "CommunityChannelQuery", null, "fbandroid", null, -871280860, 0, 3067458142L, 3067458142L, false, zA0Q);
        c84783ws.A00 = graphQlQueryParamSet;
        C1F6 c1f6 = new C1F6();
        c1f6.A08(1735518709);
        c1f6.A08(-338181066);
        c1f6.A08(109250890);
        c1f6.build();
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        C24750yX.A0F(c84793wtA00);
        C85303yD c85303yDA03 = C1O9.A02(fbUserSession).A03(c84793wtA00);
        C24750yX.A0K(c85303yDA03, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<com.facebook.graphql.executor.GraphQLResult<com.facebook.messaging.graphql.threads.CommunityChannelQueryResponse>>");
        HT4 ht42 = (HT4) ((AbstractC1519679d) c85303yDA03.get()).A03;
        if (ht42 == null || (ht4 = (HT4) ht42.A0O(C669831q.class, 1340769816)) == null || (ht4A0J = C18N.A0J(ht4, C669731p.class, 1206473262, 445670046)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C669631o.class, 738950403, 541937758)) == null) {
            fetchThreadResultA00 = FetchThreadResult.A0C;
            C24750yX.A0D(fetchThreadResultA00);
        } else {
            HT4 ht43 = (HT4) ht4A0J2.A0W(C670231u.class, -858609990, -1070649581, 2075679382);
            if (ht43 != null) {
                FetchThreadResult fetchThreadResult = FetchThreadResult.A0C;
                c113095Sc = new C113095Sc();
                String strA0m = ht43.A0m();
                if (strA0m == null) {
                    throw AnonymousClass001.A0P("id must not be null");
                }
                ThreadKey threadKeyA0A = ThreadKey.A0A(Long.parseLong(strA0m));
                C2MQ c2mq = new C2MQ();
                c2mq.A02(threadKeyA0A);
                String strA0t = ht43.A0t(1930845088);
                if (strA0t == null) {
                    throw AnonymousClass001.A0P("name must not be null");
                }
                c2mq.A1s = strA0t;
                c2mq.A2W = false;
                C50902Mt c50902Mt = new C50902Mt();
                c50902Mt.A0B = ht43.A0j();
                c2mq.A03(new GroupThreadData(c50902Mt));
                c2mq.A0c = EnumC28011By.A0E;
                HT4 ht44 = (HT4) ht43.A0R(C670031s.class, -677701737);
                if (ht44 != null && (strA0n = ht44.A0n()) != null) {
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(strA0n);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    c2mq.A0S = uriA04;
                }
                HT4 ht4A0J3 = C18N.A0J(ht43, C670131t.class, -2061635299, 1213296746);
                if (ht4A0J3 != null && (strA0k = ht4A0J3.A0k()) != null) {
                    c2mq.A1i = strA0k;
                }
                String strA0t2 = ht43.A0t(-707140257);
                if (strA0t2 != null) {
                    c2mq.A0g = ThreadKey.A09(Long.parseLong(strA0t2));
                }
                GT3.A07((EnumC682038z) ht43.A0h(EnumC682038z.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -404232252), c2mq);
                GT3.A08((FMT) ht43.A0h(FMT.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 289161851), c2mq);
                threadSummaryA0A = new ThreadSummary(c2mq);
            } else {
                C58462jc c58462jc = (C58462jc) ht4A0J2.A0W(C58462jc.class, 808168952, -740570927, 1517090099);
                if (c58462jc != null) {
                    FetchThreadResult fetchThreadResult2 = FetchThreadResult.A0C;
                    c113095Sc = new C113095Sc();
                    User user = (User) AbstractC272018e.A08(null, c32688FWh.A01.A00.A00, 69404);
                    ThreadKey threadKeyA09 = ((GT3) C273418w.A0D(c32688FWh.A02)).A09(c58462jc, user);
                    if (threadKeyA09 == null) {
                        throw AnonymousClass001.A0P("ThreadKey can not be null");
                    }
                    threadSummaryA0A = ((GT3) C273418w.A0D(c32688FWh.A02)).A0A(fbUserSession, c58462jc, threadKeyA09, user, null);
                }
                fetchThreadResultA00 = FetchThreadResult.A0C;
                C24750yX.A0D(fetchThreadResultA00);
            }
            c113095Sc.A04 = threadSummaryA0A;
            c113095Sc.A01 = DataFetchDisposition.A0H;
            fetchThreadResultA00 = c113095Sc.A00();
        }
        OperationResult operationResultA05 = OperationResult.A05(fetchThreadResultA00);
        A07(operationResultA05);
        return operationResultA05;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0N(C4G0 c4g0, C1NL c1nl) {
        FetchThreadListParams fetchThreadListParams = (FetchThreadListParams) c1nl.A00.getParcelable("fetchThreadListParams");
        Preconditions.checkArgument(fetchThreadListParams.A04.equals(EnumC28011By.A0U));
        OperationResult operationResultA05 = OperationResult.A05(A04(c1nl).A08(c1nl.A02, fetchThreadListParams));
        A07(operationResultA05);
        return operationResultA05;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0O(C4G0 c4g0, C1NL c1nl) throws Exception {
        FetchMessagesContextParams fetchMessagesContextParams = (FetchMessagesContextParams) C1NY.A00(c1nl, "fetchMessagesContextParams");
        C34443GSd c34443GSdA04 = A04(c1nl);
        CallerContext callerContext = c1nl.A02;
        User user = (User) AbstractC272018e.A08(FbInjector.A00(), null, 69404);
        if (user == null) {
            ((C70453Lb) c34443GSdA04.A09.get()).A01(callerContext);
            throw AnonymousClass001.A0T("user info is not available");
        }
        try {
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            ThreadKey threadKey = fetchMessagesContextParams.A03;
            String string = Long.toString(threadKey.A0w());
            C06T c06tA02 = anonymousClass067.A02();
            C06T.A00(c06tA02, string, "thread_fbid");
            C06T.A00(c06tA02, fetchMessagesContextParams.A04, "message_id");
            long j = fetchMessagesContextParams.A02;
            C06T.A00(c06tA02, j > 0 ? Long.toString(j) : null, "timestamp");
            C64352vo c64352vo = new C64352vo(39);
            GraphQlQueryParamSet.A00(c06tA02, c64352vo.A00, "message_identifier");
            c64352vo.A07("after_limit", Integer.valueOf(fetchMessagesContextParams.A00));
            c64352vo.A07("before_limit", Integer.valueOf(fetchMessagesContextParams.A01));
            C0M4 c0m4 = c34443GSdA04.A07;
            ((C34227GDm) c0m4.get()).A02(c64352vo);
            C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
            FbUserSession fbUserSession = c34443GSdA04.A00;
            c84793wtA00.A00 = C1CL.A02(fbUserSession);
            c84793wtA00.A01 = callerContext;
            ((C34227GDm) c0m4.get()).A01(c84793wtA00);
            C1OB c1ob = (C1OB) C1C7.A04(fbUserSession, 16586);
            c84793wtA00.A07 = new C53582a8(2809349952654335L);
            C58462jc c58462jcA0K = C18N.A0K(C18N.A0K((C58462jc) C2AA.A01(new C62682sc(8), c1ob.A06(c84793wtA00)).get(), -698453941, -1406874137), -462094004, 1916786684);
            try {
                Preconditions.checkNotNull(c58462jcA0K);
                ImmutableList immutableListA0a = c58462jcA0K.A0a(-1030923629, C58462jc.class);
                Preconditions.checkNotNull(immutableListA0a);
                Preconditions.checkNotNull((C58462jc) c58462jcA0K.A0S(C58462jc.class, -184259225));
                MessagesCollection messagesCollectionA07 = ((C34440GSa) c34443GSdA04.A05.get()).A07(fbUserSession, threadKey, user, immutableListA0a.reverse(), !r1.getBooleanValue(1547858418), !r1.getBooleanValue(-1575811850));
                Preconditions.checkNotNull(messagesCollectionA07);
                DataFetchDisposition dataFetchDisposition = DataFetchDisposition.A0H;
                Preconditions.checkNotNull(dataFetchDisposition);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Preconditions.checkNotNull(messagesCollectionA07);
                Preconditions.checkNotNull(dataFetchDisposition);
                FetchMessagesContextResult fetchMessagesContextResult = new FetchMessagesContextResult();
                fetchMessagesContextResult.A02 = messagesCollectionA07;
                fetchMessagesContextResult.A01 = dataFetchDisposition;
                fetchMessagesContextResult.A00 = jCurrentTimeMillis;
                fetchMessagesContextResult.A03 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                OperationResult operationResultA05 = OperationResult.A05(fetchMessagesContextResult);
                A07(operationResultA05);
                return operationResultA05;
            } catch (Exception e) {
                C18N.A0I(((C70453Lb) c34443GSdA04.A09.get()).A00).softReport("failed_fetch_messages_context", e);
                throw e;
            }
        } catch (Exception e2) {
            C70453Lb.A00((C70453Lb) c34443GSdA04.A09.get(), "failed_fetch_messages_context_communication", e2, AnonymousClass001.A0w());
            throw C34443GSd.A05(e2);
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0P(C4G0 c4g0, C1NL c1nl) {
        FetchMoreThreadsParams fetchMoreThreadsParams = (FetchMoreThreadsParams) c1nl.A00.getParcelable("fetchMoreThreadsParams");
        Preconditions.checkArgument(fetchMoreThreadsParams.A04.equals(EnumC28011By.A0U));
        OperationResult operationResultA01 = A01(c1nl, fetchMoreThreadsParams);
        A07(operationResultA01);
        return operationResultA01;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0Q(C4G0 c4g0, C1NL c1nl) {
        return A01(c1nl, (FetchMoreThreadsParams) c1nl.A00.getParcelable("fetchMoreThreadsParams"));
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0R(C4G0 c4g0, C1NL c1nl) {
        return A0Q(c4g0, c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0S(C4G0 c4g0, C1NL c1nl) throws Exception {
        FetchMoreMessagesResult fetchMoreMessagesResultA02;
        FetchMoreMessagesParams fetchMoreMessagesParams = (FetchMoreMessagesParams) c1nl.A00.getParcelable("fetchMoreMessagesParams");
        C34443GSd c34443GSdA04 = A04(c1nl);
        CallerContext callerContext = c1nl.A02;
        long j = fetchMoreMessagesParams.A01;
        if (j < 0) {
            fetchMoreMessagesResultA02 = FetchMoreMessagesResult.A04;
        } else {
            ThreadKey threadKey = fetchMoreMessagesParams.A02;
            int i = fetchMoreMessagesParams.A00;
            try {
                fetchMoreMessagesResultA02 = C34443GSd.A02(callerContext, C34443GSd.A00(callerContext, threadKey, c34443GSdA04, i, j, false), threadKey, c34443GSdA04);
            } catch (Exception e) {
                long jA0w = threadKey.A0w();
                C70453Lb c70453Lb = (C70453Lb) c34443GSdA04.A09.get();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("threadId=");
                sbA0k.append(jA0w);
                sbA0k.append(", beforeTimeMs=");
                sbA0k.append(j);
                sbA0k.append(", messageCount=");
                sbA0k.append(i);
                C18N.A0I(c70453Lb.A00).softReport("failed_fetch_more_messages", sbA0k.toString(), e);
                throw e;
            }
        }
        OperationResult operationResultA05 = OperationResult.A05(fetchMoreMessagesResultA02);
        A07(operationResultA05);
        return operationResultA05;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0T(C4G0 c4g0, C1NL c1nl) throws Exception {
        FetchMoreRecentMessagesParams fetchMoreRecentMessagesParams = (FetchMoreRecentMessagesParams) C1NY.A00(c1nl, "fetchMoreRecentMessagesParams");
        C34443GSd c34443GSdA04 = A04(c1nl);
        CallerContext callerContext = c1nl.A02;
        ThreadKey threadKey = fetchMoreRecentMessagesParams.A02;
        long j = fetchMoreRecentMessagesParams.A01;
        int i = fetchMoreRecentMessagesParams.A00;
        try {
            FetchMoreMessagesResult fetchMoreMessagesResultA02 = C34443GSd.A02(callerContext, C34443GSd.A00(callerContext, threadKey, c34443GSdA04, i, j, true), threadKey, c34443GSdA04);
            DataFetchDisposition dataFetchDisposition = fetchMoreMessagesResultA02.A01;
            MessagesCollection messagesCollection = fetchMoreMessagesResultA02.A02;
            Preconditions.checkNotNull(messagesCollection);
            long j2 = fetchMoreMessagesResultA02.A00;
            Preconditions.checkNotNull(dataFetchDisposition);
            Preconditions.checkNotNull(messagesCollection);
            FetchMoreRecentMessagesResult fetchMoreRecentMessagesResult = new FetchMoreRecentMessagesResult();
            fetchMoreRecentMessagesResult.A01 = dataFetchDisposition;
            fetchMoreRecentMessagesResult.A02 = messagesCollection;
            fetchMoreRecentMessagesResult.A00 = j2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            OperationResult operationResultA05 = OperationResult.A05(fetchMoreRecentMessagesResult);
            A07(operationResultA05);
            return operationResultA05;
        } catch (Exception e) {
            C70453Lb c70453Lb = (C70453Lb) c34443GSdA04.A09.get();
            long jA0w = threadKey.A0w();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("threadId=");
            sbA0k.append(jA0w);
            sbA0k.append(", messageTimeMs=");
            sbA0k.append(j);
            sbA0k.append(", messageCount=");
            sbA0k.append(i);
            C18N.A0I(c70453Lb.A00).softReport("failed_fetch_more_recent_messages", sbA0k.toString(), e);
            throw e;
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0U(C4G0 c4g0, C1NL c1nl) {
        OperationResult operationResultA01 = A01(c1nl, (FetchMoreThreadsParams) c1nl.A00.getParcelable("fetchMoreThreadsParams"));
        A07(operationResultA01);
        return operationResultA01;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0V(C4G0 c4g0, C1NL c1nl) {
        return A0U(c4g0, c1nl);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0011  */
    @Override // p000X.AbstractC89044Df
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0W(C4G0 c4g0, C1NL c1nl) {
        boolean z;
        FetchMoreThreadsParams fetchMoreThreadsParams = (FetchMoreThreadsParams) c1nl.A00.getParcelable("fetchMoreThreadsParams");
        if (fetchMoreThreadsParams != null) {
            z = fetchMoreThreadsParams.A08 != null;
        }
        Preconditions.checkArgument(z);
        OperationResult operationResultA01 = A01(c1nl, fetchMoreThreadsParams);
        Bundle bundle = operationResultA01.resultDataBundle;
        if (bundle != null) {
            bundle.putString(Property.SYMBOL_Z_ORDER_SOURCE, "server");
        }
        return operationResultA01;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0X(C4G0 c4g0, C1NL c1nl) {
        FetchMoreThreadsParams fetchMoreThreadsParams = (FetchMoreThreadsParams) c1nl.A00.getParcelable("fetchMoreThreadsParams");
        Preconditions.checkArgument(C18O.A1W(fetchMoreThreadsParams.A04, EnumC28011By.A0f));
        OperationResult operationResultA01 = A01(c1nl, fetchMoreThreadsParams);
        Bundle bundle = operationResultA01.resultDataBundle;
        if (bundle != null) {
            bundle.putString(Property.SYMBOL_Z_ORDER_SOURCE, "server");
        }
        return operationResultA01;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0Y(C4G0 c4g0, C1NL c1nl) {
        OperationResult operationResult;
        long j;
        C199479bm c199479bm = (C199479bm) C1C7.A04(c1nl.A01, 67149);
        Parcelable parcelable = c1nl.A00.getParcelable("fetchMoreVirtualFolderThreadsParamsSpec");
        Preconditions.checkNotNull(parcelable);
        FetchMoreVirtualFolderThreadsParams fetchMoreVirtualFolderThreadsParams = (FetchMoreVirtualFolderThreadsParams) parcelable;
        C68483Ah c68483AhA01 = ((C3JP) c199479bm.A00.get()).A01();
        EnumC57382hd enumC57382hd = fetchMoreVirtualFolderThreadsParams.A02;
        String strA00 = C3EE.A00(enumC57382hd);
        CallerContext callerContext = c1nl.A02;
        C34438GRy c34438GRy = c68483AhA01.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c34438GRy.A06;
        c1ye.A05("messaging.virtualfolders.webservicehandler.VirtualFolderWebServiceHandlerSpec", "fetchMoreVirtualFolderThreads");
        try {
            try {
                try {
                    if (strA00.equals("UNREAD") && C34438GRy.A04(c34438GRy)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("workchat.virtualfolders.unread.webservicehandler.UnreadVirtualFolderWebHandlerImplementation", "fetchMoreVirtualFolderThreads");
                        try {
                            operationResult = A00(callerContext, EnumC28011By.A0f, fetchMoreVirtualFolderThreadsParams, c34438GRy.A09.A01);
                            C24750yX.A0F(operationResult);
                        } catch (Exception e) {
                            operationResult = new OperationResult(e);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (strA00.equals("GROUPS") && C34438GRy.A03(c34438GRy)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.virtualfolders.groups.webservicehandler.GroupsVirtualFolderWebHandlerImplementation", "fetchMoreVirtualFolderThreads");
                        try {
                            C34443GSd c34443GSd = c34438GRy.A08.A01;
                            EnumC28011By enumC28011By = EnumC28011By.A0M;
                            long j2 = fetchMoreVirtualFolderThreadsParams.A01;
                            int i = fetchMoreVirtualFolderThreadsParams.A00;
                            EnumC57382hd enumC57382hd2 = EnumC57382hd.A09;
                            operationResult = OperationResult.A01(c34443GSd.A07(callerContext, new FetchMoreThreadsParams(EnumC28211Dd.A02, enumC28011By, EnumC28201Db.A02, null, enumC57382hd2, -1, i, j2, -1L)));
                            A07(operationResult);
                            C24750yX.A0F(operationResult);
                        } catch (Exception e2) {
                            operationResult = new OperationResult(e2);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (strA00.equals("READ_BUT_UNRESPONDED") && C34438GRy.A02(c34438GRy)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.readbutunresponded.virtualfolderwebhandler.ReadButUnrespondedVirtualFolderWebHandlerImplementation", "fetchMoreVirtualFolderThreads");
                        try {
                            operationResult = A00(callerContext, EnumC28011By.A0Y, fetchMoreVirtualFolderThreadsParams, c34438GRy.A05.A02);
                        } catch (Exception e3) {
                            operationResult = new OperationResult(e3);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (strA00.equals("FROM_ADS") && C34438GRy.A00(c34438GRy)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.ctmfolder.virtualfolderwebhandler.BusinessInboxFromAdsVirtualFolderWebHandlerImplementation", "fetchMoreVirtualFolderThreads");
                        try {
                            operationResult = A00(callerContext, EnumC28011By.A0K, fetchMoreVirtualFolderThreadsParams, c34438GRy.A03.A02);
                            C24750yX.A0F(operationResult);
                        } catch (Exception e4) {
                            operationResult = new OperationResult(e4);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!strA00.equals("BUSINESS_INBOX_FOLLOW_UP") || !C34438GRy.A01(c34438GRy)) {
                            c1ye.A00();
                            return new OperationResult(AnonymousClass001.A0R(AnonymousClass001.A0Z(enumC57382hd, "fetchMoreVirtualFolderThreads returned null for: ", AnonymousClass001.A0k())));
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.followup.virtualfolderwebhandler.BusinessInboxFollowUpVirtualFolderWebHandlerImplementation", "fetchMoreVirtualFolderThreads");
                        try {
                            operationResult = A00(callerContext, EnumC28011By.A0C, fetchMoreVirtualFolderThreadsParams, c34438GRy.A04.A02);
                        } catch (Exception e5) {
                            operationResult = new OperationResult(e5);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    c1ye.A00();
                    A07(operationResult);
                    return operationResult;
                } catch (Exception e6) {
                    throw e6;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d2  */
    @Override // p000X.AbstractC89044Df
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0Z(C4G0 c4g0, C1NL c1nl) throws Exception {
        FetchThreadParams fetchThreadParams = (FetchThreadParams) c1nl.A00.getParcelable("fetchThreadParams");
        ThreadCriteria threadCriteria = fetchThreadParams.A05;
        int iA03 = C18O.A03(threadCriteria.A00());
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) this.A0F.get();
        MessagingPerformanceLogger.A04(messagingPerformanceLogger).A04(C1BN.A03(), "network_thread_fetch", iA03);
        FbUserSession fbUserSession = c1nl.A01;
        C34443GSd c34443GSd = (C34443GSd) C1C7.A04(fbUserSession, 100323);
        CallerContext callerContext = c1nl.A02;
        ((C1XE) c34443GSd.A02.get()).A04(C28Q.A08, AnonymousClass001.A0Z(threadCriteria, "fetchThread (GQL). ", AnonymousClass001.A0k()));
        ThreadKey threadKeyA00 = threadCriteria.A00();
        C0M4 c0m4 = c34443GSd.A09;
        ((C70453Lb) c0m4.get()).A04("Received FetchThreadParams without a thread key.", threadKeyA00);
        Object objA0n = C18N.A0n(FbInjector.A00(), 69404);
        if (objA0n == null) {
            ((C70453Lb) c0m4.get()).A01(callerContext);
            throw AnonymousClass001.A0T("user info is not available");
        }
        FetchThreadResult fetchThreadResultA00 = (FetchThreadResult) c34443GSd.A09(callerContext, Boolean.valueOf(fetchThreadParams.A09), new SingletonImmutableSet(threadKeyA00), fetchThreadParams.A01).get(threadKeyA00);
        if (fetchThreadResultA00 == null) {
            if (ThreadKey.A0q(threadKeyA00)) {
                String strValueOf = String.valueOf(threadKeyA00.A02);
                User userA00 = ((C48332Ba) C1C7.A04(c34443GSd.A00, 65744)).A00(C18N.A0a(strValueOf));
                if (userA00 == null) {
                    EL3 el3A01 = C34443GSd.A01(callerContext, c34443GSd, strValueOf);
                    if (el3A01 != null) {
                        try {
                            c34443GSd.A0A.get();
                            userA00 = EL7.A02(el3A01);
                        } catch (Exception e) {
                            C18N.A0I(((C70453Lb) c0m4.get()).A00).softReport("failed_fetch_user", e);
                            throw e;
                        }
                    }
                    if (!threadKeyA00.A1Q()) {
                        C18N.A0I(((C70453Lb) c0m4.get()).A00).DBI("fetch_thread_fail", AbstractC10760Rg.A0Z("Failed to fetch thread ", threadKeyA00.toString()));
                    }
                    fetchThreadResultA00 = FetchThreadResult.A0C;
                }
                FetchThreadResult fetchThreadResult = FetchThreadResult.A0C;
                C113095Sc c113095Sc = new C113095Sc();
                c113095Sc.A01 = DataFetchDisposition.A0H;
                c113095Sc.A06 = ImmutableList.m412of((Object) userA00, objA0n);
                c113095Sc.A00 = C18P.A0D(c34443GSd.A01);
                fetchThreadResultA00 = c113095Sc.A00();
            } else {
                if (!threadKeyA00.A1Q()) {
                }
                fetchThreadResultA00 = FetchThreadResult.A0C;
            }
        }
        ((GD6) C1C7.A04(fbUserSession, 100453)).A02(fetchThreadResultA00);
        OperationResult operationResultA05 = OperationResult.A05(fetchThreadResultA00);
        A07(operationResultA05);
        return operationResultA05;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0a(C4G0 c4g0, C1NL c1nl) throws C682639h {
        throw new C682639h(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0b(C4G0 c4g0, C1NL c1nl) {
        OperationResult operationResultA05 = OperationResult.A05(((C32912Fef) C1C7.A04(c1nl.A01, 100327)).A00(c1nl.A02, (FetchThreadListParams) c1nl.A00.getParcelable("fetchThreadListParams")));
        A07(operationResultA05);
        return operationResultA05;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0c(C4G0 c4g0, C1NL c1nl) {
        throw AnonymousClass001.A0q("handleFetchThreadMetadata not implemented yet");
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0d(C4G0 c4g0, C1NL c1nl) {
        return A0Z(c4g0, c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0e(C4G0 c4g0, C1NL c1nl) {
        FetchThreadParams fetchThreadParams = (FetchThreadParams) c1nl.A00.getParcelable("fetchThreadParams");
        ThreadCriteria threadCriteria = fetchThreadParams.A05;
        ImmutableSet<ThreadKey> immutableSet = threadCriteria.A00;
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) this.A0F.get();
        C24750yX.A0G(immutableSet, 0);
        Iterator<E> it = immutableSet.iterator();
        while (it.hasNext()) {
            int iHashCode = it.next().hashCode();
            MessagingPerformanceLogger.A04(messagingPerformanceLogger).A04(C1BN.A03(), "network_thread_fetch", iHashCode);
        }
        FbUserSession fbUserSession = c1nl.A01;
        C34443GSd c34443GSd = (C34443GSd) C1C7.A04(fbUserSession, 100323);
        CallerContext callerContext = c1nl.A02;
        ((C1XE) c34443GSd.A02.get()).A04(C28Q.A08, AnonymousClass001.A0b(threadCriteria, AnonymousClass001.A0o("fetchThread (GQL). ")));
        C0M4 c0m4 = c34443GSd.A09;
        ((C70453Lb) c0m4.get()).A04("Received FetchThreadParams without thread keys.", immutableSet);
        Object objA0n = C18N.A0n(FbInjector.A00(), 69404);
        if (objA0n == null) {
            ((C70453Lb) c0m4.get()).A01(callerContext);
            throw AnonymousClass001.A0T("user info is not available");
        }
        ImmutableMap immutableMapA09 = c34443GSd.A09(callerContext, Boolean.valueOf(fetchThreadParams.A09), immutableSet, fetchThreadParams.A01);
        ArrayList arrayListA0u = AnonymousClass001.A0u(immutableMapA09.size());
        for (ThreadKey threadKey : immutableSet) {
            Object objA00 = immutableMapA09.get(threadKey);
            if (objA00 == null) {
                if (ThreadKey.A0q(threadKey)) {
                    String strValueOf = String.valueOf(threadKey.A02);
                    User userA00 = ((C48332Ba) C1C7.A04(c34443GSd.A00, 65744)).A00(C18N.A0a(strValueOf));
                    if (userA00 == null) {
                        EL3 el3A01 = C34443GSd.A01(callerContext, c34443GSd, strValueOf);
                        if (el3A01 != null) {
                            c34443GSd.A0A.get();
                            userA00 = EL7.A02(el3A01);
                        }
                    }
                    FetchThreadResult fetchThreadResult = FetchThreadResult.A0C;
                    C113095Sc c113095Sc = new C113095Sc();
                    c113095Sc.A01 = DataFetchDisposition.A0H;
                    c113095Sc.A06 = ImmutableList.m412of((Object) userA00, objA0n);
                    c113095Sc.A00 = C18P.A0D(c34443GSd.A01);
                    objA00 = c113095Sc.A00();
                }
                C18N.A0I(((C70453Lb) c0m4.get()).A00).DBI("fetch_thread_fail", AbstractC10760Rg.A0Z("Failed to fetch thread ", threadKey.toString()));
            }
            arrayListA0u.add(objA00);
        }
        GD6 gd6 = (GD6) C1C7.A04(fbUserSession, 100453);
        Iterator it2 = arrayListA0u.iterator();
        while (it2.hasNext()) {
            gd6.A02((FetchThreadResult) it2.next());
        }
        OperationResult operationResultA07 = OperationResult.A07(arrayListA0u);
        A07(operationResultA07);
        return operationResultA07;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0011  */
    @Override // p000X.AbstractC89044Df
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0f(C4G0 c4g0, C1NL c1nl) {
        boolean z;
        FetchThreadListParams fetchThreadListParams = (FetchThreadListParams) c1nl.A00.getParcelable("fetchThreadListParams");
        if (fetchThreadListParams != null) {
            z = fetchThreadListParams.A09 != null;
        }
        Preconditions.checkArgument(z);
        OperationResult operationResultA05 = OperationResult.A05(A04(c1nl).A08(c1nl.A02, fetchThreadListParams));
        Bundle bundle = operationResultA05.resultDataBundle;
        if (bundle != null) {
            bundle.putString(Property.SYMBOL_Z_ORDER_SOURCE, "server");
        }
        return operationResultA05;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0g(C4G0 c4g0, C1NL c1nl) throws C682639h {
        throw new C682639h(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0h(C4G0 c4g0, C1NL c1nl) {
        FetchThreadListParams fetchThreadListParams = (FetchThreadListParams) c1nl.A00.getParcelable("fetchThreadListParams");
        Preconditions.checkArgument(C18O.A1W(fetchThreadListParams.A04, EnumC28011By.A0f));
        OperationResult operationResultA05 = OperationResult.A05(A04(c1nl).A08(c1nl.A02, fetchThreadListParams));
        Bundle bundle = operationResultA05.resultDataBundle;
        if (bundle != null) {
            bundle.putString(Property.SYMBOL_Z_ORDER_SOURCE, "server");
        }
        return operationResultA05;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0i(C4G0 c4g0, C1NL c1nl) {
        OperationResult operationResult;
        long j;
        C199479bm c199479bm = (C199479bm) C1C7.A04(c1nl.A01, 67149);
        Parcelable parcelable = c1nl.A00.getParcelable("fetchVirtualFolderThreadsParamsSpec");
        Preconditions.checkNotNull(parcelable);
        C68483Ah c68483AhA01 = ((C3JP) c199479bm.A00.get()).A01();
        EnumC57382hd enumC57382hd = ((FetchVirtualFolderThreadsParams) parcelable).A01;
        String strA00 = C3EE.A00(enumC57382hd);
        CallerContext callerContext = c1nl.A02;
        C34438GRy c34438GRy = c68483AhA01.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c34438GRy.A06;
        c1ye.A05("messaging.virtualfolders.webservicehandler.VirtualFolderWebServiceHandlerSpec", "fetchVirtualFolderThreads");
        try {
            try {
                try {
                    if (strA00.equals("UNREAD") && C34438GRy.A04(c34438GRy)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("workchat.virtualfolders.unread.webservicehandler.UnreadVirtualFolderWebHandlerImplementation", "fetchVirtualFolderThreads");
                        try {
                            C34443GSd c34443GSd = c34438GRy.A09.A01;
                            EnumC28201Db enumC28201Db = EnumC28201Db.A02;
                            A05();
                            operationResult = OperationResult.A01(c34443GSd.A08(callerContext, new FetchThreadListParams(null, RequestPriority.A00, EnumC28011By.A0f, enumC28201Db, null, null, C0RG.A00, null, 30, 0)));
                            A07(operationResult);
                            C24750yX.A0F(operationResult);
                        } catch (Exception e) {
                            operationResult = new OperationResult(e);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (strA00.equals("GROUPS") && C34438GRy.A03(c34438GRy)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.virtualfolders.groups.webservicehandler.GroupsVirtualFolderWebHandlerImplementation", "fetchVirtualFolderThreads");
                        try {
                            C34443GSd c34443GSd2 = c34438GRy.A08.A01;
                            EnumC28201Db enumC28201Db2 = EnumC28201Db.A02;
                            A05();
                            operationResult = OperationResult.A01(c34443GSd2.A08(callerContext, new FetchThreadListParams(null, RequestPriority.A00, EnumC28011By.A0M, enumC28201Db2, null, null, C0RG.A01, null, 30, 0)));
                            A07(operationResult);
                            C24750yX.A0F(operationResult);
                        } catch (Exception e2) {
                            operationResult = new OperationResult(e2);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (strA00.equals("READ_BUT_UNRESPONDED") && C34438GRy.A02(c34438GRy)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.readbutunresponded.virtualfolderwebhandler.ReadButUnrespondedVirtualFolderWebHandlerImplementation", "fetchVirtualFolderThreads");
                        try {
                            C34443GSd c34443GSd3 = c34438GRy.A05.A02;
                            EnumC28201Db enumC28201Db3 = EnumC28201Db.A02;
                            A05();
                            operationResult = OperationResult.A01(c34443GSd3.A08(callerContext, new FetchThreadListParams(null, RequestPriority.A00, EnumC28011By.A0Y, enumC28201Db3, null, null, C0RG.A00, null, 30, 0)));
                            A07(operationResult);
                        } catch (Exception e3) {
                            operationResult = new OperationResult(e3);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (strA00.equals("FROM_ADS") && C34438GRy.A00(c34438GRy)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.ctmfolder.virtualfolderwebhandler.BusinessInboxFromAdsVirtualFolderWebHandlerImplementation", "fetchVirtualFolderThreads");
                        try {
                            C34443GSd c34443GSd4 = c34438GRy.A03.A02;
                            EnumC28201Db enumC28201Db4 = EnumC28201Db.A02;
                            A05();
                            operationResult = OperationResult.A01(c34443GSd4.A08(callerContext, new FetchThreadListParams(null, RequestPriority.A00, EnumC28011By.A0K, enumC28201Db4, null, null, C0RG.A00, null, 30, 0)));
                            A07(operationResult);
                            C24750yX.A0F(operationResult);
                        } catch (Exception e4) {
                            operationResult = new OperationResult(e4);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!strA00.equals("BUSINESS_INBOX_FOLLOW_UP") || !C34438GRy.A01(c34438GRy)) {
                            c1ye.A00();
                            return new OperationResult(AnonymousClass001.A0R(AnonymousClass001.A0Z(enumC57382hd, "fetchVirtualFolderThreads returned null for: ", AnonymousClass001.A0k())));
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.followup.virtualfolderwebhandler.BusinessInboxFollowUpVirtualFolderWebHandlerImplementation", "fetchVirtualFolderThreads");
                        try {
                            C34443GSd c34443GSd5 = c34438GRy.A04.A02;
                            EnumC28201Db enumC28201Db5 = EnumC28201Db.A02;
                            A05();
                            operationResult = OperationResult.A01(c34443GSd5.A08(callerContext, new FetchThreadListParams(null, RequestPriority.A00, EnumC28011By.A0C, enumC28201Db5, null, null, C0RG.A00, null, 30, 0)));
                            A07(operationResult);
                        } catch (Exception e5) {
                            operationResult = new OperationResult(e5);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    c1ye.A00();
                    A07(operationResult);
                    return operationResult;
                } catch (Exception e6) {
                    throw e6;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0j(C4G0 c4g0, C1NL c1nl) {
        EnumC37701k2 enumC37701k2;
        String str;
        Bundle bundle = c1nl.A00;
        ThreadKey threadKey = (ThreadKey) bundle.getParcelable("threadKey");
        OtherAttachmentData otherAttachmentData = (OtherAttachmentData) bundle.getParcelable("attachment");
        Preconditions.checkNotNull(threadKey);
        Preconditions.checkNotNull(otherAttachmentData);
        final C34443GSd c34443GSdA04 = A04(c1nl);
        String str2 = otherAttachmentData.A05;
        final String str3 = otherAttachmentData.A04;
        CallerContext callerContext = c1nl.A02;
        C64352vo c64352vo = new C64352vo(38);
        C58472je c58472je = new C58472je(57);
        c58472je.A0A("thread_id", Long.toString(threadKey.A0w()));
        c58472je.A0A("message_id", str2);
        c64352vo.A05(c58472je, "thread_msg_id");
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        ViewerContext viewerContextB40 = ((InterfaceC90234Iy) c34443GSdA04.A0G.get()).B40();
        FbUserSession fbUserSessionA06 = viewerContextB40 != null ? C18O.A0C().A06(viewerContextB40) : c34443GSdA04.A00;
        c84793wtA00.A00 = viewerContextB40;
        c84793wtA00.A01 = callerContext;
        ((C34227GDm) c34443GSdA04.A07.get()).A01(c84793wtA00);
        C1OB c1ob = (C1OB) C1C7.A04(fbUserSessionA06, 16586);
        c84793wtA00.A07 = new C53582a8(2809349952654335L);
        String str4 = (String) C2AA.A01(new Function() { // from class: X.3Ux
            @Override // com.google.common.base.Function
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                Object obj2;
                HT4 ht4A0J;
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J((HT4) obj2, C58462jc.class, 954925063, 21962316)) == null) {
                    return null;
                }
                C4GG it = ht4A0J.A0c(781899278, C58462jc.class, -1736085570).iterator();
                while (it.hasNext()) {
                    HT4 ht4 = (HT4) it.next();
                    if (Objects.equal(str3, ht4.A0t(-673417101))) {
                        return ht4.A0o();
                    }
                }
                return null;
            }
        }, c1ob.A06(c84793wtA00)).get();
        if (str4 == null) {
            enumC37701k2 = EnumC37701k2.API_ERROR;
            str = "Received a null URI for attachment.";
        } else {
            try {
                Uri uriA04 = C0C4.A04(str4);
                if (uriA04 != null) {
                    return OperationResult.A05(uriA04);
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            enumC37701k2 = EnumC37701k2.API_ERROR;
            str = "Received a problematic URI for attachment.";
        }
        return OperationResult.A03(enumC37701k2, str);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0k(C4G0 c4g0, C1NL c1nl) {
        A06(c1nl, (C5RA) this.A03.get(), this.A0D, this, c1nl.A00.getParcelable("ignoreMessageRequestsParams"));
        return OperationResult.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0071 A[Catch: Exception -> 0x0078, all -> 0x00a0, TRY_LEAVE, TryCatch #1 {Exception -> 0x0078, blocks: (B:39:0x0025, B:41:0x0029, B:43:0x002f, B:45:0x004c, B:47:0x0063, B:48:0x0066, B:51:0x0071, B:50:0x006e), top: B:66:0x0025, outer: #0 }] */
    @Override // p000X.AbstractC89044Df
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0l(C4G0 c4g0, C1NL c1nl) throws Exception {
        OperationResult operationResultA04;
        EnumC28011By enumC28011ByA00 = EnumC28011By.A00(c1nl.A00.getString("folderName"));
        C34601GcD c34601GcD = (C34601GcD) C1C7.A04(c1nl.A01, 99715);
        try {
            C81243pv c81243pvCfH = ((C69873Hv) this.A0E.get()).A02.CfH();
            try {
                try {
                    IMqttXplatService iMqttXplatService = c81243pvCfH.A00;
                    if (iMqttXplatService != null) {
                        try {
                        } catch (RuntimeException e) {
                            C81243pv.A02(e);
                        }
                        if (iMqttXplatService.isConnected()) {
                            C58962lG c58962lG = new C58962lG(new C58952lF());
                            String str = enumC28011ByA00.dbName;
                            C72253Tr c72253Tr = new C72253Tr();
                            c72253Tr.folder = str;
                            c72253Tr.viewed = true;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            byte[] bArrA00 = c58962lG.A00(c72253Tr);
                            int length = bArrA00.length;
                            byte[] bArr = new byte[length + 1];
                            System.arraycopy(bArrA00, 0, bArr, 1, length);
                            operationResultA04 = c81243pvCfH.A09("/t_mf_as", bArr, LocationComponentOptions.STALE_STATE_DELAY_MS) ? OperationResult.A00 : OperationResult.A02(EnumC37701k2.MQTT_SEND_FAILURE);
                        } else {
                            operationResultA04 = OperationResult.A02(EnumC37701k2.CONNECTION_FAILURE);
                        }
                    }
                } catch (Exception e2) {
                    operationResultA04 = OperationResult.A04(EnumC37701k2.MQTT_SEND_FAILURE, e2);
                }
                c81243pvCfH.A07();
                c34601GcD.A00(operationResultA04.success ? new C3JW(C0RG.A00, null, null, true) : new C3JW(C0RG.A00, operationResultA04.errorDescription, null, true));
                return operationResultA04;
            } catch (Throwable th) {
                c81243pvCfH.A07();
                throw th;
            }
        } catch (Exception e3) {
            c34601GcD.A00(new C3JW(C0RG.A00, null, e3, false));
            throw e3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c7 A[PHI: r2
      0x02c7: PHI (r2v14 com.facebook.tigon.TigonErrorException) = (r2v34 com.facebook.tigon.TigonErrorException), (r2v35 com.facebook.tigon.TigonErrorException) binds: [B:109:0x02ac, B:113:0x02b6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC89044Df
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0m(C4G0 c4g0, C1NL c1nl) throws Exception {
        int iA00;
        TigonErrorException tigonErrorException;
        TigonErrorException tigonErrorException2;
        MarkThreadsParams markThreadsParams = (MarkThreadsParams) c1nl.A00.getParcelable("markThreadsParams");
        C34683Gdb c34683Gdb = (C34683Gdb) this.A0T.get();
        if (markThreadsParams.A03) {
            ImmutableList immutableList = markThreadsParams.A00;
            if (immutableList.size() == 1) {
                c34683Gdb.A04.get();
                long jA00 = AbstractC09130Jc.A00();
                MarkThreadFields markThreadFields = (MarkThreadFields) immutableList.get(0);
                markThreadFields.A00 = jA00;
                Integer num = markThreadsParams.A02;
                String lowerCase = num != null ? C3KF.A01(num).toLowerCase() : "";
                C0M4 c0m4 = c34683Gdb.A01;
                GPb gPb = (GPb) c0m4.get();
                ThreadKey threadKey = markThreadFields.A06;
                long j = markThreadFields.A02;
                ELR elr = gPb.A00;
                elr.A05(new C34102G5i(), AbstractC10760Rg.A0Y(threadKey.A0z(), j, ":"));
                C2R7 c2r7 = new C2R7("message_read_initiate");
                c2r7.A0E("thread_key", Long.toString(threadKey.A0w()));
                c2r7.A0E("thread_type", threadKey.A06.toString().toLowerCase(Locale.US));
                c2r7.A0E("sync_seq", Long.toString(j));
                c2r7.A0E("mark", lowerCase);
                elr.A04(c2r7, null);
                boolean z = false;
                try {
                    Preconditions.checkNotNull(num);
                    C82823sl c82823sl = (C82823sl) c34683Gdb.A02.get();
                    Integer num2 = C0RG.A00;
                    c82823sl.A0N(markThreadFields, num, num2);
                    C81243pv c81243pvCfH = ((C69863Hu) c34683Gdb.A03.get()).A02.CfH();
                    try {
                        C58962lG c58962lG = new C58962lG(new C58952lF());
                        Absent absent = Absent.INSTANCE;
                        Optional optionalM407of = absent;
                        Optional optionalM407of2 = optionalM407of;
                        if (ThreadKey.A0q(threadKey)) {
                            optionalM407of2 = Optional.m407of(Long.valueOf(threadKey.A02));
                        } else {
                            optionalM407of = Optional.m407of(Long.valueOf(threadKey.A04));
                        }
                        String strA00 = C3KF.A00(num);
                        Boolean boolValueOf = Boolean.valueOf(markThreadFields.A07);
                        Optional optionalM407of3 = absent;
                        Optional optionalM407of4 = absent;
                        long j2 = markThreadFields.A01;
                        if (j2 != -1) {
                            optionalM407of4 = Optional.m407of(Long.valueOf(j2));
                        }
                        long j3 = markThreadFields.A04;
                        if (j3 != -1) {
                            optionalM407of3 = Optional.m407of(Long.valueOf(j3));
                        }
                        String str = (String) absent.orNull();
                        Long l = (Long) absent.orNull();
                        Long l2 = (Long) absent.orNull();
                        Long l3 = (Long) optionalM407of.orNull();
                        Long l4 = (Long) optionalM407of2.orNull();
                        Long l5 = (Long) optionalM407of4.orNull();
                        Long l6 = (Long) optionalM407of3.orNull();
                        String str2 = (String) absent.orNull();
                        Boolean bool = (Boolean) absent.orNull();
                        String str3 = (String) absent.orNull();
                        Long lValueOf = Long.valueOf(jA00);
                        C72273Tt c72273Tt = new C72273Tt();
                        c72273Tt.mark = strA00;
                        c72273Tt.state = boolValueOf;
                        c72273Tt.threadId = str;
                        c72273Tt.actionId = l;
                        c72273Tt.syncSeqId = l2;
                        c72273Tt.threadFbId = l3;
                        c72273Tt.otherUserFbId = l4;
                        c72273Tt.actorFbId = l5;
                        c72273Tt.watermarkTimestamp = l6;
                        c72273Tt.titanOriginatedThreadId = str2;
                        c72273Tt.shouldSendReadReceipt = bool;
                        c72273Tt.adPageMessageType = str3;
                        c72273Tt.attemptId = lValueOf;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        byte[] bArrA00 = c58962lG.A00(new C5GC(null));
                        byte[] bArrA002 = c58962lG.A00(c72273Tt);
                        int length = bArrA00.length;
                        int length2 = bArrA002.length;
                        byte[] bArrCopyOf = Arrays.copyOf(bArrA00, length + length2);
                        System.arraycopy(bArrA002, 0, bArrCopyOf, length, length2);
                        boolean zA09 = c81243pvCfH.A09("/t_mt_req", bArrCopyOf, 60000L);
                        c81243pvCfH.A07();
                        z = zA09;
                        if (!zA09) {
                            C34683Gdb.A00(c34683Gdb, markThreadFields, num2, "", "", lowerCase, -1, jA00);
                        }
                    } catch (Throwable th) {
                        c81243pvCfH.A07();
                        throw th;
                    }
                } catch (Exception e) {
                    Integer num3 = C0RG.A00;
                    String message = e.getMessage();
                    Preconditions.checkNotNull(message);
                    C34683Gdb.A00(c34683Gdb, markThreadFields, num3, message, AnonymousClass001.A0X(e), lowerCase, -1, jA00);
                }
                if (z) {
                    ((GPb) c0m4.get()).A00.A02(AbstractC10760Rg.A0Y(threadKey.A0z(), j, ":"));
                } else {
                    Preconditions.checkNotNull(num);
                    try {
                        ((C82823sl) c34683Gdb.A02.get()).A0N(markThreadFields, num, C0RG.A01);
                        ((C5RA) c34683Gdb.A00.get()).A01(C34683Gdb.A01(c34683Gdb, num), markThreadFields);
                        ((GPb) c0m4.get()).A00.A02(AbstractC10760Rg.A0Y(threadKey.A0z(), j, ":"));
                    } catch (C79183m8 e2) {
                        ApiErrorResult apiErrorResult = e2.result;
                        tigonErrorException = e2;
                        if (apiErrorResult != null) {
                            iA00 = apiErrorResult.A00();
                            tigonErrorException2 = e2;
                        } else {
                            iA00 = -1;
                            tigonErrorException2 = tigonErrorException;
                        }
                        C34683Gdb.A02(c34683Gdb, markThreadFields, tigonErrorException2, lowerCase, iA00, jA00);
                        throw tigonErrorException2;
                    } catch (TigonErrorException e3) {
                        TigonError tigonError = e3.tigonError;
                        tigonErrorException = e3;
                        if (tigonError != null) {
                            iA00 = tigonError.category.value;
                            tigonErrorException2 = e3;
                        }
                        C34683Gdb.A02(c34683Gdb, markThreadFields, tigonErrorException2, lowerCase, iA00, jA00);
                        throw tigonErrorException2;
                    } catch (Exception e4) {
                        C34683Gdb.A02(c34683Gdb, markThreadFields, e4, lowerCase, -1, jA00);
                        throw e4;
                    }
                }
            } else {
                Integer num4 = markThreadsParams.A02;
                Preconditions.checkNotNull(num4);
                C43O c43o = new C43O(((C5RA) c34683Gdb.A00.get()).A00);
                for (int i = 0; i < immutableList.size(); i++) {
                    MarkThreadFields markThreadFields2 = (MarkThreadFields) immutableList.get(i);
                    ((C82823sl) c34683Gdb.A02.get()).A0N(markThreadFields2, num4, C0RG.A01);
                    c43o.A02(new C43S(TriState.UNSET, C34683Gdb.A01(c34683Gdb, num4), markThreadFields2, null, AbstractC10760Rg.A0F(i, "mark-thread-", "-", C3KF.A00(num4))));
                }
                c43o.A01(CallerContext.A06(c34683Gdb.getClass()), "markMultipleThreads");
            }
        }
        return OperationResult.A00;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0n(C4G0 c4g0, C1NL c1nl) {
        String str;
        ModifyThreadParams modifyThreadParams = (ModifyThreadParams) C1NY.A00(c1nl, "modifyThreadParams");
        if (!modifyThreadParams.A0D) {
            C43O c43o = new C43O(((C5RA) this.A03.get()).A00);
            String str2 = null;
            if (modifyThreadParams.A0F) {
                c43o.A02(new C43S(TriState.UNSET, (InterfaceC93664a3) this.A0N.get(), modifyThreadParams, null, "setThreadImage"));
                str2 = "setThreadImage";
            }
            if (modifyThreadParams.A0E) {
                c43o.A02(new C43S(TriState.UNSET, (InterfaceC93664a3) this.A0O.get(), modifyThreadParams, str2, "muteThread"));
                str2 = "muteThread";
            }
            if (modifyThreadParams.A0C) {
                c43o.A02(new C43S(TriState.UNSET, (InterfaceC93664a3) this.A0M.get(), modifyThreadParams, str2, "setThreadEphemerality"));
                str2 = "setThreadEphemerality";
            }
            if (modifyThreadParams.A0B) {
                c43o.A02(new C43S(TriState.UNSET, (InterfaceC93664a3) this.A0Q.get(), modifyThreadParams, str2, "setThreadTheme"));
                str2 = "setThreadTheme";
            }
            if (modifyThreadParams.A05 != null) {
                c43o.A02(new C43S(TriState.UNSET, (InterfaceC93664a3) this.A0P.get(), modifyThreadParams, str2, "setThreadParticipantNickname"));
            }
            c43o.A00(CallerContext.A06(getClass()), A02(c1nl.A01), "modifyThread");
            return OperationResult.A00;
        }
        FbUserSession fbUserSession = c1nl.A01;
        this.A0S.get();
        ThreadKey threadKey = modifyThreadParams.A02;
        String str3 = modifyThreadParams.A07;
        String str4 = modifyThreadParams.A08;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, threadKey);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        String strA0j = null;
        String strA0g = C18O.A0g(threadKey);
        C06T c06tA02 = anonymousClass067.A02();
        C06T.A00(c06tA02, strA0g, "thread_id");
        C06T.A00(c06tA02, str3, "new_thread_name");
        if (ECE.A00(603).equals(str4) || "mk_thread_mutation_handler".equals(str4) || "messages".equals(str4)) {
            str = "SETTINGS";
        } else {
            if (!ECE.A00(178).equals(str4)) {
                throw AbstractC10760Rg.A04("Unsupported MessagingThreadCustomizationSource: ", str4);
            }
            str = "ADMIN_MSG_CHANGE_LINK";
        }
        C06T.A00(c06tA02, str, Property.SYMBOL_Z_ORDER_SOURCE);
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSet, "input");
        C84803wu c84803wu = new C84803wu(C669231j.class, "ThreadNameMutation", null, "input", "fbandroid", -588490940, 384, 2456872816L, 2456872816L, false, zA0Q);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        C99824lL c99824lL = new C99824lL(c84803wu);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        c99824lL.A07 = new C53582a8(3514598055237358L);
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) c1obA02.A05(c99824lL, C1081055s.A01).get();
        if (abstractC1519679d == null) {
            throw new IllegalStateException();
        }
        Object obj = abstractC1519679d.A03;
        HT4 ht4 = (HT4) obj;
        String strA0t = null;
        if (ht4 != null && ht4.A0L(-1443357964, C669131i.class, -1609764281) != null) {
            C24750yX.A0F(obj);
            HT4 ht4A0J = C18N.A0J(ht4, C669131i.class, -1443357964, -1609764281);
            C24750yX.A0F(ht4A0J);
            HT4 ht4A0J2 = C18N.A0J(ht4A0J, C31h.class, 96784904, -1097612264);
            if (ht4A0J2 != null) {
                strA0t = ht4A0J2.A0t(-1857640538);
                strA0j = ht4A0J2.A0j();
            }
        }
        FetchThreadResult fetchThreadResult = FetchThreadResult.A0C;
        C113095Sc c113095Sc = new C113095Sc();
        c113095Sc.A01 = DataFetchDisposition.A0H;
        c113095Sc.A08 = strA0t;
        c113095Sc.A07 = strA0j;
        OperationResult operationResultA05 = OperationResult.A05(c113095Sc.A00());
        A07(operationResultA05);
        return operationResultA05;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0o(C4G0 c4g0, C1NL c1nl) throws C682639h {
        throw new C682639h(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0p(C4G0 c4g0, C1NL c1nl) {
        return OperationResult.A05(((C5RA) this.A03.get()).A00((InterfaceC93664a3) this.A0I.get(), A02(c1nl.A01), c1nl.A00.getParcelable("removeAdminsFromGroupParams")));
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0q(C4G0 c4g0, C1NL c1nl) {
        A06(c1nl, (C5RA) this.A03.get(), this.A0J, this, c1nl.A00.getParcelable("removeMemberParams"));
        return OperationResult.A00;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0r(C4G0 c4g0, C1NL c1nl) throws C682639h {
        throw new C682639h(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0s(C4G0 c4g0, C1NL c1nl) throws C682639h {
        throw new C682639h(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0t(C4G0 c4g0, C1NL c1nl) throws C682639h {
        throw new C682639h(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0u(C4G0 c4g0, C1NL c1nl) throws C682639h {
        throw new C682639h(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0v(C4G0 c4g0, C1NL c1nl) throws C682639h {
        throw new C682639h(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0w(C4G0 c4g0, C1NL c1nl) throws C682639h {
        throw new C682639h(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0x(C4G0 c4g0, C1NL c1nl) {
        A06(c1nl, (C5RA) this.A03.get(), this.A0R, this, c1nl.A00.getParcelable("setSettingsParams"));
        return OperationResult.A00;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0y(C4G0 c4g0, C1NL c1nl) throws C682639h {
        throw new C682639h(c1nl);
    }

    @Override // p000X.AbstractC89044Df, p000X.C4LR
    public OperationResult BQg(C4G0 c4g0, C1NL c1nl) throws Exception {
        try {
            return super.BQg(c4g0, c1nl);
        } catch (Exception e) {
            ((G82) this.A0U.get()).A00(this.A00, e);
            throw e;
        }
    }
}

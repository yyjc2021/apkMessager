package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.communitymessaging.communitycontainers.model.SingleUnreadCommunityChannelMetadata;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.threadsummary.model.CommunityMutedMetadata;
import com.facebook.messaging.communitymessaging.enablement.threadsummary.model.CommunityEnablementMetadata;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.communitymessaging.takedown.threadsummary.model.CommunityTakeDownMetadata;
import com.facebook.messaging.communitymessaging.threadfull.model.ThreadFullnessState;
import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.messaging.events.model.EventData;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupApprovalInfo;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.model.threads.GroupThreadAssociatedObject;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadConnectivityData;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadRtcCallInfoData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.pando.TreeWithGraphQL;
import com.facebook.systrace.Systrace;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserEmailAddress;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.UserPhoneNumber;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.businessthreadinitiator.BusinessThreadInitiatorMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.ccdeprecationcomposerblockmetadata.CcDeprecationComposerBlockMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.ephemeralitytype.EphemeralityTypeMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.invitestatus.CommunityInviteStatusMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.limitsharing.LimitSharingMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.marketplace.trustsignal.ratings.MarketplaceRatingsMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.marketplace.trustsignal.responsiveness.MarketplaceBuyerResponsivenessMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.requesttojoin.PendingJoinRequestsCountMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.thread.MsysThreadTypeMetadata;
import com.facebook.xapp.messaging.participant.verified.threadsummary.metadata.VerifiedAttributionMetadata;
import com.facebook.xapp.messaging.threadlist.snippetattribution.threadsummary.metadata.SnippetAttributionMetadata;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemePayload;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.45G */
/* loaded from: classes3.dex */
public abstract class C45G {
    public final C0C9 A00;
    public final HT1 A01;
    public final InterfaceC12750aj A02;
    public static final Set A04 = new HashSet(Arrays.asList(Integer.valueOf(MapboxConstants.ANIMATION_DURATION_SHORT), 154, 152, 151, 155, 153));
    public static final Set A03 = new HashSet(Arrays.asList(19, 22, 24, 28, 151, 155, 153));

    public C45G(C0C9 c0c9, HT1 ht1, InterfaceC12750aj interfaceC12750aj) {
        this.A02 = interfaceC12750aj;
        this.A00 = c0c9;
        this.A01 = ht1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ParticipantInfo A01(User user, Number number, Number number2, long j, long j2) {
        user.A05();
        String str = !user.A05().isEmpty() ? ((UserPhoneNumber) user.A05().get(0)).A02 : null;
        ImmutableList immutableList = user.A0u;
        String str2 = (immutableList == null || immutableList.isEmpty()) ? null : ((UserEmailAddress) immutableList.get(0)).A01;
        UserKey userKey = user.A0n;
        String str3 = user.A0a.displayName;
        String str4 = user.A1S;
        boolean z = user.A1e;
        C1CR c1cr = user.A0X;
        WorkUserForeignEntityInfo workUserForeignEntityInfo = user.A0p;
        boolean z2 = user.A2F;
        return new ParticipantInfo(c1cr, user.A02(), userKey, workUserForeignEntityInfo, user.A0s, str3, str2, str, null, str4, null, user.A06(), user.A1R, user.A1Q, user.A0C, user.A0B, user.A0K, user.A0U, j, j2, Long.valueOf((number == null && (number = Long.valueOf(user.A0N)) == null) ? 0L : number.longValue()).longValue(), Long.valueOf((number2 == null && (number2 = Long.valueOf(user.A0O)) == null) ? 0L : number2.longValue()).longValue(), z, z2, user.A05, user.A07);
    }

    private void A02(C2MQ c2mq, Boolean bool, Boolean bool2, Integer num, Long l, Long l2, String str, String str2, String str3, String str4, int i) {
        GroupThreadAssociatedObject groupThreadAssociatedObject;
        Uri uriA04;
        MessengerJoinRequestApprovalSetting messengerJoinRequestApprovalSetting;
        long jLongValue = l2 != null ? l2.longValue() : -1L;
        C50902Mt c50902Mt = new C50902Mt();
        c50902Mt.A0F = false;
        c50902Mt.A0C = "CHAT_V2";
        if (l == null) {
            groupThreadAssociatedObject = null;
        } else {
            long jLongValue2 = l.longValue();
            GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup = new GroupThreadAssociatedFbGroup(EnumC30398ELh.A05, null, null, 0, 0, jLongValue2, false);
            String str5 = EnumC30397ELg.A03.typeName;
            if (str5 == null) {
                AnonymousClass066.A00(str5);
                throw C0RU.createAndThrow();
            }
            groupThreadAssociatedObject = new GroupThreadAssociatedObject(groupThreadAssociatedFbGroup, str5, jLongValue2);
        }
        c50902Mt.A04 = groupThreadAssociatedObject;
        c50902Mt.A0B = str2;
        EnumC50912Mu enumC50912Mu = EnumC50912Mu.A02;
        GroupApprovalInfo groupApprovalInfo = new GroupApprovalInfo(ImmutableList.m410of());
        boolean z = i != 0;
        if (str != null) {
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
        } else {
            uriA04 = null;
        }
        c50902Mt.A06 = new JoinableInfo(uriA04, null, groupApprovalInfo, enumC50912Mu, null, false, z);
        Boolean bool3 = true;
        c50902Mt.A05 = bool3.equals(bool) ? C2Mz.A02 : C2Mz.A03;
        MessengerJoinRequestApprovalSetting[] messengerJoinRequestApprovalSettingArrValues = MessengerJoinRequestApprovalSetting.values();
        int length = messengerJoinRequestApprovalSettingArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                messengerJoinRequestApprovalSetting = MessengerJoinRequestApprovalSetting.A04;
                break;
            }
            messengerJoinRequestApprovalSetting = messengerJoinRequestApprovalSettingArrValues[i2];
            int i3 = messengerJoinRequestApprovalSetting.value;
            if (num != null && i3 == num.intValue()) {
                break;
            } else {
                i2++;
            }
        }
        c50902Mt.A03 = messengerJoinRequestApprovalSetting;
        c50902Mt.A0G = Boolean.TRUE.equals(bool2);
        c50902Mt.A00 = jLongValue;
        c50902Mt.A01(str3);
        c50902Mt.A0A = str4;
        c2mq.A03(new GroupThreadData(c50902Mt));
    }

    private void A03(C2MQ c2mq, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, int i) {
        Uri uriA04;
        C50902Mt c50902Mt = new C50902Mt();
        c50902Mt.A0F = true;
        Boolean bool3 = true;
        c50902Mt.A05 = bool3.equals(bool) ? C2Mz.A02 : C2Mz.A03;
        EnumC50912Mu enumC50912Mu = EnumC50912Mu.A02;
        GroupApprovalInfo groupApprovalInfo = new GroupApprovalInfo(ImmutableList.m410of());
        boolean z = i != 0;
        if (str != null) {
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
        } else {
            uriA04 = null;
        }
        c50902Mt.A06 = new JoinableInfo(uriA04, null, groupApprovalInfo, enumC50912Mu, null, false, z);
        c50902Mt.A0C = "GROUP";
        c50902Mt.A0B = str2;
        c50902Mt.A0G = Boolean.TRUE.equals(bool2);
        c50902Mt.A0A = str3;
        c50902Mt.A01(str4);
        c2mq.A03(new GroupThreadData(c50902Mt));
    }

    public static void A04(C2MQ c2mq, Integer num) {
        EnumC52332Tp enumC52332Tp;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue != 5) {
                switch (iIntValue) {
                    case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                    case 151:
                        enumC52332Tp = EnumC52332Tp.A08;
                        break;
                    case 152:
                    case 153:
                        enumC52332Tp = EnumC52332Tp.A07;
                        break;
                    case 154:
                    case 155:
                        enumC52332Tp = EnumC52332Tp.A09;
                        break;
                    default:
                        return;
                }
            } else {
                enumC52332Tp = EnumC52332Tp.A0C;
            }
            c2mq.A0U = enumC52332Tp;
        }
    }

    public abstract ThreadKey A05(C5SN c5sn);

    public abstract ThreadKey A06(C50802Ls c50802Ls);

    public C2N5 A07(C5SN c5sn) {
        return A08(c5sn, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:696:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:842:0x09d9  */
    /* JADX WARN: Removed duplicated region for block: B:856:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:858:0x0a20  */
    /* JADX WARN: Removed duplicated region for block: B:869:0x0a69  */
    /* JADX WARN: Removed duplicated region for block: B:879:0x0ac2  */
    /* JADX WARN: Removed duplicated region for block: B:882:0x0ae9  */
    /* JADX WARN: Removed duplicated region for block: B:885:0x0af3  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x0b10  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2N5 A08(C5SN c5sn, Map map) {
        Uri uriA04;
        ImmutableMap immutableMapBuild;
        C2MT c2mt;
        Boolean bool;
        boolean z;
        boolean z2;
        boolean z3;
        boolean zA0C;
        CommunityEnablementMetadata communityEnablementMetadata;
        CommunityTakeDownMetadata communityTakeDownMetadata;
        C56742gS c56742gS;
        C5Xf c5Xf;
        Long l;
        Long l2;
        Long l3;
        String strA00;
        TreeWithGraphQL treeWithGraphQLA02;
        int iIntValue;
        L7K l7k;
        TreeWithGraphQL treeWithGraphQLA022;
        Object obj;
        ThreadParticipant threadParticipantA01;
        User user;
        C2LD c2ldA00;
        C2LD c2ldA002;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        HashMap map2 = new HashMap();
        InterfaceC12750aj interfaceC12750aj = this.A02;
        User user2 = (User) interfaceC12750aj.get();
        C112345Ob c112345Ob = c5sn.A0P;
        ThreadKey threadKeyA05 = A05(c5sn);
        if (c112345Ob.mResultSet.getCount() == 0 && !threadKeyA05.A1C() && !ThreadKey.A0a(threadKeyA05)) {
            C18960nH.A0G("AbstractMsysThreadSummaryTranslator", "MSYS threadView query returns empty participant list for non-group thread");
        }
        C5SO c5so = (C5SO) AbstractC272018e.A07(FbInjector.A00(), 67067);
        int count = c112345Ob.mResultSet.getCount();
        int i = 0;
        boolean zBooleanValue = false;
        loop0: while (true) {
            if (i < count) {
                boolean zBooleanValue2 = c112345Ob.mResultSet.getNullableBoolean(i, 15) == null ? false : c112345Ob.mResultSet.getNullableBoolean(i, 15).booleanValue();
                boolean z4 = c112345Ob.mResultSet.getBoolean(i, 17);
                long jLongValue = c112345Ob.mResultSet.getNullableLong(i, 64) != null ? c112345Ob.mResultSet.getNullableLong(i, 64).longValue() : 0L;
                long jLongValue2 = c112345Ob.mResultSet.getNullableLong(i, 65) != null ? c112345Ob.mResultSet.getNullableLong(i, 65).longValue() : 0L;
                Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                C35821gg c35821ggA00 = C35811gf.A00();
                Object value = c5so.A00.getValue();
                C24750yX.A0C(value);
                C5SR c5sr = ((C5SS) value).A00.A00;
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                C1YE c1ye = c5sr.A03;
                c1ye.A05("messaging.threadview.participantmetadataprovider.ThreadParticipantMetadataProviderInterfaceSpec", "getMetadataProvider");
                try {
                    int i2 = c5sr.A00;
                    if (i2 == -1) {
                        i2 = C5SR.A00(c5sr) ? 1 : 0;
                        c5sr.A00 = i2;
                    }
                    ArrayList arrayList = new ArrayList(i2);
                    if (C5SR.A00(c5sr)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.threadview.rolemetadataprovider.threadparticipantrolemetadataprovider.ThreadParticipantRoleMetadataProviderImplementation", "getMetadataProvider");
                        try {
                            try {
                                arrayList.add((C5SV) c5sr.A01.A00.A00.get());
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } finally {
                        }
                    }
                    while (true) {
                        int size = arrayList.size();
                        int i3 = c5sr.A00;
                        if (i3 == -1) {
                            i3 = C5SR.A00(c5sr) ? 1 : 0;
                            c5sr.A00 = i3;
                        }
                        if (size >= i3) {
                            break;
                        }
                        arrayList.add(null);
                    }
                    c1ye.A00();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C5SV c5sv = (C5SV) it.next();
                        if (c5sv == null) {
                            C24750yX.A08();
                            break loop0;
                        }
                        AnonymousClass289 anonymousClass289 = c5sv.A00;
                        EnumC182658ij enumC182658ijA01 = C5SX.A01(c112345Ob.mResultSet.getLong(i, 23));
                        c35821ggA00.A02(anonymousClass289, enumC182658ijA01 == null ? null : new CommunityRoleParticipantMetadata(enumC182658ijA01));
                    }
                    String string = c112345Ob.mResultSet.getString(i, 0);
                    User user3 = (User) interfaceC12750aj.get();
                    if (user3 != null && user3.A17.equals(string)) {
                        long j2 = c112345Ob.mResultSet.getLong(i, 19);
                        long j3 = c112345Ob.mResultSet.getLong(i, 21);
                        long j4 = c112345Ob.mResultSet.getLong(i, 56);
                        boolean z5 = c112345Ob.mResultSet.getBoolean(i, 62);
                        Integer numValueOf = Integer.valueOf(c112345Ob.mResultSet.getInteger(i, 61));
                        HeterogeneousMap heterogeneousMapA00 = c35821ggA00.A00();
                        Integer nullableInteger = c112345Ob.mResultSet.getNullableInteger(i, 22);
                        Long nullableLong = c112345Ob.mResultSet.getNullableLong(i, 28);
                        Integer nullableInteger2 = c112345Ob.mResultSet.getNullableInteger(i, 24);
                        Integer numValueOf2 = Integer.valueOf(c112345Ob.mResultSet.getInteger(i, 63));
                        C2ME c2me = new C2ME();
                        c2me.A01(A01(user2, nullableInteger, nullableLong, jLongValue, jLongValue2));
                        c2me.A02(C2MF.A00(numValueOf));
                        c2me.A01 = j3;
                        c2me.A02 = j2;
                        c2me.A03 = j2;
                        c2me.A04 = j4;
                        c2me.A0H = z5;
                        c2me.A04(C2MF.A02(numValueOf2));
                        c2me.A0F = zBooleanValue2;
                        c2me.A0G = z4;
                        c2me.A09 = heterogeneousMapA00;
                        C2ME.A00(c2me, "metadata");
                        if (nullableInteger2 == null || (c2ldA002 = C2MH.A00(nullableInteger2)) == null) {
                            c2ldA002 = C2LD.A0L;
                        }
                        c2me.A03(c2ldA002);
                        threadParticipantA01 = new ThreadParticipant(c2me);
                        zBooleanValue = c112345Ob.mResultSet.getNullableBoolean(i, 16) != null ? c112345Ob.mResultSet.getNullableBoolean(i, 16).booleanValue() : false;
                    } else if (map == null || (user = (User) map.get(UserKey.A01(c112345Ob.mResultSet.getString(i, 0)))) == null) {
                        threadParticipantA01 = C2MF.A01(threadKeyA05, c112345Ob, i);
                    } else {
                        long j5 = c112345Ob.mResultSet.getLong(i, 19);
                        long j6 = c112345Ob.mResultSet.getLong(i, 21);
                        long j7 = c112345Ob.mResultSet.getLong(i, 56);
                        boolean z6 = c112345Ob.mResultSet.getBoolean(i, 62);
                        Integer numValueOf3 = Integer.valueOf(c112345Ob.mResultSet.getInteger(i, 61));
                        HeterogeneousMap heterogeneousMapA002 = c35821ggA00.A00();
                        Integer nullableInteger3 = c112345Ob.mResultSet.getNullableInteger(i, 24);
                        Integer numValueOf4 = Integer.valueOf(c112345Ob.mResultSet.getInteger(i, 63));
                        C2ME c2me2 = new C2ME();
                        c2me2.A01(A01(user, null, null, jLongValue, jLongValue2));
                        c2me2.A02(C2MF.A00(numValueOf3));
                        c2me2.A01 = j6;
                        c2me2.A02 = j5;
                        c2me2.A03 = j5;
                        c2me2.A04 = j7;
                        c2me2.A0H = z6;
                        c2me2.A04(C2MF.A02(numValueOf4));
                        c2me2.A0F = zBooleanValue2;
                        c2me2.A0G = z4;
                        c2me2.A09 = heterogeneousMapA002;
                        C2ME.A00(c2me2, "metadata");
                        if (nullableInteger3 == null || (c2ldA00 = C2MH.A00(nullableInteger3)) == null) {
                            c2ldA00 = C2LD.A0L;
                        }
                        c2me2.A03(c2ldA00);
                        threadParticipantA01 = new ThreadParticipant(c2me2);
                    }
                    builder.add((Object) threadParticipantA01);
                    map2.put(c112345Ob.mResultSet.getString(i, 0), threadParticipantA01);
                    i++;
                } catch (Throwable th) {
                    c1ye.A00();
                    throw th;
                }
            } else {
                C112355Oc c112355Oc = c5sn.A0O;
                int count2 = c112355Oc.mResultSet.getCount();
                for (int i4 = 0; i4 < count2; i4++) {
                    String string2 = c112355Oc.mResultSet.getString(i4, 0);
                    C79113lz c79113lz = new C79113lz();
                    c79113lz.A0A = UserKey.A01(string2);
                    String string3 = c112355Oc.mResultSet.getString(i4, 1);
                    if (string3 == null) {
                        string3 = "";
                    }
                    c79113lz.A0E = string3;
                    c79113lz.A0D = c112355Oc.mResultSet.getString(i4, 7);
                    c79113lz.A0F = c112355Oc.mResultSet.getString(i4, 6);
                    c79113lz.A08 = C1CR.A0D;
                    ParticipantInfo participantInfoA00 = c79113lz.A00();
                    C2ME c2me3 = new C2ME();
                    c2me3.A01(participantInfoA00);
                    c2me3.A01 = 0L;
                    c2me3.A02 = 0L;
                    c2me3.A03 = 0L;
                    map2.put(c112355Oc.mResultSet.getString(i4, 0), new ThreadParticipant(c2me3));
                }
                String str = c5sn.A1D;
                Long l4 = c5sn.A0s;
                String string4 = l4 == null ? null : Long.toString(l4.longValue());
                HashMap map3 = new HashMap();
                for (int i5 = 0; i5 < c112345Ob.mResultSet.getCount(); i5++) {
                    String string5 = c112345Ob.mResultSet.getString(i5, 4);
                    if (string5 != null) {
                        map3.put(c112345Ob.mResultSet.getString(i5, 0), string5);
                    }
                }
                ThreadCustomization threadCustomization = new ThreadCustomization(new NicknamesMap(map3), string4, str);
                String str2 = c5sn.A19;
                C2MO c2mo = str2 == null ? C2MO.A0B : (C2MO) EnumHelper.A00(str2, C2MO.A0B);
                Integer num = c5sn.A0p;
                boolean zA0a = ThreadKey.A0a(threadKeyA05);
                boolean z7 = true;
                if (zA0a || A04.contains(num) ? num == null || A03.contains(num) : c2mo == C2MO.A0C) {
                    z7 = false;
                }
                C0C9 c0c9 = this.A00;
                String str3 = c5sn.A1M;
                String str4 = c5sn.A1N;
                Long l5 = c5sn.A18;
                String strA03 = c0c9.A03(Long.valueOf(l5 == null ? 0L : l5.longValue()), str3, str4);
                Uri uriA042 = null;
                Integer num2 = c5sn.A01;
                String strA002 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    if (iIntValue2 == 0) {
                        strA002 = "NO_ONGOING_CALL";
                    } else if (iIntValue2 == 1) {
                        strA002 = C18M.A00(126);
                    } else if (iIntValue2 == 2) {
                        strA002 = C18M.A00(40);
                    } else if (iIntValue2 == 3) {
                        strA002 = "VIDEO_1_TO_1_CALL";
                    } else if (iIntValue2 == 4) {
                        strA002 = "AUDIO_1_TO_1_CALL";
                    }
                }
                ThreadRtcCallInfoData threadRtcCallInfoData = new ThreadRtcCallInfoData((Long) null, strA002, (String) null, c5sn.A07, c5sn.A0C);
                Long l6 = c5sn.A11;
                NotificationSetting notificationSettingA00 = C2MM.A00(C2ML.A00(l6 == null ? 0L : l6.longValue()));
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                C1CO.A08();
                ThreadMetadata threadMetadata = c5sn.A0L;
                C2MQ c2mq = new C2MQ();
                c2mq.A02(threadKeyA05);
                EnumC28011By enumC28011By = c5sn.A0M;
                c2mq.A0c = enumC28011By;
                long j8 = c5sn.A0J;
                c2mq.A0g = threadKeyA05.A1I() ? ThreadKey.A05(j8) : ThreadKey.A09(j8);
                c2mq.A1u = c5sn.A1G;
                if (strA03 == null) {
                    uriA04 = null;
                } else {
                    try {
                        uriA04 = C0C4.A04(strA03);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                        uriA04 = null;
                    }
                }
                c2mq.A0S = uriA04;
                c2mq.A2W = z7;
                c2mq.A29 = str2 == null;
                c2mq.A01(c2mo);
                c2mq.A13 = c5sn.A0S;
                long j9 = c5sn.A0H;
                c2mq.A0N = j9;
                c2mq.A0D = j9;
                c2mq.A0C = c5sn.A0I;
                c2mq.A0D(builder.build());
                c2mq.A1s = c5sn.A1L;
                c2mq.A07(threadCustomization);
                C112395Og c112395Og = c5sn.A0N;
                if (c112395Og == null) {
                    immutableMapBuild = RegularImmutableMap.A03;
                } else {
                    HashMap map4 = new HashMap();
                    for (int i6 = 0; i6 < c112395Og.mResultSet.getCount(); i6++) {
                        if (c112395Og.mResultSet.getString(i6, 4) != null) {
                            String lowerCase = c112395Og.mResultSet.getString(i6, 1).toLowerCase(Locale.ROOT);
                            long j10 = c112395Og.mResultSet.getLong(i6, 2);
                            String string6 = c112395Og.mResultSet.getString(i6, 4);
                            AnonymousClass066.A00(string6);
                            if (string6 == null) {
                                C2N6.A07(string6, "emojiString");
                                break;
                            }
                            String string7 = c112395Og.mResultSet.getString(i6, 1);
                            if (string7 == null) {
                                C2N6.A07(string7, "keyword");
                                break;
                            }
                            map4.put(lowerCase, new MagicWord(j10, string6, c112395Og.mResultSet.getInteger(i6, 3), string7));
                        } else {
                            C18960nH.A0F("AbstractMsysThreadSummaryTranslator", "Magic words is missing emoji string.");
                        }
                    }
                    ImmutableMap.Builder builder2 = new ImmutableMap.Builder();
                    builder2.putAll(map4);
                    immutableMapBuild = builder2.build();
                }
                c2mq.A0F(immutableMapBuild);
                c2mq.A2O = true;
                long j11 = c5sn.A0K;
                c2mq.A03 = j11 == -1 ? -1 : (int) (j11 / 1000);
                c2mq.A1p = c5sn.A1F;
                c2mq.A0A = c5sn.A10.longValue();
                ImmutableList immutableList = c5sn.A0T;
                ImmutableList immutableListBuild = builder.build();
                ImmutableList.Builder builder3 = new ImmutableList.Builder();
                if (immutableList != null) {
                    HashMap map5 = new HashMap();
                    C4GG it2 = immutableListBuild.iterator();
                    while (it2.hasNext()) {
                        ParticipantInfo participantInfo = ((ThreadParticipant) it2.next()).A05;
                        String str5 = participantInfo.A0G.f3830id;
                        if (!map5.containsKey(str5)) {
                            map5.put(str5, participantInfo);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    C4GG it3 = immutableList.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        if (!hashSet.contains(next)) {
                            hashSet.add(next);
                            if (map5.containsKey(next) && (obj = map5.get(next)) != null) {
                                builder3.add(obj);
                            }
                        }
                    }
                }
                c2mq.A0E(builder3.build());
                c2mq.A08(threadRtcCallInfoData);
                c2mq.A2L = c5sn.A1P;
                c2mq.A2E = c5sn.A0A;
                c2mq.A1a = c5sn.A03;
                c2mq.A2M = c5sn.A1Q;
                c2mq.A1Z = c5sn.A02;
                c2mq.A0F = c5sn.A0e == null ? 0L : r4.intValue() * 1000;
                long j12 = c5sn.A00;
                c2mq.A1l = j12 == 0 ? null : Long.toString(j12);
                c2mq.A2X = c5sn.A1R;
                c2mq.A2Y = c5sn.A1S;
                c2mq.A2H = c5sn.A0B;
                c2mq.A1T = c5sn.A0m;
                c2mq.A1e = c5sn.A04;
                c2mq.A2C = c5sn.A09;
                c2mq.A1Y = c5sn.A17;
                c2mq.A1P = C2MR.A00(c5sn.A0g);
                Integer num3 = c5sn.A0h;
                c2mq.A1S = Integer.valueOf(num3 == null ? 0 : num3.intValue());
                C2MQ.A00(c2mq, "notificationGroupSetting");
                c2mq.A05(notificationSettingA00);
                c2mq.A2a = zBooleanValue;
                Integer num4 = c5sn.A0n;
                if (num4 == null) {
                    c2mt = C2MT.A03;
                    c2mq.A0A(c2mt);
                    Long l7 = c5sn.A0z;
                    c2mq.A0E = l7 != null ? 0L : l7.longValue();
                    bool = c5sn.A0U;
                    if (bool == null) {
                        boolean z8 = bool.booleanValue();
                        c2mq.A2F = Boolean.valueOf(z8).booleanValue();
                        c2mq.A02 = c5sn.A0E;
                        c2mq.A1Q = c5sn.A0i;
                        Integer num5 = c5sn.A0k;
                        c2mq.A1R = Integer.valueOf(num5 == null ? 0 : num5.intValue());
                        c2mq.A1O = c5sn.A0f;
                        c2mq.A07 = c5sn.A0G;
                        c2mq.A1d = c5sn.A12;
                        c2mq.A24 = c5sn.A08;
                        EphemeralityTypeMetadata ephemeralityTypeMetadata = null;
                        TreeWithGraphQL treeWithGraphQLA01 = null;
                        ephemeralityTypeMetadata = null;
                        ephemeralityTypeMetadata = null;
                        TreeWithGraphQL treeWithGraphQLA012 = null;
                        TreeWithGraphQL treeWithGraphQLA013 = null;
                        TreeWithGraphQL treeWithGraphQLA014 = null;
                        TreeWithGraphQL treeWithGraphQLA015 = null;
                        CcDeprecationComposerBlockMetadata ccDeprecationComposerBlockMetadata = null;
                        if (threadMetadata != null) {
                            L7K l7k2 = threadMetadata.A00;
                            TreeWithGraphQL treeWithGraphQLA023 = l7k2.A02(-1104702842);
                            if (treeWithGraphQLA023 != null) {
                                TreeWithGraphQL treeWithGraphQLA016 = treeWithGraphQLA023.A01(-2092665867);
                                C24750yX.A0G(treeWithGraphQLA016, 1);
                                TreeWithGraphQL treeWithGraphQLA024 = treeWithGraphQLA016.A02(983597686);
                                if (treeWithGraphQLA024 != null) {
                                    treeWithGraphQLA015 = treeWithGraphQLA024.A01(-1879690805);
                                    C24750yX.A0G(treeWithGraphQLA015, 1);
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                TreeWithGraphQL treeWithGraphQLA025 = treeWithGraphQLA016.A02(340047371);
                                if (treeWithGraphQLA025 != null) {
                                    treeWithGraphQLA014 = treeWithGraphQLA025.A01(1891634454);
                                    C24750yX.A0G(treeWithGraphQLA014, 1);
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z2 = false;
                                z = false;
                            }
                            zA0C = l7k2.A0C(736036101);
                            TreeWithGraphQL treeWithGraphQLA026 = l7k2.A02(930903576);
                            if (treeWithGraphQLA026 != null) {
                                treeWithGraphQLA013 = treeWithGraphQLA026.A01(1223088227);
                                C24750yX.A0G(treeWithGraphQLA013, 1);
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else {
                            z = false;
                            z2 = false;
                            z3 = false;
                            zA0C = false;
                        }
                        Parcelable.Creator creator2 = HeterogeneousMap.CREATOR;
                        C35821gg c35821ggA002 = C35811gf.A00();
                        c35821ggA002.A02(MarketplaceRatingsMetadata.A02, z2 ? new MarketplaceRatingsMetadata(treeWithGraphQLA015.A00(-331154451), treeWithGraphQLA015.A0E(-2001122949)) : null);
                        c35821ggA002.A02(LimitSharingMetadata.A01, new LimitSharingMetadata(zA0C));
                        AnonymousClass289 anonymousClass2892 = EphemeralityTypeMetadata.A01;
                        if (threadMetadata != null && (treeWithGraphQLA022 = (l7k = threadMetadata.A00).A02(175122234)) != null) {
                            C24750yX.A0G(treeWithGraphQLA022.A01(-700381320), 1);
                            TreeWithGraphQL treeWithGraphQLA027 = l7k.A02(175122234);
                            if (treeWithGraphQLA027 != null) {
                                treeWithGraphQLA012 = treeWithGraphQLA027.A01(-700381320);
                                C24750yX.A0G(treeWithGraphQLA012, 1);
                            }
                            if (treeWithGraphQLA012.hasFieldValueByHashCode(-1988257592)) {
                                TreeWithGraphQL treeWithGraphQLA028 = l7k.A02(175122234);
                                if (treeWithGraphQLA028 != null) {
                                    treeWithGraphQLA01 = treeWithGraphQLA028.A01(-700381320);
                                    C24750yX.A0G(treeWithGraphQLA01, 1);
                                }
                                ephemeralityTypeMetadata = new EphemeralityTypeMetadata(Integer.valueOf(treeWithGraphQLA01.A00(-1988257592)));
                            }
                        }
                        c35821ggA002.A02(anonymousClass2892, ephemeralityTypeMetadata);
                        c35821ggA002.A02(MarketplaceBuyerResponsivenessMetadata.A02, z ? new MarketplaceBuyerResponsivenessMetadata(treeWithGraphQLA014.A00(-2090207396), treeWithGraphQLA014.A0E(-374353774)) : null);
                        c35821ggA002.A02(MsysThreadTypeMetadata.A01, num != null ? new MsysThreadTypeMetadata(num.intValue()) : null);
                        AnonymousClass289 anonymousClass2893 = PendingJoinRequestsCountMetadata.A01;
                        Long l8 = c5sn.A13;
                        c35821ggA002.A02(anonymousClass2893, l8 != null ? new PendingJoinRequestsCountMetadata(l8.longValue()) : null);
                        AnonymousClass289 anonymousClass2894 = CommunityEnablementMetadata.A03;
                        Integer num6 = c5sn.A0b;
                        C0K4 c0k4 = EnumC50832Ma.A00;
                        if (((Map) c0k4.getValue()).get(num6) != null) {
                            EnumC50832Ma enumC50832Ma = (EnumC50832Ma) ((Map) c0k4.getValue()).get(num6);
                            AnonymousClass066.A00(enumC50832Ma);
                            Boolean bool2 = c5sn.A0W;
                            communityEnablementMetadata = new CommunityEnablementMetadata(enumC50832Ma, bool2 != null ? bool2.booleanValue() : false);
                        } else {
                            communityEnablementMetadata = null;
                        }
                        c35821ggA002.A02(anonymousClass2894, communityEnablementMetadata);
                        AnonymousClass289 anonymousClass2895 = CommunityTakeDownMetadata.A03;
                        Integer num7 = c5sn.A0d;
                        C0K4 c0k42 = EnumC50842Md.A00;
                        if (((Map) c0k42.getValue()).get(num7) != null) {
                            EnumC50842Md enumC50842Md = (EnumC50842Md) ((Map) c0k42.getValue()).get(num7);
                            AnonymousClass066.A00(enumC50842Md);
                            communityTakeDownMetadata = new CommunityTakeDownMetadata(enumC50842Md);
                        } else {
                            communityTakeDownMetadata = null;
                        }
                        c35821ggA002.A02(anonymousClass2895, communityTakeDownMetadata);
                        AnonymousClass289 anonymousClass2896 = CommunityInviteStatusMetadata.A02;
                        Integer num8 = c5sn.A0c;
                        c35821ggA002.A02(anonymousClass2896, (num8 == null || num == null || !((iIntValue = num.intValue()) == 17 || iIntValue == 18)) ? null : new CommunityInviteStatusMetadata(c5sn.A0v, num8.intValue()));
                        AnonymousClass289 anonymousClass2897 = BusinessThreadInitiatorMetadata.A01;
                        if (threadMetadata != null) {
                            L7K l7k3 = threadMetadata.A00;
                            BusinessThreadInitiatorMetadata businessThreadInitiatorMetadata = l7k3.A0B(-1238513344) != null ? new BusinessThreadInitiatorMetadata(l7k3.A0B(-1238513344)) : null;
                            c35821ggA002.A02(anonymousClass2897, businessThreadInitiatorMetadata);
                            AnonymousClass289 anonymousClass2898 = CcDeprecationComposerBlockMetadata.A06;
                            if (threadMetadata != null && z3 && (treeWithGraphQLA02 = threadMetadata.A00.A02(930903576)) != null) {
                                C24750yX.A0G(treeWithGraphQLA02.A01(1223088227), 1);
                                ccDeprecationComposerBlockMetadata = new CcDeprecationComposerBlockMetadata(treeWithGraphQLA013.A0B(-815905284), treeWithGraphQLA013.A0B(1082060480), treeWithGraphQLA013.A0B(-546384996), treeWithGraphQLA013.A0B(-1957286624), treeWithGraphQLA013.A0B(-47177258), treeWithGraphQLA013.A0B(110371416));
                            }
                            c35821ggA002.A02(anonymousClass2898, ccDeprecationComposerBlockMetadata);
                            c2mq.A0B(c35821ggA002.A00());
                            c2mq.A1L = Boolean.valueOf(threadMetadata != null && threadMetadata.A00.A0C(736036101));
                            c2mq.A23 = c5sn.A1O;
                            String str6 = user2.A17;
                            c2mq.A1r = str6;
                            if (str6 != null) {
                                c2mq.A1V = c5sn.A0q;
                                c2mq.A01 = c5sn.A0Y.intValue();
                                String str7 = c5sn.A1H;
                                int i7 = c5sn.A0D;
                                Integer numValueOf5 = Integer.valueOf(i7);
                                if (str7 != null && !str7.isEmpty()) {
                                    if (numValueOf5 == null || i7 == 0) {
                                        c2mq.A21 = str7;
                                    } else {
                                        c2mq.A1i = str7;
                                    }
                                }
                                A04(c2mq, num);
                                Integer num9 = c5sn.A0Z;
                                if (num9 != null) {
                                    switch (num9.intValue()) {
                                        case 0:
                                            strA00 = "can_unsend";
                                            break;
                                        case 1:
                                            strA00 = "deny_for_specific_ids";
                                            break;
                                        case 2:
                                            strA00 = AbstractC165597oP.A00(180);
                                            break;
                                        case 3:
                                            strA00 = "deny_if_thread_contains_work_user";
                                            break;
                                        case 4:
                                            strA00 = "deny_if_page_thread";
                                            break;
                                        case 5:
                                            strA00 = "deny_if_marketplace_thread";
                                            break;
                                        case 6:
                                            strA00 = "deny_if_cannot_load_thread";
                                            break;
                                        default:
                                            strA00 = null;
                                            break;
                                    }
                                    c2mq.A25 = strA00;
                                }
                                if (enumC28011By.A03()) {
                                    HashSet hashSetA0x = AnonymousClass001.A0x();
                                    ImmutableList immutableListM410of = ImmutableList.m410of();
                                    if (!hashSetA0x.contains("connectivityStatus")) {
                                        hashSetA0x = C18O.A0s("connectivityStatus", hashSetA0x);
                                    }
                                    c2mq.A0u = new ThreadConnectivityData(immutableListM410of, "UNCONNECTED", null, "", hashSetA0x);
                                }
                                Long l9 = c5sn.A14;
                                if (l9 != null) {
                                    c2mq.A0J = l9.longValue();
                                }
                                Long l10 = c5sn.A15;
                                if (l10 != null) {
                                    c2mq.A0K = l10.longValue();
                                }
                                Integer num10 = c5sn.A0l;
                                if (num10 != null) {
                                    int iIntValue3 = num10.intValue();
                                    c2mq.A0K(iIntValue3 != 1 ? iIntValue3 != 2 ? iIntValue3 != 3 ? "UNSET_OR_UNRECOGNIZED_ENUM_VALUE" : ECE.A00(43) : "REVEALABLE" : "CLEAR");
                                }
                                String str8 = c5sn.A1E;
                                c2mq.A0d = str8 != null ? new MessageDraft(ImmutableList.m410of(), str8, new ArrayList(), str8.length(), -1L) : null;
                                C5SJ c5sj = c5sn.A0R;
                                if (c5sj == null) {
                                    Integer num11 = c5sn.A0o;
                                    if (num11 != null) {
                                        C56772gW c56772gW = new C56772gW();
                                        c56772gW.A08 = num11.intValue();
                                        ThreadThemeInfo threadThemeInfo = new ThreadThemeInfo(c56772gW);
                                        c56742gS = new C56742gS();
                                        c56742gS.A00(threadThemeInfo);
                                    }
                                    c5Xf = c5sn.A0Q;
                                    if (c5Xf != null) {
                                        ImmutableMap.Builder builder4 = new ImmutableMap.Builder();
                                        for (int i8 = 0; i8 < c5Xf.mResultSet.getCount(); i8++) {
                                            if (c5Xf.mResultSet.getString(i8, 1) != null) {
                                                String string8 = c5Xf.mResultSet.getString(i8, 1);
                                                String string9 = c5Xf.mResultSet.getString(i8, 1);
                                                C2N6.A07(string9, "key");
                                                String string10 = c5Xf.mResultSet.getString(i8, 2);
                                                C2N6.A07(string10, "value");
                                                builder4.put(string8, new ThreadThemePayload(c5Xf.mResultSet.getLong(i8, 3), string9, 0L, string10));
                                            }
                                        }
                                        c2mq.A0G(builder4.build());
                                    }
                                    if (!threadKeyA05.A1M()) {
                                        A03(c2mq, c5sn.A0X, c5sn.A0V, c5sn.A1J, c5sn.A1I, c5sn.A05, c5sn.A06, c5sn.A0F);
                                    } else if (zA0a) {
                                        Long l11 = c5sn.A0y;
                                        if (l11 != null && (l = c5sn.A0x) != null) {
                                            c2mq.A0Z = new EventData(l.longValue(), l11.longValue());
                                        }
                                        c2mq.A1j = c5sn.A1A;
                                        String str9 = c5sn.A1B;
                                        String str10 = c5sn.A1C;
                                        Long l12 = c5sn.A0w;
                                        String strA032 = c0c9.A03(Long.valueOf(l12 == null ? 0L : l12.longValue()), str9, str10);
                                        if (!TextUtils.isEmpty(strA032)) {
                                            if (strA032 != null) {
                                                try {
                                                    uriA042 = C0C4.A04(strA032);
                                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                                }
                                            }
                                            c2mq.A0Q = uriA042;
                                        }
                                        A02(c2mq, c5sn.A0X, c5sn.A0V, c5sn.A0j, c5sn.A0u, c5sn.A0r, c5sn.A1J, c5sn.A1I, c5sn.A06, c5sn.A05, c5sn.A0F);
                                        c2mq.A0H(C7BS.A00.A00(c5sn.A0a, num));
                                    }
                                    l2 = c5sn.A0u;
                                    if (l2 != null) {
                                        c2mq.A06 = l2.longValue();
                                    }
                                    l3 = c5sn.A16;
                                    if (l3 != null) {
                                        c2mq.A0h = ThreadKey.A09(l3.longValue());
                                    }
                                    return new C2N5(new ThreadSummary(c2mq), ImmutableList.m410of(), ImmutableMap.copyOf((Map) map2));
                                }
                                c56742gS = new C56742gS();
                                ImmutableMap.Builder builder5 = new ImmutableMap.Builder();
                                for (int i9 = 0; i9 < c5sj.mResultSet.getCount(); i9++) {
                                    if (AbstractC114135Xg.A03(c5sj.mResultSet.getInteger(i9, 8)) == "NORMAL") {
                                        c56742gS.A00(AbstractC114135Xg.A01(c0c9, c5sj, i9));
                                    } else if (AbstractC114135Xg.A03(c5sj.mResultSet.getInteger(i9, 8)) == "DARK") {
                                        c56742gS.A00 = AbstractC114135Xg.A01(c0c9, c5sj, i9);
                                    }
                                    ThreadThemeInfo threadThemeInfoA01 = AbstractC114135Xg.A01(c0c9, c5sj, i9);
                                    if (!TextUtils.isEmpty(threadThemeInfoA01.A0l)) {
                                        builder5.put(threadThemeInfoA01.A0l, threadThemeInfoA01);
                                    }
                                }
                                c56742gS.A01(builder5.build());
                                c2mq.A0C(new CompositeThreadThemeInfo(c56742gS));
                                c5Xf = c5sn.A0Q;
                                if (c5Xf != null) {
                                }
                                if (!threadKeyA05.A1M()) {
                                }
                                l2 = c5sn.A0u;
                                if (l2 != null) {
                                }
                                l3 = c5sn.A16;
                                if (l3 != null) {
                                }
                                return new C2N5(new ThreadSummary(c2mq), ImmutableList.m410of(), ImmutableMap.copyOf((Map) map2));
                            }
                            C2N6.A07(str6, "loggedInUserId");
                        }
                    }
                } else {
                    int iIntValue4 = num4.intValue();
                    if (iIntValue4 == 1) {
                        c2mt = C2MT.A04;
                    } else if (iIntValue4 == 2) {
                        c2mt = C2MT.A05;
                    }
                    c2mq.A0A(c2mt);
                    Long l72 = c5sn.A0z;
                    c2mq.A0E = l72 != null ? 0L : l72.longValue();
                    bool = c5sn.A0U;
                    if (bool == null) {
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:438:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0681 A[PHI: r2
      0x0681: PHI (r2v34 java.lang.String) = (r2v33 java.lang.String), (r2v35 java.lang.String) binds: [B:652:0x0669, B:658:0x067f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:670:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x0710  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2N5 A09(C50802Ls c50802Ls, List list, Map map) throws Resources.NotFoundException {
        int iIntValue;
        boolean z;
        C2MT c2mt;
        boolean z2;
        boolean z3;
        CommunityEnablementMetadata communityEnablementMetadata;
        CommunityTakeDownMetadata communityTakeDownMetadata;
        SingleUnreadCommunityChannelMetadata singleUnreadCommunityChannelMetadata;
        LimitSharingMetadata limitSharingMetadata;
        EphemeralityTypeMetadata ephemeralityTypeMetadata;
        boolean z4;
        EnumC50882Mq enumC50882Mq;
        ParticipantInfo participantInfo;
        String str;
        UserKey userKey;
        L7K l7k;
        TreeWithGraphQL treeWithGraphQLA02;
        Boolean bool;
        String str2;
        TreeWithGraphQL treeWithGraphQLA022;
        int iIntValue2;
        C2MA c2ma;
        ParticipantInfo participantInfoA00;
        C2LD c2ldA00;
        User user;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        InterfaceC12750aj interfaceC12750aj = this.A02;
        User user2 = (User) interfaceC12750aj.get();
        HashMap map2 = new HashMap();
        ImmutableList.Builder builder = ImmutableList.builder();
        ThreadKey threadKeyA06 = A06(c50802Ls);
        String string = c50802Ls.A1W;
        if (string == null) {
            string = this.A01.getString(2132022515);
        }
        Iterator it = list.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            C50792Lr c50792Lr = (C50792Lr) it.next();
            String str3 = c50792Lr.A0A;
            User user3 = (User) interfaceC12750aj.get();
            if (user3 != null && user3.A17.equals(str3)) {
                z5 = true;
            }
            Long lValueOf = Long.valueOf(Long.parseLong(str3));
            if (map == null || (user = (User) map.get(lValueOf)) == null) {
                C79113lz c79113lz = new C79113lz();
                c79113lz.A0A = UserKey.A01(str3);
                Integer num = c50792Lr.A05;
                if (num == null) {
                    c2ma = C2MA.NOT_BLOCKED;
                    c79113lz.A09 = c2ma;
                    c79113lz.A0E = c50792Lr.A0B;
                    c79113lz.A01(c50792Lr.A06);
                    c79113lz.A02(c50792Lr.A09);
                    participantInfoA00 = c79113lz.A00();
                } else {
                    int iIntValue3 = num.intValue();
                    if (iIntValue3 == 1) {
                        c2ma = C2MA.BLOCKED_ON_MESSENGER;
                    } else if (iIntValue3 == 2) {
                        c2ma = C2MA.FULLY_BLOCKED;
                    }
                    c79113lz.A09 = c2ma;
                    c79113lz.A0E = c50792Lr.A0B;
                    c79113lz.A01(c50792Lr.A06);
                    c79113lz.A02(c50792Lr.A09);
                    participantInfoA00 = c79113lz.A00();
                }
            } else {
                participantInfoA00 = A01(user, null, null, 0L, 0L);
            }
            C2ME c2me = new C2ME();
            c2me.A01(participantInfoA00);
            c2me.A02(C2MF.A00(Integer.valueOf(c50792Lr.A00)));
            c2me.A01 = c50792Lr.A03;
            long j = c50792Lr.A04;
            c2me.A02 = j;
            c2me.A03 = j;
            c2me.A04 = c50792Lr.A02;
            c2me.A0H = c50792Lr.A0F;
            c2me.A0C = c50792Lr.A0D;
            c2me.A04(C2MF.A02(Integer.valueOf(c50792Lr.A01)));
            Integer num2 = c50792Lr.A07;
            if (num2 == null || (c2ldA00 = C2MH.A00(num2)) == null) {
                c2ldA00 = C2LD.A0L;
            }
            c2me.A03(c2ldA00);
            ThreadParticipant threadParticipant = new ThreadParticipant(c2me);
            map2.put(str3, threadParticipant);
            builder.add((Object) threadParticipant);
        }
        String str4 = c50802Ls.A1D;
        Long l = c50802Ls.A0l;
        String string2 = l == null ? null : Long.toString(l.longValue());
        HashMap map3 = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C50792Lr c50792Lr2 = (C50792Lr) it2.next();
            String str5 = c50792Lr2.A0C;
            if (str5 != null) {
                map3.put(c50792Lr2.A0A, str5);
            }
        }
        ThreadCustomization threadCustomization = new ThreadCustomization(new NicknamesMap(map3), string2, str4);
        Long l2 = c50802Ls.A0w;
        AnonymousClass066.A00(l2);
        NotificationSetting notificationSettingA00 = C2MM.A00(C2ML.A00(l2.longValue()));
        Long l3 = c50802Ls.A0v;
        AnonymousClass066.A00(l3);
        NotificationSetting notificationSettingA002 = C2MM.A00(C2ML.A00(l3.longValue()));
        int i = c50802Ls.A0D;
        Integer numValueOf = Integer.valueOf(i);
        String str6 = c50802Ls.A18;
        Enum enumA00 = str6 != null ? EnumHelper.A00(str6, C2MO.A0B) : C2MO.A0B;
        int i2 = c50802Ls.A0C;
        Integer numValueOf2 = Integer.valueOf(i2);
        boolean zA0a = ThreadKey.A0a(threadKeyA06);
        boolean z6 = true;
        if (zA0a || A04.contains(numValueOf2) ? numValueOf2 == null || A03.contains(numValueOf2) : enumA00 == C2MO.A0C) {
            z6 = false;
        }
        Uri uriA04 = null;
        int i3 = c50802Ls.A07;
        Integer numValueOf3 = Integer.valueOf(i3);
        String strA00 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        if (numValueOf3 != null) {
            if (i3 == 0) {
                strA00 = "NO_ONGOING_CALL";
            } else if (i3 == 1) {
                strA00 = C18M.A00(126);
            } else if (i3 == 2) {
                strA00 = C18M.A00(40);
            } else if (i3 == 3) {
                strA00 = "VIDEO_1_TO_1_CALL";
            } else if (i3 == 4) {
                strA00 = "AUDIO_1_TO_1_CALL";
            }
        }
        ThreadRtcCallInfoData threadRtcCallInfoData = new ThreadRtcCallInfoData((Long) null, strA00, (String) null, c50802Ls.A1I, c50802Ls.A1n);
        C2MQ c2mq = new C2MQ();
        c2mq.A02(threadKeyA06);
        String str7 = c50802Ls.A1E;
        Preconditions.checkNotNull(str7);
        c2mq.A0c = EnumC28011By.A01(str7);
        c2mq.A1s = string;
        long j2 = c50802Ls.A0H;
        boolean zA1I = threadKeyA06.A1I();
        c2mq.A0g = zA1I ? ThreadKey.A05(j2) : ThreadKey.A09(j2);
        c2mq.A1u = c50802Ls.A1L;
        c2mq.A07(threadCustomization);
        c2mq.A05(notificationSettingA00);
        c2mq.A04(notificationSettingA002);
        c2mq.A2W = z6;
        c2mq.A29 = z5;
        long j3 = c50802Ls.A0F;
        c2mq.A0N = j3;
        c2mq.A0I = j3;
        c2mq.A0C = c50802Ls.A0G;
        c2mq.A0D(builder.build());
        c2mq.A2O = true;
        Integer num3 = c50802Ls.A0d;
        Integer num4 = c50802Ls.A0c;
        c2mq.A2A = (num3 != null && ((iIntValue2 = num3.intValue()) == 4 || iIntValue2 == 5)) || (num4 != null && ((iIntValue = num4.intValue()) == 5 || iIntValue == 6));
        c2mq.A0O = numValueOf == null ? 0L : i;
        boolean z7 = true;
        if ((num3 == null || num3.intValue() != 1) && (num4 == null || num4.intValue() != 1)) {
            z7 = false;
        }
        c2mq.A2G = z7;
        c2mq.A2V = c50802Ls.A1j;
        c2mq.A2L = c50802Ls.A1e;
        c2mq.A2M = c50802Ls.A1f;
        c2mq.A1Z = c50802Ls.A0r;
        c2mq.A2E = c50802Ls.A1d;
        c2mq.A1a = c50802Ls.A0s;
        long j4 = c50802Ls.A0E;
        c2mq.A1l = j4 == 0 ? null : Long.toString(j4);
        c2mq.A2U = c50802Ls.A03 > 0;
        c2mq.A13 = Capabilities.A01.A03(new long[]{c50802Ls.A0J, c50802Ls.A0K, c50802Ls.A0L, c50802Ls.A0M, c50802Ls.A0N});
        c2mq.A08(threadRtcCallInfoData);
        c2mq.A1T = c50802Ls.A0g;
        c2mq.A1h = c50802Ls.A17;
        Boolean bool2 = c50802Ls.A0P;
        if (bool2 != null) {
            z = bool2.booleanValue();
        }
        c2mq.A2F = z;
        c2mq.A1P = C2MR.A00(Integer.valueOf(c50802Ls.A01));
        Long l4 = c50802Ls.A0u;
        c2mq.A0E = l4 != null ? l4.longValue() : 0L;
        c2mq.A2X = c50802Ls.A1k;
        c2mq.A2Y = c50802Ls.A1l;
        c2mq.A1Y = c50802Ls.A14;
        Integer num5 = c50802Ls.A0h;
        if (num5 == null) {
            c2mt = C2MT.A03;
        } else {
            int iIntValue4 = num5.intValue();
            if (iIntValue4 == 1) {
                c2mt = C2MT.A04;
            } else if (iIntValue4 == 2) {
                c2mt = C2MT.A05;
            }
        }
        c2mq.A0A(c2mt);
        c2mq.A1g = c50802Ls.A1S;
        TreeWithGraphQL treeWithGraphQLA01 = null;
        TreeWithGraphQL treeWithGraphQLA012 = null;
        TreeWithGraphQL treeWithGraphQLA013 = null;
        TreeWithGraphQL treeWithGraphQLA014 = null;
        ThreadMetadata threadMetadata = c50802Ls.A0O;
        BusinessThreadInitiatorMetadata businessThreadInitiatorMetadata = null;
        if (threadMetadata == null || (treeWithGraphQLA022 = threadMetadata.A00.A02(-1104702842)) == null) {
            z2 = false;
            z3 = false;
        } else {
            TreeWithGraphQL treeWithGraphQLA015 = treeWithGraphQLA022.A01(-2092665867);
            C24750yX.A0G(treeWithGraphQLA015, 1);
            TreeWithGraphQL treeWithGraphQLA023 = treeWithGraphQLA015.A02(983597686);
            if (treeWithGraphQLA023 != null) {
                treeWithGraphQLA014 = treeWithGraphQLA023.A01(-1879690805);
                C24750yX.A0G(treeWithGraphQLA014, 1);
                z2 = true;
            } else {
                z2 = false;
            }
            TreeWithGraphQL treeWithGraphQLA024 = treeWithGraphQLA015.A02(340047371);
            if (treeWithGraphQLA024 != null) {
                treeWithGraphQLA013 = treeWithGraphQLA024.A01(1891634454);
                C24750yX.A0G(treeWithGraphQLA013, 1);
                z3 = true;
            } else {
                z3 = false;
            }
        }
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C35821gg c35821ggA00 = C35811gf.A00();
        c35821ggA00.A02(MarketplaceRatingsMetadata.A02, z2 ? new MarketplaceRatingsMetadata(treeWithGraphQLA014.A00(-331154451), treeWithGraphQLA014.A0E(-2001122949)) : null);
        c35821ggA00.A02(MarketplaceBuyerResponsivenessMetadata.A02, z3 ? new MarketplaceBuyerResponsivenessMetadata(treeWithGraphQLA013.A00(-2090207396), treeWithGraphQLA013.A0E(-374353774)) : null);
        c35821ggA00.A02(MsysThreadTypeMetadata.A01, new MsysThreadTypeMetadata(i2));
        AnonymousClass289 anonymousClass289 = PendingJoinRequestsCountMetadata.A01;
        Long l5 = c50802Ls.A10;
        c35821ggA00.A02(anonymousClass289, l5 != null ? new PendingJoinRequestsCountMetadata(l5.longValue()) : null);
        AnonymousClass289 anonymousClass2892 = CommunityEnablementMetadata.A03;
        Integer num6 = c50802Ls.A0W;
        C0K4 c0k4 = EnumC50832Ma.A00;
        if (((Map) c0k4.getValue()).get(num6) != null) {
            EnumC50832Ma enumC50832Ma = (EnumC50832Ma) ((Map) c0k4.getValue()).get(num6);
            AnonymousClass066.A00(enumC50832Ma);
            Boolean bool3 = c50802Ls.A0R;
            communityEnablementMetadata = new CommunityEnablementMetadata(enumC50832Ma, bool3 != null ? bool3.booleanValue() : false);
        } else {
            communityEnablementMetadata = null;
        }
        c35821ggA00.A02(anonymousClass2892, communityEnablementMetadata);
        AnonymousClass289 anonymousClass2893 = CommunityTakeDownMetadata.A03;
        Integer num7 = c50802Ls.A0Y;
        C0K4 c0k42 = EnumC50842Md.A00;
        if (((Map) c0k42.getValue()).get(num7) != null) {
            EnumC50842Md enumC50842Md = (EnumC50842Md) ((Map) c0k42.getValue()).get(num7);
            AnonymousClass066.A00(enumC50842Md);
            communityTakeDownMetadata = new CommunityTakeDownMetadata(enumC50842Md);
        } else {
            communityTakeDownMetadata = null;
        }
        c35821ggA00.A02(anonymousClass2893, communityTakeDownMetadata);
        AnonymousClass289 anonymousClass2894 = SingleUnreadCommunityChannelMetadata.A01;
        Long l6 = c50802Ls.A15;
        if (l6 != null) {
            C2MQ c2mq2 = new C2MQ();
            c2mq2.A02(ThreadKey.A05(l6.longValue()));
            c2mq2.A0g = ThreadKey.A09(Long.parseLong(c50802Ls.A1V));
            Long l7 = c50802Ls.A0n;
            c2mq2.A06 = l7 != null ? l7.longValue() : 0L;
            c2mq2.A0c = EnumC28011By.A0E;
            singleUnreadCommunityChannelMetadata = new SingleUnreadCommunityChannelMetadata(new ThreadSummary(c2mq2));
        } else {
            singleUnreadCommunityChannelMetadata = null;
        }
        c35821ggA00.A02(anonymousClass2894, singleUnreadCommunityChannelMetadata);
        AnonymousClass289 anonymousClass2895 = CommunityMutedMetadata.A01;
        Long l8 = c50802Ls.A0p;
        c35821ggA00.A02(anonymousClass2895, (l8 == null || i2 != 17) ? null : new CommunityMutedMetadata(l8.longValue()));
        AnonymousClass289 anonymousClass2896 = CommunityInviteStatusMetadata.A02;
        Integer num8 = c50802Ls.A0X;
        c35821ggA00.A02(anonymousClass2896, (num8 == null || !(i2 == 17 || i2 == 18)) ? null : new CommunityInviteStatusMetadata(c50802Ls.A0o, num8.intValue()));
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        c35821ggA00.A02(SnippetAttributionMetadata.A01, (!mobileConfigUnsafeContext.Ac4(36318990788672354L) || (str2 = c50802Ls.A1Q) == null) ? null : new SnippetAttributionMetadata(str2));
        c35821ggA00.A02(VerifiedAttributionMetadata.A00, (mobileConfigUnsafeContext.Ac4(36318990788672354L) && (bool = c50802Ls.A0U) != null && bool.booleanValue()) ? VerifiedAttributionMetadata.A01 : null);
        AnonymousClass289 anonymousClass2897 = LimitSharingMetadata.A01;
        if (mobileConfigUnsafeContext.AcD(C1DO.A0A, 36325484769925666L) && c50802Ls.A1c && threadMetadata != null) {
            L7K l7k2 = threadMetadata.A00;
            if (l7k2.hasFieldValueByHashCode(736036101)) {
                limitSharingMetadata = new LimitSharingMetadata(l7k2.A0C(736036101));
            }
        } else {
            limitSharingMetadata = null;
        }
        c35821ggA00.A02(anonymousClass2897, limitSharingMetadata);
        AnonymousClass289 anonymousClass2898 = EphemeralityTypeMetadata.A01;
        if (!c50802Ls.A1c || threadMetadata == null || (treeWithGraphQLA02 = (l7k = threadMetadata.A00).A02(175122234)) == null) {
            ephemeralityTypeMetadata = null;
        } else {
            C24750yX.A0G(treeWithGraphQLA02.A01(-700381320), 1);
            TreeWithGraphQL treeWithGraphQLA025 = l7k.A02(175122234);
            if (treeWithGraphQLA025 != null) {
                treeWithGraphQLA012 = treeWithGraphQLA025.A01(-700381320);
                C24750yX.A0G(treeWithGraphQLA012, 1);
            }
            if (treeWithGraphQLA012.hasFieldValueByHashCode(-1988257592)) {
                TreeWithGraphQL treeWithGraphQLA026 = l7k.A02(175122234);
                if (treeWithGraphQLA026 != null) {
                    treeWithGraphQLA01 = treeWithGraphQLA026.A01(-700381320);
                    C24750yX.A0G(treeWithGraphQLA01, 1);
                }
                ephemeralityTypeMetadata = new EphemeralityTypeMetadata(Integer.valueOf(treeWithGraphQLA01.A00(-1988257592)));
            }
        }
        c35821ggA00.A02(anonymousClass2898, ephemeralityTypeMetadata);
        AnonymousClass289 anonymousClass2899 = BusinessThreadInitiatorMetadata.A01;
        if (threadMetadata != null) {
            L7K l7k3 = threadMetadata.A00;
            if (l7k3.A0B(-1238513344) != null) {
                businessThreadInitiatorMetadata = new BusinessThreadInitiatorMetadata(l7k3.A0B(-1238513344));
            }
        }
        c35821ggA00.A02(anonymousClass2899, businessThreadInitiatorMetadata);
        c2mq.A0B(c35821ggA00.A00());
        c2mq.A1d = c50802Ls.A0y;
        c2mq.A02 = c50802Ls.A04;
        c2mq.A1Q = Integer.valueOf(c50802Ls.A05);
        if (threadMetadata != null) {
            z4 = threadMetadata.A00.A0C(736036101);
        }
        c2mq.A1L = Boolean.valueOf(z4);
        Integer num9 = c50802Ls.A0e;
        c2mq.A1R = Integer.valueOf(num9 == null ? 0 : num9.intValue());
        c2mq.A1O = c50802Ls.A0a;
        String str8 = c50802Ls.A1O;
        c2mq.A1F = str8 == null ? null : ImmutableList.copyOf(str8.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
        String str9 = c50802Ls.A1M;
        c2mq.A1D = str9 == null ? null : ImmutableList.copyOf(str9.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
        String str10 = c50802Ls.A1N;
        c2mq.A1E = str10 == null ? null : ImmutableList.copyOf(str10.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
        String str11 = user2.A17;
        c2mq.A1r = str11;
        if (str11 == null) {
            C2N6.A07(str11, "loggedInUserId");
            throw C0RU.createAndThrow();
        }
        c2mq.A2S = c50802Ls.A1i;
        c2mq.A2Q = c50802Ls.A1g;
        c2mq.A1c = c50802Ls.A0x;
        c2mq.A23 = c50802Ls.A1Z;
        c2mq.A2R = c50802Ls.A1h;
        c2mq.A1V = c50802Ls.A0j;
        c2mq.A01 = c50802Ls.A00;
        Long l9 = c50802Ls.A0t;
        long jLongValue = l9 != null ? l9.longValue() : 0L;
        String str12 = c50802Ls.A1H;
        if (str12 == null) {
            enumC50882Mq = EnumC50882Mq.A03;
        } else if (str12.equals("xma_rtc_missed_audio")) {
            enumC50882Mq = EnumC50882Mq.A07;
        } else if (str12.equals("xma_rtc_missed_video")) {
            enumC50882Mq = EnumC50882Mq.A06;
        }
        EnumC50882Mq enumC50882Mq2 = EnumC50882Mq.A03;
        if (enumC50882Mq != enumC50882Mq2) {
            c2mq.A0B = jLongValue;
            c2mq.A2P = enumC50882Mq == EnumC50882Mq.A06;
            if (j3 > jLongValue) {
                enumC50882Mq = enumC50882Mq2;
            }
        }
        c2mq.A09(enumC50882Mq);
        String str13 = c50802Ls.A1C;
        c2mq.A0d = str13 != null ? new MessageDraft(ImmutableList.m410of(), str13, new ArrayList(), str13.length(), -1L) : null;
        A04(c2mq, numValueOf2);
        if (EnumC28011By.A01(str7).A03()) {
            HashSet hashSet = new HashSet();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            if (!hashSet.contains("connectivityStatus")) {
                HashSet hashSet2 = new HashSet(hashSet);
                hashSet = hashSet2;
                hashSet2.add("connectivityStatus");
            }
            c2mq.A0u = new ThreadConnectivityData(immutableListM410of, "UNCONNECTED", null, "", hashSet);
        }
        Integer num10 = c50802Ls.A0i;
        if (num10 != null) {
            C56772gW c56772gW = new C56772gW();
            c56772gW.A08 = num10.intValue();
            ThreadThemeInfo threadThemeInfo = new ThreadThemeInfo(c56772gW);
            C56742gS c56742gS = new C56742gS();
            c56742gS.A00(threadThemeInfo);
            c2mq.A0C(new CompositeThreadThemeInfo(c56742gS));
        }
        if (!ThreadKey.A0q(threadKeyA06)) {
            String str14 = (!threadKeyA06.A11() || mobileConfigUnsafeContext.Ac4(36315739491674264L)) ? c50802Ls.A1X : null;
            C0C9 c0c9 = this.A00;
            String str15 = c50802Ls.A1Y;
            Long l10 = c50802Ls.A16;
            String strA03 = c0c9.A03(Long.valueOf(l10 == null ? 0L : l10.longValue()), str14, str15);
            if (strA03 != null) {
                if (!strA03.startsWith("contact://") && !threadKeyA06.A12() && !threadKeyA06.A1O()) {
                    Uri uriA042 = null;
                    try {
                        uriA042 = C0C4.A04(strA03);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    c2mq.A0S = uriA042;
                }
            } else if (!zA1I) {
                String str16 = c50802Ls.A1J;
                String str17 = c50802Ls.A1K;
                Long l11 = c50802Ls.A0z;
                strA03 = c0c9.A03(Long.valueOf(l11 == null ? 0L : l11.longValue()), str16, str17);
                if (strA03 != null) {
                }
            }
        }
        String str18 = c50802Ls.A1P;
        if (str18 != null && !str18.isEmpty()) {
            if (c50802Ls.A02 != 0) {
                c2mq.A1i = str18;
            } else {
                ThreadParticipant threadParticipant2 = (ThreadParticipant) map2.get(c50802Ls.A1R);
                if (threadParticipant2 != null) {
                    participantInfo = threadParticipant2.A05;
                    if (participantInfo != null && (userKey = participantInfo.A0G) != null) {
                        str = userKey.f3830id;
                    }
                    c2mq.A0e = participantInfo;
                    c2mq.A21 = A0A(c50802Ls, str18, str.equals(user2.A0l.getId()));
                } else {
                    participantInfo = null;
                }
                str = "";
                c2mq.A0e = participantInfo;
                c2mq.A21 = A0A(c50802Ls, str18, str.equals(user2.A0l.getId()));
            }
        }
        if (threadKeyA06.A11()) {
            C50902Mt c50902Mt = new C50902Mt();
            c50902Mt.A0C = "CHAT_V2";
            c2mq.A03(new GroupThreadData(c50902Mt));
        } else if (threadKeyA06.A1M()) {
            A03(c2mq, c50802Ls.A0T, false, c50802Ls.A1U, c50802Ls.A1T, c50802Ls.A1F, c50802Ls.A1G, c50802Ls.A0A);
        } else if (zA0a) {
            A02(c2mq, c50802Ls.A0T, c50802Ls.A0Q, c50802Ls.A0b, c50802Ls.A0n, c50802Ls.A0k, c50802Ls.A1U, c50802Ls.A1T, c50802Ls.A1G, c50802Ls.A1F, c50802Ls.A0A);
            c2mq.A0H(C7BS.A00.A00(c50802Ls.A0V, numValueOf2));
        }
        Long l12 = c50802Ls.A0n;
        if (l12 != null) {
            c2mq.A06 = l12.longValue();
        }
        String str19 = c50802Ls.A19;
        if (str19 != null) {
            c2mq.A1j = str19;
        }
        C0C9 c0c92 = this.A00;
        String str20 = c50802Ls.A1A;
        String str21 = c50802Ls.A1B;
        Long l13 = c50802Ls.A0q;
        String strA032 = c0c92.A03(Long.valueOf(l13 == null ? 0L : l13.longValue()), str20, str21);
        if (!TextUtils.isEmpty(strA032)) {
            if (strA032 != null) {
                try {
                    uriA04 = C0C4.A04(strA032);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
            }
            c2mq.A0Q = uriA04;
        }
        if (c50802Ls.A0Z != null) {
            c2mq.A0F = r1.intValue() * 1000;
        }
        Long l14 = c50802Ls.A13;
        if (l14 != null) {
            c2mq.A0h = ThreadKey.A09(l14.longValue());
        }
        if ("sponsored_message_impression".equals(c50802Ls.A1b)) {
            c2mq.A1f = c50802Ls.A1a;
        }
        ThreadFullnessState threadFullnessState = (ThreadFullnessState) ((Map) ThreadFullnessState.A00.getValue()).get(Integer.valueOf(c50802Ls.A09));
        if (threadFullnessState == null) {
            threadFullnessState = ThreadFullnessState.A04;
        }
        c2mq.A0Y = threadFullnessState;
        C2MQ.A00(c2mq, "threadFullnessState");
        Long l15 = c50802Ls.A11;
        if (l15 != null) {
            c2mq.A0J = l15.longValue();
        }
        Long l16 = c50802Ls.A12;
        if (l16 != null) {
            c2mq.A0K = l16.longValue();
        }
        Integer num11 = c50802Ls.A0f;
        if (num11 != null) {
            int iIntValue5 = num11.intValue();
            c2mq.A0K(iIntValue5 != 1 ? iIntValue5 != 2 ? iIntValue5 != 3 ? "UNSET_OR_UNRECOGNIZED_ENUM_VALUE" : ECE.A00(43) : "REVEALABLE" : "CLEAR");
        }
        return new C2N5(new ThreadSummary(c2mq));
    }

    public String A0A(C50802Ls c50802Ls, String str, boolean z) {
        return str;
    }
}

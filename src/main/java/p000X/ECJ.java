package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.DexStore;
import com.facebook.common.json.FbJsonField;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.analytics.perf.events.events.GroupInviteLinkOpen;
import com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment;
import com.facebook.messaging.ignore.IgnoreMessagesDialogFragment;
import com.facebook.messaging.integrity.frx.model.InfoItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.facebook.messaging.search.litho.listfragment.SearchListItemFragmentConfig;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.threadview.params.HighlightRange;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.notify.MessagesNotificationManager;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.xapp.messaging.matchedmessage.MessageMatchRange;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class ECJ {
    public static int A00(int i) {
        return Math.max(0, i);
    }

    public static int A01(Enum r1) {
        if (r1 != null) {
            return r1.ordinal();
        }
        return -1;
    }

    public static int A02(ByteBuffer byteBuffer, int i, int i2) {
        return byteBuffer.getInt(i + i2);
    }

    public static long A03(C34655Gd8 c34655Gd8) {
        ((GLI) c34655Gd8.A0A.A00.get()).A03.A00.get();
        return C3KG.A00();
    }

    @NeverInline
    public static Context A04(C1Ae c1Ae) {
        return (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
    }

    public static Bitmap A05(C2D2 c2d2) {
        Object objA09 = c2d2.A09();
        C24750yX.A0K(objA09, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableBitmap");
        return ((C2D5) objA09).A04;
    }

    public static C2R7 A06(EVq eVq, String str) {
        C2R7 c2r7 = new C2R7(str);
        c2r7.A0E("entry_point", eVq.A0C.A0C);
        String str2 = eVq.A0C.A09;
        if (str2 != null && str2.length() != 0) {
            c2r7.A0E("assoc_obj_fbid", str2);
            c2r7.A0E("assoc_obj_fbtype", "group");
        }
        return c2r7;
    }

    public static InterfaceC12540aG A07(A2P a2p, Object obj, AbstractMap abstractMap, boolean z) {
        abstractMap.put(obj, String.valueOf(z));
        return (InterfaceC12540aG) a2p.A00.get();
    }

    public static C62112rg A08() {
        return C1NF.A00((C1NF) ((InterfaceC12540aG) C272118f.A01(16518)), C1OD.A02, "messenger_bulk_action");
    }

    @NeverInline
    public static FbUserSession A09(Fragment fragment) {
        return ((C19p) C272118f.A01(66011)).A05(fragment);
    }

    public static FbUserSession A0A(C1Ae c1Ae) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(c1Ae.A00.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    public static FbJsonField A0B(Object obj, Map map) {
        return (FbJsonField) map.get(obj);
    }

    public static C99824lL A0C(GraphQlQueryParamSet graphQlQueryParamSet, C84803wu c84803wu) {
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        C1F6 c1f6 = new C1F6();
        c1f6.A08(110746355);
        c1f6.build();
        return new C99824lL(c84803wu);
    }

    public static C84803wu A0D(GraphQlCallInput graphQlCallInput, GraphQlQueryParamSet graphQlQueryParamSet) {
        graphQlQueryParamSet.A01(graphQlCallInput, "input");
        return new C84803wu(C31541EoS.class, "FBInstantGameCustomShareToThreadMutation", null, "input", "fbandroid", -520904691, 384, 2009550568L, 2009550568L, false, true);
    }

    public static C84803wu A0E(GraphQlQueryParamSet graphQlQueryParamSet) {
        String id = Calendar.getInstance().getTimeZone().getID();
        C24750yX.A0C(id);
        graphQlQueryParamSet.A06("user_timezone", id);
        return new C84803wu(C31456Emv.class, "BusinessCallingNuxImpressionStatusMutation", null, null, "fbandroid", 1711942153, 0, 1591323663L, 1591323663L, false, true);
    }

    public static C34331dm A0F(Object obj) {
        C24750yX.A0G(obj, 0);
        return (C34331dm) C272118f.A01(67365);
    }

    public static C101054ni A0G(C0M4 c0m4) {
        return (C101054ni) c0m4.get();
    }

    public static C100654n3 A0H(C0M4 c0m4) {
        return (C100654n3) c0m4.get();
    }

    public static Message A0I(Message message) {
        C5QF c5qf = new C5QF(message);
        c5qf.A04(EnumC114265Ym.GRAPH);
        return new Message(c5qf);
    }

    public static ThreadParticipant A0J(C79113lz c79113lz) {
        ParticipantInfo participantInfoA00 = c79113lz.A00();
        C2ME c2me = new C2ME();
        c2me.A01(participantInfoA00);
        return new ThreadParticipant(c2me);
    }

    public static C6HV A0K(ThreadKey threadKey, MontageComposerFragmentParams.Builder builder, MontageViewerFragment montageViewerFragment) {
        builder.A0D = C6HY.A02;
        builder.A05 = threadKey;
        C0M4 c0m4 = montageViewerFragment.A1I;
        builder.A04(AbstractC147896v0.A07((C81463qK) c0m4.get()));
        builder.A0A = C6HZ.A02;
        Preconditions.checkNotNull(montageViewerFragment.A06);
        C81463qK c81463qK = (C81463qK) c0m4.get();
        C6HV c6hv = C6HV.A0U;
        builder.A03(AbstractC147896v0.A08(c81463qK, c6hv));
        return c6hv;
    }

    public static C30290EGu A0L(MontageViewerFragment montageViewerFragment) {
        C30290EGu c30290EGu = (C30290EGu) montageViewerFragment.A1L.get();
        Preconditions.checkNotNull(montageViewerFragment.A06);
        return c30290EGu;
    }

    public static C30230EEb A0M(FN5 fn5) {
        String str = fn5.loggingName;
        C2N6.A07(str, "identifierString");
        SearchListItemFragmentConfig searchListItemFragmentConfig = new SearchListItemFragmentConfig(str);
        Bundle bundle = new Bundle();
        bundle.putParcelable(DexStore.CONFIG_FILENAME, searchListItemFragmentConfig);
        C30230EEb c30230EEb = new C30230EEb();
        c30230EEb.setArguments(bundle);
        return c30230EEb;
    }

    public static C34682Gda A0N(C0M4 c0m4) {
        return (C34682Gda) c0m4.get();
    }

    public static GQV A0O(C0M4 c0m4) {
        return (GQV) c0m4.get();
    }

    public static MessageDeepLinkInfo A0P(String str) {
        return new MessageDeepLinkInfo(null, null, str, "", new HashSet(), 1L, -1L, false);
    }

    public static C23061AwO A0Q(Context context, C273418w c273418w) {
        return ((C93784aG) c273418w.A00.get()).A04(context);
    }

    public static C25452Bwq A0R(FbUserSession fbUserSession, C41681s6 c41681s6, MigColorScheme migColorScheme) {
        BZP bzpA05 = C25452Bwq.A05(c41681s6);
        bzpA05.A2Q(fbUserSession);
        bzpA05.A2R(migColorScheme);
        return bzpA05.A2N();
    }

    public static InterfaceC90164Io A0S() {
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        return C1CO.A08();
    }

    public static C31508Eno A0T(HT4 ht4) {
        return (C31508Eno) ht4.A0M(1184714143, C31508Eno.class, -1623935342);
    }

    public static RequestPermissionsConfig A0U() {
        C6F3 c6f3 = new C6F3();
        c6f3.A00 = 0;
        return new RequestPermissionsConfig(c6f3);
    }

    public static RequestPermissionsConfig A0V(Resources resources, C6F3 c6f3, int i, int i2, boolean z) {
        c6f3.A00(resources.getString(i));
        c6f3.A00 = Integer.valueOf(i2);
        c6f3.A05 = z;
        return new RequestPermissionsConfig(c6f3);
    }

    public static WorkUserForeignEntityInfo A0W(HT4 ht4) {
        return new WorkUserForeignEntityInfo((EnumC28091Ch) ht4.A0g(EnumC28091Ch.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLWorkForeignEntityDetail", -1335224239));
    }

    public static ImmutableList A0X(C1YE c1ye) {
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "createSettingsRowItems");
        c1ye.A00();
        return null;
    }

    public static C4GG A0Y(Parcel parcel, ImmutableMap immutableMap) {
        parcel.writeInt(immutableMap.size());
        return immutableMap.entrySet().iterator();
    }

    public static C2AH A0Z(C273418w c273418w, Function function, ListenableFuture listenableFuture) {
        return C2AA.A02(function, listenableFuture, (Executor) c273418w.A00.get());
    }

    @NeverInline
    public static SettableFuture A0a(InterfaceC89604Fx interfaceC89604Fx, AnonymousClass473 anonymousClass473) {
        return ((C1OB) C1C7.A02(null, anonymousClass473, 16586)).A06(interfaceC89604Fx);
    }

    public static Long A0b(Parcel parcel) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return Long.valueOf(parcel.readLong());
    }

    public static Long A0c(Parcel parcel) {
        if (parcel.readInt() != 0) {
            return Long.valueOf(parcel.readLong());
        }
        return null;
    }

    public static Object A0d(C0K4 c0k4) {
        return ((C273418w) c0k4.getValue()).A00.get();
    }

    public static Object A0e(SerialDescriptor serialDescriptor, InterfaceC56098Rvo interfaceC56098Rvo, C47R[] c47rArr, int i) {
        return interfaceC56098Rvo.AN8(c47rArr[i], serialDescriptor, i);
    }

    public static String A0f(int i) {
        AbstractC1070851f.A06(i);
        return (String) C877146l.A00.A00(26);
    }

    public static String A0g(Cursor cursor, Object obj, int i) {
        long j = cursor.getLong(i);
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append('/');
        sb.append(j);
        return sb.toString();
    }

    public static String A0h(Parcel parcel) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return parcel.readString();
    }

    public static String A0i(HT4 ht4, Class cls, int i) {
        HT4 ht42 = (HT4) ht4.A0Q(cls, i);
        if (ht42 != null) {
            return ht42.A0k();
        }
        return null;
    }

    public static String A0j(C4DL c4dl, SerialDescriptor serialDescriptor, InterfaceC56098Rvo interfaceC56098Rvo, int i) {
        return (String) interfaceC56098Rvo.AN6(c4dl, serialDescriptor, i);
    }

    public static String A0k(C4DL c4dl, SerialDescriptor serialDescriptor, InterfaceC56098Rvo interfaceC56098Rvo, int i) {
        return (String) interfaceC56098Rvo.AN6(c4dl, serialDescriptor, i);
    }

    public static HashSet A0l() {
        return AbstractC23750vr.A05("BOT", "BROADCAST_CHAT", "COMMUNITY_MESSAGING_THREAD", "COMMUNITY_MESSAGING_THREAD_FOR_CC_SECTION", "CONTACT", "CONTACT_BIRTHDAY", "GAME", "GROUP", "IG_PUBLIC_CHANNELS", "IG_THREAD", "IG_USER", "INTEROP_THREAD", "MSGR_PUBLIC_CHANNEL", "MSGR_SOCIAL_CHANNEL", "MSGR_THREAD", "NETEGO_IG_PUBLIC_CHANNELS", "NON_CONTACT", "PAGE", "SIDE_CONVERSATIONS_COMMUNITY_MESSAGING_THREAD", "STICKER", "TEXT_SUGGESTION");
    }

    public static HashSet A0m(Object obj, String str, AbstractCollection abstractCollection, HashSet hashSet) {
        C2N6.A07(obj, str);
        if (abstractCollection.contains(str)) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(abstractCollection);
        hashSet2.add(str);
        return hashSet2;
    }

    public static List A0n(C22600AoJ c22600AoJ) {
        List list = c22600AoJ.A01;
        if (list != Collections.EMPTY_LIST) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        c22600AoJ.A01 = arrayList;
        return arrayList;
    }

    public static SerialDescriptor A0o(C0K4 c0k4) {
        return (SerialDescriptor) c0k4.getValue();
    }

    public static C2WO A0p(String str, C44E c44e, int i) {
        return new C2WO(str, c44e, i);
    }

    public static short A0q(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i + 4);
    }

    public static void A0r(Context context, SpannableStringBuilder spannableStringBuilder, MigColorScheme migColorScheme, Iterator it) {
        MessageSearchMatchRangesModel messageSearchMatchRangesModel = (MessageSearchMatchRangesModel) it.next();
        int i = messageSearchMatchRangesModel.A01;
        int i2 = messageSearchMatchRangesModel.A00 + i;
        if (i >= spannableStringBuilder.length() || i2 > spannableStringBuilder.length()) {
            return;
        }
        spannableStringBuilder.setSpan(new StyleSpan(C2I4.A02.A00(context).getStyle()), i, i2, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(migColorScheme.B7S()), i, i2, 33);
    }

    public static void A0s(C0X0 c0x0, ThreadSummary threadSummary, Enum r7, long j) {
        IgnoreMessagesDialogFragment ignoreMessagesDialogFragment = new IgnoreMessagesDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("arg_thread_key", threadSummary.A0i);
        bundle.putInt("arg_entry_point", r7.ordinal());
        bundle.putParcelable("arg_color_scheme", null);
        ignoreMessagesDialogFragment.setArguments(bundle);
        ignoreMessagesDialogFragment.A1R(c0x0, j);
    }

    public static void A0t(AbstractC62122ri abstractC62122ri, AbstractC38141kx abstractC38141kx, String str) {
        abstractC62122ri.A04(abstractC38141kx, str);
        abstractC62122ri.A09("pigeon_reserved_keyword_module", "inbox2");
        abstractC62122ri.A03();
    }

    public static void A0u(C0Ma c0Ma, AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2, AbstractC09640Lv abstractC09640Lv3) {
        c0Ma.A09(abstractC09640Lv, "data");
        c0Ma.A09(abstractC09640Lv2, "thread");
        c0Ma.A09(abstractC09640Lv3, "other_user");
        c0Ma.Beo();
    }

    @NeverInline
    public static void A0v(C0Ma c0Ma, C31750Ers c31750Ers) {
        c0Ma.A09(c31750Ers.A00, "data");
        c0Ma.A09(c31750Ers.A02, "other_user");
        c0Ma.A09(c31750Ers.A01, "thread");
        c0Ma.Beo();
    }

    public static void A0w(C0Ma c0Ma, Enum r3, long j) {
        c0Ma.A0B("thread_id", Long.valueOf(j));
        c0Ma.A0C("source_type", r3.name());
        c0Ma.Beo();
    }

    public static void A0x(C0Ma c0Ma, String str, String str2, long j) {
        c0Ma.A0C("mid_card_type", str);
        c0Ma.A0C("creation_session_id", str2);
        c0Ma.A0B("insert_position", Long.valueOf(j));
    }

    public static void A0y(C0Ma c0Ma, String str, String str2, long j) {
        c0Ma.A0C("event", str);
        c0Ma.A0C("thread_id", str2);
        c0Ma.A0B("inbox_position", Long.valueOf(j));
        c0Ma.Beo();
    }

    public static void A0z(C62112rg c62112rg) {
        c62112rg.A6X("responsible_id", null);
        c62112rg.A0J("thread_id");
        c62112rg.A0J("thread_type_int");
        c62112rg.Beo();
    }

    public static void A10(C62112rg c62112rg, BroadcastFlowMnetItem broadcastFlowMnetItem, Long l, long j) {
        c62112rg.A7f("section_type", broadcastFlowMnetItem.A0L);
        c62112rg.A6X("thread_id", Long.valueOf(j));
        c62112rg.A5q(broadcastFlowMnetItem.A06, "sheet_state");
        c62112rg.A7f("share_source", broadcastFlowMnetItem.A0N);
        c62112rg.A7f(TraceFieldType.ContentType, broadcastFlowMnetItem.A0E);
        c62112rg.A7f("source_thread_id", broadcastFlowMnetItem.A0O);
        c62112rg.A6X(MDo.__redex_internal_original_name, l);
    }

    public static void A11(C62112rg c62112rg, Long l, Object obj, String str, String str2) {
        c62112rg.A6X("logged_in_userid", l);
        c62112rg.A7f("oxygen_impression_id", str);
        c62112rg.A7f("flow_type", "cross_install");
        c62112rg.A7f("referrer", str2);
        c62112rg.A7f("extra", obj.toString());
    }

    public static void A12(C62112rg c62112rg, String str, int i) {
        if (i != Integer.MIN_VALUE) {
            c62112rg.A69(str, Integer.valueOf(i));
        } else {
            c62112rg.A7f(str, null);
        }
    }

    public static void A13(FbUserSession fbUserSession, MessagingNotification messagingNotification, MessagesNotificationManager messagesNotificationManager) {
        MessagesNotificationManager.A01(fbUserSession, messagingNotification, messagesNotificationManager);
        ((C1CI) messagesNotificationManager.A02.get()).A00();
        MessagesNotificationManager.A00(fbUserSession, messagingNotification, messagesNotificationManager);
    }

    public static void A14(TreeJNI treeJNI, C1CP c1cp) {
        c1cp.A1q = treeJNI.getBooleanValue(-2024077166);
        c1cp.A2A = treeJNI.getBooleanValue(-351255718);
    }

    public static void A15(C1Ae c1Ae, MessagingNotification messagingNotification) {
        ((C45E) AbstractC272018e.A09(c1Ae.A00.A00, 66317)).BmB(messagingNotification);
    }

    public static void A16(C273418w c273418w) {
        C0M4 c0m4 = c273418w.A00;
        ((C461120t) c0m4.get()).A07.set(true);
        ((C461120t) c0m4.get()).A01();
    }

    public static void A17(C273418w c273418w, BaseGroupInviteLinkJoinFragment baseGroupInviteLinkJoinFragment) {
        ((C179708cY) c273418w.A00.get()).A04(baseGroupInviteLinkJoinFragment.A1e());
    }

    public static void A18(EWI ewi) {
        ewi.A00.setVisibility(8);
        ewi.A05.setVisibility(0);
        EWI.A07(ewi);
    }

    public static void A19(ThreadKey threadKey, ThreadViewParams threadViewParams, int i, long j) {
        GroupInviteLinkOpen groupInviteLinkOpen = new GroupInviteLinkOpen(i);
        groupInviteLinkOpen.A00 = threadViewParams;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((PRELoggingEvent) groupInviteLinkOpen).A00 = j;
        C140056gy c140056gyA00 = AbstractC141026ih.A00();
        c140056gyA00.A0C = threadKey.A06.toString();
        c140056gyA00.A09 = threadViewParams.A0E.name();
        C25W.A01(c140056gyA00, groupInviteLinkOpen);
    }

    public static void A1A(C1083656w c1083656w, MigColorScheme migColorScheme, UserKey userKey, Object obj) {
        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
        anonymousClass572.A03(((C36571hz) obj).A0K(userKey));
        anonymousClass572.A01(AbstractC53282Ze.A06);
        anonymousClass572.A02(migColorScheme);
        c1083656w.A03 = anonymousClass572.A00();
    }

    public static void A1B(ImmutableList.Builder builder, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        InfoItem infoItem = new InfoItem();
        infoItem.A00 = str2;
        infoItem.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) infoItem);
    }

    public static void A1C(ImmutableList.Builder builder, Iterator it) {
        MessageSearchMatchRangesModel messageSearchMatchRangesModel = (MessageSearchMatchRangesModel) it.next();
        builder.add((Object) new HighlightRange(messageSearchMatchRangesModel.A00, messageSearchMatchRangesModel.A01));
    }

    public static void A1D(ImmutableMap.Builder builder, Object obj, int i) {
        builder.put(obj, AbstractC272018e.A05(i));
    }

    public static void A1E(Writer writer, Object obj) throws IOException {
        writer.write(obj.toString());
    }

    public static void A1F(Object obj, String str, String str2, Map map) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) obj, C1OD.A02, str);
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("page_id", str2);
            c62112rgA00.A6Z("extra_info", map);
            c62112rgA00.Beo();
        }
    }

    public static void A1G(AbstractCollection abstractCollection, Iterator it) {
        MessageSearchMatchRangesModel messageSearchMatchRangesModel = (MessageSearchMatchRangesModel) it.next();
        abstractCollection.add(new MessageMatchRange(messageSearchMatchRangesModel.A00, messageSearchMatchRangesModel.A01));
    }

    public static void A1H(AbstractCollection abstractCollection, Iterator it, Function1 function1) {
        Object next = it.next();
        if (((Boolean) function1.invoke(next)).booleanValue()) {
            abstractCollection.add(next);
        }
    }

    public static boolean A1I() {
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340842836203462L);
    }

    public static boolean A1J() {
        return ((C34421dv) C272118f.A01(67655)).A01();
    }

    public static boolean A1K() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311251248286673L);
    }

    public static boolean A1L() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321726673602632L);
    }

    public static boolean A1M() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324909244307448L);
    }

    public static boolean A1N() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323002279612116L);
    }

    public static boolean A1O(Cursor cursor, C275219w c275219w) {
        return c275219w.A00(cursor) != 0;
    }

    public static boolean A1P(C1Ae c1Ae, int i) {
        return ((Boolean) AbstractC272018e.A09(c1Ae.A00.A00, i)).booleanValue();
    }

    public static boolean A1Q(C273418w c273418w) {
        return ((C40351pV) c273418w.A00.get()).A03();
    }

    public static boolean A1R(C81393qD c81393qD) {
        return ((MobileConfigUnsafeContext) C104234uA.A00(C81393qD.A01(c81393qD))).Ac4(72341444131625884L);
    }

    public static boolean A1S(BaseGroupInviteLinkJoinFragment baseGroupInviteLinkJoinFragment) {
        AbstractC272018e.A05(67868);
        C2MT c2mtA00 = baseGroupInviteLinkJoinFragment.A1e().A00();
        return c2mtA00 == C2MT.A04 || c2mtA00 == C2MT.A05;
    }

    public static boolean A1T(EWI ewi) {
        return ((C54182bI) ewi.A0O.get()).A00(ewi.A0B);
    }

    public static boolean A1U(ThreadSummary threadSummary) {
        return ((C4IH) C272118f.A01(67605)).A03(C5T5.A02(threadSummary));
    }

    public static boolean A1V(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = AbstractC114005Wl.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : AbstractC114005Wl.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1W(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = C5TB.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : C5TB.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1X(C1YE c1ye, AtomicInteger atomicInteger) {
        Boolean bool;
        int i = C1Y5.A00;
        int i2 = FS4.A00;
        if (i2 != i || (bool = FS4.A01) == null) {
            if (FS4.A01 == null || i2 != i) {
                atomicInteger.getAndIncrement();
                c1ye.A03("messaging.wellbeing.selfremediation.ignore.core.WellbeingSelfremediationIgnoreCoreKillSwitch");
                try {
                    try {
                        FS4.A01 = true;
                        FS4.A00 = i;
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    c1ye.A01();
                }
            }
            bool = FS4.A01;
        }
        return bool.booleanValue();
    }

    public static boolean A1Y(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = C2US.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : C2US.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1Z(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = C5S6.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : C5S6.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1a(C41321rL c41321rL) {
        return ((MobileConfigUnsafeContext) C41321rL.A01(c41321rL)).Ac4(36320652933612164L);
    }

    public static boolean A1b(QuickPromotionDefinition.ContextualFilter contextualFilter) {
        return Boolean.parseBoolean(contextualFilter._value);
    }
}

package p000X;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.location.platform.api.Location;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.attachment.EphemeralMediaType;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.ReactionMetaData;
import com.facebook.messaging.model.payment.PaymentTransactionData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.AdsConversionsQPData;
import com.facebook.messaging.model.threads.GroupApprovalInfo;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.NewFriendBumpThreadData;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.SyncedGroupData;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadJoinRequest;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadRtcCallInfoData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ads.AdContextData;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageMetadata;
import com.facebook.messaging.powerups.model.MessagePowerup;
import com.facebook.messaging.rtc.calllog.database.api.RtcCallLogInfo;
import com.facebook.messaging.service.model.DeleteMessagesParams;
import com.facebook.messaging.service.model.DeleteMessagesResult;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.messaging.sync.MessagesSyncLogger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.workshared.syncedgroups.model.WorkSyncGroupModelData;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemePayload;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.SingletonImmutableSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class F6Z extends AbstractC35722Gzq {
    public final C0M4 A00;

    public F6Z(C0M4 c0m4) {
        this.A00 = c0m4;
    }

    public static long A04(C0M4 c0m4, H5C h5c, C34199GCc c34199GCc) {
        GC5 gc5 = (GC5) c0m4.get();
        H5E h5e = h5c.messageMetadata;
        String str = h5e.messageId;
        C35827H3r c35827H3r = h5e.threadKey;
        long j = c34199GCc.A00;
        gc5.A01(c35827H3r, str, j);
        return j;
    }

    public static Bundle A05(Bundle bundle, C32218F5x c32218F5x, C35815H3f c35815H3f) throws Throwable {
        if (c35815H3f.threadKey != null) {
            Long l = c35815H3f.instructionKeyId;
            String string = l == null ? null : l.toString();
            ThreadKey threadKeyA01 = ECJ.A0O(c32218F5x.A04).A01(c35815H3f.threadKey);
            C100654n3 c100654n3A0H = ECJ.A0H(c32218F5x.A02);
            long jA0D = C18P.A0D(c32218F5x.A01);
            C0M4 c0m4 = c100654n3A0H.A03;
            ThreadSummary threadSummaryA0Y = ECK.A0Y(c0m4, threadKeyA01);
            if (threadSummaryA0Y == null) {
                C18960nH.A0N(C100654n3.__redex_internal_original_name, "Thread summary unavailable for emoji change: %s", threadKeyA01.A0z());
            } else {
                ThreadCustomization threadCustomizationBIp = threadSummaryA0Y.BIp();
                C24750yX.A0G(threadCustomizationBIp, 0);
                ThreadCustomization threadCustomization = new ThreadCustomization(threadCustomizationBIp.A00, string, threadCustomizationBIp.A02);
                C2MQ c2mqA0n = ECF.A0n(threadSummaryA0Y);
                c2mqA0n.A07(threadCustomization);
                ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0n);
                c100654n3A0H.A0L(threadSummaryA0q, null, jA0D);
                ThreadSummary threadSummaryA0J = AbstractC35722Gzq.A0J(c0m4, threadSummaryA0q);
                if (threadSummaryA0J != null) {
                    bundle.putParcelable("thread_emoji_thread_summary", threadSummaryA0J);
                    return bundle;
                }
            }
        }
        return bundle;
    }

    public static Bundle A06(Bundle bundle, C32219F5y c32219F5y, H1X h1x) throws Throwable {
        if (h1x.threadKey != null) {
            String str = TextUtils.isEmpty(h1x.emoji) ? null : h1x.emoji;
            ThreadKey threadKeyA01 = ECJ.A0O(c32219F5y.A04).A01(h1x.threadKey);
            C100654n3 c100654n3A0H = ECJ.A0H(c32219F5y.A02);
            long jA0D = C18P.A0D(c32219F5y.A01);
            C0M4 c0m4 = c100654n3A0H.A03;
            ThreadSummary threadSummaryA0Y = ECK.A0Y(c0m4, threadKeyA01);
            if (threadSummaryA0Y == null) {
                C18960nH.A0N(C100654n3.__redex_internal_original_name, "Thread summary unavailable for emoji change: %s", threadKeyA01.A0z());
            } else {
                ThreadCustomization threadCustomizationBIp = threadSummaryA0Y.BIp();
                C24750yX.A0G(threadCustomizationBIp, 0);
                ThreadCustomization threadCustomization = new ThreadCustomization(threadCustomizationBIp.A00, threadCustomizationBIp.A01, str);
                C2MQ c2mqA0n = ECF.A0n(threadSummaryA0Y);
                c2mqA0n.A07(threadCustomization);
                ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0n);
                c100654n3A0H.A0L(threadSummaryA0q, null, jA0D);
                ThreadSummary threadSummaryA0J = AbstractC35722Gzq.A0J(c0m4, threadSummaryA0q);
                if (threadSummaryA0J != null) {
                    bundle.putParcelable("thread_emoji_thread_summary", threadSummaryA0J);
                    return bundle;
                }
            }
        }
        return bundle;
    }

    public static Bundle A07(Bundle bundle, F6X f6x, H5M h5m) throws Throwable {
        ImmutableMap immutableMapCopyOf;
        if (h5m.threadKey != null) {
            ThreadKey threadKeyA01 = ECJ.A0O(f6x.A05).A01(h5m.threadKey);
            long jA09 = AbstractC93754aD.A09(h5m.themeId);
            ThreadThemeInfo threadThemeInfoA00 = F6X.A00(h5m, jA09);
            ImmutableMap.Builder builderA15 = ECF.A15();
            String str = threadThemeInfoA00.A0l;
            if (!TextUtils.isEmpty(str)) {
                builderA15.put(str, threadThemeInfoA00);
            }
            Iterator it = h5m.alternativeThemes.iterator();
            ThreadThemeInfo threadThemeInfo = null;
            while (it.hasNext()) {
                ThreadThemeInfo threadThemeInfoA002 = F6X.A00((H5M) it.next(), jA09);
                String str2 = threadThemeInfoA002.A0l;
                if (!TextUtils.isEmpty(str2)) {
                    builderA15.put(str2, threadThemeInfoA002);
                }
                if ("DARK".equals(threadThemeInfoA002.AZN())) {
                    threadThemeInfo = threadThemeInfoA002;
                }
            }
            C56742gS c56742gS = new C56742gS();
            c56742gS.A00(threadThemeInfoA00);
            c56742gS.A00 = threadThemeInfo;
            c56742gS.A01(builderA15.build());
            CompositeThreadThemeInfo compositeThreadThemeInfo = new CompositeThreadThemeInfo(c56742gS);
            f6x.A04.get();
            List<H2Z> list = h5m.threadThemePayloads;
            if (list == null || list.isEmpty()) {
                immutableMapCopyOf = null;
            } else {
                HashMap mapA0w = AnonymousClass001.A0w();
                for (H2Z h2z : list) {
                    if (h2z != null && !TextUtils.isEmpty(h2z.payloadKey)) {
                        long j = 0;
                        String str3 = h2z.payloadKey;
                        C2N6.A07(str3, "key");
                        String str4 = h2z.value;
                        C2N6.A07(str4, "value");
                        try {
                            j = Long.parseLong(h2z.expirationTimestampMs);
                        } catch (NumberFormatException e) {
                            C18960nH.A0K("DeltaUpdateThreadThemeHandler", "expirationTimestampMs (%s) cannot be parsed to long", e, h2z.expirationTimestampMs);
                        }
                        long jA0A = AbstractC93754aD.A0A(h2z.participantID);
                        String strLocaleSafe = h2z.payloadKey;
                        C24750yX.A0G(strLocaleSafe, 0);
                        if (jA0A != 0) {
                            strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s,%d", strLocaleSafe, Long.valueOf(jA0A));
                            C24750yX.A0F(strLocaleSafe);
                        }
                        mapA0w.put(strLocaleSafe, new ThreadThemePayload(j, str3, jA0A, str4));
                    }
                }
                immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
            }
            C100654n3 c100654n3 = (C100654n3) f6x.A02.get();
            long jA0D = C18P.A0D(f6x.A01);
            C0M4 c0m4 = c100654n3.A03;
            ThreadSummary threadSummaryA0Y = ECK.A0Y(c0m4, threadKeyA01);
            if (threadSummaryA0Y != null) {
                C2MQ c2mqA0n = ECF.A0n(threadSummaryA0Y);
                c2mqA0n.A0C(compositeThreadThemeInfo);
                if (immutableMapCopyOf == null || immutableMapCopyOf.isEmpty()) {
                    c2mqA0n.A0G(RegularImmutableMap.A03);
                } else {
                    c2mqA0n.A1J = immutableMapCopyOf;
                }
                ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0n);
                c100654n3.A0L(threadSummaryA0q, null, jA0D);
                ThreadSummary threadSummaryA0J = AbstractC35722Gzq.A0J(c0m4, threadSummaryA0q);
                if (threadSummaryA0J != null) {
                    bundle.putParcelable("thread_theme_thread_summary", threadSummaryA0J);
                    return bundle;
                }
            }
        }
        return bundle;
    }

    public static Bundle A08(Bundle bundle, H45 h45, C32197F5c c32197F5c) throws NumberFormatException {
        FbUserSession fbUserSession = c32197F5c.A00;
        C101054ni c101054ni = (C101054ni) C1C7.A04(fbUserSession, 49185);
        if (h45.threadKey != null) {
            ThreadSummary threadSummaryA0E = A0E(c101054ni, h45.threadKey, ECJ.A0O(c32197F5c.A01));
            if (threadSummaryA0E != null) {
                C100654n3 c100654n3A0X = ECK.A0X(fbUserSession);
                List<H2T> list = h45.newMagicWords;
                List list2 = h45.removedMagicWords;
                ImmutableMap immutableMap = threadSummaryA0E.A1I;
                HashMap mapA0w = AnonymousClass001.A0w();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Locale locale = Locale.ROOT;
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayListA0t.add(AnonymousClass001.A0h(it).toLowerCase(locale));
                }
                C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
                while (c4ggA0S.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
                    if (!arrayListA0t.contains(entryA13.getKey())) {
                        AbstractC93754aD.A1P(mapA0w, entryA13);
                    }
                }
                for (H2T h2t : list) {
                    long j = Long.parseLong(h2t.timestampMS);
                    String str = h2t.emoji;
                    if (str != null) {
                        String str2 = h2t.magicWord;
                        if (str2 != null) {
                            EnumC32557FPh enumC32557FPh = h2t.selectionType;
                            mapA0w.put(str2.toLowerCase(locale), new MagicWord(j, str, enumC32557FPh != null ? enumC32557FPh.value : -2, str2));
                        } else {
                            C2N6.A07(str2, "keyword");
                        }
                    } else {
                        C2N6.A07(str, "emojiString");
                    }
                    throw C0RU.createAndThrow();
                }
                C2MQ c2mqA0n = ECF.A0n(threadSummaryA0E);
                c2mqA0n.A0F(ImmutableMap.copyOf((Map) mapA0w));
                ThreadSummary threadSummaryA0K = AbstractC35722Gzq.A0K(c100654n3A0X, ECF.A0q(c2mqA0n), threadSummaryA0E, C18P.A0D(c100654n3A0X.A02));
                if (threadSummaryA0K != null) {
                    bundle.putParcelable("magic_words_thread_summary", threadSummaryA0K);
                }
            }
        }
        return bundle;
    }

    public static Bundle A09(Bundle bundle, String str, C35843H4h c35843H4h, C32207F5m c32207F5m) throws Throwable {
        long j = Long.parseLong(str);
        if (Long.valueOf(j) != null && c35843H4h.threadKey != null && c35843H4h.snippetText != null) {
            C100654n3 c100654n3A0H = ECJ.A0H(c32207F5m.A01);
            ThreadKey threadKeyA01 = ECJ.A0O(c32207F5m.A03).A01(c35843H4h.threadKey);
            String str2 = c35843H4h.snippetText;
            C0M4 c0m4 = c100654n3A0H.A03;
            ThreadSummary threadSummaryA0Y = ECK.A0Y(c0m4, threadKeyA01);
            if (threadSummaryA0Y == null) {
                C18960nH.A0N(C100654n3.__redex_internal_original_name, "Thread summary unavailable for admin snippet change: %s", threadKeyA01.A0z());
            } else {
                C2MQ c2mqA0n = ECF.A0n(threadSummaryA0Y);
                c2mqA0n.A1i = str2;
                c2mqA0n.A0N = j;
                c2mqA0n.A0D = j;
                ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0n);
                c100654n3A0H.A0L(threadSummaryA0q, threadSummaryA0Y, C18P.A0D(c100654n3A0H.A02));
                C100654n3.A0D(c100654n3A0H, threadSummaryA0q);
                ThreadSummary threadSummaryA0J = AbstractC35722Gzq.A0J(c0m4, threadSummaryA0q);
                if (threadSummaryA0J != null) {
                    bundle.putParcelable("threadSummary", threadSummaryA0J);
                    return bundle;
                }
            }
        }
        return bundle;
    }

    public static Bundle A0A(C101054ni c101054ni, AnonymousClass473 anonymousClass473, Bundle bundle, H47 h47, F6Q f6q) {
        ThreadSummary threadSummaryA0E = A0E(c101054ni, h47.threadKey, ECJ.A0O(f6q.A01));
        if (threadSummaryA0E == null) {
            return bundle;
        }
        HashMap mapA00 = F6Q.A00(h47);
        if (mapA00.isEmpty()) {
            return C18N.A0G();
        }
        C100654n3 c100654n3A0X = ECK.A0X(anonymousClass473);
        Map mapA0I = ECJ.A0G(c100654n3A0X.A03).A0I(mapA00.keySet(), Collections.EMPTY_LIST);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA0u = C18O.A0u(mapA0I);
        while (itA0u.hasNext()) {
            Message messageA0h = AbstractC93734aB.A0h(itA0u);
            PinnedMessageMetadata pinnedMessageMetadata = (PinnedMessageMetadata) mapA00.get(messageA0h.A1f);
            C5QF c5qfA0k = ECF.A0k(messageA0h);
            c5qfA0k.A0Z = pinnedMessageMetadata;
            arrayListA0t.add(AbstractC93734aB.A0g(c5qfA0k));
        }
        C5T1 c5t1 = new C5T1();
        c5t1.A00 = threadSummaryA0E.A0i;
        c5t1.A01(ImmutableList.copyOf((Collection) arrayListA0t));
        C100654n3.A04(c100654n3A0X, c5t1.A00(), true);
        bundle.putParcelable("thread_summary", threadSummaryA0E);
        return bundle;
    }

    public static Bundle A0B(ThreadSummary threadSummary, Bundle bundle, F68 f68, C35842H4g c35842H4g) {
        C100654n3 c100654n3A0H = ECJ.A0H(f68.A03);
        Long l = c35842H4g.syncedFbGroupId;
        long jA0D = C18P.A0D(f68.A01);
        GroupThreadData groupThreadDataAqk = threadSummary.Aqk();
        SyncedGroupData syncedGroupData = groupThreadDataAqk.A07;
        String str = null;
        boolean z = false;
        if (syncedGroupData != null) {
            str = syncedGroupData.A01;
            z = syncedGroupData.A02;
        }
        long jLongValue = l.longValue();
        SyncedGroupData syncedGroupData2 = new SyncedGroupData(jLongValue, str, z);
        C50902Mt c50902Mt = new C50902Mt();
        c50902Mt.A00(groupThreadDataAqk);
        c50902Mt.A07 = syncedGroupData2;
        if (AnonymousClass001.A1U(c100654n3A0H.A0B.get())) {
            WorkSyncGroupModelData workSyncGroupModelData = groupThreadDataAqk.A08;
            int i = 0;
            String str2 = null;
            String str3 = null;
            PgQ pgQ = null;
            int i2 = 0;
            if (workSyncGroupModelData != null) {
                i = workSyncGroupModelData.A00;
                str2 = workSyncGroupModelData.A04;
                str3 = workSyncGroupModelData.A05;
                pgQ = workSyncGroupModelData.A03;
                i2 = workSyncGroupModelData.A01;
            }
            WorkSyncGroupModelData workSyncGroupModelData2 = new WorkSyncGroupModelData();
            workSyncGroupModelData2.A00 = i;
            workSyncGroupModelData2.A04 = str2;
            workSyncGroupModelData2.A02 = jLongValue;
            workSyncGroupModelData2.A05 = str3;
            workSyncGroupModelData2.A03 = pgQ;
            workSyncGroupModelData2.A01 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c50902Mt.A08 = workSyncGroupModelData2;
        }
        C2MQ c2mqA0n = ECF.A0n(threadSummary);
        c2mqA0n.A03(new GroupThreadData(c50902Mt));
        ThreadSummary threadSummaryA0K = AbstractC35722Gzq.A0K(c100654n3A0H, ECF.A0q(c2mqA0n), null, jA0D);
        if (threadSummaryA0K != null) {
            bundle.putParcelable("groups_sync_metadata_thread_summary", threadSummaryA0K);
        }
        return bundle;
    }

    public static Bundle A0C(F6U f6u, H4M h4m) throws Throwable {
        ThreadKey threadKey;
        ThreadSummary threadSummaryA0Y;
        C2MQ c2mqA0n;
        String strA13;
        C35764H1g c35764H1g = h4m.pinnedMessage;
        if (c35764H1g != null && c35764H1g.pinnedMessageId != null && h4m.pinnedMessageAction != null) {
            C0M4 c0m4 = f6u.A03;
            Message messageA08 = ECJ.A0G(c0m4).A08(h4m.pinnedMessage.pinnedMessageId);
            if (messageA08 != null && (threadKey = messageA08.A0V) != null && (threadSummaryA0Y = ECK.A0Y(c0m4, threadKey)) != null) {
                boolean zEquals = h4m.pinnedMessageAction.equals(FPA.PIN);
                Message messageA00 = F6U.A00(messageA08, zEquals);
                if (zEquals) {
                    C24750yX.A0G(messageA00, 1);
                    c2mqA0n = ECF.A0n(threadSummaryA0Y);
                    c2mqA0n.A1w = messageA00.A1f;
                    strA13 = AbstractC93734aB.A13(messageA00);
                } else {
                    c2mqA0n = ECF.A0n(threadSummaryA0Y);
                    strA13 = null;
                    c2mqA0n.A1w = null;
                }
                c2mqA0n.A1x = strA13;
                ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0n);
                C0M4 c0m42 = f6u.A04;
                C100654n3.A02(ECJ.A0H(c0m42), messageA00, true);
                ECJ.A0H(c0m42).A0L(threadSummaryA0q, null, C18P.A0D(f6u.A02));
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("target_message", messageA00);
                bundleA0G.putParcelable("thread_summary", threadSummaryA0q);
                bundleA0G.putBoolean("is_pinned", zEquals);
                return bundleA0G;
            }
        }
        return C18N.A0G();
    }

    /* JADX WARN: Code restructure failed: missing block: B:1511:0x0911, code lost:
    
        if (r4 == null) goto L1512;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1660:0x0e95, code lost:
    
        if (r15 != null) goto L1661;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1346:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:1384:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:1463:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:1495:0x08bc  */
    /* JADX WARN: Removed duplicated region for block: B:1532:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:2258:0x20c2  */
    /* JADX WARN: Removed duplicated region for block: B:2301:0x22be  */
    /* JADX WARN: Removed duplicated region for block: B:2332:0x234f  */
    /* JADX WARN: Type inference failed for: r3v175, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v176, types: [java.lang.Object, java.util.Collection, java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v177, types: [X.0SN] */
    /* JADX WARN: Type inference failed for: r4v150, types: [X.G63] */
    /* JADX WARN: Type inference failed for: r4v151, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v66, types: [X.G63, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.GAs, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v110, types: [X.GAs] */
    /* JADX WARN: Type inference failed for: r7v111, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bundle A0D(C34199GCc c34199GCc, Object obj, ThreadSummary threadSummary) throws Throwable {
        Bundle bundleA0G;
        ?? c34174GAs;
        String str;
        String str2;
        String str3;
        SQLiteDatabase sQLiteDatabaseA06;
        int i;
        SQLiteDatabase sQLiteDatabaseA062;
        int i2;
        C2MO c2mo;
        User userA00;
        Parcelable parcelableA00;
        String strA00;
        boolean zA1W;
        Uri uriA04;
        C118265hN c118265hNBG0;
        C64Z c64zA00;
        C64Z c64z;
        FPW fpw;
        EnumC32474FLr enumC32474FLr;
        FbUserSession fbUserSession;
        int i3;
        String str4;
        String str5;
        String str6;
        int i4;
        Cursor cursorQuery;
        boolean z;
        long j;
        Parcelable parcelableA0N;
        String str7;
        EnumC28011By enumC28011By;
        ?? g63;
        Set setEmptySet;
        List listEmptyList;
        ?? EmptySet;
        Object[] objArr;
        String str8;
        C100654n3 c100654n3A0H;
        C2MQ c2mqA0n;
        Parcelable parcelableA0K;
        Message messageA08;
        ImmutableList immutableList;
        long jLongValue;
        C54982cl c54982cl;
        EphemeralMediaData ephemeralMediaData;
        EphemeralMediaState ephemeralMediaState;
        Parcelable parcelableA0q;
        Bundle bundle;
        Parcelable parcelable;
        C160007ej c160007ej;
        String string;
        Message messageA03;
        int i5;
        String string2;
        ThreadSummary threadSummaryA0K;
        Parcelable parcelable2;
        RtcCallLogInfo rtcCallLogInfo;
        String strA002;
        ThreadSummary threadSummaryA0E = threadSummary;
        if (obj instanceof F6M) {
            F6M f6m = (F6M) obj;
            bundleA0G = C18N.A0G();
            H50 h50 = (H50) C32394FEw.A00((C32394FEw) c34199GCc.A02, 37);
            FetchThreadResult fetchThreadResultA0G = f6m.A08.A0G(f6m.A0B.A01(h50.messageMetadata.threadKey), 0);
            ThreadSummary threadSummary2 = fetchThreadResultA0G.A05;
            if (threadSummary2 != null) {
                ThreadRtcCallInfoData threadRtcCallInfoDataBJ5 = threadSummary2.BJ5();
                C24750yX.A0G(threadRtcCallInfoDataBJ5, 0);
                String str9 = threadRtcCallInfoDataBJ5.A01;
                String str10 = threadRtcCallInfoDataBJ5.A03;
                String strA13 = threadRtcCallInfoDataBJ5.A02;
                boolean zBooleanValue = threadRtcCallInfoDataBJ5.A04;
                String str11 = h50.callState;
                if (str11 != null) {
                    str9 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    switch (str11.hashCode()) {
                        case -1164782942:
                            strA002 = "VIDEO_GROUP_CALL";
                            break;
                        case -221104551:
                            strA002 = C18M.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                            break;
                        case 298203776:
                            strA002 = "NO_ONGOING_CALL";
                            break;
                        case 703640679:
                            strA002 = "AUDIO_GROUP_CALL";
                            break;
                        case 1987305342:
                            strA002 = C18M.A00(39);
                            break;
                    }
                    if (str11.equals(strA002)) {
                        str9 = strA002;
                    }
                }
                String str12 = h50.serverInfoData;
                if (str12 != null || (str11 != null && str11.equals("NO_ONGOING_CALL"))) {
                    str10 = str12;
                }
                C35855H4t c35855H4t = h50.initiator;
                if (c35855H4t != null) {
                    Long l = c35855H4t.userFbId;
                    strA13 = l != null ? ECG.A13(l) : null;
                }
                Boolean bool = h50.willExpandToNewThread;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                ThreadRtcCallInfoData threadRtcCallInfoData = new ThreadRtcCallInfoData(Long.valueOf(f6m.A03.now()), str9, strA13, str10, zBooleanValue);
                String str13 = threadRtcCallInfoData.A01;
                if (str13 == "AUDIO_GROUP_CALL" || str13 == "VIDEO_GROUP_CALL") {
                    FTH fth = (FTH) f6m.A06.get();
                    if (AbstractC93744aC.A0b(66271) != null) {
                        H5E h5e = h50.messageMetadata;
                        rtcCallLogInfo = new RtcCallLogInfo(fth.A00.A01(h5e.threadKey), h5e.messageId, h5e.actorFbId.longValue() == Long.parseLong(((UserKey) AbstractC93744aC.A0b(66271)).f3830id) ? 3 : 4, 4, "VIDEO_GROUP_CALL".equals(h50.callState) ? 4 : 3, 0L, h5e.timestamp.longValue());
                    } else {
                        rtcCallLogInfo = null;
                    }
                    ((C34684Gdc) f6m.A05.get()).A05(rtcCallLogInfo);
                } else {
                    if (f6m.A04 != C02P.A0Q) {
                        C34684Gdc c34684Gdc = (C34684Gdc) f6m.A05.get();
                        ThreadKey threadKey = threadSummary2.A0i;
                        C24750yX.A0G(threadKey, 1);
                        C273418w.A0E(c34684Gdc.A02).execute(new RunnableC36040HCi(threadKey, c34684Gdc));
                    }
                    Intent intentA03 = AbstractC76803hP.A03();
                    intentA03.setAction("com.facebook.orca.notify.ACTION_CLEAR_THREAD_CLEAR_CONFERENCE_CALL");
                    intentA03.putExtra("thread_key_string", threadSummary2.A0i.toString());
                    f6m.A02.Cur(intentA03);
                }
                long jNow = threadSummary2.A09;
                if (str13 == "AUDIO_GROUP_CALL" || str13 == "VIDEO_GROUP_CALL") {
                    jNow = f6m.A03.now();
                }
                C100654n3 c100654n3 = f6m.A09;
                long j2 = fetchThreadResultA0G.A01;
                C2MQ c2mqA0n2 = ECF.A0n(threadSummary2);
                c2mqA0n2.A08(threadRtcCallInfoData);
                c2mqA0n2.A09 = jNow;
                c100654n3.A0L(ECF.A0q(c2mqA0n2), null, j2);
                Parcelable parcelableA0J = AbstractC35722Gzq.A0J(c100654n3.A03, threadSummary2);
                if (parcelableA0J != null) {
                    strA00 = AbstractC76793hO.A00(89);
                    bundleA0G = bundleA0G;
                    parcelable2 = parcelableA0J;
                    bundleA0G.putParcelable(strA00, parcelable2);
                }
            }
        } else if (obj instanceof F6H) {
            F6H f6h = (F6H) obj;
            H3J h3j = (H3J) C32394FEw.A00((C32394FEw) c34199GCc.A02, 10);
            FbUserSession fbUserSession2 = f6h.A00;
            long j3 = c34199GCc.A00;
            EnumC94414bQ enumC94414bQ = EnumC94414bQ.A06;
            C34444GSs c34444GSs = f6h.A07;
            C5QF c5qfA02 = C34444GSs.A02(threadSummaryA0E, h3j.messageMetadata);
            c5qfA02.A05(C2A9.A0R);
            Message messageA0g = AbstractC93734aB.A0g(c5qfA02);
            C34444GSs.A05(messageA0g, c34444GSs, fbUserSession2).A01(messageA0g, EnumC182358i5.SYNC_PROTOCOL_THREAD_NAME_DELTA);
            NewMessageResult newMessageResultA0b = ECG.A0b(enumC94414bQ, messageA0g, f6h.A01.now());
            C100654n3 c100654n32 = f6h.A04;
            NewMessageResult newMessageResultA0O = c100654n32.A0O(newMessageResultA0b, C34041G1k.A02, j3, true);
            ThreadKey threadKey2 = threadSummaryA0E.A0i;
            String str14 = h3j.name;
            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
            contentValuesA0A.put("thread_key", threadKey2.A0z());
            contentValuesA0A.put("name", str14);
            AbstractC93754aD.A0F(c100654n32.A0F).update("threads", contentValuesA0A, AbstractC93724aA.A00(1638), new String[]{threadKey2.A0z()});
            NewMessageResult newMessageResult = new NewMessageResult(newMessageResultA0O.freshness, newMessageResultA0O.A01, newMessageResultA0O.A02, ECK.A0Y(c100654n32.A03, threadKey2), newMessageResultA0O.clientTimeMs);
            bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("newMessageResult", newMessageResult);
            H5E h5e2 = h3j.messageMetadata;
            if (h5e2 != null && Boolean.TRUE.equals(h5e2.shouldBuzzDevice) && !AbstractC29281Ij.A0A(h3j.name)) {
                f6h.A05.A07(newMessageResult);
                C1OF c1ofA0e = ECF.A0e(f6h.A03);
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putSerializable("broadcast_cause", EnumC114065Wr.THREAD_RENAME);
                c1ofA0e.A08(bundleA0G2, fbUserSession2, threadKey2, "DeltaThreadNameHandler");
                return bundleA0G;
            }
        } else if (obj instanceof C32217F5w) {
            C32217F5w c32217F5w = (C32217F5w) obj;
            H1F h1f = (H1F) C32393FEv.A00((C32393FEv) c34199GCc.A02, 14);
            ThreadSummary threadSummary3 = ECJ.A0G(c32217F5w.A01).A0G(ECJ.A0O(c32217F5w.A03).A01(h1f.threadKey), 0).A05;
            bundleA0G = C18N.A0G();
            if (threadSummary3 != null) {
                ((GCE) c32217F5w.A04.get()).A00(threadSummary3.A0i, h1f.muteState == FPE.MUTED);
                strA00 = "muted_reactions_thread_summary";
                bundleA0G = bundleA0G;
                parcelable2 = threadSummary3;
                bundleA0G.putParcelable(strA00, parcelable2);
            }
        } else if (obj instanceof C32216F5v) {
            C32216F5v c32216F5v = (C32216F5v) obj;
            H1E h1e = (H1E) C32393FEv.A00((C32393FEv) c34199GCc.A02, 15);
            ThreadSummary threadSummary4 = ECJ.A0G(c32216F5v.A00).A0G(ECJ.A0O(c32216F5v.A03).A01(h1e.threadKey), 0).A05;
            bundleA0G = C18N.A0G();
            if (threadSummary4 != null) {
                boolean z2 = h1e.muteState == FPE.MUTED;
                C48c c48cA0V = C18P.A0V(c32216F5v.A02);
                ThreadKey threadKey3 = threadSummary4.A0i;
                C28051Cd c28051Cd = C1DM.A08;
                C18N.A1I(c48cA0V, C5S3.A03(threadKey3), z2);
                strA00 = "muted_mentions_thread_summary";
                bundleA0G = bundleA0G;
                parcelable2 = threadSummary4;
                bundleA0G.putParcelable(strA00, parcelable2);
            }
        } else {
            if (obj instanceof F6G) {
                F6G f6g = (F6G) obj;
                FbUserSession fbUserSession3 = f6g.A00;
                H3C h3c = (H3C) C32394FEw.A00((C32394FEw) c34199GCc.A02, 11);
                long j4 = c34199GCc.A00;
                EnumC94414bQ enumC94414bQ2 = EnumC94414bQ.A06;
                C34444GSs c34444GSs2 = f6g.A07;
                C2A9 c2a9 = h3c.image == null ? C2A9.A0O : C2A9.A0Q;
                C5QF c5qfA022 = C34444GSs.A02(threadSummaryA0E, h3c.messageMetadata);
                c5qfA022.A05(c2a9);
                Message messageA0g2 = AbstractC93734aB.A0g(c5qfA022);
                C34444GSs.A05(messageA0g2, c34444GSs2, fbUserSession3).A01(messageA0g2, EnumC182358i5.SYNC_PROTOCOL_THREAD_IMAGE_DELTA);
                NewMessageResult newMessageResult2 = new NewMessageResult(enumC94414bQ2, messageA0g2, null, null, f6g.A01.now());
                C100654n3 c100654n33 = f6g.A04;
                NewMessageResult newMessageResultA0O2 = c100654n33.A0O(newMessageResult2, C34041G1k.A02, j4, true);
                C0CO.A02(newMessageResultA0O2);
                H5F h5f = h3c.image;
                ThreadKey threadKey4 = threadSummaryA0E.A0i;
                if (h5f == null) {
                    threadSummaryA0K = c100654n33.A0K(threadKey4, null, null);
                } else {
                    String string3 = Long.toString(Arrays.hashCode(new Object[]{h5f.filename}));
                    String strA0Z = newMessageResultA0O2.A01.A1f;
                    Uri uri = C83353tw.A01;
                    if (strA0Z == null) {
                        string2 = null;
                        threadSummaryA0K = c100654n33.A0K(threadKey4, string3, string2);
                    } else {
                        if (!strA0Z.startsWith("m_")) {
                            strA0Z = AbstractC10760Rg.A0Z("m_", strA0Z);
                        }
                        if (strA0Z != null) {
                            Uri.Builder builderA01 = f6g.A03.A01(null);
                            builderA01.appendQueryParameter("mid", strA0Z);
                            builderA01.appendQueryParameter("aid", ConstantsKt.CAMERA_ID_BACK);
                            string2 = builderA01.build().toString();
                        }
                        threadSummaryA0K = c100654n33.A0K(threadKey4, string3, string2);
                    }
                }
                NewMessageResult newMessageResult3 = new NewMessageResult(newMessageResultA0O2.freshness, newMessageResultA0O2.A01, newMessageResultA0O2.A02, threadSummaryA0K, newMessageResultA0O2.clientTimeMs);
                H5E h5e3 = h3c.messageMetadata;
                if (h5e3 != null && Boolean.TRUE.equals(h5e3.shouldBuzzDevice) && h3c.image != null) {
                    f6g.A05.A07(newMessageResult3);
                }
                strA00 = "newMessageResult";
                bundleA0G = C18N.A0G();
                parcelable2 = newMessageResult3;
            } else if (obj instanceof F6R) {
                F6R f6r = (F6R) obj;
                bundleA0G = C18N.A0G();
                Parcelable parcelableA002 = F6R.A00(f6r.A00, threadSummaryA0E, f6r, c34199GCc);
                if (parcelableA002 != null) {
                    strA00 = "pinned_status_thread_summary";
                    bundleA0G = bundleA0G;
                    parcelable2 = parcelableA002;
                }
            } else {
                if (obj instanceof C32202F5h) {
                    C32202F5h c32202F5h = (C32202F5h) obj;
                    H34 h34 = (H34) C32394FEw.A00((C32394FEw) c34199GCc.A02, 13);
                    if (h34.action == EnumC32564FPo.ACTION_ARCHIVED) {
                        c32202F5h.A01.A0R(c32202F5h.A02.A01(h34.threadKey));
                    }
                    return C18N.A0G();
                }
                if (obj instanceof F6L) {
                    F6L f6l = (F6L) obj;
                    H3Q h3qA0P = AbstractC35722Gzq.A0P(c34199GCc.A02);
                    C34444GSs c34444GSs3 = f6l.A09;
                    FbUserSession fbUserSession4 = f6l.A00;
                    ParticipantInfo participantInfoA04 = C34444GSs.A04(threadSummaryA0E, AbstractC22355AkG.A06(fbUserSession4));
                    H5E h5e4 = h3qA0P.messageMetadata;
                    C35505GtU c35505GtU = new C35505GtU();
                    c35505GtU.A00 = h5e4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C5QF c5qfA01 = C34444GSs.A01(participantInfoA04, threadSummaryA0E.A0i, c35505GtU);
                    List list = h3qA0P.attachments;
                    if (list != null && !list.isEmpty()) {
                        c34444GSs3.A06.A01(fbUserSession4, C34444GSs.A00(c34444GSs3, h3qA0P.attachments), c5qfA01);
                        c5qfA01.A0F(C34444GSs.A06(c5qfA01, c34444GSs3, h3qA0P.messageMetadata.messageId, h3qA0P.attachments));
                    }
                    Message messageA0g3 = AbstractC93734aB.A0g(c5qfA01);
                    ((C182348i4) C1C7.A04(fbUserSession4, 65537)).A01(messageA0g3, EnumC182358i5.SYNC_PROTOCOL_SENT_MESSAGE_DELTA);
                    Iterator it = c34444GSs3.A03.A00.iterator();
                    if (it.hasNext()) {
                        it.next();
                        throw AnonymousClass001.A0R("onSuccess");
                    }
                    C100654n3 c100654n34 = f6l.A06;
                    long j5 = c34199GCc.A00;
                    C02M.A05("DbInsertThreadsHandler.handleSentMessage", -1207042996);
                    Message message = null;
                    try {
                        try {
                            C101054ni c101054niA0G = ECJ.A0G(c100654n34.A03);
                            String str15 = messageA0g3.A1q;
                            Message messageA09 = c101054niA0G.A09(str15);
                            if (messageA09 == null) {
                                C18N.A0I(c100654n34.A09).DBI("sent_message_not_in_db", AbstractC10760Rg.A0Z("Received DeltaSentMessage for message that is not in the db with expected offlineThreadingId. Expected offlineThreadingId ", str15));
                                C18960nH.A0N(C100654n3.__redex_internal_original_name, "Received DeltaSentMessage for message %s that is not in the db with expected offlineThreadingId %s", messageA0g3.A1f, str15);
                                i5 = -1468728425;
                            } else if (messageA09.A2C) {
                                SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c100654n34.A0F);
                                AbstractC058503g.A01(sQLiteDatabaseA0F, 284922063);
                                messageA0g3 = C100654n3.A03(messageA0g3, messageA09);
                                C100654n3.A0F(c100654n34, new SingletonImmutableSet(messageA09.A1f));
                                C100654n3.A09(c100654n34, messageA0g3);
                                C101084nm c101084nm = (C101084nm) c100654n34.A0D.get();
                                ThreadKey threadKey5 = messageA0g3.A0V;
                                c101084nm.A09(messageA0g3, threadKey5);
                                C100654n3.A0A(c100654n34, messageA0g3, C34041G1k.A02, j5, C18P.A0D(c100654n34.A02));
                                C100654n3.A0B(c100654n34, threadKey5, messageA0g3.A05);
                                sQLiteDatabaseA0F.setTransactionSuccessful();
                                AbstractC058503g.A03(sQLiteDatabaseA0F, 117808528);
                                i5 = -1043056412;
                            } else {
                                C02M.A00(1631040060);
                                bundleA0G = C18N.A0G();
                                if (message != null) {
                                    bundleA0G.putParcelable("sentMessage", message);
                                    f6l.A02.A0H(message, "DeltaSentMessageHandler");
                                    return bundleA0G;
                                }
                            }
                            C02M.A00(i5);
                            message = messageA0g3;
                            bundleA0G = C18N.A0G();
                            if (message != null) {
                            }
                        } catch (Throwable th) {
                            if (0 != 0) {
                                AbstractC058503g.A03(null, 1987661225);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        C02M.A00(1017858961);
                        throw th2;
                    }
                } else if (obj instanceof F67) {
                    F67 f67 = (F67) obj;
                    bundleA0G = C18N.A0G();
                    H1P h1p = (H1P) C32393FEv.A00((C32393FEv) c34199GCc.A02, 11);
                    ThreadSummary threadSummaryA0E2 = A0E(ECJ.A0G(f67.A02), h1p.threadKey, ECJ.A0O(f67.A05));
                    if (threadSummaryA0E2 != null) {
                        C100654n3 c100654n3A0H2 = ECJ.A0H(f67.A03);
                        boolean zA1W2 = C18O.A1W(h1p.roomDiscoverableMode, FPC.DISCOVERABLE);
                        long jA0D = C18P.A0D(f67.A01);
                        ImmutableList.m410of();
                        GroupThreadData groupThreadDataAqk = threadSummaryA0E2.Aqk();
                        JoinableInfo joinableInfo = groupThreadDataAqk.A06;
                        C24750yX.A0G(joinableInfo, 0);
                        JoinableInfo joinableInfo2 = new JoinableInfo(joinableInfo.A00, joinableInfo.A01, joinableInfo.A02, joinableInfo.A03, joinableInfo.A04, zA1W2, joinableInfo.A06);
                        C50902Mt c50902Mt = new C50902Mt();
                        c50902Mt.A00(groupThreadDataAqk);
                        c50902Mt.A06 = joinableInfo2;
                        Parcelable parcelableA0K2 = AbstractC35722Gzq.A0K(c100654n3A0H2, A0F(c50902Mt, threadSummaryA0E2), null, jA0D);
                        if (parcelableA0K2 != null) {
                            strA00 = "is_discoverable_thread_summary";
                            bundleA0G = bundleA0G;
                            parcelable2 = parcelableA0K2;
                        }
                    }
                } else {
                    if (obj instanceof F6E) {
                        F6E f6e = (F6E) obj;
                        C32394FEw c32394FEw = (C32394FEw) c34199GCc.A02;
                        H33 h33 = (H33) C32394FEw.A00(c32394FEw, 30);
                        String str16 = h33.replacedMessageId;
                        C0M4 c0m4 = f6e.A04;
                        C117445fZ c117445fZ = (C117445fZ) c0m4.get();
                        synchronized (c117445fZ) {
                            c160007ej = (C160007ej) c117445fZ.A01.get(str16);
                        }
                        if (c160007ej != null) {
                            C117445fZ c117445fZ2 = (C117445fZ) c0m4.get();
                            synchronized (c117445fZ2) {
                                c117445fZ2.A01.remove(str16);
                            }
                            C117445fZ.A00(c117445fZ2);
                        } else {
                            ImmutableList immutableListA01 = f6e.A06.A01(ECK.A14(((H33) C32394FEw.A00(c32394FEw, 30)).newMessage.messageMetadata, f6e.A07));
                            if (!immutableListA01.isEmpty()) {
                                ThreadSummary threadSummary5 = (ThreadSummary) C18N.A0p(immutableListA01);
                                ThreadKey threadKey6 = threadSummary5.A0i;
                                Long l2 = h33.newMessage.messageMetadata.offlineThreadingId;
                                long j6 = -1;
                                if (l2 != null && l2.longValue() > 0 && ((messageA03 = ((GQd) f6e.A01.get()).A03(threadKey6, (string = l2.toString()))) != null || (messageA03 = ECJ.A0G(f6e.A02).A09(string)) != null)) {
                                    j6 = messageA03.A04;
                                }
                                C0M4 c0m42 = f6e.A03;
                                F5K f5k = (F5K) c0m42.get();
                                ImmutableList immutableListM411of = ImmutableList.m411of((Object) h33.replacedMessageId);
                                long j7 = c34199GCc.A00;
                                DeleteMessagesResult deleteMessagesResultA0N = f5k.A03.A0N(new DeleteMessagesParams(threadKey6, ImmutableSet.A08(immutableListM411of), C0RG.A01), j7, true, true);
                                if (deleteMessagesResultA0N.A02.size() != 0) {
                                    F5K f5k2 = (F5K) c0m42.get();
                                    ECF.A0g(f5k2.A00).A02(EnumC28011By.A0M, deleteMessagesResultA0N);
                                    f5k2.A05.A04(deleteMessagesResultA0N);
                                    ThreadSummary threadSummary6 = deleteMessagesResultA0N.A01;
                                    if (threadSummary6 != null) {
                                        threadSummary5 = threadSummary6;
                                    }
                                    if (j6 <= 0) {
                                        C34682Gda c34682GdaA0N = ECJ.A0N(f6e.A05);
                                        C35503GtS c35503GtS = new C35503GtS(c34682GdaA0N.A00, h33.newMessage);
                                        return c34682GdaA0N.A03(c34682GdaA0N.A04(threadSummary5, c35503GtS), threadSummary5, c35503GtS, j7);
                                    }
                                    C35503GtS c35503GtS2 = new C35503GtS(f6e.A00, h33.newMessage);
                                    C0M4 c0m43 = f6e.A05;
                                    C5QF c5qfA0k = ECF.A0k(ECJ.A0N(c0m43).A04(threadSummary5, c35503GtS2));
                                    c5qfA0k.A04 = j6;
                                    return ((C34682Gda) c0m43.get()).A03(AbstractC93734aB.A0g(c5qfA0k), threadSummary5, c35503GtS2, j7);
                                }
                            }
                        }
                        return C18N.A0G();
                    }
                    if (obj instanceof F66) {
                        F66 f66 = (F66) obj;
                        H2R h2r = (H2R) C32393FEv.A00((C32393FEv) c34199GCc.A02, 115);
                        ThreadKey threadKeyA01 = ECJ.A0O(f66.A05).A01(h2r.threadKey);
                        ImmutableList immutableListA0S = AbstractC93764aE.A0S(h2r.messageIds);
                        ((C34684Gdc) f66.A04.get()).A04(threadKeyA01, immutableListA0S);
                        DeleteMessagesResult deleteMessagesResultA0N2 = ((C100654n3) C1C7.A04(f66.A01, 49382)).A0N(new DeleteMessagesParams(threadKeyA01, ImmutableSet.A08(immutableListA0S), C0RG.A01), c34199GCc.A00, h2r.shouldRetainThreadIfEmpty.booleanValue(), false);
                        bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("deleteMessagesResult", deleteMessagesResultA0N2);
                        ThreadSummary threadSummary7 = deleteMessagesResultA0N2.A01;
                        if (threadSummary7 != null) {
                            bundleA0G.putParcelable("threadSummary", threadSummary7);
                        }
                        ImmutableList.Builder builder = ImmutableList.builder();
                        C4GG it2 = immutableListA0S.iterator();
                        while (it2.hasNext()) {
                            String str17 = (String) it2.next();
                            FbUserSession fbUserSession5 = f66.A01;
                            ImmutableList immutableListA0P = ((C100654n3) C1C7.A04(fbUserSession5, 49382)).A0P(str17, false);
                            if (C0DB.A00(immutableListA0P)) {
                                builder.addAll(immutableListA0P);
                            }
                            if (threadKeyA01 != null && f66.A00 != null) {
                                f66.A02.get();
                                if (!C31481Sx.A00()) {
                                    AbstractC33065FjM.A00(fbUserSession5, str17, threadKeyA01.A0w(), false);
                                }
                            }
                        }
                        ImmutableList immutableListBuild = builder.build();
                        if (C0DB.A00(immutableListBuild)) {
                            bundleA0G.putSerializable("messagesRepliedToRemovedMessage", immutableListBuild);
                        }
                        FbUserSession fbUserSession6 = f66.A01;
                        ThreadKey threadKey7 = deleteMessagesResultA0N2.A00;
                        if (threadKey7 != null) {
                            f66.A03.get();
                            if (threadKey7.A1Q() && (parcelable = ECK.A0W(fbUserSession6).A0F(threadKey7).A05) != null) {
                                str = "updatedInboxThreadForMontage";
                                bundle = bundleA0G;
                                parcelableA0q = parcelable;
                                bundle.putParcelable(str, parcelableA0q);
                                return bundle;
                            }
                        }
                    } else if (obj instanceof C32215F5u) {
                        C32215F5u c32215F5u = (C32215F5u) obj;
                        H5L h5l = (H5L) C32394FEw.A00((C32394FEw) c34199GCc.A02, 58);
                        if (h5l == null || h5l.messageId == null || (messageA08 = ECJ.A0G(c32215F5u.A01).A08(h5l.messageId)) == null || (immutableList = messageA08.A10) == null || immutableList.isEmpty() || ECF.A0j(immutableList, 0).A06 == null || AbstractC209799ya.A01(messageA08) || h5l.ravenActionType == EnumC32550FPa.SCREENSHOT) {
                            return C18N.A0G();
                        }
                        if (C2A7.A0l(messageA08)) {
                            ephemeralMediaState = h5l.ravenActionType == EnumC32550FPa.REPLAY ? EphemeralMediaState.EXPIRED : EphemeralMediaState.SEEN;
                            Attachment attachmentA0j = ECF.A0j(immutableList, 0);
                            jLongValue = C2A7.A0R(messageA08) ? 0L : h5l.seenTimestampMs.longValue();
                            c54982cl = new C54982cl(attachmentA0j);
                            ephemeralMediaData = attachmentA0j.A06;
                        } else {
                            Attachment attachmentA0j2 = ECF.A0j(immutableList, 0);
                            jLongValue = h5l.seenTimestampMs.longValue();
                            c54982cl = new C54982cl(attachmentA0j2);
                            ephemeralMediaData = attachmentA0j2.A06;
                            ephemeralMediaState = ephemeralMediaData.A01;
                        }
                        EphemeralMediaType ephemeralMediaType = ephemeralMediaData.A02;
                        long jLongValue2 = ephemeralMediaData.A00;
                        if (jLongValue > 0) {
                            jLongValue2 = Long.valueOf(jLongValue).longValue();
                        }
                        c54982cl.A06 = new EphemeralMediaData(ephemeralMediaState, ephemeralMediaType, jLongValue2);
                        Parcelable attachment = new Attachment(c54982cl);
                        C5QF c5qfA0k2 = ECF.A0k(messageA08);
                        c5qfA0k2.A0F(ImmutableList.m411of((Object) attachment));
                        Message messageA0g4 = AbstractC93734aB.A0g(c5qfA0k2);
                        C100654n3.A02(ECJ.A0H(c32215F5u.A02), messageA0g4, true);
                        Bundle bundleA0G3 = C18N.A0G();
                        bundleA0G3.putParcelable("target_message", messageA0g4);
                        strA00 = "updated_attachment";
                        bundleA0G = bundleA0G3;
                        parcelable2 = attachment;
                    } else if (obj instanceof F6D) {
                        F6D f6d = (F6D) obj;
                        C35817H3h c35817H3h = (C35817H3h) C32394FEw.A00((C32394FEw) c34199GCc.A02, 15);
                        EnumC94414bQ enumC94414bQ3 = EnumC94414bQ.A06;
                        C34444GSs c34444GSs4 = f6d.A06;
                        FbUserSession fbUserSession7 = f6d.A00;
                        C5QF c5qfA023 = C34444GSs.A02(threadSummaryA0E, c35817H3h.messageMetadata);
                        H5E h5e5 = c35817H3h.messageMetadata;
                        String strA0s = AbstractC93754aD.A0s(h5e5.threadKey.otherUserFbId);
                        FPB fpb = c35817H3h.eventType;
                        FPB fpb2 = FPB.VIDEO_EVENT;
                        RtcCallLogInfo rtcCallLogInfo2 = null;
                        C6GM c6gmA01 = A5J.A01(A5J.A03(c35817H3h.callCaptureAttachments), null, null, c35817H3h.answered, Boolean.valueOf(C18O.A1W(fpb, fpb2)), c35817H3h.duration, c35817H3h.startTime, h5e5.adminText, h5e5.actorFbId.toString(), strA0s, c35817H3h.callId);
                        c5qfA023.A05(C2A9.A07);
                        c5qfA023.A02(c6gmA01);
                        Message messageA0g5 = AbstractC93734aB.A0g(c5qfA023);
                        C34444GSs.A05(messageA0g5, c34444GSs4, fbUserSession7).A01(messageA0g5, EnumC182358i5.SYNC_PROTOCOL_RTC_EVENT_LOG_DELTA);
                        FTH fth2 = (FTH) C1C7.A04(fbUserSession7, 100254);
                        if (AbstractC93744aC.A0b(66271) != null) {
                            H5E h5e6 = c35817H3h.messageMetadata;
                            long jLongValue3 = h5e6.actorFbId.longValue();
                            long j8 = Long.parseLong(((UserKey) AbstractC93744aC.A0b(66271)).f3830id);
                            ThreadKey threadKeyA012 = fth2.A00.A01(h5e6.threadKey);
                            String str18 = h5e6.messageId;
                            long jLongValue4 = c35817H3h.startTime.longValue();
                            long jLongValue5 = c35817H3h.duration.longValue();
                            int i6 = c35817H3h.eventType == fpb2 ? 2 : 1;
                            int i7 = jLongValue3 == j8 ? 1 : 2;
                            Boolean bool2 = c35817H3h.answered;
                            if (bool2 != null) {
                                int i8 = bool2.booleanValue() ? 1 : 2;
                                rtcCallLogInfo2 = new RtcCallLogInfo(threadKeyA012, str18, i7, i8, i6, jLongValue5, jLongValue4);
                            }
                        }
                        if (c35817H3h.messageMetadata.threadKey.otherUserFbId != null) {
                            c34444GSs4.A05.A05(rtcCallLogInfo2);
                        }
                        NewMessageResult newMessageResultA0O3 = f6d.A03.A0O(ECG.A0b(enumC94414bQ3, messageA0g5, C18P.A0D(f6d.A02)), C34041G1k.A02, c34199GCc.A00, true);
                        bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("newMessageResult", newMessageResultA0O3);
                        H5E h5e7 = c35817H3h.messageMetadata;
                        if (h5e7 != null) {
                            Boolean bool3 = Boolean.TRUE;
                            if (bool3.equals(h5e7.shouldBuzzDevice) && !bool3.equals(c35817H3h.answered)) {
                                C34682Gda c34682Gda = f6d.A04;
                                Preconditions.checkNotNull(newMessageResultA0O3);
                                c34682Gda.A07(newMessageResultA0O3);
                                return bundleA0G;
                            }
                        }
                    } else if (obj instanceof C32214F5t) {
                        C32214F5t c32214F5t = (C32214F5t) obj;
                        bundleA0G = C18N.A0G();
                        H1O h1o = (H1O) C32393FEv.A00((C32393FEv) c34199GCc.A02, 61);
                        ThreadSummary threadSummaryA0E3 = A0E(ECJ.A0G(c32214F5t.A01), h1o.threadKey, ECJ.A0O(c32214F5t.A04));
                        if (threadSummaryA0E3 != null) {
                            HashMap mapA0w = AnonymousClass001.A0w();
                            for (C35758H1a c35758H1a : h1o.promotedAdmins) {
                                UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, ECG.A13(c35758H1a.adminFbId));
                                if (C2P5.A03(threadSummaryA0E3, userKey) == null) {
                                    throw AnonymousClass001.A0P("DeltaAdminAddedToGroupThread came with admins who are not current participants on the thread.");
                                }
                                mapA0w.put(userKey, AbstractC33156Fkt.A00(c35758H1a.adminType.intValue()));
                            }
                            C100654n3 c100654n3A0H3 = ECJ.A0H(c32214F5t.A02);
                            ImmutableList immutableList2 = threadSummaryA0E3.A1B;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            Iterator it3 = immutableList2.iterator();
                            while (it3.hasNext()) {
                                ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it3);
                                UserKey userKeyA00 = C2NN.A00(threadParticipantA0j);
                                if (mapA0w.containsKey(userKeyA00)) {
                                    C2MG c2mg = (C2MG) mapA0w.get(userKeyA00);
                                    if (c2mg != C2MG.A05) {
                                        boolean z3 = c2mg == C2MG.A02;
                                        C2ME c2me = new C2ME(threadParticipantA0j);
                                        c2me.A0F = z3;
                                        c2me.A02(c2mg);
                                        threadParticipantA0j = new ThreadParticipant(c2me);
                                    }
                                }
                                arrayListA0t.add(threadParticipantA0j);
                            }
                            ThreadKey threadKey8 = threadSummaryA0E3.A0i;
                            C100654n3.A0C(c100654n3A0H3, threadKey8, arrayListA0t);
                            Parcelable parcelableA0Y = ECK.A0Y(c100654n3A0H3.A03, threadKey8);
                            if (parcelableA0Y != null) {
                                strA00 = "promoted_group_admin_thread_summary";
                                bundleA0G = bundleA0G;
                                parcelable2 = parcelableA0Y;
                            }
                        }
                    } else {
                        if (obj instanceof C32213F5s) {
                            C32213F5s c32213F5s = (C32213F5s) obj;
                            H22 h22 = (H22) C32393FEv.A00((C32393FEv) c34199GCc.A02, 84);
                            if (h22 != null && h22.violation != null && h22.threadKey != null) {
                                if (threadSummary == null) {
                                    threadSummaryA0E = A0E(ECJ.A0G(c32213F5s.A01), h22.threadKey, ECJ.A0O(c32213F5s.A04));
                                }
                                C32387FEp c32387FEp = h22.violation;
                                int i9 = c32387FEp.setField_;
                                if (i9 != 1) {
                                    if (i9 == 2) {
                                        H2C h2c = (H2C) c32387FEp.value_;
                                        Long l3 = h2c.reviewed_timestamp_ms;
                                        if (l3 == null || h2c.visibility == null) {
                                            objArr = new Object[]{h22.threadKey, l3, h2c.visibility};
                                            str8 = "Invalid reviewed data: %s, reviewed_timestamp_ms: %s, visibility: %s";
                                            C18960nH.A0P("DeltaPolicyViolationHandler", str8, objArr);
                                        } else {
                                            c100654n3A0H = ECJ.A0H(c32213F5s.A02);
                                            long jLongValue6 = h2c.reviewed_timestamp_ms.longValue();
                                            int iOrdinal = h2c.visibility.ordinal();
                                            String str19 = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? "UNSET_OR_UNRECOGNIZED_ENUM_VALUE" : "NON_REVEALABLE" : "REVEALABLE" : "CLEAR";
                                            c2mqA0n = ECF.A0n(threadSummaryA0E);
                                            c2mqA0n.A0K = jLongValue6;
                                            c2mqA0n.A0K(str19);
                                            parcelableA0K = AbstractC35722Gzq.A0K(c100654n3A0H, ECF.A0q(c2mqA0n), threadSummaryA0E, C18P.A0D(c100654n3A0H.A02));
                                            bundleA0G = C18N.A0G();
                                            if (parcelableA0K != null) {
                                                strA00 = "policy_violation_updated_thread_summary";
                                                bundleA0G = bundleA0G;
                                                parcelable2 = parcelableA0K;
                                            }
                                        }
                                    }
                                    parcelableA0K = null;
                                    bundleA0G = C18N.A0G();
                                    if (parcelableA0K != null) {
                                    }
                                } else {
                                    C35768H1k c35768H1k = (C35768H1k) c32387FEp.value_;
                                    if (c35768H1k.reported_timestamp_ms != null) {
                                        c100654n3A0H = ECJ.A0H(c32213F5s.A02);
                                        long jLongValue7 = c35768H1k.reported_timestamp_ms.longValue();
                                        c2mqA0n = ECF.A0n(threadSummaryA0E);
                                        c2mqA0n.A0J = jLongValue7;
                                        parcelableA0K = AbstractC35722Gzq.A0K(c100654n3A0H, ECF.A0q(c2mqA0n), threadSummaryA0E, C18P.A0D(c100654n3A0H.A02));
                                        bundleA0G = C18N.A0G();
                                        if (parcelableA0K != null) {
                                        }
                                    } else {
                                        objArr = new Object[]{h22.threadKey};
                                        str8 = "Invalid reported data: %s";
                                        C18960nH.A0P("DeltaPolicyViolationHandler", str8, objArr);
                                        parcelableA0K = null;
                                        bundleA0G = C18N.A0G();
                                        if (parcelableA0K != null) {
                                        }
                                    }
                                }
                            }
                            return C18N.A0G();
                        }
                        if (obj instanceof C32201F5g) {
                            C32201F5g c32201F5g = (C32201F5g) obj;
                            H2Q h2q = (H2Q) C32393FEv.A00((C32393FEv) c34199GCc.A02, 122);
                            if (h2q != null && !C18N.A0v(C1CO.A08(), 36882039517218101L).isEmpty()) {
                                ThreadKey threadKeyA013 = ECJ.A0O(c32201F5g.A02).A01(h2q.threadKey);
                                Long l4 = h2q.mediaId;
                                H1M h1m = h2q.eventPayload;
                                H0U h0u = h1m.addressContent;
                                C1OF c1of = (C1OF) c32201F5g.A01.get();
                                int i10 = h1m.featureType.value;
                                String str20 = h0u.plainAddress;
                                Intent intentA032 = AbstractC76803hP.A03();
                                intentA032.setAction("com.facebook.orca.ACTION_MESSAGING_COMMERCE_PAYMENT_DETECTION_DATA_UPDATED");
                                intentA032.putExtra("thread_key", threadKeyA013);
                                intentA032.putExtra("com.facebook.orca.ACTION_MESSAGING_COMMERCE_PAYMENT_DETECTION_MEDIA_ID", l4);
                                intentA032.putExtra("com.facebook.orca.ACTION_MESSAGING_COMMERCE_PAYMENT_DETECTION_FEATURE_TYPE", i10);
                                intentA032.putExtra("com.facebook.orca.ACTION_MESSAGING_COMMERCE_PAYMENT_DETECTION_ADDRESS_CONTENT", str20);
                                C1OF.A02(intentA032, c1of);
                            }
                            return C18N.A0G();
                        }
                        if (obj instanceof F65) {
                            F65 f65 = (F65) obj;
                            bundleA0G = C18N.A0G();
                            H1L h1l = (H1L) C32393FEv.A00((C32393FEv) c34199GCc.A02, 52);
                            if (!C0DB.A01(h1l.participantsSubscribeMetadadta)) {
                                ThreadKey threadKeyA014 = f65.A05.A01(h1l.threadKey);
                                C101054ni c101054ni = f65.A02;
                                ThreadSummary threadSummaryA0D = c101054ni.A0D(threadKeyA014);
                                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) h1l.participantsSubscribeMetadadta);
                                ImmutableMap.Builder builderA15 = ECF.A15();
                                if (threadSummaryA0D != null) {
                                    C4GG it4 = threadSummaryA0D.Aqk().A06.A02.A00.iterator();
                                    while (it4.hasNext()) {
                                        ThreadJoinRequest threadJoinRequest = (ThreadJoinRequest) it4.next();
                                        UserKey userKey2 = threadJoinRequest.A02;
                                        if (userKey2 != null) {
                                            builderA15.put(threadJoinRequest.A03, userKey2);
                                        }
                                    }
                                }
                                ImmutableMap immutableMapBuild = builderA15.build();
                                sQLiteDatabaseA062 = AbstractC93764aE.A06(f65.A00);
                                AbstractC058503g.A01(sQLiteDatabaseA062, 1388212703);
                                try {
                                    ContentValues contentValuesA0A2 = AbstractC93734aB.A0A();
                                    int size = immutableListCopyOf.size();
                                    for (int i11 = 0; i11 < size; i11++) {
                                        H4Q h4q = (H4Q) immutableListCopyOf.get(i11);
                                        UserKey userKeyA0a = C18N.A0a(ECG.A13(h4q.participantFbId));
                                        UserKey userKeyA002 = (UserKey) immutableMapBuild.get(userKeyA0a);
                                        if (userKeyA002 == null) {
                                            userKeyA002 = UserKey.A00(h4q.subscribeActorFbid);
                                        }
                                        FP6 fp6 = h4q.subscribeSource;
                                        Integer numValueOf = Integer.valueOf(fp6 != null ? fp6.value : 0);
                                        contentValuesA0A2.put("thread_key", threadKeyA014.A0z());
                                        contentValuesA0A2.put("user_key", userKeyA0a.A04());
                                        Integer num = C0RG.A00;
                                        contentValuesA0A2.put("type", AbstractC33081Fjd.A00(num));
                                        contentValuesA0A2.put("inviter_user_key", userKeyA002.A04());
                                        if (numValueOf != null) {
                                            contentValuesA0A2.put("request_source", numValueOf);
                                        }
                                        if (sQLiteDatabaseA062.update("thread_participants", contentValuesA0A2, "thread_key=? AND type=? AND user_key=?", new String[]{threadKeyA014.A0z(), AbstractC33081Fjd.A00(num), userKeyA0a.A04()}) == 0) {
                                            AbstractC058503g.A00(683658476);
                                            sQLiteDatabaseA062.replaceOrThrow("thread_participants", null, contentValuesA0A2);
                                            AbstractC058503g.A00(1577832954);
                                        }
                                        contentValuesA0A2.clear();
                                    }
                                    sQLiteDatabaseA062.setTransactionSuccessful();
                                    AbstractC058503g.A03(sQLiteDatabaseA062, 277287145);
                                    Parcelable parcelableA0D = c101054ni.A0D(threadKeyA014);
                                    if (parcelableA0D != null) {
                                        str = "participants_subscribe_md_thread_summary";
                                        bundle = bundleA0G;
                                        parcelableA0q = parcelableA0D;
                                        bundle.putParcelable(str, parcelableA0q);
                                        return bundle;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    i2 = 161839173;
                                    AbstractC058503g.A03(sQLiteDatabaseA062, i2);
                                    throw th;
                                }
                            }
                        } else if (obj instanceof F6V) {
                            F6V f6v = (F6V) obj;
                            C32394FEw c32394FEw2 = (C32394FEw) c34199GCc.A02;
                            H3W h3w = (H3W) C32394FEw.A00(c32394FEw2, 8);
                            if (F6V.A00(f6v, c32394FEw2)) {
                                return C18N.A0G();
                            }
                            ThreadSummary threadSummaryA0E4 = A0E(f6v.A03, h3w.messageMetadata.threadKey, f6v.A07);
                            bundleA0G = C18N.A0G();
                            if (threadSummaryA0E4 != null) {
                                FbUserSession fbUserSession8 = f6v.A00;
                                long j9 = c34199GCc.A00;
                                List<C35855H4t> list2 = h3w.addedParticipants;
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                for (C35855H4t c35855H4t2 : list2) {
                                    UserKey userKey3 = new UserKey(EnumC27841Bf.FACEBOOK, ECG.A13(c35855H4t2.userFbId));
                                    C79113lz c79113lzA0l = ECF.A0l();
                                    c79113lzA0l.A0A = userKey3;
                                    c79113lzA0l.A0E = c35855H4t2.fullName;
                                    arrayListA0t2.add(c79113lzA0l.A00());
                                }
                                C0SN c0snA00 = GG5.A00(h3w.addedParticipants);
                                ArrayList arrayListA01 = GG5.A01(h3w.addedParticipants);
                                C100654n3 c100654n35 = f6v.A04;
                                c100654n35.A0I.A01(arrayListA01);
                                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                ImmutableList immutableList3 = threadSummaryA0E4.A1B;
                                C24750yX.A0C(immutableList3);
                                arrayListA0t3.addAll(immutableList3);
                                C0SN c0sn = new C0SN(arrayListA0t3.size());
                                Iterator it5 = arrayListA0t3.iterator();
                                while (it5.hasNext()) {
                                    c0sn.add(C2NN.A00(AbstractC93734aB.A0j(it5)));
                                }
                                Iterator it6 = c0snA00.iterator();
                                while (it6.hasNext()) {
                                    ThreadParticipant threadParticipantA0j2 = AbstractC93734aB.A0j(it6);
                                    if (!c0sn.contains(C2NN.A00(threadParticipantA0j2))) {
                                        arrayListA0t3.add(threadParticipantA0j2);
                                    }
                                }
                                ThreadKey threadKey9 = threadSummaryA0E4.A0i;
                                C100654n3.A0C(c100654n35, threadKey9, arrayListA0t3);
                                ThreadSummary threadSummaryA0Y = ECK.A0Y(c100654n35.A03, threadKey9);
                                C34444GSs c34444GSs5 = f6v.A06;
                                C5QF c5qfA024 = C34444GSs.A02(threadSummaryA0Y, h3w.messageMetadata);
                                c5qfA024.A05(C2A9.A03);
                                c5qfA024.A0E(arrayListA0t2);
                                Message messageA0g6 = AbstractC93734aB.A0g(c5qfA024);
                                C34444GSs.A05(messageA0g6, c34444GSs5, fbUserSession8).A01(messageA0g6, EnumC182358i5.SYNC_PROTOCOL_PARTICIPANTS_ADDED_DELTA);
                                NewMessageResult newMessageResultA0O4 = c100654n35.A0O(ECG.A0b(EnumC94414bQ.A06, messageA0g6, f6v.A01.now()), AbstractC33389Foi.A00(h3w.messageMetadata), j9, true);
                                AnonymousClass066.A00(newMessageResultA0O4);
                                NewMessageResult newMessageResult4 = new NewMessageResult(newMessageResultA0O4.freshness, newMessageResultA0O4.A01, newMessageResultA0O4.A02, threadSummaryA0Y, newMessageResultA0O4.clientTimeMs);
                                bundleA0G.putParcelable("newMessageResult", newMessageResult4);
                                bundleA0G.putParcelable("threadSummary", newMessageResult4.A03);
                                return bundleA0G;
                            }
                        } else if (obj instanceof F6K) {
                            F6K f6k = (F6K) obj;
                            H3H h3h = (H3H) C32394FEw.A00((C32394FEw) c34199GCc.A02, 9);
                            ThreadSummary threadSummaryA0E5 = A0E(f6k.A05, h3h.messageMetadata.threadKey, f6k.A09);
                            bundleA0G = C18N.A0G();
                            if (threadSummaryA0E5 != null) {
                                long j10 = c34199GCc.A00;
                                long jLongValue8 = h3h.leftParticipantFbId.longValue();
                                EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
                                UserKey userKey4 = new UserKey(enumC27841Bf, Long.toString(jLongValue8));
                                C79113lz c79113lzA0l2 = ECF.A0l();
                                c79113lzA0l2.A0A = userKey4;
                                Parcelable newMessageResult5 = null;
                                c79113lzA0l2.A0E = null;
                                ParticipantInfo participantInfoA00 = c79113lzA0l2.A00();
                                C34444GSs c34444GSs6 = f6k.A08;
                                FbUserSession fbUserSession9 = f6k.A00;
                                H5E h5e8 = h3h.messageMetadata;
                                C35505GtU c35505GtU2 = new C35505GtU();
                                c35505GtU2.A00 = h5e8;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                long jLongValue9 = h5e8.actorFbId.longValue();
                                ImmutableList immutableList4 = threadSummaryA0E5.A1B;
                                String string4 = Long.toString(jLongValue9);
                                ParticipantInfo participantInfoA02 = C2NJ.A02(string4, immutableList4);
                                if (participantInfoA02 != null || (participantInfoA02 = C2NJ.A02(string4, threadSummaryA0E5.A17)) != null) {
                                    ThreadKey threadKey10 = threadSummaryA0E5.A0i;
                                    C5QF c5qfA012 = C34444GSs.A01(participantInfoA02, threadKey10, c35505GtU2);
                                    c5qfA012.A05(C2A9.A0P);
                                    c5qfA012.A0E(ImmutableList.m411of((Object) participantInfoA00));
                                    Message messageA0g7 = AbstractC93734aB.A0g(c5qfA012);
                                    C34444GSs.A05(messageA0g7, c34444GSs6, fbUserSession9).A01(messageA0g7, EnumC182358i5.SYNC_PROTOCOL_PARTICIPANT_LEFT_GROUP_DELTA);
                                    NewMessageResult newMessageResult6 = new NewMessageResult(EnumC94414bQ.A06, messageA0g7, null, null, f6k.A01.now());
                                    C100654n3 c100654n36 = f6k.A06;
                                    NewMessageResult newMessageResultA0O5 = c100654n36.A0O(newMessageResult6, AbstractC33389Foi.A00(h3h.messageMetadata), j10, true);
                                    UserKey userKey5 = new UserKey(enumC27841Bf, ECG.A13(h3h.leftParticipantFbId));
                                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                    C4GG it7 = immutableList4.iterator();
                                    while (it7.hasNext()) {
                                        ThreadParticipant threadParticipantA0j3 = AbstractC93734aB.A0j(it7);
                                        if (!C2NN.A00(threadParticipantA0j3).equals(userKey5)) {
                                            arrayListA0t4.add(threadParticipantA0j3);
                                        }
                                    }
                                    C100654n3.A0C(c100654n36, threadKey10, arrayListA0t4);
                                    ThreadSummary threadSummaryA0Y2 = ECK.A0Y(c100654n36.A03, threadKey10);
                                    if (threadSummaryA0Y2 != null && userKey5.equals(ECF.A1B())) {
                                        C2MQ c2mqA0n3 = ECF.A0n(threadSummaryA0Y2);
                                        c2mqA0n3.A2W = false;
                                        c2mqA0n3.A29 = false;
                                        c2mqA0n3.A2Z = false;
                                        threadSummaryA0Y2 = ECF.A0q(c2mqA0n3);
                                        c100654n36.A0L(threadSummaryA0Y2, null, C18P.A0D(c100654n36.A02));
                                    }
                                    AnonymousClass066.A00(newMessageResultA0O5);
                                    newMessageResult5 = new NewMessageResult(newMessageResultA0O5.freshness, newMessageResultA0O5.A01, newMessageResultA0O5.A02, threadSummaryA0Y2, newMessageResultA0O5.clientTimeMs);
                                }
                                str = "newMessageResult";
                                bundle = bundleA0G;
                                parcelableA0q = newMessageResult5;
                                bundle.putParcelable(str, parcelableA0q);
                                return bundle;
                            }
                        } else if (obj instanceof F6C) {
                            F6C f6c = (F6C) obj;
                            C35819H3j c35819H3j = (C35819H3j) C32394FEw.A00((C32394FEw) c34199GCc.A02, 26);
                            EnumC94414bQ enumC94414bQ4 = EnumC94414bQ.A06;
                            C5QF c5qfA025 = C34444GSs.A02(threadSummaryA0E, c35819H3j.messageMetadata);
                            c5qfA025.A05(AbstractC33153Fkq.A00(c35819H3j.messageType));
                            c5qfA025.A0P = new PaymentTransactionData(String.valueOf(c35819H3j.transferId), null, 0, 0L, 0L);
                            NewMessageResult newMessageResultA0O6 = f6c.A03.A0O(new NewMessageResult(enumC94414bQ4, AbstractC93734aB.A0g(c5qfA025), null, null, f6c.A01.now()), C34041G1k.A02, c34199GCc.A00, true);
                            bundleA0G = C18N.A0G();
                            bundleA0G.putParcelable("newMessageResult", newMessageResultA0O6);
                            H5E h5e9 = c35819H3j.messageMetadata;
                            if (h5e9 != null && Boolean.TRUE.equals(h5e9.shouldBuzzDevice)) {
                                C34682Gda c34682Gda2 = f6c.A04;
                                Preconditions.checkNotNull(newMessageResultA0O6);
                                c34682Gda2.A07(newMessageResultA0O6);
                                return bundleA0G;
                            }
                        } else {
                            if (obj instanceof C32206F5l) {
                                C32206F5l c32206F5l = (C32206F5l) obj;
                                C32394FEw c32394FEw3 = (C32394FEw) c34199GCc.A02;
                                H5C h5c = ((H5J) C32394FEw.A00(c32394FEw3, 51)).deltaNewMessage;
                                H5C h5c2 = ((H5J) C32394FEw.A00(c32394FEw3, 51)).repliedToMessage;
                                long jA04 = A04(c32206F5l.A02, h5c, c34199GCc);
                                FbUserSession fbUserSession10 = c32206F5l.A00;
                                C35503GtS c35503GtS3 = new C35503GtS(fbUserSession10, h5c);
                                C0M4 c0m44 = c32206F5l.A03;
                                Message messageA04 = ECJ.A0N(c0m44).A04(threadSummaryA0E, c35503GtS3);
                                c32206F5l.A01.get();
                                return ((C34682Gda) c0m44.get()).A03(GG4.A00(fbUserSession10, messageA04, threadSummaryA0E, EnumC32548FOy.REGULAR, h5c2), threadSummaryA0E, c35503GtS3, jA04);
                            }
                            if (obj instanceof F6J) {
                                F6J f6j = (F6J) obj;
                                H5C h5c3 = (H5C) C32394FEw.A00((C32394FEw) c34199GCc.A02, 2);
                                long jA042 = A04(f6j.A04, h5c3, c34199GCc);
                                MessagesSyncLogger messagesSyncLogger = (MessagesSyncLogger) f6j.A06.get();
                                Long l5 = h5c3.messageMetadata.timestamp;
                                if (messagesSyncLogger.A03.get() == C02P.A0Q) {
                                    long jA0D2 = C18P.A0D(messagesSyncLogger.A01);
                                    C0M4 c0m45 = messagesSyncLogger.A00;
                                    long jA00 = ((C27U) c0m45.get()).A03() ? jA0D2 - ((C27U) c0m45.get()).A00() : -1L;
                                    long jLongValue10 = l5 != null ? jA0D2 - l5.longValue() : -1L;
                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(messagesSyncLogger.A02), "android_messenger_sync_latency");
                                    if (c62112rgA0A.isSampled()) {
                                        c62112rgA0A.A6X("latency", Long.valueOf(jLongValue10));
                                        c62112rgA0A.A7f("type", "NewMessage");
                                        c62112rgA0A.A6X("connection_period", Long.valueOf(jA00));
                                        c62112rgA0A.A7f("extra", messagesSyncLogger.A04 ? "b" : "f");
                                        c62112rgA0A.Beo();
                                    }
                                }
                                C34682Gda c34682GdaA0N2 = ECJ.A0N(f6j.A07);
                                C35503GtS c35503GtS4 = new C35503GtS(c34682GdaA0N2.A00, h5c3);
                                bundleA0G = c34682GdaA0N2.A03(c34682GdaA0N2.A04(threadSummaryA0E, c35503GtS4), threadSummaryA0E, c35503GtS4, jA042);
                                Parcelable parcelableA0M = ECJ.A0H(f6j.A03).A0M(threadSummaryA0E, C18N.A0g());
                                if (parcelableA0M != null) {
                                    str = "isAllUnreadMessageMissedCallXmaThreadSummary";
                                    bundle = bundleA0G;
                                    parcelableA0q = parcelableA0M;
                                    bundle.putParcelable(str, parcelableA0q);
                                    return bundle;
                                }
                            } else if (obj instanceof C32200F5f) {
                                C32200F5f c32200F5f = (C32200F5f) obj;
                                bundleA0G = C18N.A0G();
                                H1G h1g = (H1G) C32393FEv.A00((C32393FEv) c34199GCc.A02, 89);
                                if (h1g.threadKey != null && h1g.hasSeen != null) {
                                    FbUserSession fbUserSession11 = c32200F5f.A00;
                                    ThreadSummary threadSummaryA0E6 = A0E((C101054ni) C1C7.A04(fbUserSession11, 49185), h1g.threadKey, ECJ.A0O(c32200F5f.A02));
                                    if (threadSummaryA0E6 != null) {
                                        C100654n3 c100654n3A0X = ECK.A0X(fbUserSession11);
                                        boolean zBooleanValue2 = h1g.hasSeen.booleanValue();
                                        long jA0D3 = C18P.A0D(c32200F5f.A01);
                                        NewFriendBumpThreadData newFriendBumpThreadData = threadSummaryA0E6.A0n;
                                        Parcelable parcelable3 = threadSummaryA0E6;
                                        if (newFriendBumpThreadData != null) {
                                            long j11 = newFriendBumpThreadData.A00;
                                            NewFriendBumpThreadData newFriendBumpThreadData2 = new NewFriendBumpThreadData();
                                            newFriendBumpThreadData2.A00 = j11;
                                            newFriendBumpThreadData2.A01 = zBooleanValue2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C2MQ c2mqA0n4 = ECF.A0n(threadSummaryA0E6);
                                            c2mqA0n4.A0n = newFriendBumpThreadData2;
                                            Parcelable parcelableA0K3 = AbstractC35722Gzq.A0K(c100654n3A0X, ECF.A0q(c2mqA0n4), null, jA0D3);
                                            parcelable3 = parcelableA0K3;
                                        }
                                        str = "new_friend_bump_thread_summary";
                                        bundle = bundleA0G;
                                        parcelableA0q = parcelable3;
                                        bundle.putParcelable(str, parcelableA0q);
                                        return bundle;
                                    }
                                }
                            } else if (obj instanceof C32205F5k) {
                                C32205F5k c32205F5k = (C32205F5k) obj;
                                H1C h1c = (H1C) C32393FEv.A00((C32393FEv) c34199GCc.A02, 86);
                                FbUserSession fbUserSession12 = c32205F5k.A00;
                                FetchThreadResult fetchThreadResultA0G2 = ((C101054ni) C1C7.A04(fbUserSession12, 49185)).A0G(ECJ.A0O(c32205F5k.A03).A01(h1c.threadKey), 0);
                                ThreadSummary threadSummary8 = fetchThreadResultA0G2.A05;
                                bundleA0G = C18N.A0G();
                                if (threadSummary8 != null) {
                                    ThreadKey threadKey11 = threadSummary8.A0i;
                                    C28051Cd c28051Cd2 = C1DM.A08;
                                    C28051Cd c28051CdA05 = C5S3.A05(threadKey11);
                                    C100654n3 c100654n3A0X2 = ECK.A0X(fbUserSession12);
                                    NotificationSetting notificationSettingA00 = C2MM.A00(h1c.muteUntil.longValue());
                                    long j12 = fetchThreadResultA0G2.A01;
                                    C2MQ c2mqA0n5 = ECF.A0n(threadSummary8);
                                    c2mqA0n5.A04(notificationSettingA00);
                                    c100654n3A0X2.A0L(ECF.A0q(c2mqA0n5), null, j12);
                                    C48c c48cA0V2 = C18P.A0V(c32205F5k.A01);
                                    c48cA0V2.CkB(c28051CdA05, h1c.muteUntil.longValue());
                                    c48cA0V2.commit();
                                    ECF.A0e(c32205F5k.A02).A0N(false);
                                    str = "muted_reactions_thread_summary";
                                    bundle = bundleA0G;
                                    parcelableA0q = threadSummary8;
                                    bundle.putParcelable(str, parcelableA0q);
                                    return bundle;
                                }
                            } else {
                                if (obj instanceof C32212F5r) {
                                    C32212F5r c32212F5r = (C32212F5r) obj;
                                    C35783H1z c35783H1z = (C35783H1z) C32393FEv.A00((C32393FEv) c34199GCc.A02, 17);
                                    c32212F5r.A03.get();
                                    ThreadKey threadKeyA00 = C868742j.A00(c35783H1z.threadKey.threadFbId.longValue());
                                    if (ECK.A0Y(c32212F5r.A00, threadKeyA00) == null) {
                                        return C18N.A0G();
                                    }
                                    if (C0DB.A00(c35783H1z.participantsAdded)) {
                                        setEmptySet = GG5.A00(c35783H1z.participantsAdded);
                                        listEmptyList = GG5.A01(c35783H1z.participantsAdded);
                                    } else {
                                        setEmptySet = Collections.emptySet();
                                        listEmptyList = Collections.emptyList();
                                    }
                                    if (C0DB.A00(c35783H1z.participantsRemoved)) {
                                        EmptySet = new C0SN(c35783H1z.participantsRemoved.size());
                                        Iterator it8 = c35783H1z.participantsRemoved.iterator();
                                        while (it8.hasNext()) {
                                            EmptySet.add(UserKey.A00((Long) it8.next()));
                                        }
                                    } else {
                                        EmptySet = Collections.emptySet();
                                    }
                                    C100654n3 c100654n3A0H4 = ECJ.A0H(c32212F5r.A01);
                                    Preconditions.checkNotNull(threadKeyA00);
                                    Preconditions.checkNotNull(setEmptySet);
                                    Preconditions.checkNotNull(EmptySet);
                                    if (!EmptySet.isEmpty() || !setEmptySet.isEmpty()) {
                                        Iterator it9 = setEmptySet.iterator();
                                        while (it9.hasNext()) {
                                            Preconditions.checkArgument(!EmptySet.contains(C2NN.A00(AbstractC93734aB.A0j(it9))), "Attempted to simultaneously add and remove a thread participant.");
                                        }
                                        if (!listEmptyList.isEmpty()) {
                                            c100654n3A0H4.A0I.A01(listEmptyList);
                                        }
                                        sQLiteDatabaseA06 = AbstractC93754aD.A0F(c100654n3A0H4.A0F);
                                        Integer num2 = C0RG.A00;
                                        if (!setEmptySet.isEmpty() || !EmptySet.isEmpty()) {
                                            C101154nt c101154ntA00 = AbstractC105354x7.A00(new C38171l0("thread_key", threadKeyA00.A0z()), new C38171l0("type", AbstractC33081Fjd.A00(num2)), new C6GI("user_key", EmptySet));
                                            ContentValues contentValuesA0A3 = AbstractC93734aB.A0A();
                                            AbstractC058503g.A01(sQLiteDatabaseA06, 22944014);
                                            try {
                                                AbstractC93754aD.A16(sQLiteDatabaseA06, c101154ntA00, "thread_participants");
                                                Iterator it10 = setEmptySet.iterator();
                                                while (it10.hasNext()) {
                                                    GSS.A01(contentValuesA0A3, threadKeyA00, AbstractC93734aB.A0j(it10), num2);
                                                    AbstractC058503g.A00(1118764443);
                                                    sQLiteDatabaseA06.insertWithOnConflict("thread_participants", null, contentValuesA0A3, 5);
                                                    AbstractC058503g.A00(-9499871);
                                                    contentValuesA0A3.clear();
                                                }
                                                sQLiteDatabaseA06.setTransactionSuccessful();
                                                AbstractC058503g.A03(sQLiteDatabaseA06, 1416032281);
                                            } catch (Throwable th4) {
                                                th = th4;
                                                i = -1391229841;
                                            }
                                        }
                                    }
                                    ImmutableList immutableList5 = threadSummaryA0E.A1B;
                                    HashMap mapA0w2 = AnonymousClass001.A0w();
                                    Iterator it11 = setEmptySet.iterator();
                                    while (it11.hasNext()) {
                                        ThreadParticipant threadParticipantA0j4 = AbstractC93734aB.A0j(it11);
                                        Preconditions.checkArgument(!EmptySet.contains(C2NN.A00(threadParticipantA0j4)), "Attempted to simultaneously add and remove a thread participant.");
                                        mapA0w2.put(C2NN.A00(threadParticipantA0j4), threadParticipantA0j4);
                                    }
                                    C4GG it12 = immutableList5.iterator();
                                    while (it12.hasNext()) {
                                        ThreadParticipant threadParticipantA0j5 = AbstractC93734aB.A0j(it12);
                                        if (!EmptySet.contains(C2NN.A00(threadParticipantA0j5))) {
                                            mapA0w2.put(C2NN.A00(threadParticipantA0j5), threadParticipantA0j5);
                                        }
                                    }
                                    ImmutableList immutableListCopyOf2 = ImmutableList.copyOf(mapA0w2.values());
                                    C2MQ c2mqA0n6 = ECF.A0n(threadSummaryA0E);
                                    c2mqA0n6.A0D(ImmutableList.copyOf((Collection) immutableListCopyOf2));
                                    Parcelable parcelableA0q2 = ECF.A0q(c2mqA0n6);
                                    Bundle bundleA0G4 = C18N.A0G();
                                    bundleA0G4.putParcelable("threadSummary", parcelableA0q2);
                                    str = "montage_participants_update_thread_summary";
                                    bundle = bundleA0G4;
                                    parcelableA0q = parcelableA0q2;
                                    bundle.putParcelable(str, parcelableA0q);
                                    return bundle;
                                }
                                if (obj instanceof F6O) {
                                    F6O f6o = (F6O) obj;
                                    return f6o.A0h(threadSummaryA0E, new C35502GtR(f6o.A00, (H30) C32394FEw.A00((C32394FEw) c34199GCc.A02, 32)), c34199GCc.A00);
                                }
                                if (!(obj instanceof F6B)) {
                                    if (obj instanceof C32204F5j) {
                                        C32204F5j c32204F5j = (C32204F5j) obj;
                                        H4F h4f = (H4F) C32393FEv.A00((C32393FEv) c34199GCc.A02, 55);
                                        H5C h5c4 = h4f.message;
                                        long jA043 = A04(c32204F5j.A02, h5c4, c34199GCc);
                                        FbUserSession fbUserSession13 = c32204F5j.A00;
                                        C35503GtS c35503GtS5 = new C35503GtS(fbUserSession13, h5c4);
                                        C0M4 c0m46 = c32204F5j.A03;
                                        Message messageA042 = ECJ.A0N(c0m46).A04(threadSummaryA0E, c35503GtS5);
                                        c32204F5j.A01.get();
                                        return ((C34682Gda) c0m46.get()).A03(GG4.A00(fbUserSession13, messageA042, threadSummaryA0E, h4f.replyType, h4f.repliedToMessage), threadSummaryA0E, c35503GtS5, jA043);
                                    }
                                    if (obj instanceof F6F) {
                                        F6F f6f = (F6F) obj;
                                        C35847H4l c35847H4l = (C35847H4l) C32393FEv.A00((C32393FEv) c34199GCc.A02, 67);
                                        if (c35847H4l.messageID != null && c35847H4l.deletionTimestamp.longValue() != 0) {
                                            FbUserSession fbUserSession14 = f6f.A01;
                                            Message messageA082 = ((C101054ni) C1C7.A04(fbUserSession14, 49185)).A08(c35847H4l.messageID);
                                            if (messageA082 != null) {
                                                ImmutableList immutableList6 = messageA082.A18;
                                                ImmutableList immutableList7 = messageA082.A10;
                                                C117495fe c117495fe = (C117495fe) C1C7.A04(fbUserSession14, 132626);
                                                if (immutableList6 != null) {
                                                    Iterator it13 = immutableList6.iterator();
                                                    while (it13.hasNext()) {
                                                        MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it13);
                                                        c117495fe.A01(GLD.A00(mediaResourceA0q));
                                                        Uri uri2 = mediaResourceA0q.A0G;
                                                        if (uri2 != null) {
                                                            ((C2DT) f6f.A04.get()).A0G(uri2);
                                                        }
                                                        Uri uri3 = mediaResourceA0q.A0F;
                                                        if (uri3 != null) {
                                                            ((C2DT) f6f.A04.get()).A0G(uri3);
                                                        }
                                                    }
                                                }
                                                if (immutableList7 != null) {
                                                    HashSet hashSetA0x = AnonymousClass001.A0x();
                                                    Iterator it14 = immutableList7.iterator();
                                                    while (it14.hasNext()) {
                                                        hashSetA0x.add(((Attachment) it14.next()).A0H);
                                                    }
                                                    synchronized (c117495fe) {
                                                        Iterator it15 = hashSetA0x.iterator();
                                                        while (it15.hasNext()) {
                                                            GLD gld = (GLD) c117495fe.A01.get(AnonymousClass001.A0h(it15));
                                                            if (gld != null) {
                                                                c117495fe.A00.BUV(gld);
                                                            }
                                                        }
                                                    }
                                                }
                                                C1738489v c1738489v = (C1738489v) C1C7.A04(fbUserSession14, 66938);
                                                if (c1738489v.A01 != null && c1738489v.A02 != null) {
                                                    Iterator it16 = c1738489v.mediaMessageListeners.iterator();
                                                    while (it16.hasNext()) {
                                                        ((HNQ) it16.next()).CFD(messageA082);
                                                    }
                                                    ImmutableList.Builder builder2 = ImmutableList.builder();
                                                    ImmutableList immutableList8 = c1738489v.A02;
                                                    if (immutableList8 != null) {
                                                        C4GG c4ggA0e = C18N.A0e(immutableList8);
                                                        while (c4ggA0e.hasNext()) {
                                                            MediaMessageItem mediaMessageItem = (MediaMessageItem) c4ggA0e.next();
                                                            Message messageAzZ = mediaMessageItem.AzZ();
                                                            if (messageAzZ != null && !C24750yX.areEqual(messageAzZ.A1f, messageA082.A1f)) {
                                                                builder2.add((Object) mediaMessageItem);
                                                            }
                                                        }
                                                        c1738489v.A02 = builder2.build();
                                                    }
                                                }
                                                ((C6UZ) f6f.A02.get()).A03(fbUserSession14, messageA082);
                                                Bundle bundleA0G5 = C18N.A0G();
                                                Boolean bool4 = c35847H4l.shouldHideTombstone;
                                                if (bool4 != null) {
                                                    z = bool4.booleanValue() ? false : true;
                                                }
                                                ThreadKey threadKeyA015 = ECJ.A0O(f6f.A07).A01(c35847H4l.threadKey);
                                                if (z) {
                                                    j = c34199GCc.A00;
                                                    parcelableA0N = null;
                                                    String str21 = (threadSummary == null || (enumC28011By = threadSummaryA0E.A0c) == null || !C18O.A1W(enumC28011By, EnumC28011By.A0E)) ? null : c35847H4l.tombstoneText;
                                                    String str22 = messageA082.A1f;
                                                    if (str22 != null) {
                                                        C5QF c5qf = new C5QF();
                                                        c5qf.A0D(str22);
                                                        c5qf.A1q = messageA082.A1q;
                                                        c5qf.A0V = messageA082.A0V;
                                                        c5qf.A05 = messageA082.A05;
                                                        c5qf.A04 = messageA082.A04;
                                                        c5qf.A03 = messageA082.A03;
                                                        c5qf.A0L = messageA082.A0L;
                                                        c5qf.A0K = messageA082.A0K;
                                                        c5qf.A06 = c35847H4l.deletionTimestamp.longValue();
                                                        ECH.A1O(c5qf, str21);
                                                        parcelableA0N = ECK.A0X(fbUserSession14).A0O(new NewMessageResult(EnumC94414bQ.A06, AbstractC93734aB.A0g(c5qf), null, null, C18P.A0D(f6f.A03)), C34041G1k.A02, j, true);
                                                    }
                                                    str7 = "unsent_message_result";
                                                } else {
                                                    F66 f662 = (F66) C1C7.A04(fbUserSession14, 100353);
                                                    ImmutableList immutableListM411of2 = ImmutableList.m411of((Object) c35847H4l.messageID);
                                                    j = c34199GCc.A00;
                                                    parcelableA0N = ((C100654n3) C1C7.A04(f662.A01, 49382)).A0N(new DeleteMessagesParams(threadKeyA015, ImmutableSet.A08(immutableListM411of2), C0RG.A01), j, AbstractC22359AkK.A1X(c35847H4l.shouldRetainThreadIfEmpty), false);
                                                    str7 = "deleteMessagesResult";
                                                }
                                                bundleA0G5.putParcelable(str7, parcelableA0N);
                                                ImmutableList immutableListA0P2 = ECK.A0X(fbUserSession14).A0P(c35847H4l.messageID, z);
                                                if (threadKeyA015 != null && f6f.A00 != null) {
                                                    f6f.A06.get();
                                                    if (!C31481Sx.A00()) {
                                                        AbstractC33065FjM.A00(fbUserSession14, c35847H4l.messageID, threadKeyA015.A0w(), true);
                                                    }
                                                }
                                                if (C0DB.A00(immutableListA0P2)) {
                                                    bundleA0G5.putSerializable("messages_replied_to_recalled_message", immutableListA0P2);
                                                }
                                                ((GC5) f6f.A05.get()).A01(c35847H4l.threadKey, c35847H4l.messageID, j);
                                                return bundleA0G5;
                                            }
                                        }
                                        return C18N.A0G();
                                    }
                                    if (obj instanceof F6Y) {
                                        F6Y f6y = (F6Y) obj;
                                        C35852H4q c35852H4q = (C35852H4q) C32393FEv.A00((C32393FEv) c34199GCc.A02, 10);
                                        Message messageA083 = f6y.A03.A08(c35852H4q.messageId);
                                        if (messageA083 == null) {
                                            return C18N.A0G();
                                        }
                                        HashMultimap hashMultimap = null;
                                        UserKey userKeyA0a2 = C18N.A0a(String.valueOf(c35852H4q.userId));
                                        FP4 fp4 = c35852H4q.action;
                                        int iOrdinal2 = fp4.ordinal();
                                        if (iOrdinal2 == 0) {
                                            fbUserSession = f6y.A00;
                                            String str23 = c35852H4q.messageId;
                                            String str24 = c35852H4q.reaction;
                                            Long lValueOf = Long.valueOf(AbstractC93754aD.A0A(c35852H4q.reactionTimestamp));
                                            Integer numValueOf2 = Integer.valueOf(C18P.A03(c35852H4q.reactionStyle));
                                            i3 = 32933;
                                            sQLiteDatabaseA06 = ((C44A) C1C7.A04(fbUserSession, 32933)).A00.AVx();
                                            AbstractC058503g.A01(sQLiteDatabaseA06, 1937281505);
                                            try {
                                                ContentValues contentValuesA0A4 = AbstractC93734aB.A0A();
                                                str4 = TraceFieldType.MsgId;
                                                contentValuesA0A4.put(TraceFieldType.MsgId, str23);
                                                str5 = "user_key";
                                                contentValuesA0A4.put("user_key", userKeyA0a2.toString());
                                                contentValuesA0A4.put("reaction", str24);
                                                contentValuesA0A4.put("reaction_timestamp", lValueOf);
                                                contentValuesA0A4.put("reaction_style", numValueOf2);
                                                str6 = "message_reactions";
                                                AbstractC058503g.A00(1012113165);
                                                sQLiteDatabaseA06.replaceOrThrow("message_reactions", null, contentValuesA0A4);
                                                AbstractC058503g.A00(-1924952802);
                                                sQLiteDatabaseA06.setTransactionSuccessful();
                                                i4 = -647940082;
                                                AbstractC058503g.A03(sQLiteDatabaseA06, i4);
                                                String str25 = c35852H4q.messageId;
                                                SQLiteDatabase sQLiteDatabaseAVx = ((C44A) C1C7.A04(fbUserSession, i3)).A00.AVx();
                                                C38171l0 c38171l0 = new C38171l0(str4, str25);
                                                cursorQuery = sQLiteDatabaseAVx.query(str6, GGd.A00, c38171l0.A01(), c38171l0.A02(), null, null, null);
                                                if (cursorQuery != null) {
                                                }
                                                Bundle bundleA0G6 = C18N.A0G();
                                                if (hashMultimap != null) {
                                                }
                                                bundleA0G6.putParcelable("reacted_message", messageA083);
                                                bundleA0G6.putParcelable("thread_summary", threadSummaryA0E);
                                                return bundleA0G6;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                i = -1369772046;
                                            }
                                        } else {
                                            if (iOrdinal2 != 1) {
                                                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(fp4, "Got unexpected action while processing DeltaMessageReaction: ", AnonymousClass001.A0k()));
                                            }
                                            fbUserSession = f6y.A00;
                                            String str26 = c35852H4q.messageId;
                                            i3 = 32933;
                                            sQLiteDatabaseA06 = ((C44A) C1C7.A04(fbUserSession, 32933)).A00.AVx();
                                            AbstractC058503g.A01(sQLiteDatabaseA06, 1355653897);
                                            try {
                                                str4 = TraceFieldType.MsgId;
                                                C38171l0 c38171l02 = new C38171l0(TraceFieldType.MsgId, str26);
                                                str5 = "user_key";
                                                C101154nt c101154ntA002 = AbstractC105354x7.A00(c38171l02, new C38171l0("user_key", userKeyA0a2.toString()));
                                                str6 = "message_reactions";
                                                AbstractC93754aD.A16(sQLiteDatabaseA06, c101154ntA002, "message_reactions");
                                                sQLiteDatabaseA06.setTransactionSuccessful();
                                                i4 = -376401500;
                                                AbstractC058503g.A03(sQLiteDatabaseA06, i4);
                                                String str252 = c35852H4q.messageId;
                                                SQLiteDatabase sQLiteDatabaseAVx2 = ((C44A) C1C7.A04(fbUserSession, i3)).A00.AVx();
                                                C38171l0 c38171l03 = new C38171l0(str4, str252);
                                                cursorQuery = sQLiteDatabaseAVx2.query(str6, GGd.A00, c38171l03.A01(), c38171l03.A02(), null, null, null);
                                                if (cursorQuery != null) {
                                                    int columnIndex = cursorQuery.getColumnIndex(str5);
                                                    int columnIndex2 = cursorQuery.getColumnIndex("reaction");
                                                    int columnIndex3 = cursorQuery.getColumnIndex("reaction_timestamp");
                                                    int columnIndex4 = cursorQuery.getColumnIndex("reaction_style");
                                                    hashMultimap = new HashMultimap();
                                                    while (cursorQuery.moveToNext()) {
                                                        try {
                                                            UserKey userKeyA02 = UserKey.A02(cursorQuery.getString(columnIndex));
                                                            String string5 = cursorQuery.getString(columnIndex2);
                                                            Long lValueOf2 = Long.valueOf(cursorQuery.isNull(columnIndex3) ? 0L : cursorQuery.getLong(columnIndex3));
                                                            Integer numA01 = F6Y.A01(Long.valueOf(cursorQuery.isNull(columnIndex4) ? 0L : cursorQuery.getLong(columnIndex4)));
                                                            if (numA01 == null) {
                                                                C2N6.A07(numA01, "reactionStyle");
                                                            } else if (lValueOf2 != null) {
                                                                String strA003 = AbstractC165597oP.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                                                                if (string5 == null) {
                                                                    C2N6.A07(string5, strA003);
                                                                } else if (userKeyA02 != null) {
                                                                    hashMultimap.Cjv(string5, new ReactionMetaData(userKeyA02, numA01, lValueOf2, string5));
                                                                } else {
                                                                    C2N6.A07(userKeyA02, "userKey");
                                                                }
                                                            } else {
                                                                C2N6.A07(lValueOf2, "reactionTimestamp");
                                                            }
                                                            throw C0RU.createAndThrow();
                                                        } finally {
                                                            cursorQuery.close();
                                                        }
                                                    }
                                                }
                                                Bundle bundleA0G62 = C18N.A0G();
                                                if (hashMultimap != null) {
                                                    Set setKeySet = hashMultimap.keySet();
                                                    bundleA0G62.putStringArrayList("reactions_keys", AnonymousClass001.A0v(setKeySet));
                                                    Iterator it17 = setKeySet.iterator();
                                                    int iMax = 0;
                                                    while (it17.hasNext()) {
                                                        String strA0h = AnonymousClass001.A0h(it17);
                                                        ArrayList<? extends Parcelable> arrayListA0v = AnonymousClass001.A0v(hashMultimap.AWR(strA0h));
                                                        bundleA0G62.putParcelableArrayList(strA0h, arrayListA0v);
                                                        iMax = Math.max(iMax, arrayListA0v.size());
                                                    }
                                                    bundleA0G62.putInt("max_num_values_per_key", iMax);
                                                }
                                                bundleA0G62.putParcelable("reacted_message", messageA083);
                                                bundleA0G62.putParcelable("thread_summary", threadSummaryA0E);
                                                return bundleA0G62;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                i = 1442093146;
                                            }
                                        }
                                    } else {
                                        if (obj instanceof F6S) {
                                            F6S f6s = (F6S) obj;
                                            H18 h18 = (H18) C32393FEv.A00((C32393FEv) c34199GCc.A02, 95);
                                            C32390FEs c32390FEs = h18.message;
                                            H5C h5cA00 = F6S.A00(c32390FEs);
                                            H5C h5c5 = c32390FEs.setField_ != 2 ? null : ((H4F) C32390FEs.A00(c32390FEs, 2)).repliedToMessage;
                                            long jA044 = A04(f6s.A02, h5cA00, c34199GCc);
                                            C35503GtS c35503GtS6 = new C35503GtS(f6s.A00, h5cA00);
                                            EnumC32563FPn enumC32563FPn = h18.powerUpStyle;
                                            Message messageA043 = ECJ.A0N(f6s.A03).A04(threadSummaryA0E, c35503GtS6);
                                            f6s.A01.get();
                                            C5QF c5qfA0k3 = ECF.A0k(GG4.A00(f6s.A00, messageA043, threadSummaryA0E, EnumC32548FOy.REGULAR, h5c5));
                                            HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                            C24750yX.A0G(enumC32563FPn, 0);
                                            AbstractC57564Sqy abstractC57564Sqy = AbstractC57564Sqy.$redex_init_class;
                                            int iOrdinal3 = enumC32563FPn.ordinal();
                                            c5qfA0k3.A08(new MessagePowerup(iOrdinal3 != 1 ? iOrdinal3 != 2 ? iOrdinal3 != 3 ? iOrdinal3 != 4 ? EnumC113145Sj.A0I : EnumC113145Sj.A0C : EnumC113145Sj.A0B : EnumC113145Sj.A0D : EnumC113145Sj.A0F, AbstractC93764aE.A0e("type", hashSetA0x2, hashSetA0x2)));
                                            return ((C34682Gda) f6s.A03.get()).A03(AbstractC93734aB.A0g(c5qfA0k3), threadSummaryA0E, c35503GtS6, jA044);
                                        }
                                        if (obj instanceof F6I) {
                                            F6I f6i = (F6I) obj;
                                            List list3 = ((H17) C32393FEv.A00((C32393FEv) c34199GCc.A02, 8)).messageLiveLocations;
                                            AnonymousClass066.A04(AbstractC93754aD.A1R(list3.size()));
                                            H5A h5a = (H5A) list3.get(0);
                                            Message messageA092 = ECJ.A0G(f6i.A03).A09(h5a.offlineThreadingId);
                                            bundleA0G = C18N.A0G();
                                            if (messageA092 != null) {
                                                Long l6 = h5a.expirationTime;
                                                C35848H4m c35848H4m = h5a.coordinate;
                                                C24750yX.A0G(c35848H4m, 0);
                                                String str27 = h5a.locationTitle;
                                                C24750yX.A0G(str27, 0);
                                                H26 h26 = h5a.destination;
                                                C24750yX.A0G(h26, 0);
                                                FPW fpw2 = h5a.stopReason;
                                                Integer numValueOf3 = Integer.valueOf(fpw2 != null ? fpw2.value : 0);
                                                Message messageA0g8 = messageA092;
                                                InterfaceC22304AjR interfaceC22304AjR = messageA092.A09;
                                                if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (c64zA00 = I8V.A00(c118265hNBG0.BHs())) != null) {
                                                    if (l6 != null) {
                                                        c64zA00.A08("expiration_time", l6.longValue());
                                                    }
                                                    c64zA00.setString("offline_threading_id", messageA092.A1q);
                                                    C24750yX.A0B(c35848H4m.latitude);
                                                    double dLongValue = r3.longValue() / 1.0E8d;
                                                    C24750yX.A0B(c35848H4m.longitude);
                                                    String string6 = c35848H4m.timestampMilliseconds.toString();
                                                    C64Z c64zA0R = ECF.A0R(C58482jf.A00(), "Coordinate", 1387029381);
                                                    c64zA0R.A06(Location.LATITUDE, dLongValue);
                                                    c64zA0R.A06("longitude", r3.longValue() / 1.0E8d);
                                                    c64zA0R.setString("timestamp_milliseconds", string6);
                                                    c64zA00.setTree("coordinate", c64zA0R.getResult(C58462jc.class, 1387029381));
                                                    c64zA00.setString("location_title", str27);
                                                    C24750yX.A0B(h26.latitude);
                                                    double dLongValue2 = r3.longValue() / 1.0E8d;
                                                    C24750yX.A0B(h26.longitude);
                                                    C64Z c64zA0R2 = ECF.A0R(C58482jf.A00(), "LiveLocationDestination", -1869068682);
                                                    c64zA0R2.A06(Location.LATITUDE, dLongValue2);
                                                    c64zA0R2.A06("longitude", r3.longValue() / 1.0E8d);
                                                    c64zA0R2.setString("label", h26.label);
                                                    c64zA00.setTree("sender_destination", c64zA0R2.getResult(C58462jc.class, -1869068682));
                                                    if (numValueOf3 != null) {
                                                        int iIntValue = numValueOf3.intValue();
                                                        if (iIntValue == 1) {
                                                            fpw = FPW.EXPIRED;
                                                        } else if (iIntValue == 2) {
                                                            fpw = FPW.CANCELED;
                                                        } else if (iIntValue != 3) {
                                                            enumC32474FLr = EnumC32474FLr.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                                            c64zA00.A00(enumC32474FLr, "stop_reason");
                                                        } else {
                                                            fpw = FPW.ARRIVED;
                                                        }
                                                        enumC32474FLr = (EnumC32474FLr) EnumHelper.A00(fpw.name(), EnumC32474FLr.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                                        C24750yX.A0C(enumC32474FLr);
                                                        c64zA00.A00(enumC32474FLr, "stop_reason");
                                                    }
                                                    Tree result = c64zA00.getResult(I8V.class, 2050259240);
                                                    C64Z c64z2 = null;
                                                    if ((c118265hNBG0 instanceof Tree) && c118265hNBG0.isValidGraphServicesJNIModel()) {
                                                        c64z2 = (C64Z) C58482jf.A00().newTreeBuilder("StoryAttachment", C64Z.class, 1548097390, c118265hNBG0);
                                                    }
                                                    if (c64z2 != null) {
                                                        c64z2.setTree("target", result);
                                                        C118265hN c118265hNA03 = c64z2.A03();
                                                        if (c118265hNA03 != null && (interfaceC22304AjR instanceof Tree)) {
                                                            Tree tree = (Tree) interfaceC22304AjR;
                                                            if (tree.isValidGraphServicesJNIModel() && (c64z = (C64Z) C58482jf.A00().newTreeBuilder(AbstractC93724aA.A00(674), C64Z.class, 1042585914, tree)) != null) {
                                                                c64z.setTree("story_attachment", (Tree) c118265hNA03);
                                                                C6GM c6gmA04 = c64z.A04();
                                                                if (c6gmA04 != null) {
                                                                    C5QF c5qfA0k4 = ECF.A0k(messageA092);
                                                                    c5qfA0k4.A02(c6gmA04);
                                                                    messageA0g8 = AbstractC93734aB.A0g(c5qfA0k4);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                ContentValues contentValuesA0A5 = AbstractC93734aB.A0A();
                                                contentValuesA0A5.put("tree_xma", ((C100854nO) f6i.A09.get()).A01(messageA0g8.A09));
                                                SQLiteDatabase sQLiteDatabaseA0F2 = AbstractC93754aD.A0F(f6i.A06);
                                                C38171l0 c38171l04 = new C38171l0(TraceFieldType.MsgId, messageA092.A1f);
                                                sQLiteDatabaseA0F2.update("messages", contentValuesA0A5, c38171l04.A01(), c38171l04.A02());
                                                Parcelable parcelableA0b = ECG.A0b(EnumC94414bQ.A06, messageA0g8, C18P.A0D(f6i.A02));
                                                str = "dbResult";
                                                bundle = bundleA0G;
                                                parcelableA0q = parcelableA0b;
                                                bundle.putParcelable(str, parcelableA0q);
                                                return bundle;
                                            }
                                        } else {
                                            if (obj instanceof F6P) {
                                                return C18N.A0G();
                                            }
                                            if (obj instanceof C32211F5q) {
                                                C32211F5q c32211F5q = (C32211F5q) obj;
                                                H15 h15 = (H15) C32393FEv.A00((C32393FEv) c34199GCc.A02, 105);
                                                bundleA0G = C18N.A0G();
                                                if (h15 != null && h15.threadKey != null) {
                                                    H4N h4n = h15.lastMissedCallData;
                                                    C100654n3 c100654n37 = (C100654n3) c32211F5q.A02.get();
                                                    long jLongValue11 = h4n.lastMissedCallTimestamp.longValue();
                                                    boolean zBooleanValue3 = h4n.isLastMissedCallVideo.booleanValue();
                                                    Set set = h4n.lastMissedCallParticipantIDs;
                                                    C2MQ c2mqA0n7 = ECF.A0n(threadSummaryA0E);
                                                    c2mqA0n7.A0B = jLongValue11;
                                                    c2mqA0n7.A2P = zBooleanValue3;
                                                    if (set != null) {
                                                        c2mqA0n7.A19 = ImmutableList.copyOf((Collection) set);
                                                        C2MQ.A00(c2mqA0n7, "lastMissedCallParticipantIDs");
                                                    }
                                                    Parcelable parcelableA0K4 = AbstractC35722Gzq.A0K(c100654n37, ECF.A0q(c2mqA0n7), threadSummaryA0E, C18P.A0D(c100654n37.A02));
                                                    if (parcelableA0K4 != null) {
                                                        str = "threadSummary";
                                                        bundle = bundleA0G;
                                                        parcelableA0q = parcelableA0K4;
                                                        bundle.putParcelable(str, parcelableA0q);
                                                        return bundle;
                                                    }
                                                }
                                            } else if (obj instanceof F64) {
                                                F64 f64 = (F64) obj;
                                                bundleA0G = C18N.A0G();
                                                C35857H4v c35857H4v = (C35857H4v) C32394FEw.A00((C32394FEw) c34199GCc.A02, 38);
                                                if (c35857H4v.mode == null && c35857H4v.link == null) {
                                                    return bundleA0G;
                                                }
                                                ThreadSummary threadSummaryA0E7 = A0E(f64.A02, c35857H4v.messageMetadata.threadKey, f64.A05);
                                                if (threadSummaryA0E7 != null) {
                                                    GroupThreadData groupThreadDataAqk2 = threadSummaryA0E7.Aqk();
                                                    JoinableInfo joinableInfo3 = groupThreadDataAqk2.A06;
                                                    FP2 fp2 = c35857H4v.mode;
                                                    if (fp2 != null) {
                                                        zA1W = C18O.A1W(FP2.JOINABLE, fp2);
                                                    } else if (joinableInfo3 != null) {
                                                        zA1W = joinableInfo3.A06;
                                                    }
                                                    String str28 = c35857H4v.link;
                                                    if (str28 == null) {
                                                        uriA04 = joinableInfo3 != null ? joinableInfo3.A00 : null;
                                                    } else {
                                                        uriA04 = null;
                                                        try {
                                                            uriA04 = C0C4.A04(str28);
                                                        } catch (SecurityException | UnsupportedOperationException unused) {
                                                        }
                                                    }
                                                    C100654n3 c100654n38 = f64.A03;
                                                    long jNow2 = f64.A00.now();
                                                    ImmutableList.m410of();
                                                    C24750yX.A0G(joinableInfo3, 0);
                                                    JoinableInfo joinableInfo4 = new JoinableInfo(uriA04, joinableInfo3.A01, joinableInfo3.A02, joinableInfo3.A03, joinableInfo3.A04, joinableInfo3.A05, zA1W);
                                                    C50902Mt c50902Mt2 = new C50902Mt();
                                                    c50902Mt2.A00(groupThreadDataAqk2);
                                                    c50902Mt2.A06 = joinableInfo4;
                                                    c100654n38.A0L(A0F(c50902Mt2, threadSummaryA0E7), null, jNow2);
                                                    Parcelable parcelableA0J2 = AbstractC35722Gzq.A0J(c100654n38.A03, threadSummaryA0E7);
                                                    if (parcelableA0J2 != null) {
                                                        strA00 = "joinable_mode_thread_summary";
                                                        bundleA0G = bundleA0G;
                                                        parcelable2 = parcelableA0J2;
                                                    }
                                                }
                                            } else {
                                                if (obj instanceof C32199F5e) {
                                                    C32199F5e c32199F5e = (C32199F5e) obj;
                                                    H13 h13 = (H13) C32393FEv.A00((C32393FEv) c34199GCc.A02, 78);
                                                    if (h13.messageID != null) {
                                                        FbUserSession fbUserSession15 = c32199F5e.A00;
                                                        Message messageA084 = ((C101054ni) C1C7.A04(fbUserSession15, 49185)).A08(h13.messageID);
                                                        if (messageA084 != null) {
                                                            HashMap map = new HashMap(messageA084.A1B);
                                                            map.put("hidden_for_messenger_kids", "");
                                                            C5QF c5qfA0k5 = ECF.A0k(messageA084);
                                                            c5qfA0k5.A0F(AnonymousClass001.A0t());
                                                            c5qfA0k5.A0J(map);
                                                            NewMessageResult newMessageResultA0b2 = ECG.A0b(EnumC94414bQ.A06, AbstractC93734aB.A0g(c5qfA0k5), C18P.A0D(c32199F5e.A01));
                                                            DeleteMessagesParams deleteMessagesParams = new DeleteMessagesParams(messageA084.A0V, new SingletonImmutableSet(h13.messageID), C0RG.A01);
                                                            C100654n3 c100654n3A0X3 = ECK.A0X(fbUserSession15);
                                                            long j13 = c34199GCc.A00;
                                                            c100654n3A0X3.A0N(deleteMessagesParams, j13, true, false);
                                                            NewMessageResult newMessageResultA0O7 = c100654n3A0X3.A0O(newMessageResultA0b2, C34041G1k.A02, j13, true);
                                                            Bundle bundleA0G7 = C18N.A0G();
                                                            bundleA0G7.putParcelable("hidden_for_messenger_kids", newMessageResultA0O7);
                                                            return bundleA0G7;
                                                        }
                                                    }
                                                    return C18N.A0G();
                                                }
                                                if (obj instanceof F63) {
                                                    F63 f63 = (F63) obj;
                                                    bundleA0G = C18N.A0G();
                                                    C35781H1x c35781H1x = (C35781H1x) C32393FEv.A00((C32393FEv) c34199GCc.A02, 7);
                                                    ThreadSummary threadSummaryA0E8 = A0E(ECJ.A0G(f63.A01), c35781H1x.threadKey, ECJ.A0O(f63.A04));
                                                    if (threadSummaryA0E8 != null) {
                                                        String str29 = c35781H1x.threadDescription;
                                                        C100654n3 c100654n3A0H5 = ECJ.A0H(f63.A02);
                                                        long jA0D4 = C18P.A0D(f63.A00);
                                                        C50902Mt c50902Mt3 = new C50902Mt();
                                                        c50902Mt3.A00(threadSummaryA0E8.Aqk());
                                                        c50902Mt3.A0B = str29;
                                                        Parcelable parcelableA0K5 = AbstractC35722Gzq.A0K(c100654n3A0H5, A0F(c50902Mt3, threadSummaryA0E8), null, jA0D4);
                                                        if (parcelableA0K5 != null) {
                                                            str = "group_description_thread_summary";
                                                            bundle = bundleA0G;
                                                            parcelableA0q = parcelableA0K5;
                                                            bundle.putParcelable(str, parcelableA0q);
                                                            return bundle;
                                                        }
                                                    }
                                                } else if (obj instanceof F62) {
                                                    F62 f62 = (F62) obj;
                                                    bundleA0G = C18N.A0G();
                                                    H1W h1w = (H1W) C32393FEv.A00((C32393FEv) c34199GCc.A02, 30);
                                                    ThreadSummary threadSummary9 = ECJ.A0G(f62.A02).A0G(ECJ.A0O(f62.A05).A01(h1w.threadKey), 0).A05;
                                                    if (threadSummary9 != null) {
                                                        C100654n3 c100654n3A0H6 = ECJ.A0H(f62.A03);
                                                        String str30 = h1w.privateGroupLink;
                                                        long jA0D5 = C18P.A0D(f62.A01);
                                                        ImmutableList.m410of();
                                                        GroupThreadData groupThreadDataAqk3 = threadSummary9.Aqk();
                                                        JoinableInfo joinableInfo5 = groupThreadDataAqk3.A06;
                                                        C24750yX.A0G(joinableInfo5, 0);
                                                        Uri uri4 = joinableInfo5.A00;
                                                        boolean z4 = joinableInfo5.A06;
                                                        boolean z5 = joinableInfo5.A05;
                                                        EnumC50912Mu enumC50912Mu = joinableInfo5.A03;
                                                        GroupApprovalInfo groupApprovalInfo = joinableInfo5.A02;
                                                        String str31 = joinableInfo5.A04;
                                                        Uri uriA042 = null;
                                                        try {
                                                            uriA042 = C0C4.A04(str30);
                                                        } catch (SecurityException | UnsupportedOperationException unused2) {
                                                        }
                                                        JoinableInfo joinableInfo6 = new JoinableInfo(uri4, uriA042, groupApprovalInfo, enumC50912Mu, str31, z5, z4);
                                                        C50902Mt c50902Mt4 = new C50902Mt();
                                                        c50902Mt4.A00(groupThreadDataAqk3);
                                                        c50902Mt4.A06 = joinableInfo6;
                                                        Parcelable parcelableA0K6 = AbstractC35722Gzq.A0K(c100654n3A0H6, A0F(c50902Mt4, threadSummary9), null, jA0D5);
                                                        if (parcelableA0K6 != null) {
                                                            str = "is_discoverable_thread_summary";
                                                            bundle = bundleA0G;
                                                            parcelableA0q = parcelableA0K6;
                                                            bundle.putParcelable(str, parcelableA0q);
                                                            return bundle;
                                                        }
                                                    }
                                                } else {
                                                    if (obj instanceof C32196F5b) {
                                                        C34682Gda c34682GdaA0N3 = ECJ.A0N(((C32196F5b) obj).A00);
                                                        H5C h5c6 = ((C35809H2z) C32394FEw.A00((C32394FEw) c34199GCc.A02, 33)).deltaNewMessage;
                                                        long j14 = c34199GCc.A00;
                                                        C35503GtS c35503GtS7 = new C35503GtS(c34682GdaA0N3.A00, h5c6);
                                                        return c34682GdaA0N3.A03(c34682GdaA0N3.A04(threadSummaryA0E, c35503GtS7), threadSummaryA0E, c35503GtS7, j14);
                                                    }
                                                    if (obj instanceof F6W) {
                                                        F6W f6w = (F6W) obj;
                                                        bundleA0G = C18N.A0G();
                                                        C35858H4w c35858H4w = (C35858H4w) C32393FEv.A00((C32393FEv) c34199GCc.A02, 34);
                                                        ThreadKey threadKeyA016 = ECJ.A0O(f6w.A08).A01(c35858H4w.threadKey);
                                                        ThreadSummary threadSummary10 = ECJ.A0G(f6w.A04).A0G(threadKeyA016, 0).A05;
                                                        long j15 = threadKeyA016.A02;
                                                        if (threadSummary10 == null) {
                                                            if (c35858H4w.actorFbid.longValue() != j15 && (parcelableA00 = F6W.A00(null, f6w, c35858H4w, ((C8NI) f6w.A07.get()).A00(AbstractC93744aC.A0P(j15)))) != null) {
                                                                strA00 = "change_viewer_status_thread_user";
                                                                bundleA0G = bundleA0G;
                                                                parcelable2 = parcelableA00;
                                                            }
                                                        } else if (ThreadKey.A0q(threadSummary10.A0i) && threadSummary10.A1B.size() == 2) {
                                                            User userA002 = ((C8NI) f6w.A07.get()).A00(AbstractC93744aC.A0P(j15));
                                                            if (c35858H4w.actorFbid.longValue() != j15 && (userA00 = F6W.A00(threadSummary10, f6w, c35858H4w, userA002)) != null) {
                                                                ECJ.A0H(f6w.A05).A0I.A01(ImmutableList.m411of((Object) userA00));
                                                                bundleA0G.putParcelable("change_viewer_status_thread_user", userA00);
                                                            }
                                                            boolean zBooleanValue4 = c35858H4w.canViewerReply.booleanValue();
                                                            EnumC32559FPj enumC32559FPj = c35858H4w.reason;
                                                            if (enumC32559FPj == null) {
                                                                c2mo = null;
                                                            } else {
                                                                int iOrdinal4 = enumC32559FPj.ordinal();
                                                                c2mo = (iOrdinal4 == 2 || iOrdinal4 == 0) ? C2MO.A02 : iOrdinal4 != 3 ? C2MO.A0A : C2MO.A05;
                                                            }
                                                            C100654n3 c100654n39 = (C100654n3) f6w.A05.get();
                                                            long jA0D6 = C18P.A0D(f6w.A02);
                                                            C2MQ c2mqA0n8 = ECF.A0n(threadSummary10);
                                                            c2mqA0n8.A29 = zBooleanValue4;
                                                            c2mqA0n8.A01(c2mo);
                                                            ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0n8);
                                                            c100654n39.A0L(threadSummaryA0q, threadSummary10, jA0D6);
                                                            bundleA0G.putParcelable("change_viewer_status_thread_summary", threadSummaryA0q);
                                                            FTN ftn = f6w.A0A;
                                                            C32728FaD c32728FaD = ftn.A00.A00;
                                                            String[] strArr = c32728FaD.A04;
                                                            if (strArr == null) {
                                                                int i12 = c32728FaD.A00;
                                                                if (i12 == -1) {
                                                                    i12 = 0;
                                                                    c32728FaD.A00 = 0;
                                                                }
                                                                strArr = new String[i12];
                                                                c32728FaD.A04 = strArr;
                                                            }
                                                            int length = strArr.length;
                                                            for (int i13 = 0; i13 < length; i13++) {
                                                                C32728FaD c32728FaD2 = ftn.A00.A00;
                                                                C18N.A19();
                                                                C1YE c1ye = c32728FaD2.A03;
                                                                c1ye.A05("messaging.userstatus.changelistener.ChangeViewerStatusListenerInterfaceSpec", "onStatusChanged");
                                                                c1ye.A00();
                                                            }
                                                        }
                                                    } else if (obj instanceof C32210F5p) {
                                                        C32210F5p c32210F5p = (C32210F5p) obj;
                                                        bundleA0G = C18N.A0G();
                                                        H4E h4e = (H4E) C32393FEv.A00((C32393FEv) c34199GCc.A02, 140);
                                                        ThreadSummary threadSummaryA0E9 = A0E(ECJ.A0G(c32210F5p.A01), h4e.threadKey, ECJ.A0O(c32210F5p.A04));
                                                        if (threadSummaryA0E9 != null) {
                                                            C100654n3 c100654n3A0H7 = ECJ.A0H(c32210F5p.A02);
                                                            Boolean bool5 = h4e.isThreadCurrentlyHandledByAiAgent;
                                                            boolean z6 = threadSummaryA0E9.A2I;
                                                            boolean zBooleanValue5 = bool5.booleanValue();
                                                            if (z6 != zBooleanValue5) {
                                                                C2MQ c2mqA0n9 = ECF.A0n(threadSummaryA0E9);
                                                                c2mqA0n9.A2I = zBooleanValue5;
                                                                Parcelable parcelableA0K7 = AbstractC35722Gzq.A0K(c100654n3A0H7, ECF.A0q(c2mqA0n9), threadSummaryA0E9, C18P.A0D(c100654n3A0H7.A02));
                                                                if (parcelableA0K7 != null) {
                                                                    str = "is_ai_agent_active_thread_summary";
                                                                    bundle = bundleA0G;
                                                                    parcelableA0q = parcelableA0K7;
                                                                    bundle.putParcelable(str, parcelableA0q);
                                                                    return bundle;
                                                                }
                                                            }
                                                        }
                                                    } else if (obj instanceof F61) {
                                                        F61 f61 = (F61) obj;
                                                        bundleA0G = C18N.A0G();
                                                        H5K h5k = (H5K) C32394FEw.A00((C32394FEw) c34199GCc.A02, 40);
                                                        if (h5k.recipientFbId != null && h5k.action != null) {
                                                            ThreadKey threadKeyA017 = f61.A05.A01(h5k.messageMetadata.threadKey);
                                                            C101054ni c101054ni2 = f61.A02;
                                                            if (c101054ni2.A0D(threadKeyA017) != null) {
                                                                UserKey userKeyA0a3 = C18N.A0a(ECG.A13(h5k.recipientFbId));
                                                                Long l7 = h5k.requestTimestamp;
                                                                if (l7 == null) {
                                                                    l7 = h5k.messageMetadata.timestamp;
                                                                }
                                                                Long l8 = h5k.inviterFbId;
                                                                UserKey userKeyA003 = l8 == null ? null : UserKey.A00(l8);
                                                                EnumC32544FOu enumC32544FOu = h5k.action;
                                                                if (enumC32544FOu == EnumC32544FOu.REQUESTED) {
                                                                    long jLongValue12 = l7.longValue();
                                                                    FP6 fp62 = h5k.requestSource;
                                                                    Integer numValueOf4 = Integer.valueOf(fp62 != null ? fp62.value : 0);
                                                                    sQLiteDatabaseA062 = AbstractC93764aE.A06(f61.A00);
                                                                    AbstractC058503g.A01(sQLiteDatabaseA062, 864918172);
                                                                    try {
                                                                        ContentValues contentValuesA0A6 = AbstractC93734aB.A0A();
                                                                        GSS.A02(contentValuesA0A6, threadKeyA017, userKeyA0a3, userKeyA003, numValueOf4, jLongValue12);
                                                                        AbstractC058503g.A00(-966291182);
                                                                        sQLiteDatabaseA062.replaceOrThrow("thread_participants", null, contentValuesA0A6);
                                                                        AbstractC058503g.A00(1026099663);
                                                                        sQLiteDatabaseA062.setTransactionSuccessful();
                                                                        AbstractC058503g.A03(sQLiteDatabaseA062, 830727546);
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        i2 = 569074579;
                                                                        AbstractC058503g.A03(sQLiteDatabaseA062, i2);
                                                                        throw th;
                                                                    }
                                                                } else {
                                                                    if (enumC32544FOu != EnumC32544FOu.REMOVED) {
                                                                        throw AnonymousClass002.A05(enumC32544FOu, "Inappropriate DeltaApprovalQueueAction: ", AnonymousClass001.A0k());
                                                                    }
                                                                    sQLiteDatabaseA06 = AbstractC93764aE.A06(f61.A00);
                                                                    AbstractC058503g.A01(sQLiteDatabaseA06, 616896047);
                                                                    try {
                                                                        sQLiteDatabaseA06.delete("thread_participants", "thread_key=? AND type=? AND user_key=?", new String[]{threadKeyA017.A0z(), AbstractC33081Fjd.A00(C0RG.A0C), userKeyA0a3.A04()});
                                                                        sQLiteDatabaseA06.setTransactionSuccessful();
                                                                        AbstractC058503g.A03(sQLiteDatabaseA06, 1020987264);
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        i = 15378211;
                                                                    }
                                                                }
                                                                Parcelable parcelableA0D2 = c101054ni2.A0D(threadKeyA017);
                                                                if (parcelableA0D2 != null) {
                                                                    str = "approval_queue_thread_summary";
                                                                    bundle = bundleA0G;
                                                                    parcelableA0q = parcelableA0D2;
                                                                    bundle.putParcelable(str, parcelableA0q);
                                                                    return bundle;
                                                                }
                                                            }
                                                        }
                                                    } else if (obj instanceof F6A) {
                                                        F6A f6a = (F6A) obj;
                                                        bundleA0G = C18N.A0G();
                                                        C35851H4p c35851H4p = (C35851H4p) C32394FEw.A00((C32394FEw) c34199GCc.A02, 39);
                                                        ThreadSummary threadSummaryA0E10 = A0E(f6a.A03, c35851H4p.messageMetadata.threadKey, f6a.A06);
                                                        if (threadSummaryA0E10 != null) {
                                                            EnumC32543FOt enumC32543FOt = c35851H4p.mode;
                                                            if (enumC32543FOt == null) {
                                                                throw AnonymousClass001.A0L("DeltaApprovalMode mode is null.");
                                                            }
                                                            C100654n3 c100654n310 = f6a.A04;
                                                            int i14 = enumC32543FOt.value;
                                                            long jA0D7 = C18P.A0D(f6a.A01);
                                                            ImmutableList.m410of();
                                                            GroupThreadData groupThreadDataAqk4 = threadSummaryA0E10.Aqk();
                                                            JoinableInfo joinableInfo7 = groupThreadDataAqk4.A06;
                                                            GroupApprovalInfo groupApprovalInfo2 = joinableInfo7.A02;
                                                            C24750yX.A0G(groupApprovalInfo2, 0);
                                                            boolean z7 = groupApprovalInfo2.A01;
                                                            ImmutableList immutableList9 = groupApprovalInfo2.A00;
                                                            EnumC32543FOt enumC32543FOt2 = EnumC32543FOt.APPROVALS;
                                                            GroupApprovalInfo groupApprovalInfo3 = new GroupApprovalInfo(immutableList9, z7, AnonymousClass001.A1P(i14, enumC32543FOt2.value));
                                                            ImmutableList.m410of();
                                                            JoinableInfo joinableInfo8 = new JoinableInfo(joinableInfo7.A00, joinableInfo7.A01, groupApprovalInfo3, joinableInfo7.A03, joinableInfo7.A04, joinableInfo7.A05, joinableInfo7.A06);
                                                            C50902Mt c50902Mt5 = new C50902Mt();
                                                            c50902Mt5.A00(groupThreadDataAqk4);
                                                            c50902Mt5.A05 = i14 == 0 ? C2Mz.A03 : C2Mz.A02;
                                                            c50902Mt5.A06 = joinableInfo8;
                                                            ThreadSummary threadSummaryA0K2 = AbstractC35722Gzq.A0K(c100654n310, A0F(c50902Mt5, threadSummaryA0E10), null, jA0D7);
                                                            if (threadSummaryA0K2 != null) {
                                                                bundleA0G.putParcelable("approval_mode_thread_summary", threadSummaryA0K2);
                                                                if (enumC32543FOt == enumC32543FOt2) {
                                                                    C48c c48cA0V3 = C18P.A0V(f6a.A02);
                                                                    ThreadKey threadKey12 = threadSummaryA0K2.A0i;
                                                                    C28051Cd c28051Cd3 = C1DM.A08;
                                                                    C18N.A1I(c48cA0V3, C5S3.A01(threadKey12), false);
                                                                    return bundleA0G;
                                                                }
                                                            }
                                                        }
                                                    } else if (obj instanceof C32209F5o) {
                                                        C32209F5o c32209F5o = (C32209F5o) obj;
                                                        bundleA0G = C18N.A0G();
                                                        C35850H4o c35850H4o = (C35850H4o) C32394FEw.A00((C32394FEw) c34199GCc.A02, 36);
                                                        ThreadSummary threadSummaryA0E11 = A0E(c32209F5o.A01, c35850H4o.messageMetadata.threadKey, c32209F5o.A04);
                                                        if (threadSummaryA0E11 != null) {
                                                            HashSet hashSetA0x3 = AnonymousClass001.A0x();
                                                            Iterator it18 = c35850H4o.removedAdminFbIds.iterator();
                                                            while (it18.hasNext()) {
                                                                hashSetA0x3.add(new UserKey(EnumC27841Bf.FACEBOOK, ECG.A13((Number) it18.next())));
                                                            }
                                                            C100654n3 c100654n311 = c32209F5o.A02;
                                                            ArrayList arrayListA06 = C100654n3.A06(C2MG.A04, threadSummaryA0E11.A1B, hashSetA0x3, false);
                                                            ThreadKey threadKey13 = threadSummaryA0E11.A0i;
                                                            C100654n3.A0C(c100654n311, threadKey13, arrayListA06);
                                                            Parcelable parcelableA0Y2 = ECK.A0Y(c100654n311.A03, threadKey13);
                                                            if (parcelableA0Y2 != null) {
                                                                str = "removed_admin_thread_summary";
                                                                bundle = bundleA0G;
                                                                parcelableA0q = parcelableA0Y2;
                                                                bundle.putParcelable(str, parcelableA0q);
                                                                return bundle;
                                                            }
                                                        }
                                                    } else if (obj instanceof C32208F5n) {
                                                        C32208F5n c32208F5n = (C32208F5n) obj;
                                                        bundleA0G = C18N.A0G();
                                                        C35849H4n c35849H4n = (C35849H4n) C32394FEw.A00((C32394FEw) c34199GCc.A02, 35);
                                                        ThreadSummary threadSummaryA0E12 = A0E(c32208F5n.A01, c35849H4n.messageMetadata.threadKey, c32208F5n.A04);
                                                        if (threadSummaryA0E12 != null) {
                                                            HashSet hashSetA0x4 = AnonymousClass001.A0x();
                                                            Iterator it19 = c35849H4n.addedAdmins.iterator();
                                                            while (it19.hasNext()) {
                                                                UserKey userKey6 = new UserKey(EnumC27841Bf.FACEBOOK, ECG.A13(((C35855H4t) it19.next()).userFbId));
                                                                if (C2P5.A03(threadSummaryA0E12, userKey6) == null) {
                                                                    throw AnonymousClass001.A0P("DeltaAdminAddedToGroupThread came with admins who are not current participants on the thread.");
                                                                }
                                                                hashSetA0x4.add(userKey6);
                                                            }
                                                            C100654n3 c100654n312 = c32208F5n.A02;
                                                            ArrayList arrayListA062 = C100654n3.A06(C2MG.A05, threadSummaryA0E12.A1B, hashSetA0x4, true);
                                                            ThreadKey threadKey14 = threadSummaryA0E12.A0i;
                                                            C100654n3.A0C(c100654n312, threadKey14, arrayListA062);
                                                            Parcelable parcelableA0Y3 = ECK.A0Y(c100654n312.A03, threadKey14);
                                                            if (parcelableA0Y3 != null) {
                                                                str = "added_admin_thread_summary";
                                                                bundle = bundleA0G;
                                                                parcelableA0q = parcelableA0Y3;
                                                                bundle.putParcelable(str, parcelableA0q);
                                                                return bundle;
                                                            }
                                                        }
                                                    } else if (obj instanceof F60) {
                                                        F60 f60 = (F60) obj;
                                                        bundleA0G = C18N.A0G();
                                                        H3M h3m = (H3M) C32393FEv.A00((C32393FEv) c34199GCc.A02, 32);
                                                        ThreadSummary threadSummaryA0E13 = A0E(ECJ.A0G(f60.A02), h3m.threadKey, ECJ.A0O(f60.A05));
                                                        if (threadSummaryA0E13 != null) {
                                                            GD8 gd8 = new GD8();
                                                            Boolean bool6 = h3m.valid;
                                                            if (bool6 == null || bool6.booleanValue()) {
                                                                AdContextData adContextData = threadSummaryA0E13.A0z;
                                                                if (adContextData != null) {
                                                                    gd8 = new GD8();
                                                                    gd8.A0A = AnonymousClass001.A0x();
                                                                    gd8.A02 = adContextData.A02;
                                                                    gd8.A01 = adContextData.A01;
                                                                    gd8.A03 = adContextData.A03;
                                                                    gd8.A04 = adContextData.A04;
                                                                    gd8.A05 = adContextData.A05;
                                                                    gd8.A06 = adContextData.A06;
                                                                    gd8.A0B = adContextData.A0B;
                                                                    gd8.A00 = adContextData.A00;
                                                                    gd8.A07 = adContextData.A07;
                                                                    gd8.A0C = adContextData.A0C;
                                                                    gd8.A0D = adContextData.A0D;
                                                                    gd8.A0E = adContextData.A0E;
                                                                    gd8.A08 = adContextData.A08;
                                                                    gd8.A09 = adContextData.A09;
                                                                    gd8.A0A = C18N.A0y(adContextData.A0A);
                                                                }
                                                                String str32 = h3m.ad_title;
                                                                if (str32 != null) {
                                                                    gd8.A09 = str32;
                                                                }
                                                                String str33 = h3m.ad_subtitle;
                                                                if (str33 != null) {
                                                                    gd8.A08 = str33;
                                                                }
                                                                String str34 = h3m.ad_picture_url;
                                                                if (str34 != null) {
                                                                    gd8.A01(str34);
                                                                }
                                                                String str35 = h3m.ad_id;
                                                                if (str35 != null) {
                                                                    gd8.A03 = str35;
                                                                }
                                                                if (h3m.bad_ad_warning_status != null) {
                                                                    gd8.A00(C0RG.A00(6)[h3m.bad_ad_warning_status.value]);
                                                                }
                                                                Boolean bool7 = h3m.should_show_banner_for_page;
                                                                if (bool7 != null) {
                                                                    gd8.A0D = bool7.booleanValue();
                                                                }
                                                                Boolean bool8 = h3m.should_show_banner_for_user;
                                                                if (bool8 != null) {
                                                                    gd8.A0E = bool8.booleanValue();
                                                                }
                                                                String str36 = h3m.ad_thread_start_id;
                                                                if (str36 != null) {
                                                                    gd8.A04 = str36;
                                                                }
                                                                C35779H1v c35779H1v = h3m.additional_cta;
                                                                if (c35779H1v != null) {
                                                                    FPP fpp = c35779H1v.additional_cta_type;
                                                                    if (fpp == FPP.PHONE_CALL && (str3 = c35779H1v.phone_number) != null) {
                                                                        try {
                                                                            JSONObject jSONObjectA18 = C18N.A18(str3);
                                                                            gd8.A05 = (String) jSONObjectA18.get("intlNumberWithPlus");
                                                                            gd8.A06 = (String) jSONObjectA18.get("display_number");
                                                                        } catch (JSONException unused3) {
                                                                            C18960nH.A0E("DeltaAdContextHandler", "Error parsing JSON for display number");
                                                                        }
                                                                    } else if (fpp == FPP.VIEW_PRODUCT && (str2 = c35779H1v.product_info) != null) {
                                                                        gd8.A07 = str2;
                                                                    }
                                                                }
                                                            }
                                                            C100654n3 c100654n3A0H8 = ECJ.A0H(f60.A03);
                                                            AdContextData adContextData2 = new AdContextData(gd8);
                                                            long jA0D8 = C18P.A0D(f60.A01);
                                                            C2MQ c2mqA0n10 = ECF.A0n(threadSummaryA0E13);
                                                            c2mqA0n10.A0z = adContextData2;
                                                            Parcelable parcelableA0K8 = AbstractC35722Gzq.A0K(c100654n3A0H8, ECF.A0q(c2mqA0n10), threadSummaryA0E13, jA0D8);
                                                            if (parcelableA0K8 != null) {
                                                                str = "ad_context_thread_summary";
                                                                bundle = bundleA0G;
                                                                parcelableA0q = parcelableA0K8;
                                                                bundle.putParcelable(str, parcelableA0q);
                                                                return bundle;
                                                            }
                                                        }
                                                    } else if (obj instanceof C32195F5a) {
                                                        C32195F5a c32195F5a = (C32195F5a) obj;
                                                        bundleA0G = C18N.A0G();
                                                        C32393FEv c32393FEv = (C32393FEv) c34199GCc.A02;
                                                        ThreadKey threadKeyA018 = ECJ.A0O(c32195F5a.A01).A01(((C35830H3u) C32393FEv.A00(c32393FEv, 106)).threadKey);
                                                        FbUserSession fbUserSession16 = c32195F5a.A00;
                                                        ThreadSummary threadSummaryA0D2 = ((C101054ni) C1C7.A04(fbUserSession16, 49185)).A0D(threadKeyA018);
                                                        if (threadSummaryA0D2 != null) {
                                                            long jLongValue13 = ((C35830H3u) C32393FEv.A00(c32393FEv, 106)).contactId.longValue();
                                                            ImmutableList immutableList10 = threadSummaryA0D2.A1B;
                                                            C2MQ c2mqA0n11 = ECF.A0n(threadSummaryA0D2);
                                                            ThreadKey threadKey15 = threadSummaryA0D2.A0i;
                                                            ImmutableList.Builder builder3 = ImmutableList.builder();
                                                            C100654n3 c100654n3A0X4 = ECK.A0X(fbUserSession16);
                                                            C4GG it20 = immutableList10.iterator();
                                                            while (it20.hasNext()) {
                                                                ThreadParticipant threadParticipantA0j6 = AbstractC93734aB.A0j(it20);
                                                                if (Long.toString(jLongValue13).equals(threadParticipantA0j6.A05.A0G.f3830id)) {
                                                                    C2ME c2me2 = new C2ME(threadParticipantA0j6);
                                                                    c2me2.A0I = false;
                                                                    threadParticipantA0j6 = new ThreadParticipant(c2me2);
                                                                }
                                                                builder3.add((Object) threadParticipantA0j6);
                                                            }
                                                            ImmutableList immutableListBuild2 = builder3.build();
                                                            GSS.A03(AbstractC93754aD.A0F(c100654n3A0X4.A0F), threadKey15, C0RG.A00, ImmutableSet.A08(immutableListBuild2));
                                                            c2mqA0n11.A0D(immutableListBuild2);
                                                            str = "threadSummary";
                                                            bundle = bundleA0G;
                                                            parcelableA0q = ECF.A0q(c2mqA0n11);
                                                            bundle.putParcelable(str, parcelableA0q);
                                                            return bundle;
                                                        }
                                                    } else {
                                                        if (obj instanceof F5Z) {
                                                            return ((F6O) ((F5Z) obj).A01.get()).A0h(threadSummaryA0E, AbstractC35722Gzq.A0L((C32393FEv) c34199GCc.A02), c34199GCc.A00);
                                                        }
                                                        if (!(obj instanceof C32220F5z)) {
                                                            return C18N.A0G();
                                                        }
                                                        C32220F5z c32220F5z = (C32220F5z) obj;
                                                        bundleA0G = C18N.A0G();
                                                        C35840H4e c35840H4e = (C35840H4e) C32393FEv.A00((C32393FEv) c34199GCc.A02, 85);
                                                        ThreadSummary threadSummaryA0E14 = A0E(ECJ.A0G(c32220F5z.A02), c35840H4e.threadkey, ECJ.A0O(c32220F5z.A05));
                                                        if (threadSummaryA0E14 != null) {
                                                            MessageSuggestedReply messageSuggestedReply = threadSummaryA0E14.A0b;
                                                            if (messageSuggestedReply != null) {
                                                                C34174GAs c34174GAs2 = new C34174GAs();
                                                                c34174GAs.A04 = AnonymousClass001.A0x();
                                                                c34174GAs.A00 = messageSuggestedReply.A00;
                                                                c34174GAs.A01 = messageSuggestedReply.A01;
                                                                c34174GAs.A02 = messageSuggestedReply.A02;
                                                                c34174GAs.A03 = messageSuggestedReply.A03;
                                                                c34174GAs.A04 = C18N.A0y(messageSuggestedReply.A04);
                                                                c34174GAs = c34174GAs2;
                                                            } else {
                                                                c34174GAs = new C34174GAs();
                                                            }
                                                            String str37 = c35840H4e.suggestionContent;
                                                            if (str37 != null) {
                                                                c34174GAs.A01 = str37;
                                                            }
                                                            if (!TextUtils.isEmpty(c35840H4e.suggestionType)) {
                                                                c34174GAs.A00(GraphQLStringDefUtil.A00().AVe(AbstractC93724aA.A00(114), c35840H4e.suggestionType));
                                                            }
                                                            String str38 = c35840H4e.triggerId;
                                                            if (str38 != null) {
                                                                c34174GAs.A02 = str38;
                                                            }
                                                            C100654n3 c100654n3A0H9 = ECJ.A0H(c32220F5z.A03);
                                                            MessageSuggestedReply messageSuggestedReply2 = new MessageSuggestedReply(c34174GAs);
                                                            long jA0D9 = C18P.A0D(c32220F5z.A01);
                                                            C2MQ c2mqA0n12 = ECF.A0n(threadSummaryA0E14);
                                                            c2mqA0n12.A0b = messageSuggestedReply2;
                                                            Parcelable parcelableA0K9 = AbstractC35722Gzq.A0K(c100654n3A0H9, ECF.A0q(c2mqA0n12), threadSummaryA0E14, jA0D9);
                                                            if (parcelableA0K9 != null) {
                                                                str = "message_suggestion_thread_summary";
                                                                bundle = bundleA0G;
                                                                parcelableA0q = parcelableA0K9;
                                                                bundle.putParcelable(str, parcelableA0q);
                                                                return bundle;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    AbstractC058503g.A03(sQLiteDatabaseA06, i);
                                    throw th;
                                }
                                F6B f6b = (F6B) obj;
                                bundleA0G = C18N.A0G();
                                H5B h5b = (H5B) C32393FEv.A00((C32393FEv) c34199GCc.A02, 73);
                                ThreadSummary threadSummaryA0E15 = A0E(ECJ.A0G(f6b.A03), h5b.threadkey, ECJ.A0O(f6b.A07));
                                if (threadSummaryA0E15 != null) {
                                    AdsConversionsQPData adsConversionsQPData = threadSummaryA0E15.A0j;
                                    if (adsConversionsQPData != null) {
                                        G63 g632 = new G63();
                                        g63.A02 = adsConversionsQPData.A02;
                                        g63.A00 = adsConversionsQPData.A00;
                                        g63.A03 = adsConversionsQPData.A03;
                                        g63.A04 = adsConversionsQPData.A04;
                                        g63.A05 = adsConversionsQPData.A05;
                                        g63.A0F = adsConversionsQPData.A0F;
                                        g63.A06 = adsConversionsQPData.A06;
                                        g63.A07 = adsConversionsQPData.A07;
                                        g63.A01 = adsConversionsQPData.A01;
                                        g63.A08 = adsConversionsQPData.A08;
                                        g63.A09 = adsConversionsQPData.A09;
                                        g63.A0A = adsConversionsQPData.A0A;
                                        g63.A0B = adsConversionsQPData.A0B;
                                        g63.A0C = adsConversionsQPData.A0C;
                                        g63.A0D = adsConversionsQPData.A0D;
                                        g63.A0E = adsConversionsQPData.A0E;
                                        g63 = g632;
                                    } else {
                                        g63 = new G63();
                                    }
                                    Boolean bool9 = h5b.isEligible;
                                    if (bool9 != null) {
                                        g63.A0F = bool9.booleanValue();
                                    }
                                    String str39 = h5b.currencyCode;
                                    if (str39 != null) {
                                        g63.A03 = str39;
                                    }
                                    Double d = h5b.currencyAmount;
                                    if (d != null) {
                                        g63.A00 = d.doubleValue();
                                    }
                                    Long l9 = h5b.timestamp;
                                    if (l9 != null) {
                                        g63.A01 = l9.longValue();
                                    }
                                    String str40 = h5b.pageReply;
                                    if (str40 != null) {
                                        g63.A06 = str40;
                                    }
                                    String str41 = h5b.icebreakerKey;
                                    if (str41 != null) {
                                        g63.A04 = str41;
                                    }
                                    String str42 = h5b.icebreakerMessage;
                                    if (str42 != null) {
                                        g63.A05 = str42;
                                    }
                                    String str43 = h5b.upsellTitle;
                                    if (str43 != null) {
                                        g63.A0E = str43;
                                    }
                                    String str44 = h5b.upsellDescription;
                                    if (str44 != null) {
                                        g63.A0A = str44;
                                    }
                                    String str45 = h5b.upsellPrimaryButtonText;
                                    if (str45 != null) {
                                        g63.A0B = str45;
                                    }
                                    String str46 = h5b.upsellSecondaryButtonText;
                                    if (str46 != null) {
                                        g63.A0D = str46;
                                    }
                                    String str47 = h5b.upsellPrimaryButtonUri;
                                    if (str47 != null) {
                                        g63.A0C = str47;
                                    }
                                    String str48 = h5b.triggerId;
                                    if (str48 != null) {
                                        g63.A09 = str48;
                                    }
                                    if (!AbstractC29281Ij.A0A(h5b.conversionType)) {
                                        String str49 = h5b.conversionType;
                                        g63.A02 = str49;
                                        C2N6.A07(str49, "conversionType");
                                    }
                                    C100654n3 c100654n3A0H10 = ECJ.A0H(f6b.A04);
                                    AdsConversionsQPData adsConversionsQPData2 = new AdsConversionsQPData(g63);
                                    long jA0D10 = C18P.A0D(f6b.A02);
                                    C2MQ c2mqA0n13 = ECF.A0n(threadSummaryA0E15);
                                    c2mqA0n13.A0j = adsConversionsQPData2;
                                    Parcelable parcelableA0K10 = AbstractC35722Gzq.A0K(c100654n3A0H10, ECF.A0q(c2mqA0n13), threadSummaryA0E15, jA0D10);
                                    if (parcelableA0K10 != null) {
                                        str = "ads_conversion_update_thread_summary";
                                        bundle = bundleA0G;
                                        parcelableA0q = parcelableA0K10;
                                        bundle.putParcelable(str, parcelableA0q);
                                        return bundle;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            bundleA0G.putParcelable(strA00, parcelable2);
        }
        return bundleA0G;
    }

    public static ThreadSummary A0E(C101054ni c101054ni, C35827H3r c35827H3r, GQV gqv) {
        return c101054ni.A0D(gqv.A01(c35827H3r));
    }

    public static ThreadSummary A0F(C50902Mt c50902Mt, InterfaceC89344Er interfaceC89344Er) {
        GroupThreadData groupThreadData = new GroupThreadData(c50902Mt);
        C2MQ c2mq = new C2MQ(interfaceC89344Er);
        c2mq.A03(groupThreadData);
        return new ThreadSummary(c2mq);
    }

    public static void A0G(ThreadSummary threadSummary, AnonymousClass473 anonymousClass473) {
        ((C101144ns) C1C7.A04(anonymousClass473, 100319)).A03.A0c(threadSummary);
    }

    public Bundle A0g(ThreadSummary threadSummary, C34199GCc c34199GCc) {
        Bundle bundleA0G;
        Message messageA08;
        if (this instanceof F6X) {
            F6X f6x = (F6X) this;
            bundleA0G = C18N.A0G();
            H5M h5m = (H5M) C32393FEv.A00((C32393FEv) c34199GCc.A02, 57);
            if (h5m != null) {
                return A07(bundleA0G, f6x, h5m);
            }
        } else if (this instanceof C32207F5m) {
            C32207F5m c32207F5m = (C32207F5m) this;
            bundleA0G = C18N.A0G();
            C35843H4h c35843H4h = (C35843H4h) C32393FEv.A00((C32393FEv) c34199GCc.A02, 99);
            String str = c35843H4h.timestampMS;
            if (str != null) {
                return A09(bundleA0G, str, c35843H4h, c32207F5m);
            }
        } else if (this instanceof C32219F5y) {
            C32219F5y c32219F5y = (C32219F5y) this;
            bundleA0G = C18N.A0G();
            H1X h1x = (H1X) C32393FEv.A00((C32393FEv) c34199GCc.A02, 90);
            if (h1x != null) {
                return A06(bundleA0G, c32219F5y, h1x);
            }
        } else if (this instanceof C32198F5d) {
            bundleA0G = C18N.A0G();
            if (C32393FEv.A00((C32393FEv) c34199GCc.A02, 83) != null) {
                bundleA0G.putParcelable("disappearing_mode_status_thread_summary", threadSummary);
            }
        } else if (this instanceof C32218F5x) {
            C32218F5x c32218F5x = (C32218F5x) this;
            bundleA0G = C18N.A0G();
            C35815H3f c35815H3f = (C35815H3f) C32393FEv.A00((C32393FEv) c34199GCc.A02, 124);
            if (c35815H3f != null) {
                return A05(bundleA0G, c32218F5x, c35815H3f);
            }
        } else {
            if (this instanceof F6T) {
                F6T f6t = (F6T) this;
                H48 h48 = (H48) C32393FEv.A00((C32393FEv) c34199GCc.A02, 74);
                if (h48 == null || h48.messageId == null || h48.isSaved == null || (messageA08 = ECJ.A0G(f6t.A01).A08(h48.messageId)) == null) {
                    return C18N.A0G();
                }
                Message messageA00 = F6T.A00(messageA08, h48.isSaved.booleanValue());
                C100654n3.A02(ECJ.A0H(f6t.A02), messageA00, true);
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putParcelable("target_message", messageA00);
                bundleA0G2.putParcelable("thread_summary", threadSummary);
                bundleA0G2.putBoolean("is_saved", h48.isSaved.booleanValue());
                return bundleA0G2;
            }
            if (this instanceof F6Q) {
                F6Q f6q = (F6Q) this;
                bundleA0G = C18N.A0G();
                H47 h47 = (H47) C32393FEv.A00((C32393FEv) c34199GCc.A02, 110);
                FbUserSession fbUserSession = f6q.A00;
                C101054ni c101054ni = (C101054ni) C1C7.A04(fbUserSession, 49185);
                if (h47.threadKey != null) {
                    return A0A(c101054ni, fbUserSession, bundleA0G, h47, f6q);
                }
            } else {
                if (this instanceof F6U) {
                    F6U f6u = (F6U) this;
                    H4M h4m = (H4M) C32393FEv.A00((C32393FEv) c34199GCc.A02, 80);
                    return h4m != null ? A0C(f6u, h4m) : C18N.A0G();
                }
                if (this instanceof C32197F5c) {
                    C32197F5c c32197F5c = (C32197F5c) this;
                    bundleA0G = C18N.A0G();
                    H45 h45 = (H45) C32393FEv.A00((C32393FEv) c34199GCc.A02, 100);
                    if (h45 != null) {
                        return A08(bundleA0G, h45, c32197F5c);
                    }
                } else if (this instanceof F69) {
                    F69 f69 = (F69) this;
                    bundleA0G = C18N.A0G();
                    H44 h44 = (H44) C32393FEv.A00((C32393FEv) c34199GCc.A02, 47);
                    ThreadSummary threadSummaryA0E = A0E(ECJ.A0G(f69.A02), h44.threadKey, ECJ.A0O(f69.A05));
                    if (threadSummaryA0E != null) {
                        C100654n3 c100654n3A0H = ECJ.A0H(f69.A03);
                        String str2 = h44.groupsSyncStatus;
                        long jA0D = C18P.A0D(f69.A01);
                        GroupThreadData groupThreadDataAqk = threadSummaryA0E.Aqk();
                        SyncedGroupData syncedGroupData = groupThreadDataAqk.A07;
                        long j = 0;
                        boolean z = false;
                        if (syncedGroupData != null) {
                            j = syncedGroupData.A00;
                            z = syncedGroupData.A02;
                        }
                        SyncedGroupData syncedGroupData2 = new SyncedGroupData(j, str2, z);
                        C50902Mt c50902Mt = new C50902Mt();
                        c50902Mt.A00(groupThreadDataAqk);
                        c50902Mt.A07 = syncedGroupData2;
                        ThreadSummary threadSummaryA0K = AbstractC35722Gzq.A0K(c100654n3A0H, A0F(c50902Mt, threadSummaryA0E), null, jA0D);
                        if (threadSummaryA0K != null) {
                            bundleA0G.putParcelable("groups_sync_status_thread_summary", threadSummaryA0K);
                            return bundleA0G;
                        }
                    }
                } else {
                    if (!(this instanceof F68)) {
                        return A0D(c34199GCc, this, threadSummary);
                    }
                    F68 f68 = (F68) this;
                    bundleA0G = C18N.A0G();
                    C35842H4g c35842H4g = (C35842H4g) C32393FEv.A00((C32393FEv) c34199GCc.A02, 48);
                    ThreadSummary threadSummaryA0E2 = A0E(ECJ.A0G(f68.A02), c35842H4g.threadKey, ECJ.A0O(f68.A05));
                    if (threadSummaryA0E2 != null) {
                        return A0B(threadSummaryA0E2, bundleA0G, f68, c35842H4g);
                    }
                }
            }
        }
        return bundleA0G;
    }
}

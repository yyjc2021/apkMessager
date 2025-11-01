package p000X;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.games.pushnotification.model.GamesPushNotificationSettings;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.messagemetadata.MessageMetadataAtTextRange;
import com.facebook.messaging.model.messagemetadata.common.MessageMetadata;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.messages.ReactionMetaData;
import com.facebook.messaging.model.payment.PaymentRequestData;
import com.facebook.messaging.model.payment.PaymentTransactionData;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.AdsConversionsQPData;
import com.facebook.messaging.model.threads.BookingRequestDetail;
import com.facebook.messaging.model.threads.GroupApprovalInfo;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.model.threads.GroupThreadAssociatedObject;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadLabel;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.NewFriendBumpThreadData;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ProfessionalMetadata;
import com.facebook.messaging.model.threads.ProfileSellingInvoice;
import com.facebook.messaging.model.threads.RelatedPageThreadData;
import com.facebook.messaging.model.threads.SyncedGroupData;
import com.facebook.messaging.model.threads.ThreadBookingRequests;
import com.facebook.messaging.model.threads.ThreadConnectivityData;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadJoinRequest;
import com.facebook.messaging.model.threads.ThreadMediaPreview;
import com.facebook.messaging.model.threads.ThreadMetadata;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadRtcCallInfoData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadUpdate;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.model.threads.ads.AdContextData;
import com.facebook.messaging.model.threads.ads.AdContextMediaAttachmentData;
import com.facebook.messaging.montage.model.cards.MontageEventsSticker;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPoll;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageLinkSticker;
import com.facebook.messaging.montage.model.cards.MontageReactionSticker;
import com.facebook.messaging.montage.model.cards.MontageReshareContentSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageMetadata;
import com.facebook.messaging.powerups.model.MessagePowerup;
import com.facebook.messaging.prefs.notifications.NotificationPrefsSyncService;
import com.facebook.messaging.service.model.DeleteMessagesParams;
import com.facebook.messaging.service.model.DeleteMessagesResult;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadsParams;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerDataModel;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageParams;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.workshared.syncedgroups.model.WorkSyncGroupModelData;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: X.4n3 */
/* loaded from: classes4.dex */
public final class C100654n3 implements CallerContextable {
    public static final String __redex_internal_original_name = "DbInsertThreadsHandler";
    public final FbUserSession A00;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A06;
    public final C0M4 A0C;
    public final C0M4 A0F;
    public final C101034ng A0G;
    public final C100914nU A0H;
    public final C101024nf A0I;
    public final C0M4 A0Y;
    public final C100664n4 A0i = (C100664n4) AbstractC272018e.A05(49169);
    public final C0M4 A0Q = new C271918d(82568);
    public final C100674n6 A0J = (C100674n6) AbstractC272018e.A05(49170);
    public final C100684n7 A0m = (C100684n7) AbstractC272018e.A05(49171);
    public final C100714nA A0l = (C100714nA) AbstractC272018e.A05(49173);
    public final C0M4 A0N = new C271918d(67382);
    public final C100734nC A0f = (C100734nC) AbstractC272018e.A05(49175);
    public final C100744nD A0g = (C100744nD) AbstractC272018e.A05(49176);
    public final C0M4 A0O = new C271918d(67206);
    public final C0M4 A0P = new C271918d(67205);
    public final C100754nE A0K = (C100754nE) AbstractC272018e.A05(49177);
    public final C100774nG A0d = (C100774nG) AbstractC272018e.A05(49383);
    public final C100784nH A0e = (C100784nH) AbstractC272018e.A05(49384);
    public final C100794nI A0k = (C100794nI) AbstractC272018e.A05(49179);
    public final C100804nJ A0j = (C100804nJ) AbstractC272018e.A05(49180);
    public final C100814nK A0o = (C100814nK) AbstractC272018e.A05(49385);
    public final C100824nL A0n = (C100824nL) AbstractC272018e.A05(49386);
    public final C100834nM A0b = (C100834nM) AbstractC272018e.A05(49387);
    public final C0M4 A0R = new C271918d(67380);
    public final C100844nN A0h = (C100844nN) AbstractC272018e.A05(BackgroundStartupDetector.COLDSTART_QUEUE_DRAINED);
    public final C0M4 A0T = new C271918d(82110);
    public final C37991kY A01 = (C37991kY) AbstractC272018e.A05(98420);
    public final C100864nP A0L = (C100864nP) C272118f.A01(49388);
    public final C100874nQ A0M = (C100874nQ) C272118f.A01(131244);
    public final C2A7 A0q = (C2A7) C272118f.A01(16759);
    public final C0M4 A09 = new C271818c(65727);
    public final C0M4 A02 = new C271818c(131160);
    public final C100764nF A0c = (C100764nF) AbstractC272018e.A05(49178);
    public final C100854nO A0s = (C100854nO) AbstractC272018e.A05(65557);
    public final C4HI A0a = (C4HI) AbstractC272018e.A05(65680);
    public final C0M4 A0A = new C271818c(65663);
    public final C0M4 A0E = new C271818c(32914);
    public final C0M4 A0D = new C271818c(49187);
    public final C0M4 A08 = new C271818c(32950);
    public final C100894nS A0r = (C100894nS) AbstractC272018e.A05(100105);
    public final C0M4 A07 = new C271818c(100250);
    public final C100904nT A0p = (C100904nT) AbstractC272018e.A05(115507);
    public final C0M4 A05 = new C271818c(100627);
    public final C0M4 A0V = new C271918d(100691);
    public final C0M4 A0S = new C271918d(98613);
    public final C0M4 A0Z = new C271918d(98614);
    public final C0M4 A0B = new C271818c(131142);
    public final C0M4 A0X = new C271918d(100118);
    public final C0M4 A0U = new C271918d(100692);
    public final C0M4 A0W = new C271918d(66045);

    public C100654n3(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        Integer num = C1C7.A00;
        this.A0F = new C29931Lm(fbUserSession, 32933);
        this.A06 = new C29931Lm(fbUserSession, 100363);
        this.A03 = new C29931Lm(fbUserSession, 49185);
        this.A0H = (C100914nU) C1C7.A04(fbUserSession, 49389);
        this.A04 = new C29931Lm(fbUserSession, 100434);
        this.A0I = (C101024nf) C1C7.A04(fbUserSession, 49395);
        this.A0Y = new C29931Lm(fbUserSession, 131441);
        this.A0C = new C29931Lm(fbUserSession, 100364);
        this.A0G = (C101034ng) C1C7.A04(fbUserSession, 49183);
    }

    public static C101054ni A00(C0M4 c0m4) {
        return (C101054ni) c0m4.get();
    }

    public static C101084nm A01(C100654n3 c100654n3) {
        return (C101084nm) c100654n3.A0D.get();
    }

    public static Message A02(C100654n3 c100654n3, Message message, boolean z) {
        C5T1 c5t1 = new C5T1();
        c5t1.A00 = message.A0V;
        c5t1.A01(ImmutableList.m411of((Object) message));
        c5t1.A03 = false;
        c5t1.A02 = true;
        ImmutableList immutableListA04 = A04(c100654n3, new MessagesCollection(c5t1), z);
        if (immutableListA04.isEmpty()) {
            return null;
        }
        return AbstractC93734aB.A0i(immutableListA04, 0);
    }

    public static Message A03(Message message, Message message2) {
        ImmutableList immutableList;
        ImmutableList immutableList2;
        Long l;
        ContentAppAttribution contentAppAttribution;
        ComposerAppAttribution composerAppAttribution;
        CommerceData commerceData;
        PaymentRequestData paymentRequestData;
        PaymentTransactionData paymentTransactionData;
        ImmutableMap immutableMap;
        SecretString secretStringA0E;
        String strA13;
        SentShareAttachment sentShareAttachment;
        if (C4IA.A03(message) && !C4IA.A03(message2)) {
            return message;
        }
        C5QF c5qf = new C5QF(message);
        if (message.A18.isEmpty()) {
            ImmutableList immutableList3 = message2.A18;
            if (!immutableList3.isEmpty()) {
                c5qf.A0H(immutableList3);
            }
        }
        if (message.A0S == null && (sentShareAttachment = message2.A0S) != null) {
            c5qf.A0S = sentShareAttachment;
        }
        if (message.A04 == 0) {
            long j = message2.A04;
            if (j != 0) {
                c5qf.A04 = j;
            }
        }
        if (AbstractC93734aB.A13(message) == null && (strA13 = AbstractC93734aB.A13(message2)) != null) {
            C5QF.A00(c5qf, strA13);
        }
        if (message.A0E() == null && (secretStringA0E = message2.A0E()) != null) {
            c5qf.A09(secretStringA0E);
        }
        String str = message2.A1w;
        if (str != null && message.A1w == null) {
            c5qf.A1w = str;
        }
        if (message.A1B == null && (immutableMap = message2.A1B) != null) {
            c5qf.A0J(immutableMap);
        }
        if (message.A0P == null && (paymentTransactionData = message2.A0P) != null) {
            c5qf.A0P = paymentTransactionData;
        }
        if (message.A0O == null && (paymentRequestData = message2.A0O) != null) {
            c5qf.A0O = paymentRequestData;
        }
        if (message.A07 == null && (commerceData = message2.A07) != null) {
            c5qf.A07 = commerceData;
        }
        if (message.A0g == null && (composerAppAttribution = message2.A0g) != null) {
            c5qf.A0g = composerAppAttribution;
        }
        if (message.A0A == null && (contentAppAttribution = message2.A0A) != null) {
            c5qf.A0A = contentAppAttribution;
        }
        if (message.A1V == null && (l = message2.A1V) != null) {
            c5qf.A1V = l;
        }
        if (message.A03() == EnumC114265Ym.UNKNOWN) {
            c5qf.A04(message2.A03());
        }
        if (message.A16 == null && (immutableList2 = message2.A16) != null) {
            c5qf.A16 = immutableList2;
        }
        if (message.A13 == null && (immutableList = message2.A13) != null) {
            c5qf.A13 = immutableList;
        }
        EnumC113145Sj enumC113145SjA00 = message.A0B().A00();
        EnumC113145Sj enumC113145Sj = EnumC113145Sj.A0I;
        if (enumC113145SjA00 == enumC113145Sj) {
            MessagePowerup messagePowerupA0B = message2.A0B();
            if (messagePowerupA0B.A00() != enumC113145Sj) {
                c5qf.A08(messagePowerupA0B);
            }
        }
        return AbstractC93734aB.A0g(c5qf);
    }

    public static ImmutableList A04(C100654n3 c100654n3, MessagesCollection messagesCollection, boolean z) {
        C02M.A05("DbInsertThreadsHandler.updateMessagesTables", -473689624);
        try {
            SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c100654n3.A0F);
            AbstractC058503g.A01(sQLiteDatabaseA0F, 102553001);
            try {
                try {
                    C0SN c0sn = new C0SN(0);
                    C0SN c0sn2 = new C0SN(0);
                    ImmutableList immutableList = messagesCollection.A01;
                    C4GG it = immutableList.iterator();
                    while (it.hasNext()) {
                        Message messageA0h = AbstractC93734aB.A0h(it);
                        c0sn.add(messageA0h.A1f);
                        String str = messageA0h.A1q;
                        if (str != null) {
                            c0sn2.add(str);
                        }
                    }
                    Map mapA0I = A00(c100654n3.A03).A0I(c0sn, c0sn2);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    Iterator itA0u = C18O.A0u(mapA0I);
                    while (itA0u.hasNext()) {
                        Message messageA0h2 = AbstractC93734aB.A0h(itA0u);
                        String str2 = messageA0h2.A1q;
                        if (str2 != null) {
                            mapA0w.put(str2, messageA0h2);
                        }
                    }
                    C0SN c0sn3 = new C0SN(0);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG it2 = immutableList.iterator();
                    while (it2.hasNext()) {
                        Message messageA0h3 = AbstractC93734aB.A0h(it2);
                        Message message = (Message) mapA0I.get(messageA0h3.A1f);
                        if (message != null || (message = (Message) mapA0w.get(messageA0h3.A1q)) != null) {
                            if (!message.A2C && (messageA0h3.A2C || !z)) {
                                builder.add((Object) messageA0h3);
                            }
                            c0sn3.add(message.A1f);
                            messageA0h3 = A03(messageA0h3, message);
                        }
                        arrayListA0t.add(messageA0h3);
                    }
                    if (messagesCollection.A02) {
                        ThreadKey threadKey = messagesCollection.A00;
                        C5QF c5qf = new C5QF();
                        c5qf.A0D(threadKey.A0z());
                        c5qf.A0V = threadKey;
                        c5qf.A05(C2A9.A05);
                        c5qf.A05 = 0L;
                        arrayListA0t.add(AbstractC93734aB.A0g(c5qf));
                    }
                    A0F(c100654n3, c0sn3);
                    Iterator it3 = arrayListA0t.iterator();
                    while (it3.hasNext()) {
                        A09(c100654n3, AbstractC93734aB.A0h(it3));
                    }
                    if (arrayListA0t.size() == 1) {
                        A01(c100654n3).A09((Message) arrayListA0t.get(0), messagesCollection.A00);
                    } else if (arrayListA0t.size() > 1) {
                        C101084nm c101084nmA01 = A01(c100654n3);
                        ThreadKey threadKey2 = messagesCollection.A00;
                        synchronized (c101084nmA01) {
                            AbstractC93744aC.A17(FbInjector.A00());
                            if (AbstractC93764aE.A1F() && C101084nm.A06(threadKey2)) {
                                c101084nmA01.A01.put(threadKey2, C101084nm.A00(arrayListA0t, false));
                                C101084nm.A04(C101084nm.A01(C101084nm.A00(arrayListA0t, true), c101084nmA01, threadKey2, "updateMessagesInDb", null), c101084nmA01);
                            }
                        }
                    }
                    sQLiteDatabaseA0F.setTransactionSuccessful();
                    ImmutableList immutableListBuild = builder.build();
                    AbstractC058503g.A03(sQLiteDatabaseA0F, -1005518629);
                    C02M.A00(1208029615);
                    return immutableListBuild;
                } catch (SQLException e) {
                    C18960nH.A0H(__redex_internal_original_name, "SQLException when updateMessagesTables", e);
                    throw e;
                }
            } catch (Throwable th) {
                AbstractC058503g.A03(sQLiteDatabaseA0F, 296047531);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-1237789760);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImmutableList A05(ThreadSummary threadSummary, UserKey userKey) {
        EnumC57382hd enumC57382hd;
        MessageDraft messageDraft;
        ProfessionalMetadata professionalMetadata;
        String str;
        ImmutableList.Builder builder = ImmutableList.builder();
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        if (threadKey.A1L()) {
            builder.add((Object) EnumC57382hd.A09);
        }
        if (ThreadKey.A0q(threadKey)) {
            builder.add((Object) EnumC57382hd.A0F);
        }
        if (threadSummary.A2X) {
            builder.add((Object) EnumC57382hd.A0G);
            builder.add((Object) EnumC57382hd.A07);
        }
        if (!C2P5.A0H(threadSummary)) {
            if (userKey != null) {
                ParticipantInfo participantInfo = threadSummary.A0e;
                if (!userKey.equals(participantInfo != null ? participantInfo.A0G : null)) {
                    enumC57382hd = EnumC57382hd.A0H;
                }
            }
            messageDraft = threadSummary.A0d;
            if (messageDraft != null && (((str = messageDraft.A03) != null && str.length() != 0) || !messageDraft.A04.isEmpty())) {
                builder.add((Object) EnumC57382hd.A06);
            }
            professionalMetadata = threadSummary.A0r;
            if (professionalMetadata != null && professionalMetadata.A00 != null) {
                builder.add((Object) EnumC57382hd.A08);
            }
            if (ThreadKey.A0o(threadKey)) {
                builder.add((Object) EnumC57382hd.A0C);
                builder.add((Object) EnumC57382hd.A0B);
            }
            return C1C4.A01(builder);
        }
        enumC57382hd = EnumC57382hd.A0I;
        builder.add((Object) enumC57382hd);
        messageDraft = threadSummary.A0d;
        if (messageDraft != null) {
            builder.add((Object) EnumC57382hd.A06);
        }
        professionalMetadata = threadSummary.A0r;
        if (professionalMetadata != null) {
            builder.add((Object) EnumC57382hd.A08);
        }
        if (ThreadKey.A0o(threadKey)) {
        }
        return C1C4.A01(builder);
    }

    public static ArrayList A06(C2MG c2mg, List list, Set set, boolean z) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
            if (set.contains(C2NN.A00(threadParticipantA0j))) {
                C2ME c2me = new C2ME(threadParticipantA0j);
                c2me.A0F = z;
                c2me.A02(c2mg);
                threadParticipantA0j = new ThreadParticipant(c2me);
            }
            arrayListA0t.add(threadParticipantA0j);
        }
        return arrayListA0t;
    }

    public static void A07(ContentValues contentValues, C100654n3 c100654n3, Object obj, String str) {
        contentValues.put(str, c100654n3.A01.A0T(obj));
    }

    public static void A08(SQLException sQLException) {
        C18960nH.A0H(__redex_internal_original_name, "SQLException", sQLException);
        throw sQLException;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0a73: IGET (r0 I:java.lang.String) = (r4 I:com.facebook.messaging.model.messages.Message) A[Catch: all -> 0x0aa7] com.facebook.messaging.model.messages.Message.A1f java.lang.String, block:B:813:0x0a71 */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.facebook.messaging.model.messages.Message] */
    public static void A09(C100654n3 c100654n3, Message message) {
        ?? r4;
        String string;
        String string2;
        String str;
        C2L6 c2l6A04;
        String string3;
        String str2;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        int i;
        int i2;
        int i3;
        int i4;
        Object obj;
        C02M.A05("DbInsertThreadsHandler.updateMessagesTablesInternal", -2076083503);
        try {
            try {
                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                String str3 = message.A1f;
                contentValuesA0A.put(TraceFieldType.MsgId, str3);
                contentValuesA0A.put("thread_key", message.A0V.A0z());
                contentValuesA0A.put("text", AbstractC93734aB.A13(message));
                contentValuesA0A.put("snippet", message.A0E().A00);
                C100664n4 c100664n4 = c100654n3.A0i;
                ParticipantInfo participantInfo = message.A0L;
                contentValuesA0A.put("sender", participantInfo == null ? null : C100664n4.A01(participantInfo).toString());
                AbstractC93744aC.A16(contentValuesA0A, "is_not_forwardable", message.A2D);
                AbstractC93744aC.A15(contentValuesA0A, "timestamp_ms", message.A05);
                C18N.A1B(contentValuesA0A, TraceFieldType.MsgType, message.A04().dbKeyValue);
                contentValuesA0A.put("affected_users", c100664n4.A03(message.A0z));
                contentValuesA0A.put("attachments", c100654n3.A0J.A04(message.A10));
                contentValuesA0A.put("shares", c100654n3.A0m.A01(message.A19));
                contentValuesA0A.put("sticker_id", message.A1w);
                contentValuesA0A.put("sticker_size", message.A1y);
                ImmutableMap immutableMap = message.A1B;
                if (immutableMap == null || immutableMap.size() == 0) {
                    string = null;
                } else {
                    C2L6 c2l6A0v = AbstractC93734aB.A0v();
                    C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
                    while (c4ggA0S.hasNext()) {
                        AbstractC93764aE.A11(c2l6A0v, c4ggA0S);
                    }
                    string = c2l6A0v.toString();
                }
                contentValuesA0A.put("client_tags", string);
                ImmutableMap immutableMap2 = message.A1C;
                if (immutableMap2 == null || immutableMap2.size() == 0) {
                    string2 = null;
                } else {
                    C2L6 c2l6A0v2 = AbstractC93734aB.A0v();
                    C4GG c4ggA0S2 = AbstractC93744aC.A0S(immutableMap2);
                    while (c4ggA0S2.hasNext()) {
                        AbstractC93764aE.A11(c2l6A0v2, c4ggA0S2);
                    }
                    string2 = c2l6A0v2.toString();
                }
                contentValuesA0A.put("extensible_message_data", string2);
                contentValuesA0A.put("offline_threading_id", message.A1q);
                String str4 = message.A1v;
                if (!Platform.stringIsNullOrEmpty(str4)) {
                    switch (str4.hashCode()) {
                        case -1958467016:
                            if (str4.equals(ECE.A00(181))) {
                                str4 = "L";
                                break;
                            }
                            break;
                        case -1436108013:
                            if (str4.equals("messenger")) {
                                str4 = "M";
                                break;
                            }
                            break;
                        case -1068855134:
                            if (str4.equals("mobile")) {
                                str4 = "B";
                                break;
                            }
                            break;
                        case -794762365:
                            if (str4.equals("orca_broadcast")) {
                                str4 = "R";
                                break;
                            }
                            break;
                        case -548293811:
                            if (str4.equals("montage_camera")) {
                                str4 = "A";
                                break;
                            }
                            break;
                        case 114009:
                            if (str4.equals("sms")) {
                                str4 = "S";
                                break;
                            }
                            break;
                        case 117588:
                            if (str4.equals("web")) {
                                str4 = "W";
                                break;
                            }
                            break;
                        case 3052376:
                            if (str4.equals("chat")) {
                                str4 = "C";
                                break;
                            }
                            break;
                        case 26128212:
                            if (str4.equals("quickcam photo")) {
                                str4 = "Q";
                                break;
                            }
                            break;
                        case 31688093:
                            if (str4.equals("quickcam video")) {
                                str4 = "V";
                                break;
                            }
                            break;
                        case 96619420:
                            if (str4.equals("email")) {
                                str4 = "E";
                                break;
                            }
                            break;
                        case 1436635186:
                            if (str4.equals("chat:web")) {
                                str4 = "H";
                                break;
                            }
                            break;
                        case 1524560514:
                            if (str4.equals("montage_composition")) {
                                str4 = "P";
                                break;
                            }
                            break;
                        case 1585792099:
                            if (str4.equals("chat:orca")) {
                                str4 = "O";
                                break;
                            }
                            break;
                        case 1851843558:
                            if (str4.equals("titan:web")) {
                                str4 = "T";
                                break;
                            }
                            break;
                    }
                } else {
                    str4 = null;
                }
                contentValuesA0A.put(Property.SYMBOL_Z_ORDER_SOURCE, str4);
                switch (message.A02()) {
                    case API:
                        str = "A";
                        break;
                    case CALL_LOG:
                        str = "C";
                        break;
                    case C2DM:
                        str = "2";
                        break;
                    case MQTT:
                        str = "M";
                        break;
                    case SEND:
                        str = "S";
                        break;
                    case PUSH:
                        str = "P";
                        break;
                    case FBNS:
                        str = "F";
                        break;
                    case FBNS_LITE:
                        str = "L";
                        break;
                    default:
                        str = null;
                        break;
                }
                contentValuesA0A.put("channel_source", str);
                int iOrdinal = message.A03().ordinal();
                contentValuesA0A.put("send_channel", iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? null : "S" : "G" : "M" : "U");
                contentValuesA0A.put("is_non_authoritative", message.A2C ? true : null);
                if (C2A7.A0F(message)) {
                    contentValuesA0A.put("pending_send_media_attachment", c100654n3.A0K.A03(message.A18));
                }
                long j = message.A04;
                if (j != 0) {
                    AbstractC93744aC.A15(contentValuesA0A, "timestamp_sent_ms", j);
                }
                C100714nA c100714nA = c100654n3.A0l;
                SentShareAttachment sentShareAttachment = message.A0S;
                if (sentShareAttachment == null) {
                    string3 = null;
                } else {
                    C38941mF c38941mF = C38941mF.A00;
                    C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                    FLS fls = sentShareAttachment.A01;
                    c2l6A0w.A0r("type", fls.DBSerialValue);
                    AbstractC33078Fja abstractC33078Fja = AbstractC33078Fja.$redex_init_class;
                    int iOrdinal2 = fls.ordinal();
                    if (iOrdinal2 != 0) {
                        if (iOrdinal2 == 1) {
                            SendPaymentMessageParams sendPaymentMessageParams = sentShareAttachment.A03;
                            if (sendPaymentMessageParams == null) {
                                c2l6A04 = null;
                            } else {
                                c2l6A04 = AbstractC93734aB.A0w(c38941mF);
                                CurrencyAmount currencyAmount = sendPaymentMessageParams.A00;
                                Preconditions.checkNotNull(currencyAmount);
                                c2l6A04.A0r("amount", currencyAmount.A01.toString());
                                c2l6A04.A0r("currency", currencyAmount.A00);
                                c2l6A04.A0r("senderCredentialId", sendPaymentMessageParams.A0J);
                                c2l6A04.A0r("recipientId", sendPaymentMessageParams.A0H);
                                c2l6A04.A0r("memoText", sendPaymentMessageParams.A0B);
                                c2l6A04.A0r("pin", sendPaymentMessageParams.A0D);
                                c2l6A04.A0s("fromPaymentTrigger", sendPaymentMessageParams.A0O);
                                c2l6A04.A0r("offlineThreadingId", sendPaymentMessageParams.A0C);
                                c2l6A04.A0r("groupThreadId", sendPaymentMessageParams.A0A);
                                ML4 ml4 = sendPaymentMessageParams.A02;
                                if (ml4 != null) {
                                    c2l6A04.A0r("paymentMethodType", ml4.mValue);
                                }
                            }
                        }
                        string3 = c2l6A0w.toString();
                    } else {
                        c2l6A04 = c100714nA.A01.A04(sentShareAttachment.A02);
                    }
                    c2l6A0w.A0i(c2l6A04, "attachment");
                    string3 = c2l6A0w.toString();
                }
                contentValuesA0A.put("sent_share_attachment", string3);
                SendError sendErrorA08 = message.A08();
                C5QL c5ql = sendErrorA08.A02;
                contentValuesA0A.put("send_error", c5ql == C5QL.NONE ? null : c5ql.serializedString);
                int i5 = sendErrorA08.A00;
                contentValuesA0A.put("send_error_number", i5 == -1 ? null : Integer.valueOf(i5));
                contentValuesA0A.put("send_error_message", sendErrorA08.A06);
                contentValuesA0A.put("send_error_detail", sendErrorA08.A03);
                contentValuesA0A.put("send_error_original_exception", sendErrorA08.A07);
                long j2 = sendErrorA08.A01;
                contentValuesA0A.put("send_error_timestamp_ms", j2 == -1 ? null : Long.valueOf(j2));
                contentValuesA0A.put("send_error_error_url", sendErrorA08.A04);
                String str5 = message.A06().A00;
                if (str5.equals("from server")) {
                    str2 = null;
                } else {
                    str2 = "U";
                    if (!str5.equals(XplatRemoteAsset.UNKNOWN) && str5.equals("local only")) {
                        str2 = "L";
                    }
                }
                contentValuesA0A.put("publicity", str2);
                contentValuesA0A.put("copy_message_id", message.A1b);
                PendingSendQueueKey pendingSendQueueKey = message.A0Q;
                if (pendingSendQueueKey != null) {
                    contentValuesA0A.put("send_queue_type", pendingSendQueueKey.A00.serializedValue);
                }
                PaymentTransactionData paymentTransactionData = message.A0P;
                if (paymentTransactionData == null) {
                    string4 = null;
                } else {
                    C2L6 c2l6A0v3 = AbstractC93734aB.A0v();
                    c2l6A0v3.A0r("id", paymentTransactionData.A04);
                    c2l6A0v3.A0o("from", paymentTransactionData.A02);
                    c2l6A0v3.A0o("to", paymentTransactionData.A01);
                    c2l6A0v3.A0n("amount", paymentTransactionData.A00);
                    c2l6A0v3.A0r("currency", paymentTransactionData.A03);
                    string4 = c2l6A0v3.toString();
                }
                contentValuesA0A.put("payment_transaction", string4);
                PaymentRequestData paymentRequestData = message.A0O;
                if (paymentRequestData == null) {
                    string5 = null;
                } else {
                    C2L6 c2l6A0v4 = AbstractC93734aB.A0v();
                    c2l6A0v4.A0r("id", paymentRequestData.A04);
                    c2l6A0v4.A0o("from", paymentRequestData.A02);
                    c2l6A0v4.A0o("to", paymentRequestData.A01);
                    c2l6A0v4.A0n("amount", paymentRequestData.A00);
                    c2l6A0v4.A0r("currency", paymentRequestData.A03);
                    string5 = c2l6A0v4.toString();
                }
                contentValuesA0A.put("payment_request", string5);
                AbstractC93744aC.A16(contentValuesA0A, "has_unavailable_attachment", message.A26);
                ComposerAppAttribution composerAppAttribution = message.A0g;
                if (composerAppAttribution == null) {
                    string6 = null;
                } else {
                    C2L6 c2l6A0v5 = AbstractC93734aB.A0v();
                    c2l6A0v5.A0r("app_id", composerAppAttribution.A01);
                    String str6 = composerAppAttribution.A04;
                    if (!AbstractC29281Ij.A0A(str6)) {
                        c2l6A0v5.A0r("app_name", str6);
                    }
                    c2l6A0v5.A0r("app_key_hash", composerAppAttribution.A02);
                    string6 = c2l6A0v5.toString();
                }
                contentValuesA0A.put("app_attribution", string6);
                contentValuesA0A.put("content_app_attribution", C100764nF.A00(message.A0A));
                contentValuesA0A.put("tree_xma", c100654n3.A0s.A01(message.A09));
                GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
                if (genericAdminMessageInfo != null) {
                    ImmutableBiMap immutableBiMap = GenericAdminMessageInfo.A0P;
                    String str7 = genericAdminMessageInfo.A09;
                    if (immutableBiMap.containsKey(str7)) {
                        obj = immutableBiMap.get(str7);
                    } else {
                        obj = immutableBiMap.get("UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
                        Preconditions.checkNotNull(obj);
                    }
                    contentValuesA0A.put("admin_text_type", (Integer) obj);
                    int i6 = genericAdminMessageInfo.A01;
                    if (i6 != 0) {
                        C18N.A1B(contentValuesA0A, "admin_text_theme_color", i6);
                    }
                    AbstractC93744aC.A16(contentValuesA0A, "admin_text_should_show_theme_icon", genericAdminMessageInfo.A0O);
                    String str8 = genericAdminMessageInfo.A0D;
                    if (str8 != null) {
                        contentValuesA0A.put("admin_text_gradient_colors", str8);
                    }
                    String str9 = genericAdminMessageInfo.A0I;
                    if (str9 != null) {
                        contentValuesA0A.put("admin_text_thread_icon_emoji", str9);
                    }
                    String str10 = genericAdminMessageInfo.A0E;
                    if (str10 != null) {
                        contentValuesA0A.put("admin_text_nickname", str10);
                    }
                    String str11 = genericAdminMessageInfo.A0H;
                    if (str11 != null) {
                        contentValuesA0A.put("admin_text_target_id", str11);
                    }
                    if ("THREAD_EPHEMERAL_SEND_MODE".equals(genericAdminMessageInfo.A09)) {
                        C18N.A1B(contentValuesA0A, "admin_text_thread_message_lifetime", genericAdminMessageInfo.A02);
                    }
                    String str12 = genericAdminMessageInfo.A0F;
                    if (str12 != null) {
                        contentValuesA0A.put("admin_text_thread_rtc_event", str12);
                    }
                    String str13 = genericAdminMessageInfo.A0G;
                    if (str13 != null) {
                        contentValuesA0A.put("admin_text_thread_rtc_server_info_data", str13);
                    }
                    String str14 = genericAdminMessageInfo.A0J;
                    if (str14 != null) {
                        contentValuesA0A.put("admin_text_notification_messages_token_ent_id", str14);
                    }
                    Integer num = genericAdminMessageInfo.A08;
                    if (num != null) {
                        C18N.A1B(contentValuesA0A, "admin_text_notification_messages_user_action_type", FiL.A00(num));
                    }
                    Integer num2 = genericAdminMessageInfo.A06;
                    if (num2 != null) {
                        C18N.A1B(contentValuesA0A, "admin_text_game_bot_message_management_user_action", AbstractC33086Fji.A00(num2));
                    }
                    String str15 = genericAdminMessageInfo.A0B;
                    if (str15 != null) {
                        contentValuesA0A.put("admin_text_custom_update_mute_management_game_id", str15);
                    }
                    Integer num3 = genericAdminMessageInfo.A07;
                    if (num3 != null) {
                        C18N.A1B(contentValuesA0A, "admin_text_custom_update_mute_management_user_action", AbstractC33088Fjk.A00(num3));
                    }
                    AbstractC93744aC.A16(contentValuesA0A, "admin_text_thread_rtc_is_video_call", genericAdminMessageInfo.A0M);
                    GenericAdminMessageInfo.AdProperties adProperties = genericAdminMessageInfo.A04;
                    if (adProperties != null) {
                        try {
                            A07(contentValuesA0A, c100654n3, adProperties, "admin_text_thread_ad_properties");
                        } catch (AbstractC79203mA e) {
                            throw new IllegalArgumentException("Ad properties were not serializable.", e);
                        }
                    }
                    String str16 = genericAdminMessageInfo.A0C;
                    if (str16 != null) {
                        C2L6 c2l6A0v6 = AbstractC93734aB.A0v();
                        c2l6A0v6.A0r("game_type", str16);
                        c2l6A0v6.A0n("score", genericAdminMessageInfo.A00);
                        c2l6A0v6.A0s("is_new_high_score", genericAdminMessageInfo.A0K);
                        AbstractC93744aC.A14(contentValuesA0A, c2l6A0v6, "admin_text_game_score_data");
                    }
                    FLW flw = genericAdminMessageInfo.A05;
                    if (flw != null) {
                        contentValuesA0A.put("admin_text_joinable_event_type", flw.serverEventName);
                    }
                    AbstractC93744aC.A16(contentValuesA0A, "admin_text_is_joinable_promo", genericAdminMessageInfo.A0L);
                    GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                    if (genericAdminMessageExtensibleData != null) {
                        AbstractC93744aC.A14(contentValuesA0A, genericAdminMessageExtensibleData.A0A(), "generic_admin_message_extensible_data");
                    }
                    AbstractC93744aC.A16(contentValuesA0A, "work_bot_should_show_get_started_cta", genericAdminMessageInfo.A0N);
                    contentValuesA0A.put("admin_text_cta_text", genericAdminMessageInfo.A0A);
                }
                Long l = message.A1V;
                if (l != null) {
                    contentValuesA0A.put("message_lifetime", l);
                }
                AbstractC93744aC.A16(contentValuesA0A, TraceFieldType.isSponsored, message.A2G);
                AbstractC93744aC.A15(contentValuesA0A, "unsent_timestamp_ms", message.A06);
                String str17 = message.A21;
                if (str17 != null) {
                    contentValuesA0A.put("unsendability_status", str17);
                }
                String str18 = message.A1Z;
                if (str18 != null) {
                    contentValuesA0A.put("commerce_message_type", str18);
                }
                c100654n3.A0O.get();
                ImmutableList immutableList = message.A14;
                if (immutableList == null || immutableList.isEmpty()) {
                    string7 = null;
                } else {
                    C38941mF c38941mF2 = C38941mF.A00;
                    C77173i9 c77173i9 = new C77173i9(c38941mF2);
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        MessageMetadataAtTextRange messageMetadataAtTextRange = (MessageMetadataAtTextRange) it.next();
                        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF2);
                        c2l6A0w2.A0n("type", messageMetadataAtTextRange.A02.value);
                        c2l6A0w2.A0n("offset", messageMetadataAtTextRange.A01);
                        c2l6A0w2.A0n("length", messageMetadataAtTextRange.A00);
                        MessageMetadata messageMetadata = messageMetadataAtTextRange.A03;
                        c2l6A0w2.A0i(messageMetadata != null ? messageMetadata.AIV() : null, "data");
                        c77173i9.A0h(c2l6A0w2);
                    }
                    string7 = c77173i9.toString();
                }
                contentValuesA0A.put("metadata_at_text_ranges", string7);
                c100654n3.A0P.get();
                ImmutableMap immutableMap3 = message.A1D;
                if (immutableMap3 == null || immutableMap3.isEmpty()) {
                    string8 = null;
                } else {
                    C2L6 c2l6A0v7 = AbstractC93734aB.A0v();
                    Iterator it2 = immutableMap3.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(it2);
                        c2l6A0v7.A0i(((PlatformMetadata) entryA13.getValue()).A01(), ((EnumC113895Vy) entryA13.getKey()).value);
                    }
                    string8 = c2l6A0v7.toString();
                }
                contentValuesA0A.put("platform_metadata", string8);
                contentValuesA0A.put("montage_reply_message_id", message.A1k);
                if (message.A1M != null) {
                    contentValuesA0A.put("montage_reply_action", "MESSAGE_REACTION");
                }
                Integer num4 = message.A1N;
                if (num4 != null) {
                    contentValuesA0A.put("montage_reply_message_media_type", GPJ.A01(num4));
                }
                Integer num5 = message.A1O;
                if (num5 != null) {
                    contentValuesA0A.put("montage_reply_story_media_type", GPJ.A01(num5));
                }
                String str19 = message.A1l;
                if (str19 != null) {
                    contentValuesA0A.put("montage_reply_story_name", str19);
                }
                Integer num6 = message.A1P;
                if (num6 != null) {
                    contentValuesA0A.put("montage_reply_story_type", GGj.A00(num6));
                }
                String str20 = message.A1n;
                if (str20 != null) {
                    contentValuesA0A.put("montage_story_type", str20);
                }
                MontageAttributionData montageAttributionData = message.A0W;
                if (montageAttributionData != null) {
                    try {
                        A07(contentValuesA0A, c100654n3, montageAttributionData, "montage_attribution");
                    } catch (AbstractC79203mA unused) {
                        throw AnonymousClass001.A0L("Montage attribution was not serializable.");
                    }
                }
                MontageMetadata montageMetadata = message.A0X;
                if (montageMetadata != null) {
                    try {
                        A07(contentValuesA0A, c100654n3, montageMetadata, "montage_metadata");
                    } catch (AbstractC79203mA unused2) {
                        throw AnonymousClass001.A0L("Montage metadata was not serializable.");
                    }
                }
                ImmutableList immutableList2 = message.A16;
                if (immutableList2 != null && !immutableList2.isEmpty()) {
                    try {
                        A07(contentValuesA0A, c100654n3, immutableList2, "profile_ranges");
                    } catch (Exception unused3) {
                        throw AnonymousClass001.A0L("Profile ranges were not serializable.");
                    }
                }
                MessageRepliedTo messageRepliedTo = message.A0G;
                if (messageRepliedTo != null) {
                    contentValuesA0A.put("message_replied_to_id", messageRepliedTo.A09);
                    contentValuesA0A.put("message_replied_to_status", messageRepliedTo.A0C);
                    C100844nN c100844nN = c100654n3.A0h;
                    C2L6 c2l6A0v8 = AbstractC93734aB.A0v();
                    c2l6A0v8.A0r("sender_user_id", messageRepliedTo.A0B);
                    C2A9 c2a9 = messageRepliedTo.A03;
                    c2l6A0v8.A0j(c2a9 != null ? Integer.valueOf(c2a9.dbKeyValue) : null, TraceFieldType.MsgType);
                    c2l6A0v8.A0r("text", messageRepliedTo.A0E);
                    c2l6A0v8.A0r("xma", c100844nN.A04.A01(messageRepliedTo.A02));
                    c2l6A0v8.A0r("attachments", c100844nN.A02.A04(messageRepliedTo.A07));
                    c2l6A0v8.A0r("shares", c100844nN.A03.A01(messageRepliedTo.A08));
                    c2l6A0v8.A0r("sticker_id", messageRepliedTo.A0D);
                    c2l6A0v8.A0o("unsent_timestamp_ms_key", messageRepliedTo.A01);
                    c2l6A0v8.A0n("reply_type", messageRepliedTo.A05.value);
                    c2l6A0v8.A0r("poll_id", messageRepliedTo.A0A);
                    AbstractC93744aC.A14(contentValuesA0A, c2l6A0v8, "tree_message_replied_to_data");
                }
                ParticipantInfo participantInfo2 = message.A0K;
                if (participantInfo2 != null) {
                    AbstractC93744aC.A14(contentValuesA0A, C100664n4.A01(participantInfo2), "genie_original_sender");
                }
                contentValuesA0A.put("ad_client_token", message.A1X);
                EnumC113145Sj enumC113145SjA00 = message.A0B().A00();
                if (enumC113145SjA00 != EnumC113145Sj.A0I) {
                    C18N.A1B(contentValuesA0A, "powerup_type", enumC113145SjA00.ordinal());
                }
                ImmutableList immutableList3 = message.A13;
                if (immutableList3 != null && !immutableList3.isEmpty()) {
                    try {
                        A07(contentValuesA0A, c100654n3, immutableList3, "magic_word_ranges");
                    } catch (Exception unused4) {
                        throw AnonymousClass001.A0L("Magic Word ranges were not serializable.");
                    }
                }
                PinnedMessageMetadata pinnedMessageMetadata = message.A0Z;
                if (pinnedMessageMetadata != null) {
                    String strA0T = null;
                    try {
                        strA0T = C37991kY.A00().A0T(pinnedMessageMetadata);
                    } catch (Exception e2) {
                        C18960nH.A0Q("PinnedMessageMetadataSpec.Helper", e2, "Unable to serialize Pinned Message metadata");
                    }
                    contentValuesA0A.put("pinned_message_metadata", strA0T);
                }
                Integer num7 = message.A1J;
                if (num7 != null) {
                    contentValuesA0A.put("forward_score", num7);
                }
                Boolean bool = message.A1F;
                if (bool != null) {
                    contentValuesA0A.put("is_takedown", bool);
                }
                C0M4 c0m4 = c100654n3.A0F;
                SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c0m4);
                AbstractC058503g.A00(1487243955);
                sQLiteDatabaseA0F.replaceOrThrow("messages", "", contentValuesA0A);
                AbstractC058503g.A00(-377679229);
                C02M.A05("DbInsertThreadsHandler.updateMessageReactionsTable", 281808163);
                try {
                    SQLiteDatabase sQLiteDatabaseA0F2 = AbstractC93754aD.A0F(c0m4);
                    ContentValues contentValuesA0A2 = AbstractC93734aB.A0A();
                    ImmutableMultimap immutableMultimap = message.A00().A00;
                    C4GG it3 = immutableMultimap.A01.keySet().iterator();
                    while (it3.hasNext()) {
                        C4GG it4 = immutableMultimap.AWR(AnonymousClass001.A0h(it3)).iterator();
                        while (it4.hasNext()) {
                            ReactionMetaData reactionMetaData = (ReactionMetaData) it4.next();
                            contentValuesA0A2.put(TraceFieldType.MsgId, str3);
                            AbstractC93744aC.A14(contentValuesA0A2, reactionMetaData.A00, "user_key");
                            contentValuesA0A2.put("reaction", reactionMetaData.A03);
                            contentValuesA0A2.put("reaction_timestamp", reactionMetaData.A02);
                            contentValuesA0A2.put("reaction_style", reactionMetaData.A01);
                            AbstractC058503g.A00(517960079);
                            sQLiteDatabaseA0F2.replaceOrThrow("message_reactions", null, contentValuesA0A2);
                            AbstractC058503g.A00(-1104048893);
                            contentValuesA0A2.clear();
                        }
                    }
                    C02M.A00(1304095184);
                    C02M.A05("DbInsertThreadsHandler.updateMontageMessageReactionsTable", -2022714070);
                    try {
                        ImmutableMap immutableMap4 = message.A0A().A00.A01;
                        C24750yX.A0C(immutableMap4);
                        if (immutableMap4.isEmpty()) {
                            i2 = -1555118566;
                        } else {
                            C4GG c4ggA0S3 = AbstractC93744aC.A0S(immutableMap4);
                            while (c4ggA0S3.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(c4ggA0S3);
                                ((C32840Fd7) c100654n3.A04.get()).A00((UserKey) entryA132.getKey(), str3, (Collection) entryA132.getValue());
                            }
                            i2 = -540310077;
                        }
                        C02M.A00(i2);
                        C02M.A05("DbInsertThreadsHandler.updateMontageFeedbackOverlaysTable", 589642571);
                    } catch (Throwable th) {
                        th = th;
                        i = -1523973724;
                    }
                    try {
                        ImmutableList immutableList4 = message.A15;
                        if (C0DB.A01(immutableList4)) {
                            i3 = -652749509;
                        } else {
                            C4GG it5 = immutableList4.iterator();
                            while (it5.hasNext()) {
                                MontageFeedbackOverlay montageFeedbackOverlay = (MontageFeedbackOverlay) it5.next();
                                C157787ac c157787ac = (C157787ac) c100654n3.A05.get();
                                SQLiteDatabase sQLiteDatabaseAVx = ((C44A) c157787ac.A01.get()).A00.AVx();
                                AbstractC058503g.A01(sQLiteDatabaseAVx, -1148793941);
                                try {
                                    try {
                                        MontageFeedbackPoll montageFeedbackPoll = montageFeedbackOverlay.A05;
                                        if (montageFeedbackPoll != null) {
                                            ContentValues contentValuesA0A3 = AbstractC93734aB.A0A();
                                            contentValuesA0A3.put(TraceFieldType.MsgId, str3);
                                            String str21 = montageFeedbackPoll.A04;
                                            contentValuesA0A3.put("poll_id", str21);
                                            contentValuesA0A3.put("style", montageFeedbackPoll.A06);
                                            contentValuesA0A3.put("question_text", montageFeedbackPoll.A05);
                                            contentValuesA0A3.put("url", montageFeedbackPoll.A07);
                                            contentValuesA0A3.put("can_viewer_vote", Boolean.valueOf(montageFeedbackPoll.A08));
                                            contentValuesA0A3.put("viewer_vote_index", Integer.valueOf(montageFeedbackPoll.A00));
                                            MontageStickerOverlayBounds montageStickerOverlayBounds = montageFeedbackPoll.A02;
                                            contentValuesA0A3.put("bound_x", Double.valueOf(montageStickerOverlayBounds.A00));
                                            contentValuesA0A3.put("bound_y", Double.valueOf(montageStickerOverlayBounds.A01));
                                            contentValuesA0A3.put("bound_width", Double.valueOf(montageStickerOverlayBounds.A04));
                                            contentValuesA0A3.put("bound_height", Double.valueOf(montageStickerOverlayBounds.A02));
                                            contentValuesA0A3.put("bound_rotation", Double.valueOf(montageStickerOverlayBounds.A03));
                                            AbstractC058503g.A00(-430624411);
                                            sQLiteDatabaseAVx.insert("montage_message_poll", null, contentValuesA0A3);
                                            AbstractC058503g.A00(-1813590227);
                                            C4GG it6 = montageFeedbackPoll.A03.iterator();
                                            while (it6.hasNext()) {
                                                MontageFeedbackPollOption montageFeedbackPollOption = (MontageFeedbackPollOption) it6.next();
                                                ContentValues contentValuesA0A4 = AbstractC93734aB.A0A();
                                                contentValuesA0A4.put("poll_id", str21);
                                                contentValuesA0A4.put("option_index", Integer.valueOf(montageFeedbackPollOption.A00));
                                                contentValuesA0A4.put("option_text", montageFeedbackPollOption.A04);
                                                contentValuesA0A4.put("vote_count", Integer.valueOf(montageFeedbackPollOption.A02));
                                                AbstractC058503g.A00(1619862814);
                                                sQLiteDatabaseAVx.insert(AbstractC76793hO.A00(187), null, contentValuesA0A4);
                                                AbstractC058503g.A00(1567819369);
                                            }
                                        } else {
                                            MontageReactionSticker montageReactionSticker = montageFeedbackOverlay.A09;
                                            if (montageReactionSticker != null) {
                                                C157787ac.A00(sQLiteDatabaseAVx, c157787ac, montageReactionSticker, str3, "reaction_sticker");
                                            } else {
                                                MontageEventsSticker montageEventsSticker = montageFeedbackOverlay.A04;
                                                if (montageEventsSticker != null) {
                                                    C157787ac.A00(sQLiteDatabaseAVx, c157787ac, montageEventsSticker, str3, "events_sticker");
                                                } else {
                                                    MontageReshareContentSticker montageReshareContentSticker = montageFeedbackOverlay.A0A;
                                                    if (montageReshareContentSticker != null) {
                                                        C157787ac.A00(sQLiteDatabaseAVx, c157787ac, montageReshareContentSticker, str3, "reshare_post_sticker");
                                                    } else {
                                                        MontageLinkSticker montageLinkSticker = montageFeedbackOverlay.A07;
                                                        if (montageLinkSticker != null) {
                                                            C157787ac.A00(sQLiteDatabaseAVx, c157787ac, montageLinkSticker, str3, "link_sticker");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        sQLiteDatabaseAVx.setTransactionSuccessful();
                                        i4 = 1328073483;
                                    } catch (AbstractC79203mA e3) {
                                        C18960nH.A0H("DbMontageFeedbackOverlaysHandler", e3.getMessage(), e3);
                                        i4 = -2135366399;
                                    }
                                    AbstractC058503g.A03(sQLiteDatabaseAVx, i4);
                                } catch (Throwable th2) {
                                    AbstractC058503g.A03(sQLiteDatabaseAVx, 350146391);
                                    throw th2;
                                }
                            }
                            i3 = -2070503698;
                        }
                        C02M.A00(i3);
                        C02M.A00(23954138);
                    } catch (Throwable th3) {
                        th = th3;
                        i = 1684990366;
                        C02M.A00(i);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    i = 270285003;
                }
            } catch (Exception e4) {
                C18960nH.A0N(__redex_internal_original_name, "Failed to update message: %s", r4.A1f, e4);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AbstractC165597oP.A00(110));
                sbA0k.append(r4.A0V);
                sbA0k.append(AbstractC36434HSp.A00(14));
                throw new C160197f5(AnonymousClass001.A0e(C4IA.A02(r4), sbA0k), e4);
            }
        } catch (Throwable th5) {
            C02M.A00(683400569);
            throw th5;
        }
    }

    public static void A0A(C100654n3 c100654n3, Message message, C34041G1k c34041G1k, long j, long j2) throws Throwable {
        C0M4 c0m4 = c100654n3.A03;
        ThreadSummary threadSummaryA0D = A00(c0m4).A0D(message.A0V);
        if (threadSummaryA0D != null) {
            ThreadSummary threadSummaryA03 = c100654n3.A0G.A03(message, A00(c0m4).A0C(threadSummaryA0D, 1), threadSummaryA0D, c34041G1k, C0RG.A00, j);
            A0D(c100654n3, threadSummaryA03);
            c100654n3.A0L(threadSummaryA03, threadSummaryA0D, j2);
        }
    }

    public static void A0B(C100654n3 c100654n3, ThreadKey threadKey, long j) {
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c100654n3.A0F);
        AbstractC058503g.A01(sQLiteDatabaseA0F, -1080320289);
        try {
            C101154nt c101154nt = new C101154nt();
            AbstractC93744aC.A1C(c101154nt, "thread_key", threadKey.A0z());
            AbstractC93744aC.A1C(c101154nt, TraceFieldType.MsgType, Integer.toString(C2A9.A0M.dbKeyValue));
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Cursor cursorQuery = sQLiteDatabaseA0F.query("messages", new String[]{TraceFieldType.MsgId, "timestamp_ms"}, c101154nt.A01(), c101154nt.A02(), null, null, "timestamp_ms");
            while (cursorQuery.moveToNext()) {
                try {
                    AbstractC93734aB.A1T(cursorQuery.getString(0), linkedHashMapA10, cursorQuery.getLong(1));
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            cursorQuery.close();
            if (!linkedHashMapA10.isEmpty()) {
                long jA08 = j + 1;
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    if (AbstractC93734aB.A08(entryA13.getValue()) < jA08) {
                        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                        AbstractC93744aC.A15(contentValuesA0A, "timestamp_ms", jA08);
                        sQLiteDatabaseA0F.update("messages", contentValuesA0A, "msg_id=?", new String[]{AnonymousClass001.A0j(entryA13)});
                    } else {
                        jA08 = AbstractC93734aB.A08(entryA13.getValue());
                    }
                    jA08++;
                }
            }
            sQLiteDatabaseA0F.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabaseA0F, -308051923);
        } catch (Throwable th2) {
            AbstractC058503g.A03(sQLiteDatabaseA0F, 600368357);
            throw th2;
        }
    }

    public static void A0C(C100654n3 c100654n3, ThreadKey threadKey, Collection collection) {
        GSS.A03(AbstractC93754aD.A0F(c100654n3.A0F), threadKey, C0RG.A00, collection);
    }

    public static void A0D(C100654n3 c100654n3, ThreadSummary threadSummary) {
        long j;
        C100914nU c100914nU = c100654n3.A0H;
        EnumC28011By enumC28011By = threadSummary.A0c;
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c100914nU.A02);
        String str = enumC28011By.dbName;
        Cursor cursorRawQuery = sQLiteDatabaseA0F.rawQuery("SELECT MIN(timestamp_ms) FROM folders WHERE folder=? AND thread_key != ?", new String[]{str, AbstractC10760Rg.A0Z("first_", str)});
        try {
            if (cursorRawQuery.moveToNext()) {
                j = cursorRawQuery.getLong(0);
            } else {
                cursorRawQuery.close();
                j = -1;
            }
            c100654n3.A0H(threadSummary, enumC28011By.dbName, j);
            A0E(c100654n3, threadSummary);
            if (AnonymousClass001.A1U(c100654n3.A0B.get())) {
                return;
            }
            ImmutableList immutableListA05 = A05(threadSummary, (UserKey) AbstractC272018e.A05(66272));
            if (immutableListA05.isEmpty()) {
                return;
            }
            EnumC57382hd enumC57382hd = EnumC57382hd.A09;
            if (immutableListA05.contains(enumC57382hd)) {
                c100654n3.A0H(threadSummary, AbstractC10760Rg.A0k(enumC28011By.dbName, "_", enumC57382hd.dbName), j);
            }
        } finally {
            cursorRawQuery.close();
        }
    }

    public static void A0E(C100654n3 c100654n3, ThreadSummary threadSummary) {
        long j;
        int i;
        ImmutableList immutableListA05 = A05(threadSummary, (UserKey) AbstractC272018e.A05(66272));
        ThreadKey threadKey = threadSummary.A0i;
        C0M4 c0m4 = c100654n3.A0F;
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c0m4);
        AbstractC058503g.A01(sQLiteDatabaseA0F, -669751937);
        try {
            try {
                sQLiteDatabaseA0F.delete("virtual_folders", "thread_key=? AND virtual_folder!=?", new String[]{threadKey.A0z(), EnumC57382hd.A05.dbName});
                sQLiteDatabaseA0F.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabaseA0F, -1415421504);
                if (immutableListA05.isEmpty()) {
                    return;
                }
                C4GG it = immutableListA05.iterator();
                while (it.hasNext()) {
                    EnumC57382hd enumC57382hd = (EnumC57382hd) it.next();
                    C100914nU c100914nU = c100654n3.A0H;
                    SQLiteDatabase sQLiteDatabaseA0F2 = AbstractC93754aD.A0F(c100914nU.A02);
                    String str = enumC57382hd.dbName;
                    Cursor cursorRawQuery = sQLiteDatabaseA0F2.rawQuery("SELECT MIN(timestamp_ms) FROM virtual_folders WHERE virtual_folder=? AND thread_key != ?", new String[]{str, AbstractC10760Rg.A0Z("first_", str)});
                    try {
                        if (cursorRawQuery.moveToNext()) {
                            j = cursorRawQuery.getLong(0);
                        } else {
                            cursorRawQuery.close();
                            j = -1;
                        }
                        C02M.A05("DbInsertThreadsHandler.updateThreadInVirtualFolderTableInternal", 1903142047);
                        try {
                            SQLiteDatabase sQLiteDatabaseA0F3 = AbstractC93754aD.A0F(c0m4);
                            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                            contentValuesA0A.put("virtual_folder", enumC57382hd.dbName);
                            contentValuesA0A.put("thread_key", threadKey.A0z());
                            long j2 = threadSummary.A0N;
                            contentValuesA0A.put("timestamp_ms", Long.valueOf(j2));
                            if (j2 >= j) {
                                AbstractC058503g.A00(-1901346704);
                                sQLiteDatabaseA0F3.replaceOrThrow("virtual_folders", "", contentValuesA0A);
                                i = -1212033587;
                            } else if (c100914nU.A03(AbstractC10760Rg.A0Z("first_", enumC57382hd.dbName))) {
                                AbstractC058503g.A00(-825846750);
                                sQLiteDatabaseA0F3.replaceOrThrow("virtual_folders", "", contentValuesA0A);
                                i = 960916942;
                            } else {
                                sQLiteDatabaseA0F3.delete("virtual_folders", "virtual_folder=? AND thread_key=?", new String[]{enumC57382hd.dbName, threadKey.A0z()});
                                C02M.A00(1392588424);
                            }
                            AbstractC058503g.A00(i);
                            C02M.A00(1392588424);
                        } catch (Throwable th) {
                            C02M.A00(565071146);
                            throw th;
                        }
                    } finally {
                        cursorRawQuery.close();
                    }
                }
            } catch (Throwable th2) {
                AbstractC058503g.A03(sQLiteDatabaseA0F, 129573322);
                throw th2;
            }
        } catch (SQLException e) {
            A08(e);
            throw C0RU.createAndThrow();
        }
    }

    public static void A0F(C100654n3 c100654n3, Set set) {
        if (set.isEmpty()) {
            return;
        }
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c100654n3.A0F);
        C6GI c6gi = new C6GI(TraceFieldType.MsgId, set);
        int iDelete = sQLiteDatabaseA0F.delete("messages", c6gi.A01(), c6gi.A02());
        C101084nm c101084nmA01 = A01(c100654n3);
        synchronized (c101084nmA01) {
            if (AbstractC93764aE.A1F()) {
                StringBuilder sbA0n = AnonymousClass001.A0n(__redex_internal_original_name);
                AnonymousClass001.A1G(sbA0n);
                sbA0n.append(set);
                sbA0n.append(AnonymousClass000.A00(157));
                C101084nm.A04(C101084nm.A01(null, c101084nmA01, null, "deleteThreadMessagesInDb", AbstractC93734aB.A1A(sbA0n, iDelete)), c101084nmA01);
            }
        }
    }

    private void A0G(ThreadKey threadKey) {
        AbstractC93754aD.A0F(this.A0F).delete("messages", "thread_key=?", new String[]{threadKey.A0z()});
        this.A08.get();
        C101084nm c101084nmA01 = A01(this);
        synchronized (c101084nmA01) {
            if (AbstractC93764aE.A1F() && C101084nm.A06(threadKey)) {
                c101084nmA01.A01.remove(threadKey);
                C101084nm.A04(C101084nm.A01(null, c101084nmA01, threadKey, "deleteThreadMessagesInDb", null), c101084nmA01);
            }
        }
    }

    private void A0H(ThreadSummary threadSummary, String str, long j) {
        Boolean boolValueOf;
        C02M.A05("DbInsertThreadsHandler.updateThreadInFolderTable", 1120548318);
        try {
            SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(this.A0F);
            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
            contentValuesA0A.put("folder", str);
            ThreadKey threadKey = threadSummary.A0i;
            contentValuesA0A.put("thread_key", threadKey.A0z());
            long j2 = threadSummary.A0N;
            contentValuesA0A.put("timestamp_ms", Long.valueOf(j2));
            if (j2 >= j) {
                AbstractC058503g.A00(-791612134);
                sQLiteDatabaseA0F.replaceOrThrow("folders", "", contentValuesA0A);
                AbstractC058503g.A00(796516748);
                boolValueOf = null;
            } else {
                C100914nU c100914nU = this.A0H;
                String strA0Z = AbstractC10760Rg.A0Z("first_", str);
                C02M.A05("DbFetchThreadsHandler.containsFirstThreadSentinalForFolder", 1202996795);
                try {
                    C38171l0 c38171l0 = new C38171l0("thread_key", strA0Z);
                    Cursor cursorQuery = AbstractC93754aD.A0F(c100914nU.A02).query("folders", new String[]{"thread_key"}, c38171l0.A01(), c38171l0.A02(), null, null, null);
                    try {
                        boolean zMoveToNext = cursorQuery.moveToNext();
                        C02M.A00(563559799);
                        boolValueOf = Boolean.valueOf(zMoveToNext);
                        if (zMoveToNext) {
                            AbstractC058503g.A00(290742005);
                            sQLiteDatabaseA0F.replaceOrThrow("folders", "", contentValuesA0A);
                            AbstractC058503g.A00(209205208);
                        } else {
                            sQLiteDatabaseA0F.delete("folders", "thread_key=?", new String[]{threadKey.A0z()});
                        }
                    } finally {
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    C02M.A00(975687891);
                    throw th;
                }
            }
            C02M.A00(1011444972);
            C101084nm c101084nm = (C101084nm) this.A0D.get();
            synchronized (c101084nm) {
                if (AbstractC93764aE.A1F() && threadSummary.A0c == EnumC28011By.A0M) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(C2P5.A07(threadSummary));
                    sbA0k.append(", minThreadTimeStamp=");
                    sbA0k.append(j);
                    C101084nm.A04(C101084nm.A02(null, c101084nm, threadKey, "updateThreadFolderInDb", AnonymousClass001.A0Z(boolValueOf, ", containsFirstThreadSentinel=", sbA0k), false), c101084nm);
                }
            }
        } catch (Throwable th2) {
            C02M.A00(-1594498541);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A0I(ThreadUpdate threadUpdate) throws Throwable {
        String str;
        ThreadSummary threadSummary = threadUpdate.A02;
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            long j = threadUpdate.A00;
            A0D(this, threadSummary);
            A0L(threadSummary, null, j);
            MessagesCollection messagesCollection = threadUpdate.A01;
            if (messagesCollection != null) {
                A04(this, messagesCollection, true);
                C4GG it = messagesCollection.A01.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Message messageA0h = AbstractC93734aB.A0h(it);
                    if (A0J(messageA0h)) {
                        long j2 = messageA0h.A05;
                        if (j2 != -1) {
                            A0B(this, threadKey, j2);
                        }
                    }
                }
            }
            ImmutableList immutableList = threadUpdate.A03;
            if (immutableList != null && !immutableList.isEmpty()) {
                this.A0I.A01(immutableList);
            }
            if (threadSummary.A0c != EnumC28011By.A0Q || immutableList == null || immutableList.size() != 2 || (str = (String) AbstractC93744aC.A0b(66270)) == null) {
                return;
            }
            User user = (User) C18N.A0p(immutableList);
            User user2 = (User) immutableList.get(1);
            String str2 = (String) AbstractC93744aC.A0b(66270);
            if (str2 != null) {
                if (str2.equals(user.A17)) {
                    if (user2 == null) {
                        return;
                    }
                } else if (!str2.equals(user2.A17)) {
                    return;
                } else {
                    user2 = user;
                }
                long j3 = user2.A0R;
                if (j3 != 0) {
                    C38171l0 c38171l0 = new C38171l0("thread_key", AbstractC76803hP.A0A(user2.A17, str).toString());
                    ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                    this.A0E.get();
                    contentValuesA0A.put("montage_thread_key", C868742j.A00(j3).toString());
                    AbstractC93754aD.A0F(this.A0F).update("threads", contentValuesA0A, c38171l0.A01(), c38171l0.A02());
                }
            }
        }
    }

    private boolean A0J(Message message) {
        C2A9 c2a9A04 = message.A04();
        if (c2a9A04 == C2A9.A0M || c2a9A04 == C2A9.A0A) {
            return false;
        }
        ParticipantInfo participantInfo = message.A0L;
        Object objA0b = AbstractC93744aC.A0b(66271);
        return objA0b != null && Objects.equal(objA0b, participantInfo.A0G);
    }

    public ThreadSummary A0K(ThreadKey threadKey, String str, String str2) {
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        contentValuesA0A.put("thread_key", threadKey.A0z());
        contentValuesA0A.put("pic_hash", str);
        contentValuesA0A.put("pic", str2);
        AbstractC93754aD.A0F(this.A0F).update("threads", contentValuesA0A, "thread_key=?", new String[]{threadKey.A0z()});
        return A00(this.A03).A0D(threadKey);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0071 A[Catch: all -> 0x0d27, LOOP:0: B:453:0x006b->B:455:0x0071, LOOP_END, TryCatch #5 {all -> 0x0d27, blocks: (B:449:0x0043, B:451:0x0056, B:479:0x010d, B:481:0x0130, B:482:0x0138, B:484:0x013c, B:485:0x0142, B:487:0x0146, B:488:0x014c, B:491:0x0153, B:495:0x016d, B:497:0x017a, B:501:0x01a1, B:503:0x01d2, B:505:0x01d8, B:507:0x01e6, B:509:0x01fa, B:510:0x01fe, B:520:0x02be, B:523:0x0300, B:525:0x0307, B:527:0x030b, B:528:0x0315, B:530:0x0341, B:531:0x0347, B:533:0x034b, B:541:0x037e, B:536:0x035b, B:537:0x0366, B:539:0x036c, B:540:0x037a, B:542:0x0381, B:544:0x0385, B:545:0x038b, B:547:0x038f, B:548:0x0395, B:550:0x0399, B:552:0x039f, B:554:0x03a5, B:556:0x03ae, B:559:0x03b5, B:560:0x03b8, B:562:0x03bc, B:563:0x03c6, B:565:0x03df, B:564:0x03d2, B:566:0x03e2, B:569:0x0409, B:572:0x0417, B:603:0x0583, B:605:0x058a, B:606:0x0590, B:608:0x059e, B:609:0x05a4, B:611:0x05b2, B:612:0x05b8, B:614:0x05c4, B:616:0x05da, B:618:0x05e2, B:619:0x05e4, B:621:0x05eb, B:622:0x05f1, B:624:0x05f5, B:625:0x05fb, B:627:0x05ff, B:628:0x0607, B:629:0x060f, B:631:0x0613, B:633:0x062e, B:636:0x0654, B:635:0x0635, B:637:0x0657, B:639:0x0667, B:640:0x066d, B:642:0x0685, B:643:0x068b, B:645:0x068f, B:646:0x06b6, B:649:0x06c0, B:651:0x06da, B:652:0x06ec, B:669:0x07cc, B:671:0x07d3, B:674:0x07e6, B:676:0x07ed, B:680:0x07fe, B:682:0x080c, B:683:0x0812, B:685:0x0816, B:686:0x0820, B:688:0x0828, B:689:0x082e, B:691:0x0836, B:692:0x083c, B:694:0x0872, B:695:0x0878, B:697:0x0880, B:698:0x0886, B:700:0x088e, B:701:0x0894, B:702:0x089f, B:704:0x08a5, B:705:0x08c5, B:707:0x08d2, B:711:0x08da, B:713:0x08ee, B:714:0x08f4, B:716:0x095b, B:719:0x0962, B:724:0x0980, B:728:0x0988, B:730:0x098f, B:732:0x09fd, B:735:0x0a07, B:737:0x0a15, B:738:0x0a27, B:746:0x0a55, B:748:0x0a5c, B:751:0x0a6d, B:753:0x0aab, B:756:0x0abf, B:762:0x0af5, B:825:0x0d0e, B:829:0x0d26, B:757:0x0ac2, B:759:0x0ae2, B:763:0x0b02, B:765:0x0b0a, B:766:0x0b1f, B:767:0x0b22, B:778:0x0bbb, B:794:0x0c32, B:795:0x0c3c, B:801:0x0c63, B:802:0x0c64, B:804:0x0c76, B:807:0x0c86, B:808:0x0c90, B:810:0x0cb8, B:811:0x0cbd, B:823:0x0d09, B:750:0x0a64, B:741:0x0a38, B:742:0x0a3d, B:745:0x0a51, B:744:0x0a44, B:828:0x0d1f, B:729:0x098c, B:827:0x0d17, B:720:0x0966, B:722:0x0977, B:723:0x097d, B:715:0x0958, B:706:0x08cf, B:675:0x07ea, B:670:0x07d0, B:653:0x06f0, B:656:0x0701, B:659:0x073d, B:665:0x07ad, B:660:0x0741, B:664:0x0762, B:663:0x075e, B:666:0x07b1, B:602:0x0553, B:575:0x044b, B:576:0x0464, B:578:0x046e, B:579:0x0478, B:581:0x047c, B:582:0x0486, B:584:0x048a, B:587:0x049d, B:588:0x04ad, B:591:0x04ec, B:592:0x0518, B:594:0x0524, B:596:0x053a, B:597:0x053c, B:599:0x0549, B:600:0x054c, B:524:0x0304, B:513:0x0264, B:515:0x0282, B:516:0x028e, B:518:0x029c, B:519:0x02ac, B:500:0x0199, B:494:0x0169, B:496:0x0177, B:452:0x0058, B:453:0x006b, B:455:0x0071, B:456:0x007d, B:457:0x0090, B:459:0x0096, B:461:0x00a6, B:463:0x00b3, B:464:0x00b5, B:466:0x00b9, B:468:0x00bd, B:469:0x00bf, B:470:0x00c4, B:471:0x00c8, B:473:0x00d8, B:474:0x00e4, B:476:0x00ed, B:478:0x00f5), top: B:843:0x0043, inners: #1, #3, #4, #6, #7, #8, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0096 A[Catch: all -> 0x0d27, TryCatch #5 {all -> 0x0d27, blocks: (B:449:0x0043, B:451:0x0056, B:479:0x010d, B:481:0x0130, B:482:0x0138, B:484:0x013c, B:485:0x0142, B:487:0x0146, B:488:0x014c, B:491:0x0153, B:495:0x016d, B:497:0x017a, B:501:0x01a1, B:503:0x01d2, B:505:0x01d8, B:507:0x01e6, B:509:0x01fa, B:510:0x01fe, B:520:0x02be, B:523:0x0300, B:525:0x0307, B:527:0x030b, B:528:0x0315, B:530:0x0341, B:531:0x0347, B:533:0x034b, B:541:0x037e, B:536:0x035b, B:537:0x0366, B:539:0x036c, B:540:0x037a, B:542:0x0381, B:544:0x0385, B:545:0x038b, B:547:0x038f, B:548:0x0395, B:550:0x0399, B:552:0x039f, B:554:0x03a5, B:556:0x03ae, B:559:0x03b5, B:560:0x03b8, B:562:0x03bc, B:563:0x03c6, B:565:0x03df, B:564:0x03d2, B:566:0x03e2, B:569:0x0409, B:572:0x0417, B:603:0x0583, B:605:0x058a, B:606:0x0590, B:608:0x059e, B:609:0x05a4, B:611:0x05b2, B:612:0x05b8, B:614:0x05c4, B:616:0x05da, B:618:0x05e2, B:619:0x05e4, B:621:0x05eb, B:622:0x05f1, B:624:0x05f5, B:625:0x05fb, B:627:0x05ff, B:628:0x0607, B:629:0x060f, B:631:0x0613, B:633:0x062e, B:636:0x0654, B:635:0x0635, B:637:0x0657, B:639:0x0667, B:640:0x066d, B:642:0x0685, B:643:0x068b, B:645:0x068f, B:646:0x06b6, B:649:0x06c0, B:651:0x06da, B:652:0x06ec, B:669:0x07cc, B:671:0x07d3, B:674:0x07e6, B:676:0x07ed, B:680:0x07fe, B:682:0x080c, B:683:0x0812, B:685:0x0816, B:686:0x0820, B:688:0x0828, B:689:0x082e, B:691:0x0836, B:692:0x083c, B:694:0x0872, B:695:0x0878, B:697:0x0880, B:698:0x0886, B:700:0x088e, B:701:0x0894, B:702:0x089f, B:704:0x08a5, B:705:0x08c5, B:707:0x08d2, B:711:0x08da, B:713:0x08ee, B:714:0x08f4, B:716:0x095b, B:719:0x0962, B:724:0x0980, B:728:0x0988, B:730:0x098f, B:732:0x09fd, B:735:0x0a07, B:737:0x0a15, B:738:0x0a27, B:746:0x0a55, B:748:0x0a5c, B:751:0x0a6d, B:753:0x0aab, B:756:0x0abf, B:762:0x0af5, B:825:0x0d0e, B:829:0x0d26, B:757:0x0ac2, B:759:0x0ae2, B:763:0x0b02, B:765:0x0b0a, B:766:0x0b1f, B:767:0x0b22, B:778:0x0bbb, B:794:0x0c32, B:795:0x0c3c, B:801:0x0c63, B:802:0x0c64, B:804:0x0c76, B:807:0x0c86, B:808:0x0c90, B:810:0x0cb8, B:811:0x0cbd, B:823:0x0d09, B:750:0x0a64, B:741:0x0a38, B:742:0x0a3d, B:745:0x0a51, B:744:0x0a44, B:828:0x0d1f, B:729:0x098c, B:827:0x0d17, B:720:0x0966, B:722:0x0977, B:723:0x097d, B:715:0x0958, B:706:0x08cf, B:675:0x07ea, B:670:0x07d0, B:653:0x06f0, B:656:0x0701, B:659:0x073d, B:665:0x07ad, B:660:0x0741, B:664:0x0762, B:663:0x075e, B:666:0x07b1, B:602:0x0553, B:575:0x044b, B:576:0x0464, B:578:0x046e, B:579:0x0478, B:581:0x047c, B:582:0x0486, B:584:0x048a, B:587:0x049d, B:588:0x04ad, B:591:0x04ec, B:592:0x0518, B:594:0x0524, B:596:0x053a, B:597:0x053c, B:599:0x0549, B:600:0x054c, B:524:0x0304, B:513:0x0264, B:515:0x0282, B:516:0x028e, B:518:0x029c, B:519:0x02ac, B:500:0x0199, B:494:0x0169, B:496:0x0177, B:452:0x0058, B:453:0x006b, B:455:0x0071, B:456:0x007d, B:457:0x0090, B:459:0x0096, B:461:0x00a6, B:463:0x00b3, B:464:0x00b5, B:466:0x00b9, B:468:0x00bd, B:469:0x00bf, B:470:0x00c4, B:471:0x00c8, B:473:0x00d8, B:474:0x00e4, B:476:0x00ed, B:478:0x00f5), top: B:843:0x0043, inners: #1, #3, #4, #6, #7, #8, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:473:0x00d8 A[Catch: all -> 0x0d27, TryCatch #5 {all -> 0x0d27, blocks: (B:449:0x0043, B:451:0x0056, B:479:0x010d, B:481:0x0130, B:482:0x0138, B:484:0x013c, B:485:0x0142, B:487:0x0146, B:488:0x014c, B:491:0x0153, B:495:0x016d, B:497:0x017a, B:501:0x01a1, B:503:0x01d2, B:505:0x01d8, B:507:0x01e6, B:509:0x01fa, B:510:0x01fe, B:520:0x02be, B:523:0x0300, B:525:0x0307, B:527:0x030b, B:528:0x0315, B:530:0x0341, B:531:0x0347, B:533:0x034b, B:541:0x037e, B:536:0x035b, B:537:0x0366, B:539:0x036c, B:540:0x037a, B:542:0x0381, B:544:0x0385, B:545:0x038b, B:547:0x038f, B:548:0x0395, B:550:0x0399, B:552:0x039f, B:554:0x03a5, B:556:0x03ae, B:559:0x03b5, B:560:0x03b8, B:562:0x03bc, B:563:0x03c6, B:565:0x03df, B:564:0x03d2, B:566:0x03e2, B:569:0x0409, B:572:0x0417, B:603:0x0583, B:605:0x058a, B:606:0x0590, B:608:0x059e, B:609:0x05a4, B:611:0x05b2, B:612:0x05b8, B:614:0x05c4, B:616:0x05da, B:618:0x05e2, B:619:0x05e4, B:621:0x05eb, B:622:0x05f1, B:624:0x05f5, B:625:0x05fb, B:627:0x05ff, B:628:0x0607, B:629:0x060f, B:631:0x0613, B:633:0x062e, B:636:0x0654, B:635:0x0635, B:637:0x0657, B:639:0x0667, B:640:0x066d, B:642:0x0685, B:643:0x068b, B:645:0x068f, B:646:0x06b6, B:649:0x06c0, B:651:0x06da, B:652:0x06ec, B:669:0x07cc, B:671:0x07d3, B:674:0x07e6, B:676:0x07ed, B:680:0x07fe, B:682:0x080c, B:683:0x0812, B:685:0x0816, B:686:0x0820, B:688:0x0828, B:689:0x082e, B:691:0x0836, B:692:0x083c, B:694:0x0872, B:695:0x0878, B:697:0x0880, B:698:0x0886, B:700:0x088e, B:701:0x0894, B:702:0x089f, B:704:0x08a5, B:705:0x08c5, B:707:0x08d2, B:711:0x08da, B:713:0x08ee, B:714:0x08f4, B:716:0x095b, B:719:0x0962, B:724:0x0980, B:728:0x0988, B:730:0x098f, B:732:0x09fd, B:735:0x0a07, B:737:0x0a15, B:738:0x0a27, B:746:0x0a55, B:748:0x0a5c, B:751:0x0a6d, B:753:0x0aab, B:756:0x0abf, B:762:0x0af5, B:825:0x0d0e, B:829:0x0d26, B:757:0x0ac2, B:759:0x0ae2, B:763:0x0b02, B:765:0x0b0a, B:766:0x0b1f, B:767:0x0b22, B:778:0x0bbb, B:794:0x0c32, B:795:0x0c3c, B:801:0x0c63, B:802:0x0c64, B:804:0x0c76, B:807:0x0c86, B:808:0x0c90, B:810:0x0cb8, B:811:0x0cbd, B:823:0x0d09, B:750:0x0a64, B:741:0x0a38, B:742:0x0a3d, B:745:0x0a51, B:744:0x0a44, B:828:0x0d1f, B:729:0x098c, B:827:0x0d17, B:720:0x0966, B:722:0x0977, B:723:0x097d, B:715:0x0958, B:706:0x08cf, B:675:0x07ea, B:670:0x07d0, B:653:0x06f0, B:656:0x0701, B:659:0x073d, B:665:0x07ad, B:660:0x0741, B:664:0x0762, B:663:0x075e, B:666:0x07b1, B:602:0x0553, B:575:0x044b, B:576:0x0464, B:578:0x046e, B:579:0x0478, B:581:0x047c, B:582:0x0486, B:584:0x048a, B:587:0x049d, B:588:0x04ad, B:591:0x04ec, B:592:0x0518, B:594:0x0524, B:596:0x053a, B:597:0x053c, B:599:0x0549, B:600:0x054c, B:524:0x0304, B:513:0x0264, B:515:0x0282, B:516:0x028e, B:518:0x029c, B:519:0x02ac, B:500:0x0199, B:494:0x0169, B:496:0x0177, B:452:0x0058, B:453:0x006b, B:455:0x0071, B:456:0x007d, B:457:0x0090, B:459:0x0096, B:461:0x00a6, B:463:0x00b3, B:464:0x00b5, B:466:0x00b9, B:468:0x00bd, B:469:0x00bf, B:470:0x00c4, B:471:0x00c8, B:473:0x00d8, B:474:0x00e4, B:476:0x00ed, B:478:0x00f5), top: B:843:0x0043, inners: #1, #3, #4, #6, #7, #8, #10, #11 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ThreadSummary A0L(ThreadSummary threadSummary, ThreadSummary threadSummary2, long j) throws Throwable {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        int i;
        C3M3 c3m3;
        String strA0T;
        String string10;
        String string11;
        C4GG it;
        C4GG it2;
        MessageDraft messageDraft;
        ThreadSummary threadSummary3 = threadSummary;
        ThreadSummary threadSummary4 = threadSummary2;
        if (threadSummary3.A0c == EnumC28011By.A0Q) {
            this.A0E.get();
            ThreadKey threadKey = threadSummary3.A0i;
            if (threadKey == null || !threadKey.A1Q()) {
                C0NH c0nhA0I = C18N.A0I(this.A09);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Montage thread ");
                sbA0k.append(threadKey);
                c0nhA0I.DBR("updateThreadsTable_montage_wrong_key", AnonymousClass001.A0e(" has a wrong thread key.", sbA0k));
            }
        }
        C02M.A05("DbInsertThreadsHandler.updateThreadsTable", 489354873);
        if (threadSummary2 == null) {
            try {
                FetchThreadResult fetchThreadResultA0G = A00(this.A03).A0G(threadSummary3.A0i, 0);
                if (fetchThreadResultA0G.A02.A08) {
                    threadSummary4 = fetchThreadResultA0G.A05;
                    ImmutableList immutableList = threadSummary4.A1B;
                    HashMap map = new HashMap(AnonymousClass272.A00(immutableList.size()));
                    it = immutableList.iterator();
                    while (it.hasNext()) {
                        ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
                        map.put(C2NN.A00(threadParticipantA0j), threadParticipantA0j);
                    }
                    C2MQ c2mq = new C2MQ(threadSummary3);
                    ImmutableList immutableList2 = threadSummary3.A1B;
                    ArrayList arrayListA01 = AbstractC29301Ir.A01(immutableList2.size());
                    it2 = immutableList2.iterator();
                    while (it2.hasNext()) {
                        ThreadParticipant threadParticipantA0j2 = AbstractC93734aB.A0j(it2);
                        ThreadParticipant threadParticipant = (ThreadParticipant) map.get(C2NN.A00(threadParticipantA0j2));
                        if (threadParticipant != null) {
                            C2ME c2me = new C2ME(threadParticipantA0j2);
                            long j2 = threadParticipantA0j2.A02;
                            long j3 = threadParticipant.A02;
                            if (j2 < j3) {
                                c2me.A02 = j3;
                            }
                            String str = threadParticipant.A0B;
                            if (str != null && threadParticipantA0j2.A0B == null) {
                                c2me.A0B = str;
                            }
                            threadParticipantA0j2 = new ThreadParticipant(c2me);
                        }
                        arrayListA01.add(threadParticipantA0j2);
                    }
                    c2mq.A0D(ImmutableList.copyOf((Collection) arrayListA01));
                    threadSummary3 = new ThreadSummary(c2mq);
                    messageDraft = threadSummary4.A0d;
                    if (messageDraft != null) {
                        C2MQ c2mq2 = new C2MQ(threadSummary3);
                        c2mq2.A0d = messageDraft;
                        threadSummary3 = new ThreadSummary(c2mq2);
                    }
                    if (C18P.A1Q(98331) && threadSummary3.A0L == -1) {
                        C2MQ c2mq3 = new C2MQ(threadSummary3);
                        c2mq3.A0L = ((C32972FgO) this.A0C.get()).A00();
                        threadSummary3 = new ThreadSummary(c2mq3);
                    }
                }
            } catch (Throwable th) {
                C02M.A00(-90978175);
                throw th;
            }
        } else {
            ImmutableList immutableList3 = threadSummary4.A1B;
            HashMap map2 = new HashMap(AnonymousClass272.A00(immutableList3.size()));
            it = immutableList3.iterator();
            while (it.hasNext()) {
            }
            C2MQ c2mq4 = new C2MQ(threadSummary3);
            ImmutableList immutableList22 = threadSummary3.A1B;
            ArrayList arrayListA012 = AbstractC29301Ir.A01(immutableList22.size());
            it2 = immutableList22.iterator();
            while (it2.hasNext()) {
            }
            c2mq4.A0D(ImmutableList.copyOf((Collection) arrayListA012));
            threadSummary3 = new ThreadSummary(c2mq4);
            messageDraft = threadSummary4.A0d;
            if (messageDraft != null) {
            }
            if (C18P.A1Q(98331)) {
                C2MQ c2mq32 = new C2MQ(threadSummary3);
                c2mq32.A0L = ((C32972FgO) this.A0C.get()).A00();
                threadSummary3 = new ThreadSummary(c2mq32);
            }
        }
        ThreadKey threadKey2 = threadSummary3.A0i;
        threadKey2.A0z();
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        contentValuesA0A.put("thread_key", threadKey2.A0z());
        AbstractC93744aC.A15(contentValuesA0A, "sequence_id", threadSummary3.A0L);
        if (C2P5.A09(threadSummary3)) {
            contentValuesA0A.put("name", threadSummary3.A1s);
        }
        String str2 = threadSummary3.A1v;
        if (str2 != null) {
            contentValuesA0A.put("pic_hash", str2);
        }
        Uri uri = threadSummary3.A0S;
        if (uri != null) {
            AbstractC93744aC.A14(contentValuesA0A, uri, "pic");
        }
        ThreadMediaPreview threadMediaPreview = threadSummary3.A0w;
        if (threadMediaPreview != null) {
            C2L6 c2l6A0v = AbstractC93734aB.A0v();
            c2l6A0v.A0r("type", threadMediaPreview.A01.toString());
            Uri uri2 = threadMediaPreview.A00;
            c2l6A0v.A0r("thumbnail_uri", uri2 == null ? null : uri2.toString());
            AbstractC93744aC.A14(contentValuesA0A, c2l6A0v, "media_preview");
        } else {
            contentValuesA0A.putNull("media_preview");
        }
        contentValuesA0A.put("senders", this.A0i.A03(threadSummary3.A1G));
        contentValuesA0A.put("snippet", threadSummary3.A21);
        ParticipantInfo participantInfo = threadSummary3.A0e;
        contentValuesA0A.put("snippet_sender", participantInfo == null ? null : C100664n4.A01(participantInfo).toString());
        contentValuesA0A.put("admin_snippet", threadSummary3.A1i);
        AbstractC93744aC.A15(contentValuesA0A, "timestamp_ms", threadSummary3.A0N);
        AbstractC93744aC.A15(contentValuesA0A, "last_read_timestamp_ms", threadSummary3.A0C);
        AbstractC93744aC.A15(contentValuesA0A, "last_message_timestamp_ms", threadSummary3.A0A);
        this.A0Q.get();
        ImmutableList immutableListAvU = threadSummary3.AvU();
        if (immutableListAvU == null || immutableListAvU.isEmpty()) {
            string = null;
        } else {
            C77173i9 c77173i9 = new C77173i9(C38941mF.A00);
            int size = immutableListAvU.size();
            for (int i2 = 0; i2 < size; i2++) {
                c77173i9.A0i(Long.toString(AbstractC93734aB.A08(immutableListAvU.get(i2))));
            }
            string = c77173i9.toString();
        }
        contentValuesA0A.put("last_missed_call_participant_ids", string);
        AbstractC93744aC.A15(contentValuesA0A, "last_snippet_update_timestamp_ms", threadSummary3.A0D);
        AbstractC93744aC.A15(contentValuesA0A, "job_application_time", threadSummary3.A08);
        AbstractC93744aC.A15(contentValuesA0A, "approx_total_message_count", threadSummary3.A05);
        AbstractC93744aC.A15(contentValuesA0A, "unread_message_count", threadSummary3.A0O);
        AbstractC93744aC.A15(contentValuesA0A, "last_fetch_time_ms", j);
        C18N.A1B(contentValuesA0A, "missed_call_status", threadSummary3.B0f().value);
        AbstractC93744aC.A16(contentValuesA0A, "can_reply_to", threadSummary3.A29);
        AbstractC93744aC.A14(contentValuesA0A, threadSummary3.Adv(), "cannot_reply_reason");
        AbstractC93744aC.A16(contentValuesA0A, "is_subscribed", threadSummary3.A2W);
        contentValuesA0A.put("folder", threadSummary3.A0c.dbName);
        C100774nG c100774nG = this.A0d;
        MessageDraft messageDraft2 = threadSummary3.A0d;
        if (messageDraft2 == null) {
            string2 = null;
        } else {
            C38941mF c38941mF = C38941mF.A00;
            C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w.A0r("text", messageDraft2.A03);
            c2l6A0w.A0n("cursorPosition", messageDraft2.A00);
            List list = messageDraft2.A04;
            if (!list.isEmpty()) {
                c2l6A0w.A0r("attachmentData", c100774nG.A01.A03(list));
            }
            C77173i9 c77173i92 = new C77173i9(c38941mF);
            ImmutableList immutableList4 = messageDraft2.A01;
            int size2 = immutableList4.size();
            for (int i3 = 0; i3 < size2; i3++) {
                c77173i92.A0h(((ProfileRange) immutableList4.get(i3)).A02());
            }
            c2l6A0w.A0i(c77173i92, "profile_ranges");
            c2l6A0w.A0k(messageDraft2.A02, "draft_timestamp_ms");
            string2 = c2l6A0w.toString();
        }
        contentValuesA0A.put("draft", string2);
        long jA00 = threadSummary3.B2U().A00();
        AbstractC93744aC.A15(contentValuesA0A, "mute_until", jA00);
        long jA002 = threadSummary3.AdG().A00();
        AbstractC93744aC.A15(contentValuesA0A, "mute_calls_until", jA002);
        ThreadCustomization threadCustomizationBIp = threadSummary3.BIp();
        contentValuesA0A.put("custom_like_emoji", threadCustomizationBIp.A02);
        contentValuesA0A.put("custom_like_avatar_sticker_ikid", threadCustomizationBIp.A01);
        String strA01 = threadCustomizationBIp.A00.A01();
        if (strA01 == null) {
            contentValuesA0A.putNull("custom_nicknames");
        } else {
            contentValuesA0A.put("custom_nicknames", strA01);
        }
        ThreadKey threadKey3 = threadSummary3.A0g;
        if (threadKey3 != null) {
            contentValuesA0A.put("parent_thread_key", threadKey3.A0z());
        }
        CompositeThreadThemeInfo compositeThreadThemeInfoAfc = threadSummary3.Afc();
        ThreadThemeInfo threadThemeInfoA00 = compositeThreadThemeInfoAfc.A00();
        AbstractC93744aC.A15(contentValuesA0A, "theme_id", threadThemeInfoA00.A0T);
        AbstractC93744aC.A16(contentValuesA0A, "initial_fetch_complete", threadSummary3.A2O);
        AbstractC93744aC.A15(contentValuesA0A, "outgoing_message_lifetime", threadSummary3.A0F);
        GroupThreadData groupThreadDataAqk = threadSummary3.Aqk();
        JoinableInfo joinableInfo = groupThreadDataAqk.A06;
        Uri uri3 = joinableInfo.A00;
        if (uri3 != null) {
            AbstractC93744aC.A14(contentValuesA0A, uri3, "invite_uri");
        }
        ImmutableSet immutableSet = threadSummary3.A1K;
        if (immutableSet != null) {
            this.A0N.get();
            if (immutableSet.isEmpty()) {
                string11 = null;
            } else {
                C77173i9 c77173i93 = new C77173i9(C38941mF.A00);
                C4GG it3 = immutableSet.iterator();
                while (it3.hasNext()) {
                    c77173i93.A0i(((EnumC22728AqY) it3.next()).name());
                }
                string11 = c77173i93.toString();
            }
            contentValuesA0A.put("community_chat_flags", string11);
        }
        Integer num = threadSummary3.A1N;
        if (num != null) {
            contentValuesA0A.put("community_chat_direct_invite_permission", num);
        }
        Integer num2 = threadSummary3.A1T;
        if (num2 != null) {
            contentValuesA0A.put("thread_takedown_state", num2);
        }
        Uri uri4 = joinableInfo.A01;
        if (uri4 != null && (string10 = uri4.toString()) != null && string10.length() != 0) {
            String string12 = uri4.toString();
            if (string12 == null || string12.length() == 0) {
                uri4 = null;
            }
            AbstractC93744aC.A14(contentValuesA0A, uri4, "personal_group_invite_link");
        }
        GamesPushNotificationSettings gamesPushNotificationSettings = threadSummary3.A0a;
        if (gamesPushNotificationSettings != null) {
            C100904nT c100904nT = this.A0p;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ((C37991kY) C273418w.A0D(c100904nT.A01)).A0Y(byteArrayOutputStream, gamesPushNotificationSettings);
            } catch (IOException unused) {
                C273418w.A06(c100904nT.A00).DBI("GamesPushNotificationSettingSerializer", "Failed to serialize object");
            }
            AbstractC93744aC.A14(contentValuesA0A, byteArrayOutputStream, "games_push_notification_settings");
        }
        contentValuesA0A.put("last_message_admin_text_type", threadSummary3.AvS());
        contentValuesA0A.put("last_message_id_if_sponsored", threadSummary3.A1q);
        contentValuesA0A.put("group_chat_rank", Float.valueOf(threadSummary3.A00));
        MarketplaceThreadData marketplaceThreadData = threadSummary3.A0l;
        if (marketplaceThreadData == null) {
            string4 = "";
        } else {
            C38941mF c38941mF2 = C38941mF.A00;
            C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF2);
            MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData.A00;
            if (marketplaceThreadUserData != null) {
                c2l6A0w2.A0r("buyer", C100784nH.A01(marketplaceThreadUserData));
            }
            MarketplaceThreadUserData marketplaceThreadUserData2 = marketplaceThreadData.A01;
            if (marketplaceThreadUserData2 != null) {
                c2l6A0w2.A0r("seller", C100784nH.A01(marketplaceThreadUserData2));
            }
            ProfileSellingInvoice profileSellingInvoice = marketplaceThreadData.A02;
            if (profileSellingInvoice != null) {
                C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF2);
                c2l6A0w3.A0r("id", profileSellingInvoice.A00);
                String str3 = profileSellingInvoice.A01;
                c2l6A0w3.A0r("invoice_status", str3 != null ? str3 : "");
                c2l6A0w2.A0r("attached_invoice", c2l6A0w3.toString());
            }
            c2l6A0w2.A0r("for_sale_item_id", marketplaceThreadData.A05);
            c2l6A0w2.A0s("is_from_marketplace", marketplaceThreadData.A08);
            c2l6A0w2.A0r("conversation_id", marketplaceThreadData.A04);
            c2l6A0w2.A0s("is_seller_profile", marketplaceThreadData.A0B);
            c2l6A0w2.A0s("is_seller_page", marketplaceThreadData.A0A);
            c2l6A0w2.A0s("can_report", marketplaceThreadData.A06);
            c2l6A0w2.A0s("is_mark_as_paid_enabled", marketplaceThreadData.A09);
            ImmutableList immutableList5 = marketplaceThreadData.A03;
            if (immutableList5 == null) {
                string3 = "[]";
            } else {
                C77173i9 c77173i94 = new C77173i9(c38941mF2);
                int size3 = immutableList5.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    MarketplaceThreadLabel marketplaceThreadLabel = (MarketplaceThreadLabel) immutableList5.get(i4);
                    C2L6 c2l6A0w4 = AbstractC93734aB.A0w(c38941mF2);
                    c2l6A0w4.A0r("label_string", marketplaceThreadLabel.A00);
                    c2l6A0w4.A0r("label_type", marketplaceThreadLabel.A01 != null ? marketplaceThreadLabel.A01 : "");
                    c77173i94.A0h(c2l6A0w4);
                }
                string3 = c77173i94.toString();
            }
            c2l6A0w2.A0r("seller_added_labels", string3);
            c2l6A0w2.A0s("should_enable_p2p_for_thread", marketplaceThreadData.A0E);
            c2l6A0w2.A0s("is_thread_rtc_eligible", marketplaceThreadData.A0D);
            c2l6A0w2.A0s("is_seller_rtc_eligible", marketplaceThreadData.A0C);
            c2l6A0w2.A0s("is_buyer_rtc_eligible", marketplaceThreadData.A07);
            string4 = c2l6A0w2.toString();
        }
        contentValuesA0A.put("marketplace_data", string4);
        NewFriendBumpThreadData newFriendBumpThreadData = threadSummary3.A0n;
        if (newFriendBumpThreadData == null) {
            string5 = "";
        } else {
            C2L6 c2l6A0v2 = AbstractC93734aB.A0v();
            c2l6A0v2.A0o("expiration_timestamp", newFriendBumpThreadData.A00);
            c2l6A0v2.A0s("has_seen", newFriendBumpThreadData.A01);
            string5 = c2l6A0v2.toString();
        }
        contentValuesA0A.put("new_friend_bump_data", string5);
        AbstractC93744aC.A16(contentValuesA0A, "is_joinable", joinableInfo.A06);
        GroupApprovalInfo groupApprovalInfo = joinableInfo.A02;
        AbstractC93744aC.A16(contentValuesA0A, "requires_approval", groupApprovalInfo.A02);
        AbstractC93744aC.A16(contentValuesA0A, "approval_toggleable", groupApprovalInfo.A01);
        AbstractC93744aC.A16(contentValuesA0A, "video_room_mode", groupThreadDataAqk.A0G);
        ThreadRtcCallInfoData threadRtcCallInfoDataBJ5 = threadSummary3.BJ5();
        if (threadRtcCallInfoDataBJ5 == null) {
            string6 = null;
        } else {
            C2L6 c2l6A0v3 = AbstractC93734aB.A0v();
            c2l6A0v3.A0r("call_state", threadRtcCallInfoDataBJ5.A01);
            c2l6A0v3.A0r("server_info", threadRtcCallInfoDataBJ5.A03);
            c2l6A0v3.A0r("initiator_id", threadRtcCallInfoDataBJ5.A02);
            c2l6A0v3.A0s("will_expand_to_new_thread", threadRtcCallInfoDataBJ5.A04);
            c2l6A0v3.A0k(threadRtcCallInfoDataBJ5.A00, "last_update_timestamp");
            string6 = c2l6A0v3.toString();
        }
        contentValuesA0A.put("rtc_call_info", string6);
        String str4 = threadSummary3.A1o;
        if (str4 != null) {
            contentValuesA0A.put("last_message_commerce_message_type", str4);
        }
        AbstractC93754aD.A12(contentValuesA0A, threadSummary3.Bbu(), "is_thread_queue_enabled");
        String str5 = groupThreadDataAqk.A0A;
        if (str5 != null) {
            contentValuesA0A.put("group_description", str5);
        }
        C18N.A1B(contentValuesA0A, "room_privacy_mode", joinableInfo.A03.dbValue);
        String str6 = threadSummary3.A25;
        if (str6 != null) {
            contentValuesA0A.put("unsendability_status", str6);
        }
        contentValuesA0A.put("last_message_id", threadSummary3.A1p);
        GroupThreadAssociatedObject groupThreadAssociatedObject = groupThreadDataAqk.A04;
        if (groupThreadAssociatedObject != null) {
            String str7 = groupThreadAssociatedObject.A02;
            contentValuesA0A.put("thread_associated_object_type", str7);
            AbstractC93744aC.A15(contentValuesA0A, "room_associated_fb_group_id", groupThreadAssociatedObject.A01);
            if (groupThreadDataAqk.A01()) {
                GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup = AbstractC30393ELc.A00(str7) == EnumC30397ELg.A03 ? groupThreadAssociatedObject.A00 : null;
                Preconditions.checkNotNull(groupThreadAssociatedFbGroup);
                String str8 = groupThreadAssociatedFbGroup.A04;
                if (str8 != null) {
                    contentValuesA0A.put("room_associated_fb_group_name", str8);
                }
                String str9 = groupThreadAssociatedFbGroup.A05;
                if (str9 != null) {
                    contentValuesA0A.put("room_associated_photo_uri", str9);
                }
                EnumC30398ELh enumC30398ELh = groupThreadAssociatedFbGroup.A00;
                if (enumC30398ELh != null) {
                    contentValuesA0A.put("group_associated_fb_group_visibility", enumC30398ELh.dbValue);
                }
                AbstractC93744aC.A16(contentValuesA0A, "has_work_multi_company_associated_group", groupThreadAssociatedFbGroup.A06);
            }
        }
        WorkSyncGroupModelData workSyncGroupModelData = groupThreadDataAqk.A08;
        if (workSyncGroupModelData != null) {
            AbstractC93744aC.A15(contentValuesA0A, "synced_fb_group_id", workSyncGroupModelData.A02);
            C7YQ c7yq = (C7YQ) this.A0Z.get();
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                c7yq.A00.A0Y(byteArrayOutputStream2, workSyncGroupModelData);
            } catch (IOException e) {
                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c7yq.A01)).ACl("work_sync_group", 12457726);
                interfaceC09250JqACl.CxF(e);
                interfaceC09250JqACl.A8c("Error description", "Failed to serialize object");
                interfaceC09250JqACl.report();
            }
            AbstractC93744aC.A14(contentValuesA0A, byteArrayOutputStream2, "work_sync_group_data");
        }
        AbstractC93744aC.A15(contentValuesA0A, "room_creation_time", groupThreadDataAqk.A01);
        String str10 = groupThreadDataAqk.A0B;
        if (!Platform.stringIsNullOrEmpty(str10)) {
            contentValuesA0A.put("group_thread_category", str10);
        }
        AbstractC93744aC.A16(contentValuesA0A, "are_admins_supported", groupThreadDataAqk.A0D);
        contentValuesA0A.put("group_thread_add_mode", joinableInfo.A04);
        long j4 = groupThreadDataAqk.A02;
        if (j4 != 0) {
            AbstractC93744aC.A15(contentValuesA0A, "group_thread_offline_threading_id", j4);
        }
        SyncedGroupData syncedGroupData = groupThreadDataAqk.A07;
        if (syncedGroupData != null) {
            ContentValues contentValuesA0A2 = AbstractC93734aB.A0A();
            contentValuesA0A2.put("synced_fb_group_id", Long.valueOf(syncedGroupData.A00));
            contentValuesA0A2.put("synced_fb_group_status", syncedGroupData.A01);
            contentValuesA0A2.put("synced_fb_group_is_work_multi_company_group", Boolean.valueOf(syncedGroupData.A02));
            contentValuesA0A.putAll(contentValuesA0A2);
        }
        ThreadBookingRequests threadBookingRequests = threadSummary3.A0t;
        if (threadBookingRequests == null) {
            string7 = "{}";
        } else {
            C38941mF c38941mF3 = C38941mF.A00;
            C2L6 c2l6A0w5 = AbstractC93734aB.A0w(c38941mF3);
            ImmutableList immutableList6 = ThreadBookingRequests.A04;
            int size4 = immutableList6.size();
            for (int i5 = 0; i5 < size4; i5++) {
                EnumC40011Iya enumC40011Iya = (EnumC40011Iya) immutableList6.get(i5);
                String string13 = enumC40011Iya.toString();
                Locale locale = Locale.US;
                c2l6A0w5.A0j((Integer) threadBookingRequests.A00.get(enumC40011Iya), AbstractC10760Rg.A0Z(string13.toLowerCase(locale), "_booking_request_count"));
                String strA0Z = AbstractC10760Rg.A0Z(string13.toLowerCase(locale), "_booking_request_detail");
                BookingRequestDetail bookingRequestDetail = (BookingRequestDetail) threadBookingRequests.A01.get(enumC40011Iya);
                if (bookingRequestDetail == null) {
                    string8 = "{}";
                } else {
                    C2L6 c2l6A0w6 = AbstractC93734aB.A0w(c38941mF3);
                    c2l6A0w6.A0r(TraceFieldType.RequestID, bookingRequestDetail.A07);
                    c2l6A0w6.A0r(AnonymousClass000.A00(80), bookingRequestDetail.A08);
                    EnumC40011Iya enumC40011Iya2 = bookingRequestDetail.A01;
                    c2l6A0w6.A0r("booking_status", enumC40011Iya2 == null ? null : enumC40011Iya2.toString());
                    c2l6A0w6.A0r("localized_booking_status", bookingRequestDetail.A02);
                    c2l6A0w6.A0o("start_time_sec", bookingRequestDetail.A00);
                    c2l6A0w6.A0r("page_name", bookingRequestDetail.A05);
                    c2l6A0w6.A0r("page_id", bookingRequestDetail.A04);
                    c2l6A0w6.A0r("localized_price", bookingRequestDetail.A03);
                    c2l6A0w6.A0r("profile_pic_url", bookingRequestDetail.A06);
                    c2l6A0w6.A0r("user_id", bookingRequestDetail.A09);
                    c2l6A0w6.A0r("user_name", bookingRequestDetail.A0A);
                    string8 = c2l6A0w6.toString();
                }
                c2l6A0w5.A0r(strA0Z, string8);
            }
            c2l6A0w5.A0r("page_id", threadBookingRequests.A02);
            c2l6A0w5.A0r("page_name", threadBookingRequests.A03);
            string7 = c2l6A0w5.toString();
        }
        contentValuesA0A.put("booking_requests", string7);
        AbstractC93744aC.A15(contentValuesA0A, "last_call_ms", threadSummary3.A09);
        AbstractC93744aC.A16(contentValuesA0A, "is_discoverable", joinableInfo.A05);
        CallToAction callToAction = threadSummary3.A0X;
        if (callToAction != null) {
            contentValuesA0A.put("last_sponsored_message_call_to_action", AbstractC34427GQy.A03(AbstractC29301Ir.A03(callToAction)));
        }
        ThreadKey threadKey4 = threadSummary3.A0f;
        if (threadKey4 == null) {
            contentValuesA0A.putNull("montage_thread_key");
        } else {
            AbstractC93744aC.A14(contentValuesA0A, threadKey4, "montage_thread_key");
        }
        C18N.A1B(contentValuesA0A, "optimistic_group_state", threadSummary3.B3R().dbValue);
        EnumC52332Tp enumC52332Tp = threadSummary3.A0U;
        if (enumC52332Tp == null) {
            contentValuesA0A.putNull("group_thread_subtype");
        } else {
            AbstractC93744aC.A14(contentValuesA0A, enumC52332Tp, "group_thread_subtype");
        }
        AbstractC93744aC.A16(contentValuesA0A, "use_existing_group", groupThreadDataAqk.A0H);
        AdContextData adContextData = threadSummary3.A0z;
        if (adContextData == null) {
            contentValuesA0A.putNull("ad_context_data");
        } else {
            C38941mF c38941mF4 = C38941mF.A00;
            C2L6 c2l6A0w7 = AbstractC93734aB.A0w(c38941mF4);
            String str11 = adContextData.A03;
            if (!TextUtils.isEmpty(str11)) {
                c2l6A0w7.A0r("ad_id", str11);
            }
            Uri uri5 = adContextData.A00;
            if (uri5 != null) {
                c2l6A0w7.A0r("picture_url", uri5.toString());
            }
            String str12 = adContextData.A08;
            if (!TextUtils.isEmpty(str12)) {
                c2l6A0w7.A0r("subtitle", str12);
            }
            String str13 = adContextData.A09;
            if (!TextUtils.isEmpty(str13)) {
                c2l6A0w7.A0r("title", str13);
            }
            c2l6A0w7.A0n("bad_ad_warning_status", adContextData.A00().intValue());
            c2l6A0w7.A0s("pma_banner", adContextData.A0D);
            c2l6A0w7.A0s("should_show_banner_for_user", adContextData.A0E);
            c2l6A0w7.A0s("should_show_banner_for_mbs_thread", adContextData.A0C);
            c2l6A0w7.A0s("is_non_zero_ctx_result_available", adContextData.A0B);
            String str14 = adContextData.A06;
            if (!TextUtils.isEmpty(str14)) {
                c2l6A0w7.A0r("display_phone_number", str14);
            }
            String str15 = adContextData.A05;
            if (!TextUtils.isEmpty(str15)) {
                c2l6A0w7.A0r("call_phone_number", str15);
            }
            String str16 = adContextData.A07;
            if (!TextUtils.isEmpty(str16)) {
                c2l6A0w7.A0r("product_info", str16);
            }
            ImmutableList immutableList7 = adContextData.A01;
            C77173i9 c77173i95 = new C77173i9(c38941mF4);
            Iterator<E> it4 = immutableList7.iterator();
            while (it4.hasNext()) {
                AdContextMediaAttachmentData adContextMediaAttachmentData = (AdContextMediaAttachmentData) it4.next();
                C2L6 c2l6A0w8 = AbstractC93734aB.A0w(c38941mF4);
                c2l6A0w8.A0r("media_url", adContextMediaAttachmentData.A01);
                c2l6A0w8.A0r("media_type", adContextMediaAttachmentData.A00());
                c77173i95.A0h(c2l6A0w8);
            }
            c2l6A0w7.A0i(c77173i95, "ad_context_media_attachments");
            AbstractC93744aC.A14(contentValuesA0A, c2l6A0w7, "ad_context_data");
        }
        AdsConversionsQPData adsConversionsQPData = threadSummary3.A0j;
        if (adsConversionsQPData == null) {
            contentValuesA0A.putNull("ads_qp_update_data");
        } else {
            C2L6 c2l6A0v4 = AbstractC93734aB.A0v();
            c2l6A0v4.A0s("is_eligible", adsConversionsQPData.A0F);
            String str17 = adsConversionsQPData.A03;
            if (!Platform.stringIsNullOrEmpty(str17)) {
                c2l6A0v4.A0r("currency_code", str17);
            }
            c2l6A0v4.A0l("currency_amount", adsConversionsQPData.A00);
            c2l6A0v4.A0r("conversion_type", adsConversionsQPData.A02);
            c2l6A0v4.A0o("timestamp", adsConversionsQPData.A01);
            c2l6A0v4.A0r("page_reply", adsConversionsQPData.A06);
            c2l6A0v4.A0r("icebreaker_key", adsConversionsQPData.A04);
            c2l6A0v4.A0r("icebreaker_message", adsConversionsQPData.A05);
            c2l6A0v4.A0r("upsell_title", adsConversionsQPData.A0E);
            c2l6A0v4.A0r("upsell_description", adsConversionsQPData.A0A);
            c2l6A0v4.A0r("upsell_primary_button_text", adsConversionsQPData.A0B);
            c2l6A0v4.A0r("upsell_secondary_button_text", adsConversionsQPData.A0D);
            c2l6A0v4.A0r("upsell_primary_button_uri", adsConversionsQPData.A0C);
            c2l6A0v4.A0r("trigger_id", adsConversionsQPData.A09);
            AbstractC93744aC.A14(contentValuesA0A, c2l6A0v4, "ads_qp_update_data");
        }
        ProfessionalMetadata professionalMetadata = threadSummary3.A0r;
        if (professionalMetadata == null) {
            contentValuesA0A.putNull("professional_metadata");
        } else {
            this.A0R.get();
            C2L6 c2l6A0v5 = AbstractC93734aB.A0v();
            String str18 = professionalMetadata.A00;
            if (!AbstractC29281Ij.A0A(str18)) {
                c2l6A0v5.A0r("ctm_ad_id", str18);
            }
            AbstractC93744aC.A14(contentValuesA0A, c2l6A0v5, "professional_metadata");
        }
        MessageSuggestedReply messageSuggestedReply = threadSummary3.A0b;
        if (messageSuggestedReply == null) {
            contentValuesA0A.putNull("message_suggestion");
        } else {
            try {
                A07(contentValuesA0A, this, messageSuggestedReply, "message_suggestion");
            } catch (AbstractC79203mA e2) {
                throw new IllegalArgumentException("Message Suggested Reply is not serializable.", e2);
            }
        }
        AbstractC93744aC.A16(contentValuesA0A, "is_ignored_by_viewer", threadSummary3.A2N);
        AbstractC93744aC.A16(contentValuesA0A, "is_viewer_allowed_to_add_members", threadSummary3.A2Z);
        AbstractC93744aC.A16(contentValuesA0A, "is_viewer_thread_creator", threadSummary3.A2a);
        AbstractC93744aC.A16(contentValuesA0A, "can_participants_claim_admin", groupThreadDataAqk.A0E);
        C18N.A1B(contentValuesA0A, "group_approval_mode", groupThreadDataAqk.A05.value);
        AbstractC93744aC.A16(contentValuesA0A, "is_xac_thread", threadSummary3.A2c);
        AbstractC93744aC.A15(contentValuesA0A, "proactive_warning_dismiss_time", threadSummary3.A0H);
        AbstractC93744aC.A16(contentValuesA0A, "is_thread_pinned", threadSummary3.A2X);
        contentValuesA0A.put("pinned_message_id", threadSummary3.A1w);
        contentValuesA0A.put("pinned_message_snippet", threadSummary3.A1x);
        AbstractC93744aC.A15(contentValuesA0A, "thread_pin_timestamp", threadSummary3.A0M);
        AbstractC93744aC.A16(contentValuesA0A, "is_page_follow_up", threadSummary3.A2T);
        AbstractC93744aC.A15(contentValuesA0A, "vanishing_mode_paired_timestamp_ms", threadSummary3.A0G);
        AnimatedThreadActivityBannerDataModel animatedThreadActivityBannerDataModel = threadSummary3.A12;
        if (animatedThreadActivityBannerDataModel != null) {
            try {
                A07(contentValuesA0A, this, animatedThreadActivityBannerDataModel, "animated_thread_activity_banner");
            } catch (AbstractC79203mA e3) {
                throw new IllegalArgumentException("Animated Thread Activity Banner is not serializable.", e3);
            }
        }
        contentValuesA0A.put("last_message_breadcrumb_type", threadSummary3.AvT());
        CallToAction callToAction2 = threadSummary3.A0W;
        if (callToAction2 != null) {
            contentValuesA0A.put("last_message_breadcrumb_cta", AbstractC34427GQy.A03(AbstractC29301Ir.A03(callToAction2)));
        }
        C7Y7 c7y7 = (C7Y7) this.A0S.get();
        ThreadConnectivityData threadConnectivityData = threadSummary3.A0u;
        if (threadConnectivityData == null) {
            string9 = null;
        } else {
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            try {
                c7y7.A00.A0Y(byteArrayOutputStream3, threadConnectivityData);
            } catch (IOException e4) {
                C18N.A0I(c7y7.A01).softReport("DbThreadConnectivityDataSerialization", "Error trying to serialize ThreadConnectivityData", e4);
            }
            string9 = byteArrayOutputStream3.toString();
        }
        contentValuesA0A.put("thread_connectivity_data", string9);
        RelatedPageThreadData relatedPageThreadData = threadSummary3.A0s;
        if (relatedPageThreadData != null) {
            try {
                A07(contentValuesA0A, this, relatedPageThreadData, "related_page_thread_data");
            } catch (AbstractC79203mA e5) {
                throw new IllegalArgumentException("Related Page Thread Data is not serializable.", e5);
            }
        }
        AbstractC93744aC.A16(contentValuesA0A, "has_non_admin_message", threadSummary3.A2D);
        contentValuesA0A.put("ad_client_token", threadSummary3.A1f);
        C18N.A1B(contentValuesA0A, "unbounded_unsend_limit_sec", threadSummary3.A03);
        AbstractC93744aC.A15(contentValuesA0A, "reported_timestamp_ms", threadSummary3.A0J);
        AbstractC93744aC.A15(contentValuesA0A, "reviewed_timestamp_ms", threadSummary3.A0K);
        contentValuesA0A.put("policy_violation_content_visibility_value", threadSummary3.B6Y());
        contentValuesA0A.put("disappearing_thread_key", threadSummary3.A1l);
        ImmutableMap immutableMap = threadSummary3.A1I;
        if (immutableMap != null) {
            C7Y8 c7y8 = (C7Y8) this.A0T.get();
            if (immutableMap.isEmpty()) {
                strA0T = "{}";
            } else {
                try {
                    strA0T = ((C47P) c7y8.A01.get()).A0T(immutableMap);
                } catch (IOException e6) {
                    throw new IllegalArgumentException("ImmutableMap<String, MagicWord> is not serializable.", e6);
                }
            }
            contentValuesA0A.put("magic_words", strA0T);
        }
        AbstractC93744aC.A15(contentValuesA0A, "last_missed_call_timestamp_ms", threadSummary3.A0B);
        AbstractC93744aC.A16(contentValuesA0A, "is_last_missed_call_video", threadSummary3.A2P);
        AbstractC93744aC.A16(contentValuesA0A, "is_all_unread_message_missed_call_xma", threadSummary3.A2J);
        ImmutableMap immutableMap2 = threadSummary3.A1J;
        if (!immutableMap2.isEmpty()) {
            GDs gDs = (GDs) this.A0U.get();
            String strA0T2 = null;
            if (!immutableMap2.isEmpty()) {
                try {
                    strA0T2 = gDs.A00.A0T(immutableMap2);
                } catch (AbstractC79203mA e7) {
                    C18N.A0I(gDs.A01).softReport(ECE.A00(40), AbstractC93744aC.A0u("Failed to serialize map ", immutableMap2), e7);
                }
            }
            contentValuesA0A.put("theme_payload_data", strA0T2);
        }
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(this.A0F);
        AbstractC058503g.A00(383313641);
        sQLiteDatabaseA0F.replaceOrThrow("threads", "", contentValuesA0A);
        AbstractC058503g.A00(777258564);
        GSS.A03(sQLiteDatabaseA0F, threadKey2, C0RG.A00, threadSummary3.A1B);
        GSS.A03(sQLiteDatabaseA0F, threadKey2, C0RG.A01, threadSummary3.A17);
        ImmutableList immutableList8 = groupApprovalInfo.A00;
        String strA00 = AbstractC76793hO.A00(95);
        AbstractC058503g.A01(sQLiteDatabaseA0F, -1571525067);
        try {
            sQLiteDatabaseA0F.delete(strA00, "thread_key=? AND type=?", new String[]{threadKey2.A0z(), AbstractC33081Fjd.A00(C0RG.A0C)});
            ContentValues contentValuesA0A3 = AbstractC93734aB.A0A();
            Iterator<E> it5 = immutableList8.iterator();
            while (it5.hasNext()) {
                ThreadJoinRequest threadJoinRequest = (ThreadJoinRequest) it5.next();
                UserKey userKey = threadJoinRequest.A03;
                long j5 = threadJoinRequest.A01;
                UserKey userKey2 = threadJoinRequest.A02;
                int i6 = threadJoinRequest.A00;
                int i7 = 0;
                if (i6 != 0) {
                    i7 = 1;
                    if (i6 != 1) {
                        i7 = -1;
                    }
                }
                GSS.A02(contentValuesA0A3, threadKey2, userKey, userKey2, Integer.valueOf(i7), j5);
                AbstractC058503g.A00(-466027645);
                sQLiteDatabaseA0F.replaceOrThrow(strA00, null, contentValuesA0A3);
                AbstractC058503g.A00(-587035725);
                contentValuesA0A3.clear();
            }
            sQLiteDatabaseA0F.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabaseA0F, -723472741);
            c3m3 = (C3M3) this.A0V.get();
            AbstractC058503g.A01(sQLiteDatabaseA0F, 407930161);
        } catch (Throwable th2) {
            th = th2;
            i = -18835215;
        }
        try {
            C38171l0 c38171l0 = new C38171l0("normal_theme_id", Long.toString(threadThemeInfoA00.A0S));
            sQLiteDatabaseA0F.delete("thread_themes", c38171l0.A01(), c38171l0.A02());
            ImmutableMap immutableMap3 = compositeThreadThemeInfoAfc.A01;
            if (!immutableMap3.isEmpty()) {
                C4GG it6 = immutableMap3.values().iterator();
                while (it6.hasNext()) {
                    C3M3.A01(sQLiteDatabaseA0F, c3m3, (ThreadThemeInfo) it6.next());
                }
            }
            if (TextUtils.isEmpty(threadThemeInfoA00.A0l)) {
                C3M3.A01(sQLiteDatabaseA0F, c3m3, threadThemeInfoA00);
            }
            ThreadThemeInfo threadThemeInfo = compositeThreadThemeInfoAfc.A00;
            if (threadThemeInfo != null && TextUtils.isEmpty(threadThemeInfo.A0l)) {
                C3M3.A01(sQLiteDatabaseA0F, c3m3, threadThemeInfo);
            }
            sQLiteDatabaseA0F.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabaseA0F, -43080931);
            C101084nm c101084nmA01 = A01(this);
            synchronized (c101084nmA01) {
                try {
                    AbstractC93744aC.A17(FbInjector.A00());
                    if (AbstractC93764aE.A1F() && C101084nm.A06(threadKey2)) {
                        C101084nm.A04(C101084nm.A02(null, c101084nmA01, threadKey2, "updateThreadInDb", C2P5.A07(threadSummary3), true), c101084nmA01);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            MUQ muq = (MUQ) this.A0Y.get();
            int iB2T = threadSummary3.B2T();
            if (threadKey2.A1L()) {
                C28051Cd c28051Cd = C1DM.A4D;
                C28051Cd c28051CdA06 = C5S3.A06(threadKey2);
                FbSharedPreferences fbSharedPreferences = muq.A03;
                if (!fbSharedPreferences.BRj(c28051CdA06) && iB2T != 0) {
                    C48c c48cEdit = fbSharedPreferences.edit();
                    c48cEdit.Ck8(c28051CdA06, iB2T);
                    c48cEdit.commit();
                }
            }
            C28051Cd c28051Cd2 = C1DM.A4D;
            NotificationSetting notificationSettingA00 = C2MM.A00(muq.A03.AxM(C5S3.A07(threadKey2), 0L));
            NotificationSetting notificationSettingA002 = C2MM.A00(muq.A03.AxM(C5S3.A05(threadKey2), 0L));
            FbUserSession fbUserSession = muq.A01;
            if (notificationSettingA00.A00() != jA00 || notificationSettingA002.A00() != jA002) {
                threadKey2.toString();
                C57105Sdw c57105Sdw = (C57105Sdw) AbstractC29061Hl.A06(fbUserSession, 164244);
                Context context = muq.A00;
                Intent intentA0E = C18N.A0E(context, NotificationPrefsSyncService.class);
                intentA0E.putExtra(C18M.A00(106), C1CL.A02(c57105Sdw.A00));
                intentA0E.setAction("NotificationsPrefsService.SYNC_THREAD_FROM_SERVER");
                intentA0E.putExtra("THREAD_KEY_STRING", threadKey2.toString());
                AbstractServiceC21140rA.A01(context, intentA0E, NotificationPrefsSyncService.class);
            }
            C02M.A00(-1140883290);
            return threadSummary3;
        } catch (Throwable th4) {
            th = th4;
            i = -2077654027;
            AbstractC058503g.A03(sQLiteDatabaseA0F, i);
            throw th;
        }
    }

    public ThreadSummary A0M(ThreadSummary threadSummary, Boolean bool) throws Throwable {
        boolean z = threadSummary.A2J;
        boolean zBooleanValue = bool.booleanValue();
        if (z == zBooleanValue) {
            return null;
        }
        C2MQ c2mq = new C2MQ(threadSummary);
        c2mq.A2J = zBooleanValue;
        ThreadSummary threadSummary2 = new ThreadSummary(c2mq);
        A0L(threadSummary2, threadSummary, C18P.A0D(this.A02));
        return A00(this.A03).A0D(threadSummary2.A0i);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DeleteMessagesResult A0N(DeleteMessagesParams deleteMessagesParams, long j, boolean z, boolean z2) throws Throwable {
        ThreadSummary threadSummary;
        Message messageA0h;
        String str;
        ImmutableList immutableListA02;
        ThreadKey threadKey = deleteMessagesParams.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        C0SN c0sn = new C0SN(0);
        ImmutableSet immutableSet = deleteMessagesParams.A01;
        ImmutableSet immutableSet2 = deleteMessagesParams.A02;
        C02M.A05("DbInsertThreadsHandler.getOfflineThreadingIdsForMessageIds", -867119147);
        try {
            C105364x8 c105364x8A01 = AbstractC105354x7.A01(new C6GI(TraceFieldType.MsgId, immutableSet), new C6GI("offline_threading_id", immutableSet2));
            Cursor cursorQuery = AbstractC93754aD.A0F(this.A0F).query("messages", new String[]{TraceFieldType.MsgId, "offline_threading_id", "pending_send_media_attachment"}, c105364x8A01.A01(), c105364x8A01.A02(), null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    if (!cursorQuery.isNull(1)) {
                        mapA0w.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    }
                    if (!cursorQuery.isNull(2) && (immutableListA02 = this.A0K.A02(cursorQuery.getString(2))) != null) {
                        Iterator<E> it = immutableListA02.iterator();
                        while (it.hasNext()) {
                            String strA02 = AbstractC93734aB.A0q(it).A02();
                            if (strA02 != null) {
                                c0sn.add(strA02);
                            }
                        }
                    }
                } finally {
                    cursorQuery.close();
                }
            }
            C02M.A00(-804689009);
            boolean z3 = false;
            if (mapA0w.isEmpty()) {
                return new DeleteMessagesResult(threadKey, A00(this.A03).A0D(threadKey), mapA0w, immutableSet, c0sn, false, z2);
            }
            A0F(this, mapA0w.keySet());
            C0M4 c0m4 = this.A03;
            FetchThreadResult fetchThreadResultA0G = A00(c0m4).A0G(threadKey, 1);
            ThreadSummary threadSummaryA04 = fetchThreadResultA0G.A05;
            if (threadSummaryA04 != null) {
                MessagesCollection messagesCollection = fetchThreadResultA0G.A03;
                if (messagesCollection == null) {
                    messageA0h = null;
                } else {
                    Message messageA04 = messagesCollection.A04();
                    if (messageA04 != null) {
                        threadSummaryA04 = this.A0G.A04(messageA04, threadSummaryA04, C34041G1k.A02, C0RG.A01, j);
                        if (C2A7.A0I(messageA04)) {
                            LinkedHashMap linkedHashMap = C101054ni.A01(AbstractC105354x7.A00(new C38171l0("thread_key", threadSummaryA04.A0i.A0z()), new C6GI(TraceFieldType.MsgType, C2A7.A07)), A00(c0m4), "timestamp_ms DESC", 1, false).A00;
                            messageA0h = linkedHashMap.isEmpty() ? null : AbstractC93734aB.A0h(AnonymousClass001.A11(linkedHashMap));
                            if (messageA0h == null || !C2A7.A0I(messageA0h)) {
                            }
                        }
                    }
                    str = threadSummaryA04.A1w;
                    if (str != null && mapA0w.containsKey(str)) {
                        C2MQ c2mq = new C2MQ(threadSummaryA04);
                        c2mq.A1w = null;
                        c2mq.A1x = null;
                        threadSummaryA04 = new ThreadSummary(c2mq);
                    }
                    if (threadSummaryA04 != threadSummaryA04) {
                        A0D(this, threadSummaryA04);
                        A0L(threadSummaryA04, threadSummaryA04, fetchThreadResultA0G.A01);
                    }
                    C113095Sc c113095Sc = new C113095Sc(fetchThreadResultA0G);
                    c113095Sc.A04 = threadSummaryA04;
                    fetchThreadResultA0G = c113095Sc.A00();
                }
                C2MQ c2mq2 = new C2MQ(threadSummaryA04);
                boolean z4 = false;
                if (messageA0h != null && (threadSummaryA04.A2D || !C2A7.A0I(messageA0h))) {
                    z4 = true;
                }
                c2mq2.A2D = z4;
                threadSummaryA04 = new ThreadSummary(c2mq2);
                str = threadSummaryA04.A1w;
                if (str != null) {
                    C2MQ c2mq3 = new C2MQ(threadSummaryA04);
                    c2mq3.A1w = null;
                    c2mq3.A1x = null;
                    threadSummaryA04 = new ThreadSummary(c2mq3);
                }
                if (threadSummaryA04 != threadSummaryA04) {
                }
                C113095Sc c113095Sc2 = new C113095Sc(fetchThreadResultA0G);
                c113095Sc2.A04 = threadSummaryA04;
                fetchThreadResultA0G = c113095Sc2.A00();
            }
            MessagesCollection messagesCollection2 = fetchThreadResultA0G.A03;
            if (messagesCollection2 == null || !messagesCollection2.A01.isEmpty() || z) {
                threadSummary = fetchThreadResultA0G.A05;
            } else {
                A0R(threadKey);
                z3 = true;
                threadSummary = null;
            }
            Parcelable.Creator creator = DeleteMessagesResult.CREATOR;
            return new DeleteMessagesResult(threadKey, threadSummary, mapA0w, mapA0w.keySet(), c0sn, z3, z2);
        } catch (Throwable th) {
            C02M.A00(-1068069180);
            throw th;
        }
    }

    public NewMessageResult A0O(NewMessageResult newMessageResult, C34041G1k c34041G1k, long j, boolean z) {
        MessagesCollection messagesCollection;
        MessagesCollection messagesCollection2;
        NewMessageResult newMessageResult2;
        C02M.A05("DbInsertThreadsHandler.handleNewMessageResult", 168588744);
        try {
            SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(this.A0F);
            AbstractC058503g.A01(sQLiteDatabaseA0F, -1739976173);
            try {
                Message message = newMessageResult.A01;
                Message messageA0g = message;
                if (message == null) {
                    C18960nH.A0N(__redex_internal_original_name, "New message is null for sequence ID %s, can't insert into DB", Long.valueOf(j));
                    AbstractC058503g.A03(sQLiteDatabaseA0F, 1968122714);
                    C02M.A00(-422571616);
                    return newMessageResult;
                }
                Long lValueOf = Long.valueOf(j);
                ThreadKey threadKey = message.A0V;
                String str = message.A1q;
                String str2 = message.A1f;
                this.A0X.get();
                C24750yX.A0G(this.A00, 0);
                ThreadSummary threadSummaryA0D = null;
                C157287Zj.A00(threadKey, null, str, str2, false);
                C0M4 c0m4 = this.A03;
                Message messageA0A = A00(c0m4).A0A(str2, str);
                if (message.A04 == 0 && messageA0A != null) {
                    long j2 = messageA0A.A04;
                    if (j2 != 0) {
                        C5QF c5qf = new C5QF(message);
                        c5qf.A04 = j2;
                        messageA0g = AbstractC93734aB.A0g(c5qf);
                    }
                }
                C5QH c5qhA02 = messageA0g.A02();
                Message messageA02 = null;
                if (c5qhA02 != null && ((c5qhA02 == C5QH.PUSH || c5qhA02 == C5QH.C2DM || c5qhA02 == C5QH.FBNS || c5qhA02 == C5QH.FBNS_LITE) && messageA0A != null)) {
                    AbstractC058503g.A03(sQLiteDatabaseA0F, -1876406402);
                    C02M.A00(551532406);
                    return null;
                }
                ImmutableSet immutableSet = C2A7.A07;
                if ((Publicity.A02.equals(messageA0g.A06()) || !messageA0g.A2C) && (messagesCollection = newMessageResult.A02) != null) {
                    A04(this, messagesCollection, true);
                    messagesCollection2 = null;
                } else {
                    messageA02 = A02(this, messageA0g, z);
                    if (messageA02 == null) {
                        ThreadSummary threadSummaryA0D2 = A00(c0m4).A0D(messageA0g.A0V);
                        messagesCollection2 = ((C101054ni) c0m4.get()).A0E(threadKey, message.A05).A02;
                        long j3 = newMessageResult.clientTimeMs;
                        C5T1 c5t1 = new C5T1();
                        c5t1.A00 = messagesCollection2.A00;
                        c5t1.A01(ImmutableList.m411of((Object) messagesCollection2.A04()));
                        c5t1.A02 = true;
                        MessagesCollection messagesCollection3 = new MessagesCollection(c5t1);
                        if (threadSummaryA0D2 != null) {
                            threadSummaryA0D = this.A0G.A03(messageA0g, messagesCollection3, threadSummaryA0D2, c34041G1k, C0RG.A00, j);
                            A0D(this, threadSummaryA0D);
                            A0L(threadSummaryA0D, threadSummaryA0D2, j3);
                        } else {
                            threadSummaryA0D = null;
                        }
                    } else {
                        messagesCollection2 = null;
                    }
                }
                if (A0J(messageA0g)) {
                    A0B(this, threadKey, messageA0g.A05);
                }
                if (messageA02 == null) {
                    if (threadSummaryA0D == null) {
                        threadSummaryA0D = A00(c0m4).A0D(threadKey);
                    }
                    newMessageResult2 = new NewMessageResult(newMessageResult.freshness, messageA0g, messagesCollection2, threadSummaryA0D, newMessageResult.clientTimeMs);
                } else {
                    C02M.A05("DbInsertThreadsHandler.refetchMostRecentMessages", -1080037942);
                    try {
                        Message message2 = newMessageResult.A01;
                        newMessageResult2 = new NewMessageResult(newMessageResult.freshness, A00(c0m4).A0A(message2.A1f, message2.A1q), ((C101054ni) c0m4.get()).A0E(threadKey, message2.A05).A02, A00(c0m4).A0D(threadKey), newMessageResult.clientTimeMs);
                        C02M.A00(900846998);
                    } catch (Throwable th) {
                        C02M.A00(-37763240);
                        throw th;
                    }
                }
                Message message3 = newMessageResult2.A01;
                if (message3 == null && !A0J(messageA0g)) {
                    C18N.A0I(this.A09).DBI("handleNewMessageResult_null_message", "refetchMostRecentMessages returned null new message");
                }
                sQLiteDatabaseA0F.setTransactionSuccessful();
                if (message3 == null) {
                    C18960nH.A0N(__redex_internal_original_name, "New message (null) with sequenceId %s updated by DB handler", lValueOf);
                }
                AbstractC058503g.A03(sQLiteDatabaseA0F, -990685126);
                C02M.A00(1426031114);
                return newMessageResult2;
            } catch (Throwable th2) {
                AbstractC058503g.A03(sQLiteDatabaseA0F, 799139116);
                throw th2;
            }
        } catch (Throwable th3) {
            C02M.A00(798308881);
            throw th3;
        }
    }

    public ImmutableList A0P(String str, boolean z) throws IllegalArgumentException {
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        contentValuesA0A.putNull("tree_message_replied_to_data");
        contentValuesA0A.putNull("message_replied_to_id");
        contentValuesA0A.put("message_replied_to_status", z ? "DELETED" : "NONE");
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(this.A0F);
        C38171l0 c38171l0 = new C38171l0("message_replied_to_id", str);
        Cursor cursorQuery = sQLiteDatabaseA0F.query("messages", new String[]{TraceFieldType.MsgId}, c38171l0.A01(), c38171l0.A02(), null, null, null);
        ImmutableList.Builder builder = ImmutableList.builder();
        cursorQuery.moveToFirst();
        int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(TraceFieldType.MsgId);
        while (!cursorQuery.isAfterLast()) {
            builder.add((Object) cursorQuery.getString(columnIndexOrThrow));
            cursorQuery.moveToNext();
        }
        ImmutableList immutableListBuild = builder.build();
        C38171l0 c38171l02 = new C38171l0("message_replied_to_id", str);
        sQLiteDatabaseA0F.update("messages", contentValuesA0A, c38171l02.A01(), c38171l02.A02());
        return immutableListBuild;
    }

    public void A0Q(Message message) {
        int i;
        C02M.A05("DbInsertThreadsHandler.handleInsertPendingOrFailedSentMessage", -1745591145);
        try {
            SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(this.A0F);
            AbstractC058503g.A01(sQLiteDatabaseA0F, -1033483136);
            try {
                String str = message.A1q;
                C0M4 c0m4 = this.A03;
                Message messageA09 = A00(c0m4).A09(str);
                C101034ng c101034ng = this.A0G;
                if (C101034ng.A02(message, messageA09)) {
                    A02(this, message, true);
                    FetchThreadResult fetchThreadResultA0G = A00(c0m4).A0G(message.A0V, 1);
                    ThreadSummary threadSummary = fetchThreadResultA0G.A05;
                    if (threadSummary != null) {
                        ThreadSummary threadSummaryA04 = c101034ng.A04(message, threadSummary, C34041G1k.A02, C0RG.A00, -1L);
                        A0D(this, threadSummaryA04);
                        A0L(threadSummaryA04, threadSummary, fetchThreadResultA0G.A01);
                    }
                    sQLiteDatabaseA0F.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabaseA0F, 2095410258);
                    i = 526124260;
                } else {
                    AbstractC058503g.A03(sQLiteDatabaseA0F, -1765009522);
                    i = -1881891210;
                }
                C02M.A00(i);
            } catch (Throwable th) {
                AbstractC058503g.A03(sQLiteDatabaseA0F, -1056744765);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(1607244926);
            throw th2;
        }
    }

    public void A0R(ThreadKey threadKey) {
        ImmutableList immutableListM410of = threadKey == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) threadKey);
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(this.A0F);
        AbstractC058503g.A01(sQLiteDatabaseA0F, -656707857);
        try {
            try {
                C4GG it = immutableListM410of.iterator();
                while (it.hasNext()) {
                    ThreadKey threadKey2 = (ThreadKey) it.next();
                    sQLiteDatabaseA0F.delete("folders", "thread_key=?", new String[]{threadKey2.A0z()});
                    sQLiteDatabaseA0F.delete("virtual_folders", "thread_key=?", new String[]{threadKey2.A0z()});
                    if (sQLiteDatabaseA0F.delete("threads", "thread_key=?", new String[]{threadKey2.A0z()}) > 0) {
                        this.A08.get();
                    }
                    sQLiteDatabaseA0F.delete("messages", "thread_key=?", new String[]{threadKey2.A0z()});
                    C101084nm c101084nmA01 = A01(this);
                    synchronized (c101084nmA01) {
                        if (AbstractC93764aE.A1F() && C101084nm.A06(threadKey2)) {
                            c101084nmA01.A01.remove(threadKey2);
                            C101084nm.A04(C101084nm.A01(null, c101084nmA01, threadKey2, "deleteThreadInDb", null), c101084nmA01);
                        }
                    }
                }
                sQLiteDatabaseA0F.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabaseA0F, -1609366247);
            } catch (SQLException e) {
                A08(e);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseA0F, 1752695692);
            throw th;
        }
    }

    public void A0S(ThreadKey threadKey) {
        C02M.A05("DbInsertThreadsHandler.handleUpdateDraft", -1640679154);
        try {
            SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(this.A0F);
            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
            contentValuesA0A.put("draft", (String) null);
            this.A0W.get();
            sQLiteDatabaseA0F.update("threads", contentValuesA0A, "thread_key=?", new String[]{threadKey.A0z()});
            ThreadSummary threadSummaryA0D = A00(this.A03).A0D(threadKey);
            if (threadSummaryA0D != null) {
                A0E(this, threadSummaryA0D);
            }
            C02M.A00(-493980547);
        } catch (Throwable th) {
            C02M.A00(534982978);
            throw th;
        }
    }

    public void A0T(FetchThreadListResult fetchThreadListResult) {
        C0M4 c0m4 = this.A0F;
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c0m4);
        AbstractC058503g.A01(sQLiteDatabaseA0F, 937461836);
        try {
            try {
                long j = fetchThreadListResult.A00;
                EnumC28011By enumC28011By = fetchThreadListResult.A04;
                String strA00 = AbstractC33080Fjc.A00(enumC28011By, fetchThreadListResult.A05);
                GE5 ge5 = (GE5) this.A06.get();
                C101534oV c101534oV = AbstractC101554oX.A06;
                ge5.A03((C101534oV) c101534oV.A06(strA00).A06("/last_get_threads_client_time_ms"), Long.toString(j));
                ge5.A03((C101534oV) c101534oV.A06(strA00).A06("/threads_table_out_of_date"), ConstantsKt.CAMERA_ID_FRONT);
                FolderCounts folderCounts = fetchThreadListResult.A03;
                if (folderCounts == null) {
                    folderCounts = FolderCounts.A03;
                }
                SQLiteDatabase sQLiteDatabaseA0F2 = AbstractC93754aD.A0F(c0m4);
                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                contentValuesA0A.put("folder", strA00);
                contentValuesA0A.put("unread_count", Integer.valueOf(folderCounts.A00));
                contentValuesA0A.put("unseen_count", Integer.valueOf(folderCounts.A01));
                contentValuesA0A.put("last_seen_time", Long.valueOf(folderCounts.A02));
                AbstractC058503g.A00(-1641166647);
                sQLiteDatabaseA0F2.replaceOrThrow(AbstractC76793hO.A00(493), null, contentValuesA0A);
                AbstractC058503g.A00(-1647532354);
                ThreadsCollection threadsCollection = fetchThreadListResult.A07;
                SQLiteDatabase sQLiteDatabaseA0F3 = AbstractC93754aD.A0F(c0m4);
                ImmutableList immutableList = threadsCollection.A01;
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    ThreadSummary threadSummary = (ThreadSummary) it.next();
                    ContentValues contentValuesA0A2 = AbstractC93734aB.A0A();
                    contentValuesA0A2.put("folder", strA00);
                    contentValuesA0A2.put("thread_key", threadSummary.A0i.A0z());
                    contentValuesA0A2.put("timestamp_ms", Long.valueOf(threadSummary.A0N));
                    AbstractC058503g.A00(746965085);
                    sQLiteDatabaseA0F3.replaceOrThrow("folders", "", contentValuesA0A2);
                    AbstractC058503g.A00(-1618173168);
                }
                boolean z = threadsCollection.A02;
                if (z) {
                    ContentValues contentValuesA0A3 = AbstractC93734aB.A0A();
                    contentValuesA0A3.put("folder", strA00);
                    contentValuesA0A3.put("thread_key", AbstractC10760Rg.A0Z("first_", strA00));
                    contentValuesA0A3.put("timestamp_ms", AbstractC93734aB.A10());
                    AbstractC058503g.A00(2129372340);
                    sQLiteDatabaseA0F3.replaceOrThrow("folders", "", contentValuesA0A3);
                    AbstractC058503g.A00(656650264);
                }
                C101084nm c101084nmA01 = A01(this);
                synchronized (c101084nmA01) {
                    if (AbstractC93764aE.A1F() && EnumC28011By.A0M.dbName.equals(strA00)) {
                        C101084nm.A04(C101084nm.A02(null, c101084nmA01, null, "updateFolderInDb", threadsCollection.toString(), false), c101084nmA01);
                    }
                }
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    builderA0x.add((Object) A0L((ThreadSummary) it2.next(), null, j));
                }
                ImmutableList immutableListBuild = builderA0x.build();
                if (enumC28011By == EnumC28011By.A0M) {
                    C4GG it3 = fetchThreadListResult.A08.iterator();
                    while (it3.hasNext()) {
                        A04(this, (MessagesCollection) it3.next(), true);
                    }
                }
                this.A0I.A01(fetchThreadListResult.A0A);
                NotificationSetting notificationSetting = fetchThreadListResult.A06;
                if (notificationSetting != null) {
                    C48c c48cA0V = C18P.A0V(this.A0A);
                    c48cA0V.CkB(C1DM.A4a, notificationSetting.A00());
                    c48cA0V.commit();
                    this.A0M.A00(this.A00);
                }
                ((C34379GKt) this.A07.get()).A02(sQLiteDatabaseA0F, fetchThreadListResult.A09);
                sQLiteDatabaseA0F.setTransactionSuccessful();
                C1OK c1ok = new C1OK();
                c1ok.A00(fetchThreadListResult);
                c1ok.A07 = new ThreadsCollection(immutableListBuild, z);
                new FetchThreadListResult(c1ok);
                AbstractC058503g.A03(sQLiteDatabaseA0F, -1095653300);
            } catch (SQLException e) {
                A08(e);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseA0F, 507830696);
            throw th;
        }
    }

    public void A0U(FetchThreadResult fetchThreadResult, FetchThreadResult fetchThreadResult2) {
        int i;
        ThreadSummary threadSummary;
        MessagesCollection messagesCollection;
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(this.A0F);
        AbstractC058503g.A01(sQLiteDatabaseA0F, -417091322);
        try {
            try {
                if (fetchThreadResult.A02.A08 && (threadSummary = fetchThreadResult.A05) != null && (messagesCollection = fetchThreadResult2.A03) != null) {
                    C100864nP c100864nP = this.A0L;
                    MessagesCollection messagesCollection2 = fetchThreadResult.A03;
                    if (!c100864nP.A01(messagesCollection, messagesCollection2)) {
                        ThreadKey threadKey = threadSummary.A0i;
                        C4IA.A02(messagesCollection2.A04());
                        C4IA.A02(messagesCollection.A05());
                        A0G(threadKey);
                    }
                }
                ThreadSummary threadSummary2 = fetchThreadResult2.A05;
                if (threadSummary2 == null) {
                    i = 907968562;
                } else {
                    C2MQ c2mq = new C2MQ(threadSummary2);
                    c2mq.A2O = true;
                    A0I(new ThreadUpdate(fetchThreadResult2.A03, new ThreadSummary(c2mq), fetchThreadResult2.A07, null, null, fetchThreadResult2.A01));
                    ThreadMetadata threadMetadata = fetchThreadResult2.A04;
                    if (threadMetadata != null) {
                        ((C34379GKt) this.A07.get()).A02(sQLiteDatabaseA0F, ImmutableList.m411of((Object) threadMetadata));
                    }
                    sQLiteDatabaseA0F.setTransactionSuccessful();
                    i = -588865549;
                }
                AbstractC058503g.A03(sQLiteDatabaseA0F, i);
            } catch (SQLException e) {
                A08(e);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseA0F, -115556089);
            throw th;
        }
    }

    public void A0V(MarkThreadsParams markThreadsParams) {
        String str;
        long j;
        String str2 = null;
        ArrayList arrayListA0t = null;
        ImmutableList immutableList = markThreadsParams.A00;
        if (immutableList.isEmpty()) {
            return;
        }
        C0M4 c0m4 = this.A0F;
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c0m4);
        AbstractC058503g.A01(sQLiteDatabaseA0F, -1739348640);
        try {
            try {
                Integer num = markThreadsParams.A02;
                if (num == C0RG.A00) {
                    C4GG it = immutableList.iterator();
                    while (it.hasNext()) {
                        MarkThreadFields markThreadFields = (MarkThreadFields) it.next();
                        if (markThreadFields.A07) {
                            C4HI c4hi = this.A0a;
                            ThreadKey threadKey = markThreadFields.A06;
                            if (threadKey != null) {
                                c4hi.A01.A05("chat_head_mute_state", threadKey.A0z());
                            }
                        }
                    }
                    if (immutableList.size() == 1) {
                        MarkThreadFields markThreadFields2 = (MarkThreadFields) C18N.A0p(immutableList);
                        ThreadKey threadKey2 = markThreadFields2.A06;
                        String[] strArr = {threadKey2.A0z()};
                        boolean z = markThreadFields2.A07;
                        if (z) {
                            strArr = new String[]{threadKey2.A0z(), Long.toString(markThreadFields2.A04)};
                            str = "thread_key=? and last_read_timestamp_ms<=?";
                        } else {
                            str = "thread_key=?";
                        }
                        SQLiteDatabase sQLiteDatabaseA0F2 = AbstractC93754aD.A0F(c0m4);
                        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                        long j2 = 0;
                        if (z) {
                            j = markThreadFields2.A04;
                        } else {
                            j = 0;
                            j2 = 1;
                        }
                        AbstractC93744aC.A15(contentValuesA0A, "last_read_timestamp_ms", j);
                        AbstractC93744aC.A15(contentValuesA0A, "unread_message_count", j2);
                        long j3 = markThreadFields2.A02;
                        if (j3 != -1) {
                            contentValuesA0A.put("sequence_id", Long.valueOf(j3));
                        }
                        A01(this).A0F(threadKey2.toString(), contentValuesA0A.toString(), sQLiteDatabaseA0F2.update("threads", contentValuesA0A, str, strArr));
                    } else {
                        SQLiteDatabase sQLiteDatabaseA0F3 = AbstractC93754aD.A0F(c0m4);
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                        C4GG it2 = immutableList.iterator();
                        boolean z2 = false;
                        while (it2.hasNext()) {
                            MarkThreadFields markThreadFields3 = (MarkThreadFields) it2.next();
                            ThreadKey threadKey3 = markThreadFields3.A06;
                            C38171l0 c38171l0 = new C38171l0("thread_key", threadKey3.A0z());
                            boolean z3 = markThreadFields3.A07;
                            String string = Long.toString(z3 ? markThreadFields3.A04 : 0L);
                            C7E8 c7e8 = new C7E8();
                            c7e8.A00 = c38171l0;
                            c7e8.A01 = string;
                            arrayListA0t3.add(c7e8);
                            arrayListA0t2.add(string);
                            String string2 = Long.toString(z3 ? 0L : 1L);
                            C7E8 c7e82 = new C7E8();
                            c7e82.A00 = c38171l0;
                            c7e82.A01 = string2;
                            arrayListA0t4.add(c7e82);
                            long j4 = markThreadFields3.A02;
                            if (j4 != -1) {
                                if (!z2) {
                                    z2 = true;
                                    arrayListA0t = AnonymousClass001.A0t();
                                    str2 = "sequence_id";
                                }
                                String string3 = Long.toString(j4);
                                C7E8 c7e83 = new C7E8();
                                c7e83.A00 = c38171l0;
                                c7e83.A01 = string3;
                                arrayListA0t.add(c7e83);
                            }
                            builderA0x.add((Object) threadKey3.A0z());
                        }
                        C7E9 c7e9 = new C7E9();
                        C7E7 c7e7 = new C7E7();
                        c7e7.A01 = "last_read_timestamp_ms";
                        c7e7.A00 = ImmutableList.copyOf((Collection) arrayListA0t3);
                        List list = c7e9.A00;
                        list.add(c7e7);
                        C7E7 c7e72 = new C7E7();
                        c7e72.A01 = "unread_message_count";
                        c7e72.A00 = ImmutableList.copyOf((Collection) arrayListA0t4);
                        list.add(c7e72);
                        if (z2) {
                            C7E7 c7e73 = new C7E7();
                            c7e73.A01 = str2;
                            c7e73.A00 = ImmutableList.copyOf((Collection) arrayListA0t);
                            list.add(c7e73);
                        }
                        ImmutableList immutableListBuild = builderA0x.build();
                        C6GI c6gi = new C6GI("thread_key", immutableListBuild);
                        sQLiteDatabaseA0F3.rawQuery(StringFormatUtil.formatStrLocaleSafe("UPDATE %1$s SET %2$s WHERE %3$s", "threads", c7e9.A01(), c6gi.A01()), (String[]) AbstractC53412Zr.A0E(AbstractC88604Ay.A02(c7e9.A00(), c6gi.A00())));
                        A01(this).A0F(immutableListBuild.toString(), arrayListA0t2.toString(), -1);
                    }
                } else if (num == C0RG.A01) {
                    ImmutableList immutableList2 = markThreadsParams.A01;
                    if (immutableList2.size() != 1) {
                        throw AnonymousClass001.A0q("Bulk thread archiving/unarchiving not supported!");
                    }
                    EnumC28011By enumC28011By = ((MarkThreadFields) C18N.A0p(immutableList)).A07 ? EnumC28011By.A09 : EnumC28011By.A0M;
                    if (!immutableList2.isEmpty()) {
                        SQLiteDatabase sQLiteDatabaseA0F4 = AbstractC93754aD.A0F(c0m4);
                        AbstractC058503g.A01(sQLiteDatabaseA0F4, -148892041);
                        try {
                            try {
                                if (!immutableList2.isEmpty()) {
                                    SQLiteDatabase sQLiteDatabaseA0F5 = AbstractC93754aD.A0F(c0m4);
                                    ContentValues contentValuesA0A2 = AbstractC93734aB.A0A();
                                    contentValuesA0A2.put("folder", enumC28011By.dbName);
                                    C6GI c6gi2 = new C6GI("thread_key", immutableList2);
                                    sQLiteDatabaseA0F5.update("folders", contentValuesA0A2, c6gi2.A01(), c6gi2.A02());
                                    sQLiteDatabaseA0F5.update("threads", contentValuesA0A2, c6gi2.A01(), c6gi2.A02());
                                }
                                sQLiteDatabaseA0F4.setTransactionSuccessful();
                                AbstractC058503g.A03(sQLiteDatabaseA0F4, 1063390949);
                            } catch (SQLException e) {
                                A08(e);
                                throw C0RU.createAndThrow();
                            }
                        } catch (Throwable th) {
                            AbstractC058503g.A03(sQLiteDatabaseA0F4, -1509298334);
                            throw th;
                        }
                    }
                } else if (num == C0RG.A0C) {
                    C63V c63v = new C63V();
                    C4GG it3 = immutableList.iterator();
                    while (it3.hasNext()) {
                        MarkThreadFields markThreadFields4 = (MarkThreadFields) it3.next();
                        if (markThreadFields4.A07) {
                            EnumC28011By enumC28011By2 = markThreadFields4.A05;
                            if (enumC28011By2 == null) {
                                enumC28011By2 = EnumC28011By.A0M;
                            }
                            c63v.A04(enumC28011By2, markThreadFields4.A06);
                        }
                    }
                    ImmutableListMultimap immutableListMultimapA03 = c63v.A03();
                    C4GG it4 = ((ImmutableMultimap) immutableListMultimapA03).A01.keySet().iterator();
                    while (it4.hasNext()) {
                        EnumC28011By enumC28011By3 = (EnumC28011By) it4.next();
                        ImmutableList immutableListA0I = immutableListMultimapA03.A0I(enumC28011By3);
                        if (!immutableListA0I.isEmpty()) {
                            SQLiteDatabase sQLiteDatabaseA0F6 = AbstractC93754aD.A0F(c0m4);
                            C101154nt c101154ntA00 = AbstractC105354x7.A00(new C38171l0("folder", enumC28011By3.dbName), new C6GI("thread_key", immutableListA0I));
                            sQLiteDatabaseA0F6.delete("folders", c101154ntA00.A01(), c101154ntA00.A02());
                            C101084nm c101084nmA01 = A01(this);
                            synchronized (c101084nmA01) {
                                try {
                                    if (AbstractC93764aE.A1F() && enumC28011By3 == EnumC28011By.A0M) {
                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append(enumC28011By3.dbName);
                                        C101084nm.A04(C101084nm.A02(null, c101084nmA01, null, "removeThreadsFromFolderInDb", AnonymousClass001.A0Z(immutableListA0I, ", threadKeys=", sbA0k), false), c101084nmA01);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }
                }
                C4GG it5 = markThreadsParams.A01.iterator();
                while (it5.hasNext()) {
                    ThreadSummary threadSummaryA0D = A00(this.A03).A0D((ThreadKey) it5.next());
                    if (threadSummaryA0D != null) {
                        A0E(this, threadSummaryA0D);
                    }
                }
                sQLiteDatabaseA0F.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabaseA0F, 917073729);
            } catch (SQLException e2) {
                A08(e2);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th3) {
            AbstractC058503g.A03(sQLiteDatabaseA0F, 1443365889);
            throw th3;
        }
    }

    public void A0W(ImmutableList immutableList) {
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(this.A0F);
        AbstractC058503g.A01(sQLiteDatabaseA0F, -997836896);
        try {
            try {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    ThreadUpdate threadUpdate = (ThreadUpdate) it.next();
                    ThreadSummary threadSummary = threadUpdate.A02;
                    if (threadSummary != null) {
                        A0G(threadSummary.A0i);
                        A0I(threadUpdate);
                    }
                }
                sQLiteDatabaseA0F.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabaseA0F, 684085051);
            } catch (SQLException e) {
                A08(e);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseA0F, 804529864);
            throw th;
        }
    }
}

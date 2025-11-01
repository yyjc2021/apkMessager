package p000X;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.util.ExifOrientation;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.magicwords.model.MagicWordRange;
import com.facebook.messaging.memories.messagecontext.MemoryMessageContext;
import com.facebook.messaging.memories.share.MemoryShareMetadata;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.FailedToSendMessageNotification;
import com.facebook.messaging.powerups.model.MessagePowerup;
import com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.common.data.XMAInformTreatmentParams;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservable;
import com.facebook.msys.mca.MailboxSDKAttachmentPreview;
import com.facebook.msys.mca.MailboxSDKVideoAttachment;
import com.facebook.msys.mca.MailboxSDKVideoAttachmentMessageOptionalParams;
import com.facebook.msys.mca.MailboxSDKVideoSource;
import com.facebook.msys.mci.Attachment;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.mci.PlatformLogger;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TraceInfo;
import com.facebook.msys.mci.VideoEdits;
import com.facebook.orca.R;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.sdk.mca.MailboxSDK$MagicWords;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;
import com.facebook.sdk.mca.MailboxSDK$MentionsParams;
import com.facebook.sdk.mca.MailboxSDK$Reply;
import com.facebook.sdk.mca.MailboxSDK$SendTextMessageOptionalParams;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.send.metadata.AiBotMessageQPLLogMetadata;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.facebook.xapp.messaging.threadview.model.imagine.ImagineMetadata;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GTG {
    public Context A00;
    public FbUserSession A01;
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
    public C0M4 A0U;
    public C0M4 A0V;
    public C0M4 A0W;
    public C0M4 A0X;
    public C0M4 A0Y;
    public C0M4 A0Z;
    public C0M4 A0a;
    public Random A0b;

    /* JADX WARN: Removed duplicated region for block: B:73:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Attachment A00(MediaResource mediaResource, int i, long j) throws Throwable {
        String str;
        boolean z;
        Integer numValueOf;
        String strJoin;
        String strA09 = A09(mediaResource);
        File fileA0G = AnonymousClass001.A0G(strA09);
        if (!fileA0G.exists()) {
            throw new FileNotFoundException(AbstractC10760Rg.A0Z("Local file for photo send can't be found ", strA09));
        }
        this.A0X.get();
        String strA0j = AbstractC93744aC.A0j();
        String str2 = mediaResource.A0y;
        String string = (i == 5 || i == 4 || i == 14 || i == 9) ? mediaResource.A0G.toString() : strA09;
        if (i == 4 || i == 9 || i == 2 || i == 8) {
            Uri uri = mediaResource.A0F;
            str = "image/*";
            if (uri != null) {
                strA09 = uri.toString();
            }
        } else {
            str = str2;
        }
        ExifOrientation exifOrientation = mediaResource.A0H;
        if (exifOrientation == ExifOrientation.A07 || exifOrientation == ExifOrientation.A06 || exifOrientation == ExifOrientation.A08) {
            z = true;
        } else {
            z = false;
            if (exifOrientation == ExifOrientation.A09) {
            }
        }
        WaveformData waveformData = mediaResource.A0a;
        if (waveformData != null) {
            ImmutableList immutableList = waveformData.A01;
            C24750yX.A0G(immutableList, 0);
            strJoin = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, immutableList);
            C24750yX.A0C(strJoin);
            numValueOf = Integer.valueOf(waveformData.A00);
        } else {
            numValueOf = null;
            strJoin = null;
        }
        Attachment attachment = Attachment.$redex_init_class;
        Long lA0l = C18N.A0l(i);
        String name = fileA0G.getName();
        Long lValueOf = Long.valueOf(fileA0G.length());
        Long lValueOf2 = Long.valueOf(j);
        Long lValueOf3 = Long.valueOf(mediaResource.A08);
        Long lA0l2 = C18N.A0l(z ? mediaResource.A00 : mediaResource.A04);
        Long lA0l3 = C18N.A0l(z ? mediaResource.A04 : mediaResource.A00);
        String path = fileA0G.getPath();
        Long lValueOf4 = Long.valueOf(AbstractC93754aD.A07(mediaResource.A16 ? 1 : 0));
        Integer num = mediaResource.A0f;
        boolean z2 = mediaResource.A1D;
        Attachment attachment2 = new Attachment();
        C1RM.A00(strA0j);
        C1RM.A00(strA0j);
        C1RM.A00(lA0l);
        C1RM.A00(lValueOf2);
        attachment2.mNativeHolder = Attachment.initNativeHolder(strA0j, strA0j, lA0l, name, lValueOf, null, lValueOf2, true, false, string, str2, lValueOf3, strA09, str, null, lA0l2, lA0l3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, path, null, null, null, strJoin, numValueOf, lValueOf4, num, z2, null, null, null, null, null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return attachment2;
    }

    public static MailboxSDK$Reply A01(C34328GIk c34328GIk, String str) {
        String str2 = c34328GIk.A02;
        Integer num = c34328GIk.A00;
        MailboxSDK$Reply mailboxSDK$Reply = new MailboxSDK$Reply(str);
        mailboxSDK$Reply.replySourceType = num;
        mailboxSDK$Reply.replyType = null;
        mailboxSDK$Reply.replySourceAttachmentId = str2;
        return mailboxSDK$Reply;
    }

    public static C877146l A02(GTG gtg) {
        return (C877146l) gtg.A0I.get();
    }

    public static C5WG A03(GTG gtg) {
        return (C5WG) gtg.A0a.get();
    }

    private Integer A04(Message message) {
        String strA1A;
        ImmutableMap immutableMap = message.A1B;
        if (immutableMap == null || (strA1A = AbstractC165607oQ.A1A(immutableMap, "hot_emoji_size")) == null) {
            return null;
        }
        return Integer.valueOf(strA1A.equals(EnumC1283562n.A02.textSize) ? 3 : ECH.A00(strA1A.equals(EnumC1283562n.A03.textSize) ? 1 : 0));
    }

    public static Integer A05(GTG gtg, C51R c51r) {
        gtg.A0B.get();
        return Integer.valueOf(c51r.f380id);
    }

    public static Long A06(Message message) {
        String str = message.A1g;
        if (str != null) {
            return C18O.A0c(str);
        }
        return null;
    }

    private String A07(Message message) {
        StringBuilder sbA0k;
        String str;
        ImmutableMap immutableMap = message.A1B;
        String strA0B = ((C55592e6) this.A02.get()).A0B(ZonePolicy.A0C);
        String strA00 = AbstractC93724aA.A00(1242);
        if (immutableMap.containsKey(strA00) && Boolean.parseBoolean(AbstractC165607oQ.A1A(immutableMap, strA00))) {
            sbA0k = AnonymousClass001.A0k();
            str = "bubbles;";
        } else {
            String strA002 = AbstractC93724aA.A00(1243);
            if (!immutableMap.containsKey(strA002) || !Boolean.parseBoolean(AbstractC165607oQ.A1A(immutableMap, strA002))) {
                return strA0B;
            }
            sbA0k = AnonymousClass001.A0k();
            str = "chatheads;";
        }
        return C18P.A0n(str, strA0B, sbA0k);
    }

    private String A08(Message message, int i) {
        String str = message.A1r;
        if (!TextUtils.isEmpty(str)) {
            ((C105094wT) this.A0T.get()).A06(str, null, i, MapboxConstants.ANIMATION_DURATION_SHORT);
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x004e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String A09(MediaResource mediaResource) throws Throwable {
        Cursor cursorA01;
        Uri uri = mediaResource.A0G;
        Preconditions.checkNotNull(uri, "Attachment uri is Null");
        String path = uri.getPath();
        Preconditions.checkNotNull(path, "The path of attachment's uri is Null");
        if (GGQ.A01(uri) != C0RG.A01) {
            String string = null;
            string = null;
            string = null;
            string = null;
            Cursor cursor = null;
            if (GGQ.A01(uri) == C0RG.A00) {
                try {
                    cursorA01 = C09J.A01(this.A00.getContentResolver(), uri, null, null, null, null, -8979519);
                } catch (SecurityException unused) {
                    cursorA01 = null;
                } catch (Throwable th) {
                    th = th;
                }
                if (cursorA01 != null) {
                    try {
                        cursorA01.moveToFirst();
                        string = cursorA01.getString(0);
                    } catch (SecurityException unused2) {
                        if (cursorA01 != null) {
                            cursorA01.close();
                        }
                        if (string == null) {
                            return path;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorA01;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                    cursorA01.close();
                }
            }
            if (string == null) {
                return string;
            }
        }
        return path;
    }

    public static String A0A(String str, String str2) {
        try {
            if (AbstractC29281Ij.A0A(str2)) {
                return str;
            }
            C2L6 c2l6 = (C2L6) new C47P().A0S(str, C2L6.class);
            C2L6 c2l62 = (C2L6) new C47P().A0S(str2, C2L6.class);
            if (c2l62 == null || c2l6 == null) {
                return str;
            }
            c2l6._children.putAll(c2l62._children);
            str = c2l6.toString();
            return str;
        } catch (IOException e) {
            e.toString();
            return str;
        }
    }

    public static void A0B(Message message, GTG gtg, MailboxObservable mailboxObservable, int i) {
        mailboxObservable.addResultCallback(new EDK(message, gtg, i));
    }

    public static void A0C(Message message, GTG gtg, String str) {
        String str2;
        gtg.A08.get();
        if (!C18N.A1X(C1CO.A0A(gtg.A01), 2342158894733797716L) || (str2 = message.A1g) == null) {
            return;
        }
        ((MessagingPerformanceLogger) gtg.A0P.get()).A0q(str2, str);
    }

    private void A0D(Message message, String str) {
        String str2;
        this.A08.get();
        if (!C18N.A1X(C1CO.A0A(this.A01), 2342158894733797716L) || (str2 = message.A1g) == null) {
            return;
        }
        C0M4 c0m4 = this.A0P;
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c0m4.get();
        ThreadKey threadKey = message.A0V;
        long j = message.A02;
        C102184ps c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLogger);
        C102184ps.A01(c102184psA03, threadKey, str2, str, 5513931, j);
        if (j != 0) {
            c102184psA03.A07.put(str2, Long.valueOf(j));
            C102184ps.A01(c102184psA03, threadKey, str2, str, 231288954, j);
        }
        MessagingPerformanceLogger.A0G(messagingPerformanceLogger);
        ((MessagingPerformanceLogger) c0m4.get()).A0q(str2, "send_api_start");
    }

    public static void A0E(ThreadKey threadKey, GTG gtg, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2, String str3, String str4, boolean z) {
        if (str != null) {
            if (z || threadKey.A13()) {
                EnumC198429Yx enumC198429YxA01 = C81T.A01(interfaceC164647mX, threadKey.A13());
                AiBotMessageQPLLogMetadata aiBotMessageQPLLogMetadata = (AiBotMessageQPLLogMetadata) interfaceC164647mX.B09(C81C.A00);
                ((C141616ju) gtg.A03.get()).A06(threadKey, AnonymousClass001.A0K(), false, null, null, str, str2, str3, c51r.toString(), str4, String.valueOf(enumC198429YxA01), aiBotMessageQPLLogMetadata != null ? aiBotMessageQPLLogMetadata.A00 : false);
            }
        }
    }

    public static void A0F(ThreadKey threadKey, GTG gtg, String str) {
        C18N.A0I(gtg.A0A).DBJ("MsysSendMessage", str, 1);
        A0H(threadKey, "MsysSendMessage");
    }

    private void A0G(ThreadKey threadKey, IOException iOException, String str) {
        A0F(threadKey, this, iOException.getMessage() != null ? iOException.getMessage() : "An IO Exception has occurred");
        if (str != null) {
            ((C105094wT) this.A0T.get()).A06(str, null, 4, 151);
        }
        ((Go5) this.A0N.get()).Blq(new FailedToSendMessageNotification(threadKey, iOException instanceof FileNotFoundException ? C4IE.A04 : C4IE.A06));
    }

    public static void A0H(ThreadKey threadKey, String str) {
        C0NX c0nx = (C0NX) AbstractC272018e.A05(66216);
        C27U c27u = (C27U) C272118f.A01(16750);
        C31461Sv c31461Sv = (C31461Sv) C272118f.A01(67816);
        FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
        InterfaceC09250Jq interfaceC09250JqACl = c0nx.ACl(str, 752359525);
        interfaceC09250JqACl.A8c("TAG", "MsysFacebookMutationService");
        if (threadKey != null) {
            interfaceC09250JqACl.A8c("thread_type", threadKey.A06.toString());
        }
        ECL.A0I(fbNetworkManager, c31461Sv, c27u, interfaceC09250JqACl);
    }

    public static void A0I(GTG gtg, SettableFuture settableFuture, long j) {
        MailboxFeature mailboxFeature = (MailboxFeature) gtg.A0D.get();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, C35681Gye.A00(mailboxFeature, mailboxFutureImplA04, 7, j), false);
        mailboxFutureImplA04.addResultCallback(new ECr(settableFuture, 60));
    }

    public static void A0J(GTG gtg, String str, String str2) {
        if (str == null) {
            Preconditions.checkNotNull(str2);
        } else {
            C18960nH.A0E("MsysFacebookMutationService", str);
            A0F(null, gtg, str);
        }
    }

    private boolean A0K(Message message) {
        Capabilities capabilities;
        ThreadKey threadKey = message.A0V;
        if (threadKey == null || !threadKey.A1J() || (capabilities = message.A0i) == null || !capabilities.A00(223)) {
            return false;
        }
        return C18N.A1V(C1DO.A09, C53222Yx.A00((C53222Yx) this.A07.get()), 36318990785657663L);
    }

    public long A0L(String str, String str2, String str3, List list) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            builder.add((Object) C18O.A0c(C18N.A0Z(it).A0n.f3830id));
        }
        int iA00 = ECG.A00();
        AbstractC34434GRt.A00(iA00);
        AbstractC34434GRt.A01(iA00, "group_size", list.size());
        AbstractC34434GRt.A03(iA00, "is_optimistic_group", true);
        AbstractC34434GRt.A02(iA00, "group_type", C2M9.A0D.toString());
        try {
            C2S9 c2s9 = (C2S9) this.A0F.get();
            ImmutableList immutableListBuild = builder.build();
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c2s9.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new Gx4(c2s9, mailboxFutureImplA04, str, str2, str3, immutableListBuild), false);
            return AnonymousClass001.A07(((Future) mailboxFutureImplA04.addResultCallback(new C35632Gwh(iA00, 1, this))).get());
        } catch (InterruptedException | NullPointerException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }

    public BR2 A0M(Long l, String str, List list) {
        try {
            MailboxFeature mailboxFeature = (MailboxFeature) this.A0D.get();
            long jLongValue = l.longValue();
            PrivacyContext privacyContextA00 = ((C48272Au) this.A0V.get()).A00("Msgr_Mobile_GenAIBots");
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new GxU(mailboxFutureImplA04, list, mailboxFeature, privacyContextA00, str, 0, jLongValue), false);
            C34004Fzr c34004Fzr = (C34004Fzr) mailboxFutureImplA04.get();
            Number number = c34004Fzr.A01;
            long jLongValue2 = number != null ? number.longValue() : -1L;
            Boolean bool = c34004Fzr.A00;
            return new BR2(jLongValue2, 2, bool != null ? bool.booleanValue() : false);
        } catch (InterruptedException | NullPointerException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1043:0x0c74  */
    /* JADX WARN: Removed duplicated region for block: B:1047:0x0c83  */
    /* JADX WARN: Removed duplicated region for block: B:1121:0x0e53  */
    /* JADX WARN: Removed duplicated region for block: B:1128:0x0ebc A[Catch: all -> 0x0f65, TryCatch #2 {all -> 0x0f65, blocks: (B:1039:0x0c5a, B:1041:0x0c6c, B:1045:0x0c78, B:1048:0x0c85, B:1049:0x0c8a, B:1051:0x0c99, B:1054:0x0cad, B:1055:0x0cb8, B:1057:0x0cc2, B:1061:0x0cd4, B:1064:0x0cec, B:1065:0x0cf3, B:1067:0x0cf8, B:1069:0x0cff, B:1073:0x0d0b, B:1076:0x0d19, B:1079:0x0d27, B:1085:0x0d45, B:1086:0x0d53, B:1088:0x0d61, B:1090:0x0d9d, B:1091:0x0da2, B:1093:0x0da6, B:1094:0x0dab, B:1096:0x0dc2, B:1098:0x0dd7, B:1099:0x0dea, B:1101:0x0e1f, B:1102:0x0e23, B:1104:0x0e2b, B:1106:0x0e2f, B:1108:0x0e33, B:1113:0x0e41, B:1115:0x0e47, B:1117:0x0e4b, B:1119:0x0e4f, B:1122:0x0e54, B:1124:0x0e65, B:1126:0x0e8d, B:1128:0x0ebc, B:1129:0x0ec0, B:1111:0x0e3a, B:1131:0x0ed9, B:1133:0x0edf, B:1136:0x0ef1, B:1082:0x0d32, B:1060:0x0cd0, B:1139:0x0f5d), top: B:1347:0x0c5a, inners: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:1130:0x0ed6  */
    /* JADX WARN: Removed duplicated region for block: B:1135:0x0eef  */
    /* JADX WARN: Removed duplicated region for block: B:1160:0x105b  */
    /* JADX WARN: Removed duplicated region for block: B:1173:0x10f5  */
    /* JADX WARN: Removed duplicated region for block: B:1181:0x1128  */
    /* JADX WARN: Removed duplicated region for block: B:1185:0x1130 A[Catch: all -> 0x1508, TryCatch #5 {all -> 0x1508, blocks: (B:1169:0x10df, B:1171:0x10eb, B:1174:0x10f6, B:1177:0x110a, B:1179:0x1112, B:1185:0x1130, B:1188:0x113d, B:1190:0x1143, B:1191:0x114d, B:1193:0x115d, B:1195:0x1161, B:1197:0x1165, B:1200:0x1176, B:1202:0x1183, B:1203:0x118b, B:1205:0x1191, B:1222:0x11f2, B:1223:0x11f6, B:1224:0x11fb, B:1226:0x1209, B:1227:0x120e, B:1229:0x1212, B:1230:0x1217, B:1232:0x121d, B:1233:0x122d, B:1235:0x1231, B:1236:0x1236, B:1238:0x123a, B:1239:0x1246, B:1244:0x125a, B:1246:0x129c, B:1247:0x12c4, B:1249:0x12ca, B:1251:0x12de, B:1252:0x12f0, B:1254:0x1314, B:1256:0x131e, B:1261:0x1330, B:1263:0x1337, B:1265:0x1341, B:1268:0x134d, B:1270:0x1358, B:1272:0x135c, B:1274:0x1360, B:1277:0x1366, B:1279:0x136e, B:1281:0x1372, B:1283:0x1376, B:1286:0x137b, B:1288:0x1387, B:1258:0x1328, B:1260:0x132c, B:1290:0x1391, B:1292:0x13b9, B:1295:0x13c9, B:1297:0x1416, B:1298:0x141a, B:1300:0x144f, B:1302:0x147a, B:1305:0x148c, B:1243:0x1256, B:1206:0x11a4, B:1207:0x11ac, B:1209:0x11b2, B:1211:0x11ba, B:1213:0x11c4, B:1215:0x11ce, B:1216:0x11d8, B:1217:0x11dc, B:1220:0x11e3, B:1221:0x11ed, B:1308:0x14fe), top: B:1350:0x10df, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:1187:0x113b  */
    /* JADX WARN: Removed duplicated region for block: B:1276:0x1365  */
    /* JADX WARN: Removed duplicated region for block: B:1294:0x13c8  */
    /* JADX WARN: Removed duplicated region for block: B:1304:0x148a  */
    /* JADX WARN: Removed duplicated region for block: B:1320:0x1548  */
    /* JADX WARN: Removed duplicated region for block: B:1323:0x154f  */
    /* JADX WARN: Removed duplicated region for block: B:1328:0x1574 A[Catch: all -> 0x1636, TryCatch #12 {all -> 0x1636, blocks: (B:1312:0x151b, B:1314:0x1535, B:1316:0x153b, B:1318:0x1541, B:1321:0x1549, B:1326:0x1556, B:1328:0x1574, B:1329:0x158d, B:1331:0x1598, B:1332:0x15ed), top: B:1360:0x151b }] */
    /* JADX WARN: Removed duplicated region for block: B:1329:0x158d A[Catch: all -> 0x1636, TryCatch #12 {all -> 0x1636, blocks: (B:1312:0x151b, B:1314:0x1535, B:1316:0x153b, B:1318:0x1541, B:1321:0x1549, B:1326:0x1556, B:1328:0x1574, B:1329:0x158d, B:1331:0x1598, B:1332:0x15ed), top: B:1360:0x151b }] */
    /* JADX WARN: Removed duplicated region for block: B:833:0x062b A[Catch: all -> 0x06a5, TryCatch #3 {all -> 0x06a5, blocks: (B:771:0x0308, B:773:0x0314, B:775:0x031a, B:777:0x0326, B:778:0x032b, B:780:0x034b, B:782:0x0353, B:784:0x035f, B:785:0x0367, B:796:0x0404, B:798:0x042d, B:800:0x0431, B:801:0x0435, B:803:0x0459, B:804:0x046a, B:806:0x0479, B:808:0x047d, B:810:0x0481, B:811:0x048a, B:813:0x04b8, B:815:0x04bc, B:816:0x04c3, B:818:0x0501, B:786:0x03a6, B:788:0x03ae, B:790:0x03b6, B:791:0x03cb, B:793:0x03df, B:794:0x03f2, B:823:0x05d2, B:826:0x05f2, B:828:0x060b, B:830:0x0611, B:832:0x061d, B:845:0x0655, B:847:0x065d, B:851:0x066c, B:852:0x0672, B:833:0x062b, B:835:0x062f, B:837:0x0635, B:838:0x063c, B:839:0x0641, B:841:0x0645, B:843:0x064b, B:853:0x0692, B:854:0x06a4), top: B:1348:0x0308 }] */
    /* JADX WARN: Removed duplicated region for block: B:850:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:874:0x06e6 A[Catch: all -> 0x0783, TryCatch #1 {all -> 0x0783, blocks: (B:861:0x06bf, B:863:0x06c6, B:865:0x06ca, B:866:0x06ce, B:868:0x06d4, B:870:0x06da, B:879:0x06f7, B:886:0x070b, B:887:0x0710, B:889:0x0723, B:891:0x0765, B:893:0x0782, B:892:0x077c, B:874:0x06e6, B:876:0x06ee, B:880:0x06fc, B:860:0x06bd), top: B:1346:0x06bd }] */
    /* JADX WARN: Removed duplicated region for block: B:878:0x06f6 A[PHI: r4
      0x06f6: PHI (r4v86 java.lang.String) = (r4v84 java.lang.String), (r4v85 java.lang.String), (r4v87 java.lang.String) binds: [B:875:0x06ec, B:877:0x06f4, B:872:0x06e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:974:0x0965  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0N(Message message, FT8 ft8, C51R c51r, boolean z, boolean z2) {
        int i;
        MailboxSDK$MentionsParams mailboxSDK$MentionsParams;
        int i2;
        ImmutableList immutableListCopyOf;
        Uri uri;
        int i3;
        String str;
        String str2;
        int i4;
        Attachment attachmentA00;
        Attachment attachmentA002;
        String strJoin;
        Integer numValueOf;
        Uri uri2;
        String path;
        C34016G0h c34016G0h;
        PlatformMetadata platformMetadata;
        MailboxSDK$MentionsParams mailboxSDK$MentionsParams2;
        String str3;
        String str4;
        String str5;
        AbstractC38141kx abstractC38141kxA0G;
        MailboxSDK$Reply mailboxSDK$Reply;
        int iHashCode;
        Share share;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Integer numValueOf2;
        int i5;
        C02M.A05("MsysFacebookMutationService.sendMessageInternal", 132527786);
        try {
            ThreadKey threadKey = message.A0V;
            Preconditions.checkNotNull(threadKey, "Message threadKey is Null");
            if (threadKey.A0x() == 1) {
                C18N.A0I(this.A0A).DBJ("MsysSendMessageToInvalidFbid", AbstractC10760Rg.A0Z("Sending message to invalid fbid. Fbid is 1. threadKey=", threadKey.A0z()), 1);
                A0H(threadKey, "MsysSendMessageToInvalidFbid");
            }
            ImmutableList immutableList = message.A18;
            String str11 = message.A1g;
            if (str11 == null) {
                C18N.A0I(this.A0A).DBR("MsysLocalDataId", "Local data id not set in send path");
                A0H(threadKey, "MsysLocalDataId");
            } else if (immutableList.isEmpty()) {
                ((C83313tf) this.A0W.get()).A03(message);
            }
            if (z) {
                A0D(message, "Resend");
                C02M.A05("MsysFacebookMutationService.resendMessage", -233245908);
                try {
                    long jA0x = threadKey.A0x();
                    String str12 = message.A1f;
                    Preconditions.checkNotNull(str12, "Message id is Null");
                    String str13 = message.A1q;
                    Preconditions.checkNotNull(str13, "Message offlineThreadingId is Null");
                    C877146l c877146lA0L = C18O.A0L(this);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c877146lA0L.mMailboxApiHandleMetaProvider.ARm(0);
                    C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
                    int iA03 = AbstractC62092re.A03(c1070751eA07, "resendMessage");
                    C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new NsN(c1070751eA07, c877146lA0L, str13, str12, iA03, 1, jA0x), false), iA03);
                    c1070751eA07.addResultCallback(new ECr(this, 62));
                    i2 = 1428438512;
                    C02M.A00(i2);
                    C02M.A00(2122383173);
                } catch (Throwable th) {
                    th = th;
                    i = -210834903;
                    C02M.A00(i);
                    throw th;
                }
            }
            String str14 = message.A1b;
            if ((str14 != null && immutableList.isEmpty() && message.A1w == null) || ThreadKey.A0Y(message.A0T)) {
                A0D(message, "Forward");
                C02M.A05("MsysFacebookMutationService.forwardMessage", 194277610);
                try {
                    Preconditions.checkNotNull(str14, "Message copyMessageId is Null");
                    ThreadKey threadKey2 = message.A0T;
                    Preconditions.checkNotNull(threadKey2, "Message copyThreadKey is Null");
                    Long l = message.A1S;
                    Preconditions.checkNotNull(l, "Message copyTimestampMs is Null");
                    if (C2A7.A0G(message) || C2A7.A0F(message) || C2A7.A0c(message)) {
                        i5 = 4;
                        if (threadKey.A15()) {
                            int i6 = i5;
                            i5 = 15;
                            if (i6 == 1) {
                                i5 = 13;
                            }
                        }
                        String strA08 = A08(message, i5);
                        C30277EGf c30277EGf = C30277EGf.A00;
                        FbUserSession fbUserSession = this.A01;
                        String strA02 = c30277EGf.A02(fbUserSession, message);
                        String strA01 = A03(this).A01(C2A7.A04(message));
                        if (ThreadKey.A0Y(threadKey2)) {
                            this.A0R.get();
                            if (C62152rl.A00(fbUserSession)) {
                                LoggingOption loggingOptionA01 = C112735Qb.A01(A05(this, c51r), Integer.valueOf(i5), A06(message), strA08, A07(message), null);
                                C877146l c877146lA02 = A02(this);
                                C0M4 c0m4 = this.A0S;
                                c877146lA02.A0U(loggingOptionA01, null, l, ((C112785Qg) c0m4.get()).A01(threadKey2), ((C112785Qg) c0m4.get()).A01(threadKey), str14, strA02, null, strA01, null, false, message.A2J).A00(new EDK(message, this, 35));
                            } else {
                                C2S9 c2s9 = (C2S9) this.A0F.get();
                                long jA0x2 = threadKey.A0x();
                                String str15 = ((FbUserSessionImpl) fbUserSession).A00;
                                long jA0x3 = threadKey2.A0x();
                                long jLongValue = l.longValue();
                                int i7 = c51r.f380id;
                                Long lA06 = A06(message);
                                boolean z3 = message.A2J;
                                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c2s9.mMailboxApiHandleMetaProvider.ARm(0);
                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm2, new C35667Gxq(c2s9, mailboxFutureImplA04, lA06, str15, str14, strA08, strA02, strA01, i7, jA0x2, jA0x3, jLongValue, z3), false);
                                A0B(message, this, mailboxFutureImplA04, 39);
                            }
                        } else {
                            Preconditions.checkNotNull(threadKey2, "Message copyThreadKey is null");
                            Preconditions.checkNotNull(str14, "Message copyMessageId is null");
                            ((GBP) this.A0Y.get()).A01(message, c51r);
                        }
                        i2 = -1863372119;
                    } else {
                        i5 = 1;
                        if (C2A7.A0E(message)) {
                        }
                        if (threadKey.A15()) {
                        }
                        String strA082 = A08(message, i5);
                        C30277EGf c30277EGf2 = C30277EGf.A00;
                        FbUserSession fbUserSession2 = this.A01;
                        String strA022 = c30277EGf2.A02(fbUserSession2, message);
                        String strA012 = A03(this).A01(C2A7.A04(message));
                        if (ThreadKey.A0Y(threadKey2)) {
                        }
                        i2 = -1863372119;
                    }
                    C02M.A00(i2);
                    C02M.A00(2122383173);
                } catch (Throwable th2) {
                    th = th2;
                    i = 351486403;
                    C02M.A00(i);
                    throw th;
                }
            }
            if (immutableList.isEmpty()) {
                String str16 = message.A1w;
                if (str16 != null) {
                    A0D(message, "Sticker");
                    C02M.A05("MsysFacebookMutationService.sendStickerMessage", -1253995247);
                    try {
                        C34328GIk c34328GIkA00 = C34328GIk.A00(message);
                        String strA083 = A08(message, 4);
                        ImmutableMap immutableMap = message.A1C;
                        String strA1A = AbstractC165607oQ.A1A(immutableMap, AbstractC93724aA.A00(64));
                        String strA1A2 = AbstractC165607oQ.A1A(immutableMap, AbstractC93724aA.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS));
                        MailboxSDK$Reply mailboxSDK$Reply2 = null;
                        if (TextUtils.isEmpty(strA1A) || TextUtils.isEmpty(strA1A2)) {
                            strA1A = null;
                            numValueOf2 = null;
                        } else {
                            numValueOf2 = Integer.valueOf(strA1A2.equals(EnumC1283562n.A02.textSize) ? 3 : ECH.A00(strA1A2.equals(EnumC1283562n.A03.textSize) ? 1 : 0));
                        }
                        String strA013 = A03(this).A01(C2A7.A03(message));
                        this.A0R.get();
                        FbUserSession fbUserSession3 = this.A01;
                        if (C62152rl.A00(fbUserSession3)) {
                            LoggingOption loggingOptionA012 = C112735Qb.A01(A05(this, c51r), 4, A06(message), strA083, A07(message), null);
                            C877146l c877146lA022 = A02(this);
                            String strA0k = C18P.A0k(threadKey, this);
                            String strA13 = AbstractC93734aB.A13(message);
                            Long lA0c = C18O.A0c(str16);
                            String str17 = c34328GIkA00.A03;
                            if (str17 != null) {
                                String str18 = c34328GIkA00.A02;
                                Integer num = c34328GIkA00.A00;
                                Integer num2 = c34328GIkA00.A01;
                                mailboxSDK$Reply2 = new MailboxSDK$Reply(str17);
                                mailboxSDK$Reply2.replySourceType = num;
                                mailboxSDK$Reply2.replyType = num2;
                                mailboxSDK$Reply2.replySourceAttachmentId = str18;
                            }
                            Long lA0Z = C18O.A0Z();
                            String str19 = message.A1s;
                            MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions = new MailboxSDK$MediaSendOptions();
                            mailboxSDK$MediaSendOptions.shouldTranscode = true;
                            mailboxSDK$MediaSendOptions.sendByServer = true;
                            mailboxSDK$MediaSendOptions.shouldDedupe = false;
                            mailboxSDK$MediaSendOptions.useFilePathUpload = false;
                            mailboxSDK$MediaSendOptions.ephemeralMediaViewMode = lA0Z;
                            mailboxSDK$MediaSendOptions.platformToken = str19;
                            mailboxSDK$MediaSendOptions.powerUpStyle = null;
                            mailboxSDK$MediaSendOptions.performActionAsPage = false;
                            mailboxSDK$MediaSendOptions.isHD = false;
                            c877146lA022.A0O(loggingOptionA012, mailboxSDK$MediaSendOptions, mailboxSDK$Reply2, lA0c, numValueOf2, 0, 0, strA0k, strA13, strA1A, null).A00(new EDK(message, this, 34));
                        } else {
                            C2S9 c2s92 = (C2S9) this.A0F.get();
                            long jA0x4 = threadKey.A0x();
                            String str20 = ((FbUserSessionImpl) fbUserSession3).A00;
                            long j = Long.parseLong(str16);
                            String string = this.A00.getResources().getString(2132035646);
                            int i8 = c51r.f380id;
                            String str21 = message.A1s;
                            String str22 = c34328GIkA00.A03;
                            String str23 = c34328GIkA00.A02;
                            Integer num3 = c34328GIkA00.A00;
                            Long lA062 = A06(message);
                            Integer num4 = c34328GIkA00.A01;
                            String strA07 = A07(message);
                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c2s92, 0);
                            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                            C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P, new C35675Gxy(c2s92, mailboxFutureImplA042, 1, numValueOf2, num3, lA062, num4, str20, strA1A, string, str21, str22, str23, strA083, strA07, strA013, i8, jA0x4, j, z2), false);
                            A0B(message, this, mailboxFutureImplA042, 42);
                        }
                        i2 = 1984253964;
                        C02M.A00(i2);
                        C02M.A00(2122383173);
                    } catch (Throwable th3) {
                        th = th3;
                        i = -1830474951;
                        C02M.A00(i);
                        throw th;
                    }
                }
                SentShareAttachment sentShareAttachment = message.A0S;
                if ((sentShareAttachment != null && sentShareAttachment.A01 != FLS.A03) || message.A1a != null) {
                    A0D(message, "Share");
                    C02M.A05("MsysFacebookMutationService.sendShareMessage", 611828219);
                    if (sentShareAttachment == null) {
                        share = null;
                    } else {
                        try {
                            share = sentShareAttachment.A02;
                        } catch (Throwable th4) {
                            th = th4;
                            i = 635728348;
                            C02M.A00(i);
                            throw th;
                        }
                    }
                    if (share != null) {
                        XMAInformTreatmentParams xMAInformTreatmentParams = share.A01;
                        if (xMAInformTreatmentParams != null) {
                            str7 = xMAInformTreatmentParams.A01;
                            str8 = xMAInformTreatmentParams.A00;
                        } else {
                            str7 = null;
                            str8 = null;
                        }
                        if (TextUtils.isEmpty(str7) || TextUtils.isEmpty(str8)) {
                            str10 = share.A0B;
                            if (TextUtils.isEmpty(str10)) {
                                str10 = share.A0H;
                                String str24 = TextUtils.isEmpty(str10) ? null : str10;
                                str9 = share.A0E;
                                str6 = str24;
                            }
                        } else {
                            str10 = share.A0H;
                            if (!TextUtils.isEmpty(str10)) {
                            }
                            str9 = share.A0E;
                            str6 = str24;
                        }
                        C02M.A00(i2);
                        C02M.A00(2122383173);
                    }
                    String str25 = message.A1a;
                    str6 = null;
                    if (str25 != null) {
                        str6 = str25;
                        str7 = null;
                    } else {
                        str7 = null;
                    }
                    str8 = null;
                    str9 = null;
                    if (str6 == null) {
                        A0F(threadKey, this, "No attachment id to share");
                    }
                    String strA084 = A08(message, 4);
                    String strA014 = A03(this).A01(C2A7.A05(message));
                    if (str6 == null) {
                        if (sentShareAttachment == null) {
                            throw AnonymousClass001.A0q("Cannot figure out what to share");
                        }
                        throw AnonymousClass001.A0q(AbstractC10760Rg.A0k("Share ", sentShareAttachment.A01.name(), C18M.A00(623)));
                    }
                    C2S9 c2s93 = (C2S9) this.A0F.get();
                    long jA0x5 = threadKey.A0x();
                    String str26 = ((FbUserSessionImpl) this.A01).A00;
                    String strA132 = AbstractC93734aB.A13(message);
                    int i9 = c51r.f380id;
                    Long lA063 = A06(message);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c2s93, 0);
                    MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                    C18P.A1A(mailboxFutureImplA043, interfaceExecutorC879147rA0P2, new C35669Gxs(c2s93, mailboxFutureImplA043, 0, lA063, str26, strA132, str6, strA084, str7, str8, str9, strA014, i9, jA0x5), false);
                    A0B(message, this, mailboxFutureImplA043, 40);
                    i2 = -1074887224;
                    C02M.A00(i2);
                    C02M.A00(2122383173);
                }
                this.A0R.get();
                if (C18N.A1X(C1CO.A0B(this.A01, 0), 36318406664140633L) && A04(message) != null) {
                    A0D(message, "HotEmoji");
                    C02M.A05("MsysFacebookMutationService.sendHotEmojiMessageViaSDK", -689538552);
                    try {
                        Preconditions.checkNotNull(A04(message), "Hot emoji size is Null");
                        C34328GIk c34328GIkA002 = C34328GIk.A00(message);
                        String str27 = c34328GIkA002.A03;
                        if (str27 != null) {
                            mailboxSDK$Reply = new MailboxSDK$Reply(str27);
                            mailboxSDK$Reply.replySourceType = c34328GIkA002.A00;
                        } else {
                            mailboxSDK$Reply = null;
                        }
                        String strA085 = A08(message, 1);
                        String str28 = message.A1q;
                        if (str28 == null) {
                            iHashCode = 0;
                        } else {
                            iHashCode = str28.hashCode();
                            if (iHashCode != 0) {
                                FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(this.A01, Integer.valueOf(iHashCode));
                                if (fBFOAMessagingSendToSentLoggerA00 != null) {
                                    fBFOAMessagingSendToSentLoggerA00.onLogAppApiEntry("MsysFacebookMutationService");
                                }
                            }
                        }
                        A02(this).A0S(C112735Qb.A00(null, A05(this, c51r), 1, A06(message), Integer.valueOf(iHashCode), strA085, A07(message), null), mailboxSDK$Reply, C18P.A0k(threadKey, this), null, A04(message).intValue()).A00(new EEI(this.A0b.nextInt(), 3, this, message));
                        i2 = -1941972341;
                        C02M.A00(i2);
                        C02M.A00(2122383173);
                    } catch (Throwable th5) {
                        th = th5;
                        i = -1056203236;
                        C02M.A00(i);
                        throw th;
                    }
                }
                A0D(message, "Text");
                C02M.A05("MsysFacebookMutationService.sendTextMessage", 1667603143);
                try {
                    String strA133 = AbstractC93734aB.A13(message);
                    if (strA133 == null || strA133.isEmpty()) {
                        String str29 = strA133 == null ? StrictModeDI.empty : LigerHttpResponseHandler.DEFAULT_REASON;
                        C4DA c4daA00 = C82883ss.A00((C82883ss) this.A0L.get(), message);
                        StringBuilder sb = new StringBuilder("[");
                        ImmutableList immutableList2 = message.A10;
                        int size = immutableList2.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            com.facebook.messaging.model.attachment.Attachment attachmentA0j = ECF.A0j(immutableList2, i10);
                            sb.append("{id:");
                            sb.append(attachmentA0j.A0K);
                            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            if (attachmentA0j.A07 == null || attachmentA0j.A07.A03 == null) {
                                if (attachmentA0j.A05 != null && attachmentA0j.A05.A02 != null) {
                                    sb.append("local_url:");
                                    uri2 = attachmentA0j.A05.A02;
                                } else if (attachmentA0j.A08 != null && attachmentA0j.A08.A0B != null) {
                                    sb.append("local_url:");
                                    uri2 = attachmentA0j.A08.A0B;
                                }
                                path = uri2.getPath();
                                sb.append(path == null && (path.startsWith("/") || path.startsWith(C18M.A00(431))));
                                sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            } else {
                                AttachmentImageMap attachmentImageMap = attachmentA0j.A07.A03;
                                C2d6 c2d6 = C2d6.A02;
                                if (attachmentImageMap.A00(c2d6) != null) {
                                    sb.append("local_url:");
                                    path = attachmentA0j.A07.A03.A00(c2d6).A02;
                                }
                                if (path == null) {
                                    sb.append(path == null && (path.startsWith("/") || path.startsWith(C18M.A00(431))));
                                    sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                }
                            }
                            sb.append("fname:");
                            sb.append(attachmentA0j.A0I);
                            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sb.append("fsize:");
                            sb.append(attachmentA0j.A00);
                            sb.append("}");
                        }
                        throw AnonymousClass001.A0L(Strings.lenientFormat("Message text is %s - threadkey %s, message type %s, attachment %s", str29, threadKey, c4daA00, AnonymousClass001.A0e("]", sb)));
                    }
                    C34327GIj c34327GIjA00 = C34327GIj.A00(message);
                    C34328GIk c34328GIkA003 = C34328GIk.A00(message);
                    ImmutableList immutableList3 = message.A13;
                    if (immutableList3 == null) {
                        c34016G0h = new C34016G0h();
                    } else {
                        c34016G0h = new C34016G0h();
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        int size2 = immutableList3.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            MagicWordRange magicWordRange = (MagicWordRange) immutableList3.get(i11);
                            AnonymousClass001.A1J(arrayListA0t, magicWordRange.A01);
                            AnonymousClass001.A1J(arrayListA0t2, magicWordRange.A00);
                        }
                        c34016G0h.A01 = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t);
                        c34016G0h.A00 = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t2);
                    }
                    int iNextInt = this.A0b.nextInt();
                    C18N.A0V(this.A0Z).markerStart(52832466, iNextInt);
                    String strA0A = message.A1s;
                    ImmutableMap immutableMap2 = message.A1D;
                    EnumC113895Vy enumC113895Vy = EnumC113895Vy.A0B;
                    if (immutableMap2.containsKey(enumC113895Vy)) {
                        PlatformMetadata platformMetadata2 = (PlatformMetadata) immutableMap2.get(enumC113895Vy);
                        if (platformMetadata2 != null && (abstractC38141kxA0G = platformMetadata2.A02().A0G("payload")) != null) {
                            strA0A = A0A(abstractC38141kxA0G.A0L(), strA0A);
                        }
                    } else {
                        EnumC113895Vy enumC113895Vy2 = EnumC113895Vy.A0A;
                        if (immutableMap2.containsKey(enumC113895Vy2) && (platformMetadata = (PlatformMetadata) immutableMap2.get(enumC113895Vy2)) != null) {
                            strA0A = A0A(AbstractC10760Rg.A0k("{\"postback\":", platformMetadata.A02().A0L(), "}"), strA0A);
                        }
                    }
                    String strA086 = A08(message, 1);
                    A06(message);
                    C5W2 c5w2A04 = C2A7.A04(message);
                    MailboxSDK$Reply mailboxSDK$Reply3 = null;
                    String strA0e = C18O.A0e();
                    String strA1A3 = AbstractC165607oQ.A1A(message.A1B, "message_grouped_message_group_id");
                    C5W4 c5w4 = (C5W4) this.A0M.get();
                    FbUserSession fbUserSession4 = this.A01;
                    C5W5 c5w5 = new C5W5();
                    C24750yX.A0G(fbUserSession4, 1);
                    C35883H5v c35883H5v = new C35883H5v();
                    c35883H5v.A00 = fbUserSession4;
                    c35883H5v.A01 = C273518x.A00(66526);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String strA00 = c5w4.A00(fbUserSession4, threadKey, null, c5w2A04, strA0e, Arrays.asList(c5w5, c35883H5v));
                    G00 g00A00 = GRJ.A00(this.A00, fbUserSession4, threadKey);
                    this.A0R.get();
                    if (C1CO.A0C(36318406664140633L)) {
                        String str30 = message.A1q;
                        LoggingOption loggingOptionA00 = C112735Qb.A00(null, A05(this, c51r), 1, A06(message), Integer.valueOf(str30 != null ? str30.hashCode() : 0), strA086, A07(message), null);
                        String str31 = c34328GIkA003.A03;
                        if (str31 != null) {
                            mailboxSDK$Reply3 = new MailboxSDK$Reply(str31);
                            mailboxSDK$Reply3.replySourceAttachmentId = c34328GIkA003.A02;
                            mailboxSDK$Reply3.replySourceType = c34328GIkA003.A00;
                            mailboxSDK$Reply3.replyType = c34328GIkA003.A01;
                        }
                        MailboxSDK$SendTextMessageOptionalParams mailboxSDK$SendTextMessageOptionalParams = new MailboxSDK$SendTextMessageOptionalParams();
                        mailboxSDK$SendTextMessageOptionalParams.platformToken = strA0A;
                        C34327GIj c34327GIjA002 = C34327GIj.A00(message);
                        String str32 = c34327GIjA002.A02;
                        if (str32 == null || (str4 = c34327GIjA002.A01) == null || (str5 = c34327GIjA002.A00) == null) {
                            mailboxSDK$MentionsParams2 = null;
                        } else {
                            mailboxSDK$MentionsParams2 = new MailboxSDK$MentionsParams(str32, str4, str5);
                            mailboxSDK$MentionsParams2.mentionTypes = c34327GIjA002.A03;
                        }
                        mailboxSDK$SendTextMessageOptionalParams.mentions = mailboxSDK$MentionsParams2;
                        mailboxSDK$SendTextMessageOptionalParams.reply = mailboxSDK$Reply3;
                        mailboxSDK$SendTextMessageOptionalParams.powerUpStyle = Integer.valueOf(message.A0B().A00().serverConstant);
                        mailboxSDK$SendTextMessageOptionalParams.markRead = Boolean.valueOf(z2);
                        mailboxSDK$SendTextMessageOptionalParams.readonlyMetadata = A03(this).A01(c5w2A04);
                        mailboxSDK$SendTextMessageOptionalParams.dataclassParams = strA00;
                        String str33 = c34016G0h.A01;
                        if (str33 != null && (str3 = c34016G0h.A00) != null) {
                            mailboxSDK$SendTextMessageOptionalParams.magicWords = new MailboxSDK$MagicWords(str33, str3);
                        }
                        mailboxSDK$SendTextMessageOptionalParams.threadFbid = String.valueOf(g00A00.A00);
                        mailboxSDK$SendTextMessageOptionalParams.threadType = threadKey.A06.toString();
                        mailboxSDK$SendTextMessageOptionalParams.blockedByOtids = message.A11;
                        C18O.A0L(this).A0T(loggingOptionA00, mailboxSDK$SendTextMessageOptionalParams, C18P.A0k(threadKey, this), strA133).A00(new C35686Gyj(message, c34327GIjA00, this, c51r, c5w2A04, strA1A3, strA0e, iNextInt, 1));
                    } else {
                        String strValueOf = String.valueOf(Math.random());
                        PlatformLogger.platformEventStructuredLoggerFBNStartOpenBeagleS2SEvent(strValueOf);
                        PlatformLogger.platformEventStructuredLoggerThreadFBIdAnnotationWithAliasId(strValueOf, String.valueOf(g00A00.A00));
                        C2S9 c2s94 = (C2S9) this.A0F.get();
                        String string2 = threadKey.A06.toString();
                        long jA0x6 = threadKey.A0x();
                        String str34 = ((FbUserSessionImpl) fbUserSession4).A00;
                        int i12 = c51r.f380id;
                        String str35 = c34327GIjA00.A02;
                        String str36 = c34327GIjA00.A01;
                        String str37 = c34327GIjA00.A00;
                        String str38 = c34327GIjA00.A03;
                        String str39 = c34328GIkA003.A03;
                        String str40 = c34328GIkA003.A02;
                        Integer num5 = c34328GIkA003.A00;
                        Integer numValueOf3 = Integer.valueOf(message.A0B().A00().serverConstant);
                        String str41 = c34016G0h.A01;
                        String str42 = c34016G0h.A00;
                        Long lA064 = A06(message);
                        Integer numA04 = A04(message);
                        Integer num6 = c34328GIkA003.A01;
                        String strA072 = A07(message);
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        String strA015 = A03(this).A01(C2A7.A04(message));
                        ImmutableList immutableList4 = message.A11;
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P3 = C18N.A0P(c2s94, 0);
                        MailboxFutureImpl mailboxFutureImplA044 = AbstractC62092re.A04(interfaceExecutorC879147rA0P3);
                        C18P.A1A(mailboxFutureImplA044, interfaceExecutorC879147rA0P3, new Gy4(c2s94, mailboxFutureImplA044, boolValueOf, 1, num5, numValueOf3, lA064, numA04, num6, string2, strValueOf, str34, strA133, strA0A, str35, str36, str37, str38, str39, str40, str41, str42, strA086, strA072, strA00, strA015, immutableList4, i12, jA0x6), false);
                        mailboxFutureImplA044.addResultCallback(new C35686Gyj(message, c34327GIjA00, this, c51r, c5w2A04, strA1A3, strA0e, iNextInt, 2));
                    }
                    i2 = -2064783734;
                    C02M.A00(i2);
                    C02M.A00(2122383173);
                } catch (Throwable th6) {
                    th = th6;
                    i = 365746839;
                    C02M.A00(i);
                    throw th;
                }
            }
            MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList, 0);
            if (str11 != null) {
                ((C83313tf) this.A0W.get()).A03(message);
            } else {
                C18N.A0I(this.A0A).DBR("MsysLocalDataId", "Local data id not set in send path");
                A0H(threadKey, "MsysLocalDataId");
            }
            MediaUploadResult mediaUploadResult = mediaResourceA0r.A0U;
            if (mediaUploadResult != null && mediaUploadResult.A08 != null) {
                A0D(message, "ForwardAttachment");
                C02M.A05("MsysFacebookMutationService.sendForwardAttachmentMessage", 161878317);
                try {
                    Preconditions.checkNotNull(AbstractC93734aB.A0r(immutableList, 0).A0U, "Message attachment result is Null");
                    String str43 = AbstractC93734aB.A0r(immutableList, 0).A0U.A08;
                    Preconditions.checkNotNull(str43, "attachment mediaFbid is Null");
                    String strA087 = A08(message, 4);
                    C2S9 c2s95 = (C2S9) this.A0F.get();
                    long jA0x7 = threadKey.A0x();
                    String str44 = ((FbUserSessionImpl) this.A01).A00;
                    String strA134 = AbstractC93734aB.A13(message);
                    int i13 = c51r.f380id;
                    Long lA065 = A06(message);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P4 = C18N.A0P(c2s95, 0);
                    MailboxFutureImpl mailboxFutureImplA045 = AbstractC62092re.A04(interfaceExecutorC879147rA0P4);
                    C18P.A1A(mailboxFutureImplA045, interfaceExecutorC879147rA0P4, new C35669Gxs(c2s95, mailboxFutureImplA045, 0, lA065, str44, strA134, str43, strA087, null, null, null, null, i13, jA0x7), false);
                    A0B(message, this, mailboxFutureImplA045, 41);
                    i2 = -1565950321;
                    C02M.A00(i2);
                    C02M.A00(2122383173);
                } catch (Throwable th7) {
                    th = th7;
                    i = 1469601135;
                    C02M.A00(i);
                    throw th;
                }
            }
            C5VO c5vo = mediaResourceA0r.A0R;
            if (c5vo == C5VO.A0G || c5vo == C5VO.A03 || c5vo == C5VO.A08) {
                if (mediaResourceA0r.A0t != null) {
                    A0D(message, "Gif");
                    C02M.A05("MsysFacebookMutationService.sendGifMessageInternal", 1662406656);
                    try {
                        MediaResource mediaResourceA0r2 = AbstractC93734aB.A0r(immutableList, 0);
                        Preconditions.checkNotNull(mediaResourceA0r2, "Message sentMediaAttachments is Null");
                        Uri uri3 = mediaResourceA0r2.A0G;
                        String string3 = uri3.toString();
                        long jA0x8 = threadKey.A0x();
                        C34328GIk c34328GIkA004 = C34328GIk.A00(message);
                        ContentAppAttribution contentAppAttribution = mediaResourceA0r2.A0J;
                        if (contentAppAttribution != null) {
                            String str45 = contentAppAttribution.A04;
                            long j2 = !TextUtils.isEmpty(str45) ? Long.parseLong(str45) : 0L;
                            String strA088 = A08(message, 4);
                            String strA016 = A03(this).A01(C2A7.A02(message));
                            this.A0R.get();
                            if (C62152rl.A00(this.A01)) {
                                C877146l c877146lA023 = A02(this);
                                String strA0k2 = C18P.A0k(threadKey, this);
                                String strA135 = AbstractC93734aB.A13(message);
                                Long lValueOf = Long.valueOf(j2);
                                String str46 = mediaResourceA0r2.A0y;
                                Integer numValueOf4 = Integer.valueOf(mediaResourceA0r2.A00);
                                Integer numValueOf5 = Integer.valueOf(mediaResourceA0r2.A04);
                                String str47 = c34328GIkA004.A03;
                                TraceInfo traceInfo = null;
                                MailboxSDK$Reply mailboxSDK$ReplyA01 = str47 != null ? A01(c34328GIkA004, str47) : null;
                                String str48 = message.A1s;
                                MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions2 = new MailboxSDK$MediaSendOptions();
                                mailboxSDK$MediaSendOptions2.shouldTranscode = false;
                                mailboxSDK$MediaSendOptions2.sendByServer = false;
                                mailboxSDK$MediaSendOptions2.shouldDedupe = false;
                                mailboxSDK$MediaSendOptions2.useFilePathUpload = false;
                                mailboxSDK$MediaSendOptions2.ephemeralMediaViewMode = 0L;
                                mailboxSDK$MediaSendOptions2.platformToken = str48;
                                mailboxSDK$MediaSendOptions2.powerUpStyle = null;
                                mailboxSDK$MediaSendOptions2.performActionAsPage = false;
                                mailboxSDK$MediaSendOptions2.isHD = false;
                                LoggingOption loggingOption = LoggingOption.$redex_init_class;
                                Integer numValueOf6 = Integer.valueOf(c51r.f380id);
                                if (strA088 != null) {
                                    TraceInfo traceInfo2 = TraceInfo.$redex_init_class;
                                    traceInfo = new TraceInfo(4, strA088);
                                }
                                c877146lA023.A0L(uri3, new LoggingOption(numValueOf6, traceInfo, A06(message), A07(message), null, null, false, null, null), mailboxSDK$MediaSendOptions2, mailboxSDK$ReplyA01, lValueOf, numValueOf4, numValueOf5, strA0k2, strA135, string3, str46, null, strA016).A00(new ECr(this, 58));
                            } else {
                                C877146l c877146lA0L2 = C18O.A0L(this);
                                String str49 = mediaResourceA0r2.A0y;
                                String str50 = str49;
                                if (str49 == null) {
                                    str50 = "";
                                }
                                int i14 = mediaResourceA0r2.A04;
                                int i15 = mediaResourceA0r2.A00;
                                int i16 = c51r.f380id;
                                String str51 = message.A1s;
                                String str52 = c34328GIkA004.A03;
                                String str53 = c34328GIkA004.A02;
                                Integer num7 = c34328GIkA004.A00;
                                Long lA066 = A06(message);
                                String strA073 = A07(message);
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P5 = C18N.A0P(c877146lA0L2, 0);
                                C1070751e c1070751eA072 = AbstractC62092re.A07(interfaceExecutorC879147rA0P5);
                                int iA032 = AbstractC62092re.A03(c1070751eA072, "sendExternalAttachmentUrlMessage__DEPRECATED");
                                C18N.A1U(C18P.A1V(c1070751eA072, interfaceExecutorC879147rA0P5, new Gy0(c1070751eA072, c877146lA0L2, num7, 4, lA066, string3, string3, str50, string3, str49, str51, str52, str53, strA088, strA073, strA016, iA032, i14, i15, i16, jA0x8, j2), false), iA032);
                                c1070751eA072.addResultCallback(new ECr(this, 61));
                            }
                            i2 = -334190926;
                        }
                        C02M.A00(i2);
                        C02M.A00(2122383173);
                    } catch (Throwable th8) {
                        th = th8;
                        i = 78958127;
                        C02M.A00(i);
                        throw th;
                    }
                }
                A0D(message, "Photo");
                C02M.A05("MsysFacebookMutationService.sendPhotoMessageInternal", 949447411);
                try {
                    long jA0x9 = threadKey.A0x();
                    C34328GIk c34328GIkA005 = C34328GIk.A00(message);
                    if (ft8 != null) {
                        boolean z4 = null == C5QV.A1C.toString();
                        ImmutableList immutableList5 = C2A7.A06;
                        ImmutableMap immutableMap3 = message.A1B;
                        String strA002 = C18M.A00(479);
                        boolean zA1N = AnonymousClass001.A1N(immutableMap3.containsKey(strA002) ? 1 : 0);
                        if (z4) {
                            boolean z5 = zA1N ? false : true;
                            if (ft8 == null) {
                                boolean z6 = null == C5QV.A1C.toString();
                                MessagePowerup messagePowerupA0B = message.A0B();
                                Integer numValueOf7 = messagePowerupA0B != null ? Integer.valueOf(messagePowerupA0B.A00().serverConstant) : null;
                                String strA089 = A08(message, 4);
                                C34327GIj c34327GIjA003 = C34327GIj.A00(message);
                                String str54 = c34327GIjA003.A02;
                                if (str54 == null || (str = c34327GIjA003.A01) == null || (str2 = c34327GIjA003.A00) == null) {
                                    mailboxSDK$MentionsParams = null;
                                } else {
                                    mailboxSDK$MentionsParams = new MailboxSDK$MentionsParams(str54, str, str2);
                                    mailboxSDK$MentionsParams.mentionTypes = c34327GIjA003.A03;
                                }
                                try {
                                    A0C(message, this, "create_attachment_start");
                                    if (messagePowerupA0B.A00() != EnumC113145Sj.A0I) {
                                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                        Iterator<E> it = immutableList.iterator();
                                        while (it.hasNext()) {
                                            arrayListA0t3.add(A00(AbstractC93734aB.A0q(it), 14, arrayListA0t3.size()));
                                        }
                                        immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t3);
                                    } else {
                                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                        Iterator<E> it2 = immutableList.iterator();
                                        while (it2.hasNext()) {
                                            MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it2);
                                            String str55 = mediaResourceA0q.A0y;
                                            arrayListA0t4.add((str55 == null || !(str55.equals(EnumC118355hZ.A02.value) || str55.equals(EnumC118355hZ.A08.value))) ? A00(mediaResourceA0q, mediaResourceA0q.A16 ? 8 : 2, arrayListA0t4.size()) : A00(mediaResourceA0q, 3, arrayListA0t4.size()));
                                        }
                                        immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t4);
                                    }
                                    A0C(message, this, "create_attachment_end");
                                    C118365ha c118365ha = new C118365ha();
                                    c118365ha.A03("id");
                                    AIGeneratedMetadata aIGeneratedMetadata = message.A0n;
                                    if (aIGeneratedMetadata != null) {
                                        c118365ha.A01(C5WY.A00, aIGeneratedMetadata);
                                    }
                                    HighlightsTabMetadata highlightsTabMetadata = message.A0r;
                                    if (highlightsTabMetadata != null) {
                                        c118365ha.A01(C5WO.A00, highlightsTabMetadata);
                                    }
                                    if (immutableMap3.containsKey(strA002)) {
                                        c118365ha.A01(C5W9.A00, new C186368ps(PiB.A0E.toString(), 0));
                                    }
                                    WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata = message.A0x;
                                    if (wearablesAttributionMessageMetadata != null) {
                                        c118365ha.A01(C5WM.A00, wearablesAttributionMessageMetadata);
                                    }
                                    ImagineMetadata imagineMetadata = message.A0s;
                                    if (imagineMetadata != null) {
                                        c118365ha.A01(C118415hf.A00, new ImagineMetadata(imagineMetadata.A00));
                                    }
                                    C5WZ c5wz = new C5WZ(c118365ha);
                                    String strA0e2 = (threadKey.A13() || zA1N) ? C18O.A0e() : null;
                                    String strA1A4 = AbstractC165607oQ.A1A(immutableMap3, "message_grouped_message_group_id");
                                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                                    arrayListA0t5.add(new C118375hb());
                                    arrayListA0t5.add(C118385hc.A00);
                                    String strA003 = ((C5W4) this.A0M.get()).A00(this.A01, threadKey, null, c5wz, strA0e2, arrayListA0t5);
                                    this.A0R.get();
                                    if (C62152rl.A00(this.A01)) {
                                        ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                                        ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                                        ArrayList arrayListA0t8 = AnonymousClass001.A0t();
                                        ArrayList arrayListA0t9 = AnonymousClass001.A0t();
                                        ArrayList arrayListA0t10 = AnonymousClass001.A0t();
                                        ArrayList arrayListA0t11 = AnonymousClass001.A0t();
                                        ArrayList arrayListA0t12 = AnonymousClass001.A0t();
                                        ArrayList arrayListA0t13 = AnonymousClass001.A0t();
                                        ArrayList arrayListA0t14 = AnonymousClass001.A0t();
                                        Iterator<E> it3 = immutableList.iterator();
                                        while (it3.hasNext()) {
                                            MediaResource mediaResource = (MediaResource) it3.next();
                                            String strA09 = A09(mediaResource);
                                            File fileA0G = AnonymousClass001.A0G(strA09);
                                            if (!fileA0G.exists()) {
                                                A0G(threadKey, new FileNotFoundException(AbstractC10760Rg.A0Z("Local file for image send can't be found ", strA09)), strA089);
                                                i2 = 1857697681;
                                                break;
                                            }
                                            int i17 = mediaResource.A00;
                                            AnonymousClass001.A1J(arrayListA0t8, i17);
                                            int i18 = mediaResource.A04;
                                            AnonymousClass001.A1J(arrayListA0t9, i18);
                                            arrayListA0t6.add(fileA0G.getPath());
                                            String str56 = mediaResource.A0y;
                                            arrayListA0t7.add(str56);
                                            String strA092 = A09(mediaResource);
                                            if ((str56 == null || (!str56.equals(EnumC118355hZ.A02.value) && !str56.equals(EnumC118355hZ.A08.value))) && (uri = mediaResource.A0F) != null) {
                                                strA092 = uri.toString();
                                            }
                                            arrayListA0t10.add(strA092);
                                            if (str56 == null || (!str56.equals(EnumC118355hZ.A02.value) && !str56.equals(EnumC118355hZ.A08.value))) {
                                                str56 = "image/*";
                                            }
                                            arrayListA0t11.add(str56);
                                            ExifOrientation exifOrientation = mediaResource.A0H;
                                            ExifOrientation exifOrientation2 = ExifOrientation.A07;
                                            if (exifOrientation == exifOrientation2 || exifOrientation == ExifOrientation.A06 || exifOrientation == ExifOrientation.A08) {
                                                i3 = i18;
                                            } else {
                                                i3 = i17;
                                                if (exifOrientation == ExifOrientation.A09) {
                                                }
                                            }
                                            C18N.A1R(arrayListA0t12, i3);
                                            if (exifOrientation == exifOrientation2 || exifOrientation == ExifOrientation.A06 || exifOrientation == ExifOrientation.A08 || exifOrientation == ExifOrientation.A09) {
                                                i18 = i17;
                                            }
                                            C18N.A1R(arrayListA0t13, i18);
                                            C18N.A1R(arrayListA0t14, AbstractC93754aD.A07(mediaResource.A16 ? 1 : 0));
                                        }
                                        C113765Vi c113765ViA00 = A03(this).A00(c5wz);
                                        LoggingOption loggingOptionA013 = C112735Qb.A01(A05(this, c51r), 4, A06(message), strA089, A07(message), null);
                                        if (!immutableList.isEmpty()) {
                                            boolean z7 = AbstractC93734aB.A0r(immutableList, 0).A0Q.equals(EnumC113715Vc.A04);
                                            C877146l c877146lA024 = A02(this);
                                            String strA0k3 = C18P.A0k(threadKey, this);
                                            String strA136 = AbstractC93734aB.A13(message);
                                            Boolean boolValueOf2 = Boolean.valueOf(z5);
                                            Boolean boolA0q = AbstractC22353AkE.A0q(z6);
                                            Number number = (Number) arrayListA0t14.get(0);
                                            String str57 = message.A1s;
                                            Boolean boolValueOf3 = Boolean.valueOf(A0K(message));
                                            Boolean boolValueOf4 = Boolean.valueOf(z7);
                                            MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions3 = new MailboxSDK$MediaSendOptions();
                                            mailboxSDK$MediaSendOptions3.shouldTranscode = true;
                                            mailboxSDK$MediaSendOptions3.sendByServer = boolValueOf2;
                                            mailboxSDK$MediaSendOptions3.shouldDedupe = boolA0q;
                                            mailboxSDK$MediaSendOptions3.useFilePathUpload = false;
                                            mailboxSDK$MediaSendOptions3.ephemeralMediaViewMode = number;
                                            mailboxSDK$MediaSendOptions3.platformToken = str57;
                                            mailboxSDK$MediaSendOptions3.powerUpStyle = numValueOf7;
                                            mailboxSDK$MediaSendOptions3.performActionAsPage = boolValueOf3;
                                            mailboxSDK$MediaSendOptions3.isHD = boolValueOf4;
                                            String str58 = c34328GIkA005.A03;
                                            c877146lA024.A0N(c113765ViA00, loggingOptionA013, mailboxSDK$MediaSendOptions3, mailboxSDK$MentionsParams, str58 != null ? A01(c34328GIkA005, str58) : null, null, strA0k3, strA136, strA003, arrayListA0t6, arrayListA0t7, arrayListA0t8, arrayListA0t9, null, arrayListA0t10, arrayListA0t11, arrayListA0t12, arrayListA0t13).A00(new C35656Gxf(message, this, c51r, c5wz, strA1A4, strA0e2, 0, zA1N));
                                        }
                                    } else {
                                        String quantityString = this.A00.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120155, immutableList.size(), Integer.valueOf(immutableList.size()));
                                        String strA017 = A03(this).A01(c5wz);
                                        if (!immutableList.isEmpty()) {
                                            boolean z8 = AbstractC93734aB.A0r(immutableList, 0).A0Q.equals(EnumC113715Vc.A04);
                                            C877146l c877146lA025 = A02(this);
                                            String strA137 = AbstractC93734aB.A13(message);
                                            String str59 = c34328GIkA005.A03;
                                            String str60 = c34328GIkA005.A02;
                                            Integer num8 = c34328GIkA005.A00;
                                            int i19 = c51r.f380id;
                                            Long lA067 = A06(message);
                                            Integer num9 = c34328GIkA005.A01;
                                            String strA074 = A07(message);
                                            boolean zA0K = A0K(message);
                                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P6 = C18N.A0P(c877146lA025, 0);
                                            C1070751e c1070751eA073 = AbstractC62092re.A07(interfaceExecutorC879147rA0P6);
                                            int iA033 = AbstractC62092re.A03(c1070751eA073, "sendImageMessage__DEPRECATED");
                                            C18N.A1U(C18P.A1V(c1070751eA073, interfaceExecutorC879147rA0P6, new Gy1(c1070751eA073, mailboxSDK$MentionsParams, c877146lA025, num8, lA067, num9, numValueOf7, strA137, quantityString, str59, str60, message.A1s, strA089, strA074, strA003, strA017, immutableListCopyOf, iA033, i19, jA0x9, !z6, z5, zA0K, z8), false), iA033);
                                            c1070751eA073.addResultCallback(new C35656Gxf(message, this, c51r, c5wz, strA1A4, strA0e2, 1, zA1N));
                                        }
                                    }
                                    i2 = -1700324379;
                                } catch (IOException e) {
                                    A0G(threadKey, e, strA089);
                                    i2 = 944593295;
                                }
                            }
                        } else {
                            if (immutableList.size() == 1) {
                                this.A09.get();
                                if (C18N.A1X(C1CO.A0B(this.A01, 0), 2342162996425408375L)) {
                                }
                            }
                            if (ft8 == null) {
                            }
                        }
                    }
                    C02M.A00(i2);
                    C02M.A00(2122383173);
                } catch (Throwable th9) {
                    th = th9;
                    i = -518501636;
                    C02M.A00(i);
                    throw th;
                }
            }
            if (c5vo == C5VO.A0D) {
                MemoryShareMetadata memoryShareMetadata = mediaResourceA0r.A0I;
                C02M.A05("MsysFacebookMutationService.sendMemoriesMessageInternal", 2038890371);
                if (memoryShareMetadata != null) {
                    try {
                        long j3 = memoryShareMetadata.A01;
                        if (j3 != 0) {
                            C120065lK c120065lK = (C120065lK) this.A0K.get();
                            String strA138 = AbstractC93734aB.A13(message);
                            boolean z9 = !TextUtils.isEmpty(strA138);
                            boolean zA15 = threadKey.A15();
                            long j4 = z9 ? 19L : 7L;
                            int iOrdinal = c51r.ordinal();
                            long j5 = iOrdinal != 469 ? iOrdinal != 467 ? iOrdinal != 468 ? iOrdinal != 470 ? 6L : 5L : 4L : 0L : 1L;
                            if (!zA15 || c120065lK.A01) {
                                PrivacyContext privacyContext = c120065lK.A00;
                                String str61 = memoryShareMetadata.A04;
                                if (zA15) {
                                    str61 = null;
                                }
                                Long l2 = memoryShareMetadata.A03;
                                String string4 = l2 != null ? l2.toString() : null;
                                if (zA15) {
                                    string4 = null;
                                }
                                Long lValueOf2 = Long.valueOf(j3);
                                if (zA15) {
                                    lValueOf2 = null;
                                }
                                AbstractC22555Ana.A00(privacyContext, null, null, lValueOf2, null, null, 0L, str61, string4, null, null, j5, j4);
                            }
                            boolean z10 = (threadKey.A0x() == 0 || immutableList.isEmpty() || AbstractC93734aB.A0r(immutableList, 0).A0K == null || threadKey.A0x() != AbstractC93734aB.A0r(immutableList, 0).A0K.A0x()) ? false : true;
                            List listA00 = memoryShareMetadata.A05;
                            if (!z10) {
                                listA00 = GF4.A00(listA00);
                            }
                            ArrayList arrayListA0t15 = AnonymousClass001.A0t();
                            Iterator it4 = listA00.iterator();
                            while (it4.hasNext()) {
                                arrayListA0t15.add(GF4.A01((MemoryMessageContext) it4.next()));
                            }
                            ((C119675ka) this.A0H.get()).A00(Boolean.valueOf(z10), memoryShareMetadata.A02, Long.toString(threadKey.A0x()), strA138, message.A1q, A03(this).A01(C2A7.A04(message)), arrayListA0t15, c51r.f380id, j3).addResultCallback(new ECr(this, 59));
                            i2 = -296900164;
                        } else {
                            i2 = -1018665852;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        i = 1716134726;
                        C02M.A00(i);
                        throw th;
                    }
                }
                C02M.A00(i2);
                C02M.A00(2122383173);
            }
            if (c5vo == C5VO.A04) {
                A0D(message, "Audio");
                C02M.A05("MsysFacebookMutationService.sendAudioMessageInternal", 331248413);
                try {
                    long jA0x10 = threadKey.A0x();
                    C34328GIk c34328GIkA006 = C34328GIk.A00(message);
                    String strA0810 = A08(message, 4);
                    try {
                        A0C(message, this, "create_attachment_start");
                        Preconditions.checkArgument(AbstractC93754aD.A1R(immutableList.size()), "Attachments' size doesn't equal to 1");
                        attachmentA002 = A00(AbstractC93734aB.A0r(immutableList, 0), 5, 0L);
                        A0C(message, this, "create_attachment_end");
                        this.A0R.get();
                    } catch (IOException e2) {
                        A0G(threadKey, e2, strA0810);
                        i2 = 947734795;
                    }
                    if (C62152rl.A00(this.A01)) {
                        LoggingOption loggingOptionA014 = C112735Qb.A01(A05(this, c51r), 4, A06(message), strA0810, A07(message), null);
                        Preconditions.checkArgument(AnonymousClass001.A1P(immutableList.size(), 1), "Attachments' size doesn't equal to 1");
                        MediaResource mediaResourceA0r3 = AbstractC93734aB.A0r(immutableList, 0);
                        String strA093 = A09(mediaResourceA0r3);
                        File fileA0G2 = AnonymousClass001.A0G(strA093);
                        if (!fileA0G2.exists()) {
                            A0G(threadKey, new FileNotFoundException(AbstractC10760Rg.A0Z("Local file for audio send can't be found ", strA093)), strA0810);
                            i2 = 2048426419;
                            C02M.A00(i2);
                            C02M.A00(2122383173);
                        }
                        WaveformData waveformData = mediaResourceA0r3.A0a;
                        if (waveformData != null) {
                            ImmutableList immutableList6 = waveformData.A01;
                            C24750yX.A0G(immutableList6, 0);
                            strJoin = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, immutableList6);
                            C24750yX.A0C(strJoin);
                            numValueOf = Integer.valueOf(waveformData.A00);
                        } else {
                            strJoin = null;
                            numValueOf = null;
                        }
                        C877146l c877146lA026 = A02(this);
                        String strA0k4 = C18P.A0k(threadKey, this);
                        String strA139 = AbstractC93734aB.A13(message);
                        String string5 = Uri.fromFile(fileA0G2).toString();
                        String str62 = mediaResourceA0r3.A0y;
                        Preconditions.checkNotNull(str62);
                        Long lValueOf3 = Long.valueOf(mediaResourceA0r3.A08);
                        Preconditions.checkNotNull(lValueOf3);
                        Long lValueOf4 = Long.valueOf(AbstractC93754aD.A07(mediaResourceA0r3.A16 ? 1 : 0));
                        String str63 = message.A1s;
                        Boolean boolValueOf5 = Boolean.valueOf(A0K(message));
                        MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions4 = new MailboxSDK$MediaSendOptions();
                        mailboxSDK$MediaSendOptions4.shouldTranscode = false;
                        mailboxSDK$MediaSendOptions4.sendByServer = true;
                        mailboxSDK$MediaSendOptions4.shouldDedupe = false;
                        mailboxSDK$MediaSendOptions4.useFilePathUpload = false;
                        mailboxSDK$MediaSendOptions4.ephemeralMediaViewMode = lValueOf4;
                        mailboxSDK$MediaSendOptions4.platformToken = str63;
                        mailboxSDK$MediaSendOptions4.powerUpStyle = null;
                        mailboxSDK$MediaSendOptions4.performActionAsPage = boolValueOf5;
                        mailboxSDK$MediaSendOptions4.isHD = false;
                        String str64 = c34328GIkA006.A03;
                        c877146lA026.A0P(loggingOptionA014, mailboxSDK$MediaSendOptions4, str64 != null ? A01(c34328GIkA006, str64) : null, lValueOf3, numValueOf, null, strA0k4, strA139, string5, str62, strJoin, null).A00(new EDK(message, this, 33));
                    } else {
                        C877146l c877146lA0L3 = C18O.A0L(this);
                        String string6 = this.A00.getResources().getString(2132035648);
                        String str65 = c34328GIkA006.A03;
                        String str66 = c34328GIkA006.A02;
                        Integer num10 = c34328GIkA006.A00;
                        int i20 = c51r.f380id;
                        String str67 = message.A1s;
                        Long lA068 = A06(message);
                        String strA075 = A07(message);
                        boolean zA0K2 = A0K(message);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P7 = C18N.A0P(c877146lA0L3, 0);
                        C1070751e c1070751eA074 = AbstractC62092re.A07(interfaceExecutorC879147rA0P7);
                        int iA034 = AbstractC62092re.A03(c1070751eA074, "sendAudioMessage__DEPRECATED");
                        C18N.A1U(C18P.A1V(c1070751eA074, interfaceExecutorC879147rA0P7, new C35672Gxv(c1070751eA074, attachmentA002, c877146lA0L3, num10, lA068, string6, str65, str66, str67, strA0810, strA075, iA034, i20, jA0x10, zA0K2), false), iA034);
                        A0B(message, this, c1070751eA074, 43);
                    }
                    i2 = 1240155192;
                    C02M.A00(i2);
                    C02M.A00(2122383173);
                } catch (Throwable th11) {
                    th = th11;
                    i = -64621966;
                    C02M.A00(i);
                    throw th;
                }
            }
            if (c5vo != C5VO.A0I && c5vo != C5VO.A09) {
                if (c5vo != C5VO.A0A && c5vo != C5VO.A0F) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Sending attachments not supported for MediaResource.Type ");
                    sbA0k.append(c5vo);
                    sbA0k.append(" ");
                    throw AnonymousClass001.A0T(AnonymousClass001.A0e(mediaResourceA0r.A0y, sbA0k));
                }
                A0D(message, "File");
                C02M.A05("MsysFacebookMutationService.sendFileMessageInternal", 96004153);
                try {
                    long jA0x11 = threadKey.A0x();
                    C34328GIk c34328GIkA007 = C34328GIk.A00(message);
                    String strA0811 = A08(message, 4);
                    try {
                        A0C(message, this, "create_attachment_start");
                        Preconditions.checkArgument(AbstractC93754aD.A1R(immutableList.size()), "Attachments' size doesn't equal to 1");
                        attachmentA00 = A00(AbstractC93734aB.A0r(immutableList, 0), 6, 0L);
                        A0C(message, this, "create_attachment_end");
                        this.A0R.get();
                    } catch (IOException e3) {
                        A0G(threadKey, e3, strA0811);
                        i2 = -1127250563;
                    }
                    if (C62152rl.A00(this.A01)) {
                        LoggingOption loggingOptionA015 = C112735Qb.A01(A05(this, c51r), 4, A06(message), strA0811, A07(message), null);
                        Preconditions.checkArgument(AbstractC93754aD.A1R(immutableList.size()), "Attachments' size doesn't equal to 1");
                        MediaResource mediaResourceA0r4 = AbstractC93734aB.A0r(immutableList, 0);
                        String strA094 = A09(mediaResourceA0r4);
                        File fileA0G3 = AnonymousClass001.A0G(strA094);
                        if (!fileA0G3.exists()) {
                            A0G(threadKey, new FileNotFoundException(AbstractC10760Rg.A0Z("Local file for file send can't be found ", strA094)), strA0811);
                            i2 = 28396356;
                            C02M.A00(i2);
                            C02M.A00(2122383173);
                        }
                        C877146l c877146lA027 = A02(this);
                        String strA0k5 = C18P.A0k(threadKey, this);
                        String strA1310 = AbstractC93734aB.A13(message);
                        String name = fileA0G3.getName();
                        String path2 = fileA0G3.getPath();
                        String str68 = mediaResourceA0r4.A0y;
                        Preconditions.checkNotNull(str68);
                        String str69 = c34328GIkA007.A03;
                        c877146lA027.A0R(loggingOptionA015, str69 != null ? A01(c34328GIkA007, str69) : null, null, strA0k5, strA1310, name, path2, str68).A00(new EDK(message, this, 37));
                    } else {
                        C877146l c877146lA028 = A02(this);
                        String strA1311 = AbstractC93734aB.A13(message);
                        String string7 = this.A00.getResources().getString(2132035639);
                        String str70 = c34328GIkA007.A03;
                        String str71 = c34328GIkA007.A02;
                        Integer num11 = c34328GIkA007.A00;
                        Long lA069 = A06(message);
                        String strA076 = A07(message);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P8 = C18N.A0P(c877146lA028, 0);
                        C1070751e c1070751eA075 = AbstractC62092re.A07(interfaceExecutorC879147rA0P8);
                        int iA035 = AbstractC62092re.A03(c1070751eA075, "sendFileMessage__DEPRECATED");
                        C18N.A1U(C18P.A1V(c1070751eA075, interfaceExecutorC879147rA0P8, new C35666Gxp(c1070751eA075, attachmentA00, c877146lA028, num11, lA069, strA1311, string7, str70, str71, strA076, iA035, jA0x11), false), iA035);
                        A0B(message, this, c1070751eA075, 38);
                    }
                    i2 = -1150691581;
                    C02M.A00(i2);
                    C02M.A00(2122383173);
                } catch (Throwable th12) {
                    th = th12;
                    i = 1399788200;
                    C02M.A00(i);
                    throw th;
                }
            }
            A0D(message, "Video");
            C02M.A05("MsysFacebookMutationService.sendVideoMessageInternal", -893424963);
            try {
                long jA0x12 = threadKey.A0x();
                C34328GIk c34328GIkA008 = C34328GIk.A00(message);
                if (immutableList.size() == 1) {
                    boolean z11 = A0K(message) ? false : true;
                    if (ft8 != null) {
                        boolean z12 = null == C5QV.A1C.toString();
                        String strA0812 = A08(message, 4);
                        try {
                            A0C(message, this, "create_attachment_start");
                            Preconditions.checkArgument(AbstractC93754aD.A1T(immutableList.size(), 1), "Attachments' size doesn't equal to 1");
                            Attachment attachmentA003 = A00(AbstractC93734aB.A0r(immutableList, 0), AbstractC93734aB.A0r(immutableList, 0).A16 ? 9 : 4, 0L);
                            A0C(message, this, "create_attachment_end");
                            Preconditions.checkArgument(AbstractC93754aD.A1T(immutableList.size(), 1), "Attachments' size doesn't equal to 1");
                            MediaResource mediaResourceA0r5 = AbstractC93734aB.A0r(immutableList, 0);
                            Uri uri4 = mediaResourceA0r5.A0E;
                            String path3 = uri4 == null ? null : uri4.getPath();
                            Double dValueOf = null;
                            Double dValueOf2 = null;
                            Integer num12 = mediaResourceA0r5.A0h;
                            boolean z13 = mediaResourceA0r5.A18;
                            int i21 = mediaResourceA0r5.A02;
                            if (i21 != -1 && i21 != 0) {
                                dValueOf2 = Double.valueOf(i21 / 1000.0d);
                            }
                            int i22 = mediaResourceA0r5.A01;
                            if (i22 != -2 && i22 != mediaResourceA0r5.A08) {
                                dValueOf = Double.valueOf(i22 / 1000.0d);
                            }
                            VideoEdits videoEdits = null;
                            if (z13 || ((dValueOf2 != null && dValueOf2.doubleValue() != (-1.0d) / 1000.0d) || ((dValueOf != null && dValueOf.doubleValue() != (-2.0d) / 1000.0d) || (path3 != null && !path3.trim().isEmpty())))) {
                                videoEdits = new VideoEdits(VideoEdits.initNativeHolder(path3, num12, z13, dValueOf2, dValueOf, false, null));
                            }
                            if (strA0812 != null && videoEdits != null) {
                                ((C105094wT) this.A0T.get()).A06(strA0812, null, 4, 1166);
                            }
                            this.A0R.get();
                            if (C62152rl.A00(this.A01)) {
                                LoggingOption loggingOptionA016 = C112735Qb.A01(A05(this, c51r), 4, A06(message), strA0812, A07(message), null);
                                ImmutableList immutableList7 = C2A7.A06;
                                C130846Do c130846Do = new C130846Do();
                                c130846Do.A03("id");
                                C140756iD c140756iD = new C140756iD();
                                c140756iD.A06 = 0;
                                c140756iD.A03 = 0;
                                c140756iD.A07 = 0L;
                                c130846Do.A00 = new VideoAttachment(c140756iD);
                                AIGeneratedMetadata aIGeneratedMetadata2 = message.A0n;
                                if (aIGeneratedMetadata2 != null) {
                                    c130846Do.A01(C5WY.A00, aIGeneratedMetadata2);
                                }
                                WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata2 = message.A0x;
                                if (wearablesAttributionMessageMetadata2 != null) {
                                    c130846Do.A01(C5WM.A00, wearablesAttributionMessageMetadata2);
                                }
                                C113765Vi c113765ViA002 = A03(this).A00(new C113945We(c130846Do));
                                Preconditions.checkArgument(AnonymousClass001.A1P(immutableList.size(), 1), "Attachments' size doesn't equal to 1");
                                MediaResource mediaResourceA0r6 = AbstractC93734aB.A0r(immutableList, 0);
                                String strA095 = A09(mediaResourceA0r6);
                                File fileA0G4 = AnonymousClass001.A0G(strA095);
                                if (fileA0G4.exists()) {
                                    C877146l c877146lA029 = A02(this);
                                    String strA0k6 = C18P.A0k(threadKey, this);
                                    MailboxSDKVideoAttachment mailboxSDKVideoAttachment = MailboxSDKVideoAttachment.$redex_init_class;
                                    String str72 = mediaResourceA0r6.A0y;
                                    int i23 = mediaResourceA0r6.A00;
                                    Integer numValueOf8 = Integer.valueOf(i23);
                                    int i24 = mediaResourceA0r6.A04;
                                    Integer numValueOf9 = Integer.valueOf(i24);
                                    Long lValueOf5 = Long.valueOf(mediaResourceA0r6.A08);
                                    String string8 = mediaResourceA0r6.A0G.toString();
                                    MailboxSDKVideoSource mailboxSDKVideoSource = MailboxSDKVideoSource.$redex_init_class;
                                    MailboxSDKVideoSource mailboxSDKVideoSource2 = new MailboxSDKVideoSource(fileA0G4.getPath(), null);
                                    MailboxSDKAttachmentPreview mailboxSDKAttachmentPreview = MailboxSDKAttachmentPreview.$redex_init_class;
                                    Uri uri5 = mediaResourceA0r6.A0F;
                                    String string9 = uri5 != null ? uri5.toString() : A09(mediaResourceA0r6);
                                    ExifOrientation exifOrientation3 = mediaResourceA0r6.A0H;
                                    ExifOrientation exifOrientation4 = ExifOrientation.A07;
                                    if (exifOrientation3 == exifOrientation4 || exifOrientation3 == ExifOrientation.A06 || exifOrientation3 == ExifOrientation.A08) {
                                        i4 = i24;
                                        Long lA0l = C18N.A0l(i4);
                                        if (exifOrientation3 != exifOrientation4 || exifOrientation3 == ExifOrientation.A06 || exifOrientation3 == ExifOrientation.A08 || exifOrientation3 == ExifOrientation.A09) {
                                            i24 = i23;
                                        }
                                        Long lA0l2 = C18N.A0l(i24);
                                        MailboxSDKAttachmentPreview mailboxSDKAttachmentPreview2 = new MailboxSDKAttachmentPreview();
                                        mailboxSDKAttachmentPreview2.mNativeHolder = MailboxSDKAttachmentPreview.initNativeHolder(string9, "image/*", lA0l, lA0l2);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        MailboxSDKVideoAttachment mailboxSDKVideoAttachment2 = new MailboxSDKVideoAttachment(str72, numValueOf8, numValueOf9, lValueOf5, string8, mailboxSDKVideoSource2, mailboxSDKAttachmentPreview2);
                                        MailboxSDKVideoAttachmentMessageOptionalParams mailboxSDKVideoAttachmentMessageOptionalParams = MailboxSDKVideoAttachmentMessageOptionalParams.$redex_init_class;
                                        MailboxSDKVideoAttachmentMessageOptionalParams mailboxSDKVideoAttachmentMessageOptionalParams2 = new MailboxSDKVideoAttachmentMessageOptionalParams(AbstractC93734aB.A13(message), videoEdits, null);
                                        Boolean boolValueOf6 = Boolean.valueOf(z11);
                                        Boolean boolA0q2 = AbstractC22353AkE.A0q(z12);
                                        Long lValueOf6 = Long.valueOf(AbstractC93754aD.A07(mediaResourceA0r6.A16 ? 1 : 0));
                                        String str73 = message.A1s;
                                        Boolean boolValueOf7 = Boolean.valueOf(A0K(message));
                                        MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions5 = new MailboxSDK$MediaSendOptions();
                                        mailboxSDK$MediaSendOptions5.shouldTranscode = true;
                                        mailboxSDK$MediaSendOptions5.sendByServer = boolValueOf6;
                                        mailboxSDK$MediaSendOptions5.shouldDedupe = boolA0q2;
                                        mailboxSDK$MediaSendOptions5.useFilePathUpload = true;
                                        mailboxSDK$MediaSendOptions5.ephemeralMediaViewMode = lValueOf6;
                                        mailboxSDK$MediaSendOptions5.platformToken = str73;
                                        mailboxSDK$MediaSendOptions5.powerUpStyle = null;
                                        mailboxSDK$MediaSendOptions5.performActionAsPage = boolValueOf7;
                                        mailboxSDK$MediaSendOptions5.isHD = false;
                                        String str74 = c34328GIkA008.A03;
                                        c877146lA029.A0M(c113765ViA002, mailboxSDKVideoAttachment2, mailboxSDKVideoAttachmentMessageOptionalParams2, loggingOptionA016, mailboxSDK$MediaSendOptions5, str74 == null ? A01(c34328GIkA008, str74) : null, strA0k6, null).A00(new EDK(message, this, 36));
                                    } else {
                                        i4 = i23;
                                        if (exifOrientation3 == ExifOrientation.A09) {
                                            i4 = i24;
                                        }
                                        Long lA0l3 = C18N.A0l(i4);
                                        if (exifOrientation3 != exifOrientation4) {
                                            i24 = i23;
                                            Long lA0l22 = C18N.A0l(i24);
                                            MailboxSDKAttachmentPreview mailboxSDKAttachmentPreview22 = new MailboxSDKAttachmentPreview();
                                            mailboxSDKAttachmentPreview22.mNativeHolder = MailboxSDKAttachmentPreview.initNativeHolder(string9, "image/*", lA0l3, lA0l22);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            MailboxSDKVideoAttachment mailboxSDKVideoAttachment22 = new MailboxSDKVideoAttachment(str72, numValueOf8, numValueOf9, lValueOf5, string8, mailboxSDKVideoSource2, mailboxSDKAttachmentPreview22);
                                            MailboxSDKVideoAttachmentMessageOptionalParams mailboxSDKVideoAttachmentMessageOptionalParams3 = MailboxSDKVideoAttachmentMessageOptionalParams.$redex_init_class;
                                            MailboxSDKVideoAttachmentMessageOptionalParams mailboxSDKVideoAttachmentMessageOptionalParams22 = new MailboxSDKVideoAttachmentMessageOptionalParams(AbstractC93734aB.A13(message), videoEdits, null);
                                            Boolean boolValueOf62 = Boolean.valueOf(z11);
                                            Boolean boolA0q22 = AbstractC22353AkE.A0q(z12);
                                            Long lValueOf62 = Long.valueOf(AbstractC93754aD.A07(mediaResourceA0r6.A16 ? 1 : 0));
                                            String str732 = message.A1s;
                                            Boolean boolValueOf72 = Boolean.valueOf(A0K(message));
                                            MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions52 = new MailboxSDK$MediaSendOptions();
                                            mailboxSDK$MediaSendOptions52.shouldTranscode = true;
                                            mailboxSDK$MediaSendOptions52.sendByServer = boolValueOf62;
                                            mailboxSDK$MediaSendOptions52.shouldDedupe = boolA0q22;
                                            mailboxSDK$MediaSendOptions52.useFilePathUpload = true;
                                            mailboxSDK$MediaSendOptions52.ephemeralMediaViewMode = lValueOf62;
                                            mailboxSDK$MediaSendOptions52.platformToken = str732;
                                            mailboxSDK$MediaSendOptions52.powerUpStyle = null;
                                            mailboxSDK$MediaSendOptions52.performActionAsPage = boolValueOf72;
                                            mailboxSDK$MediaSendOptions52.isHD = false;
                                            String str742 = c34328GIkA008.A03;
                                            c877146lA029.A0M(c113765ViA002, mailboxSDKVideoAttachment22, mailboxSDKVideoAttachmentMessageOptionalParams22, loggingOptionA016, mailboxSDK$MediaSendOptions52, str742 == null ? A01(c34328GIkA008, str742) : null, strA0k6, null).A00(new EDK(message, this, 36));
                                        }
                                    }
                                } else {
                                    A0G(threadKey, new FileNotFoundException(AbstractC10760Rg.A0Z("Local file for video send can't be found ", strA095)), strA0812);
                                    i2 = 1320919398;
                                }
                            } else if (!immutableList.isEmpty()) {
                                boolean z14 = AbstractC93734aB.A0r(immutableList, 0).A0Q.equals(EnumC113715Vc.A04);
                                C877146l c877146lA0L4 = C18O.A0L(this);
                                String strA1312 = AbstractC93734aB.A13(message);
                                String string10 = this.A00.getResources().getString(2132035647);
                                String str75 = c34328GIkA008.A03;
                                String str76 = c34328GIkA008.A02;
                                Integer num13 = c34328GIkA008.A00;
                                int i25 = c51r.f380id;
                                Long lA0610 = A06(message);
                                String strA077 = A07(message);
                                boolean zA0K3 = A0K(message);
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P9 = C18N.A0P(c877146lA0L4, 0);
                                C1070751e c1070751eA076 = AbstractC62092re.A07(interfaceExecutorC879147rA0P9);
                                int iA036 = AbstractC62092re.A03(c1070751eA076, "sendVideoMessage__DEPRECATED");
                                C18N.A1U(C18P.A1V(c1070751eA076, interfaceExecutorC879147rA0P9, new C35676Gxz(c1070751eA076, attachmentA003, videoEdits, c877146lA0L4, num13, lA0610, strA1312, string10, str75, str76, message.A1s, strA0812, strA077, iA036, i25, jA0x12, !z12, z11, zA0K3, z14), false), iA036);
                                A0B(message, this, c1070751eA076, 44);
                            }
                            i2 = -615792140;
                        } catch (IOException e4) {
                            A0G(threadKey, e4, strA0812);
                            i2 = -147552933;
                        }
                    }
                }
                C02M.A00(i2);
                C02M.A00(2122383173);
            } catch (Throwable th13) {
                th = th13;
                i = -2101959482;
                C02M.A00(i);
                throw th;
            }
        } catch (Throwable th14) {
            C02M.A00(-2001514534);
            throw th14;
        }
    }
}

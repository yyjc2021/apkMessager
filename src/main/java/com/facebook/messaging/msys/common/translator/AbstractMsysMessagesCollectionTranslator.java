package com.facebook.messaging.msys.common.translator;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.messaging.magicwords.model.MagicWordRange;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.messages.ReactionMetaData;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickRepliesPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyTypePlatformMetadata;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageLocation;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageMetadata;
import com.facebook.messaging.powerups.model.MessagePowerup;
import com.facebook.messenger.orca.ChildResultSetUtils;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.CQLResultSetImpl;
import com.facebook.msys.mci.JQLResultSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.AIImagineMediaInfo;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.businessfeedback.BusinessFeedbackMetadata;
import com.facebook.xapp.messaging.threadview.model.mustache.MustacheActionMetadata;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.facebook.xapp.messaging.threadview.model.xma.logging.XmaContentLoggingMetadata;
import com.google.common.base.Strings;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC113195Sq;
import p000X.AbstractC113235Sv;
import p000X.AbstractC126755xw;
import p000X.AbstractC141346jQ;
import p000X.AbstractC156437Vd;
import p000X.AbstractC18130li;
import p000X.AbstractC187648sH;
import p000X.AbstractC19000nL;
import p000X.AbstractC22351AkC;
import p000X.AbstractC57752iI;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.AnonymousClass631;
import p000X.AnonymousClass632;
import p000X.AnonymousClass633;
import p000X.C02M;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C112385Of;
import p000X.C113205Sr;
import p000X.C113245Sz;
import p000X.C1283762p;
import p000X.C1284062x;
import p000X.C130766Df;
import p000X.C152227Af;
import p000X.C152507Bj;
import p000X.C153377Fc;
import p000X.C153427Fh;
import p000X.C17700kr;
import p000X.C180768er;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C190838yg;
import p000X.C1C7;
import p000X.C1CS;
import p000X.C1TD;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C2A9;
import p000X.C2N6;
import p000X.C47P;
import p000X.C4G6;
import p000X.C4GG;
import p000X.C5QF;
import p000X.C5QL;
import p000X.C5T1;
import p000X.C63B;
import p000X.C63C;
import p000X.C63D;
import p000X.C63E;
import p000X.C6FM;
import p000X.C6HI;
import p000X.C6HJ;
import p000X.C79113lz;
import p000X.C7AK;
import p000X.C7AP;
import p000X.C7FP;
import p000X.C8WK;
import p000X.C8Y2;
import p000X.C8Y3;
import p000X.C8Y4;
import p000X.C96A;
import p000X.C9DD;
import p000X.C9DE;
import p000X.C9DF;
import p000X.EnumC113145Sj;
import p000X.EnumC113165Sn;
import p000X.EnumC113175So;
import p000X.EnumC113185Sp;
import p000X.EnumC113895Vy;
import p000X.EnumC1283562n;
import p000X.EnumC142706lu;
import p000X.EnumC142716lv;
import p000X.EnumC182988jL;
import p000X.EnumC198279Yi;
import p000X.EnumC198319Ym;
import p000X.EnumC198359Yq;
import p000X.EnumC52332Tp;
import p000X.InterfaceC113135Si;

/* loaded from: classes5.dex */
public abstract class AbstractMsysMessagesCollectionTranslator {
    public final FbUserSession A02;
    public final C0M4 A03 = C271818c.A00(67853);
    public final C0M4 A01 = C271818c.A00(98421);
    public final C0M4 A00 = AbstractC93744aC.A0G();

    public AbstractMsysMessagesCollectionTranslator(FbUserSession fbUserSession) {
        this.A02 = fbUserSession;
    }

    @NeverInline
    public static long A03(ThreadKey threadKey, C112385Of c112385Of, int i) {
        if (!ThreadKey.A0c(threadKey)) {
            return -1L;
        }
        AnonymousClass066.A00(c112385Of.mResultSet.getNullableLong(i, 97));
        return c112385Of.mResultSet.getNullableLong(i, 97).longValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:775:0x030b, code lost:
    
        if (r4.A0C("is_error") == false) goto L776;
     */
    /* JADX WARN: Code restructure failed: missing block: B:820:0x040a, code lost:
    
        if (r4 != null) goto L821;
     */
    /* JADX WARN: Code restructure failed: missing block: B:845:0x04a0, code lost:
    
        if (r4 != null) goto L836;
     */
    /* JADX WARN: Code restructure failed: missing block: B:848:0x04a5, code lost:
    
        if (r4 != null) goto L839;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1005:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:1016:0x092c  */
    /* JADX WARN: Removed duplicated region for block: B:1019:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:1022:0x095a  */
    /* JADX WARN: Removed duplicated region for block: B:1025:0x0962  */
    /* JADX WARN: Removed duplicated region for block: B:1028:0x096a  */
    /* JADX WARN: Removed duplicated region for block: B:1063:0x0a1e  */
    /* JADX WARN: Removed duplicated region for block: B:1066:0x0a2d  */
    /* JADX WARN: Removed duplicated region for block: B:1069:0x0a4b  */
    /* JADX WARN: Removed duplicated region for block: B:1077:0x0a6f  */
    /* JADX WARN: Removed duplicated region for block: B:1079:0x0a75  */
    /* JADX WARN: Removed duplicated region for block: B:1091:0x0abf  */
    /* JADX WARN: Removed duplicated region for block: B:1097:0x0af0  */
    /* JADX WARN: Removed duplicated region for block: B:1130:0x0b81  */
    /* JADX WARN: Removed duplicated region for block: B:1190:0x0d1b  */
    /* JADX WARN: Removed duplicated region for block: B:1204:0x0d50  */
    /* JADX WARN: Removed duplicated region for block: B:1205:0x0d56  */
    /* JADX WARN: Removed duplicated region for block: B:1208:0x0d62  */
    /* JADX WARN: Removed duplicated region for block: B:1233:0x0e01  */
    /* JADX WARN: Removed duplicated region for block: B:1238:0x0e20  */
    /* JADX WARN: Removed duplicated region for block: B:1241:0x0e2b  */
    /* JADX WARN: Removed duplicated region for block: B:1243:0x0e32  */
    /* JADX WARN: Removed duplicated region for block: B:1274:0x0ed4  */
    /* JADX WARN: Removed duplicated region for block: B:1275:0x0ed6  */
    /* JADX WARN: Removed duplicated region for block: B:1292:0x0f2f A[PHI: r2
      0x0f2f: PHI (r2v2 boolean) = (r2v1 boolean), (r2v4 boolean) binds: [B:1287:0x0f0a, B:1289:0x0f0d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1301:0x0ee9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:718:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:774:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:778:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:781:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:817:0x03e7 A[PHI: r13 r14 r44 r46 r47 r48 r49 r50 r55
      0x03e7: PHI (r13v3 X.6lu) = (r13v2 X.6lu), (r13v5 X.6lu) binds: [B:775:0x030b, B:777:0x030f] A[DONT_GENERATE, DONT_INLINE]
      0x03e7: PHI (r14v3 X.9Ym) = (r14v2 X.9Ym), (r14v5 X.9Ym) binds: [B:775:0x030b, B:777:0x030f] A[DONT_GENERATE, DONT_INLINE]
      0x03e7: PHI (r44v1 java.lang.Long) = (r44v0 java.lang.Long), (r44v3 java.lang.Long) binds: [B:775:0x030b, B:777:0x030f] A[DONT_GENERATE, DONT_INLINE]
      0x03e7: PHI (r46v1 java.lang.String) = (r46v0 java.lang.String), (r46v3 java.lang.String) binds: [B:775:0x030b, B:777:0x030f] A[DONT_GENERATE, DONT_INLINE]
      0x03e7: PHI (r47v1 java.lang.String) = (r47v0 java.lang.String), (r47v3 java.lang.String) binds: [B:775:0x030b, B:777:0x030f] A[DONT_GENERATE, DONT_INLINE]
      0x03e7: PHI (r48v1 java.lang.String) = (r48v0 java.lang.String), (r48v3 java.lang.String) binds: [B:775:0x030b, B:777:0x030f] A[DONT_GENERATE, DONT_INLINE]
      0x03e7: PHI (r49v1 java.lang.String) = (r49v0 java.lang.String), (r49v3 java.lang.String) binds: [B:775:0x030b, B:777:0x030f] A[DONT_GENERATE, DONT_INLINE]
      0x03e7: PHI (r50v1 java.lang.String) = (r50v0 java.lang.String), (r50v3 java.lang.String) binds: [B:775:0x030b, B:777:0x030f] A[DONT_GENERATE, DONT_INLINE]
      0x03e7: PHI (r55v1 boolean) = (r55v0 boolean), (r55v3 boolean) binds: [B:775:0x030b, B:777:0x030f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:904:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:912:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:947:0x0742  */
    /* JADX WARN: Type inference failed for: r4v23, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r4v29, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r4v37, types: [X.5Sp] */
    /* JADX WARN: Type inference failed for: r4v38, types: [java.lang.Integer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MessagesCollection A04(EnumC52332Tp enumC52332Tp, ThreadKey threadKey, AbstractMsysMessagesCollectionTranslator abstractMsysMessagesCollectionTranslator, C112385Of c112385Of, C180768er c180768er, Capabilities capabilities, Boolean bool, Number number, List list, Map map, int i, int i2) throws NumberFormatException {
        boolean z;
        EnumC113145Sj enumC113145SjA00;
        ImmutableList.Builder builder;
        int iIntValue;
        int iIntValue2;
        String str;
        Object[] objArr;
        String strA0A;
        String strA0A2;
        String strA0A3;
        String strA0A4;
        EnumC198319Ym enumC198319Ym;
        Long lValueOf;
        EnumC142706lu enumC142706lu;
        String strA0A5;
        boolean z2;
        ImmutableList immutableListA04;
        String strA0A6;
        C130766Df orcaTempMessageAttachmentListFromOrcaTempMessageList;
        EnumC142716lv enumC142716lv;
        ArrayList arrayListA0t;
        String strOptString;
        Integer numValueOf;
        BotResponseMetadata botResponseMetadata;
        Object next;
        AIGeneratedMetadata aIGeneratedMetadata;
        WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata;
        XmaContentLoggingMetadata xmaContentLoggingMetadata;
        Object obj;
        String strBKu;
        String strBKv;
        Long lValueOf2;
        AbstractC187648sH abstractC187648sHA02;
        AbstractC187648sH abstractC187648sHA022;
        AbstractMsysMessagesCollectionTranslator abstractMsysMessagesCollectionTranslator2;
        int iBCy;
        Long nullableLong;
        boolean zOptBoolean;
        String strOptString2;
        C8Y2 c8y2;
        ParticipantInfo participantInfoA00;
        EnumC182988jL enumC182988jL;
        C8WK c8wk;
        EnumC113175So enumC113175So;
        Integer numB9x;
        int iIntValue3;
        C7AP c7apAYR;
        AbstractC187648sH abstractC187648sHA023;
        AbstractC187648sH abstractC187648sHA024;
        AbstractC187648sH abstractC187648sHA025;
        AbstractC187648sH abstractC187648sHA026;
        C6HI c6hiAYS;
        AbstractC187648sH abstractC187648sHA027;
        C130766Df orcaTempMessageAttachmentListFromOrcaTempMessageList2;
        JSONObject jSONObject = null;
        JSONObject jSONObject2 = null;
        JSONObject jSONObject3 = null;
        JSONObject jSONObject4 = null;
        if (c112385Of == null) {
            return null;
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        boolean z3 = false;
        for (int iA04 = C18N.A04(c112385Of) - 1; iA04 >= 0; iA04--) {
            ThreadKey threadKeyA07 = abstractMsysMessagesCollectionTranslator.A07(threadKey, c112385Of, iA04);
            if (list == null || number == null || iA04 >= number.intValue()) {
                Long lBFk = c112385Of.BFk(iA04);
                boolean zBV5 = c112385Of.BV5(iA04);
                ParticipantInfo participantInfoA06 = abstractMsysMessagesCollectionTranslator.A06(threadKey, c112385Of, map, iA04);
                ImmutableMap.Builder builder2 = new ImmutableMap.Builder(4);
                String strAzS = c112385Of.AzS(iA04);
                InterfaceC113135Si interfaceC113135SiB8u = c112385Of.B8u(iA04);
                StickerPackMetadata stickerPackMetadata = null;
                if (interfaceC113135SiB8u != 0 && interfaceC113135SiB8u.BFf() != null) {
                    C7AK c7akBFf = interfaceC113135SiB8u.BFf();
                    if (c7akBFf.A0A("sticker_id") != null && (orcaTempMessageAttachmentListFromOrcaTempMessageList2 = ChildResultSetUtils.getOrcaTempMessageAttachmentListFromOrcaTempMessageList(c112385Of, iA04)) != null && orcaTempMessageAttachmentListFromOrcaTempMessageList2.mResultSet.getCount() != 0) {
                        stickerPackMetadata = new StickerPackMetadata(orcaTempMessageAttachmentListFromOrcaTempMessageList2.mResultSet.getNullableBoolean(0, 206), AbstractC141346jQ.A00(c7akBFf.A0A("avatar_style")), Long.valueOf(c7akBFf.A00.optLong("avatar_revision_id")), c7akBFf.A0B("sticker_pack_id"), c7akBFf.A0A("sticker_id"), c7akBFf.A0A("media_template_key_id"), c7akBFf.A0C("is_unlockable"));
                    }
                }
                C5QF c5qf = new C5QF();
                c5qf.A0D(strAzS);
                c5qf.A1q = c112385Of.B31(iA04);
                c5qf.A1g = c112385Of.Awl(iA04) == null ? null : Long.toString(c112385Of.Awl(iA04).longValue());
                c5qf.A0V = threadKeyA07;
                c5qf.A05 = c112385Of.BJp(iA04);
                c5qf.A0L = participantInfoA06;
                if (interfaceC113135SiB8u == 0 || (abstractC187648sHA027 = ((AbstractC187648sH) interfaceC113135SiB8u).A02(C1284062x.class, "power_up")) == null) {
                    enumC113145SjA00 = EnumC113145Sj.A00.A00(c112385Of.B6m(iA04));
                } else {
                    new C153427Fh(abstractC187648sHA027.A00);
                    AbstractC187648sH abstractC187648sHA028 = ((AbstractC187648sH) interfaceC113135SiB8u).A02(C1284062x.class, "power_up");
                    enumC113145SjA00 = AbstractC156437Vd.A00(abstractC187648sHA028 != null ? new C153427Fh(abstractC187648sHA028.A00) : null);
                }
                HashSet hashSet = new HashSet();
                EnumC113145Sj enumC113145Sj = EnumC113145Sj.A0I;
                if (enumC113145SjA00 == null) {
                    enumC113145SjA00 = enumC113145Sj;
                }
                if (!hashSet.contains("type")) {
                    HashSet hashSet2 = new HashSet(hashSet);
                    hashSet = hashSet2;
                    hashSet2.add("type");
                }
                c5qf.A08(new MessagePowerup(enumC113145SjA00, hashSet));
                FbUserSession fbUserSession = abstractMsysMessagesCollectionTranslator.A02;
                ImmutableList immutableListBuild = null;
                if (interfaceC113135SiB8u == 0 || interfaceC113135SiB8u.BOq() == null) {
                    String strAxf = c112385Of.Axf(iA04);
                    String strAxe = c112385Of.Axe(iA04);
                    if (!TextUtils.isEmpty(strAxf) && !TextUtils.isEmpty(strAxe)) {
                        String[] strArrSplit = strAxf.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        String[] strArrSplit2 = strAxe.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        int length = strArrSplit.length;
                        if (length != strArrSplit2.length) {
                            str = "com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator";
                            objArr = new Object[]{strAxf, strAxe};
                            C18960nH.A0O(str, "Magic words offsets %s and length %s mismatch.", objArr);
                        } else {
                            builder = ImmutableList.builder();
                            for (int i3 = 0; i3 < length; i3++) {
                                Integer numA03 = C1TD.A03(strArrSplit[i3]);
                                Integer numA032 = C1TD.A03(strArrSplit2[i3]);
                                if (numA03 == null || numA032 == null || (iIntValue = numA03.intValue()) < 0 || (iIntValue2 = numA032.intValue()) <= 0) {
                                    C18960nH.A0O("com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator", "Invalid magic words offsets %s and length %s.", strAxf, strAxe);
                                } else {
                                    builder.add((Object) new MagicWordRange(null, iIntValue2, iIntValue, false));
                                }
                            }
                            immutableListBuild = builder.build();
                        }
                    }
                    c5qf.A13 = immutableListBuild;
                    if (c112385Of.mResultSet.getNullableInteger(iA04, 95) == null) {
                        boolean z4 = c112385Of.mResultSet.getNullableInteger(iA04, 95).intValue() > EnumC113165Sn.A03.value;
                        c5qf.A1F = Boolean.valueOf(z4);
                        Object objValueOf = Integer.valueOf(c112385Of.mResultSet.getNullableInteger(iA04, 95) == null ? EnumC113165Sn.A03.value : c112385Of.mResultSet.getNullableInteger(iA04, 95).intValue());
                        c5qf.A1R = objValueOf;
                        String str2 = "takenDownState";
                        if (objValueOf != 0) {
                            c5qf.A2F = c112385Of.mResultSet.getBoolean(iA04, 113);
                            int integer = c112385Of.mResultSet.getInteger(iA04, 114);
                            Map map2 = EnumC113175So.A00;
                            EnumC113175So enumC113175So2 = (EnumC113175So) map2.get(Integer.valueOf(integer));
                            if (enumC113175So2 == null) {
                                enumC113175So2 = EnumC113175So.A03;
                            }
                            c5qf.A0b = enumC113175So2;
                            C5QF.A01(c5qf, "messageHiddenState");
                            c5qf.A2E = c112385Of.BZy(iA04);
                            objValueOf = Boolean.valueOf(c112385Of.D7u(iA04));
                            c5qf.A1G = objValueOf;
                            str2 = "shouldHideMessageForViewer";
                            if (objValueOf != 0) {
                                objValueOf = Boolean.valueOf(c112385Of.D7w(iA04));
                                c5qf.A1H = objValueOf;
                                str2 = "shouldHideReplyMessageForViewer";
                                if (objValueOf != 0) {
                                    c5qf.A1J = c112385Of.Apd(iA04);
                                    int iAzp = c112385Of.Azp(iA04);
                                    Integer[] numArrA00 = C0RG.A00(2);
                                    Integer num = (iAzp < 0 || iAzp >= numArrA00.length) ? C0RG.A00 : numArrA00[iAzp];
                                    String strAcG = c112385Of.AcG(iA04);
                                    BusinessFeedbackMetadata businessFeedbackMetadata = null;
                                    C7FP c7fpAYP = (interfaceC113135SiB8u == 0 || interfaceC113135SiB8u.AYP() == null) ? null : interfaceC113135SiB8u.AYP();
                                    if (strAcG == null) {
                                        if (c7fpAYP == null) {
                                            if (num == C0RG.A00) {
                                                botResponseMetadata = null;
                                                c5qf.A0o = botResponseMetadata;
                                                if (interfaceC113135SiB8u != 0 || interfaceC113135SiB8u.AYS() == null || (c6hiAYS = interfaceC113135SiB8u.AYS()) == null) {
                                                    aIGeneratedMetadata = null;
                                                } else {
                                                    Boolean boolValueOf = Boolean.valueOf(c6hiAYS.A0C("is_ai_generated"));
                                                    Long lValueOf3 = Long.valueOf(c6hiAYS.A00.optLong("gen_ai_integrity_ent_id"));
                                                    Enum enumA09 = c6hiAYS.A09("ai_product", C6HJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                                    String strA0A7 = c6hiAYS.A0A("original_prompt_text");
                                                    String strA0A8 = c6hiAYS.A0A("imagine_intent_feature");
                                                    List listSingletonList = Collections.singletonList(boolValueOf);
                                                    List listSingletonList2 = Collections.singletonList(lValueOf3.toString());
                                                    List listSingletonList3 = Collections.singletonList(enumA09 != null ? enumA09.toString() : "");
                                                    if (strA0A7 == null) {
                                                        strA0A7 = "";
                                                    }
                                                    List listSingletonList4 = Collections.singletonList(strA0A7);
                                                    if (strA0A8 == null) {
                                                        strA0A8 = "";
                                                    }
                                                    aIGeneratedMetadata = new AIGeneratedMetadata(listSingletonList, listSingletonList2, listSingletonList3, listSingletonList4, Collections.singletonList(strA0A8));
                                                }
                                                c5qf.A0n = aIGeneratedMetadata;
                                                if (interfaceC113135SiB8u != 0 || (abstractC187648sHA026 = ((AbstractC187648sH) interfaceC113135SiB8u).A02(AnonymousClass631.class, "wearables_attribution_metadata")) == null) {
                                                    wearablesAttributionMessageMetadata = null;
                                                } else {
                                                    C190838yg c190838yg = new C190838yg(abstractC187648sHA026.A00);
                                                    int i4 = 0;
                                                    try {
                                                        String strA0A9 = c190838yg.A0A("device_type");
                                                        if (strA0A9 != null) {
                                                            i4 = Integer.parseInt(strA0A9);
                                                        }
                                                    } catch (NumberFormatException e) {
                                                        AbstractC19000nL.A04("com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator", "Failed to parse device type from wearables attribution metadata", e);
                                                    }
                                                    String strA0A10 = c190838yg.A0A(AbstractC93724aA.A00(144));
                                                    if (strA0A10 == null) {
                                                        strA0A10 = "";
                                                    }
                                                    wearablesAttributionMessageMetadata = new WearablesAttributionMessageMetadata(i4, strA0A10, c190838yg.A0C(AbstractC93724aA.A00(379)));
                                                }
                                                c5qf.A0x = wearablesAttributionMessageMetadata;
                                                if (interfaceC113135SiB8u != 0 && (abstractC187648sHA024 = ((AbstractC187648sH) interfaceC113135SiB8u).A02(AnonymousClass632.class, "business_thread_response_feedback")) != null) {
                                                    new C152507Bj(abstractC187648sHA024.A00);
                                                    abstractC187648sHA025 = ((AbstractC187648sH) interfaceC113135SiB8u).A02(AnonymousClass632.class, "business_thread_response_feedback");
                                                    if (abstractC187648sHA025 != null) {
                                                        businessFeedbackMetadata = new BusinessFeedbackMetadata(new C152507Bj(abstractC187648sHA025.A00).A0C("is_feedback_button_enabled_for_message"));
                                                    }
                                                }
                                                c5qf.A0p = businessFeedbackMetadata;
                                                xmaContentLoggingMetadata = null;
                                                if (interfaceC113135SiB8u != 0 && (abstractC187648sHA023 = ((AbstractC187648sH) interfaceC113135SiB8u).A02(AnonymousClass633.class, "content_logging_metadata")) != null) {
                                                    xmaContentLoggingMetadata = new XmaContentLoggingMetadata(new C9DD(abstractC187648sHA023.A00));
                                                }
                                                c5qf.A0y = xmaContentLoggingMetadata;
                                                int iAza = c112385Of.Aza(iA04);
                                                ImmutableMap immutableMap = EnumC113185Sp.A00;
                                                Integer numValueOf2 = Integer.valueOf(iAza);
                                                obj = immutableMap.get(numValueOf2);
                                                if (obj != null) {
                                                    throw AnonymousClass001.A0R(Strings.lenientFormat("Unknown db key value %s", numValueOf2));
                                                }
                                                objValueOf = (EnumC113185Sp) obj;
                                                c5qf.A0F = objValueOf;
                                                str2 = "messageRenderingType";
                                                if (objValueOf != 0) {
                                                    C5QF.A01(c5qf, "messageRenderingType");
                                                    objValueOf = Integer.valueOf(c112385Of.Akz(iA04));
                                                    c5qf.A1I = objValueOf;
                                                    str2 = "editCount";
                                                    if (objValueOf != 0) {
                                                        c5qf.A0c = new SecretString(c112385Of.mResultSet.getString(iA04, 111));
                                                        C5QF.A01(c5qf, "iout");
                                                        c5qf.A0i = capabilities;
                                                        c5qf.A1U = c112385Of.Awn(iA04);
                                                        c5qf.A0r = AbstractC113195Sq.A02(interfaceC113135SiB8u);
                                                        c5qf.A0v = (interfaceC113135SiB8u == 0 || interfaceC113135SiB8u.B2Q() == null) ? null : new NoteMetadata(interfaceC113135SiB8u.B2Q());
                                                        boolean zA01 = ((C113205Sr) C1C7.A04(fbUserSession, 82407)).A01();
                                                        C24750yX.A0G(fbUserSession, 0);
                                                        C24750yX.A0G(strAzS, 2);
                                                        c5qf.A0t = AbstractC113235Sv.A00(interfaceC113135SiB8u, null, null, strAzS, C17700kr.A00, zA01);
                                                        c5qf.A0w = stickerPackMetadata;
                                                        AiForwardedMetadata aiForwardedMetadata = null;
                                                        if (interfaceC113135SiB8u != 0 && interfaceC113135SiB8u.AYR() != null && (c7apAYR = interfaceC113135SiB8u.AYR()) != null) {
                                                            aiForwardedMetadata = new AiForwardedMetadata(c7apAYR.A0C("is_generated_by_meta_ai"), c7apAYR.A0C("is_meta_ai_attributed"));
                                                        }
                                                        c5qf.A0m = aiForwardedMetadata;
                                                        String string = c112385Of.mResultSet.getString(iA04, 112);
                                                        if (!TextUtils.isEmpty(string)) {
                                                            c5qf.A0L(AbstractC126755xw.A02((C0NH) abstractMsysMessagesCollectionTranslator.A00.get(), (C47P) abstractMsysMessagesCollectionTranslator.A01.get(), string));
                                                        }
                                                        Long nullableLong2 = c112385Of.mResultSet.getNullableLong(iA04, 86);
                                                        if (nullableLong2 != null) {
                                                            c5qf.A06 = nullableLong2.longValue();
                                                        }
                                                        Long lB5k = c112385Of.B5k(iA04);
                                                        if (lB5k != null) {
                                                            long jLongValue = lB5k.longValue();
                                                            PinnedMessageLocation pinnedMessageLocation = (PinnedMessageLocation) PinnedMessageLocation.A00.get(c112385Of.mResultSet.getNullableInteger(iA04, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
                                                            if (pinnedMessageLocation == null) {
                                                                pinnedMessageLocation = PinnedMessageLocation.A05;
                                                            }
                                                            c5qf.A0Z = new PinnedMessageMetadata(pinnedMessageLocation, jLongValue);
                                                        }
                                                        String strApf = c112385Of.Apf(iA04);
                                                        if (strApf != null) {
                                                            c5qf.A1e = strApf;
                                                        }
                                                        String strApe = c112385Of.Ape(iA04);
                                                        if (strApe != null) {
                                                            c5qf.A1d = strApe;
                                                            if (strApf == null) {
                                                                InterfaceC113135Si interfaceC113135SiB8u2 = c112385Of.B8u(iA04);
                                                                if (interfaceC113135SiB8u2 != null && interfaceC113135SiB8u2.Apg() != null) {
                                                                    String strA0A11 = interfaceC113135SiB8u2.Apg().A0A(AbstractC93724aA.A00(349));
                                                                    String strA0A12 = interfaceC113135SiB8u2.Apg().A0A(AbstractC93724aA.A00(350));
                                                                    c5qf.A1d = strA0A11;
                                                                    c5qf.A1e = strA0A12;
                                                                }
                                                            }
                                                            if (!strAzS.startsWith("typing_indicator:")) {
                                                                String strAyr = c112385Of.Ayr(iA04);
                                                                String strAyt = c112385Of.Ayt(iA04);
                                                                String strAys = c112385Of.Ays(iA04);
                                                                if (strAyr != null && strAyt != null && strAys != null && !TextUtils.isEmpty(strAyr) && !TextUtils.isEmpty(strAyt) && !TextUtils.isEmpty(strAys)) {
                                                                    String[] strArrSplit3 = strAyr.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                                                    String[] strArrSplit4 = strAyt.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                                                    String[] strArrSplit5 = strAys.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                                                    int length2 = strArrSplit3.length;
                                                                    int length3 = strArrSplit5.length;
                                                                    int length4 = strArrSplit4.length;
                                                                    if (length2 != 0 && length2 == length4 && length4 == length3) {
                                                                        ImmutableList.Builder builder3 = ImmutableList.builder();
                                                                        int i5 = 0;
                                                                        do {
                                                                            String str3 = strArrSplit3[i5];
                                                                            Integer numA033 = C1TD.A03(strArrSplit4[i5]);
                                                                            Integer numA034 = C1TD.A03(strArrSplit5[i5]);
                                                                            if (numA033 == null || numA034 == null) {
                                                                                C18960nH.A0O("com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator", "Skipping invalid mention offsets %s and length %s.", numA033, numA034);
                                                                            } else {
                                                                                builder3.add((Object) new ProfileRange(C0RG.A01, str3, numA033.intValue(), numA034.intValue()));
                                                                            }
                                                                            i5++;
                                                                        } while (i5 < length4);
                                                                        ImmutableList immutableListBuild2 = builder3.build();
                                                                        if (!immutableListBuild2.isEmpty()) {
                                                                            c5qf.A16 = immutableListBuild2;
                                                                        }
                                                                    } else {
                                                                        C18960nH.A0O("com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator", "Mention ids %s, offsets %s, and length %s invalid or mismatch.", strArrSplit3, strArrSplit4, strArrSplit5);
                                                                    }
                                                                }
                                                                c5qf.A1u = c112385Of.BA6(iA04);
                                                                c5qf.A1Q = c112385Of.BAA(iA04);
                                                                c5qf.A2I = Boolean.TRUE.equals(c112385Of.mResultSet.getNullableBoolean(iA04, 56));
                                                                String strBA8 = c112385Of.BA8(iA04);
                                                                Integer numBAA = c112385Of.BAA(iA04);
                                                                if (strBA8 != null && numBAA != null && ((numBAA.intValue() != 2 && numBAA.intValue() != 16 && numBAA.intValue() != 17) || c112385Of.BA1(iA04) != null)) {
                                                                    String strValueOf = String.valueOf(c112385Of.BAC(iA04));
                                                                    Integer numB9x2 = c112385Of.B9x(iA04);
                                                                    if (numB9x2 == null || numB9x2.intValue() != 16) {
                                                                        if (map == null) {
                                                                            int i6 = Integer.parseInt(strBA8);
                                                                            C79113lz c79113lz = new C79113lz();
                                                                            c79113lz.A0A = AbstractC93744aC.A0P(c112385Of.BCz(i6));
                                                                            c79113lz.A07 = A03(threadKey, c112385Of, i6);
                                                                            c79113lz.A0C = C1CS.A05;
                                                                            participantInfoA00 = c79113lz.A00();
                                                                        } else {
                                                                            ThreadParticipant threadParticipant = (ThreadParticipant) map.get(strValueOf);
                                                                            participantInfoA00 = threadParticipant != null ? threadParticipant.A05 : null;
                                                                        }
                                                                        C2A9 c2a9 = C2A9.A0N;
                                                                        String strBA4 = c112385Of.BA4(iA04);
                                                                        String strValueOf2 = String.valueOf(c112385Of.BAB(iA04));
                                                                        Integer numBAD = c112385Of.BAD(iA04);
                                                                        Long lB9y = c112385Of.B9y(iA04);
                                                                        Long nullableLong3 = c112385Of.mResultSet.getNullableLong(iA04, 48);
                                                                        enumC182988jL = (numBAD == null || (iIntValue3 = numBAD.intValue()) == 0 || iIntValue3 != 1) ? EnumC182988jL.A03 : EnumC182988jL.A02;
                                                                        c8wk = new C8WK();
                                                                        c8wk.A09 = strBA8;
                                                                        c8wk.A0B = strValueOf;
                                                                        c8wk.A04 = participantInfoA00;
                                                                        c8wk.A03 = c2a9;
                                                                        c8wk.A0E = strBA4;
                                                                        c8wk.A05 = enumC182988jL;
                                                                        c8wk.A00 = nullableLong3 == null ? nullableLong3.longValue() : -1L;
                                                                        c8wk.A0F = c112385Of.D7w(iA04);
                                                                        enumC113175So = (EnumC113175So) map2.get(Integer.valueOf(c112385Of.mResultSet.getInteger(iA04, 116)));
                                                                        if (enumC113175So == null) {
                                                                            enumC113175So = EnumC113175So.A03;
                                                                        }
                                                                        c8wk.A06 = enumC113175So;
                                                                        if (numBAA.intValue() == 2) {
                                                                            c5qf.A1k = strBA8;
                                                                        }
                                                                        if (numBAA.intValue() != 2) {
                                                                            c5qf.A1k = strBA8;
                                                                        } else if (numBAA.intValue() == 17) {
                                                                            c5qf.A1Y = strBA8;
                                                                        }
                                                                        Long lB9w = c112385Of.B9w(iA04);
                                                                        String strValueOf3 = lB9w != null ? null : String.valueOf(lB9w);
                                                                        numB9x = c112385Of.B9x(iA04);
                                                                        if (numB9x == null && numB9x.intValue() == 4) {
                                                                            abstractMsysMessagesCollectionTranslator.A0A(c8wk, c112385Of, strBA8, iA04);
                                                                            c8wk.A0D = strValueOf3;
                                                                        } else if (enumC182988jL != EnumC182988jL.A02 && (numB9x != null || ((numBAA.intValue() == 2 && lB9y != null && lB9y.longValue() > System.currentTimeMillis()) || ((numBAA.intValue() == 16 && lB9y != null) || numBAA.intValue() == 17)))) {
                                                                            abstractMsysMessagesCollectionTranslator.A0A(c8wk, c112385Of, strBA8, iA04);
                                                                        }
                                                                        if ((numBAA.intValue() != 7 || numBAA.intValue() == 28) && (lB9y == null || lB9y.longValue() < System.currentTimeMillis())) {
                                                                            c8wk.A0C = "DELETED";
                                                                        } else {
                                                                            c8wk.A0C = strValueOf2;
                                                                        }
                                                                        c5qf.A0G = new MessageRepliedTo(c8wk);
                                                                    } else {
                                                                        try {
                                                                            String strB9v = c112385Of.B9v(iA04);
                                                                            if (strB9v != null) {
                                                                                JSONObject jSONObjectA18 = C18N.A18(strB9v);
                                                                                String string2 = jSONObjectA18.get("owner_name").toString();
                                                                                String string3 = jSONObjectA18.get(AbstractC22351AkC.A00(129)).toString();
                                                                                Comparator comparator = ParticipantInfo.A0S;
                                                                                C1CS c1cs = C1CS.A04;
                                                                                C79113lz c79113lz2 = new C79113lz();
                                                                                c79113lz2.A0C = c1cs;
                                                                                c79113lz2.A0A = C18N.A0a(null);
                                                                                c79113lz2.A0E = string2;
                                                                                c79113lz2.A0G = string3;
                                                                                participantInfoA00 = c79113lz2.A00();
                                                                            }
                                                                        } catch (JSONException e2) {
                                                                            AbstractC19000nL.A04("com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator", "Failed to parse participant info from reply attachment extra", e2);
                                                                        }
                                                                        C2A9 c2a92 = C2A9.A0N;
                                                                        String strBA42 = c112385Of.BA4(iA04);
                                                                        String strValueOf22 = String.valueOf(c112385Of.BAB(iA04));
                                                                        Integer numBAD2 = c112385Of.BAD(iA04);
                                                                        Long lB9y2 = c112385Of.B9y(iA04);
                                                                        Long nullableLong32 = c112385Of.mResultSet.getNullableLong(iA04, 48);
                                                                        if (numBAD2 == null) {
                                                                            enumC182988jL = EnumC182988jL.A03;
                                                                        }
                                                                        c8wk = new C8WK();
                                                                        c8wk.A09 = strBA8;
                                                                        c8wk.A0B = strValueOf;
                                                                        c8wk.A04 = participantInfoA00;
                                                                        c8wk.A03 = c2a92;
                                                                        c8wk.A0E = strBA42;
                                                                        c8wk.A05 = enumC182988jL;
                                                                        c8wk.A00 = nullableLong32 == null ? nullableLong32.longValue() : -1L;
                                                                        c8wk.A0F = c112385Of.D7w(iA04);
                                                                        enumC113175So = (EnumC113175So) map2.get(Integer.valueOf(c112385Of.mResultSet.getInteger(iA04, 116)));
                                                                        if (enumC113175So == null) {
                                                                        }
                                                                        c8wk.A06 = enumC113175So;
                                                                        if (numBAA.intValue() == 2) {
                                                                        }
                                                                        if (numBAA.intValue() != 2) {
                                                                        }
                                                                        Long lB9w2 = c112385Of.B9w(iA04);
                                                                        if (lB9w2 != null) {
                                                                        }
                                                                        numB9x = c112385Of.B9x(iA04);
                                                                        if (numB9x == null) {
                                                                            if (enumC182988jL != EnumC182988jL.A02) {
                                                                                abstractMsysMessagesCollectionTranslator.A0A(c8wk, c112385Of, strBA8, iA04);
                                                                            }
                                                                            if (numBAA.intValue() != 7) {
                                                                                c8wk.A0C = "DELETED";
                                                                                c5qf.A0G = new MessageRepliedTo(c8wk);
                                                                            } else {
                                                                                c8wk.A0C = "DELETED";
                                                                                c5qf.A0G = new MessageRepliedTo(c8wk);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                if (c112385Of.AzK(iA04) != null) {
                                                                    c5qf.A1T = c112385Of.AzK(iA04);
                                                                }
                                                                if (c112385Of.Azt(iA04) != null) {
                                                                    c5qf.A1V = Long.valueOf(c112385Of.Azt(iA04).intValue() * 1000);
                                                                }
                                                                Integer numArr = c112385Of.Arr(iA04);
                                                                String str4 = (numArr == null || numArr.intValue() == 0) ? null : (numArr.intValue() == 3 ? EnumC1283562n.A02 : numArr.intValue() == 2 ? EnumC1283562n.A03 : EnumC1283562n.A04).textSize;
                                                                if (lBFk != null) {
                                                                    c5qf.A1w = String.valueOf(lBFk);
                                                                    c5qf.A09(new SecretString(c112385Of.mResultSet.getString(iA04, 98)));
                                                                    c5qf.A1y = str4;
                                                                    abstractMsysMessagesCollectionTranslator2 = abstractMsysMessagesCollectionTranslator;
                                                                    abstractMsysMessagesCollectionTranslator2.A09(c5qf, c112385Of, iA04);
                                                                } else if (stickerPackMetadata != null) {
                                                                    c5qf.A09(new SecretString(c112385Of.mResultSet.getString(iA04, 98)));
                                                                    abstractMsysMessagesCollectionTranslator2 = abstractMsysMessagesCollectionTranslator;
                                                                    abstractMsysMessagesCollectionTranslator2.A09(c5qf, c112385Of, iA04);
                                                                } else {
                                                                    SecretString secretString = new SecretString(c112385Of.BIV(iA04));
                                                                    if (zBV5) {
                                                                        c5qf.A0A(secretString);
                                                                        c5qf.A05(C2A9.A04);
                                                                        c5qf.A07(SendError.A08);
                                                                        if (c112385Of.mResultSet.getNullableInteger(iA04, 4) != null && c112385Of.mResultSet.getString(iA04, 5) != null) {
                                                                            c5qf.A0B = new AdminMessageCta((interfaceC113135SiB8u == 0 || interfaceC113135SiB8u.AYC() == null) ? null : interfaceC113135SiB8u.AYC(), c112385Of.mResultSet.getNullableInteger(iA04, 4), c112385Of.mResultSet.getString(iA04, 5), c112385Of.mResultSet.getString(iA04, 6));
                                                                        }
                                                                        abstractMsysMessagesCollectionTranslator.A09(c5qf, c112385Of, iA04);
                                                                    } else {
                                                                        c5qf.A0A(secretString);
                                                                        abstractMsysMessagesCollectionTranslator.A09(c5qf, c112385Of, iA04);
                                                                        abstractMsysMessagesCollectionTranslator.A08(enumC52332Tp, fbUserSession, c5qf, threadKey, c112385Of, capabilities, bool, iA04);
                                                                        if (interfaceC113135SiB8u == 0 || (abstractC187648sHA022 = ((AbstractC187648sH) interfaceC113135SiB8u).A02(C63B.class, "text_translation")) == null) {
                                                                            strBKu = c112385Of.BKu(iA04);
                                                                            strBKv = c112385Of.BKv(iA04);
                                                                        } else {
                                                                            new C96A(abstractC187648sHA022.A00);
                                                                            AbstractC187648sH abstractC187648sHA029 = ((AbstractC187648sH) interfaceC113135SiB8u).A02(C63B.class, "text_translation");
                                                                            strBKu = (abstractC187648sHA029 != null ? new C96A(abstractC187648sHA029.A00) : null).A0A("translated_text");
                                                                            AbstractC187648sH abstractC187648sHA0210 = ((AbstractC187648sH) interfaceC113135SiB8u).A02(C63B.class, "text_translation");
                                                                            strBKv = (abstractC187648sHA0210 != null ? new C96A(abstractC187648sHA0210.A00) : null).A0A("translated_text_dialect");
                                                                        }
                                                                        c5qf.A22 = c112385Of.mResultSet.getString(iA04, 119);
                                                                        c5qf.A0f = new SecretString(strBKu);
                                                                        C5QF.A01(c5qf, "translationText");
                                                                        c5qf.A20 = strBKv;
                                                                        if (interfaceC113135SiB8u == 0 || (abstractC187648sHA02 = ((AbstractC187648sH) interfaceC113135SiB8u).A02(C63C.class, "memories")) == null) {
                                                                            lValueOf2 = null;
                                                                        } else {
                                                                            new C153377Fc(abstractC187648sHA02.A00);
                                                                            AbstractC187648sH abstractC187648sHA0211 = ((AbstractC187648sH) interfaceC113135SiB8u).A02(C63C.class, "memories");
                                                                            lValueOf2 = Long.valueOf((abstractC187648sHA0211 != null ? new C153377Fc(abstractC187648sHA0211.A00) : null).A00.optLong(AbstractC93724aA.A00(190)));
                                                                        }
                                                                        c5qf.A1W = lValueOf2;
                                                                        C6FM orcaTempMessageEditHistoryListFromOrcaTempMessageList = ChildResultSetUtils.getOrcaTempMessageEditHistoryListFromOrcaTempMessageList(c112385Of, iA04);
                                                                        String strAzS2 = c112385Of.AzS(iA04);
                                                                        if (orcaTempMessageEditHistoryListFromOrcaTempMessageList != null && orcaTempMessageEditHistoryListFromOrcaTempMessageList.mResultSet.getCount() != 0) {
                                                                            ImmutableList.Builder builder4 = ImmutableList.builder();
                                                                            for (int i7 = 0; i7 < orcaTempMessageEditHistoryListFromOrcaTempMessageList.mResultSet.getCount(); i7++) {
                                                                                if (strAzS2.equals(orcaTempMessageEditHistoryListFromOrcaTempMessageList.mResultSet.getString(i7, 0)) && orcaTempMessageEditHistoryListFromOrcaTempMessageList.mResultSet.getString(i7, 3) != null) {
                                                                                    builder4.add((Object) orcaTempMessageEditHistoryListFromOrcaTempMessageList.mResultSet.getString(i7, 3));
                                                                                }
                                                                            }
                                                                            c5qf.A12 = builder4.build();
                                                                        }
                                                                    }
                                                                    ImmutableMap.Builder builder5 = new ImmutableMap.Builder(4);
                                                                    if (str4 != null) {
                                                                        builder5.put("hot_emoji_size", str4);
                                                                    }
                                                                    if (!AbstractC57752iI.A00(threadKey, threadKeyA07)) {
                                                                        builder5.put("from_different_thread", "true");
                                                                    }
                                                                    c5qf.A0J(builder5.build());
                                                                    if ("sponsored_message_impression".equals(c112385Of.mResultSet.getString(iA04, 82))) {
                                                                        c5qf.A2G = true;
                                                                        c5qf.A1X = c112385Of.mResultSet.getString(iA04, 83);
                                                                    }
                                                                    iBCy = c112385Of.BCy(iA04);
                                                                    if (iBCy == 1 && !zBV5) {
                                                                        c5qf.A05(C2A9.A0M);
                                                                    }
                                                                    if (iBCy != 4 || iBCy == 5) {
                                                                        int iBCy2 = c112385Of.BCy(iA04);
                                                                        C5QL c5ql = iBCy2 == 4 ? iBCy2 != 5 ? C5QL.OTHER : C5QL.RETRYABLE_FAILURE : C5QL.PERMANENT_FAILURE;
                                                                        c5qf.A05(C2A9.A0A);
                                                                        c5qf.A07(new SendError(c5ql, (String) null, c112385Of.BGf(iA04), c112385Of.BGf(iA04), (String) null, 0, 0L));
                                                                    }
                                                                    if (!z3 && c112385Of.mResultSet.getBoolean(iA04, 11) && c180768er != null && c180768er.mResultSet.getCount() != 0) {
                                                                        if (c112385Of.AzS(iA04).equals(c180768er.mResultSet.getString(0, 1))) {
                                                                            int count = c180768er.mResultSet.getCount();
                                                                            ArrayList arrayList = new ArrayList(count);
                                                                            for (int i8 = 0; i8 < count; i8++) {
                                                                                String string4 = c180768er.mResultSet.getString(i8, 7);
                                                                                C8Y3 c8y3 = new C8Y3();
                                                                                c8y3.A04 = threadKey;
                                                                                String string5 = c180768er.mResultSet.getString(i8, 6);
                                                                                if (!TextUtils.isEmpty(string5)) {
                                                                                    switch (string5.hashCode()) {
                                                                                        case -1321770141:
                                                                                            if (string5.equals("quick_reply_display_persistent_menu")) {
                                                                                                c8y2 = C8Y2.DISPLAY_PERSISTENT_MENU;
                                                                                                break;
                                                                                            } else {
                                                                                                c8y2 = C8Y2.UNSET_OR_UNRECOGNIZED_QUICK_REPLY_TYPE;
                                                                                                break;
                                                                                            }
                                                                                        case -625977612:
                                                                                            if (string5.equals("quick_reply_text")) {
                                                                                                c8y2 = C8Y2.TEXT;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case -446763173:
                                                                                            if (string5.equals("quick_reply_bic_opt_in")) {
                                                                                                c8y2 = C8Y2.BIC_OPT_IN;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 4436626:
                                                                                            if (string5.equals("quick_reply_zip_code")) {
                                                                                                c8y2 = C8Y2.USER_ZIP_CODE;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 1203452100:
                                                                                            if (string5.equals("quick_reply_birthday")) {
                                                                                                c8y2 = C8Y2.USER_BIRTHDAY;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 2006049706:
                                                                                            if (string5.equals("quick_reply_ad")) {
                                                                                                c8y2 = C8Y2.AD;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 2055893685:
                                                                                            if (string5.equals("quick_reply_email")) {
                                                                                                c8y2 = C8Y2.USER_EMAIL;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 2065917063:
                                                                                            if (string5.equals("quick_reply_phone")) {
                                                                                                c8y2 = C8Y2.USER_PHONE_NUMBER;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 2069031850:
                                                                                            if (string5.equals("quick_reply_state")) {
                                                                                                c8y2 = C8Y2.USER_STATE;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                }
                                                                                c8y3.A02 = c8y2;
                                                                                c8y3.A0B = c180768er.mResultSet.getString(i8, 4);
                                                                                c8y3.A03 = C8Y4.DEFAULT_QUICK_REPLY;
                                                                                c8y3.A0A = string4;
                                                                                String string6 = c180768er.mResultSet.getString(i8, 5);
                                                                                if (string6 != null) {
                                                                                    c8y3.A09 = string6;
                                                                                }
                                                                                arrayList.add(new QuickReplyItem(c8y3));
                                                                            }
                                                                            HashMap map3 = new HashMap();
                                                                            if (c112385Of.mResultSet.getCount() - 1 >= iA04) {
                                                                                String string7 = c112385Of.mResultSet.getString(iA04, 112);
                                                                                if (!TextUtils.isEmpty(string7)) {
                                                                                    ImmutableMap immutableMapA02 = AbstractC126755xw.A02((C0NH) abstractMsysMessagesCollectionTranslator.A00.get(), (C47P) abstractMsysMessagesCollectionTranslator.A01.get(), string7);
                                                                                    EnumC113895Vy enumC113895Vy = EnumC113895Vy.A02;
                                                                                    PlatformMetadata platformMetadataA01 = AbstractC126755xw.A01(enumC113895Vy, immutableMapA02);
                                                                                    if (platformMetadataA01 != null) {
                                                                                        map3.put(enumC113895Vy, platformMetadataA01);
                                                                                    }
                                                                                    EnumC113895Vy enumC113895Vy2 = EnumC113895Vy.A03;
                                                                                    PlatformMetadata platformMetadataA012 = AbstractC126755xw.A01(enumC113895Vy2, immutableMapA02);
                                                                                    if (platformMetadataA012 != null) {
                                                                                        map3.put(enumC113895Vy2, platformMetadataA012);
                                                                                    }
                                                                                }
                                                                            }
                                                                            map3.put(EnumC113895Vy.A0B, new QuickRepliesPlatformMetadata(ImmutableList.copyOf((Collection) arrayList)));
                                                                            EnumC113895Vy enumC113895Vy3 = EnumC113895Vy.A0C;
                                                                            int integer2 = c112385Of.mResultSet.getInteger(iA04, 43);
                                                                            map3.put(enumC113895Vy3, new QuickReplyTypePlatformMetadata(integer2 != 1 ? integer2 != 2 ? "none" : "vertical" : "horizontal"));
                                                                            c5qf.A0L(map3);
                                                                        }
                                                                    }
                                                                    nullableLong = c112385Of.mResultSet.getNullableLong(iA04, 109);
                                                                    if (nullableLong != null) {
                                                                        if (threadKey.A17()) {
                                                                            c5qf.A0U = ThreadKey.A06(nullableLong.longValue());
                                                                        } else {
                                                                            C18960nH.A0F("com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator", "Missing subthread threadkey mapping");
                                                                        }
                                                                    }
                                                                    c5qf.A0K(builder2.build());
                                                                    if (c112385Of.Azs(iA04) == 4) {
                                                                        c5qf.A05(C2A9.A0G);
                                                                    }
                                                                    if (c112385Of.Azs(iA04) == 5) {
                                                                        c5qf.A05(C2A9.A0F);
                                                                    }
                                                                    if (interfaceC113135SiB8u == 0) {
                                                                        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) interfaceC113135SiB8u;
                                                                        if (abstractC187648sH.A02(C63D.class, "misinfo_metadata") != null) {
                                                                            AbstractC187648sH abstractC187648sHA0212 = abstractC187648sH.A02(C63D.class, "misinfo_metadata");
                                                                            if (abstractC187648sHA0212 != null) {
                                                                                jSONObject4 = abstractC187648sHA0212.A00;
                                                                            }
                                                                            zOptBoolean = jSONObject4.optBoolean("has_misinfo", jSONObject4.optInt("has_misinfo") == 1);
                                                                        } else {
                                                                            zOptBoolean = false;
                                                                        }
                                                                        c5qf.A25 = zOptBoolean;
                                                                        if (interfaceC113135SiB8u != 0) {
                                                                            AbstractC187648sH abstractC187648sH2 = (AbstractC187648sH) interfaceC113135SiB8u;
                                                                            if (abstractC187648sH2.A02(C63E.class, "suggested_moderation_actions") != null) {
                                                                                AbstractC187648sH abstractC187648sHA0213 = abstractC187648sH2.A02(C63E.class, "suggested_moderation_actions");
                                                                                if (abstractC187648sHA0213 != null) {
                                                                                    jSONObject3 = abstractC187648sHA0213.A00;
                                                                                }
                                                                                strOptString2 = jSONObject3.isNull("suggested_moderation_actions_json") ? null : jSONObject3.optString("suggested_moderation_actions_json");
                                                                            } else {
                                                                                strOptString2 = null;
                                                                            }
                                                                            c5qf.A1z = strOptString2;
                                                                            c5qf.A0u = (interfaceC113135SiB8u == 0 || interfaceC113135SiB8u.B1N() == null) ? null : new MustacheActionMetadata(interfaceC113135SiB8u.B1N().A0B("title"), interfaceC113135SiB8u.B1N().A08("cta_type", EnumC198279Yi.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) == EnumC198279Yi.XMA_WEB_URL ? C0RG.A01 : C0RG.A00, interfaceC113135SiB8u.B1N().A0A("action_url"));
                                                                            arrayListA0t2.add(new Message(c5qf));
                                                                            z3 = true;
                                                                        }
                                                                    }
                                                                }
                                                                abstractMsysMessagesCollectionTranslator2.A08(enumC52332Tp, fbUserSession, c5qf, threadKey, c112385Of, capabilities, bool, iA04);
                                                                ImmutableMap.Builder builder52 = new ImmutableMap.Builder(4);
                                                                if (str4 != null) {
                                                                }
                                                                if (!AbstractC57752iI.A00(threadKey, threadKeyA07)) {
                                                                }
                                                                c5qf.A0J(builder52.build());
                                                                if ("sponsored_message_impression".equals(c112385Of.mResultSet.getString(iA04, 82))) {
                                                                }
                                                                iBCy = c112385Of.BCy(iA04);
                                                                if (iBCy == 1) {
                                                                    c5qf.A05(C2A9.A0M);
                                                                }
                                                                if (iBCy != 4) {
                                                                    int iBCy22 = c112385Of.BCy(iA04);
                                                                    if (iBCy22 == 4) {
                                                                    }
                                                                    c5qf.A05(C2A9.A0A);
                                                                    c5qf.A07(new SendError(c5ql, (String) null, c112385Of.BGf(iA04), c112385Of.BGf(iA04), (String) null, 0, 0L));
                                                                    if (!z3) {
                                                                        if (c112385Of.AzS(iA04).equals(c180768er.mResultSet.getString(0, 1))) {
                                                                        }
                                                                    }
                                                                    nullableLong = c112385Of.mResultSet.getNullableLong(iA04, 109);
                                                                    if (nullableLong != null) {
                                                                    }
                                                                    c5qf.A0K(builder2.build());
                                                                    if (c112385Of.Azs(iA04) == 4) {
                                                                    }
                                                                    if (c112385Of.Azs(iA04) == 5) {
                                                                    }
                                                                    if (interfaceC113135SiB8u == 0) {
                                                                    }
                                                                }
                                                            } else if (c112385Of.BJp(iA04) > System.currentTimeMillis()) {
                                                                c5qf.A05(C2A9.A0H);
                                                                arrayListA0t2.add(0, AbstractC93734aB.A0g(c5qf));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            strA0A = null;
                                            strA0A2 = null;
                                            strA0A3 = null;
                                            strA0A4 = null;
                                            enumC198319Ym = null;
                                            lValueOf = null;
                                            enumC142706lu = null;
                                            strA0A5 = null;
                                            if (c7fpAYP == null) {
                                                immutableListA04 = null;
                                                strA0A6 = null;
                                            } else {
                                                immutableListA04 = c7fpAYP.A04(AbstractC93724aA.A00(1006));
                                                strA0A6 = c7fpAYP.A0A("stream_status");
                                            }
                                            orcaTempMessageAttachmentListFromOrcaTempMessageList = ChildResultSetUtils.getOrcaTempMessageAttachmentListFromOrcaTempMessageList(c112385Of, iA04);
                                            if (orcaTempMessageAttachmentListFromOrcaTempMessageList != null || orcaTempMessageAttachmentListFromOrcaTempMessageList.mResultSet.getString(0, 48) == null) {
                                                enumC142716lv = null;
                                            } else {
                                                String strA16 = AbstractC93734aB.A16(orcaTempMessageAttachmentListFromOrcaTempMessageList, 0, 48);
                                                C24750yX.A0G(strA16, 0);
                                                Iterator<E> it = EnumC142716lv.A00.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        next = it.next();
                                                        if (AbstractC18130li.A0V(strA16, ((EnumC142716lv) next).key, true)) {
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                }
                                                enumC142716lv = (EnumC142716lv) next;
                                            }
                                            if (c7fpAYP != null) {
                                                String strA00 = AbstractC93724aA.A00(1204);
                                                if (c7fpAYP.A06(strA00, C9DF.class) != null && !c7fpAYP.A06(strA00, C9DF.class).isEmpty()) {
                                                    arrayListA0t = AnonymousClass001.A0t();
                                                    C4GG it2 = c7fpAYP.A06(strA00, C9DF.class).iterator();
                                                    while (it2.hasNext()) {
                                                        JSONObject jSONObjectA11 = AbstractC93744aC.A11(it2);
                                                        EnumC198359Yq enumC198359Yq = EnumC198359Yq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                                        String strA002 = AbstractC93724aA.A00(1202);
                                                        EnumC198359Yq enumC198359Yq2 = (EnumC198359Yq) (jSONObjectA11.isNull(strA002) ? null : EnumHelper.A00(jSONObjectA11.optString(strA002), enumC198359Yq));
                                                        if (enumC198359Yq2 == null) {
                                                            enumC198359Yq2 = EnumC198359Yq.UNKNOWN;
                                                        }
                                                        arrayListA0t.add(new AIImagineMediaInfo(enumC198359Yq2, Long.valueOf(jSONObjectA11.optLong(AbstractC93724aA.A00(1203))), jSONObjectA11.isNull("response_id") ? null : jSONObjectA11.optString("response_id"), jSONObjectA11.optBoolean("editable", jSONObjectA11.optInt("editable") == 1), jSONObjectA11.optBoolean("animatable", jSONObjectA11.optInt("animatable") == 1)));
                                                    }
                                                }
                                                String strA003 = AbstractC93724aA.A00(1182);
                                                if (c7fpAYP.A02(C9DE.class, strA003) != null) {
                                                    AbstractC187648sH abstractC187648sHA0214 = c7fpAYP.A02(C9DE.class, strA003);
                                                    if (abstractC187648sHA0214 != null) {
                                                        jSONObject2 = abstractC187648sHA0214.A00;
                                                    }
                                                    String strA004 = AbstractC93724aA.A00(1584);
                                                    if (!jSONObject2.isNull(strA004) && jSONObject2.optString(strA004) != null) {
                                                        AbstractC187648sH abstractC187648sHA0215 = c7fpAYP.A02(C9DE.class, strA003);
                                                        if (abstractC187648sHA0215 != null) {
                                                            jSONObject = abstractC187648sHA0215.A00;
                                                        }
                                                        strOptString = jSONObject.isNull(strA004) ? null : jSONObject.optString(strA004);
                                                    }
                                                    String strA005 = AbstractC93724aA.A00(1004);
                                                    JSONObject jSONObject5 = c7fpAYP.A00;
                                                    if (!jSONObject5.isNull(strA005)) {
                                                        numValueOf = Integer.valueOf(jSONObject5.optInt(strA005));
                                                    } else {
                                                        numValueOf = null;
                                                    }
                                                    String strA006 = AbstractC93724aA.A00(1005);
                                                    JSONObject jSONObject6 = c7fpAYP.A00;
                                                    Integer numValueOf3 = jSONObject6.isNull(strA006) ^ true ? Integer.valueOf(jSONObject6.optInt(strA006)) : null;
                                                    botResponseMetadata = new BotResponseMetadata(enumC142706lu, enumC198319Ym, enumC142716lv, null, immutableListA04, num, numValueOf, numValueOf3, null, lValueOf, strAcG, strA0A, strA0A2, strA0A3, strA0A4, strA0A5, strOptString, null, strA0A6, arrayListA0t, z2);
                                                    c5qf.A0o = botResponseMetadata;
                                                    if (interfaceC113135SiB8u != 0) {
                                                    }
                                                    aIGeneratedMetadata = null;
                                                    c5qf.A0n = aIGeneratedMetadata;
                                                    if (interfaceC113135SiB8u != 0) {
                                                    }
                                                    wearablesAttributionMessageMetadata = null;
                                                    c5qf.A0x = wearablesAttributionMessageMetadata;
                                                    if (interfaceC113135SiB8u != 0) {
                                                        new C152507Bj(abstractC187648sHA024.A00);
                                                        abstractC187648sHA025 = ((AbstractC187648sH) interfaceC113135SiB8u).A02(AnonymousClass632.class, "business_thread_response_feedback");
                                                        if (abstractC187648sHA025 != null) {
                                                        }
                                                    }
                                                    c5qf.A0p = businessFeedbackMetadata;
                                                    xmaContentLoggingMetadata = null;
                                                    if (interfaceC113135SiB8u != 0) {
                                                        xmaContentLoggingMetadata = new XmaContentLoggingMetadata(new C9DD(abstractC187648sHA023.A00));
                                                    }
                                                    c5qf.A0y = xmaContentLoggingMetadata;
                                                    int iAza2 = c112385Of.Aza(iA04);
                                                    ImmutableMap immutableMap2 = EnumC113185Sp.A00;
                                                    Integer numValueOf22 = Integer.valueOf(iAza2);
                                                    obj = immutableMap2.get(numValueOf22);
                                                    if (obj != null) {
                                                    }
                                                }
                                                strOptString = null;
                                            }
                                            arrayListA0t = null;
                                        }
                                        strA0A = c7fpAYP.A0A(AbstractC93724aA.A00(1001));
                                        strA0A2 = c7fpAYP.A0A(AbstractC93724aA.A00(1002));
                                        strA0A3 = c7fpAYP.A0A(AbstractC93724aA.A00(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
                                        strA0A4 = c7fpAYP.A0A(AbstractC93724aA.A00(1003));
                                        enumC198319Ym = (EnumC198319Ym) c7fpAYP.A09(AbstractC93724aA.A00(1008), EnumC198319Ym.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                        String strA007 = AbstractC93724aA.A00(1007);
                                        JSONObject jSONObject7 = c7fpAYP.A00;
                                        lValueOf = Long.valueOf(jSONObject7.optLong(strA007));
                                        enumC142706lu = (EnumC142706lu) c7fpAYP.A09("bot_response_product_type", EnumC142706lu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                        strA0A5 = c7fpAYP.A0A("original_prompt_text");
                                        z2 = jSONObject7.isNull("is_error") ^ true;
                                        if (c7fpAYP == null) {
                                        }
                                        orcaTempMessageAttachmentListFromOrcaTempMessageList = ChildResultSetUtils.getOrcaTempMessageAttachmentListFromOrcaTempMessageList(c112385Of, iA04);
                                        if (orcaTempMessageAttachmentListFromOrcaTempMessageList != null) {
                                        }
                                        enumC142716lv = null;
                                        if (c7fpAYP != null) {
                                        }
                                        arrayListA0t = null;
                                    } else {
                                        if (c7fpAYP != null) {
                                            strA0A = c7fpAYP.A0A(AbstractC93724aA.A00(1001));
                                            strA0A2 = c7fpAYP.A0A(AbstractC93724aA.A00(1002));
                                            strA0A3 = c7fpAYP.A0A(AbstractC93724aA.A00(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
                                            strA0A4 = c7fpAYP.A0A(AbstractC93724aA.A00(1003));
                                            enumC198319Ym = (EnumC198319Ym) c7fpAYP.A09(AbstractC93724aA.A00(1008), EnumC198319Ym.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                            String strA0072 = AbstractC93724aA.A00(1007);
                                            JSONObject jSONObject72 = c7fpAYP.A00;
                                            lValueOf = Long.valueOf(jSONObject72.optLong(strA0072));
                                            enumC142706lu = (EnumC142706lu) c7fpAYP.A09("bot_response_product_type", EnumC142706lu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                            strA0A5 = c7fpAYP.A0A("original_prompt_text");
                                            if (jSONObject72.isNull("is_error") ^ true) {
                                            }
                                        } else {
                                            strA0A = null;
                                            strA0A2 = null;
                                            strA0A3 = null;
                                            strA0A4 = null;
                                            enumC198319Ym = null;
                                            lValueOf = null;
                                            enumC142706lu = null;
                                            strA0A5 = null;
                                        }
                                        if (c7fpAYP == null) {
                                        }
                                        orcaTempMessageAttachmentListFromOrcaTempMessageList = ChildResultSetUtils.getOrcaTempMessageAttachmentListFromOrcaTempMessageList(c112385Of, iA04);
                                        if (orcaTempMessageAttachmentListFromOrcaTempMessageList != null) {
                                        }
                                        enumC142716lv = null;
                                        if (c7fpAYP != null) {
                                        }
                                        arrayListA0t = null;
                                    }
                                }
                            }
                        }
                        C2N6.A07(objValueOf, str2);
                        throw C0RU.createAndThrow();
                    }
                } else {
                    C152227Af c152227AfBOq = interfaceC113135SiB8u.BOq();
                    if (c152227AfBOq == null) {
                        C18960nH.A0F("com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator", "Unexpected null wordEffects value.");
                        c5qf.A13 = immutableListBuild;
                        if (c112385Of.mResultSet.getNullableInteger(iA04, 95) == null) {
                        }
                    } else {
                        ImmutableList immutableListA03 = c152227AfBOq.A03(AbstractC93724aA.A00(1304));
                        ImmutableList immutableListA032 = c152227AfBOq.A03(AbstractC93724aA.A00(1303));
                        if (immutableListA03.size() != immutableListA032.size()) {
                            str = "com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator";
                            objArr = new Object[]{immutableListA03, immutableListA032};
                            C18960nH.A0O(str, "Magic words offsets %s and length %s mismatch.", objArr);
                            c5qf.A13 = immutableListBuild;
                            if (c112385Of.mResultSet.getNullableInteger(iA04, 95) == null) {
                            }
                        } else {
                            builder = ImmutableList.builder();
                            for (int i9 = 0; i9 < immutableListA03.size(); i9++) {
                                int iA06 = AbstractC93754aD.A06(immutableListA03, i9);
                                int iA062 = AbstractC93754aD.A06(immutableListA032, i9);
                                if (iA062 > 0 && iA06 >= 0) {
                                    builder.add((Object) new MagicWordRange(null, iA062, iA06, false));
                                }
                            }
                            immutableListBuild = builder.build();
                            c5qf.A13 = immutableListBuild;
                            if (c112385Of.mResultSet.getNullableInteger(iA04, 95) == null) {
                            }
                        }
                    }
                }
            } else {
                arrayListA0t2.add(list.get((list.size() - 1) - iA04));
            }
        }
        boolean z5 = i == 4;
        boolean z6 = true;
        if (i2 != 4) {
            z6 = false;
            z = i2 == 3;
        }
        C5T1 c5t1 = new C5T1();
        c5t1.A03 = z5;
        c5t1.A04 = z6;
        c5t1.A05 = z;
        c5t1.A02 = false;
        c5t1.A00 = threadKey;
        c5t1.A01(ImmutableList.copyOf((Collection) arrayListA0t2));
        return c5t1.A00();
    }

    public final MessagesCollection A05(EnumC52332Tp enumC52332Tp, ThreadKey threadKey, C112385Of c112385Of, C180768er c180768er, Capabilities capabilities, Boolean bool, Map map, int i, int i2) {
        C02M.A05("MessagesCollection.translateFromQueryResult", 2011331752);
        try {
            MessagesCollection messagesCollectionA04 = A04(enumC52332Tp, threadKey, this, c112385Of, c180768er, capabilities, bool, null, null, map, i, i2);
            C02M.A00(-2123649833);
            return messagesCollectionA04;
        } catch (Throwable th) {
            C02M.A00(1894073116);
            throw th;
        }
    }

    public ParticipantInfo A06(ThreadKey threadKey, C112385Of c112385Of, Map map, int i) {
        ThreadParticipant threadParticipant;
        if (map != null && (threadParticipant = (ThreadParticipant) map.get(Long.toString(c112385Of.BCz(i)))) != null) {
            return threadParticipant.A05;
        }
        C79113lz c79113lz = new C79113lz();
        c79113lz.A0A = AbstractC93744aC.A0P(c112385Of.BCz(i));
        c79113lz.A07 = A03(threadKey, c112385Of, i);
        c79113lz.A0C = C1CS.A05;
        return c79113lz.A00();
    }

    public ThreadKey A07(ThreadKey threadKey, C112385Of c112385Of, int i) {
        return threadKey;
    }

    public void A08(EnumC52332Tp enumC52332Tp, FbUserSession fbUserSession, C5QF c5qf, ThreadKey threadKey, C112385Of c112385Of, Capabilities capabilities, Boolean bool, int i) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        EnumC52332Tp enumC52332Tp2 = enumC52332Tp;
        C1283762p orcaTempMessageReactionListFromOrcaTempMessageList = ChildResultSetUtils.getOrcaTempMessageReactionListFromOrcaTempMessageList(c112385Of, i);
        if (orcaTempMessageReactionListFromOrcaTempMessageList != null && orcaTempMessageReactionListFromOrcaTempMessageList.mResultSet.getCount() != 0) {
            C4G6 hashMultimap = new HashMultimap();
            for (int i2 = 0; i2 < orcaTempMessageReactionListFromOrcaTempMessageList.mResultSet.getCount(); i2++) {
                String string = orcaTempMessageReactionListFromOrcaTempMessageList.mResultSet.getString(i2, 3);
                Integer num = C0RG.A00;
                if (string == null) {
                    C2N6.A07(string, "reactionUnicode");
                    throw C0RU.createAndThrow();
                }
                hashMultimap.Cjv(string, new ReactionMetaData(UserKey.A00(Long.valueOf(orcaTempMessageReactionListFromOrcaTempMessageList.mResultSet.getLong(i2, 0))), num, 0L, string));
            }
            c5qf.A0C(hashMultimap);
        }
        this.A03.get();
        if (enumC52332Tp == null) {
            enumC52332Tp2 = EnumC52332Tp.A0E;
        }
        if (C113245Sz.A00(enumC52332Tp2, threadKey, capabilities, bool)) {
            TempMessageReactionListUtil.A00(c5qf, ChildResultSetUtils.getOrcaTempMessageReactionsV2CountListFromOrcaTempMessageList(c112385Of, i));
            return;
        }
        CQLResultSet cQLResultSet = c112385Of.mResultSet;
        CQLResultSet cQLResultSetA02 = cQLResultSet instanceof JQLResultSet ? ((JQLResultSet) cQLResultSet).A02("reactionsSummary", i) : ChildResultSetUtils.getOrcaTempMessageReactionsSummaryFromOrcaTempMessageListNative((CQLResultSetImpl) cQLResultSet, i);
        if (cQLResultSetA02 == null || cQLResultSetA02.getCount() == 0) {
            return;
        }
        ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(3);
        String string2 = cQLResultSetA02.getString(0, 4);
        Integer nullableInteger = cQLResultSetA02.getNullableInteger(0, 1);
        String string3 = cQLResultSetA02.getString(0, 5);
        Integer nullableInteger2 = cQLResultSetA02.getNullableInteger(0, 2);
        String string4 = cQLResultSetA02.getString(0, 6);
        Integer nullableInteger3 = cQLResultSetA02.getNullableInteger(0, 3);
        if (string2 != null && nullableInteger != null && (iIntValue3 = nullableInteger.intValue()) > 0) {
            Boolean nullableBoolean = cQLResultSetA02.getNullableBoolean(0, 8);
            builderBuilderWithExpectedSize.add((Object) new MessageReactionCount(string2, null, null, iIntValue3, 0L, nullableBoolean != null ? nullableBoolean.booleanValue() : false));
        }
        if (string3 != null && nullableInteger2 != null && (iIntValue2 = nullableInteger2.intValue()) > 0) {
            Boolean nullableBoolean2 = cQLResultSetA02.getNullableBoolean(0, 9);
            builderBuilderWithExpectedSize.add((Object) new MessageReactionCount(string3, null, null, iIntValue2, 0L, nullableBoolean2 != null ? nullableBoolean2.booleanValue() : false));
        }
        if (string4 != null && nullableInteger3 != null && (iIntValue = nullableInteger3.intValue()) > 0) {
            Boolean nullableBoolean3 = cQLResultSetA02.getNullableBoolean(0, 10);
            builderBuilderWithExpectedSize.add((Object) new MessageReactionCount(string4, null, null, iIntValue, 0L, nullableBoolean3 != null ? nullableBoolean3.booleanValue() : false));
        }
        ImmutableList immutableListBuild = builderBuilderWithExpectedSize.build();
        if (immutableListBuild.isEmpty()) {
            return;
        }
        ImmutableList.m410of();
        c5qf.A0l = new MessageReactionsCount(immutableListBuild, cQLResultSetA02.getInteger(0, 7), false);
    }

    public void A09(C5QF c5qf, C112385Of c112385Of, int i) {
    }

    public void A0A(C8WK c8wk, C112385Of c112385Of, String str, int i) {
    }
}

package p000X;

import android.content.ContentValues;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadGameData;
import com.facebook.messaging.model.threads.ThreadMetadata;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.4ng */
/* loaded from: classes4.dex */
public final class C101034ng {
    public final FbUserSession A00;
    public final C37991kY A01;
    public final C2A7 A06;
    public final C101044nh A07;
    public final C0M4 A03 = new C271818c(100250);
    public final C02P A02 = (C02P) C272118f.A01(131141);
    public final C0M4 A04 = new C271918d(147488);
    public final C0M4 A05 = new C271918d(67778);

    public C101034ng(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        C37991kY c37991kY = (C37991kY) AbstractC272018e.A05(98420);
        C2A7 c2a7 = (C2A7) C272118f.A01(16759);
        C101044nh c101044nh = (C101044nh) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 49184);
        this.A01 = c37991kY;
        this.A06 = c2a7;
        this.A07 = c101044nh;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC50882Mq A00(Message message) {
        boolean z;
        C2A9 c2a9A04 = message.A04();
        if (c2a9A04 != C2A9.A0D) {
            z = c2a9A04 == C2A9.A0E;
        }
        boolean z2 = c2a9A04 == C2A9.A0E;
        C272118f.A01(68784);
        C208089uI c208089uIA00 = C4HS.A00(message);
        if (c208089uIA00 != null) {
            z = !c208089uIA00.A05;
            z2 = c208089uIA00.A07;
        }
        return z ? z2 ? EnumC50882Mq.A06 : EnumC50882Mq.A07 : EnumC50882Mq.A03;
    }

    public static ImmutableMap A01(ImmutableSet immutableSet, Object obj, Object obj2) {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        if (obj2 != null) {
            builderA0O.put(obj, obj2);
        }
        C4GG it = immutableSet.iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            if (!entryA13.getKey().equals(obj)) {
                builderA0O.put(entryA13);
            }
        }
        return builderA0O.build();
    }

    public static boolean A02(Message message, Message message2) {
        C2A9 c2a9A04;
        C2A9 c2a9;
        if (message2 != null && ((c2a9A04 = message2.A04()) != (c2a9 = C2A9.A0M) || message.A04() != C2A9.A0A)) {
            if (c2a9A04 == C2A9.A0N && message.A04() == c2a9) {
                return false;
            }
            if (c2a9A04 == C2A9.A0A && message.A04() == c2a9 && message.A04 <= message2.A04) {
                return false;
            }
        }
        return true;
    }

    public ThreadSummary A03(Message message, MessagesCollection messagesCollection, ThreadSummary threadSummary, C34041G1k c34041G1k, Integer num, long j) {
        String str;
        String str2;
        ThreadSummary threadSummary2 = threadSummary;
        String str3 = threadSummary.A1w;
        if (str3 != null && (str2 = message.A1f) != null && str2.equals(str3)) {
            C2MQ c2mq = new C2MQ(threadSummary);
            c2mq.A1w = null;
            c2mq.A1x = null;
            threadSummary2 = new ThreadSummary(c2mq);
        }
        ImmutableSet immutableSet = C2A7.A07;
        if (Publicity.A02.equals(message.A06()) || messagesCollection.A04() == null || ((str = message.A1f) != null && str.equals(messagesCollection.A04().A1f))) {
            return A04(message, threadSummary2, c34041G1k, num, j);
        }
        C2MQ c2mq2 = new C2MQ(threadSummary2);
        c2mq2.A0L = j;
        return new ThreadSummary(c2mq2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:394:0x035d, code lost:
    
        if (com.google.common.base.Objects.equal(r23.A1f, r24.A1p) == false) goto L395;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0373, code lost:
    
        if (p000X.C2P5.A0H(r24) != false) goto L391;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:339:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x03e1 A[PHI: r5
      0x03e1: PHI (r5v1 com.facebook.messaging.model.messages.ParticipantInfo) = 
      (r5v0 com.facebook.messaging.model.messages.ParticipantInfo)
      (r5v4 com.facebook.messaging.model.messages.ParticipantInfo)
     binds: [B:433:0x03dc, B:435:0x03df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x03ee A[PHI: r5
      0x03ee: PHI (r5v3 com.facebook.messaging.model.messages.ParticipantInfo) = 
      (r5v1 com.facebook.messaging.model.messages.ParticipantInfo)
      (r5v4 com.facebook.messaging.model.messages.ParticipantInfo)
     binds: [B:437:0x03ec, B:435:0x03df] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ThreadSummary A04(Message message, ThreadSummary threadSummary, C34041G1k c34041G1k, Integer num, long j) {
        InterfaceC22304AjR interfaceC22304AjR;
        ContentAppAttribution contentAppAttribution;
        SecretString secretStringA0E;
        long j2;
        C2A9 c2a9A04;
        C2A9 c2a9;
        EnumC28011By enumC28011By;
        C121885oW c121885oW;
        String str;
        String str2;
        ImmutableMap immutableMap;
        String str3;
        ParticipantInfo participantInfo;
        FbUserSession fbUserSession = this.A00;
        ThreadKey threadKey = threadSummary.A0i;
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        ImmutableSet immutableSet = C2A7.A07;
        if (genericAdminMessageInfo != null && "GAME_SCORE".equals(genericAdminMessageInfo.A09) && genericAdminMessageInfo.A0K) {
            C0M4 c0m4 = this.A03;
            C34379GKt c34379GKt = (C34379GKt) c0m4.get();
            ImmutableList immutableListA01 = c34379GKt.A01(fbUserSession, new SingletonImmutableSet(threadKey), new String[]{"thread_key", "game_data"});
            if (immutableListA01.isEmpty()) {
                C0NH c0nhA0I = C18N.A0I(c34379GKt.A02);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Threadkey ");
                sbA0k.append(threadKey);
                c0nhA0I.DBH(C09D.A00("DbThreadMetadataUtil", AnonymousClass001.A0e(" does not have metadata", sbA0k)));
            } else {
                ThreadMetadata threadMetadata = (ThreadMetadata) immutableListA01.get(0);
                if (threadMetadata != null && (immutableMap = threadMetadata.A03) != null && (str3 = genericAdminMessageInfo.A0C) != null && (participantInfo = message.A0L) != null) {
                    ImmutableSet immutableSetEntrySet = immutableMap.entrySet();
                    String str4 = participantInfo.A0G.f3830id;
                    int i = genericAdminMessageInfo.A00;
                    ThreadGameData threadGameData = new ThreadGameData();
                    threadGameData.A01 = str4;
                    threadGameData.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ImmutableMap immutableMapA01 = A01(immutableSetEntrySet, str3, threadGameData);
                    C34379GKt c34379GKt2 = (C34379GKt) c0m4.get();
                    C2N6.A07(threadKey, "threadKey");
                    ThreadMetadata threadMetadata2 = new ThreadMetadata(threadKey, null, ImmutableMap.copyOf((Map) immutableMapA01), 0, true);
                    String[] strArr = {"game_data"};
                    ImmutableList immutableListM411of = ImmutableList.m411of((Object) threadMetadata2);
                    SQLiteDatabase sQLiteDatabaseA06 = AbstractC93764aE.A06(fbUserSession);
                    try {
                        AbstractC058503g.A01(sQLiteDatabaseA06, -858107089);
                        SingletonImmutableSet singletonImmutableSet = new SingletonImmutableSet(strArr[0]);
                        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                        int size = immutableListM411of.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ThreadMetadata threadMetadata3 = (ThreadMetadata) immutableListM411of.get(i2);
                            if (singletonImmutableSet.contains("game_data") && threadMetadata3.A03 != null) {
                                c34379GKt2.A00.get();
                                contentValuesA0A.put("game_data", GHZ.A00(threadMetadata3.A03));
                            }
                            if (singletonImmutableSet.contains("mentorship_data") && threadMetadata3.A02 != null) {
                                try {
                                    contentValuesA0A.put("mentorship_data", ((C47P) c34379GKt2.A01.get()).A0T(threadMetadata3.A02));
                                } catch (AbstractC79203mA e) {
                                    C18960nH.A0H("DbThreadMetadataUtil", "Failed to update mentorship data", e);
                                }
                            }
                            if (singletonImmutableSet.contains("room_associated_group_can_viewer_create_chats")) {
                                AbstractC93744aC.A16(contentValuesA0A, "room_associated_group_can_viewer_create_chats", threadMetadata3.A04);
                            }
                            if (singletonImmutableSet.contains("room_associated_group_rooms_count")) {
                                C18N.A1B(contentValuesA0A, "room_associated_group_rooms_count", threadMetadata3.A00);
                            }
                            sQLiteDatabaseA06.update(AbstractC76793hO.A00(679), contentValuesA0A, "thread_key=?", new String[]{threadMetadata3.A01.A0z()});
                            contentValuesA0A.clear();
                        }
                        sQLiteDatabaseA06.setTransactionSuccessful();
                        AbstractC058503g.A03(sQLiteDatabaseA06, -9027853);
                    } catch (Throwable th) {
                        AbstractC058503g.A03(sQLiteDatabaseA06, -2047658737);
                        throw th;
                    }
                }
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ParticipantInfo participantInfo2 = message.A0L;
        arrayListA0t.add(participantInfo2);
        C4GG it = threadSummary.A1G.iterator();
        while (it.hasNext()) {
            ParticipantInfo participantInfo3 = (ParticipantInfo) it.next();
            if (participantInfo2 == null || !Objects.equal(participantInfo3.A0G, participantInfo2.A0G)) {
                arrayListA0t.add(participantInfo3);
            }
        }
        C101044nh c101044nh = this.A07;
        String strA13 = AbstractC93734aB.A13(message);
        String strTrim = strA13;
        String str5 = C101044nh.A0B;
        if (strA13 != null && (strTrim = strA13.trim()) != null && strTrim.length() > 120) {
            strTrim = AnonymousClass001.A0d(strTrim, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        }
        String strA08 = null;
        if (((C8Z5) this.A05.get()).A00(fbUserSession, message)) {
            SecretString secretStringA0E2 = message.A0E();
            if (secretStringA0E2 == null || (str2 = secretStringA0E2.A00) == null) {
                MessageRepliedTo messageRepliedTo = message.A0G;
                if (messageRepliedTo != null) {
                    String strTrim2 = messageRepliedTo.A0E;
                    if (!TextUtils.isEmpty(strTrim2)) {
                        if (strTrim2 != null && (strTrim2 = strTrim2.trim()) != null && strTrim2.length() > 120) {
                            strTrim2 = AnonymousClass001.A0d(strTrim2, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                        }
                        strTrim = strTrim2;
                    }
                }
            } else {
                strA08 = str2;
            }
        } else if (!C2A7.A0I(message) || Platform.stringIsNullOrEmpty(strA13)) {
            if (C4IA.A03(message)) {
                EnumC28011By enumC28011By2 = threadSummary.A0c;
                if (enumC28011By2 == null || enumC28011By2 != EnumC28011By.A0E || (secretStringA0E = message.A0E()) == null) {
                    C1925596a c1925596a = (C1925596a) AbstractC272018e.A09(c101044nh.A00, 67177);
                    ParticipantInfo participantInfo4 = message.A0K;
                    if (participantInfo4 == null) {
                        participantInfo4 = participantInfo2;
                        if (participantInfo2 != null) {
                            boolean z = Objects.equal(participantInfo4.A0G, C101044nh.A00(c101044nh));
                            int iA00 = c1925596a.A00(fbUserSession, message.A0V, z);
                            Resources resources = c101044nh.A01.getResources();
                            strA13 = z ? resources.getString(iA00) : AbstractC93744aC.A0l(resources, participantInfo4.A0A.A00, iA00);
                        }
                    }
                } else {
                    strA13 = secretStringA0E.A00;
                    if (AbstractC29281Ij.A0A(strA13)) {
                    }
                }
            } else if (C101044nh.A04(message)) {
                strA08 = c101044nh.A07(message, threadSummary.BIp());
            } else if (AnonymousClass001.A1U(AbstractC272018e.A09(c101044nh.A00, 98455)) && (contentAppAttribution = message.A0A) != null && !AbstractC29281Ij.A0A(contentAppAttribution.A06)) {
                strA08 = c101044nh.A08(message, threadSummary.BIp());
            } else if (Platform.stringIsNullOrEmpty(strTrim) || ((interfaceC22304AjR = message.A09) != null && ((C184138lP) c101044nh.A03.get()).A00(interfaceC22304AjR, AnonymousClass001.A1N((message.A06 > 0L ? 1 : (message.A06 == 0L ? 0 : -1)))).D7L())) {
                strA13 = C101044nh.A02(message, threadSummary.BIp(), threadSummary, c101044nh);
            }
            strA08 = strA13;
        } else {
            strA08 = strA13;
        }
        long j3 = message.A05;
        long j4 = j3;
        Integer num2 = C0RG.A01;
        if (num == num2 || c34041G1k.A01) {
            j4 = threadSummary.A0N;
        }
        C2MQ c2mq = new C2MQ(threadSummary);
        c2mq.A0N = j4;
        c2mq.A0A = j3;
        c2mq.A21 = strTrim;
        c2mq.A0e = participantInfo2;
        this.A04.get();
        c2mq.A0w = null;
        c2mq.A0E(ImmutableList.copyOf((Collection) arrayListA0t));
        c2mq.A09(A00(message));
        c2mq.A1i = strA08;
        c2mq.A2A = false;
        boolean zA1N = AnonymousClass001.A1N((j > (-1L) ? 1 : (j == (-1L) ? 0 : -1)));
        if (zA1N) {
            c2mq.A05 = num.intValue() != 0 ? threadSummary.A05 - 1 : threadSummary.A05 + 1;
        }
        EnumC32552FPc enumC32552FPc = c34041G1k.A00;
        if (enumC32552FPc == null) {
            C2A9 c2a9A042 = message.A04();
            if (c2a9A042 == C2A9.A07) {
                boolean z2 = A00(message) == EnumC50882Mq.A03;
                if (num != num2 && !z2) {
                    UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession).A02);
                    if (participantInfo2 == null || Objects.equal(participantInfo2.A0G, userKeyA0a)) {
                        if (c2a9A042 != C2A9.A0M && this.A02 == C02P.A0X) {
                        }
                        c2mq.A0C = j4;
                        j2 = 0;
                    }
                    if (num == C0RG.A00) {
                    }
                }
            }
            String str6 = message.A1f;
            c2mq.A1p = str6;
            c2a9A04 = message.A04();
            c2a9 = C2A9.A04;
            if (c2a9A04 == c2a9 && genericAdminMessageInfo != null && "THREAD_EPHEMERAL_SEND_MODE".equals(genericAdminMessageInfo.A09) && num != num2) {
                c2mq.A0F = genericAdminMessageInfo.A02;
            }
            if (C2A7.A0O(message) && num != num2 && genericAdminMessageInfo != null) {
                ThreadCustomization threadCustomizationBIp = threadSummary.BIp();
                C24750yX.A0G(threadCustomizationBIp, 0);
                String str7 = threadCustomizationBIp.A02;
                String str8 = threadCustomizationBIp.A01;
                NicknamesMap nicknamesMap = threadCustomizationBIp.A00;
                if (c2a9A04 == c2a9) {
                    String strA00 = ECE.A00(38);
                    String str9 = genericAdminMessageInfo.A09;
                    if (!strA00.equals(str9) && ECE.A00(22).equals(str9) && (str = genericAdminMessageInfo.A0H) != null) {
                        String str10 = genericAdminMessageInfo.A0E;
                        ImmutableSet immutableSetEntrySet2 = nicknamesMap.A00(this.A01).entrySet();
                        if (AbstractC29281Ij.A0A(str10)) {
                            str10 = null;
                        }
                        nicknamesMap = new NicknamesMap(A01(immutableSetEntrySet2, str, str10));
                    }
                }
                c2mq.A07(new ThreadCustomization(nicknamesMap, str8, str7));
            }
            enumC28011By = threadSummary.A0c;
            if (enumC28011By != null && enumC28011By.A03() && C2A7.A0B(fbUserSession, message)) {
                c2mq.A0c = EnumC28011By.A0M;
            }
            if (!Publicity.A02.equals(message.A06()) && zA1N) {
                c2mq.A0L = j;
            }
            c2mq.A0I(genericAdminMessageInfo == null ? genericAdminMessageInfo.A09 : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
            if (message.A2G) {
                c2mq.A1q = str6;
                c2mq.A1f = message.A1X;
            }
            c2mq.A1o = message.A1Z;
            c2mq.A0J(C8ZG.A01(message));
            C58462jc c58462jcA00 = C8ZG.A00(message);
            c2mq.A0W = (c58462jcA00 != null || (c121885oW = (C121885oW) c58462jcA00.A0L(322316244, C121885oW.class, 423528630)) == null) ? null : AbstractC121895oX.A00(c121885oW);
            c2mq.A2D = (threadSummary.A2D && C2A7.A0I(message)) ? false : true;
            return new ThreadSummary(c2mq);
        }
        if (enumC32552FPc == EnumC32552FPc.MARK_READ || (enumC32552FPc == EnumC32552FPc.KEEP_AS_IS && !C2P5.A0H(threadSummary))) {
            c2mq.A0C = j3;
            j2 = 0;
        }
        j2 = threadSummary.A0O + 1;
        c2mq.A0O = j2;
        String str62 = message.A1f;
        c2mq.A1p = str62;
        c2a9A04 = message.A04();
        c2a9 = C2A9.A04;
        if (c2a9A04 == c2a9) {
            c2mq.A0F = genericAdminMessageInfo.A02;
        }
        if (C2A7.A0O(message)) {
            ThreadCustomization threadCustomizationBIp2 = threadSummary.BIp();
            C24750yX.A0G(threadCustomizationBIp2, 0);
            String str72 = threadCustomizationBIp2.A02;
            String str82 = threadCustomizationBIp2.A01;
            NicknamesMap nicknamesMap2 = threadCustomizationBIp2.A00;
            if (c2a9A04 == c2a9) {
            }
            c2mq.A07(new ThreadCustomization(nicknamesMap2, str82, str72));
        }
        enumC28011By = threadSummary.A0c;
        if (enumC28011By != null) {
            c2mq.A0c = EnumC28011By.A0M;
        }
        if (!Publicity.A02.equals(message.A06())) {
            c2mq.A0L = j;
        }
        c2mq.A0I(genericAdminMessageInfo == null ? genericAdminMessageInfo.A09 : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
        if (message.A2G) {
        }
        c2mq.A1o = message.A1Z;
        c2mq.A0J(C8ZG.A01(message));
        C58462jc c58462jcA002 = C8ZG.A00(message);
        c2mq.A0W = (c58462jcA002 != null || (c121885oW = (C121885oW) c58462jcA002.A0L(322316244, C121885oW.class, 423528630)) == null) ? null : AbstractC121895oX.A00(c121885oW);
        c2mq.A2D = (threadSummary.A2D && C2A7.A0I(message)) ? false : true;
        return new ThreadSummary(c2mq);
    }
}

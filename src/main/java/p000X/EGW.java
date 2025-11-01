package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchMoreMessagesParams;
import com.facebook.messaging.service.model.FetchMoreMessagesResult;
import com.facebook.messaging.service.model.FetchMoreRecentMessagesParams;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchFail;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchStart;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.JsonObject;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EGW implements C4EX, CallerContextable {
    public static final String __redex_internal_original_name = "ThreadViewLoader";
    public Context A00;
    public FbUserSession A01;
    public C475727j A02;
    public C475727j A03;
    public C4G2 A04;
    public C1XE A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public GI8 A0F;
    public C100864nP A0G;
    public C51S A0H;
    public C33403Fp3 A0I;
    public Ff6 A0J;
    public GKV A0K;
    public GKV A0L;
    public EGX A0M;
    public boolean A0N;
    public boolean A0O;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0076 A[Catch: all -> 0x01f7, TryCatch #1 {all -> 0x01f7, blocks: (B:141:0x001e, B:142:0x003b, B:144:0x0041, B:147:0x0055, B:149:0x0059, B:152:0x0063, B:161:0x0076, B:163:0x0080, B:164:0x0086, B:165:0x008c, B:167:0x0094, B:169:0x00a6, B:171:0x00d0, B:172:0x00e5), top: B:242:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x011e A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:178:0x0118, B:180:0x011e, B:181:0x0127, B:182:0x012f, B:184:0x0135, B:186:0x013d, B:188:0x0143, B:189:0x0146, B:191:0x014a, B:193:0x0150, B:194:0x0154, B:195:0x015a, B:197:0x0160, B:199:0x0170, B:200:0x0173, B:202:0x017f, B:203:0x0183, B:204:0x018b, B:206:0x0191, B:208:0x019a, B:210:0x01a0, B:213:0x01a8, B:215:0x01ac, B:217:0x01b2, B:223:0x01be, B:224:0x01c2), top: B:241:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0127 A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:178:0x0118, B:180:0x011e, B:181:0x0127, B:182:0x012f, B:184:0x0135, B:186:0x013d, B:188:0x0143, B:189:0x0146, B:191:0x014a, B:193:0x0150, B:194:0x0154, B:195:0x015a, B:197:0x0160, B:199:0x0170, B:200:0x0173, B:202:0x017f, B:203:0x0183, B:204:0x018b, B:206:0x0191, B:208:0x019a, B:210:0x01a0, B:213:0x01a8, B:215:0x01ac, B:217:0x01b2, B:223:0x01be, B:224:0x01c2), top: B:241:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01d7 A[Catch: all -> 0x01ff, TryCatch #2 {all -> 0x01ff, blocks: (B:140:0x0008, B:175:0x00f0, B:177:0x00fb, B:225:0x01cc, B:227:0x01d7, B:228:0x01d9, B:229:0x01e8, B:236:0x01fb, B:237:0x01fe, B:176:0x00f5), top: B:244:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x01e8 A[Catch: all -> 0x01ff, TRY_LEAVE, TryCatch #2 {all -> 0x01ff, blocks: (B:140:0x0008, B:175:0x00f0, B:177:0x00fb, B:225:0x01cc, B:227:0x01d7, B:228:0x01d9, B:229:0x01e8, B:236:0x01fb, B:237:0x01fe, B:176:0x00f5), top: B:244:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0086 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private EGX A00(FbUserSession fbUserSession, DataFetchDisposition dataFetchDisposition, MessagesCollection messagesCollection, ThreadSummary threadSummary, User user, ImmutableMap immutableMap, boolean z) {
        int i;
        ImmutableList immutableList;
        long jNow;
        boolean zA1X;
        int i2;
        boolean z2;
        int i3;
        int i4;
        MessagesCollection messagesCollectionA00;
        List listA0Q;
        ImmutableList immutableListBuild;
        int i5;
        boolean z3;
        boolean z4;
        UserKey userKey;
        C02M.A05("ThreadViewLoader.createResult", -1798258475);
        try {
            Preconditions.checkNotNull(threadSummary);
            Preconditions.checkNotNull(messagesCollection);
            GI8 gi8 = this.A0F;
            C02M.A05("MessagesUiReorderer.maybeReorderMessages", -1356718136);
            try {
                immutableList = messagesCollection.A01;
                jNow = gi8.A00.now() - 1800000;
                zA1X = C18N.A1X(C1CO.A08(), 36315026524546395L);
                i2 = 0;
                z2 = false;
                i3 = -1;
            } catch (Throwable th) {
                th = th;
                i = 615561984;
            }
            while (i2 < immutableList.size()) {
                Message message = (Message) immutableList.get(i2);
                ParticipantInfo participantInfo = message.A0L;
                User user2 = (User) gi8.A01.get();
                if (user2 == null || participantInfo == null || (userKey = participantInfo.A0G) == null) {
                    z4 = false;
                    if (jNow > message.A05) {
                        if (z4) {
                        }
                        i3 = i2;
                        i2++;
                        z2 = z4;
                    } else if (i3 != -1) {
                        if (!z4 || !z2) {
                            break;
                        }
                    } else {
                        break;
                    }
                    if (!zA1X) {
                        ImmutableList immutableList2 = C2A7.A06;
                        if (message.A04 != 0) {
                            jNow = Math.min(jNow, message.A04);
                        }
                    }
                    i3 = i2;
                    i2++;
                    z2 = z4;
                } else {
                    z4 = true;
                    if (!Objects.equal(user2.A0n, userKey)) {
                    }
                    if (jNow > message.A05) {
                    }
                    if (!zA1X) {
                    }
                    i3 = i2;
                    i2++;
                    z2 = z4;
                }
                C02M.A00(i);
                throw th;
            }
            try {
                if (i3 != -1) {
                    Message messageA0i = AbstractC93734aB.A0i(immutableList, 0);
                    int i6 = 1;
                    while (i6 <= i3) {
                        Message message2 = (Message) immutableList.get(i6);
                        if (C2A7.A00(messageA0i) < C2A7.A00(message2)) {
                            ArrayList arrayListA02 = AbstractC29301Ir.A02(immutableList);
                            Collections.sort(arrayListA02.subList(0, i3 + 1), new C36122HFm());
                            C5T1 c5t1A00 = MessagesCollection.A00(messagesCollection);
                            c5t1A00.A01(ImmutableList.copyOf((Collection) arrayListA02));
                            messagesCollectionA00 = c5t1A00.A00();
                            if (C18960nH.A01.BYv(2)) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("  Before Messages:\n");
                                GI8.A00(messagesCollection, sbA0k);
                                sbA0k.append("  After Messages:\n");
                                GI8.A00(messagesCollectionA00, sbA0k);
                            }
                            C02M.A00(1201790347);
                            C5QQ c5qq = (C5QQ) C1C7.A04(fbUserSession, 49653);
                            ThreadKey threadKey = threadSummary.A0i;
                            listA0Q = c5qq.A0Q(threadKey);
                            C24750yX.A0G(listA0Q, 1);
                            C02M.A05("MessageDeduper.dedupMessages", 1071638591);
                            if (listA0Q.isEmpty()) {
                                HashSet hashSetA0x = AnonymousClass001.A0x();
                                Iterator it = listA0Q.iterator();
                                while (it.hasNext()) {
                                    Message messageA0h = AbstractC93734aB.A0h(it);
                                    String str = messageA0h.A1f;
                                    if (str != null && str.length() != 0) {
                                        hashSetA0x.add(str);
                                    }
                                    String str2 = messageA0h.A1q;
                                    if (str2 != null && str2.length() != 0) {
                                        hashSetA0x.add(str2);
                                    }
                                }
                                C4GG c4ggA0e = C18N.A0e(messagesCollectionA00.A01);
                                while (c4ggA0e.hasNext()) {
                                    Message messageA0h2 = AbstractC93734aB.A0h(c4ggA0e);
                                    if (C07260Aa.A00(hashSetA0x).remove(messageA0h2.A1f)) {
                                        C4IA.A02(messageA0h2);
                                    }
                                    if (C07260Aa.A00(hashSetA0x).remove(messageA0h2.A1q)) {
                                        C4IA.A02(messageA0h2);
                                    }
                                }
                                ImmutableList.Builder builder = ImmutableList.builder();
                                Iterator it2 = listA0Q.iterator();
                                while (it2.hasNext()) {
                                    Message messageA0h3 = AbstractC93734aB.A0h(it2);
                                    String str3 = messageA0h3.A1f;
                                    boolean z5 = true;
                                    if (str3 == null || str3.length() == 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                        if (AbstractC12100Xa.A15(hashSetA0x, str3)) {
                                        }
                                    }
                                    String str4 = messageA0h3.A1q;
                                    if (str4 == null || str4.length() == 0 || AbstractC12100Xa.A15(hashSetA0x, str4)) {
                                        z5 = false;
                                    }
                                    if (!z3 && !z5) {
                                        builder.add((Object) messageA0h3);
                                    }
                                }
                                immutableListBuild = builder.build();
                                C24750yX.A0F(immutableListBuild);
                                i5 = 1358891180;
                            } else {
                                immutableListBuild = C18N.A0c();
                                i5 = 1569536224;
                            }
                            C02M.A00(i5);
                            EGX egx = EGX.A08;
                            EGX egx2 = new EGX(dataFetchDisposition, messagesCollectionA00, threadSummary, !ThreadKey.A0k(threadKey) ? C5Sb.TINCAN_DISAPPEARING : C5Sb.UNSPECIFIED, user, immutableListBuild, immutableMap, z);
                            C02M.A00(-1103355877);
                            return egx2;
                        }
                        i6++;
                        messageA0i = message2;
                    }
                    i4 = -273654719;
                } else {
                    i4 = 1007176085;
                }
                if (listA0Q.isEmpty()) {
                }
                C02M.A00(i5);
                EGX egx3 = EGX.A08;
                EGX egx22 = new EGX(dataFetchDisposition, messagesCollectionA00, threadSummary, !ThreadKey.A0k(threadKey) ? C5Sb.TINCAN_DISAPPEARING : C5Sb.UNSPECIFIED, user, immutableListBuild, immutableMap, z);
                C02M.A00(-1103355877);
                return egx22;
            } catch (Throwable th2) {
                th = th2;
                i = 1716861889;
            }
            C02M.A00(i4);
            messagesCollectionA00 = messagesCollection;
            C5QQ c5qq2 = (C5QQ) C1C7.A04(fbUserSession, 49653);
            ThreadKey threadKey2 = threadSummary.A0i;
            listA0Q = c5qq2.A0Q(threadKey2);
            C24750yX.A0G(listA0Q, 1);
            C02M.A05("MessageDeduper.dedupMessages", 1071638591);
        } catch (Throwable th3) {
            C02M.A00(979102888);
            throw th3;
        }
    }

    private EGX A01(FbUserSession fbUserSession, DataFetchDisposition dataFetchDisposition, C5Sb c5Sb, User user, boolean z) {
        ImmutableList immutableListM410of;
        C1CR c1cr;
        UserKey userKey = user.A0n;
        if (userKey.type != EnumC27841Bf.FACEBOOK || (!((c1cr = user.A0X) == C1CR.A03 || c1cr == C1CR.A09) || c5Sb == C5Sb.TINCAN_DISAPPEARING || c5Sb == C5Sb.TINCAN)) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            A0C(this, fbUserSession);
            this.A08.get();
            ThreadKey threadKeyA00 = C51S.A00(this.A0H, userKey);
            C5QQ c5qq = (C5QQ) C1C7.A04(fbUserSession, 49653);
            Preconditions.checkNotNull(threadKeyA00);
            immutableListM410of = ImmutableList.copyOf((Collection) c5qq.A0Q(threadKeyA00));
        }
        return new EGX(dataFetchDisposition, null, null, c5Sb, user, immutableListM410of, null, z);
    }

    public static EGX A02(FbUserSession fbUserSession, FetchThreadResult fetchThreadResult, EGW egw) {
        ImmutableMap immutableMapBuild;
        ImmutableList immutableList = fetchThreadResult.A07;
        User userA03 = A03(egw, immutableList);
        ThreadSummary threadSummary = fetchThreadResult.A05;
        if (threadSummary == null) {
            Preconditions.checkNotNull(userA03);
            return egw.A01(fbUserSession, fetchThreadResult.A02, fetchThreadResult.A06, userA03, fetchThreadResult.A0B);
        }
        if (immutableList == null || C18N.A1X(C1CO.A08(), 36321834047654277L)) {
            immutableMapBuild = null;
        } else {
            ImmutableList immutableList2 = threadSummary.A1B;
            ImmutableMap.Builder builderA15 = ECF.A15();
            C4GG it = immutableList2.iterator();
            while (it.hasNext()) {
                UserKey userKeyA00 = C2NN.A00(AbstractC93734aB.A0j(it));
                C4GG it2 = immutableList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        User userA0Z = C18N.A0Z(it2);
                        UserKey userKey = userA0Z.A0n;
                        if (userKey.equals(userKeyA00)) {
                            builderA15.put(userKey, userA0Z);
                            break;
                        }
                    }
                }
            }
            immutableMapBuild = builderA15.build();
        }
        MessagesCollection messagesCollection = fetchThreadResult.A03;
        Preconditions.checkNotNull(messagesCollection);
        return egw.A00(fbUserSession, fetchThreadResult.A02, messagesCollection, threadSummary, userA03, immutableMapBuild, fetchThreadResult.A0B);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static User A03(EGW egw, ImmutableList immutableList) {
        if (immutableList == null || immutableList.size() != 2) {
            return null;
        }
        return (User) immutableList.get(Objects.equal(((User) immutableList.get(0)).A0n, C18N.A0a(((FbUserSessionImpl) egw.A01).A00)) ? 1 : 0);
    }

    private void A04() {
        ECH.A1I(this.A06);
        this.A0K = null;
        this.A0M = null;
        this.A0L = null;
        this.A0O = false;
        C475727j c475727j = this.A03;
        if (c475727j != null) {
            c475727j.A00(false);
            this.A03 = null;
        }
        C475727j c475727j2 = this.A02;
        if (c475727j2 != null) {
            c475727j2.A00(false);
            this.A02 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x0045 A[Catch: all -> 0x043b, TryCatch #0 {all -> 0x043b, blocks: (B:182:0x0018, B:184:0x001e, B:186:0x0027, B:188:0x002b, B:189:0x0036, B:190:0x0041, B:192:0x0045, B:194:0x005b, B:195:0x0069, B:197:0x006d, B:198:0x0072, B:200:0x0082, B:202:0x0086, B:208:0x009b, B:227:0x00d6, B:229:0x00da, B:231:0x00de, B:241:0x0121, B:243:0x0172, B:233:0x00e8, B:235:0x00ec, B:237:0x00f8, B:238:0x00fa, B:240:0x011e, B:215:0x00b0, B:217:0x00b9, B:219:0x00c1, B:221:0x00c9, B:223:0x00cf, B:206:0x008e, B:207:0x0097, B:335:0x03d9, B:336:0x03fd, B:239:0x0110, B:247:0x017e, B:249:0x0191, B:250:0x0198, B:252:0x019e, B:254:0x01a2, B:255:0x01a8, B:257:0x01b5, B:256:0x01b1, B:258:0x01ba, B:260:0x01be, B:262:0x01c2, B:264:0x01c6, B:266:0x01cc, B:268:0x01d0, B:272:0x01e9, B:274:0x01f3, B:276:0x0203, B:277:0x022e, B:278:0x023e, B:279:0x0247, B:281:0x024d, B:283:0x025b, B:284:0x0268, B:285:0x027b, B:287:0x0281, B:288:0x0293, B:290:0x02d5, B:291:0x02e6, B:292:0x02ef, B:294:0x02f3, B:296:0x02fb, B:297:0x0305, B:299:0x0312, B:301:0x0315, B:303:0x031c, B:305:0x0328, B:306:0x032e, B:307:0x0374, B:309:0x037d, B:311:0x037f, B:313:0x038e, B:315:0x039c, B:338:0x041f, B:340:0x0425, B:341:0x0427, B:318:0x03ab, B:320:0x03af, B:323:0x03b4, B:325:0x03bc, B:327:0x03c0, B:329:0x03c8, B:337:0x03fe, B:332:0x03d0, B:298:0x0306), top: B:348:0x0018, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x00ec A[Catch: all -> 0x043b, TryCatch #0 {all -> 0x043b, blocks: (B:182:0x0018, B:184:0x001e, B:186:0x0027, B:188:0x002b, B:189:0x0036, B:190:0x0041, B:192:0x0045, B:194:0x005b, B:195:0x0069, B:197:0x006d, B:198:0x0072, B:200:0x0082, B:202:0x0086, B:208:0x009b, B:227:0x00d6, B:229:0x00da, B:231:0x00de, B:241:0x0121, B:243:0x0172, B:233:0x00e8, B:235:0x00ec, B:237:0x00f8, B:238:0x00fa, B:240:0x011e, B:215:0x00b0, B:217:0x00b9, B:219:0x00c1, B:221:0x00c9, B:223:0x00cf, B:206:0x008e, B:207:0x0097, B:335:0x03d9, B:336:0x03fd, B:239:0x0110, B:247:0x017e, B:249:0x0191, B:250:0x0198, B:252:0x019e, B:254:0x01a2, B:255:0x01a8, B:257:0x01b5, B:256:0x01b1, B:258:0x01ba, B:260:0x01be, B:262:0x01c2, B:264:0x01c6, B:266:0x01cc, B:268:0x01d0, B:272:0x01e9, B:274:0x01f3, B:276:0x0203, B:277:0x022e, B:278:0x023e, B:279:0x0247, B:281:0x024d, B:283:0x025b, B:284:0x0268, B:285:0x027b, B:287:0x0281, B:288:0x0293, B:290:0x02d5, B:291:0x02e6, B:292:0x02ef, B:294:0x02f3, B:296:0x02fb, B:297:0x0305, B:299:0x0312, B:301:0x0315, B:303:0x031c, B:305:0x0328, B:306:0x032e, B:307:0x0374, B:309:0x037d, B:311:0x037f, B:313:0x038e, B:315:0x039c, B:338:0x041f, B:340:0x0425, B:341:0x0427, B:318:0x03ab, B:320:0x03af, B:323:0x03b4, B:325:0x03bc, B:327:0x03c0, B:329:0x03c8, B:337:0x03fe, B:332:0x03d0, B:298:0x0306), top: B:348:0x0018, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x037f A[Catch: all -> 0x043b, TryCatch #0 {all -> 0x043b, blocks: (B:182:0x0018, B:184:0x001e, B:186:0x0027, B:188:0x002b, B:189:0x0036, B:190:0x0041, B:192:0x0045, B:194:0x005b, B:195:0x0069, B:197:0x006d, B:198:0x0072, B:200:0x0082, B:202:0x0086, B:208:0x009b, B:227:0x00d6, B:229:0x00da, B:231:0x00de, B:241:0x0121, B:243:0x0172, B:233:0x00e8, B:235:0x00ec, B:237:0x00f8, B:238:0x00fa, B:240:0x011e, B:215:0x00b0, B:217:0x00b9, B:219:0x00c1, B:221:0x00c9, B:223:0x00cf, B:206:0x008e, B:207:0x0097, B:335:0x03d9, B:336:0x03fd, B:239:0x0110, B:247:0x017e, B:249:0x0191, B:250:0x0198, B:252:0x019e, B:254:0x01a2, B:255:0x01a8, B:257:0x01b5, B:256:0x01b1, B:258:0x01ba, B:260:0x01be, B:262:0x01c2, B:264:0x01c6, B:266:0x01cc, B:268:0x01d0, B:272:0x01e9, B:274:0x01f3, B:276:0x0203, B:277:0x022e, B:278:0x023e, B:279:0x0247, B:281:0x024d, B:283:0x025b, B:284:0x0268, B:285:0x027b, B:287:0x0281, B:288:0x0293, B:290:0x02d5, B:291:0x02e6, B:292:0x02ef, B:294:0x02f3, B:296:0x02fb, B:297:0x0305, B:299:0x0312, B:301:0x0315, B:303:0x031c, B:305:0x0328, B:306:0x032e, B:307:0x0374, B:309:0x037d, B:311:0x037f, B:313:0x038e, B:315:0x039c, B:338:0x041f, B:340:0x0425, B:341:0x0427, B:318:0x03ab, B:320:0x03af, B:323:0x03b4, B:325:0x03bc, B:327:0x03c0, B:329:0x03c8, B:337:0x03fe, B:332:0x03d0, B:298:0x0306), top: B:348:0x0018, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x038e A[Catch: all -> 0x043b, TRY_LEAVE, TryCatch #0 {all -> 0x043b, blocks: (B:182:0x0018, B:184:0x001e, B:186:0x0027, B:188:0x002b, B:189:0x0036, B:190:0x0041, B:192:0x0045, B:194:0x005b, B:195:0x0069, B:197:0x006d, B:198:0x0072, B:200:0x0082, B:202:0x0086, B:208:0x009b, B:227:0x00d6, B:229:0x00da, B:231:0x00de, B:241:0x0121, B:243:0x0172, B:233:0x00e8, B:235:0x00ec, B:237:0x00f8, B:238:0x00fa, B:240:0x011e, B:215:0x00b0, B:217:0x00b9, B:219:0x00c1, B:221:0x00c9, B:223:0x00cf, B:206:0x008e, B:207:0x0097, B:335:0x03d9, B:336:0x03fd, B:239:0x0110, B:247:0x017e, B:249:0x0191, B:250:0x0198, B:252:0x019e, B:254:0x01a2, B:255:0x01a8, B:257:0x01b5, B:256:0x01b1, B:258:0x01ba, B:260:0x01be, B:262:0x01c2, B:264:0x01c6, B:266:0x01cc, B:268:0x01d0, B:272:0x01e9, B:274:0x01f3, B:276:0x0203, B:277:0x022e, B:278:0x023e, B:279:0x0247, B:281:0x024d, B:283:0x025b, B:284:0x0268, B:285:0x027b, B:287:0x0281, B:288:0x0293, B:290:0x02d5, B:291:0x02e6, B:292:0x02ef, B:294:0x02f3, B:296:0x02fb, B:297:0x0305, B:299:0x0312, B:301:0x0315, B:303:0x031c, B:305:0x0328, B:306:0x032e, B:307:0x0374, B:309:0x037d, B:311:0x037f, B:313:0x038e, B:315:0x039c, B:338:0x041f, B:340:0x0425, B:341:0x0427, B:318:0x03ab, B:320:0x03af, B:323:0x03b4, B:325:0x03bc, B:327:0x03c0, B:329:0x03c8, B:337:0x03fe, B:332:0x03d0, B:298:0x0306), top: B:348:0x0018, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(FbUserSession fbUserSession, EGW egw, GKV gkv) {
        int i;
        boolean zContains;
        C5Sb c5Sb;
        C4G2 c4g2;
        C0M4 c0m4 = egw.A07;
        ECG.A0R(c0m4).A00(gkv, null);
        C02M.A05("ThreadViewLoader.startLoadThreadView", -1217045027);
        try {
            if (egw.A02 != null) {
                GKV gkv2 = egw.A0K;
                Preconditions.checkNotNull(gkv2);
                if (!gkv2.A0C || gkv.A0C) {
                    egw.A02.A00(false);
                    egw.A02 = null;
                    egw.A0K = null;
                    if (egw.A03 != null) {
                        AbstractC165637oT.A12(C18P.A0H());
                        if (C18N.A1X(C1CO.A08(), 36319579190017490L)) {
                            C25W.A01(null, new MessageListDataFetchStart(null, C18O.A03(gkv.A05)));
                        }
                        if (egw.A04 == null) {
                            C18960nH.A0E(__redex_internal_original_name, "startLoadThreadView, callback is null");
                        }
                        C36611i3 c36611i3A0I = ECH.A0I(fbUserSession);
                        ThreadKey threadKey = gkv.A05;
                        ThreadSummary threadSummaryA05 = c36611i3A0I.A05(threadKey);
                        boolean z = false;
                        if (threadSummaryA05 != null && threadSummaryA05.A2O) {
                            try {
                                MessagesCollection messagesCollectionBJ2 = egw.A0O ? threadKey == null ? null : C36611i3.A00(c36611i3A0I, threadKey).BJ2(threadKey) : c36611i3A0I.A04(threadKey);
                                String str = gkv.A08;
                                long j = gkv.A02;
                                if (Platform.stringIsNullOrEmpty(str) && j <= 0) {
                                    if (messagesCollectionBJ2 != null) {
                                    }
                                    c4g2 = egw.A04;
                                    if (c4g2 != null) {
                                        EGX egx = EGX.A08;
                                        c4g2.CHR(gkv, new EGX(DataFetchDisposition.A0A, null, threadSummaryA05, ThreadKey.A0k(threadSummaryA05.A0i) ? C5Sb.TINCAN_DISAPPEARING : C5Sb.UNSPECIFIED, null, null, null, true));
                                    }
                                } else if (messagesCollectionBJ2 != null) {
                                    ImmutableList immutableList = messagesCollectionBJ2.A01;
                                    int size = immutableList.size();
                                    for (int i2 = 0; i2 < size; i2++) {
                                        Message messageA0i = AbstractC93734aB.A0i(immutableList, i2);
                                        if ((messageA0i.A1f != null && messageA0i.A1f.equals(str)) || messageA0i.A05 == j) {
                                            if (i2 == -1) {
                                            }
                                        }
                                    }
                                }
                                if (messagesCollectionBJ2.A02 || !messagesCollectionBJ2.A03 || messagesCollectionBJ2.A01.size() >= gkv.A00) {
                                    DataFetchDisposition dataFetchDisposition = DataFetchDisposition.A0D;
                                    EGX egxA00 = egw.A00(fbUserSession, new DataFetchDisposition(dataFetchDisposition.A01, dataFetchDisposition.A02, dataFetchDisposition.A03, dataFetchDisposition.A04, dataFetchDisposition.A05, TriState.YES, dataFetchDisposition.A07, 0), messagesCollectionBJ2, threadSummaryA05, ECH.A0f(fbUserSession).A00(C5T5.A00(threadSummaryA05, C18N.A0a(((FbUserSessionImpl) fbUserSession).A00))), null, false);
                                    egw.A0M = egxA00;
                                    A0G(egxA00);
                                    C4G2 c4g22 = egw.A04;
                                    if (c4g22 != null) {
                                        c4g22.CHR(gkv, egw.A0M);
                                    }
                                    z = true;
                                } else {
                                    c4g2 = egw.A04;
                                    if (c4g2 != null) {
                                    }
                                }
                            } catch (UnsupportedOperationException e) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("UnsupportedOperationException for ");
                                sbA0k.append(threadKey);
                                sbA0k.append(", ");
                                sbA0k.append(gkv.A08);
                                sbA0k.append(", ");
                                throw new IllegalStateException(AnonymousClass001.A0b(gkv.A04, sbA0k), e);
                            }
                        }
                        C21O c21o = (C21O) C1C7.A04(fbUserSession, 66002);
                        C48332Ba c48332BaA0f = ECH.A0f(fbUserSession);
                        if (z) {
                            egw.A0H("cache");
                            if (((C56532fv) C1C7.A04(fbUserSession, 16823)).A01(null, threadKey).A00 != null) {
                                A08(EnumC28211Dd.A04, egw, gkv);
                            } else {
                                egw.A0K = gkv;
                                C4G2 c4g23 = egw.A04;
                                if (c4g23 != null) {
                                    EGX egx2 = egw.A0M;
                                    if (egx2 == null) {
                                        Preconditions.checkNotNull(egx2);
                                        throw C0RU.createAndThrow();
                                    }
                                    c4g23.CCl(gkv, egx2);
                                    A0A(c0m4, egw);
                                } else {
                                    A0A(c0m4, egw);
                                }
                                A0J(threadKey.A0z());
                            }
                        } else {
                            EGX egx3 = egw.A0M;
                            if (egx3 != null && egx3.A02 == null && egx3.A04 != null && (c5Sb = egx3.A03) != C5Sb.TINCAN_DISAPPEARING && c5Sb != C5Sb.TINCAN) {
                                egw.A0H("cache");
                                egw.A0K = gkv;
                                User user = egx3.A04;
                                User userA00 = c48332BaA0f.A00(AbstractC93744aC.A0P(threadKey.A02));
                                C4G2 c4g24 = egw.A04;
                                if (c4g24 != null) {
                                    if (userA00 != null && user != null && (user.A02() != userA00.A02() || user.A0r.A00(66) != userA00.A0r.A00(66))) {
                                        egx3 = new EGX(egx3.A00, egx3.A01, egx3.A02, egx3.A03, userA00, egx3.A05, egx3.A06, egx3.A07);
                                        egw.A0M = egx3;
                                        c4g24.CHR(egw.A0K, egx3);
                                        ECG.A0R(c0m4).A00(egw.A0K, egx3);
                                    }
                                    egw.A04.CCl(egw.A0K, egx3);
                                    ECG.A0R(c0m4).A00(egw.A0K, egx3);
                                }
                                A0J(threadKey.A0z());
                            } else if (threadKey.A1V()) {
                                egw.A0H("cache");
                                Preconditions.checkArgument(ThreadKey.A0t(threadKey));
                                ImmutableList immutableListM410of = gkv.A07;
                                if (immutableListM410of == null) {
                                    ECG.A0R(egw.A07).A00(gkv, null);
                                    immutableListM410of = ImmutableList.m410of();
                                }
                                C0M4 c0m42 = egw.A07;
                                ECG.A0R(c0m42).A00(gkv, null);
                                egw.A0K = gkv;
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                C4GG it = immutableListM410of.iterator();
                                while (it.hasNext()) {
                                    ParticipantInfo participantInfo = (ParticipantInfo) it.next();
                                    C2ME c2me = new C2ME();
                                    c2me.A01(participantInfo);
                                    ECG.A1I(c2me, arrayListA0t);
                                }
                                C2MQ c2mq = new C2MQ();
                                c2mq.A0i = threadKey;
                                c2mq.A0c = EnumC28011By.A0M;
                                c2mq.A0D(ImmutableList.copyOf((Collection) arrayListA0t));
                                c2mq.A29 = true;
                                ThreadSummary threadSummaryA0q = ECF.A0q(c2mq);
                                C5T1 c5t1 = new C5T1();
                                c5t1.A00 = threadKey;
                                c5t1.A01(ImmutableList.m410of());
                                c5t1.A03 = false;
                                c5t1.A02 = true;
                                EGX egxA002 = egw.A00(fbUserSession, DataFetchDisposition.A0I, c5t1.A00(), threadSummaryA0q, null, null, false);
                                egw.A0M = egxA002;
                                C4G2 c4g25 = egw.A04;
                                if (c4g25 != null) {
                                    c4g25.CHR(egw.A0K, egxA002);
                                    A0A(c0m42, egw);
                                    egw.A04.CCl(egw.A0K, egw.A0M);
                                }
                                A0J(threadKey.A0z());
                            } else {
                                String str2 = gkv.A09;
                                if (str2 == null || !"ACTIVE_NOW_INBOX".equals(str2)) {
                                    egw.A0H("network");
                                    A08(EnumC28211Dd.A05, egw, gkv);
                                } else {
                                    C0SN c0sn = ((C123605ro) c21o.A04.get()).A00;
                                    synchronized (c0sn) {
                                        try {
                                            zContains = c0sn.contains(Integer.valueOf(C18O.A03(threadKey)));
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    if (zContains) {
                                        egw.A0H("cache");
                                        if (egw.A04 != null) {
                                            User userA002 = c48332BaA0f.A00(AbstractC93744aC.A0P(threadKey.A02));
                                            if (userA002 == null) {
                                                A08(EnumC28211Dd.A03, egw, gkv);
                                            } else {
                                                egw.A0K = gkv;
                                                EGX egx4 = EGX.A08;
                                                EGX egxA01 = egw.A01(fbUserSession, DataFetchDisposition.A0B, C5Sb.UNSPECIFIED, userA002, false);
                                                EGX egx5 = new EGX(egxA01.A00, egxA01.A01, egxA01.A02, egxA01.A03, userA002, egxA01.A05, egxA01.A06, egxA01.A07);
                                                egw.A0M = egx5;
                                                egw.A04.CHR(egw.A0K, egx5);
                                                egw.A04.CCl(egw.A0K, egw.A0M);
                                                A0A(c0m4, egw);
                                                A0J(threadKey.A0z());
                                            }
                                        } else {
                                            A0J(threadKey.A0z());
                                        }
                                    }
                                }
                            }
                        }
                        i = 2145485172;
                    } else {
                        GKV gkv3 = egw.A0K;
                        Preconditions.checkNotNull(gkv3);
                        FKI fki = gkv3.A06;
                        boolean z2 = true;
                        Preconditions.checkState(C18O.A1W(fki, gkv.A06));
                        ThreadKey threadKey2 = gkv3.A05;
                        if (Objects.equal(threadKey2, gkv.A05)) {
                            boolean z3 = gkv3.A0C;
                            if (!z3 && !gkv.A0C) {
                                z2 = false;
                            }
                            String str3 = gkv.A08;
                            if (Platform.stringIsNullOrEmpty(str3)) {
                                str3 = gkv3.A08;
                            }
                            if (z3 != z2 || !Objects.equal(gkv3.A08, str3)) {
                                G5r g5r = new G5r();
                                if (threadKey2 == null) {
                                    Preconditions.checkNotNull(threadKey2);
                                    throw C0RU.createAndThrow();
                                }
                                g5r.A04 = threadKey2;
                                g5r.A0B = z2;
                                g5r.A05 = fki;
                                g5r.A00 = 20;
                                g5r.A02 = gkv3.A03;
                                g5r.A09 = gkv3.A0A;
                                g5r.A03 = gkv3.A04;
                                g5r.A07 = str3;
                                g5r.A0A = gkv3.A0B;
                                gkv3 = new GKV(g5r);
                            }
                        } else {
                            gkv3 = gkv;
                        }
                        egw.A0K = gkv3;
                        if (gkv.A0A) {
                            egw.A0L = gkv;
                        }
                        ECG.A0R(c0m4).A00(gkv, "maybeStopFetchThreadOperation");
                        i = -1629142918;
                    }
                } else {
                    ECG.A0R(c0m4).A00(gkv, "maybeStopFetchMessagesOperation");
                    i = 481319496;
                }
            } else if (egw.A03 != null) {
            }
            C02M.A00(i);
        } catch (Throwable th2) {
            C02M.A00(1567353369);
            throw th2;
        }
    }

    public static void A06(FbUserSession fbUserSession, EGW egw, GKV gkv, GKV gkv2, Throwable th) {
        ServiceException serviceExceptionA00 = ServiceException.A00(th);
        boolean z = gkv.A0C;
        C32870Fdi c32870Fdi = new C32870Fdi();
        c32870Fdi.A00 = serviceExceptionA00;
        c32870Fdi.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4G2 c4g2 = egw.A04;
        if (c4g2 != null) {
            c4g2.CCM(gkv, c32870Fdi);
            ((C28N) egw.A07.get()).A00(gkv, c32870Fdi);
        } else {
            C18960nH.A0E(__redex_internal_original_name, "onFetchThreadError, mCallback is null");
        }
        A0B(egw, c32870Fdi, gkv);
        if (gkv2 != null) {
            A05(fbUserSession, egw, gkv2);
        }
    }

    private void A07(FbUserSession fbUserSession, GKV gkv) {
        C28N c28nA0R;
        String strA00;
        MessagesCollection messagesCollection;
        Object[] objArr;
        String str;
        ListenableFuture listenableFutureA0Z;
        C0M4 c0m4 = this.A07;
        ECG.A0R(c0m4).A00(gkv, null);
        if (this.A03 != null) {
            c28nA0R = ECG.A0R(c0m4);
            strA00 = C18M.A00(583);
        } else if (this.A02 != null) {
            c28nA0R = ECG.A0R(c0m4);
            strA00 = C18M.A00(323);
        } else {
            EGX egx = this.A0M;
            if (egx == null || egx.A02 == null || (messagesCollection = egx.A01) == null) {
                c28nA0R = ECG.A0R(c0m4);
                strA00 = "noThread";
            } else if (messagesCollection.A01.isEmpty()) {
                c28nA0R = ECG.A0R(c0m4);
                strA00 = "emptyMessageList";
            } else {
                MessagesCollection messagesCollection2 = this.A0M.A01;
                if (messagesCollection2.A02 && messagesCollection2.A03) {
                    c28nA0R = ECG.A0R(c0m4);
                    strA00 = "noMoreToLoad";
                } else {
                    G5r g5r = new G5r();
                    g5r.A05 = FKI.MORE_MESSAGES;
                    ThreadKey threadKey = gkv.A05;
                    if (threadKey == null) {
                        Preconditions.checkNotNull(threadKey);
                        throw C0RU.createAndThrow();
                    }
                    g5r.A04 = threadKey;
                    g5r.A0B = gkv.A0C;
                    g5r.A00 = 20;
                    CallerContext callerContext = gkv.A04;
                    g5r.A03 = callerContext;
                    String str2 = gkv.A08;
                    g5r.A07 = str2;
                    boolean z = gkv.A0B;
                    g5r.A0A = z;
                    GKV gkv2 = new GKV(g5r);
                    MessagesCollection messagesCollection3 = this.A0M.A01;
                    Message messageA04 = z ? messagesCollection3.A04() : messagesCollection3.A05();
                    Preconditions.checkNotNull(messageA04);
                    long j = messageA04.A05;
                    String str3 = callerContext.A04;
                    if (str3 == null) {
                        str3 = XplatRemoteAsset.UNKNOWN;
                    }
                    boolean zEquals = "prefetch_experiment".equals(str3);
                    boolean z2 = !zEquals;
                    int i = gkv.A00;
                    boolean z3 = this.A0O;
                    FetchMoreMessagesParams fetchMoreMessagesParams = new FetchMoreMessagesParams();
                    fetchMoreMessagesParams.A02 = threadKey;
                    fetchMoreMessagesParams.A01 = j;
                    fetchMoreMessagesParams.A00 = i;
                    fetchMoreMessagesParams.A03 = z2;
                    fetchMoreMessagesParams.A04 = z3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(str2);
                    C1XE c1xe = this.A05;
                    C28R c28r = C28Q.A06;
                    if (zStringIsNullOrEmpty) {
                        objArr = new Object[]{z ? "FETCH_MORE_RECENT_MESSAGES" : "FETCH_MORE_OLD_MESSAGES", threadKey};
                        str = "ThreadViewLoader %s %s";
                    } else {
                        objArr = new Object[]{threadKey};
                        str = "ThreadViewLoader FETCH_MESSAGES_CONTEXT %s";
                    }
                    c1xe.A05(c28r, str, objArr);
                    Ff6 ff6 = this.A0J;
                    String str4 = messageA04.A1f;
                    String str5 = messageA04.A1q;
                    boolean z4 = this.A0O;
                    if (!zStringIsNullOrEmpty) {
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (str2 == null || str2.length() == 0) {
                            throw AbstractC93744aC.A0V();
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C34673GdR c34673GdR = (C34673GdR) ff6.A02.get();
                        int andIncrement = C34673GdR.A06.getAndIncrement();
                        FbUserSession fbUserSessionA0A = ECJ.A0A(c34673GdR.A00);
                        MessagingPerformanceLogger messagingPerformanceLoggerA0G = ECH.A0G(c34673GdR.A03);
                        int iA03 = C18O.A03(threadKey);
                        C24750yX.A0G(fbUserSessionA0A, 0);
                        MessagingPerformanceLogger.A04(messagingPerformanceLoggerA0G).A04(fbUserSessionA0A, "deep_linking_fetch", iA03);
                        C273418w.A0C(c34673GdR.A05).markerStart(5505173, andIncrement, "operation_v2", "fetch_more_messages");
                        listenableFutureA0Z = ECJ.A0Z(c34673GdR.A01, C35912H7c.A00, C34673GdR.A00(fbUserSessionA0A, threadKey, c34673GdR, str2, -1L));
                        C24750yX.A0F(listenableFutureA0Z);
                        C273418w.A0J(c34673GdR.A01, new C30634EYt(c34673GdR, andIncrement), listenableFutureA0Z);
                    } else if (z) {
                        FetchMoreRecentMessagesParams fetchMoreRecentMessagesParams = new FetchMoreRecentMessagesParams();
                        fetchMoreRecentMessagesParams.A02 = threadKey;
                        fetchMoreRecentMessagesParams.A01 = j;
                        fetchMoreRecentMessagesParams.A00 = i;
                        fetchMoreRecentMessagesParams.A03 = str4;
                        fetchMoreRecentMessagesParams.A04 = str5;
                        fetchMoreRecentMessagesParams.A05 = z4;
                        Bundle bundleA07 = ECG.A07();
                        bundleA07.putParcelable(C18M.A00(418), fetchMoreRecentMessagesParams);
                        listenableFutureA0Z = ECI.A0o(ff6.A00, ECW.A00(ff6, 62), C1ER.A00(C1EO.A00(bundleA07, fbUserSession, CallerContext.A06(EGW.class), (BlueServiceOperationFactory) ff6.A01.get(), AbstractC76793hO.A00(34), 1290386791), true));
                    } else {
                        FetchMoreMessagesParams fetchMoreMessagesParams2 = new FetchMoreMessagesParams();
                        fetchMoreMessagesParams2.A02 = threadKey;
                        fetchMoreMessagesParams2.A01 = j;
                        fetchMoreMessagesParams2.A00 = i;
                        fetchMoreMessagesParams2.A03 = z2;
                        fetchMoreMessagesParams2.A04 = z4;
                        Bundle bundleA072 = ECG.A07();
                        bundleA072.putParcelable(C18M.A00(417), fetchMoreMessagesParams2);
                        listenableFutureA0Z = C1ER.A00(C1EO.A00(bundleA072, fbUserSession, CallerContext.A06(EGW.class), (BlueServiceOperationFactory) ff6.A01.get(), "fetch_more_messages", 283884496), true);
                    }
                    if (!zEquals) {
                        this.A0K = gkv2;
                        C4G2 c4g2 = this.A04;
                        if (c4g2 != null) {
                            c4g2.CD3(listenableFutureA0Z, gkv2);
                        }
                        String strA0z = threadKey.A0z();
                        this.A0N = gkv2.A0C;
                        A0F(gkv, strA0z, false);
                        C30638EYx c30638EYx = new C30638EYx(fetchMoreMessagesParams, this, gkv2, strA0z, 0);
                        this.A02 = new C475727j(c30638EYx, listenableFutureA0Z);
                        C1E6.A0C(this.A0D, c30638EYx, listenableFutureA0Z);
                        return;
                    }
                    String strA0z2 = threadKey.A0z();
                    A0F(gkv, strA0z2, false);
                    C1E6.A0C(this.A0D, new C30638EYx(fbUserSession, this, gkv, strA0z2, 1), listenableFutureA0Z);
                    c28nA0R = ECG.A0R(c0m4);
                    strA00 = "isPrefetchMore";
                }
            }
        }
        c28nA0R.A00(gkv, strA00);
    }

    public static void A08(EnumC28211Dd enumC28211Dd, EGW egw, GKV gkv) {
        C0M4 c0m4 = egw.A07;
        C28N c28nA0R = ECG.A0R(c0m4);
        FbUserSession fbUserSession = egw.A01;
        c28nA0R.A00(gkv, enumC28211Dd);
        if (egw.A03 != null) {
            ECG.A0R(c0m4).A00(gkv, C18M.A00(469));
            A0J(gkv.A05.A0z());
            return;
        }
        String str = gkv.A08;
        boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(str);
        C1XE c1xe = egw.A05;
        C28R c28r = C28Q.A06;
        ThreadKey threadKey = gkv.A05;
        c1xe.A05(c28r, zStringIsNullOrEmpty ? "ThreadViewLoader FETCH_THREAD %s" : "ThreadViewLoader FETCH_MESSAGES_CONTEXT %s", threadKey);
        FetchThreadParams fetchThreadParams = new FetchThreadParams(enumC28211Dd, null, ThreadCriteria.A02.A00(threadKey), null, gkv.A00, gkv.A01, false, false, true, ThreadKey.A0a(threadKey), true);
        String strA0z = threadKey.A0z();
        egw.A0F(gkv, strA0z, true);
        ((C28N) c0m4.get()).A00(gkv, fetchThreadParams);
        ListenableFuture listenableFutureA00 = egw.A0J.A00(fbUserSession, fetchThreadParams, str, "fetch_thread_v2", gkv.A02);
        egw.A0K = gkv;
        C4G2 c4g2 = egw.A04;
        if (c4g2 != null) {
            c4g2.CD3(listenableFutureA00, gkv);
        }
        A0C(egw, fbUserSession);
        C30637EYw c30637EYw = new C30637EYw(egw, gkv, strA0z, 1);
        egw.A03 = new C475727j(c30637EYw, listenableFutureA00);
        C1E6.A0C(egw.A0D, c30637EYw, listenableFutureA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A09(OperationResult operationResult, EGW egw, String str, boolean z) {
        MessagesCollection messagesCollection;
        if (!operationResult.success) {
            Throwable th = operationResult.errorThrowable;
            Preconditions.checkNotNull(th);
            A0E(egw, str, th);
            A0I(str);
            return;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("thread_id", str);
        int size = 0;
        Object objA0A = operationResult.A0A();
        if (z) {
            FetchMoreMessagesResult fetchMoreMessagesResult = (FetchMoreMessagesResult) objA0A;
            if (fetchMoreMessagesResult != null) {
                messagesCollection = fetchMoreMessagesResult.A02;
                if (messagesCollection != null) {
                    size = messagesCollection.A01.size();
                }
            }
        } else {
            FetchThreadResult fetchThreadResult = (FetchThreadResult) objA0A;
            if (fetchThreadResult != null) {
                messagesCollection = fetchThreadResult.A03;
                if (messagesCollection != null) {
                }
            }
        }
        bundleA0G.putString("message_loading_data_source", operationResult.resultDataBundle.getString(Property.SYMBOL_Z_ORDER_SOURCE));
        bundleA0G.putInt("number_of_messages_loaded", size);
        egw.A0B.get();
        A0J(str);
    }

    public static void A0A(C0M4 c0m4, EGW egw) {
        ((C28N) c0m4.get()).A00(egw.A0K, egw.A0M);
    }

    public static void A0B(EGW egw, C32870Fdi c32870Fdi, GKV gkv) {
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(EQ1.A00((C35291fi) egw.A0E.get()), "thread_view_loader_failure");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("params", gkv.toString());
            abstractC62122riA0G.A09("error", c32870Fdi.toString());
            abstractC62122riA0G.A09("load_type", gkv.A06.name());
            abstractC62122riA0G.A03();
        }
    }

    public static void A0C(EGW egw, Object obj) {
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) obj;
        C18960nH.A0N("BIZ_VC_DEBUG", "ThreadViewLoader.loadThread() - logged_in_user == page_id is %b and context=%s", Boolean.valueOf(fbUserSessionImpl.A00.equals(fbUserSessionImpl.A02)), egw.A00.toString());
    }

    public static void A0D(EGW egw, String str) {
        C18N.A0G().putString("thread_id", str);
        egw.A0B.get();
        new Bundle();
    }

    public static void A0E(EGW egw, String str, Throwable th) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("thread_id", str);
        bundleA0G.putSerializable("exception", th);
        egw.A0B.get();
    }

    private void A0F(GKV gkv, String str, boolean z) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("thread_id", str);
        bundleA0G.putBoolean("is_head_load", z);
        String str2 = gkv.A04.A04;
        if (str2 == null) {
            str2 = XplatRemoteAsset.UNKNOWN;
        }
        bundleA0G.putString("message_loading_trigger", str2);
        this.A0B.get();
    }

    public static void A0G(EGX egx) {
        ImmutableList immutableList;
        if (C18960nH.A01.BYv(2)) {
            ThreadSummary threadSummary = egx.A02;
            if (threadSummary != null) {
                C4GG it = threadSummary.A1B.iterator();
                while (it.hasNext()) {
                    C2NN.A00(AbstractC93734aB.A0j(it));
                }
            }
            MessagesCollection messagesCollection = egx.A01;
            if (messagesCollection != null) {
                ImmutableList immutableList2 = messagesCollection.A01;
                if (immutableList2.isEmpty() && ((immutableList = egx.A05) == null || immutableList.isEmpty())) {
                    return;
                }
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                do {
                    ImmutableList immutableList3 = egx.A05;
                    Preconditions.checkNotNull(immutableList3);
                    if (i3 >= immutableList3.size()) {
                        while (i < immutableList2.size()) {
                            immutableList2.get(i);
                            i2++;
                            i++;
                            if (i2 >= 10) {
                                return;
                            }
                        }
                        return;
                    }
                    immutableList3.get(i3);
                    i2++;
                    i3++;
                } while (i2 < 10);
            }
        }
    }

    private void A0H(String str) {
        C18N.A0G().putString("message_loading_data_source", str);
        this.A0B.get();
    }

    public static void A0I(String str) {
        AbstractC165637oT.A12(C18P.A0H());
        if (C18N.A1X(C1CO.A08(), 36319579190017490L)) {
            C25W.A01(null, new MessageListDataFetchFail(str.hashCode()));
        }
    }

    public static void A0J(String str) {
        AbstractC165637oT.A12(C18P.A0H());
        if (C18N.A1X(C1CO.A08(), 36319579190017490L)) {
            C25W.A01(null, new MessageListDataFetchEnd(str.hashCode()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0K(GKV gkv) {
        boolean z;
        ECH.A1I(this.A06);
        hashCode();
        C179828co c179828co = (C179828co) this.A0C.get();
        ThreadKey threadKey = gkv.A05;
        boolean z2 = gkv.A0A;
        String str = gkv.A04.A04;
        if (str == null) {
            str = XplatRemoteAsset.UNKNOWN;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("event", "threadViewLoader.startLoad");
        jsonObject.addProperty("reason", str);
        jsonObject.addProperty("thread_key", AbstractC93754aD.A0s(threadKey));
        jsonObject.addProperty("is_force_update", Boolean.valueOf(z2));
        jsonObject.addProperty("timestampMS", Long.valueOf(C273418w.A00(c179828co.A00)));
        C179828co.A00(c179828co, C24750yX.A03(jsonObject));
        GKV gkv2 = this.A0K;
        if (gkv2 != null && !Objects.equal(threadKey, gkv2.A05)) {
            A04();
        }
        boolean z3 = this.A0O;
        if (Platform.stringIsNullOrEmpty(gkv.A08)) {
            z = gkv.A02 > 0;
        }
        this.A0O = z3 | z;
        FbUserSession fbUserSession = gkv.A03;
        if (fbUserSession == null) {
            fbUserSession = this.A01;
        }
        A0C(this, fbUserSession);
        if (gkv.A06 == FKI.MORE_MESSAGES) {
            A07(fbUserSession, gkv);
        } else {
            A05(fbUserSession, this, gkv);
        }
    }

    @Override // p000X.C4EX
    public void AEA() {
        ECG.A0R(this.A07).A00(this.A0K, null);
        A04();
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A04 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}

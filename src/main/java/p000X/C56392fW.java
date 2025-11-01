package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageAddYoursSticker;
import com.facebook.messaging.montage.model.cards.MontageBloksSticker;
import com.facebook.messaging.montage.model.cards.MontageChannelSticker;
import com.facebook.messaging.montage.model.cards.MontageCommunitySticker;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPoll;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageLinkSticker;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.cards.MontageReshareContentSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.montageattribution.Entity;
import com.facebook.messaging.montage.model.montageattribution.EntityAtRange;
import com.facebook.messaging.montage.model.montageattribution.EntityWithImage;
import com.facebook.messaging.montage.model.montageattribution.Image;
import com.facebook.messaging.montage.model.montageattribution.ImageAtRange;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: X.2fW */
/* loaded from: classes2.dex */
public final class C56392fW {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C56392fW(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = C273318u.A01(contextA00, 65603);
        this.A04 = C273318u.A00(65660);
        this.A01 = C273518x.A00(16436);
        this.A03 = C273518x.A00(98440);
    }

    public static final C56572g2 A00(C56392fW c56392fW) {
        return (C56572g2) c56392fW.A04.A00.get();
    }

    public static final MailboxFutureImpl A01(C56392fW c56392fW, ImmutableList immutableList) {
        C2TU c2tu = (C2TU) c56392fW.A02.A00.get();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        c56392fW.A03.A00.get();
        return c2tu.A00(null, immutableList, immutableListM410of, immutableListM410of2, -1, false, C54932cd.A00(c56392fW.A00));
    }

    public static final C1RC A02(final C56392fW c56392fW, final C56562g1 c56562g1) {
        C56582g3 c56582g3A04;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        int count = c56562g1.mResultSet.getCount();
        for (int i = 0; i < count; i++) {
            if (!c56562g1.mResultSet.getBoolean(i, 44) && (c56582g3A04 = A00(c56392fW).A04(c56562g1, i)) != null) {
                linkedHashMap.put(Long.valueOf(c56562g1.mResultSet.getLong(i, 5)), c56582g3A04);
            }
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(linkedHashMap.keySet());
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0F(immutableListBuild);
        C0M4 c0m4 = c56392fW.A02.A00;
        MailboxFeature mailboxFeature = (MailboxFeature) c0m4.get();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C62942t2(9, mailboxFutureImpl, mailboxFeature, immutableListBuild))) {
            mailboxFutureImpl.cancel(false);
        }
        final SettableFuture settableFutureA03 = A03(c56392fW, mailboxFutureImpl);
        MailboxFeature mailboxFeature2 = (MailboxFeature) c0m4.get();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
        if (!interfaceExecutorC879147rARm2.CtE(new C62942t2(7, mailboxFutureImpl2, mailboxFeature2, immutableListBuild))) {
            mailboxFutureImpl2.cancel(false);
        }
        final SettableFuture settableFutureA032 = A03(c56392fW, mailboxFutureImpl2);
        MailboxFeature mailboxFeature3 = (MailboxFeature) c0m4.get();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = mailboxFeature3.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl3 = new MailboxFutureImpl(interfaceExecutorC879147rARm3);
        if (!interfaceExecutorC879147rARm3.CtE(new C62942t2(8, mailboxFutureImpl3, mailboxFeature3, immutableListBuild))) {
            mailboxFutureImpl3.cancel(false);
        }
        final SettableFuture settableFutureA033 = A03(c56392fW, mailboxFutureImpl3);
        MailboxFeature mailboxFeature4 = (MailboxFeature) c0m4.get();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm4 = mailboxFeature4.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl4 = new MailboxFutureImpl(interfaceExecutorC879147rARm4);
        if (!interfaceExecutorC879147rARm4.CtE(new C62942t2(6, mailboxFutureImpl4, mailboxFeature4, immutableListBuild))) {
            mailboxFutureImpl4.cancel(false);
        }
        final SettableFuture settableFutureA034 = A03(c56392fW, mailboxFutureImpl4);
        return C1E6.A05(settableFutureA03, settableFutureA032, settableFutureA033, settableFutureA034).A01(new Callable(c56392fW) { // from class: X.3pe
            public final /* synthetic */ C56392fW A00;

            {
                this.A00 = c56392fW;
            }

            /* JADX WARN: Removed duplicated region for block: B:101:0x02ea  */
            /* JADX WARN: Removed duplicated region for block: B:111:0x030c A[Catch: Exception -> 0x0839, TryCatch #3 {Exception -> 0x0839, blocks: (B:65:0x025c, B:67:0x0265, B:69:0x026f, B:70:0x0273, B:79:0x0287, B:80:0x028e, B:82:0x0297, B:88:0x02aa, B:96:0x02c8, B:98:0x02e2, B:106:0x02f2, B:107:0x02f9, B:109:0x0302, B:111:0x030c, B:112:0x0312, B:115:0x031e, B:118:0x0336, B:120:0x0340, B:121:0x0348, B:123:0x034e, B:124:0x0362, B:126:0x0368, B:131:0x0380, B:132:0x0388, B:134:0x0399, B:136:0x03a3, B:138:0x03af, B:140:0x03cd, B:142:0x03d7, B:144:0x03e3, B:255:0x0818, B:256:0x081c, B:145:0x041c, B:146:0x0422, B:147:0x0428, B:148:0x042e, B:149:0x0434, B:94:0x02c2, B:91:0x02b4, B:150:0x043a, B:152:0x0442, B:154:0x044a, B:156:0x0465, B:157:0x0469, B:187:0x04bb, B:160:0x0476, B:171:0x048f, B:175:0x049d, B:188:0x04d6, B:190:0x04df, B:192:0x04f1, B:193:0x04fa, B:195:0x0504, B:196:0x050c, B:197:0x053c, B:199:0x0545, B:201:0x0580, B:202:0x0584, B:203:0x05ae, B:205:0x05b8, B:207:0x05d3, B:208:0x05d7, B:209:0x05ff, B:211:0x0608, B:213:0x061f, B:214:0x0625, B:216:0x0630, B:218:0x0638, B:220:0x0642, B:222:0x0656, B:224:0x06d9, B:226:0x0704, B:227:0x0724, B:228:0x072a, B:229:0x0730, B:231:0x073a, B:233:0x0752, B:235:0x0763, B:237:0x0771, B:239:0x077b, B:241:0x0785, B:244:0x0791, B:246:0x079b, B:247:0x07b1, B:249:0x07b9, B:251:0x07d1, B:253:0x07f0, B:254:0x0813, B:257:0x081d, B:259:0x0834), top: B:364:0x025c }] */
            /* JADX WARN: Removed duplicated region for block: B:114:0x031c  */
            /* JADX WARN: Removed duplicated region for block: B:117:0x0334 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:130:0x037b A[EDGE_INSN: B:397:0x037b->B:130:0x037b BREAK  A[LOOP:5: B:121:0x0348->B:399:?]] */
            /* JADX WARN: Removed duplicated region for block: B:134:0x0399 A[Catch: Exception -> 0x0839, TryCatch #3 {Exception -> 0x0839, blocks: (B:65:0x025c, B:67:0x0265, B:69:0x026f, B:70:0x0273, B:79:0x0287, B:80:0x028e, B:82:0x0297, B:88:0x02aa, B:96:0x02c8, B:98:0x02e2, B:106:0x02f2, B:107:0x02f9, B:109:0x0302, B:111:0x030c, B:112:0x0312, B:115:0x031e, B:118:0x0336, B:120:0x0340, B:121:0x0348, B:123:0x034e, B:124:0x0362, B:126:0x0368, B:131:0x0380, B:132:0x0388, B:134:0x0399, B:136:0x03a3, B:138:0x03af, B:140:0x03cd, B:142:0x03d7, B:144:0x03e3, B:255:0x0818, B:256:0x081c, B:145:0x041c, B:146:0x0422, B:147:0x0428, B:148:0x042e, B:149:0x0434, B:94:0x02c2, B:91:0x02b4, B:150:0x043a, B:152:0x0442, B:154:0x044a, B:156:0x0465, B:157:0x0469, B:187:0x04bb, B:160:0x0476, B:171:0x048f, B:175:0x049d, B:188:0x04d6, B:190:0x04df, B:192:0x04f1, B:193:0x04fa, B:195:0x0504, B:196:0x050c, B:197:0x053c, B:199:0x0545, B:201:0x0580, B:202:0x0584, B:203:0x05ae, B:205:0x05b8, B:207:0x05d3, B:208:0x05d7, B:209:0x05ff, B:211:0x0608, B:213:0x061f, B:214:0x0625, B:216:0x0630, B:218:0x0638, B:220:0x0642, B:222:0x0656, B:224:0x06d9, B:226:0x0704, B:227:0x0724, B:228:0x072a, B:229:0x0730, B:231:0x073a, B:233:0x0752, B:235:0x0763, B:237:0x0771, B:239:0x077b, B:241:0x0785, B:244:0x0791, B:246:0x079b, B:247:0x07b1, B:249:0x07b9, B:251:0x07d1, B:253:0x07f0, B:254:0x0813, B:257:0x081d, B:259:0x0834), top: B:364:0x025c }] */
            /* JADX WARN: Removed duplicated region for block: B:149:0x0434 A[ADDED_TO_REGION, Catch: Exception -> 0x0839, REMOVE, TryCatch #3 {Exception -> 0x0839, blocks: (B:65:0x025c, B:67:0x0265, B:69:0x026f, B:70:0x0273, B:79:0x0287, B:80:0x028e, B:82:0x0297, B:88:0x02aa, B:96:0x02c8, B:98:0x02e2, B:106:0x02f2, B:107:0x02f9, B:109:0x0302, B:111:0x030c, B:112:0x0312, B:115:0x031e, B:118:0x0336, B:120:0x0340, B:121:0x0348, B:123:0x034e, B:124:0x0362, B:126:0x0368, B:131:0x0380, B:132:0x0388, B:134:0x0399, B:136:0x03a3, B:138:0x03af, B:140:0x03cd, B:142:0x03d7, B:144:0x03e3, B:255:0x0818, B:256:0x081c, B:145:0x041c, B:146:0x0422, B:147:0x0428, B:148:0x042e, B:149:0x0434, B:94:0x02c2, B:91:0x02b4, B:150:0x043a, B:152:0x0442, B:154:0x044a, B:156:0x0465, B:157:0x0469, B:187:0x04bb, B:160:0x0476, B:171:0x048f, B:175:0x049d, B:188:0x04d6, B:190:0x04df, B:192:0x04f1, B:193:0x04fa, B:195:0x0504, B:196:0x050c, B:197:0x053c, B:199:0x0545, B:201:0x0580, B:202:0x0584, B:203:0x05ae, B:205:0x05b8, B:207:0x05d3, B:208:0x05d7, B:209:0x05ff, B:211:0x0608, B:213:0x061f, B:214:0x0625, B:216:0x0630, B:218:0x0638, B:220:0x0642, B:222:0x0656, B:224:0x06d9, B:226:0x0704, B:227:0x0724, B:228:0x072a, B:229:0x0730, B:231:0x073a, B:233:0x0752, B:235:0x0763, B:237:0x0771, B:239:0x077b, B:241:0x0785, B:244:0x0791, B:246:0x079b, B:247:0x07b1, B:249:0x07b9, B:251:0x07d1, B:253:0x07f0, B:254:0x0813, B:257:0x081d, B:259:0x0834), top: B:364:0x025c }] */
            /* JADX WARN: Removed duplicated region for block: B:257:0x081d A[Catch: Exception -> 0x0839, TryCatch #3 {Exception -> 0x0839, blocks: (B:65:0x025c, B:67:0x0265, B:69:0x026f, B:70:0x0273, B:79:0x0287, B:80:0x028e, B:82:0x0297, B:88:0x02aa, B:96:0x02c8, B:98:0x02e2, B:106:0x02f2, B:107:0x02f9, B:109:0x0302, B:111:0x030c, B:112:0x0312, B:115:0x031e, B:118:0x0336, B:120:0x0340, B:121:0x0348, B:123:0x034e, B:124:0x0362, B:126:0x0368, B:131:0x0380, B:132:0x0388, B:134:0x0399, B:136:0x03a3, B:138:0x03af, B:140:0x03cd, B:142:0x03d7, B:144:0x03e3, B:255:0x0818, B:256:0x081c, B:145:0x041c, B:146:0x0422, B:147:0x0428, B:148:0x042e, B:149:0x0434, B:94:0x02c2, B:91:0x02b4, B:150:0x043a, B:152:0x0442, B:154:0x044a, B:156:0x0465, B:157:0x0469, B:187:0x04bb, B:160:0x0476, B:171:0x048f, B:175:0x049d, B:188:0x04d6, B:190:0x04df, B:192:0x04f1, B:193:0x04fa, B:195:0x0504, B:196:0x050c, B:197:0x053c, B:199:0x0545, B:201:0x0580, B:202:0x0584, B:203:0x05ae, B:205:0x05b8, B:207:0x05d3, B:208:0x05d7, B:209:0x05ff, B:211:0x0608, B:213:0x061f, B:214:0x0625, B:216:0x0630, B:218:0x0638, B:220:0x0642, B:222:0x0656, B:224:0x06d9, B:226:0x0704, B:227:0x0724, B:228:0x072a, B:229:0x0730, B:231:0x073a, B:233:0x0752, B:235:0x0763, B:237:0x0771, B:239:0x077b, B:241:0x0785, B:244:0x0791, B:246:0x079b, B:247:0x07b1, B:249:0x07b9, B:251:0x07d1, B:253:0x07f0, B:254:0x0813, B:257:0x081d, B:259:0x0834), top: B:364:0x025c }] */
            /* JADX WARN: Removed duplicated region for block: B:266:0x0867  */
            /* JADX WARN: Removed duplicated region for block: B:272:0x0886  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0254  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x02e2 A[Catch: Exception -> 0x0839, TryCatch #3 {Exception -> 0x0839, blocks: (B:65:0x025c, B:67:0x0265, B:69:0x026f, B:70:0x0273, B:79:0x0287, B:80:0x028e, B:82:0x0297, B:88:0x02aa, B:96:0x02c8, B:98:0x02e2, B:106:0x02f2, B:107:0x02f9, B:109:0x0302, B:111:0x030c, B:112:0x0312, B:115:0x031e, B:118:0x0336, B:120:0x0340, B:121:0x0348, B:123:0x034e, B:124:0x0362, B:126:0x0368, B:131:0x0380, B:132:0x0388, B:134:0x0399, B:136:0x03a3, B:138:0x03af, B:140:0x03cd, B:142:0x03d7, B:144:0x03e3, B:255:0x0818, B:256:0x081c, B:145:0x041c, B:146:0x0422, B:147:0x0428, B:148:0x042e, B:149:0x0434, B:94:0x02c2, B:91:0x02b4, B:150:0x043a, B:152:0x0442, B:154:0x044a, B:156:0x0465, B:157:0x0469, B:187:0x04bb, B:160:0x0476, B:171:0x048f, B:175:0x049d, B:188:0x04d6, B:190:0x04df, B:192:0x04f1, B:193:0x04fa, B:195:0x0504, B:196:0x050c, B:197:0x053c, B:199:0x0545, B:201:0x0580, B:202:0x0584, B:203:0x05ae, B:205:0x05b8, B:207:0x05d3, B:208:0x05d7, B:209:0x05ff, B:211:0x0608, B:213:0x061f, B:214:0x0625, B:216:0x0630, B:218:0x0638, B:220:0x0642, B:222:0x0656, B:224:0x06d9, B:226:0x0704, B:227:0x0724, B:228:0x072a, B:229:0x0730, B:231:0x073a, B:233:0x0752, B:235:0x0763, B:237:0x0771, B:239:0x077b, B:241:0x0785, B:244:0x0791, B:246:0x079b, B:247:0x07b1, B:249:0x07b9, B:251:0x07d1, B:253:0x07f0, B:254:0x0813, B:257:0x081d, B:259:0x0834), top: B:364:0x025c }] */
            /* JADX WARN: Removed duplicated region for block: B:99:0x02e7  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ Object call() throws Exception {
                ImmutableList.Builder builder2;
                Object entityAtRange;
                AnonymousClass401 anonymousClass401;
                int count2;
                int i2;
                MontageFeedbackOverlay montageFeedbackOverlayA00;
                IllegalStateException illegalStateExceptionA0O;
                String string;
                String string2;
                String strA00;
                ImmutableList.Builder builder3;
                int iIntValue;
                Long lValueOf;
                int iIntValue2;
                boolean z;
                String string3;
                Integer nullableInteger;
                Integer nullableInteger2;
                ImmutableMap immutableMap;
                ECS ecs = (ECS) ((MailboxNullable) settableFutureA03.get()).value;
                C86273zy c86273zy = (C86273zy) ((MailboxNullable) settableFutureA032.get()).value;
                ECS ecs2 = (ECS) ((MailboxNullable) settableFutureA033.get()).value;
                ECS ecs3 = (ECS) ((MailboxNullable) settableFutureA034.get()).value;
                C56392fW c56392fW2 = this.A00;
                Map map = linkedHashMap;
                C24750yX.A0G(map, 0);
                if (ecs != null) {
                    HashMap map2 = new HashMap();
                    int count3 = ecs.mResultSet.getCount();
                    for (int i3 = 0; i3 < count3; i3++) {
                        long j = ecs.mResultSet.getLong(i3, 0);
                        C56392fW.A00(c56392fW2);
                        UserKey userKeyA00 = UserKey.A00(Long.valueOf(ecs.mResultSet.getLong(i3, 1)));
                        String string4 = ecs.mResultSet.getString(i3, 6);
                        if (string4 == null) {
                            C2N6.A07(string4, "userName");
                            throw C0RU.createAndThrow();
                        }
                        MontageUser montageUser = new MontageUser(userKeyA00, string4, ecs.mResultSet.getLong(i3, 4));
                        Long lValueOf2 = Long.valueOf(j);
                        ImmutableList.Builder builder4 = (ImmutableList.Builder) map2.get(lValueOf2);
                        if (builder4 == null) {
                            builder4 = ImmutableList.builder();
                            map2.put(lValueOf2, builder4);
                        }
                        builder4.add((Object) montageUser);
                    }
                    for (Map.Entry entry : map2.entrySet()) {
                        long jLongValue = ((Number) entry.getKey()).longValue();
                        ImmutableList immutableListBuild2 = ((ImmutableList.Builder) entry.getValue()).build();
                        C24750yX.A0C(immutableListBuild2);
                        C56582g3 c56582g3 = (C56582g3) map.get(Long.valueOf(jLongValue));
                        if (c56582g3 != null) {
                            c56582g3.A0E = immutableListBuild2;
                        }
                    }
                }
                if (c86273zy != null) {
                    C56572g2 c56572g2A00 = C56392fW.A00(c56392fW2);
                    HashMap map3 = new HashMap();
                    try {
                    } catch (Exception e) {
                        C56572g2.A02(c56572g2A00, e, "Failed to convert to voters info", "convertToVotersInfo");
                        C1BN.A0A();
                        if (!C18N.A1X(C1CO.A03(), 2378183852050618319L)) {
                            throw e;
                        }
                    }
                    if (ecs == null) {
                        ImmutableMap.Builder builder5 = new ImmutableMap.Builder();
                        Iterator itA10 = AnonymousClass001.A10(map3);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            long jA07 = AnonymousClass001.A07(entryA13.getKey());
                            Map map4 = (Map) entryA13.getValue();
                            ImmutableMap.Builder builder6 = new ImmutableMap.Builder();
                            Iterator itA12 = AnonymousClass001.A12(map4);
                            while (itA12.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(itA12);
                                builder6.put(Integer.valueOf(AnonymousClass001.A01(entryA132.getKey())), ImmutableSet.A08((Set) entryA132.getValue()));
                            }
                            builder5.put(Long.valueOf(jA07), builder6.build());
                        }
                        ImmutableMap immutableMapBuild = builder5.build();
                        C24750yX.A0C(immutableMapBuild);
                        anonymousClass401 = new AnonymousClass401(immutableMapBuild);
                        HashMap map5 = new HashMap();
                        count2 = c86273zy.mResultSet.getCount();
                        for (i2 = 0; i2 < count2; i2++) {
                            C56572g2 c56572g2A002 = C56392fW.A00(c56392fW2);
                            try {
                                if (c86273zy.mResultSet.getInteger(i2, 2) == 1) {
                                    Integer nullableInteger3 = c86273zy.mResultSet.getNullableInteger(i2, 9);
                                    int iIntValue3 = nullableInteger3 != null ? nullableInteger3.intValue() : 0;
                                    String strA002 = ECE.A00(129);
                                    String strA003 = strA002;
                                    if (iIntValue3 != 1) {
                                        if (iIntValue3 == 2) {
                                            strA002 = ECE.A00(8);
                                        } else if (iIntValue3 == 3) {
                                            strA002 = ECE.A00(106);
                                        } else if (iIntValue3 == 4) {
                                            strA002 = "TWO_OPTION_COMBINED_V2";
                                        }
                                    }
                                    int iHashCode = strA002.hashCode();
                                    if (iHashCode == -405921061) {
                                        if (!strA002.equals(ECE.A00(8))) {
                                        }
                                        long j2 = c86273zy.mResultSet.getLong(i2, 0);
                                        String string5 = c86273zy.mResultSet.getString(i2, 1);
                                        Integer nullableInteger4 = c86273zy.mResultSet.getNullableInteger(i2, 9);
                                        if (nullableInteger4 != null) {
                                        }
                                        if (iIntValue != 1) {
                                        }
                                        if (c86273zy.mResultSet.getString(i2, 8) != null) {
                                        }
                                        String string6 = c86273zy.mResultSet.getString(i2, 18);
                                        if (string6 != null) {
                                        }
                                        MontageStickerOverlayBounds montageStickerOverlayBoundsA00 = AbstractC56602g6.A00(c86273zy, i2);
                                        lValueOf = Long.valueOf(j2);
                                        Long lValueOf3 = Long.valueOf(c86273zy.mResultSet.getLong(i2, 44));
                                        if (lValueOf != null) {
                                        }
                                    } else if (iHashCode == 405882748) {
                                        if (!strA002.equals(strA003)) {
                                            continue;
                                        }
                                        long j22 = c86273zy.mResultSet.getLong(i2, 0);
                                        String string52 = c86273zy.mResultSet.getString(i2, 1);
                                        Integer nullableInteger42 = c86273zy.mResultSet.getNullableInteger(i2, 9);
                                        if (nullableInteger42 != null) {
                                        }
                                        if (iIntValue != 1) {
                                        }
                                        if (c86273zy.mResultSet.getString(i2, 8) != null) {
                                        }
                                        String string62 = c86273zy.mResultSet.getString(i2, 18);
                                        if (string62 != null) {
                                        }
                                        MontageStickerOverlayBounds montageStickerOverlayBoundsA002 = AbstractC56602g6.A00(c86273zy, i2);
                                        lValueOf = Long.valueOf(j22);
                                        Long lValueOf32 = Long.valueOf(c86273zy.mResultSet.getLong(i2, 44));
                                        if (lValueOf != null) {
                                            iIntValue2 = -1;
                                            z = true;
                                            ImmutableList.Builder builder7 = new ImmutableList.Builder();
                                            string3 = c86273zy.mResultSet.getString(i2, 10);
                                            if (string3 != null) {
                                            }
                                            throw illegalStateExceptionA0O;
                                        }
                                    } else {
                                        if (iHashCode == 1320101439) {
                                            if (!strA002.equals("TWO_OPTION_COMBINED_V2")) {
                                            }
                                            long j222 = c86273zy.mResultSet.getLong(i2, 0);
                                            String string522 = c86273zy.mResultSet.getString(i2, 1);
                                            Integer nullableInteger422 = c86273zy.mResultSet.getNullableInteger(i2, 9);
                                            iIntValue = nullableInteger422 != null ? nullableInteger422.intValue() : 0;
                                            if (iIntValue != 1) {
                                                if (iIntValue == 2) {
                                                    strA003 = ECE.A00(8);
                                                } else if (iIntValue == 3) {
                                                    strA003 = ECE.A00(106);
                                                } else if (iIntValue == 4) {
                                                    strA003 = "TWO_OPTION_COMBINED_V2";
                                                }
                                            }
                                            String string7 = c86273zy.mResultSet.getString(i2, 8) != null ? c86273zy.mResultSet.getString(i2, 8) : null;
                                            String string622 = c86273zy.mResultSet.getString(i2, 18);
                                            String str = string622 != null ? string622 : null;
                                            MontageStickerOverlayBounds montageStickerOverlayBoundsA0022 = AbstractC56602g6.A00(c86273zy, i2);
                                            lValueOf = Long.valueOf(j222);
                                            Long lValueOf322 = Long.valueOf(c86273zy.mResultSet.getLong(i2, 44));
                                            if (lValueOf != null && lValueOf322 != null && (immutableMap = (ImmutableMap) anonymousClass401.A00.get(lValueOf)) != null) {
                                                Iterator it = immutableMap.entrySet().iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        break;
                                                    }
                                                    Map.Entry entryA133 = AnonymousClass001.A13(it);
                                                    Integer num = (Integer) entryA133.getKey();
                                                    C4GG c4ggA0e = C18N.A0e((ImmutableSet) entryA133.getValue());
                                                    while (c4ggA0e.hasNext()) {
                                                        if (((C92084Sg) c4ggA0e.next()).A00 == lValueOf322.longValue()) {
                                                            if (num != null) {
                                                                iIntValue2 = num.intValue() - 1;
                                                                z = false;
                                                            }
                                                        }
                                                    }
                                                }
                                                iIntValue2 = -1;
                                                z = true;
                                                ImmutableList.Builder builder72 = new ImmutableList.Builder();
                                                string3 = c86273zy.mResultSet.getString(i2, 10);
                                                illegalStateExceptionA0O = string3 != null ? AnonymousClass001.A0P("Required value was null.") : AnonymousClass001.A0P("Required value was null.");
                                                throw illegalStateExceptionA0O;
                                            }
                                            iIntValue2 = -1;
                                            z = true;
                                            ImmutableList.Builder builder722 = new ImmutableList.Builder();
                                            string3 = c86273zy.mResultSet.getString(i2, 10);
                                            if (string3 != null && (nullableInteger = c86273zy.mResultSet.getNullableInteger(i2, 11)) != null) {
                                                int iIntValue4 = nullableInteger.intValue();
                                                Integer nullableInteger5 = c86273zy.mResultSet.getNullableInteger(i2, 11);
                                                if (nullableInteger5 != null) {
                                                    builder722.add((Object) new MontageFeedbackPollOption(anonymousClass401.A00(1, j222), string3, 0, iIntValue4, nullableInteger5.intValue()));
                                                    String string8 = c86273zy.mResultSet.getString(i2, 12);
                                                    if (string8 == null || (nullableInteger2 = c86273zy.mResultSet.getNullableInteger(i2, 13)) == null) {
                                                        illegalStateExceptionA0O = AnonymousClass001.A0P("Required value was null.");
                                                    } else {
                                                        int iIntValue5 = nullableInteger2.intValue();
                                                        Integer nullableInteger6 = c86273zy.mResultSet.getNullableInteger(i2, 13);
                                                        if (nullableInteger6 != null) {
                                                            builder722.add((Object) new MontageFeedbackPollOption(anonymousClass401.A00(2, j222), string8, 1, iIntValue5, nullableInteger6.intValue()));
                                                            ImmutableList immutableListBuild3 = builder722.build();
                                                            C24750yX.A0C(immutableListBuild3);
                                                            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) new ArrayList(immutableListBuild3));
                                                            C24750yX.A0C(immutableListCopyOf);
                                                            montageFeedbackOverlayA00 = new MontageFeedbackOverlay(new MontageFeedbackPoll(null, montageStickerOverlayBoundsA0022, immutableListCopyOf, string522, strA003, string7, str, iIntValue2, z, false));
                                                            Long lValueOf4 = Long.valueOf(c86273zy.mResultSet.getLong(i2, 0));
                                                            builder3 = (ImmutableList.Builder) map5.get(lValueOf4);
                                                            if (builder3 == null) {
                                                                builder3 = ImmutableList.builder();
                                                                map5.put(lValueOf4, builder3);
                                                            }
                                                            C24750yX.A0F(builder3);
                                                            builder3.add((Object) montageFeedbackOverlayA00);
                                                        } else {
                                                            illegalStateExceptionA0O = AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                    }
                                                } else {
                                                    illegalStateExceptionA0O = AnonymousClass001.A0P("Required value was null.");
                                                }
                                            }
                                            throw illegalStateExceptionA0O;
                                        }
                                        continue;
                                    }
                                } else if (c86273zy.mResultSet.getInteger(i2, 2) == 2) {
                                    continue;
                                } else {
                                    if (c86273zy.mResultSet.getInteger(i2, 2) == 3) {
                                        String string9 = c86273zy.mResultSet.getString(i2, 18);
                                        HashSet hashSetA0x = AnonymousClass001.A0x();
                                        MontageStickerOverlayBounds montageStickerOverlayBoundsA003 = AbstractC56602g6.A00(c86273zy, i2);
                                        C2N6.A07(montageStickerOverlayBoundsA003, "montageStickerOverlayBounds");
                                        if (!hashSetA0x.contains("montageStickerOverlayBounds")) {
                                            hashSetA0x = C18O.A0s("montageStickerOverlayBounds", hashSetA0x);
                                        }
                                        Integer nullableInteger7 = c86273zy.mResultSet.getNullableInteger(i2, 17);
                                        if (nullableInteger7 == null) {
                                            strA00 = "";
                                        } else {
                                            int iIntValue6 = nullableInteger7.intValue();
                                            strA00 = "URL_ONLY";
                                            if (iIntValue6 != 0 && iIntValue6 != 1) {
                                                if (iIntValue6 == 5) {
                                                    strA00 = "IG_FEED_URL";
                                                } else if (iIntValue6 == 6) {
                                                    strA00 = "IG_PROFILE_URL";
                                                } else if (iIntValue6 == 4) {
                                                    strA00 = ECE.A00(354);
                                                } else if (iIntValue6 == 2) {
                                                    strA00 = "TEXT";
                                                } else if (iIntValue6 == 3) {
                                                    strA00 = ECE.A00(389);
                                                } else if (iIntValue6 == 7) {
                                                    strA00 = "HASHTAG";
                                                } else if (iIntValue6 == 8) {
                                                    strA00 = "DEEPLINK";
                                                } else if (iIntValue6 == 9) {
                                                    strA00 = "IG_LINK_STICKER_CROSSPOST";
                                                }
                                            }
                                        }
                                        if (string9 == null) {
                                            string9 = "";
                                        }
                                        C2N6.A07(string9, "url");
                                        montageFeedbackOverlayA00 = new MontageFeedbackOverlay(new MontageLinkSticker(montageStickerOverlayBoundsA003, null, strA00, string9, hashSetA0x));
                                    } else if (c86273zy.mResultSet.getInteger(i2, 2) == 4) {
                                        HashSet hashSet = new HashSet();
                                        MontageStickerOverlayBounds montageStickerOverlayBoundsA004 = AbstractC56602g6.A00(c86273zy, i2);
                                        if (!hashSet.contains("montageStickerOverlayBounds")) {
                                            HashSet hashSet2 = new HashSet(hashSet);
                                            hashSet = hashSet2;
                                            hashSet2.add("montageStickerOverlayBounds");
                                        }
                                        Integer nullableInteger8 = c86273zy.mResultSet.getNullableInteger(i2, 20);
                                        montageFeedbackOverlayA00 = new MontageFeedbackOverlay(null, new MontageBloksSticker(montageStickerOverlayBoundsA004, c86273zy.mResultSet.getString(i2, 19), nullableInteger8 != null ? AbstractC126825yG.A00[nullableInteger8.intValue()] : null, hashSet), null, null, null, null, null, null, null, null, null, null, null, null);
                                    } else if (c86273zy.mResultSet.getInteger(i2, 2) == 5) {
                                        String string10 = c86273zy.mResultSet.getString(i2, 23);
                                        String string11 = c86273zy.mResultSet.getString(i2, 25);
                                        String string12 = c86273zy.mResultSet.getString(i2, 24);
                                        String string13 = c86273zy.mResultSet.getString(i2, 26);
                                        Integer nullableInteger9 = c86273zy.mResultSet.getNullableInteger(i2, 27);
                                        HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                        MontageStickerOverlayBounds montageStickerOverlayBoundsA005 = AbstractC56602g6.A00(c86273zy, i2);
                                        C2N6.A07(montageStickerOverlayBoundsA005, "montageStickerOverlayBounds");
                                        if (!hashSetA0x2.contains("montageStickerOverlayBounds")) {
                                            hashSetA0x2 = C18O.A0s("montageStickerOverlayBounds", hashSetA0x2);
                                        }
                                        montageFeedbackOverlayA00 = new MontageFeedbackOverlay(null, null, new MontageChannelSticker(montageStickerOverlayBoundsA005, nullableInteger9, string12, string10, string11, string13, hashSetA0x2), null, null, null, null, null, null, null, null, null, null, null);
                                    } else if (c86273zy.mResultSet.getInteger(i2, 2) == 10) {
                                        String string14 = c86273zy.mResultSet.getString(i2, 18);
                                        HashSet hashSetA0x3 = AnonymousClass001.A0x();
                                        MontageStickerOverlayBounds montageStickerOverlayBoundsA006 = AbstractC56602g6.A00(c86273zy, i2);
                                        C2N6.A07(montageStickerOverlayBoundsA006, "montageStickerOverlayBounds");
                                        if (!hashSetA0x3.contains("montageStickerOverlayBounds")) {
                                            hashSetA0x3 = C18O.A0s("montageStickerOverlayBounds", hashSetA0x3);
                                        }
                                        montageFeedbackOverlayA00 = new MontageFeedbackOverlay(null, null, null, new MontageCommunitySticker(montageStickerOverlayBoundsA006, string14, hashSetA0x3), null, null, null, null, null, null, null, null, null, null);
                                    } else if (c86273zy.mResultSet.getInteger(i2, 2) == 6) {
                                        if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) AbstractC127635zq.A00.A00.get())).Ac4(36323539150262567L)) {
                                            montageFeedbackOverlayA00 = C56572g2.A00(c86273zy, i2);
                                        }
                                    } else if (c86273zy.mResultSet.getInteger(i2, 2) == 7 || c86273zy.mResultSet.getInteger(i2, 2) == 8) {
                                        if (c86273zy.mResultSet.getInteger(i2, 2) == 8) {
                                            c56572g2A002.A01.A00.get();
                                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341328168164117L)) {
                                                GL9 gl9 = new GL9();
                                                gl9.A02 = AbstractC56602g6.A00(c86273zy, i2);
                                                gl9.A04 = c86273zy.mResultSet.getString(i2, 15);
                                                Long nullableLong = c86273zy.mResultSet.getNullableLong(i2, 14);
                                                if (nullableLong == null) {
                                                    illegalStateExceptionA0O = AnonymousClass001.A0O();
                                                    throw illegalStateExceptionA0O;
                                                }
                                                gl9.A03 = String.valueOf(nullableLong.longValue());
                                                gl9.A05 = "User";
                                                gl9.A02(FKS.A03);
                                                gl9.A01(SXW.A01);
                                                montageFeedbackOverlayA00 = new MontageFeedbackOverlay(new MontageReshareContentSticker(gl9));
                                            } else if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) AbstractC127635zq.A00.A00.get())).Ac4(36323539150459178L)) {
                                                montageFeedbackOverlayA00 = C56572g2.A00(c86273zy, i2);
                                            }
                                        }
                                    } else if (c86273zy.mResultSet.getInteger(i2, 2) == 9) {
                                        C273418w.A0G(c56572g2A002.A02);
                                        if (C18N.A1X(C1CO.A03(), 72341328167508750L)) {
                                            C64Z c64zA00 = EJK.A00(ECE.A00(StringTreeSet.OFFSET_BASE_ENCODING));
                                            c64zA00.setString(AbstractC165597oP.A00(55), c86273zy.mResultSet.getString(i2, 29));
                                            C64Z c64zA002 = C58462jc.A00();
                                            c64zA002.A06("x", c86273zy.mResultSet.getDouble(i2, 3));
                                            c64zA002.A06("y", c86273zy.mResultSet.getDouble(i2, 4));
                                            c64zA002.A06(Property.ICON_TEXT_FIT_WIDTH, c86273zy.mResultSet.getDouble(i2, 5));
                                            c64zA002.A06(Property.ICON_TEXT_FIT_HEIGHT, c86273zy.mResultSet.getDouble(i2, 6));
                                            c64zA002.A06("rotation", c86273zy.mResultSet.getDouble(i2, 7));
                                            c64zA00.setTree(ECE.A00(35), (Tree) c64zA002.A01());
                                            C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("StoryCardAddYoursStickerPrompt", C64Z.class, -1956241102);
                                            Long nullableLong2 = c86273zy.mResultSet.getNullableLong(i2, 32);
                                            if (nullableLong2 != null) {
                                                c64z.setString("id", String.valueOf(nullableLong2.longValue()));
                                                c64z.A0A("is_disabled", false);
                                                c64zA00.setTree("prompt", c64z.getResult(C58462jc.class, -1956241102));
                                                Boolean nullableBoolean = c86273zy.mResultSet.getNullableBoolean(i2, 33);
                                                if (nullableBoolean != null) {
                                                    c64zA00.A0A("is_ig_crosspost", nullableBoolean.booleanValue());
                                                    montageFeedbackOverlayA00 = new MontageFeedbackOverlay(new MontageAddYoursSticker((EJK) c64zA00.getResult(EJK.class, 431007235)));
                                                } else {
                                                    illegalStateExceptionA0O = AnonymousClass001.A0P("Required value was null.");
                                                }
                                            } else {
                                                illegalStateExceptionA0O = AnonymousClass001.A0P("Required value was null.");
                                            }
                                            throw illegalStateExceptionA0O;
                                        }
                                        continue;
                                    } else if (c86273zy.mResultSet.getInteger(i2, 2) == 11) {
                                        c56572g2A002.A03.A00.get();
                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323204142223368L) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323204142682126L)) {
                                            MontageStickerOverlayBounds montageStickerOverlayBoundsA007 = AbstractC56602g6.A00(c86273zy, i2);
                                            String string15 = c86273zy.mResultSet.getString(i2, 40);
                                            if (string15 != null && (string = c86273zy.mResultSet.getString(i2, 37)) != null && (string2 = c86273zy.mResultSet.getString(i2, 38)) != null) {
                                                String string16 = c86273zy.mResultSet.getString(i2, 39);
                                                if (string16 == null) {
                                                    string16 = "";
                                                }
                                                String string17 = c86273zy.mResultSet.getString(i2, 41);
                                                if (string17 != null) {
                                                    montageFeedbackOverlayA00 = new MontageFeedbackOverlay(new MontageMusicSticker(montageStickerOverlayBoundsA007, null, null, string17, string2, string16, string15, string, 0L, 0L));
                                                }
                                            }
                                        }
                                    }
                                    Long lValueOf42 = Long.valueOf(c86273zy.mResultSet.getLong(i2, 0));
                                    builder3 = (ImmutableList.Builder) map5.get(lValueOf42);
                                    if (builder3 == null) {
                                    }
                                    C24750yX.A0F(builder3);
                                    builder3.add((Object) montageFeedbackOverlayA00);
                                }
                            } catch (Exception e2) {
                                C56572g2.A02(c56572g2A002, e2, "Failed to convert to montage feedback overlay", "convertToMontageFeedbackOverlay");
                                if (!C18N.A1X(C1CO.A03(), 2378183852050618319L)) {
                                    throw e2;
                                }
                            }
                        }
                        for (Map.Entry entry2 : map5.entrySet()) {
                            long jLongValue2 = ((Number) entry2.getKey()).longValue();
                            ImmutableList.Builder builder8 = (ImmutableList.Builder) entry2.getValue();
                            C56582g3 c56582g32 = (C56582g3) map.get(Long.valueOf(jLongValue2));
                            if (c56582g32 != null) {
                                C24750yX.A0F(builder8);
                                c56582g32.A0D = builder8.build();
                            }
                        }
                    } else {
                        int count4 = ecs.mResultSet.getCount();
                        for (int i4 = 0; i4 < count4; i4++) {
                            if (ecs.mResultSet.getInteger(i4, 2) == 2) {
                                long j3 = ecs.mResultSet.getLong(i4, 0);
                                Integer nullableInteger10 = ecs.mResultSet.getNullableInteger(i4, 3);
                                if (nullableInteger10 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                int iIntValue7 = nullableInteger10.intValue();
                                String string18 = ecs.mResultSet.getString(i4, 6);
                                long j4 = ecs.mResultSet.getLong(i4, 1);
                                C24750yX.A0F(string18);
                                C24750yX.A0G(string18, 1);
                                C92084Sg c92084Sg = new C92084Sg();
                                c92084Sg.A01 = string18;
                                c92084Sg.A00 = j4;
                                Long lValueOf5 = Long.valueOf(j3);
                                Map mapA0w = (Map) map3.get(lValueOf5);
                                if (mapA0w == null) {
                                    mapA0w = AnonymousClass001.A0w();
                                    map3.put(lValueOf5, mapA0w);
                                }
                                Integer numValueOf = Integer.valueOf(iIntValue7);
                                Set setA0x = (Set) mapA0w.get(numValueOf);
                                if (setA0x == null) {
                                    setA0x = AnonymousClass001.A0x();
                                    mapA0w.put(numValueOf, setA0x);
                                }
                                setA0x.add(c92084Sg);
                            }
                        }
                        ImmutableMap.Builder builder9 = new ImmutableMap.Builder();
                        Iterator it2 = map3.entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry entryA134 = AnonymousClass001.A13(it2);
                            long jA072 = AnonymousClass001.A07(entryA134.getKey());
                            Map map6 = (Map) entryA134.getValue();
                            ImmutableMap.Builder builder10 = new ImmutableMap.Builder();
                            Iterator itA122 = AnonymousClass001.A12(map6);
                            while (itA122.hasNext()) {
                                Map.Entry entryA135 = AnonymousClass001.A13(itA122);
                                builder10.put(Integer.valueOf(AnonymousClass001.A01(entryA135.getKey())), ImmutableSet.A08((Collection) entryA135.getValue()));
                            }
                            builder9.put(Long.valueOf(jA072), builder10.build());
                        }
                        ImmutableMap immutableMapBuild2 = builder9.build();
                        C24750yX.A0C(immutableMapBuild2);
                        anonymousClass401 = new AnonymousClass401(immutableMapBuild2);
                        HashMap map52 = new HashMap();
                        count2 = c86273zy.mResultSet.getCount();
                        while (i2 < count2) {
                        }
                        while (r3.hasNext()) {
                        }
                    }
                }
                if (ecs2 != null) {
                    C56572g2 c56572g2A003 = C56392fW.A00(c56392fW2);
                    HashMap map7 = new HashMap();
                    try {
                        int count5 = ecs2.mResultSet.getCount();
                        for (int i5 = 0; i5 < count5; i5++) {
                            Long lValueOf6 = Long.valueOf(ecs2.mResultSet.getLong(i5, 0));
                            C4G6 arrayListMultimap = (C4G6) map7.get(lValueOf6);
                            if (arrayListMultimap == null) {
                                arrayListMultimap = new ArrayListMultimap();
                                map7.put(lValueOf6, arrayListMultimap);
                            }
                            UserKey userKeyA002 = UserKey.A00(Long.valueOf(ecs2.mResultSet.getLong(i5, 1)));
                            Long nullableLong3 = ecs2.mResultSet.getNullableLong(i5, 3);
                            String string19 = ecs2.mResultSet.getString(i5, 2);
                            C24750yX.A0C(string19);
                            arrayListMultimap.Cjv(userKeyA002, new MontageMessageReaction(string19, 0L, nullableLong3 != null ? nullableLong3.longValue() : 0L));
                        }
                    } catch (Exception e3) {
                        C56572g2.A02(c56572g2A003, e3, "Failed to convert to montage reactions", "convertToMontageReactions");
                        C1BN.A0A();
                        if (!C18N.A1X(C1CO.A03(), 2378183852050618319L)) {
                            throw e3;
                        }
                    }
                    ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) map7);
                    C24750yX.A0C(immutableMapCopyOf);
                    for (Map.Entry entry3 : immutableMapCopyOf.entrySet()) {
                        Object key = entry3.getKey();
                        C4G6 c4g6 = (C4G6) entry3.getValue();
                        C56582g3 c56582g33 = (C56582g3) map.get(key);
                        if (c56582g33 != null) {
                            c56582g33.A0G = c4g6;
                        }
                    }
                }
                C56562g1 c56562g12 = c56562g1;
                if (ecs3 != null) {
                    C56572g2 c56572g2A004 = C56392fW.A00(c56392fW2);
                    ImmutableMap.Builder builder11 = new ImmutableMap.Builder();
                    try {
                        HashMap map8 = new HashMap();
                        int count6 = c56562g12.mResultSet.getCount();
                        for (int i6 = 0; i6 < count6; i6++) {
                            String string20 = c56562g12.mResultSet.getString(i6, 42);
                            if (string20 != null) {
                                map8.put(Long.valueOf(c56562g12.mResultSet.getLong(i6, 5)), string20);
                            }
                        }
                        HashMap map9 = new HashMap();
                        HashMap map10 = new HashMap();
                        int count7 = ecs3.mResultSet.getCount();
                        for (int i7 = 0; i7 < count7; i7++) {
                            long j5 = ecs3.mResultSet.getLong(i7, 0);
                            int integer = ecs3.mResultSet.getInteger(i7, 1);
                            if (integer == 1) {
                                Long lValueOf7 = Long.valueOf(j5);
                                builder2 = (ImmutableList.Builder) map9.get(lValueOf7);
                                if (builder2 == null) {
                                    builder2 = ImmutableList.builder();
                                    map9.put(lValueOf7, builder2);
                                }
                                entityAtRange = new EntityAtRange(new Entity(null, ecs3.mResultSet.getString(i7, 2)), 0, 0);
                            } else if (integer == 2 || integer == 3) {
                                Long lValueOf8 = Long.valueOf(j5);
                                builder2 = (ImmutableList.Builder) map10.get(lValueOf8);
                                if (builder2 == null) {
                                    builder2 = ImmutableList.builder();
                                    map10.put(lValueOf8, builder2);
                                }
                                entityAtRange = new ImageAtRange(new EntityWithImage(new Image(ecs3.mResultSet.getString(i7, 2))), 0, 0);
                            } else {
                                if (integer == 4) {
                                    ImmutableList.Builder builder12 = ImmutableList.builder();
                                    builder12.add((Object) new EntityAtRange(new Entity(ECE.A00(242), null), 0, 0));
                                    map9.put(Long.valueOf(j5), builder12);
                                }
                            }
                            builder2.add(entityAtRange);
                        }
                        int count8 = c56562g12.mResultSet.getCount();
                        for (int i8 = 0; i8 < count8; i8++) {
                            Long lValueOf9 = Long.valueOf(c56562g12.mResultSet.getLong(i8, 5));
                            if (map8.containsKey(lValueOf9) || map9.containsKey(lValueOf9) || map10.containsKey(lValueOf9)) {
                                String str2 = (String) map8.get(lValueOf9);
                                ImmutableList.Builder builder13 = (ImmutableList.Builder) map9.get(lValueOf9);
                                ImmutableList.Builder builder14 = (ImmutableList.Builder) map10.get(lValueOf9);
                                builder11.put(lValueOf9, new MontageAttributionData(builder14 != null ? builder14.build() : null, builder13 != null ? builder13.build() : null, str2));
                            }
                        }
                    } catch (Exception e4) {
                        C56572g2.A02(c56572g2A004, e4, "Failed to convert to montage attribution data", "convertToMontageAttributionData");
                        C1BN.A0A();
                        if (!C18N.A1X(C1CO.A03(), 2378183852050618319L)) {
                            throw e4;
                        }
                    }
                    ImmutableMap immutableMapBuild3 = builder11.build();
                    C24750yX.A0C(immutableMapBuild3);
                    for (Map.Entry entry4 : immutableMapBuild3.entrySet()) {
                        Object key2 = entry4.getKey();
                        MontageAttributionData montageAttributionData = (MontageAttributionData) entry4.getValue();
                        C56582g3 c56582g34 = (C56582g3) map.get(key2);
                        if (c56582g34 != null) {
                            c56582g34.A09 = montageAttributionData;
                        }
                    }
                }
                ImmutableList.Builder builder15 = ImmutableList.builder();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    builder15.add((Object) ((C56582g3) it3.next()).A00());
                }
                return builder15.build();
            }
        }, (Executor) c56392fW.A01.A00.get());
    }

    public static final SettableFuture A03(C56392fW c56392fW, C4AO c4ao) {
        SettableFuture settableFuture = new SettableFuture();
        c4ao.addResultCallback((Executor) c56392fW.A01.A00.get(), new C62232rt(settableFuture, 6));
        return settableFuture;
    }

    public final void A04(final InterfaceC88814Cc interfaceC88814Cc, final ImmutableList immutableList, Executor executor) {
        C24750yX.A0G(immutableList, 0);
        C24750yX.A0G(executor, 2);
        C2TU c2tu = (C2TU) this.A02.A00.get();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        this.A03.A00.get();
        final C2AC c2acA00 = C2AA.A00(new C63752ui(new C61792r9(this, 27), 2), A03(this, c2tu.A00(null, immutableListM410of, immutableListM410of2, immutableList, -1, false, C54932cd.A00(this.A00))), (Executor) this.A01.A00.get());
        c2acA00.addListener(new Runnable() { // from class: X.3pd
            public static final String __redex_internal_original_name = "MsysMontageViewerLoader$loadMontageBucketInfosByBucketIds$1";

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ImmutableList immutableList2 = (ImmutableList) c2acA00.get();
                    C56572g2 c56572g2A00 = C56392fW.A00(this);
                    if (immutableList2 == null) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                    interfaceC88814Cc.CBv(c56572g2A00.A05(immutableList2));
                } catch (InterruptedException | ExecutionException e) {
                    C18960nH.A0M("MsysMontageViewerLoader", "Failed to load stories for buckets %s!", e, immutableList);
                }
            }
        }, executor);
    }

    public final void A05(InterfaceC88814Cc interfaceC88814Cc, ImmutableList immutableList, Executor executor) {
        C2TU c2tu = (C2TU) this.A02.A00.get();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        this.A03.A00.get();
        c2tu.A00(null, immutableListM410of, immutableList, immutableListM410of2, -1, false, C54932cd.A00(this.A00)).addResultCallback(executor, new ECY(interfaceC88814Cc, this, 6));
    }
}

package p000X;

import android.content.Context;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;

/* renamed from: X.8YG */
/* loaded from: classes5.dex */
public final class C8YG {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C138266di A03;
    public final FbUserSession A04;
    public final C83343tv A05;
    public final C181288g3 A06;
    public final C113355Tl A07;
    public final C181278g2 A08;
    public final C8YI A09;
    public final C8YH A0A;
    public final UserKey A0B;

    public C8YG(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A08 = (C181278g2) C1C7.A02(null, fbUserSession, 66539);
        this.A05 = (C83343tv) C272118f.A01(32879);
        this.A0A = (C8YH) C1C7.A02(null, fbUserSession, 66796);
        this.A03 = (C138266di) C1C7.A02(null, fbUserSession, 68341);
        this.A07 = (C113355Tl) AbstractC272018e.A05(100163);
        this.A06 = (C181288g3) C272118f.A01(66540);
        this.A0B = new UserKey(EnumC27841Bf.FACEBOOK, ((FbUserSessionImpl) fbUserSession).A02);
        this.A01 = C273518x.A00(65663);
        this.A02 = C273318u.A00(67550);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A00 = C273318u.A01(contextA00, 132832);
        this.A09 = (C8YI) C272118f.A01(66795);
    }

    /* JADX WARN: Code restructure failed: missing block: B:241:0x00a3, code lost:
    
        if (r9.A0G != false) goto L242;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:240:0x00a1 A[Catch: all -> 0x04b0, TryCatch #0 {all -> 0x04b0, blocks: (B:210:0x000a, B:212:0x0024, B:213:0x0031, B:216:0x003b, B:217:0x0044, B:219:0x004a, B:221:0x0058, B:223:0x0062, B:225:0x007c, B:227:0x0080, B:244:0x00ac, B:246:0x00b2, B:248:0x00bc, B:249:0x00bf, B:251:0x00c5, B:238:0x009d, B:240:0x00a1, B:252:0x00cb, B:253:0x00e3, B:255:0x00e9, B:257:0x00f7, B:258:0x0112, B:262:0x0121, B:265:0x0135, B:272:0x0145, B:273:0x0149, B:261:0x011b, B:275:0x0151, B:277:0x016d, B:280:0x0175, B:282:0x019a, B:284:0x01a2, B:285:0x01af, B:290:0x01c8, B:292:0x01d0, B:294:0x01da, B:296:0x01de, B:297:0x01e2, B:298:0x01ec, B:302:0x01fb, B:304:0x0203, B:306:0x020d, B:308:0x0211, B:309:0x0215, B:310:0x021f, B:315:0x0230, B:318:0x0236, B:321:0x0290, B:323:0x0294, B:325:0x029a, B:328:0x02a4, B:330:0x02ae, B:331:0x02b2, B:333:0x02cd, B:335:0x02d1, B:337:0x02d7, B:339:0x02e9, B:341:0x02ff, B:343:0x031b, B:352:0x0358, B:344:0x0329, B:346:0x0333, B:347:0x0335, B:356:0x036f, B:358:0x0387, B:359:0x0389, B:362:0x038f, B:364:0x0394, B:366:0x039e, B:370:0x03ad, B:372:0x03d6, B:373:0x03da, B:379:0x042e, B:383:0x0440, B:387:0x0452, B:389:0x0481, B:390:0x0483, B:392:0x04a4, B:386:0x044a, B:382:0x0438, B:378:0x0426, B:376:0x0415, B:369:0x03a9, B:348:0x034c, B:350:0x0352, B:351:0x0355), top: B:398:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x00b2 A[Catch: all -> 0x04b0, TryCatch #0 {all -> 0x04b0, blocks: (B:210:0x000a, B:212:0x0024, B:213:0x0031, B:216:0x003b, B:217:0x0044, B:219:0x004a, B:221:0x0058, B:223:0x0062, B:225:0x007c, B:227:0x0080, B:244:0x00ac, B:246:0x00b2, B:248:0x00bc, B:249:0x00bf, B:251:0x00c5, B:238:0x009d, B:240:0x00a1, B:252:0x00cb, B:253:0x00e3, B:255:0x00e9, B:257:0x00f7, B:258:0x0112, B:262:0x0121, B:265:0x0135, B:272:0x0145, B:273:0x0149, B:261:0x011b, B:275:0x0151, B:277:0x016d, B:280:0x0175, B:282:0x019a, B:284:0x01a2, B:285:0x01af, B:290:0x01c8, B:292:0x01d0, B:294:0x01da, B:296:0x01de, B:297:0x01e2, B:298:0x01ec, B:302:0x01fb, B:304:0x0203, B:306:0x020d, B:308:0x0211, B:309:0x0215, B:310:0x021f, B:315:0x0230, B:318:0x0236, B:321:0x0290, B:323:0x0294, B:325:0x029a, B:328:0x02a4, B:330:0x02ae, B:331:0x02b2, B:333:0x02cd, B:335:0x02d1, B:337:0x02d7, B:339:0x02e9, B:341:0x02ff, B:343:0x031b, B:352:0x0358, B:344:0x0329, B:346:0x0333, B:347:0x0335, B:356:0x036f, B:358:0x0387, B:359:0x0389, B:362:0x038f, B:364:0x0394, B:366:0x039e, B:370:0x03ad, B:372:0x03d6, B:373:0x03da, B:379:0x042e, B:383:0x0440, B:387:0x0452, B:389:0x0481, B:390:0x0483, B:392:0x04a4, B:386:0x044a, B:382:0x0438, B:378:0x0426, B:376:0x0415, B:369:0x03a9, B:348:0x034c, B:350:0x0352, B:351:0x0355), top: B:398:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x00c5 A[Catch: all -> 0x04b0, TryCatch #0 {all -> 0x04b0, blocks: (B:210:0x000a, B:212:0x0024, B:213:0x0031, B:216:0x003b, B:217:0x0044, B:219:0x004a, B:221:0x0058, B:223:0x0062, B:225:0x007c, B:227:0x0080, B:244:0x00ac, B:246:0x00b2, B:248:0x00bc, B:249:0x00bf, B:251:0x00c5, B:238:0x009d, B:240:0x00a1, B:252:0x00cb, B:253:0x00e3, B:255:0x00e9, B:257:0x00f7, B:258:0x0112, B:262:0x0121, B:265:0x0135, B:272:0x0145, B:273:0x0149, B:261:0x011b, B:275:0x0151, B:277:0x016d, B:280:0x0175, B:282:0x019a, B:284:0x01a2, B:285:0x01af, B:290:0x01c8, B:292:0x01d0, B:294:0x01da, B:296:0x01de, B:297:0x01e2, B:298:0x01ec, B:302:0x01fb, B:304:0x0203, B:306:0x020d, B:308:0x0211, B:309:0x0215, B:310:0x021f, B:315:0x0230, B:318:0x0236, B:321:0x0290, B:323:0x0294, B:325:0x029a, B:328:0x02a4, B:330:0x02ae, B:331:0x02b2, B:333:0x02cd, B:335:0x02d1, B:337:0x02d7, B:339:0x02e9, B:341:0x02ff, B:343:0x031b, B:352:0x0358, B:344:0x0329, B:346:0x0333, B:347:0x0335, B:356:0x036f, B:358:0x0387, B:359:0x0389, B:362:0x038f, B:364:0x0394, B:366:0x039e, B:370:0x03ad, B:372:0x03d6, B:373:0x03da, B:379:0x042e, B:383:0x0440, B:387:0x0452, B:389:0x0481, B:390:0x0483, B:392:0x04a4, B:386:0x044a, B:382:0x0438, B:378:0x0426, B:376:0x0415, B:369:0x03a9, B:348:0x034c, B:350:0x0352, B:351:0x0355), top: B:398:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x03a9 A[Catch: all -> 0x04b0, TryCatch #0 {all -> 0x04b0, blocks: (B:210:0x000a, B:212:0x0024, B:213:0x0031, B:216:0x003b, B:217:0x0044, B:219:0x004a, B:221:0x0058, B:223:0x0062, B:225:0x007c, B:227:0x0080, B:244:0x00ac, B:246:0x00b2, B:248:0x00bc, B:249:0x00bf, B:251:0x00c5, B:238:0x009d, B:240:0x00a1, B:252:0x00cb, B:253:0x00e3, B:255:0x00e9, B:257:0x00f7, B:258:0x0112, B:262:0x0121, B:265:0x0135, B:272:0x0145, B:273:0x0149, B:261:0x011b, B:275:0x0151, B:277:0x016d, B:280:0x0175, B:282:0x019a, B:284:0x01a2, B:285:0x01af, B:290:0x01c8, B:292:0x01d0, B:294:0x01da, B:296:0x01de, B:297:0x01e2, B:298:0x01ec, B:302:0x01fb, B:304:0x0203, B:306:0x020d, B:308:0x0211, B:309:0x0215, B:310:0x021f, B:315:0x0230, B:318:0x0236, B:321:0x0290, B:323:0x0294, B:325:0x029a, B:328:0x02a4, B:330:0x02ae, B:331:0x02b2, B:333:0x02cd, B:335:0x02d1, B:337:0x02d7, B:339:0x02e9, B:341:0x02ff, B:343:0x031b, B:352:0x0358, B:344:0x0329, B:346:0x0333, B:347:0x0335, B:356:0x036f, B:358:0x0387, B:359:0x0389, B:362:0x038f, B:364:0x0394, B:366:0x039e, B:370:0x03ad, B:372:0x03d6, B:373:0x03da, B:379:0x042e, B:383:0x0440, B:387:0x0452, B:389:0x0481, B:390:0x0483, B:392:0x04a4, B:386:0x044a, B:382:0x0438, B:378:0x0426, B:376:0x0415, B:369:0x03a9, B:348:0x034c, B:350:0x0352, B:351:0x0355), top: B:398:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C181488gO A00(Message message, C181248fy c181248fy, C181298g4 c181298g4, Integer num) {
        boolean z;
        boolean z2;
        ImmutableList immutableListM410of;
        String str;
        String str2;
        String str3;
        String str4;
        int i;
        String string;
        Integer numValueOf;
        EnumC182658ij enumC182658ij;
        C02M.A05("DefaultMessageRowSupplier.create", 1001360861);
        try {
            C181278g2 c181278g2 = this.A08;
            boolean zA00 = c181278g2.A00(message);
            C8YH c8yh = this.A0A;
            ParticipantInfo participantInfo = message.A0L;
            ThreadSummary threadSummary = c181248fy.A03;
            String strA00 = C8YH.A00(participantInfo, threadSummary, c8yh);
            if (strA00 == null) {
                strA00 = c181248fy.A01.getResources().getString(2132026132);
            }
            if (threadSummary.A0i.A1H() && participantInfo != null) {
                C4GG it = threadSummary.A1B.iterator();
                C24750yX.A0C(it);
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
                    String str5 = threadParticipant.A05.A0G.f3830id;
                    if (str5 != null && str5.equals(participantInfo.A0G.f3830id)) {
                        AbstractC272018e.A05(68293);
                        Context context = c181248fy.A01;
                        C24750yX.A0G(context, 0);
                        CommunityRoleParticipantMetadata communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) threadParticipant.A02().A00(CommunityRoleParticipantMetadata.A01);
                        if (communityRoleParticipantMetadata == null || (enumC182658ij = communityRoleParticipantMetadata.A00) == null) {
                            if (!threadParticipant.A0F) {
                            }
                            i = 2132018112;
                            numValueOf = Integer.valueOf(i);
                            if (numValueOf == null) {
                                string = context.getString(numValueOf.intValue());
                                if (string == null) {
                                    C24750yX.A0F(string);
                                }
                            } else {
                                string = "";
                            }
                            if (string.length() != 0) {
                                strA00 = AbstractC10760Rg.A0k(strA00, " \u2022 ", string);
                            }
                        } else {
                            int iOrdinal = enumC182658ij.ordinal();
                            if (iOrdinal == 5) {
                                i = 2132020006;
                            } else if (iOrdinal == 0) {
                                i = 2132018112;
                            } else if (iOrdinal == 3) {
                                i = 2132026961;
                            } else if (iOrdinal != 7) {
                                if (iOrdinal == 8) {
                                    i = 2132025269;
                                }
                                if (!threadParticipant.A0F) {
                                }
                                i = 2132018112;
                            } else {
                                i = 2132025221;
                            }
                            numValueOf = Integer.valueOf(i);
                            if (numValueOf == null) {
                            }
                            if (string.length() != 0) {
                            }
                        }
                    }
                }
            }
            FbUserSession fbUserSession = this.A04;
            UserKey userKey = this.A0B;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ImmutableList immutableList = threadSummary.A1B;
            C4GG it2 = immutableList.iterator();
            while (it2.hasNext()) {
                ThreadParticipant threadParticipant2 = (ThreadParticipant) it2.next();
                boolean z3 = true;
                if (C2NN.A01(threadParticipant2) == null) {
                    C18960nH.A0N("MessageReceiptCalculationUtil", "Participant %s of type %s doesn't have a name.", C2NN.A00(threadParticipant2).f3830id, C2NN.A00(threadParticipant2).type.name());
                }
                boolean zEquals = participantInfo == null ? false : C2NN.A00(threadParticipant2).equals(participantInfo.A0G);
                boolean zEquals2 = C2NN.A00(threadParticipant2).equals(userKey);
                boolean z4 = threadParticipant2.A03 >= C2A7.A00(message);
                if ((C2A7.A0m(message) || !zEquals) && !z4) {
                    z3 = false;
                }
                if (!zEquals2) {
                    if (z3) {
                        arrayList.add(threadParticipant2);
                    } else {
                        arrayList2.add(threadParticipant2);
                    }
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            this.A02.A00.get();
            boolean zA0G = C2P5.A0G(threadSummary);
            if (C2A7.A0y(message, c181298g4.A04)) {
                z = c181248fy.A0G;
            }
            boolean zA0y = C2A7.A0y(message, c181298g4.A05);
            boolean zA0y2 = C2A7.A0y(message, c181298g4.A06);
            boolean zA0y3 = C2A7.A0y(message, c181298g4.A08);
            boolean zA0y4 = C2A7.A0y(message, c181298g4.A09);
            C33901cz c33901cz = c181248fy.A05.A05;
            Object objA02 = c33901cz.A02(null, C6CV.class);
            boolean zEquals3 = (objA02 == null || objA02.equals(C6CV.A02)) ? false : objA02.equals(new C6CV(message.A1f, message.A1q));
            C8YU c8yu = C8YU.A02;
            C8YV c8yv = new C8YV();
            C135416Wm c135416Wm = (C135416Wm) c33901cz.A02(null, C135416Wm.class);
            String str6 = message.A1f;
            if (str6 != null && c135416Wm != null && !c135416Wm.equals(C135416Wm.A01)) {
                ImmutableList immutableList2 = c135416Wm.A00;
                boolean zContains = immutableList2.contains(str6);
                MessageRepliedTo messageRepliedTo = message.A0G;
                c8yv.A01(new C183788kq(str6, zContains, (messageRepliedTo == null || (str4 = messageRepliedTo.A09) == null) ? false : immutableList2.contains(str4)));
            }
            C135446Wp c135446Wp = (C135446Wp) c33901cz.A02(null, C135446Wp.class);
            if (str6 != null && c135446Wp != null && !c135446Wp.equals(C135446Wp.A01)) {
                ImmutableList immutableList3 = c135446Wp.A00;
                boolean zContains2 = immutableList3.contains(str6);
                MessageRepliedTo messageRepliedTo2 = message.A0G;
                c8yv.A01(new C183818kt(str6, zContains2, (messageRepliedTo2 == null || (str3 = messageRepliedTo2.A09) == null) ? false : immutableList3.contains(str3)));
            }
            Context context2 = c181248fy.A01;
            Message message2 = c181298g4.A01;
            ((C8YW) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_messagelist_secondarydata_MessageListSecondaryDataInterfaceSpec", "All", new Object[]{context2, message, Boolean.valueOf(zEquals3), Boolean.valueOf(message == message2), Boolean.valueOf(message == c181298g4.A07), c181248fy, c181298g4, fbUserSession})).A00.A00(c8yv);
            MessageDeepLinkInfo messageDeepLinkInfo = c181248fy.A06;
            C8Z6 c8z6 = new C8Z6();
            c8z6.A03 = message;
            c8z6.A0F = num;
            c8z6.A0d = zEquals3;
            c8z6.A0m = AbstractC12100Xa.A15(c181248fy.A0D, message.A1q);
            c8z6.A0e = zA00;
            c8z6.A0H = c181298g4.A0B;
            c8z6.A0k = zA0y3;
            c8z6.A0l = zA0y4;
            MessageRepliedTo messageRepliedTo3 = message.A0G;
            UserKey userKey2 = c181278g2.A00;
            if (userKey2 == null || messageRepliedTo3 == null || (str2 = messageRepliedTo3.A0B) == null || messageRepliedTo3.A01()) {
                z2 = false;
            } else {
                z2 = true;
                if (!str2.equals(userKey2.f3830id)) {
                }
            }
            c8z6.A0W = z2;
            C83343tv c83343tv = this.A05;
            ImmutableList immutableListA0E = c83343tv.A0E(message);
            if (immutableListA0E == null) {
                immutableListA0E = ImmutableList.m410of();
            }
            c8z6.A0R = immutableListA0E;
            c8z6.A01 = c83343tv.A0A(message, C1CL.A02(fbUserSession).mAuthToken);
            c8z6.A02 = c83343tv.A0C(message);
            c8z6.A0M = strA00;
            c8z6.A0O = strA00;
            String strA002 = null;
            if (messageRepliedTo3 != null && (str = messageRepliedTo3.A0B) != null && !messageRepliedTo3.A01()) {
                ParticipantInfo participantInfoA02 = C2NJ.A02(str, immutableList);
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 66796);
                if (participantInfoA02 == null) {
                    User userA00 = ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(new UserKey(EnumC27841Bf.FACEBOOK, str));
                    if (userA00 != null) {
                        C8YH c8yh2 = (C8YH) c273418wA02.A00.get();
                        strA002 = ((C2NJ) C273418w.A0D(c8yh2.A01)).A0E(threadSummary, userA00.A0n.f3830id);
                        if (strA002 == null) {
                            strA002 = ((C2NL) C273418w.A0D(c8yh2.A02)).A02(userA00, c8yh2.A03);
                        }
                    }
                } else {
                    strA002 = C8YH.A00(participantInfoA02, threadSummary, (C8YH) c273418wA02.A00.get());
                }
            }
            c8z6.A0P = strA002;
            C113355Tl c113355Tl = this.A07;
            c8z6.A0E = !c113355Tl.A04(threadSummary) ? C0RG.A00 : c113355Tl.A09(threadSummary) ? C0RG.A0C : C0RG.A01;
            c8z6.A0a = c181248fy.A0E;
            c8z6.A0S = (List) pair.first;
            c8z6.A0T = (List) pair.second;
            c8z6.A0g = message == message2;
            c8z6.A0j = zA0y2;
            c8z6.A0h = z;
            c8z6.A0i = zA0y;
            C8YD c8yd = (C8YD) c181298g4.A0C.get(message);
            if (c8yd == null) {
                c8yd = C8YD.A06;
            }
            c8z6.A07 = c8yd;
            c8z6.A0Y = messageRepliedTo3 != null;
            if (messageDeepLinkInfo != null) {
                immutableListM410of = messageDeepLinkInfo.A00();
                if (immutableListM410of.isEmpty() || !AbstractC18140lj.A0c(messageDeepLinkInfo.A04, str6, false)) {
                    immutableListM410of = ImmutableList.m410of();
                }
            }
            c8z6.A0D = immutableListM410of;
            C272118f.A01(68275);
            c8z6.A0c = C8Z8.A00(message).CgX(message, c33901cz);
            c8z6.A00 = immutableList.size();
            c8z6.A0n = C24750yX.areEqual(str6, ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322285019220782L) ? this.A03.A00 : C273418w.A0B(this.A01).BGH(AbstractC165637oT.A0h()));
            c8z6.A0Z = zA0G;
            c8z6.A0L = String.valueOf(threadSummary.A0c);
            c8z6.A0V = C6XW.A00((C6XW) this.A00.A00.get()).A05(fbUserSession, C5U1.A09);
            c8z6.A0Q = message.A1u;
            c8z6.A0G = message.A1Q;
            ImmutableList immutableList4 = message.A10;
            c8z6.A0J = C0DB.A01(immutableList4) ? null : ((Attachment) immutableList4.get(0)).A0G;
            c8z6.A0K = C0DB.A01(immutableList4) ? null : ((Attachment) immutableList4.get(0)).A0O;
            c8z6.A0I = C0DB.A01(immutableList4) ? null : ((Attachment) immutableList4.get(0)).A0C;
            c8z6.A04 = c8yv.A00();
            EnumEntries enumEntries = EnumC113165Sn.A00;
            Integer num2 = message.A1R;
            C24750yX.A0C(num2);
            c8z6.A09 = (EnumC113165Sn) enumEntries.get(num2.intValue());
            c8z6.A0X = message.A2F;
            c8z6.A08 = message.A0C();
            c8z6.A05 = threadSummary;
            c8z6.A0A = message.A0F();
            c8z6.A0B = participantInfo != null ? participantInfo.A0C : null;
            c8z6.A0N = str6;
            C181488gO c181488gO = new C181488gO(c8z6);
            C131016Ek c131016EkA00 = C8ZA.A00(context2, fbUserSession, c181488gO);
            C8Z6 c8z62 = new C8Z6(c181488gO);
            c8z62.A0C = c131016EkA00;
            C181488gO c181488gO2 = new C181488gO(c8z62);
            if (!c181248fy.A0J) {
                c181488gO2.A06.A01(0);
            }
            C02M.A00(424898133);
            return c181488gO2;
        } catch (Throwable th) {
            C02M.A00(-897101162);
            throw th;
        }
    }
}

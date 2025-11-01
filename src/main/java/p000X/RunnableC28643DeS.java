package p000X;

import android.content.res.Resources;
import com.facebook.litho.LithoView;

/* renamed from: X.DeS */
/* loaded from: classes6.dex */
public final class RunnableC28643DeS implements Runnable {
    public static final String __redex_internal_original_name = "GroupInviteFragment$updateContent$1";
    public final /* synthetic */ B43 A00;

    public RunnableC28643DeS(B43 b43) {
        this.A00 = b43;
    }

    /* JADX WARN: Code restructure failed: missing block: B:282:0x0074, code lost:
    
        r16 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0076, code lost:
    
        r19 = com.google.common.collect.ImmutableList.builder();
        r1 = r0.A07;
        r21 = "orcaParticipantList";
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x007e, code lost:
    
        if (r1 == null) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0080, code lost:
    
        r15 = p000X.C18N.A04(r1);
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0085, code lost:
    
        if (r9 >= r15) goto L454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0087, code lost:
    
        r3 = r0.A1Y().A0i;
        r1 = r0.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x008f, code lost:
    
        if (r1 == null) goto L455;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0091, code lost:
    
        r6 = p000X.C2MF.A01(r3, r1, r9).A05;
        r8 = r6.A0G;
        r3 = r8.f3830id;
        r1 = r0.A0B;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x009d, code lost:
    
        if (r1 != null) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x009f, code lost:
    
        r21 = "loggedInUserID";
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x00a1, code lost:
    
        p000X.C24750yX.A0O(r21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x00aa, code lost:
    
        if (p000X.C24750yX.areEqual(r3, r1) != false) goto L463;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x00ac, code lost:
    
        r10 = p000X.AnonymousClass001.A0x();
        r14 = r6.A0A.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x00b6, code lost:
    
        if (r14 == null) goto L457;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x00b8, code lost:
    
        r13 = r8.f3830id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x00ba, code lost:
    
        if (r13 == null) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x00bc, code lost:
    
        r1 = r0.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x00be, code lost:
    
        if (r1 == null) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x00c0, code lost:
    
        r33 = p000X.AbstractC22357AkI.A0v(r1, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x00c4, code lost:
    
        if (r33 != null) goto L304;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x00c6, code lost:
    
        r33 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x00c8, code lost:
    
        r1 = r0.A07;
        r26 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x00cc, code lost:
    
        if (r1 == null) goto L460;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x00ce, code lost:
    
        r6 = r1.mResultSet.getNullableInteger(r9, 22);
        r1 = r0.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x00d8, code lost:
    
        if (r1 == null) goto L461;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x00da, code lost:
    
        r12 = r1.mResultSet.getNullableLong(r9, 28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x00e2, code lost:
    
        if (r12 != null) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x00e4, code lost:
    
        if (r6 == null) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x00e6, code lost:
    
        r3 = com.facebook.xapp.messaging.capability.vector.Capabilities.A01;
        r1 = new long[2];
        r17 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x00ed, code lost:
    
        if (r6 == null) goto L330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x00ef, code lost:
    
        r6 = r6.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x00f4, code lost:
    
        r1[0] = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x00f7, code lost:
    
        if (r12 == null) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x00f9, code lost:
    
        r17 = r12.longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x00fd, code lost:
    
        r1[1] = r17;
        r26 = r3.A03(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0103, code lost:
    
        r6 = p000X.C2MA.values();
        r3 = r6.length;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0109, code lost:
    
        if (r7 >= r3) goto L465;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x010b, code lost:
    
        r23 = r6[r7];
        r1 = r23.ordinal();
        r11 = r0.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0113, code lost:
    
        if (r11 == null) goto L453;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0115, code lost:
    
        r11 = r11.mResultSet.getNullableInteger(r9, 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x011d, code lost:
    
        if (r11 == null) goto L466;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x0123, code lost:
    
        if (r1 != r11.intValue()) goto L467;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0125, code lost:
    
        r19.add((java.lang.Object) new p000X.C5W0(r23, null, r8, r26, null, null, null, r13, r14, null, r33, null, p000X.AbstractC93764aE.A0e("blockedByViewerStatus", r10, r10), 0, 0, 0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x014f, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0153, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0156, code lost:
    
        r23 = p000X.C2MA.NOT_BLOCKED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0159, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x015c, code lost:
    
        r14 = p000X.C1C4.A01(r19);
        r1 = r0.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0162, code lost:
    
        if (r1 == null) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0164, code lost:
    
        r7 = p000X.C18N.A04(r1);
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0169, code lost:
    
        if (r6 >= r7) goto L470;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x016b, code lost:
    
        r1 = r0.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x016d, code lost:
    
        if (r1 == null) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x017b, code lost:
    
        if (r1.mResultSet.getInteger(r6, 61) != p000X.C2MG.A02.dbValue) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x017d, code lost:
    
        r1 = r0.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x017f, code lost:
    
        if (r1 == null) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0181, code lost:
    
        r6 = r1.mResultSet.getString(r6, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0188, code lost:
    
        r3 = r14.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0190, code lost:
    
        if (r3.hasNext() == false) goto L471;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0192, code lost:
    
        r7 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x019f, code lost:
    
        if (p000X.C24750yX.areEqual(((p000X.C5W0) r7).A06, r6) == false) goto L473;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x01a1, code lost:
    
        r7 = (p000X.C5W0) r7;
        r6 = new p000X.C6FY();
        r6.A05(p000X.C6FS.A1o);
        r6.A01 = r14;
        r1 = r0.A09;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x01b1, code lost:
    
        if (r1 != null) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x01b3, code lost:
    
        r40 = "threadModel";
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x01b7, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x01b9, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x01bc, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x01be, code lost:
    
        r3 = r1.mResultSet.getString(0, 32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x01c7, code lost:
    
        if (r3 != null) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x01c9, code lost:
    
        r9 = p000X.AnonymousClass001.A0t();
        r10 = r14.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x01d5, code lost:
    
        if (r10.hasNext() == false) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x01d7, code lost:
    
        r8 = ((p000X.C5W0) r10.next()).A07;
        p000X.C24750yX.A0C(r8);
        r8 = p000X.AbstractC93744aC.A0x(r8, "\\s", 0).get(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x01f3, code lost:
    
        if (((java.lang.String) r8).length() <= 0) goto L478;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x01f5, code lost:
    
        if (r8 == null) goto L479;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x01f7, code lost:
    
        r9.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x01fb, code lost:
    
        r3 = ((p000X.C53762aQ) p000X.AbstractC272018e.A05(65553)).A01(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0208, code lost:
    
        p000X.C24750yX.A0G(r3, 0);
        r6.A06 = r3;
        r3 = com.google.common.collect.ImmutableList.builder();
        r10 = r0.requireContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0218, code lost:
    
        if (r7 == null) goto L367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x021a, code lost:
    
        r8 = r7.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x021c, code lost:
    
        if (r8 != null) goto L368;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x021e, code lost:
    
        r8 = 2132026132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0225, code lost:
    
        r10 = p000X.AbstractC165627oS.A14(r10, r8, 2132023308);
        r8 = com.facebook.xapp.messaging.map.HeterogeneousMap.CREATOR;
        r3.add((java.lang.Object) new p000X.C6FX(p000X.C35811gf.A02(), r10, null, null, 0));
        r8 = r0.A09;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x023e, code lost:
    
        if (r8 == null) goto L442;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0240, code lost:
    
        r10 = r8.mResultSet.getString(0, 132);
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0248, code lost:
    
        if (r10 != null) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x024a, code lost:
    
        r11 = r0.requireContext();
        r13 = p000X.C18N.A0e(r14);
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x025a, code lost:
    
        if (r13.hasNext() == false) goto L481;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x025c, code lost:
    
        r9 = ((p000X.C5W0) r13.next()).A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0264, code lost:
    
        if (r9 == null) goto L485;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x026c, code lost:
    
        if (r9.A00(64) != true) goto L486;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x026e, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0271, code lost:
    
        r10 = p000X.AbstractC165627oS.A14(r11, java.lang.Integer.valueOf(r12), 2132023350);
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0279, code lost:
    
        r3.add((java.lang.Object) new p000X.C6FX(p000X.C35811gf.A02(), r10, null, null, 1));
        r8 = r0.A09;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x028a, code lost:
    
        if (r8 == null) goto L442;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x028c, code lost:
    
        r10 = r8.mResultSet.getString(0, 133);
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0294, code lost:
    
        if (r10 != null) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0296, code lost:
    
        r10 = p000X.C18N.A0t(r0.requireContext(), 2132023307);
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x02a1, code lost:
    
        r6.A07 = p000X.AbstractC22358AkJ.A0r(r3, new p000X.C6FX(p000X.C35811gf.A02(), r10, null, null, 1));
        r6.A03("group_invite_fragment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x02b5, code lost:
    
        if (r7 != null) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x02b7, code lost:
    
        r7 = (p000X.C5W0) r14.get(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x02bd, code lost:
    
        p000X.C24750yX.A0F(r7);
        r6.A02(r7);
        r7 = new p000X.C6Fb(r6);
        r3 = p000X.C26D.A01(r5, null, 0);
        r6 = r0.A0A;
        r40 = "colorScheme";
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x02d0, code lost:
    
        if (r6 == null) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x02d2, code lost:
    
        p000X.AbstractC22353AkE.A1G(r3, r6);
        r3.A2E(true);
        r8 = p000X.C93914aV.A05(r5);
        r6 = r0.A0A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x02de, code lost:
    
        if (r6 == null) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x02e0, code lost:
    
        r8.A2T(r6);
        r8.A2P();
        p000X.C28260DSg.A01(r8, r0, 64);
        r3.A2O(r8);
        r19 = p000X.C22827AsL.A05(r5);
        r11 = new p000X.C1F6();
        r6 = r0.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x02f9, code lost:
    
        if (r6 == null) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x02fb, code lost:
    
        r10 = p000X.C18N.A04(r6);
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0300, code lost:
    
        if (r9 >= r10) goto L489;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0302, code lost:
    
        r8 = p000X.AbstractC22352AkD.A0g();
        r6 = r0.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0308, code lost:
    
        if (r6 == null) goto L490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x030a, code lost:
    
        r8.A04(p000X.AbstractC93734aB.A16(r6, r9, 0));
        r6 = r0.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x0313, code lost:
    
        if (r6 == null) goto L488;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0315, code lost:
    
        r8.A0v = p000X.AbstractC22357AkI.A0p(r6, r9);
        r11.A08(new com.facebook.user.model.User(r8));
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0326, code lost:
    
        r6 = r11.build();
        p000X.C24750yX.A0C(r6);
        r11 = r6.asList();
        r18 = p000X.AbstractC22356AkH.A0y(r11);
        r10 = r11.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x033a, code lost:
    
        if (r9 >= r10) goto L492;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x033c, code lost:
    
        r8 = ((com.facebook.user.model.User) r11.get(r9)).A17;
        r6 = r0.A0B;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x0346, code lost:
    
        if (r6 != null) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x0348, code lost:
    
        r40 = "loggedInUserID";
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0350, code lost:
    
        if (p000X.C24750yX.areEqual(r8, r6) != false) goto L496;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x0352, code lost:
    
        r6 = p000X.C28565Dct.A0B;
        r8 = (com.facebook.user.model.User) r11.get(r9);
        r13 = java.lang.Integer.valueOf(r9).intValue();
        r6 = r0.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0364, code lost:
    
        if (r6 == null) goto L494;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x036e, code lost:
    
        if (r6.mResultSet.getInteger(r13, 61) != 0) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0370, code lost:
    
        r6 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x0371, code lost:
    
        r18.add(new p000X.C28565Dct(r0.A1Y().A0i, p000X.AbstractC33156Fkt.A00(r6), r8, null, null, null, null, 0, false, false, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x039b, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x039e, code lost:
    
        r6 = r0.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x03a0, code lost:
    
        if (r6 == null) goto L491;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x03a2, code lost:
    
        r6 = r6.mResultSet.getInteger(r13, 61);
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x03ad, code lost:
    
        r9 = (p000X.DB5) p000X.AbstractC165617oR.A0l(r0, 82988);
        r24 = r0.A1X();
        r22 = p000X.C41681s6.A00(r5);
        r8 = 0;
        r17 = r9.A08(r22, null, r24, null, new p000X.C28130DNf(), null, r0.A1Y().A0c, null, ((p000X.C134896Ul) p000X.AbstractC165617oR.A0l(r0, 67068)).A0L, null, null, null, p000X.AnonymousClass001.A0w(), r18, false, false, false, true);
        r11 = p000X.C26D.A01(r5, null, 0);
        r10 = new p000X.C85D(r5, new p000X.C85C());
        r6 = r0.A1X();
        r12 = r10.A01;
        r12.A05 = r6;
        r9 = r10.A02;
        r9.set(3);
        r12.A0F = p000X.AbstractC165637oT.A0q(com.facebook.xapp.messaging.capability.vector.Capabilities.A02, p000X.C6ER.A05, r7);
        r9.set(6);
        r12.A0E = r7;
        r9.set(5);
        r6 = r0.A0A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x042d, code lost:
    
        if (r6 == null) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x042f, code lost:
    
        r12.A09 = r6;
        r9.set(0);
        r12.A0H = r14;
        r9.set(8);
        r12.A0G = (p000X.InterfaceC22080AfG) p000X.AbstractC272018e.A05(67608);
        r9.set(9);
        r12.A0A = p000X.EnumC51172Oe.A0T;
        r9.set(10);
        r12.A0L = true;
        r9.set(4);
        r12.A0J = r0.A1Y().A0i.A15();
        r9.set(1);
        r12.A06 = r0.A1Y().A0i;
        r9.set(7);
        r12.A0C = p000X.C96P.A00;
        r9.set(2);
        r11.A2O(r10);
        r12 = p000X.C113415Tr.A05(r5);
        r12.A01.A08 = true;
        r9 = r0.A0A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x048a, code lost:
    
        if (r9 == null) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x048c, code lost:
    
        r12.A2R(r9);
        r12.A2S(r22.getResources().getString(2132023373, p000X.AnonymousClass001.A1Z(r17.size())));
        r11.A2O(r12);
        r14 = r17.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x04ac, code lost:
    
        if (r8 >= r14) goto L498;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x04ae, code lost:
    
        r9 = (p000X.InterfaceC163557ke) r17.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x04b8, code lost:
    
        if ((r9 instanceof p000X.AnonymousClass575) == false) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x04ba, code lost:
    
        r9 = ((p000X.AnonymousClass575) r9).A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x04c0, code lost:
    
        if (r0.A05 != null) goto L432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x04c2, code lost:
    
        r40 = "clickListItemDecorationLayoutCreator";
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x04c6, code lost:
    
        r13 = r0.A1X();
        r12 = p000X.AbstractC22359AkK.A0R(r5, r9);
        r10 = new p000X.C35578Guf(r8, 2, r0, r18);
        r9 = r0.A0A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x04d7, code lost:
    
        if (r9 == null) goto L497;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x04d9, code lost:
    
        r11.A2P(p000X.C5E0.A00(r13, r12, p000X.C5Z0.A01(r10, r9)));
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x04e7, code lost:
    
        r19.A2R(r11.A00);
        r19.A0K();
        r3.A2O(r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x04f4, code lost:
    
        if (r16 == null) goto L440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x04f6, code lost:
    
        r8 = new p000X.C25327Bup();
        r2 = new p000X.BY5(r8, r5, 0, 0);
        r2.A03 = new java.lang.String[]{"bottomButtonText", "clickListener", "colorScheme", "description", "fbUserSession", "title", "topButtonText"};
        r12 = p000X.AbstractC93734aB.A1D(7);
        r2.A02 = r12;
        r2.A01 = r8;
        r2.A00 = r5;
        r12.clear();
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r5 = r0.A1X();
        r12 = r2.A01;
        r12.A00 = r5;
        r8 = r2.A02;
        r8.set(4);
        r2.A0L();
        r5 = r0.A0A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0536, code lost:
    
        if (r5 == null) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x0538, code lost:
    
        r12.A02 = r5;
        r8.set(2);
        r7 = r16.A0B;
        p000X.C24750yX.A0K(r7, "null cannot be cast to non-null type kotlin.String");
        r2.A01.A04 = (java.lang.String) r7;
        r2.A02.set(3);
        r5 = r16.A01();
        p000X.C24750yX.A0K(r5, "null cannot be cast to non-null type kotlin.String");
        r7 = r2.A01;
        r7.A05 = (java.lang.String) r5;
        r6 = r2.A02;
        r6.set(5);
        r7.A06 = r16.A0I;
        r6.set(6);
        r7.A03 = r16.A0K;
        r6.set(0);
        r7.A01 = r0.A0G;
        r6.set(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x057c, code lost:
    
        r3.A2O(r2);
        r1.A10(r3.A00);
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0586, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x0587, code lost:
    
        p000X.C24750yX.A0O("threadModel");
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x0595, code lost:
    
        throw p000X.AnonymousClass001.A0L("Required value was null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x059a, code lost:
    
        throw p000X.AnonymousClass001.A0L("Required value was null.");
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Resources.NotFoundException {
        String str;
        CharSequence charSequenceA01;
        B43 b43 = this.A00;
        LithoView lithoView = b43.A03;
        if (lithoView == null) {
            C24750yX.A0O("lithoView");
        } else {
            C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
            C112345Ob c112345Ob = b43.A07;
            BY5 by5 = null;
            if (c112345Ob == null) {
                str = "orcaParticipantList";
            } else {
                if (C18N.A04(c112345Ob) < 1) {
                    throw AnonymousClass001.A0P("Error: Msys Database query returned no group participants!");
                }
                C112365Od c112365Od = b43.A08;
                if (c112365Od != null) {
                    int iA04 = C18N.A04(c112365Od);
                    int i = 0;
                    while (true) {
                        if (i >= iA04) {
                            break;
                        }
                        C112365Od c112365Od2 = b43.A08;
                        if (c112365Od2 == null) {
                            break;
                        }
                        if (c112365Od2.mResultSet.getInteger(i, 1) != 10) {
                            i++;
                        } else if (i >= 0) {
                            C209029wc c209029wc = (C209029wc) AbstractC29061Hl.A06(b43.A1X(), 67022);
                            C112365Od c112365Od3 = b43.A08;
                            if (c112365Od3 != null) {
                                C142566lf c142566lfA01 = c209029wc.A01(c112365Od3, i);
                                CharSequence charSequence = c142566lfA01.A0B;
                                if (charSequence == null || charSequence.length() == 0 || (charSequenceA01 = c142566lfA01.A01()) == null || charSequenceA01.length() == 0) {
                                    break;
                                }
                            }
                        }
                    }
                    C24750yX.A0O("orcaThreadBannerList");
                } else {
                    C24750yX.A0O("orcaThreadBannerList");
                }
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }
}

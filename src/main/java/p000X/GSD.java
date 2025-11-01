package p000X;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GSD {
    public static final String A08 = AbstractC10760Rg.A0Z(GSD.class.getCanonicalName(), ".EXTRA_URI_HANDLE_TIME");
    public final C273418w A07 = C273518x.A00(101306);
    public final C273418w A06 = AbstractC22354AkF.A09();
    public final C273418w A04 = AbstractC93734aB.A0X();
    public final C273418w A05 = AbstractC165607oQ.A0P();
    public final C0M4 A00 = AbstractC93734aB.A0b();
    public final C273418w A03 = C273318u.A00(101180);
    public final C273418w A02 = C273518x.A00(66029);
    public final C273418w A01 = C273518x.A00(101181);

    /* JADX WARN: Code restructure failed: missing block: B:75:0x00a5, code lost:
    
        if (r1.equals(r0) != false) goto L77;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:46:0x0021. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:49:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C10E A00(Intent intent, GSD gsd) {
        C10E c10eA00;
        C0M4 c0m4;
        String str;
        String str2;
        C06I c06i = (C06I) C273418w.A0D(gsd.A06);
        if (C18N.A1X(C1CO.A03(), 72339236521836996L)) {
            String scheme = intent.getScheme();
            if (scheme != null) {
                switch (scheme.hashCode()) {
                    case -1415319742:
                        str2 = "fb-messenger";
                        if (scheme.equals(str2)) {
                            c0m4 = c06i.A04;
                            c10eA00 = (C10E) c0m4.get();
                            break;
                        }
                        if (intent.getScheme() != null || (!C24750yX.areEqual(intent.getScheme(), "tel") && !C24750yX.areEqual(intent.getScheme(), "mailto") && !C24750yX.areEqual(intent.getScheme(), "market"))) {
                            InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("intent_launched_from_not_internal_activity", 25964820);
                            Uri data = intent.getData();
                            interfaceC09250JqACl.A8c(ConstantsKt.DEVICE_ID_HOST, data == null ? data.getHost() : null);
                            interfaceC09250JqACl.A8c("scheme", intent.getScheme());
                            interfaceC09250JqACl.report();
                        }
                        c0m4 = c06i.A01;
                        c10eA00 = (C10E) c0m4.get();
                        break;
                    case -1282851548:
                        str2 = "fb-ama";
                        if (scheme.equals(str2)) {
                        }
                        if (intent.getScheme() != null) {
                            InterfaceC09250Jq interfaceC09250JqACl2 = C18P.A0X().ACl("intent_launched_from_not_internal_activity", 25964820);
                            Uri data2 = intent.getData();
                            interfaceC09250JqACl2.A8c(ConstantsKt.DEVICE_ID_HOST, data2 == null ? data2.getHost() : null);
                            interfaceC09250JqACl2.A8c("scheme", intent.getScheme());
                            interfaceC09250JqACl2.report();
                            c0m4 = c06i.A01;
                            c10eA00 = (C10E) c0m4.get();
                            break;
                        }
                        break;
                    case -1282850686:
                        str2 = "fb-biz";
                        if (scheme.equals(str2)) {
                        }
                        if (intent.getScheme() != null) {
                        }
                        break;
                    case 3260:
                        str2 = "fb";
                        if (scheme.equals(str2)) {
                        }
                        if (intent.getScheme() != null) {
                        }
                        break;
                    case 3213448:
                        str = "http";
                        break;
                    case 28903346:
                        str2 = "instagram";
                        if (scheme.equals(str2)) {
                        }
                        if (intent.getScheme() != null) {
                        }
                        break;
                    case 99617003:
                        str = "https";
                        break;
                    default:
                        if (intent.getScheme() != null) {
                        }
                        break;
                }
            } else {
                c0m4 = c06i.A01;
                c10eA00 = (C10E) c0m4.get();
            }
        } else {
            c10eA00 = c06i.A00();
        }
        C24750yX.A0C(c10eA00);
        return c10eA00;
    }

    public static final void A01(Context context, Intent intent, String str) {
        C02M.A05("FbUriIntentHandler.notifyUriIntentListeners", -1844363633);
        try {
            Set setA08 = C273318u.A08(context, 394);
            Set setA02 = C272118f.A02(358);
            C24750yX.A0C(setA02);
            Set setA022 = C28231Dh.A02(context, 395);
            C24750yX.A0C(setA022);
            Iterator<T> it = C28961Hb.A00(setA08, setA02, setA022).iterator();
            while (it.hasNext()) {
                ((C56092ew) it.next()).A03(intent, str);
            }
            C02M.A00(-1393759827);
        } catch (Throwable th) {
            C02M.A00(-1957040851);
            throw th;
        }
    }

    private final boolean A02(Context context, Bundle bundle, String str) {
        C02M.A05("FbUriIntentHandler.handleUri", 588858303);
        try {
            boolean zA04 = A04(context, bundle, str, null, false);
            C02M.A00(235924627);
            return zA04;
        } catch (Throwable th) {
            C02M.A00(-579661457);
            throw th;
        }
    }

    public final void A03(Context context, Bundle bundle, String str) {
        C24750yX.A0I(context, str);
        A02(context, bundle, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:354:0x0290, code lost:
    
        r0 = r9.getQueryParameter("target_url");
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x0296, code lost:
    
        if (r0 == null) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0298, code lost:
    
        r14 = android.net.Uri.parse(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x02a2, code lost:
    
        if (r14.getQueryParameter("sm_sig_id") != null) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x02a4, code lost:
    
        r1 = r12.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x02a8, code lost:
    
        if ((r1 instanceof java.util.Collection) == false) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x02ae, code lost:
    
        if (r1.isEmpty() == false) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x02b1, code lost:
    
        r12 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x02b9, code lost:
    
        if (r12.hasNext() == false) goto L497;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x02bb, code lost:
    
        r1 = p000X.AnonymousClass001.A0h(r12);
        r0 = r14.getHost();
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x02c3, code lost:
    
        if (r0 == null) goto L501;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x02c9, code lost:
    
        if (p000X.AbstractC18130li.A0V(r0, r1, false) != r3) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x02cb, code lost:
    
        r12 = (p000X.GRO) r11.get();
        r0 = r9.getQueryParameter("target_url");
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x02d5, code lost:
    
        if (r0 == null) goto L422;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x02d7, code lost:
    
        r11 = android.net.Uri.parse(r0);
        p000X.C24750yX.A0G(r11, 0);
        p000X.GRO.A00(r11, r12, p000X.FOM.A02, null, null);
        r15 = r11.getHost();
        r14 = p000X.C0RG.A00(16);
        r8 = r14.length;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x02ef, code lost:
    
        if (r1 >= r8) goto L504;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x02f1, code lost:
    
        r16 = r14[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x02f7, code lost:
    
        switch(r16.intValue()) {
            case 1: goto L378;
            case 2: goto L379;
            case 3: goto L380;
            case 4: goto L381;
            case 5: goto L382;
            case 6: goto L383;
            case 7: goto L384;
            case 8: goto L385;
            case 9: goto L386;
            case 10: goto L387;
            case 11: goto L388;
            case 12: goto L389;
            case 13: goto L390;
            case 14: goto L391;
            case 15: goto L392;
            default: goto L376;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x02fa, code lost:
    
        r0 = "s.shopee.sg";
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0301, code lost:
    
        r0 = "shopee.sg";
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0304, code lost:
    
        r0 = "s.shopee.com.my";
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0307, code lost:
    
        r0 = "shopee.com.my";
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x030a, code lost:
    
        r0 = "s.shopee.co.th";
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x030d, code lost:
    
        r0 = "shopee.co.th";
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0310, code lost:
    
        r0 = "s.shopee.tw";
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0313, code lost:
    
        r0 = "shopee.tw";
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0316, code lost:
    
        r0 = "s.shopee.co.id";
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0319, code lost:
    
        r0 = "shopee.co.id";
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x031c, code lost:
    
        r0 = "s.shopee.vn";
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x031f, code lost:
    
        r0 = "shopee.vn";
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0322, code lost:
    
        r0 = "s.shopee.ph";
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0325, code lost:
    
        r0 = "shopee.ph";
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0328, code lost:
    
        r0 = "s.shopee.com.br";
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x032b, code lost:
    
        r0 = "shopee.com.br";
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x032e, code lost:
    
        if (r0.equals(r15) == false) goto L395;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0331, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0334, code lost:
    
        p000X.AbstractC93764aE.A0h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x033b, code lost:
    
        switch(r16.intValue()) {
            case 0: goto L407;
            case 1: goto L407;
            case 2: goto L406;
            case 3: goto L406;
            case 4: goto L405;
            case 5: goto L405;
            case 6: goto L404;
            case 7: goto L404;
            case 8: goto L403;
            case 9: goto L403;
            case 10: goto L402;
            case 11: goto L402;
            case 12: goto L401;
            case 13: goto L401;
            case 14: goto L400;
            case 15: goto L400;
            default: goto L398;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0342, code lost:
    
        throw p000X.C18N.A16();
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x0343, code lost:
    
        r8 = p000X.C1CO.A08();
        r0 = 36889057493780294L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x034d, code lost:
    
        r8 = p000X.C1CO.A08();
        r0 = 36889057493976905L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0357, code lost:
    
        r8 = p000X.C1CO.A08();
        r0 = 36889057494042442L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x0361, code lost:
    
        r8 = p000X.C1CO.A08();
        r0 = 36889057494107979L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x036b, code lost:
    
        r8 = p000X.C1CO.A08();
        r0 = 36889057494173516L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x0375, code lost:
    
        r8 = p000X.C1CO.A08();
        r0 = 36889057493911368L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x037f, code lost:
    
        r8 = p000X.C1CO.A08();
        r0 = 36889057493714757L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x0389, code lost:
    
        r8 = p000X.C1CO.A08();
        r0 = 36889057493845831L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0392, code lost:
    
        r17 = p000X.C18N.A0v(r8, r0);
        p000X.C24750yX.A0F(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x039d, code lost:
    
        if (r17.length() == 0) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x039f, code lost:
    
        r8 = r11.buildUpon();
        r8.appendQueryParameter("cts", java.lang.String.valueOf(p000X.AnonymousClass001.A06()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x03b0, code lost:
    
        r16 = p000X.C24750yX.A03(r8.build());
        r14 = javax.crypto.Cipher.getInstance(p000X.AbstractC44809L6o.A00(33));
        r15 = new javax.crypto.spec.SecretKeySpec(p000X.GRO.A02(r17), "AES");
        r1 = new byte[12];
        new java.security.SecureRandom().nextBytes(r1);
        r14.init(r3 ? 1 : 0, r15, new javax.crypto.spec.IvParameterSpec(r1));
        r0 = r14.doFinal(p000X.AbstractC93744aC.A1Z(r16, p000X.AnonymousClass062.A05));
        p000X.C24750yX.A0F(r0);
        r3 = android.util.Base64.encodeToString(p000X.C14O.A0R(r1, r0), 11);
        p000X.C24750yX.A0C(r3);
        p000X.GRO.A00(r11, r12, p000X.FOM.A03, r3, p000X.GRO.A02(r17));
        r8.appendQueryParameter("sm_sig_id", r3);
        r11 = p000X.ECG.A06(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x040e, code lost:
    
        p000X.GRO.A00(r11, r12, p000X.FOM.A01, null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0414, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x0415, code lost:
    
        p000X.C18960nH.A0H("AffiliateMarketingUtils", "Failed to sign URL", r3);
        p000X.GRO.A00(r11, r12, p000X.FOM.A01, null, p000X.GRO.A02(r17));
     */
    /* JADX WARN: Removed duplicated region for block: B:297:0x011d A[Catch: all -> 0x0596, TryCatch #1 {all -> 0x0596, blocks: (B:267:0x005f, B:269:0x006a, B:270:0x006f, B:272:0x0076, B:274:0x007e, B:277:0x0093, B:279:0x00a7, B:297:0x011d, B:299:0x0138, B:301:0x014a, B:303:0x015f, B:305:0x0177, B:308:0x01ae, B:309:0x01c1, B:311:0x01c7, B:313:0x01d7, B:315:0x01df, B:317:0x01ea, B:319:0x01f2, B:321:0x01f8, B:323:0x0202, B:326:0x020d, B:328:0x0213, B:330:0x0219, B:332:0x0225, B:333:0x022d, B:335:0x0233, B:338:0x025e, B:340:0x0264, B:347:0x0276, B:348:0x027a, B:350:0x0280, B:352:0x028a, B:354:0x0290, B:356:0x0298, B:358:0x02a4, B:360:0x02aa, B:363:0x02b1, B:364:0x02b5, B:366:0x02bb, B:368:0x02c5, B:370:0x02cb, B:372:0x02d7, B:374:0x02f1, B:375:0x02f7, B:377:0x02fc, B:396:0x0334, B:397:0x033b, B:398:0x033e, B:399:0x0342, B:400:0x0343, B:408:0x0392, B:410:0x039f, B:411:0x03b0, B:415:0x0425, B:416:0x0437, B:418:0x043d, B:420:0x0447, B:421:0x044f, B:414:0x0415, B:401:0x034d, B:402:0x0357, B:403:0x0361, B:404:0x036b, B:405:0x0375, B:406:0x037f, B:407:0x0389, B:395:0x0331, B:412:0x040e, B:422:0x045a, B:342:0x026a, B:344:0x0270, B:452:0x04ff, B:455:0x0506, B:456:0x050b, B:424:0x0463, B:427:0x0471, B:429:0x047d, B:432:0x048c, B:434:0x049e, B:437:0x04ae, B:439:0x04ba, B:440:0x04c8, B:443:0x04d8, B:445:0x04e4, B:447:0x04ec, B:457:0x0523, B:459:0x0529, B:461:0x0535, B:462:0x053a, B:464:0x0540, B:466:0x0546, B:468:0x055e, B:472:0x0575, B:473:0x0579, B:474:0x0581, B:281:0x00af, B:283:0x00dd, B:287:0x00ef, B:290:0x00f7, B:291:0x00fe, B:293:0x010e, B:294:0x0112), top: B:488:0x005f, outer: #0, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x020d A[Catch: all -> 0x0596, TryCatch #1 {all -> 0x0596, blocks: (B:267:0x005f, B:269:0x006a, B:270:0x006f, B:272:0x0076, B:274:0x007e, B:277:0x0093, B:279:0x00a7, B:297:0x011d, B:299:0x0138, B:301:0x014a, B:303:0x015f, B:305:0x0177, B:308:0x01ae, B:309:0x01c1, B:311:0x01c7, B:313:0x01d7, B:315:0x01df, B:317:0x01ea, B:319:0x01f2, B:321:0x01f8, B:323:0x0202, B:326:0x020d, B:328:0x0213, B:330:0x0219, B:332:0x0225, B:333:0x022d, B:335:0x0233, B:338:0x025e, B:340:0x0264, B:347:0x0276, B:348:0x027a, B:350:0x0280, B:352:0x028a, B:354:0x0290, B:356:0x0298, B:358:0x02a4, B:360:0x02aa, B:363:0x02b1, B:364:0x02b5, B:366:0x02bb, B:368:0x02c5, B:370:0x02cb, B:372:0x02d7, B:374:0x02f1, B:375:0x02f7, B:377:0x02fc, B:396:0x0334, B:397:0x033b, B:398:0x033e, B:399:0x0342, B:400:0x0343, B:408:0x0392, B:410:0x039f, B:411:0x03b0, B:415:0x0425, B:416:0x0437, B:418:0x043d, B:420:0x0447, B:421:0x044f, B:414:0x0415, B:401:0x034d, B:402:0x0357, B:403:0x0361, B:404:0x036b, B:405:0x0375, B:406:0x037f, B:407:0x0389, B:395:0x0331, B:412:0x040e, B:422:0x045a, B:342:0x026a, B:344:0x0270, B:452:0x04ff, B:455:0x0506, B:456:0x050b, B:424:0x0463, B:427:0x0471, B:429:0x047d, B:432:0x048c, B:434:0x049e, B:437:0x04ae, B:439:0x04ba, B:440:0x04c8, B:443:0x04d8, B:445:0x04e4, B:447:0x04ec, B:457:0x0523, B:459:0x0529, B:461:0x0535, B:462:0x053a, B:464:0x0540, B:466:0x0546, B:468:0x055e, B:472:0x0575, B:473:0x0579, B:474:0x0581, B:281:0x00af, B:283:0x00dd, B:287:0x00ef, B:290:0x00f7, B:291:0x00fe, B:293:0x010e, B:294:0x0112), top: B:488:0x005f, outer: #0, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0270 A[Catch: all -> 0x0596, TryCatch #1 {all -> 0x0596, blocks: (B:267:0x005f, B:269:0x006a, B:270:0x006f, B:272:0x0076, B:274:0x007e, B:277:0x0093, B:279:0x00a7, B:297:0x011d, B:299:0x0138, B:301:0x014a, B:303:0x015f, B:305:0x0177, B:308:0x01ae, B:309:0x01c1, B:311:0x01c7, B:313:0x01d7, B:315:0x01df, B:317:0x01ea, B:319:0x01f2, B:321:0x01f8, B:323:0x0202, B:326:0x020d, B:328:0x0213, B:330:0x0219, B:332:0x0225, B:333:0x022d, B:335:0x0233, B:338:0x025e, B:340:0x0264, B:347:0x0276, B:348:0x027a, B:350:0x0280, B:352:0x028a, B:354:0x0290, B:356:0x0298, B:358:0x02a4, B:360:0x02aa, B:363:0x02b1, B:364:0x02b5, B:366:0x02bb, B:368:0x02c5, B:370:0x02cb, B:372:0x02d7, B:374:0x02f1, B:375:0x02f7, B:377:0x02fc, B:396:0x0334, B:397:0x033b, B:398:0x033e, B:399:0x0342, B:400:0x0343, B:408:0x0392, B:410:0x039f, B:411:0x03b0, B:415:0x0425, B:416:0x0437, B:418:0x043d, B:420:0x0447, B:421:0x044f, B:414:0x0415, B:401:0x034d, B:402:0x0357, B:403:0x0361, B:404:0x036b, B:405:0x0375, B:406:0x037f, B:407:0x0389, B:395:0x0331, B:412:0x040e, B:422:0x045a, B:342:0x026a, B:344:0x0270, B:452:0x04ff, B:455:0x0506, B:456:0x050b, B:424:0x0463, B:427:0x0471, B:429:0x047d, B:432:0x048c, B:434:0x049e, B:437:0x04ae, B:439:0x04ba, B:440:0x04c8, B:443:0x04d8, B:445:0x04e4, B:447:0x04ec, B:457:0x0523, B:459:0x0529, B:461:0x0535, B:462:0x053a, B:464:0x0540, B:466:0x0546, B:468:0x055e, B:472:0x0575, B:473:0x0579, B:474:0x0581, B:281:0x00af, B:283:0x00dd, B:287:0x00ef, B:290:0x00f7, B:291:0x00fe, B:293:0x010e, B:294:0x0112), top: B:488:0x005f, outer: #0, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0506 A[Catch: all -> 0x0596, TryCatch #1 {all -> 0x0596, blocks: (B:267:0x005f, B:269:0x006a, B:270:0x006f, B:272:0x0076, B:274:0x007e, B:277:0x0093, B:279:0x00a7, B:297:0x011d, B:299:0x0138, B:301:0x014a, B:303:0x015f, B:305:0x0177, B:308:0x01ae, B:309:0x01c1, B:311:0x01c7, B:313:0x01d7, B:315:0x01df, B:317:0x01ea, B:319:0x01f2, B:321:0x01f8, B:323:0x0202, B:326:0x020d, B:328:0x0213, B:330:0x0219, B:332:0x0225, B:333:0x022d, B:335:0x0233, B:338:0x025e, B:340:0x0264, B:347:0x0276, B:348:0x027a, B:350:0x0280, B:352:0x028a, B:354:0x0290, B:356:0x0298, B:358:0x02a4, B:360:0x02aa, B:363:0x02b1, B:364:0x02b5, B:366:0x02bb, B:368:0x02c5, B:370:0x02cb, B:372:0x02d7, B:374:0x02f1, B:375:0x02f7, B:377:0x02fc, B:396:0x0334, B:397:0x033b, B:398:0x033e, B:399:0x0342, B:400:0x0343, B:408:0x0392, B:410:0x039f, B:411:0x03b0, B:415:0x0425, B:416:0x0437, B:418:0x043d, B:420:0x0447, B:421:0x044f, B:414:0x0415, B:401:0x034d, B:402:0x0357, B:403:0x0361, B:404:0x036b, B:405:0x0375, B:406:0x037f, B:407:0x0389, B:395:0x0331, B:412:0x040e, B:422:0x045a, B:342:0x026a, B:344:0x0270, B:452:0x04ff, B:455:0x0506, B:456:0x050b, B:424:0x0463, B:427:0x0471, B:429:0x047d, B:432:0x048c, B:434:0x049e, B:437:0x04ae, B:439:0x04ba, B:440:0x04c8, B:443:0x04d8, B:445:0x04e4, B:447:0x04ec, B:457:0x0523, B:459:0x0529, B:461:0x0535, B:462:0x053a, B:464:0x0540, B:466:0x0546, B:468:0x055e, B:472:0x0575, B:473:0x0579, B:474:0x0581, B:281:0x00af, B:283:0x00dd, B:287:0x00ef, B:290:0x00f7, B:291:0x00fe, B:293:0x010e, B:294:0x0112), top: B:488:0x005f, outer: #0, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:456:0x050b A[Catch: all -> 0x0596, TryCatch #1 {all -> 0x0596, blocks: (B:267:0x005f, B:269:0x006a, B:270:0x006f, B:272:0x0076, B:274:0x007e, B:277:0x0093, B:279:0x00a7, B:297:0x011d, B:299:0x0138, B:301:0x014a, B:303:0x015f, B:305:0x0177, B:308:0x01ae, B:309:0x01c1, B:311:0x01c7, B:313:0x01d7, B:315:0x01df, B:317:0x01ea, B:319:0x01f2, B:321:0x01f8, B:323:0x0202, B:326:0x020d, B:328:0x0213, B:330:0x0219, B:332:0x0225, B:333:0x022d, B:335:0x0233, B:338:0x025e, B:340:0x0264, B:347:0x0276, B:348:0x027a, B:350:0x0280, B:352:0x028a, B:354:0x0290, B:356:0x0298, B:358:0x02a4, B:360:0x02aa, B:363:0x02b1, B:364:0x02b5, B:366:0x02bb, B:368:0x02c5, B:370:0x02cb, B:372:0x02d7, B:374:0x02f1, B:375:0x02f7, B:377:0x02fc, B:396:0x0334, B:397:0x033b, B:398:0x033e, B:399:0x0342, B:400:0x0343, B:408:0x0392, B:410:0x039f, B:411:0x03b0, B:415:0x0425, B:416:0x0437, B:418:0x043d, B:420:0x0447, B:421:0x044f, B:414:0x0415, B:401:0x034d, B:402:0x0357, B:403:0x0361, B:404:0x036b, B:405:0x0375, B:406:0x037f, B:407:0x0389, B:395:0x0331, B:412:0x040e, B:422:0x045a, B:342:0x026a, B:344:0x0270, B:452:0x04ff, B:455:0x0506, B:456:0x050b, B:424:0x0463, B:427:0x0471, B:429:0x047d, B:432:0x048c, B:434:0x049e, B:437:0x04ae, B:439:0x04ba, B:440:0x04c8, B:443:0x04d8, B:445:0x04e4, B:447:0x04ec, B:457:0x0523, B:459:0x0529, B:461:0x0535, B:462:0x053a, B:464:0x0540, B:466:0x0546, B:468:0x055e, B:472:0x0575, B:473:0x0579, B:474:0x0581, B:281:0x00af, B:283:0x00dd, B:287:0x00ef, B:290:0x00f7, B:291:0x00fe, B:293:0x010e, B:294:0x0112), top: B:488:0x005f, outer: #0, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0523 A[Catch: all -> 0x0596, TryCatch #1 {all -> 0x0596, blocks: (B:267:0x005f, B:269:0x006a, B:270:0x006f, B:272:0x0076, B:274:0x007e, B:277:0x0093, B:279:0x00a7, B:297:0x011d, B:299:0x0138, B:301:0x014a, B:303:0x015f, B:305:0x0177, B:308:0x01ae, B:309:0x01c1, B:311:0x01c7, B:313:0x01d7, B:315:0x01df, B:317:0x01ea, B:319:0x01f2, B:321:0x01f8, B:323:0x0202, B:326:0x020d, B:328:0x0213, B:330:0x0219, B:332:0x0225, B:333:0x022d, B:335:0x0233, B:338:0x025e, B:340:0x0264, B:347:0x0276, B:348:0x027a, B:350:0x0280, B:352:0x028a, B:354:0x0290, B:356:0x0298, B:358:0x02a4, B:360:0x02aa, B:363:0x02b1, B:364:0x02b5, B:366:0x02bb, B:368:0x02c5, B:370:0x02cb, B:372:0x02d7, B:374:0x02f1, B:375:0x02f7, B:377:0x02fc, B:396:0x0334, B:397:0x033b, B:398:0x033e, B:399:0x0342, B:400:0x0343, B:408:0x0392, B:410:0x039f, B:411:0x03b0, B:415:0x0425, B:416:0x0437, B:418:0x043d, B:420:0x0447, B:421:0x044f, B:414:0x0415, B:401:0x034d, B:402:0x0357, B:403:0x0361, B:404:0x036b, B:405:0x0375, B:406:0x037f, B:407:0x0389, B:395:0x0331, B:412:0x040e, B:422:0x045a, B:342:0x026a, B:344:0x0270, B:452:0x04ff, B:455:0x0506, B:456:0x050b, B:424:0x0463, B:427:0x0471, B:429:0x047d, B:432:0x048c, B:434:0x049e, B:437:0x04ae, B:439:0x04ba, B:440:0x04c8, B:443:0x04d8, B:445:0x04e4, B:447:0x04ec, B:457:0x0523, B:459:0x0529, B:461:0x0535, B:462:0x053a, B:464:0x0540, B:466:0x0546, B:468:0x055e, B:472:0x0575, B:473:0x0579, B:474:0x0581, B:281:0x00af, B:283:0x00dd, B:287:0x00ef, B:290:0x00f7, B:291:0x00fe, B:293:0x010e, B:294:0x0112), top: B:488:0x005f, outer: #0, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A04(Context context, Bundle bundle, String str, String str2, boolean z) {
        C0M4 c0m4;
        Intent intentAu1;
        Uri data;
        int i;
        Uri data2;
        int i2;
        Uri uriA06;
        Uri uriA02;
        String queryParameter;
        Intent intentAu2;
        boolean zA0Q = C24750yX.A0Q(0, context, str);
        C02M.A05("FbUriIntentHandler.handleUri", 494632562);
        try {
            long jA01 = C273418w.A01(this.A05);
            AbstractC93754aD.A13(context);
            if (z) {
                c0m4 = this.A07.A00;
                intentAu1 = ((HQV) c0m4.get()).Au0(context, str);
            } else {
                C0M4 c0m42 = this.A02.A00;
                c0m42.get();
                c0m4 = this.A07.A00;
                intentAu1 = ((HQV) c0m4.get()).Au1(context, str);
                c0m42.get();
            }
            if (intentAu1 == null) {
                C02M.A00(-1374087251);
                return false;
            }
            if (bundle != null) {
                intentAu1.putExtras(bundle);
            }
            intentAu1.putExtra(A08, jA01);
            C02M.A05("FbUriIntentHandler.launchIntent", 1171115011);
            try {
                A01(context, intentAu1, str);
                if (AbstractC18130li.A0V(str, "iap/pdp", false)) {
                    intentAu1.addFlags(65536);
                }
                boolean zA0B = true;
                if (str.length() != 0 && C34363GJy.A02.A00(str) && ((C34363GJy) C273418w.A0D(this.A03)).A00(context, intentAu1, str, "call_notification")) {
                    i = 1107102093;
                } else {
                    C0M4 c0m43 = this.A00;
                    C24750yX.A0G(c0m43, 0);
                    if (!C18N.A1X(C18N.A0N(c0m43), 2342157606243672662L) || !C24750yX.A0W("fbrpc://facebook/nativethirdparty", zA0Q ? 1 : 0, str)) {
                        String strBGE = ((MobileConfigUnsafeContext) C18N.A0N(c0m43)).BGE(36881751754212644L, "");
                        int iA00 = C1Vd.A00(AbstractC33500Fqe.A00, C18N.A0N(c0m43), 0);
                        boolean zA1X = C18N.A1X(C18N.A0N(c0m43), 36318801800870491L);
                        if (intentAu1.getData() == null || !GLV.A02(strBGE, intentAu1.getData().toString()) || iA00 != zA0Q || (data = intentAu1.getData()) == null) {
                            HQV hqv = (HQV) c0m4.get();
                            InterfaceC12540aG interfaceC12540aGA03 = C273418w.A03(this.A04);
                            if (C18N.A1X(C18N.A0N(c0m43), 36314597029126733L)) {
                                C24750yX.A0G((InterfaceC90164Io) ECG.A0s(c0m43), 4);
                                if (C24750yX.A0W("fbinternal://oculus_inline_checkout/", zA0Q ? 1 : 0, str)) {
                                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
                                    Object obj = str;
                                    Uri uriA022 = C0C4.A02(new AnonymousClass154(), str);
                                    if (uriA022 != null) {
                                        String queryParameter2 = uriA022.getQueryParameter("mrUplSessionID");
                                        String strA00 = AbstractC44809L6o.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                                        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aGA03, "oc_inline_checkout_client_events");
                                        if (c62112rgA0A.isSampled()) {
                                            boolean zA05 = C0Nt.A05(context.getPackageManager(), "com.oculus.twilight", false);
                                            c62112rgA0A.A7h(new C30589ETq(), "__canonicals");
                                            c62112rgA0A.A7f("key", AbstractC10760Rg.A0Z("fb.ad.click.", strA00));
                                            c62112rgA0A.A5N("is_horizon_app_installed", Boolean.valueOf(zA05));
                                            Object obj2 = C0CW.A01.A00(intentAu1.getDataString()).A00;
                                            if (obj2 != null) {
                                                obj = obj2;
                                            }
                                            c62112rgA0A.A7f("click_url", (String) obj);
                                            c62112rgA0A.A7f(AbstractC44809L6o.A00(567), queryParameter2);
                                            c62112rgA0A.Beo();
                                        }
                                    }
                                }
                                if (intentAu1.getData() == null || !AbstractC18140lj.A0d(String.valueOf(intentAu1.getData()), "https://www.oculus.com/experiences/quest/", false) || !C24750yX.A0W("fbrpc://facebook/nativethirdparty", zA0Q ? 1 : 0, str) || (uriA02 = C0C4.A02(new AnonymousClass154(), str)) == null || (queryParameter = uriA02.getQueryParameter("oculus_inline_checkout_url")) == null || queryParameter.length() == 0 || (intentAu2 = hqv.Au2(context, AbstractC76803hP.A03(), queryParameter)) == null || !AbstractC10200Or.A0A(context, intentAu2)) {
                                    Uri data3 = intentAu1.getData();
                                    if (data3 != null && AbstractC30257EFk.A00(data3) && C24750yX.areEqual(data3.getHost(), "aistudio.instagram.com")) {
                                        AbstractC10200Or.A08(context, intentAu1);
                                        i = -825270423;
                                    } else {
                                        data2 = intentAu1.getData();
                                        if (data2 != null) {
                                            C0M4 c0m44 = this.A01.A00;
                                            GRO gro = (GRO) c0m44.get();
                                            AbstractC93764aE.A0h();
                                            boolean zA1X2 = C18N.A1X(C1CO.A08(), 36326107540118452L);
                                            boolean zA1X3 = C18N.A1X(C1CO.A08(), 36326107541035959L);
                                            if (zA1X2 || zA1X3) {
                                                List list = gro.A02;
                                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                                    Iterator it = list.iterator();
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            break;
                                                        }
                                                        String strA0h = AnonymousClass001.A0h(it);
                                                        String scheme = data2.getScheme();
                                                        if (scheme != null && AbstractC18130li.A0V(scheme, strA0h, false) == zA0Q) {
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (FhP.A00(context, intentAu1, str)) {
                                            ComponentName component = intentAu1.getComponent();
                                            if (component == null || !C24750yX.areEqual(component.getPackageName(), "com.instagram.android")) {
                                                if (intentAu1.getScheme() == null && intentAu1.getExtras() != null) {
                                                    InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("intent_launched_from_not_internal_activity", 25964820);
                                                    Uri uriA023 = C0C4.A02(new AnonymousClass154(), str);
                                                    if (uriA023 != null) {
                                                        interfaceC09250JqACl.A8c(ConstantsKt.DEVICE_ID_HOST, uriA023.getHost());
                                                        interfaceC09250JqACl.A8c("scheme", uriA023.getScheme());
                                                        interfaceC09250JqACl.A8c("intent_class", component != null ? component.getClassName() : null);
                                                        interfaceC09250JqACl.report();
                                                    }
                                                }
                                                zA0B = A00(intentAu1, this).A0B(context, intentAu1);
                                            } else {
                                                zA0B = AbstractC10200Or.A08(context, intentAu1);
                                            }
                                        } else {
                                            if (context instanceof Service) {
                                                i2 = 268435456;
                                            } else {
                                                ComponentName component2 = intentAu1.getComponent();
                                                if (!AnonymousClass001.A1W("com.facebook.navigation.tabbar.ui.WATCH_TAB_DEEPLINK", intentAu1) || component2 == null || !"com.facebook.katana.immersiveactivity.ImmersiveActivity".equals(component2.getClassName()) || !C24750yX.areEqual(C33651cP.A18, intentAu1.getStringExtra("extra_launch_uri"))) {
                                                    ComponentName component3 = intentAu1.getComponent();
                                                    String str3 = C33651cP.A16;
                                                    if (!C24750yX.areEqual(str3, intentAu1.getStringExtra("extra_launch_uri")) || !"NOTIFICATION_VIDEO_TAPPED".equals(intentAu1.getStringExtra("vh_tab_entry_point_type")) || component3 == null || !"com.facebook.katana.immersiveactivity.ImmersiveActivity".equals(component3.getClassName()) || !C18N.A1X(C1CO.A03(), 72340443404244153L)) {
                                                        ComponentName component4 = intentAu1.getComponent();
                                                        if (C24750yX.areEqual(str3, intentAu1.getStringExtra("extra_launch_uri")) && component4 != null && "com.facebook.katana.immersiveactivity.ImmersiveActivity".equals(component4.getClassName()) && intentAu1.getStringExtra("warion_player_launch_source") != null && C24750yX.areEqual(EnumC131616Hn.A1S.playerOriginSource, intentAu1.getStringExtra("warion_player_launch_source"))) {
                                                        }
                                                        if (str2 != null) {
                                                            zA0B = AbstractC10200Or.A0A(context, intentAu1);
                                                        } else {
                                                            C0FM c0fmA0E = C09a.A00().A0E();
                                                            zA0B = new C0FM(c0fmA0E.A00, str2, c0fmA0E.A02, c0fmA0E.A03).A0B(context, intentAu1);
                                                        }
                                                    }
                                                }
                                                i2 = 67108864;
                                            }
                                            intentAu1.addFlags(i2);
                                            if (str2 != null) {
                                            }
                                        }
                                        i = -659577779;
                                    }
                                } else {
                                    i = -900494814;
                                }
                            }
                        } else {
                            if (zA1X) {
                                data = GLV.A00(data, "facebook");
                                intentAu1.setData(data);
                            }
                            Intent intentAu12 = ((HQV) c0m4.get()).Au1(context, data.toString());
                            if (intentAu12 != null) {
                                AbstractC10200Or.A09(context, intentAu12);
                            } else if (AbstractC10200Or.A0B(context, intentAu1)) {
                            }
                            i = 788464613;
                        }
                    }
                }
                C02M.A00(i);
                C02M.A00(1114228009);
                return zA0B;
            } catch (Throwable th) {
                C02M.A00(-872761550);
                throw th;
            }
            Uri.Builder builderBuildUpon = data2.buildUpon();
            builderBuildUpon.clearQuery();
            Set<String> queryParameterNames = data2.getQueryParameterNames();
            C24750yX.A0C(queryParameterNames);
            Iterator<String> it2 = queryParameterNames.iterator();
            while (it2.hasNext()) {
                String strA0h2 = AnonymousClass001.A0h(it2);
                if (!C24750yX.areEqual(strA0h2, "target_url")) {
                    builderBuildUpon.appendQueryParameter(strA0h2, data2.getQueryParameter(strA0h2));
                }
            }
            builderBuildUpon.appendQueryParameter("target_url", uriA06.toString());
            data2 = ECG.A06(builderBuildUpon);
            intentAu1.setData(data2);
            if (FhP.A00(context, intentAu1, str)) {
            }
            i = -659577779;
            C02M.A00(i);
            C02M.A00(1114228009);
            return zA0B;
        } catch (Throwable th2) {
            C02M.A00(1692743186);
            throw th2;
        }
    }

    public final boolean A05(Context context, String str) {
        C24750yX.A0I(context, str);
        return A02(context, null, str);
    }
}

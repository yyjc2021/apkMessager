package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.events.plugins.xma.bodyextra.EventsXMABodyExtraImplementation;
import com.facebook.messaging.xma.listdxma.plugins.bodyextra.ListDxmaBodyExtraImplementation;
import com.facebook.messaging.xma.standarddxma.plugins.bodyextra.StandardDxmaBodyExtraImplementation;
import com.facebook.messaging.xma.template.plugins.core.cta.extrabody.XmaBodyExtraImplementation;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.systrace.Systrace;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8jf */
/* loaded from: classes5.dex */
public abstract class AbstractC183168jf {
    public static C26u A00(C41681s6 c41681s6) {
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0T();
        c26uA00.A1B(2);
        c26uA00.A0G();
        return c26uA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:339:0x0090 A[Catch: Exception -> 0x009c, all -> 0x00a0, TryCatch #4 {Exception -> 0x009c, blocks: (B:314:0x0019, B:316:0x0021, B:330:0x0056, B:332:0x006b, B:334:0x0071, B:336:0x007a, B:338:0x0083, B:340:0x0092, B:339:0x0090, B:317:0x0026, B:319:0x002c, B:321:0x0030, B:322:0x0035, B:328:0x004e, B:325:0x003b, B:327:0x004b, B:344:0x0098, B:345:0x009b), top: B:581:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x00c1 A[Catch: all -> 0x0694, TRY_LEAVE, TryCatch #5 {all -> 0x0694, blocks: (B:311:0x0003, B:313:0x000f, B:353:0x00ab, B:355:0x00b3, B:350:0x00a1, B:573:0x068c, B:574:0x068f, B:356:0x00b9, B:358:0x00c1, B:562:0x066c, B:564:0x0674, B:570:0x0681, B:459:0x03cc, B:461:0x03d0, B:495:0x0456, B:497:0x045e, B:492:0x0449, B:498:0x0464, B:500:0x0468, B:559:0x0663, B:359:0x00c9, B:361:0x00db, B:365:0x00f7, B:367:0x0112, B:369:0x013c, B:371:0x0166, B:372:0x0168, B:374:0x0196, B:376:0x019e, B:382:0x01b1, B:384:0x01b9, B:393:0x01d1, B:394:0x01ea, B:396:0x01f0, B:402:0x020d, B:405:0x0218, B:408:0x0222, B:409:0x0228, B:411:0x0231, B:412:0x0241, B:414:0x0247, B:416:0x025b, B:417:0x0261, B:418:0x0265, B:419:0x0269, B:421:0x0275, B:424:0x027f, B:425:0x0288, B:427:0x028e, B:429:0x0296, B:431:0x02a2, B:436:0x02ae, B:437:0x02b4, B:439:0x02f3, B:441:0x0305, B:443:0x030d, B:444:0x0311, B:445:0x031a, B:449:0x0336, B:448:0x0331, B:450:0x0374, B:452:0x037c, B:453:0x037f, B:554:0x064f, B:555:0x0656, B:454:0x038d, B:457:0x03bd, B:456:0x0392, B:385:0x01bc, B:387:0x01c4, B:388:0x01c7, B:568:0x067f, B:501:0x0470, B:503:0x0482, B:505:0x04c4, B:506:0x04d4, B:508:0x04da, B:510:0x04df, B:512:0x04e8, B:513:0x04f8, B:515:0x04fe, B:518:0x0505, B:520:0x050b, B:522:0x0511, B:523:0x0523, B:525:0x0529, B:527:0x0531, B:529:0x0535, B:530:0x053b, B:532:0x0545, B:537:0x0555, B:539:0x0560, B:541:0x0566, B:542:0x05a1, B:544:0x061e, B:548:0x0628, B:550:0x062e, B:551:0x063e, B:552:0x0640, B:556:0x0657, B:557:0x0659, B:314:0x0019, B:316:0x0021, B:330:0x0056, B:332:0x006b, B:334:0x0071, B:336:0x007a, B:338:0x0083, B:340:0x0092, B:339:0x0090, B:317:0x0026, B:319:0x002c, B:321:0x0030, B:322:0x0035, B:328:0x004e, B:325:0x003b, B:327:0x004b, B:344:0x0098, B:345:0x009b, B:347:0x009d, B:348:0x009f, B:462:0x03da, B:464:0x03e2, B:478:0x0417, B:480:0x042c, B:482:0x043a, B:481:0x0438, B:465:0x03e7, B:467:0x03ed, B:469:0x03f1, B:470:0x03f6, B:476:0x040f, B:473:0x03fc, B:475:0x040c, B:486:0x0440, B:487:0x0443, B:489:0x0445, B:490:0x0447), top: B:584:0x0003, inners: #0, #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x01c7 A[Catch: Exception -> 0x067e, all -> 0x0680, TryCatch #2 {Exception -> 0x067e, blocks: (B:359:0x00c9, B:361:0x00db, B:365:0x00f7, B:367:0x0112, B:369:0x013c, B:371:0x0166, B:372:0x0168, B:374:0x0196, B:376:0x019e, B:382:0x01b1, B:384:0x01b9, B:393:0x01d1, B:394:0x01ea, B:396:0x01f0, B:402:0x020d, B:405:0x0218, B:408:0x0222, B:409:0x0228, B:411:0x0231, B:412:0x0241, B:414:0x0247, B:416:0x025b, B:417:0x0261, B:418:0x0265, B:419:0x0269, B:421:0x0275, B:424:0x027f, B:425:0x0288, B:427:0x028e, B:429:0x0296, B:431:0x02a2, B:436:0x02ae, B:437:0x02b4, B:439:0x02f3, B:441:0x0305, B:443:0x030d, B:444:0x0311, B:445:0x031a, B:449:0x0336, B:448:0x0331, B:450:0x0374, B:452:0x037c, B:453:0x037f, B:554:0x064f, B:555:0x0656, B:454:0x038d, B:457:0x03bd, B:456:0x0392, B:385:0x01bc, B:387:0x01c4, B:388:0x01c7, B:501:0x0470, B:503:0x0482, B:505:0x04c4, B:506:0x04d4, B:508:0x04da, B:510:0x04df, B:512:0x04e8, B:513:0x04f8, B:515:0x04fe, B:518:0x0505, B:520:0x050b, B:522:0x0511, B:523:0x0523, B:525:0x0529, B:527:0x0531, B:529:0x0535, B:530:0x053b, B:532:0x0545, B:537:0x0555, B:539:0x0560, B:541:0x0566, B:542:0x05a1, B:544:0x061e, B:548:0x0628, B:550:0x062e, B:551:0x063e, B:552:0x0640, B:556:0x0657, B:557:0x0659), top: B:580:0x00bf, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:459:0x03cc A[Catch: all -> 0x0694, TRY_ENTER, TryCatch #5 {all -> 0x0694, blocks: (B:311:0x0003, B:313:0x000f, B:353:0x00ab, B:355:0x00b3, B:350:0x00a1, B:573:0x068c, B:574:0x068f, B:356:0x00b9, B:358:0x00c1, B:562:0x066c, B:564:0x0674, B:570:0x0681, B:459:0x03cc, B:461:0x03d0, B:495:0x0456, B:497:0x045e, B:492:0x0449, B:498:0x0464, B:500:0x0468, B:559:0x0663, B:359:0x00c9, B:361:0x00db, B:365:0x00f7, B:367:0x0112, B:369:0x013c, B:371:0x0166, B:372:0x0168, B:374:0x0196, B:376:0x019e, B:382:0x01b1, B:384:0x01b9, B:393:0x01d1, B:394:0x01ea, B:396:0x01f0, B:402:0x020d, B:405:0x0218, B:408:0x0222, B:409:0x0228, B:411:0x0231, B:412:0x0241, B:414:0x0247, B:416:0x025b, B:417:0x0261, B:418:0x0265, B:419:0x0269, B:421:0x0275, B:424:0x027f, B:425:0x0288, B:427:0x028e, B:429:0x0296, B:431:0x02a2, B:436:0x02ae, B:437:0x02b4, B:439:0x02f3, B:441:0x0305, B:443:0x030d, B:444:0x0311, B:445:0x031a, B:449:0x0336, B:448:0x0331, B:450:0x0374, B:452:0x037c, B:453:0x037f, B:554:0x064f, B:555:0x0656, B:454:0x038d, B:457:0x03bd, B:456:0x0392, B:385:0x01bc, B:387:0x01c4, B:388:0x01c7, B:568:0x067f, B:501:0x0470, B:503:0x0482, B:505:0x04c4, B:506:0x04d4, B:508:0x04da, B:510:0x04df, B:512:0x04e8, B:513:0x04f8, B:515:0x04fe, B:518:0x0505, B:520:0x050b, B:522:0x0511, B:523:0x0523, B:525:0x0529, B:527:0x0531, B:529:0x0535, B:530:0x053b, B:532:0x0545, B:537:0x0555, B:539:0x0560, B:541:0x0566, B:542:0x05a1, B:544:0x061e, B:548:0x0628, B:550:0x062e, B:551:0x063e, B:552:0x0640, B:556:0x0657, B:557:0x0659, B:314:0x0019, B:316:0x0021, B:330:0x0056, B:332:0x006b, B:334:0x0071, B:336:0x007a, B:338:0x0083, B:340:0x0092, B:339:0x0090, B:317:0x0026, B:319:0x002c, B:321:0x0030, B:322:0x0035, B:328:0x004e, B:325:0x003b, B:327:0x004b, B:344:0x0098, B:345:0x009b, B:347:0x009d, B:348:0x009f, B:462:0x03da, B:464:0x03e2, B:478:0x0417, B:480:0x042c, B:482:0x043a, B:481:0x0438, B:465:0x03e7, B:467:0x03ed, B:469:0x03f1, B:470:0x03f6, B:476:0x040f, B:473:0x03fc, B:475:0x040c, B:486:0x0440, B:487:0x0443, B:489:0x0445, B:490:0x0447), top: B:584:0x0003, inners: #0, #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0438 A[Catch: Exception -> 0x0444, all -> 0x0448, TryCatch #9 {Exception -> 0x0444, blocks: (B:462:0x03da, B:464:0x03e2, B:478:0x0417, B:480:0x042c, B:482:0x043a, B:481:0x0438, B:465:0x03e7, B:467:0x03ed, B:469:0x03f1, B:470:0x03f6, B:476:0x040f, B:473:0x03fc, B:475:0x040c, B:486:0x0440, B:487:0x0443), top: B:586:0x03da, outer: #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C26T A01(C183158je c183158je, C41681s6 c41681s6, C1YE c1ye, MigColorScheme migColorScheme, Object obj, AtomicInteger atomicInteger) {
        long j;
        boolean zA0F;
        int i;
        C26T c26t;
        long j2;
        ArrayList arrayListA1S;
        ArrayList arrayListA1S2;
        C1GB c1gb;
        boolean zBooleanValue;
        Boolean bool;
        Object obj2;
        C1GB c1gb2;
        EnumC45451zD enumC45451zD;
        ArrayList arrayListA1S3;
        C03R c03rA17;
        EnumC34131dQ enumC34131dQ;
        boolean zValueOf;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj3;
        C118275hO c118275hOAzx;
        C1GB c1gbA2N = null;
        try {
            if (c183158je.A06 != null) {
                if (c183158je.A06 == obj) {
                }
                return c26t;
            }
            atomicInteger.getAndIncrement();
            c1ye.A02("messaging.xma.standarddxma.bodyextra.StandardDxmaBodyExtraImplementation");
            try {
                try {
                    Boolean boolBZU = c183158je.A09.BZU("com.facebook.messaging.xma.standarddxma.plugins.bodyextra.StandardDxmaBodyExtraKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue2 = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        int i3 = AbstractC183188jh.A00;
                        if (i3 != i2 || (bool2 = AbstractC183188jh.A01) == null) {
                            if (AbstractC183188jh.A01 == null || i3 != i2) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.xma.standarddxma.bodyextra.StandardDxmaBodyExtraKillSwitch");
                                try {
                                    try {
                                        AbstractC183188jh.A01 = true;
                                        AbstractC183188jh.A00 = i2;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                }
                            }
                            zBooleanValue2 = AbstractC183188jh.A01.booleanValue();
                        } else {
                            zBooleanValue2 = bool2.booleanValue();
                        }
                    }
                    if (zBooleanValue2) {
                        InterfaceC22305AjS interfaceC22305AjS = c183158je.A0A;
                        C24750yX.A0G(interfaceC22305AjS, 0);
                        ImmutableList immutableListBGY = interfaceC22305AjS.BGY();
                        C24750yX.A0C(immutableListBGY);
                        if (AbstractC12100Xa.A0V(immutableListBGY) != C6GL.A1H || (c118275hOAzx = interfaceC22305AjS.Azx()) == null || (c118275hOAzx.A0t(1422522263) == null && c118275hOAzx.getIntValue(1858589342) <= 0)) {
                            obj3 = C1Y5.A03;
                        } else {
                            c183158je.A02 = AbstractC203439ko.A00(c183158je.A08, interfaceC22305AjS, c183158je.A0C);
                            obj3 = C1Y5.A02;
                        }
                        c183158je.A06 = obj3;
                        long j3 = c1ye.A00;
                        if (Systrace.A0F(j3)) {
                            C0CT.A00(j3, -1763805368);
                        }
                        try {
                            try {
                                if (c183158je.A06 == obj) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.xma.standarddxma.bodyextra.StandardDxmaBodyExtraImplementation", "createComponent");
                                    StandardDxmaBodyExtraImplementation standardDxmaBodyExtraImplementation = c183158je.A02;
                                    boolean zA1X = AbstractC165627oS.A1X(1, c41681s6, migColorScheme);
                                    C118275hO c118275hOAzx2 = standardDxmaBodyExtraImplementation.A01.Azx();
                                    if (c118275hOAzx2 != null) {
                                        C26u c26uA00 = A00(c41681s6);
                                        C26u c26uA002 = A5k.A00(c41681s6);
                                        int intValue = c118275hOAzx2.getIntValue(1858589342);
                                        int intValue2 = c118275hOAzx2.getIntValue(-6392545);
                                        if (intValue <= 0 || intValue2 < 0 || intValue2 > intValue) {
                                            c1gb2 = null;
                                        } else {
                                            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                                            anonymousClass273A01.A2V();
                                            anonymousClass273A01.A0K();
                                            anonymousClass273A01.A0L();
                                            anonymousClass273A01.A0T();
                                            EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
                                            AbstractC93744aC.A1D(anonymousClass273A01, enumC45451zD2);
                                            AbstractC93744aC.A1E(anonymousClass273A01, enumC45451zD2);
                                            for (int i4 = 0; i4 < intValue2; i4++) {
                                                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, zA1X ? 1 : 0);
                                                c49312FhA05.A2S(AbstractC50172Iv.A05(49.0f, migColorScheme.AWt()));
                                                c49312FhA05.A19(20);
                                                c49312FhA05.A0K();
                                                AbstractC93744aC.A1D(c49312FhA05, EnumC45451zD.A09);
                                                anonymousClass273A01.A2P(c49312FhA05.A2N());
                                            }
                                            while (intValue2 < intValue) {
                                                C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, zA1X ? 1 : 0);
                                                c49312FhA052.A2S(AbstractC50172Iv.A05(49.0f, migColorScheme.Ak5()));
                                                c49312FhA052.A19(20);
                                                c49312FhA052.A0K();
                                                AbstractC93744aC.A1D(c49312FhA052, EnumC45451zD.A09);
                                                anonymousClass273A01.A2P(c49312FhA052.A2N());
                                                intValue2++;
                                            }
                                            c1gb2 = anonymousClass273A01.A00;
                                        }
                                        c26uA002.A2P(c1gb2);
                                        c26uA00.A2O(c26uA002);
                                        C26u c26uA003 = A5k.A00(c41681s6);
                                        FbUserSession fbUserSession = standardDxmaBodyExtraImplementation.A00;
                                        String strA0t = c118275hOAzx2.A0t(378574178);
                                        String strA0t2 = c118275hOAzx2.A0t(1422522263);
                                        List listA04 = A5k.A04(strA0t, strA0t2);
                                        String strA0t3 = c118275hOAzx2.A0t(-634585944);
                                        String strA0t4 = c118275hOAzx2.A0t(-1589071470);
                                        if (strA0t4 == null || strA0t4.equals("OVERLAP")) {
                                            enumC45451zD = null;
                                        } else {
                                            int iHashCode = strA0t4.hashCode();
                                            if (iHashCode == -2024701067) {
                                                enumC45451zD = EnumC45451zD.A04;
                                            } else if (iHashCode != 72205083) {
                                                if (iHashCode == 79011047 && strA0t4.equals("SMALL")) {
                                                    enumC45451zD = EnumC45451zD.A05;
                                                }
                                            } else if (strA0t4.equals("LARGE")) {
                                                enumC45451zD = EnumC45451zD.A03;
                                            }
                                        }
                                        if (listA04 != null && strA0t3 != null && enumC45451zD != null) {
                                            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                                            anonymousClass273A012.A0G();
                                            List listA0N = AbstractC18130li.A0N(strA0t3, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, zA1X ? 1 : 0);
                                            ArrayList arrayListA1S4 = AnonymousClass177.A1S(listA0N);
                                            Iterator it = listA0N.iterator();
                                            while (it.hasNext()) {
                                                String strA0r = AbstractC93744aC.A0r(AnonymousClass001.A0h(it));
                                                int iHashCode2 = strA0r.hashCode();
                                                int i5 = 48;
                                                if (iHashCode2 != -2024701067) {
                                                    if (iHashCode2 != 72205083) {
                                                        if (iHashCode2 == 79011047 && strA0r.equals("SMALL")) {
                                                            i5 = 36;
                                                        }
                                                    } else if (strA0r.equals("LARGE")) {
                                                        i5 = 64;
                                                    }
                                                }
                                                AnonymousClass001.A1J(arrayListA1S4, i5);
                                            }
                                            String strA0t5 = c118275hOAzx2.A0t(-1517511124);
                                            if (strA0t5 != null) {
                                                List listA0N2 = AbstractC18130li.A0N(strA0t5, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, zA1X ? 1 : 0);
                                                arrayListA1S3 = AnonymousClass177.A1S(listA0N2);
                                                Iterator it2 = listA0N2.iterator();
                                                while (it2.hasNext()) {
                                                    String strA0r2 = AbstractC93744aC.A0r(AnonymousClass001.A0h(it2));
                                                    if (C24750yX.areEqual(strA0r2, AbstractC93724aA.A00(701))) {
                                                        enumC34131dQ = EnumC34131dQ.A3r;
                                                        zValueOf = true;
                                                    } else if (C24750yX.areEqual(strA0r2, AbstractC93724aA.A00(700))) {
                                                        enumC34131dQ = EnumC34131dQ.A3r;
                                                        zValueOf = Boolean.valueOf(zA1X);
                                                    } else {
                                                        c03rA17 = null;
                                                        arrayListA1S3.add(c03rA17);
                                                    }
                                                    c03rA17 = C18N.A17(enumC34131dQ, zValueOf);
                                                    arrayListA1S3.add(c03rA17);
                                                }
                                            } else {
                                                arrayListA1S3 = null;
                                            }
                                            ArrayList arrayListA1S5 = AnonymousClass177.A1S(listA04);
                                            int i6 = 0;
                                            for (Object obj4 : listA04) {
                                                int i7 = i6 + 1;
                                                if (i6 < 0) {
                                                    AbstractC16250gj.A1L();
                                                    throw C0RU.createAndThrow();
                                                }
                                                Uri uri = (Uri) obj4;
                                                Integer num = (Integer) AbstractC12100Xa.A0a(arrayListA1S4, i6);
                                                int iIntValue = num != null ? num.intValue() : 48;
                                                C03R c03r = arrayListA1S3 != null ? (C03R) AbstractC12100Xa.A0a(arrayListA1S3, i6) : null;
                                                AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                                                anonymousClass273A013.A2V();
                                                C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
                                                c57392hgA05.A2Q(new C53292Zf(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, zA1X ? 1 : 0, iIntValue, zA1X ? 1 : 0, zA1X ? 1 : 0, zA1X ? 1 : 0));
                                                c57392hgA05.A2R(migColorScheme);
                                                c57392hgA05.A0H();
                                                EnumC45451zD enumC45451zD3 = EnumC45451zD.A04;
                                                AbstractC93744aC.A1E(c57392hgA05, enumC45451zD3);
                                                AbstractC165617oR.A1G(c57392hgA05, enumC45451zD3);
                                                c57392hgA05.A2P(uri);
                                                anonymousClass273A013.A2O(c57392hgA05);
                                                if (c03r != null) {
                                                    EnumC34131dQ enumC34131dQ2 = (EnumC34131dQ) c03r.first;
                                                    boolean zA1U = AnonymousClass001.A1U(c03r.second);
                                                    if (enumC34131dQ2.ordinal() == 239) {
                                                        Drawable drawableA0A = AbstractC93754aD.A0O().A0A(EnumC34131dQ.A3r, zA1U ? migColorScheme.Ac0() : migColorScheme.Ask());
                                                        float[] fArr = new float[8];
                                                        int i8 = 0;
                                                        do {
                                                            long jA05 = AbstractC165617oR.A05();
                                                            C24750yX.A0C(c41681s6.A0E);
                                                            fArr[i8] = C2H6.A00(r3, jA05);
                                                            i8++;
                                                        } while (i8 < 8);
                                                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                                                        shapeDrawable.getPaint().setColor(migColorScheme.Az7());
                                                        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c41681s6, zA1X ? 1 : 0);
                                                        c49312FhA0g.A2T(ImageView.ScaleType.CENTER_CROP);
                                                        c49312FhA0g.A0p(30.0f);
                                                        c49312FhA0g.A0a(20.0f);
                                                        c49312FhA0g.A0R();
                                                        c49312FhA0g.A0H();
                                                        c49312FhA0g.A1Q(shapeDrawable.mutate());
                                                        anonymousClass273A013.A2P(c49312FhA0g.A2N());
                                                    }
                                                }
                                                if (i6 < listA04.size() - 1) {
                                                    AbstractC165617oR.A1E(anonymousClass273A013, enumC45451zD);
                                                }
                                                anonymousClass273A012.A2P(anonymousClass273A013.A00);
                                                arrayListA1S5.add(anonymousClass273A012);
                                                i6 = i7;
                                            }
                                            c1gbA2N = anonymousClass273A012.A00;
                                        } else if (strA0t2 != null) {
                                            C56842ge c56842geA0m = AbstractC165607oQ.A0m(fbUserSession, c41681s6);
                                            c56842geA0m.A2R(24.0f);
                                            c56842geA0m.A0G();
                                            AbstractC186978qw.A03(c56842geA0m, A5k.A03(strA0t2));
                                            c56842geA0m.A2U(migColorScheme);
                                            c56842geA0m.A2S(9);
                                            c56842geA0m.A2W(true);
                                            AbstractC93744aC.A1E(c56842geA0m, EnumC45451zD.A04);
                                            c1gbA2N = c56842geA0m.A2N();
                                        }
                                        c26uA003.A2P(c1gbA2N);
                                        c26uA00.A2O(c26uA003);
                                        c26t = c26uA00.A00;
                                    } else {
                                        c26t = null;
                                    }
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } else {
                                    if (c183158je.A05 == null) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A02("messaging.xma.listdxma.bodyextra.ListDxmaBodyExtraImplementation");
                                        try {
                                            try {
                                                Boolean boolBZU2 = c183158je.A09.BZU("com.facebook.messaging.xma.listdxma.plugins.bodyextra.ListDxmaBodyExtraKillSwitch");
                                                if (boolBZU2 != null) {
                                                    zBooleanValue = boolBZU2.booleanValue();
                                                } else {
                                                    int i9 = C1Y5.A00;
                                                    int i10 = AbstractC183198ji.A00;
                                                    if (i10 != i9 || (bool = AbstractC183198ji.A01) == null) {
                                                        if (AbstractC183198ji.A01 == null || i10 != i9) {
                                                            atomicInteger.getAndIncrement();
                                                            c1ye.A03("messaging.xma.listdxma.bodyextra.ListDxmaBodyExtraKillSwitch");
                                                            try {
                                                                try {
                                                                    AbstractC183198ji.A01 = true;
                                                                    AbstractC183198ji.A00 = i9;
                                                                } finally {
                                                                }
                                                            } catch (Exception e2) {
                                                                throw e2;
                                                            }
                                                        }
                                                        zBooleanValue = AbstractC183198ji.A01.booleanValue();
                                                    } else {
                                                        zBooleanValue = bool.booleanValue();
                                                    }
                                                }
                                                if (zBooleanValue) {
                                                    InterfaceC22305AjS interfaceC22305AjS2 = c183158je.A0A;
                                                    C24750yX.A0G(interfaceC22305AjS2, 0);
                                                    ImmutableList immutableListBGY2 = interfaceC22305AjS2.BGY();
                                                    C24750yX.A0C(immutableListBGY2);
                                                    if (AbstractC12100Xa.A0V(immutableListBGY2) == C6GL.A0W) {
                                                        c183158je.A01 = new ListDxmaBodyExtraImplementation(c183158je.A08, interfaceC22305AjS2);
                                                        obj2 = C1Y5.A02;
                                                    } else {
                                                        obj2 = C1Y5.A03;
                                                    }
                                                    c183158je.A05 = obj2;
                                                    long j4 = c1ye.A00;
                                                    if (Systrace.A0F(j4)) {
                                                        C0CT.A00(j4, -1763805368);
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                c183158je.A05 = obj;
                                                throw e3;
                                            }
                                        } finally {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    }
                                    if (c183158je.A05 == obj) {
                                        return null;
                                    }
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.xma.listdxma.bodyextra.ListDxmaBodyExtraImplementation", "createComponent");
                                    ListDxmaBodyExtraImplementation listDxmaBodyExtraImplementation = c183158je.A01;
                                    boolean zA1X2 = AbstractC165627oS.A1X(1, c41681s6, migColorScheme);
                                    C118275hO c118275hOAzx3 = listDxmaBodyExtraImplementation.A00.Azx();
                                    if (c118275hOAzx3 != null) {
                                        C26u c26uA004 = A00(c41681s6);
                                        C26u c26uA005 = A5k.A00(c41681s6);
                                        List listA042 = A5k.A04(c118275hOAzx3.A0t(378574178), c118275hOAzx3.A0t(1422522263));
                                        List listA1H = AbstractC16250gj.A1H(c118275hOAzx3.A0t(-1089964623), c118275hOAzx3.A0t(-1089964622), c118275hOAzx3.A0t(-1089964621));
                                        String strA0t6 = c118275hOAzx3.A0t(1524242123);
                                        if (strA0t6 != null) {
                                            List listA0N3 = AbstractC18130li.A0N(strA0t6, new String[]{"|"}, zA1X2 ? 1 : 0);
                                            arrayListA1S = AnonymousClass177.A1S(listA0N3);
                                            Iterator it3 = listA0N3.iterator();
                                            while (it3.hasNext()) {
                                                AbstractC165637oT.A1T(arrayListA1S, it3);
                                            }
                                        } else {
                                            arrayListA1S = null;
                                        }
                                        String strA0t7 = c118275hOAzx3.A0t(-1968639636);
                                        if (strA0t7 != null) {
                                            List listA0N4 = AbstractC18130li.A0N(strA0t7, new String[]{"|"}, zA1X2 ? 1 : 0);
                                            arrayListA1S2 = AnonymousClass177.A1S(listA0N4);
                                            Iterator it4 = listA0N4.iterator();
                                            while (it4.hasNext()) {
                                                AbstractC165637oT.A1T(arrayListA1S2, it4);
                                            }
                                        } else {
                                            arrayListA1S2 = null;
                                        }
                                        if (listA042 != null && !listA042.isEmpty() && !listA1H.isEmpty()) {
                                            C26u c26uA01 = C26D.A01(c41681s6, null, zA1X2 ? 1 : 0);
                                            EnumC45451zD enumC45451zD4 = EnumC45451zD.A04;
                                            AbstractC165617oR.A1D(c26uA01, enumC45451zD4);
                                            ArrayList arrayListA1S6 = AnonymousClass177.A1S(listA042);
                                            int i11 = 0;
                                            for (Object obj5 : listA042) {
                                                int i12 = i11 + 1;
                                                if (i11 < 0) {
                                                    AbstractC16250gj.A1L();
                                                    throw C0RU.createAndThrow();
                                                }
                                                Uri uri2 = (Uri) obj5;
                                                String str = arrayListA1S != null ? (String) AbstractC12100Xa.A0a(arrayListA1S, i11) : null;
                                                String str2 = (String) AbstractC12100Xa.A0a(listA1H, i11);
                                                String str3 = arrayListA1S2 != null ? (String) AbstractC12100Xa.A0a(arrayListA1S2, i11) : null;
                                                boolean zA1N = AnonymousClass001.A1N(i11);
                                                if (uri2 == null || str2 == null) {
                                                    c1gb = null;
                                                } else {
                                                    AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
                                                    anonymousClass273A014.A2S(EnumC49622Gn.FLEX_START);
                                                    if (str != null && str.length() != 0) {
                                                        anonymousClass273A014.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A03, C29V.A09, null, C29T.A0E, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1X2, true, zA1X2, zA1X2, zA1X2, zA1X2));
                                                    }
                                                    C57392hg c57392hgA052 = C56852gf.A05(c41681s6);
                                                    c57392hgA052.A2Q(new C53292Zf(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, zA1X2 ? 1 : 0, 36, zA1X2 ? 1 : 0, zA1X2 ? 1 : 0, zA1X2 ? 1 : 0));
                                                    c57392hgA052.A2R(migColorScheme);
                                                    AbstractC165617oR.A1H(c57392hgA052, enumC45451zD4);
                                                    c57392hgA052.A2P(uri2);
                                                    anonymousClass273A014.A2P(c57392hgA052.A2N());
                                                    C29T c29t = C29T.A03;
                                                    C29V c29v = C29V.A09;
                                                    EnumC49722Gy enumC49722Gy = EnumC49722Gy.A03;
                                                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                                    InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                                                    anonymousClass273A014.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1X2, true, zA1X2, zA1X2, zA1X2, zA1X2));
                                                    AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
                                                    anonymousClass273A015.A2S(EnumC49622Gn.SPACE_BETWEEN);
                                                    anonymousClass273A015.A2O(anonymousClass273A014);
                                                    if (zA1N) {
                                                        AbstractC165617oR.A1D(anonymousClass273A015, EnumC45451zD.A05);
                                                    }
                                                    if (str3 != null && str3.length() != 0) {
                                                        anonymousClass273A015.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme, null, str3, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1X2, true, zA1X2, zA1X2, zA1X2, zA1X2));
                                                    }
                                                    c1gb = anonymousClass273A015.A00;
                                                }
                                                c26uA01.A2P(c1gb);
                                                arrayListA1S6.add(c26uA01);
                                                i11 = i12;
                                            }
                                            c1gbA2N = c26uA01.A00;
                                        }
                                        c26uA005.A2P(c1gbA2N);
                                        c26uA004.A2O(c26uA005);
                                        c26t = c26uA004.A00;
                                    } else {
                                        c26t = null;
                                    }
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return c26t;
                            } catch (Exception e4) {
                                throw e4;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (!zA0F) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    }
                } catch (Exception e5) {
                    c183158je.A06 = obj;
                    throw e5;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0305  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C26T A02(C183158je c183158je, C41681s6 c41681s6, C1YE c1ye, MigColorScheme migColorScheme, AtomicInteger atomicInteger) {
        String strA16;
        String strA0t;
        String strA0t2;
        String strA0t3;
        String strA0t4;
        String strA0t5;
        C26T c26t;
        String strA0t6;
        String strA0t7;
        String strA0t8;
        String strA0t9;
        String strA0t10;
        String strA0t11;
        String strA0t12;
        String strA0t13;
        String strA0t14;
        try {
            atomicInteger.getAndIncrement();
            c1ye.A04("messaging.xma.template.core.cta.extrabody.XmaBodyExtraImplementation", "createComponent");
            try {
                try {
                    XmaBodyExtraImplementation xmaBodyExtraImplementation = c183158je.A03;
                    boolean zA0Q = C24750yX.A0Q(0, c41681s6, migColorScheme);
                    C118275hO c118275hOAzx = xmaBodyExtraImplementation.A02.Azx();
                    if (c118275hOAzx == null) {
                        c26t = null;
                    } else {
                        C26u c26uA00 = A00(c41681s6);
                        if (AbstractC203459kq.A00(c118275hOAzx)) {
                            c26uA00.A0v(-AbstractC165607oQ.A02(EnumC45451zD.A04));
                            if (AbstractC203459kq.A00(c118275hOAzx) && C18N.A1X(AbstractC93744aC.A0L(((C8Ya) AbstractC272018e.A05(68088)).A00), 36315361532257953L)) {
                                Context context = c41681s6.A0C;
                                int iA04 = AbstractC165627oS.A04(context);
                                AbstractC88894Cm abstractC88894CmA06 = C179548cE.A06(c41681s6, migColorScheme, iA04);
                                InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                int iA00 = C0CS.A00(context, 32.0f);
                                String strA0t15 = c118275hOAzx.A0t(1015015152);
                                if (strA0t15 == null) {
                                    strA0t15 = "";
                                }
                                List listAlg = interfaceC77103i2A0x.Alg(strA0t15);
                                if (listAlg.isEmpty()) {
                                    char[] chars = Character.toChars(127942);
                                    C24750yX.A0C(chars);
                                    Drawable drawableAlc = interfaceC77103i2A0x.Alc(new String(chars), iA00);
                                    if (drawableAlc != null) {
                                        arrayListA0t.add(drawableAlc);
                                    }
                                }
                                Iterator it = listAlg.iterator();
                                while (it.hasNext()) {
                                    Drawable drawableAlc2 = interfaceC77103i2A0x.Alc(((Emoji) it.next()).A00(), iA00);
                                    if (drawableAlc2 != null) {
                                        arrayListA0t.add(drawableAlc2);
                                    }
                                }
                                C56352S2h c56352S2h = new C56352S2h(context, arrayListA0t, 40.0f, 0.7f, ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS);
                                c56352S2h.A00(iA04);
                                abstractC88894CmA06.A1R(c56352S2h);
                                c26uA00.A2O(abstractC88894CmA06);
                            }
                        }
                        C26u c26uA002 = A5k.A00(c41681s6);
                        if (AbstractC203459kq.A00(c118275hOAzx)) {
                            AbstractC165617oR.A1C(c26uA002, EnumC45451zD.A04);
                        }
                        c26uA00.A2O(c26uA002);
                        String strA0t16 = c118275hOAzx.A0t(1015015152);
                        if (strA0t16 == null || strA0t16.length() == 0) {
                            C273418w.A06(xmaBodyExtraImplementation.A01).DBI("EXTRA_BODY_XMA", "Extra body xma must have title");
                        } else {
                            C29Y c29y = C29X.A02;
                            long jA0C = AbstractC165627oS.A0C();
                            long jA05 = C18O.A05(EnumC45451zD.A05);
                            Integer num = C0RG.A0A;
                            C29T c29t = null;
                            C29X c29xA00 = C61682qx.A00(null, num, 0, jA0C);
                            Integer num2 = C0RG.A0D;
                            C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA05);
                            String strA0Q = c41681s6.A0Q(2132018100, strA0t16);
                            if (AbstractC203459kq.A00(c118275hOAzx)) {
                                c29t = C29T.A0D;
                                c29xA002 = AbstractC165607oQ.A0d(C61682qx.A00(null, num, 0, jA0C), AbstractC165607oQ.A0s(num2, 0, AbstractC165617oR.A04()));
                            }
                            c26uA002.A2P(A5k.A01(c29xA002, c29t, migColorScheme, strA0t16, strA0Q));
                        }
                        String strA0t17 = c118275hOAzx.A0t(147991185);
                        if (strA0t17 != null && strA0t17.length() != 0) {
                            C29Y c29y2 = C29X.A02;
                            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
                            c26uA002.A2P(A5k.A02(C61682qx.A00(null, C0RG.A0D, 0, C18O.A05(enumC45451zD)), migColorScheme, strA0t17));
                            AbstractC165617oR.A1G(c26uA002, enumC45451zD);
                        }
                        FbUserSession fbUserSession = xmaBodyExtraImplementation.A00;
                        if (AbstractC203459kq.A00(c118275hOAzx)) {
                            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                            String strA0t18 = c118275hOAzx.A0t(1422522263);
                            String strA0t19 = c118275hOAzx.A0t(1816638745);
                            Map mapA10 = C18N.A10();
                            if (strA0t18 != null && strA0t19 != null) {
                                List listA03 = A5k.A03(strA0t18);
                                List listA0N = AbstractC18130li.A0N(strA0t19, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
                                ArrayList arrayListA1R = AnonymousClass177.A1R(listA0N);
                                Iterator it2 = listA0N.iterator();
                                while (it2.hasNext()) {
                                    AbstractC165637oT.A1T(arrayListA1R, it2);
                                }
                                if (listA03.size() != arrayListA1R.size()) {
                                    C18960nH.A0E("XmaBodyExtraImplementation", "avatarViewUrlFallbackList & avatarViewTitleList do not match");
                                }
                                mapA10 = C05A.A08(AbstractC12100Xa.A0d(listA03, arrayListA1R));
                            }
                            c26uA002.A2P(new C9OA(fbUserSession, c45761zkA0O, migColorScheme, mapA10));
                        } else {
                            C118285hP c118285hPA11 = c118275hOAzx.A11();
                            if (c118285hPA11 != null && (strA16 = AbstractC165607oQ.A16(c118285hPA11)) != null && AbstractC18130li.A0V(strA16, "xma_poll", false) && c118275hOAzx.A0t(1422522263) != null && c118275hOAzx.A0y() != null && (strA0t = c118275hOAzx.A0t(1422522263)) != null) {
                                boolean zA1S = AnonymousClass001.A1S(c118275hOAzx.A0t(147991185));
                                C56842ge c56842geA0m = AbstractC165607oQ.A0m(fbUserSession, c41681s6);
                                c56842geA0m.A2R(52.0f);
                                c56842geA0m.A0G();
                                AbstractC93744aC.A1E(c56842geA0m, zA1S ? EnumC45451zD.A05 : EnumC45451zD.A03);
                                AbstractC186978qw.A03(c56842geA0m, A5k.A03(strA0t));
                                c56842geA0m.A2U(migColorScheme);
                                c26uA002.A2O(c56842geA0m);
                            }
                            strA0t2 = c118275hOAzx.A0t(827944280);
                            if (strA0t2 != null && strA0t2.length() != 0) {
                                strA0t12 = c118275hOAzx.A0t(-1089964623);
                                if (strA0t12 == null) {
                                    strA0t12 = "";
                                }
                                strA0t13 = c118275hOAzx.A0t(1536998139);
                                if (strA0t13 == null) {
                                    strA0t13 = "";
                                }
                                strA0t14 = c118275hOAzx.A0t(393137075);
                                if (strA0t14 == null) {
                                    strA0t14 = "";
                                }
                                XmaBodyExtraImplementation.A00(fbUserSession, c26uA002, c41681s6, migColorScheme, strA0t12, strA0t13, strA0t2, strA0t14, c118275hOAzx.getIntValue(808648214) / 100.0f, c118275hOAzx.getIntValue(1820403739));
                            }
                            strA0t3 = c118275hOAzx.A0t(827944281);
                            if (strA0t3 != null && strA0t3.length() != 0) {
                                strA0t9 = c118275hOAzx.A0t(-1089964622);
                                if (strA0t9 == null) {
                                    strA0t9 = "";
                                }
                                strA0t10 = c118275hOAzx.A0t(1536998140);
                                if (strA0t10 == null) {
                                    strA0t10 = "";
                                }
                                strA0t11 = c118275hOAzx.A0t(393137076);
                                if (strA0t11 == null) {
                                    strA0t11 = "";
                                }
                                XmaBodyExtraImplementation.A00(fbUserSession, c26uA002, c41681s6, migColorScheme, strA0t9, strA0t10, strA0t3, strA0t11, c118275hOAzx.getIntValue(808648215) / 100.0f, c118275hOAzx.getIntValue(1820403740));
                            }
                            strA0t4 = c118275hOAzx.A0t(827944282);
                            if (strA0t4 != null && strA0t4.length() != 0) {
                                strA0t6 = c118275hOAzx.A0t(-1089964621);
                                if (strA0t6 == null) {
                                    strA0t6 = "";
                                }
                                strA0t7 = c118275hOAzx.A0t(1536998141);
                                if (strA0t7 == null) {
                                    strA0t7 = "";
                                }
                                strA0t8 = c118275hOAzx.A0t(393137077);
                                if (strA0t8 == null) {
                                    strA0t8 = "";
                                }
                                XmaBodyExtraImplementation.A00(fbUserSession, c26uA002, c41681s6, migColorScheme, strA0t6, strA0t7, strA0t4, strA0t8, c118275hOAzx.getIntValue(808648216) / 100.0f, c118275hOAzx.getIntValue(1820403741));
                            }
                            strA0t5 = c118275hOAzx.A0t(-631523749);
                            if (strA0t5 != null && strA0t5.length() != 0) {
                                C29T c29t2 = C29T.A0A;
                                C29V c29v = C29V.A0B;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                C29Y c29y3 = C29X.A02;
                                c26uA002.A2P(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(C0RG.A0A, 0, C18O.A05(EnumC45451zD.A09)), 0, AbstractC165627oS.A0C()), C0RG.A0D, 0, C18O.A05(EnumC45451zD.A07)), null, EnumC49722Gy.A04, c29v, null, c29t2, migColorScheme, null, strA0t5, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA0Q, false, zA0Q, false, false, false, false));
                            }
                            c26t = c26uA00.A00;
                        }
                        c26uA002.A2U();
                        strA0t2 = c118275hOAzx.A0t(827944280);
                        if (strA0t2 != null) {
                            strA0t12 = c118275hOAzx.A0t(-1089964623);
                            if (strA0t12 == null) {
                            }
                            strA0t13 = c118275hOAzx.A0t(1536998139);
                            if (strA0t13 == null) {
                            }
                            strA0t14 = c118275hOAzx.A0t(393137075);
                            if (strA0t14 == null) {
                            }
                            XmaBodyExtraImplementation.A00(fbUserSession, c26uA002, c41681s6, migColorScheme, strA0t12, strA0t13, strA0t2, strA0t14, c118275hOAzx.getIntValue(808648214) / 100.0f, c118275hOAzx.getIntValue(1820403739));
                        }
                        strA0t3 = c118275hOAzx.A0t(827944281);
                        if (strA0t3 != null) {
                            strA0t9 = c118275hOAzx.A0t(-1089964622);
                            if (strA0t9 == null) {
                            }
                            strA0t10 = c118275hOAzx.A0t(1536998140);
                            if (strA0t10 == null) {
                            }
                            strA0t11 = c118275hOAzx.A0t(393137076);
                            if (strA0t11 == null) {
                            }
                            XmaBodyExtraImplementation.A00(fbUserSession, c26uA002, c41681s6, migColorScheme, strA0t9, strA0t10, strA0t3, strA0t11, c118275hOAzx.getIntValue(808648215) / 100.0f, c118275hOAzx.getIntValue(1820403740));
                        }
                        strA0t4 = c118275hOAzx.A0t(827944282);
                        if (strA0t4 != null) {
                            strA0t6 = c118275hOAzx.A0t(-1089964621);
                            if (strA0t6 == null) {
                            }
                            strA0t7 = c118275hOAzx.A0t(1536998141);
                            if (strA0t7 == null) {
                            }
                            strA0t8 = c118275hOAzx.A0t(393137077);
                            if (strA0t8 == null) {
                            }
                            XmaBodyExtraImplementation.A00(fbUserSession, c26uA002, c41681s6, migColorScheme, strA0t6, strA0t7, strA0t4, strA0t8, c118275hOAzx.getIntValue(808648216) / 100.0f, c118275hOAzx.getIntValue(1820403741));
                        }
                        strA0t5 = c118275hOAzx.A0t(-631523749);
                        if (strA0t5 != null) {
                            C29T c29t22 = C29T.A0A;
                            C29V c29v2 = C29V.A0B;
                            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                            C29Y c29y32 = C29X.A02;
                            c26uA002.A2P(new C2H1(alignment2, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(C0RG.A0A, 0, C18O.A05(EnumC45451zD.A09)), 0, AbstractC165627oS.A0C()), C0RG.A0D, 0, C18O.A05(EnumC45451zD.A07)), null, EnumC49722Gy.A04, c29v2, null, c29t22, migColorScheme, null, strA0t5, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA0Q, false, zA0Q, false, false, false, false));
                        }
                        c26t = c26uA00.A00;
                    }
                    return c26t;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    public static C26T A03(C183158je c183158je, C41681s6 c41681s6, C1YE c1ye, MigColorScheme migColorScheme, AtomicInteger atomicInteger) {
        C1GB c1gbA01;
        C1GB c56822gc;
        C26T c26t;
        try {
            atomicInteger.getAndIncrement();
            c1ye.A04("messaging.events.xma.bodyextra.EventsXMABodyExtraImplementation", "createComponent");
            try {
                try {
                    EventsXMABodyExtraImplementation eventsXMABodyExtraImplementation = c183158je.A00;
                    boolean zA0Q = C24750yX.A0Q(0, c41681s6, migColorScheme);
                    C118275hO c118275hOAzx = eventsXMABodyExtraImplementation.A02.Azx();
                    if (c118275hOAzx == null) {
                        c26t = null;
                    } else {
                        C26u c26uA00 = A00(c41681s6);
                        C26u c26uA002 = A5k.A00(c41681s6);
                        String strA0t = c118275hOAzx.A0t(1015015152);
                        if (strA0t == null || strA0t.length() == 0) {
                            C273418w.A06(eventsXMABodyExtraImplementation.A01).DBI("EXTRA_BODY_XMA", "Events extra body xma must have title");
                            c1gbA01 = null;
                        } else {
                            c1gbA01 = A5k.A01(null, null, migColorScheme, strA0t, null);
                        }
                        c26uA002.A2P(c1gbA01);
                        String strA0t2 = c118275hOAzx.A0t(147991185);
                        C1GB c1gbA02 = null;
                        if (strA0t2 == null || strA0t2.length() == 0) {
                            C273418w.A06(eventsXMABodyExtraImplementation.A01).DBI("EXTRA_BODY_XMA", "Events extra body xma must have subtitle");
                        } else {
                            c1gbA02 = A5k.A02(null, migColorScheme, strA0t2);
                        }
                        c26uA002.A2P(c1gbA02);
                        FbUserSession fbUserSession = eventsXMABodyExtraImplementation.A00;
                        String strA0t3 = c118275hOAzx.A0t(-1816148047);
                        if (strA0t3 == null || strA0t3.length() == 0) {
                            String strA0t4 = c118275hOAzx.A0t(1422522263);
                            c56822gc = null;
                            if (strA0t4 != null && strA0t4.length() != 0) {
                                C56812gb c56812gb = new C56812gb(null, A5k.A03(strA0t4));
                                Float fValueOf = Float.valueOf(24.0f);
                                C29Y c29y = C29X.A02;
                                c56822gc = new C56822gc(fbUserSession, C61682qx.A00(C61692qy.A01(null, C0RG.A00, C28u.CENTER, zA0Q ? 1 : 0), C0RG.A0A, 0, C18O.A05(EnumC45451zD.A05)), migColorScheme, c56812gb, fValueOf, null, null, null, 11, 0, zA0Q, false);
                            }
                        } else {
                            String strA0t5 = c118275hOAzx.A0t(1422522263);
                            if (strA0t5 == null || strA0t5.length() == 0) {
                                c56822gc = null;
                            } else {
                                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                                AbstractC93744aC.A1E(anonymousClass273A01, enumC45451zD);
                                anonymousClass273A01.A2Q(C28u.CENTER);
                                anonymousClass273A01.A2P(new C56822gc(fbUserSession, null, migColorScheme, new C56812gb(null, A5k.A03(strA0t5)), Float.valueOf(24.0f), null, null, null, 3, 0, zA0Q, false));
                                String strA0t6 = c118275hOAzx.A0t(-1816148047);
                                C29T c29t = C29T.A04;
                                C29V c29v = C29V.A0B;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                C29Y c29y2 = C29X.A02;
                                anonymousClass273A01.A2P(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(null, C0RG.A1G, 0, C18O.A05(enumC45451zD)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA0t6, null, null, 1.0f, Float.MAX_VALUE, zA0Q ? 1 : 0, zA0Q, false, zA0Q, false, false, false, false));
                                c56822gc = anonymousClass273A01.A00;
                            }
                        }
                        c26uA002.A2P(c56822gc);
                        c26uA00.A2O(c26uA002);
                        c26t = c26uA00.A00;
                    }
                    return c26t;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x006f A[Catch: Exception -> 0x0074, all -> 0x0107, TryCatch #3 {Exception -> 0x0074, blocks: (B:100:0x001e, B:102:0x0026, B:110:0x0040, B:112:0x004c, B:114:0x0052, B:116:0x005b, B:118:0x0063, B:120:0x0071, B:119:0x006f, B:103:0x002b, B:105:0x0031, B:107:0x0035, B:108:0x003a), top: B:183:0x001e, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0095 A[Catch: all -> 0x0133, TRY_ENTER, TryCatch #0 {all -> 0x0133, blocks: (B:97:0x0010, B:99:0x0014, B:124:0x007a, B:126:0x0082, B:164:0x0108, B:166:0x0110, B:167:0x0116, B:127:0x0088, B:131:0x0095, B:133:0x0099, B:168:0x0117, B:170:0x011f, B:160:0x00fe, B:171:0x0125, B:100:0x001e, B:102:0x0026, B:110:0x0040, B:112:0x004c, B:114:0x0052, B:116:0x005b, B:118:0x0063, B:120:0x0071, B:119:0x006f, B:103:0x002b, B:105:0x0031, B:107:0x0035, B:108:0x003a, B:122:0x0075, B:123:0x0079, B:134:0x00a3, B:136:0x00ab, B:146:0x00c8, B:148:0x00d4, B:150:0x00da, B:152:0x00e3, B:154:0x00eb, B:155:0x00f6, B:137:0x00b0, B:139:0x00b6, B:141:0x00ba, B:142:0x00bf, B:157:0x00fa, B:158:0x00fc), top: B:180:0x0010, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C26T A04(C183148jd c183148jd, C41681s6 c41681s6, MigColorScheme migColorScheme) {
        Object obj;
        Object obj2;
        long j;
        boolean zA00;
        Boolean bool;
        Object obj3;
        C118285hP c118285hPA11;
        String strA0t;
        boolean zA0F;
        boolean zA002;
        Boolean bool2;
        Object obj4;
        C118285hP c118285hPA0y;
        String strA0t2;
        C183158je c183158je = c183148jd.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c183158je.A0B;
        c1ye.A05("messaging.xma.template.bodyextra.GenericXmaBodyExtraSpec", "createComponent");
        try {
            if (c183158je.A04 == null) {
                atomicInteger.getAndIncrement();
                c1ye.A02("messaging.events.xma.bodyextra.EventsXMABodyExtraImplementation");
                try {
                    try {
                        Boolean boolBZU = c183158je.A09.BZU("com.facebook.messaging.events.plugins.xma.EventsXmaKillSwitch");
                        if (boolBZU != null) {
                            zA002 = boolBZU.booleanValue();
                        } else {
                            int i = C1Y5.A00;
                            zA002 = (AbstractC183178jg.A00 != i || (bool2 = AbstractC183178jg.A01) == null) ? AbstractC183178jg.A00(c1ye, atomicInteger, i) : bool2.booleanValue();
                        }
                        if (zA002) {
                            InterfaceC22305AjS interfaceC22305AjS = c183158je.A0A;
                            C24750yX.A0G(interfaceC22305AjS, 0);
                            C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
                            if (c118275hOAzx == null || (c118285hPA0y = c118275hOAzx.A0y()) == null || (strA0t2 = c118285hPA0y.A0t(3575610)) == null || !AbstractC18130li.A0V(strA0t2, "xma_view_event", false)) {
                                obj4 = C1Y5.A03;
                            } else {
                                c183158je.A00 = new EventsXMABodyExtraImplementation(c183158je.A08, interfaceC22305AjS);
                                obj4 = C1Y5.A02;
                            }
                            c183158je.A04 = obj4;
                            long j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, -1763805368);
                            }
                            obj = c183158je.A04;
                            obj2 = C1Y5.A03;
                            if (obj == obj2) {
                                return A03(c183158je, c41681s6, c1ye, migColorScheme, atomicInteger);
                            }
                            if (c183158je.A07 == null) {
                                atomicInteger.getAndIncrement();
                                c1ye.A02("messaging.xma.template.core.cta.extrabody.XmaBodyExtraImplementation");
                                try {
                                    try {
                                        Boolean boolBZU2 = c183158je.A09.BZU("com.facebook.messaging.xma.template.plugins.core.XmaTemplateCoreKillSwitch");
                                        if (boolBZU2 != null) {
                                            zA00 = boolBZU2.booleanValue();
                                        } else {
                                            int i2 = C1Y5.A00;
                                            zA00 = (AbstractC183128ja.A00 != i2 || (bool = AbstractC183128ja.A01) == null) ? AbstractC183128ja.A00(c1ye, atomicInteger, i2) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            InterfaceC22305AjS interfaceC22305AjS2 = c183158je.A0A;
                                            C24750yX.A0G(interfaceC22305AjS2, 0);
                                            C118275hO c118275hOAzx2 = interfaceC22305AjS2.Azx();
                                            if (c118275hOAzx2 == null || (c118285hPA11 = c118275hOAzx2.A11()) == null || (strA0t = c118285hPA11.A0t(3575610)) == null || !AbstractC18130li.A0V(strA0t, "xma_poll", false)) {
                                                obj3 = obj2;
                                            } else {
                                                c183158je.A03 = new XmaBodyExtraImplementation(c183158je.A08, interfaceC22305AjS2);
                                                obj3 = C1Y5.A02;
                                            }
                                            c183158je.A07 = obj3;
                                            long j3 = c1ye.A00;
                                            if (Systrace.A0F(j3)) {
                                                C0CT.A00(j3, -1763805368);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                    }
                                } catch (Exception e) {
                                    c183158je.A07 = obj2;
                                    throw e;
                                }
                            }
                            return c183158je.A07 != obj2 ? A02(c183158je, c41681s6, c1ye, migColorScheme, atomicInteger) : A01(c183158je, c41681s6, c1ye, migColorScheme, obj2, atomicInteger);
                        }
                    } catch (Exception e2) {
                        c183158je.A04 = C1Y5.A03;
                        throw e2;
                    }
                } finally {
                    th = th;
                    if (!zA0F) {
                    }
                }
            } else {
                obj = c183158je.A04;
                obj2 = C1Y5.A03;
                if (obj == obj2) {
                }
            }
            C0CT.A00(j, -1763805368);
            throw th;
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }
}

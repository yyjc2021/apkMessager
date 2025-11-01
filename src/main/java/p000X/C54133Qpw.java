package p000X;

import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Qpw */
/* loaded from: classes10.dex */
public final class C54133Qpw implements Handler.Callback {

    /* renamed from: $t */
    public final int f3134$t;
    public final Object A00;

    public C54133Qpw(Object obj, int i) {
        this.f3134$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:464:0x03f8 A[Catch: all -> 0x0452, TryCatch #3 {all -> 0x0452, blocks: (B:294:0x000d, B:295:0x0015, B:297:0x0019, B:299:0x001d, B:301:0x0027, B:303:0x003a, B:305:0x004e, B:307:0x0056, B:308:0x005c, B:310:0x007e, B:484:0x044d, B:460:0x03dd, B:462:0x03f0, B:464:0x03f8, B:475:0x0429, B:311:0x0084, B:312:0x008a, B:314:0x008e, B:336:0x00ff, B:338:0x0107, B:380:0x0266, B:344:0x0131, B:346:0x0139, B:388:0x0289, B:347:0x0158, B:348:0x015e, B:350:0x0163, B:352:0x0172, B:377:0x024d, B:379:0x0251, B:385:0x0270, B:387:0x0274, B:389:0x028e, B:392:0x0296, B:394:0x029a, B:396:0x029e, B:397:0x02b0, B:399:0x02b6, B:401:0x02be, B:403:0x02c6, B:405:0x02d8, B:407:0x02de, B:409:0x02ea, B:411:0x02ee, B:414:0x02f7, B:416:0x030a, B:417:0x0310, B:418:0x0316, B:419:0x031c, B:420:0x0320, B:422:0x0326, B:423:0x0330, B:425:0x0334, B:426:0x0338, B:428:0x033e, B:430:0x034a, B:431:0x0355, B:434:0x0363, B:442:0x038f, B:444:0x039a, B:446:0x03a1, B:465:0x03fd, B:466:0x0402, B:435:0x036b, B:439:0x037e, B:441:0x038c, B:438:0x0376, B:447:0x03a4, B:448:0x03a6, B:451:0x03b6, B:453:0x03c8, B:455:0x03cc, B:456:0x03cf, B:458:0x03d7, B:450:0x03af, B:467:0x0407, B:469:0x040c, B:471:0x0410, B:472:0x041a, B:474:0x0425, B:477:0x042d, B:479:0x043f, B:481:0x0443, B:483:0x0449, B:485:0x044e, B:315:0x0096, B:317:0x009c, B:319:0x00a3, B:320:0x00b4, B:322:0x00ba, B:324:0x00c7, B:326:0x00cb, B:328:0x00d3, B:331:0x00dd, B:332:0x00e7, B:334:0x00f0, B:333:0x00ec, B:335:0x00f1, B:339:0x0126, B:340:0x012a, B:341:0x012b, B:342:0x012f, B:353:0x0176, B:355:0x017a, B:358:0x01b2, B:359:0x01b6, B:361:0x01bc, B:362:0x01d0, B:363:0x01de, B:365:0x01e4, B:367:0x01f4, B:368:0x0213, B:369:0x021d, B:371:0x0223, B:372:0x022b, B:374:0x022f, B:375:0x0237, B:382:0x026a, B:383:0x026e), top: B:525:0x000d, inners: #0, #2, #4 }] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) throws Throwable {
        boolean z;
        Message messageObtainMessage;
        int i;
        C51764P1g c51764P1g;
        Integer numValueOf;
        C54014Qlp c54014Qlp;
        HashMap mapA0w;
        String str;
        C54014Qlp c54014Qlp2;
        HashMap mapA0w2;
        String str2;
        Handler handler;
        switch (this.f3134$t) {
            case 0:
                z = false;
                if (message.what == 1) {
                    QpY qpY = (QpY) this.A00;
                    if (qpY.A0B) {
                        List list = qpY.A0A;
                        int i2 = message.arg1;
                        if (list != null && i2 < list.size()) {
                            list.get(i2);
                            list.get(0);
                            list.get(AbstractC22353AkE.A05(list, 1));
                            List list2 = qpY.A06.A00;
                            int size = list2.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                ((InterfaceC55694Rmv) list2.get(i3)).Cf7(i2);
                            }
                        }
                    }
                    return true;
                }
                if (message.what == 2) {
                    List list3 = ((QpY) this.A00).A06.A00;
                    int size2 = list3.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        list3.get(i4);
                    }
                    return true;
                }
                return z;
            case 1:
                C54040Qmo c54040Qmo = (C54040Qmo) this.A00;
                z = true;
                if (message.what != 1) {
                    return false;
                }
                List list4 = c54040Qmo.A0A;
                List list5 = c54040Qmo.A09;
                int i5 = message.arg1;
                C54040Qmo.A01(c54040Qmo, c54040Qmo.A05());
                if (list4 != null && list5 != null && i5 < list4.size()) {
                    C8F9 c8f9 = c54040Qmo.A0F;
                    list5.get(AbstractC22353AkE.A05(list5, 1));
                    list4.get(AbstractC22353AkE.A05(list4, 1));
                    List list6 = c8f9.A00;
                    int size3 = list6.size();
                    for (int i6 = 0; i6 < size3; i6++) {
                        ((InterfaceC55694Rmv) list6.get(i6)).Cf7(i5);
                    }
                }
                return z;
            default:
                z = false;
                C24750yX.A0G(message, 0);
                try {
                    C54033Qme c54033Qme = (C54033Qme) this.A00;
                    switch (message.what) {
                        case 1:
                            C54014Qlp c54014Qlp3 = c54033Qme.A0E;
                            if (c54014Qlp3 != null && c54033Qme.A00 != 1) {
                                C54014Qlp.A01(c54014Qlp3, C18M.A00(963), null);
                            }
                            c54033Qme.A00 = 1;
                            Handler handler2 = c54033Qme.A0D;
                            if (!handler2.hasMessages(2)) {
                                messageObtainMessage = handler2.obtainMessage(2);
                                messageObtainMessage.sendToTarget();
                                return false;
                            }
                            return z;
                        case 2:
                            int i7 = c54033Qme.A00;
                            i = 2;
                            if ((i7 == 2 || i7 == 1) && c54033Qme.A01 != 0) {
                                if (!c54033Qme.A0B) {
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    Map map = c54033Qme.A0L;
                                    Iterator itA0z = C18N.A0z(C18N.A0y(map.keySet()));
                                    while (itA0z.hasNext()) {
                                        String strA0h = AnonymousClass001.A0h(itA0z);
                                        Map map2 = c54033Qme.A09;
                                        if (map2 == null || (c51764P1g = (C51764P1g) map2.get(strA0h)) == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (c51764P1g.A05(TimeUnit.MICROSECONDS, c54033Qme.A03, c54033Qme.A08.A0E.A2H())) {
                                            C54044Qmv c54044Qmv = c54033Qme.A08.A0C;
                                            if (c54044Qmv == null || (numValueOf = Integer.valueOf(c54044Qmv.A05(PfR.A02, strA0h))) == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            if (c54033Qme.A00 != 2 || c54033Qme.A0A.contains(numValueOf)) {
                                                QOL qol = c54033Qme.A0F;
                                                C24750yX.A0F(strA0h);
                                                C24750yX.A0G(strA0h, 0);
                                                qol.A01.AQh(strA0h);
                                                InterfaceC56028RuZ interfaceC56028RuZA00 = C54033Qme.A00(c54033Qme, strA0h);
                                                if (interfaceC56028RuZA00 != null) {
                                                    interfaceC56028RuZA00.AMu(c54033Qme.A03);
                                                }
                                            }
                                        }
                                    }
                                    Iterator it = arrayListA0t.iterator();
                                    while (it.hasNext()) {
                                        ((Future) it.next()).get();
                                    }
                                    Map map3 = c54033Qme.A09;
                                    if (map3 != null) {
                                        Iterator itA12 = AnonymousClass001.A12(map3);
                                        while (itA12.hasNext()) {
                                            String str3 = (String) AbstractC50864Ofz.A0x(itA12);
                                            if (!map.containsKey(str3)) {
                                                QOL qol2 = c54033Qme.A0F;
                                                C24750yX.A0G(str3, 0);
                                                qol2.A01.AOV(str3);
                                            }
                                        }
                                    }
                                    int i8 = c54033Qme.A00;
                                    QOL qol3 = c54033Qme.A0F;
                                    long j = c54033Qme.A03;
                                    C54044Qmv c54044Qmv2 = qol3.A04.A0C;
                                    if (i8 == 2) {
                                        if (c54044Qmv2 == null) {
                                            throw AnonymousClass001.A0P("MediaComposition cannot be null");
                                        }
                                        qol3.A01.warmup(qol3.A05, j);
                                    } else {
                                        if (c54044Qmv2 == null) {
                                            throw AnonymousClass001.A0P("MediaComposition cannot be null");
                                        }
                                        qol3.A00 = qol3.A01.process(qol3.A05, j);
                                        QQH qqh = qol3.A03;
                                        if (qqh != null) {
                                            qqh.A02(j);
                                        }
                                    }
                                    long j2 = c54033Qme.A03 + c54033Qme.A0C;
                                    c54033Qme.A03 = j2;
                                    AbstractC53766Qae abstractC53766Qae = c54033Qme.A07;
                                    if (abstractC53766Qae == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    abstractC53766Qae.A01(j2);
                                    AbstractC53766Qae abstractC53766Qae2 = c54033Qme.A06;
                                    if (abstractC53766Qae2 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    abstractC53766Qae2.A01(j2);
                                }
                                QOL qol4 = c54033Qme.A0F;
                                try {
                                    qol4.A02.Cj9(qol4.A00);
                                } catch (Exception e) {
                                    C18960nH.A0H("MediaAccuracyAudioCapture", "Exception while saving audio bytes for media accuracy. Skipping.", e);
                                }
                                c54033Qme.A0B = !(!qol4.A00.hasRemaining());
                                if (!C54033Qme.A04(c54033Qme)) {
                                    QQH qqh2 = qol4.A03;
                                    if (qqh2 != null) {
                                        qqh2.A01();
                                    }
                                    if (qol4.A02.DAt()) {
                                        c54033Qme.A0D.removeMessages(2);
                                        return false;
                                    }
                                }
                                handler = c54033Qme.A0D;
                                if (!handler.hasMessages(i)) {
                                    messageObtainMessage = handler.obtainMessage(i);
                                    messageObtainMessage.sendToTarget();
                                    return false;
                                }
                            }
                            return z;
                        case 3:
                            long jNanoTime = System.nanoTime();
                            try {
                                C54044Qmv c54044Qmv3 = c54033Qme.A05;
                                if (c54044Qmv3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                InterfaceC56077RvR interfaceC56077RvR = c54033Qme.A0G;
                                boolean zA2I = c54033Qme.A08.A0E.A2I();
                                PfR pfR = PfR.A02;
                                c54033Qme.A02 = Math.max(AbstractC54082QoB.A03(interfaceC56077RvR, pfR, c54044Qmv3, zA2I), AbstractC54082QoB.A03(interfaceC56077RvR, PfR.A05, c54044Qmv3, zA2I));
                                C54044Qmv.A03(c54044Qmv3);
                                HashMap map4 = (HashMap) c54044Qmv3.A02.get(pfR);
                                HashMap map5 = (HashMap) c54044Qmv3.A03.get(pfR);
                                HashMap mapA0w3 = AnonymousClass001.A0w();
                                if (map4 != null && map5 != null) {
                                    Iterator itA10 = AnonymousClass001.A10(map4);
                                    while (itA10.hasNext()) {
                                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                        mapA0w3.put(entryA13.getKey(), map5.get(entryA13.getValue()));
                                    }
                                }
                                c54033Qme.A01 = mapA0w3.size();
                                LinkedHashMap linkedHashMapA10 = C18N.A10();
                                Iterator itA102 = AnonymousClass001.A10(mapA0w3);
                                while (itA102.hasNext()) {
                                    Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                                    Object key = entryA132.getKey();
                                    C53778Qax c53778Qax = (C53778Qax) entryA132.getValue();
                                    if (c53778Qax != null) {
                                        long jA00 = AbstractC54082QoB.A00(null, interfaceC56077RvR, c53778Qax, c54033Qme.A08.A0E.A2I());
                                        long j3 = c53778Qax.A00;
                                        linkedHashMapA10.put(key, new C51764P1g(TimeUnit.MICROSECONDS, j3, j3 + jA00));
                                    }
                                }
                                c54033Qme.A09 = linkedHashMapA10;
                                HashMap mapA0w4 = AnonymousClass001.A0w();
                                Iterator itA103 = AnonymousClass001.A10(linkedHashMapA10);
                                while (itA103.hasNext()) {
                                    AbstractC93754aD.A1P(mapA0w4, AnonymousClass001.A13(itA103));
                                }
                                c54033Qme.A07 = new C51850P6h(c54033Qme, c54033Qme.A08.A0E, mapA0w4, c54033Qme instanceof P66 ? c54033Qme.A08.A0E.A0G() : 0L);
                                C54033Qme.A02(c54033Qme);
                                c54014Qlp2 = c54033Qme.A0E;
                                if (c54014Qlp2 != null) {
                                    long millis = TimeUnit.NANOSECONDS.toMillis(AbstractC50863Ofy.A0J(jNanoTime));
                                    mapA0w2 = AnonymousClass001.A0w();
                                    AbstractC44810L6p.A1N("latency_ms", mapA0w2, millis);
                                    str2 = "audio_pipeline_prepare";
                                    C54014Qlp.A01(c54014Qlp2, str2, mapA0w2);
                                    return false;
                                }
                                return z;
                            } catch (Throwable th) {
                                th = th;
                                c54014Qlp = c54033Qme.A0E;
                                if (c54014Qlp == null) {
                                    throw th;
                                }
                                long millis2 = TimeUnit.NANOSECONDS.toMillis(AbstractC50863Ofy.A0J(jNanoTime));
                                mapA0w = AnonymousClass001.A0w();
                                AbstractC44810L6p.A1N("latency_ms", mapA0w, millis2);
                                str = "audio_pipeline_prepare";
                                C54014Qlp.A01(c54014Qlp, str, mapA0w);
                                throw th;
                            }
                        case 4:
                            Object obj = message.obj;
                            if (obj == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            long jA08 = AbstractC93734aB.A08(obj);
                            long jNanoTime2 = System.nanoTime();
                            try {
                                c54033Qme.A03 = jA08;
                                AbstractC53766Qae abstractC53766Qae3 = c54033Qme.A07;
                                if (abstractC53766Qae3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                abstractC53766Qae3.A01(jA08);
                                AbstractC53766Qae abstractC53766Qae4 = c54033Qme.A06;
                                if (abstractC53766Qae4 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                abstractC53766Qae4.A01(jA08);
                                Iterator itA0z2 = C18N.A0z(C18N.A0y(c54033Qme.A0L.keySet()));
                                while (itA0z2.hasNext()) {
                                    String strA0h2 = AnonymousClass001.A0h(itA0z2);
                                    C24750yX.A0F(strA0h2);
                                    InterfaceC56028RuZ interfaceC56028RuZA002 = C54033Qme.A00(c54033Qme, strA0h2);
                                    if (interfaceC56028RuZA002 != null) {
                                        C54044Qmv c54044Qmv4 = c54033Qme.A05;
                                        if (c54044Qmv4 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        C53778Qax c53778QaxA08 = c54044Qmv4.A08(PfR.A02, strA0h2);
                                        if (c53778QaxA08 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        long j4 = c53778QaxA08.A00;
                                        if (j4 < 0) {
                                            j4 = 0;
                                        }
                                        interfaceC56028RuZA002.CuX(Math.max(jA08 - j4, 0L));
                                    }
                                }
                                c54033Qme.A0B = false;
                                QOL qol5 = c54033Qme.A0F;
                                qol5.A02.flush();
                                qol5.A00.clear();
                                long jA0J = AbstractC50863Ofy.A0J(jNanoTime2);
                                c54014Qlp2 = c54033Qme.A0E;
                                if (c54014Qlp2 != null) {
                                    long millis3 = TimeUnit.MICROSECONDS.toMillis(jA08);
                                    long millis4 = TimeUnit.NANOSECONDS.toMillis(jA0J);
                                    mapA0w2 = AnonymousClass001.A0w();
                                    AbstractC44810L6p.A1N("target_position_ms", mapA0w2, millis3);
                                    AbstractC44810L6p.A1N("latency_ms", mapA0w2, millis4);
                                    str2 = "audio_pipeline_seek";
                                    C54014Qlp.A01(c54014Qlp2, str2, mapA0w2);
                                    return false;
                                }
                                return z;
                            } catch (Throwable th2) {
                                th = th2;
                                long jA0J2 = AbstractC50863Ofy.A0J(jNanoTime2);
                                c54014Qlp = c54033Qme.A0E;
                                if (c54014Qlp == null) {
                                    throw th;
                                }
                                long millis5 = TimeUnit.MICROSECONDS.toMillis(jA08);
                                long millis6 = TimeUnit.NANOSECONDS.toMillis(jA0J2);
                                mapA0w = AnonymousClass001.A0w();
                                AbstractC44810L6p.A1N("target_position_ms", mapA0w, millis5);
                                AbstractC44810L6p.A1N("latency_ms", mapA0w, millis6);
                                str = "audio_pipeline_seek";
                                C54014Qlp.A01(c54014Qlp, str, mapA0w);
                                throw th;
                            }
                        case 5:
                            C54033Qme.A01(c54033Qme);
                            return false;
                        case 6:
                            if (c54033Qme.A00 == 1) {
                                c54033Qme.A00 = 0;
                                QOL qol6 = c54033Qme.A0F;
                                qol6.A02.flush();
                                qol6.A00.clear();
                                return false;
                            }
                            return z;
                        case 7:
                            Object obj2 = message.obj;
                            if (obj2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C54033Qme.A03(c54033Qme, (Throwable) obj2);
                            return false;
                        case 8:
                            C54044Qmv c54044Qmv5 = (C54044Qmv) message.obj;
                            c54033Qme.A08 = QZ6.A00(c54044Qmv5, c54033Qme.A08);
                            c54033Qme.A05 = c54044Qmv5;
                            C54033Qme.A02(c54033Qme);
                            return false;
                        case 9:
                            Object obj3 = message.obj;
                            if (obj3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Pair pair = (Pair) obj3;
                            C24750yX.A0G(pair, 0);
                            i = 2;
                            if (c54033Qme.A00 != 2) {
                                c54033Qme.A00 = 2;
                                c54033Qme.A0A = (Set) pair.first;
                                long jA06 = AbstractC50864Ofz.A06(pair);
                                if (jA06 > 0) {
                                    int iIntValue = ((Integer[]) c54033Qme.A0A.toArray(new Integer[0]))[0].intValue();
                                    C54044Qmv c54044Qmv6 = c54033Qme.A05;
                                    if (c54044Qmv6 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    C53778Qax c53778QaxA07 = c54044Qmv6.A07(PfR.A02, iIntValue);
                                    if (c53778QaxA07 != null) {
                                        C52891PvD c52891PvDA0e = AbstractC50864Ofz.A0e(c53778QaxA07.A04, 0);
                                        try {
                                            InterfaceC56077RvR interfaceC56077RvR2 = c54033Qme.A0G;
                                            boolean zA2I2 = c54033Qme.A08.A0E.A2I();
                                            C24750yX.A0G(c52891PvDA0e, 0);
                                            jA06 = Math.min(AbstractC54082QoB.A01(null, interfaceC56077RvR2, c52891PvDA0e, zA2I2), TimeUnit.SECONDS.toMicros(jA06));
                                        } catch (IOException unused) {
                                            jA06 = 0;
                                        }
                                    }
                                }
                                c54033Qme.A04 = new C51764P1g(TimeUnit.MICROSECONDS, 0L, jA06);
                                if (C54033Qme.A04(c54033Qme)) {
                                    handler = c54033Qme.A0D;
                                    if (!handler.hasMessages(i)) {
                                    }
                                }
                            }
                            return z;
                        default:
                            return false;
                    }
                } catch (Throwable th3) {
                    C54033Qme.A03((C54033Qme) this.A00, th3);
                    return false;
                }
        }
    }
}

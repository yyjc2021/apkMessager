package p000X;

import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2e6 */
/* loaded from: classes2.dex */
public final class C55592e6 {
    public static final C08060Dl A0N;
    public int A00;
    public int A01;
    public String A02;
    public List A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public String A08;
    public String A09;
    public final FbUserSession A0A;
    public final C55602e7 A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final Map A0H;
    public final Set A0I;
    public final Set A0J;
    public final C273418w A0K;
    public final Set A0L;
    public final boolean A0M;
    public static final Set A0O = new HashSet(AbstractC16250gj.A1H("cold_start", "login", "tap_top_jewel_bar", "tap_search_bar", "tap_system_tray_notification", "tap_lockscreen_notification", "from_other_app", "tab_swipe"));
    public static final Set A0Q = new HashSet(AbstractC16250gj.A1H("tap_top_jewel_bar", "tab_swipe"));
    public static final Set A0P = new HashSet(AbstractC16250gj.A1H("cold_start", "tap_top_jewel_bar", "tap_search_bar", "tap_search_result", "tap_bookmark", "tap_system_tray_notification", "tap_lockscreen_notification", "tap_notification_jewel", "from_other_app", "tab_swipe"));

    static {
        C08060Dl c08060Dl = new C08060Dl(1);
        Collections.addAll(c08060Dl, "AttributionIdV2ManagerListenerManager");
        A0N = c08060Dl;
    }

    public C55592e6(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0A = fbUserSession;
        this.A0E = C273518x.A00(65727);
        this.A0F = C273518x.A00(67713);
        this.A0K = C273518x.A00(131089);
        this.A0G = C273318u.A00(66216);
        this.A0D = C273518x.A00(67636);
        this.A0B = new AbstractC62972t5() { // from class: X.2e7
            public C55602e7() {
            }
        };
        Set setA0A = AbstractC272018e.A0A(16456);
        C24750yX.A0C(setA0A);
        this.A0L = setA0A;
        this.A0C = C273518x.A00(131160);
        this.A03 = new LinkedList();
        this.A0H = new HashMap();
        this.A0J = new HashSet();
        this.A01 = 10;
        this.A00 = 50;
        this.A0M = true;
        this.A05 = 60;
        this.A04 = 200;
        this.A06 = 200;
        this.A07 = 200;
        Iterator it = setA0A.iterator();
        while (it.hasNext()) {
            A0D((C1736088u) it.next());
        }
        this.A05 = (int) ((MobileConfigUnsafeContext) A01()).AxI(72620763035140181L);
        this.A04 = (int) ((MobileConfigUnsafeContext) A01()).AxI(72620763035271255L);
        this.A06 = (int) ((MobileConfigUnsafeContext) A01()).AxI(72620763035205718L);
        this.A07 = (int) ((MobileConfigUnsafeContext) A01()).AxI(72620763035336792L);
        this.A0I = C2e8.A01;
    }

    public static final C55742eN A00(C55742eN c55742eN, String str) {
        C24750yX.A0G(c55742eN, 0);
        Integer num = c55742eN.A02;
        String str2 = c55742eN.A06;
        String str3 = c55742eN.A08;
        Integer num2 = c55742eN.A01;
        String str4 = c55742eN.A0A;
        Long l = c55742eN.A03;
        String str5 = c55742eN.A05;
        List list = c55742eN.A0C;
        String str6 = c55742eN.A07;
        List list2 = c55742eN.A0B;
        return new C55742eN(c55742eN.A00, num, num2, l, str2, str3, str, str4, str5, str6, c55742eN.A04, list, list2);
    }

    private final C4A5 A01() {
        return (C4A5) this.A0K.A00.get();
    }

    public static final String A02(String str, int i) {
        return (str == null || str.length() <= i || i < 1) ? str : C0CQ.A02(str, i);
    }

    private synchronized String A03(List list) {
        String string;
        String string2;
        C24750yX.A0G(list, 0);
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C55742eN c55742eN = (C55742eN) it.next();
            String str = c55742eN.A06;
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            String str2 = c55742eN.A08;
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            String str3 = c55742eN.A09;
            if (str3 == null) {
                str3 = "";
            }
            sb.append(str3);
            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            String str4 = c55742eN.A0A;
            if (str4 == null) {
                str4 = "";
            }
            sb.append(str4);
            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            Object obj = c55742eN.A01;
            if (obj == null) {
                obj = "";
            }
            sb.append(obj);
            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            Set set = AbstractC55722eL.A00;
            Long l = c55742eN.A03;
            String strA00 = c55742eN.A05;
            if (l != null) {
                strA00 = AbstractC33004Fhf.A00(l.toString(), strA00);
            }
            if (strA00 == null) {
                strA00 = "";
            }
            sb.append(strA00);
            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            List list2 = c55742eN.A0C;
            if (list2 == null) {
                string2 = "";
            } else {
                StringBuilder sb2 = new StringBuilder();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it2);
                    if (strA0h != null) {
                        sb2.append(strA0h);
                        sb2.append("#");
                    }
                }
                int length = sb2.length() - 1;
                if (sb2.length() > 0 && sb2.charAt(length) == '#') {
                    sb2.deleteCharAt(length);
                }
                string2 = sb2.toString();
                C24750yX.A0C(string2);
            }
            sb.append(string2);
            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            String str5 = c55742eN.A07;
            if (str5 == null) {
                str5 = "";
            }
            sb.append(str5);
            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            String str6 = c55742eN.A04;
            if (str6 == null) {
                str6 = "";
            }
            sb.append(str6);
            sb.append(";");
        }
        int length2 = sb.length() - 1;
        if (sb.length() > 0 && sb.charAt(length2) == ';') {
            sb.deleteCharAt(length2);
        }
        string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }

    private final synchronized List A04(ZonePolicy zonePolicy) {
        List list;
        int size = this.A03.size();
        int i = this.A01;
        if (size > i) {
            LinkedList linkedListA11 = C18N.A11();
            int i2 = size - 1;
            int i3 = 0;
            while (i2 >= 0) {
                C55742eN c55742eN = (C55742eN) this.A03.get(i2);
                if (i2 == 0 || i2 == i2 || size - i3 <= i || A0P.contains(c55742eN.A09)) {
                    linkedListA11.add(0, ((C55742eN) this.A03.get(i2)).A00(zonePolicy));
                } else {
                    i3++;
                }
                i2--;
            }
            int size2 = linkedListA11.size();
            list = linkedListA11;
            if (size2 > i) {
                C55742eN c55742eN2 = (C55742eN) linkedListA11.get(size2 - 1);
                LinkedList linkedList = new LinkedList(linkedListA11.subList(0, i - 1));
                linkedList.add(c55742eN2.A00(zonePolicy));
                list = linkedList;
            }
        } else {
            list = this.A03;
        }
        return list;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r30v0 X.2e6) */
    public static final synchronized void A05(C55592e6 c55592e6, String str) {
        synchronized (c55592e6) {
            boolean zEquals = "foreground".equals(str);
            if (!zEquals || !((MobileConfigUnsafeContext) c55592e6.A01()).Ac4(72339288059085345L)) {
                int size = c55592e6.A03.size();
                for (int i = 0; i < size; i++) {
                    C55742eN c55742eN = (C55742eN) c55592e6.A03.get(i);
                    String str2 = zEquals ? c55742eN.A09 : str;
                    String str3 = c55592e6.A09;
                    boolean zAc4 = ((MobileConfigUnsafeContext) c55592e6.A01()).Ac4(72339288059150882L);
                    C24750yX.A0G(c55742eN, 0);
                    Integer num = c55742eN.A02;
                    String str4 = c55742eN.A06;
                    String str5 = c55742eN.A08;
                    Integer num2 = c55742eN.A01;
                    Long l = c55742eN.A03;
                    String str6 = c55742eN.A05;
                    List list = c55742eN.A0C;
                    c55592e6.A03.set(i, new C55742eN(c55742eN.A00, num, num2, l, str4, str5, str2, str3, str6, c55742eN.A07, zAc4 ? str3 : c55742eN.A04, list, c55742eN.A0B));
                }
            }
        }
    }

    private final synchronized void A06(String str) {
        C55742eN c55742eN = (C55742eN) this.A03.get(0);
        List list = this.A03;
        C24750yX.A0G(c55742eN, 0);
        Integer num = c55742eN.A02;
        String str2 = c55742eN.A06;
        String str3 = c55742eN.A08;
        String str4 = c55742eN.A09;
        Integer num2 = c55742eN.A01;
        String str5 = c55742eN.A0A;
        Long l = c55742eN.A03;
        String str6 = c55742eN.A05;
        List list2 = c55742eN.A0C;
        List list3 = c55742eN.A0B;
        list.set(0, new C55742eN(c55742eN.A00, num, num2, l, str2, str3, str4, str5, str6, str, c55742eN.A04, list2, list3));
    }

    private final void A07(String str, String str2, long j) {
        String strA0A = A0A();
        this.A08 = strA0A;
        AbstractC55752eO.A00 = strA0A;
        AbstractC55762eP.A00.now();
        if (((MobileConfigUnsafeContext) A01()).Ac4(72339288059609639L)) {
            C1PO c1po = (C1PO) this.A0D.A00.get();
            c1po.A05.A01(new C55772eQ(this.A08, str, str2, j));
        }
        this.A0B.A05(null, A0N, C1E5.A01);
    }

    private final synchronized void A08(List list) {
        C55742eN c55742eN = (C55742eN) this.A03.get(0);
        ArrayList arrayList = new ArrayList();
        List list2 = c55742eN.A0B;
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        List list3 = this.A03;
        Integer num = c55742eN.A02;
        String str = c55742eN.A06;
        String str2 = c55742eN.A08;
        String str3 = c55742eN.A09;
        Integer num2 = c55742eN.A01;
        String str4 = c55742eN.A0A;
        list3.set(0, new C55742eN(c55742eN.A00, num, num2, c55742eN.A03, str, str2, str3, str4, c55742eN.A05, c55742eN.A07, c55742eN.A04, arrayList, list2));
    }

    private final synchronized boolean A09() {
        List list = this.A03;
        C55742eN c55742eN = (C55742eN) list.get(list.size() - 1);
        if (A0O.contains(c55742eN.A09)) {
            this.A03.get(0);
            Long l = c55742eN.A03;
            if (l == null) {
                return false;
            }
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            mobileConfigUnsafeContext.AxI(36595483594656568L);
            Map map = this.A0H;
            if (map.size() >= mobileConfigUnsafeContext.AxI(36595483594656568L)) {
                C273418w.A06(this.A0E).DBI("attribution_id_v2_manager_max_detached_scopes_exceeds_exception", "Too many detached scopes created");
                map.clear();
            }
            map.put(l, new LinkedList(this.A03));
        }
        return true;
    }

    public synchronized String A0A() {
        String strA03;
        strA03 = this.A02;
        if (strA03 == null) {
            strA03 = A03(new ArrayList(A04(null)));
            this.A02 = strA03;
        }
        return strA03;
    }

    public synchronized String A0B(ZonePolicy zonePolicy) {
        String strA03;
        strA03 = this.A02;
        if (strA03 == null) {
            strA03 = A03(AnonymousClass001.A0v(A04(zonePolicy)));
            this.A02 = strA03;
        }
        return strA03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:312:0x02b8, code lost:
    
        if (p000X.AbstractC12100Xa.A15(p000X.AbstractC69473Fw.A00, r46) == false) goto L324;
     */
    /* JADX WARN: Removed duplicated region for block: B:238:0x012a A[Catch: all -> 0x0569, TryCatch #0 {, blocks: (B:231:0x0102, B:233:0x010c, B:244:0x0138, B:246:0x0145, B:248:0x014d, B:250:0x015f, B:361:0x03be, B:363:0x03c6, B:383:0x0481, B:385:0x0495, B:292:0x0209, B:294:0x020f, B:321:0x02d3, B:323:0x02e2, B:236:0x0119, B:238:0x012a), top: B:402:0x0102, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x016a A[LOOP:1: B:248:0x014d->B:254:0x016a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x01c2 A[Catch: all -> 0x056b, TryCatch #1 {, blocks: (B:212:0x0006, B:214:0x009b, B:215:0x00a9, B:217:0x00b9, B:218:0x00cc, B:220:0x00d2, B:222:0x00e2, B:223:0x00ea, B:227:0x00f3, B:230:0x00fc, B:256:0x016d, B:258:0x017e, B:260:0x0186, B:262:0x018a, B:265:0x0197, B:266:0x019e, B:268:0x01a4, B:274:0x01bc, B:276:0x01c2, B:277:0x01c9, B:282:0x01d7, B:284:0x01df, B:287:0x01e7, B:360:0x03ba, B:364:0x0411, B:366:0x041a, B:368:0x042b, B:369:0x0433, B:371:0x0445, B:373:0x044b, B:375:0x045d, B:377:0x0476, B:376:0x046e, B:386:0x04f5, B:388:0x0506, B:390:0x0510, B:392:0x0522, B:394:0x0534, B:291:0x01f8, B:295:0x025a, B:297:0x0268, B:299:0x026e, B:301:0x0276, B:303:0x027e, B:305:0x0288, B:307:0x0290, B:309:0x02a1, B:311:0x02b0, B:324:0x02e6, B:326:0x02ee, B:328:0x02f4, B:330:0x0305, B:332:0x0309, B:338:0x033e, B:340:0x0346, B:344:0x0365, B:346:0x036f, B:347:0x038b, B:349:0x038f, B:353:0x0396, B:355:0x03a7, B:356:0x03ab, B:334:0x030d, B:336:0x031e, B:337:0x0324, B:314:0x02bc, B:316:0x02c4, B:319:0x02cc, B:357:0x03b1, B:359:0x03b7, B:264:0x0190, B:398:0x056a, B:231:0x0102, B:233:0x010c, B:244:0x0138, B:246:0x0145, B:248:0x014d, B:250:0x015f, B:361:0x03be, B:363:0x03c6, B:383:0x0481, B:385:0x0495, B:292:0x0209, B:294:0x020f, B:321:0x02d3, B:323:0x02e2, B:236:0x0119, B:238:0x012a), top: B:404:0x0006, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x01f8 A[Catch: all -> 0x056b, TRY_LEAVE, TryCatch #1 {, blocks: (B:212:0x0006, B:214:0x009b, B:215:0x00a9, B:217:0x00b9, B:218:0x00cc, B:220:0x00d2, B:222:0x00e2, B:223:0x00ea, B:227:0x00f3, B:230:0x00fc, B:256:0x016d, B:258:0x017e, B:260:0x0186, B:262:0x018a, B:265:0x0197, B:266:0x019e, B:268:0x01a4, B:274:0x01bc, B:276:0x01c2, B:277:0x01c9, B:282:0x01d7, B:284:0x01df, B:287:0x01e7, B:360:0x03ba, B:364:0x0411, B:366:0x041a, B:368:0x042b, B:369:0x0433, B:371:0x0445, B:373:0x044b, B:375:0x045d, B:377:0x0476, B:376:0x046e, B:386:0x04f5, B:388:0x0506, B:390:0x0510, B:392:0x0522, B:394:0x0534, B:291:0x01f8, B:295:0x025a, B:297:0x0268, B:299:0x026e, B:301:0x0276, B:303:0x027e, B:305:0x0288, B:307:0x0290, B:309:0x02a1, B:311:0x02b0, B:324:0x02e6, B:326:0x02ee, B:328:0x02f4, B:330:0x0305, B:332:0x0309, B:338:0x033e, B:340:0x0346, B:344:0x0365, B:346:0x036f, B:347:0x038b, B:349:0x038f, B:353:0x0396, B:355:0x03a7, B:356:0x03ab, B:334:0x030d, B:336:0x031e, B:337:0x0324, B:314:0x02bc, B:316:0x02c4, B:319:0x02cc, B:357:0x03b1, B:359:0x03b7, B:264:0x0190, B:398:0x056a, B:231:0x0102, B:233:0x010c, B:244:0x0138, B:246:0x0145, B:248:0x014d, B:250:0x015f, B:361:0x03be, B:363:0x03c6, B:383:0x0481, B:385:0x0495, B:292:0x0209, B:294:0x020f, B:321:0x02d3, B:323:0x02e2, B:236:0x0119, B:238:0x012a), top: B:404:0x0006, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x026e A[Catch: all -> 0x056b, TryCatch #1 {, blocks: (B:212:0x0006, B:214:0x009b, B:215:0x00a9, B:217:0x00b9, B:218:0x00cc, B:220:0x00d2, B:222:0x00e2, B:223:0x00ea, B:227:0x00f3, B:230:0x00fc, B:256:0x016d, B:258:0x017e, B:260:0x0186, B:262:0x018a, B:265:0x0197, B:266:0x019e, B:268:0x01a4, B:274:0x01bc, B:276:0x01c2, B:277:0x01c9, B:282:0x01d7, B:284:0x01df, B:287:0x01e7, B:360:0x03ba, B:364:0x0411, B:366:0x041a, B:368:0x042b, B:369:0x0433, B:371:0x0445, B:373:0x044b, B:375:0x045d, B:377:0x0476, B:376:0x046e, B:386:0x04f5, B:388:0x0506, B:390:0x0510, B:392:0x0522, B:394:0x0534, B:291:0x01f8, B:295:0x025a, B:297:0x0268, B:299:0x026e, B:301:0x0276, B:303:0x027e, B:305:0x0288, B:307:0x0290, B:309:0x02a1, B:311:0x02b0, B:324:0x02e6, B:326:0x02ee, B:328:0x02f4, B:330:0x0305, B:332:0x0309, B:338:0x033e, B:340:0x0346, B:344:0x0365, B:346:0x036f, B:347:0x038b, B:349:0x038f, B:353:0x0396, B:355:0x03a7, B:356:0x03ab, B:334:0x030d, B:336:0x031e, B:337:0x0324, B:314:0x02bc, B:316:0x02c4, B:319:0x02cc, B:357:0x03b1, B:359:0x03b7, B:264:0x0190, B:398:0x056a, B:231:0x0102, B:233:0x010c, B:244:0x0138, B:246:0x0145, B:248:0x014d, B:250:0x015f, B:361:0x03be, B:363:0x03c6, B:383:0x0481, B:385:0x0495, B:292:0x0209, B:294:0x020f, B:321:0x02d3, B:323:0x02e2, B:236:0x0119, B:238:0x012a), top: B:404:0x0006, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x02ee A[Catch: all -> 0x056b, TryCatch #1 {, blocks: (B:212:0x0006, B:214:0x009b, B:215:0x00a9, B:217:0x00b9, B:218:0x00cc, B:220:0x00d2, B:222:0x00e2, B:223:0x00ea, B:227:0x00f3, B:230:0x00fc, B:256:0x016d, B:258:0x017e, B:260:0x0186, B:262:0x018a, B:265:0x0197, B:266:0x019e, B:268:0x01a4, B:274:0x01bc, B:276:0x01c2, B:277:0x01c9, B:282:0x01d7, B:284:0x01df, B:287:0x01e7, B:360:0x03ba, B:364:0x0411, B:366:0x041a, B:368:0x042b, B:369:0x0433, B:371:0x0445, B:373:0x044b, B:375:0x045d, B:377:0x0476, B:376:0x046e, B:386:0x04f5, B:388:0x0506, B:390:0x0510, B:392:0x0522, B:394:0x0534, B:291:0x01f8, B:295:0x025a, B:297:0x0268, B:299:0x026e, B:301:0x0276, B:303:0x027e, B:305:0x0288, B:307:0x0290, B:309:0x02a1, B:311:0x02b0, B:324:0x02e6, B:326:0x02ee, B:328:0x02f4, B:330:0x0305, B:332:0x0309, B:338:0x033e, B:340:0x0346, B:344:0x0365, B:346:0x036f, B:347:0x038b, B:349:0x038f, B:353:0x0396, B:355:0x03a7, B:356:0x03ab, B:334:0x030d, B:336:0x031e, B:337:0x0324, B:314:0x02bc, B:316:0x02c4, B:319:0x02cc, B:357:0x03b1, B:359:0x03b7, B:264:0x0190, B:398:0x056a, B:231:0x0102, B:233:0x010c, B:244:0x0138, B:246:0x0145, B:248:0x014d, B:250:0x015f, B:361:0x03be, B:363:0x03c6, B:383:0x0481, B:385:0x0495, B:292:0x0209, B:294:0x020f, B:321:0x02d3, B:323:0x02e2, B:236:0x0119, B:238:0x012a), top: B:404:0x0006, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x036f A[Catch: all -> 0x056b, TryCatch #1 {, blocks: (B:212:0x0006, B:214:0x009b, B:215:0x00a9, B:217:0x00b9, B:218:0x00cc, B:220:0x00d2, B:222:0x00e2, B:223:0x00ea, B:227:0x00f3, B:230:0x00fc, B:256:0x016d, B:258:0x017e, B:260:0x0186, B:262:0x018a, B:265:0x0197, B:266:0x019e, B:268:0x01a4, B:274:0x01bc, B:276:0x01c2, B:277:0x01c9, B:282:0x01d7, B:284:0x01df, B:287:0x01e7, B:360:0x03ba, B:364:0x0411, B:366:0x041a, B:368:0x042b, B:369:0x0433, B:371:0x0445, B:373:0x044b, B:375:0x045d, B:377:0x0476, B:376:0x046e, B:386:0x04f5, B:388:0x0506, B:390:0x0510, B:392:0x0522, B:394:0x0534, B:291:0x01f8, B:295:0x025a, B:297:0x0268, B:299:0x026e, B:301:0x0276, B:303:0x027e, B:305:0x0288, B:307:0x0290, B:309:0x02a1, B:311:0x02b0, B:324:0x02e6, B:326:0x02ee, B:328:0x02f4, B:330:0x0305, B:332:0x0309, B:338:0x033e, B:340:0x0346, B:344:0x0365, B:346:0x036f, B:347:0x038b, B:349:0x038f, B:353:0x0396, B:355:0x03a7, B:356:0x03ab, B:334:0x030d, B:336:0x031e, B:337:0x0324, B:314:0x02bc, B:316:0x02c4, B:319:0x02cc, B:357:0x03b1, B:359:0x03b7, B:264:0x0190, B:398:0x056a, B:231:0x0102, B:233:0x010c, B:244:0x0138, B:246:0x0145, B:248:0x014d, B:250:0x015f, B:361:0x03be, B:363:0x03c6, B:383:0x0481, B:385:0x0495, B:292:0x0209, B:294:0x020f, B:321:0x02d3, B:323:0x02e2, B:236:0x0119, B:238:0x012a), top: B:404:0x0006, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x038f A[Catch: all -> 0x056b, TryCatch #1 {, blocks: (B:212:0x0006, B:214:0x009b, B:215:0x00a9, B:217:0x00b9, B:218:0x00cc, B:220:0x00d2, B:222:0x00e2, B:223:0x00ea, B:227:0x00f3, B:230:0x00fc, B:256:0x016d, B:258:0x017e, B:260:0x0186, B:262:0x018a, B:265:0x0197, B:266:0x019e, B:268:0x01a4, B:274:0x01bc, B:276:0x01c2, B:277:0x01c9, B:282:0x01d7, B:284:0x01df, B:287:0x01e7, B:360:0x03ba, B:364:0x0411, B:366:0x041a, B:368:0x042b, B:369:0x0433, B:371:0x0445, B:373:0x044b, B:375:0x045d, B:377:0x0476, B:376:0x046e, B:386:0x04f5, B:388:0x0506, B:390:0x0510, B:392:0x0522, B:394:0x0534, B:291:0x01f8, B:295:0x025a, B:297:0x0268, B:299:0x026e, B:301:0x0276, B:303:0x027e, B:305:0x0288, B:307:0x0290, B:309:0x02a1, B:311:0x02b0, B:324:0x02e6, B:326:0x02ee, B:328:0x02f4, B:330:0x0305, B:332:0x0309, B:338:0x033e, B:340:0x0346, B:344:0x0365, B:346:0x036f, B:347:0x038b, B:349:0x038f, B:353:0x0396, B:355:0x03a7, B:356:0x03ab, B:334:0x030d, B:336:0x031e, B:337:0x0324, B:314:0x02bc, B:316:0x02c4, B:319:0x02cc, B:357:0x03b1, B:359:0x03b7, B:264:0x0190, B:398:0x056a, B:231:0x0102, B:233:0x010c, B:244:0x0138, B:246:0x0145, B:248:0x014d, B:250:0x015f, B:361:0x03be, B:363:0x03c6, B:383:0x0481, B:385:0x0495, B:292:0x0209, B:294:0x020f, B:321:0x02d3, B:323:0x02e2, B:236:0x0119, B:238:0x012a), top: B:404:0x0006, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0396 A[Catch: all -> 0x056b, TryCatch #1 {, blocks: (B:212:0x0006, B:214:0x009b, B:215:0x00a9, B:217:0x00b9, B:218:0x00cc, B:220:0x00d2, B:222:0x00e2, B:223:0x00ea, B:227:0x00f3, B:230:0x00fc, B:256:0x016d, B:258:0x017e, B:260:0x0186, B:262:0x018a, B:265:0x0197, B:266:0x019e, B:268:0x01a4, B:274:0x01bc, B:276:0x01c2, B:277:0x01c9, B:282:0x01d7, B:284:0x01df, B:287:0x01e7, B:360:0x03ba, B:364:0x0411, B:366:0x041a, B:368:0x042b, B:369:0x0433, B:371:0x0445, B:373:0x044b, B:375:0x045d, B:377:0x0476, B:376:0x046e, B:386:0x04f5, B:388:0x0506, B:390:0x0510, B:392:0x0522, B:394:0x0534, B:291:0x01f8, B:295:0x025a, B:297:0x0268, B:299:0x026e, B:301:0x0276, B:303:0x027e, B:305:0x0288, B:307:0x0290, B:309:0x02a1, B:311:0x02b0, B:324:0x02e6, B:326:0x02ee, B:328:0x02f4, B:330:0x0305, B:332:0x0309, B:338:0x033e, B:340:0x0346, B:344:0x0365, B:346:0x036f, B:347:0x038b, B:349:0x038f, B:353:0x0396, B:355:0x03a7, B:356:0x03ab, B:334:0x030d, B:336:0x031e, B:337:0x0324, B:314:0x02bc, B:316:0x02c4, B:319:0x02cc, B:357:0x03b1, B:359:0x03b7, B:264:0x0190, B:398:0x056a, B:231:0x0102, B:233:0x010c, B:244:0x0138, B:246:0x0145, B:248:0x014d, B:250:0x015f, B:361:0x03be, B:363:0x03c6, B:383:0x0481, B:385:0x0495, B:292:0x0209, B:294:0x020f, B:321:0x02d3, B:323:0x02e2, B:236:0x0119, B:238:0x012a), top: B:404:0x0006, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x03c6 A[Catch: all -> 0x0569, TRY_LEAVE, TryCatch #0 {, blocks: (B:231:0x0102, B:233:0x010c, B:244:0x0138, B:246:0x0145, B:248:0x014d, B:250:0x015f, B:361:0x03be, B:363:0x03c6, B:383:0x0481, B:385:0x0495, B:292:0x0209, B:294:0x020f, B:321:0x02d3, B:323:0x02e2, B:236:0x0119, B:238:0x012a), top: B:402:0x0102, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x041a A[Catch: all -> 0x056b, TryCatch #1 {, blocks: (B:212:0x0006, B:214:0x009b, B:215:0x00a9, B:217:0x00b9, B:218:0x00cc, B:220:0x00d2, B:222:0x00e2, B:223:0x00ea, B:227:0x00f3, B:230:0x00fc, B:256:0x016d, B:258:0x017e, B:260:0x0186, B:262:0x018a, B:265:0x0197, B:266:0x019e, B:268:0x01a4, B:274:0x01bc, B:276:0x01c2, B:277:0x01c9, B:282:0x01d7, B:284:0x01df, B:287:0x01e7, B:360:0x03ba, B:364:0x0411, B:366:0x041a, B:368:0x042b, B:369:0x0433, B:371:0x0445, B:373:0x044b, B:375:0x045d, B:377:0x0476, B:376:0x046e, B:386:0x04f5, B:388:0x0506, B:390:0x0510, B:392:0x0522, B:394:0x0534, B:291:0x01f8, B:295:0x025a, B:297:0x0268, B:299:0x026e, B:301:0x0276, B:303:0x027e, B:305:0x0288, B:307:0x0290, B:309:0x02a1, B:311:0x02b0, B:324:0x02e6, B:326:0x02ee, B:328:0x02f4, B:330:0x0305, B:332:0x0309, B:338:0x033e, B:340:0x0346, B:344:0x0365, B:346:0x036f, B:347:0x038b, B:349:0x038f, B:353:0x0396, B:355:0x03a7, B:356:0x03ab, B:334:0x030d, B:336:0x031e, B:337:0x0324, B:314:0x02bc, B:316:0x02c4, B:319:0x02cc, B:357:0x03b1, B:359:0x03b7, B:264:0x0190, B:398:0x056a, B:231:0x0102, B:233:0x010c, B:244:0x0138, B:246:0x0145, B:248:0x014d, B:250:0x015f, B:361:0x03be, B:363:0x03c6, B:383:0x0481, B:385:0x0495, B:292:0x0209, B:294:0x020f, B:321:0x02d3, B:323:0x02e2, B:236:0x0119, B:238:0x012a), top: B:404:0x0006, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x047d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0495 A[Catch: all -> 0x0569, TRY_LEAVE, TryCatch #0 {, blocks: (B:231:0x0102, B:233:0x010c, B:244:0x0138, B:246:0x0145, B:248:0x014d, B:250:0x015f, B:361:0x03be, B:363:0x03c6, B:383:0x0481, B:385:0x0495, B:292:0x0209, B:294:0x020f, B:321:0x02d3, B:323:0x02e2, B:236:0x0119, B:238:0x012a), top: B:402:0x0102, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0506 A[Catch: all -> 0x056b, TryCatch #1 {, blocks: (B:212:0x0006, B:214:0x009b, B:215:0x00a9, B:217:0x00b9, B:218:0x00cc, B:220:0x00d2, B:222:0x00e2, B:223:0x00ea, B:227:0x00f3, B:230:0x00fc, B:256:0x016d, B:258:0x017e, B:260:0x0186, B:262:0x018a, B:265:0x0197, B:266:0x019e, B:268:0x01a4, B:274:0x01bc, B:276:0x01c2, B:277:0x01c9, B:282:0x01d7, B:284:0x01df, B:287:0x01e7, B:360:0x03ba, B:364:0x0411, B:366:0x041a, B:368:0x042b, B:369:0x0433, B:371:0x0445, B:373:0x044b, B:375:0x045d, B:377:0x0476, B:376:0x046e, B:386:0x04f5, B:388:0x0506, B:390:0x0510, B:392:0x0522, B:394:0x0534, B:291:0x01f8, B:295:0x025a, B:297:0x0268, B:299:0x026e, B:301:0x0276, B:303:0x027e, B:305:0x0288, B:307:0x0290, B:309:0x02a1, B:311:0x02b0, B:324:0x02e6, B:326:0x02ee, B:328:0x02f4, B:330:0x0305, B:332:0x0309, B:338:0x033e, B:340:0x0346, B:344:0x0365, B:346:0x036f, B:347:0x038b, B:349:0x038f, B:353:0x0396, B:355:0x03a7, B:356:0x03ab, B:334:0x030d, B:336:0x031e, B:337:0x0324, B:314:0x02bc, B:316:0x02c4, B:319:0x02cc, B:357:0x03b1, B:359:0x03b7, B:264:0x0190, B:398:0x056a, B:231:0x0102, B:233:0x010c, B:244:0x0138, B:246:0x0145, B:248:0x014d, B:250:0x015f, B:361:0x03be, B:363:0x03c6, B:383:0x0481, B:385:0x0495, B:292:0x0209, B:294:0x020f, B:321:0x02d3, B:323:0x02e2, B:236:0x0119, B:238:0x012a), top: B:404:0x0006, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x016c A[EDGE_INSN: B:411:0x016c->B:255:0x016c BREAK  A[LOOP:1: B:248:0x014d->B:254:0x016a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x046e A[EDGE_INSN: B:415:0x046e->B:376:0x046e BREAK  A[LOOP:3: B:378:0x0478->B:377:0x0476], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A0C(ZonedValue zonedValue, Integer num, Integer num2, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        ArrayList arrayList;
        List list;
        int iA05;
        int iIndexOf;
        boolean z;
        ArrayList arrayList2;
        String str8;
        boolean z2;
        C62112rg c62112rgA00;
        int size;
        int i;
        Integer num3;
        int i2;
        C55742eN c55742eN;
        String str9 = str7;
        Long l2 = null;
        synchronized (this) {
            long jNow = ((InterfaceC17960lN) this.A0C.A00.get()).now();
            Set set = AbstractC55722eL.A00;
            this.A09 = AbstractC55732eM.A00(jNow);
            this.A02 = null;
            int i3 = this.A04;
            String strA02 = A02(str2, i3);
            int i4 = this.A06;
            String strA022 = A02(str3, i4);
            String strA023 = A02(str4, i3);
            String strA024 = A02(str5, i4);
            String strA025 = A02(str, this.A07);
            Integer num4 = C0RG.A00;
            C24750yX.A0G(num4, 1);
            C55742eN c55742eN2 = new C55742eN(zonedValue, num4, num, null, strA02, str3, null, null, null, null, null, null, null);
            String str10 = this.A09;
            Integer num5 = C0RG.A01;
            C24750yX.A0G(num5, 1);
            C55742eN c55742eN3 = new C55742eN(zonedValue, num5, num2, l, strA023, strA024, strA025, str10, str6, null, str10, null, null);
            if (this.A03.isEmpty()) {
                this.A03.add(c55742eN3);
                A07(str5, str4, jNow);
            } else {
                InterfaceC56194Rxu interfaceC56194RxuA00 = AbstractC81193pq.A00((C1PO) this.A0D.A00.get());
                if (interfaceC56194RxuA00 != null) {
                    ArrayList arrayListA01 = C3K7.A01(((C55802eT) interfaceC56194RxuA00).A03.A01);
                    arrayList = new ArrayList();
                    Iterator it = arrayListA01.iterator();
                    while (it.hasNext()) {
                        long j = ((C47892Mq2) it.next()).A00.mValue;
                        if (Long.valueOf(j) != null) {
                            arrayList.add(String.valueOf(j));
                        }
                    }
                    if (arrayList.isEmpty()) {
                    }
                    if (str7 != null && str9.length() > this.A05) {
                        str9 = null;
                    }
                    A08(arrayList);
                    A06(str9);
                    Map map = this.A0H;
                    list = (List) map.get(null);
                    if (list != null || !((C55742eN) C18N.A0p(list)).equals(c55742eN3)) {
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339288059675176L)) {
                            l2 = c55742eN3.A03;
                            if (map.get(l2) != null) {
                            }
                        }
                        l2 = null;
                    }
                    if (str4 != null && l != null) {
                        if (this.A0J.contains(new Pair(l, str4)) && (iA05 = AnonymousClass001.A05(this.A03)) >= 0) {
                            while (true) {
                                i2 = iA05 - 1;
                                c55742eN = (C55742eN) this.A03.get(iA05);
                                if (!str4.equals(c55742eN.A06) && l.equals(c55742eN.A03)) {
                                    break;
                                } else if (i2 >= 0) {
                                    break;
                                } else {
                                    iA05 = i2;
                                }
                            }
                        }
                    }
                    iA05 = -1;
                    if (!((MobileConfigUnsafeContext) A01()).Ac4(72339288059019808L) && AbstractC12100Xa.A15(this.A0I, str) && ((num3 = c55742eN3.A01) == null || num3.intValue() == 0)) {
                        Iterator it2 = this.A03.iterator();
                        iIndexOf = 0;
                        while (it2.hasNext()) {
                            int i5 = iIndexOf + 1;
                            if (!C24750yX.areEqual(((C55742eN) it2.next()).A08, c55742eN3.A08)) {
                                iIndexOf = i5;
                            }
                        }
                        z = this.A0M;
                        arrayList2 = z ? new ArrayList(this.A03) : null;
                        if (!A0O.contains(str) && (l2 == null || !A0Q.contains(str))) {
                            str8 = !A09() ? "stash_stack_failed" : null;
                            this.A03.clear();
                            this.A03.add(0, c55742eN3);
                        } else if (iA05 != -1) {
                            List list2 = this.A03;
                            LinkedList linkedList = new LinkedList(list2.subList(iA05, list2.size()));
                            this.A03 = linkedList;
                            if (!linkedList.isEmpty()) {
                                C55742eN c55742eN4 = (C55742eN) this.A03.get(0);
                                List list3 = this.A03;
                                C24750yX.A0G(c55742eN4, 0);
                                list3.set(0, new C55742eN(c55742eN4.A00, c55742eN4.A02, c55742eN4.A01, c55742eN4.A03, c55742eN4.A06, c55742eN4.A08, c55742eN4.A09, c55742eN4.A0A, c55742eN4.A05, c55742eN4.A07, c55742eN4.A04, c55742eN4.A0C, null));
                            }
                            A08(null);
                            A06(null);
                            if ("foreground".equals(str)) {
                                A05(this, strA025);
                            }
                            str8 = null;
                        } else {
                            Set set2 = this.A0I;
                            if (!AbstractC12100Xa.A15(set2, str) && !A0Q.contains(str)) {
                                if (C24750yX.areEqual(str5, "native_newsfeed")) {
                                    if (!"tap_nav_bar_back".equals(str)) {
                                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                        C1DO c1do = C1DO.A0A;
                                        if (!C18N.A1V(c1do, interfaceC90164IoA08, 36323238508187732L)) {
                                            if (C18N.A1V(c1do, C1CO.A08(), 36323238508253269L)) {
                                            }
                                        }
                                    }
                                }
                                if (this.A03.contains(c55742eN2)) {
                                    if (AbstractC12100Xa.A15(set2, str) || (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314008617820171L) && c55742eN3.A06 == null && c55742eN3.A08 == null)) {
                                        if (((MobileConfigUnsafeContext) A01()).Ac4(72339288059347493L)) {
                                            this.A03.clear();
                                        } else {
                                            List list4 = this.A03;
                                            this.A03 = new LinkedList(list4.subList(list4.indexOf(c55742eN2) + 1, this.A03.size()));
                                        }
                                        z2 = true;
                                        str8 = null;
                                        if (this.A03.size() >= this.A00) {
                                            C273418w.A06(this.A0E).DBI("attribution_id_v2_manager_max_scope_exceeds_exception", AbstractC10760Rg.A0Z("Exception when updating the AttributionScopeState: ", A03(this.A03)));
                                            this.A03.clear();
                                        }
                                        if (c55742eN3.A06 == null || c55742eN3.A08 != null) {
                                            if (z2 && ((MobileConfigUnsafeContext) A01()).Ac4(72339288059216419L)) {
                                                c55742eN3 = A00(c55742eN3, null);
                                            }
                                            this.A03.add(0, c55742eN3);
                                        }
                                    } else if (this.A03.indexOf(c55742eN2) != 0) {
                                        str8 = "moving_back_source_scope";
                                        List list5 = this.A03;
                                        this.A03 = new LinkedList(list5.subList(list5.indexOf(c55742eN2), this.A03.size()));
                                        z2 = false;
                                        if (this.A03.size() >= this.A00) {
                                        }
                                        if (c55742eN3.A06 == null) {
                                        }
                                        if (z2) {
                                            c55742eN3 = A00(c55742eN3, null);
                                        }
                                        this.A03.add(0, c55742eN3);
                                    }
                                }
                                z2 = false;
                                str8 = null;
                                if (this.A03.size() >= this.A00) {
                                }
                                if (c55742eN3.A06 == null) {
                                }
                                if (z2) {
                                }
                                this.A03.add(0, c55742eN3);
                            }
                            if (l2 != null) {
                                Set set3 = A0Q;
                                str8 = (!set3.contains(str) || A09()) ? null : "stash_stack_failed";
                                Long lValueOf = Long.valueOf(l2.longValue());
                                List list6 = (List) map.get(lValueOf);
                                map.remove(lValueOf);
                                if (list6 != null) {
                                    this.A03 = list6;
                                }
                                if (set3.contains(str)) {
                                    A05(this, strA025);
                                }
                            } else {
                                if (this.A03.contains(c55742eN2)) {
                                }
                                z2 = false;
                                str8 = null;
                                if (this.A03.size() >= this.A00) {
                                }
                                if (c55742eN3.A06 == null) {
                                }
                                if (z2) {
                                }
                                this.A03.add(0, c55742eN3);
                            }
                        }
                        String str11 = this.A09;
                        if (!this.A03.isEmpty()) {
                            C55742eN c55742eN5 = (C55742eN) this.A03.get(0);
                            List list7 = this.A03;
                            C24750yX.A0G(c55742eN5, 0);
                            list7.set(0, new C55742eN(c55742eN5.A00, c55742eN5.A02, c55742eN5.A01, c55742eN5.A03, c55742eN5.A06, c55742eN5.A08, c55742eN5.A09, c55742eN5.A0A, c55742eN5.A05, c55742eN5.A07, str11, c55742eN5.A0C, c55742eN5.A0B));
                        }
                        if (this.A03.size() >= 2 && ((MobileConfigUnsafeContext) A01()).Ac4(72339288059281956L)) {
                            size = this.A03.size();
                            i = 0;
                            while (true) {
                                if (i >= size) {
                                    break;
                                }
                                if (C24750yX.areEqual(((C55742eN) this.A03.get(i)).A06, "IntentUriHandler")) {
                                    Integer numValueOf = Integer.valueOf(i);
                                    if (numValueOf != null) {
                                        List list8 = this.A03;
                                        int iIntValue = numValueOf.intValue();
                                        String str12 = ((C55742eN) list8.remove(iIntValue)).A09;
                                        int i6 = iIntValue - 1;
                                        if (i6 >= 0) {
                                            this.A03.set(i6, A00((C55742eN) this.A03.get(i6), str12));
                                        }
                                    }
                                } else {
                                    i++;
                                }
                            }
                        }
                        A07(str5, str4, jNow);
                        if (z && str8 != null && arrayList2 != null) {
                            c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "attribution_id_v2_unforeseen_cases");
                            if (c62112rgA00.isSampled()) {
                                c62112rgA00.A7f("unforeseen_case", str8);
                                c62112rgA00.A7f("hsm_session_path", ((C1PD) this.A0F.A00.get()).A05().toString());
                                c62112rgA00.A7f("attribution_id_v2_before", arrayList2.toString());
                                c62112rgA00.A7f("attribution_id_v2_after", this.A03.toString());
                                c62112rgA00.A7f("attribution_id_v1_after", "");
                                c62112rgA00.A6Z("extra_info", null);
                                c62112rgA00.A7f("tap_point", strA025);
                                c62112rgA00.A7f("source_class_name", strA02);
                                c62112rgA00.A7f("source_module", strA022);
                                c62112rgA00.A7f("dest_class_name", strA023);
                                c62112rgA00.A7f("dest_module", strA024);
                                c62112rgA00.Beo();
                            }
                        }
                        if (((MobileConfigUnsafeContext) A01()).Ac4(72339288059740713L) && this.A03.size() == 1 && C24750yX.areEqual(((C55742eN) this.A03.get(0)).A09, "foreground") && C24750yX.areEqual(((C55742eN) this.A03.get(0)).A08, "reels_tab")) {
                            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) this.A0G.A00.get()).ACl("unclear_tap_point", 817902968);
                            interfaceC09250JqACl.A8c("previous_nav_chain", String.valueOf(arrayList2));
                            interfaceC09250JqACl.A8c("current_nav_chain", this.A03.toString());
                            interfaceC09250JqACl.A8c("detached_nav_chain", map.toString());
                            interfaceC09250JqACl.report();
                        }
                    } else {
                        iIndexOf = this.A03.indexOf(c55742eN3);
                    }
                    if (iIndexOf != -1) {
                        iA05 = iIndexOf;
                    }
                    z = this.A0M;
                    if (z) {
                    }
                    if (!A0O.contains(str)) {
                    }
                    if (iA05 != -1) {
                    }
                    String str112 = this.A09;
                    if (!this.A03.isEmpty()) {
                    }
                    if (this.A03.size() >= 2) {
                        size = this.A03.size();
                        i = 0;
                        while (true) {
                            if (i >= size) {
                            }
                            i++;
                        }
                    }
                    A07(str5, str4, jNow);
                    if (z) {
                        c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "attribution_id_v2_unforeseen_cases");
                        if (c62112rgA00.isSampled()) {
                        }
                    }
                    if (((MobileConfigUnsafeContext) A01()).Ac4(72339288059740713L)) {
                        InterfaceC09250Jq interfaceC09250JqACl2 = ((C0NX) this.A0G.A00.get()).ACl("unclear_tap_point", 817902968);
                        interfaceC09250JqACl2.A8c("previous_nav_chain", String.valueOf(arrayList2));
                        interfaceC09250JqACl2.A8c("current_nav_chain", this.A03.toString());
                        interfaceC09250JqACl2.A8c("detached_nav_chain", map.toString());
                        interfaceC09250JqACl2.report();
                    }
                }
                arrayList = null;
                if (str7 != null) {
                    str9 = null;
                }
                A08(arrayList);
                A06(str9);
                Map map2 = this.A0H;
                list = (List) map2.get(null);
                if (list != null) {
                }
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339288059675176L)) {
                }
                l2 = null;
                if (str4 != null) {
                    if (this.A0J.contains(new Pair(l, str4))) {
                        while (true) {
                            i2 = iA05 - 1;
                            c55742eN = (C55742eN) this.A03.get(iA05);
                            if (!str4.equals(c55742eN.A06)) {
                            }
                            if (i2 >= 0) {
                            }
                            iA05 = i2;
                        }
                    }
                }
                iA05 = -1;
                if (!((MobileConfigUnsafeContext) A01()).Ac4(72339288059019808L)) {
                }
                iIndexOf = this.A03.indexOf(c55742eN3);
                if (iIndexOf != -1) {
                }
                z = this.A0M;
                if (z) {
                }
                if (!A0O.contains(str)) {
                }
                if (iA05 != -1) {
                }
                String str1122 = this.A09;
                if (!this.A03.isEmpty()) {
                }
                if (this.A03.size() >= 2) {
                }
                A07(str5, str4, jNow);
                if (z) {
                }
                if (((MobileConfigUnsafeContext) A01()).Ac4(72339288059740713L)) {
                }
            }
        }
    }

    @NeverInline
    public synchronized void A0D(C1736088u c1736088u) {
        C24750yX.A0G(c1736088u, 0);
        this.A0B.A00("AttributionIdV2ManagerListenerManager", c1736088u);
    }
}

package p000X;

import android.os.SystemClock;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

/* renamed from: X.0oc */
/* loaded from: classes.dex */
public final class C19740oc {
    public static final Set A0G = AnonymousClass001.A0x();
    public final C19790oh A00;
    public final C20880qi A01;
    public final C0v3 A02;
    public final boolean A08;
    public final boolean A09;
    public final int A0A;
    public final C19800oi A0B;
    public final boolean A0D;
    public volatile boolean A0E;
    public volatile boolean A0F;
    public final Map A06 = new HashMap(EnumC22360tE.values().length, 1.0f);
    public final Object A03 = AnonymousClass001.A0S();
    public final Map A0C = AnonymousClass001.A0w();
    public final Set A07 = AnonymousClass001.A0x();
    public final Map A05 = AnonymousClass001.A0w();
    public final Map A04 = AnonymousClass001.A0w();

    public void A08(C19700oY c19700oY, EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU) {
        A03(c19700oY, this, enumC20320pd, interfaceC21340rU, interfaceC21340rU.getLimiter(), null, 0);
    }

    public void A09(final C19700oY c19700oY, final EnumC20320pd enumC20320pd, final InterfaceC21340rU interfaceC21340rU) {
        if (this.A08) {
            C20570q8.A05.execute(new Runnable() { // from class: X.0oa
                public static final String __redex_internal_original_name = "CollectorManager$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    C19740oc c19740oc = this;
                    InterfaceC21340rU interfaceC21340rU2 = interfaceC21340rU;
                    EnumC20320pd enumC20320pd2 = enumC20320pd;
                    C19700oY c19700oY2 = c19700oY;
                    try {
                        c19740oc.A0E(enumC20320pd2, interfaceC21340rU2);
                        C19740oc.A03(c19700oY2, c19740oc, enumC20320pd2, interfaceC21340rU2, interfaceC21340rU2.getLimiter(), null, 0);
                        c19740oc.A0D(enumC20320pd2, interfaceC21340rU2);
                    } catch (Throwable th) {
                        AbstractC23000uN.A00().C3q("CMNotifyAndApplyInBackground", th, null);
                        C18960nH.A0L("lacrima", "Failed to apply collectors: %s", th, interfaceC21340rU2.getName());
                    }
                }
            });
            return;
        }
        A0E(enumC20320pd, interfaceC21340rU);
        A03(c19700oY, this, enumC20320pd, interfaceC21340rU, interfaceC21340rU.getLimiter(), null, 0);
        A0D(enumC20320pd, interfaceC21340rU);
    }

    public void A0A(final C19700oY c19700oY, final EnumC20320pd enumC20320pd, final InterfaceC21340rU interfaceC21340rU, final Integer num) throws Throwable {
        if (this.A08) {
            C20570q8.A05.execute(new Runnable() { // from class: X.0Hr
                public static final String __redex_internal_original_name = "CollectorManager$$ExternalSyntheticLambda2";

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C19740oc c19740oc = this;
                    InterfaceC21340rU interfaceC21340rU2 = interfaceC21340rU;
                    EnumC20320pd enumC20320pd2 = enumC20320pd;
                    C19700oY c19700oY2 = c19700oY;
                    Integer num2 = num;
                    c19740oc.A0E(enumC20320pd2, interfaceC21340rU2);
                    C19740oc.A03(c19700oY2, c19740oc, enumC20320pd2, interfaceC21340rU2, interfaceC21340rU2.getLimiter(), num2, 0);
                    c19740oc.A0D(enumC20320pd2, interfaceC21340rU2);
                }
            });
            return;
        }
        A0E(enumC20320pd, interfaceC21340rU);
        A03(c19700oY, this, enumC20320pd, interfaceC21340rU, interfaceC21340rU.getLimiter(), num, 0);
        A0D(enumC20320pd, interfaceC21340rU);
    }

    public static String A00(EnumC20320pd enumC20320pd, EnumC22360tE enumC22360tE, String str, int i) {
        return AbstractC10760Rg.A12(enumC20320pd.prefix, i == 0 ? "" : AbstractC10760Rg.A0D(i, "_"), enumC22360tE.mSupplementary ? "suppl_" : "", enumC22360tE.mName, str);
    }

    private List A01(EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU, Integer num) {
        List<InterfaceC13230bV> arrayList;
        synchronized (this.A03) {
            Map map = this.A0C;
            Map map2 = (Map) map.get(enumC20320pd);
            if (map2 == null) {
                map2 = new HashMap();
                map.put(enumC20320pd, map2);
            }
            arrayList = (List) map2.get(interfaceC21340rU);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map2.put(interfaceC21340rU, arrayList);
            } else if (num != null) {
                ArrayList arrayList2 = new ArrayList();
                for (InterfaceC13230bV interfaceC13230bV : arrayList) {
                    if (interfaceC13230bV.BRP(num)) {
                        arrayList2.add(interfaceC13230bV);
                    }
                }
                arrayList = arrayList2;
            }
        }
        return arrayList;
    }

    private List A02(EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU, Map map) {
        List arrayList;
        synchronized (this.A03) {
            Map map2 = (Map) map.get(enumC20320pd);
            if (map2 == null) {
                map2 = new HashMap();
                map.put(enumC20320pd, map2);
            }
            arrayList = (List) map2.get(interfaceC21340rU);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map2.put(interfaceC21340rU, arrayList);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A04(C19700oY c19700oY, EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU, String str) {
        ReportFieldString reportFieldString;
        String str2;
        if (this.A0D) {
            EnumC22360tE name = interfaceC21340rU.getName();
            if (name.mSupplementary) {
                return;
            }
            int iCJf = AbstractC23000uN.A00().CJf("sendDirectReport");
            String strA0k = AbstractC10760Rg.A0k("android_", enumC20320pd.prefix, name.mName);
            ReportFieldString reportFieldString2 = AbstractC19630oQ.AAZ;
            Map map = c19700oY.A09;
            String strA0c = AnonymousClass001.A0c(reportFieldString2, map);
            String strA0c2 = AnonymousClass001.A0c(AbstractC19630oQ.A3s, map);
            String strA0c3 = AnonymousClass001.A0c(AbstractC19630oQ.A3o, map);
            HashMap mapA0w = AnonymousClass001.A0w();
            C20500pw.A03(strA0c, strA0c2, strA0c3, str, mapA0w);
            String strA00 = DirectReports.A00(strA0k);
            switch (strA00.hashCode()) {
                case -1829592345:
                    if (!strA00.equals("android_critical_native")) {
                        reportFieldString = AbstractC19630oQ.A4k;
                        str2 = "i";
                        break;
                    } else {
                        reportFieldString = AbstractC19630oQ.A4k;
                        str2 = MDp.__redex_internal_original_name;
                        break;
                    }
                case -1554081515:
                    if (strA00.equals("android_critical_anr")) {
                        reportFieldString = AbstractC19630oQ.A4k;
                        str2 = "q";
                        break;
                    }
                    break;
                case -931630862:
                    if (strA00.equals("android_critical_java")) {
                        reportFieldString = AbstractC19630oQ.A4k;
                        str2 = "j";
                        break;
                    }
                    break;
            }
            C20500pw.A02(reportFieldString, str2, mapA0w);
            C20500pw.A00().A06(DirectReports.A00(strA0k), mapA0w);
            AbstractC23000uN.A00().CJe(iCJf, null);
        }
    }

    public InterfaceC21340rU A06(Class cls) {
        synchronized (this.A03) {
            for (InterfaceC21340rU interfaceC21340rU : this.A07) {
                if (cls.isInstance(interfaceC21340rU)) {
                    return interfaceC21340rU;
                }
            }
            return null;
        }
    }

    public void A07(InterfaceC13230bV interfaceC13230bV, EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU) {
        synchronized (this.A03) {
            A01(enumC20320pd, interfaceC21340rU, null).add(interfaceC13230bV);
        }
    }

    public void A0B(InterfaceC19730ob interfaceC19730ob, EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU) {
        synchronized (this.A03) {
            A02(enumC20320pd, interfaceC21340rU, this.A04).add(interfaceC19730ob);
        }
    }

    public void A0C(InterfaceC19730ob interfaceC19730ob, EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU) {
        synchronized (this.A03) {
            A02(enumC20320pd, interfaceC21340rU, this.A05).add(interfaceC19730ob);
        }
    }

    public C19740oc(C19790oh c19790oh, C20880qi c20880qi, C0v3 c0v3, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A02 = c0v3;
        this.A01 = c20880qi;
        this.A00 = c19790oh;
        this.A0D = z;
        this.A08 = z2;
        this.A09 = z3;
        if (i > 0 && i < 64) {
            i = 64;
        }
        this.A0A = i;
        this.A0B = new C19800oi(i, z4);
    }

    public static void A05(EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC19730ob) it.next()).CI5(enumC20320pd, interfaceC21340rU);
            } catch (Throwable th) {
                AbstractC23000uN.A00().C3q("CMNotifyListener", th, null);
                C18960nH.A0I("lacrima", "onNotify failed...", th);
            }
        }
    }

    public void A0D(EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU) {
        int iCJf = AbstractC23000uN.A00().CJf("notifyAfterListeners");
        A05(enumC20320pd, interfaceC21340rU, A02(enumC20320pd, interfaceC21340rU, this.A04));
        AbstractC23000uN.A00().CJe(iCJf, null);
    }

    public void A0E(EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU) {
        int iCJf = AbstractC23000uN.A00().CJf("notifyBeforeListeners");
        A05(enumC20320pd, interfaceC21340rU, A02(enumC20320pd, interfaceC21340rU, this.A05));
        AbstractC23000uN.A00().CJe(iCJf, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x00e9 A[Catch: all -> 0x0370, TRY_ENTER, TryCatch #1 {all -> 0x0370, blocks: (B:211:0x007d, B:212:0x0088, B:223:0x00b3, B:228:0x00e9, B:231:0x00f3, B:232:0x00f7, B:255:0x019e, B:257:0x01c1, B:262:0x01d6, B:264:0x0209, B:267:0x0216, B:268:0x021c, B:343:0x036f, B:281:0x0233, B:282:0x023e, B:329:0x0329, B:335:0x033a, B:333:0x0333, B:334:0x0339, B:336:0x0354, B:283:0x0254, B:286:0x025d, B:287:0x0265, B:305:0x02c1, B:320:0x02f3, B:322:0x02f5, B:326:0x030b, B:328:0x030d), top: B:349:0x007d, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x02cd A[Catch: all -> 0x02f1, TryCatch #2 {, blocks: (B:307:0x02c4, B:312:0x02d0, B:313:0x02d2, B:315:0x02d8, B:316:0x02ef, B:311:0x02cd), top: B:350:0x02c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x02d8 A[Catch: all -> 0x02f1, TryCatch #2 {, blocks: (B:307:0x02c4, B:312:0x02d0, B:313:0x02d2, B:315:0x02d8, B:316:0x02ef, B:311:0x02cd), top: B:350:0x02c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0266 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C19700oY c19700oY, C19740oc c19740oc, EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU, C22370tF c22370tF, Integer num, int i) throws Throwable {
        boolean z;
        boolean z2;
        InterfaceC22950uI interfaceC22950uIA00;
        int iCJf;
        Object obj;
        int i2;
        Object obj2;
        int i3;
        C0v3 c0v3;
        File fileA02;
        C20880qi c20880qi;
        String strA00;
        boolean z3;
        Map map;
        int length;
        File[] fileArrListFiles;
        String strA002;
        int i4;
        if (c22370tF != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - c22370tF.A00 < 500) {
                z = true;
            } else {
                c22370tF.A00 = jUptimeMillis;
                z = false;
            }
        } else {
            z = false;
        }
        if (C18960nH.A01.B0a() >= 5) {
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread.getPriority() < 5) {
                C18960nH.A0O("lacrima", "Applying collectors from thread with higher pri than main thread: %s %d", AnonymousClass001.A1a(threadCurrentThread.getName(), threadCurrentThread.getPriority()));
            }
        }
        EnumC20320pd enumC20320pd2 = EnumC20320pd.CRITICAL_REPORT;
        try {
            if (enumC20320pd == enumC20320pd2) {
                z2 = c19740oc.A0E;
            } else {
                if (enumC20320pd == EnumC20320pd.LARGE_REPORT) {
                    z2 = c19740oc.A0F;
                }
                interfaceC22950uIA00 = AbstractC23000uN.A00();
                iCJf = interfaceC22950uIA00.CJf("applyCollectors");
                StringBuilder sb = new StringBuilder();
                sb.append("CollectorManager.applyCollectors.");
                EnumC22360tE name = interfaceC21340rU.getName();
                sb.append(name);
                AbstractC11170Te.A02(sb.toString(), 1766969124);
                ArrayList arrayList = new ArrayList();
                long jCurrentTimeMillis = System.currentTimeMillis();
                obj = c19740oc.A03;
                synchronized (obj) {
                    try {
                        List<InterfaceC13230bV> listA01 = c19740oc.A01(enumC20320pd, interfaceC21340rU, num);
                        if (z) {
                            for (InterfaceC13230bV interfaceC13230bV : listA01) {
                                if (interfaceC13230bV.BRP(C0RG.A00)) {
                                    arrayList.add(interfaceC13230bV);
                                }
                            }
                        } else {
                            arrayList.addAll(listA01);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Map map2 = c19700oY.A05;
                int size = map2.size();
                Map map3 = c19700oY.A09;
                int size2 = size + map3.size();
                Map map4 = c19700oY.A08;
                int size3 = size2 + map4.size();
                Map map5 = c19700oY.A03;
                int size4 = size3 + map5.size();
                Map map6 = c19700oY.A07;
                if (size4 + map6.size() == 0) {
                    try {
                        if (arrayList.size() == 0) {
                            interfaceC22950uIA00.CJe(iCJf, null);
                            i2 = -189985600;
                        } else {
                            int i5 = c19740oc.A0A;
                            if (i5 > 0) {
                                C19800oi c19800oi = c19740oc.A0B;
                                c19700oY.A00 = i5;
                                c19700oY.A01 = c19800oi;
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                InterfaceC13230bV interfaceC13230bV2 = (InterfaceC13230bV) it.next();
                                Integer numB1V = interfaceC13230bV2.B1V();
                                if (numB1V != null) {
                                    strA002 = AbstractC19750od.A00(numB1V);
                                } else {
                                    strA002 = StrictModeDI.empty;
                                }
                                AbstractC11170Te.A02(AbstractC10760Rg.A0Z("Collector ", strA002), -631614524);
                                try {
                                    String strA003 = AbstractC19750od.A00(numB1V);
                                    interfaceC22950uIA00.CJh(iCJf, AbstractC10760Rg.A0Z(strA003, "_start"));
                                    if (i5 > 0) {
                                        c19740oc.A0B.A00 = numB1V;
                                    }
                                    interfaceC13230bV2.Chi(c19700oY, enumC20320pd);
                                    interfaceC22950uIA00.CJh(iCJf, AbstractC10760Rg.A0Z(strA003, "_end"));
                                    i4 = 2030766383;
                                } catch (Throwable th2) {
                                    try {
                                        Integer numValueOf = Integer.valueOf(i);
                                        HashMap mapA0w = AnonymousClass001.A0w();
                                        mapA0w.put("DetectorName", name.toString());
                                        AbstractC19750od.A01(enumC20320pd, numB1V, mapA0w);
                                        if (numValueOf != null) {
                                            mapA0w.put("SubSession", Integer.toString(numValueOf.intValue()));
                                        }
                                        AbstractC23000uN.A00().C3q("CMApplyCollectors", th2, mapA0w);
                                        ReportFieldString reportFieldString = AbstractC19630oQ.A6t;
                                        String strA0c = AnonymousClass001.A0c(reportFieldString, map3);
                                        if (strA0c == null) {
                                            strA0c = "";
                                        }
                                        c19700oY.A0A(reportFieldString, AbstractC10760Rg.A13(strA0c, "Error: ", AbstractC19750od.A00(numB1V), ": ", th2.getMessage(), "\n"));
                                        i4 = 699882463;
                                    } catch (Throwable th3) {
                                        AbstractC11170Te.A00(351706714);
                                        throw th3;
                                    }
                                }
                                AbstractC11170Te.A00(i4);
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            interfaceC22950uIA00.CJh(iCJf, "processing_collector_data_start");
                            if (map2.size() + map3.size() + map4.size() + map5.size() + map6.size() > 0) {
                                ReportFieldString reportFieldString2 = AbstractC19630oQ.A6u;
                                String str = (String) map3.get(reportFieldString2);
                                StringBuilder sb2 = new StringBuilder();
                                if (str == null) {
                                    str = "";
                                }
                                sb2.append(str);
                                sb2.append("Time: ");
                                sb2.append(A00(enumC20320pd, name, "_ms", i));
                                sb2.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                                sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                                sb2.append("/n");
                                c19700oY.A0A(reportFieldString2, sb2.toString());
                                C19790oh c19790oh = c19740oc.A00;
                                String strA004 = c19790oh.A00(enumC20320pd, name);
                                if (c19740oc.A0D && C20280pZ.A00() < 51200) {
                                    if (strA004 != null) {
                                        C20580q9 c20580q9A00 = C20580q9.A00(strA004);
                                        synchronized (c20580q9A00.A03) {
                                            try {
                                                File file = c20580q9A00.A02;
                                                length = 0;
                                                if (file != null && (fileArrListFiles = file.listFiles()) != null) {
                                                    length = fileArrListFiles.length;
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                        }
                                        if (length < 1) {
                                        }
                                        int iCJg = AbstractC23000uN.A00().CJg("collectorStore", interfaceC21340rU.getHealthEventSamplingRate());
                                        AbstractC11170Te.A02("CollectorManager.store", 2094378733);
                                        obj2 = c19740oc.A06.get(name);
                                        if (obj2 != null) {
                                        }
                                        Properties properties = new Properties();
                                        c19700oY.A0D(properties);
                                        synchronized (obj) {
                                        }
                                    }
                                    c19740oc.A04(c19700oY, enumC20320pd, interfaceC21340rU, c19740oc.A02.A07);
                                } else {
                                    int iCJg2 = AbstractC23000uN.A00().CJg("collectorStore", interfaceC21340rU.getHealthEventSamplingRate());
                                    AbstractC11170Te.A02("CollectorManager.store", 2094378733);
                                    try {
                                        obj2 = c19740oc.A06.get(name);
                                        if (obj2 != null) {
                                            obj = obj2;
                                        }
                                        Properties properties2 = new Properties();
                                        c19700oY.A0D(properties2);
                                        try {
                                            synchronized (obj) {
                                                c0v3 = c19740oc.A02;
                                                File fileA022 = c0v3.A05;
                                                fileA02 = fileA022;
                                                if (fileA022 == null) {
                                                    fileA022 = c0v3.A02();
                                                }
                                                File file2 = new File(fileA022, A00(enumC20320pd, name, "_prop.txt", i));
                                                c20880qi = c19740oc.A01;
                                                strA00 = c19790oh.A00(enumC20320pd, name);
                                                z3 = c19740oc.A09;
                                                c20880qi.A02(file2, strA00, properties2, z3);
                                                if (AbstractC22980uL.A04 && enumC20320pd == enumC20320pd2 && (name == EnumC22360tE.A0E || name == EnumC22360tE.A0M || name == EnumC22360tE.A03 || name == EnumC22360tE.A0V)) {
                                                    HashMap mapA0w2 = AnonymousClass001.A0w();
                                                    mapA0w2.put("detector", name.mName);
                                                    mapA0w2.put("prop_count", Integer.toString(properties2.size()));
                                                    AbstractC22980uL.A01("prop_file_stored", mapA0w2);
                                                }
                                            }
                                            try {
                                            } catch (IOException | AssertionError e) {
                                                AbstractC23000uN.A00().C3q("CMStoreAttachment", e, null);
                                                C18960nH.A0I("lacrima", "Cannot create attachment properties", e);
                                            }
                                        } catch (IOException | AssertionError e2) {
                                            AbstractC23000uN.A00().C3q("CMStoreProp", e2, null);
                                            C18960nH.A0I("lacrima", "Cannot create property file", e2);
                                            c19740oc.A04(c19700oY, enumC20320pd, interfaceC21340rU, c19740oc.A02.A07);
                                            i3 = -2045261691;
                                        }
                                        synchronized (obj) {
                                            if (fileA02 == null) {
                                                fileA02 = c0v3.A02();
                                                if (enumC20320pd == enumC20320pd2) {
                                                    map = c19700oY.A06;
                                                } else {
                                                    map = c19700oY.A04;
                                                }
                                                if (map.size() > 0) {
                                                    File fileA0F = AnonymousClass001.A0F(fileA02, A00(enumC20320pd, name, "_attach.txt", i));
                                                    Properties properties3 = new Properties();
                                                    properties3.putAll(map);
                                                    c20880qi.A02(fileA0F, strA00, properties3, z3);
                                                }
                                            } else {
                                                if (enumC20320pd == enumC20320pd2) {
                                                }
                                                if (map.size() > 0) {
                                                }
                                            }
                                            AbstractC11170Te.A00(i3);
                                            if (iCJg2 != -1) {
                                                HashMap mapA0w3 = AnonymousClass001.A0w();
                                                mapA0w3.put("DetectorName", name.toString());
                                                AbstractC23000uN.A01("ReportCategory", enumC20320pd.prefix, mapA0w3).CJe(iCJg2, mapA0w3);
                                            }
                                        }
                                        i3 = 1587902316;
                                        AbstractC11170Te.A00(i3);
                                        if (iCJg2 != -1) {
                                        }
                                    } catch (Throwable th5) {
                                        AbstractC11170Te.A00(308383930);
                                        throw th5;
                                    }
                                }
                            }
                            interfaceC22950uIA00.CJh(iCJf, "processing_collector_data_end");
                            interfaceC22950uIA00.CJe(iCJf, null);
                            interfaceC22950uIA00.CJe(iCJf, null);
                            i2 = 246753948;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        interfaceC22950uIA00.CJe(iCJf, null);
                        AbstractC11170Te.A00(1220136919);
                        throw th;
                    }
                }
                AbstractC11170Te.A00(i2);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            obj = c19740oc.A03;
            synchronized (obj) {
            }
        } catch (Throwable th7) {
            th = th7;
            interfaceC22950uIA00.CJe(iCJf, null);
            AbstractC11170Te.A00(1220136919);
            throw th;
        }
        if (z2) {
            return;
        }
        interfaceC22950uIA00 = AbstractC23000uN.A00();
        iCJf = interfaceC22950uIA00.CJf("applyCollectors");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("CollectorManager.applyCollectors.");
        EnumC22360tE name2 = interfaceC21340rU.getName();
        sb3.append(name2);
        AbstractC11170Te.A02(sb3.toString(), 1766969124);
    }
}

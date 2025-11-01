package p000X;

import android.app.Application;
import android.content.Context;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0r1 */
/* loaded from: classes.dex */
public final class C21070r1 {
    public static C21070r1 A0t;
    public static final String A0u = AbstractC23410v2.A00("mobile", "reliability_event_log_upload").toString();
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public Application A08;
    public C19740oc A09;
    public EnumC20980qs A0A;
    public C0v3 A0B;
    public C24270xU A0C;
    public String A0D;
    public List A0E;
    public List A0F;
    public List A0G;
    public List A0H;
    public InterfaceC12750aj A0I;
    public InterfaceC12750aj A0J;
    public InterfaceC12750aj A0K;
    public InterfaceC12750aj A0L;
    public InterfaceC12750aj A0M;
    public InterfaceC12750aj A0N;
    public InterfaceC12750aj A0O;
    public InterfaceC12750aj A0P;
    public InterfaceC12750aj A0Q;
    public InterfaceC12750aj A0R;
    public InterfaceC12750aj A0S;
    public InterfaceC12750aj A0T;
    public InterfaceC12750aj A0U;
    public InterfaceC12750aj A0V;
    public InterfaceC12750aj A0W;
    public InterfaceC12750aj A0X;
    public InterfaceC12750aj A0Y;
    public InterfaceC12750aj A0Z;
    public InterfaceC12750aj A0a;
    public InterfaceC12750aj A0b;
    public InterfaceC12750aj A0c;
    public InterfaceC12750aj A0d;
    public InterfaceC12750aj A0e;
    public InterfaceC12750aj A0f;
    public InterfaceC12750aj A0g;
    public InterfaceC12750aj A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;

    public static void A00(C21070r1 c21070r1) {
        AbstractC11170Te.A02("FixedLengthFiles.init", -1318890884);
        try {
            C20580q9 c20580q9A00 = C20580q9.A00("collector");
            Application application = c21070r1.A08;
            c20580q9A00.A03(application, 8, 15000);
            C20580q9.A00("reports").A03(application, 6, 60000);
            AbstractC11170Te.A00(149659373);
        } catch (Throwable th) {
            AbstractC11170Te.A00(-1127841538);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:495:0x0146, code lost:
    
        if (r11.A09 == false) goto L526;
     */
    /* JADX WARN: Code restructure failed: missing block: B:496:0x0148, code lost:
    
        r6 = java.lang.Math.max(0, r9 - r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x014f, code lost:
    
        if (r6 >= r9) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x0151, code lost:
    
        r14 = r10[r6];
        r14.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x0156, code lost:
    
        r13 = r11.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x015c, code lost:
    
        monitor-enter(p000X.C0q2.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x015d, code lost:
    
        p000X.AbstractC14480df.A01("deleteTooOldSessions");
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x0166, code lost:
    
        if (r14.exists() == false) goto L514;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x0177, code lost:
    
        if (r14.lastModified() >= (java.lang.System.currentTimeMillis() - 604800000)) goto L514;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0179, code lost:
    
        r4 = p000X.C0q2.A05.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x0183, code lost:
    
        if (r4.hasNext() == false) goto L510;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x0185, code lost:
    
        r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x018e, code lost:
    
        throw p000X.AnonymousClass001.A0R("onDeleteSession");
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x018f, code lost:
    
        p000X.C0q2.A00(r13, r14, "collector");
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x019c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x019d, code lost:
    
        p000X.AbstractC14480df.A00();
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x01a0, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x01a4, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:524:0x01a5, code lost:
    
        p000X.AbstractC23000uN.A02("lacrima", "Failed to delete session dir", r5).C3q("SessMgrDeleteSessDir", r5, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C21070r1 c21070r1, int i, boolean z) {
        Map map;
        int length;
        AbstractC11170Te.A02("sendPendingReports", 1083926513);
        AbstractC23000uN.A00().CJh(i, "blocking_send_pending_reports_start");
        try {
            int length2 = AnonymousClass001.A0D(c21070r1).A05("").length;
            if ((c21070r1.A0o && length2 > c21070r1.A02) || z) {
                C18960nH.A0F("lacrima", "Send pending reports blocking");
                AbstractC11170Te.A02("recoverOldSessions", 650604390);
                try {
                    C23050uS c23050uS = (C23050uS) c21070r1.A06().get();
                    HashSet hashSetA04 = AnonymousClass001.A0D(c21070r1).A04();
                    Iterator it = hashSetA04.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        AbstractC14480df.A01(AbstractC10760Rg.A0Z("processOldSessions.", str));
                        try {
                            synchronized (C23050uS.A08) {
                                try {
                                    File[] fileArrA05 = c23050uS.A00.A05(str);
                                    int i2 = 0;
                                    int i3 = 0;
                                    while (true) {
                                        length = fileArrA05.length - 1;
                                        File file = null;
                                        if (i3 >= length) {
                                            break;
                                        }
                                        File file2 = fileArrA05[i3];
                                        if (i3 > 0) {
                                            file = fileArrA05[i3 - 1];
                                        }
                                        C23050uS.A00(EnumC20320pd.CRITICAL_REPORT, c23050uS, file2, file);
                                        i3++;
                                    }
                                    while (i2 < length) {
                                        C23050uS.A00(EnumC20320pd.LARGE_REPORT, c23050uS, fileArrA05[i2], i2 > 0 ? fileArrA05[i2 - 1] : null);
                                        i2++;
                                    }
                                } finally {
                                }
                            }
                            AbstractC14480df.A00();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    C23260un c23260un = (C23260un) c21070r1.A0b.get();
                    c23260un.A04(EnumC20320pd.CRITICAL_REPORT, true);
                    c23260un.A04(EnumC20320pd.LARGE_REPORT, true);
                    A00(c21070r1);
                    Iterator it2 = hashSetA04.iterator();
                    while (it2.hasNext()) {
                        String str2 = (String) it2.next();
                        C0v3 c0v3A05 = c21070r1.A0B;
                        if (c0v3A05 == null) {
                            c0v3A05 = c21070r1.A05();
                        }
                        int i4 = c0v3A05.A01;
                        AbstractC14480df.A01(AbstractC10760Rg.A0Z("cleanupOldSessions.", str2));
                        try {
                            c0v3A05.A04.A03();
                        } catch (IOException e) {
                            AbstractC23000uN.A00().C3q("SessMgrCleanupOldSess", e, null);
                        }
                        synchronized (C0v3.A0D) {
                            try {
                                File[] fileArrA052 = c0v3A05.A05(str2);
                                int i5 = 0;
                                while (true) {
                                    int length3 = fileArrA052.length;
                                    if (i5 >= length3 || i5 >= length3 - i4) {
                                        break;
                                    }
                                    File file3 = fileArrA052[i5];
                                    file3.getName();
                                    try {
                                        C0q2 c0q2 = c0v3A05.A04;
                                        synchronized (C0q2.class) {
                                            AbstractC14480df.A01("deleteSessionDir");
                                            try {
                                                Iterator it3 = C0q2.A05.iterator();
                                                if (it3.hasNext()) {
                                                    it3.next();
                                                    throw AnonymousClass001.A0R("onDeleteSession");
                                                }
                                                C0q2.A00(c0q2, file3, "collector");
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                    } catch (IOException e2) {
                                        AbstractC23000uN.A02("lacrima", "Failed to delete session dir", e2).C3q("SessMgrDeleteSessDir", e2, null);
                                    }
                                    i5++;
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        AbstractC14480df.A00();
                    }
                    c23260un.A05(true);
                    C0q2 c0q22 = AnonymousClass001.A0D(c21070r1).A04;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Context context = c0q22.A00;
                    File file4 = new File(context.getApplicationInfo().dataDir, "core");
                    Object obj = c0q22.A01;
                    synchronized (obj) {
                        try {
                            File fileA0G = AnonymousClass001.A0G(file4.getPath());
                            map = c0q22.A02;
                            if ((map.get(file4.getPath()) == null || fileA0G.lastModified() < jCurrentTimeMillis - 259200000) && (!fileA0G.getPath().startsWith("/system/"))) {
                                fileA0G.delete();
                            }
                        } finally {
                        }
                    }
                    File[] fileArrListFiles = context.getDir("minidumps", 0).listFiles(new AnonymousClass184(1));
                    if (fileArrListFiles != null) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        int length4 = fileArrListFiles.length;
                        for (File file5 : fileArrListFiles) {
                            mapA0w.put(file5, Long.valueOf(file5.lastModified()));
                        }
                        Arrays.sort(fileArrListFiles, new C270717q(mapA0w, 0));
                        for (int i6 = 0; i6 < length4 - 3; i6++) {
                            File file6 = fileArrListFiles[i6];
                            if (file6.lastModified() == ((Long) mapA0w.get(file6)).longValue()) {
                                synchronized (obj) {
                                    try {
                                        if ((file6.lastModified() < jCurrentTimeMillis - 259200000 || map.get(file6.getPath()) == null) && (!file6.getPath().startsWith("/system/"))) {
                                            file6.delete();
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                    }
                    C0q2.A01(c0q22, "large_", 12, 259200000L);
                    C0q2.A01(c0q22, "critical_", 8, 604800000L);
                    AbstractC11170Te.A00(-886578242);
                    if (Math.random() < 0.001d) {
                        DirectReports.A03(InterfaceC12750aj.A01(c21070r1.A0g), InterfaceC12750aj.A01(c21070r1.A0J), InterfaceC12750aj.A01(c21070r1.A0I), InterfaceC12750aj.A01(c21070r1.A0e), "lacrima", "Send reports blocking", null);
                    }
                } catch (Throwable th4) {
                    AbstractC11170Te.A00(-970938008);
                    throw th4;
                }
            }
            AbstractC23000uN.A00().CJh(i, "blocking_send_pending_reports_end");
            AbstractC11170Te.A00(-1539644245);
            return;
            int iMax = iMax + 1;
        } catch (Throwable th5) {
            AbstractC23000uN.A00().CJh(i, "blocking_send_pending_reports_end");
            AbstractC11170Te.A00(-1079663651);
            throw th5;
        }
    }

    public static void A03(C21070r1 c21070r1, String str, Throwable th) {
        AbstractC11170Te.A02("maybeReportSoftError", -690615394);
        try {
            if (Math.random() < 0.001d) {
                DirectReports.A02(InterfaceC12750aj.A01(c21070r1.A0g), InterfaceC12750aj.A01(c21070r1.A0J), InterfaceC12750aj.A01(c21070r1.A0I), InterfaceC12750aj.A01(c21070r1.A0e), "lacrima", str, th);
            }
            AbstractC11170Te.A00(-565048285);
        } catch (Throwable th2) {
            AbstractC11170Te.A00(-629597592);
            throw th2;
        }
    }

    public C19740oc A04() {
        C19740oc c19740oc = this.A09;
        if (c19740oc != null) {
            return c19740oc;
        }
        C06D.A03(c19740oc, "Did you call earlyInit()?");
        throw C0RU.createAndThrow();
    }

    public C0v3 A05() {
        C0v3 c0v3 = this.A0B;
        if (c0v3 != null) {
            return c0v3;
        }
        C06D.A03(c0v3, "Did you call earlyInit()?");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public InterfaceC12750aj A06() {
        InterfaceC12750aj interfaceC12750aj = this.A0Y;
        if (interfaceC12750aj != null) {
            return interfaceC12750aj;
        }
        C17T c17t = new C17T(this, 13);
        this.A0Y = c17t;
        return c17t;
    }

    public boolean A07() {
        C24270xU c24270xU = this.A0C;
        if (c24270xU == null) {
            return true;
        }
        Object obj = c24270xU.A00.get();
        C24750yX.A0C(obj);
        return "".equals(obj) || "browser".equals(obj);
    }

    public static void A01(C21070r1 c21070r1, int i) {
        InterfaceC22950uI interfaceC22950uIA00 = AbstractC23000uN.A00();
        interfaceC22950uIA00.CJh(i, "early_java_init_list_start");
        for (InterfaceC20950qp interfaceC20950qp : c21070r1.A0E) {
            EnumC20980qs enumC20980qsB1U = interfaceC20950qp.B1U();
            String string = enumC20980qsB1U.toString();
            interfaceC22950uIA00.CJh(i, AbstractC10760Rg.A0k("early_java_init_list_", string, "_start"));
            c21070r1.A0A = enumC20980qsB1U;
            interfaceC20950qp.BTN(c21070r1);
            interfaceC22950uIA00.CJh(i, AbstractC10760Rg.A0k("early_java_init_list_", string, "_end"));
        }
        interfaceC22950uIA00.CJh(i, "early_java_init_list_end");
    }
}

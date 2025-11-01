package p000X;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.errorreporting.field.ReportFieldBase;
import com.facebook.errorreporting.field.ReportFieldString;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;

/* renamed from: X.0un, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23260un {
    public static int A0N;
    public static boolean A0O;
    public InterfaceC23310us A00;
    public ScheduledExecutorService A01;
    public InterfaceC12750aj A02;
    public final int A03;
    public final Context A04;
    public final C0q2 A05;
    public final C20910ql A06;
    public final C23200uh A07;
    public final C23250um A08;
    public final Runnable A09;
    public final Set A0A;
    public final Executor A0B;
    public final AtomicInteger A0C;
    public final InterfaceC12750aj A0D;
    public final InterfaceC12750aj A0E;
    public final InterfaceC12750aj A0F;
    public final InterfaceC12750aj A0G;
    public final InterfaceC12750aj A0H;
    public final InterfaceC12750aj A0I;
    public final InterfaceC12750aj A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;

    private int A00(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles(new AnonymousClass184(3));
        int length = (fileArrListFiles == null ? 0 : fileArrListFiles.length) + 1;
        File fileA02 = A02(file, "_report.txt");
        AnonymousClass001.A0F(file, AbstractC10760Rg.A0V("_attempt", length)).createNewFile();
        if (AbstractC22980uL.A04) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("count", String.valueOf(length));
            mapA0w.put("report_id", file.getName());
            mapA0w.put("foreground_report", String.valueOf(AnonymousClass001.A1R(file, "_foreground")));
            if (fileA02 != null) {
                mapA0w.put("report_type", AnonymousClass001.A0d(fileA02.getName(), fileA02.getName().lastIndexOf(46)));
            }
            if (AbstractC22980uL.A04) {
                AbstractC22980uL.A01("ReportSender.attempt", mapA0w);
            }
        }
        return length;
    }

    public static File A02(File file, String str) {
        File[] fileArrListFiles = file.listFiles(new AnonymousClass186(str, 1));
        if (fileArrListFiles == null || fileArrListFiles.length != 1) {
            return null;
        }
        return fileArrListFiles[0];
    }

    public C23260un(Context context, C0q2 c0q2, C20910ql c20910ql, Runnable runnable, Executor executor, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, InterfaceC12750aj interfaceC12750aj3, InterfaceC12750aj interfaceC12750aj4, InterfaceC12750aj interfaceC12750aj5, InterfaceC12750aj interfaceC12750aj6, InterfaceC12750aj interfaceC12750aj7, InterfaceC12750aj interfaceC12750aj8, int i, boolean z, boolean z2, boolean z3) {
        C23250um c23250um = new C23250um();
        this.A0A = AnonymousClass001.A0x();
        this.A0C = new AtomicInteger();
        this.A04 = context;
        this.A0J = interfaceC12750aj;
        this.A0E = interfaceC12750aj2;
        this.A0D = interfaceC12750aj3;
        this.A0G = interfaceC12750aj4;
        this.A07 = new C23200uh(interfaceC12750aj6);
        this.A05 = c0q2;
        this.A0B = executor;
        this.A09 = runnable;
        this.A0F = interfaceC12750aj7;
        this.A0I = interfaceC12750aj8;
        this.A03 = interfaceC12750aj7 == null ? i : 1;
        this.A0M = z3;
        this.A06 = c20910ql;
        this.A08 = c23250um;
        this.A0K = z;
        this.A0L = z2;
        this.A0H = interfaceC12750aj6;
        if (z2) {
            this.A02 = interfaceC12750aj5;
        } else {
            this.A00 = (InterfaceC23310us) interfaceC12750aj5.get();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0207 A[Catch: all -> 0x028c, IOException -> 0x0296, TRY_ENTER, TryCatch #4 {IOException -> 0x0296, blocks: (B:6:0x0017, B:8:0x001f, B:9:0x002e, B:13:0x003d, B:16:0x0049, B:17:0x0060, B:19:0x0077, B:58:0x0142, B:60:0x0146, B:61:0x014b, B:63:0x0155, B:77:0x019a, B:70:0x0176, B:72:0x017c, B:74:0x0183, B:80:0x01ac, B:81:0x01af, B:96:0x01ee, B:100:0x0207, B:102:0x020b, B:104:0x020f, B:106:0x0232, B:108:0x0236, B:112:0x0273, B:114:0x0280, B:109:0x024e, B:111:0x0252, B:95:0x01ea, B:64:0x0168, B:66:0x016c, B:116:0x0284, B:117:0x028b, B:57:0x0136, B:12:0x003c), top: B:130:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x024e A[Catch: all -> 0x028c, IOException -> 0x0296, TryCatch #4 {IOException -> 0x0296, blocks: (B:6:0x0017, B:8:0x001f, B:9:0x002e, B:13:0x003d, B:16:0x0049, B:17:0x0060, B:19:0x0077, B:58:0x0142, B:60:0x0146, B:61:0x014b, B:63:0x0155, B:77:0x019a, B:70:0x0176, B:72:0x017c, B:74:0x0183, B:80:0x01ac, B:81:0x01af, B:96:0x01ee, B:100:0x0207, B:102:0x020b, B:104:0x020f, B:106:0x0232, B:108:0x0236, B:112:0x0273, B:114:0x0280, B:109:0x024e, B:111:0x0252, B:95:0x01ea, B:64:0x0168, B:66:0x016c, B:116:0x0284, B:117:0x028b, B:57:0x0136, B:12:0x003c), top: B:130:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0146 A[Catch: all -> 0x028c, IOException -> 0x0296, TryCatch #4 {IOException -> 0x0296, blocks: (B:6:0x0017, B:8:0x001f, B:9:0x002e, B:13:0x003d, B:16:0x0049, B:17:0x0060, B:19:0x0077, B:58:0x0142, B:60:0x0146, B:61:0x014b, B:63:0x0155, B:77:0x019a, B:70:0x0176, B:72:0x017c, B:74:0x0183, B:80:0x01ac, B:81:0x01af, B:96:0x01ee, B:100:0x0207, B:102:0x020b, B:104:0x020f, B:106:0x0232, B:108:0x0236, B:112:0x0273, B:114:0x0280, B:109:0x024e, B:111:0x0252, B:95:0x01ea, B:64:0x0168, B:66:0x016c, B:116:0x0284, B:117:0x028b, B:57:0x0136, B:12:0x003c), top: B:130:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0155 A[Catch: all -> 0x028c, IOException -> 0x0296, TryCatch #4 {IOException -> 0x0296, blocks: (B:6:0x0017, B:8:0x001f, B:9:0x002e, B:13:0x003d, B:16:0x0049, B:17:0x0060, B:19:0x0077, B:58:0x0142, B:60:0x0146, B:61:0x014b, B:63:0x0155, B:77:0x019a, B:70:0x0176, B:72:0x017c, B:74:0x0183, B:80:0x01ac, B:81:0x01af, B:96:0x01ee, B:100:0x0207, B:102:0x020b, B:104:0x020f, B:106:0x0232, B:108:0x0236, B:112:0x0273, B:114:0x0280, B:109:0x024e, B:111:0x0252, B:95:0x01ea, B:64:0x0168, B:66:0x016c, B:116:0x0284, B:117:0x028b, B:57:0x0136, B:12:0x003c), top: B:130:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0168 A[Catch: all -> 0x028c, IOException -> 0x0296, TryCatch #4 {IOException -> 0x0296, blocks: (B:6:0x0017, B:8:0x001f, B:9:0x002e, B:13:0x003d, B:16:0x0049, B:17:0x0060, B:19:0x0077, B:58:0x0142, B:60:0x0146, B:61:0x014b, B:63:0x0155, B:77:0x019a, B:70:0x0176, B:72:0x017c, B:74:0x0183, B:80:0x01ac, B:81:0x01af, B:96:0x01ee, B:100:0x0207, B:102:0x020b, B:104:0x020f, B:106:0x0232, B:108:0x0236, B:112:0x0273, B:114:0x0280, B:109:0x024e, B:111:0x0252, B:95:0x01ea, B:64:0x0168, B:66:0x016c, B:116:0x0284, B:117:0x028b, B:57:0x0136, B:12:0x003c), top: B:130:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(final InterfaceC20860qg interfaceC20860qg, final C23260un c23260un, final C23300ur c23300ur, final File file) {
        boolean z;
        boolean z2;
        boolean z3;
        Object obj;
        boolean z4;
        boolean zCuq;
        InterfaceC12750aj interfaceC12750aj;
        Object obj2;
        if (!AnonymousClass001.A1R(file, "_sent")) {
            try {
                try {
                    File fileA02 = A02(file, "_report.txt");
                    if (fileA02 == null) {
                        C18960nH.A0O("lacrima", "Cannot find report in %s", file.getName());
                        return false;
                    }
                    File[] fileArrListFiles = file.listFiles(new AnonymousClass184(3));
                    int length = fileArrListFiles == null ? 0 : fileArrListFiles.length;
                    boolean zA1R = AnonymousClass001.A1R(file, "_foreground");
                    if (length == 0) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.put("report_id", file.getName());
                        mapA0w.put("foreground_report", String.valueOf(zA1R));
                        AbstractC22980uL.A00("ReportSender.sendBegin", mapA0w);
                    }
                    final AbstractC20870qh abstractC20870qh = new AbstractC20870qh(interfaceC20860qg) { // from class: X.0GU
                        @Override // p000X.AbstractC20870qh
                        public boolean A00(C0GZ c0gz) {
                            String str = c0gz.A00;
                            if (str == null) {
                                return false;
                            }
                            ReportFieldBase.requiresConsent(str);
                            String str2 = c0gz.A00;
                            C24750yX.A0G(str2, 0);
                            c0gz.A00 = str2;
                            return true;
                        }
                    };
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    File fileA022 = A02(file, "_attach.txt");
                    if (fileA022 != null) {
                        Properties properties = new Properties();
                        try {
                            try {
                                FileReader fileReader = new FileReader(fileA022);
                                try {
                                    properties.load(fileReader);
                                    z = false;
                                    z2 = false;
                                    for (String str : properties.stringPropertyNames()) {
                                        try {
                                            String property = properties.getProperty(str);
                                            if (property != null) {
                                                boolean zStartsWith = str.startsWith("__");
                                                boolean zStartsWith2 = str.startsWith("_r_");
                                                String strReplaceFirst = str.replaceFirst("__", "").replaceFirst("_r_", "");
                                                File file2 = new File(property);
                                                if (zStartsWith2 && !file2.exists()) {
                                                    try {
                                                        AbstractC23000uN.A00().C3q("SenderAttachmentMissingCausingRetry", null, Collections.singletonMap("key", strReplaceFirst));
                                                        z2 = true;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        fileReader.close();
                                                        throw th;
                                                    }
                                                } else if (zStartsWith && !file2.exists()) {
                                                    try {
                                                        C18960nH.A0O("lacrima", "Attachment missing, cannot send: %s %s", strReplaceFirst, file2.getPath());
                                                        z = true;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        try {
                                                            fileReader.close();
                                                        } catch (Throwable th3) {
                                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                                                        }
                                                        throw th;
                                                    }
                                                } else if (file2.exists()) {
                                                    C19690oW.A0B.contains(strReplaceFirst);
                                                    mapA0w2.put(strReplaceFirst, file2);
                                                } else {
                                                    C18960nH.A0O("lacrima", "Attachment missing: %s %s", strReplaceFirst, file2.getPath());
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    }
                                    fileReader.close();
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (IOException e) {
                                e = e;
                                z = false;
                                z2 = false;
                                AbstractC23000uN.A02("lacrima", "Could not read attachment file", e).C3q("ReportSenderReadAttachment", e, null);
                                z3 = c23260un.A0L;
                                if (z3) {
                                }
                                if (!((InterfaceC23310us) obj).ADf(c23260un.A04)) {
                                }
                            }
                        } catch (IOException e2) {
                            e = e2;
                            AbstractC23000uN.A02("lacrima", "Could not read attachment file", e).C3q("ReportSenderReadAttachment", e, null);
                            z3 = c23260un.A0L;
                            if (z3) {
                            }
                            if (!((InterfaceC23310us) obj).ADf(c23260un.A04)) {
                            }
                        }
                    } else {
                        z = false;
                        z2 = false;
                    }
                    z3 = c23260un.A0L;
                    if (z3) {
                        InterfaceC12750aj interfaceC12750aj2 = c23260un.A02;
                        if (interfaceC12750aj2 == null) {
                            C0OO.A00(interfaceC12750aj2);
                            throw C0RU.createAndThrow();
                        }
                        obj = interfaceC12750aj2.get();
                    } else {
                        obj = c23260un.A00;
                        C0OO.A00(obj);
                    }
                    if (!((InterfaceC23310us) obj).ADf(c23260un.A04)) {
                        C18960nH.A0O("lacrima", "Cannot send report: %s, %s", fileA02.getPath(), mapA0w2);
                        C18960nH.A0F("lacrima", "    -> No connection, will try again later");
                        return false;
                    }
                    if (z) {
                        C18960nH.A0O("lacrima", "Cannot send report, required attachment missing: %s, %s", fileA02.getPath(), mapA0w2);
                        c23260un.A00(file);
                        return false;
                    }
                    if (z2) {
                        if (c23260un.A00(file) < 3) {
                            fileA02.getPath();
                            if (c23260un.A01 == null) {
                                ScheduledExecutorService scheduledExecutorService = C20570q8.A06;
                                c23260un.A01 = scheduledExecutorService;
                                scheduledExecutorService.schedule(new Runnable() { // from class: X.0ui
                                    public static final String __redex_internal_original_name = "ReportSender$$ExternalSyntheticLambda1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C23260un c23260un2 = c23260un;
                                        File file3 = file;
                                        try {
                                            C23260un.A03(abstractC20870qh, c23260un2, c23300ur, file3);
                                            c23260un2.A01 = null;
                                        } catch (Throwable th6) {
                                            AbstractC23000uN.A00().C3q("ReportSenderSendInternal", th6, null);
                                            file3.getName();
                                            throw th6;
                                        }
                                    }
                                }, 10L, TimeUnit.SECONDS);
                                return false;
                            }
                        } else {
                            fileA02.getPath();
                        }
                    }
                    fileA02.getPath();
                    int iA00 = c23260un.A00(file);
                    try {
                        if (z3) {
                            InterfaceC12750aj interfaceC12750aj3 = c23260un.A02;
                            if (interfaceC12750aj3 == null) {
                                C0OO.A00(interfaceC12750aj3);
                                throw C0RU.createAndThrow();
                            }
                            obj2 = interfaceC12750aj3.get();
                        } else {
                            obj2 = c23260un.A00;
                            C0OO.A00(obj2);
                        }
                        z4 = true;
                        try {
                            zCuq = ((InterfaceC23310us) obj2).Cuq(abstractC20870qh, fileA02.getParentFile(), fileA02.getName(), mapA0w2, iA00);
                        } catch (IOException e3) {
                            e = e3;
                            InterfaceC22950uI.A01("ReportSenderSendInternal", e);
                            zCuq = false;
                            String strSubstring = fileA02.getName().substring(0, fileA02.getName().lastIndexOf(46));
                            if (zCuq) {
                            }
                            AnonymousClass001.A0F(file, "_sent").createNewFile();
                            c23260un.A05(false);
                            return z4;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        z4 = true;
                    }
                    String strSubstring2 = fileA02.getName().substring(0, fileA02.getName().lastIndexOf(46));
                    if (zCuq) {
                        int i = c23260un.A03;
                        if (iA00 >= i && AbstractC22980uL.A04) {
                            HashMap mapA0w3 = AnonymousClass001.A0w();
                            mapA0w3.put("attempt_count", String.valueOf(iA00));
                            mapA0w3.put("report_id", file.getName());
                            mapA0w3.put("report_type", strSubstring2);
                            mapA0w3.put("foreground_report", String.valueOf(zA1R));
                            AbstractC22980uL.A00("ReportSender.maxAttemptFailed", mapA0w3);
                        }
                        if (iA00 < i || (interfaceC12750aj = c23260un.A0F) == null) {
                            c23260un.A05(false);
                            return false;
                        }
                        ((InterfaceC23310us) interfaceC12750aj.get()).Cuq(abstractC20870qh, fileA02.getParentFile(), fileA02.getName(), mapA0w2, iA00 + 1);
                    } else if (AbstractC22980uL.A04) {
                        HashMap mapA0w4 = AnonymousClass001.A0w();
                        mapA0w4.put("attempt_count", String.valueOf(iA00));
                        mapA0w4.put("report_id", file.getName());
                        mapA0w4.put("report_type", strSubstring2);
                        mapA0w4.put("foreground_report", String.valueOf(zA1R));
                        AbstractC22980uL.A00("ReportSender.sendSuccess", mapA0w4);
                    }
                    AnonymousClass001.A0F(file, "_sent").createNewFile();
                    c23260un.A05(false);
                    return z4;
                } catch (Throwable th6) {
                    InterfaceC22950uI.A01("ReportSenderSendInternal", th6);
                    C18960nH.A0H("lacrima", "Error while sending report", th6);
                    return false;
                }
            } catch (IOException e5) {
                C18960nH.A0H("lacrima", "Error while sending report", e5);
                AbstractC23000uN.A00().C3q("ReportSenderSendInternal", e5, null);
                return false;
            }
        }
        file.getName();
        return false;
    }

    public void A05(boolean z) {
        AbstractC14480df.A01("cleanupSentReports");
        if (z) {
            try {
                C18960nH.A0F("lacrima", "Cleanup sent reports blocking");
            } finally {
                AbstractC14480df.A00();
            }
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C20570q8.A01().execute(new Runnable() { // from class: X.0uj
            public static final String __redex_internal_original_name = "ReportSender$$ExternalSyntheticLambda4";

            @Override // java.lang.Runnable
            public final void run() {
                C23260un c23260un = this.A00;
                CountDownLatch countDownLatch2 = countDownLatch;
                if (c23260un.A08.A00("cleanup")) {
                    return;
                }
                try {
                    c23260un.A05.A03();
                } catch (IOException e) {
                    AbstractC23000uN.A00().C3q("ReportSenderCleanup", e, null);
                }
                if (c23260un.A0M) {
                    AbstractC23000uN.A00().BuI(new C19200nf(c23260un, 4));
                }
                File[] fileArrListFiles = ((C23050uS) c23260un.A07.A00.get()).A01.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        try {
                            File[] fileArrListFiles2 = file.listFiles(new AnonymousClass184(3));
                            int length = fileArrListFiles2 == null ? 0 : fileArrListFiles2.length;
                            C0q2 c0q2 = c23260un.A05;
                            boolean z2 = false;
                            if (length >= c23260un.A03) {
                                z2 = true;
                                c23260un.A09.run();
                            }
                            if (new File(file, "_sent").exists() || z2) {
                                if (C23260un.A0O) {
                                    C18960nH.A0O("lacrima", "Would have deleted: %s", file.getPath());
                                } else if (new File(file, "_sent").exists()) {
                                    synchronized (C0q2.class) {
                                        Iterator it = C0q2.A05.iterator();
                                        while (it.hasNext()) {
                                            it.next();
                                        }
                                        C0q2.A00(c0q2, file, "reports");
                                    }
                                } else if (z2) {
                                    c0q2.A04(file);
                                }
                            }
                        } catch (IOException e2) {
                            AbstractC23000uN.A02("lacrima", "Error while deleting report directory", e2).C3q("ReportSenderPurge", e2, null);
                        }
                    }
                    countDownLatch2.countDown();
                }
            }
        });
        if (z) {
            try {
                countDownLatch.await(10L, TimeUnit.SECONDS);
                C18960nH.A0F("lacrima", "Cleanup sent reports done");
            } catch (InterruptedException e) {
                AbstractC23000uN.A00().C3q("ReportSenderBlockingCleanup", e, null);
            }
        }
    }

    public static long A01(C23260un c23260un, File file) {
        File[] fileArrListFiles;
        long jA01;
        long j = 0;
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    jA01 = file2.length();
                } else if (file2.isDirectory()) {
                    jA01 = A01(c23260un, file2);
                }
                j += jA01;
            }
        }
        return j;
    }

    public void A04(final EnumC20320pd enumC20320pd, boolean z) {
        int iCJf = AbstractC23000uN.A00().CJf("sendPendingReports");
        AbstractC14480df.A01(AbstractC10760Rg.A0k("sendPendingReports.", enumC20320pd.name(), z ? ".blocking" : ""));
        if (z) {
            try {
                C18960nH.A0O("lacrima", "Send pending reports blocking %s", enumC20320pd.prefix);
            } finally {
                AbstractC14480df.A00();
            }
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.A0B.execute(new AbstractRunnableC20480pu() { // from class: X.0ul
            public static final String __redex_internal_original_name = "ReportSender$2";

            /* JADX WARN: Removed duplicated region for block: B:102:0x0223 A[Catch: all -> 0x0471, TRY_LEAVE, TryCatch #9 {all -> 0x0471, blocks: (B:3:0x0025, B:5:0x0033, B:6:0x0035, B:9:0x0038, B:11:0x0057, B:13:0x005a, B:15:0x005e, B:17:0x0064, B:19:0x0072, B:20:0x0077, B:21:0x007a, B:23:0x0099, B:25:0x00a1, B:27:0x00a9, B:29:0x00b7, B:32:0x00c8, B:31:0x00c5, B:34:0x00cd, B:37:0x00dd, B:39:0x00eb, B:41:0x00f3, B:43:0x00fb, B:44:0x00fd, B:46:0x010e, B:47:0x0119, B:48:0x0127, B:51:0x013e, B:55:0x014b, B:57:0x0151, B:58:0x0154, B:77:0x01af, B:89:0x01d6, B:132:0x02cb, B:134:0x02cf, B:136:0x02d6, B:144:0x02f6, B:150:0x0308, B:152:0x030c, B:154:0x0322, B:156:0x032a, B:159:0x0330, B:163:0x0347, B:165:0x0355, B:167:0x0361, B:182:0x03b3, B:170:0x0367, B:172:0x0381, B:174:0x0389, B:176:0x038e, B:180:0x03a7, B:179:0x0394, B:162:0x0343, B:181:0x03ae, B:183:0x03bc, B:185:0x03d8, B:186:0x03dc, B:204:0x041f, B:226:0x044f, B:233:0x0465, B:137:0x02da, B:139:0x02e7, B:141:0x02ec, B:142:0x02ef, B:209:0x042c, B:208:0x0429, B:211:0x042e, B:92:0x01e2, B:94:0x01f7, B:96:0x01ff, B:98:0x020d, B:100:0x0215, B:102:0x0223, B:111:0x0263, B:113:0x0272, B:114:0x0274, B:117:0x027f, B:118:0x0297, B:232:0x0462, B:120:0x02ab, B:82:0x01bc, B:81:0x01b9, B:88:0x01cd, B:83:0x01bd, B:84:0x01c0, B:86:0x01c8, B:127:0x02bb, B:126:0x02b8, B:129:0x02bd, B:212:0x0433, B:227:0x0453, B:187:0x03e1, B:188:0x03e3, B:196:0x03fd, B:197:0x0403, B:202:0x040c, B:203:0x0418, B:221:0x043f, B:103:0x0237, B:107:0x0241, B:109:0x0249, B:110:0x0252, B:223:0x0441, B:224:0x044d), top: B:260:0x0025, inners: #0, #1, #4, #6, #7, #8, #16 }] */
            /* JADX WARN: Removed duplicated region for block: B:120:0x02ab A[Catch: all -> 0x0471, TryCatch #9 {all -> 0x0471, blocks: (B:3:0x0025, B:5:0x0033, B:6:0x0035, B:9:0x0038, B:11:0x0057, B:13:0x005a, B:15:0x005e, B:17:0x0064, B:19:0x0072, B:20:0x0077, B:21:0x007a, B:23:0x0099, B:25:0x00a1, B:27:0x00a9, B:29:0x00b7, B:32:0x00c8, B:31:0x00c5, B:34:0x00cd, B:37:0x00dd, B:39:0x00eb, B:41:0x00f3, B:43:0x00fb, B:44:0x00fd, B:46:0x010e, B:47:0x0119, B:48:0x0127, B:51:0x013e, B:55:0x014b, B:57:0x0151, B:58:0x0154, B:77:0x01af, B:89:0x01d6, B:132:0x02cb, B:134:0x02cf, B:136:0x02d6, B:144:0x02f6, B:150:0x0308, B:152:0x030c, B:154:0x0322, B:156:0x032a, B:159:0x0330, B:163:0x0347, B:165:0x0355, B:167:0x0361, B:182:0x03b3, B:170:0x0367, B:172:0x0381, B:174:0x0389, B:176:0x038e, B:180:0x03a7, B:179:0x0394, B:162:0x0343, B:181:0x03ae, B:183:0x03bc, B:185:0x03d8, B:186:0x03dc, B:204:0x041f, B:226:0x044f, B:233:0x0465, B:137:0x02da, B:139:0x02e7, B:141:0x02ec, B:142:0x02ef, B:209:0x042c, B:208:0x0429, B:211:0x042e, B:92:0x01e2, B:94:0x01f7, B:96:0x01ff, B:98:0x020d, B:100:0x0215, B:102:0x0223, B:111:0x0263, B:113:0x0272, B:114:0x0274, B:117:0x027f, B:118:0x0297, B:232:0x0462, B:120:0x02ab, B:82:0x01bc, B:81:0x01b9, B:88:0x01cd, B:83:0x01bd, B:84:0x01c0, B:86:0x01c8, B:127:0x02bb, B:126:0x02b8, B:129:0x02bd, B:212:0x0433, B:227:0x0453, B:187:0x03e1, B:188:0x03e3, B:196:0x03fd, B:197:0x0403, B:202:0x040c, B:203:0x0418, B:221:0x043f, B:103:0x0237, B:107:0x0241, B:109:0x0249, B:110:0x0252, B:223:0x0441, B:224:0x044d), top: B:260:0x0025, inners: #0, #1, #4, #6, #7, #8, #16 }] */
            /* JADX WARN: Removed duplicated region for block: B:134:0x02cf A[Catch: IOException -> 0x042d, all -> 0x0471, TryCatch #4 {IOException -> 0x042d, blocks: (B:132:0x02cb, B:134:0x02cf, B:136:0x02d6, B:137:0x02da, B:139:0x02e7, B:141:0x02ec, B:142:0x02ef, B:209:0x042c, B:208:0x0429), top: B:250:0x02cb, outer: #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:137:0x02da A[Catch: IOException -> 0x042d, all -> 0x0471, TRY_LEAVE, TryCatch #4 {IOException -> 0x042d, blocks: (B:132:0x02cb, B:134:0x02cf, B:136:0x02d6, B:137:0x02da, B:139:0x02e7, B:141:0x02ec, B:142:0x02ef, B:209:0x042c, B:208:0x0429), top: B:250:0x02cb, outer: #9 }] */
            /* JADX WARN: Removed duplicated region for block: B:144:0x02f6 A[Catch: all -> 0x0471, TRY_ENTER, TryCatch #9 {all -> 0x0471, blocks: (B:3:0x0025, B:5:0x0033, B:6:0x0035, B:9:0x0038, B:11:0x0057, B:13:0x005a, B:15:0x005e, B:17:0x0064, B:19:0x0072, B:20:0x0077, B:21:0x007a, B:23:0x0099, B:25:0x00a1, B:27:0x00a9, B:29:0x00b7, B:32:0x00c8, B:31:0x00c5, B:34:0x00cd, B:37:0x00dd, B:39:0x00eb, B:41:0x00f3, B:43:0x00fb, B:44:0x00fd, B:46:0x010e, B:47:0x0119, B:48:0x0127, B:51:0x013e, B:55:0x014b, B:57:0x0151, B:58:0x0154, B:77:0x01af, B:89:0x01d6, B:132:0x02cb, B:134:0x02cf, B:136:0x02d6, B:144:0x02f6, B:150:0x0308, B:152:0x030c, B:154:0x0322, B:156:0x032a, B:159:0x0330, B:163:0x0347, B:165:0x0355, B:167:0x0361, B:182:0x03b3, B:170:0x0367, B:172:0x0381, B:174:0x0389, B:176:0x038e, B:180:0x03a7, B:179:0x0394, B:162:0x0343, B:181:0x03ae, B:183:0x03bc, B:185:0x03d8, B:186:0x03dc, B:204:0x041f, B:226:0x044f, B:233:0x0465, B:137:0x02da, B:139:0x02e7, B:141:0x02ec, B:142:0x02ef, B:209:0x042c, B:208:0x0429, B:211:0x042e, B:92:0x01e2, B:94:0x01f7, B:96:0x01ff, B:98:0x020d, B:100:0x0215, B:102:0x0223, B:111:0x0263, B:113:0x0272, B:114:0x0274, B:117:0x027f, B:118:0x0297, B:232:0x0462, B:120:0x02ab, B:82:0x01bc, B:81:0x01b9, B:88:0x01cd, B:83:0x01bd, B:84:0x01c0, B:86:0x01c8, B:127:0x02bb, B:126:0x02b8, B:129:0x02bd, B:212:0x0433, B:227:0x0453, B:187:0x03e1, B:188:0x03e3, B:196:0x03fd, B:197:0x0403, B:202:0x040c, B:203:0x0418, B:221:0x043f, B:103:0x0237, B:107:0x0241, B:109:0x0249, B:110:0x0252, B:223:0x0441, B:224:0x044d), top: B:260:0x0025, inners: #0, #1, #4, #6, #7, #8, #16 }] */
            /* JADX WARN: Removed duplicated region for block: B:149:0x0306 A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Removed duplicated region for block: B:152:0x030c A[Catch: all -> 0x0471, TryCatch #9 {all -> 0x0471, blocks: (B:3:0x0025, B:5:0x0033, B:6:0x0035, B:9:0x0038, B:11:0x0057, B:13:0x005a, B:15:0x005e, B:17:0x0064, B:19:0x0072, B:20:0x0077, B:21:0x007a, B:23:0x0099, B:25:0x00a1, B:27:0x00a9, B:29:0x00b7, B:32:0x00c8, B:31:0x00c5, B:34:0x00cd, B:37:0x00dd, B:39:0x00eb, B:41:0x00f3, B:43:0x00fb, B:44:0x00fd, B:46:0x010e, B:47:0x0119, B:48:0x0127, B:51:0x013e, B:55:0x014b, B:57:0x0151, B:58:0x0154, B:77:0x01af, B:89:0x01d6, B:132:0x02cb, B:134:0x02cf, B:136:0x02d6, B:144:0x02f6, B:150:0x0308, B:152:0x030c, B:154:0x0322, B:156:0x032a, B:159:0x0330, B:163:0x0347, B:165:0x0355, B:167:0x0361, B:182:0x03b3, B:170:0x0367, B:172:0x0381, B:174:0x0389, B:176:0x038e, B:180:0x03a7, B:179:0x0394, B:162:0x0343, B:181:0x03ae, B:183:0x03bc, B:185:0x03d8, B:186:0x03dc, B:204:0x041f, B:226:0x044f, B:233:0x0465, B:137:0x02da, B:139:0x02e7, B:141:0x02ec, B:142:0x02ef, B:209:0x042c, B:208:0x0429, B:211:0x042e, B:92:0x01e2, B:94:0x01f7, B:96:0x01ff, B:98:0x020d, B:100:0x0215, B:102:0x0223, B:111:0x0263, B:113:0x0272, B:114:0x0274, B:117:0x027f, B:118:0x0297, B:232:0x0462, B:120:0x02ab, B:82:0x01bc, B:81:0x01b9, B:88:0x01cd, B:83:0x01bd, B:84:0x01c0, B:86:0x01c8, B:127:0x02bb, B:126:0x02b8, B:129:0x02bd, B:212:0x0433, B:227:0x0453, B:187:0x03e1, B:188:0x03e3, B:196:0x03fd, B:197:0x0403, B:202:0x040c, B:203:0x0418, B:221:0x043f, B:103:0x0237, B:107:0x0241, B:109:0x0249, B:110:0x0252, B:223:0x0441, B:224:0x044d), top: B:260:0x0025, inners: #0, #1, #4, #6, #7, #8, #16 }] */
            /* JADX WARN: Removed duplicated region for block: B:179:0x0394 A[Catch: all -> 0x0471, TryCatch #9 {all -> 0x0471, blocks: (B:3:0x0025, B:5:0x0033, B:6:0x0035, B:9:0x0038, B:11:0x0057, B:13:0x005a, B:15:0x005e, B:17:0x0064, B:19:0x0072, B:20:0x0077, B:21:0x007a, B:23:0x0099, B:25:0x00a1, B:27:0x00a9, B:29:0x00b7, B:32:0x00c8, B:31:0x00c5, B:34:0x00cd, B:37:0x00dd, B:39:0x00eb, B:41:0x00f3, B:43:0x00fb, B:44:0x00fd, B:46:0x010e, B:47:0x0119, B:48:0x0127, B:51:0x013e, B:55:0x014b, B:57:0x0151, B:58:0x0154, B:77:0x01af, B:89:0x01d6, B:132:0x02cb, B:134:0x02cf, B:136:0x02d6, B:144:0x02f6, B:150:0x0308, B:152:0x030c, B:154:0x0322, B:156:0x032a, B:159:0x0330, B:163:0x0347, B:165:0x0355, B:167:0x0361, B:182:0x03b3, B:170:0x0367, B:172:0x0381, B:174:0x0389, B:176:0x038e, B:180:0x03a7, B:179:0x0394, B:162:0x0343, B:181:0x03ae, B:183:0x03bc, B:185:0x03d8, B:186:0x03dc, B:204:0x041f, B:226:0x044f, B:233:0x0465, B:137:0x02da, B:139:0x02e7, B:141:0x02ec, B:142:0x02ef, B:209:0x042c, B:208:0x0429, B:211:0x042e, B:92:0x01e2, B:94:0x01f7, B:96:0x01ff, B:98:0x020d, B:100:0x0215, B:102:0x0223, B:111:0x0263, B:113:0x0272, B:114:0x0274, B:117:0x027f, B:118:0x0297, B:232:0x0462, B:120:0x02ab, B:82:0x01bc, B:81:0x01b9, B:88:0x01cd, B:83:0x01bd, B:84:0x01c0, B:86:0x01c8, B:127:0x02bb, B:126:0x02b8, B:129:0x02bd, B:212:0x0433, B:227:0x0453, B:187:0x03e1, B:188:0x03e3, B:196:0x03fd, B:197:0x0403, B:202:0x040c, B:203:0x0418, B:221:0x043f, B:103:0x0237, B:107:0x0241, B:109:0x0249, B:110:0x0252, B:223:0x0441, B:224:0x044d), top: B:260:0x0025, inners: #0, #1, #4, #6, #7, #8, #16 }] */
            /* JADX WARN: Removed duplicated region for block: B:183:0x03bc A[Catch: all -> 0x0471, TryCatch #9 {all -> 0x0471, blocks: (B:3:0x0025, B:5:0x0033, B:6:0x0035, B:9:0x0038, B:11:0x0057, B:13:0x005a, B:15:0x005e, B:17:0x0064, B:19:0x0072, B:20:0x0077, B:21:0x007a, B:23:0x0099, B:25:0x00a1, B:27:0x00a9, B:29:0x00b7, B:32:0x00c8, B:31:0x00c5, B:34:0x00cd, B:37:0x00dd, B:39:0x00eb, B:41:0x00f3, B:43:0x00fb, B:44:0x00fd, B:46:0x010e, B:47:0x0119, B:48:0x0127, B:51:0x013e, B:55:0x014b, B:57:0x0151, B:58:0x0154, B:77:0x01af, B:89:0x01d6, B:132:0x02cb, B:134:0x02cf, B:136:0x02d6, B:144:0x02f6, B:150:0x0308, B:152:0x030c, B:154:0x0322, B:156:0x032a, B:159:0x0330, B:163:0x0347, B:165:0x0355, B:167:0x0361, B:182:0x03b3, B:170:0x0367, B:172:0x0381, B:174:0x0389, B:176:0x038e, B:180:0x03a7, B:179:0x0394, B:162:0x0343, B:181:0x03ae, B:183:0x03bc, B:185:0x03d8, B:186:0x03dc, B:204:0x041f, B:226:0x044f, B:233:0x0465, B:137:0x02da, B:139:0x02e7, B:141:0x02ec, B:142:0x02ef, B:209:0x042c, B:208:0x0429, B:211:0x042e, B:92:0x01e2, B:94:0x01f7, B:96:0x01ff, B:98:0x020d, B:100:0x0215, B:102:0x0223, B:111:0x0263, B:113:0x0272, B:114:0x0274, B:117:0x027f, B:118:0x0297, B:232:0x0462, B:120:0x02ab, B:82:0x01bc, B:81:0x01b9, B:88:0x01cd, B:83:0x01bd, B:84:0x01c0, B:86:0x01c8, B:127:0x02bb, B:126:0x02b8, B:129:0x02bd, B:212:0x0433, B:227:0x0453, B:187:0x03e1, B:188:0x03e3, B:196:0x03fd, B:197:0x0403, B:202:0x040c, B:203:0x0418, B:221:0x043f, B:103:0x0237, B:107:0x0241, B:109:0x0249, B:110:0x0252, B:223:0x0441, B:224:0x044d), top: B:260:0x0025, inners: #0, #1, #4, #6, #7, #8, #16 }] */
            /* JADX WARN: Removed duplicated region for block: B:185:0x03d8 A[Catch: all -> 0x0471, TryCatch #9 {all -> 0x0471, blocks: (B:3:0x0025, B:5:0x0033, B:6:0x0035, B:9:0x0038, B:11:0x0057, B:13:0x005a, B:15:0x005e, B:17:0x0064, B:19:0x0072, B:20:0x0077, B:21:0x007a, B:23:0x0099, B:25:0x00a1, B:27:0x00a9, B:29:0x00b7, B:32:0x00c8, B:31:0x00c5, B:34:0x00cd, B:37:0x00dd, B:39:0x00eb, B:41:0x00f3, B:43:0x00fb, B:44:0x00fd, B:46:0x010e, B:47:0x0119, B:48:0x0127, B:51:0x013e, B:55:0x014b, B:57:0x0151, B:58:0x0154, B:77:0x01af, B:89:0x01d6, B:132:0x02cb, B:134:0x02cf, B:136:0x02d6, B:144:0x02f6, B:150:0x0308, B:152:0x030c, B:154:0x0322, B:156:0x032a, B:159:0x0330, B:163:0x0347, B:165:0x0355, B:167:0x0361, B:182:0x03b3, B:170:0x0367, B:172:0x0381, B:174:0x0389, B:176:0x038e, B:180:0x03a7, B:179:0x0394, B:162:0x0343, B:181:0x03ae, B:183:0x03bc, B:185:0x03d8, B:186:0x03dc, B:204:0x041f, B:226:0x044f, B:233:0x0465, B:137:0x02da, B:139:0x02e7, B:141:0x02ec, B:142:0x02ef, B:209:0x042c, B:208:0x0429, B:211:0x042e, B:92:0x01e2, B:94:0x01f7, B:96:0x01ff, B:98:0x020d, B:100:0x0215, B:102:0x0223, B:111:0x0263, B:113:0x0272, B:114:0x0274, B:117:0x027f, B:118:0x0297, B:232:0x0462, B:120:0x02ab, B:82:0x01bc, B:81:0x01b9, B:88:0x01cd, B:83:0x01bd, B:84:0x01c0, B:86:0x01c8, B:127:0x02bb, B:126:0x02b8, B:129:0x02bd, B:212:0x0433, B:227:0x0453, B:187:0x03e1, B:188:0x03e3, B:196:0x03fd, B:197:0x0403, B:202:0x040c, B:203:0x0418, B:221:0x043f, B:103:0x0237, B:107:0x0241, B:109:0x0249, B:110:0x0252, B:223:0x0441, B:224:0x044d), top: B:260:0x0025, inners: #0, #1, #4, #6, #7, #8, #16 }] */
            /* JADX WARN: Removed duplicated region for block: B:186:0x03dc A[Catch: all -> 0x0471, TRY_LEAVE, TryCatch #9 {all -> 0x0471, blocks: (B:3:0x0025, B:5:0x0033, B:6:0x0035, B:9:0x0038, B:11:0x0057, B:13:0x005a, B:15:0x005e, B:17:0x0064, B:19:0x0072, B:20:0x0077, B:21:0x007a, B:23:0x0099, B:25:0x00a1, B:27:0x00a9, B:29:0x00b7, B:32:0x00c8, B:31:0x00c5, B:34:0x00cd, B:37:0x00dd, B:39:0x00eb, B:41:0x00f3, B:43:0x00fb, B:44:0x00fd, B:46:0x010e, B:47:0x0119, B:48:0x0127, B:51:0x013e, B:55:0x014b, B:57:0x0151, B:58:0x0154, B:77:0x01af, B:89:0x01d6, B:132:0x02cb, B:134:0x02cf, B:136:0x02d6, B:144:0x02f6, B:150:0x0308, B:152:0x030c, B:154:0x0322, B:156:0x032a, B:159:0x0330, B:163:0x0347, B:165:0x0355, B:167:0x0361, B:182:0x03b3, B:170:0x0367, B:172:0x0381, B:174:0x0389, B:176:0x038e, B:180:0x03a7, B:179:0x0394, B:162:0x0343, B:181:0x03ae, B:183:0x03bc, B:185:0x03d8, B:186:0x03dc, B:204:0x041f, B:226:0x044f, B:233:0x0465, B:137:0x02da, B:139:0x02e7, B:141:0x02ec, B:142:0x02ef, B:209:0x042c, B:208:0x0429, B:211:0x042e, B:92:0x01e2, B:94:0x01f7, B:96:0x01ff, B:98:0x020d, B:100:0x0215, B:102:0x0223, B:111:0x0263, B:113:0x0272, B:114:0x0274, B:117:0x027f, B:118:0x0297, B:232:0x0462, B:120:0x02ab, B:82:0x01bc, B:81:0x01b9, B:88:0x01cd, B:83:0x01bd, B:84:0x01c0, B:86:0x01c8, B:127:0x02bb, B:126:0x02b8, B:129:0x02bd, B:212:0x0433, B:227:0x0453, B:187:0x03e1, B:188:0x03e3, B:196:0x03fd, B:197:0x0403, B:202:0x040c, B:203:0x0418, B:221:0x043f, B:103:0x0237, B:107:0x0241, B:109:0x0249, B:110:0x0252, B:223:0x0441, B:224:0x044d), top: B:260:0x0025, inners: #0, #1, #4, #6, #7, #8, #16 }] */
            /* JADX WARN: Removed duplicated region for block: B:311:0x01aa A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0196  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x01a2 A[Catch: all -> 0x01b3, TryCatch #11 {all -> 0x01b3, blocks: (B:59:0x015e, B:73:0x0198, B:75:0x01a2, B:76:0x01aa, B:69:0x0183, B:71:0x018d, B:65:0x016e, B:67:0x0178), top: B:263:0x015e }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                Properties properties;
                InterfaceC20860qg c0gt;
                boolean z2;
                InterfaceC12750aj interfaceC12750aj;
                Properties properties2;
                long j;
                long j2;
                String string;
                String str;
                int iIndexOf;
                File[] fileArrListFiles;
                C23260un c23260un = this;
                EnumC20320pd enumC20320pd2 = enumC20320pd;
                Properties properties3 = null;
                int iCJf2 = AbstractC23000uN.A00().CJf("sendPendingReportsInternal");
                String strName = enumC20320pd2.name();
                AbstractC14480df.A01(AbstractC10760Rg.A0Z("sendPendingReportsInternal.", strName));
                try {
                    C23250um c23250um = c23260un.A08;
                    if (!c23250um.A00(AbstractC10760Rg.A0Z("send_", strName))) {
                        synchronized (c23250um.A00) {
                            try {
                            } finally {
                            }
                        }
                        C23200uh c23200uh = c23260un.A07;
                        EnumC20320pd[] enumC20320pdArr = {enumC20320pd2};
                        ArrayList[] arrayListArr = {AnonymousClass001.A0t()};
                        File[] fileArrListFiles2 = ((C23050uS) c23200uh.A00.get()).A01.listFiles();
                        if (fileArrListFiles2 != null) {
                            for (File file : fileArrListFiles2) {
                                if (file != null && file.isDirectory() && file.getName().startsWith(enumC20320pdArr[0].prefix)) {
                                    arrayListArr[0].add(file);
                                }
                            }
                        }
                        ArrayList arrayList = arrayListArr[0];
                        File[] fileArr = new C23190ug[]{new C23190ug((File[]) arrayList.toArray(new File[arrayList.size()]))}[0].A00;
                        C20910ql c20910ql = c23260un.A06;
                        if (c20910ql != null && (fileArrListFiles = c20910ql.A05.listFiles()) != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            for (File file2 : fileArrListFiles) {
                                long jLastModified = jCurrentTimeMillis - file2.lastModified();
                                if (jLastModified < 0 || jLastModified > TimeUnit.MILLISECONDS.convert(3L, TimeUnit.DAYS)) {
                                    file2.delete();
                                }
                            }
                        }
                        if (fileArr != null) {
                            final HashMap mapA0w = AnonymousClass001.A0w();
                            final HashMap mapA0w2 = AnonymousClass001.A0w();
                            for (File file3 : fileArr) {
                                String name = file3.getName();
                                int iLastIndexOf = name.lastIndexOf(95);
                                if (iLastIndexOf >= 0 && iLastIndexOf < name.length() - 1 && (iIndexOf = name.indexOf(45, iLastIndexOf)) >= 0) {
                                    try {
                                        mapA0w.put(file3, Long.valueOf(Long.parseLong(name.substring(iLastIndexOf + 1, iIndexOf))));
                                    } catch (NumberFormatException e) {
                                        AbstractC23000uN.A00().C3q("ReportSenderNumFormat", e, null);
                                    }
                                }
                                mapA0w2.put(file3, Long.valueOf(file3.lastModified()));
                            }
                            Arrays.sort(fileArr, new Comparator() { // from class: X.0uk
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    Map map = mapA0w;
                                    Map map2 = mapA0w2;
                                    Number number = (Number) map.get(obj);
                                    Number number2 = (Number) map.get(obj2);
                                    if (number == null || number2 == null) {
                                        number = (Number) map2.get(obj);
                                        if (number == null) {
                                            number = 0L;
                                        }
                                        number2 = (Number) map2.get(obj2);
                                        if (number2 == null) {
                                            number2 = 0L;
                                        }
                                    }
                                    return (int) (number.longValue() - number2.longValue());
                                }
                            });
                            c23260un.A0C.getAndIncrement();
                            C23300ur c23300ur = new C23300ur();
                            for (File file4 : fileArr) {
                                File fileA02 = C23260un.A02(file4, "_report.txt");
                                if (c20910ql == null) {
                                    properties = null;
                                    if (fileA02 != null) {
                                        if (c23260un.A0K) {
                                        }
                                        if (c20910ql == null) {
                                        }
                                        interfaceC12750aj = c23260un.A0I;
                                        if (interfaceC12750aj == null) {
                                        }
                                    } else {
                                        continue;
                                    }
                                } else if (fileA02 == null) {
                                    continue;
                                } else {
                                    boolean z3 = c20910ql.A08;
                                    if (z3) {
                                        properties = new Properties();
                                        try {
                                            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileA02));
                                            try {
                                                boolean z4 = false;
                                                boolean z5 = false;
                                                boolean z6 = false;
                                                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                                    if (!z4) {
                                                        String str2 = AbstractC19630oQ.A4p.name;
                                                        if (line.startsWith(str2)) {
                                                            properties.setProperty(str2, C20910ql.A00(line));
                                                            z4 = true;
                                                        } else {
                                                            if (z5) {
                                                                if (!z6) {
                                                                    str = AbstractC19630oQ.A1g.name;
                                                                    if (!line.startsWith(str)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else if (z5) {
                                                        if (z6) {
                                                            break;
                                                        }
                                                        str = AbstractC19630oQ.A1g.name;
                                                        if (!line.startsWith(str)) {
                                                            properties.setProperty(str, C20910ql.A00(line));
                                                            z6 = true;
                                                        }
                                                    }
                                                    String str3 = AbstractC19630oQ.A3P.name;
                                                    if (line.startsWith(str3)) {
                                                        properties.setProperty(str3, C20910ql.A00(line));
                                                        z5 = true;
                                                    }
                                                }
                                                bufferedReader.close();
                                            } catch (Throwable th) {
                                                try {
                                                    bufferedReader.close();
                                                } catch (Throwable th2) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                                }
                                                throw th;
                                            }
                                        } catch (IOException e2) {
                                            AbstractC23000uN.A00().C3q("ReboundTimeReadRelevantProp", e2, null);
                                        }
                                    } else {
                                        properties = new Properties();
                                        try {
                                            FileInputStream fileInputStream = new FileInputStream(fileA02);
                                            try {
                                                properties.load(fileInputStream);
                                                fileInputStream.close();
                                            } catch (Throwable th3) {
                                                try {
                                                    fileInputStream.close();
                                                } catch (Throwable th4) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                                }
                                                throw th3;
                                            }
                                        } catch (IOException | IllegalArgumentException e3) {
                                            AbstractC23000uN.A00().C3q("ReboundTimeReadAllProp", e3, null);
                                            properties = null;
                                        }
                                    }
                                    ReportFieldString reportFieldString = AbstractC19630oQ.A4p;
                                    try {
                                        if (properties.getProperty(reportFieldString.name) == null) {
                                            properties2 = null;
                                        } else {
                                            properties2 = new Properties();
                                            String property = properties.getProperty(AbstractC19630oQ.A3P.name);
                                            if (TextUtils.isEmpty(property)) {
                                                j = 0;
                                            } else {
                                                j = Long.parseLong(property);
                                                if (j == 0) {
                                                }
                                                j2 = (j - 1) * 1000;
                                                if (j2 > 0) {
                                                    Lock lock = c20910ql.A07;
                                                    lock.lock();
                                                    for (long nanos = TimeUnit.MILLISECONDS.toNanos(c20910ql.A03 - (System.currentTimeMillis() - j2)); c20910ql.A02 == 0 && nanos > 0; nanos = c20910ql.A06.awaitNanos(nanos)) {
                                                        try {
                                                            try {
                                                            } catch (InterruptedException e4) {
                                                                AbstractC23000uN.A00().C3q("ReboundTimeWaitForeground", e4, null);
                                                            }
                                                        } catch (Throwable th5) {
                                                            lock.unlock();
                                                            throw th5;
                                                        }
                                                    }
                                                    Pair pair = new Pair(Long.valueOf(c20910ql.A02), Integer.valueOf(c20910ql.A00));
                                                    lock.unlock();
                                                    long jLongValue = ((Long) pair.first).longValue();
                                                    if (jLongValue > 0) {
                                                        long j3 = jLongValue - j2;
                                                        synchronized (c20910ql) {
                                                            try {
                                                                properties.getProperty(reportFieldString.name);
                                                                string = Long.toString(j3);
                                                            } finally {
                                                            }
                                                        }
                                                        properties2.setProperty(AbstractC19630oQ.A2o.name, string);
                                                        properties2.setProperty(AbstractC19630oQ.A9a.name, Integer.toString(AnonymousClass001.A02(pair.second)));
                                                    }
                                                    properties2.setProperty(AbstractC19630oQ.A2q.name, Long.toString(SystemClock.uptimeMillis() - c20910ql.A01));
                                                }
                                                if (z3) {
                                                    properties.putAll(properties2);
                                                }
                                                if (c23260un.A0K) {
                                                    Properties properties4 = new Properties();
                                                    FileReader fileReader = new FileReader(fileA02);
                                                    try {
                                                        properties4.load(fileReader);
                                                        fileReader.close();
                                                        if (properties != null) {
                                                            properties4.putAll(properties);
                                                        }
                                                        c0gt = new C0GT(properties4);
                                                    } catch (Throwable th6) {
                                                        try {
                                                            fileReader.close();
                                                        } catch (Throwable th7) {
                                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th6, th7);
                                                        }
                                                        throw th6;
                                                    }
                                                } else {
                                                    c0gt = new InterfaceC20860qg(fileA02) { // from class: X.0GS
                                                        public C0GT A00;
                                                        public BufferedReader A01;
                                                        public boolean A02 = false;
                                                        public final File A03;

                                                        @Override // p000X.InterfaceC20860qg
                                                        public void A63(Properties properties5) {
                                                            C0GT c0gt2 = this.A00;
                                                            if (c0gt2 == null) {
                                                                c0gt2 = new C0GT();
                                                                this.A00 = c0gt2;
                                                            }
                                                            c0gt2.A63(properties5);
                                                        }

                                                        /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
                                                        
                                                            r10 = r11.length();
                                                            r9 = new java.lang.StringBuilder(r10);
                                                            r7 = new char[4];
                                                            r2 = 0;
                                                            r16 = true;
                                                            r1 = false;
                                                            r15 = false;
                                                            r14 = 0;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
                                                        
                                                            if (r2 >= r10) goto L106;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
                                                        
                                                            r12 = r11.charAt(r2);
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
                                                        
                                                            if (r1 == false) goto L29;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
                                                        
                                                            r0 = r14 + 1;
                                                            r7[r14] = r12;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
                                                        
                                                            if (r0 != 4) goto L28;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
                                                        
                                                            r9.append((char) java.lang.Integer.parseInt(new java.lang.String(r7), 16));
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
                                                        
                                                            r13 = move-exception;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
                                                        
                                                            p000X.AbstractC23000uN.A00().C3q("InvalidHexNum", r13, null);
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
                                                        
                                                            r14 = r0;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
                                                        
                                                            if (r15 == false) goto L68;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
                                                        
                                                            if (r12 == ' ') goto L60;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
                                                        
                                                            r0 = '!';
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:33:0x008a, code lost:
                                                        
                                                            if (r12 == '!') goto L59;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:34:0x008c, code lost:
                                                        
                                                            r0 = '#';
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:35:0x008e, code lost:
                                                        
                                                            if (r12 == '#') goto L59;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:36:0x0090, code lost:
                                                        
                                                            r0 = ':';
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:37:0x0092, code lost:
                                                        
                                                            if (r12 == ':') goto L59;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
                                                        
                                                            r0 = '=';
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:39:0x0096, code lost:
                                                        
                                                            if (r12 == '=') goto L59;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:40:0x0098, code lost:
                                                        
                                                            if (r12 == '\\') goto L58;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:42:0x009c, code lost:
                                                        
                                                            if (r12 == 'f') goto L55;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:44:0x00a0, code lost:
                                                        
                                                            if (r12 == 'n') goto L54;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:46:0x00a4, code lost:
                                                        
                                                            if (r12 == 'r') goto L53;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:48:0x00a8, code lost:
                                                        
                                                            if (r12 == 't') goto L52;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:50:0x00ac, code lost:
                                                        
                                                            if (r12 == 'u') goto L66;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:52:0x00af, code lost:
                                                        
                                                            r12 = '\t';
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
                                                        
                                                            r12 = '\r';
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:54:0x00b5, code lost:
                                                        
                                                            r12 = '\n';
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:55:0x00b8, code lost:
                                                        
                                                            r12 = '\f';
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:56:0x00bb, code lost:
                                                        
                                                            r9.append('\\');
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:57:0x00be, code lost:
                                                        
                                                            r9.append(r12);
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:58:0x00c2, code lost:
                                                        
                                                            r9.append('\\');
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:59:0x00c6, code lost:
                                                        
                                                            r9.append(r0);
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:60:0x00ca, code lost:
                                                        
                                                            if (r16 != false) goto L64;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:62:0x00d0, code lost:
                                                        
                                                            if (r9.length() == 0) goto L64;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:63:0x00d2, code lost:
                                                        
                                                            r9.append('\\');
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:64:0x00d5, code lost:
                                                        
                                                            r9.append(' ');
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:65:0x00d8, code lost:
                                                        
                                                            r1 = false;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:66:0x00da, code lost:
                                                        
                                                            r1 = true;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:67:0x00db, code lost:
                                                        
                                                            r15 = false;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:69:0x00df, code lost:
                                                        
                                                            if (r12 != '\\') goto L71;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:70:0x00e1, code lost:
                                                        
                                                            r15 = true;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:71:0x00e3, code lost:
                                                        
                                                            if (r16 == false) goto L77;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:73:0x00e7, code lost:
                                                        
                                                            if (r12 == '=') goto L76;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:75:0x00eb, code lost:
                                                        
                                                            if (r12 != ':') goto L77;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:76:0x00ed, code lost:
                                                        
                                                            r18.A00 = r9.toString();
                                                            r9.delete(0, r9.length());
                                                            r16 = false;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:77:0x00fd, code lost:
                                                        
                                                            r9.append(r12);
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:80:0x0107, code lost:
                                                        
                                                            r0 = r9.toString();
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:81:0x010b, code lost:
                                                        
                                                            if (r16 == false) goto L83;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:82:0x010d, code lost:
                                                        
                                                            r18.A00 = r0;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:83:0x0110, code lost:
                                                        
                                                            r18.A01 = r0;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:93:0x0140, code lost:
                                                        
                                                            return true;
                                                         */
                                                        /* JADX WARN: Code restructure failed: missing block: B:94:0x0141, code lost:
                                                        
                                                            return true;
                                                         */
                                                        @Override // p000X.InterfaceC20860qg
                                                        /*
                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                        */
                                                        public boolean B21(C0GZ c0gz) throws IOException {
                                                            if (!this.A02) {
                                                                while (true) {
                                                                    try {
                                                                        String line2 = this.A01.readLine();
                                                                        if (line2 != null) {
                                                                            String strTrim = line2.trim();
                                                                            if (!strTrim.startsWith("#") && !strTrim.startsWith("!")) {
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            this.A02 = true;
                                                                            this.A01.close();
                                                                            C0GT c0gt2 = this.A00;
                                                                            if (c0gt2 != null) {
                                                                                return c0gt2.B21(c0gz);
                                                                            }
                                                                            return false;
                                                                        }
                                                                    } catch (IOException e5) {
                                                                        AbstractC23000uN.A00().C3q("GetNextProp", e5, null);
                                                                        C18960nH.A0Q("lacrima", e5, "Error reading properties from file");
                                                                        if (!this.A02) {
                                                                            this.A02 = true;
                                                                            try {
                                                                                this.A01.close();
                                                                            } catch (IOException e6) {
                                                                                AbstractC23000uN.A00().C3q("ClosePropReader", e6, null);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            C0GT c0gt3 = this.A00;
                                                            if (c0gt3 != null) {
                                                                return c0gt3.B21(c0gz);
                                                            }
                                                            return false;
                                                            boolean z7 = false;
                                                            int i = 0;
                                                            int i2 = i2 + 1;
                                                        }

                                                        @Override // p000X.InterfaceC20860qg
                                                        public void reset() {
                                                            try {
                                                                this.A01 = new BufferedReader(new FileReader(this.A03));
                                                                this.A02 = false;
                                                            } catch (FileNotFoundException e5) {
                                                                AbstractC23000uN.A00().C3q("PropIteFromFileReset", e5, null);
                                                                this.A02 = true;
                                                            }
                                                            C0GT c0gt2 = this.A00;
                                                            if (c0gt2 != null) {
                                                                c0gt2.A00 = null;
                                                            }
                                                        }

                                                        {
                                                            this.A03 = fileA02;
                                                            this.A01 = new BufferedReader(new FileReader(fileA02));
                                                        }

                                                        @Override // p000X.InterfaceC20860qg
                                                        public Properties Aay() {
                                                            throw C0RU.createAndThrow();
                                                        }

                                                        @Override // p000X.InterfaceC20860qg
                                                        public String[] B81(List list) {
                                                            String str4;
                                                            String[] strArr = new String[list.size()];
                                                            C0GZ c0gz = new C0GZ();
                                                            while (B21(c0gz)) {
                                                                for (int i = 0; i < list.size(); i++) {
                                                                    if (strArr[i] == null && (str4 = c0gz.A00) != null && str4.equals(list.get(i))) {
                                                                        strArr[i] = c0gz.A01;
                                                                    }
                                                                }
                                                            }
                                                            reset();
                                                            return strArr;
                                                        }
                                                    };
                                                    if (properties != null) {
                                                        c0gt.A63(properties);
                                                    }
                                                }
                                                if (c20910ql == null && enumC20320pd2 == EnumC20320pd.LARGE_REPORT && properties != null) {
                                                    z2 = true;
                                                    properties3 = properties;
                                                }
                                                interfaceC12750aj = c23260un.A0I;
                                                if (interfaceC12750aj == null) {
                                                    C23290uq c23290uq = (C23290uq) interfaceC12750aj.get();
                                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                    String name2 = file4.getName();
                                                    int i = (name2.contains("_anr") || name2.contains("_soft_error")) ? 5 : c23290uq.A00;
                                                    if (i != 0) {
                                                        Map map = c23290uq.A02;
                                                        Long l = (Long) map.get(C23290uq.A00(file4, "reportSentCounter"));
                                                        long jLongValue2 = l == null ? 0L : l.longValue();
                                                        Long l2 = (Long) map.get(C23290uq.A00(file4, "lastSentTime"));
                                                        if (l2 != null) {
                                                            long jLongValue3 = l2.longValue();
                                                            if (jLongValue3 == 0) {
                                                                AnonymousClass001.A1B(C23290uq.A00(file4, "reportSentCounter"), 1L, map);
                                                                AnonymousClass001.A1B(C23290uq.A00(file4, "lastSentTime"), jCurrentTimeMillis2, map);
                                                                C23260un.A0N++;
                                                                int iCJf3 = AbstractC23000uN.A00().CJf("Report Send");
                                                                file4.getName();
                                                                if (file4.exists()) {
                                                                    file4.getName();
                                                                } else {
                                                                    AbstractC14480df.A01("ReportSender.sendInternal");
                                                                    try {
                                                                        Set set = c23260un.A0A;
                                                                        synchronized (set) {
                                                                            try {
                                                                                if (set.contains(file4)) {
                                                                                    C18960nH.A0O("lacrima", "Report sender attempt already in progress: %s", file4.getName());
                                                                                } else {
                                                                                    set.add(file4);
                                                                                    boolean zA03 = C23260un.A03(c0gt, c23260un, c23300ur, file4);
                                                                                    synchronized (set) {
                                                                                        try {
                                                                                            set.remove(file4);
                                                                                        } finally {
                                                                                        }
                                                                                    }
                                                                                    if (zA03 && z2) {
                                                                                        file4.getName();
                                                                                        properties3.getProperty(AbstractC19630oQ.A4p.name);
                                                                                    }
                                                                                    AbstractC23000uN.A00().CJe(iCJf3, null);
                                                                                }
                                                                            } catch (Throwable th8) {
                                                                                throw th8;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th9) {
                                                                        try {
                                                                            AbstractC23000uN.A00().C3q("ReportSenderSend", th9, null);
                                                                            file4.getName();
                                                                            throw th9;
                                                                        } finally {
                                                                            AbstractC14480df.A00();
                                                                        }
                                                                    }
                                                                }
                                                            } else if (jLongValue2 < i) {
                                                                AnonymousClass001.A1B(C23290uq.A00(file4, "reportSentCounter"), jLongValue2 + 1, map);
                                                                C23260un.A0N++;
                                                                int iCJf32 = AbstractC23000uN.A00().CJf("Report Send");
                                                                file4.getName();
                                                                if (file4.exists()) {
                                                                }
                                                            } else {
                                                                long minutes = TimeUnit.MILLISECONDS.toMinutes(Math.abs(System.currentTimeMillis() - jLongValue3));
                                                                String name3 = file4.getName();
                                                                if (minutes < ((name3.contains("_anr") || name3.contains("_soft_error")) ? 30 : c23290uq.A01)) {
                                                                    C18960nH.A0F("lacrima", "Throttling report sending as it has exceeded report count in window");
                                                                }
                                                                AnonymousClass001.A1B(C23290uq.A00(file4, "reportSentCounter"), 1L, map);
                                                                AnonymousClass001.A1B(C23290uq.A00(file4, "lastSentTime"), jCurrentTimeMillis2, map);
                                                                C23260un.A0N++;
                                                                int iCJf322 = AbstractC23000uN.A00().CJf("Report Send");
                                                                file4.getName();
                                                                if (file4.exists()) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    interfaceC12750aj.get();
                                                } else {
                                                    C23260un.A0N++;
                                                    int iCJf3222 = AbstractC23000uN.A00().CJf("Report Send");
                                                    file4.getName();
                                                    if (file4.exists()) {
                                                    }
                                                }
                                            }
                                            String property2 = properties.getProperty(AbstractC19630oQ.A1g.name);
                                            if (!TextUtils.isEmpty(property2)) {
                                                j = Long.parseLong(property2);
                                            }
                                            j2 = (j - 1) * 1000;
                                            if (j2 > 0) {
                                            }
                                            if (z3) {
                                            }
                                            if (c23260un.A0K) {
                                            }
                                            z2 = c20910ql == null ? false : false;
                                            interfaceC12750aj = c23260un.A0I;
                                            if (interfaceC12750aj == null) {
                                            }
                                        }
                                        if (c23260un.A0K) {
                                        }
                                        if (c20910ql == null) {
                                        }
                                        interfaceC12750aj = c23260un.A0I;
                                        if (interfaceC12750aj == null) {
                                        }
                                    } catch (IOException e5) {
                                        InterfaceC22950uI.A01("ReportSenderSendPendingInternal", e5);
                                    }
                                    properties = properties2;
                                }
                            }
                        }
                        AbstractC23000uN.A00().CJe(iCJf2, null);
                    }
                    AbstractC14480df.A00();
                    countDownLatch.countDown();
                } catch (Throwable th10) {
                    try {
                        InterfaceC22950uI.A01("ReportSenderSendPendingInternal", th10);
                        throw th10;
                    } catch (Throwable th11) {
                        AbstractC14480df.A00();
                        throw th11;
                    }
                }
            }
        });
        if (z) {
            try {
                countDownLatch.await(10L, TimeUnit.SECONDS);
                C18960nH.A0F("lacrima", "Send pending reports done");
            } catch (InterruptedException e) {
                AbstractC23000uN.A00().C3q("ReportSenderSendPending", e, null);
            }
        }
        AbstractC23000uN.A00().CJe(iCJf, null);
    }
}

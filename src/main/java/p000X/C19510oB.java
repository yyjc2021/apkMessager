package p000X;

import android.app.ActivityManager;
import android.os.SystemClock;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.errorreporting.field.ReportFieldBase;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: X.0oB */
/* loaded from: classes.dex */
public final class C19510oB {
    public static volatile C21660s1 A04;
    public static volatile String A05;
    public static volatile boolean A06;
    public static final ExecutorService A03 = Executors.newSingleThreadExecutor();
    public static final Set A02 = AnonymousClass001.A0x();
    public static final Set A01 = AnonymousClass001.A0x();
    public static final List A00 = AnonymousClass001.A0t();

    public static long A00() {
        if (A04 == null) {
            return 0L;
        }
        return A04.A00;
    }

    public static String A01() {
        return A04 == null ? "" : A04.A03;
    }

    public static String A02() {
        String str;
        return (A04 == null || (str = A04.A05) == null) ? XplatRemoteAsset.UNKNOWN : str;
    }

    public static synchronized void A03(InterfaceC19490o9 interfaceC19490o9) {
        A01.add(interfaceC19490o9);
    }

    public static synchronized void A04(InterfaceC13200bS interfaceC13200bS, boolean z) {
        A02.add(interfaceC13200bS);
        if (z && A06) {
            final HashSet hashSetA0x = AnonymousClass001.A0x();
            hashSetA0x.add(interfaceC13200bS);
            A03.execute(new Runnable() { // from class: X.0Oy
                public static final String __redex_internal_original_name = "GlobalAppState$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    Set set = hashSetA0x;
                    boolean z2 = C19510oB.A06;
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC13200bS) it.next()).BpL();
                    }
                }
            });
        }
    }

    public static void A05(ReportFieldBase reportFieldBase) {
        if (A04 != null) {
            C20800qY.A00.A01(reportFieldBase, EnumC20320pd.CRITICAL_REPORT);
        }
    }

    public static void A06(ReportFieldBase reportFieldBase, String str) {
        if (A04 != null) {
            C20800qY.A00.A02(reportFieldBase, EnumC20320pd.CRITICAL_REPORT, str);
        }
    }

    public static synchronized void A07(String str) {
        if (A04 != null && A04 != null) {
            final C21660s1 c21660s1 = A04;
            final String strReplace = str.replace(',', '_');
            StringBuilder sb = c21660s1.A08;
            synchronized (sb) {
                Set set = c21660s1.A09;
                if (!set.contains(strReplace)) {
                    if (!set.isEmpty()) {
                        sb.append(',');
                    }
                    sb.append(strReplace);
                    set.add(strReplace);
                    if (c21660s1.A0C != null) {
                        C20570q8.A01().execute(new Runnable() { // from class: X.0rz
                            public static final String __redex_internal_original_name = "StartupConfig$AppStateImpl$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                                C21660s1 c21660s12 = c21660s1;
                                String str2 = strReplace;
                                File fileA0F = AnonymousClass001.A0F(c21660s12.A0C, "navmodules.txt");
                                boolean zExists = fileA0F.exists();
                                try {
                                    FileWriter fileWriter = new FileWriter(fileA0F, true);
                                    if (zExists) {
                                        try {
                                            fileWriter.write(44);
                                        } finally {
                                        }
                                    }
                                    fileWriter.write(str2);
                                    fileWriter.close();
                                } catch (IOException e) {
                                    AbstractC23000uN.A02("lacrima", "Saving granular exposures failed", e).C3q("StartupConfigGEWriting", e, null);
                                }
                            }
                        });
                    }
                }
            }
            c21660s1.A01 = SystemClock.uptimeMillis();
        }
    }

    public static boolean A08() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo.importance == 100;
    }

    public static boolean A09() {
        if (A04 == null) {
            return false;
        }
        return A04.A06;
    }
}

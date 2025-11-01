package p000X;

import android.app.Application;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.build.BuildConstants;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Iterator;

/* renamed from: X.3oX */
/* loaded from: classes3.dex */
public final class C80553oX {
    public static boolean A0N;
    public int A00;
    public int A01;
    public File A02;
    public CharSequence A03;
    public String A04;
    public final C80503oS A05;
    public final C4ZW A06;
    public final InterfaceC93424Zc A07;
    public final C80563oY A08;
    public final C4ZS A09;
    public final C80483oQ A0A;
    public final C80433oK A0B;
    public final File A0C;
    public final String A0D;
    public final String A0E;
    public final StringBuilder A0H;
    public final StringBuilder A0I;
    public final StringBuilder A0J;
    public final StringBuilder A0K;
    public final Context A0L;
    public final C80413oI A0M;
    public final StringBuilder A0G = new StringBuilder(512);
    public final StringBuilder A0F = new StringBuilder(4096);

    public C80553oX(Application application, C80503oS c80503oS, C4ZW c4zw, InterfaceC93424Zc interfaceC93424Zc, C4ZS c4zs, C80413oI c80413oI, C80483oQ c80483oQ, C80433oK c80433oK, String str, String str2, String str3, String str4) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Context applicationContext = application.getApplicationContext();
        this.A0L = applicationContext;
        this.A0A = c80483oQ;
        this.A07 = interfaceC93424Zc;
        this.A0M = c80413oI;
        this.A0B = c80433oK;
        File dir = applicationContext.getDir("hprof", 0);
        this.A0C = dir;
        this.A06 = c4zw;
        this.A0E = str;
        this.A0D = str2;
        this.A0I = new StringBuilder(50);
        this.A05 = c80503oS;
        this.A09 = c4zs;
        int length = dir.getPath().length() + 50;
        int i = length + 6;
        this.A0H = new StringBuilder(i + 6);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        String str5 = null;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875475341198L)) {
            this.A0K = AnonymousClass001.A0l(length + 13 + 4);
        } else {
            this.A0K = null;
        }
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313875475406735L)) {
            this.A0J = AnonymousClass001.A0l(i + 4);
        } else {
            this.A0J = null;
        }
        A00();
        PackageManager packageManager = applicationContext.getPackageManager();
        if (packageManager != null) {
            try {
                str5 = packageManager.getPackageInfo(applicationContext.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        this.A08 = new C80563oY(BuildConstants.A01(), str5, str3, str4);
        AbstractC80573oZ.A00(this.A0L.getFilesDir(), true);
    }

    private void A00() {
        StringBuilder sb = this.A0I;
        sb.delete(0, sb.length());
        StringBuilder sb2 = this.A0H;
        sb2.delete(0, sb2.length());
        StringBuilder sb3 = this.A0K;
        if (sb3 != null) {
            sb3.delete(0, sb3.length());
        }
        StringBuilder sb4 = this.A0J;
        if (sb4 != null) {
            sb4.delete(0, sb4.length());
        }
        String path = this.A0C.getPath();
        sb.append(AbstractC55432do.A00());
        sb.append('_');
        sb2.append(path);
        sb2.append("/dump_");
        if (sb3 != null) {
            sb3.append(path);
            sb3.append("/space_stats_");
        }
        if (sb4 != null) {
            sb4.append(path);
            sb4.append("/maps_");
        }
        sb.append(System.currentTimeMillis());
        sb2.append((CharSequence) sb);
        sb2.append(".hprof");
        this.A02 = new File(sb2.toString());
        if (sb3 != null) {
            sb3.append((CharSequence) sb);
            sb3.append(".txt");
        }
        if (sb4 != null) {
            sb4.append((CharSequence) sb);
            sb4.append(".txt");
        }
    }

    public static void A01(C80553oX c80553oX) {
        c80553oX.A00();
        C80433oK c80433oK = c80553oX.A0B;
        if (c80433oK.A00() && c80433oK.A02()) {
            c80553oX.A06.prepareForDump(c80553oX, c80553oX.A0I, c80553oX.A0H, c80553oX.A0K, c80553oX.A0J);
        }
    }

    private void A02(CharSequence charSequence, String str, String str2, Throwable th) {
        this.A07.Cqj(charSequence, str, this.A0D, th.getMessage());
        this.A0M.A00("hprof_dump_failed", th, "dump_cause", str, AbstractC93724aA.A00(1116), str2);
    }

    public static boolean A03(C80553oX c80553oX, String str, String str2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Application application;
        File file = c80553oX.A0C;
        if (A04(file)) {
            if (c80553oX.A08.A0A == null) {
                C80473oP c80473oPA00 = C80473oP.A00();
                synchronized (c80473oPA00) {
                    if (c80473oPA00.A00 == null) {
                        AbstractC11170Te.A02("MemoryManager.getMemoryDumper", -311667887);
                        c80473oPA00.A00 = (Application) c80473oPA00.A0H.get();
                        AbstractC11170Te.A00(1053174206);
                    }
                    application = c80473oPA00.A00;
                }
                JobScheduler jobScheduler = (JobScheduler) application.getSystemService("jobscheduler");
                if (jobScheduler != null) {
                    Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
                    while (it.hasNext()) {
                        if (it.next().getId() == R.id._name_removed__res_0x7f0b0c1b) {
                            c80553oX.A07.Cqi(str, str2, c80553oX.A0D, "not_dumping_because_dump_and_pending_job_exist");
                            return true;
                        }
                    }
                }
            }
            AbstractC80573oZ.A00(file, false);
        }
        return false;
    }

    public static boolean A04(File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(file.toPath(), "*hprof*");
            if (directoryStreamNewDirectoryStream == null) {
                return false;
            }
            try {
                Iterator<Path> it = directoryStreamNewDirectoryStream.iterator();
                C0OO.A00(it);
                if (it.hasNext()) {
                    directoryStreamNewDirectoryStream.close();
                    return true;
                }
                directoryStreamNewDirectoryStream.close();
                return false;
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }

    public void A05() {
        CharSequence charSequence;
        C4ZW c4zw = this.A06;
        StringBuilder sb = this.A0G;
        int iWaitForDump = c4zw.waitForDump(sb);
        String str = this.A04;
        if (str == null || (charSequence = this.A03) == null) {
            return;
        }
        int i = this.A01;
        if (i == 0) {
            this.A01 = iWaitForDump;
            i = iWaitForDump;
        }
        InterfaceC93424Zc interfaceC93424Zc = this.A07;
        String str2 = this.A0D;
        interfaceC93424Zc.Cqk(charSequence, sb, str, str2, i, this.A00);
        String str3 = this.A04;
        CharSequence charSequence2 = this.A03;
        if ((this.A01 & 15) != 0 || sb.length() != 0) {
            interfaceC93424Zc.Cqj(charSequence2, str3, str2, sb.toString());
        } else {
            interfaceC93424Zc.Cqn(charSequence2, str3, str2, this.A02.length());
            this.A05.A00(str3);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:443:0x024c
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void A06(java.lang.String r24, java.lang.String r25, int r26) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C80553oX.A06(java.lang.String, java.lang.String, int):void");
    }
}

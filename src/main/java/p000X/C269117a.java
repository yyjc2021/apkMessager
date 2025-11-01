package p000X;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import com.facebook.acra.util.CrashTimeDataCollectorHelper;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.system.VMRuntime;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.17a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C269117a implements InterfaceC20940qo {

    /* renamed from: $t */
    public final int f40$t;
    public final Object A00;

    public C269117a(C21740sA c21740sA, int i) {
        this.f40$t = i;
        switch (i) {
            case 4:
            case 5:
            case 6:
                this.A00 = c21740sA;
                break;
            default:
                this.A00 = c21740sA;
                break;
        }
    }

    @Override // p000X.InterfaceC20940qo
    public /* bridge */ /* synthetic */ Object AJC(final C21070r1 c21070r1) {
        switch (this.f40$t) {
            case 0:
                throw AnonymousClass001.A0P("Missing ConfigFactory<Detector> implementation");
            case 1:
                return new C059603s(c21070r1.A08, (C23030uQ) this.A00, (C23050uS) c21070r1.A06().get());
            case 2:
                C19740oc c19740ocA04 = c21070r1.A09;
                if (c19740ocA04 == null) {
                    c19740ocA04 = c21070r1.A04();
                }
                return new C22930uG(c19740ocA04, (C22800u2) c19740ocA04.A06(C22800u2.class));
            case 3:
                final Application application = (Application) this.A00;
                final C0v3 c0v3A05 = c21070r1.A0B;
                if (c0v3A05 == null) {
                    c0v3A05 = c21070r1.A05();
                }
                final C20850qf c20850qf = (C20850qf) c21070r1.A0f.get();
                return new InterfaceC13230bV(application, c20850qf, c21070r1, c0v3A05, this) { // from class: X.0rt
                    public Application A00;
                    public C20850qf A01;
                    public C0v3 A02;
                    public final /* synthetic */ C21070r1 A03;
                    public final /* synthetic */ C269117a A04;

                    {
                        this.A04 = this;
                        this.A03 = c21070r1;
                        this.A00 = application;
                        this.A02 = c0v3A05;
                        this.A01 = c20850qf;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A1G;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IllegalAccessException, PackageManager.NameNotFoundException, IOException, IllegalArgumentException, InvocationTargetException {
                        long j;
                        PackageManager packageManager;
                        ReportFieldString reportFieldString = AbstractC19630oQ.A4T;
                        C21070r1 c21070r12 = this.A03;
                        c19700oY.A0A(reportFieldString, c21070r12.A0D);
                        Application application2 = this.A00;
                        String packageName = application2.getPackageName();
                        c19700oY.A0A(AbstractC19630oQ.A4X, packageName);
                        C19700oY.A02(AbstractC19630oQ.A1d, c19700oY, BuildConstants.A01());
                        C19700oY.A02(AbstractC19630oQ.A1A, c19700oY, BuildConstants.A00());
                        C19700oY.A02(AbstractC19630oQ.A2T, c19700oY, BuildConstants.A01());
                        C19610oM c19610oM = AbstractC19630oQ.A2k;
                        String[] strArrSplit = {ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_FRONT};
                        char[] cArr = new char[20];
                        final File fileA0F = AnonymousClass001.A0F(AnonymousClass001.A0D(c21070r12).A06, "prev_build_id.txt");
                        if (fileA0F.exists()) {
                            try {
                                FileReader fileReader = new FileReader(fileA0F);
                                try {
                                    strArrSplit = new String(cArr, 0, fileReader.read(cArr)).split("\n");
                                    fileReader.close();
                                } finally {
                                }
                            } catch (Exception e) {
                                AbstractC23000uN.A02("lacrima", "Reading the previous build id failed", e).C3q("StartupConfigPrevBuildIdReading", e, null);
                            }
                        }
                        final String strValueOf = String.valueOf(BuildConstants.A01());
                        final String str = strArrSplit[1];
                        if (str.equals(strValueOf)) {
                            try {
                                j = Long.parseLong(strArrSplit[0]);
                            } catch (Exception e2) {
                                AbstractC23000uN.A02("lacrima", "Returning the existing previous build id failed", e2).C3q("StartupConfigPrevBuildIdReturning", e2, null);
                            }
                        } else {
                            C20570q8.A01().execute(new Runnable() { // from class: X.0rs
                                public static final String __redex_internal_original_name = "StartupConfig$11$1$$ExternalSyntheticLambda0";

                                @Override // java.lang.Runnable
                                public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                                    File file = fileA0F;
                                    String str2 = str;
                                    String str3 = strValueOf;
                                    try {
                                        FileWriter fileWriter = new FileWriter(file, false);
                                        try {
                                            fileWriter.write(AbstractC10760Rg.A0k(str2, "\n", str3));
                                            fileWriter.close();
                                        } finally {
                                        }
                                    } catch (IOException e3) {
                                        AbstractC23000uN.A02("lacrima", "Writing the previous build id failed", e3).C3q("StartupConfigPrevBuildIdWriting", e3, null);
                                    }
                                }
                            });
                            try {
                                j = Long.parseLong(str);
                            } catch (Exception e3) {
                                AbstractC23000uN.A02("lacrima", "Returning the new previous build id failed", e3).C3q("StartupConfigPrevBuildIdReturning", e3, null);
                                j = 0;
                            }
                        }
                        C19700oY.A02(c19610oM, c19700oY, j);
                        C19610oM c19610oM2 = AbstractC19630oQ.A1H;
                        C0v3 c0v3 = this.A02;
                        long j2 = c0v3.A02;
                        C19700oY.A02(c19610oM2, c19700oY, j2);
                        C19700oY.A02(AbstractC19630oQ.A1G, c19700oY, System.currentTimeMillis() - (SystemClock.uptimeMillis() - j2));
                        String str2 = "not set";
                        try {
                            packageManager = application2.getPackageManager();
                        } catch (PackageManager.NameNotFoundException e4) {
                            AbstractC23000uN.A00().C3q("AppInfoCollect", e4, null);
                        }
                        if (packageManager == null) {
                            C0OO.A00(packageManager);
                            throw C0RU.createAndThrow();
                        }
                        c19700oY.A0A(AbstractC19630oQ.A6X, packageManager.getInstallerPackageName(packageName));
                        if (Build.VERSION.SDK_INT >= 29) {
                            AbstractC19820ok.A00(packageManager, c19700oY);
                        }
                        PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
                        if (packageInfo != null) {
                            if (packageInfo.versionName != null && (packageInfo.versionCode == BuildConstants.A00() || BuildConstants.A00() == 1)) {
                                str2 = packageInfo.versionName;
                            }
                            C19700oY.A02(AbstractC19630oQ.A1F, c19700oY, packageInfo.firstInstallTime);
                            C19610oM c19610oM3 = AbstractC19630oQ.A1I;
                            C19700oY.A02(c19610oM3, c19700oY, packageInfo.lastUpdateTime);
                            c19700oY.A0A(AbstractC19630oQ.A4V, CrashTimeDataCollectorHelper.formatTimestamp(packageInfo.firstInstallTime));
                            C19700oY.A02(c19610oM3, c19700oY, packageInfo.lastUpdateTime);
                            C20850qf c20850qf2 = this.A01;
                            if (c20850qf2 != null) {
                                long j3 = Long.parseLong(c20850qf2.A01("last_first_run", ConstantsKt.CAMERA_ID_FRONT));
                                long j4 = packageInfo.firstInstallTime;
                                long j5 = packageInfo.lastUpdateTime;
                                long jMax = Math.max(j4, j5);
                                if (jMax > j3) {
                                    boolean zA1O = AnonymousClass001.A1O((jMax > j4 ? 1 : (jMax == j4 ? 0 : -1)));
                                    boolean z = jMax == j5;
                                    c20850qf2.A02("last_first_run", Long.toString(jMax));
                                    c19700oY.A07(AbstractC19630oQ.A0M, zA1O);
                                    c19700oY.A07(AbstractC19630oQ.A0N, z);
                                } else {
                                    c19700oY.A07(AbstractC19630oQ.A0M, false);
                                    c19700oY.A07(AbstractC19630oQ.A0N, false);
                                }
                            }
                        }
                        c19700oY.A0A(AbstractC19630oQ.A7l, str2);
                        c19700oY.A0A(AbstractC19630oQ.A3x, C0pX.A00(application2));
                        ReportFieldString reportFieldString2 = AbstractC19630oQ.A66;
                        File filesDir = application2.getFilesDir();
                        c19700oY.A0A(reportFieldString2, filesDir != null ? filesDir.getAbsolutePath() : "n/a");
                        String str3 = c0v3.A07;
                        c19700oY.A0A(AbstractC19630oQ.A4Y, AbstractC10760Rg.A0Z(packageName, "".equals(str3) ? "" : AbstractC10760Rg.A0Z(":", str3)));
                        c19700oY.A07(AbstractC19630oQ.A0F, BuildConstants.A03());
                        C19700oY.A02(AbstractC19630oQ.A2j, c19700oY, Process.myPid());
                        C19610oM c19610oM4 = AbstractC19630oQ.A1s;
                        AbstractC17930lJ.A00.A01("/proc/self/status", new long[1], new String[]{"PPid:"}, -1L);
                        C19700oY.A02(c19610oM4, c19700oY, (int) r8[0]);
                        c19700oY.A07(AbstractC19630oQ.A0U, BuildConstants.A04());
                        ReportFieldString reportFieldString3 = AbstractC19630oQ.AAM;
                        ApplicationInfo applicationInfo = application2.getApplicationInfo();
                        c19700oY.A0A(reportFieldString3, applicationInfo == null ? "n/a" : Integer.toString(applicationInfo.targetSdkVersion));
                        c19700oY.A0A(AbstractC19630oQ.A9P, application2.getApplicationInfo().publicSourceDir);
                        C19610oM c19610oM5 = AbstractC19630oQ.A1U;
                        File fileA00 = A00(application2);
                        int i = -1;
                        if (fileA00 != null) {
                            File fileA0F2 = AnonymousClass001.A0F(fileA00, "base.vdex");
                            if (fileA0F2.exists()) {
                                long length = fileA0F2.length();
                                if (length >= 0) {
                                    i = length < 2147483647L ? (int) length : Integer.MAX_VALUE;
                                }
                            }
                        }
                        C19700oY.A02(c19610oM5, c19700oY, i);
                        C19610oM c19610oM6 = AbstractC19630oQ.A1T;
                        File fileA002 = A00(application2);
                        int i2 = -1;
                        if (fileA002 != null) {
                            File fileA0F3 = AnonymousClass001.A0F(fileA002, "base.odex");
                            if (fileA0F3.exists()) {
                                long length2 = fileA0F3.length();
                                if (length2 >= 0) {
                                    i2 = length2 < 2147483647L ? (int) length2 : Integer.MAX_VALUE;
                                }
                            }
                        }
                        C19700oY.A02(c19610oM6, c19700oY, i2);
                        C19610oM c19610oM7 = AbstractC19630oQ.A1S;
                        File parentFile = AnonymousClass001.A0G(application2.getApplicationInfo().publicSourceDir).getParentFile();
                        int i3 = -1;
                        if (parentFile != null) {
                            File fileA0F4 = AnonymousClass001.A0F(parentFile, "base.dm");
                            if (fileA0F4.exists()) {
                                long length3 = fileA0F4.length();
                                if (length3 >= 0) {
                                    i3 = length3 < 2147483647L ? (int) length3 : Integer.MAX_VALUE;
                                }
                            }
                        }
                        C19700oY.A02(c19610oM7, c19700oY, i3);
                        C19700oY.A02(AbstractC19630oQ.A3Q, c19700oY, -1L);
                    }

                    public static File A00(Context context) {
                        String strVmInstructionSet;
                        File parentFile = AnonymousClass001.A0G(context.getApplicationInfo().publicSourceDir).getParentFile();
                        if (parentFile == null || (strVmInstructionSet = VMRuntime.getRuntime().vmInstructionSet()) == null) {
                            return null;
                        }
                        return AnonymousClass001.A0F(parentFile, "oat/".concat(strVmInstructionSet));
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }
                };
            case 4:
                final C19260nm c19260nm = ((C21740sA) this.A00).A01;
                return new InterfaceC13230bV(c19260nm) { // from class: X.00w
                    public final int A00;
                    public final C19260nm A01;

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A15;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
                        int i;
                        C04g c04gA00;
                        String strA0A;
                        if (Build.VERSION.SDK_INT < 30 || (i = this.A00) == 0 || (c04gA00 = this.A01.A00(i)) == null) {
                            return;
                        }
                        C19700oY.A02(AbstractC19630oQ.A1j, c19700oY, c04gA00.A02());
                        C19700oY.A02(AbstractC19630oQ.A1i, c19700oY, c04gA00.A01());
                        c19700oY.A0A(AbstractC19630oQ.A5x, c04gA00.A08());
                        C19700oY.A02(AbstractC19630oQ.A1l, c19700oY, c04gA00.A03());
                        C19700oY.A02(AbstractC19630oQ.A1n, c19700oY, c04gA00.A04());
                        c19700oY.A09(AbstractC19630oQ.A1o, Long.valueOf(c04gA00.A07()));
                        c19700oY.A07(AbstractC19630oQ.A0b, c04gA00.A0B());
                        c19700oY.A0A(AbstractC19630oQ.A5y, c04gA00.A09());
                        c19700oY.A09(AbstractC19630oQ.A1k, Long.valueOf(c04gA00.A05()));
                        c19700oY.A09(AbstractC19630oQ.A1m, Long.valueOf(c04gA00.A06()));
                        if (enumC20320pd != EnumC20320pd.LARGE_REPORT || (strA0A = c04gA00.A0A()) == null) {
                            return;
                        }
                        c19700oY.A0A(AbstractC19630oQ.A5z, strA0A);
                    }

                    {
                        C20590qA c20590qA = C20590qA.A03;
                        if (c20590qA == null) {
                            throw AnonymousClass001.A0P("Did you call PreviousSessionHelper.init?");
                        }
                        this.A00 = c20590qA.A01();
                        this.A01 = c19260nm;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }
                };
            case 5:
                C21740sA c21740sA = (C21740sA) this.A00;
                final C0v3 c0v3A052 = c21070r1.A0B;
                if (c0v3A052 == null) {
                    c0v3A052 = c21070r1.A05();
                }
                final Application application2 = c21070r1.A08;
                final long j = c21740sA.A00;
                return new InterfaceC13230bV(application2, c0v3A052, j) { // from class: X.0p3
                    public final long A00;
                    public final long A01;
                    public final Application A02;
                    public final C0v3 A03;

                    {
                        C24750yX.A0H(c0v3A052, 1, application2);
                        this.A03 = c0v3A052;
                        this.A02 = application2;
                        this.A01 = j;
                        this.A00 = System.currentTimeMillis() - (SystemClock.uptimeMillis() - j);
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws PackageManager.NameNotFoundException {
                        PackageManager packageManager;
                        C24750yX.A0G(c19700oY, 0);
                        Application application3 = this.A02;
                        String packageName = application3.getPackageName();
                        try {
                            packageManager = application3.getPackageManager();
                        } catch (PackageManager.NameNotFoundException e) {
                            AbstractC23000uN.A00().C3q(AbstractC19750od.A00(C0RG.A0r), e, null);
                        }
                        if (packageManager == null) {
                            throw AnonymousClass001.A0O();
                        }
                        PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
                        if (packageInfo != null) {
                            C19700oY.A02(AbstractC19630oQ.A2r, c19700oY, packageInfo.firstInstallTime);
                            C19700oY.A02(AbstractC19630oQ.A2t, c19700oY, packageInfo.lastUpdateTime);
                            c19700oY.A0A(AbstractC19630oQ.A4V, CrashTimeDataCollectorHelper.formatTimestamp(packageInfo.firstInstallTime));
                        }
                        C19700oY.A02(AbstractC19630oQ.A2u, c19700oY, SystemClock.elapsedRealtime());
                        C19610oM c19610oM = AbstractC19630oQ.A2v;
                        AbstractC17930lJ.A00.A01("/proc/self/status", new long[1], new String[]{"PPid:"}, -1L);
                        C19700oY.A02(c19610oM, c19700oY, (int) r7[0]);
                        C19700oY.A02(AbstractC19630oQ.A2x, c19700oY, this.A00);
                        C19700oY.A02(AbstractC19630oQ.A2y, c19700oY, this.A01);
                        C19700oY.A02(AbstractC19630oQ.A2w, c19700oY, C0v3.A00(this.A03.A02(), ""));
                    }

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A0r;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }
                };
            case 6:
                C21740sA c21740sA2 = (C21740sA) this.A00;
                C0v3 c0v3A053 = c21070r1.A0B;
                if (c0v3A053 == null) {
                    c0v3A053 = c21070r1.A05();
                }
                C0v3 c0v3A054 = c21070r1.A0B;
                if (c0v3A054 == null) {
                    c0v3A054 = c21070r1.A05();
                }
                final File fileA03 = c0v3A053.A03(c0v3A054.A07);
                final int i = c21740sA2.A02.A02.A0v;
                return new InterfaceC13230bV(fileA03, i) { // from class: X.0oo
                    public byte A00;
                    public byte A01;
                    public byte A02;
                    public int A03;
                    public int A04;
                    public long A05;
                    public long A06;
                    public short A07;
                    public boolean A08;
                    public final int A09;
                    public final List A0A = AnonymousClass001.A0t();
                    public final Map A0B = AnonymousClass001.A0w();
                    public final File A0C;

                    private int A02(C19850on c19850on) {
                        int i2 = 0;
                        int iA00 = 0;
                        int i3 = 24;
                        do {
                            iA00 += (A00(c19850on) & 255) << i3;
                            i3 -= 8;
                            i2++;
                        } while (i2 < 4);
                        return iA00;
                    }

                    private short A03(C19850on c19850on) {
                        int i2 = 0;
                        short sA00 = 0;
                        int i3 = 8;
                        do {
                            sA00 = (short) (sA00 + ((A00(c19850on) & 255) << i3));
                            i3 -= 8;
                            i2++;
                        } while (i2 < 2);
                        return sA00;
                    }

                    private byte A00(C19850on c19850on) {
                        int iA01 = c19850on.A00;
                        if (iA01 >= 4096) {
                            iA01 = A01();
                            c19850on.A00 = iA01;
                        }
                        byte[] bArr = c19850on.A01;
                        c19850on.A00 = iA01 + 1;
                        return bArr[iA01];
                    }

                    private int A01() {
                        switch (this.A02) {
                            case -7:
                                return 19;
                            case -6:
                            case com.facebook.forker.Process.SD_STDOUT /* -5 */:
                            case com.facebook.forker.Process.SD_PIPE /* -4 */:
                            case com.facebook.forker.Process.SD_BLACK_HOLE /* -3 */:
                                return 18;
                            case -2:
                                return 15;
                            case -1:
                                return 11;
                            default:
                                return Integer.MAX_VALUE;
                        }
                    }

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A0y;
                    }

                    {
                        this.A0C = fileA03;
                        this.A09 = i;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:139:0x0259, code lost:
                    
                        if (r27 == false) goto L141;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:140:0x025b, code lost:
                    
                        r33.A0A.add(p000X.AbstractC10760Rg.A0K(r33.A06, ",start"));
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:141:0x0266, code lost:
                    
                        r33.A0A.add(r8.toString());
                        r33.A08 = true;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:142:0x0273, code lost:
                    
                        if (r2 < 0) goto L89;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:143:0x0275, code lost:
                    
                        r0 = 8;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:349:0x01df, code lost:
                    
                        r2.append((java.lang.String) r4.get(r3));
                        r3 = r3 + 1;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:88:0x0193, code lost:
                    
                        r33.A03 = r0;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:111:0x01e6  */
                    /* JADX WARN: Removed duplicated region for block: B:126:0x0231  */
                    /* JADX WARN: Removed duplicated region for block: B:132:0x0242  */
                    /* JADX WARN: Removed duplicated region for block: B:135:0x0251  */
                    /* JADX WARN: Removed duplicated region for block: B:245:0x045a  */
                    /* JADX WARN: Removed duplicated region for block: B:247:0x0469  */
                    /* JADX WARN: Removed duplicated region for block: B:250:0x046f  */
                    /* JADX WARN: Removed duplicated region for block: B:252:0x0481  */
                    /* JADX WARN: Removed duplicated region for block: B:281:0x051a  */
                    /* JADX WARN: Removed duplicated region for block: B:283:0x0531  */
                    /* JADX WARN: Removed duplicated region for block: B:286:0x0539  */
                    /* JADX WARN: Removed duplicated region for block: B:290:0x054b  */
                    /* JADX WARN: Removed duplicated region for block: B:300:0x0581  */
                    /* JADX WARN: Removed duplicated region for block: B:326:0x05fe  */
                    /* JADX WARN: Removed duplicated region for block: B:334:0x062c  */
                    /* JADX WARN: Removed duplicated region for block: B:337:0x0639  */
                    /* JADX WARN: Removed duplicated region for block: B:362:0x0259 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:366:0x022b A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:371:? A[RETURN, SYNTHETIC] */
                    @Override // p000X.InterfaceC13230bV
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        C19610oM c19610oM;
                        int i2;
                        String string;
                        short s;
                        byte b;
                        byte b2;
                        short sA03;
                        int size;
                        boolean z;
                        int i3;
                        int iA01;
                        long jA02;
                        String str;
                        int iA02;
                        int length;
                        int i4;
                        String hexString;
                        int i5;
                        int i6;
                        byte b3;
                        int iA00;
                        String str2;
                        String str3;
                        int i7;
                        FileInputStream fileInputStream;
                        File file = this.A0C;
                        if (file != null) {
                            File fileA0F = AnonymousClass001.A0F(file, "hist.bin");
                            if (fileA0F.exists() && fileA0F.length() == OdexSchemeArtXdex.STATE_PGO_NEEDED) {
                                File fileA0F2 = AnonymousClass001.A0F(file, "state.txt_entity");
                                Properties properties = new Properties();
                                try {
                                    fileInputStream = new FileInputStream(fileA0F2);
                                } catch (IOException e) {
                                    AbstractC23000uN.A00().C3q("ApplicationLifecycleHistoryCollector", e, null);
                                }
                                try {
                                    properties.load(fileInputStream);
                                    fileInputStream.close();
                                    for (String str4 : properties.stringPropertyNames()) {
                                        String property = properties.getProperty(str4);
                                        if (property != null) {
                                            this.A0B.put(Character.valueOf(property.charAt(0)), str4);
                                        }
                                    }
                                    Map map = this.A0B;
                                    if (!map.containsKey(' ')) {
                                        map.put(' ', "None");
                                    }
                                    C19850on c19850on = new C19850on();
                                    c19850on.A01 = new byte[4096];
                                    c19850on.A00 = 0;
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA0F));
                                        int i8 = 0;
                                        do {
                                            try {
                                                int i9 = bufferedInputStream.read(c19850on.A01, i8, 4096 - i8);
                                                if (i9 == -1) {
                                                    break;
                                                } else {
                                                    i8 += i9;
                                                }
                                            } finally {
                                            }
                                        } while (i8 != 4096);
                                        bufferedInputStream.close();
                                        c19850on.A00 = 0;
                                        byte bA00 = A00(c19850on);
                                        this.A02 = bA00;
                                        if (bA00 != -1 && bA00 != -2 && bA00 != -3 && bA00 != -4 && bA00 != -5) {
                                            if (bA00 == -6 || bA00 == -7) {
                                                this.A00 = A00(c19850on);
                                                sA03 = A03(c19850on);
                                                this.A04 = sA03;
                                                long jA00 = 0;
                                                int i10 = 56;
                                                int i11 = 0;
                                                do {
                                                    jA00 += (A00(c19850on) & 255) << i10;
                                                    i10 -= 8;
                                                    i11++;
                                                    b2 = 8;
                                                } while (i11 < 8);
                                                this.A06 = jA00;
                                                this.A05 = jA00 + A02(c19850on);
                                                this.A07 = A03(c19850on);
                                                if (bA00 == -7) {
                                                    this.A01 = A00(c19850on);
                                                }
                                            }
                                            c19610oM = AbstractC19630oQ.A2F;
                                            i2 = 3;
                                        } else {
                                            long jA002 = 0;
                                            int i12 = 56;
                                            int i13 = 0;
                                            do {
                                                jA002 += (A00(c19850on) & 255) << i12;
                                                i12 -= 8;
                                                i13++;
                                                b2 = 8;
                                            } while (i13 < 8);
                                            this.A06 = jA002;
                                            sA03 = A03(c19850on);
                                            this.A04 = sA03;
                                            this.A05 = (bA00 == -2 || bA00 == -3 || bA00 == -4 || bA00 == -5) ? jA002 + A02(c19850on) : 0L;
                                            if (bA00 == -3 || bA00 == -4 || bA00 == -5) {
                                                this.A07 = A03(c19850on);
                                                this.A00 = A00(c19850on);
                                            } else {
                                                this.A00 = (byte) -1;
                                                this.A07 = (short) -1;
                                            }
                                        }
                                    } catch (IOException e2) {
                                        C18960nH.A0H("lacrima", "Error reading lifecycle history", e2);
                                        C19700oY.A02(AbstractC19630oQ.A2F, c19700oY, 2L);
                                        string = "0,IO error";
                                    }
                                    if (sA03 >= A01() && sA03 < 4096) {
                                        this.A08 = false;
                                        c19850on.A00 = sA03;
                                        long j2 = 0;
                                        int i14 = 0;
                                        boolean z2 = true;
                                        while (true) {
                                            byte bA002 = A00(c19850on);
                                            if (bA002 != 0) {
                                                if ((this.A01 & 1) != 1) {
                                                    i3 = i14 + 1;
                                                    iA01 = c19850on.A00;
                                                    StringBuffer stringBuffer = new StringBuffer();
                                                    jA02 = this.A06 + A02(c19850on);
                                                    if (bA002 == 1 && bA002 != 24) {
                                                        if (bA002 == 2) {
                                                            stringBuffer.append(jA02);
                                                            stringBuffer.append(',');
                                                            hexString = "home/task switch";
                                                        } else {
                                                            if (bA002 == 3) {
                                                                char cA00 = (char) A00(c19850on);
                                                                byte bA003 = A00(c19850on);
                                                                iA00 = A00(c19850on);
                                                                String str5 = (String) map.get(Character.valueOf(cA00));
                                                                str = str5 != null ? str5 : "Other";
                                                                if (bA003 != 0) {
                                                                    if (bA003 != 1) {
                                                                        if (bA003 != 2) {
                                                                            if (bA003 != 3) {
                                                                                str3 = "Unknown";
                                                                            } else {
                                                                                str3 = "ON_BACK_PRESSED_AND_FINISH_CALLED";
                                                                            }
                                                                        } else {
                                                                            str3 = "ON_BACK_PRESSED_CALLED";
                                                                        }
                                                                    } else {
                                                                        str3 = "FINISH_CALLED";
                                                                    }
                                                                } else {
                                                                    str3 = "NEITHER_ON_BACK_PRESSED_NOR_FINISH_CALLED";
                                                                }
                                                                stringBuffer.append(jA02);
                                                                stringBuffer.append(',');
                                                                stringBuffer.append(str);
                                                                stringBuffer.append(',');
                                                            } else if (bA002 == 4) {
                                                                stringBuffer.append(jA02);
                                                                stringBuffer.append(',');
                                                                hexString = "screen on";
                                                            } else if (bA002 == 5) {
                                                                stringBuffer.append(jA02);
                                                                stringBuffer.append(',');
                                                                hexString = "screen off";
                                                            } else {
                                                                String str6 = "importance ";
                                                                if (bA002 == 6) {
                                                                    byte bA004 = A00(c19850on);
                                                                    switch (bA004) {
                                                                        case 0:
                                                                            i7 = 100;
                                                                            break;
                                                                        case 1:
                                                                            i7 = AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
                                                                            break;
                                                                        case 2:
                                                                            i7 = 130;
                                                                            break;
                                                                        case 3:
                                                                            i7 = MapboxConstants.ANIMATION_DURATION_SHORT;
                                                                            break;
                                                                        case 4:
                                                                            i7 = 200;
                                                                            break;
                                                                        case 5:
                                                                            i7 = 230;
                                                                            break;
                                                                        case 6:
                                                                            i7 = MapboxConstants.ANIMATION_DURATION;
                                                                            break;
                                                                        case 7:
                                                                            i7 = 325;
                                                                            break;
                                                                        case 8:
                                                                            i7 = 350;
                                                                            break;
                                                                        case 9:
                                                                            i7 = 400;
                                                                            break;
                                                                        case 10:
                                                                            i7 = 500;
                                                                            break;
                                                                        case 11:
                                                                            i7 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                                            break;
                                                                        default:
                                                                            i7 = -1;
                                                                            break;
                                                                    }
                                                                    stringBuffer.append(jA02);
                                                                    if (i7 == -1) {
                                                                        stringBuffer.append(',');
                                                                        stringBuffer.append("unknown importance,");
                                                                        stringBuffer.append((int) bA004);
                                                                        C18960nH.A0F("lacrima", "Unknown importance value");
                                                                        i6 = 6;
                                                                        this.A03 = i6;
                                                                        jA02 = -1;
                                                                        i5 = c19850on.A00;
                                                                        if (i5 <= iA01) {
                                                                        }
                                                                        i14 = i3 + (i5 - iA01);
                                                                        if (jA02 < 0) {
                                                                        }
                                                                    } else {
                                                                        stringBuffer.append(',');
                                                                        stringBuffer.append(str6);
                                                                        stringBuffer.append(i7);
                                                                        if ((this.A01 & 1) == 1) {
                                                                            i6 = 5;
                                                                            this.A03 = i6;
                                                                            jA02 = -1;
                                                                        }
                                                                        i5 = c19850on.A00;
                                                                        if (i5 <= iA01) {
                                                                        }
                                                                        i14 = i3 + (i5 - iA01);
                                                                        if (jA02 < 0) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (bA002 == 7) {
                                                                        iA00 = A03(c19850on);
                                                                        stringBuffer.append(jA02);
                                                                        stringBuffer.append(',');
                                                                        stringBuffer.append("importance ");
                                                                    } else if (bA002 == b2) {
                                                                        byte bA005 = A00(c19850on);
                                                                        short sA032 = A03(c19850on);
                                                                        short sA033 = A03(c19850on);
                                                                        stringBuffer.append(jA02);
                                                                        stringBuffer.append(',');
                                                                        stringBuffer.append("oom score (");
                                                                        stringBuffer.append((int) bA005);
                                                                        stringBuffer.append(' ');
                                                                        stringBuffer.append((int) sA032);
                                                                        stringBuffer.append(' ');
                                                                        stringBuffer.append((int) sA033);
                                                                        stringBuffer.append(')');
                                                                        if ((this.A01 & 1) == 1) {
                                                                        }
                                                                        i5 = c19850on.A00;
                                                                        if (i5 <= iA01) {
                                                                        }
                                                                        i14 = i3 + (i5 - iA01);
                                                                        if (jA02 < 0) {
                                                                        }
                                                                    } else if (bA002 == 9) {
                                                                        stringBuffer.append(jA02);
                                                                        stringBuffer.append(',');
                                                                        hexString = "fg";
                                                                    } else if (bA002 == 10) {
                                                                        stringBuffer.append(jA02);
                                                                        stringBuffer.append(',');
                                                                        hexString = "bg";
                                                                    } else {
                                                                        String str7 = ",early onPause received,";
                                                                        String str8 = "None";
                                                                        if (bA002 != 11) {
                                                                            if (bA002 != 12) {
                                                                                str7 = ",early onPause execution,";
                                                                                if (bA002 != 13) {
                                                                                    if (bA002 != 14) {
                                                                                        if (bA002 == 15) {
                                                                                            stringBuffer.append(jA02);
                                                                                            stringBuffer.append(',');
                                                                                            hexString = "SIGQUIT";
                                                                                        } else if (bA002 == 16) {
                                                                                            stringBuffer.append(jA02);
                                                                                            stringBuffer.append(',');
                                                                                            hexString = "SIGQUIT traces";
                                                                                        } else if (bA002 == 17) {
                                                                                            stringBuffer.append(jA02);
                                                                                            stringBuffer.append(',');
                                                                                            hexString = "ANR process error";
                                                                                        } else if (bA002 == 18) {
                                                                                            stringBuffer.append(jA02);
                                                                                            stringBuffer.append(',');
                                                                                            hexString = "ANR process error cleared";
                                                                                        } else if (bA002 == 19) {
                                                                                            iA00 = A00(c19850on);
                                                                                            stringBuffer.append(jA02);
                                                                                            stringBuffer.append(',');
                                                                                            stringBuffer.append("Process state update");
                                                                                            stringBuffer.append(',');
                                                                                            i7 = StringTreeSet.OFFSET_BASE_ENCODING;
                                                                                            if (iA00 >= 127) {
                                                                                                str6 = ">=";
                                                                                                stringBuffer.append(str6);
                                                                                                stringBuffer.append(i7);
                                                                                                if ((this.A01 & 1) == 1) {
                                                                                                }
                                                                                                i5 = c19850on.A00;
                                                                                                if (i5 <= iA01) {
                                                                                                }
                                                                                                i14 = i3 + (i5 - iA01);
                                                                                                if (jA02 < 0) {
                                                                                                }
                                                                                            }
                                                                                        } else if (bA002 == 20) {
                                                                                            iA00 = A00(c19850on);
                                                                                            stringBuffer.append(jA02);
                                                                                            stringBuffer.append(',');
                                                                                            str3 = "Bg Startup Detector";
                                                                                        } else if (bA002 == 21) {
                                                                                            stringBuffer.append(jA02);
                                                                                            stringBuffer.append(',');
                                                                                            hexString = "Start Activity";
                                                                                        } else if (bA002 == 22) {
                                                                                            stringBuffer.append(jA02);
                                                                                            stringBuffer.append(',');
                                                                                            hexString = "Finish Activity";
                                                                                        } else if (bA002 == 23) {
                                                                                            iA00 = A00(c19850on) & 255;
                                                                                            stringBuffer.append(jA02);
                                                                                            stringBuffer.append(',');
                                                                                            str3 = "ActivityThread";
                                                                                        } else if (bA002 == 25) {
                                                                                            String str9 = (String) map.get(Character.valueOf((char) A00(c19850on)));
                                                                                            str = str9 != null ? str9 : "Other";
                                                                                            int iA022 = A02(c19850on);
                                                                                            stringBuffer.append(jA02);
                                                                                            stringBuffer.append(",on user leave hint called,");
                                                                                            stringBuffer.append(str);
                                                                                            stringBuffer.append('@');
                                                                                            hexString = Integer.toHexString(iA022);
                                                                                        } else {
                                                                                            C18960nH.A0F("lacrima", "Unknown event type");
                                                                                            stringBuffer.append(jA02);
                                                                                            stringBuffer.append(',');
                                                                                            stringBuffer.append("unknown event,");
                                                                                            stringBuffer.append((int) bA002);
                                                                                            i6 = 7;
                                                                                            this.A03 = i6;
                                                                                            jA02 = -1;
                                                                                            i5 = c19850on.A00;
                                                                                            if (i5 <= iA01) {
                                                                                            }
                                                                                            i14 = i3 + (i5 - iA01);
                                                                                            if (jA02 < 0) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                b3 = this.A02;
                                                                                if (b3 != -4) {
                                                                                    String strA0c = AnonymousClass001.A0c(Character.valueOf((char) A00(c19850on)), map);
                                                                                    if (strA0c != null) {
                                                                                    }
                                                                                    if (this.A02 == -4) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            byte b4 = this.A02;
                                                                            if (b4 == -4 || b4 == -5 || b4 == -6 || b4 == -7) {
                                                                                String strA0c2 = AnonymousClass001.A0c(Character.valueOf((char) A00(c19850on)), map);
                                                                                str = strA0c2 != null ? strA0c2 : "Other";
                                                                                if (this.A02 != -4) {
                                                                                    iA00 = A00(c19850on);
                                                                                    str8 = str;
                                                                                    stringBuffer.append(jA02);
                                                                                    stringBuffer.append(str7);
                                                                                    stringBuffer.append(str8);
                                                                                    str2 = ",false,";
                                                                                    stringBuffer.append(str2);
                                                                                } else {
                                                                                    str8 = str;
                                                                                    iA00 = -1;
                                                                                    stringBuffer.append(jA02);
                                                                                    stringBuffer.append(str7);
                                                                                    stringBuffer.append(str8);
                                                                                    str2 = ",false,";
                                                                                    stringBuffer.append(str2);
                                                                                }
                                                                            } else {
                                                                                iA00 = -1;
                                                                                stringBuffer.append(jA02);
                                                                                stringBuffer.append(str7);
                                                                                stringBuffer.append(str8);
                                                                                str2 = ",false,";
                                                                                stringBuffer.append(str2);
                                                                            }
                                                                        } else {
                                                                            b3 = this.A02;
                                                                            if (b3 != -4 || b3 == -5 || b3 == -6 || b3 == -7) {
                                                                                String strA0c3 = AnonymousClass001.A0c(Character.valueOf((char) A00(c19850on)), map);
                                                                                str = strA0c3 != null ? strA0c3 : "Other";
                                                                                if (this.A02 == -4) {
                                                                                    iA00 = A00(c19850on);
                                                                                    str8 = str;
                                                                                    stringBuffer.append(jA02);
                                                                                    stringBuffer.append(str7);
                                                                                    stringBuffer.append(str8);
                                                                                    str2 = ",true,";
                                                                                    stringBuffer.append(str2);
                                                                                } else {
                                                                                    str8 = str;
                                                                                    iA00 = -1;
                                                                                    stringBuffer.append(jA02);
                                                                                    stringBuffer.append(str7);
                                                                                    stringBuffer.append(str8);
                                                                                    str2 = ",true,";
                                                                                    stringBuffer.append(str2);
                                                                                }
                                                                            } else {
                                                                                iA00 = -1;
                                                                                stringBuffer.append(jA02);
                                                                                stringBuffer.append(str7);
                                                                                stringBuffer.append(str8);
                                                                                str2 = ",true,";
                                                                                stringBuffer.append(str2);
                                                                            }
                                                                        }
                                                                    }
                                                                    stringBuffer.append(iA00);
                                                                    if ((this.A01 & 1) == 1) {
                                                                    }
                                                                    i5 = c19850on.A00;
                                                                    if (i5 <= iA01) {
                                                                    }
                                                                    i14 = i3 + (i5 - iA01);
                                                                    if (jA02 < 0) {
                                                                    }
                                                                }
                                                            }
                                                            stringBuffer.append(str3);
                                                            stringBuffer.append(',');
                                                            stringBuffer.append(iA00);
                                                            if ((this.A01 & 1) == 1) {
                                                            }
                                                            i5 = c19850on.A00;
                                                            if (i5 <= iA01) {
                                                            }
                                                            i14 = i3 + (i5 - iA01);
                                                            if (jA02 < 0) {
                                                            }
                                                        }
                                                        stringBuffer.append(hexString);
                                                        if ((this.A01 & 1) == 1) {
                                                        }
                                                        i5 = c19850on.A00;
                                                        if (i5 <= iA01) {
                                                        }
                                                        i14 = i3 + (i5 - iA01);
                                                        if (jA02 < 0) {
                                                        }
                                                    } else {
                                                        char cA002 = (char) A00(c19850on);
                                                        char cA003 = (char) A00(c19850on);
                                                        String str10 = (String) map.get(Character.valueOf(cA002));
                                                        str = str10 != null ? str10 : "Other";
                                                        if (bA002 != 24) {
                                                            iA02 = A02(c19850on);
                                                        } else {
                                                            iA02 = 0;
                                                        }
                                                        Integer[] numArrA00 = C0RG.A00(13);
                                                        length = numArrA00.length;
                                                        i4 = 0;
                                                        while (true) {
                                                            if (i4 >= length) {
                                                                Integer num = numArrA00[i4];
                                                                if (C0a6.A00(num) == cA003) {
                                                                    if (num != null) {
                                                                        stringBuffer.append(jA02);
                                                                        stringBuffer.append(',');
                                                                        stringBuffer.append(str);
                                                                        if (bA002 == 24) {
                                                                            stringBuffer.append('@');
                                                                            stringBuffer.append(Integer.toHexString(iA02));
                                                                        }
                                                                        stringBuffer.append(',');
                                                                        switch (num.intValue()) {
                                                                            case 1:
                                                                                hexString = "InForeground";
                                                                                break;
                                                                            case 2:
                                                                                hexString = "ActivityStarted";
                                                                                break;
                                                                            case 3:
                                                                                hexString = "ActivityRestarted";
                                                                                break;
                                                                            case 4:
                                                                                hexString = "ActivityCreated";
                                                                                break;
                                                                            case 5:
                                                                                hexString = "ActivityPaused";
                                                                                break;
                                                                            case 6:
                                                                                hexString = "ActivityStopped";
                                                                                break;
                                                                            case 7:
                                                                                hexString = "ActivityDestroyed";
                                                                                break;
                                                                            case 8:
                                                                                hexString = "InBackground";
                                                                                break;
                                                                            case 9:
                                                                                hexString = "InBackgroundLowImportance";
                                                                                break;
                                                                            case 10:
                                                                                hexString = "InitialState";
                                                                                break;
                                                                            case 11:
                                                                                hexString = "ByteNotPresent";
                                                                                break;
                                                                            case 12:
                                                                                hexString = "ByteNotUsed";
                                                                                break;
                                                                            default:
                                                                                hexString = "ActivityResumed";
                                                                                break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    i4++;
                                                                }
                                                            }
                                                        }
                                                        if ((this.A01 & 1) == 1 && A00(c19850on) != -50) {
                                                            i6 = 5;
                                                            this.A03 = i6;
                                                            jA02 = -1;
                                                        }
                                                        i5 = c19850on.A00;
                                                        if (i5 <= iA01) {
                                                            i3 += 4096 - iA01;
                                                            iA01 = A01();
                                                        }
                                                        i14 = i3 + (i5 - iA01);
                                                        if (jA02 < 0 && (j2 == 0 || jA02 >= j2)) {
                                                            if (z2) {
                                                                this.A0A.add(AbstractC10760Rg.A0K(this.A06, ",start"));
                                                                z2 = false;
                                                            }
                                                            this.A0A.add(stringBuffer.toString());
                                                            int iA012 = c19850on.A00;
                                                            if (iA012 >= 4096) {
                                                                iA012 = A01();
                                                                c19850on.A00 = iA012;
                                                            }
                                                            if (iA012 != this.A04 && i14 <= 4096) {
                                                                j2 = jA02;
                                                            }
                                                        }
                                                    }
                                                } else if (bA002 != -6) {
                                                    this.A08 = true;
                                                    int i15 = 4;
                                                } else {
                                                    bA002 = A00(c19850on);
                                                    i14++;
                                                    i3 = i14 + 1;
                                                    iA01 = c19850on.A00;
                                                    StringBuffer stringBuffer2 = new StringBuffer();
                                                    jA02 = this.A06 + A02(c19850on);
                                                    if (bA002 == 1) {
                                                        char cA0022 = (char) A00(c19850on);
                                                        char cA0032 = (char) A00(c19850on);
                                                        String str102 = (String) map.get(Character.valueOf(cA0022));
                                                        if (str102 != null) {
                                                        }
                                                        if (bA002 != 24) {
                                                        }
                                                        Integer[] numArrA002 = C0RG.A00(13);
                                                        length = numArrA002.length;
                                                        i4 = 0;
                                                        while (true) {
                                                            if (i4 >= length) {
                                                            }
                                                            i4++;
                                                        }
                                                        if ((this.A01 & 1) == 1) {
                                                        }
                                                        i5 = c19850on.A00;
                                                        if (i5 <= iA01) {
                                                        }
                                                        i14 = i3 + (i5 - iA01);
                                                        if (jA02 < 0) {
                                                        }
                                                    }
                                                }
                                                s = this.A07;
                                                if (s != -1) {
                                                    c19700oY.A0A(AbstractC19630oQ.A7A, Short.toString(s));
                                                }
                                                b = this.A00;
                                                if (b != -1) {
                                                    return;
                                                }
                                                c19700oY.A0A(AbstractC19630oQ.A77, Byte.toString(b));
                                                return;
                                            }
                                        }
                                        j2 = jA02;
                                        List list = this.A0A;
                                        if (!list.isEmpty()) {
                                            long j3 = this.A05;
                                            if (j3 > j2 && !this.A08) {
                                                list.add(AbstractC10760Rg.A0K(j3, ",last"));
                                            }
                                            if (this.A08) {
                                                C19700oY.A02(AbstractC19630oQ.A2F, c19700oY, this.A03);
                                            }
                                            int i16 = this.A09;
                                            if (i16 < 0 || (size = list.size() - i16) < 0) {
                                                size = 0;
                                            }
                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                            if (!list.isEmpty() && size > 0) {
                                                sbA0k.append((String) list.get(0));
                                                z = false;
                                                if (size >= list.size()) {
                                                }
                                            } else {
                                                z = true;
                                                if (size >= list.size()) {
                                                    if (!z) {
                                                        sbA0k.append('|');
                                                        sbA0k.append((String) list.get(size));
                                                        size++;
                                                    } else {
                                                        sbA0k.append((String) list.get(size));
                                                        size++;
                                                    }
                                                    z = false;
                                                    if (size >= list.size()) {
                                                        string = sbA0k.toString();
                                                        if (string != null) {
                                                            c19700oY.A0A(AbstractC19630oQ.A78, string);
                                                            C19700oY.A02(AbstractC19630oQ.A2I, c19700oY, this.A0A.size());
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        s = this.A07;
                                        if (s != -1) {
                                        }
                                        b = this.A00;
                                        if (b != -1) {
                                        }
                                    }
                                    c19610oM = AbstractC19630oQ.A2F;
                                    i2 = 3;
                                } finally {
                                }
                            } else {
                                c19610oM = AbstractC19630oQ.A2F;
                                i2 = 1;
                            }
                            C19700oY.A02(c19610oM, c19700oY, i2);
                        }
                    }
                };
            case 7:
                C0v3 c0v3A055 = c21070r1.A0B;
                if (c0v3A055 == null) {
                    c0v3A055 = c21070r1.A05();
                }
                C0v3 c0v3A056 = c21070r1.A0B;
                if (c0v3A056 == null) {
                    c0v3A056 = c21070r1.A05();
                }
                final File fileA032 = c0v3A055.A03(c0v3A056.A07);
                if (fileA032 == null) {
                    return null;
                }
                final C0v3 c0v3A057 = c21070r1.A0B;
                if (c0v3A057 == null) {
                    c0v3A057 = c21070r1.A05();
                }
                return new InterfaceC13230bV(c0v3A057, fileA032) { // from class: X.0om
                    public final File A00;
                    public final C0v3 A01;

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A1O;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        BufferedReader bufferedReaderA0E;
                        File file = this.A00;
                        File fileA0F = AnonymousClass001.A0F(file, "state.txt");
                        if (fileA0F.exists()) {
                            C20380pj c20380pj = new C20380pj(fileA0F, false);
                            char cA08 = c20380pj.A08();
                            boolean zA00 = AbstractC20400pl.A00(cA08);
                            String strA0K = c20380pj.A0K();
                            c19700oY.A0A(AbstractC19630oQ.A4o, file.getName());
                            C19700oY.A02(AbstractC19630oQ.A34, c19700oY, C0v3.A00(file, ""));
                            c19700oY.A07(AbstractC19630oQ.A03, zA00);
                            c19700oY.A0A(AbstractC19630oQ.A4i, String.valueOf(cA08));
                            c19700oY.A0A(AbstractC19630oQ.A4l, strA0K);
                            C19700oY.A02(AbstractC19630oQ.A1N, c19700oY, c20380pj.A0H());
                            boolean zA06 = C19700oY.A06(c19700oY, c20380pj);
                            File fileA0F2 = AnonymousClass001.A0F(file, "first_intent.txt");
                            if (fileA0F2.exists()) {
                                try {
                                    bufferedReaderA0E = AnonymousClass001.A0E(fileA0F2);
                                    try {
                                        c19700oY.A0A(AbstractC19630oQ.A68, bufferedReaderA0E.readLine());
                                        bufferedReaderA0E.close();
                                    } finally {
                                    }
                                } catch (IOException unused) {
                                }
                            }
                            C19610oM c19610oM = AbstractC19630oQ.A3R;
                            C0v3 c0v3 = this.A01;
                            C19700oY.A02(c19610oM, c19700oY, c0v3.A00 - c0v3.A02);
                            c19700oY.A0A(AbstractC19630oQ.A88, c20380pj.A0P());
                            c19700oY.A0A(AbstractC19630oQ.A5v, c20380pj.A0N());
                            c19700oY.A0A(AbstractC19630oQ.A9K, c20380pj.A0Q());
                            C19700oY.A02(AbstractC19630oQ.A26, c19700oY, c20380pj.A0G());
                            C19700oY.A05(c19700oY, c20380pj, file);
                            C19700oY.A02(AbstractC19630oQ.A3S, c19700oY, c20380pj.A0I());
                            c19700oY.A0A(AbstractC19630oQ.A6A, String.valueOf(c20380pj.A0U()));
                            Boolean boolA0J = c20380pj.A0J();
                            if (boolA0J != null) {
                                c19700oY.A07(AbstractC19630oQ.A0h, boolA0J.booleanValue());
                            }
                            C19700oY.A03(c19700oY, c20380pj);
                            C20360ph c20360phA01 = C20380pj.A01(c20380pj, "last OnPause request received time ms", 207L);
                            if (c20360phA01 != null && !c20360phA01.A04) {
                                if (c20360phA01.A03) {
                                    C19700oY.A02(AbstractC19630oQ.A2A, c19700oY, c20360phA01.A02);
                                    C19700oY.A02(AbstractC19630oQ.A29, c19700oY, c20360phA01.A00);
                                } else {
                                    c19700oY.A07(AbstractC19630oQ.A0Y, zA06);
                                }
                            }
                            C20360ph c20360phA012 = C20380pj.A01(c20380pj, "last OnPause request to leave app received time ms", 224L);
                            if (c20360phA012 != null && !c20360phA012.A04) {
                                if (c20360phA012.A03) {
                                    C19700oY.A02(AbstractC19630oQ.A2E, c19700oY, c20360phA012.A02);
                                    C19700oY.A02(AbstractC19630oQ.A2D, c19700oY, c20360phA012.A00);
                                } else {
                                    c19700oY.A07(AbstractC19630oQ.A0a, zA06);
                                }
                            }
                            C20380pj.A04(c19700oY, c20380pj);
                            C20360ph c20360phA013 = C20380pj.A01(c20380pj, "last OnPause request execute start time ms", 241L);
                            if (c20360phA013 != null && !c20360phA013.A04) {
                                if (c20360phA013.A03) {
                                    C19700oY.A02(AbstractC19630oQ.A28, c19700oY, c20360phA013.A02);
                                    C19700oY.A02(AbstractC19630oQ.A27, c19700oY, c20360phA013.A00);
                                } else {
                                    c19700oY.A07(AbstractC19630oQ.A0X, zA06);
                                }
                            }
                            C20360ph c20360phA014 = C20380pj.A01(c20380pj, "last OnPause request to leave app execute start time ms", 258L);
                            if (c20360phA014 != null && !c20360phA014.A04) {
                                if (c20360phA014.A03) {
                                    C19700oY.A02(AbstractC19630oQ.A2C, c19700oY, c20360phA014.A02);
                                    C19700oY.A02(AbstractC19630oQ.A2B, c19700oY, c20360phA014.A00);
                                } else {
                                    c19700oY.A07(AbstractC19630oQ.A0Z, zA06);
                                }
                            }
                            C19700oY.A04(c19700oY, c20380pj);
                            int iA0B = c20380pj.A0B();
                            if (iA0B > 0) {
                                C19700oY.A02(AbstractC19630oQ.A1B, c19700oY, iA0B);
                                C19700oY.A02(AbstractC19630oQ.A1C, c19700oY, c20380pj.A0D());
                                C19700oY.A02(AbstractC19630oQ.A1D, c19700oY, c20380pj.A0E());
                            }
                            File fileA0F3 = AnonymousClass001.A0F(file, "blackbox_trace_id.txt");
                            if (fileA0F3.exists()) {
                                try {
                                    bufferedReaderA0E = AnonymousClass001.A0E(fileA0F3);
                                    try {
                                        String line = bufferedReaderA0E.readLine();
                                        if (!TextUtils.isEmpty(line)) {
                                            c19700oY.A0A(AbstractC19630oQ.A4z, line);
                                        }
                                        bufferedReaderA0E.close();
                                    } finally {
                                        try {
                                            bufferedReaderA0E.close();
                                        } catch (Throwable th) {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
                                        }
                                    }
                                } catch (IOException unused2) {
                                }
                            }
                        }
                    }

                    {
                        this.A00 = fileA032;
                        this.A01 = c0v3A057;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }
                };
            case 8:
            case 9:
                final C19260nm c19260nm2 = ((C21840sL) this.A00).A00;
                return new InterfaceC13230bV(c19260nm2) { // from class: X.00w
                    public final int A00;
                    public final C19260nm A01;

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A15;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
                        int i2;
                        C04g c04gA00;
                        String strA0A;
                        if (Build.VERSION.SDK_INT < 30 || (i2 = this.A00) == 0 || (c04gA00 = this.A01.A00(i2)) == null) {
                            return;
                        }
                        C19700oY.A02(AbstractC19630oQ.A1j, c19700oY, c04gA00.A02());
                        C19700oY.A02(AbstractC19630oQ.A1i, c19700oY, c04gA00.A01());
                        c19700oY.A0A(AbstractC19630oQ.A5x, c04gA00.A08());
                        C19700oY.A02(AbstractC19630oQ.A1l, c19700oY, c04gA00.A03());
                        C19700oY.A02(AbstractC19630oQ.A1n, c19700oY, c04gA00.A04());
                        c19700oY.A09(AbstractC19630oQ.A1o, Long.valueOf(c04gA00.A07()));
                        c19700oY.A07(AbstractC19630oQ.A0b, c04gA00.A0B());
                        c19700oY.A0A(AbstractC19630oQ.A5y, c04gA00.A09());
                        c19700oY.A09(AbstractC19630oQ.A1k, Long.valueOf(c04gA00.A05()));
                        c19700oY.A09(AbstractC19630oQ.A1m, Long.valueOf(c04gA00.A06()));
                        if (enumC20320pd != EnumC20320pd.LARGE_REPORT || (strA0A = c04gA00.A0A()) == null) {
                            return;
                        }
                        c19700oY.A0A(AbstractC19630oQ.A5z, strA0A);
                    }

                    {
                        C20590qA c20590qA = C20590qA.A03;
                        if (c20590qA == null) {
                            throw AnonymousClass001.A0P("Did you call PreviousSessionHelper.init?");
                        }
                        this.A00 = c20590qA.A01();
                        this.A01 = c19260nm2;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }
                };
            case 10:
                if (!((C21850sM) this.A00).A00) {
                    return null;
                }
                synchronized (C20100pG.class) {
                }
                return C20100pG.A00();
            case 11:
                C24750yX.A0G(c21070r1, 0);
                C0v3 c0v3A058 = c21070r1.A0B;
                if (c0v3A058 == null) {
                    c0v3A058 = c21070r1.A05();
                }
                C0v3 c0v3A059 = c21070r1.A0B;
                if (c0v3A059 == null) {
                    c0v3A059 = c21070r1.A05();
                }
                final File fileA033 = c0v3A058.A03(c0v3A059.A07);
                final int i2 = ((C22060si) this.A00).A00.A02.A0v;
                return new InterfaceC13230bV(fileA033, i2) { // from class: X.0oo
                    public byte A00;
                    public byte A01;
                    public byte A02;
                    public int A03;
                    public int A04;
                    public long A05;
                    public long A06;
                    public short A07;
                    public boolean A08;
                    public final int A09;
                    public final List A0A = AnonymousClass001.A0t();
                    public final Map A0B = AnonymousClass001.A0w();
                    public final File A0C;

                    private int A02(C19850on c19850on) {
                        int i22 = 0;
                        int iA00 = 0;
                        int i3 = 24;
                        do {
                            iA00 += (A00(c19850on) & 255) << i3;
                            i3 -= 8;
                            i22++;
                        } while (i22 < 4);
                        return iA00;
                    }

                    private short A03(C19850on c19850on) {
                        int i22 = 0;
                        short sA00 = 0;
                        int i3 = 8;
                        do {
                            sA00 = (short) (sA00 + ((A00(c19850on) & 255) << i3));
                            i3 -= 8;
                            i22++;
                        } while (i22 < 2);
                        return sA00;
                    }

                    private byte A00(C19850on c19850on) {
                        int iA01 = c19850on.A00;
                        if (iA01 >= 4096) {
                            iA01 = A01();
                            c19850on.A00 = iA01;
                        }
                        byte[] bArr = c19850on.A01;
                        c19850on.A00 = iA01 + 1;
                        return bArr[iA01];
                    }

                    private int A01() {
                        switch (this.A02) {
                            case -7:
                                return 19;
                            case -6:
                            case com.facebook.forker.Process.SD_STDOUT /* -5 */:
                            case com.facebook.forker.Process.SD_PIPE /* -4 */:
                            case com.facebook.forker.Process.SD_BLACK_HOLE /* -3 */:
                                return 18;
                            case -2:
                                return 15;
                            case -1:
                                return 11;
                            default:
                                return Integer.MAX_VALUE;
                        }
                    }

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A0y;
                    }

                    {
                        this.A0C = fileA033;
                        this.A09 = i2;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:139:0x0259, code lost:
                    
                        if (r27 == false) goto L141;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:140:0x025b, code lost:
                    
                        r33.A0A.add(p000X.AbstractC10760Rg.A0K(r33.A06, ",start"));
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:141:0x0266, code lost:
                    
                        r33.A0A.add(r8.toString());
                        r33.A08 = true;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:142:0x0273, code lost:
                    
                        if (r2 < 0) goto L89;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:143:0x0275, code lost:
                    
                        r0 = 8;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:349:0x01df, code lost:
                    
                        r2.append((java.lang.String) r4.get(r3));
                        r3 = r3 + 1;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:88:0x0193, code lost:
                    
                        r33.A03 = r0;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:111:0x01e6  */
                    /* JADX WARN: Removed duplicated region for block: B:126:0x0231  */
                    /* JADX WARN: Removed duplicated region for block: B:132:0x0242  */
                    /* JADX WARN: Removed duplicated region for block: B:135:0x0251  */
                    /* JADX WARN: Removed duplicated region for block: B:245:0x045a  */
                    /* JADX WARN: Removed duplicated region for block: B:247:0x0469  */
                    /* JADX WARN: Removed duplicated region for block: B:250:0x046f  */
                    /* JADX WARN: Removed duplicated region for block: B:252:0x0481  */
                    /* JADX WARN: Removed duplicated region for block: B:281:0x051a  */
                    /* JADX WARN: Removed duplicated region for block: B:283:0x0531  */
                    /* JADX WARN: Removed duplicated region for block: B:286:0x0539  */
                    /* JADX WARN: Removed duplicated region for block: B:290:0x054b  */
                    /* JADX WARN: Removed duplicated region for block: B:300:0x0581  */
                    /* JADX WARN: Removed duplicated region for block: B:326:0x05fe  */
                    /* JADX WARN: Removed duplicated region for block: B:334:0x062c  */
                    /* JADX WARN: Removed duplicated region for block: B:337:0x0639  */
                    /* JADX WARN: Removed duplicated region for block: B:362:0x0259 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:366:0x022b A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:371:? A[RETURN, SYNTHETIC] */
                    @Override // p000X.InterfaceC13230bV
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        C19610oM c19610oM;
                        int i22;
                        String string;
                        short s;
                        byte b;
                        byte b2;
                        short sA03;
                        int size;
                        boolean z;
                        int i3;
                        int iA01;
                        long jA02;
                        String str;
                        int iA02;
                        int length;
                        int i4;
                        String hexString;
                        int i5;
                        int i6;
                        byte b3;
                        int iA00;
                        String str2;
                        String str3;
                        int i7;
                        FileInputStream fileInputStream;
                        File file = this.A0C;
                        if (file != null) {
                            File fileA0F = AnonymousClass001.A0F(file, "hist.bin");
                            if (fileA0F.exists() && fileA0F.length() == OdexSchemeArtXdex.STATE_PGO_NEEDED) {
                                File fileA0F2 = AnonymousClass001.A0F(file, "state.txt_entity");
                                Properties properties = new Properties();
                                try {
                                    fileInputStream = new FileInputStream(fileA0F2);
                                } catch (IOException e) {
                                    AbstractC23000uN.A00().C3q("ApplicationLifecycleHistoryCollector", e, null);
                                }
                                try {
                                    properties.load(fileInputStream);
                                    fileInputStream.close();
                                    for (String str4 : properties.stringPropertyNames()) {
                                        String property = properties.getProperty(str4);
                                        if (property != null) {
                                            this.A0B.put(Character.valueOf(property.charAt(0)), str4);
                                        }
                                    }
                                    Map map = this.A0B;
                                    if (!map.containsKey(' ')) {
                                        map.put(' ', "None");
                                    }
                                    C19850on c19850on = new C19850on();
                                    c19850on.A01 = new byte[4096];
                                    c19850on.A00 = 0;
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA0F));
                                        int i8 = 0;
                                        do {
                                            try {
                                                int i9 = bufferedInputStream.read(c19850on.A01, i8, 4096 - i8);
                                                if (i9 == -1) {
                                                    break;
                                                } else {
                                                    i8 += i9;
                                                }
                                            } finally {
                                            }
                                        } while (i8 != 4096);
                                        bufferedInputStream.close();
                                        c19850on.A00 = 0;
                                        byte bA00 = A00(c19850on);
                                        this.A02 = bA00;
                                        if (bA00 != -1 && bA00 != -2 && bA00 != -3 && bA00 != -4 && bA00 != -5) {
                                            if (bA00 == -6 || bA00 == -7) {
                                                this.A00 = A00(c19850on);
                                                sA03 = A03(c19850on);
                                                this.A04 = sA03;
                                                long jA00 = 0;
                                                int i10 = 56;
                                                int i11 = 0;
                                                do {
                                                    jA00 += (A00(c19850on) & 255) << i10;
                                                    i10 -= 8;
                                                    i11++;
                                                    b2 = 8;
                                                } while (i11 < 8);
                                                this.A06 = jA00;
                                                this.A05 = jA00 + A02(c19850on);
                                                this.A07 = A03(c19850on);
                                                if (bA00 == -7) {
                                                    this.A01 = A00(c19850on);
                                                }
                                            }
                                            c19610oM = AbstractC19630oQ.A2F;
                                            i22 = 3;
                                        } else {
                                            long jA002 = 0;
                                            int i12 = 56;
                                            int i13 = 0;
                                            do {
                                                jA002 += (A00(c19850on) & 255) << i12;
                                                i12 -= 8;
                                                i13++;
                                                b2 = 8;
                                            } while (i13 < 8);
                                            this.A06 = jA002;
                                            sA03 = A03(c19850on);
                                            this.A04 = sA03;
                                            this.A05 = (bA00 == -2 || bA00 == -3 || bA00 == -4 || bA00 == -5) ? jA002 + A02(c19850on) : 0L;
                                            if (bA00 == -3 || bA00 == -4 || bA00 == -5) {
                                                this.A07 = A03(c19850on);
                                                this.A00 = A00(c19850on);
                                            } else {
                                                this.A00 = (byte) -1;
                                                this.A07 = (short) -1;
                                            }
                                        }
                                    } catch (IOException e2) {
                                        C18960nH.A0H("lacrima", "Error reading lifecycle history", e2);
                                        C19700oY.A02(AbstractC19630oQ.A2F, c19700oY, 2L);
                                        string = "0,IO error";
                                    }
                                    if (sA03 >= A01() && sA03 < 4096) {
                                        this.A08 = false;
                                        c19850on.A00 = sA03;
                                        long j2 = 0;
                                        int i14 = 0;
                                        boolean z2 = true;
                                        while (true) {
                                            byte bA002 = A00(c19850on);
                                            if (bA002 != 0) {
                                                if ((this.A01 & 1) != 1) {
                                                    i3 = i14 + 1;
                                                    iA01 = c19850on.A00;
                                                    StringBuffer stringBuffer2 = new StringBuffer();
                                                    jA02 = this.A06 + A02(c19850on);
                                                    if (bA002 == 1 && bA002 != 24) {
                                                        if (bA002 == 2) {
                                                            stringBuffer2.append(jA02);
                                                            stringBuffer2.append(',');
                                                            hexString = "home/task switch";
                                                        } else {
                                                            if (bA002 == 3) {
                                                                char cA00 = (char) A00(c19850on);
                                                                byte bA003 = A00(c19850on);
                                                                iA00 = A00(c19850on);
                                                                String str5 = (String) map.get(Character.valueOf(cA00));
                                                                str = str5 != null ? str5 : "Other";
                                                                if (bA003 != 0) {
                                                                    if (bA003 != 1) {
                                                                        if (bA003 != 2) {
                                                                            if (bA003 != 3) {
                                                                                str3 = "Unknown";
                                                                            } else {
                                                                                str3 = "ON_BACK_PRESSED_AND_FINISH_CALLED";
                                                                            }
                                                                        } else {
                                                                            str3 = "ON_BACK_PRESSED_CALLED";
                                                                        }
                                                                    } else {
                                                                        str3 = "FINISH_CALLED";
                                                                    }
                                                                } else {
                                                                    str3 = "NEITHER_ON_BACK_PRESSED_NOR_FINISH_CALLED";
                                                                }
                                                                stringBuffer2.append(jA02);
                                                                stringBuffer2.append(',');
                                                                stringBuffer2.append(str);
                                                                stringBuffer2.append(',');
                                                            } else if (bA002 == 4) {
                                                                stringBuffer2.append(jA02);
                                                                stringBuffer2.append(',');
                                                                hexString = "screen on";
                                                            } else if (bA002 == 5) {
                                                                stringBuffer2.append(jA02);
                                                                stringBuffer2.append(',');
                                                                hexString = "screen off";
                                                            } else {
                                                                String str6 = "importance ";
                                                                if (bA002 == 6) {
                                                                    byte bA004 = A00(c19850on);
                                                                    switch (bA004) {
                                                                        case 0:
                                                                            i7 = 100;
                                                                            break;
                                                                        case 1:
                                                                            i7 = AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
                                                                            break;
                                                                        case 2:
                                                                            i7 = 130;
                                                                            break;
                                                                        case 3:
                                                                            i7 = MapboxConstants.ANIMATION_DURATION_SHORT;
                                                                            break;
                                                                        case 4:
                                                                            i7 = 200;
                                                                            break;
                                                                        case 5:
                                                                            i7 = 230;
                                                                            break;
                                                                        case 6:
                                                                            i7 = MapboxConstants.ANIMATION_DURATION;
                                                                            break;
                                                                        case 7:
                                                                            i7 = 325;
                                                                            break;
                                                                        case 8:
                                                                            i7 = 350;
                                                                            break;
                                                                        case 9:
                                                                            i7 = 400;
                                                                            break;
                                                                        case 10:
                                                                            i7 = 500;
                                                                            break;
                                                                        case 11:
                                                                            i7 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                                            break;
                                                                        default:
                                                                            i7 = -1;
                                                                            break;
                                                                    }
                                                                    stringBuffer2.append(jA02);
                                                                    if (i7 == -1) {
                                                                        stringBuffer2.append(',');
                                                                        stringBuffer2.append("unknown importance,");
                                                                        stringBuffer2.append((int) bA004);
                                                                        C18960nH.A0F("lacrima", "Unknown importance value");
                                                                        i6 = 6;
                                                                        this.A03 = i6;
                                                                        jA02 = -1;
                                                                        i5 = c19850on.A00;
                                                                        if (i5 <= iA01) {
                                                                        }
                                                                        i14 = i3 + (i5 - iA01);
                                                                        if (jA02 < 0) {
                                                                        }
                                                                    } else {
                                                                        stringBuffer2.append(',');
                                                                        stringBuffer2.append(str6);
                                                                        stringBuffer2.append(i7);
                                                                        if ((this.A01 & 1) == 1) {
                                                                            i6 = 5;
                                                                            this.A03 = i6;
                                                                            jA02 = -1;
                                                                        }
                                                                        i5 = c19850on.A00;
                                                                        if (i5 <= iA01) {
                                                                        }
                                                                        i14 = i3 + (i5 - iA01);
                                                                        if (jA02 < 0) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (bA002 == 7) {
                                                                        iA00 = A03(c19850on);
                                                                        stringBuffer2.append(jA02);
                                                                        stringBuffer2.append(',');
                                                                        stringBuffer2.append("importance ");
                                                                    } else if (bA002 == b2) {
                                                                        byte bA005 = A00(c19850on);
                                                                        short sA032 = A03(c19850on);
                                                                        short sA033 = A03(c19850on);
                                                                        stringBuffer2.append(jA02);
                                                                        stringBuffer2.append(',');
                                                                        stringBuffer2.append("oom score (");
                                                                        stringBuffer2.append((int) bA005);
                                                                        stringBuffer2.append(' ');
                                                                        stringBuffer2.append((int) sA032);
                                                                        stringBuffer2.append(' ');
                                                                        stringBuffer2.append((int) sA033);
                                                                        stringBuffer2.append(')');
                                                                        if ((this.A01 & 1) == 1) {
                                                                        }
                                                                        i5 = c19850on.A00;
                                                                        if (i5 <= iA01) {
                                                                        }
                                                                        i14 = i3 + (i5 - iA01);
                                                                        if (jA02 < 0) {
                                                                        }
                                                                    } else if (bA002 == 9) {
                                                                        stringBuffer2.append(jA02);
                                                                        stringBuffer2.append(',');
                                                                        hexString = "fg";
                                                                    } else if (bA002 == 10) {
                                                                        stringBuffer2.append(jA02);
                                                                        stringBuffer2.append(',');
                                                                        hexString = "bg";
                                                                    } else {
                                                                        String str7 = ",early onPause received,";
                                                                        String str8 = "None";
                                                                        if (bA002 != 11) {
                                                                            if (bA002 != 12) {
                                                                                str7 = ",early onPause execution,";
                                                                                if (bA002 != 13) {
                                                                                    if (bA002 != 14) {
                                                                                        if (bA002 == 15) {
                                                                                            stringBuffer2.append(jA02);
                                                                                            stringBuffer2.append(',');
                                                                                            hexString = "SIGQUIT";
                                                                                        } else if (bA002 == 16) {
                                                                                            stringBuffer2.append(jA02);
                                                                                            stringBuffer2.append(',');
                                                                                            hexString = "SIGQUIT traces";
                                                                                        } else if (bA002 == 17) {
                                                                                            stringBuffer2.append(jA02);
                                                                                            stringBuffer2.append(',');
                                                                                            hexString = "ANR process error";
                                                                                        } else if (bA002 == 18) {
                                                                                            stringBuffer2.append(jA02);
                                                                                            stringBuffer2.append(',');
                                                                                            hexString = "ANR process error cleared";
                                                                                        } else if (bA002 == 19) {
                                                                                            iA00 = A00(c19850on);
                                                                                            stringBuffer2.append(jA02);
                                                                                            stringBuffer2.append(',');
                                                                                            stringBuffer2.append("Process state update");
                                                                                            stringBuffer2.append(',');
                                                                                            i7 = StringTreeSet.OFFSET_BASE_ENCODING;
                                                                                            if (iA00 >= 127) {
                                                                                                str6 = ">=";
                                                                                                stringBuffer2.append(str6);
                                                                                                stringBuffer2.append(i7);
                                                                                                if ((this.A01 & 1) == 1) {
                                                                                                }
                                                                                                i5 = c19850on.A00;
                                                                                                if (i5 <= iA01) {
                                                                                                }
                                                                                                i14 = i3 + (i5 - iA01);
                                                                                                if (jA02 < 0) {
                                                                                                }
                                                                                            }
                                                                                        } else if (bA002 == 20) {
                                                                                            iA00 = A00(c19850on);
                                                                                            stringBuffer2.append(jA02);
                                                                                            stringBuffer2.append(',');
                                                                                            str3 = "Bg Startup Detector";
                                                                                        } else if (bA002 == 21) {
                                                                                            stringBuffer2.append(jA02);
                                                                                            stringBuffer2.append(',');
                                                                                            hexString = "Start Activity";
                                                                                        } else if (bA002 == 22) {
                                                                                            stringBuffer2.append(jA02);
                                                                                            stringBuffer2.append(',');
                                                                                            hexString = "Finish Activity";
                                                                                        } else if (bA002 == 23) {
                                                                                            iA00 = A00(c19850on) & 255;
                                                                                            stringBuffer2.append(jA02);
                                                                                            stringBuffer2.append(',');
                                                                                            str3 = "ActivityThread";
                                                                                        } else if (bA002 == 25) {
                                                                                            String str9 = (String) map.get(Character.valueOf((char) A00(c19850on)));
                                                                                            str = str9 != null ? str9 : "Other";
                                                                                            int iA022 = A02(c19850on);
                                                                                            stringBuffer2.append(jA02);
                                                                                            stringBuffer2.append(",on user leave hint called,");
                                                                                            stringBuffer2.append(str);
                                                                                            stringBuffer2.append('@');
                                                                                            hexString = Integer.toHexString(iA022);
                                                                                        } else {
                                                                                            C18960nH.A0F("lacrima", "Unknown event type");
                                                                                            stringBuffer2.append(jA02);
                                                                                            stringBuffer2.append(',');
                                                                                            stringBuffer2.append("unknown event,");
                                                                                            stringBuffer2.append((int) bA002);
                                                                                            i6 = 7;
                                                                                            this.A03 = i6;
                                                                                            jA02 = -1;
                                                                                            i5 = c19850on.A00;
                                                                                            if (i5 <= iA01) {
                                                                                            }
                                                                                            i14 = i3 + (i5 - iA01);
                                                                                            if (jA02 < 0) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                b3 = this.A02;
                                                                                if (b3 != -4) {
                                                                                    String strA0c3 = AnonymousClass001.A0c(Character.valueOf((char) A00(c19850on)), map);
                                                                                    if (strA0c3 != null) {
                                                                                    }
                                                                                    if (this.A02 == -4) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            byte b4 = this.A02;
                                                                            if (b4 == -4 || b4 == -5 || b4 == -6 || b4 == -7) {
                                                                                String strA0c2 = AnonymousClass001.A0c(Character.valueOf((char) A00(c19850on)), map);
                                                                                str = strA0c2 != null ? strA0c2 : "Other";
                                                                                if (this.A02 != -4) {
                                                                                    iA00 = A00(c19850on);
                                                                                    str8 = str;
                                                                                    stringBuffer2.append(jA02);
                                                                                    stringBuffer2.append(str7);
                                                                                    stringBuffer2.append(str8);
                                                                                    str2 = ",false,";
                                                                                    stringBuffer2.append(str2);
                                                                                } else {
                                                                                    str8 = str;
                                                                                    iA00 = -1;
                                                                                    stringBuffer2.append(jA02);
                                                                                    stringBuffer2.append(str7);
                                                                                    stringBuffer2.append(str8);
                                                                                    str2 = ",false,";
                                                                                    stringBuffer2.append(str2);
                                                                                }
                                                                            } else {
                                                                                iA00 = -1;
                                                                                stringBuffer2.append(jA02);
                                                                                stringBuffer2.append(str7);
                                                                                stringBuffer2.append(str8);
                                                                                str2 = ",false,";
                                                                                stringBuffer2.append(str2);
                                                                            }
                                                                        } else {
                                                                            b3 = this.A02;
                                                                            if (b3 != -4 || b3 == -5 || b3 == -6 || b3 == -7) {
                                                                                String strA0c32 = AnonymousClass001.A0c(Character.valueOf((char) A00(c19850on)), map);
                                                                                str = strA0c32 != null ? strA0c32 : "Other";
                                                                                if (this.A02 == -4) {
                                                                                    iA00 = A00(c19850on);
                                                                                    str8 = str;
                                                                                    stringBuffer2.append(jA02);
                                                                                    stringBuffer2.append(str7);
                                                                                    stringBuffer2.append(str8);
                                                                                    str2 = ",true,";
                                                                                    stringBuffer2.append(str2);
                                                                                } else {
                                                                                    str8 = str;
                                                                                    iA00 = -1;
                                                                                    stringBuffer2.append(jA02);
                                                                                    stringBuffer2.append(str7);
                                                                                    stringBuffer2.append(str8);
                                                                                    str2 = ",true,";
                                                                                    stringBuffer2.append(str2);
                                                                                }
                                                                            } else {
                                                                                iA00 = -1;
                                                                                stringBuffer2.append(jA02);
                                                                                stringBuffer2.append(str7);
                                                                                stringBuffer2.append(str8);
                                                                                str2 = ",true,";
                                                                                stringBuffer2.append(str2);
                                                                            }
                                                                        }
                                                                    }
                                                                    stringBuffer2.append(iA00);
                                                                    if ((this.A01 & 1) == 1) {
                                                                    }
                                                                    i5 = c19850on.A00;
                                                                    if (i5 <= iA01) {
                                                                    }
                                                                    i14 = i3 + (i5 - iA01);
                                                                    if (jA02 < 0) {
                                                                    }
                                                                }
                                                            }
                                                            stringBuffer2.append(str3);
                                                            stringBuffer2.append(',');
                                                            stringBuffer2.append(iA00);
                                                            if ((this.A01 & 1) == 1) {
                                                            }
                                                            i5 = c19850on.A00;
                                                            if (i5 <= iA01) {
                                                            }
                                                            i14 = i3 + (i5 - iA01);
                                                            if (jA02 < 0) {
                                                            }
                                                        }
                                                        stringBuffer2.append(hexString);
                                                        if ((this.A01 & 1) == 1) {
                                                        }
                                                        i5 = c19850on.A00;
                                                        if (i5 <= iA01) {
                                                        }
                                                        i14 = i3 + (i5 - iA01);
                                                        if (jA02 < 0) {
                                                        }
                                                    } else {
                                                        char cA0022 = (char) A00(c19850on);
                                                        char cA0032 = (char) A00(c19850on);
                                                        String str102 = (String) map.get(Character.valueOf(cA0022));
                                                        str = str102 != null ? str102 : "Other";
                                                        if (bA002 != 24) {
                                                            iA02 = A02(c19850on);
                                                        } else {
                                                            iA02 = 0;
                                                        }
                                                        Integer[] numArrA002 = C0RG.A00(13);
                                                        length = numArrA002.length;
                                                        i4 = 0;
                                                        while (true) {
                                                            if (i4 >= length) {
                                                                Integer num = numArrA002[i4];
                                                                if (C0a6.A00(num) == cA0032) {
                                                                    if (num != null) {
                                                                        stringBuffer2.append(jA02);
                                                                        stringBuffer2.append(',');
                                                                        stringBuffer2.append(str);
                                                                        if (bA002 == 24) {
                                                                            stringBuffer2.append('@');
                                                                            stringBuffer2.append(Integer.toHexString(iA02));
                                                                        }
                                                                        stringBuffer2.append(',');
                                                                        switch (num.intValue()) {
                                                                            case 1:
                                                                                hexString = "InForeground";
                                                                                break;
                                                                            case 2:
                                                                                hexString = "ActivityStarted";
                                                                                break;
                                                                            case 3:
                                                                                hexString = "ActivityRestarted";
                                                                                break;
                                                                            case 4:
                                                                                hexString = "ActivityCreated";
                                                                                break;
                                                                            case 5:
                                                                                hexString = "ActivityPaused";
                                                                                break;
                                                                            case 6:
                                                                                hexString = "ActivityStopped";
                                                                                break;
                                                                            case 7:
                                                                                hexString = "ActivityDestroyed";
                                                                                break;
                                                                            case 8:
                                                                                hexString = "InBackground";
                                                                                break;
                                                                            case 9:
                                                                                hexString = "InBackgroundLowImportance";
                                                                                break;
                                                                            case 10:
                                                                                hexString = "InitialState";
                                                                                break;
                                                                            case 11:
                                                                                hexString = "ByteNotPresent";
                                                                                break;
                                                                            case 12:
                                                                                hexString = "ByteNotUsed";
                                                                                break;
                                                                            default:
                                                                                hexString = "ActivityResumed";
                                                                                break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    i4++;
                                                                }
                                                            }
                                                        }
                                                        if ((this.A01 & 1) == 1 && A00(c19850on) != -50) {
                                                            i6 = 5;
                                                            this.A03 = i6;
                                                            jA02 = -1;
                                                        }
                                                        i5 = c19850on.A00;
                                                        if (i5 <= iA01) {
                                                            i3 += 4096 - iA01;
                                                            iA01 = A01();
                                                        }
                                                        i14 = i3 + (i5 - iA01);
                                                        if (jA02 < 0 && (j2 == 0 || jA02 >= j2)) {
                                                            if (z2) {
                                                                this.A0A.add(AbstractC10760Rg.A0K(this.A06, ",start"));
                                                                z2 = false;
                                                            }
                                                            this.A0A.add(stringBuffer2.toString());
                                                            int iA012 = c19850on.A00;
                                                            if (iA012 >= 4096) {
                                                                iA012 = A01();
                                                                c19850on.A00 = iA012;
                                                            }
                                                            if (iA012 != this.A04 && i14 <= 4096) {
                                                                j2 = jA02;
                                                            }
                                                        }
                                                    }
                                                } else if (bA002 != -6) {
                                                    this.A08 = true;
                                                    int i15 = 4;
                                                } else {
                                                    bA002 = A00(c19850on);
                                                    i14++;
                                                    i3 = i14 + 1;
                                                    iA01 = c19850on.A00;
                                                    StringBuffer stringBuffer22 = new StringBuffer();
                                                    jA02 = this.A06 + A02(c19850on);
                                                    if (bA002 == 1) {
                                                        char cA00222 = (char) A00(c19850on);
                                                        char cA00322 = (char) A00(c19850on);
                                                        String str1022 = (String) map.get(Character.valueOf(cA00222));
                                                        if (str1022 != null) {
                                                        }
                                                        if (bA002 != 24) {
                                                        }
                                                        Integer[] numArrA0022 = C0RG.A00(13);
                                                        length = numArrA0022.length;
                                                        i4 = 0;
                                                        while (true) {
                                                            if (i4 >= length) {
                                                            }
                                                            i4++;
                                                        }
                                                        if ((this.A01 & 1) == 1) {
                                                        }
                                                        i5 = c19850on.A00;
                                                        if (i5 <= iA01) {
                                                        }
                                                        i14 = i3 + (i5 - iA01);
                                                        if (jA02 < 0) {
                                                        }
                                                    }
                                                }
                                                s = this.A07;
                                                if (s != -1) {
                                                    c19700oY.A0A(AbstractC19630oQ.A7A, Short.toString(s));
                                                }
                                                b = this.A00;
                                                if (b != -1) {
                                                    return;
                                                }
                                                c19700oY.A0A(AbstractC19630oQ.A77, Byte.toString(b));
                                                return;
                                            }
                                        }
                                        j2 = jA02;
                                        List list = this.A0A;
                                        if (!list.isEmpty()) {
                                            long j3 = this.A05;
                                            if (j3 > j2 && !this.A08) {
                                                list.add(AbstractC10760Rg.A0K(j3, ",last"));
                                            }
                                            if (this.A08) {
                                                C19700oY.A02(AbstractC19630oQ.A2F, c19700oY, this.A03);
                                            }
                                            int i16 = this.A09;
                                            if (i16 < 0 || (size = list.size() - i16) < 0) {
                                                size = 0;
                                            }
                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                            if (!list.isEmpty() && size > 0) {
                                                sbA0k.append((String) list.get(0));
                                                z = false;
                                                if (size >= list.size()) {
                                                }
                                            } else {
                                                z = true;
                                                if (size >= list.size()) {
                                                    if (!z) {
                                                        sbA0k.append('|');
                                                        sbA0k.append((String) list.get(size));
                                                        size++;
                                                    } else {
                                                        sbA0k.append((String) list.get(size));
                                                        size++;
                                                    }
                                                    z = false;
                                                    if (size >= list.size()) {
                                                        string = sbA0k.toString();
                                                        if (string != null) {
                                                            c19700oY.A0A(AbstractC19630oQ.A78, string);
                                                            C19700oY.A02(AbstractC19630oQ.A2I, c19700oY, this.A0A.size());
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        s = this.A07;
                                        if (s != -1) {
                                        }
                                        b = this.A00;
                                        if (b != -1) {
                                        }
                                    }
                                    c19610oM = AbstractC19630oQ.A2F;
                                    i22 = 3;
                                } finally {
                                }
                            } else {
                                c19610oM = AbstractC19630oQ.A2F;
                                i22 = 1;
                            }
                            C19700oY.A02(c19610oM, c19700oY, i22);
                        }
                    }
                };
            case 12:
                C24750yX.A0G(c21070r1, 0);
                return new C18I(this.A00, c21070r1, 1);
            case 13:
                C24750yX.A0G(c21070r1, 0);
                C19740oc c19740ocA042 = c21070r1.A09;
                if (c19740ocA042 == null) {
                    c19740ocA042 = c21070r1.A04();
                }
                C16390h0 c16390h0 = ((C22130sp) this.A00).A00.A02;
                return new C04Z(c19740ocA042, c16390h0.A1y, c16390h0.A74);
            case 14:
                C24750yX.A0G(c21070r1, 0);
                Application application3 = c21070r1.A08;
                C09740Mk c09740Mk = new C09740Mk();
                c09740Mk.A05 = true;
                c09740Mk.A00 = application3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c09740Mk;
            case 15:
                C24750yX.A0G(c21070r1, 0);
                final C0v3 c0v3A0510 = c21070r1.A05();
                final Application application4 = c21070r1.A08;
                C24750yX.A0C(application4);
                final long j2 = ((C22320t8) this.A00).A00;
                return new InterfaceC13230bV(application4, c0v3A0510, j2) { // from class: X.0p3
                    public final long A00;
                    public final long A01;
                    public final Application A02;
                    public final C0v3 A03;

                    {
                        C24750yX.A0H(c0v3A0510, 1, application4);
                        this.A03 = c0v3A0510;
                        this.A02 = application4;
                        this.A01 = j2;
                        this.A00 = System.currentTimeMillis() - (SystemClock.uptimeMillis() - j2);
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws PackageManager.NameNotFoundException {
                        PackageManager packageManager;
                        C24750yX.A0G(c19700oY, 0);
                        Application application32 = this.A02;
                        String packageName = application32.getPackageName();
                        try {
                            packageManager = application32.getPackageManager();
                        } catch (PackageManager.NameNotFoundException e) {
                            AbstractC23000uN.A00().C3q(AbstractC19750od.A00(C0RG.A0r), e, null);
                        }
                        if (packageManager == null) {
                            throw AnonymousClass001.A0O();
                        }
                        PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
                        if (packageInfo != null) {
                            C19700oY.A02(AbstractC19630oQ.A2r, c19700oY, packageInfo.firstInstallTime);
                            C19700oY.A02(AbstractC19630oQ.A2t, c19700oY, packageInfo.lastUpdateTime);
                            c19700oY.A0A(AbstractC19630oQ.A4V, CrashTimeDataCollectorHelper.formatTimestamp(packageInfo.firstInstallTime));
                        }
                        C19700oY.A02(AbstractC19630oQ.A2u, c19700oY, SystemClock.elapsedRealtime());
                        C19610oM c19610oM = AbstractC19630oQ.A2v;
                        AbstractC17930lJ.A00.A01("/proc/self/status", new long[1], new String[]{"PPid:"}, -1L);
                        C19700oY.A02(c19610oM, c19700oY, (int) r7[0]);
                        C19700oY.A02(AbstractC19630oQ.A2x, c19700oY, this.A00);
                        C19700oY.A02(AbstractC19630oQ.A2y, c19700oY, this.A01);
                        C19700oY.A02(AbstractC19630oQ.A2w, c19700oY, C0v3.A00(this.A03.A02(), ""));
                    }

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A0r;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }
                };
            case 16:
                C24750yX.A0G(c21070r1, 0);
                C0v3 c0v3A0511 = c21070r1.A0B;
                if (c0v3A0511 == null) {
                    c0v3A0511 = c21070r1.A05();
                }
                C0v3 c0v3A0512 = c21070r1.A0B;
                if (c0v3A0512 == null) {
                    c0v3A0512 = c21070r1.A05();
                }
                final File fileA034 = c0v3A0511.A03(c0v3A0512.A07);
                return new InterfaceC13230bV(fileA034) { // from class: X.0IC
                    public byte A00;
                    public byte A01;
                    public byte A02;
                    public int A03;
                    public int A04;
                    public int A05;
                    public int A06;
                    public long A07;
                    public long A08;
                    public long A09;
                    public final File A0A;

                    private int A01(ByteBuffer byteBuffer) {
                        int i3 = 0;
                        int iA00 = 0;
                        int i4 = 24;
                        do {
                            iA00 += (A00(byteBuffer) & 255) << i4;
                            i4 -= 8;
                            i3++;
                        } while (i3 < 4);
                        return iA00;
                    }

                    private short A05(ByteBuffer byteBuffer) {
                        int i3 = 0;
                        short sA00 = 0;
                        int i4 = 8;
                        do {
                            sA00 = (short) (sA00 + ((A00(byteBuffer) & 255) << i4));
                            i4 -= 8;
                            i3++;
                        } while (i3 < 2);
                        return sA00;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x00d8  */
                    /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    private void A06(C20830qb c20830qb, ByteBuffer byteBuffer, JSONObject jSONObject) throws JSONException {
                        String strA01;
                        byte bA00;
                        JSONArray jSONArray;
                        int i3;
                        int i4;
                        String strA012;
                        String[] strArr;
                        int i5;
                        String str;
                        String strA013;
                        String[] strArr2;
                        int i6;
                        long jA00;
                        int i7;
                        int i8;
                        byte bA002;
                        JSONArray jSONArray2;
                        String strA014;
                        String str2;
                        JSONArray jSONArray3 = new JSONArray();
                        short sA05 = A05(byteBuffer);
                        int i9 = 0;
                        do {
                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                            jSONObjectA15.put("when", A01(byteBuffer));
                            jSONObjectA15.put(TraceFieldType.Duration, A01(byteBuffer));
                            byte bA003 = A00(byteBuffer);
                            if (bA003 != 1) {
                                str2 = bA003 == 2 ? "bg" : "fg";
                                strA01 = c20830qb.A01(A05(byteBuffer));
                                if (strA01 != null && !strA01.isEmpty()) {
                                    jSONObjectA15.put("thread_state", strA01);
                                }
                                bA00 = A00(byteBuffer);
                                jSONArray = new JSONArray();
                                i3 = 0;
                                i4 = 0;
                                do {
                                    strA012 = c20830qb.A01(A05(byteBuffer));
                                    if (i4 < bA00 && strA012 != null) {
                                        jSONArray.put(strA012);
                                    }
                                    i4++;
                                } while (i4 < 24);
                                jSONObjectA15.put("stack_trace", jSONArray);
                                strArr = InterfaceC13180bQ.A01;
                                i5 = 0;
                                do {
                                    str = strArr[i5];
                                    strA013 = c20830qb.A01(A05(byteBuffer));
                                    if (strA013 != null && !strA013.isEmpty()) {
                                        jSONObjectA15.put(str, strA013);
                                    }
                                    i5++;
                                } while (i5 < 4);
                                strArr2 = InterfaceC13180bQ.A00;
                                i6 = 0;
                                do {
                                    String str3 = strArr2[i6];
                                    jA00 = 0;
                                    i7 = 56;
                                    i8 = 0;
                                    do {
                                        jA00 += (A00(byteBuffer) & 255) << i7;
                                        i7 -= 8;
                                        i8++;
                                    } while (i8 < 8);
                                    if (jA00 >= 0) {
                                        jSONObjectA15.put(str3, jA00);
                                    }
                                    i6++;
                                } while (i6 < 4);
                                bA002 = A00(byteBuffer);
                                jSONArray2 = new JSONArray();
                                do {
                                    strA014 = c20830qb.A01(A05(byteBuffer));
                                    if (i3 < bA002 && strA014 != null) {
                                        jSONArray2.put(strA014);
                                    }
                                    i3++;
                                } while (i3 < 16);
                                if (jSONArray2.length() > 0) {
                                    jSONObjectA15.put("render_thread_native_stack_trace", jSONArray2);
                                }
                                if (i9 < sA05) {
                                    jSONArray3.put(jSONObjectA15);
                                }
                                i9++;
                            }
                            jSONObjectA15.put("app_status", str2);
                            strA01 = c20830qb.A01(A05(byteBuffer));
                            if (strA01 != null) {
                                jSONObjectA15.put("thread_state", strA01);
                            }
                            bA00 = A00(byteBuffer);
                            jSONArray = new JSONArray();
                            i3 = 0;
                            i4 = 0;
                            do {
                                strA012 = c20830qb.A01(A05(byteBuffer));
                                if (i4 < bA00) {
                                    jSONArray.put(strA012);
                                }
                                i4++;
                            } while (i4 < 24);
                            jSONObjectA15.put("stack_trace", jSONArray);
                            strArr = InterfaceC13180bQ.A01;
                            i5 = 0;
                            do {
                                str = strArr[i5];
                                strA013 = c20830qb.A01(A05(byteBuffer));
                                if (strA013 != null) {
                                    jSONObjectA15.put(str, strA013);
                                }
                                i5++;
                            } while (i5 < 4);
                            strArr2 = InterfaceC13180bQ.A00;
                            i6 = 0;
                            do {
                                String str32 = strArr2[i6];
                                jA00 = 0;
                                i7 = 56;
                                i8 = 0;
                                do {
                                    jA00 += (A00(byteBuffer) & 255) << i7;
                                    i7 -= 8;
                                    i8++;
                                } while (i8 < 8);
                                if (jA00 >= 0) {
                                }
                                i6++;
                            } while (i6 < 4);
                            bA002 = A00(byteBuffer);
                            jSONArray2 = new JSONArray();
                            do {
                                strA014 = c20830qb.A01(A05(byteBuffer));
                                if (i3 < bA002) {
                                    jSONArray2.put(strA014);
                                }
                                i3++;
                            } while (i3 < 16);
                            if (jSONArray2.length() > 0) {
                            }
                            if (i9 < sA05) {
                            }
                            i9++;
                        } while (i9 < 5);
                        if (jSONObject != null) {
                            jSONObject.put("exec_record", jSONArray3);
                        }
                    }

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A17;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws JSONException, C20230pT, IOException {
                        int i3;
                        File file = this.A0A;
                        if (file != null) {
                            File fileA0F = AnonymousClass001.A0F(file, "looper.bin");
                            if (fileA0F.exists()) {
                                C20830qb c20830qb = new C20830qb();
                                c20830qb.A02 = new Properties();
                                c20830qb.A03 = (short) 0;
                                c20830qb.A01 = file;
                                c20830qb.A04 = true;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                long length = fileA0F.length();
                                this.A04 = length <= 32767 ? 42 : 44;
                                try {
                                    FileChannel channel = AnonymousClass001.A0I(fileA0F).getChannel();
                                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.A04);
                                    channel.read(byteBufferAllocate);
                                    byteBufferAllocate.position(0);
                                    byte b = byteBufferAllocate.get();
                                    this.A02 = b;
                                    if (b != 11) {
                                        throw new C20230pT(AbstractC10760Rg.A0C(b, 11, "Exception reading header - bufferVersion:", " collectorVersion:"));
                                    }
                                    byteBufferAllocate.get();
                                    int i4 = length <= 32767 ? byteBufferAllocate.getShort() : byteBufferAllocate.getInt();
                                    this.A08 = byteBufferAllocate.getLong();
                                    int i5 = byteBufferAllocate.getInt();
                                    this.A05 = i5;
                                    if (i5 != length || i4 < this.A04 || i4 >= i5) {
                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("Exception reading header - ReadPos:");
                                        sbA0k.append(i4);
                                        sbA0k.append(" HeaderSize:");
                                        sbA0k.append(this.A04);
                                        sbA0k.append(" size:");
                                        sbA0k.append(i5);
                                        sbA0k.append(" fileLength:");
                                        sbA0k.append(length);
                                        throw new C20230pT(sbA0k.toString());
                                    }
                                    this.A06 = byteBufferAllocate.getInt();
                                    this.A03 = byteBufferAllocate.getInt();
                                    this.A07 = byteBufferAllocate.getLong();
                                    this.A00 = byteBufferAllocate.get();
                                    this.A09 = byteBufferAllocate.getLong();
                                    this.A01 = byteBufferAllocate.get();
                                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(this.A05);
                                    byteBufferAllocate2.position(this.A04);
                                    channel.read(byteBufferAllocate2);
                                    byteBufferAllocate2.position(this.A04);
                                    ReportFieldString reportFieldString = AbstractC19630oQ.A9E;
                                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    byteBufferAllocate2.position(i4);
                                    JSONObject jSONObjectA04 = null;
                                    int i6 = 0;
                                    do {
                                        try {
                                            byte bA00 = A00(byteBufferAllocate2);
                                            int i7 = i6 + 1;
                                            if (bA00 == 0) {
                                                break;
                                            }
                                            int iPosition = byteBufferAllocate2.position();
                                            if (bA00 == 1) {
                                                jSONObjectA04 = A04(c20830qb, byteBufferAllocate2, true);
                                                A07(byteBufferAllocate2, jSONObjectA04, false);
                                            } else if (bA00 == 5) {
                                                jSONObjectA04 = A04(c20830qb, byteBufferAllocate2, true);
                                                A07(byteBufferAllocate2, jSONObjectA04, false);
                                                A06(c20830qb, byteBufferAllocate2, jSONObjectA04);
                                            } else if (bA00 == 2) {
                                                jSONObjectA04 = A04(c20830qb, byteBufferAllocate2, false);
                                            } else {
                                                if (bA00 != 3) {
                                                    if (bA00 != 4) {
                                                        if (bA00 != 7) {
                                                            if (bA00 != 6) {
                                                                break;
                                                            }
                                                            A07(byteBufferAllocate2, jSONObjectA04, true);
                                                            A06(c20830qb, byteBufferAllocate2, jSONObjectA04);
                                                        } else {
                                                            A07(byteBufferAllocate2, jSONObjectA04, true);
                                                        }
                                                    } else {
                                                        A07(byteBufferAllocate2, jSONObjectA04, false);
                                                        A06(c20830qb, byteBufferAllocate2, jSONObjectA04);
                                                    }
                                                } else {
                                                    A07(byteBufferAllocate2, jSONObjectA04, false);
                                                }
                                                jSONObjectA04 = null;
                                            }
                                            int iPosition2 = byteBufferAllocate2.position();
                                            if (iPosition2 > iPosition) {
                                                i3 = iPosition2 - iPosition;
                                            } else {
                                                i7 += this.A05 - iPosition;
                                                i3 = iPosition2 - this.A04;
                                            }
                                            i6 = i7 + i3;
                                            if (jSONObjectA04 != null) {
                                                arrayListA0t.add(0, jSONObjectA04);
                                            }
                                            if (byteBufferAllocate2.position() == i4) {
                                                break;
                                            }
                                        } catch (BufferUnderflowException e) {
                                            AbstractC23000uN.A00().C3q("LooperHistoryCollectJsonUnderflow", e, null);
                                            throw A02(e, "Exception reading history buffer:");
                                        } catch (JSONException e2) {
                                            AbstractC23000uN.A00().C3q("LooperHistoryCollectJsonEx", e2, null);
                                            throw A02(e2, "Exception creating JSON looper history:");
                                        } catch (Exception e3) {
                                            AbstractC23000uN.A00().C3q("LooperHistoryCollectJsonOther", e3, null);
                                            throw A02(e3, "Exception getting looper history:");
                                        }
                                    } while (i6 <= this.A05);
                                    long j3 = this.A08;
                                    if (!arrayListA0t.isEmpty()) {
                                        JSONObject jSONObject = (JSONObject) arrayListA0t.get(0);
                                        long j4 = jSONObject.getInt("current-gap_ms");
                                        if (jSONObject.has("duration_ms")) {
                                            j4 += jSONObject.getInt("duration_ms");
                                        }
                                        j3 = this.A08 + j4;
                                        Iterator it = arrayListA0t.iterator();
                                        while (it.hasNext()) {
                                            JSONObject jSONObject2 = (JSONObject) it.next();
                                            long j5 = j4 - jSONObject2.getInt("current-gap_ms");
                                            if (jSONObject2.getBoolean("finished")) {
                                                jSONObject2.put("current-from_ms_ago", j5);
                                            } else {
                                                jSONObject2.put("current-running_ms", j5);
                                                jSONObject2.remove("duration_ms");
                                                jSONObject2.remove("duration_cpu_ms");
                                            }
                                            jSONObject2.remove("current-gap_ms");
                                            jSONObject2.remove("finished");
                                        }
                                    }
                                    jSONObjectA15.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, this.A02 & 255);
                                    jSONObjectA15.put(AsyncBroadcastReceiverObserver.CURRENT_UPTIME_MS, j3);
                                    jSONObjectA15.put("config_duration", this.A05);
                                    jSONObjectA15.put("config_threshold_ms", this.A06);
                                    int i8 = this.A03;
                                    if (i8 > 0) {
                                        jSONObjectA15.put("exec_monitor_threshold_ms", i8);
                                    }
                                    jSONObjectA15.put("app_status_change_unix_time_ms", this.A07);
                                    byte b2 = this.A00;
                                    jSONObjectA15.put("app_status", b2 == 1 ? "fg" : b2 == 2 ? "bg" : XplatRemoteAsset.UNKNOWN);
                                    jSONObjectA15.put("prev_app_status_change_unix_time_ms", this.A09);
                                    byte b3 = this.A01;
                                    jSONObjectA15.put("prev_app_status", b3 == 1 ? "fg" : b3 == 2 ? "bg" : XplatRemoteAsset.UNKNOWN);
                                    jSONObjectA15.put("history", new JSONArray((Collection) arrayListA0t));
                                    c19700oY.A0A(reportFieldString, jSONObjectA15.toString());
                                } catch (FileNotFoundException e4) {
                                    AbstractC23000uN.A00().C3q("LooperHistoryCollectFileNotFound", e4, null);
                                    throw A02(e4, "File not found:");
                                } catch (IOException e5) {
                                    AbstractC23000uN.A00().C3q("LooperHistoryCollectIOEx", e5, null);
                                    throw A02(e5, "Exception accessing file:");
                                } catch (IllegalArgumentException e6) {
                                    AbstractC23000uN.A00().C3q("LooperHistoryCollectIllegalArg", e6, null);
                                    throw A02(e6, "Exception creating header:");
                                } catch (BufferUnderflowException e7) {
                                    AbstractC23000uN.A00().C3q("LooperHistoryCollectBufUnderFlow", e7, null);
                                    throw A02(e7, "Exception reading header:");
                                }
                            }
                        }
                    }

                    {
                        this.A0A = fileA034;
                    }

                    private byte A00(ByteBuffer byteBuffer) {
                        if (byteBuffer.position() >= this.A05) {
                            byteBuffer.position(this.A04);
                        }
                        return byteBuffer.get();
                    }

                    public static C20230pT A02(Exception exc, String str) {
                        return new C20230pT(AbstractC10760Rg.A0Z(str, A03(exc)), exc);
                    }

                    public static String A03(Exception exc) {
                        try {
                            String strA01 = C0EL.A01(exc);
                            if (TextUtils.isEmpty(strA01.trim())) {
                                return "No stack trace";
                            }
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(exc);
                            return AnonymousClass001.A0e(C0EL.A00(strA01, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), sbA0k);
                        } catch (Throwable th) {
                            AbstractC23000uN.A00().C3q("LooperHistoryCollectStackTrace", th, null);
                            return AbstractC10760Rg.A0Z(exc.getMessage(), ": truncated trace");
                        }
                    }

                    private JSONObject A04(C20830qb c20830qb, ByteBuffer byteBuffer, boolean z) throws JSONException {
                        String str;
                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                        int iA01 = A01(byteBuffer);
                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                        jSONObjectA152.put("msg_target", c20830qb.A01(A05(byteBuffer)));
                        String strA01 = c20830qb.A01(A05(byteBuffer));
                        if (strA01 != null) {
                            jSONObjectA152.put("msg_callback", strA01);
                        }
                        jSONObjectA152.put("msg_what", A01(byteBuffer));
                        String strA012 = c20830qb.A01(A05(byteBuffer));
                        if (strA012 != null) {
                            jSONObjectA152.put("msg_obj", strA012);
                        }
                        short sA05 = A05(byteBuffer);
                        if (sA05 > 0) {
                            jSONObjectA152.put("wait_time_ms", (int) sA05);
                        }
                        jSONObjectA15.put("msg", jSONObjectA152);
                        jSONObjectA15.put("current-gap_ms", iA01);
                        long jA00 = 0;
                        int i3 = 56;
                        int i4 = 0;
                        do {
                            jA00 += (A00(byteBuffer) & 255) << i3;
                            i3 -= 8;
                            i4++;
                        } while (i4 < 8);
                        jSONObjectA15.put("unix_start_time_ms", jA00);
                        jSONObjectA15.put("finished", z);
                        byte bA00 = A00(byteBuffer);
                        if (bA00 != 1) {
                            str = bA00 == 2 ? "bg" : "fg";
                            return jSONObjectA15;
                        }
                        jSONObjectA15.put("app_starting_status", str);
                        return jSONObjectA15;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
                    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    private void A07(ByteBuffer byteBuffer, JSONObject jSONObject, boolean z) throws JSONException {
                        String str;
                        String str2;
                        int iA01 = A01(byteBuffer);
                        int iA012 = A01(byteBuffer);
                        if (jSONObject == null) {
                            return;
                        }
                        jSONObject.put("duration_ms", iA01);
                        jSONObject.put("duration_cpu_ms", iA012);
                        byte bA00 = A00(byteBuffer);
                        if (bA00 != 1) {
                            if (bA00 == 2) {
                                str = z ? "app_in_progress_status" : "app_finishing_status";
                                str2 = "bg";
                            }
                            if (z) {
                                jSONObject.put("finished", true);
                                return;
                            }
                            return;
                        }
                        str = z ? "app_in_progress_status" : "app_finishing_status";
                        str2 = "fg";
                        jSONObject.put(str, str2);
                        if (z) {
                        }
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }
                };
            default:
                return null;
        }
    }

    public C269117a(Object obj, int i) {
        this.f40$t = i;
        this.A00 = obj;
    }
}

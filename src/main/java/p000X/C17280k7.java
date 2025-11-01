package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.facebook.common.dextricks.DexLibLoader;
import com.facebook.common.jit.jitoptions.FbJitOptions;
import com.facebook.xzdecoder.XzInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import redex.C$StoreFenceHelper;

/* renamed from: X.0k7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17280k7 {
    /* JADX WARN: Removed duplicated region for block: B:173:0x026f A[Catch: all -> 0x047c, TRY_LEAVE, TryCatch #11 {, blocks: (B:165:0x0246, B:167:0x024a, B:169:0x025d, B:171:0x026b, B:174:0x0275, B:175:0x027a, B:176:0x0287, B:178:0x028b, B:180:0x0297, B:181:0x02a0, B:183:0x02a6, B:190:0x02c0, B:218:0x030c, B:228:0x0330, B:236:0x0340, B:237:0x0343, B:242:0x0355, B:221:0x0316, B:239:0x0345, B:196:0x02cb, B:198:0x02cf, B:200:0x02d9, B:201:0x02df, B:205:0x02eb, B:206:0x02ee, B:208:0x02f2, B:210:0x02f8, B:214:0x0304, B:215:0x0307, B:184:0x02ab, B:186:0x02b1, B:187:0x02bb, B:194:0x02c7, B:241:0x034c, B:173:0x026f, B:243:0x0359), top: B:356:0x0246, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02cf A[Catch: IOException -> 0x0344, IOException -> 0x034b, all -> 0x047c, TryCatch #2 {IOException -> 0x034b, blocks: (B:174:0x0275, B:175:0x027a, B:176:0x0287, B:178:0x028b, B:180:0x0297, B:181:0x02a0, B:183:0x02a6, B:190:0x02c0, B:218:0x030c, B:228:0x0330, B:236:0x0340, B:237:0x0343, B:221:0x0316, B:239:0x0345, B:196:0x02cb, B:198:0x02cf, B:200:0x02d9, B:201:0x02df, B:205:0x02eb, B:206:0x02ee, B:208:0x02f2, B:210:0x02f8, B:214:0x0304, B:215:0x0307, B:184:0x02ab, B:186:0x02b1, B:187:0x02bb, B:194:0x02c7), top: B:340:0x0275, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0329 A[Catch: all -> 0x0335, LOOP:1: B:224:0x0323->B:226:0x0329, LOOP_END, TRY_LEAVE, TryCatch #6 {all -> 0x0335, blocks: (B:223:0x0321, B:224:0x0323, B:226:0x0329), top: B:347:0x0321, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x032d A[EDGE_INSN: B:363:0x032d->B:227:0x032d BREAK  A[LOOP:1: B:224:0x0323->B:226:0x0329], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static FbJitOptions A00(Context context, C056002b c056002b) {
        File fileStreamPath;
        String absolutePath;
        boolean zCreateNewFile;
        int i;
        String str;
        String strA0k;
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        int i2;
        C17290k9 c17290k9;
        FbJitOptions fbJitOptionsA01 = null;
        if (c056002b.A1f) {
            fbJitOptionsA01 = A01(null, c056002b);
            fbJitOptionsA01.setApplyMprotectFix(true);
        }
        if (c056002b.A1K) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyArenaAllocRetryFix(true);
        }
        if (c056002b.A1L) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyArenaMallocFallback(true);
        }
        if (c056002b.A1M) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyArenaRetryFastHook(true);
        }
        if (c056002b.A1W) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyMprotectJitCreationOverride(true);
        }
        if (c056002b.A1X) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyPerformMoveBugFix(true);
        }
        if (c056002b.A1V) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyMobileConfigInlining(true);
        }
        if (c056002b.A1O) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyCustomJitPriorities(true);
        }
        if (c056002b.A1Y) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyUseRemapMprotectPtSafeTL(true);
        }
        if (c056002b.A1k) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyOverrideJitCompilerCompileMethod(true);
            fbJitOptionsA01.setApplyAlwaysVerifyOnJitCompile(c056002b.A1J);
            fbJitOptionsA01.setApplyFailOnSoftVerificationFailure(c056002b.A1e);
            fbJitOptionsA01.setApplyAllowMultipleVerifications(c056002b.A1H);
        }
        if (c056002b.A1i) {
            AnonymousClass066.A00(fbJitOptionsA01);
            fbJitOptionsA01.setApplyLogGenInvokeNoInlineBug(true);
        }
        if (c056002b.A1d) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyEnableThreadPoolPriority(true);
            fbJitOptionsA01.setApplyThreadPoolPriority(c056002b.A0P);
        }
        if (c056002b.A0Q > 1) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyThreadPoolThreadCount(c056002b.A0Q);
        }
        if (c056002b.A14) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyDoNotStartProfilerWithJit(true);
        }
        if (c056002b.A0r) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyProfileSaverProfilingThreadHooks(true);
        }
        if (c056002b.A1U) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyMmapRaceFix(true);
        }
        if (c056002b.A1P) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyCustomQCCompilerFix(true);
        }
        if (c056002b.A1S) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyGenInvokeNoLineFix(true);
        }
        if (c056002b.A1R) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyGcJitFix(true);
        }
        if (c056002b.A1Q) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyFlushInstructionCacheFix(true);
        }
        if (c056002b.A1T) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyMirMethodLoweringInfoResolveFix(true);
        }
        if (c056002b.A1N) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyCallIntoJavaFromJitThreadFix(true);
        }
        if (c056002b.A27) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyOverrideProfilerThread(true);
        }
        if (c056002b.A11) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyDisableProfilerThreadTimeoutCheck(true);
        }
        if (c056002b.A0e > 0) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyProfilerThreadTimeoutSeconds(c056002b.A0e);
        }
        if (c056002b.A0p) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyBarrierFix(true);
        }
        if (c056002b.A0t) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyThreadListRaceFix(true);
        }
        if (c056002b.A0q) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            fbJitOptionsA01.setApplyNotifyJitActivityFix(true);
        }
        if (c056002b.A0y || c056002b.A2R) {
            fbJitOptionsA01 = A01(fbJitOptionsA01, c056002b);
            if (c056002b.A0v) {
                fbJitOptionsA01.setCodeCacheInitialCapacity(c056002b.A0E);
            }
            if (c056002b.A0w) {
                fbJitOptionsA01.setCodeCacheMaxCapacity(c056002b.A0F);
            }
            if (c056002b.A0x) {
                fbJitOptionsA01.setCompileThreshold(c056002b.A0G);
            }
            if (c056002b.A2Z) {
                fbJitOptionsA01.setWarmupThreshold(c056002b.A0n);
            }
            if (c056002b.A26) {
                fbJitOptionsA01.setOsrThreshold(c056002b.A0X);
            }
            if (c056002b.A2D) {
                fbJitOptionsA01.setPriorityThreadWeight(c056002b.A0b);
            }
            if (c056002b.A1G) {
                fbJitOptionsA01.setInvokeTransitionWeight(c056002b.A0O);
            }
            if (c056002b.A0u) {
                fbJitOptionsA01.setCodeCacheCapacity(c056002b.A0D);
            }
            if (c056002b.A2U) {
                fbJitOptionsA01.setSaveProfilingInfo(c056002b.A2T);
            }
            if (c056002b.A17) {
                fbJitOptionsA01.setDumpInfoOnShutdown(c056002b.A16);
            }
            if (c056002b.A1m) {
                fbJitOptionsA01.setMaxCodeCacheInitialCapacity((int) Math.round(c056002b.A05 * 1048576.0d));
            }
            fbJitOptionsA01.setProfilerOptionEnabled(c056002b.A2H);
            if (c056002b.A2H) {
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if ((applicationInfo.flags & 4) != 0) {
                    arrayListA0t.add(applicationInfo.sourceDir);
                }
                String[] strArr = applicationInfo.splitSourceDirs;
                if (strArr != null) {
                    Collections.addAll(arrayListA0t, strArr);
                }
                String[] strArrA1b = AnonymousClass001.A1b(arrayListA0t);
                if (strArrA1b != null) {
                    fbJitOptionsA01.setCodePath(strArrA1b);
                }
                String str2 = applicationInfo.dataDir;
                if (str2 != null) {
                    fbJitOptionsA01.setAppDir(str2);
                }
            }
            if (c056002b.A2N) {
                fbJitOptionsA01.setMinSavePeriodMs(c056002b.A0k);
            }
            if (c056002b.A2Q) {
                fbJitOptionsA01.setSaveResolvedClassesDelayMs(c056002b.A0l);
            }
            if (c056002b.A2L) {
                fbJitOptionsA01.setMinMethodsToSave(c056002b.A0i);
            }
            if (c056002b.A2K) {
                fbJitOptionsA01.setMinClassesToSave(c056002b.A0h);
            }
            if (c056002b.A2M) {
                fbJitOptionsA01.setMinNotificationBeforeWake(c056002b.A0j);
            }
            if (c056002b.A2J) {
                fbJitOptionsA01.setMaxNotificationBeforeWake(c056002b.A0g);
            }
            if (c056002b.A2P) {
                fbJitOptionsA01.setProfileBootClassPath(c056002b.A2O);
            }
            if (c056002b.A2G) {
                C0JJ c0jjA00 = C0JJ.A00(context);
                if (!c0jjA00.A04) {
                    synchronized (c0jjA00.A03) {
                        if (!c0jjA00.A04) {
                            String strA01 = C0JJ.A01(c0jjA00);
                            Context context2 = c0jjA00.A02;
                            File fileStreamPath2 = context2.getFileStreamPath(strA01);
                            boolean z = false;
                            if (!fileStreamPath2.exists()) {
                                C056002b c056002bA00 = C056002b.A00(context2);
                                if (!(!C056002b.A00(context2).A15) || c056002bA00.A2Y) {
                                    try {
                                        fileStreamPath2.getAbsolutePath();
                                        String[] strArr2 = C0JJ.A06;
                                        try {
                                            ZipFile zipFile = new ZipFile(context2.getApplicationInfo().sourceDir);
                                            int i3 = 0;
                                            do {
                                                String str3 = strArr2[i3];
                                                if (str3 == null) {
                                                    i3++;
                                                } else {
                                                    ZipEntry entry = zipFile.getEntry(AbstractC10760Rg.A0Z(str3, ".xz"));
                                                    if (entry != null) {
                                                        c17290k9 = new C17290k9();
                                                        c17290k9.A00 = entry;
                                                        c17290k9.A01 = true;
                                                    } else {
                                                        ZipEntry entry2 = zipFile.getEntry(str3);
                                                        if (entry2 != null) {
                                                            c17290k9 = new C17290k9();
                                                            c17290k9.A00 = entry2;
                                                            c17290k9.A01 = false;
                                                        }
                                                        i3++;
                                                    }
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    ZipEntry zipEntry = c17290k9.A00;
                                                    if (zipEntry != null) {
                                                        inputStreamOpen = zipFile.getInputStream(zipEntry);
                                                        try {
                                                            boolean z2 = c17290k9.A01;
                                                            if (inputStreamOpen != null) {
                                                                if (z2) {
                                                                    inputStreamOpen = new XzInputStream(inputStreamOpen);
                                                                }
                                                                try {
                                                                    fileOutputStream = new FileOutputStream(fileStreamPath2);
                                                                    try {
                                                                        bArr = new byte[512];
                                                                        while (true) {
                                                                            i2 = inputStreamOpen.read(bArr);
                                                                            if (i2 <= 0) {
                                                                                break;
                                                                            }
                                                                            fileOutputStream.write(bArr, 0, i2);
                                                                        }
                                                                        fileOutputStream.close();
                                                                        z = true;
                                                                    } finally {
                                                                    }
                                                                } finally {
                                                                    try {
                                                                        inputStreamOpen.close();
                                                                    } catch (IOException unused) {
                                                                    }
                                                                }
                                                            }
                                                        } catch (IOException e) {
                                                            e = e;
                                                            if (inputStreamOpen != null) {
                                                                try {
                                                                    inputStreamOpen.close();
                                                                } catch (IOException unused2) {
                                                                }
                                                            }
                                                            Log.w("PGOProfileUtilextractProfileStreamFromApk failure", e);
                                                            c0jjA00.A00 = z;
                                                            c0jjA00.A04 = true;
                                                            if (c0jjA00.A00) {
                                                            }
                                                            return fbJitOptionsA01;
                                                        }
                                                    } else {
                                                        i = 0;
                                                        do {
                                                            str = strArr2[i];
                                                            if (str != null) {
                                                                String str4 = File.separator;
                                                                String strA0k2 = AbstractC10760Rg.A0k(DexLibLoader.ApkResProvider.SECONDARY_PROGRAM_DEX_JARS, str4, str);
                                                                if (strA0k2 != null) {
                                                                    try {
                                                                        inputStreamOpen = context2.getAssets().open(AbstractC10760Rg.A0Z(strA0k2, ".xz"));
                                                                    } catch (IOException e2) {
                                                                        e2.getMessage();
                                                                    }
                                                                    if (inputStreamOpen != null) {
                                                                        inputStreamOpen = new XzInputStream(inputStreamOpen);
                                                                        fileOutputStream = new FileOutputStream(fileStreamPath2);
                                                                        bArr = new byte[512];
                                                                        while (true) {
                                                                            i2 = inputStreamOpen.read(bArr);
                                                                            if (i2 <= 0) {
                                                                            }
                                                                            fileOutputStream.write(bArr, 0, i2);
                                                                        }
                                                                        fileOutputStream.close();
                                                                        z = true;
                                                                    }
                                                                }
                                                                String str5 = strArr2[i];
                                                                if (str5 != null && (strA0k = AbstractC10760Rg.A0k(DexLibLoader.ApkResProvider.SECONDARY_PROGRAM_DEX_JARS, str4, str5)) != null) {
                                                                    try {
                                                                        inputStreamOpen = context2.getAssets().open(strA0k);
                                                                        if (inputStreamOpen != null) {
                                                                            fileOutputStream = new FileOutputStream(fileStreamPath2);
                                                                            bArr = new byte[512];
                                                                            while (true) {
                                                                                i2 = inputStreamOpen.read(bArr);
                                                                                if (i2 <= 0) {
                                                                                }
                                                                                fileOutputStream.write(bArr, 0, i2);
                                                                            }
                                                                            fileOutputStream.close();
                                                                            z = true;
                                                                        }
                                                                    } catch (IOException e3) {
                                                                        e3.getMessage();
                                                                    }
                                                                }
                                                            }
                                                            i++;
                                                        } while (i < 3);
                                                    }
                                                }
                                            } while (i3 < 3);
                                            Arrays.toString(strArr2);
                                            i = 0;
                                            do {
                                                str = strArr2[i];
                                                if (str != null) {
                                                }
                                                i++;
                                            } while (i < 3);
                                        } catch (IOException e4) {
                                            e = e4;
                                        }
                                    } catch (IOException e5) {
                                        Log.w("PGOProfileUtil", AbstractC10760Rg.A1C("Cannot read profile from apk. Error: ", e5), e5);
                                    }
                                } else {
                                    fileStreamPath2.getAbsolutePath();
                                    z = true;
                                }
                                c0jjA00.A00 = z;
                                c0jjA00.A04 = true;
                            }
                        }
                    }
                }
                if (c0jjA00.A00) {
                    synchronized (c0jjA00.A03) {
                        if (!c0jjA00.A04 || !c0jjA00.A00) {
                            File fileStreamPath3 = c0jjA00.A02.getFileStreamPath(C0JJ.A01(c0jjA00));
                            if (fileStreamPath3.exists()) {
                                zCreateNewFile = true;
                            } else {
                                try {
                                    zCreateNewFile = fileStreamPath3.createNewFile();
                                    fileStreamPath3.getAbsolutePath();
                                } catch (IOException e6) {
                                    Log.w("PGOProfileUtil", String.format("Failed creating new profile file at path %s", fileStreamPath3.getAbsolutePath()), e6);
                                    zCreateNewFile = false;
                                }
                            }
                            c0jjA00.A00 = zCreateNewFile;
                            c0jjA00.A04 = true;
                            if (!zCreateNewFile) {
                                C18960nH.A03(C17280k7.class, "Could not create new profile file path");
                            }
                        }
                    }
                    fileStreamPath = c0jjA00.A02.getFileStreamPath(C0JJ.A01(c0jjA00));
                    if (fileStreamPath == null && (absolutePath = fileStreamPath.getAbsolutePath()) != null) {
                        fbJitOptionsA01.setProfilePath(absolutePath);
                    }
                } else {
                    fileStreamPath = c0jjA00.A02.getFileStreamPath(C0JJ.A01(c0jjA00));
                    if (fileStreamPath == null) {
                        C18960nH.A03(C17280k7.class, "Could not create new profile file path");
                    }
                }
            }
            double d = c056002b.A01;
            if (A02(d)) {
                fbJitOptionsA01.setCodeCacheInitialCapacityRatio(d);
            }
            double d2 = c056002b.A02;
            if (A02(d2)) {
                fbJitOptionsA01.setCodeCacheMaxCapacityRatio(d2);
            }
            double d3 = c056002b.A03;
            if (A02(d3)) {
                fbJitOptionsA01.setCompileThresholdRatio(d3);
            }
            double d4 = c056002b.A09;
            if (A02(d4)) {
                fbJitOptionsA01.setWarmupThresholdRatio(d4);
            }
            double d5 = c056002b.A07;
            if (A02(d5)) {
                fbJitOptionsA01.setOsrThresholdRatio(d5);
            }
            double d6 = c056002b.A08;
            if (A02(d6)) {
                fbJitOptionsA01.setPriorityThreadWeightRatio(d6);
            }
            double d7 = c056002b.A04;
            if (A02(d7)) {
                fbJitOptionsA01.setInvokeTransitionWeightRatio(d7);
            }
            double d8 = c056002b.A00;
            if (A02(d8)) {
                fbJitOptionsA01.setCodeCacheCapacityRatio(d8);
            }
            if (c056002b.A1t) {
                fbJitOptionsA01.setOldProfilerPeriodSec(c056002b.A0S);
            }
            if (c056002b.A1r) {
                fbJitOptionsA01.setOldProfilerDurationSec(c056002b.A0R);
            }
            if (c056002b.A1s) {
                fbJitOptionsA01.setOldProfilerIntervalUS(c056002b.A0o);
            }
            if (c056002b.A1q) {
                fbJitOptionsA01.setOldProfilerBackoffCoefficient(c056002b.A0A);
            }
            if (c056002b.A1x) {
                fbJitOptionsA01.setOldProfilerTopKThreshold(c056002b.A0C);
            }
            if (c056002b.A1w) {
                fbJitOptionsA01.setOldProfilerTopKChangeThreshold(c056002b.A0B);
            }
            if (c056002b.A1v) {
                fbJitOptionsA01.setOldProfilerStartImmediately(c056002b.A1u);
            }
            if (c056002b.A29) {
                fbJitOptionsA01.setMinNewMethodsForCompilation(c056002b.A0Z);
            }
            if (c056002b.A28) {
                fbJitOptionsA01.setMinNewClassesForCompilation(c056002b.A0Y);
            }
            if (c056002b.A2E) {
                fbJitOptionsA01.setProfileSaverProfilingThreadIoPrioClass(c056002b.A0c);
            }
            if (c056002b.A2F) {
                fbJitOptionsA01.setProfileSaverProfilingThreadIoPrioPriority(c056002b.A0d);
                return fbJitOptionsA01;
            }
        }
        return fbJitOptionsA01;
    }

    public static FbJitOptions A01(FbJitOptions fbJitOptions, C056002b c056002b) {
        if (fbJitOptions != null) {
            return fbJitOptions;
        }
        FbJitOptions fbJitOptionsCreateFbJitOptions = FbJitOptions.createFbJitOptions();
        AnonymousClass066.A00(fbJitOptionsCreateFbJitOptions);
        fbJitOptionsCreateFbJitOptions.setUseJit(c056002b.A18);
        return fbJitOptionsCreateFbJitOptions;
    }

    public static boolean A02(double d) {
        return d > 0.05000000074505806d;
    }
}

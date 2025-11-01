package com.facebook.messenger.app;

import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageManager;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.breakpad.BreakpadManager;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.dextricks.ClassFailureStapler;
import com.facebook.common.dextricks.ClassLoaderConfigurationHelper;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.common.dextricks.DexErrorRecoveryInfo;
import com.facebook.common.dextricks.DexLibLoader;
import com.facebook.common.dextricks.DexOptimization;
import com.facebook.common.dextricks.Experiments;
import com.facebook.common.dextricks.MultiDexClassLoaderLight;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.dextricks.ReflectionClassLoader;
import com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger;
import com.facebook.common.dextricks.jit.ScopedJitSuspend;
import com.facebook.common.dextricks.verifier.Verifier;
import com.facebook.common.distractconfig.DistractConfig$NativeImpl;
import com.facebook.common.jit.JitUtilsNative;
import com.facebook.common.jit.common.MethodInfo;
import com.facebook.common.jit.jitoptions.FbJitOptions;
import com.facebook.common.terminate_handler.TerminateHandlerManager;
import com.facebook.endtoend.EndToEnd;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import com.facebook.errorreporting.lacrima.common.mappedfile.mlocked.MLockedFile;
import com.facebook.messenger.app.MessengerApplication;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.nobreak.CrashLoop$LastState;
import com.facebook.orca.R;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.profilo.logger.api.ProfiloLogger;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.sosource.bsod.BSODActivity;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xplat.fbglog.FbGlog;
import com.mapbox.mapboxsdk.BuildConfig;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import com.meta.common.appcontext.AppContext;
import dalvik.system.DelegateLastClassLoader;
import dalvik.system.DexFile;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.ZipFile;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractApplicationC14060cw;
import p000X.AbstractC08670Gk;
import p000X.AbstractC10760Rg;
import p000X.AbstractC10770Rh;
import p000X.AbstractC13400bm;
import p000X.AbstractC14380dV;
import p000X.AbstractC14480df;
import p000X.AbstractC16140gY;
import p000X.AbstractC16160ga;
import p000X.AbstractC16220gg;
import p000X.AbstractC17070ja;
import p000X.AbstractC18730mj;
import p000X.AbstractC19000nL;
import p000X.AbstractC19310nr;
import p000X.AbstractC20300pb;
import p000X.AbstractC23020uP;
import p000X.AbstractC24630yI;
import p000X.AbstractC24920yr;
import p000X.AbstractC25100zr;
import p000X.AnonymousClass001;
import p000X.C07A;
import p000X.C07B;
import p000X.C07U;
import p000X.C09430Kq;
import p000X.C0GM;
import p000X.C0RJ;
import p000X.C0RU;
import p000X.C0Z1;
import p000X.C0Z3;
import p000X.C0w6;
import p000X.C0y1;
import p000X.C0y3;
import p000X.C0zv;
import p000X.C10R;
import p000X.C14090cz;
import p000X.C14280dL;
import p000X.C14310dO;
import p000X.C14460dd;
import p000X.C14470de;
import p000X.C15980gI;
import p000X.C16090gT;
import p000X.C16130gX;
import p000X.C16320gt;
import p000X.C16390h0;
import p000X.C16940jN;
import p000X.C17000jT;
import p000X.C17890lF;
import p000X.C17E;
import p000X.C18960nH;
import p000X.C23720vn;
import p000X.C24550y8;
import p000X.C24620yF;
import p000X.C24750yX;
import p000X.InterfaceC14120d2;
import p000X.InterfaceC14130d3;
import p000X.InterfaceC16080gS;
import p000X.InterfaceC24200xI;
import p000X.RejectedExecutionHandlerC16040gO;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public class MessengerApplication extends AbstractApplicationC14060cw implements InterfaceC14130d3, InterfaceC14120d2, C0Z1, InterfaceC24200xI {
    public static boolean A06;
    public static final C14090cz A07 = new C14090cz();
    public Intent A00;
    public MessengerSharedLibrariesErrorDelegate A01;
    public String A02;
    public final ConditionVariable A03;
    public final C14470de A04;
    public volatile C09430Kq A05;

    public static final void A0Q(Application application) {
        C18960nH.A00(5);
        AbstractC19000nL.A00 = C16320gt.A01(application).A5d;
    }

    /* JADX WARN: Removed duplicated region for block: B:330:0x03b5 A[Catch: all -> 0x03c8, TryCatch #1 {all -> 0x03c8, blocks: (B:237:0x01a3, B:239:0x01a9, B:240:0x01ae, B:241:0x01b2, B:242:0x01b3, B:244:0x01c8, B:248:0x01d6, B:249:0x01d8, B:250:0x01db, B:259:0x01fb, B:261:0x0201, B:262:0x0207, B:264:0x0218, B:268:0x0226, B:269:0x0228, B:270:0x022b, B:279:0x024a, B:281:0x024e, B:285:0x028f, B:287:0x0293, B:294:0x02c7, B:296:0x02cb, B:297:0x02f2, B:299:0x0312, B:300:0x0320, B:301:0x032f, B:303:0x0335, B:304:0x0348, B:305:0x034c, B:307:0x0352, B:308:0x035f, B:314:0x036f, B:310:0x0364, B:311:0x0368, B:315:0x0372, B:317:0x0378, B:318:0x037a, B:320:0x0380, B:321:0x0382, B:323:0x0386, B:330:0x03b5, B:331:0x03bf, B:313:0x036a, B:273:0x023a, B:276:0x0242, B:253:0x01eb, B:256:0x01f3), top: B:352:0x01a3, outer: #4, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x03bf A[Catch: all -> 0x03c8, TRY_LEAVE, TryCatch #1 {all -> 0x03c8, blocks: (B:237:0x01a3, B:239:0x01a9, B:240:0x01ae, B:241:0x01b2, B:242:0x01b3, B:244:0x01c8, B:248:0x01d6, B:249:0x01d8, B:250:0x01db, B:259:0x01fb, B:261:0x0201, B:262:0x0207, B:264:0x0218, B:268:0x0226, B:269:0x0228, B:270:0x022b, B:279:0x024a, B:281:0x024e, B:285:0x028f, B:287:0x0293, B:294:0x02c7, B:296:0x02cb, B:297:0x02f2, B:299:0x0312, B:300:0x0320, B:301:0x032f, B:303:0x0335, B:304:0x0348, B:305:0x034c, B:307:0x0352, B:308:0x035f, B:314:0x036f, B:310:0x0364, B:311:0x0368, B:315:0x0372, B:317:0x0378, B:318:0x037a, B:320:0x0380, B:321:0x0382, B:323:0x0386, B:330:0x03b5, B:331:0x03bf, B:313:0x036a, B:273:0x023a, B:276:0x0242, B:253:0x01eb, B:256:0x01f3), top: B:352:0x01a3, outer: #4, inners: #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0R(final AbstractApplicationC14060cw abstractApplicationC14060cw) throws IOException {
        int i;
        int i2;
        PackageManager packageManager;
        ComponentName componentName;
        if (C17890lF.A02()) {
            return;
        }
        String strA04 = C17890lF.A00().A04();
        C14310dO c14310dO = C14310dO.A04;
        if (c14310dO.A01 != null) {
            throw AnonymousClass001.A0P("checkIfStartupWasInTheBackground has already been called!");
        }
        c14310dO.A01 = Boolean.valueOf(C14310dO.A00(c14310dO));
        int i3 = (strA04 == null || strA04.equals("")) ? 2 : 0;
        int iA00 = C0w6.A00(abstractApplicationC14060cw, "instacrash_threshold", 2);
        int iA002 = C0w6.A00(abstractApplicationC14060cw, "instacrash_interval", 45000);
        try {
            C0y3.A07 = AnonymousClass001.A1N(abstractApplicationC14060cw.getApplicationInfo().flags & 2);
            C0y3.A0F = new C0y3();
            C0y3 c0y3 = C0y3.A0F;
            if (c0y3 == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            C17000jT.A03(c0y3, -100000);
            C0y3.A0B = i3;
            if (iA00 > 0) {
                C0y3.A00 = iA00;
            }
            if (iA002 > 0) {
                C0y3.A04 = iA002;
            }
            if (C0y3.A07) {
                Locale locale = Locale.US;
                C24750yX.A0C(String.format(locale, "initializing CMIYC, flags = 0x%08x", Arrays.copyOf(new Object[]{Integer.valueOf(C0y3.A0B)}, 1)));
                C24750yX.A0C(String.format(locale, "instacrash config l1 %d l2 %d l3 %d interval %d", Arrays.copyOf(new Object[]{Integer.valueOf(C0y3.A00), Integer.valueOf(C0y3.A06()), Integer.valueOf(C0y3.A08()), Integer.valueOf(C0y3.A04)}, 4)));
            }
            if (EndToEnd.A04()) {
                C0y3.A01 = 3;
                C0y3.A02 = 5;
                C0y3.A03 = 7;
            }
            File file = new File(abstractApplicationC14060cw.getApplicationInfo().dataDir, "crash_log");
            try {
                file.createNewFile();
                file.setReadable(true);
                file.setWritable(true);
            } catch (IOException unused) {
            }
            String str = abstractApplicationC14060cw.getApplicationInfo().sourceDir;
            C0y3.A0C = System.currentTimeMillis();
            long jLastModified = AnonymousClass001.A0G(str).lastModified();
            long j = C0y3.A0C - jLastModified;
            if (file.exists() && file.lastModified() < jLastModified) {
                C24550y8.A02.A01(abstractApplicationC14060cw, false);
                if (!file.delete()) {
                    Log.e("CatchMeIfYouCan", AnonymousClass001.A0Z(file, "unable to delete stale crash log file: ", AnonymousClass001.A0k()));
                }
            }
            File file2 = new File(abstractApplicationC14060cw.getApplicationInfo().dataDir, "insta_crash_log");
            try {
                file2.createNewFile();
                file2.setReadable(true);
                file2.setWritable(true);
            } catch (IOException unused2) {
            }
            if (file2.exists() && file2.lastModified() < jLastModified) {
                C24550y8.A02.A01(abstractApplicationC14060cw, true);
                if (!file2.delete()) {
                    Log.e("CatchMeIfYouCan", AnonymousClass001.A0Z(file2, "could not delete insta crash log file: ", AnonymousClass001.A0k()));
                }
            }
            int iA0A = C0y3.A0A();
            C0y3.A0D = new C16940jN(abstractApplicationC14060cw, file, iA0A);
            C0y3.A0E = new C16940jN(abstractApplicationC14060cw, file2, iA0A);
            if ((i3 & 2) != 0) {
                Executors.newScheduledThreadPool(1).schedule(new Runnable() { // from class: X.0y0
                    public static final String __redex_internal_original_name = "CatchMeIfYouCan$Companion$init$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0y1.A00();
                        Context context = abstractApplicationC14060cw;
                        C16940jN c16940jN = C0y3.A0E;
                        if (c16940jN == null) {
                            C24750yX.A0O("instaCrashLog");
                            throw C0RU.createAndThrow();
                        }
                        MappedByteBuffer mappedByteBuffer = c16940jN.A03;
                        int i4 = c16940jN.A01;
                        for (int i5 = 0; i5 < i4; i5++) {
                            mappedByteBuffer.putLong(i5 * 8, 0L);
                        }
                        C24550y8.A02.A01(context, true);
                    }
                }, C0y3.A04, TimeUnit.MILLISECONDS);
                C23720vn c23720vn = new C23720vn(new File(abstractApplicationC14060cw.getApplicationInfo().dataDir, "crash_lock"));
                try {
                    C16940jN c16940jN = C0y3.A0D;
                    if (c16940jN == null) {
                        C24750yX.A0O("crashLog");
                    } else {
                        MappedByteBuffer mappedByteBuffer = c16940jN.A03;
                        int i4 = c16940jN.A01;
                        long jNow = c16940jN.A00.now();
                        long j2 = jNow - 14400000;
                        int i5 = 0;
                        for (int i6 = 0; i6 < i4; i6++) {
                            long j3 = mappedByteBuffer.getLong(i6 * 8);
                            if (j3 >= j2 && j3 <= jNow) {
                                i5++;
                            }
                        }
                        C0y3.A05 = i5;
                        int i7 = C0y3.A05;
                        int i8 = 1;
                        if (i7 >= C0y3.A03) {
                            i = 3;
                        } else if (i7 >= C0y3.A02) {
                            i = 2;
                        } else {
                            i = 0;
                            if (i7 >= C0y3.A01) {
                                i = 1;
                            }
                        }
                        C16940jN c16940jN2 = C0y3.A0E;
                        if (c16940jN2 == null) {
                            C24750yX.A0O("instaCrashLog");
                        } else {
                            MappedByteBuffer mappedByteBuffer2 = c16940jN2.A03;
                            int i9 = c16940jN2.A01;
                            long jNow2 = c16940jN2.A00.now();
                            long j4 = jNow2 - 14400000;
                            int i10 = 0;
                            for (int i11 = 0; i11 < i9; i11++) {
                                long j5 = mappedByteBuffer2.getLong(i11 * 8);
                                if (j5 >= j4 && j5 <= jNow2) {
                                    i10++;
                                }
                            }
                            C0y3.A06 = i10;
                            int i12 = C0y3.A06;
                            if (i12 >= C0y3.A08()) {
                                i2 = 3;
                            } else if (i12 >= C0y3.A06()) {
                                i2 = 2;
                            } else {
                                i2 = 0;
                                if (i12 >= C0y3.A00) {
                                    i2 = 1;
                                }
                            }
                            if (C0y3.A07) {
                                C24750yX.A0C(String.format(Locale.US, "found %d crashes / level %d, %d insta crashes / level %d in last %d seconds", Arrays.copyOf(new Object[]{Integer.valueOf(C0y3.A05), Integer.valueOf(i), Integer.valueOf(i12), Integer.valueOf(i2), 14400}, 5)));
                            }
                            if (j < 86400000 && i > 1) {
                                if (C0y3.A07) {
                                    C24750yX.A0C(String.format(Locale.US, "capping remedy level at 1 (wanted %d) because APK is too new (current age %ss: minimum age for aggressive crash mitigation is %ss)", Arrays.copyOf(new Object[]{Integer.valueOf(i), Double.valueOf(j / 1.0E9d), Double.valueOf(0.0864d)}, 3)));
                                }
                                i = 1;
                            }
                            if (j >= 3600000 || i2 <= 1) {
                                i8 = i2;
                            } else if (C0y3.A07) {
                                C24750yX.A0C(String.format(Locale.US, "capping insta crash remedy level at 1 (wanted %d) because APK is too new (current age %ss: minimum age for aggressive crash mitigation is %ss)", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Double.valueOf(j / 1.0E9d), Double.valueOf(0.0036d)}, 3)));
                            }
                            C0y3.A08 = i8;
                            String str2 = abstractApplicationC14060cw.getApplicationInfo().dataDir;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C0y1.A03(abstractApplicationC14060cw, jCurrentTimeMillis, false);
                            C0y1.A03(abstractApplicationC14060cw, jCurrentTimeMillis, true);
                            File file3 = new File(str2, "app_was_disabled");
                            if (file3.exists()) {
                                try {
                                    packageManager = abstractApplicationC14060cw.getPackageManager();
                                    C24750yX.A0C(packageManager);
                                    componentName = new ComponentName(abstractApplicationC14060cw, (Class<?>) CrashLoop$LastState.class);
                                } catch (RuntimeException e) {
                                    Log.e("CatchMeIfYouCan", "unable to reset crash loop", e);
                                }
                                try {
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    AbstractC10770Rh.A00(abstractApplicationC14060cw, packageManager, arrayListA0t);
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    Iterator it = arrayListA0t.iterator();
                                    while (it.hasNext()) {
                                        PackageItemInfo packageItemInfo = (PackageItemInfo) it.next();
                                        arrayListA0t2.add(new ComponentName(packageItemInfo.packageName, packageItemInfo.name));
                                    }
                                    Iterator it2 = arrayListA0t2.iterator();
                                    while (it2.hasNext()) {
                                        ComponentName componentName2 = (ComponentName) it2.next();
                                        componentName2.getClassName();
                                        packageManager.setComponentEnabledSetting(componentName2, 0, 1);
                                    }
                                    packageManager.setComponentEnabledSetting(componentName, 0, 1);
                                    file3.delete();
                                } catch (PackageManager.NameNotFoundException e2) {
                                    throw AnonymousClass001.A0U(e2);
                                }
                            }
                            C24550y8 c24550y8 = C0y3.A0H;
                            int i13 = c24550y8 != null ? c24550y8.A00 : 0;
                            C24550y8 c24550y82 = C0y3.A0G;
                            int i14 = c24550y82 != null ? c24550y82.A00 : 0;
                            if (C0y3.A07) {
                                C24750yX.A0C(String.format("handleRemedyLocked %d -> %d, insta crash %d -> %d", Arrays.copyOf(new Object[]{Integer.valueOf(i13), Integer.valueOf(i), Integer.valueOf(i14), Integer.valueOf(i8)}, 4)));
                            }
                            if (i8 > i14) {
                                C0y1.A02(abstractApplicationC14060cw, i8, i14, jCurrentTimeMillis, true);
                                c23720vn.close();
                            } else if (i > i13) {
                                C0y1.A02(abstractApplicationC14060cw, i, i13, jCurrentTimeMillis, false);
                                c23720vn.close();
                            } else {
                                if (i8 <= 0) {
                                    if (i > 0) {
                                    }
                                }
                                c23720vn.close();
                            }
                        }
                    }
                    throw C0RU.createAndThrow();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(c23720vn, th);
                        throw th2;
                    }
                }
            }
            C16390h0 c16390h0A01 = C16320gt.A01(abstractApplicationC14060cw);
            int i15 = c16390h0A01.A1F;
            AbstractC20300pb.A02 = i15;
            int i16 = c16390h0A01.A1D;
            AbstractC20300pb.A00 = i16;
            if (c16390h0A01.A7n) {
                AbstractC23020uP.A00 = i15;
                AbstractC23020uP.A01 = c16390h0A01.A1H;
                AbstractC23020uP.A03 = c16390h0A01.A7p;
                AbstractC23020uP.A02 = i16;
                AbstractC23020uP.A04 = true;
                final String strA00 = AbstractC19310nr.A00();
                new Thread() { // from class: X.0jK
                    public static final String __redex_internal_original_name = "MessengerErrorReportingAppInit$sendErrorReportingEarlyPing$thread$1";

                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        String strA0h;
                        HttpsURLConnection httpsURLConnection;
                        int i17 = 0;
                        do {
                            try {
                                AbstractApplicationC14060cw abstractApplicationC14060cw2 = abstractApplicationC14060cw;
                                C17380kK c17380kK = new C17380kK(abstractApplicationC14060cw2, new C17410kN(abstractApplicationC14060cw2));
                                C17380kK.A00(c17380kK, c17380kK.A01);
                                HttpsURLConnection httpsURLConnection2 = null;
                                try {
                                    String strA0u = AbstractC10760Rg.A0u("user_id=0&report_type=appstartup&app_id=", "&session_id=", URLEncoder.encode(strA00, "UTF-8"), Long.parseLong("256002347743983"));
                                    if (AbstractC23020uP.A03) {
                                        strA0u = AbstractC10760Rg.A0Z(strA0u, "&debug_ping_ver=10");
                                    }
                                    int i18 = AbstractC23020uP.A00;
                                    if (i18 >= 0) {
                                        strA0u = AbstractC10760Rg.A0h(strA0u, "&extra_data[mode]=", i18);
                                    }
                                    int i19 = AbstractC23020uP.A02;
                                    if (i19 > 0) {
                                        strA0u = AbstractC10760Rg.A0h(strA0u, "&extra_data[uf_mode]=", i19);
                                    }
                                    int i20 = AbstractC23020uP.A01;
                                    if (i20 >= 0) {
                                        strA0u = AbstractC10760Rg.A0h(strA0u, "&extra_data[max_upload_attempt]=", i20);
                                    }
                                    strA0h = AbstractC10760Rg.A0h(strA0u, "&extra_data[build_id]=", BuildConstants.A01());
                                    httpsURLConnection = (HttpsURLConnection) new URL("https://b-www.facebook.com/mobile/extra_data_collector/").openConnection();
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                try {
                                    C24510xx c24510xx = new C24510xx();
                                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                                    sSLContext.init(null, c24510xx.A00, null);
                                    byte[] bArrA0J = AnonymousClass002.A0J(strA0h, httpsURLConnection, sSLContext);
                                    C0F9.A02(httpsURLConnection, -1057989224);
                                    C0FB c0fbA01 = C0F9.A01(httpsURLConnection, 86833290);
                                    try {
                                        c0fbA01.write(bArrA0J);
                                        c0fbA01.close();
                                        boolean z = httpsURLConnection.getResponseCode() == 200;
                                        try {
                                            httpsURLConnection.disconnect();
                                        } catch (Throwable th4) {
                                            th4.printStackTrace();
                                        }
                                        if (z) {
                                            return;
                                        }
                                    } catch (Throwable th5) {
                                        try {
                                            c0fbA01.close();
                                        } catch (Throwable th6) {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th5, th6);
                                        }
                                        throw th5;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    httpsURLConnection2 = httpsURLConnection;
                                    try {
                                        th.printStackTrace();
                                        if (httpsURLConnection2 != null) {
                                            httpsURLConnection2.disconnect();
                                        }
                                        i17++;
                                    } catch (Throwable th8) {
                                        if (httpsURLConnection2 != null) {
                                            try {
                                                httpsURLConnection2.disconnect();
                                            } catch (Throwable th9) {
                                                th9.printStackTrace();
                                            }
                                        }
                                        throw th8;
                                    }
                                }
                                i17++;
                            } catch (Throwable th10) {
                                C18960nH.A0H("lacrima", "sendErrorReportingEarlyPing failed", th10);
                                return;
                            }
                        } while (i17 < 3);
                    }
                }.start();
            }
        } catch (IOException e3) {
            throw AnonymousClass001.A0U(e3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0dd, int] */
    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        int iA00;
        int i;
        C24750yX.A0G(context, 0);
        AbstractC14480df.A01("NonBlockingApp.attachBaseContext");
        try {
            super.attachBaseContext(context);
            AbstractC17070ja.A01(ActivityThread.currentActivityThread());
            synchronized (C14280dL.class) {
                try {
                    Application application = C14280dL.A00;
                    if (application != null && application != this) {
                        throw AnonymousClass001.A0P("ApplicationHolder#set previously called");
                    }
                    C14280dL.A00 = this;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!C24750yX.areEqual(AppContext.A00, this)) {
                AppContext.A00 = this;
                final Application application2 = AppContext.A00;
                AppContext.A01 = new ContextWrapper(application2) { // from class: X.0kj
                    @Override // android.content.ContextWrapper, android.content.Context
                    public Context getApplicationContext() {
                        return this;
                    }
                };
            }
            ConditionVariable conditionVariable = AbstractC24920yr.A00;
            C18960nH.A0O("InitStatus", "Providers blocked (%s)", Integer.valueOf(conditionVariable.hashCode()));
            conditionVariable.close();
            ConditionVariable conditionVariable2 = C0RJ.A00;
            ConditionVariable conditionVariable3 = C0RJ.A00;
            C18960nH.A0F("InitStatus", AbstractC10760Rg.A0R("Services blocked (", ')', conditionVariable2.hashCode()));
            conditionVariable3.close();
            ConditionVariable conditionVariable4 = AbstractC14380dV.A00;
            ConditionVariable conditionVariable5 = AbstractC14380dV.A00;
            C18960nH.A0F("InitStatus", AbstractC10760Rg.A0R("BroadcastReceivers blocked (", ')', conditionVariable4.hashCode()));
            conditionVariable5.close();
            AbstractC25100zr.A00.markerStartWithCancelPolicy(824316542, false, 0, AbstractC18730mj.A00(), TimeUnit.MILLISECONDS);
            C14470de c14470de = this.A04;
            C14460dd c14460ddA00 = c14470de.A00("MessengerApplication.onBaseContextAttached");
            try {
                ?? A00 = AbstractC16160ga.A00();
                int i2 = 1 << A00;
                int iA002 = AbstractC16140gY.A00(this);
                try {
                    switch (iA002) {
                        case 0:
                            iA00 = AbstractApplicationC14060cw.A00();
                            try {
                                AbstractC13400bm.A00(-16, -1814214674);
                            } catch (IllegalArgumentException | SecurityException unused) {
                            }
                            if ((i2 & 63) != 0) {
                                C14460dd c14460ddA002 = c14470de.A00("AppInit_ReliabilityInitCatchMeIfYouCan");
                                A0R(this);
                                c14460ddA002.close();
                            }
                            if ((i2 & 33) != 0) {
                                C14460dd c14460ddA003 = c14470de.A00("AppInit_SetLogLevel");
                                A0Q(this);
                                c14460ddA003.close();
                            }
                            if ((i2 & 45) != 0) {
                                C14460dd c14460ddA004 = c14470de.A00("AppInit_InitBackgroundDetector");
                                C24620yF.A00(this, false, false);
                                c14460ddA004.close();
                            }
                            int i3 = i2 & 1;
                            if (i3 != 0) {
                                C14460dd c14460ddA005 = c14470de.A00("AppInit_InitBackgroundConfig");
                                AbstractC24630yI.A00 = true;
                                c14460ddA005.close();
                            }
                            if ((i2 & 61) != 0) {
                                AbstractApplicationC14060cw.A01(c14470de);
                            }
                            if (i3 != 0) {
                                C14460dd c14460ddA006 = c14470de.A00("AppInit_InitShouldAvoidBundleUnpackDuringSplashScreen");
                                C17890lF.A00();
                                c14460ddA006.close();
                            }
                            i = -2119573517;
                            break;
                        case 1:
                            iA00 = AbstractApplicationC14060cw.A00();
                            try {
                                AbstractC13400bm.A00(-16, 66229653);
                            } catch (IllegalArgumentException | SecurityException unused2) {
                            }
                            if ((i2 & 63) != 0) {
                                C14460dd c14460ddA007 = c14470de.A00("AppInit_ReliabilityInitCatchMeIfYouCan");
                                A0R(this);
                                c14460ddA007.close();
                            }
                            if ((i2 & 33) != 0) {
                                C14460dd c14460ddA008 = c14470de.A00("AppInit_SetLogLevel");
                                A0Q(this);
                                c14460ddA008.close();
                            }
                            if ((i2 & 45) != 0) {
                                C14460dd c14460ddA009 = c14470de.A00("AppInit_InitBackgroundDetector");
                                C24620yF.A00(this, false, false);
                                c14460ddA009.close();
                            }
                            int i4 = i2 & 1;
                            if (i4 != 0) {
                                C14460dd c14460ddA0010 = c14470de.A00("AppInit_InitBackgroundConfig");
                                AbstractC24630yI.A00 = true;
                                c14460ddA0010.close();
                            }
                            if ((i2 & 61) != 0) {
                                AbstractApplicationC14060cw.A01(c14470de);
                            }
                            if (i4 != 0) {
                                C14460dd c14460ddA0011 = c14470de.A00("AppInit_InitShouldAvoidBundleUnpackDuringSplashScreen");
                                C17890lF.A00();
                                c14460ddA0011.close();
                            }
                            i = 1391483821;
                            break;
                        case 2:
                            iA00 = AbstractApplicationC14060cw.A00();
                            try {
                                AbstractC13400bm.A00(-16, 823866918);
                            } catch (IllegalArgumentException | SecurityException unused3) {
                            }
                            if ((i2 & 63) != 0) {
                                C14460dd c14460ddA0012 = c14470de.A00("AppInit_ReliabilityInitCatchMeIfYouCan");
                                A0R(this);
                                c14460ddA0012.close();
                            }
                            if ((i2 & 33) != 0) {
                                C14460dd c14460ddA0013 = c14470de.A00("AppInit_SetLogLevel");
                                A0Q(this);
                                c14460ddA0013.close();
                            }
                            if ((i2 & 45) != 0) {
                                C14460dd c14460ddA0014 = c14470de.A00("AppInit_InitBackgroundDetector");
                                C24620yF.A00(this, false, false);
                                c14460ddA0014.close();
                            }
                            int i5 = i2 & 1;
                            if (i5 != 0) {
                                C14460dd c14460ddA0015 = c14470de.A00("AppInit_InitBackgroundConfig");
                                AbstractC24630yI.A00 = true;
                                c14460ddA0015.close();
                            }
                            if ((i2 & 61) != 0) {
                                AbstractApplicationC14060cw.A01(c14470de);
                            }
                            if (i5 != 0) {
                                C14460dd c14460ddA0016 = c14470de.A00("AppInit_InitShouldAvoidBundleUnpackDuringSplashScreen");
                                C17890lF.A00();
                                c14460ddA0016.close();
                            }
                            i = -234070176;
                            break;
                        case 3:
                            iA00 = AbstractApplicationC14060cw.A00();
                            try {
                                AbstractC13400bm.A00(-16, -1161159788);
                            } catch (IllegalArgumentException | SecurityException unused4) {
                            }
                            if ((i2 & 63) != 0) {
                                C14460dd c14460ddA0017 = c14470de.A00("AppInit_ReliabilityInitCatchMeIfYouCan");
                                A0R(this);
                                c14460ddA0017.close();
                            }
                            if ((i2 & 33) != 0) {
                                C14460dd c14460ddA0018 = c14470de.A00("AppInit_SetLogLevel");
                                A0Q(this);
                                c14460ddA0018.close();
                            }
                            if ((i2 & 45) != 0) {
                                C14460dd c14460ddA0019 = c14470de.A00("AppInit_InitBackgroundDetector");
                                C24620yF.A00(this, false, false);
                                c14460ddA0019.close();
                            }
                            int i6 = i2 & 1;
                            if (i6 != 0) {
                                C14460dd c14460ddA0020 = c14470de.A00("AppInit_InitBackgroundConfig");
                                AbstractC24630yI.A00 = true;
                                c14460ddA0020.close();
                            }
                            if ((i2 & 61) != 0) {
                                AbstractApplicationC14060cw.A01(c14470de);
                            }
                            if (i6 != 0) {
                                C14460dd c14460ddA0021 = c14470de.A00("AppInit_InitShouldAvoidBundleUnpackDuringSplashScreen");
                                C17890lF.A00();
                                c14460ddA0021.close();
                            }
                            i = 946175068;
                            break;
                        case 4:
                            iA00 = AbstractApplicationC14060cw.A00();
                            try {
                                AbstractC13400bm.A00(-16, -1255089397);
                            } catch (IllegalArgumentException | SecurityException unused5) {
                            }
                            if ((i2 & 63) != 0) {
                                C14460dd c14460ddA0022 = c14470de.A00("AppInit_ReliabilityInitCatchMeIfYouCan");
                                A0R(this);
                                c14460ddA0022.close();
                            }
                            if ((i2 & 33) != 0) {
                                C14460dd c14460ddA0023 = c14470de.A00("AppInit_SetLogLevel");
                                A0Q(this);
                                c14460ddA0023.close();
                            }
                            if ((i2 & 45) != 0) {
                                C14460dd c14460ddA0024 = c14470de.A00("AppInit_InitBackgroundDetector");
                                C24620yF.A00(this, false, false);
                                c14460ddA0024.close();
                            }
                            int i7 = i2 & 1;
                            if (i7 != 0) {
                                C14460dd c14460ddA0025 = c14470de.A00("AppInit_InitBackgroundConfig");
                                AbstractC24630yI.A00 = true;
                                c14460ddA0025.close();
                            }
                            if ((i2 & 61) != 0) {
                                AbstractApplicationC14060cw.A01(c14470de);
                            }
                            if (i7 != 0) {
                                C14460dd c14460ddA0026 = c14470de.A00("AppInit_InitShouldAvoidBundleUnpackDuringSplashScreen");
                                C17890lF.A00();
                                c14460ddA0026.close();
                            }
                            i = 1820098544;
                            break;
                        case 5:
                            iA00 = AbstractApplicationC14060cw.A00();
                            try {
                                AbstractC13400bm.A00(-16, -262949294);
                            } catch (IllegalArgumentException | SecurityException unused6) {
                            }
                            if ((i2 & 63) != 0) {
                                C14460dd c14460ddA0027 = c14470de.A00("AppInit_ReliabilityInitCatchMeIfYouCan");
                                A0R(this);
                                c14460ddA0027.close();
                            }
                            if ((i2 & 33) != 0) {
                                C14460dd c14460ddA0028 = c14470de.A00("AppInit_SetLogLevel");
                                A0Q(this);
                                c14460ddA0028.close();
                            }
                            if ((i2 & 45) != 0) {
                                C14460dd c14460ddA0029 = c14470de.A00("AppInit_InitBackgroundDetector");
                                C24620yF.A00(this, false, false);
                                c14460ddA0029.close();
                            }
                            int i8 = i2 & 1;
                            if (i8 != 0) {
                                C14460dd c14460ddA0030 = c14470de.A00("AppInit_InitBackgroundConfig");
                                AbstractC24630yI.A00 = true;
                                c14460ddA0030.close();
                            }
                            if ((i2 & 61) != 0) {
                                AbstractApplicationC14060cw.A01(c14470de);
                            }
                            if (i8 != 0) {
                                C14460dd c14460ddA0031 = c14470de.A00("AppInit_InitShouldAvoidBundleUnpackDuringSplashScreen");
                                C17890lF.A00();
                                c14460ddA0031.close();
                            }
                            i = -127681026;
                            break;
                        case 6:
                        case 11:
                        default:
                            throw AbstractC10760Rg.A03("Invalid configSet: ", iA002);
                        case 7:
                            iA00 = AbstractApplicationC14060cw.A00();
                            try {
                                AbstractC13400bm.A00(-16, -259480696);
                            } catch (IllegalArgumentException | SecurityException unused7) {
                            }
                            if ((i2 & 63) != 0) {
                                C14460dd c14460ddA0032 = c14470de.A00("AppInit_ReliabilityInitCatchMeIfYouCan");
                                A0R(this);
                                c14460ddA0032.close();
                            }
                            if ((i2 & 33) != 0) {
                                C14460dd c14460ddA0033 = c14470de.A00("AppInit_SetLogLevel");
                                A0Q(this);
                                c14460ddA0033.close();
                            }
                            if ((i2 & 45) != 0) {
                                C14460dd c14460ddA0034 = c14470de.A00("AppInit_InitBackgroundDetector");
                                C24620yF.A00(this, false, false);
                                c14460ddA0034.close();
                            }
                            int i9 = i2 & 1;
                            if (i9 != 0) {
                                C14460dd c14460ddA0035 = c14470de.A00("AppInit_InitBackgroundConfig");
                                AbstractC24630yI.A00 = true;
                                c14460ddA0035.close();
                            }
                            if ((i2 & 61) != 0) {
                                AbstractApplicationC14060cw.A01(c14470de);
                            }
                            if (i9 != 0) {
                                C14460dd c14460ddA0036 = c14470de.A00("AppInit_InitShouldAvoidBundleUnpackDuringSplashScreen");
                                C17890lF.A00();
                                c14460ddA0036.close();
                            }
                            i = 457862704;
                            break;
                        case 8:
                            iA00 = AbstractApplicationC14060cw.A00();
                            try {
                                AbstractC13400bm.A00(-16, -1494656685);
                            } catch (IllegalArgumentException | SecurityException unused8) {
                            }
                            if ((i2 & 63) != 0) {
                                C14460dd c14460ddA0037 = c14470de.A00("AppInit_ReliabilityInitCatchMeIfYouCan");
                                A0R(this);
                                c14460ddA0037.close();
                            }
                            if ((i2 & 33) != 0) {
                                C14460dd c14460ddA0038 = c14470de.A00("AppInit_SetLogLevel");
                                A0Q(this);
                                c14460ddA0038.close();
                            }
                            if ((i2 & 45) != 0) {
                                C14460dd c14460ddA0039 = c14470de.A00("AppInit_InitBackgroundDetector");
                                C24620yF.A00(this, false, false);
                                c14460ddA0039.close();
                            }
                            int i10 = i2 & 1;
                            if (i10 != 0) {
                                C14460dd c14460ddA0040 = c14470de.A00("AppInit_InitBackgroundConfig");
                                AbstractC24630yI.A00 = true;
                                c14460ddA0040.close();
                            }
                            if ((i2 & 61) != 0) {
                                AbstractApplicationC14060cw.A01(c14470de);
                            }
                            if (i10 != 0) {
                                C14460dd c14460ddA0041 = c14470de.A00("AppInit_InitShouldAvoidBundleUnpackDuringSplashScreen");
                                C17890lF.A00();
                                c14460ddA0041.close();
                            }
                            i = -592968555;
                            break;
                        case 9:
                            iA00 = AbstractApplicationC14060cw.A00();
                            try {
                                AbstractC13400bm.A00(-16, 148696638);
                            } catch (IllegalArgumentException | SecurityException unused9) {
                            }
                            if ((i2 & 63) != 0) {
                                C14460dd c14460ddA0042 = c14470de.A00("AppInit_ReliabilityInitCatchMeIfYouCan");
                                A0R(this);
                                c14460ddA0042.close();
                            }
                            if ((i2 & 33) != 0) {
                                C14460dd c14460ddA0043 = c14470de.A00("AppInit_SetLogLevel");
                                A0Q(this);
                                c14460ddA0043.close();
                            }
                            if ((i2 & 45) != 0) {
                                C14460dd c14460ddA0044 = c14470de.A00("AppInit_InitBackgroundDetector");
                                C24620yF.A00(this, false, false);
                                c14460ddA0044.close();
                            }
                            int i11 = i2 & 1;
                            if (i11 != 0) {
                                C14460dd c14460ddA0045 = c14470de.A00("AppInit_InitBackgroundConfig");
                                AbstractC24630yI.A00 = true;
                                c14460ddA0045.close();
                            }
                            if ((i2 & 61) != 0) {
                                AbstractApplicationC14060cw.A01(c14470de);
                            }
                            if (i11 != 0) {
                                C14460dd c14460ddA0046 = c14470de.A00("AppInit_InitShouldAvoidBundleUnpackDuringSplashScreen");
                                C17890lF.A00();
                                c14460ddA0046.close();
                            }
                            i = 910246026;
                            break;
                        case 10:
                            iA00 = AbstractApplicationC14060cw.A00();
                            try {
                                AbstractC13400bm.A00(-16, 1816422006);
                            } catch (IllegalArgumentException | SecurityException unused10) {
                            }
                            if ((i2 & 63) != 0) {
                                C14460dd c14460ddA0047 = c14470de.A00("AppInit_ReliabilityInitCatchMeIfYouCan");
                                A0R(this);
                                c14460ddA0047.close();
                            }
                            if ((i2 & 33) != 0) {
                                C14460dd c14460ddA0048 = c14470de.A00("AppInit_SetLogLevel");
                                A0Q(this);
                                c14460ddA0048.close();
                            }
                            if ((i2 & 45) != 0) {
                                C14460dd c14460ddA0049 = c14470de.A00("AppInit_InitBackgroundDetector");
                                C24620yF.A00(this, false, false);
                                c14460ddA0049.close();
                            }
                            int i12 = i2 & 1;
                            if (i12 != 0) {
                                C14460dd c14460ddA0050 = c14470de.A00("AppInit_InitBackgroundConfig");
                                AbstractC24630yI.A00 = true;
                                c14460ddA0050.close();
                            }
                            if ((i2 & 61) != 0) {
                                AbstractApplicationC14060cw.A01(c14470de);
                            }
                            if (i12 != 0) {
                                C14460dd c14460ddA0051 = c14470de.A00("AppInit_InitShouldAvoidBundleUnpackDuringSplashScreen");
                                C17890lF.A00();
                                c14460ddA0051.close();
                            }
                            i = 1798045780;
                            break;
                        case 12:
                            iA00 = AbstractApplicationC14060cw.A00();
                            try {
                                AbstractC13400bm.A00(-16, 1033814334);
                            } catch (IllegalArgumentException | SecurityException unused11) {
                            }
                            if ((i2 & 63) != 0) {
                                C14460dd c14460ddA0052 = c14470de.A00("AppInit_ReliabilityInitCatchMeIfYouCan");
                                A0R(this);
                                c14460ddA0052.close();
                            }
                            if ((i2 & 33) != 0) {
                                C14460dd c14460ddA0053 = c14470de.A00("AppInit_SetLogLevel");
                                A0Q(this);
                                c14460ddA0053.close();
                            }
                            if ((i2 & 45) != 0) {
                                C14460dd c14460ddA0054 = c14470de.A00("AppInit_InitBackgroundDetector");
                                C24620yF.A00(this, false, false);
                                c14460ddA0054.close();
                            }
                            int i13 = i2 & 1;
                            if (i13 != 0) {
                                C14460dd c14460ddA0055 = c14470de.A00("AppInit_InitBackgroundConfig");
                                AbstractC24630yI.A00 = true;
                                c14460ddA0055.close();
                            }
                            if ((i2 & 61) != 0) {
                                AbstractApplicationC14060cw.A01(c14470de);
                            }
                            if (i13 != 0) {
                                C14460dd c14460ddA0056 = c14470de.A00("AppInit_InitShouldAvoidBundleUnpackDuringSplashScreen");
                                C17890lF.A00();
                                c14460ddA0056.close();
                            }
                            i = 356560304;
                            break;
                    }
                    try {
                        AbstractC13400bm.A00(iA00, i);
                    } catch (IllegalArgumentException | SecurityException unused12) {
                    }
                    c14460ddA00.close();
                    if (C17890lF.A00().A05()) {
                        C0Z3.A06 = true;
                    }
                    if (C17890lF.A00().A05()) {
                        new Thread() { // from class: X.0d1
                            public static final String __redex_internal_original_name = "NonBlockingApplication$EnsureDelegateThread";

                            {
                                super("EnsureDelegate");
                            }

                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                this.A00.ARk();
                            }
                        }.start();
                    } else {
                        C07A.A0Y.A01().A01(this);
                    }
                } catch (Throwable th2) {
                    try {
                        A00.close();
                    } catch (Throwable th3) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                    }
                }
            } catch (Throwable th4) {
                try {
                    c14460ddA00.close();
                    throw th4;
                } catch (Throwable th5) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th4, th5);
                    throw th4;
                }
            }
        } finally {
            AbstractC14480df.A00();
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDir(String str, int i) {
        C24750yX.A0G(str, 1);
        return super.getDir(str, i);
    }

    public class MessengerSharedLibrariesErrorDelegate {
        public final MessengerApplication A00;

        public MessengerSharedLibrariesErrorDelegate(MessengerApplication messengerApplication) {
            this.A00 = messengerApplication;
        }
    }

    static {
        C17E.A02 = SystemClock.uptimeMillis();
    }

    public static final void A0P() {
        AbstractC08670Gk.A01.set(true);
        AbstractC08670Gk.A00.open();
        ConditionVariable conditionVariable = AbstractC24920yr.A00;
        C18960nH.A0O("InitStatus", "Providers unblocked (%s)", AnonymousClass001.A1Z(conditionVariable.hashCode()));
        conditionVariable.open();
        ConditionVariable conditionVariable2 = C0RJ.A00;
        C18960nH.A0F("InitStatus", AbstractC10760Rg.A0R("Services unblocked (", ')', conditionVariable2.hashCode()));
        conditionVariable2.open();
        ConditionVariable conditionVariable3 = AbstractC14380dV.A00;
        C18960nH.A0F("InitStatus", AbstractC10760Rg.A0R("BroadcastReceivers unblocked (", ')', conditionVariable3.hashCode()));
        conditionVariable3.open();
    }

    @Override // p000X.InterfaceC14130d3
    public boolean AOS() {
        return Build.VERSION.SDK_INT > 30;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return this;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.A05 instanceof C10R) {
            if (!(this instanceof InterfaceC14120d2)) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0Z(AnonymousClass001.A0Y(this), " illegally implements HasOverridingResources without HasBaseResourcesAccess."));
            }
            Object obj = this.A05;
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.resources.HasOverridingResources");
            Resources resourcesB45 = ((C10R) obj).B45();
            if (resourcesB45 != null) {
                return resourcesB45;
            }
        }
        Resources resources = super.getResources();
        C24750yX.A0C(resources);
        return resources;
    }

    @Override // android.app.Application
    public void onCreate() {
        AbstractC14480df.A01("NonBlockingApp.onCreate");
        try {
            super.onCreate();
            if (C17890lF.A00().A05()) {
                new Thread() { // from class: X.0d0
                    public static final String __redex_internal_original_name = "NonBlockingApplication$CreateDelegateThread";

                    {
                        super("CreateDelegate");
                    }

                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        MessengerApplication messengerApplication = this.A00;
                        messengerApplication.ARk();
                        C09430Kq c09430Kq = messengerApplication.A05;
                        if (c09430Kq == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c09430Kq.A00();
                    }
                }.start();
            } else {
                C07B c07b = C07A.A0Y;
                c07b.A01().A00(this);
                c07b.A01();
                C17890lF.A00();
                getDelegate();
            }
        } finally {
            AbstractC14480df.A00();
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        AbstractC14480df.A01("NonBlockingApp.onLowMemory");
        try {
            super.onLowMemory();
            C09430Kq c09430Kq = this.A05;
            if (c09430Kq != null) {
                c09430Kq.A01();
            }
        } finally {
            AbstractC14480df.A00();
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        AbstractC14480df.A01("NonBlockingApp.onTrimMemory");
        try {
            super.onTrimMemory(i);
            C09430Kq c09430Kq = this.A05;
            if (c09430Kq != null) {
                c09430Kq.A02(i);
            }
        } finally {
            AbstractC14480df.A00();
        }
    }

    public MessengerApplication(int i) {
        this.A03 = new ConditionVariable();
        synchronized (A07) {
            if (A06) {
                Log.e("NonBlockingApp", "Multiple instances of the Application object were created.");
                System.exit(222);
            }
            A06 = true;
        }
    }

    public void A0S() {
        if (C17890lF.A00().A05()) {
            A0P();
        }
        if (C17890lF.A00().A05()) {
            C07A.A0Y.A01();
            C17890lF.A00();
            getDelegate();
        }
        new Handler(getMainLooper()).post(C07U.A00);
    }

    public final boolean A0T() {
        return (getResources().getConfiguration().uiMode & 48) == 32;
    }

    @Override // p000X.InterfaceC14120d2
    public Resources AbI() {
        Resources resources = super.getResources();
        C24750yX.A0C(resources);
        return resources;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getCacheDir() {
        File cacheDir = super.getCacheDir();
        C24750yX.A0G(cacheDir, 1);
        return cacheDir;
    }

    @Override // p000X.InterfaceC14130d3
    public C09430Kq getDelegate() {
        ARk();
        C09430Kq c09430Kq = this.A05;
        if (c09430Kq != null) {
            return c09430Kq;
        }
        throw AnonymousClass001.A0O();
    }

    /* JADX WARN: Removed duplicated region for block: B:1325:0x0bb5 A[Catch: all -> 0x0c11, TryCatch #1 {all -> 0x0c11, blocks: (B:690:0x0011, B:719:0x0075, B:720:0x0076, B:721:0x0085, B:722:0x0088, B:723:0x008e, B:724:0x008f, B:726:0x0093, B:727:0x0096, B:729:0x009a, B:732:0x00a0, B:735:0x00ac, B:738:0x00b7, B:739:0x00be, B:741:0x00c4, B:743:0x00cd, B:746:0x00d8, B:749:0x00e3, B:751:0x00ec, B:753:0x00f5, B:754:0x0106, B:756:0x010a, B:757:0x010d, B:759:0x0111, B:762:0x011c, B:764:0x0144, B:765:0x0152, B:767:0x0156, B:768:0x015f, B:770:0x0163, B:772:0x016c, B:775:0x0178, B:1323:0x0b98, B:1325:0x0bb5, B:1326:0x0bbd, B:1327:0x0bc8, B:1329:0x0bcc, B:1330:0x0bdb, B:778:0x0183, B:780:0x0187, B:781:0x018a, B:783:0x018e, B:786:0x0194, B:789:0x01a0, B:792:0x01ab, B:793:0x01b2, B:795:0x01b8, B:797:0x01c1, B:800:0x01cc, B:803:0x01d7, B:805:0x01e0, B:807:0x01e9, B:808:0x01fa, B:810:0x01fe, B:811:0x0201, B:813:0x0205, B:816:0x0210, B:818:0x0238, B:819:0x0246, B:821:0x024a, B:822:0x0253, B:824:0x0257, B:826:0x0260, B:829:0x026c, B:832:0x0277, B:834:0x027b, B:835:0x027e, B:837:0x0282, B:840:0x0288, B:843:0x0294, B:846:0x029f, B:847:0x02a6, B:849:0x02ac, B:852:0x02b7, B:855:0x02cc, B:857:0x02d5, B:859:0x02de, B:861:0x02e7, B:863:0x02f0, B:864:0x0301, B:866:0x0305, B:867:0x0308, B:869:0x030c, B:871:0x0315, B:873:0x031e, B:874:0x032c, B:876:0x0330, B:877:0x0339, B:879:0x033d, B:881:0x0346, B:884:0x0352, B:886:0x035b, B:888:0x037e, B:891:0x0393, B:892:0x039a, B:894:0x039e, B:896:0x03af, B:897:0x03b8, B:899:0x03bc, B:900:0x03bf, B:902:0x03c3, B:905:0x03c9, B:908:0x03d5, B:911:0x03e0, B:912:0x03e7, B:914:0x03ed, B:916:0x03f6, B:919:0x0401, B:922:0x040c, B:924:0x0415, B:926:0x041e, B:927:0x042f, B:929:0x0433, B:930:0x0436, B:932:0x043a, B:935:0x0445, B:937:0x046e, B:938:0x047c, B:940:0x0480, B:941:0x0489, B:943:0x048d, B:945:0x0496, B:948:0x04a2, B:950:0x04ab, B:952:0x04c8, B:954:0x04db, B:955:0x04e6, B:957:0x04ea, B:958:0x04ed, B:960:0x04f1, B:963:0x04f7, B:966:0x0503, B:969:0x050e, B:970:0x0515, B:972:0x051b, B:974:0x0524, B:977:0x052f, B:980:0x053a, B:982:0x0543, B:984:0x054c, B:985:0x055d, B:987:0x0561, B:988:0x0564, B:990:0x0568, B:993:0x0573, B:995:0x059c, B:996:0x05aa, B:998:0x05ae, B:999:0x05b7, B:1001:0x05bb, B:1003:0x05c4, B:1006:0x05d0, B:1009:0x05db, B:1011:0x05df, B:1012:0x05e2, B:1014:0x05e6, B:1017:0x05f6, B:1020:0x0601, B:1021:0x0608, B:1023:0x060e, B:1026:0x0619, B:1029:0x0624, B:1030:0x064d, B:1032:0x0651, B:1033:0x0654, B:1035:0x0658, B:1038:0x0663, B:1040:0x068c, B:1041:0x069a, B:1043:0x069e, B:1044:0x06a7, B:1046:0x06ab, B:1048:0x06b4, B:1051:0x06bf, B:1054:0x06d1, B:1056:0x06d5, B:1057:0x06d8, B:1059:0x06dc, B:1062:0x06e2, B:1065:0x06ee, B:1068:0x06f9, B:1069:0x0700, B:1071:0x0706, B:1073:0x070f, B:1076:0x071a, B:1079:0x0725, B:1081:0x072e, B:1083:0x0737, B:1084:0x0748, B:1086:0x074c, B:1087:0x074f, B:1089:0x0753, B:1092:0x075e, B:1094:0x0787, B:1095:0x0795, B:1097:0x0799, B:1098:0x07a2, B:1100:0x07a6, B:1102:0x07af, B:1105:0x07bb, B:1108:0x07c6, B:1110:0x07ca, B:1111:0x07cd, B:1113:0x07d1, B:1116:0x07d7, B:1119:0x07e3, B:1122:0x07ee, B:1123:0x07f5, B:1125:0x07fb, B:1127:0x0804, B:1130:0x080f, B:1133:0x081a, B:1135:0x0823, B:1137:0x082c, B:1138:0x083d, B:1140:0x0841, B:1141:0x0844, B:1143:0x0848, B:1146:0x0853, B:1148:0x087c, B:1149:0x088a, B:1151:0x088e, B:1152:0x0897, B:1154:0x089b, B:1156:0x08a4, B:1159:0x08b0, B:1162:0x08bb, B:1164:0x08bf, B:1165:0x08c2, B:1167:0x08c6, B:1170:0x08cc, B:1173:0x08d8, B:1176:0x08e3, B:1177:0x08ea, B:1179:0x08f0, B:1181:0x08f9, B:1184:0x0904, B:1187:0x090f, B:1189:0x0918, B:1191:0x0921, B:1192:0x0932, B:1194:0x0936, B:1195:0x0939, B:1197:0x093d, B:1200:0x0948, B:1202:0x0971, B:1203:0x097f, B:1205:0x0983, B:1206:0x098c, B:1208:0x0990, B:1210:0x0999, B:1213:0x09a5, B:1216:0x09b0, B:1218:0x09b4, B:1219:0x09b7, B:1221:0x09bb, B:1224:0x09c1, B:1227:0x09cd, B:1230:0x09d8, B:1231:0x09df, B:1233:0x09e5, B:1235:0x09ee, B:1238:0x09f9, B:1241:0x0a04, B:1243:0x0a0d, B:1245:0x0a16, B:1246:0x0a27, B:1248:0x0a2b, B:1249:0x0a2e, B:1251:0x0a32, B:1254:0x0a3d, B:1256:0x0a66, B:1257:0x0a74, B:1259:0x0a78, B:1260:0x0a81, B:1262:0x0a85, B:1264:0x0a8e, B:1267:0x0a9a, B:1270:0x0aa5, B:1272:0x0aa9, B:1273:0x0aac, B:1275:0x0ab0, B:1278:0x0ab6, B:1281:0x0ac2, B:1284:0x0acd, B:1285:0x0ad4, B:1287:0x0ada, B:1289:0x0ae3, B:1292:0x0aee, B:1295:0x0af9, B:1297:0x0b02, B:1299:0x0b0b, B:1300:0x0b1c, B:1302:0x0b20, B:1303:0x0b23, B:1305:0x0b27, B:1308:0x0b32, B:1310:0x0b5b, B:1311:0x0b69, B:1313:0x0b6d, B:1314:0x0b76, B:1316:0x0b7a, B:1318:0x0b83, B:1321:0x0b8f), top: B:1351:0x0011, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:1329:0x0bcc A[Catch: all -> 0x0c11, TryCatch #1 {all -> 0x0c11, blocks: (B:690:0x0011, B:719:0x0075, B:720:0x0076, B:721:0x0085, B:722:0x0088, B:723:0x008e, B:724:0x008f, B:726:0x0093, B:727:0x0096, B:729:0x009a, B:732:0x00a0, B:735:0x00ac, B:738:0x00b7, B:739:0x00be, B:741:0x00c4, B:743:0x00cd, B:746:0x00d8, B:749:0x00e3, B:751:0x00ec, B:753:0x00f5, B:754:0x0106, B:756:0x010a, B:757:0x010d, B:759:0x0111, B:762:0x011c, B:764:0x0144, B:765:0x0152, B:767:0x0156, B:768:0x015f, B:770:0x0163, B:772:0x016c, B:775:0x0178, B:1323:0x0b98, B:1325:0x0bb5, B:1326:0x0bbd, B:1327:0x0bc8, B:1329:0x0bcc, B:1330:0x0bdb, B:778:0x0183, B:780:0x0187, B:781:0x018a, B:783:0x018e, B:786:0x0194, B:789:0x01a0, B:792:0x01ab, B:793:0x01b2, B:795:0x01b8, B:797:0x01c1, B:800:0x01cc, B:803:0x01d7, B:805:0x01e0, B:807:0x01e9, B:808:0x01fa, B:810:0x01fe, B:811:0x0201, B:813:0x0205, B:816:0x0210, B:818:0x0238, B:819:0x0246, B:821:0x024a, B:822:0x0253, B:824:0x0257, B:826:0x0260, B:829:0x026c, B:832:0x0277, B:834:0x027b, B:835:0x027e, B:837:0x0282, B:840:0x0288, B:843:0x0294, B:846:0x029f, B:847:0x02a6, B:849:0x02ac, B:852:0x02b7, B:855:0x02cc, B:857:0x02d5, B:859:0x02de, B:861:0x02e7, B:863:0x02f0, B:864:0x0301, B:866:0x0305, B:867:0x0308, B:869:0x030c, B:871:0x0315, B:873:0x031e, B:874:0x032c, B:876:0x0330, B:877:0x0339, B:879:0x033d, B:881:0x0346, B:884:0x0352, B:886:0x035b, B:888:0x037e, B:891:0x0393, B:892:0x039a, B:894:0x039e, B:896:0x03af, B:897:0x03b8, B:899:0x03bc, B:900:0x03bf, B:902:0x03c3, B:905:0x03c9, B:908:0x03d5, B:911:0x03e0, B:912:0x03e7, B:914:0x03ed, B:916:0x03f6, B:919:0x0401, B:922:0x040c, B:924:0x0415, B:926:0x041e, B:927:0x042f, B:929:0x0433, B:930:0x0436, B:932:0x043a, B:935:0x0445, B:937:0x046e, B:938:0x047c, B:940:0x0480, B:941:0x0489, B:943:0x048d, B:945:0x0496, B:948:0x04a2, B:950:0x04ab, B:952:0x04c8, B:954:0x04db, B:955:0x04e6, B:957:0x04ea, B:958:0x04ed, B:960:0x04f1, B:963:0x04f7, B:966:0x0503, B:969:0x050e, B:970:0x0515, B:972:0x051b, B:974:0x0524, B:977:0x052f, B:980:0x053a, B:982:0x0543, B:984:0x054c, B:985:0x055d, B:987:0x0561, B:988:0x0564, B:990:0x0568, B:993:0x0573, B:995:0x059c, B:996:0x05aa, B:998:0x05ae, B:999:0x05b7, B:1001:0x05bb, B:1003:0x05c4, B:1006:0x05d0, B:1009:0x05db, B:1011:0x05df, B:1012:0x05e2, B:1014:0x05e6, B:1017:0x05f6, B:1020:0x0601, B:1021:0x0608, B:1023:0x060e, B:1026:0x0619, B:1029:0x0624, B:1030:0x064d, B:1032:0x0651, B:1033:0x0654, B:1035:0x0658, B:1038:0x0663, B:1040:0x068c, B:1041:0x069a, B:1043:0x069e, B:1044:0x06a7, B:1046:0x06ab, B:1048:0x06b4, B:1051:0x06bf, B:1054:0x06d1, B:1056:0x06d5, B:1057:0x06d8, B:1059:0x06dc, B:1062:0x06e2, B:1065:0x06ee, B:1068:0x06f9, B:1069:0x0700, B:1071:0x0706, B:1073:0x070f, B:1076:0x071a, B:1079:0x0725, B:1081:0x072e, B:1083:0x0737, B:1084:0x0748, B:1086:0x074c, B:1087:0x074f, B:1089:0x0753, B:1092:0x075e, B:1094:0x0787, B:1095:0x0795, B:1097:0x0799, B:1098:0x07a2, B:1100:0x07a6, B:1102:0x07af, B:1105:0x07bb, B:1108:0x07c6, B:1110:0x07ca, B:1111:0x07cd, B:1113:0x07d1, B:1116:0x07d7, B:1119:0x07e3, B:1122:0x07ee, B:1123:0x07f5, B:1125:0x07fb, B:1127:0x0804, B:1130:0x080f, B:1133:0x081a, B:1135:0x0823, B:1137:0x082c, B:1138:0x083d, B:1140:0x0841, B:1141:0x0844, B:1143:0x0848, B:1146:0x0853, B:1148:0x087c, B:1149:0x088a, B:1151:0x088e, B:1152:0x0897, B:1154:0x089b, B:1156:0x08a4, B:1159:0x08b0, B:1162:0x08bb, B:1164:0x08bf, B:1165:0x08c2, B:1167:0x08c6, B:1170:0x08cc, B:1173:0x08d8, B:1176:0x08e3, B:1177:0x08ea, B:1179:0x08f0, B:1181:0x08f9, B:1184:0x0904, B:1187:0x090f, B:1189:0x0918, B:1191:0x0921, B:1192:0x0932, B:1194:0x0936, B:1195:0x0939, B:1197:0x093d, B:1200:0x0948, B:1202:0x0971, B:1203:0x097f, B:1205:0x0983, B:1206:0x098c, B:1208:0x0990, B:1210:0x0999, B:1213:0x09a5, B:1216:0x09b0, B:1218:0x09b4, B:1219:0x09b7, B:1221:0x09bb, B:1224:0x09c1, B:1227:0x09cd, B:1230:0x09d8, B:1231:0x09df, B:1233:0x09e5, B:1235:0x09ee, B:1238:0x09f9, B:1241:0x0a04, B:1243:0x0a0d, B:1245:0x0a16, B:1246:0x0a27, B:1248:0x0a2b, B:1249:0x0a2e, B:1251:0x0a32, B:1254:0x0a3d, B:1256:0x0a66, B:1257:0x0a74, B:1259:0x0a78, B:1260:0x0a81, B:1262:0x0a85, B:1264:0x0a8e, B:1267:0x0a9a, B:1270:0x0aa5, B:1272:0x0aa9, B:1273:0x0aac, B:1275:0x0ab0, B:1278:0x0ab6, B:1281:0x0ac2, B:1284:0x0acd, B:1285:0x0ad4, B:1287:0x0ada, B:1289:0x0ae3, B:1292:0x0aee, B:1295:0x0af9, B:1297:0x0b02, B:1299:0x0b0b, B:1300:0x0b1c, B:1302:0x0b20, B:1303:0x0b23, B:1305:0x0b27, B:1308:0x0b32, B:1310:0x0b5b, B:1311:0x0b69, B:1313:0x0b6d, B:1314:0x0b76, B:1316:0x0b7a, B:1318:0x0b83, B:1321:0x0b8f), top: B:1351:0x0011, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:1333:0x0bf5 A[Catch: all -> 0x0c1d, TryCatch #6 {, blocks: (B:686:0x0003, B:688:0x0007, B:1331:0x0bee, B:1333:0x0bf5, B:1335:0x0bfe, B:1343:0x0c1a, B:1336:0x0c03, B:1338:0x0c0d, B:1342:0x0c17, B:690:0x0011, B:719:0x0075, B:720:0x0076, B:721:0x0085, B:722:0x0088, B:723:0x008e, B:724:0x008f, B:726:0x0093, B:727:0x0096, B:729:0x009a, B:732:0x00a0, B:735:0x00ac, B:738:0x00b7, B:739:0x00be, B:741:0x00c4, B:743:0x00cd, B:746:0x00d8, B:749:0x00e3, B:751:0x00ec, B:753:0x00f5, B:754:0x0106, B:756:0x010a, B:757:0x010d, B:759:0x0111, B:762:0x011c, B:764:0x0144, B:765:0x0152, B:767:0x0156, B:768:0x015f, B:770:0x0163, B:772:0x016c, B:775:0x0178, B:1323:0x0b98, B:1325:0x0bb5, B:1326:0x0bbd, B:1327:0x0bc8, B:1329:0x0bcc, B:1330:0x0bdb, B:778:0x0183, B:780:0x0187, B:781:0x018a, B:783:0x018e, B:786:0x0194, B:789:0x01a0, B:792:0x01ab, B:793:0x01b2, B:795:0x01b8, B:797:0x01c1, B:800:0x01cc, B:803:0x01d7, B:805:0x01e0, B:807:0x01e9, B:808:0x01fa, B:810:0x01fe, B:811:0x0201, B:813:0x0205, B:816:0x0210, B:818:0x0238, B:819:0x0246, B:821:0x024a, B:822:0x0253, B:824:0x0257, B:826:0x0260, B:829:0x026c, B:832:0x0277, B:834:0x027b, B:835:0x027e, B:837:0x0282, B:840:0x0288, B:843:0x0294, B:846:0x029f, B:847:0x02a6, B:849:0x02ac, B:852:0x02b7, B:855:0x02cc, B:857:0x02d5, B:859:0x02de, B:861:0x02e7, B:863:0x02f0, B:864:0x0301, B:866:0x0305, B:867:0x0308, B:869:0x030c, B:871:0x0315, B:873:0x031e, B:874:0x032c, B:876:0x0330, B:877:0x0339, B:879:0x033d, B:881:0x0346, B:884:0x0352, B:886:0x035b, B:888:0x037e, B:891:0x0393, B:892:0x039a, B:894:0x039e, B:896:0x03af, B:897:0x03b8, B:899:0x03bc, B:900:0x03bf, B:902:0x03c3, B:905:0x03c9, B:908:0x03d5, B:911:0x03e0, B:912:0x03e7, B:914:0x03ed, B:916:0x03f6, B:919:0x0401, B:922:0x040c, B:924:0x0415, B:926:0x041e, B:927:0x042f, B:929:0x0433, B:930:0x0436, B:932:0x043a, B:935:0x0445, B:937:0x046e, B:938:0x047c, B:940:0x0480, B:941:0x0489, B:943:0x048d, B:945:0x0496, B:948:0x04a2, B:950:0x04ab, B:952:0x04c8, B:954:0x04db, B:955:0x04e6, B:957:0x04ea, B:958:0x04ed, B:960:0x04f1, B:963:0x04f7, B:966:0x0503, B:969:0x050e, B:970:0x0515, B:972:0x051b, B:974:0x0524, B:977:0x052f, B:980:0x053a, B:982:0x0543, B:984:0x054c, B:985:0x055d, B:987:0x0561, B:988:0x0564, B:990:0x0568, B:993:0x0573, B:995:0x059c, B:996:0x05aa, B:998:0x05ae, B:999:0x05b7, B:1001:0x05bb, B:1003:0x05c4, B:1006:0x05d0, B:1009:0x05db, B:1011:0x05df, B:1012:0x05e2, B:1014:0x05e6, B:1017:0x05f6, B:1020:0x0601, B:1021:0x0608, B:1023:0x060e, B:1026:0x0619, B:1029:0x0624, B:1030:0x064d, B:1032:0x0651, B:1033:0x0654, B:1035:0x0658, B:1038:0x0663, B:1040:0x068c, B:1041:0x069a, B:1043:0x069e, B:1044:0x06a7, B:1046:0x06ab, B:1048:0x06b4, B:1051:0x06bf, B:1054:0x06d1, B:1056:0x06d5, B:1057:0x06d8, B:1059:0x06dc, B:1062:0x06e2, B:1065:0x06ee, B:1068:0x06f9, B:1069:0x0700, B:1071:0x0706, B:1073:0x070f, B:1076:0x071a, B:1079:0x0725, B:1081:0x072e, B:1083:0x0737, B:1084:0x0748, B:1086:0x074c, B:1087:0x074f, B:1089:0x0753, B:1092:0x075e, B:1094:0x0787, B:1095:0x0795, B:1097:0x0799, B:1098:0x07a2, B:1100:0x07a6, B:1102:0x07af, B:1105:0x07bb, B:1108:0x07c6, B:1110:0x07ca, B:1111:0x07cd, B:1113:0x07d1, B:1116:0x07d7, B:1119:0x07e3, B:1122:0x07ee, B:1123:0x07f5, B:1125:0x07fb, B:1127:0x0804, B:1130:0x080f, B:1133:0x081a, B:1135:0x0823, B:1137:0x082c, B:1138:0x083d, B:1140:0x0841, B:1141:0x0844, B:1143:0x0848, B:1146:0x0853, B:1148:0x087c, B:1149:0x088a, B:1151:0x088e, B:1152:0x0897, B:1154:0x089b, B:1156:0x08a4, B:1159:0x08b0, B:1162:0x08bb, B:1164:0x08bf, B:1165:0x08c2, B:1167:0x08c6, B:1170:0x08cc, B:1173:0x08d8, B:1176:0x08e3, B:1177:0x08ea, B:1179:0x08f0, B:1181:0x08f9, B:1184:0x0904, B:1187:0x090f, B:1189:0x0918, B:1191:0x0921, B:1192:0x0932, B:1194:0x0936, B:1195:0x0939, B:1197:0x093d, B:1200:0x0948, B:1202:0x0971, B:1203:0x097f, B:1205:0x0983, B:1206:0x098c, B:1208:0x0990, B:1210:0x0999, B:1213:0x09a5, B:1216:0x09b0, B:1218:0x09b4, B:1219:0x09b7, B:1221:0x09bb, B:1224:0x09c1, B:1227:0x09cd, B:1230:0x09d8, B:1231:0x09df, B:1233:0x09e5, B:1235:0x09ee, B:1238:0x09f9, B:1241:0x0a04, B:1243:0x0a0d, B:1245:0x0a16, B:1246:0x0a27, B:1248:0x0a2b, B:1249:0x0a2e, B:1251:0x0a32, B:1254:0x0a3d, B:1256:0x0a66, B:1257:0x0a74, B:1259:0x0a78, B:1260:0x0a81, B:1262:0x0a85, B:1264:0x0a8e, B:1267:0x0a9a, B:1270:0x0aa5, B:1272:0x0aa9, B:1273:0x0aac, B:1275:0x0ab0, B:1278:0x0ab6, B:1281:0x0ac2, B:1284:0x0acd, B:1285:0x0ad4, B:1287:0x0ada, B:1289:0x0ae3, B:1292:0x0aee, B:1295:0x0af9, B:1297:0x0b02, B:1299:0x0b0b, B:1300:0x0b1c, B:1302:0x0b20, B:1303:0x0b23, B:1305:0x0b27, B:1308:0x0b32, B:1310:0x0b5b, B:1311:0x0b69, B:1313:0x0b6d, B:1314:0x0b76, B:1316:0x0b7a, B:1318:0x0b83, B:1321:0x0b8f, B:1340:0x0c12), top: B:1358:0x0003, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1338:0x0c0d A[Catch: all -> 0x0c1d, TRY_LEAVE, TryCatch #6 {, blocks: (B:686:0x0003, B:688:0x0007, B:1331:0x0bee, B:1333:0x0bf5, B:1335:0x0bfe, B:1343:0x0c1a, B:1336:0x0c03, B:1338:0x0c0d, B:1342:0x0c17, B:690:0x0011, B:719:0x0075, B:720:0x0076, B:721:0x0085, B:722:0x0088, B:723:0x008e, B:724:0x008f, B:726:0x0093, B:727:0x0096, B:729:0x009a, B:732:0x00a0, B:735:0x00ac, B:738:0x00b7, B:739:0x00be, B:741:0x00c4, B:743:0x00cd, B:746:0x00d8, B:749:0x00e3, B:751:0x00ec, B:753:0x00f5, B:754:0x0106, B:756:0x010a, B:757:0x010d, B:759:0x0111, B:762:0x011c, B:764:0x0144, B:765:0x0152, B:767:0x0156, B:768:0x015f, B:770:0x0163, B:772:0x016c, B:775:0x0178, B:1323:0x0b98, B:1325:0x0bb5, B:1326:0x0bbd, B:1327:0x0bc8, B:1329:0x0bcc, B:1330:0x0bdb, B:778:0x0183, B:780:0x0187, B:781:0x018a, B:783:0x018e, B:786:0x0194, B:789:0x01a0, B:792:0x01ab, B:793:0x01b2, B:795:0x01b8, B:797:0x01c1, B:800:0x01cc, B:803:0x01d7, B:805:0x01e0, B:807:0x01e9, B:808:0x01fa, B:810:0x01fe, B:811:0x0201, B:813:0x0205, B:816:0x0210, B:818:0x0238, B:819:0x0246, B:821:0x024a, B:822:0x0253, B:824:0x0257, B:826:0x0260, B:829:0x026c, B:832:0x0277, B:834:0x027b, B:835:0x027e, B:837:0x0282, B:840:0x0288, B:843:0x0294, B:846:0x029f, B:847:0x02a6, B:849:0x02ac, B:852:0x02b7, B:855:0x02cc, B:857:0x02d5, B:859:0x02de, B:861:0x02e7, B:863:0x02f0, B:864:0x0301, B:866:0x0305, B:867:0x0308, B:869:0x030c, B:871:0x0315, B:873:0x031e, B:874:0x032c, B:876:0x0330, B:877:0x0339, B:879:0x033d, B:881:0x0346, B:884:0x0352, B:886:0x035b, B:888:0x037e, B:891:0x0393, B:892:0x039a, B:894:0x039e, B:896:0x03af, B:897:0x03b8, B:899:0x03bc, B:900:0x03bf, B:902:0x03c3, B:905:0x03c9, B:908:0x03d5, B:911:0x03e0, B:912:0x03e7, B:914:0x03ed, B:916:0x03f6, B:919:0x0401, B:922:0x040c, B:924:0x0415, B:926:0x041e, B:927:0x042f, B:929:0x0433, B:930:0x0436, B:932:0x043a, B:935:0x0445, B:937:0x046e, B:938:0x047c, B:940:0x0480, B:941:0x0489, B:943:0x048d, B:945:0x0496, B:948:0x04a2, B:950:0x04ab, B:952:0x04c8, B:954:0x04db, B:955:0x04e6, B:957:0x04ea, B:958:0x04ed, B:960:0x04f1, B:963:0x04f7, B:966:0x0503, B:969:0x050e, B:970:0x0515, B:972:0x051b, B:974:0x0524, B:977:0x052f, B:980:0x053a, B:982:0x0543, B:984:0x054c, B:985:0x055d, B:987:0x0561, B:988:0x0564, B:990:0x0568, B:993:0x0573, B:995:0x059c, B:996:0x05aa, B:998:0x05ae, B:999:0x05b7, B:1001:0x05bb, B:1003:0x05c4, B:1006:0x05d0, B:1009:0x05db, B:1011:0x05df, B:1012:0x05e2, B:1014:0x05e6, B:1017:0x05f6, B:1020:0x0601, B:1021:0x0608, B:1023:0x060e, B:1026:0x0619, B:1029:0x0624, B:1030:0x064d, B:1032:0x0651, B:1033:0x0654, B:1035:0x0658, B:1038:0x0663, B:1040:0x068c, B:1041:0x069a, B:1043:0x069e, B:1044:0x06a7, B:1046:0x06ab, B:1048:0x06b4, B:1051:0x06bf, B:1054:0x06d1, B:1056:0x06d5, B:1057:0x06d8, B:1059:0x06dc, B:1062:0x06e2, B:1065:0x06ee, B:1068:0x06f9, B:1069:0x0700, B:1071:0x0706, B:1073:0x070f, B:1076:0x071a, B:1079:0x0725, B:1081:0x072e, B:1083:0x0737, B:1084:0x0748, B:1086:0x074c, B:1087:0x074f, B:1089:0x0753, B:1092:0x075e, B:1094:0x0787, B:1095:0x0795, B:1097:0x0799, B:1098:0x07a2, B:1100:0x07a6, B:1102:0x07af, B:1105:0x07bb, B:1108:0x07c6, B:1110:0x07ca, B:1111:0x07cd, B:1113:0x07d1, B:1116:0x07d7, B:1119:0x07e3, B:1122:0x07ee, B:1123:0x07f5, B:1125:0x07fb, B:1127:0x0804, B:1130:0x080f, B:1133:0x081a, B:1135:0x0823, B:1137:0x082c, B:1138:0x083d, B:1140:0x0841, B:1141:0x0844, B:1143:0x0848, B:1146:0x0853, B:1148:0x087c, B:1149:0x088a, B:1151:0x088e, B:1152:0x0897, B:1154:0x089b, B:1156:0x08a4, B:1159:0x08b0, B:1162:0x08bb, B:1164:0x08bf, B:1165:0x08c2, B:1167:0x08c6, B:1170:0x08cc, B:1173:0x08d8, B:1176:0x08e3, B:1177:0x08ea, B:1179:0x08f0, B:1181:0x08f9, B:1184:0x0904, B:1187:0x090f, B:1189:0x0918, B:1191:0x0921, B:1192:0x0932, B:1194:0x0936, B:1195:0x0939, B:1197:0x093d, B:1200:0x0948, B:1202:0x0971, B:1203:0x097f, B:1205:0x0983, B:1206:0x098c, B:1208:0x0990, B:1210:0x0999, B:1213:0x09a5, B:1216:0x09b0, B:1218:0x09b4, B:1219:0x09b7, B:1221:0x09bb, B:1224:0x09c1, B:1227:0x09cd, B:1230:0x09d8, B:1231:0x09df, B:1233:0x09e5, B:1235:0x09ee, B:1238:0x09f9, B:1241:0x0a04, B:1243:0x0a0d, B:1245:0x0a16, B:1246:0x0a27, B:1248:0x0a2b, B:1249:0x0a2e, B:1251:0x0a32, B:1254:0x0a3d, B:1256:0x0a66, B:1257:0x0a74, B:1259:0x0a78, B:1260:0x0a81, B:1262:0x0a85, B:1264:0x0a8e, B:1267:0x0a9a, B:1270:0x0aa5, B:1272:0x0aa9, B:1273:0x0aac, B:1275:0x0ab0, B:1278:0x0ab6, B:1281:0x0ac2, B:1284:0x0acd, B:1285:0x0ad4, B:1287:0x0ada, B:1289:0x0ae3, B:1292:0x0aee, B:1295:0x0af9, B:1297:0x0b02, B:1299:0x0b0b, B:1300:0x0b1c, B:1302:0x0b20, B:1303:0x0b23, B:1305:0x0b27, B:1308:0x0b32, B:1310:0x0b5b, B:1311:0x0b69, B:1313:0x0b6d, B:1314:0x0b76, B:1316:0x0b7a, B:1318:0x0b83, B:1321:0x0b8f, B:1340:0x0c12), top: B:1358:0x0003, inners: #1, #3 }] */
    @Override // p000X.InterfaceC14130d3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void ARk() {
        C16130gX c16130gX;
        int i;
        int i2;
        int[] iArr;
        int i3;
        String str;
        if (this.A05 == null) {
            C14470de c14470de = this.A04;
            C14460dd c14460ddA00 = c14470de.A00("MessengerApplication.createDelegate");
            try {
                synchronized (C16130gX.class) {
                    try {
                        synchronized (C16130gX.A0L) {
                            int iAvailableProcessors = Runtime.getRuntime().availableProcessors() + 1 + 1;
                            try {
                                if (!C16130gX.A0K) {
                                    c16130gX = new C16130gX(this, c14470de, new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(100, new C16090gT()), new ThreadFactory() { // from class: X.0gQ
                                        public final AtomicInteger A00 = new AtomicInteger(0);

                                        @Override // java.util.concurrent.ThreadFactory
                                        public Thread newThread(final Runnable runnable) {
                                            int andIncrement = this.A00.getAndIncrement();
                                            return new Thread(new Runnable() { // from class: X.0gP
                                                public static final String __redex_internal_original_name = "AppInitScheduler$InitThreadFactory$newThread$1";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    try {
                                                        AbstractC13400bm.A00(0, -1229856549);
                                                    } catch (IllegalArgumentException | SecurityException unused) {
                                                    }
                                                    Runnable runnable2 = runnable;
                                                    if (runnable2 != null) {
                                                        runnable2.run();
                                                    }
                                                }
                                            }, AbstractC10760Rg.A0Z("AppInit", andIncrement == 0 ? "Monitor" : String.valueOf(andIncrement)));
                                        }
                                    }, new RejectedExecutionHandlerC16040gO()));
                                    C16130gX.A0M = c16130gX;
                                    C16130gX.A0K = true;
                                    synchronized (C15980gI.class) {
                                        try {
                                            if (!C15980gI.A01) {
                                                C15980gI.A00();
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                } else {
                                    throw AnonymousClass001.A0P("Check failed.");
                                }
                            } finally {
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                InterfaceC16080gS interfaceC16080gS = new InterfaceC16080gS(this) { // from class: X.0gZ
                    public final Application A00;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
                    /* JADX WARN: Type inference failed for: r3v108, types: [java.lang.String] */
                    /* JADX WARN: Type inference failed for: r3v123 */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public static void A00(C16150gZ c16150gZ) throws NumberFormatException {
                        int i4;
                        int i5;
                        Application application = c16150gZ.A00;
                        final int i6 = 0;
                        if (C17890lF.A02() || C16320gt.A01(application).A3m) {
                            return;
                        }
                        C17380kK c17380kK = new C17380kK(application, new C17410kN(application));
                        C17370kJ c17370kJA00 = C17380kK.A00(c17380kK, c17380kK.A01);
                        final C24310xY c24310xYA01 = C24310xY.A04.A01(application);
                        String strA00 = AbstractC19310nr.A00();
                        final long jA00 = AbstractC18730mj.A00();
                        long j = c17370kJA00.A00;
                        synchronized (c24310xYA01) {
                            final int i7 = 1;
                            C24280xV c24280xV = C24280xV.A00;
                            if (AbstractC23020uP.A04) {
                                boolean z = AbstractC23020uP.A03;
                                AbstractC22980uL.A04 = z;
                                if (z) {
                                    AbstractC22980uL.A00 = strA00;
                                    AbstractC22980uL.A01 = "256002347743983";
                                    AbstractC22980uL.A02 = (String) c24280xV.get();
                                    AbstractC22980uL.A03 = new ThreadPoolExecutor(3, 3, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                                }
                                AbstractC22980uL.A01("MessengerLacrimaConfig.earlyJavaInitBegin", null);
                                C18960nH.A0F("MessengerLacrimaConfig", "MessengerLacrimaConfig.earlyInit");
                                final Application application2 = c24310xYA01.A02;
                                C16390h0 c16390h0A01 = C16320gt.A01(application2);
                                AbstractC11170Te.A02("MessengerLacrimaConfig.earlyInit", -55823721);
                                AbstractC20300pb.A01 = c16390h0A01.A4O;
                                AbstractC20300pb.A03 = c16390h0A01.A40;
                                boolean z2 = c16390h0A01.A3g;
                                Callable callable = new Callable(c24310xYA01, i6) { // from class: X.17l

                                    /* renamed from: $t */
                                    public final int f51$t;
                                    public final Object A00;

                                    {
                                        this.f51$t = i6;
                                        this.A00 = c24310xYA01;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public /* bridge */ /* synthetic */ Object call() {
                                        int i8 = this.f51$t;
                                        C24310xY c24310xY = (C24310xY) this.A00;
                                        return i8 != 0 ? c24310xY.A02.getDir("errorreporting", 0) : C0pX.A00(c24310xY.A02);
                                    }
                                };
                                CallableC24290xW callableC24290xW = new Callable() { // from class: X.0xW
                                    @Override // java.util.concurrent.Callable
                                    public /* bridge */ /* synthetic */ Object call() {
                                        return AbstractC19310nr.A00();
                                    }
                                };
                                Callable callable2 = new Callable(c24310xYA01, i7) { // from class: X.17l

                                    /* renamed from: $t */
                                    public final int f51$t;
                                    public final Object A00;

                                    {
                                        this.f51$t = i7;
                                        this.A00 = c24310xYA01;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public /* bridge */ /* synthetic */ Object call() {
                                        int i8 = this.f51$t;
                                        C24310xY c24310xY = (C24310xY) this.A00;
                                        return i8 != 0 ? c24310xY.A02.getDir("errorreporting", 0) : C0pX.A00(c24310xY.A02);
                                    }
                                };
                                synchronized (C20500pw.A0D) {
                                    try {
                                        C20500pw.A06 = application2;
                                        C20500pw.A03 = "256002347743983";
                                        C20500pw.A09 = callable;
                                        C20500pw.A0B = callableC24290xW;
                                        C20500pw.A0A = callable2;
                                        C20500pw.A0C = false;
                                    } finally {
                                    }
                                }
                                DirectReports.A00 = z2;
                                try {
                                    C16390h0 c16390h0A012 = C16320gt.A01(application2);
                                    C16390h0 c16390h0A013 = C16320gt.A01(application2);
                                    C16390h0 c16390h0A014 = C16320gt.A01(application2);
                                    if (c16390h0A01.AAE) {
                                        C18960nH.A0F("MessengerLacrimaConfig", "Enabling Lacrima internal instrumentation. Reporting events by QPL.");
                                        final C0zv c0zv = AbstractC25100zr.A00;
                                        AbstractC23000uN.A00 = new InterfaceC22950uI(c0zv) { // from class: X.0uO
                                            public static final Random A04 = new Random();
                                            public long A00;
                                            public String A01;
                                            public final LightweightQuickPerformanceLogger A02;
                                            public final AtomicInteger A03 = new AtomicInteger(0);

                                            @Override // p000X.InterfaceC22950uI
                                            public void CJe(int i8, Map map) {
                                                if (i8 != -1) {
                                                    String str2 = this.A01;
                                                    if (str2 != null) {
                                                        this.A02.markerAnnotate(21373447, i8, "ASLSessionId", str2);
                                                    }
                                                    if (map != null) {
                                                        Iterator itA12 = AnonymousClass001.A12(map);
                                                        while (itA12.hasNext()) {
                                                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                            this.A02.markerAnnotate(21373447, i8, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                                                        }
                                                    }
                                                    this.A02.markerEnd(21373447, i8, (short) 2);
                                                }
                                            }

                                            @Override // p000X.InterfaceC22950uI
                                            public void CJh(int i8, String str2) {
                                                if (i8 != -1) {
                                                    this.A02.markerPoint(21373447, i8, str2);
                                                }
                                            }

                                            @Override // p000X.InterfaceC22950uI
                                            public void CaA(String str2) {
                                                EventBuilder eventBuilderMarkEventBuilder = this.A02.markEventBuilder(21375264, this.A03.incrementAndGet(), str2);
                                                if (eventBuilderMarkEventBuilder.isSampled()) {
                                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                                    A00(eventBuilderMarkEventBuilder, null);
                                                    eventBuilderMarkEventBuilder.annotate("startTime", jUptimeMillis - this.A00);
                                                    eventBuilderMarkEventBuilder.setActionId((short) 2);
                                                    eventBuilderMarkEventBuilder.report();
                                                }
                                            }

                                            private void A00(EventBuilder eventBuilder, Map map) {
                                                String str2 = this.A01;
                                                if (str2 != null) {
                                                    eventBuilder.annotate("ASLSessionId", str2);
                                                }
                                                if (map != null) {
                                                    Iterator itA12 = AnonymousClass001.A12(map);
                                                    while (itA12.hasNext()) {
                                                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                        eventBuilder.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                                                    }
                                                }
                                            }

                                            @Override // p000X.InterfaceC22950uI
                                            public void BuH(String str2, Map map) {
                                                EventBuilder eventBuilderMarkEventBuilder = this.A02.markEventBuilder(21375264, this.A03.incrementAndGet(), str2);
                                                if (eventBuilderMarkEventBuilder.isSampled()) {
                                                    A00(eventBuilderMarkEventBuilder, map);
                                                    eventBuilderMarkEventBuilder.setActionId((short) 2);
                                                    eventBuilderMarkEventBuilder.report();
                                                }
                                            }

                                            @Override // p000X.InterfaceC22950uI
                                            public void BuI(InterfaceC12750aj interfaceC12750aj) {
                                                EventBuilder eventBuilderMarkEventBuilder = this.A02.markEventBuilder(21375264, this.A03.incrementAndGet(), "ReportDiskUsage");
                                                if (eventBuilderMarkEventBuilder.isSampled()) {
                                                    A00(eventBuilderMarkEventBuilder, (Map) interfaceC12750aj.get());
                                                    eventBuilderMarkEventBuilder.setActionId((short) 2);
                                                    eventBuilderMarkEventBuilder.report();
                                                }
                                            }

                                            @Override // p000X.InterfaceC22950uI
                                            public void C3q(String str2, Throwable th3, Map map) {
                                                EventBuilder eventBuilderMarkEventBuilder = this.A02.markEventBuilder(21379005, this.A03.incrementAndGet(), str2);
                                                if (eventBuilderMarkEventBuilder.isSampled()) {
                                                    if (th3 != null) {
                                                        eventBuilderMarkEventBuilder.annotate("Exception", AbstractC10760Rg.A0k("<cls>", AnonymousClass001.A0Y(th3), "</cls>"));
                                                        if (A04.nextInt(100) == 0) {
                                                            eventBuilderMarkEventBuilder.annotate("StackTrace", C0EL.A00(C0EL.A01(th3), 2000));
                                                        }
                                                    }
                                                    A00(eventBuilderMarkEventBuilder, map);
                                                    eventBuilderMarkEventBuilder.setActionId((short) 3);
                                                    eventBuilderMarkEventBuilder.report();
                                                }
                                            }

                                            @Override // p000X.InterfaceC22950uI
                                            public int CJg(String str2, int i8) {
                                                if (A04.nextInt(i8) != 0) {
                                                    return -1;
                                                }
                                                int iIncrementAndGet = this.A03.incrementAndGet();
                                                this.A02.markerStart(21373447, iIncrementAndGet, "Category", str2);
                                                return iIncrementAndGet;
                                            }

                                            {
                                                this.A02 = c0zv;
                                            }

                                            @Override // p000X.InterfaceC22950uI
                                            public /* synthetic */ int CJf(String str2) {
                                                return CJg(str2, LocationComponentCompassEngine.SENSOR_DELAY_MICROS);
                                            }

                                            @Override // p000X.InterfaceC22950uI
                                            public void Cvv(String str2) {
                                                this.A01 = str2;
                                            }

                                            @Override // p000X.InterfaceC22950uI
                                            public void D3Y(long j2) {
                                                this.A00 = j2;
                                            }
                                        };
                                    }
                                    final C24320xZ c24320xZ = new C24320xZ(application2, c16390h0A012, c16390h0A01, c16390h0A013, c16390h0A014);
                                    c24310xYA01.A01 = c24320xZ;
                                    final boolean zA04 = EndToEnd.A04();
                                    C17S c17s = new C17S(5);
                                    final C24300xX c24300xX = C24300xX.A00;
                                    C17T c17t = new C17T(c24320xZ, 21);
                                    C18960nH.A0F("MessengerLacrimaConfig", "Using Lacrima AddOn Config");
                                    final C23030uQ c23030uQ = new C23030uQ();
                                    final C17T c17t2 = new C17T(c24310xYA01, 19);
                                    final C17T c17t3 = new C17T(c24310xYA01, 20);
                                    C24750yX.A0G(c24300xX, 5);
                                    AbstractC11170Te.A02("BasicAddOns.getAddOns", 1925882942);
                                    int iCJf = AbstractC23000uN.A00().CJf("BasicAddOns");
                                    try {
                                        ArrayList arrayList = new ArrayList();
                                        final C17T c17t4 = new C17T(c24320xZ, 17);
                                        C16390h0 c16390h0 = c24320xZ.A02;
                                        final C19260nm c19260nm = new C19260nm(application2, c16390h0.AA7);
                                        int i8 = AbstractC20300pb.A02;
                                        if (i8 > 0 && i8 < 100) {
                                            arrayList.add(new C21740sA(application2, c19260nm, c23030uQ, c24320xZ, c17t4, jA00, zA04));
                                        }
                                        arrayList.add(new InterfaceC21720s7(application2, c24320xZ, jA00) { // from class: X.0sd
                                            public final long A00;
                                            public final Application A01;
                                            public final C24320xZ A02;

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7l(C20970qr c20970qr, Integer num) {
                                                C24750yX.A0G(c20970qr, 1);
                                            }

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7m(C0r3 c0r3, C21710s6 c21710s6) throws Throwable {
                                                int i9;
                                                C20960qq c20960qqA04;
                                                boolean zA0Q = C24750yX.A0Q(0, c21710s6, c0r3);
                                                C22000sc c22000sc = new InterfaceC20940qo() { // from class: X.0sc
                                                    @Override // p000X.InterfaceC20940qo
                                                    public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                        C24750yX.A0G(c21070r1, 0);
                                                        InterfaceC12750aj c17t5 = c21070r1.A0h;
                                                        if (c17t5 == null) {
                                                            c17t5 = new C17T(c21070r1, 4);
                                                            c21070r1.A0h = c17t5;
                                                        }
                                                        return c17t5.get();
                                                    }
                                                };
                                                long j2 = this.A00;
                                                c0r3.A02 = j2;
                                                C24320xZ c24320xZ2 = this.A02;
                                                c0r3.A0O = zA0Q;
                                                Integer num = C0RG.A00;
                                                Application application3 = this.A01;
                                                C16390h0 c16390h02 = c24320xZ2.A02;
                                                boolean z3 = c16390h02.A4T;
                                                AbstractC11170Te.A02("Config.createStartupConfig", 779563253);
                                                try {
                                                    if (AbstractC19450o5.A00 != null) {
                                                        C18960nH.A0F("lacrima", "ErrorReportingDiagnosticData.setInstance already set.");
                                                    } else {
                                                        synchronized (C20100pG.class) {
                                                        }
                                                        AbstractC19310nr.A00();
                                                        C21550rq c21550rq = new Object() { // from class: X.0rq
                                                            public final /* synthetic */ Application A00;

                                                            public /* synthetic */ C21550rq(Application application32) {
                                                                application = application32;
                                                            }
                                                        };
                                                        if (!AbstractC19270nn.A01) {
                                                            AbstractC19270nn.A00 = c21550rq;
                                                            AbstractC19270nn.A01 = zA0Q;
                                                        }
                                                        AbstractC19450o5.A00 = new C21630ry();
                                                        synchronized (C20100pG.class) {
                                                        }
                                                        C20100pG.A01(AbstractC19630oQ.A3r);
                                                        C20100pG.A01(AbstractC19630oQ.A4S);
                                                        C20100pG.A01(AbstractC19630oQ.A4W);
                                                        C20100pG.A01(AbstractC19630oQ.A4e);
                                                        C20100pG.A01(AbstractC19630oQ.A5O);
                                                        C20100pG.A01(AbstractC19630oQ.A08);
                                                        C20100pG.A01(AbstractC19630oQ.A5v);
                                                        C20100pG.A01(AbstractC19630oQ.A5w);
                                                        C20100pG.A01(AbstractC19630oQ.A1q);
                                                        C20100pG.A01(AbstractC19630oQ.A6T);
                                                        C20100pG.A01(AbstractC19630oQ.A6W);
                                                        C20100pG.A01(AbstractC19630oQ.A0I);
                                                        C20100pG.A01(AbstractC19630oQ.A6x);
                                                        C20100pG.A01(AbstractC19630oQ.A7I);
                                                        C20100pG.A01(AbstractC19630oQ.A7V);
                                                        C20100pG.A01(AbstractC19630oQ.A7g);
                                                        C20100pG.A01(AbstractC19630oQ.A7v);
                                                        C20100pG.A01(AbstractC19630oQ.A7w);
                                                        C20100pG.A01(AbstractC19630oQ.A84);
                                                        C20100pG.A01(AbstractC19630oQ.A89);
                                                        C20100pG.A01(AbstractC19630oQ.A97);
                                                        C20100pG.A01(AbstractC19630oQ.A0f);
                                                        C20100pG.A01(AbstractC19630oQ.A9M);
                                                        C20100pG.A01(AbstractC19630oQ.A9N);
                                                        C20100pG.A01(AbstractC19630oQ.A9O);
                                                        C20100pG.A01(AbstractC19630oQ.A9y);
                                                        C20100pG.A01(AbstractC19630oQ.AAB);
                                                        C20100pG.A01(AbstractC19630oQ.AAC);
                                                        C20100pG.A01(AbstractC19630oQ.AAD);
                                                        C20100pG.A01(AbstractC19630oQ.AAE);
                                                        C20100pG.A01(AbstractC19630oQ.AAP);
                                                        C20100pG.A01(AbstractC19630oQ.AAW);
                                                        C20100pG.A01(AbstractC19630oQ.AAV);
                                                        C20100pG.A01(AbstractC19630oQ.AAU);
                                                        C20100pG.A01(AbstractC19630oQ.AAd);
                                                        C20100pG.A01(AbstractC19630oQ.AAf);
                                                    }
                                                    C20970qr c20970qr = new C20970qr(EnumC20980qs.A0x);
                                                    C20970qr.A02(c20970qr, 27);
                                                    C269117a c269117a = new C269117a(application32, 3);
                                                    EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                                                    c20970qr.A05(enumC20320pd, c269117a);
                                                    c20970qr.A05(enumC20320pd, new C17Z(26));
                                                    c20970qr.A05(enumC20320pd, new C17Z(35));
                                                    c20970qr.A05(enumC20320pd, z3 ? new C17Z(25) : null);
                                                    AbstractC11170Te.A00(372908909);
                                                    C20020p7 c20020p7 = new C20020p7();
                                                    c20020p7.A01 = num;
                                                    c20020p7.A00 = j2;
                                                    c20970qr.A04.A03.add(c20020p7);
                                                    c20970qr.A05(enumC20320pd, c22000sc);
                                                    c21710s6.A00(c20970qr, num);
                                                    C20970qr.A03(c20970qr, c0r3);
                                                    Integer num2 = C0RG.A06;
                                                    AbstractC11170Te.A02("Config.createBackgroundConfig", 99503965);
                                                    try {
                                                        C20970qr c20970qr2 = new C20970qr(EnumC20980qs.A0z);
                                                        c20970qr2.A00 = new C269117a(c24320xZ2, 2);
                                                        Integer num3 = C0RG.A01;
                                                        c20970qr2.A02 = num3;
                                                        AbstractC11170Te.A00(53795278);
                                                        c21710s6.A00(c20970qr2, num2);
                                                        C20960qq c20960qqA042 = null;
                                                        c20970qr2.A06(enumC20320pd, AbstractC21980sa.A00);
                                                        C20970qr.A03(c20970qr2, c0r3);
                                                        AbstractC11170Te.A02("Config.createNavigationConfig", -50655810);
                                                        try {
                                                            C20970qr c20970qr3 = new C20970qr(EnumC20980qs.A14);
                                                            C20970qr.A02(c20970qr3, 33);
                                                            AbstractC11170Te.A00(1235945011);
                                                            C20970qr.A03(c20970qr3, c0r3);
                                                            AbstractC11170Te.A02("Config.createAttributionIdConfig", -112814643);
                                                            try {
                                                                C20970qr c20970qr4 = new C20970qr(EnumC20980qs.A0y);
                                                                C20970qr.A02(c20970qr4, 34);
                                                                AbstractC11170Te.A00(-608784592);
                                                                C20970qr.A03(c20970qr4, c0r3);
                                                                final C21660s1 c21660s1 = new C21660s1();
                                                                synchronized (C19510oB.class) {
                                                                    C19510oB.A04 = c21660s1;
                                                                    if (C19510oB.A04 != null) {
                                                                        List list = C19510oB.A00;
                                                                        Iterator it = list.iterator();
                                                                        while (it.hasNext()) {
                                                                            it.next();
                                                                            C19510oB.A03.execute(new Runnable() { // from class: X.0o7
                                                                                public static final String __redex_internal_original_name = "GlobalAppState$$ExternalSyntheticLambda4";

                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    boolean z4 = C19510oB.A06;
                                                                                    throw AnonymousClass001.A0R("onInstanceSet");
                                                                                }
                                                                            });
                                                                        }
                                                                        list.clear();
                                                                    }
                                                                }
                                                                C0qG[] c0qGArr = {new C269917i(c21660s1, zA0Q ? 1 : 0)};
                                                                final boolean z4 = c16390h02.A3U;
                                                                final int i10 = c16390h02.A1J;
                                                                final boolean z5 = c16390h02.A3x;
                                                                final boolean z6 = c16390h02.AB7;
                                                                final boolean z7 = c16390h02.AB9;
                                                                AbstractC11170Te.A02("Config.createLifecycleConfig", -1511226249);
                                                                try {
                                                                    C21670s2.A00.add(c0qGArr[0]);
                                                                    C20970qr c20970qr5 = new C20970qr(EnumC20980qs.A13);
                                                                    c20970qr5.A00 = new InterfaceC20940qo() { // from class: X.0rv
                                                                        @Override // p000X.InterfaceC20940qo
                                                                        public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                                            InterfaceC12750aj interfaceC12750aj = c21070r1.A0K;
                                                                            InterfaceC12750aj interfaceC12750aj2 = c21070r1.A0U;
                                                                            if (c21070r1.A0X == null && c21070r1.A06 > 0 && c21070r1.A07()) {
                                                                                c21070r1.A0X = new C17T(c21070r1, 6);
                                                                            }
                                                                            InterfaceC12750aj interfaceC12750aj3 = c21070r1.A0X;
                                                                            Application application4 = c21070r1.A08;
                                                                            C0v3 c0v3A0D = AnonymousClass001.A0D(c21070r1);
                                                                            C19740oc c19740ocA0B = AnonymousClass001.A0B(c21070r1);
                                                                            C12430a1 c12430a1A00 = C12430a1.A00();
                                                                            InterfaceC20660qI interfaceC20660qI = new InterfaceC20660qI() { // from class: X.0rw
                                                                                @Override // p000X.InterfaceC20660qI
                                                                                public C20670qJ AIv(File file, int i11) {
                                                                                    try {
                                                                                        MLockedFile mLockedFile = new MLockedFile(file, i11);
                                                                                        mLockedFile.mlockBuffer();
                                                                                        return mLockedFile;
                                                                                    } catch (IOException e) {
                                                                                        AbstractC23000uN.A02("lacrima", "Failed to initialize mlocked file, using fallback", e).C3q("InitMLockedFile", e, null);
                                                                                        file.delete();
                                                                                        try {
                                                                                            return new C20670qJ(file, i11);
                                                                                        } catch (IOException e2) {
                                                                                            AbstractC23000uN.A02("lacrima", "Failed to initialize mapped file", e2).C3q("InitSimpleMappedFile", e2, null);
                                                                                            return null;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            };
                                                                            InterfaceC12750aj c17t5 = c21070r1.A0N;
                                                                            if (c17t5 == null) {
                                                                                c17t5 = new C17T(c21070r1, 5);
                                                                                c21070r1.A0N = c17t5;
                                                                            }
                                                                            C12460a5 c12460a5 = (C12460a5) c17t5.get();
                                                                            C269917i c269917i = new C269917i(this, 0);
                                                                            InterfaceC12750aj c17t6 = c21070r1.A0V;
                                                                            if (c17t6 == null) {
                                                                                c17t6 = new C17T(c21070r1, 10);
                                                                                c21070r1.A0V = c17t6;
                                                                            }
                                                                            RunnableC23440v6 runnableC23440v6 = (RunnableC23440v6) c17t6.get();
                                                                            InterfaceC19380ny interfaceC19380ny = interfaceC12750aj == null ? null : (InterfaceC19380ny) interfaceC12750aj.get();
                                                                            boolean z8 = z4;
                                                                            int i11 = i10;
                                                                            C22370tF c22370tF = new C22370tF();
                                                                            return new C22800u2(application4, c12430a1A00, c12460a5, interfaceC19380ny, c19740ocA0B, c269917i, interfaceC20660qI, interfaceC12750aj3 == null ? null : (C20910ql) interfaceC12750aj3.get(), interfaceC12750aj2 == null ? null : (C22140sq) interfaceC12750aj2.get(), c22370tF, c0v3A0D, runnableC23440v6, i11, z8, z5, z6, z7);
                                                                        }
                                                                    };
                                                                    c20970qr5.A02 = num;
                                                                    AbstractC11170Te.A00(-682924600);
                                                                    C20020p7 c20020p72 = new C20020p7();
                                                                    c20020p72.A01 = num3;
                                                                    c20020p72.A00 = j2;
                                                                    c20970qr5.A04.A03.add(c20020p72);
                                                                    c21710s6.A00(c20970qr5, num3);
                                                                    C20970qr.A03(c20970qr5, c0r3);
                                                                    AbstractC11170Te.A02("Config.createReportSourceConfig", -1686928486);
                                                                    try {
                                                                        C20970qr c20970qr6 = new C20970qr(EnumC20980qs.A0u);
                                                                        C20970qr.A02(c20970qr6, 24);
                                                                        c20970qr6.A02 = num;
                                                                        AbstractC11170Te.A00(-38200418);
                                                                        C20970qr.A03(c20970qr6, c0r3);
                                                                        AbstractC11170Te.A02("Config.createUserChangeConfig", 920242569);
                                                                        try {
                                                                            C20970qr c20970qr7 = new C20970qr(EnumC20980qs.A1B);
                                                                            C20970qr.A02(c20970qr7, 40);
                                                                            Integer num4 = C0RG.A0C;
                                                                            c20970qr7.A02 = num4;
                                                                            AbstractC11170Te.A00(-1295987272);
                                                                            c20970qr7.A05(enumC20320pd, c22000sc);
                                                                            C20970qr.A03(c20970qr7, c0r3);
                                                                            Integer num5 = C0RG.A02;
                                                                            boolean z8 = c16390h02.AAT;
                                                                            AbstractC11170Te.A02("Config.createLateStartupConfig", -1369060746);
                                                                            try {
                                                                                C20970qr c20970qr8 = new C20970qr(EnumC20980qs.A0U);
                                                                                C20970qr.A02(c20970qr8, 28);
                                                                                c20970qr8.A02 = num4;
                                                                                c20970qr8.A04.A08.add(new InterfaceC13230bV(application32, z8) { // from class: X.0pJ
                                                                                    public final Application A00;
                                                                                    public final boolean A01;

                                                                                    public static String[] A00() {
                                                                                        return Build.SUPPORTED_ABIS;
                                                                                    }

                                                                                    @Override // p000X.InterfaceC13230bV
                                                                                    public Integer B1V() {
                                                                                        return C0RG.A09;
                                                                                    }

                                                                                    @Override // p000X.InterfaceC13230bV
                                                                                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
                                                                                        String strA0c;
                                                                                        if (AbstractC20300pb.A01) {
                                                                                            ReportFieldString reportFieldString = AbstractC19630oQ.A6h;
                                                                                            String str2 = Build.TAGS;
                                                                                            String str3 = "true";
                                                                                            if (str2 == null || !str2.contains("test-keys")) {
                                                                                                try {
                                                                                                } catch (Exception e) {
                                                                                                    AbstractC23000uN.A00().C3q("SuperUserAPK", e, null);
                                                                                                }
                                                                                                if (!AnonymousClass001.A1V("/system/app/Superuser.apk")) {
                                                                                                    Map<String, String> map = System.getenv();
                                                                                                    if (map == null || (strA0c = AnonymousClass001.A0c("PATH", map)) == null) {
                                                                                                        str3 = "false";
                                                                                                    } else {
                                                                                                        for (String str4 : strA0c.split(":")) {
                                                                                                            try {
                                                                                                            } catch (Exception e2) {
                                                                                                                AbstractC23000uN.A00().C3q("SUBinInPath", e2, null);
                                                                                                            }
                                                                                                            if (AnonymousClass001.A1V(AbstractC10760Rg.A0Z(str4, "/su"))) {
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        str3 = "false";
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            c19700oY.A0A(reportFieldString, str3);
                                                                                            ReportFieldString reportFieldString2 = AbstractC19630oQ.A5h;
                                                                                            String string = Arrays.toString(A00());
                                                                                            int length = string.length();
                                                                                            if (length >= 2 && string.charAt(0) == '[' && string.charAt(length - 1) == ']') {
                                                                                                string = string.substring(1, length - 1);
                                                                                            }
                                                                                            c19700oY.A0A(reportFieldString2, string);
                                                                                            if (Build.VERSION.SDK_INT >= 29) {
                                                                                                c19700oY.A0A(AbstractC19630oQ.A67, AbstractC20120pI.A00());
                                                                                            }
                                                                                            ReportFieldString reportFieldString3 = AbstractC19630oQ.A59;
                                                                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                                                                            for (Field field : Build.class.getFields()) {
                                                                                                try {
                                                                                                } catch (Exception e3) {
                                                                                                    AbstractC23000uN.A00().C3q("ReflectUtilConst", e3, null);
                                                                                                    sbA0k.append(XplatRemoteAsset.UNKNOWN);
                                                                                                }
                                                                                                if (Modifier.isStatic(field.getModifiers())) {
                                                                                                    Object obj = field.get(null);
                                                                                                    sbA0k.append(field.getName());
                                                                                                    sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                                                                                                    if (obj instanceof Object[]) {
                                                                                                        AnonymousClass001.A1H(sbA0k, new JSONArray((Collection) Arrays.asList((Object[]) obj)));
                                                                                                    } else {
                                                                                                        AnonymousClass001.A1H(sbA0k, obj);
                                                                                                    }
                                                                                                    sbA0k.append("\n");
                                                                                                }
                                                                                            }
                                                                                            c19700oY.A0A(reportFieldString3, sbA0k.toString());
                                                                                            if (this.A01) {
                                                                                                ReportFieldString reportFieldString4 = AbstractC19630oQ.A6e;
                                                                                                String[] strArr = {"org.chromium.arc", "org.chromium.arc.device_management"};
                                                                                                PackageManager packageManager = this.A00.getPackageManager();
                                                                                                boolean z9 = false;
                                                                                                if (packageManager != null) {
                                                                                                    int i11 = 0;
                                                                                                    while (true) {
                                                                                                        if (packageManager.hasSystemFeature(strArr[i11])) {
                                                                                                            z9 = true;
                                                                                                            break;
                                                                                                        } else {
                                                                                                            i11++;
                                                                                                            if (i11 >= 2) {
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                c19700oY.A0A(reportFieldString4, Boolean.toString(z9));
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    {
                                                                                        this.A00 = application32;
                                                                                        this.A01 = z8;
                                                                                    }

                                                                                    @Override // p000X.InterfaceC13230bV
                                                                                    public /* synthetic */ boolean BRP(Integer num6) {
                                                                                        return false;
                                                                                    }
                                                                                });
                                                                                AbstractC11170Te.A01(c20970qr8, c0r3, c21710s6, num5, 1668492796);
                                                                                Integer num6 = C0RG.A03;
                                                                                AbstractC11170Te.A02("Config.createAfterStartupConfig", 147402321);
                                                                                try {
                                                                                    C20970qr c20970qr9 = new C20970qr(EnumC20980qs.A02);
                                                                                    C20970qr.A02(c20970qr9, 29);
                                                                                    c20970qr9.A02 = C0RG.A0N;
                                                                                    AbstractC11170Te.A01(c20970qr9, c0r3, c21710s6, num6, 589800820);
                                                                                    c0r3.A0P = c16390h02.A7J;
                                                                                    c0r3.A0J = c16390h02.A3B;
                                                                                    if (c16390h02.A6i) {
                                                                                        AbstractC11170Te.A02("Config.createForegroundTransitionConfig", -614438906);
                                                                                        try {
                                                                                            C20970qr c20970qr10 = new C20970qr(EnumC20980qs.A11);
                                                                                            C20970qr.A02(c20970qr10, 31);
                                                                                            c20970qr10.A02 = num4;
                                                                                            c20970qr10.A04.A03.add(new C19920ow());
                                                                                            AbstractC11170Te.A00(60948993);
                                                                                            c20960qqA04 = c20970qr10.A04();
                                                                                        } catch (Throwable th3) {
                                                                                            th = th3;
                                                                                            i9 = -1292744503;
                                                                                            AbstractC11170Te.A00(i9);
                                                                                            throw th;
                                                                                        }
                                                                                    } else {
                                                                                        c20960qqA04 = null;
                                                                                    }
                                                                                    c0r3.A02(c20960qqA04);
                                                                                    if (c16390h02.A6U) {
                                                                                        AbstractC11170Te.A02("Config.createCustomDataConfig", -1650582491);
                                                                                        try {
                                                                                            C20970qr c20970qr11 = new C20970qr(EnumC20980qs.A10);
                                                                                            C20970qr.A02(c20970qr11, 30);
                                                                                            c20970qr11.A02 = num4;
                                                                                            c20970qr11.A04.A08.add(C20100pG.A00());
                                                                                            AbstractC11170Te.A00(460802518);
                                                                                            c20960qqA042 = c20970qr11.A04();
                                                                                        } catch (Throwable th4) {
                                                                                            th = th4;
                                                                                            i9 = 1503342913;
                                                                                            AbstractC11170Te.A00(i9);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    c0r3.A02(c20960qqA042);
                                                                                } catch (Throwable th5) {
                                                                                    th = th5;
                                                                                    i9 = -670600317;
                                                                                }
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                                i9 = 1643328461;
                                                                            }
                                                                        } catch (Throwable th7) {
                                                                            th = th7;
                                                                            i9 = -76992389;
                                                                        }
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        i9 = 884009741;
                                                                    }
                                                                } catch (Throwable th9) {
                                                                    th = th9;
                                                                    i9 = 2023484981;
                                                                }
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                i9 = -1595223377;
                                                            }
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            i9 = -1979981630;
                                                        }
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        i9 = -1730712266;
                                                    }
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    i9 = 1809296511;
                                                }
                                            }

                                            {
                                                this.A01 = application2;
                                                this.A00 = jA00;
                                                this.A02 = c24320xZ;
                                            }
                                        });
                                        final boolean z3 = c16390h0.A94;
                                        final int i9 = c16390h0.A0H;
                                        final boolean z4 = c16390h0.AAo;
                                        arrayList.add(new InterfaceC21720s7(application2, c23030uQ, c24300xX, c17t4, i9, z3, z4) { // from class: X.0sh
                                            public final int A00;
                                            public final Application A01;
                                            public final C23030uQ A02;
                                            public final C24300xX A03;
                                            public final InterfaceC12750aj A04;
                                            public final boolean A05;
                                            public final boolean A06;

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7l(C20970qr c20970qr, Integer num) {
                                                C24750yX.A0G(c20970qr, 1);
                                            }

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7m(C0r3 c0r3, C21710s6 c21710s6) throws Throwable {
                                                int i10;
                                                Integer num;
                                                InterfaceC12750aj interfaceC12750aj;
                                                boolean zA0V = C24750yX.A0V(c21710s6, c0r3);
                                                final C22040sg c22040sg = new InterfaceC22030sf() { // from class: X.0sg
                                                };
                                                Integer num2 = C0RG.A0C;
                                                Application application3 = this.A01;
                                                final boolean z5 = !this.A05;
                                                final int i11 = this.A00;
                                                final C24300xX c24300xX2 = this.A03;
                                                final InterfaceC22030sf interfaceC22030sf = C22690tn.A07;
                                                C23030uQ c23030uQ2 = this.A06 ? this.A02 : null;
                                                C17000jT.A00();
                                                AbstractC11170Te.A02("Config.createJavaDetectionConfig", 1735141969);
                                                try {
                                                    C20970qr c20970qr = new C20970qr(EnumC20980qs.A0Q);
                                                    c20970qr.A00 = new InterfaceC20940qo() { // from class: X.0rb
                                                        @Override // p000X.InterfaceC20940qo
                                                        public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                            C0v3 c0v3A0D = AnonymousClass001.A0D(c21070r1);
                                                            C19740oc c19740ocA0B = AnonymousClass001.A0B(c21070r1);
                                                            boolean z6 = z5;
                                                            int i12 = i11;
                                                            return new C22690tn(c19740ocA0B, c22040sg, interfaceC22030sf, c0v3A0D, c24300xX2, i12, z6);
                                                        }
                                                    };
                                                    Integer num3 = C0RG.A00;
                                                    c20970qr.A02 = num3;
                                                    C17Z c17z = new C17Z(7);
                                                    EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                                                    c20970qr.A05(enumC20320pd, c17z);
                                                    C19930ox c19930ox = new C19930ox();
                                                    C20930qn c20930qn = c20970qr.A04;
                                                    List list = c20930qn.A03;
                                                    list.add(c19930ox);
                                                    c20930qn.A08.add(new InterfaceC13230bV(application3) { // from class: X.0pS
                                                        public static final String[] A01 = {"android.permission.READ_CALENDAR", "android.permission.CAMERA", "android.permission.READ_CONTACTS", "android.permission.ACCESS_FINE_LOCATION", "android.permission.RECORD_AUDIO", "android.permission.READ_PHONE_STATE", "android.permission.BODY_SENSORS", "android.permission.SEND_SMS", "android.permission.READ_EXTERNAL_STORAGE"};
                                                        public final Application A00;

                                                        @Override // p000X.InterfaceC13230bV
                                                        public Integer B1V() {
                                                            return C0RG.A0W;
                                                        }

                                                        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                                        /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
                                                        /* JADX WARN: Removed duplicated region for block: B:46:0x00a2  */
                                                        /* JADX WARN: Removed duplicated region for block: B:55:0x00c0  */
                                                        /* JADX WARN: Removed duplicated region for block: B:59:0x00cc  */
                                                        /* JADX WARN: Removed duplicated region for block: B:63:0x00d8  */
                                                        /* JADX WARN: Removed duplicated region for block: B:67:0x00e4  */
                                                        /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
                                                        @Override // p000X.InterfaceC13230bV
                                                        /*
                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                        */
                                                        public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd2) throws JSONException {
                                                            String str2;
                                                            String str3;
                                                            String str4;
                                                            String str5;
                                                            String strA0W;
                                                            String str6;
                                                            String str7;
                                                            ReportFieldString reportFieldString = AbstractC19630oQ.A9q;
                                                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                            int i12 = 0;
                                                            while (true) {
                                                                String[] strArr = A01;
                                                                if (i12 >= 9) {
                                                                    c19700oY.A0A(reportFieldString, jSONObjectA15.toString());
                                                                    return;
                                                                }
                                                                String str8 = strArr[i12];
                                                                switch (str8.hashCode()) {
                                                                    case -2062386608:
                                                                        str2 = "android.permission.READ_SMS";
                                                                        if (!str8.equals(str2)) {
                                                                            strA0W = "android.permission-group.SMS";
                                                                            break;
                                                                        } else {
                                                                            strA0W = "";
                                                                            break;
                                                                        }
                                                                    case -1928411001:
                                                                        str3 = "android.permission.READ_CALENDAR";
                                                                        if (!str8.equals(str3)) {
                                                                            strA0W = "android.permission-group.CALENDAR";
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case -1921431796:
                                                                        str4 = "android.permission.READ_CALL_LOG";
                                                                        if (str8.equals(str4)) {
                                                                            strA0W = "android.permission-group.PHONE";
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case -1888586689:
                                                                        str5 = "android.permission.ACCESS_FINE_LOCATION";
                                                                        if (!str8.equals(str5)) {
                                                                            strA0W = "android.permission-group.LOCATION";
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case -1479758289:
                                                                        str2 = "android.permission.RECEIVE_WAP_PUSH";
                                                                        if (!str8.equals(str2)) {
                                                                        }
                                                                        break;
                                                                    case -1238066820:
                                                                        if (str8.equals("android.permission.BODY_SENSORS")) {
                                                                            strA0W = "android.permission-group.SENSORS";
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case -895673731:
                                                                        str2 = "android.permission.RECEIVE_SMS";
                                                                        if (!str8.equals(str2)) {
                                                                        }
                                                                        break;
                                                                    case -406040016:
                                                                        str6 = "android.permission.READ_EXTERNAL_STORAGE";
                                                                        if (!str8.equals(str6)) {
                                                                            strA0W = "android.permission-group.STORAGE";
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case -63024214:
                                                                        str5 = "android.permission.ACCESS_COARSE_LOCATION";
                                                                        if (!str8.equals(str5)) {
                                                                        }
                                                                        break;
                                                                    case -5573545:
                                                                        str4 = "android.permission.READ_PHONE_STATE";
                                                                        if (str8.equals(str4)) {
                                                                        }
                                                                        break;
                                                                    case 52602690:
                                                                        str2 = "android.permission.SEND_SMS";
                                                                        if (!str8.equals(str2)) {
                                                                        }
                                                                        break;
                                                                    case 112197485:
                                                                        str4 = "android.permission.CALL_PHONE";
                                                                        if (str8.equals(str4)) {
                                                                        }
                                                                        break;
                                                                    case 214526995:
                                                                        str7 = "android.permission.WRITE_CONTACTS";
                                                                        if (str8.equals(str7)) {
                                                                            strA0W = "android.permission-group.CONTACTS";
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 463403621:
                                                                        if (str8.equals("android.permission.CAMERA")) {
                                                                            strA0W = "android.permission-group.CAMERA";
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 603653886:
                                                                        str3 = "android.permission.WRITE_CALENDAR";
                                                                        if (!str8.equals(str3)) {
                                                                        }
                                                                        break;
                                                                    case 610633091:
                                                                        str4 = "android.permission.WRITE_CALL_LOG";
                                                                        if (str8.equals(str4)) {
                                                                        }
                                                                        break;
                                                                    case 784519842:
                                                                        str4 = "android.permission.USE_SIP";
                                                                        if (str8.equals(str4)) {
                                                                        }
                                                                        break;
                                                                    case 952819282:
                                                                        str4 = "android.permission.PROCESS_OUTGOING_CALLS";
                                                                        if (str8.equals(str4)) {
                                                                        }
                                                                        break;
                                                                    case 1271781903:
                                                                        str7 = "android.permission.GET_ACCOUNTS";
                                                                        if (str8.equals(str7)) {
                                                                        }
                                                                        break;
                                                                    case 1365911975:
                                                                        str6 = "android.permission.WRITE_EXTERNAL_STORAGE";
                                                                        if (!str8.equals(str6)) {
                                                                        }
                                                                        break;
                                                                    case 1831139720:
                                                                        if (str8.equals("android.permission.RECORD_AUDIO")) {
                                                                            strA0W = "android.permission-group.MICROPHONE";
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 1977429404:
                                                                        str7 = "android.permission.READ_CONTACTS";
                                                                        if (str8.equals(str7)) {
                                                                        }
                                                                        break;
                                                                    case 2133799037:
                                                                        str4 = "com.android.voicemail.permission.ADD_VOICEMAIL";
                                                                        if (str8.equals(str4)) {
                                                                        }
                                                                        break;
                                                                }
                                                                int iLastIndexOf = strA0W.lastIndexOf(46);
                                                                if (iLastIndexOf >= 0) {
                                                                    strA0W = AnonymousClass001.A0W(iLastIndexOf, strA0W);
                                                                }
                                                                boolean z6 = false;
                                                                try {
                                                                    if (this.A00.checkCallingOrSelfPermission(strArr[i12]) == 0) {
                                                                        z6 = true;
                                                                    }
                                                                } catch (Exception e) {
                                                                    AbstractC23000uN.A00().C3q("IsPermGranted", e, null);
                                                                }
                                                                try {
                                                                    jSONObjectA15.put(strA0W, z6);
                                                                } catch (JSONException e2) {
                                                                    C18960nH.A0Q("lacrima", e2, "Caught JSONException");
                                                                    AbstractC23000uN.A00().C3q("AppGrantedPerm", e2, null);
                                                                }
                                                                i12++;
                                                            }
                                                        }

                                                        {
                                                            this.A00 = application3;
                                                        }

                                                        @Override // p000X.InterfaceC13230bV
                                                        public /* synthetic */ boolean BRP(Integer num4) {
                                                            return false;
                                                        }
                                                    });
                                                    list.add(new C20030p8());
                                                    if (c23030uQ2 != null) {
                                                        C20970qr.A00(application3, c20970qr, c23030uQ2, 6);
                                                    }
                                                    AbstractC11170Te.A01(c20970qr, c0r3, c21710s6, num2, -1948709750);
                                                    Integer num4 = C0RG.A15;
                                                    C23030uQ c23030uQ3 = this.A02;
                                                    C22020se c22020se = new Object() { // from class: X.0se
                                                        public C22020se() {
                                                        }
                                                    };
                                                    AbstractC11170Te.A02("Config.createJavaAppDeathConfig", -976839389);
                                                    try {
                                                        C20970qr c20970qr2 = new C20970qr(EnumC20980qs.A0R);
                                                        c20970qr2.A00 = new C269417d(c22020se, c24300xX2);
                                                        c20970qr2.A02 = num2;
                                                        c20970qr2.A01 = new C269117a(c23030uQ3, zA0V ? 1 : 0);
                                                        c20970qr2.A05(enumC20320pd, new C17Z(10));
                                                        c20970qr2.A04.A03.add(new C19930ox());
                                                        AbstractC11170Te.A01(c20970qr2, c0r3, c21710s6, num4, -1615734674);
                                                        num = C0RG.A0N;
                                                        interfaceC12750aj = this.A04;
                                                        AbstractC11170Te.A02("Config.createJavaAppDeathConfig", 1269601453);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        i10 = 1774241812;
                                                    }
                                                    try {
                                                        C20970qr c20970qr3 = new C20970qr(EnumC20980qs.A0S);
                                                        c20970qr3.A00 = new C269317c(interfaceC12750aj, i11, 3, z5);
                                                        c20970qr3.A02 = num3;
                                                        c20970qr3.A03 = zA0V;
                                                        C20970qr.A01(enumC20320pd, c20970qr3, 9);
                                                        C20970qr.A01(enumC20320pd, c20970qr3, 8);
                                                        C20970qr.A00(application3, c20970qr3, c23030uQ3, 7);
                                                        AbstractC11170Te.A01(c20970qr3, c0r3, c21710s6, num, 768702343);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        i10 = -1951247458;
                                                        AbstractC11170Te.A00(i10);
                                                        throw th;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    i10 = -1650361492;
                                                }
                                            }

                                            {
                                                this.A01 = application2;
                                                this.A03 = c24300xX;
                                                this.A02 = c23030uQ;
                                                this.A04 = c17t4;
                                                this.A05 = z3;
                                                this.A00 = i9;
                                                this.A06 = z4;
                                            }
                                        });
                                        if (c16390h0.A9C) {
                                            arrayList.add(new InterfaceC21720s7(application2, c19260nm, c23030uQ, c24320xZ, c17t4, zA04) { // from class: X.0tC
                                                public final C24320xZ A00;
                                                public final Application A01;
                                                public final C19260nm A02;
                                                public final InterfaceC20940qo A03 = new C269117a(this, 16);
                                                public final C23030uQ A04;
                                                public final InterfaceC12750aj A05;
                                                public final boolean A06;

                                                @Override // p000X.InterfaceC21720s7
                                                public void A7l(C20970qr c20970qr, Integer num) {
                                                    C24750yX.A0G(num, 0);
                                                    C24750yX.A0G(c20970qr, 1);
                                                    if (num == C0RG.A1O) {
                                                        c20970qr.A05(EnumC20320pd.LARGE_REPORT, this.A03);
                                                    }
                                                }

                                                @Override // p000X.InterfaceC21720s7
                                                public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
                                                    boolean zA0V = C24750yX.A0V(c21710s6, c0r3);
                                                    Integer num = C0RG.A1O;
                                                    Application application3 = this.A01;
                                                    boolean z5 = this.A06;
                                                    C24320xZ c24320xZ2 = this.A00;
                                                    C23030uQ c23030uQ2 = this.A04;
                                                    InterfaceC12750aj interfaceC12750aj = this.A05;
                                                    C19260nm c19260nm2 = this.A02;
                                                    C16390h0 c16390h02 = c24320xZ2.A02;
                                                    boolean z6 = !c16390h02.A8z;
                                                    int i10 = c16390h02.A0A;
                                                    boolean z7 = !c16390h02.A90;
                                                    int i11 = c16390h02.A0D;
                                                    boolean z8 = !c16390h02.A9K;
                                                    int i12 = c16390h02.A1Z;
                                                    boolean zA1N = AnonymousClass001.A1N(c16390h02.A6O ? 1 : 0);
                                                    AbstractC11170Te.A02("Config.createUnexplainedConfig", -1715937888);
                                                    try {
                                                        C20970qr c20970qr = new C20970qr(EnumC20980qs.A19);
                                                        c20970qr.A00 = new C269617f(c19260nm2, interfaceC12750aj, i10, i11, i12, zA0V ? 1 : 0, z6, z7, z8, z5);
                                                        c20970qr.A02 = zA1N ? C0RG.A01 : C0RG.A00;
                                                        C17Z c17z = new C17Z(39);
                                                        EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                                                        c20970qr.A06(enumC20320pd, c17z);
                                                        C20970qr.A01(enumC20320pd, c20970qr, 38);
                                                        C20970qr.A01(enumC20320pd, c20970qr, 36);
                                                        C20970qr.A01(enumC20320pd, c20970qr, 37);
                                                        C20970qr.A00(application3, c20970qr, c23030uQ2, 10);
                                                        AbstractC11170Te.A01(c20970qr, c0r3, c21710s6, num, 2025310084);
                                                    } catch (Throwable th3) {
                                                        AbstractC11170Te.A00(1978842943);
                                                        throw th3;
                                                    }
                                                }

                                                {
                                                    this.A01 = application2;
                                                    this.A06 = zA04;
                                                    this.A00 = c24320xZ;
                                                    this.A04 = c23030uQ;
                                                    this.A05 = c17t4;
                                                    this.A02 = c19260nm;
                                                }
                                            });
                                        }
                                        final boolean z5 = c16390h0.A9h;
                                        final boolean z6 = c16390h0.ABb;
                                        arrayList.add(new InterfaceC21720s7(application2, c23030uQ, c24320xZ, c17t4, c17t2, c17t3, z5, z6) { // from class: X.0st
                                            public final Application A00;
                                            public final C23030uQ A01;
                                            public final C24320xZ A02;
                                            public final InterfaceC12750aj A03;
                                            public final InterfaceC12750aj A04;
                                            public final InterfaceC12750aj A05;
                                            public final boolean A06;
                                            public final boolean A07;

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7l(C20970qr c20970qr, Integer num) {
                                                C24750yX.A0G(c20970qr, 1);
                                            }

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
                                                boolean zA0Q = C24750yX.A0Q(0, c21710s6, c0r3);
                                                C22150sr c22150sr = new InterfaceC20940qo() { // from class: X.0sr
                                                    @Override // p000X.InterfaceC20940qo
                                                    public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                        C24750yX.A0G(c21070r1, 0);
                                                        File fileA03 = c21070r1.A05().A03("");
                                                        if (fileA03 == null) {
                                                            return null;
                                                        }
                                                        Application application3 = c21070r1.A08;
                                                        C20070pD c20070pD = new C20070pD();
                                                        c20070pD.A00 = application3;
                                                        c20070pD.A01 = fileA03;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        return c20070pD;
                                                    }
                                                };
                                                C22160ss c22160ss = new InterfaceC20940qo() { // from class: X.0ss
                                                    @Override // p000X.InterfaceC20940qo
                                                    public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                        C24750yX.A0G(c21070r1, 0);
                                                        File fileA03 = c21070r1.A05().A03("");
                                                        if (fileA03 == null) {
                                                            return null;
                                                        }
                                                        C20010p5 c20010p5 = new C20010p5();
                                                        c20010p5.A00 = fileA03;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        return c20010p5;
                                                    }
                                                };
                                                C18F c18f = new Random().nextInt(10) == 0 ? new C18F(9) : null;
                                                c0r3.A0D = new C17S(2);
                                                final Application application3 = this.A00;
                                                final InterfaceC12750aj interfaceC12750aj = this.A04;
                                                final InterfaceC12750aj interfaceC12750aj2 = this.A05;
                                                final boolean z7 = this.A06;
                                                final boolean z8 = this.A07;
                                                c0r3.A02(new InterfaceC20950qp() { // from class: X.0rg
                                                    @Override // p000X.InterfaceC20950qp
                                                    public EnumC20980qs B1U() {
                                                        return EnumC20980qs.A0A;
                                                    }

                                                    @Override // p000X.InterfaceC20950qp
                                                    public Integer BOa() {
                                                        return C0RG.A01;
                                                    }

                                                    @Override // p000X.InterfaceC20950qp
                                                    public void BTN(C21070r1 c21070r1) {
                                                        String absolutePath;
                                                        AbstractC11170Te.A02("BreakpadManager.start", 1212468995);
                                                        try {
                                                            String strA002 = InterfaceC12750aj.A00(c21070r1.A0d);
                                                            if (z7) {
                                                                C0v3 c0v3A0D = AnonymousClass001.A0D(c21070r1);
                                                                File fileA02 = c0v3A0D.A05;
                                                                if (fileA02 == null) {
                                                                    fileA02 = c0v3A0D.A02();
                                                                }
                                                                absolutePath = AnonymousClass001.A0F(fileA02, "crash_time_logcat.txt").getAbsolutePath();
                                                            } else {
                                                                absolutePath = null;
                                                            }
                                                            Application application4 = application3;
                                                            BreakpadManager.start(application4, ((Long) interfaceC12750aj.get()).longValue(), 1536000, strA002, absolutePath, z8);
                                                            BreakpadManager.setCustomData(AbstractC19630oQ.A4p.name, strA002, new Object[0]);
                                                            BreakpadManager.ensureLoadLibrary();
                                                            if ((BreakpadManager.nativeGetMinidumpFlags() & 416) == 0 && AnonymousClass001.A1U(interfaceC12750aj2.get())) {
                                                                BreakpadManager.enableCoreDumping(application4);
                                                            }
                                                            AbstractC11170Te.A00(-886888904);
                                                        } catch (Throwable th3) {
                                                            AbstractC11170Te.A00(-1114995470);
                                                            throw th3;
                                                        }
                                                    }
                                                });
                                                C0r3.A00(c0r3, 7);
                                                C24320xZ c24320xZ2 = this.A02;
                                                c0r3.A02(new C18H(application3, zA0Q ? 1 : 0));
                                                Integer num = C0RG.A0Y;
                                                C23030uQ c23030uQ2 = this.A01;
                                                InterfaceC12750aj interfaceC12750aj3 = this.A03;
                                                C16390h0 c16390h02 = c24320xZ2.A02;
                                                boolean z9 = !c16390h02.A98;
                                                int i10 = c16390h02.A0K;
                                                C20970qr c20970qr = new C20970qr(EnumC20980qs.A0f);
                                                c20970qr.A00 = new C269517e(application3, interfaceC12750aj3, i10, zA0Q ? 1 : 0, z9);
                                                c20970qr.A02 = C0RG.A01;
                                                C17Z c17z = new C17Z(22);
                                                EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                                                c20970qr.A06(enumC20320pd, c17z);
                                                C20970qr.A01(enumC20320pd, c20970qr, 21);
                                                C20970qr.A01(enumC20320pd, c20970qr, 19);
                                                C20970qr.A01(enumC20320pd, c20970qr, 20);
                                                C20970qr.A00(application3, c20970qr, c23030uQ2, 9);
                                                c20970qr.A06(EnumC20320pd.LARGE_REPORT, c22150sr);
                                                c20970qr.A06(enumC20320pd, c22160ss);
                                                c20970qr.A04.A06.add(new C17Z(23));
                                                c21710s6.A00(c20970qr, num);
                                                C20970qr.A03(c20970qr, c0r3);
                                                C0r3.A00(c0r3, 0);
                                                c0r3.A02(new C21430rd());
                                                c0r3.A02(c16390h02.A7j ? new C18F(8) : null);
                                                c0r3.A02(c18f);
                                                C21670s2.A00.add(new C269817h(zA0Q ? 1 : 0));
                                            }

                                            {
                                                this.A00 = application2;
                                                this.A02 = c24320xZ;
                                                this.A01 = c23030uQ;
                                                this.A03 = c17t4;
                                                this.A04 = c17t2;
                                                this.A05 = c17t3;
                                                this.A06 = z5;
                                                this.A07 = z6;
                                            }
                                        });
                                        arrayList.add(new InterfaceC21720s7(application2, c23030uQ, c24320xZ, c17t4) { // from class: X.0s8
                                            public final Application A00;
                                            public final C23030uQ A01;
                                            public final C24320xZ A02;
                                            public final InterfaceC12750aj A03;

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7l(C20970qr c20970qr, Integer num) {
                                                C24750yX.A0G(c20970qr, 1);
                                            }

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7m(C0r3 c0r3, C21710s6 c21710s6) throws Throwable {
                                                int i10;
                                                boolean zA0Q = C24750yX.A0Q(0, c21710s6, c0r3);
                                                final C24320xZ c24320xZ2 = this.A02;
                                                C16390h0 c16390h02 = c24320xZ2.A02;
                                                if (!c16390h02.A8o) {
                                                    Integer num = C0RG.A0u;
                                                    Application application3 = this.A00;
                                                    C23030uQ c23030uQ2 = this.A01;
                                                    InterfaceC12750aj interfaceC12750aj = this.A03;
                                                    boolean z7 = !c16390h02.A8s;
                                                    int i11 = c16390h02.A07;
                                                    AbstractC11170Te.A02("Config.createAnrAppDeathConfig", -533712964);
                                                    C20970qr c20970qr = new C20970qr(EnumC20980qs.A05);
                                                    c20970qr.A00 = new C269317c(interfaceC12750aj, i11, 0, z7);
                                                    c20970qr.A02 = C0RG.A01;
                                                    C17Z c17z = new C17Z(2);
                                                    EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                                                    c20970qr.A06(enumC20320pd, c17z);
                                                    C20970qr.A01(enumC20320pd, c20970qr, 0);
                                                    C20970qr.A01(enumC20320pd, c20970qr, zA0Q ? 1 : 0);
                                                    C20970qr.A00(application3, c20970qr, c23030uQ2, 0);
                                                    AbstractC11170Te.A01(c20970qr, c0r3, c21710s6, num, 934451884);
                                                    C21670s2.A00.add(new C269817h(0));
                                                    return;
                                                }
                                                Integer num2 = C0RG.A0j;
                                                final Application application4 = this.A00;
                                                C23030uQ c23030uQ3 = this.A01;
                                                final boolean z8 = c16390h02.A5l;
                                                final boolean z9 = !c16390h02.A8s;
                                                final int i12 = c16390h02.A07;
                                                final boolean z10 = c16390h02.A5x;
                                                final boolean z11 = c16390h02.A5p;
                                                final boolean z12 = c16390h02.A5h;
                                                final boolean z13 = c16390h02.A5t;
                                                final boolean z14 = c16390h02.A8Y;
                                                AbstractC11170Te.A02("Config.createAnrConfig", -1470673225);
                                                try {
                                                    C20970qr c20970qr2 = new C20970qr(EnumC20980qs.A04);
                                                    c20970qr2.A00 = new InterfaceC20940qo() { // from class: X.0rR
                                                        @Override // p000X.InterfaceC20940qo
                                                        public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                            InterfaceC19420o2 interfaceC19420o2 = new InterfaceC19420o2(c21070r1, this) { // from class: X.0rQ
                                                                public InterfaceC19420o2 A00;
                                                                public final C19740oc A01;
                                                                public final /* synthetic */ C21070r1 A02;
                                                                public final /* synthetic */ C21310rR A03;

                                                                private synchronized InterfaceC19420o2 A00() {
                                                                    C22800u2 c22800u2A0C;
                                                                    if (this.A00 == null && (c22800u2A0C = AnonymousClass001.A0C(this.A01)) != null) {
                                                                        this.A00 = c22800u2A0C.A09;
                                                                    }
                                                                    return this.A00;
                                                                }

                                                                {
                                                                    this.A03 = this;
                                                                    this.A02 = c21070r1;
                                                                    this.A01 = c21070r1.A04();
                                                                }

                                                                @Override // p000X.InterfaceC19420o2
                                                                public void CMV() {
                                                                    InterfaceC19420o2 interfaceC19420o22;
                                                                    C21660s1 c21660s1 = C19510oB.A04;
                                                                    if (c21660s1 != null && (interfaceC19420o22 = c21660s1.A0B) != null) {
                                                                        interfaceC19420o22.CMV();
                                                                    }
                                                                    InterfaceC19420o2 interfaceC19420o2A00 = A00();
                                                                    if (interfaceC19420o2A00 != null) {
                                                                        interfaceC19420o2A00.CMV();
                                                                    }
                                                                }

                                                                @Override // p000X.InterfaceC19420o2
                                                                public void CMW() {
                                                                    InterfaceC19420o2 interfaceC19420o22;
                                                                    C21660s1 c21660s1 = C19510oB.A04;
                                                                    if (c21660s1 != null && (interfaceC19420o22 = c21660s1.A0B) != null) {
                                                                        interfaceC19420o22.CMW();
                                                                    }
                                                                    InterfaceC19420o2 interfaceC19420o2A00 = A00();
                                                                    if (interfaceC19420o2A00 != null) {
                                                                        interfaceC19420o2A00.CMW();
                                                                    }
                                                                }

                                                                @Override // p000X.InterfaceC19420o2
                                                                public void CUY() {
                                                                    InterfaceC19420o2 interfaceC19420o22;
                                                                    C21660s1 c21660s1 = C19510oB.A04;
                                                                    if (c21660s1 != null && (interfaceC19420o22 = c21660s1.A0B) != null) {
                                                                        interfaceC19420o22.CUY();
                                                                    }
                                                                    InterfaceC19420o2 interfaceC19420o2A00 = A00();
                                                                    if (interfaceC19420o2A00 != null) {
                                                                        interfaceC19420o2A00.CUY();
                                                                    }
                                                                }

                                                                @Override // p000X.InterfaceC19420o2
                                                                public void CUZ() {
                                                                    InterfaceC19420o2 interfaceC19420o22;
                                                                    C21660s1 c21660s1 = C19510oB.A04;
                                                                    if (c21660s1 != null && (interfaceC19420o22 = c21660s1.A0B) != null) {
                                                                        interfaceC19420o22.CUZ();
                                                                    }
                                                                    InterfaceC19420o2 interfaceC19420o2A00 = A00();
                                                                    if (interfaceC19420o2A00 != null) {
                                                                        interfaceC19420o2A00.CUZ();
                                                                    }
                                                                }
                                                            };
                                                            C0v3 c0v3A05 = c21070r1.A05();
                                                            C19740oc c19740ocA04 = c21070r1.A04();
                                                            Application application5 = application4;
                                                            boolean z15 = z8;
                                                            boolean z16 = z10;
                                                            boolean z17 = z11;
                                                            boolean z18 = z12;
                                                            boolean z19 = z13;
                                                            boolean z20 = z14;
                                                            C059803w c059803w = new C059803w();
                                                            c059803w.A02 = application5;
                                                            c059803w.A09 = z15;
                                                            c059803w.A07 = z16;
                                                            c059803w.A05 = z17;
                                                            c059803w.A04 = z18;
                                                            c059803w.A06 = z19;
                                                            c059803w.A03 = interfaceC19420o2;
                                                            c059803w.A08 = z20;
                                                            c059803w.A01 = HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
                                                            c059803w.A00 = 500;
                                                            c059803w.A0A = true;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            String strA01 = InterfaceC12750aj.A01(c21070r1.A0O);
                                                            boolean z21 = z9;
                                                            int i13 = i12;
                                                            return new C059903x(new C21010qv(c21070r1, true), c19740ocA04, c059803w, c0v3A05, strA01, c21070r1.A0g, c21070r1.A0J, c21070r1.A0I, i13, z21, z15);
                                                        }
                                                    };
                                                    c20970qr2.A02 = C0RG.A0C;
                                                    C17Z c17z2 = new C17Z(4);
                                                    EnumC20320pd enumC20320pd2 = EnumC20320pd.CRITICAL_REPORT;
                                                    c20970qr2.A05(enumC20320pd2, c17z2);
                                                    C19930ox c19930ox = new C19930ox();
                                                    List list = c20970qr2.A04.A03;
                                                    list.add(c19930ox);
                                                    list.add(new C20030p8());
                                                    c20970qr2.A05(enumC20320pd2, new C17Z(3));
                                                    C20970qr.A00(application4, c20970qr2, c23030uQ3, zA0Q ? 1 : 0);
                                                    AbstractC11170Te.A01(c20970qr2, c0r3, c21710s6, num2, 272506066);
                                                    Integer num3 = C0RG.A0u;
                                                    Application application32 = this.A00;
                                                    C23030uQ c23030uQ22 = this.A01;
                                                    InterfaceC12750aj interfaceC12750aj2 = this.A03;
                                                    boolean z72 = !c16390h02.A8s;
                                                    int i112 = c16390h02.A07;
                                                    AbstractC11170Te.A02("Config.createAnrAppDeathConfig", -533712964);
                                                    try {
                                                        C20970qr c20970qr3 = new C20970qr(EnumC20980qs.A05);
                                                        c20970qr3.A00 = new C269317c(interfaceC12750aj2, i112, 0, z72);
                                                        c20970qr3.A02 = C0RG.A01;
                                                        C17Z c17z3 = new C17Z(2);
                                                        EnumC20320pd enumC20320pd3 = EnumC20320pd.CRITICAL_REPORT;
                                                        c20970qr3.A06(enumC20320pd3, c17z3);
                                                        C20970qr.A01(enumC20320pd3, c20970qr3, 0);
                                                        C20970qr.A01(enumC20320pd3, c20970qr3, zA0Q ? 1 : 0);
                                                        C20970qr.A00(application32, c20970qr3, c23030uQ22, 0);
                                                        AbstractC11170Te.A01(c20970qr3, c0r3, c21710s6, num3, 934451884);
                                                        C21670s2.A00.add(new C269817h(0));
                                                        return;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        i10 = 533810711;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    i10 = -521592965;
                                                }
                                                AbstractC11170Te.A00(i10);
                                                throw th;
                                            }

                                            {
                                                this.A00 = application2;
                                                this.A02 = c24320xZ;
                                                this.A01 = c23030uQ;
                                                this.A03 = c17t4;
                                            }
                                        });
                                        arrayList.add(new InterfaceC21720s7(c24320xZ) { // from class: X.0sF
                                            public final C24320xZ A00;

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7l(C20970qr c20970qr, Integer num) {
                                                InterfaceC20940qo interfaceC20940qo;
                                                EnumC20320pd enumC20320pd;
                                                final int i10 = 0;
                                                C24750yX.A0G(num, 0);
                                                final int i11 = 1;
                                                C24750yX.A0G(c20970qr, 1);
                                                C16390h0 c16390h02 = this.A00.A02;
                                                final boolean z7 = c16390h02.A6A;
                                                if (num == C0RG.A0C) {
                                                    if (!c16390h02.A6E) {
                                                        return;
                                                    } else {
                                                        interfaceC20940qo = new InterfaceC20940qo(this, i10, z7) { // from class: X.17b

                                                            /* renamed from: $t */
                                                            public final int f41$t;
                                                            public final Object A00;
                                                            public final boolean A01;

                                                            {
                                                                this.f41$t = i10;
                                                                this.A01 = z7;
                                                                this.A00 = this;
                                                            }

                                                            @Override // p000X.InterfaceC20940qo
                                                            public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                                Integer num2;
                                                                boolean z8;
                                                                C0v3 c0v3A0D;
                                                                File fileA02;
                                                                if (this.f41$t == 0) {
                                                                    C24750yX.A0G(c21070r1, 0);
                                                                    num2 = C0RG.A00;
                                                                    z8 = this.A01;
                                                                    c0v3A0D = AnonymousClass001.A0D(c21070r1);
                                                                    fileA02 = c0v3A0D.A05;
                                                                    if (fileA02 == null) {
                                                                    }
                                                                    return new InterfaceC13230bV(fileA02, num2, z8) { // from class: X.0pC
                                                                        public final Integer A00;
                                                                        public final File A01;
                                                                        public final Random A02 = new Random();
                                                                        public final boolean A03;

                                                                        @Override // p000X.InterfaceC13230bV
                                                                        public synchronized void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd2) {
                                                                            String strA0c;
                                                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                            C21660s1 c21660s1 = C19510oB.A04;
                                                                            if (c21660s1 != null) {
                                                                                boolean z9 = c21660s1.A06;
                                                                                if (z9 || this.A02.nextInt(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS) < 0) {
                                                                                    arrayListA0t.add("is_fad_v2");
                                                                                    arrayListA0t.add(Boolean.toString(z9));
                                                                                }
                                                                            }
                                                                            Integer num3 = this.A00;
                                                                            Integer num4 = C0RG.A00;
                                                                            int i12 = num3 == num4 ? 15859715 : 15859713;
                                                                            Integer num5 = C0RG.A01;
                                                                            String str2 = num3 == num5 ? "anr" : "crash";
                                                                            if (num3 == num4 && (strA0c = AnonymousClass001.A0c(AbstractC19630oQ.A6p, c19700oY.A09)) != null) {
                                                                                arrayListA0t.add("throwable");
                                                                                arrayListA0t.add(strA0c);
                                                                            }
                                                                            String[] strArr = new String[arrayListA0t.size()];
                                                                            arrayListA0t.toArray(strArr);
                                                                            boolean z10 = num3 == num5;
                                                                            C24710yT c24710yTA00 = AbstractC055901z.A00(str2, strArr, i12, z10);
                                                                            boolean z11 = this.A03;
                                                                            C24710yT c24710yTA002 = z11 ? AbstractC055901z.A00(AbstractC10760Rg.A0Z(str2, "_fnrel"), strArr, 30539777, z10) : null;
                                                                            if (c24710yTA00 != null) {
                                                                                c19700oY.A0A(AbstractC19630oQ.A4z, c24710yTA00.A02);
                                                                                A00(c24710yTA00, i12);
                                                                            }
                                                                            if (z11 && c24710yTA002 != null) {
                                                                                c19700oY.A0A(AbstractC19630oQ.A4y, c24710yTA002.A02);
                                                                                A00(c24710yTA002, 30539777);
                                                                            }
                                                                        }

                                                                        public static void A00(C24710yT c24710yT, int i12) {
                                                                            c24710yT.A01();
                                                                            String str2 = c24710yT.A02;
                                                                            try {
                                                                                c24710yT.A02(1000L);
                                                                                if (c24710yT.A00() == null) {
                                                                                    HashMap mapA0w = AnonymousClass001.A0w();
                                                                                    mapA0w.put("TriggerID", Integer.toString(i12));
                                                                                    AbstractC23000uN.A01("TraceId", str2, mapA0w).C3q("BBNoFile", null, mapA0w);
                                                                                    C18960nH.A0E("lacrima/blackbox", "Failed to collect a trace file");
                                                                                }
                                                                            } catch (InterruptedException e) {
                                                                                HashMap mapA0w2 = AnonymousClass001.A0w();
                                                                                mapA0w2.put("TriggerID", Integer.toString(i12));
                                                                                AbstractC23000uN.A01("TraceId", str2, mapA0w2).C3q("BBInterrupted", e, mapA0w2);
                                                                                C18960nH.A0H("lacrima/blackbox", "Wait for Black Box trace interrupted", e);
                                                                            }
                                                                        }

                                                                        @Override // p000X.InterfaceC13230bV
                                                                        public Integer B1V() {
                                                                            return C0RG.A02;
                                                                        }

                                                                        {
                                                                            this.A00 = num2;
                                                                            this.A03 = z8;
                                                                            this.A01 = fileA02;
                                                                        }

                                                                        @Override // p000X.InterfaceC13230bV
                                                                        public /* synthetic */ boolean BRP(Integer num3) {
                                                                            return false;
                                                                        }
                                                                    };
                                                                }
                                                                C24750yX.A0G(c21070r1, 0);
                                                                num2 = C0RG.A01;
                                                                z8 = this.A01;
                                                                c0v3A0D = c21070r1.A05();
                                                                fileA02 = c0v3A0D.A02();
                                                                return new InterfaceC13230bV(fileA02, num2, z8) { // from class: X.0pC
                                                                    public final Integer A00;
                                                                    public final File A01;
                                                                    public final Random A02 = new Random();
                                                                    public final boolean A03;

                                                                    @Override // p000X.InterfaceC13230bV
                                                                    public synchronized void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd2) {
                                                                        String strA0c;
                                                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                        C21660s1 c21660s1 = C19510oB.A04;
                                                                        if (c21660s1 != null) {
                                                                            boolean z9 = c21660s1.A06;
                                                                            if (z9 || this.A02.nextInt(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS) < 0) {
                                                                                arrayListA0t.add("is_fad_v2");
                                                                                arrayListA0t.add(Boolean.toString(z9));
                                                                            }
                                                                        }
                                                                        Integer num3 = this.A00;
                                                                        Integer num4 = C0RG.A00;
                                                                        int i12 = num3 == num4 ? 15859715 : 15859713;
                                                                        Integer num5 = C0RG.A01;
                                                                        String str2 = num3 == num5 ? "anr" : "crash";
                                                                        if (num3 == num4 && (strA0c = AnonymousClass001.A0c(AbstractC19630oQ.A6p, c19700oY.A09)) != null) {
                                                                            arrayListA0t.add("throwable");
                                                                            arrayListA0t.add(strA0c);
                                                                        }
                                                                        String[] strArr = new String[arrayListA0t.size()];
                                                                        arrayListA0t.toArray(strArr);
                                                                        boolean z10 = num3 == num5;
                                                                        C24710yT c24710yTA00 = AbstractC055901z.A00(str2, strArr, i12, z10);
                                                                        boolean z11 = this.A03;
                                                                        C24710yT c24710yTA002 = z11 ? AbstractC055901z.A00(AbstractC10760Rg.A0Z(str2, "_fnrel"), strArr, 30539777, z10) : null;
                                                                        if (c24710yTA00 != null) {
                                                                            c19700oY.A0A(AbstractC19630oQ.A4z, c24710yTA00.A02);
                                                                            A00(c24710yTA00, i12);
                                                                        }
                                                                        if (z11 && c24710yTA002 != null) {
                                                                            c19700oY.A0A(AbstractC19630oQ.A4y, c24710yTA002.A02);
                                                                            A00(c24710yTA002, 30539777);
                                                                        }
                                                                    }

                                                                    public static void A00(C24710yT c24710yT, int i12) {
                                                                        c24710yT.A01();
                                                                        String str2 = c24710yT.A02;
                                                                        try {
                                                                            c24710yT.A02(1000L);
                                                                            if (c24710yT.A00() == null) {
                                                                                HashMap mapA0w = AnonymousClass001.A0w();
                                                                                mapA0w.put("TriggerID", Integer.toString(i12));
                                                                                AbstractC23000uN.A01("TraceId", str2, mapA0w).C3q("BBNoFile", null, mapA0w);
                                                                                C18960nH.A0E("lacrima/blackbox", "Failed to collect a trace file");
                                                                            }
                                                                        } catch (InterruptedException e) {
                                                                            HashMap mapA0w2 = AnonymousClass001.A0w();
                                                                            mapA0w2.put("TriggerID", Integer.toString(i12));
                                                                            AbstractC23000uN.A01("TraceId", str2, mapA0w2).C3q("BBInterrupted", e, mapA0w2);
                                                                            C18960nH.A0H("lacrima/blackbox", "Wait for Black Box trace interrupted", e);
                                                                        }
                                                                    }

                                                                    @Override // p000X.InterfaceC13230bV
                                                                    public Integer B1V() {
                                                                        return C0RG.A02;
                                                                    }

                                                                    {
                                                                        this.A00 = num2;
                                                                        this.A03 = z8;
                                                                        this.A01 = fileA02;
                                                                    }

                                                                    @Override // p000X.InterfaceC13230bV
                                                                    public /* synthetic */ boolean BRP(Integer num3) {
                                                                        return false;
                                                                    }
                                                                };
                                                            }
                                                        };
                                                    }
                                                } else {
                                                    if (num != C0RG.A0j) {
                                                        Integer num2 = C0RG.A0Y;
                                                        if (num == num2 || num == C0RG.A0u || num == C0RG.A1O) {
                                                            interfaceC20940qo = new InterfaceC20940qo() { // from class: X.0sE
                                                                @Override // p000X.InterfaceC20940qo
                                                                public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                                    return C0F8.A02;
                                                                }
                                                            };
                                                            if (num == C0RG.A1O && c16390h02.A6O) {
                                                                C21330rT c21330rT = AbstractC20300pb.A00() ? null : new C21330rT("ufad");
                                                                enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                                                                if (c21330rT != null) {
                                                                    c20970qr.A04.A01.add(c21330rT);
                                                                }
                                                                if (AbstractC20300pb.A00()) {
                                                                    interfaceC20940qo = null;
                                                                }
                                                            } else if (num == C0RG.A0u) {
                                                                if (!c16390h02.A64) {
                                                                    return;
                                                                }
                                                                C21330rT c21330rT2 = AbstractC20300pb.A00() ? null : new C21330rT("anr");
                                                                enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                                                                if (c21330rT2 != null) {
                                                                    c20970qr.A04.A01.add(c21330rT2);
                                                                }
                                                                if (AbstractC20300pb.A00()) {
                                                                    interfaceC20940qo = null;
                                                                }
                                                            } else {
                                                                if (num != num2 || !c16390h02.A6J) {
                                                                    return;
                                                                }
                                                                C21330rT c21330rT3 = AbstractC20300pb.A00() ? null : new C21330rT("native_crash");
                                                                enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                                                                if (c21330rT3 != null) {
                                                                    c20970qr.A04.A01.add(c21330rT3);
                                                                }
                                                                if (AbstractC20300pb.A00()) {
                                                                    interfaceC20940qo = null;
                                                                }
                                                            }
                                                            c20970qr.A05(enumC20320pd, interfaceC20940qo);
                                                        }
                                                        return;
                                                    }
                                                    if (!c16390h02.A67) {
                                                        return;
                                                    } else {
                                                        interfaceC20940qo = new InterfaceC20940qo(this, i11, z7) { // from class: X.17b

                                                            /* renamed from: $t */
                                                            public final int f41$t;
                                                            public final Object A00;
                                                            public final boolean A01;

                                                            {
                                                                this.f41$t = i11;
                                                                this.A01 = z7;
                                                                this.A00 = this;
                                                            }

                                                            @Override // p000X.InterfaceC20940qo
                                                            public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                                Integer num22;
                                                                boolean z8;
                                                                C0v3 c0v3A0D;
                                                                File fileA02;
                                                                if (this.f41$t == 0) {
                                                                    C24750yX.A0G(c21070r1, 0);
                                                                    num22 = C0RG.A00;
                                                                    z8 = this.A01;
                                                                    c0v3A0D = AnonymousClass001.A0D(c21070r1);
                                                                    fileA02 = c0v3A0D.A05;
                                                                    if (fileA02 == null) {
                                                                    }
                                                                    return new InterfaceC13230bV(fileA02, num22, z8) { // from class: X.0pC
                                                                        public final Integer A00;
                                                                        public final File A01;
                                                                        public final Random A02 = new Random();
                                                                        public final boolean A03;

                                                                        @Override // p000X.InterfaceC13230bV
                                                                        public synchronized void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd2) {
                                                                            String strA0c;
                                                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                            C21660s1 c21660s1 = C19510oB.A04;
                                                                            if (c21660s1 != null) {
                                                                                boolean z9 = c21660s1.A06;
                                                                                if (z9 || this.A02.nextInt(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS) < 0) {
                                                                                    arrayListA0t.add("is_fad_v2");
                                                                                    arrayListA0t.add(Boolean.toString(z9));
                                                                                }
                                                                            }
                                                                            Integer num3 = this.A00;
                                                                            Integer num4 = C0RG.A00;
                                                                            int i12 = num3 == num4 ? 15859715 : 15859713;
                                                                            Integer num5 = C0RG.A01;
                                                                            String str2 = num3 == num5 ? "anr" : "crash";
                                                                            if (num3 == num4 && (strA0c = AnonymousClass001.A0c(AbstractC19630oQ.A6p, c19700oY.A09)) != null) {
                                                                                arrayListA0t.add("throwable");
                                                                                arrayListA0t.add(strA0c);
                                                                            }
                                                                            String[] strArr = new String[arrayListA0t.size()];
                                                                            arrayListA0t.toArray(strArr);
                                                                            boolean z10 = num3 == num5;
                                                                            C24710yT c24710yTA00 = AbstractC055901z.A00(str2, strArr, i12, z10);
                                                                            boolean z11 = this.A03;
                                                                            C24710yT c24710yTA002 = z11 ? AbstractC055901z.A00(AbstractC10760Rg.A0Z(str2, "_fnrel"), strArr, 30539777, z10) : null;
                                                                            if (c24710yTA00 != null) {
                                                                                c19700oY.A0A(AbstractC19630oQ.A4z, c24710yTA00.A02);
                                                                                A00(c24710yTA00, i12);
                                                                            }
                                                                            if (z11 && c24710yTA002 != null) {
                                                                                c19700oY.A0A(AbstractC19630oQ.A4y, c24710yTA002.A02);
                                                                                A00(c24710yTA002, 30539777);
                                                                            }
                                                                        }

                                                                        public static void A00(C24710yT c24710yT, int i12) {
                                                                            c24710yT.A01();
                                                                            String str2 = c24710yT.A02;
                                                                            try {
                                                                                c24710yT.A02(1000L);
                                                                                if (c24710yT.A00() == null) {
                                                                                    HashMap mapA0w = AnonymousClass001.A0w();
                                                                                    mapA0w.put("TriggerID", Integer.toString(i12));
                                                                                    AbstractC23000uN.A01("TraceId", str2, mapA0w).C3q("BBNoFile", null, mapA0w);
                                                                                    C18960nH.A0E("lacrima/blackbox", "Failed to collect a trace file");
                                                                                }
                                                                            } catch (InterruptedException e) {
                                                                                HashMap mapA0w2 = AnonymousClass001.A0w();
                                                                                mapA0w2.put("TriggerID", Integer.toString(i12));
                                                                                AbstractC23000uN.A01("TraceId", str2, mapA0w2).C3q("BBInterrupted", e, mapA0w2);
                                                                                C18960nH.A0H("lacrima/blackbox", "Wait for Black Box trace interrupted", e);
                                                                            }
                                                                        }

                                                                        @Override // p000X.InterfaceC13230bV
                                                                        public Integer B1V() {
                                                                            return C0RG.A02;
                                                                        }

                                                                        {
                                                                            this.A00 = num22;
                                                                            this.A03 = z8;
                                                                            this.A01 = fileA02;
                                                                        }

                                                                        @Override // p000X.InterfaceC13230bV
                                                                        public /* synthetic */ boolean BRP(Integer num3) {
                                                                            return false;
                                                                        }
                                                                    };
                                                                }
                                                                C24750yX.A0G(c21070r1, 0);
                                                                num22 = C0RG.A01;
                                                                z8 = this.A01;
                                                                c0v3A0D = c21070r1.A05();
                                                                fileA02 = c0v3A0D.A02();
                                                                return new InterfaceC13230bV(fileA02, num22, z8) { // from class: X.0pC
                                                                    public final Integer A00;
                                                                    public final File A01;
                                                                    public final Random A02 = new Random();
                                                                    public final boolean A03;

                                                                    @Override // p000X.InterfaceC13230bV
                                                                    public synchronized void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd2) {
                                                                        String strA0c;
                                                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                        C21660s1 c21660s1 = C19510oB.A04;
                                                                        if (c21660s1 != null) {
                                                                            boolean z9 = c21660s1.A06;
                                                                            if (z9 || this.A02.nextInt(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS) < 0) {
                                                                                arrayListA0t.add("is_fad_v2");
                                                                                arrayListA0t.add(Boolean.toString(z9));
                                                                            }
                                                                        }
                                                                        Integer num3 = this.A00;
                                                                        Integer num4 = C0RG.A00;
                                                                        int i12 = num3 == num4 ? 15859715 : 15859713;
                                                                        Integer num5 = C0RG.A01;
                                                                        String str2 = num3 == num5 ? "anr" : "crash";
                                                                        if (num3 == num4 && (strA0c = AnonymousClass001.A0c(AbstractC19630oQ.A6p, c19700oY.A09)) != null) {
                                                                            arrayListA0t.add("throwable");
                                                                            arrayListA0t.add(strA0c);
                                                                        }
                                                                        String[] strArr = new String[arrayListA0t.size()];
                                                                        arrayListA0t.toArray(strArr);
                                                                        boolean z10 = num3 == num5;
                                                                        C24710yT c24710yTA00 = AbstractC055901z.A00(str2, strArr, i12, z10);
                                                                        boolean z11 = this.A03;
                                                                        C24710yT c24710yTA002 = z11 ? AbstractC055901z.A00(AbstractC10760Rg.A0Z(str2, "_fnrel"), strArr, 30539777, z10) : null;
                                                                        if (c24710yTA00 != null) {
                                                                            c19700oY.A0A(AbstractC19630oQ.A4z, c24710yTA00.A02);
                                                                            A00(c24710yTA00, i12);
                                                                        }
                                                                        if (z11 && c24710yTA002 != null) {
                                                                            c19700oY.A0A(AbstractC19630oQ.A4y, c24710yTA002.A02);
                                                                            A00(c24710yTA002, 30539777);
                                                                        }
                                                                    }

                                                                    public static void A00(C24710yT c24710yT, int i12) {
                                                                        c24710yT.A01();
                                                                        String str2 = c24710yT.A02;
                                                                        try {
                                                                            c24710yT.A02(1000L);
                                                                            if (c24710yT.A00() == null) {
                                                                                HashMap mapA0w = AnonymousClass001.A0w();
                                                                                mapA0w.put("TriggerID", Integer.toString(i12));
                                                                                AbstractC23000uN.A01("TraceId", str2, mapA0w).C3q("BBNoFile", null, mapA0w);
                                                                                C18960nH.A0E("lacrima/blackbox", "Failed to collect a trace file");
                                                                            }
                                                                        } catch (InterruptedException e) {
                                                                            HashMap mapA0w2 = AnonymousClass001.A0w();
                                                                            mapA0w2.put("TriggerID", Integer.toString(i12));
                                                                            AbstractC23000uN.A01("TraceId", str2, mapA0w2).C3q("BBInterrupted", e, mapA0w2);
                                                                            C18960nH.A0H("lacrima/blackbox", "Wait for Black Box trace interrupted", e);
                                                                        }
                                                                    }

                                                                    @Override // p000X.InterfaceC13230bV
                                                                    public Integer B1V() {
                                                                        return C0RG.A02;
                                                                    }

                                                                    {
                                                                        this.A00 = num22;
                                                                        this.A03 = z8;
                                                                        this.A01 = fileA02;
                                                                    }

                                                                    @Override // p000X.InterfaceC13230bV
                                                                    public /* synthetic */ boolean BRP(Integer num3) {
                                                                        return false;
                                                                    }
                                                                };
                                                            }
                                                        };
                                                    }
                                                }
                                                enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                                                c20970qr.A05(enumC20320pd, interfaceC20940qo);
                                            }

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
                                                C24750yX.A0G(c0r3, 1);
                                                if (AbstractC20300pb.A00()) {
                                                    c0r3.A02(new C18H(this.A00, 0));
                                                }
                                            }

                                            {
                                                this.A00 = c24320xZ;
                                            }
                                        });
                                        arrayList.add(new C21840sL(c19260nm, c24320xZ));
                                        arrayList.add(new C21850sM(c16390h0.A6U));
                                        final long j2 = c16390h0.A1Q;
                                        final boolean z7 = c16390h0.A8K;
                                        final boolean z8 = c16390h0.A9F;
                                        final boolean z9 = c16390h0.A9H;
                                        arrayList.add(new InterfaceC21720s7(j2, z7, z8, z9) { // from class: X.0sn
                                            public final long A00;
                                            public final boolean A01;
                                            public final boolean A02;
                                            public final boolean A03;

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7l(C20970qr c20970qr, Integer num) {
                                                C24750yX.A0G(num, 0);
                                                C24750yX.A0G(c20970qr, 1);
                                                if (num == C0RG.A01) {
                                                    InterfaceC20940qo c17z = AbstractC21450rf.A02;
                                                    if (c17z == null) {
                                                        c17z = new C17Z(11);
                                                        AbstractC21450rf.A02 = c17z;
                                                    }
                                                    c20970qr.A05(EnumC20320pd.CRITICAL_REPORT, c17z);
                                                    return;
                                                }
                                                Integer num2 = C0RG.A02;
                                                if (num == C0RG.A0C || num == C0RG.A15 || num == C0RG.A0j || num == num2) {
                                                    InterfaceC20940qo c17z2 = AbstractC21450rf.A01;
                                                    if (c17z2 == null) {
                                                        c17z2 = new C17Z(12);
                                                        AbstractC21450rf.A01 = c17z2;
                                                    }
                                                    c20970qr.A05(EnumC20320pd.CRITICAL_REPORT, c17z2);
                                                }
                                                if (num == num2) {
                                                    InterfaceC20940qo c17z3 = AbstractC21450rf.A01;
                                                    if (c17z3 == null) {
                                                        c17z3 = new C17Z(12);
                                                        AbstractC21450rf.A01 = c17z3;
                                                    }
                                                    c20970qr.A04.A00.add(new C269117a(c17z3, 12));
                                                }
                                            }

                                            {
                                                this.A00 = j2;
                                                this.A01 = z7;
                                                this.A02 = z8;
                                                this.A03 = z9;
                                            }

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
                                                C24750yX.A0I(c21710s6, c0r3);
                                                Integer num = C0RG.A04;
                                                final long j3 = this.A00;
                                                boolean z10 = this.A03;
                                                C20970qr c20970qr = new C20970qr(EnumC20980qs.A0a);
                                                c20970qr.A00 = new InterfaceC20940qo() { // from class: X.0re
                                                    @Override // p000X.InterfaceC20940qo
                                                    public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                        return new C04I(AnonymousClass001.A0B(c21070r1), EnumC22360tE.A0Q, AnonymousClass001.A0D(c21070r1), C20570q8.A06, j3);
                                                    }
                                                };
                                                Integer num2 = C0RG.A0C;
                                                c20970qr.A02 = num2;
                                                InterfaceC20940qo c17z = AbstractC21450rf.A00;
                                                if (c17z == null) {
                                                    c17z = new C17Z(13);
                                                    AbstractC21450rf.A00 = c17z;
                                                }
                                                EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                                                c20970qr.A05(enumC20320pd, c17z);
                                                C20970qr.A01(enumC20320pd, c20970qr, 15);
                                                if (z10) {
                                                    c20970qr.A04.A03.add(new C20190pP());
                                                }
                                                c21710s6.A00(c20970qr, num);
                                                C20970qr.A03(c20970qr, c0r3);
                                                if (this.A01) {
                                                    C20970qr c20970qr2 = new C20970qr(EnumC20980qs.A0c);
                                                    C20970qr.A02(c20970qr2, 17);
                                                    c20970qr2.A02 = num2;
                                                    InterfaceC20940qo c17z2 = AbstractC21450rf.A03;
                                                    if (c17z2 == null) {
                                                        c17z2 = new C17Z(14);
                                                        AbstractC21450rf.A03 = c17z2;
                                                    }
                                                    c20970qr2.A05(enumC20320pd, c17z2);
                                                    C20970qr.A01(enumC20320pd, c20970qr2, 16);
                                                    C20970qr.A03(c20970qr2, c0r3);
                                                }
                                                if (this.A02) {
                                                    C20970qr c20970qr3 = new C20970qr(EnumC20980qs.A0b);
                                                    C20970qr.A02(c20970qr3, 18);
                                                    c20970qr3.A02 = num2;
                                                    C20970qr.A03(c20970qr3, c0r3);
                                                }
                                            }
                                        });
                                        arrayList.add(new C21940sW());
                                        final boolean z10 = c16390h0.A9h;
                                        arrayList.add(new InterfaceC21720s7(z10) { // from class: X.0t6
                                            public final boolean A00;

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7l(C20970qr c20970qr, Integer num) {
                                                InterfaceC20940qo interfaceC20940qo;
                                                C24750yX.A0G(num, 0);
                                                C24750yX.A0G(c20970qr, 1);
                                                if (num == C0RG.A0C || num == C0RG.A1G || num == C0RG.A15 || num == C0RG.A0j || num == C0RG.A05) {
                                                    interfaceC20940qo = new InterfaceC20940qo() { // from class: X.0t4
                                                        @Override // p000X.InterfaceC20940qo
                                                        public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                            C24750yX.A0G(c21070r1, 0);
                                                            C0v3 c0v3A0D = AnonymousClass001.A0D(c21070r1);
                                                            File fileA02 = c0v3A0D.A05;
                                                            if (fileA02 == null) {
                                                                fileA02 = c0v3A0D.A02();
                                                            }
                                                            return new C20240pU(AbstractC19630oQ.A7K, AnonymousClass001.A0F(fileA02, "logcat.txt"), 200, true);
                                                        }
                                                    };
                                                } else {
                                                    Integer num2 = C0RG.A0Y;
                                                    if (num != num2 && num != C0RG.A0u && num != C0RG.A1O) {
                                                        return;
                                                    }
                                                    if (num != num2 || !this.A00) {
                                                        final int i10 = num == C0RG.A1O ? MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS : 200;
                                                        InterfaceC20940qo interfaceC20940qo2 = new InterfaceC20940qo() { // from class: X.0t5
                                                            @Override // p000X.InterfaceC20940qo
                                                            public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                                return new C20240pU(AbstractC19630oQ.A7K, null, i10, true);
                                                            }
                                                        };
                                                        Integer num3 = C0RG.A0u;
                                                        EnumC20320pd enumC20320pd = EnumC20320pd.LARGE_REPORT;
                                                        if (num == num3) {
                                                            c20970qr.A05(enumC20320pd, interfaceC20940qo2);
                                                            return;
                                                        } else {
                                                            c20970qr.A06(enumC20320pd, interfaceC20940qo2);
                                                            return;
                                                        }
                                                    }
                                                    interfaceC20940qo = new InterfaceC20940qo() { // from class: X.0t3
                                                        @Override // p000X.InterfaceC20940qo
                                                        public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                            C24750yX.A0G(c21070r1, 0);
                                                            return new C20240pU(AbstractC19630oQ.A7K, AnonymousClass001.A0F(AnonymousClass001.A0D(c21070r1).A03(AnonymousClass001.A0D(c21070r1).A07), "crash_time_logcat.txt"), 200, false);
                                                        }
                                                    };
                                                }
                                                c20970qr.A05(EnumC20320pd.LARGE_REPORT, interfaceC20940qo);
                                            }

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
                                                C24750yX.A0G(c0r3, 1);
                                            }

                                            {
                                                this.A00 = z10;
                                            }
                                        });
                                        final boolean z11 = c24320xZ.A03.A3n;
                                        arrayList.add(new InterfaceC21720s7(z11) { // from class: X.0sG
                                            public final boolean A00;

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7l(C20970qr c20970qr, Integer num) {
                                                C24750yX.A0G(c20970qr, 1);
                                            }

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
                                                C24750yX.A0G(c0r3, 1);
                                                C0r3.A00(c0r3, 2);
                                                c0r3.A02(new C18G(this.A00, 0));
                                            }

                                            {
                                                this.A00 = z11;
                                            }
                                        });
                                        arrayList.add(new C22320t8(jA00));
                                        arrayList.add(new C22340tB());
                                        arrayList.add(new C21880sP());
                                        arrayList.add(new InterfaceC21720s7(c24320xZ) { // from class: X.0sT
                                            public final C24320xZ A00;

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7l(C20970qr c20970qr, Integer num) {
                                                C24750yX.A0G(c20970qr, 1);
                                            }

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
                                                C24750yX.A0G(c0r3, 1);
                                                C0r3.A00(c0r3, 3);
                                                C0r3.A00(c0r3, 4);
                                                C0r3.A00(c0r3, 5);
                                                C24320xZ c24320xZ2 = this.A00;
                                                C16390h0 c16390h02 = c24320xZ2.A02;
                                                C18G c18g = null;
                                                c0r3.A02(c16390h02.A3M ? new C18F(6) : null);
                                                c0r3.A02(c16390h02.A9j ? new C18F(1) : null);
                                                C16390h0 c16390h03 = c24320xZ2.A04;
                                                c0r3.A02((c16390h03.A7K && c16390h03.A60) ? new C18G(c16390h03.ABN, 1) : null);
                                                if (c16390h03.A7K && c16390h03.A6k) {
                                                    c18g = new C18G(c16390h03.ABN, 2);
                                                }
                                                c0r3.A02(c18g);
                                            }

                                            {
                                                this.A00 = c24320xZ;
                                            }
                                        });
                                        arrayList.add(new C21750sB());
                                        arrayList.add(new InterfaceC21720s7() { // from class: X.0sV
                                            public final InterfaceC20940qo A00 = new InterfaceC20940qo() { // from class: X.0sU
                                                @Override // p000X.InterfaceC20940qo
                                                public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                                                    C24750yX.A0G(c21070r1, 0);
                                                    Application application3 = c21070r1.A08;
                                                    C24750yX.A0C(application3);
                                                    return new InterfaceC13230bV(application3) { // from class: X.0GR
                                                        public final Context A00;

                                                        @Override // p000X.InterfaceC13230bV
                                                        public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
                                                            InterfaceC22950uI interfaceC22950uIA00;
                                                            Map mapA01;
                                                            C03R[] c03rArr;
                                                            String str2;
                                                            C24750yX.A0G(c19700oY, 0);
                                                            File filesDir = this.A00.getFilesDir();
                                                            File file = new File(filesDir, "fury_async_stacktraces.txt");
                                                            if (file.exists()) {
                                                                C19690oW c19690oW = C19690oW.A06;
                                                                c19700oY.A0B(c19690oW, EnumC20320pd.CRITICAL_REPORT, file);
                                                                c19700oY.A0B(c19690oW, EnumC20320pd.LARGE_REPORT, file);
                                                                interfaceC22950uIA00 = AbstractC23000uN.A00();
                                                                c03rArr = new C03R[2];
                                                                c03rArr[0] = new C03R("size", String.valueOf(file.length()));
                                                                str2 = "txt";
                                                            } else {
                                                                File file2 = new File(filesDir, "fury_stacktrace_flow_collector_output.json");
                                                                if (!file2.exists()) {
                                                                    interfaceC22950uIA00 = AbstractC23000uN.A00();
                                                                    mapA01 = C03S.A01(new C03R("file", "none"));
                                                                    interfaceC22950uIA00.BuH("FuryTraceCollector", mapA01);
                                                                } else {
                                                                    C19690oW c19690oW2 = C19690oW.A06;
                                                                    c19700oY.A0B(c19690oW2, EnumC20320pd.CRITICAL_REPORT, file2);
                                                                    c19700oY.A0B(c19690oW2, EnumC20320pd.LARGE_REPORT, file2);
                                                                    interfaceC22950uIA00 = AbstractC23000uN.A00();
                                                                    c03rArr = new C03R[2];
                                                                    c03rArr[0] = new C03R("size", String.valueOf(file2.length()));
                                                                    str2 = "json";
                                                                }
                                                            }
                                                            c03rArr[1] = new C03R("file", str2);
                                                            mapA01 = C05A.A0D(c03rArr);
                                                            interfaceC22950uIA00.BuH("FuryTraceCollector", mapA01);
                                                        }

                                                        @Override // p000X.InterfaceC13230bV
                                                        public Integer B1V() {
                                                            return C0RG.A0A;
                                                        }

                                                        {
                                                            this.A00 = application3;
                                                        }

                                                        @Override // p000X.InterfaceC13230bV
                                                        public /* synthetic */ boolean BRP(Integer num) {
                                                            return false;
                                                        }
                                                    };
                                                }
                                            };

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7l(C20970qr c20970qr, Integer num) {
                                                C24750yX.A0G(num, 0);
                                                C24750yX.A0G(c20970qr, 1);
                                                if (num == C0RG.A0N || num == C0RG.A1O) {
                                                    c20970qr.A06(AbstractC20300pb.A00() ? EnumC20320pd.LARGE_REPORT : EnumC20320pd.CRITICAL_REPORT, this.A00);
                                                }
                                            }

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
                                                C24750yX.A0G(c0r3, 1);
                                            }
                                        });
                                        arrayList.add(new C22080sk());
                                        arrayList.add(new C22060si(c24320xZ));
                                        arrayList.add(new C22230sz());
                                        arrayList.add(new InterfaceC21720s7(c24320xZ) { // from class: X.0t0
                                            public final C24320xZ A00;

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7l(C20970qr c20970qr, Integer num) {
                                                C24750yX.A0G(c20970qr, 1);
                                            }

                                            @Override // p000X.InterfaceC21720s7
                                            public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
                                                C24750yX.A0G(c0r3, 1);
                                                c0r3.A04 = this.A00.A02.A0b;
                                            }

                                            {
                                                this.A00 = c24320xZ;
                                            }
                                        });
                                        AbstractC23000uN.A00().CJe(iCJf, null);
                                        AbstractC11170Te.A00(636307351);
                                        ArrayList arrayListA0g = AbstractC12100Xa.A0g(arrayList);
                                        if (!c16390h0.A3u) {
                                            arrayListA0g.add(new C21890sQ());
                                        }
                                        arrayListA0g.add(new C22260t2(application2, c24320xZ, c17t));
                                        arrayListA0g.add(new C22250t1(c24320xZ));
                                        arrayListA0g.add(new C22130sp(c24320xZ));
                                        if (c16390h0.AAB) {
                                            arrayListA0g.add(new C22200sw(application2));
                                        }
                                        C21710s6 c21710s6 = new C21710s6(application2);
                                        AbstractC11170Te.A02("MainAddOnConfig.getConfig", 420878036);
                                        int iCJf2 = AbstractC23000uN.A00().CJf("MainAddOnConfig");
                                        try {
                                            ArrayList<InterfaceC21720s7> arrayList2 = new ArrayList(arrayListA0g);
                                            c21710s6.A00 = arrayList2;
                                            C0r3 c0r3 = new C0r3(c21710s6.A01);
                                            for (InterfaceC21720s7 interfaceC21720s7 : arrayList2) {
                                                Object simpleName = interfaceC21720s7.getClass().getSimpleName();
                                                AbstractC11170Te.A02(AbstractC10760Rg.A0Z("MainAddOnConfig.processAddOns.", simpleName), -362544981);
                                                try {
                                                    interfaceC21720s7.A7m(c0r3, c21710s6);
                                                    i5 = -1257669992;
                                                    simpleName = -1257669992;
                                                } catch (Throwable th3) {
                                                    try {
                                                        C18960nH.A0L("Lacrima", "Add on error: %s", th3, simpleName);
                                                        AbstractC23000uN.A00().C3q("AddOnAddToLacrimaConfig", th3, null);
                                                        i5 = 2024604289;
                                                    } catch (Throwable th4) {
                                                        AbstractC11170Te.A00(988371275);
                                                        throw th4;
                                                    }
                                                }
                                                AbstractC11170Te.A00(i5);
                                            }
                                            AbstractC23000uN.A00().CJe(iCJf2, null);
                                            AbstractC11170Te.A00(-760183266);
                                            c0r3.A00 = Math.max(c16390h0A01.A1H, 3);
                                            AbstractC20300pb.A04 = C16320gt.A01(application2).A3A;
                                            c0r3.A07 = new C17S(3);
                                            c0r3.A0E = c17t;
                                            c0r3.A0K = DirectReports.A00;
                                            c0r3.A0G = new C17T(strA00, 0);
                                            c0r3.A03 = j;
                                            c0r3.A0I = new C19200nf(c24310xYA01, 6);
                                            c0r3.A0C = new C19200nf(c24310xYA01, 7);
                                            c0r3.A0H = c17s;
                                            c0r3.A0Q = true;
                                            c0r3.A09 = new C17S(4);
                                            c0r3.A08 = new C19200nf(c24310xYA01, 8);
                                            c0r3.A0A = new C17T(c16390h0A01, 18);
                                            c0r3.A06 = new C24270xU(c17s);
                                            c0r3.A0N = c16390h0A01.A7s;
                                            c0r3.A0M = true;
                                            c0r3.A0S = true;
                                            c0r3.A0L = true;
                                            C24320xZ c24320xZ2 = c24310xYA01.A01;
                                            C24750yX.A0F(c24320xZ2);
                                            c0r3.A01 = c24320xZ2.A02.A0t;
                                            C24320xZ c24320xZ3 = c24310xYA01.A01;
                                            C24750yX.A0F(c24320xZ3);
                                            c0r3.A0R = c24320xZ3.A02.AAm;
                                            c0r3.A05 = jA00;
                                            c24310xYA01.A00 = c0r3.A01();
                                            int i10 = c16390h0A01.A0V;
                                            synchronized (C23340uv.class) {
                                                try {
                                                    C23340uv.A05 = i10;
                                                } finally {
                                                }
                                            }
                                            C21070r1 c21070r1 = c24310xYA01.A00;
                                            InterfaceC12750aj interfaceC12750aj = c21070r1 != null ? c21070r1.A0g : null;
                                            InterfaceC12750aj interfaceC12750aj2 = c21070r1 != null ? c21070r1.A0J : null;
                                            InterfaceC12750aj interfaceC12750aj3 = c21070r1 != null ? c21070r1.A0I : null;
                                            int i11 = C0y3.A09;
                                            if (i11 > 0) {
                                                DirectReports.A03(interfaceC12750aj != null ? InterfaceC12750aj.A00(interfaceC12750aj) : null, interfaceC12750aj2 != null ? InterfaceC12750aj.A00(interfaceC12750aj2) : null, interfaceC12750aj3 != null ? InterfaceC12750aj.A00(interfaceC12750aj3) : null, (String) c17s.get(), AbstractC10760Rg.A0V("CMIYC.CrashRemedyLevel=", i11), "Applied remedy for crash loop", null);
                                            }
                                            int i12 = C0y3.A08;
                                            if (i12 > 0) {
                                                DirectReports.A03(interfaceC12750aj != null ? InterfaceC12750aj.A00(interfaceC12750aj) : null, interfaceC12750aj2 != null ? InterfaceC12750aj.A00(interfaceC12750aj2) : null, interfaceC12750aj3 != null ? InterfaceC12750aj.A01(interfaceC12750aj3) : null, (String) c17s.get(), AbstractC10760Rg.A0V("CMIYC.InstaCrashRemedyLevel=", i12), "Applied remedy for instacrash loop", null);
                                            }
                                            C21070r1 c21070r12 = c24310xYA01.A00;
                                            C24750yX.A0F(c21070r12);
                                            AbstractC22980uL.A01("LacrimaConfig.earlyJavaInitBegin", null);
                                            try {
                                                C17000jT c17000jTA01 = C17000jT.A01();
                                                InterfaceC22950uI interfaceC22950uIA00 = AbstractC23000uN.A00();
                                                int iCJf3 = interfaceC22950uIA00.CJf("earlyJavaInit");
                                                if (c17000jTA01 == null) {
                                                    C18960nH.A0F("lacrima", "ExceptionHandlerManager not initialized, initializing.");
                                                    C17000jT.A00();
                                                }
                                                AbstractC11170Te.A02("earlyJavaInit", -1315101632);
                                                int i13 = c16390h0.A1p;
                                                AbstractC23000uN.A00().CJh(iCJf3, "init_session_manager_start");
                                                String strA002 = InterfaceC12750aj.A00(c21070r12.A0d);
                                                File dir = c21070r12.A08.getDir("errorreporting", 0);
                                                String strA01 = InterfaceC12750aj.A01(c21070r12.A0e);
                                                InterfaceC12750aj c17t5 = c21070r12.A0T;
                                                if (c17t5 == null) {
                                                    c17t5 = new C17T(c21070r12, 12);
                                                    c21070r12.A0T = c17t5;
                                                }
                                                InterfaceC20660qI interfaceC20660qI = (InterfaceC20660qI) c17t5.get();
                                                InterfaceC12750aj c17t6 = c21070r12.A0P;
                                                if (c17t6 == null) {
                                                    c17t6 = new C17T(c21070r12, 14);
                                                    c21070r12.A0P = c17t6;
                                                }
                                                C0v3 c0v3 = new C0v3((C0q2) c17t6.get(), interfaceC20660qI, dir, strA002, strA01, c21070r12.A00, c21070r12.A07, c21070r12.A0m);
                                                c21070r12.A0B = c0v3;
                                                InterfaceC12750aj c17t7 = c21070r12.A0W;
                                                if (c17t7 == null) {
                                                    c17t7 = new C17T(c21070r12, 11);
                                                    c21070r12.A0W = c17t7;
                                                }
                                                c21070r12.A09 = new C19740oc(new C19790oh(), (C20880qi) c17t7.get(), c0v3, c21070r12.A03, c21070r12.A0k, c21070r12.A0i, c21070r12.A0p, c21070r12.A0r);
                                                AbstractC23000uN.A00().CJh(iCJf3, "init_session_manager_end");
                                                if (i13 == 4 || i13 == 5) {
                                                    interfaceC22950uIA00.CJh(iCJf3, "send_earliest_report_start");
                                                    C21070r1.A02(c21070r12, iCJf3, AnonymousClass001.A1P(i13, 5));
                                                    interfaceC22950uIA00.CJh(iCJf3, "send_earliest_report_end");
                                                }
                                                AbstractC11170Te.A02("KeepReportsForTesting.jest", 1054296737);
                                                try {
                                                    String strA02 = AbstractC12590aM.A02("fb.report_source");
                                                    if ((!strA02.equals("") || (strA02 = System.getProperty("fb.report_source")) != null) && (strA02.equals("jest_e2e") || strA02.equals("sapienz"))) {
                                                        C23260un.A0O = true;
                                                    }
                                                    AbstractC11170Te.A00(-1759594462);
                                                    AbstractC11170Te.A02("FixedLengthFiles.init", -2140612228);
                                                    try {
                                                        interfaceC22950uIA00.CJh(iCJf3, "fixed_length_files_start");
                                                        C21070r1.A00(c21070r12);
                                                        if (C20280pZ.A00() < 10240) {
                                                            C20580q9.A00("reports").A01();
                                                            if (C20280pZ.A00() < 10240) {
                                                                C20580q9.A00("collector").A01();
                                                            }
                                                        }
                                                        C20580q9.A00("collector").A02();
                                                        C20580q9.A00("reports").A02();
                                                        interfaceC22950uIA00.CJh(iCJf3, "fixed_length_files_end");
                                                        AbstractC11170Te.A00(2034472085);
                                                        if (!AbstractC20300pb.A04) {
                                                            AbstractC11170Te.A02("InternalSettingsEndpoint", 900299823);
                                                            try {
                                                                interfaceC22950uIA00.CJh(iCJf3, "set_internal_settings_endpoint_start");
                                                                InterfaceC12750aj interfaceC12750aj4 = c21070r12.A0f;
                                                                interfaceC12750aj4.get();
                                                                AbstractC21280rO.A01 = interfaceC12750aj4;
                                                                String strA012 = ((C20850qf) interfaceC12750aj4.get()).A01("endpoint_override", null);
                                                                if (strA012 != null) {
                                                                    AbstractC21280rO.A00 = strA012;
                                                                    InterfaceC12750aj interfaceC12750aj5 = AbstractC21280rO.A01;
                                                                    if (interfaceC12750aj5 != null) {
                                                                        ((C20850qf) interfaceC12750aj5.get()).A02("endpoint_override", strA012);
                                                                    }
                                                                }
                                                                interfaceC22950uIA00.CJh(iCJf3, "set_internal_settings_endpoint_end");
                                                                AbstractC11170Te.A00(280379554);
                                                            } catch (Throwable th5) {
                                                                AbstractC11170Te.A00(746636693);
                                                                throw th5;
                                                            }
                                                        }
                                                        C20590qA.A00(c21070r12.A0B);
                                                        C19540oE c19540oEA00 = C19540oE.A00();
                                                        C21000qu c21000qu = new C21000qu(c21070r12);
                                                        synchronized (c19540oEA00) {
                                                            c19540oEA00.A00 = c21000qu;
                                                        }
                                                        AbstractC22980uL.A01("LacrimaConfig.sessionSetUp", null);
                                                        interfaceC22950uIA00.CJh(iCJf3, "early_java_list_and_send_start");
                                                        if (i13 == 1) {
                                                            C21070r1.A02(c21070r12, iCJf3, false);
                                                            C21070r1.A01(c21070r12, iCJf3);
                                                        } else if (i13 == 2) {
                                                            C21070r1.A01(c21070r12, iCJf3);
                                                            C21070r1.A02(c21070r12, iCJf3, true);
                                                        } else if (i13 != 3) {
                                                            C21070r1.A01(c21070r12, iCJf3);
                                                            C21070r1.A02(c21070r12, iCJf3, false);
                                                        } else {
                                                            C21070r1.A02(c21070r12, iCJf3, true);
                                                            C21070r1.A01(c21070r12, iCJf3);
                                                        }
                                                        interfaceC22950uIA00.CJh(iCJf3, "early_java_list_and_send_end");
                                                        interfaceC22950uIA00.CJe(iCJf3, null);
                                                        AbstractC22980uL.A01("LacrimaConfig.earlyJavaInitEnd", null);
                                                        AbstractC11170Te.A00(-1244612194);
                                                        i4 = 1552033146;
                                                    } catch (Throwable th6) {
                                                        AbstractC11170Te.A00(2063532360);
                                                        throw th6;
                                                    }
                                                } catch (Throwable th7) {
                                                    AbstractC11170Te.A00(-2032236274);
                                                    throw th7;
                                                }
                                            } catch (Throwable th8) {
                                                try {
                                                    HashMap mapA0w = AnonymousClass001.A0w();
                                                    EnumC20980qs enumC20980qs = c21070r12.A0A;
                                                    mapA0w.put("init_in_flight", enumC20980qs == null ? "none" : enumC20980qs.mName);
                                                    String stackTraceString = Log.getStackTraceString(th8);
                                                    if (stackTraceString.length() > 2000) {
                                                        stackTraceString = stackTraceString.substring(0, 2000);
                                                    }
                                                    mapA0w.put("stack trace", stackTraceString);
                                                    AbstractC22980uL.A01("LacrimaConfig.earlyJavaInitException", mapA0w);
                                                    AbstractC23000uN.A00().C3q("EarlyJavaInitException", th8, null);
                                                    C21070r1.A03(c21070r12, "earlyJavaInit exception", th8);
                                                    throw th8;
                                                } catch (Throwable th9) {
                                                    AbstractC11170Te.A00(-191878185);
                                                    throw th9;
                                                }
                                            }
                                        } catch (Throwable th10) {
                                            AbstractC23000uN.A00().CJe(iCJf2, null);
                                            AbstractC11170Te.A00(-1817665404);
                                            throw th10;
                                        }
                                    } catch (Throwable th11) {
                                        AbstractC23000uN.A00().CJe(iCJf, null);
                                        AbstractC11170Te.A00(-1830555412);
                                        throw th11;
                                    }
                                } catch (Throwable th12) {
                                    try {
                                        C18960nH.A0I("MessengerLacrimaConfig", "MessengerLacrimaConfig.earlyInit failed", th12);
                                        C24310xY.A00(c24310xYA01, th12);
                                        i4 = -608941770;
                                    } catch (Throwable th13) {
                                        AbstractC11170Te.A00(359643292);
                                        throw th13;
                                    }
                                }
                                AbstractC11170Te.A00(i4);
                            }
                        }
                    }

                    {
                        this.A00 = this;
                    }

                    public static void A01(C16150gZ c16150gZ, int i4) {
                        switch (i4) {
                            case 103:
                            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                                MessengerApplication messengerApplication = (MessengerApplication) c16150gZ.A00;
                                CountDownLatch countDownLatch = C02K.A02;
                                C24750yX.A0G(messengerApplication, 0);
                                messengerApplication.A05 = new C09430Kq();
                                messengerApplication.A03.open();
                                messengerApplication.A0S();
                                C16130gX c16130gX2 = C16130gX.A0M;
                                if (c16130gX2 != null) {
                                    c16130gX2.A02(null);
                                    return;
                                }
                                return;
                            case 159:
                                final Application application = c16150gZ.A00;
                                C17890lF c17890lFA00 = C17890lF.A00();
                                C24750yX.A0C(c17890lFA00);
                                boolean zA05 = c17890lFA00.A05();
                                final String str2 = c17890lFA00.A00;
                                synchronized (C0OK.class) {
                                    if (ClassTracingLogger.A01 && !zA05 && C0OK.A01(application)) {
                                        if (str2 == null) {
                                            C18960nH.A02(C0OK.class, "Process name is unknown");
                                        } else {
                                            HandlerThread handlerThread = new HandlerThread("DeadCodeDetection", 19);
                                            AbstractC11190Tg.A00(handlerThread);
                                            handlerThread.start();
                                            Looper looper = handlerThread.getLooper();
                                            if (looper != null) {
                                                final Handler handler = new Handler(looper);
                                                final Runnable runnable = new Runnable() { // from class: X.0nF
                                                    public static final String __redex_internal_original_name = "DeadCodeDetectionMultiprocessSupport$1";
                                                    public int A00 = 0;

                                                    @Override // java.lang.Runnable
                                                    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                                                        String str3 = str2;
                                                        long[] jArrA03 = ClassTracingLogger.A03();
                                                        HashMap mapA00 = ClassTracingLogger.A00();
                                                        int length = jArrA03.length;
                                                        if (length == 0 || length == this.A00) {
                                                            return;
                                                        }
                                                        try {
                                                            File fileA00 = C0OK.A00(application);
                                                            StringBuilder sbA0n = AnonymousClass001.A0n(str3);
                                                            sbA0n.append("_");
                                                            File fileA0F = AnonymousClass001.A0F(fileA00, AnonymousClass001.A0b(AbstractC066106z.A00(), sbA0n));
                                                            DataOutputStream dataOutputStream = new DataOutputStream(new DeflaterOutputStream(new FileOutputStream(fileA0F)));
                                                            try {
                                                                dataOutputStream.writeInt(mapA00.size());
                                                                Iterator itA10 = AnonymousClass001.A10(mapA00);
                                                                while (itA10.hasNext()) {
                                                                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                                                    dataOutputStream.writeLong(((Long) entryA13.getKey()).longValue());
                                                                    dataOutputStream.writeUTF(AnonymousClass001.A0i(entryA13));
                                                                }
                                                                dataOutputStream.writeInt(length);
                                                                int i5 = 0;
                                                                do {
                                                                    dataOutputStream.writeLong(jArrA03[i5]);
                                                                    i5++;
                                                                } while (i5 < length);
                                                                dataOutputStream.close();
                                                                fileA0F.getCanonicalPath();
                                                                this.A00 = length;
                                                            } finally {
                                                            }
                                                        } catch (IOException e) {
                                                            C18960nH.A08(C0OK.class, "Couldn't write class traces", e, new Object[0]);
                                                        }
                                                    }
                                                };
                                                handler.postDelayed(runnable, 60000L);
                                                handler.postDelayed(runnable, 180000L);
                                                handler.postDelayed(new Runnable() { // from class: X.0nG
                                                    public static final String __redex_internal_original_name = "DeadCodeDetectionMultiprocessSupport$2";

                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        runnable.run();
                                                        handler.postDelayed(this, 14400000L);
                                                    }
                                                }, 14400000L);
                                            }
                                        }
                                    }
                                }
                                return;
                            case 179:
                                Application application2 = c16150gZ.A00;
                                if (C16320gt.A01(application2).A6l) {
                                    return;
                                }
                                C17890lF c17890lFA002 = C17890lF.A00();
                                C24750yX.A0C(c17890lFA002);
                                String strA04 = c17890lFA002.A04();
                                boolean zA052 = c17890lFA002.A05();
                                String str3 = String.format("com.facebook.permission.%s.FB_APP_COMMUNICATION", "PROD".toLowerCase());
                                C24750yX.A0C(str3);
                                String strA042 = strA04 != null ? C24750yX.A04(strA04) : null;
                                String str4 = new String[]{"videoplayer"}[0];
                                if (strA042 == null || !AbstractC18130li.A0V(strA042, str4, false) || zA052) {
                                    return;
                                }
                                try {
                                    SparseArray sparseArray = new SparseArray(1);
                                    sparseArray.put(C24770yZ.A00, new C24770yZ());
                                    AbstractC054801b.A00(application2, sparseArray, null, strA04, C00W.A00(application2), null, false);
                                    ProfiloLogger.A00 = true;
                                    ProfiloLogger.installClassLoadTracer();
                                    AbstractC055801y.A00 = true;
                                    AbstractC064706g.A00(application2, str3, zA052);
                                    return;
                                } catch (Throwable th3) {
                                    Log.e("ProfiloAppInit", "It was not possible to init TraceOrchestrator", th3);
                                    return;
                                }
                            case 183:
                                Application application3 = c16150gZ.A00;
                                C17890lF c17890lFA003 = C17890lF.A00();
                                C24750yX.A0C(c17890lFA003);
                                if (c17890lFA003.A05() || c17890lFA003.A00 == null) {
                                    return;
                                }
                                C15400fC c15400fC = C15400fC.A04;
                                C24750yX.A0F(application3);
                                c15400fC.A00 = application3;
                                c15400fC.A03.start();
                                return;
                            case 302:
                                C20050pB.loadLibrary("liger");
                                return;
                            default:
                                throw AbstractC10760Rg.A03("Unknown id: ", i4);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:388:0x0720 A[Catch: RuntimeException -> 0x0850, IOException -> 0x0852, all -> 0x0867, TryCatch #8 {RuntimeException -> 0x0850, blocks: (B:309:0x05e3, B:311:0x05e9, B:312:0x05eb, B:313:0x05f5, B:315:0x05f9, B:318:0x05ff, B:382:0x070c, B:328:0x0611, B:334:0x0633, B:336:0x0638, B:338:0x063e, B:340:0x0641, B:342:0x0647, B:344:0x064c, B:347:0x0653, B:348:0x0661, B:349:0x066c, B:386:0x071b, B:388:0x0720, B:390:0x0723, B:392:0x0727, B:393:0x072e, B:433:0x07e1, B:434:0x07e6, B:396:0x0735, B:398:0x073d, B:427:0x07be, B:430:0x07cf, B:432:0x07db, B:429:0x07ca, B:399:0x0743, B:401:0x074d, B:402:0x0751, B:403:0x0767, B:422:0x07a2, B:424:0x07a7, B:453:0x084f, B:426:0x07ad, B:452:0x0849, B:350:0x0675, B:351:0x0677, B:353:0x0682, B:355:0x069b, B:357:0x06a1, B:358:0x06a9, B:361:0x06b0, B:364:0x06b5, B:366:0x06bb, B:370:0x06c7, B:372:0x06cf, B:375:0x06f4, B:376:0x06f8, B:369:0x06c4, B:374:0x06e6, B:381:0x0709, B:384:0x070e), top: B:593:0x05e3, outer: #5 }] */
                    /* JADX WARN: Removed duplicated region for block: B:395:0x0733  */
                    /* JADX WARN: Removed duplicated region for block: B:396:0x0735 A[Catch: RuntimeException -> 0x0850, IOException -> 0x0852, all -> 0x0867, TryCatch #8 {RuntimeException -> 0x0850, blocks: (B:309:0x05e3, B:311:0x05e9, B:312:0x05eb, B:313:0x05f5, B:315:0x05f9, B:318:0x05ff, B:382:0x070c, B:328:0x0611, B:334:0x0633, B:336:0x0638, B:338:0x063e, B:340:0x0641, B:342:0x0647, B:344:0x064c, B:347:0x0653, B:348:0x0661, B:349:0x066c, B:386:0x071b, B:388:0x0720, B:390:0x0723, B:392:0x0727, B:393:0x072e, B:433:0x07e1, B:434:0x07e6, B:396:0x0735, B:398:0x073d, B:427:0x07be, B:430:0x07cf, B:432:0x07db, B:429:0x07ca, B:399:0x0743, B:401:0x074d, B:402:0x0751, B:403:0x0767, B:422:0x07a2, B:424:0x07a7, B:453:0x084f, B:426:0x07ad, B:452:0x0849, B:350:0x0675, B:351:0x0677, B:353:0x0682, B:355:0x069b, B:357:0x06a1, B:358:0x06a9, B:361:0x06b0, B:364:0x06b5, B:366:0x06bb, B:370:0x06c7, B:372:0x06cf, B:375:0x06f4, B:376:0x06f8, B:369:0x06c4, B:374:0x06e6, B:381:0x0709, B:384:0x070e), top: B:593:0x05e3, outer: #5 }] */
                    /* JADX WARN: Removed duplicated region for block: B:439:0x0805 A[Catch: Exception -> 0x083b, RuntimeException -> 0x0871, 0pK -> 0x0881, TryCatch #39 {Exception -> 0x083b, blocks: (B:437:0x07f3, B:439:0x0805, B:441:0x080d, B:443:0x0813, B:444:0x081f, B:445:0x0823, B:447:0x0829, B:449:0x0835), top: B:639:0x07f3 }] */
                    /* JADX WARN: Removed duplicated region for block: B:447:0x0829 A[Catch: Exception -> 0x083b, RuntimeException -> 0x0871, 0pK -> 0x0881, TryCatch #39 {Exception -> 0x083b, blocks: (B:437:0x07f3, B:439:0x0805, B:441:0x080d, B:443:0x0813, B:444:0x081f, B:445:0x0823, B:447:0x0829, B:449:0x0835), top: B:639:0x07f3 }] */
                    /* JADX WARN: Removed duplicated region for block: B:477:0x0890  */
                    /* JADX WARN: Removed duplicated region for block: B:500:0x0930 A[Catch: all -> 0x0989, TryCatch #30 {all -> 0x0989, blocks: (B:498:0x092c, B:500:0x0930, B:502:0x093a, B:504:0x0944, B:505:0x0948, B:508:0x094d, B:511:0x0959, B:513:0x095f, B:512:0x095c), top: B:628:0x092c }] */
                    /* JADX WARN: Removed duplicated region for block: B:537:0x09b8 A[Catch: all -> 0x0a3e, TryCatch #20 {all -> 0x0a3e, blocks: (B:535:0x09b0, B:537:0x09b8, B:539:0x09bc, B:544:0x09d2, B:550:0x09e6, B:552:0x09eb, B:553:0x09ee, B:555:0x0a00, B:557:0x0a08, B:562:0x0a13, B:564:0x0a17, B:566:0x0a1b, B:568:0x0a21, B:576:0x0a37, B:571:0x0a28, B:573:0x0a2f, B:574:0x0a33, B:572:0x0a2c), top: B:615:0x09b0 }] */
                    /* JADX WARN: Removed duplicated region for block: B:575:0x0a34  */
                    /* JADX WARN: Removed duplicated region for block: B:57:0x0143  */
                    /* JADX WARN: Removed duplicated region for block: B:624:0x096c A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:691:? A[RETURN, SYNTHETIC] */
                    @Override // p000X.InterfaceC16080gS
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void BUo(int i4) throws Throwable {
                        C21200rG c21200rG;
                        RuntimeException runtimeException;
                        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler;
                        C14460dd c14460ddA002;
                        C16390h0 c16390h0A01;
                        String str2;
                        String str3;
                        String string;
                        int i5;
                        String strA04;
                        String str4;
                        String strA1D;
                        int i6;
                        InputStream inputStreamOpen;
                        int length;
                        StringBuilder sbA0k;
                        String str5;
                        Set setA0y;
                        String str6;
                        ZipFile zipFile;
                        boolean z;
                        switch (i4) {
                            case 0:
                            case 140:
                            case 193:
                                return;
                            case 102:
                                MessengerApplication messengerApplication = (MessengerApplication) this.A00;
                                CountDownLatch countDownLatch = C02K.A02;
                                C24750yX.A0G(messengerApplication, 0);
                                countDownLatch.countDown();
                                try {
                                    Class<?> cls = messengerApplication.getClass();
                                    Object objNewInstance = Class.forName(AbstractC10760Rg.A0Z(cls.getName(), "Impl")).getDeclaredConstructor(cls).newInstance(messengerApplication);
                                    if (objNewInstance == null) {
                                        C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type com.facebook.base.applike.ApplicationLike");
                                        throw C0RU.createAndThrow();
                                    }
                                    C09430Kq c09430Kq = (C09430Kq) objNewInstance;
                                    C02K.A00.block();
                                    C24750yX.A0G(c09430Kq, 0);
                                    messengerApplication.A05 = c09430Kq;
                                    messengerApplication.A03.open();
                                    C02K.A01.open();
                                    return;
                                } catch (ClassNotFoundException e) {
                                    throw new IllegalArgumentException(e);
                                } catch (IllegalAccessException e2) {
                                    throw new IllegalArgumentException(e2);
                                } catch (InstantiationException e3) {
                                    throw new IllegalArgumentException(e3);
                                } catch (NoSuchMethodException e4) {
                                    throw new IllegalArgumentException(e4);
                                } catch (InvocationTargetException e5) {
                                    Throwable cause = e5.getCause();
                                    if (cause == null) {
                                        cause = e5;
                                    }
                                    if (!(cause instanceof RuntimeException)) {
                                        throw AnonymousClass001.A0U(cause);
                                    }
                                    throw cause;
                                }
                            case 107:
                                Verifier.disableRuntimeVerification(C0w6.A03(this.A00, Experiments.DISABLE_RUNTIME_VERIFICATION_INPAINTER));
                                return;
                            case 142:
                                Application application = this.A00;
                                if (AbstractC15960gG.A00 == null) {
                                    AbstractC15960gG.A00 = C0RG.A00(6)[AbstractC16160ga.A00()];
                                }
                                if (AbstractC15960gG.A00 != C0RG.A00) {
                                    return;
                                }
                                Object systemService = application.getBaseContext().getSystemService("activity");
                                if (systemService != null) {
                                    C14370dU c14370dU = new C14370dU();
                                    AbstractC14360dT.A0J = (ActivityManager) systemService;
                                    c14370dU.AVm();
                                    AbstractC14450dc.A00 = c14370dU;
                                    return;
                                }
                                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                                break;
                            case 156:
                                if (AbstractC17240jy.A00) {
                                    return;
                                }
                                ClassFailureStapler.tryInstall();
                                return;
                            case 157:
                                Application application2 = this.A00;
                                String string2 = C17890lF.A00().toString();
                                boolean z2 = ClassTracingLogger.A04;
                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                                try {
                                    if (!EndToEnd.isRunningEndToEndTest() || EndToEnd.A04() || EndToEnd.A05()) {
                                        z = false;
                                        if (C0w6.A03(application2, AbstractC10760Rg.A0Z("classtracinglogger_enable_", string2))) {
                                        }
                                        ClassTracingLogger.A02 = z;
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                                        ClassTracingLogger.A01();
                                        C24750yX.A0C(application2.getBaseContext());
                                        if (AbstractC16520iV.A00) {
                                            return;
                                        }
                                        if ((C09280Jv.class.getClassLoader() instanceof DelegateLastClassLoader) || C09280Jv.A00.get()) {
                                            Log.w("PluginCallbackManager", "Registering PluginClassLoader");
                                            C18450mG c18450mGA00 = C18450mG.A00();
                                            if (c18450mGA00 == null) {
                                                return;
                                            }
                                            c18450mGA00.A05(C16470iM.A00, C24750yX.A07("com.facebook.common.dextricks.classtracing.logger.ClassTracingLoggerNativeHolder"));
                                            return;
                                        }
                                        return;
                                    }
                                    z = true;
                                    ClassTracingLogger.A02 = z;
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                                    ClassTracingLogger.A01();
                                    C24750yX.A0C(application2.getBaseContext());
                                    if (AbstractC16520iV.A00) {
                                    }
                                } catch (Throwable th3) {
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                                    throw th3;
                                }
                                break;
                            case 160:
                                Application application3 = this.A00;
                                if (Build.VERSION.SDK_INT < 30 || !C10T.A01(application3)) {
                                    return;
                                }
                                C10T.A00(application3);
                                return;
                            case 167:
                                Application application4 = this.A00;
                                if (C0w6.A03(application4, Experiments.STARTUP_JIT_SUSPEND)) {
                                    synchronized (C10010Nv.class) {
                                        if (C10010Nv.A00 == null) {
                                            C10010Nv.A00 = new ScopedJitSuspend();
                                            AbstractC16560id.A01("GlobalJitSuspend", "Suspending JIT");
                                        }
                                    }
                                }
                                C02X.A00.execute(new Runnable() { // from class: X.02Z
                                    public static final String __redex_internal_original_name = "JitController$$ExternalSyntheticLambda1";
                                    public final /* synthetic */ int A00;
                                    public final /* synthetic */ Context A01;

                                    /* JADX WARN: Can't wrap try/catch for region: R(9:(6:254|371|255|(1:257)(1:(1:262)(1:263))|258|(7:260|(1:265)|266|285|294|295|(7:299|372|300|(5:302|(2:(2:307|309)(1:308)|310)|311|(1:320)(3:315|(2:317|(1:319))|321)|322)(3:323|(2:325|(1:329))(2:330|(1:336))|337)|378|338|(2:(1:(1:346))|347)(3:(3:343|(0)|347)|(0)|347)))(2:267|(3:269|(1:271)|272)))|286|385|287|(2:289|292)|293|294|295|(8:297|299|372|300|(0)(0)|378|338|(3:340|(0)|347)(0))) */
                                    /* JADX WARN: Code restructure failed: missing block: B:290:0x01b8, code lost:
                                    
                                        r8 = move-exception;
                                     */
                                    /* JADX WARN: Code restructure failed: missing block: B:291:0x01b9, code lost:
                                    
                                        android.util.Log.w("JitMethodInfo", java.lang.String.format("Cannot find class: %s for method: %s", "com.facebook.common.dextricks.MultiDexClassLoaderJava", "loadInnerNewApiClass"), r8);
                                     */
                                    /* JADX WARN: Removed duplicated region for block: B:253:0x010f  */
                                    /* JADX WARN: Removed duplicated region for block: B:297:0x01e5 A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:197:0x000b, B:200:0x001a, B:203:0x0028, B:205:0x002c, B:207:0x0032, B:211:0x0041, B:213:0x0052, B:216:0x005a, B:295:0x01de, B:297:0x01e5, B:299:0x01e9, B:346:0x0260, B:347:0x0263, B:362:0x0283, B:363:0x0286, B:364:0x0289, B:361:0x027d, B:218:0x006d, B:220:0x0084, B:222:0x008a, B:224:0x0096, B:226:0x00a2, B:228:0x00ae, B:230:0x00ba, B:232:0x00c2, B:234:0x00ca, B:236:0x00d2, B:238:0x00da, B:240:0x00e2, B:243:0x00ec, B:245:0x00f2, B:249:0x00fb, B:250:0x0100, B:252:0x0106, B:294:0x01da, B:255:0x0113, B:257:0x0132, B:258:0x0134, B:260:0x0138, B:265:0x014c, B:266:0x0152, B:267:0x0155, B:269:0x0159, B:271:0x0164, B:272:0x016a, B:262:0x0144, B:263:0x0147, B:274:0x016e, B:277:0x017a, B:282:0x0187, B:283:0x018d, B:286:0x0194, B:287:0x01ad, B:292:0x01c9, B:293:0x01cc, B:291:0x01b9), top: B:382:0x000b, inners: #8 }] */
                                    /* JADX WARN: Removed duplicated region for block: B:302:0x01f1 A[Catch: all -> 0x0273, TryCatch #2 {all -> 0x0273, blocks: (B:300:0x01ed, B:302:0x01f1, B:304:0x01ff, B:309:0x0209, B:310:0x020d, B:311:0x0210, B:313:0x0214, B:315:0x0218, B:317:0x0220, B:322:0x022b, B:323:0x022e, B:325:0x0232, B:327:0x0236, B:329:0x023a, B:330:0x023e, B:332:0x0242, B:334:0x0246, B:336:0x024a), top: B:372:0x01ed }] */
                                    /* JADX WARN: Removed duplicated region for block: B:323:0x022e A[Catch: all -> 0x0273, TryCatch #2 {all -> 0x0273, blocks: (B:300:0x01ed, B:302:0x01f1, B:304:0x01ff, B:309:0x0209, B:310:0x020d, B:311:0x0210, B:313:0x0214, B:315:0x0218, B:317:0x0220, B:322:0x022b, B:323:0x022e, B:325:0x0232, B:327:0x0236, B:329:0x023a, B:330:0x023e, B:332:0x0242, B:334:0x0246, B:336:0x024a), top: B:372:0x01ed }] */
                                    /* JADX WARN: Removed duplicated region for block: B:344:0x025c A[PHI: r7
                                      0x025c: PHI (r7v6 com.facebook.common.jit.jitoptions.FbJitOptions) = 
                                      (r7v4 com.facebook.common.jit.jitoptions.FbJitOptions)
                                      (r7v4 com.facebook.common.jit.jitoptions.FbJitOptions)
                                      (r7v8 com.facebook.common.jit.jitoptions.FbJitOptions)
                                     binds: [B:339:0x0250, B:341:0x0254, B:343:0x0258] A[DONT_GENERATE, DONT_INLINE]] */
                                    /* JADX WARN: Removed duplicated region for block: B:345:0x025e A[PHI: r7
                                      0x025e: PHI (r7v7 com.facebook.common.jit.jitoptions.FbJitOptions) = (r7v6 com.facebook.common.jit.jitoptions.FbJitOptions), (r7v4 com.facebook.common.jit.jitoptions.FbJitOptions) binds: [B:344:0x025c, B:342:0x0256] A[DONT_GENERATE, DONT_INLINE]] */
                                    /* JADX WARN: Removed duplicated region for block: B:346:0x0260 A[Catch: all -> 0x028a, TRY_ENTER, TryCatch #7 {all -> 0x028a, blocks: (B:197:0x000b, B:200:0x001a, B:203:0x0028, B:205:0x002c, B:207:0x0032, B:211:0x0041, B:213:0x0052, B:216:0x005a, B:295:0x01de, B:297:0x01e5, B:299:0x01e9, B:346:0x0260, B:347:0x0263, B:362:0x0283, B:363:0x0286, B:364:0x0289, B:361:0x027d, B:218:0x006d, B:220:0x0084, B:222:0x008a, B:224:0x0096, B:226:0x00a2, B:228:0x00ae, B:230:0x00ba, B:232:0x00c2, B:234:0x00ca, B:236:0x00d2, B:238:0x00da, B:240:0x00e2, B:243:0x00ec, B:245:0x00f2, B:249:0x00fb, B:250:0x0100, B:252:0x0106, B:294:0x01da, B:255:0x0113, B:257:0x0132, B:258:0x0134, B:260:0x0138, B:265:0x014c, B:266:0x0152, B:267:0x0155, B:269:0x0159, B:271:0x0164, B:272:0x016a, B:262:0x0144, B:263:0x0147, B:274:0x016e, B:277:0x017a, B:282:0x0187, B:283:0x018d, B:286:0x0194, B:287:0x01ad, B:292:0x01c9, B:293:0x01cc, B:291:0x01b9), top: B:382:0x000b, inners: #8 }] */
                                    @Override // java.lang.Runnable
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void run() {
                                        boolean z3;
                                        boolean zInitialize;
                                        FbJitOptions fbJitOptionsA00;
                                        boolean z4;
                                        boolean z5;
                                        Integer num;
                                        Context context = context;
                                        int i7 = i;
                                        Executor executor = C02X.A00;
                                        System.currentTimeMillis();
                                        try {
                                            C17890lF c17890lFA00 = C17890lF.A00();
                                            C056002b c056002bA00 = C056002b.A00(context);
                                            boolean z6 = c056002bA00.A19;
                                            boolean z7 = c056002bA00.A1b;
                                            if (i7 < 0) {
                                                i7 = 0;
                                            }
                                            boolean z8 = c056002bA00.A0z;
                                            boolean z9 = c056002bA00.A18;
                                            boolean z10 = c056002bA00.A10;
                                            boolean z11 = c056002bA00.A2H;
                                            boolean z12 = c056002bA00.A2V;
                                            if (z8 || z10 || z9 || z11 || z12) {
                                                if (!c056002bA00.A1g || c17890lFA00.A05()) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                    if (DexOptimization.PROCESS_NAME.equals(c17890lFA00.A04())) {
                                                    }
                                                }
                                                try {
                                                    PackageManager packageManager = context.getPackageManager();
                                                    AnonymousClass066.A00(packageManager);
                                                    packageManager.getApplicationInfo(context.getPackageName(), 0);
                                                } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                                                }
                                                if (z3) {
                                                    int i8 = c056002bA00.A1Z ? i7 : 0;
                                                    boolean z13 = c056002bA00.A1l;
                                                    boolean z14 = c056002bA00.A1V;
                                                    boolean z15 = c056002bA00.A1U;
                                                    boolean z16 = c056002bA00.A1h;
                                                    boolean z17 = c056002bA00.A1I;
                                                    boolean z18 = c056002bA00.A1a;
                                                    boolean z19 = AbstractC17250jz.A02;
                                                    if (z7) {
                                                        try {
                                                            File filesDir = context.getFilesDir();
                                                            File fileA0F = AnonymousClass001.A0F(filesDir, "IsGoodJitPlatformV1");
                                                            File fileA0F2 = AnonymousClass001.A0F(filesDir, "IsBadJitPlatformV1");
                                                            boolean z20 = true;
                                                            if (fileA0F.exists()) {
                                                                if (z13) {
                                                                    try {
                                                                        ArrayList arrayListA0u = AnonymousClass001.A0u(2);
                                                                        num = !(arrayListA0u.isEmpty() ^ true) ? C0RG.A0C : C0IK.A00(context.getApplicationInfo(), C0IK.class.getClassLoader(), arrayListA0u, AnonymousClass001.A0u(2)) ? C0RG.A00 : C0RG.A01;
                                                                    } catch (C0Fc e6) {
                                                                        e = e6;
                                                                        Log.w("JitUtils", "Jit Verification Failure: Cannot find primary / aux dexes", e);
                                                                        Throwable cause2 = e.getCause();
                                                                        if (cause2 != null) {
                                                                            e = cause2;
                                                                        }
                                                                        String message = e.getMessage();
                                                                        String strA0k = AbstractC17250jz.A00;
                                                                        if (message != null) {
                                                                            strA0k = strA0k != null ? AbstractC10760Rg.A0k(strA0k, " / ", message) : message;
                                                                        }
                                                                        AbstractC17250jz.A00 = strA0k;
                                                                    }
                                                                    if (num == C0RG.A0C) {
                                                                        Log.w("JitUtils", "Jit Verification Failure: Couldn't find primary dexes");
                                                                        String str7 = AbstractC17250jz.A00;
                                                                        AbstractC17250jz.A00 = str7 != null ? AbstractC10760Rg.A0k(str7, " / ", "Couldn't find primary dexes") : "Couldn't find primary dexes";
                                                                        zInitialize = false;
                                                                        AbstractC17250jz.A02 = zInitialize;
                                                                        AbstractC17250jz.A01 = true;
                                                                        AbstractC17250jz.A03.countDown();
                                                                        if (zInitialize && !c056002bA00.A1c) {
                                                                            System.currentTimeMillis();
                                                                            fbJitOptionsA00 = null;
                                                                            try {
                                                                                if (c056002bA00.A18) {
                                                                                    if (c056002bA00.A0z) {
                                                                                        if (AbstractC17250jz.A02 && JitUtilsNative.PLATFORM_SUPPORTED) {
                                                                                            JitUtilsNative.nativeDisableJit();
                                                                                        }
                                                                                    } else if (c056002bA00.A2V && AbstractC17250jz.A02 && JitUtilsNative.PLATFORM_SUPPORTED) {
                                                                                        JitUtilsNative.nativeStopJit();
                                                                                    }
                                                                                    z4 = true;
                                                                                } else {
                                                                                    fbJitOptionsA00 = C17280k7.A00(context, c056002bA00);
                                                                                    boolean z21 = c056002bA00.A1j;
                                                                                    boolean z22 = c056002bA00.A2V;
                                                                                    boolean z23 = c056002bA00.A19;
                                                                                    if (AbstractC17250jz.A02 && JitUtilsNative.PLATFORM_SUPPORTED) {
                                                                                        JitUtilsNative.nativeEnableJit(fbJitOptionsA00 != null ? fbJitOptionsA00.getPtr() : 0L, z21, z22, z23);
                                                                                    }
                                                                                    if (c056002bA00.A14 && c056002bA00.A2H) {
                                                                                        C17890lF c17890lFA002 = C17890lF.A00();
                                                                                        if (c056002bA00.A1g) {
                                                                                            z5 = false;
                                                                                            if (c17890lFA002.A05()) {
                                                                                            }
                                                                                        }
                                                                                        z5 = true;
                                                                                    } else {
                                                                                        z5 = false;
                                                                                    }
                                                                                    z4 = !z5;
                                                                                }
                                                                                try {
                                                                                    if (c056002bA00.A18 && c056002bA00.A2H) {
                                                                                        if (fbJitOptionsA00 == null) {
                                                                                            fbJitOptionsA00 = C17280k7.A00(context, c056002bA00);
                                                                                            if (fbJitOptionsA00 != null) {
                                                                                            }
                                                                                            System.currentTimeMillis();
                                                                                        }
                                                                                        if (z4) {
                                                                                        }
                                                                                        System.currentTimeMillis();
                                                                                    } else {
                                                                                        if (fbJitOptionsA00 != null) {
                                                                                            if (z4) {
                                                                                                fbJitOptionsA00.free();
                                                                                            }
                                                                                        }
                                                                                        System.currentTimeMillis();
                                                                                    }
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                    if (fbJitOptionsA00 != null && z4) {
                                                                                        fbJitOptionsA00.free();
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                z4 = true;
                                                                            }
                                                                        }
                                                                    } else if (num == C0RG.A01) {
                                                                        Log.w("JitUtils", "Jit Verification Failure: Error found while finding primary dexes");
                                                                        String str8 = AbstractC17250jz.A00;
                                                                        AbstractC17250jz.A00 = str8 != null ? AbstractC10760Rg.A0k(str8, " / ", "Error found while finding primary dexes") : "Error found while finding primary dexes";
                                                                    }
                                                                }
                                                                ArrayList arrayListA0u2 = AnonymousClass001.A0u(2);
                                                                Class[] clsArr = {String.class, DexFile[].class, Integer.TYPE};
                                                                Map map = MethodInfo.PRIMITIVE_TO_SIGNATURE;
                                                                MethodInfo method = MethodInfo.getMethod(Class.forName("com.facebook.common.dextricks.MultiDexClassLoaderJava"), "loadInnerNewApiClass", clsArr);
                                                                if (method != null) {
                                                                    arrayListA0u2.add(method);
                                                                }
                                                                zInitialize = JitUtilsNative.initialize(context, z6, arrayListA0u2, i8, z14, z15, z16, z17, z18, false);
                                                                AbstractC17250jz.A02 = zInitialize;
                                                                AbstractC17250jz.A01 = true;
                                                                AbstractC17250jz.A03.countDown();
                                                                if (zInitialize) {
                                                                    System.currentTimeMillis();
                                                                    fbJitOptionsA00 = null;
                                                                    if (c056002bA00.A18) {
                                                                    }
                                                                    if (c056002bA00.A18) {
                                                                        if (fbJitOptionsA00 != null) {
                                                                        }
                                                                        System.currentTimeMillis();
                                                                    }
                                                                }
                                                            } else {
                                                                if (!fileA0F2.exists()) {
                                                                    if (AbstractC12590aM.A02("ro.miui.ui.version.code").isEmpty() && AbstractC12590aM.A02("ro.miui.ui.version.name").isEmpty() && AbstractC12590aM.A02("ro.lineage.version").isEmpty() && AbstractC12590aM.A02("ro.lineagelegal.url").isEmpty() && !AnonymousClass001.A1V("/system/xposed.prop") && !AnonymousClass001.A1V("/system/lib/libxposed_art.so") && !AnonymousClass001.A1V("/system/lib64/libxposed_art.so") && !AnonymousClass001.A1V("/system/lib/libxposed_dalvik.so") && !AnonymousClass001.A1V("/system/lib64/libxposed_dalvik.so") && !AnonymousClass001.A1V("/system/framework/XposedBridge.jar")) {
                                                                        try {
                                                                            Class.forName("de.robv.android.xposed.XposedBridge");
                                                                        } catch (ClassNotFoundException unused2) {
                                                                            try {
                                                                                Class.forName("de.robv.android.xposed.XposedHelpers");
                                                                            } catch (ClassNotFoundException unused3) {
                                                                                z20 = false;
                                                                            }
                                                                        }
                                                                    }
                                                                    boolean z24 = !z20;
                                                                    try {
                                                                        if (z20) {
                                                                            fileA0F2.createNewFile();
                                                                        } else {
                                                                            fileA0F.createNewFile();
                                                                        }
                                                                    } catch (IOException e7) {
                                                                        Log.e("JitUtils", "Issue caching whether device is supported", e7);
                                                                    }
                                                                    if (!z24) {
                                                                    }
                                                                }
                                                                zInitialize = false;
                                                                AbstractC17250jz.A02 = zInitialize;
                                                                AbstractC17250jz.A01 = true;
                                                                AbstractC17250jz.A03.countDown();
                                                                if (zInitialize) {
                                                                }
                                                            }
                                                        } catch (Throwable th6) {
                                                            AbstractC17250jz.A03.countDown();
                                                            throw th6;
                                                        }
                                                    }
                                                }
                                            }
                                        } finally {
                                            System.currentTimeMillis();
                                        }
                                    }

                                    public /* synthetic */ C02Z(Context context, int i7) {
                                        context = context;
                                        i = i7;
                                    }
                                });
                                return;
                            case 168:
                                Application application5 = this.A00;
                                if (C16320gt.A01(application5).A3m) {
                                    return;
                                }
                                C24310xY c24310xYA01 = C24310xY.A04.A01(application5);
                                synchronized (c24310xYA01) {
                                    C21070r1 c21070r1 = c24310xYA01.A00;
                                    C24320xZ c24320xZ = c24310xYA01.A01;
                                    if (c24320xZ != null && c21070r1 != null) {
                                        if (AbstractC22980uL.A04) {
                                            AbstractC22980uL.A01("MessengerLacrimaConfig.earlyNativeInitBegin", null);
                                        }
                                        C18960nH.A0F("MessengerLacrimaConfig", "MessengerLacrimaConfig.earlyNativeInit");
                                        C0v3 c0v3A05 = c21070r1.A0B;
                                        if (c0v3A05 == null) {
                                            c0v3A05 = c21070r1.A05();
                                        }
                                        C20590qA.A00(c0v3A05);
                                        try {
                                            C14470de c14470deA00 = AbstractC16220gg.A01;
                                            if (c14470deA00 == null) {
                                                c14470deA00 = AbstractC16220gg.A00();
                                            }
                                            c14460ddA002 = c14470deA00.A00("lacrimaEarlyNativeInit");
                                            try {
                                                AbstractC22980uL.A01("LacrimaConfig.earlyNativeInitBegin", null);
                                                if (c21070r1.A0B != null) {
                                                    AbstractC11170Te.A02("earlyNativeInit", -507217368);
                                                    InterfaceC22950uI interfaceC22950uIA00 = AbstractC23000uN.A00();
                                                    int iCJf = interfaceC22950uIA00.CJf("earlyNativeInit");
                                                    String str7 = XplatRemoteAsset.UNKNOWN;
                                                    try {
                                                        if (c21070r1.A0q) {
                                                            if (!MLockedFile.sLibraryLoaded) {
                                                                boolean z3 = true;
                                                                try {
                                                                    try {
                                                                        C20050pB.loadLibrary("appstatelogger2");
                                                                    } catch (RuntimeException | UnsatisfiedLinkError e6) {
                                                                        AbstractC23000uN.A00().C3q("LoadAppstatelogger2", e6, null);
                                                                        z3 = false;
                                                                    }
                                                                } finally {
                                                                    MLockedFile.sLibraryLoaded = z3;
                                                                }
                                                            }
                                                            str7 = "initialized";
                                                        } else {
                                                            str7 = "not_initialized";
                                                        }
                                                        C20430po c20430poA01 = c21070r1.A05().A01();
                                                        synchronized (c20430poA01.A02) {
                                                            c20430poA01.A01.mlockBuffer();
                                                        }
                                                        InterfaceC22950uI interfaceC22950uIA002 = AbstractC23000uN.A00();
                                                        interfaceC22950uIA002.CJh(iCJf, "early_native_init_list_start");
                                                        for (InterfaceC20950qp interfaceC20950qp : c21070r1.A0F) {
                                                            EnumC20980qs enumC20980qsB1U = interfaceC20950qp.B1U();
                                                            String string3 = enumC20980qsB1U.toString();
                                                            interfaceC22950uIA002.CJh(iCJf, AbstractC10760Rg.A0k("early_native_list_", string3, "_start"));
                                                            c21070r1.A0A = enumC20980qsB1U;
                                                            interfaceC20950qp.BTN(c21070r1);
                                                            interfaceC22950uIA002.CJh(iCJf, AbstractC10760Rg.A0k("early_native_list_", string3, "_end"));
                                                        }
                                                        interfaceC22950uIA002.CJh(iCJf, "early_native_init_list_end");
                                                        c21070r1.A05().A00 = SystemClock.uptimeMillis();
                                                        AbstractC22980uL.A01("LacrimaConfig.earlyNativeInitEnd", null);
                                                        interfaceC22950uIA00.CJe(iCJf, null);
                                                        AbstractC11170Te.A00(1075175147);
                                                    } finally {
                                                    }
                                                }
                                                c14460ddA002.close();
                                            } finally {
                                            }
                                        } catch (Throwable th4) {
                                            C18960nH.A0I("MessengerLacrimaConfig", "MessengerLacrimaConfig.earlyNativeInit failed", th4);
                                            C24310xY.A00(c24310xYA01, th4);
                                        }
                                    } else {
                                        HashMap mapA0w = AnonymousClass001.A0w();
                                        if (c24320xZ == null) {
                                            mapA0w.put("policy_null", ConstantsKt.CAMERA_ID_BACK);
                                        }
                                        if (c21070r1 == null) {
                                            mapA0w.put("config_null", ConstantsKt.CAMERA_ID_BACK);
                                        }
                                        AbstractC22980uL.A01("MessengerLacrimaConfig.earlyNativeInitException", mapA0w);
                                        C18960nH.A0F("MessengerLacrimaConfig", "MessengerLacrimaConfig.earlyInit wasn't called.");
                                    }
                                }
                                return;
                            case 185:
                                final AbstractApplicationC14060cw abstractApplicationC14060cw = (AbstractApplicationC14060cw) this.A00;
                                C24750yX.A0G(abstractApplicationC14060cw, 0);
                                C0zv c0zv = AbstractC25100zr.A00;
                                MessengerApplication messengerApplication2 = (MessengerApplication) abstractApplicationC14060cw;
                                MessengerApplication.MessengerSharedLibrariesErrorDelegate messengerSharedLibrariesErrorDelegate = messengerApplication2.A01;
                                if (messengerSharedLibrariesErrorDelegate == null) {
                                    messengerSharedLibrariesErrorDelegate = new MessengerApplication.MessengerSharedLibrariesErrorDelegate(messengerApplication2);
                                    messengerApplication2.A01 = messengerSharedLibrariesErrorDelegate;
                                }
                                int i7 = 659456;
                                C16390h0 c16390h0A012 = C16320gt.A01(abstractApplicationC14060cw);
                                int i8 = c16390h0A012.A15;
                                if (i8 != 0) {
                                    if (i8 != 1) {
                                        if (i8 != 2) {
                                        }
                                    } else {
                                        i7 = 659712;
                                    }
                                    i7 |= 2;
                                } else {
                                    i7 = 659712;
                                }
                                if (c16390h0A012.A5E) {
                                    i7 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                                }
                                if (!EndToEnd.isRunningEndToEndTest()) {
                                    c21200rG = new InterfaceC21510rm(c0zv, 10, true) { // from class: X.0rG
                                        public int A00;
                                        public final int A01;
                                        public final LongSparseArray A02 = new LongSparseArray(5);
                                        public final LightweightQuickPerformanceLogger A03;
                                        public final boolean A04;

                                        @Override // p000X.InterfaceC21510rm
                                        public void CCB(String str8, int i9) {
                                            C21800sH c21800sHA00;
                                            C24750yX.A0G(str8, 0);
                                            C21540rp c21540rpA00 = A00();
                                            if (c21540rpA00.A00 <= 0 || (c21800sHA00 = c21540rpA00.A01) == null) {
                                                c21800sHA00 = c21540rpA00.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                A03(c21540rpA00);
                                                this.A03.markerPoint(654114817, (c21540rpA00.A02 * 100) + c21540rpA00.A00, AbstractC10760Rg.A0i("dependency_load_", "_start", c21540rpA00.A00().A00), str8);
                                            }
                                            String strSubstring = str8.substring(3, str8.length() - 3);
                                            C24750yX.A0C(strSubstring);
                                            A04(c21540rpA00, strSubstring, null, i9, true);
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CCW(String str8, String str9, int i9) {
                                            C21540rp c21540rpA01 = A01();
                                            if (c21540rpA01 == null) {
                                                long id = Thread.currentThread().getId();
                                                LongSparseArray longSparseArray = this.A02;
                                                synchronized (longSparseArray) {
                                                    int i10 = this.A00;
                                                    this.A00 = i10 + 1;
                                                    c21540rpA01 = new C21540rp(this, i10);
                                                    longSparseArray.put(id, c21540rpA01);
                                                }
                                            }
                                            A04(c21540rpA01, str8, str9, i9, false);
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CV4(C15G c15g) {
                                            C21800sH c21800sHA00;
                                            C21800sH c21800sHA002;
                                            C24750yX.A0G(c15g, 0);
                                            C21540rp c21540rpA00 = A00();
                                            if (c21540rpA00.A00 <= 0 || (c21800sHA00 = c21540rpA00.A01) == null) {
                                                c21800sHA00 = c21540rpA00.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                A03(c21540rpA00);
                                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A03;
                                                int i9 = c21540rpA00.A02 * 100;
                                                int i10 = c21540rpA00.A00;
                                                int i11 = i9 + i10;
                                                if (i10 <= 0 || (c21800sHA002 = c21540rpA00.A01) == null) {
                                                    c21800sHA002 = c21540rpA00.A00();
                                                }
                                                lightweightQuickPerformanceLogger.markerPoint(654114817, i11, AbstractC10760Rg.A0i("so_source_load_library_", "_start", c21800sHA002.A02), c15g.A06());
                                            }
                                        }

                                        public static final String A02(Throwable th5) {
                                            return th5 == null ? "success" : th5 instanceof UnsatisfiedLinkError ? "ULE" : "failure";
                                        }

                                        private final void A03(C21540rp c21540rp) {
                                            C21800sH c21800sHA00;
                                            C21800sH c21800sHA002;
                                            int i9 = c21540rp.A00;
                                            if (i9 <= 0 || (c21800sHA00 = c21540rp.A01) == null) {
                                                c21800sHA00 = c21540rp.A00();
                                            }
                                            if (c21800sHA00.A03 != null) {
                                                if (i9 <= 0 || (c21800sHA002 = c21540rp.A01) == null) {
                                                    c21800sHA002 = c21540rp.A00();
                                                }
                                                C00P c00p = c21800sHA002.A03;
                                                if (c00p == null) {
                                                    throw AnonymousClass001.A0L("Required value was null.");
                                                }
                                                c21800sHA002.A03 = null;
                                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A03;
                                                int i10 = c21540rp.A02 * 100;
                                                lightweightQuickPerformanceLogger.markerStart(654114817, i10 + i9, "library", c00p.A03, c00p.A01, TimeUnit.MILLISECONDS);
                                                lightweightQuickPerformanceLogger.markerAnnotate(654114817, i10 + c21540rp.A00, "flags", c00p.A00);
                                                lightweightQuickPerformanceLogger.markerAnnotate(654114817, i10 + c21540rp.A00, "isDependency", c00p.A04 ? 1 : 0);
                                                lightweightQuickPerformanceLogger.markerAnnotate(654114817, i10 + c21540rp.A00, "isMainThread", c00p.A05 ? 1 : 0);
                                                lightweightQuickPerformanceLogger.markerAnnotate(654114817, i10 + c21540rp.A00, "duringStartup", 1);
                                                String str8 = c00p.A02;
                                                if (str8 != null) {
                                                    lightweightQuickPerformanceLogger.markerAnnotate(654114817, i10 + c21540rp.A00, "mergedLibrary", str8);
                                                }
                                            }
                                        }

                                        private final void A04(C21540rp c21540rp, String str8, String str9, int i9, boolean z4) {
                                            int i10 = c21540rp.A00;
                                            if (i10 >= 100) {
                                                throw AnonymousClass001.A0L("Failed requirement.");
                                            }
                                            c21540rp.A00 = i10 + 1;
                                            C21800sH c21800sH = new C21800sH(c21540rp.A01);
                                            boolean z5 = false;
                                            if (!AbstractC21090r5.A00.contains(str8) && ThreadLocalRandom.current().nextInt() % c21540rp.A03.A01 == 0) {
                                                z5 = true;
                                            }
                                            c21800sH.A04 = z5;
                                            c21540rp.A01 = c21800sH;
                                            C21800sH c21800sHA00 = c21800sH;
                                            int i11 = c21540rp.A00;
                                            if (i11 <= 0) {
                                                c21800sH = c21540rp.A00();
                                            }
                                            if (c21800sH.A04) {
                                                if (i11 <= 0) {
                                                    c21800sHA00 = c21540rp.A00();
                                                }
                                                if (c21800sHA00.A03 != null) {
                                                    throw AnonymousClass001.A0L("Failed requirement.");
                                                }
                                                c21800sHA00.A03 = new C00P(str8, str9, i9, z4);
                                                if (this.A04) {
                                                    return;
                                                }
                                                A03(c21540rp);
                                                if (c21540rp.A00().A03 != null) {
                                                    throw AnonymousClass001.A0L("Failed requirement.");
                                                }
                                            }
                                        }

                                        private final void A05(C21540rp c21540rp, Throwable th5, boolean z4) {
                                            C21800sH c21800sHA00;
                                            C21800sH c21800sHA002;
                                            if (c21540rp.A00 <= 0 || (c21800sHA00 = c21540rp.A01) == null) {
                                                c21800sHA00 = c21540rp.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                if (z4 || th5 != null) {
                                                    A03(c21540rp);
                                                }
                                                int i9 = c21540rp.A00;
                                                if (i9 <= 0 || (c21800sHA002 = c21540rp.A01) == null) {
                                                    c21800sHA002 = c21540rp.A00();
                                                }
                                                if (c21800sHA002.A03 == null) {
                                                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A03;
                                                    int i10 = c21540rp.A02 * 100;
                                                    lightweightQuickPerformanceLogger.markerAnnotate(654114817, i10 + i9, "wasLoaded", z4 ? 1 : 0);
                                                    lightweightQuickPerformanceLogger.markerEnd(654114817, i10 + c21540rp.A00, th5 == null ? (short) 2 : (short) 3);
                                                }
                                            }
                                            int i11 = c21540rp.A00;
                                            if (i11 <= 0) {
                                                throw AnonymousClass001.A0L("Failed requirement.");
                                            }
                                            C21800sH c21800sH = c21540rp.A01;
                                            if (c21800sH == null) {
                                                throw AnonymousClass001.A0L("Required value was null.");
                                            }
                                            c21540rp.A01 = c21800sH.A05;
                                            c21540rp.A00 = i11 - 1;
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CV2() {
                                            C21800sH c21800sHA00;
                                            C21540rp c21540rpA00 = A00();
                                            if (c21540rpA00.A00 <= 0 || (c21800sHA00 = c21540rpA00.A01) == null) {
                                                c21800sHA00 = c21540rpA00.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                A03(c21540rpA00);
                                                this.A03.markerPoint(654114817, (c21540rpA00.A02 * 100) + c21540rpA00.A00, "so_file_loader_load_start", "load");
                                            }
                                        }

                                        public C21200rG(LightweightQuickPerformanceLogger c0zv2, int i9, boolean z4) {
                                            this.A03 = c0zv2;
                                            this.A04 = z4;
                                            this.A01 = i9;
                                        }

                                        private final C21540rp A00() {
                                            C21540rp c21540rpA01 = A01();
                                            if (c21540rpA01 != null) {
                                                return c21540rpA01;
                                            }
                                            throw AnonymousClass001.A0L("Required value was null.");
                                        }

                                        private final C21540rp A01() {
                                            C21540rp c21540rp;
                                            long id = Thread.currentThread().getId();
                                            LongSparseArray longSparseArray = this.A02;
                                            synchronized (longSparseArray) {
                                                c21540rp = (C21540rp) longSparseArray.get(id);
                                            }
                                            if (c21540rp == null || c21540rp.A00 > 0) {
                                                return c21540rp;
                                            }
                                            throw AnonymousClass001.A0L("Failed requirement.");
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void C7s(Throwable th5) {
                                            C21800sH c21800sHA00;
                                            C21540rp c21540rpA01 = A01();
                                            if (c21540rpA01 != null) {
                                                int i9 = c21540rpA01.A00;
                                                if (i9 <= 0 || (c21800sHA00 = c21540rpA01.A01) == null) {
                                                    c21800sHA00 = c21540rpA01.A00();
                                                }
                                                if (c21800sHA00.A04) {
                                                    if (c21540rpA01.A00().A03 != null) {
                                                        throw AnonymousClass001.A0L("Failed requirement.");
                                                    }
                                                    this.A03.markerPoint(654114817, (c21540rpA01.A02 * 100) + i9, "get_dependencies_end", A02(th5));
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void C7t() {
                                            C21800sH c21800sHA00;
                                            C21540rp c21540rpA01 = A01();
                                            if (c21540rpA01 != null) {
                                                if (c21540rpA01.A00 <= 0 || (c21800sHA00 = c21540rpA01.A01) == null) {
                                                    c21800sHA00 = c21540rpA01.A00();
                                                }
                                                if (c21800sHA00.A04) {
                                                    A03(c21540rpA01);
                                                    this.A03.markerPoint(654114817, (c21540rpA01.A02 * 100) + c21540rpA01.A00, "get_dependencies_start");
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CCA(Throwable th5, boolean z4) {
                                            C21800sH c21800sHA00;
                                            C21800sH c21800sHA002;
                                            C21540rp c21540rpA00 = A00();
                                            A05(c21540rpA00, th5, z4);
                                            int i9 = c21540rpA00.A00;
                                            if (!(i9 > 0)) {
                                                throw AnonymousClass001.A0L("Failed requirement.");
                                            }
                                            if (i9 <= 0 || (c21800sHA00 = c21540rpA00.A01) == null) {
                                                c21800sHA00 = c21540rpA00.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                if (c21540rpA00.A00().A03 != null) {
                                                    throw AnonymousClass001.A0L("Failed requirement.");
                                                }
                                                this.A03.markerPoint(654114817, (c21540rpA00.A02 * 100) + i9, AbstractC10760Rg.A0i("dependency_load_", "_end", c21540rpA00.A00().A00), A02(th5));
                                            }
                                            if (c21540rpA00.A00 <= 0 || (c21800sHA002 = c21540rpA00.A01) == null) {
                                                c21800sHA002 = c21540rpA00.A00();
                                            }
                                            c21800sHA002.A00++;
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CCV(Throwable th5, boolean z4) {
                                            C21540rp c21540rpA00 = A00();
                                            A05(c21540rpA00, th5, z4);
                                            if (c21540rpA00.A00 <= 0) {
                                                long id = Thread.currentThread().getId();
                                                LongSparseArray longSparseArray = this.A02;
                                                synchronized (longSparseArray) {
                                                    longSparseArray.delete(id);
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void COY(Throwable th5) {
                                            C21540rp c21540rpA00 = A00();
                                            if (c21540rpA00.A00().A04) {
                                                if (c21540rpA00.A00().A03 != null) {
                                                    throw AnonymousClass001.A0L("Failed requirement.");
                                                }
                                                this.A03.markerPoint(654114817, (c21540rpA00.A02 * 100) + c21540rpA00.A00, AbstractC10760Rg.A0i("recovery_strategy_", "_end", c21540rpA00.A00().A01), A02(th5));
                                            }
                                            c21540rpA00.A00().A01++;
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void COZ() {
                                            C21540rp c21540rpA00 = A00();
                                            if (c21540rpA00.A00().A04) {
                                                A03(c21540rpA00);
                                                this.A03.markerPoint(654114817, (c21540rpA00.A02 * 100) + c21540rpA00.A00, AbstractC10760Rg.A0i("recovery_strategy_", "_start", c21540rpA00.A00().A01));
                                            }
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CV1(Throwable th5) {
                                            C21800sH c21800sHA00;
                                            C21800sH c21800sHA002;
                                            C21540rp c21540rpA00 = A00();
                                            int i9 = c21540rpA00.A00;
                                            if (i9 <= 0 || (c21800sHA00 = c21540rpA00.A01) == null) {
                                                c21800sHA00 = c21540rpA00.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                if (i9 <= 0 || (c21800sHA002 = c21540rpA00.A01) == null) {
                                                    c21800sHA002 = c21540rpA00.A00();
                                                }
                                                if (c21800sHA002.A03 != null) {
                                                    throw AnonymousClass001.A0L("Failed requirement.");
                                                }
                                                this.A03.markerPoint(654114817, (c21540rpA00.A02 * 100) + i9, "so_file_loader_load_end", A02(th5));
                                            }
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CV3(Throwable th5) {
                                            C21800sH c21800sHA00;
                                            C21800sH c21800sHA002;
                                            C21800sH c21800sHA003;
                                            C21800sH c21800sHA004;
                                            C21540rp c21540rpA00 = A00();
                                            int i9 = c21540rpA00.A00;
                                            if (i9 <= 0 || (c21800sHA00 = c21540rpA00.A01) == null) {
                                                c21800sHA00 = c21540rpA00.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                if (i9 <= 0 || (c21800sHA003 = c21540rpA00.A01) == null) {
                                                    c21800sHA003 = c21540rpA00.A00();
                                                }
                                                if (c21800sHA003.A03 != null) {
                                                    throw AnonymousClass001.A0L("Failed requirement.");
                                                }
                                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A03;
                                                int i10 = (c21540rpA00.A02 * 100) + i9;
                                                if (i9 <= 0 || (c21800sHA004 = c21540rpA00.A01) == null) {
                                                    c21800sHA004 = c21540rpA00.A00();
                                                }
                                                lightweightQuickPerformanceLogger.markerPoint(654114817, i10, AbstractC10760Rg.A0i("so_source_load_library_", "_end", c21800sHA004.A02), A02(th5));
                                            }
                                            if (c21540rpA00.A00 <= 0 || (c21800sHA002 = c21540rpA00.A01) == null) {
                                                c21800sHA002 = c21540rpA00.A00();
                                            }
                                            c21800sHA002.A02++;
                                        }
                                    };
                                } else {
                                    c21200rG = new InterfaceC21510rm(c0zv2, 1, false) { // from class: X.0rG
                                        public int A00;
                                        public final int A01;
                                        public final LongSparseArray A02 = new LongSparseArray(5);
                                        public final LightweightQuickPerformanceLogger A03;
                                        public final boolean A04;

                                        @Override // p000X.InterfaceC21510rm
                                        public void CCB(String str8, int i9) {
                                            C21800sH c21800sHA00;
                                            C24750yX.A0G(str8, 0);
                                            C21540rp c21540rpA00 = A00();
                                            if (c21540rpA00.A00 <= 0 || (c21800sHA00 = c21540rpA00.A01) == null) {
                                                c21800sHA00 = c21540rpA00.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                A03(c21540rpA00);
                                                this.A03.markerPoint(654114817, (c21540rpA00.A02 * 100) + c21540rpA00.A00, AbstractC10760Rg.A0i("dependency_load_", "_start", c21540rpA00.A00().A00), str8);
                                            }
                                            String strSubstring = str8.substring(3, str8.length() - 3);
                                            C24750yX.A0C(strSubstring);
                                            A04(c21540rpA00, strSubstring, null, i9, true);
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CCW(String str8, String str9, int i9) {
                                            C21540rp c21540rpA01 = A01();
                                            if (c21540rpA01 == null) {
                                                long id = Thread.currentThread().getId();
                                                LongSparseArray longSparseArray = this.A02;
                                                synchronized (longSparseArray) {
                                                    int i10 = this.A00;
                                                    this.A00 = i10 + 1;
                                                    c21540rpA01 = new C21540rp(this, i10);
                                                    longSparseArray.put(id, c21540rpA01);
                                                }
                                            }
                                            A04(c21540rpA01, str8, str9, i9, false);
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CV4(C15G c15g) {
                                            C21800sH c21800sHA00;
                                            C21800sH c21800sHA002;
                                            C24750yX.A0G(c15g, 0);
                                            C21540rp c21540rpA00 = A00();
                                            if (c21540rpA00.A00 <= 0 || (c21800sHA00 = c21540rpA00.A01) == null) {
                                                c21800sHA00 = c21540rpA00.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                A03(c21540rpA00);
                                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A03;
                                                int i9 = c21540rpA00.A02 * 100;
                                                int i10 = c21540rpA00.A00;
                                                int i11 = i9 + i10;
                                                if (i10 <= 0 || (c21800sHA002 = c21540rpA00.A01) == null) {
                                                    c21800sHA002 = c21540rpA00.A00();
                                                }
                                                lightweightQuickPerformanceLogger.markerPoint(654114817, i11, AbstractC10760Rg.A0i("so_source_load_library_", "_start", c21800sHA002.A02), c15g.A06());
                                            }
                                        }

                                        public static final String A02(Throwable th5) {
                                            return th5 == null ? "success" : th5 instanceof UnsatisfiedLinkError ? "ULE" : "failure";
                                        }

                                        private final void A03(C21540rp c21540rp) {
                                            C21800sH c21800sHA00;
                                            C21800sH c21800sHA002;
                                            int i9 = c21540rp.A00;
                                            if (i9 <= 0 || (c21800sHA00 = c21540rp.A01) == null) {
                                                c21800sHA00 = c21540rp.A00();
                                            }
                                            if (c21800sHA00.A03 != null) {
                                                if (i9 <= 0 || (c21800sHA002 = c21540rp.A01) == null) {
                                                    c21800sHA002 = c21540rp.A00();
                                                }
                                                C00P c00p = c21800sHA002.A03;
                                                if (c00p == null) {
                                                    throw AnonymousClass001.A0L("Required value was null.");
                                                }
                                                c21800sHA002.A03 = null;
                                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A03;
                                                int i10 = c21540rp.A02 * 100;
                                                lightweightQuickPerformanceLogger.markerStart(654114817, i10 + i9, "library", c00p.A03, c00p.A01, TimeUnit.MILLISECONDS);
                                                lightweightQuickPerformanceLogger.markerAnnotate(654114817, i10 + c21540rp.A00, "flags", c00p.A00);
                                                lightweightQuickPerformanceLogger.markerAnnotate(654114817, i10 + c21540rp.A00, "isDependency", c00p.A04 ? 1 : 0);
                                                lightweightQuickPerformanceLogger.markerAnnotate(654114817, i10 + c21540rp.A00, "isMainThread", c00p.A05 ? 1 : 0);
                                                lightweightQuickPerformanceLogger.markerAnnotate(654114817, i10 + c21540rp.A00, "duringStartup", 1);
                                                String str8 = c00p.A02;
                                                if (str8 != null) {
                                                    lightweightQuickPerformanceLogger.markerAnnotate(654114817, i10 + c21540rp.A00, "mergedLibrary", str8);
                                                }
                                            }
                                        }

                                        private final void A04(C21540rp c21540rp, String str8, String str9, int i9, boolean z4) {
                                            int i10 = c21540rp.A00;
                                            if (i10 >= 100) {
                                                throw AnonymousClass001.A0L("Failed requirement.");
                                            }
                                            c21540rp.A00 = i10 + 1;
                                            C21800sH c21800sH = new C21800sH(c21540rp.A01);
                                            boolean z5 = false;
                                            if (!AbstractC21090r5.A00.contains(str8) && ThreadLocalRandom.current().nextInt() % c21540rp.A03.A01 == 0) {
                                                z5 = true;
                                            }
                                            c21800sH.A04 = z5;
                                            c21540rp.A01 = c21800sH;
                                            C21800sH c21800sHA00 = c21800sH;
                                            int i11 = c21540rp.A00;
                                            if (i11 <= 0) {
                                                c21800sH = c21540rp.A00();
                                            }
                                            if (c21800sH.A04) {
                                                if (i11 <= 0) {
                                                    c21800sHA00 = c21540rp.A00();
                                                }
                                                if (c21800sHA00.A03 != null) {
                                                    throw AnonymousClass001.A0L("Failed requirement.");
                                                }
                                                c21800sHA00.A03 = new C00P(str8, str9, i9, z4);
                                                if (this.A04) {
                                                    return;
                                                }
                                                A03(c21540rp);
                                                if (c21540rp.A00().A03 != null) {
                                                    throw AnonymousClass001.A0L("Failed requirement.");
                                                }
                                            }
                                        }

                                        private final void A05(C21540rp c21540rp, Throwable th5, boolean z4) {
                                            C21800sH c21800sHA00;
                                            C21800sH c21800sHA002;
                                            if (c21540rp.A00 <= 0 || (c21800sHA00 = c21540rp.A01) == null) {
                                                c21800sHA00 = c21540rp.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                if (z4 || th5 != null) {
                                                    A03(c21540rp);
                                                }
                                                int i9 = c21540rp.A00;
                                                if (i9 <= 0 || (c21800sHA002 = c21540rp.A01) == null) {
                                                    c21800sHA002 = c21540rp.A00();
                                                }
                                                if (c21800sHA002.A03 == null) {
                                                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A03;
                                                    int i10 = c21540rp.A02 * 100;
                                                    lightweightQuickPerformanceLogger.markerAnnotate(654114817, i10 + i9, "wasLoaded", z4 ? 1 : 0);
                                                    lightweightQuickPerformanceLogger.markerEnd(654114817, i10 + c21540rp.A00, th5 == null ? (short) 2 : (short) 3);
                                                }
                                            }
                                            int i11 = c21540rp.A00;
                                            if (i11 <= 0) {
                                                throw AnonymousClass001.A0L("Failed requirement.");
                                            }
                                            C21800sH c21800sH = c21540rp.A01;
                                            if (c21800sH == null) {
                                                throw AnonymousClass001.A0L("Required value was null.");
                                            }
                                            c21540rp.A01 = c21800sH.A05;
                                            c21540rp.A00 = i11 - 1;
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CV2() {
                                            C21800sH c21800sHA00;
                                            C21540rp c21540rpA00 = A00();
                                            if (c21540rpA00.A00 <= 0 || (c21800sHA00 = c21540rpA00.A01) == null) {
                                                c21800sHA00 = c21540rpA00.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                A03(c21540rpA00);
                                                this.A03.markerPoint(654114817, (c21540rpA00.A02 * 100) + c21540rpA00.A00, "so_file_loader_load_start", "load");
                                            }
                                        }

                                        public C21200rG(LightweightQuickPerformanceLogger c0zv2, int i9, boolean z4) {
                                            this.A03 = c0zv2;
                                            this.A04 = z4;
                                            this.A01 = i9;
                                        }

                                        private final C21540rp A00() {
                                            C21540rp c21540rpA01 = A01();
                                            if (c21540rpA01 != null) {
                                                return c21540rpA01;
                                            }
                                            throw AnonymousClass001.A0L("Required value was null.");
                                        }

                                        private final C21540rp A01() {
                                            C21540rp c21540rp;
                                            long id = Thread.currentThread().getId();
                                            LongSparseArray longSparseArray = this.A02;
                                            synchronized (longSparseArray) {
                                                c21540rp = (C21540rp) longSparseArray.get(id);
                                            }
                                            if (c21540rp == null || c21540rp.A00 > 0) {
                                                return c21540rp;
                                            }
                                            throw AnonymousClass001.A0L("Failed requirement.");
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void C7s(Throwable th5) {
                                            C21800sH c21800sHA00;
                                            C21540rp c21540rpA01 = A01();
                                            if (c21540rpA01 != null) {
                                                int i9 = c21540rpA01.A00;
                                                if (i9 <= 0 || (c21800sHA00 = c21540rpA01.A01) == null) {
                                                    c21800sHA00 = c21540rpA01.A00();
                                                }
                                                if (c21800sHA00.A04) {
                                                    if (c21540rpA01.A00().A03 != null) {
                                                        throw AnonymousClass001.A0L("Failed requirement.");
                                                    }
                                                    this.A03.markerPoint(654114817, (c21540rpA01.A02 * 100) + i9, "get_dependencies_end", A02(th5));
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void C7t() {
                                            C21800sH c21800sHA00;
                                            C21540rp c21540rpA01 = A01();
                                            if (c21540rpA01 != null) {
                                                if (c21540rpA01.A00 <= 0 || (c21800sHA00 = c21540rpA01.A01) == null) {
                                                    c21800sHA00 = c21540rpA01.A00();
                                                }
                                                if (c21800sHA00.A04) {
                                                    A03(c21540rpA01);
                                                    this.A03.markerPoint(654114817, (c21540rpA01.A02 * 100) + c21540rpA01.A00, "get_dependencies_start");
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CCA(Throwable th5, boolean z4) {
                                            C21800sH c21800sHA00;
                                            C21800sH c21800sHA002;
                                            C21540rp c21540rpA00 = A00();
                                            A05(c21540rpA00, th5, z4);
                                            int i9 = c21540rpA00.A00;
                                            if (!(i9 > 0)) {
                                                throw AnonymousClass001.A0L("Failed requirement.");
                                            }
                                            if (i9 <= 0 || (c21800sHA00 = c21540rpA00.A01) == null) {
                                                c21800sHA00 = c21540rpA00.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                if (c21540rpA00.A00().A03 != null) {
                                                    throw AnonymousClass001.A0L("Failed requirement.");
                                                }
                                                this.A03.markerPoint(654114817, (c21540rpA00.A02 * 100) + i9, AbstractC10760Rg.A0i("dependency_load_", "_end", c21540rpA00.A00().A00), A02(th5));
                                            }
                                            if (c21540rpA00.A00 <= 0 || (c21800sHA002 = c21540rpA00.A01) == null) {
                                                c21800sHA002 = c21540rpA00.A00();
                                            }
                                            c21800sHA002.A00++;
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CCV(Throwable th5, boolean z4) {
                                            C21540rp c21540rpA00 = A00();
                                            A05(c21540rpA00, th5, z4);
                                            if (c21540rpA00.A00 <= 0) {
                                                long id = Thread.currentThread().getId();
                                                LongSparseArray longSparseArray = this.A02;
                                                synchronized (longSparseArray) {
                                                    longSparseArray.delete(id);
                                                }
                                            }
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void COY(Throwable th5) {
                                            C21540rp c21540rpA00 = A00();
                                            if (c21540rpA00.A00().A04) {
                                                if (c21540rpA00.A00().A03 != null) {
                                                    throw AnonymousClass001.A0L("Failed requirement.");
                                                }
                                                this.A03.markerPoint(654114817, (c21540rpA00.A02 * 100) + c21540rpA00.A00, AbstractC10760Rg.A0i("recovery_strategy_", "_end", c21540rpA00.A00().A01), A02(th5));
                                            }
                                            c21540rpA00.A00().A01++;
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void COZ() {
                                            C21540rp c21540rpA00 = A00();
                                            if (c21540rpA00.A00().A04) {
                                                A03(c21540rpA00);
                                                this.A03.markerPoint(654114817, (c21540rpA00.A02 * 100) + c21540rpA00.A00, AbstractC10760Rg.A0i("recovery_strategy_", "_start", c21540rpA00.A00().A01));
                                            }
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CV1(Throwable th5) {
                                            C21800sH c21800sHA00;
                                            C21800sH c21800sHA002;
                                            C21540rp c21540rpA00 = A00();
                                            int i9 = c21540rpA00.A00;
                                            if (i9 <= 0 || (c21800sHA00 = c21540rpA00.A01) == null) {
                                                c21800sHA00 = c21540rpA00.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                if (i9 <= 0 || (c21800sHA002 = c21540rpA00.A01) == null) {
                                                    c21800sHA002 = c21540rpA00.A00();
                                                }
                                                if (c21800sHA002.A03 != null) {
                                                    throw AnonymousClass001.A0L("Failed requirement.");
                                                }
                                                this.A03.markerPoint(654114817, (c21540rpA00.A02 * 100) + i9, "so_file_loader_load_end", A02(th5));
                                            }
                                        }

                                        @Override // p000X.InterfaceC21510rm
                                        public void CV3(Throwable th5) {
                                            C21800sH c21800sHA00;
                                            C21800sH c21800sHA002;
                                            C21800sH c21800sHA003;
                                            C21800sH c21800sHA004;
                                            C21540rp c21540rpA00 = A00();
                                            int i9 = c21540rpA00.A00;
                                            if (i9 <= 0 || (c21800sHA00 = c21540rpA00.A01) == null) {
                                                c21800sHA00 = c21540rpA00.A00();
                                            }
                                            if (c21800sHA00.A04) {
                                                if (i9 <= 0 || (c21800sHA003 = c21540rpA00.A01) == null) {
                                                    c21800sHA003 = c21540rpA00.A00();
                                                }
                                                if (c21800sHA003.A03 != null) {
                                                    throw AnonymousClass001.A0L("Failed requirement.");
                                                }
                                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A03;
                                                int i10 = (c21540rpA00.A02 * 100) + i9;
                                                if (i9 <= 0 || (c21800sHA004 = c21540rpA00.A01) == null) {
                                                    c21800sHA004 = c21540rpA00.A00();
                                                }
                                                lightweightQuickPerformanceLogger.markerPoint(654114817, i10, AbstractC10760Rg.A0i("so_source_load_library_", "_end", c21800sHA004.A02), A02(th5));
                                            }
                                            if (c21540rpA00.A00 <= 0 || (c21800sHA002 = c21540rpA00.A01) == null) {
                                                c21800sHA002 = c21540rpA00.A00();
                                            }
                                            c21800sHA002.A02++;
                                        }
                                    };
                                }
                                AbstractC17680kp.A00(c21200rG);
                                if (C16320gt.A01(abstractApplicationC14060cw).A9D) {
                                    AbstractC17680kp.A00(new C18880n0());
                                }
                                C25080zo c25080zo = null;
                                String[] strArr = abstractApplicationC14060cw.getApplicationInfo().splitSourceDirs;
                                C25080zo c25080zo2 = null;
                                if (strArr != null) {
                                    int length2 = strArr.length;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 < length2) {
                                            String str8 = strArr[i9];
                                            if (str8 == null) {
                                                C24750yX.A08();
                                                break;
                                            } else {
                                                String strA0k = AbstractC10760Rg.A0k("split_", "d_native_raw_v7", ".apk");
                                                C24750yX.A0G(strA0k, 1);
                                                if (str8.endsWith(strA0k)) {
                                                    try {
                                                        zipFile = new ZipFile(str8);
                                                    } catch (IOException unused) {
                                                    }
                                                    try {
                                                        if (zipFile.getEntry("assets/d_native_raw_v7/stub") != null) {
                                                            zipFile.close();
                                                        } else {
                                                            zipFile.close();
                                                            c25080zo2 = new C25080zo(str8);
                                                            if (c25080zo2 == null) {
                                                            }
                                                        }
                                                    } finally {
                                                    }
                                                } else {
                                                    i9++;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    c25080zo2 = null;
                                }
                                if (C19190ne.A00(abstractApplicationC14060cw).contains("d_native_raw_v7")) {
                                    c25080zo = c25080zo2;
                                    if (c25080zo2 != null) {
                                        i7 = i7 | Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED | Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                                    }
                                }
                                try {
                                    C15G[] c15gArr = (C15G[]) Arrays.copyOf(new C15G[]{c25080zo}, 1);
                                    synchronized (C15280f0.class) {
                                        if (C15280f0.A01) {
                                            Log.w("FbSoLoader", "FBSoLoader already initialiazed");
                                        } else {
                                            int i10 = i7 & 65535;
                                            boolean z4 = (262144 & (i7 & (-65536))) != 0;
                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites2 = StrictMode.allowThreadDiskWrites();
                                            try {
                                                try {
                                                    try {
                                                        if (EndToEnd.A04()) {
                                                            i10 &= -3;
                                                        }
                                                        C20050pB.A06(abstractApplicationC14060cw, new C15V(abstractApplicationC14060cw) { // from class: X.15I
                                                            public static Method A02;
                                                            public static Method A03;
                                                            public ApplicationInfo A00 = null;
                                                            public final Context A01;

                                                            public static void A00() {
                                                                Method method;
                                                                if (Build.VERSION.SDK_INT >= 33) {
                                                                    method = (Method) AbstractC16800j2.A00(IPackageManager.class, "getApplicationInfo", "(Ljava/lang/String;JI)Landroid/content/pm/ApplicationInfo;", 0);
                                                                } else {
                                                                    Class cls2 = Integer.TYPE;
                                                                    method = IPackageManager.class.getMethod("getApplicationInfo", String.class, cls2, cls2);
                                                                }
                                                                Method method2 = (Method) AbstractC16800j2.A00(UserHandle.class, "myUserId", "()I", 1);
                                                                synchronized (C15I.class) {
                                                                    A02 = method;
                                                                    A03 = method2;
                                                                }
                                                                Log.w("soloader.ApplicationInfoProvider", AbstractC10760Rg.A0x("initialized: getApplicationInfo: ", method == null ? "no" : "yes", "; myUserId: ", method2 == null ? "no" : "yes"));
                                                            }

                                                            /* JADX WARN: Removed duplicated region for block: B:46:0x00a3 A[Catch: IllegalAccessException | InvocationTargetException -> 0x00b3, IllegalAccessException -> 0x00b5, all -> 0x00d6, TryCatch #4 {, blocks: (B:6:0x0010, B:8:0x0014, B:60:0x00c1, B:10:0x001c, B:12:0x002a, B:17:0x0041, B:59:0x00bf, B:20:0x004b, B:25:0x0052, B:26:0x0058, B:27:0x005d, B:29:0x0063, B:30:0x0069, B:33:0x0075, B:46:0x00a3, B:47:0x00a9, B:34:0x0079, B:39:0x0082, B:41:0x0088, B:42:0x008e, B:43:0x0099, B:50:0x00b2, B:58:0x00ba, B:57:0x00b9, B:13:0x0030, B:15:0x003a, B:21:0x004c, B:22:0x004e), top: B:75:0x0010, inners: #2, #5 }] */
                                                            /* JADX WARN: Removed duplicated region for block: B:47:0x00a9 A[Catch: IllegalAccessException | InvocationTargetException -> 0x00b3, IllegalAccessException -> 0x00b5, all -> 0x00d6, TRY_LEAVE, TryCatch #4 {, blocks: (B:6:0x0010, B:8:0x0014, B:60:0x00c1, B:10:0x001c, B:12:0x002a, B:17:0x0041, B:59:0x00bf, B:20:0x004b, B:25:0x0052, B:26:0x0058, B:27:0x005d, B:29:0x0063, B:30:0x0069, B:33:0x0075, B:46:0x00a3, B:47:0x00a9, B:34:0x0079, B:39:0x0082, B:41:0x0088, B:42:0x008e, B:43:0x0099, B:50:0x00b2, B:58:0x00ba, B:57:0x00b9, B:13:0x0030, B:15:0x003a, B:21:0x004c, B:22:0x004e), top: B:75:0x0010, inners: #2, #5 }] */
                                                            @Override // p000X.C15V
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public /* bridge */ /* synthetic */ ApplicationInfo AVw() {
                                                                Method method;
                                                                Method method2;
                                                                ApplicationInfo applicationInfo;
                                                                String str9;
                                                                ApplicationInfo applicationInfo2;
                                                                Context context = this.A01;
                                                                ApplicationInfo applicationInfo3 = context.getApplicationInfo();
                                                                if (!AnonymousClass001.A1V(applicationInfo3.sourceDir)) {
                                                                    synchronized (this) {
                                                                        ApplicationInfo applicationInfo4 = this.A00;
                                                                        if (applicationInfo4 == null || !AnonymousClass001.A1V(applicationInfo4.sourceDir)) {
                                                                            Log.w("soloader.ApplicationInfoProvider", "performing a PM cache lookup");
                                                                            PackageManager packageManager = context.getPackageManager();
                                                                            ApplicationInfo applicationInfo5 = null;
                                                                            if (packageManager == null) {
                                                                                Log.w("soloader.ApplicationInfoProvider", "getPackageManager returned null");
                                                                            } else {
                                                                                try {
                                                                                    applicationInfo5 = packageManager.getApplicationInfo(((PackageItemInfo) applicationInfo3).packageName, 1024);
                                                                                } catch (PackageManager.NameNotFoundException e7) {
                                                                                    Log.w("soloader.ApplicationInfoProvider", "Could not get ApplicationInfo from PM cache", e7);
                                                                                }
                                                                            }
                                                                            if (applicationInfo5 == null || !AnonymousClass001.A1V(applicationInfo5.sourceDir)) {
                                                                                synchronized (C15I.class) {
                                                                                    method = A03;
                                                                                }
                                                                                applicationInfo5 = null;
                                                                                if (method == null) {
                                                                                    Log.w("soloader.ApplicationInfoProvider", "myUserId reference not initialized");
                                                                                } else {
                                                                                    Log.w("soloader.ApplicationInfoProvider", "performing a direct PM call");
                                                                                    try {
                                                                                        IPackageManager packageManager2 = ActivityThread.getPackageManager();
                                                                                        if (packageManager2 == null) {
                                                                                            Log.w("soloader.ApplicationInfoProvider", "ActivityThread.getPackageManager returned null");
                                                                                        } else {
                                                                                            String str10 = ((PackageItemInfo) applicationInfo3).packageName;
                                                                                            Object objInvoke = method.invoke(UserHandle.class, null);
                                                                                            if (objInvoke == null) {
                                                                                                str9 = "userId is null";
                                                                                            } else {
                                                                                                synchronized (C15I.class) {
                                                                                                    method2 = A02;
                                                                                                }
                                                                                                if (method2 == null) {
                                                                                                    str9 = "getApplicationInfo not initialized";
                                                                                                } else {
                                                                                                    applicationInfo = (ApplicationInfo) method2.invoke(packageManager2, str10, Build.VERSION.SDK_INT >= 33 ? Long.valueOf(OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) : 1024, objInvoke);
                                                                                                    if (applicationInfo != null) {
                                                                                                        Log.w("soloader.ApplicationInfoProvider", "direct PM call returned null");
                                                                                                    } else {
                                                                                                        Log.w("soloader.ApplicationInfoProvider", "direct PM call succeeded");
                                                                                                        applicationInfo5 = applicationInfo;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            Log.w("soloader.ApplicationInfoProvider", str9);
                                                                                            applicationInfo = null;
                                                                                            if (applicationInfo != null) {
                                                                                            }
                                                                                        }
                                                                                    } catch (IllegalAccessException | InvocationTargetException e8) {
                                                                                        Log.w("soloader.ApplicationInfoProvider", "Could not get ApplicationInfo from PM", e8);
                                                                                    }
                                                                                }
                                                                            }
                                                                            this.A00 = applicationInfo5;
                                                                        }
                                                                        applicationInfo2 = this.A00;
                                                                    }
                                                                    if (applicationInfo2 != null) {
                                                                        if (!AnonymousClass001.A1V(applicationInfo2.sourceDir)) {
                                                                            Log.w("soloader.ApplicationInfoProvider", "Fresh ApplicationInfo is stale too");
                                                                        }
                                                                        return applicationInfo2;
                                                                    }
                                                                }
                                                                return applicationInfo3;
                                                            }

                                                            {
                                                                this.A01 = abstractApplicationC14060cw;
                                                            }
                                                        }, i10);
                                                        try {
                                                            if (C23090uW.A05 && C23090uW.A05) {
                                                                synchronized (C23090uW.class) {
                                                                    try {
                                                                        if (C23090uW.A05) {
                                                                            throw AnonymousClass001.A0P("Trying to initialize NativeDeps but it was already initialized");
                                                                        }
                                                                    } finally {
                                                                    }
                                                                }
                                                            }
                                                            inputStreamOpen = abstractApplicationC14060cw.getAssets().open("native_deps.txt");
                                                        } catch (IOException e7) {
                                                            AbstractC10760Rg.A1F("Failed to use native deps file in APK, falling back to using MinElf to get library dependencies:", e7.getMessage(), "SoLoader[NativeDeps]");
                                                        }
                                                        try {
                                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                            byte[] bArr = new byte[1024];
                                                            while (true) {
                                                                int i11 = inputStreamOpen.read(bArr);
                                                                if (i11 != -1) {
                                                                    byteArrayOutputStream.write(bArr, 0, i11);
                                                                } else {
                                                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                                    inputStreamOpen.close();
                                                                    if (byteArray == null) {
                                                                        Log.w("SoLoader[NativeDeps]", "depsBytes is null");
                                                                    }
                                                                    int i12 = 0;
                                                                    while (true) {
                                                                        length = byteArray.length;
                                                                        if (i12 < length && byteArray[i12] != 10) {
                                                                            i12++;
                                                                        }
                                                                    }
                                                                    if (i12 < length) {
                                                                        i12++;
                                                                    }
                                                                    int i13 = length;
                                                                    if (i12 >= length) {
                                                                        sbA0k = AnonymousClass001.A0k();
                                                                        sbA0k.append("Invalid native deps file, deps_offset (");
                                                                        sbA0k.append(i12);
                                                                        str5 = ") >= length (";
                                                                    } else {
                                                                        try {
                                                                            i13 = Integer.parseInt(new String(byteArray, 0, i12 - 1));
                                                                            if (i13 > 0) {
                                                                                C23090uW.A01 = new HashMap(((int) (i13 / 1.0f)) + 1, 1.0f);
                                                                                C23090uW.A00 = new ArrayList(i13);
                                                                                while (true) {
                                                                                    int i14 = 5381;
                                                                                    int i15 = i12;
                                                                                    while (true) {
                                                                                        try {
                                                                                            byte b = byteArray[i15];
                                                                                            if (b > 32) {
                                                                                                i14 = (i14 << 5) + i14 + b;
                                                                                                i15++;
                                                                                            } else {
                                                                                                C23090uW.A02(i14, i12);
                                                                                                boolean z5 = b != 32;
                                                                                                while (true) {
                                                                                                    i12 = i15 + 1;
                                                                                                    if (z5) {
                                                                                                        break;
                                                                                                    }
                                                                                                    while (byteArray[i12] != 10) {
                                                                                                        try {
                                                                                                            i12++;
                                                                                                        } catch (IndexOutOfBoundsException unused2) {
                                                                                                            if (C23090uW.A00.size() != i13) {
                                                                                                                sbA0k = AnonymousClass001.A0k();
                                                                                                                sbA0k.append("Invalid native deps file, precomputed libs size (");
                                                                                                                sbA0k.append(C23090uW.A00.size());
                                                                                                                str5 = ") != libsCount (";
                                                                                                                sbA0k.append(str5);
                                                                                                                sbA0k.append(i13);
                                                                                                                sbA0k.append(")");
                                                                                                                Log.w("SoLoader[NativeDeps]", sbA0k.toString());
                                                                                                                str4 = "FbSoLoader";
                                                                                                                strA1D = "Failed to use precomputed native lib dependencies file";
                                                                                                                Log.w(str4, strA1D);
                                                                                                                if (c15gArr != null) {
                                                                                                                }
                                                                                                                if (z4) {
                                                                                                                }
                                                                                                                C15280f0.A00 = abstractApplicationC14060cw;
                                                                                                                Log.w(str4, "Initialized FBSoLoader");
                                                                                                                Set set = AbstractC19210ng.A00;
                                                                                                                List<String> list = AbstractC19180nd.A00;
                                                                                                                setA0y = AbstractC12100Xa.A0y(list, C19190ne.A00(abstractApplicationC14060cw));
                                                                                                                if (setA0y.size() != 1) {
                                                                                                                }
                                                                                                                while (r3.hasNext()) {
                                                                                                                }
                                                                                                                e = null;
                                                                                                                ReentrantReadWriteLock reentrantReadWriteLock = C20050pB.A0A;
                                                                                                                reentrantReadWriteLock.readLock().lock();
                                                                                                                if (C20050pB.A0E != null) {
                                                                                                                }
                                                                                                                strA04 = C17890lF.A00().A04();
                                                                                                                if (strA04 != null) {
                                                                                                                }
                                                                                                                BSODActivity.A00(messengerSharedLibrariesErrorDelegate.A00, R.string._name_removed__res_0x7f140076, R.string._name_removed__res_0x7f140078, R.string._name_removed__res_0x7f140077, R.string._name_removed__res_0x7f14000e);
                                                                                                                runtimeException = new RuntimeException("Architecture mismatch", e);
                                                                                                                Thread threadCurrentThread = Thread.currentThread();
                                                                                                                synchronized (C17000jT.class) {
                                                                                                                }
                                                                                                            } else {
                                                                                                                C23090uW.A02 = byteArray;
                                                                                                                C23090uW.A05 = true;
                                                                                                                str4 = "FbSoLoader";
                                                                                                                strA1D = AbstractC10760Rg.A1D("Will use precomputed native lib dependencies file, reading directly from the APK using AssetManager ", true);
                                                                                                                Log.w(str4, strA1D);
                                                                                                                if (c15gArr != null) {
                                                                                                                }
                                                                                                                if (z4) {
                                                                                                                }
                                                                                                                C15280f0.A00 = abstractApplicationC14060cw;
                                                                                                                Log.w(str4, "Initialized FBSoLoader");
                                                                                                                Set set2 = AbstractC19210ng.A00;
                                                                                                                List<String> list2 = AbstractC19180nd.A00;
                                                                                                                setA0y = AbstractC12100Xa.A0y(list2, C19190ne.A00(abstractApplicationC14060cw));
                                                                                                                if (setA0y.size() != 1) {
                                                                                                                }
                                                                                                                while (r3.hasNext()) {
                                                                                                                }
                                                                                                                e = null;
                                                                                                                ReentrantReadWriteLock reentrantReadWriteLock2 = C20050pB.A0A;
                                                                                                                reentrantReadWriteLock2.readLock().lock();
                                                                                                                if (C20050pB.A0E != null) {
                                                                                                                }
                                                                                                                strA04 = C17890lF.A00().A04();
                                                                                                                if (strA04 != null) {
                                                                                                                }
                                                                                                                BSODActivity.A00(messengerSharedLibrariesErrorDelegate.A00, R.string._name_removed__res_0x7f140076, R.string._name_removed__res_0x7f140078, R.string._name_removed__res_0x7f140077, R.string._name_removed__res_0x7f14000e);
                                                                                                                runtimeException = new RuntimeException("Architecture mismatch", e);
                                                                                                                Thread threadCurrentThread2 = Thread.currentThread();
                                                                                                                synchronized (C17000jT.class) {
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    z5 = true;
                                                                                                    i15 = i12;
                                                                                                }
                                                                                            }
                                                                                        } catch (IndexOutOfBoundsException unused3) {
                                                                                            if (i12 != length) {
                                                                                                C23090uW.A02(i14, i12);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } catch (NumberFormatException unused4) {
                                                                            i13 = -1;
                                                                        }
                                                                        sbA0k = AnonymousClass001.A0k();
                                                                        sbA0k.append("Invalid native deps file, libsCount=");
                                                                        sbA0k.append(i13);
                                                                        Log.w("SoLoader[NativeDeps]", sbA0k.toString());
                                                                        str4 = "FbSoLoader";
                                                                        strA1D = "Failed to use precomputed native lib dependencies file";
                                                                        Log.w(str4, strA1D);
                                                                        if (c15gArr != null) {
                                                                            for (C15G c15g : c15gArr) {
                                                                                if (c15g != null) {
                                                                                    C15240ew.A02(c15g, c15g.toString());
                                                                                }
                                                                            }
                                                                        }
                                                                        if (z4) {
                                                                            if (!BuildConfig.NATIVE_LIB_COMPRESSION_TYPE.isEmpty()) {
                                                                                EnumC15200es enumC15200es = (EnumC15200es) EnumC15200es.A00.get(BuildConfig.NATIVE_LIB_COMPRESSION_TYPE);
                                                                                if (enumC15200es != null) {
                                                                                    try {
                                                                                        abstractApplicationC14060cw.getAssets().open(AbstractC10760Rg.A0x("lib", File.separator, "libs", enumC15200es.mExtension)).close();
                                                                                        c0zv2.markerStart(34606016);
                                                                                        try {
                                                                                            C15160eo c15160eo = new C15160eo(abstractApplicationC14060cw, c0zv2, enumC15200es);
                                                                                            int iOrdinal = enumC15200es.ordinal();
                                                                                            if (iOrdinal != 2 && iOrdinal != 3) {
                                                                                                if (iOrdinal != 0) {
                                                                                                    if (iOrdinal != 1) {
                                                                                                        throw AnonymousClass001.A0T("Unknown SuperpackCompressionType during FbSoLoader.init()");
                                                                                                    }
                                                                                                    i6 = 34603020;
                                                                                                } else {
                                                                                                    i6 = 34603019;
                                                                                                }
                                                                                                try {
                                                                                                    c0zv2.markerStart(i6);
                                                                                                    try {
                                                                                                        C15240ew.A02(c15160eo, "lib-compressed");
                                                                                                        c0zv2.markerEnd(i6, (short) 2);
                                                                                                    } catch (Throwable th5) {
                                                                                                        c0zv2.markerEnd(i6, (short) 2);
                                                                                                        throw th5;
                                                                                                    }
                                                                                                } catch (Throwable th6) {
                                                                                                    throw th6;
                                                                                                }
                                                                                            } else {
                                                                                                C15240ew.A02(c15160eo, "lib-compressed");
                                                                                            }
                                                                                            c0zv2.markerEnd(34606016, (short) 2);
                                                                                        } catch (Throwable th7) {
                                                                                            c0zv2.markerEnd(34606016, (short) 2);
                                                                                            throw th7;
                                                                                        }
                                                                                    } catch (IOException e8) {
                                                                                        Log.e(str4, AbstractC10760Rg.A0x("FbSoLoader unable to determine primary compression type ", enumC15200es.mExtension, " due to ", e8.getMessage()));
                                                                                    }
                                                                                } else {
                                                                                    throw AbstractC10760Rg.A06("Invalid libs compression type: ", BuildConfig.NATIVE_LIB_COMPRESSION_TYPE);
                                                                                }
                                                                            } else {
                                                                                Log.w(str4, "Native libs file not compressed with Superpack. Skipping initializing compressed asset sosource directories.");
                                                                            }
                                                                            try {
                                                                                AbstractC19130nY.A03(AbstractC14970eT.A01(abstractApplicationC14060cw, 114712842));
                                                                            } catch (IOException e9) {
                                                                                Log.w(str4, "Could not remove superpacked libs", e9);
                                                                            }
                                                                            try {
                                                                                C15240ew.A02(new C15300f2(abstractApplicationC14060cw), "lib-assets");
                                                                            } catch (IOException e10) {
                                                                                Log.w(str4, "prepend SoSource lib-assets failed", e10);
                                                                            }
                                                                        } else {
                                                                            Log.w(str4, "Disabling apk asset so source");
                                                                        }
                                                                        C15280f0.A00 = abstractApplicationC14060cw;
                                                                        Log.w(str4, "Initialized FBSoLoader");
                                                                    }
                                                                    sbA0k.append(str5);
                                                                    sbA0k.append(i13);
                                                                    sbA0k.append(")");
                                                                    Log.w("SoLoader[NativeDeps]", sbA0k.toString());
                                                                    str4 = "FbSoLoader";
                                                                    strA1D = "Failed to use precomputed native lib dependencies file";
                                                                    Log.w(str4, strA1D);
                                                                    if (c15gArr != null) {
                                                                    }
                                                                    if (z4) {
                                                                    }
                                                                    C15280f0.A00 = abstractApplicationC14060cw;
                                                                    Log.w(str4, "Initialized FBSoLoader");
                                                                }
                                                            }
                                                        } catch (Throwable th8) {
                                                            if (inputStreamOpen == null) {
                                                                throw th8;
                                                            }
                                                            try {
                                                                inputStreamOpen.close();
                                                                throw th8;
                                                            } catch (Throwable th9) {
                                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th8, th9);
                                                                throw th8;
                                                            }
                                                        }
                                                    } catch (IOException e11) {
                                                        Log.e("FbSoLoader", "IOException during init", e11);
                                                        throw AnonymousClass001.A0U(e11);
                                                    }
                                                } catch (RuntimeException e12) {
                                                    Log.e("FbSoLoader", "RuntimeException during init", e12);
                                                    throw e12;
                                                }
                                            } finally {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites2);
                                                C15280f0.A01 = true;
                                            }
                                        }
                                    }
                                    try {
                                        Set set22 = AbstractC19210ng.A00;
                                        List<String> list22 = AbstractC19180nd.A00;
                                        setA0y = AbstractC12100Xa.A0y(list22, C19190ne.A00(abstractApplicationC14060cw));
                                        if (setA0y.size() != 1 && (str6 = (String) AbstractC12100Xa.A0N(setA0y)) != null) {
                                            C15G c15gA00 = AbstractC19210ng.A00(abstractApplicationC14060cw, str6);
                                            if (c15gA00 != null) {
                                                AbstractC19210ng.A00.add(str6);
                                                C15240ew.A02(c15gA00, "libs-ab-override");
                                            }
                                        } else {
                                            for (String str9 : list22) {
                                                if (AbstractC19210ng.A00(abstractApplicationC14060cw, str9) != null) {
                                                    AbstractC19210ng.A00.add(str9);
                                                }
                                            }
                                        }
                                    } catch (Exception e13) {
                                        AbstractC19000nL.A04("SharedLibrariesLoader", "Failed to initialize libs AB override", e13);
                                    }
                                } catch (C20140pK e14) {
                                    e = e14;
                                } catch (RuntimeException e15) {
                                    Throwable cause2 = e15;
                                    while (true) {
                                        int iA00 = AbstractC16920jL.A00(cause2);
                                        cause2 = cause2.getCause();
                                        if (iA00 == -1) {
                                            if (cause2 != null) {
                                            }
                                        } else {
                                            String strA01 = AbstractC16920jL.A01(iA00);
                                            if ("ENOSPC".equals(strA01)) {
                                                String strA042 = C17890lF.A00().A04();
                                                if (strA042 == null || !strA042.equals("bsod")) {
                                                    BSODActivity.A00(messengerSharedLibrariesErrorDelegate.A00, R.string._name_removed__res_0x7f140076, R.string._name_removed__res_0x7f140073, R.string._name_removed__res_0x7f140072, R.string._name_removed__res_0x7f14000e);
                                                    runtimeException = new RuntimeException("Not enough disk space", e15);
                                                }
                                            } else if ("ENOENT".equals(strA01)) {
                                                String strA043 = C17890lF.A00().A04();
                                                if (strA043 == null || !strA043.equals("bsod")) {
                                                    BSODActivity.A00(messengerSharedLibrariesErrorDelegate.A00, R.string._name_removed__res_0x7f140076, R.string._name_removed__res_0x7f140075, R.string._name_removed__res_0x7f140074, R.string._name_removed__res_0x7f14000e);
                                                    runtimeException = new RuntimeException("Files not found", e15);
                                                }
                                            } else if ("EROFS".equals(strA01)) {
                                                throw new RuntimeException("readOnlyFileSystem", e15);
                                            }
                                        }
                                    }
                                    throw e15;
                                }
                                e = null;
                                ReentrantReadWriteLock reentrantReadWriteLock22 = C20050pB.A0A;
                                reentrantReadWriteLock22.readLock().lock();
                                try {
                                    try {
                                        if (C20050pB.A0E != null) {
                                            String[] strArrA03 = AbstractC19500oA.A03();
                                            for (C15G c15g2 : C20050pB.A0E) {
                                                for (String str10 : c15g2.A03()) {
                                                    int i16 = 0;
                                                    boolean zEquals = false;
                                                    while (true) {
                                                        if (i16 < strArrA03.length) {
                                                            if (!zEquals) {
                                                                zEquals = str10.equals(strArrA03[i16]);
                                                                i16++;
                                                            }
                                                        } else if (!zEquals) {
                                                            Log.e("SoLoader", AbstractC10760Rg.A0Z("abi not supported: ", str10));
                                                        }
                                                    }
                                                }
                                            }
                                            reentrantReadWriteLock22.readLock().unlock();
                                            c14460ddA002 = AbstractC16220gg.A00().A00("configureDistractBlocking");
                                            c16390h0A01 = C16320gt.A01(abstractApplicationC14060cw);
                                            if (!c16390h0A01.A6X) {
                                                String str11 = Build.BRAND;
                                                if (str11 != null) {
                                                    String lowerCase = str11.toLowerCase(Locale.ROOT);
                                                    C24750yX.A0C(lowerCase);
                                                    int length3 = lowerCase.length() - 1;
                                                    int i17 = 0;
                                                    boolean z6 = false;
                                                    while (i17 <= length3) {
                                                        int i18 = length3;
                                                        if (!z6) {
                                                            i18 = i17;
                                                        }
                                                        boolean z7 = C24750yX.A00(lowerCase.charAt(i18), 32) <= 0;
                                                        if (z6) {
                                                            if (z7) {
                                                                length3--;
                                                            } else {
                                                                string = lowerCase.subSequence(i17, length3 + 1).toString();
                                                                if ((!AbstractC18140lj.A0d(string, "infinix", false) || AbstractC18140lj.A0d(string, "tecno", false)) && (i5 = Build.VERSION.SDK_INT) >= 29 && i5 <= 33) {
                                                                    str2 = "*disabled*";
                                                                    str3 = null;
                                                                    DistractConfig$NativeImpl.configureDistractBlockingNative(str2, str3);
                                                                }
                                                            }
                                                        } else if (z7) {
                                                            i17++;
                                                        } else {
                                                            z6 = true;
                                                        }
                                                    }
                                                    string = lowerCase.subSequence(i17, length3 + 1).toString();
                                                    if (!AbstractC18140lj.A0d(string, "infinix", false)) {
                                                        str2 = "*disabled*";
                                                        str3 = null;
                                                        DistractConfig$NativeImpl.configureDistractBlockingNative(str2, str3);
                                                    } else {
                                                        str2 = "*disabled*";
                                                        str3 = null;
                                                        DistractConfig$NativeImpl.configureDistractBlockingNative(str2, str3);
                                                    }
                                                }
                                                str2 = c16390h0A01.A2T;
                                                if (str2 != null) {
                                                    str3 = c16390h0A01.A2U;
                                                    if (str3 != null) {
                                                        if (str2.length() != 0 || str3.length() != 0) {
                                                            DistractConfig$NativeImpl.configureDistractBlockingNative(str2, str3);
                                                        }
                                                    } else {
                                                        C16390h0.A00(str3);
                                                    }
                                                } else {
                                                    C16390h0.A00(str2);
                                                }
                                                throw C0RU.createAndThrow();
                                            }
                                            str2 = "*disabled*";
                                            str3 = null;
                                            DistractConfig$NativeImpl.configureDistractBlockingNative(str2, str3);
                                            c14460ddA002.close();
                                            return;
                                        }
                                        c16390h0A01 = C16320gt.A01(abstractApplicationC14060cw);
                                        if (!c16390h0A01.A6X) {
                                        }
                                        c14460ddA002.close();
                                        return;
                                    } catch (Throwable th10) {
                                        try {
                                            throw th10;
                                        } finally {
                                        }
                                    }
                                    strA04 = C17890lF.A00().A04();
                                    if (strA04 != null || !strA04.equals("bsod")) {
                                        BSODActivity.A00(messengerSharedLibrariesErrorDelegate.A00, R.string._name_removed__res_0x7f140076, R.string._name_removed__res_0x7f140078, R.string._name_removed__res_0x7f140077, R.string._name_removed__res_0x7f14000e);
                                        runtimeException = new RuntimeException("Architecture mismatch", e);
                                        Thread threadCurrentThread22 = Thread.currentThread();
                                        synchronized (C17000jT.class) {
                                            C17000jT c17000jTA01 = C17000jT.A01();
                                            if (c17000jTA01 != null) {
                                                defaultUncaughtExceptionHandler = c17000jTA01.A00;
                                            } else {
                                                defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                                            }
                                            if (defaultUncaughtExceptionHandler != null) {
                                                defaultUncaughtExceptionHandler.uncaughtException(threadCurrentThread22, runtimeException);
                                            }
                                            C17000jT.A02();
                                            throw C0RU.createAndThrow();
                                        }
                                    }
                                    c14460ddA002 = AbstractC16220gg.A00().A00("configureDistractBlocking");
                                } finally {
                                    AnonymousClass001.A1M(reentrantReadWriteLock22);
                                }
                                break;
                            case 190:
                                Context baseContext = this.A00.getBaseContext();
                                C24750yX.A0C(baseContext);
                                TerminateHandlerManager terminateHandlerManager = TerminateHandlerManager.INSTANCE;
                                if (!baseContext.getSharedPreferences("terminate_handler_flags_store", 0).getBoolean("android_enable_terminate_handler", true)) {
                                    return;
                                }
                                TerminateHandlerManager.nativeInstallTerminateHandler();
                                return;
                            case 192:
                                Application application6 = this.A00;
                                C02K.A02.countDown();
                                Class<?> cls2 = Class.forName("com.facebook.inject.FbInjector");
                                cls2.getDeclaredMethod("setApplication", Application.class).invoke(null, application6);
                                C02K.A00.open();
                                cls2.getDeclaredMethod("get", Context.class).invoke(null, application6);
                                return;
                            case 199:
                                Application application7 = this.A00;
                                if (ReflectionClassLoader.isInstalled() || C0w6.A03(application7.getBaseContext(), Experiments.SYNCHRONIZED_DEX_CONFIG)) {
                                    ClassLoaderConfigurationHelper.setIsSynchronized(true);
                                }
                                if (!MultiDexClassLoaderLight.isInstalled() && !ReflectionClassLoader.isInstalled()) {
                                    C0zv c0zv2 = AbstractC25100zr.A00;
                                    synchronized (AbstractC16410iE.A00) {
                                        DexLibLoader.loadAll(application7.getBaseContext(), 4, c0zv2);
                                    }
                                } else {
                                    AbstractC16560id.A03("DexTricksAppInit", "Skipping dex loading.", new Object[0]);
                                    AbstractC16560id.A03("DexTricksAppInit", "MultiDexClassLoaderLight: %s", Boolean.valueOf(MultiDexClassLoaderLight.isInstalled()));
                                    AbstractC16560id.A03("DexTricksAppInit", "ReflectionClassLoader: %s", Boolean.valueOf(ReflectionClassLoader.isInstalled()));
                                    int i19 = DalvikInternals.ART_HACK_DEX_PC_LINENUM;
                                    DexErrorRecoveryInfo.setMainDexStoreLoadInformation(new DexErrorRecoveryInfo());
                                }
                                if (!C16320gt.A01(application7).AAC) {
                                    return;
                                }
                                try {
                                    C15I.A00();
                                    return;
                                } catch (Exception e16) {
                                    AbstractC16560id.A03("DexTricksAppInit", "could not initialize ApplicationInfoProvider", e16);
                                    return;
                                }
                            case 200:
                                C20050pB.loadLibrary("shepherd_libcoldstart");
                                return;
                            case 201:
                                Context applicationContext = this.A00.getApplicationContext();
                                if (applicationContext != null) {
                                    C16390h0 c16390h0A013 = C16320gt.A01(applicationContext);
                                    if (c16390h0A013.A9U) {
                                        Verifier.disableRuntimeVerification(true);
                                    }
                                    if (c16390h0A013.A9P) {
                                        int i20 = DalvikInternals.ART_HACK_DEX_PC_LINENUM;
                                    }
                                }
                                C20050pB.loadLibrary("shepherd_libdexload");
                                return;
                            case 202:
                                Application application8 = this.A00;
                                C0XU c0xu = AnonymousClass023.A01;
                                Context baseContext2 = application8.getBaseContext();
                                C24750yX.A0C(baseContext2);
                                c0xu.A00(baseContext2, null);
                                return;
                            case 208:
                                Application application9 = this.A00;
                                if (!C17890lF.A00().A05()) {
                                    return;
                                }
                                if (!C16320gt.A01(application9).A6l) {
                                    AnonymousClass005.A02(application9);
                                }
                                AbstractC16190gd.A02 = true;
                                return;
                            case 305:
                                Application application10 = this.A00;
                                Set set3 = AbstractC24340xb.A00;
                                if (!C16320gt.A01(application10).A4Z) {
                                    return;
                                }
                                C056302e.A08 = true;
                                C056102c c056102c = new C056102c(application10);
                                c056102c.A03 = true;
                                C056302e c056302eA00 = c056102c.A00();
                                Set<String> stringSet = c056302eA00.A00("lsp_preload").getStringSet("prefs", C18170lm.A00);
                                C24750yX.A0F(stringSet);
                                for (String str12 : stringSet) {
                                    C24750yX.A0F(str12);
                                    c056302eA00.A00(str12);
                                    AbstractC24340xb.A00.add(str12);
                                }
                                if (C18960nH.A01.BYv(4)) {
                                    AbstractC12100Xa.A0b(", ", "", "", stringSet, null, -1);
                                }
                                C056302e.A07 = C0HV.A00;
                                return;
                            case 323:
                                A00(this);
                                return;
                            case 327:
                                Application application11 = this.A00;
                                CountDownLatch countDownLatch2 = C02K.A02;
                                Method declaredMethod = Class.forName("com.facebook.common.appinit.invoker.OnApplicationInitInvoker").getDeclaredMethod("schedule", Application.class, C16130gX.class, ConditionVariable.class);
                                C02K.A02.await();
                                declaredMethod.invoke(null, application11, C16130gX.A0M, C02K.A01);
                                return;
                            case 337:
                                AbstractC12620aQ.A00 = true;
                                FbGlog.ensureSubscribedToBLogLevelChanges();
                                return;
                            default:
                                A01(this, i4);
                                return;
                        }
                        throw C0RU.createAndThrow();
                    }
                };
                int iA00 = 1 << AbstractC16160ga.A00();
                int iA002 = AbstractC16140gY.A00(this);
                switch (iA002) {
                    case 0:
                        if ((iA00 & 63) != 0) {
                            AbstractApplicationC14060cw.A03(interfaceC16080gS, c16130gX);
                        }
                        i = iA00 & 61;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A02(interfaceC16080gS, c16130gX);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A08(interfaceC16080gS, c16130gX, new int[]{185, 323});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A06(interfaceC16080gS, c16130gX, new int[]{201});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0H(interfaceC16080gS, c16130gX, new int[]{337});
                        }
                        int i4 = iA00 & 41;
                        if (i4 != 0) {
                            AbstractApplicationC14060cw.A0A(interfaceC16080gS, c16130gX, new int[]{185});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0L(interfaceC16080gS, c16130gX, new int[]{337}, true);
                        }
                        if (i4 != 0) {
                            AbstractApplicationC14060cw.A05(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i4 != 0) {
                            AbstractApplicationC14060cw.A0F(interfaceC16080gS, c16130gX, new int[]{199});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0C(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i4 != 0) {
                            AbstractApplicationC14060cw.A0B(interfaceC16080gS, c16130gX, new int[]{168, 193, 208});
                            AbstractApplicationC14060cw.A0E(interfaceC16080gS, c16130gX, new int[]{142, 202});
                        }
                        if ((iA00 & 2) != 0) {
                            AbstractApplicationC14060cw.A04(interfaceC16080gS, c16130gX);
                        }
                        if ((iA00 & 4) != 0) {
                            AbstractApplicationC14060cw.A0G(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i4 != 0) {
                            AbstractApplicationC14060cw.A07(interfaceC16080gS, c16130gX, new int[]{202});
                            AbstractApplicationC14060cw.A0D(interfaceC16080gS, c16130gX, new int[]{202});
                            c16130gX.A01(interfaceC16080gS, "AddMainDexStoreInfoToReliabilityLogging", new int[]{199}, null, 0, false);
                            AbstractApplicationC14060cw.A0O(interfaceC16080gS, c16130gX, new int[]{199}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0M(interfaceC16080gS, c16130gX, new int[]{185}, false);
                            AbstractApplicationC14060cw.A0J(interfaceC16080gS, c16130gX, new int[]{337}, false);
                        }
                        int i5 = iA00 & 28;
                        if (i5 != 0) {
                            AbstractApplicationC14060cw.A0K(interfaceC16080gS, c16130gX, new int[]{157}, false);
                        }
                        if ((iA00 & 33) != 0) {
                            AbstractApplicationC14060cw.A0N(interfaceC16080gS, c16130gX, new int[]{201}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A09(interfaceC16080gS, c16130gX, new int[]{168, 208});
                        }
                        i2 = 200;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0I(interfaceC16080gS, c16130gX, new int[]{200}, false);
                        }
                        if (i5 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitProfiloForSecondaryProcess", new int[]{i2}, null, 179, false);
                            c16130gX.A01(interfaceC16080gS, "InitSecondaryProcessBatteryMetrics", null, null, 183, false);
                        }
                        if (i != 0) {
                            iArr = new int[]{i2};
                            i3 = 190;
                            str = "InitTerminateHandler";
                            c16130gX.A01(interfaceC16080gS, str, iArr, null, i3, false);
                        }
                        if ((iA00 & 1) != 0) {
                            c16130gX.A01(interfaceC16080gS, "PreloadStartupLightSharedPreferenceUsages", null, null, 305, false);
                        }
                        C18960nH.A0O("OnProcessInitInvoker", "Ignored missing AppInit dependency: %d:%s", 132, "FixArtDebugging");
                        c14460ddA00.close();
                        if (this.A05 == null) {
                            this.A03.block();
                            if (this.A05 == null) {
                                throw AnonymousClass001.A0O();
                            }
                        }
                        if (!C17890lF.A00().A05()) {
                            A0P();
                            break;
                        }
                        break;
                    case 1:
                        if ((iA00 & 63) != 0) {
                            AbstractApplicationC14060cw.A03(interfaceC16080gS, c16130gX);
                        }
                        i = iA00 & 61;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A02(interfaceC16080gS, c16130gX);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A08(interfaceC16080gS, c16130gX, new int[]{185, 323});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A06(interfaceC16080gS, c16130gX, new int[]{201});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0H(interfaceC16080gS, c16130gX, new int[]{337});
                        }
                        int i6 = iA00 & 41;
                        if (i6 != 0) {
                            AbstractApplicationC14060cw.A0A(interfaceC16080gS, c16130gX, new int[]{185});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0L(interfaceC16080gS, c16130gX, new int[]{337}, true);
                        }
                        if (i6 != 0) {
                            AbstractApplicationC14060cw.A05(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i6 != 0) {
                            AbstractApplicationC14060cw.A0F(interfaceC16080gS, c16130gX, new int[]{199});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0C(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i6 != 0) {
                            AbstractApplicationC14060cw.A0B(interfaceC16080gS, c16130gX, new int[]{168, 193, 208});
                            AbstractApplicationC14060cw.A0E(interfaceC16080gS, c16130gX, new int[]{142, 202});
                        }
                        if ((iA00 & 2) != 0) {
                            AbstractApplicationC14060cw.A04(interfaceC16080gS, c16130gX);
                        }
                        if ((iA00 & 4) != 0) {
                            AbstractApplicationC14060cw.A0G(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i6 != 0) {
                            AbstractApplicationC14060cw.A07(interfaceC16080gS, c16130gX, new int[]{202});
                            AbstractApplicationC14060cw.A0D(interfaceC16080gS, c16130gX, new int[]{202});
                            c16130gX.A01(interfaceC16080gS, "AddMainDexStoreInfoToReliabilityLogging", new int[]{199}, null, 0, false);
                            AbstractApplicationC14060cw.A0O(interfaceC16080gS, c16130gX, new int[]{199}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0M(interfaceC16080gS, c16130gX, new int[]{185}, false);
                            AbstractApplicationC14060cw.A0J(interfaceC16080gS, c16130gX, new int[]{337}, false);
                        }
                        int i7 = iA00 & 28;
                        if (i7 != 0) {
                            AbstractApplicationC14060cw.A0K(interfaceC16080gS, c16130gX, new int[]{157}, false);
                        }
                        if ((iA00 & 33) != 0) {
                            AbstractApplicationC14060cw.A0N(interfaceC16080gS, c16130gX, new int[]{201}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A09(interfaceC16080gS, c16130gX, new int[]{168, 208});
                        }
                        i2 = 200;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0I(interfaceC16080gS, c16130gX, new int[]{200}, false);
                        }
                        if (i7 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitProfiloForSecondaryProcess", new int[]{i2}, null, 179, false);
                            c16130gX.A01(interfaceC16080gS, "InitSecondaryProcessBatteryMetrics", null, null, 183, false);
                        }
                        if (i != 0) {
                        }
                        if ((iA00 & 1) != 0) {
                        }
                        C18960nH.A0O("OnProcessInitInvoker", "Ignored missing AppInit dependency: %d:%s", 132, "FixArtDebugging");
                        c14460ddA00.close();
                        if (this.A05 == null) {
                        }
                        if (!C17890lF.A00().A05()) {
                        }
                        break;
                    case 2:
                        if ((iA00 & 63) != 0) {
                            AbstractApplicationC14060cw.A03(interfaceC16080gS, c16130gX);
                        }
                        i = iA00 & 61;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A02(interfaceC16080gS, c16130gX);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A08(interfaceC16080gS, c16130gX, new int[]{185, 323});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A06(interfaceC16080gS, c16130gX, new int[]{201});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0H(interfaceC16080gS, c16130gX, new int[]{337});
                        }
                        int i8 = iA00 & 41;
                        if (i8 != 0) {
                            AbstractApplicationC14060cw.A0A(interfaceC16080gS, c16130gX, new int[]{185});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0L(interfaceC16080gS, c16130gX, new int[]{337}, true);
                        }
                        if (i8 != 0) {
                            AbstractApplicationC14060cw.A05(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i8 != 0) {
                            AbstractApplicationC14060cw.A0F(interfaceC16080gS, c16130gX, new int[]{199});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0C(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i8 != 0) {
                            AbstractApplicationC14060cw.A0B(interfaceC16080gS, c16130gX, new int[]{168, 193, 208});
                            AbstractApplicationC14060cw.A0E(interfaceC16080gS, c16130gX, new int[]{142, 202});
                        }
                        if ((iA00 & 2) != 0) {
                            AbstractApplicationC14060cw.A04(interfaceC16080gS, c16130gX);
                        }
                        if ((iA00 & 4) != 0) {
                            AbstractApplicationC14060cw.A0G(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i8 != 0) {
                            AbstractApplicationC14060cw.A07(interfaceC16080gS, c16130gX, new int[]{202});
                            AbstractApplicationC14060cw.A0D(interfaceC16080gS, c16130gX, new int[]{202});
                            c16130gX.A01(interfaceC16080gS, "AddMainDexStoreInfoToReliabilityLogging", new int[]{199}, null, 0, false);
                            AbstractApplicationC14060cw.A0O(interfaceC16080gS, c16130gX, new int[]{199}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0M(interfaceC16080gS, c16130gX, new int[]{185}, false);
                            AbstractApplicationC14060cw.A0J(interfaceC16080gS, c16130gX, new int[]{337}, false);
                        }
                        int i9 = iA00 & 28;
                        if (i9 != 0) {
                            AbstractApplicationC14060cw.A0K(interfaceC16080gS, c16130gX, new int[]{157}, false);
                        }
                        if ((iA00 & 33) != 0) {
                            AbstractApplicationC14060cw.A0N(interfaceC16080gS, c16130gX, new int[]{201}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A09(interfaceC16080gS, c16130gX, new int[]{168, 208});
                        }
                        i2 = 200;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0I(interfaceC16080gS, c16130gX, new int[]{200}, false);
                        }
                        if (i9 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitProfiloForSecondaryProcess", new int[]{i2}, null, 179, false);
                            c16130gX.A01(interfaceC16080gS, "InitSecondaryProcessBatteryMetrics", null, null, 183, false);
                        }
                        if (i != 0) {
                        }
                        if ((iA00 & 1) != 0) {
                        }
                        C18960nH.A0O("OnProcessInitInvoker", "Ignored missing AppInit dependency: %d:%s", 132, "FixArtDebugging");
                        c14460ddA00.close();
                        if (this.A05 == null) {
                        }
                        if (!C17890lF.A00().A05()) {
                        }
                        break;
                    case 3:
                        if ((iA00 & 63) != 0) {
                            AbstractApplicationC14060cw.A03(interfaceC16080gS, c16130gX);
                        }
                        i = iA00 & 61;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A02(interfaceC16080gS, c16130gX);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A08(interfaceC16080gS, c16130gX, new int[]{185, 323});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A06(interfaceC16080gS, c16130gX, new int[]{201});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0H(interfaceC16080gS, c16130gX, new int[]{337});
                        }
                        int i10 = iA00 & 41;
                        if (i10 != 0) {
                            AbstractApplicationC14060cw.A0A(interfaceC16080gS, c16130gX, new int[]{185});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0L(interfaceC16080gS, c16130gX, new int[]{337}, true);
                        }
                        if (i10 != 0) {
                            AbstractApplicationC14060cw.A05(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i10 != 0) {
                            AbstractApplicationC14060cw.A0F(interfaceC16080gS, c16130gX, new int[]{199});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0C(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i10 != 0) {
                            AbstractApplicationC14060cw.A0B(interfaceC16080gS, c16130gX, new int[]{168, 193, 208});
                            AbstractApplicationC14060cw.A0E(interfaceC16080gS, c16130gX, new int[]{142, 202});
                        }
                        if ((iA00 & 2) != 0) {
                            AbstractApplicationC14060cw.A04(interfaceC16080gS, c16130gX);
                        }
                        if ((iA00 & 4) != 0) {
                            AbstractApplicationC14060cw.A0G(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i10 != 0) {
                            AbstractApplicationC14060cw.A07(interfaceC16080gS, c16130gX, new int[]{202});
                            AbstractApplicationC14060cw.A0D(interfaceC16080gS, c16130gX, new int[]{202});
                            c16130gX.A01(interfaceC16080gS, "AddMainDexStoreInfoToReliabilityLogging", new int[]{199}, null, 0, false);
                            AbstractApplicationC14060cw.A0O(interfaceC16080gS, c16130gX, new int[]{199}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0M(interfaceC16080gS, c16130gX, new int[]{185}, false);
                            AbstractApplicationC14060cw.A0J(interfaceC16080gS, c16130gX, new int[]{337}, false);
                        }
                        int i11 = iA00 & 28;
                        if (i11 != 0) {
                            AbstractApplicationC14060cw.A0K(interfaceC16080gS, c16130gX, new int[]{157}, false);
                        }
                        if ((iA00 & 33) != 0) {
                            AbstractApplicationC14060cw.A0N(interfaceC16080gS, c16130gX, new int[]{201}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A09(interfaceC16080gS, c16130gX, new int[]{168, 208});
                        }
                        i2 = 200;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0I(interfaceC16080gS, c16130gX, new int[]{200}, false);
                        }
                        if (i11 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitProfiloForSecondaryProcess", new int[]{i2}, null, 179, false);
                            c16130gX.A01(interfaceC16080gS, "InitSecondaryProcessBatteryMetrics", null, null, 183, false);
                        }
                        if (i != 0) {
                        }
                        if ((iA00 & 1) != 0) {
                        }
                        C18960nH.A0O("OnProcessInitInvoker", "Ignored missing AppInit dependency: %d:%s", 132, "FixArtDebugging");
                        c14460ddA00.close();
                        if (this.A05 == null) {
                        }
                        if (!C17890lF.A00().A05()) {
                        }
                        break;
                    case 4:
                        if ((iA00 & 63) != 0) {
                            AbstractApplicationC14060cw.A03(interfaceC16080gS, c16130gX);
                        }
                        i = iA00 & 61;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A02(interfaceC16080gS, c16130gX);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A08(interfaceC16080gS, c16130gX, new int[]{185, 323});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A06(interfaceC16080gS, c16130gX, new int[]{201});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0H(interfaceC16080gS, c16130gX, new int[]{337});
                        }
                        int i12 = iA00 & 41;
                        if (i12 != 0) {
                            AbstractApplicationC14060cw.A0A(interfaceC16080gS, c16130gX, new int[]{185});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0L(interfaceC16080gS, c16130gX, new int[]{337}, true);
                        }
                        if (i12 != 0) {
                            AbstractApplicationC14060cw.A05(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i12 != 0) {
                            AbstractApplicationC14060cw.A0F(interfaceC16080gS, c16130gX, new int[]{199});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0C(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i12 != 0) {
                            AbstractApplicationC14060cw.A0B(interfaceC16080gS, c16130gX, new int[]{168, 193, 208});
                            AbstractApplicationC14060cw.A0E(interfaceC16080gS, c16130gX, new int[]{142, 202});
                        }
                        if ((iA00 & 2) != 0) {
                            AbstractApplicationC14060cw.A04(interfaceC16080gS, c16130gX);
                        }
                        if ((iA00 & 4) != 0) {
                            AbstractApplicationC14060cw.A0G(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i12 != 0) {
                            AbstractApplicationC14060cw.A07(interfaceC16080gS, c16130gX, new int[]{202});
                            AbstractApplicationC14060cw.A0D(interfaceC16080gS, c16130gX, new int[]{202});
                            c16130gX.A01(interfaceC16080gS, "AddMainDexStoreInfoToReliabilityLogging", new int[]{199}, null, 0, false);
                            AbstractApplicationC14060cw.A0O(interfaceC16080gS, c16130gX, new int[]{199}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0M(interfaceC16080gS, c16130gX, new int[]{185}, false);
                            AbstractApplicationC14060cw.A0J(interfaceC16080gS, c16130gX, new int[]{337}, false);
                        }
                        int i13 = iA00 & 28;
                        if (i13 != 0) {
                            AbstractApplicationC14060cw.A0K(interfaceC16080gS, c16130gX, new int[]{157}, false);
                        }
                        if ((iA00 & 33) != 0) {
                            AbstractApplicationC14060cw.A0N(interfaceC16080gS, c16130gX, new int[]{201}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A09(interfaceC16080gS, c16130gX, new int[]{168, 208});
                        }
                        i2 = 200;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0I(interfaceC16080gS, c16130gX, new int[]{200}, false);
                        }
                        if (i13 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitProfiloForSecondaryProcess", new int[]{i2}, null, 179, false);
                            c16130gX.A01(interfaceC16080gS, "InitSecondaryProcessBatteryMetrics", null, null, 183, false);
                        }
                        if (i != 0) {
                        }
                        if ((iA00 & 1) != 0) {
                        }
                        C18960nH.A0O("OnProcessInitInvoker", "Ignored missing AppInit dependency: %d:%s", 132, "FixArtDebugging");
                        c14460ddA00.close();
                        if (this.A05 == null) {
                        }
                        if (!C17890lF.A00().A05()) {
                        }
                        break;
                    case 5:
                        if ((iA00 & 63) != 0) {
                            AbstractApplicationC14060cw.A03(interfaceC16080gS, c16130gX);
                        }
                        i = iA00 & 61;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A02(interfaceC16080gS, c16130gX);
                            AbstractApplicationC14060cw.A08(interfaceC16080gS, c16130gX, new int[]{185, 323});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A06(interfaceC16080gS, c16130gX, new int[]{201});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0H(interfaceC16080gS, c16130gX, new int[]{337});
                        }
                        int i14 = iA00 & 41;
                        if (i14 != 0) {
                            AbstractApplicationC14060cw.A0A(interfaceC16080gS, c16130gX, new int[]{185});
                        }
                        if (i14 != 0) {
                            AbstractApplicationC14060cw.A05(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i14 != 0) {
                            c16130gX.A01(interfaceC16080gS, "IsolatedLongtailAppInit", new int[]{199}, null, 193, true);
                            AbstractApplicationC14060cw.A0B(interfaceC16080gS, c16130gX, new int[]{193});
                            AbstractApplicationC14060cw.A0C(interfaceC16080gS, c16130gX, new int[]{107});
                            AbstractApplicationC14060cw.A0E(interfaceC16080gS, c16130gX, new int[]{142, 202, 208});
                        }
                        if ((iA00 & 2) != 0) {
                            AbstractApplicationC14060cw.A04(interfaceC16080gS, c16130gX);
                        }
                        if ((iA00 & 4) != 0) {
                            AbstractApplicationC14060cw.A0G(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i14 != 0) {
                            AbstractApplicationC14060cw.A07(interfaceC16080gS, c16130gX, new int[]{202});
                            AbstractApplicationC14060cw.A0D(interfaceC16080gS, c16130gX, new int[]{202});
                            c16130gX.A01(interfaceC16080gS, "AddMainDexStoreInfoToReliabilityLogging", new int[]{199}, null, 0, false);
                            AbstractApplicationC14060cw.A0O(interfaceC16080gS, c16130gX, new int[]{199}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0M(interfaceC16080gS, c16130gX, new int[]{185}, false);
                            AbstractApplicationC14060cw.A0J(interfaceC16080gS, c16130gX, new int[]{337}, false);
                        }
                        int i15 = iA00 & 28;
                        if (i15 != 0) {
                            AbstractApplicationC14060cw.A0K(interfaceC16080gS, c16130gX, new int[]{157}, false);
                        }
                        if ((iA00 & 33) != 0) {
                            AbstractApplicationC14060cw.A0N(interfaceC16080gS, c16130gX, new int[]{201}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A09(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        i2 = 200;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0I(interfaceC16080gS, c16130gX, new int[]{200}, false);
                            AbstractApplicationC14060cw.A0L(interfaceC16080gS, c16130gX, new int[]{337}, false);
                        }
                        if (i15 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitProfiloForSecondaryProcess", new int[]{i2}, null, 179, false);
                            c16130gX.A01(interfaceC16080gS, "InitSecondaryProcessBatteryMetrics", null, null, 183, false);
                        }
                        if (i != 0) {
                        }
                        if ((iA00 & 1) != 0) {
                        }
                        C18960nH.A0O("OnProcessInitInvoker", "Ignored missing AppInit dependency: %d:%s", 132, "FixArtDebugging");
                        c14460ddA00.close();
                        if (this.A05 == null) {
                        }
                        if (!C17890lF.A00().A05()) {
                        }
                        break;
                    case 6:
                    case 11:
                    default:
                        throw AbstractC10760Rg.A03("Invalid configSet: ", iA002);
                    case 7:
                        if ((iA00 & 63) != 0) {
                            AbstractApplicationC14060cw.A03(interfaceC16080gS, c16130gX);
                        }
                        i = iA00 & 61;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A02(interfaceC16080gS, c16130gX);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A08(interfaceC16080gS, c16130gX, new int[]{185, 323});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A06(interfaceC16080gS, c16130gX, new int[]{201});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0H(interfaceC16080gS, c16130gX, new int[]{337});
                        }
                        int i16 = iA00 & 41;
                        if (i16 != 0) {
                            AbstractApplicationC14060cw.A0A(interfaceC16080gS, c16130gX, new int[]{185});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0L(interfaceC16080gS, c16130gX, new int[]{337}, true);
                        }
                        if (i16 != 0) {
                            AbstractApplicationC14060cw.A05(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i16 != 0) {
                            AbstractApplicationC14060cw.A0F(interfaceC16080gS, c16130gX, new int[]{199});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0C(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i16 != 0) {
                            AbstractApplicationC14060cw.A0B(interfaceC16080gS, c16130gX, new int[]{168, 193, 208});
                            AbstractApplicationC14060cw.A0E(interfaceC16080gS, c16130gX, new int[]{142, 202});
                        }
                        if ((iA00 & 2) != 0) {
                            AbstractApplicationC14060cw.A04(interfaceC16080gS, c16130gX);
                        }
                        if ((iA00 & 4) != 0) {
                            AbstractApplicationC14060cw.A0G(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i16 != 0) {
                            AbstractApplicationC14060cw.A07(interfaceC16080gS, c16130gX, new int[]{202});
                            AbstractApplicationC14060cw.A0D(interfaceC16080gS, c16130gX, new int[]{202});
                            c16130gX.A01(interfaceC16080gS, "AddMainDexStoreInfoToReliabilityLogging", new int[]{199}, null, 0, false);
                            AbstractApplicationC14060cw.A0O(interfaceC16080gS, c16130gX, new int[]{199}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0M(interfaceC16080gS, c16130gX, new int[]{185}, false);
                            AbstractApplicationC14060cw.A0J(interfaceC16080gS, c16130gX, new int[]{337}, false);
                        }
                        int i17 = iA00 & 28;
                        if (i17 != 0) {
                            AbstractApplicationC14060cw.A0K(interfaceC16080gS, c16130gX, new int[]{157}, false);
                        }
                        if ((iA00 & 33) != 0) {
                            AbstractApplicationC14060cw.A0N(interfaceC16080gS, c16130gX, new int[]{201}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A09(interfaceC16080gS, c16130gX, new int[]{168, 208});
                        }
                        i2 = 200;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0I(interfaceC16080gS, c16130gX, new int[]{200}, false);
                        }
                        if (i17 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitProfiloForSecondaryProcess", new int[]{i2}, null, 179, false);
                            c16130gX.A01(interfaceC16080gS, "InitSecondaryProcessBatteryMetrics", null, null, 183, false);
                        }
                        if (i != 0) {
                        }
                        if ((iA00 & 1) != 0) {
                        }
                        C18960nH.A0O("OnProcessInitInvoker", "Ignored missing AppInit dependency: %d:%s", 132, "FixArtDebugging");
                        c14460ddA00.close();
                        if (this.A05 == null) {
                        }
                        if (!C17890lF.A00().A05()) {
                        }
                        break;
                    case 8:
                        if ((iA00 & 63) != 0) {
                            AbstractApplicationC14060cw.A03(interfaceC16080gS, c16130gX);
                        }
                        int i18 = iA00 & 61;
                        if (i18 != 0) {
                            AbstractApplicationC14060cw.A02(interfaceC16080gS, c16130gX);
                        }
                        if (i18 != 0) {
                            AbstractApplicationC14060cw.A08(interfaceC16080gS, c16130gX, new int[]{185, 323});
                        }
                        if (i18 != 0) {
                            AbstractApplicationC14060cw.A06(interfaceC16080gS, c16130gX, new int[]{201});
                        }
                        if (i18 != 0) {
                            AbstractApplicationC14060cw.A0H(interfaceC16080gS, c16130gX, new int[]{337});
                        }
                        int i19 = iA00 & 41;
                        if (i19 != 0) {
                            AbstractApplicationC14060cw.A0A(interfaceC16080gS, c16130gX, new int[]{185});
                        }
                        if (i18 != 0) {
                            AbstractApplicationC14060cw.A0L(interfaceC16080gS, c16130gX, new int[]{337}, true);
                        }
                        if (i19 != 0) {
                            AbstractApplicationC14060cw.A05(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i19 != 0) {
                            AbstractApplicationC14060cw.A0F(interfaceC16080gS, c16130gX, new int[]{199});
                        }
                        if (i18 != 0) {
                            AbstractApplicationC14060cw.A0C(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i19 != 0) {
                            AbstractApplicationC14060cw.A0B(interfaceC16080gS, c16130gX, new int[]{168, 193, 208});
                            AbstractApplicationC14060cw.A0E(interfaceC16080gS, c16130gX, new int[]{142, 202});
                        }
                        if ((iA00 & 2) != 0) {
                            AbstractApplicationC14060cw.A04(interfaceC16080gS, c16130gX);
                        }
                        if ((iA00 & 4) != 0) {
                            AbstractApplicationC14060cw.A0G(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i19 != 0) {
                            AbstractApplicationC14060cw.A07(interfaceC16080gS, c16130gX, new int[]{202});
                            AbstractApplicationC14060cw.A0D(interfaceC16080gS, c16130gX, new int[]{202});
                            c16130gX.A01(interfaceC16080gS, "AddMainDexStoreInfoToReliabilityLogging", new int[]{199}, null, 0, false);
                            AbstractApplicationC14060cw.A0O(interfaceC16080gS, c16130gX, new int[]{199}, false);
                        }
                        if (i18 != 0) {
                            AbstractApplicationC14060cw.A0M(interfaceC16080gS, c16130gX, new int[]{185}, false);
                            AbstractApplicationC14060cw.A0J(interfaceC16080gS, c16130gX, new int[]{337}, false);
                        }
                        int i20 = iA00 & 28;
                        if (i20 != 0) {
                            AbstractApplicationC14060cw.A0K(interfaceC16080gS, c16130gX, new int[]{157}, false);
                        }
                        if ((iA00 & 33) != 0) {
                            AbstractApplicationC14060cw.A0N(interfaceC16080gS, c16130gX, new int[]{201}, false);
                        }
                        if (i18 != 0) {
                            AbstractApplicationC14060cw.A09(interfaceC16080gS, c16130gX, new int[]{168, 208});
                        }
                        if (i18 != 0) {
                            AbstractApplicationC14060cw.A0I(interfaceC16080gS, c16130gX, new int[]{200}, false);
                        }
                        if (i20 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitProfiloForSecondaryProcess", new int[]{200}, null, 179, false);
                            c16130gX.A01(interfaceC16080gS, "InitSecondaryProcessBatteryMetrics", null, null, 183, false);
                        }
                        if (i18 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitTerminateHandler", new int[]{200}, null, 190, false);
                        }
                        if (i19 != 0) {
                            iArr = new int[]{199, 200};
                            i3 = 302;
                            str = "PreloadNativeLibraries";
                            c16130gX.A01(interfaceC16080gS, str, iArr, null, i3, false);
                        }
                        if ((iA00 & 1) != 0) {
                        }
                        C18960nH.A0O("OnProcessInitInvoker", "Ignored missing AppInit dependency: %d:%s", 132, "FixArtDebugging");
                        c14460ddA00.close();
                        if (this.A05 == null) {
                        }
                        if (!C17890lF.A00().A05()) {
                        }
                        break;
                    case 9:
                        int i21 = iA00 & 61;
                        if (i21 != 0) {
                            AbstractApplicationC14060cw.A02(interfaceC16080gS, c16130gX);
                        }
                        if ((iA00 & 63) != 0) {
                            AbstractApplicationC14060cw.A03(interfaceC16080gS, c16130gX);
                        }
                        if (i21 != 0) {
                            AbstractApplicationC14060cw.A08(interfaceC16080gS, c16130gX, new int[]{185, 323});
                        }
                        if (i21 != 0) {
                            AbstractApplicationC14060cw.A06(interfaceC16080gS, c16130gX, new int[]{201});
                        }
                        if (i21 != 0) {
                            AbstractApplicationC14060cw.A0H(interfaceC16080gS, c16130gX, new int[]{337});
                        }
                        int i22 = iA00 & 41;
                        if (i22 != 0) {
                            AbstractApplicationC14060cw.A05(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i22 != 0) {
                            c16130gX.A01(interfaceC16080gS, "AddMainDexStoreInfoToReliabilityLogging", new int[]{199}, null, 0, true);
                        }
                        if (i22 != 0) {
                            AbstractApplicationC14060cw.A0A(interfaceC16080gS, c16130gX, new int[]{185});
                        }
                        if (i21 != 0) {
                            AbstractApplicationC14060cw.A0L(interfaceC16080gS, c16130gX, new int[]{337}, true);
                        }
                        if (i22 != 0) {
                            AbstractApplicationC14060cw.A0F(interfaceC16080gS, c16130gX, new int[]{199});
                        }
                        if (i21 != 0) {
                            AbstractApplicationC14060cw.A0C(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i22 != 0) {
                            AbstractApplicationC14060cw.A0B(interfaceC16080gS, c16130gX, new int[]{168, 193, 208});
                            AbstractApplicationC14060cw.A0E(interfaceC16080gS, c16130gX, new int[]{142, 202});
                        }
                        if ((iA00 & 2) != 0) {
                            AbstractApplicationC14060cw.A04(interfaceC16080gS, c16130gX);
                        }
                        if ((iA00 & 4) != 0) {
                            AbstractApplicationC14060cw.A0G(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i22 != 0) {
                            AbstractApplicationC14060cw.A0O(interfaceC16080gS, c16130gX, new int[]{199}, true);
                        }
                        if (i21 != 0) {
                            AbstractApplicationC14060cw.A0M(interfaceC16080gS, c16130gX, new int[]{185}, true);
                            AbstractApplicationC14060cw.A0J(interfaceC16080gS, c16130gX, new int[]{337}, true);
                        }
                        int i23 = iA00 & 28;
                        if (i23 != 0) {
                            AbstractApplicationC14060cw.A0K(interfaceC16080gS, c16130gX, new int[]{157}, true);
                        }
                        if ((iA00 & 33) != 0) {
                            AbstractApplicationC14060cw.A0N(interfaceC16080gS, c16130gX, new int[]{201}, true);
                        }
                        if (i21 != 0) {
                            AbstractApplicationC14060cw.A09(interfaceC16080gS, c16130gX, new int[]{168, 208});
                        }
                        if (i21 != 0) {
                            AbstractApplicationC14060cw.A0I(interfaceC16080gS, c16130gX, new int[]{200}, true);
                        }
                        if (i23 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitProfiloForSecondaryProcess", new int[]{200}, null, 179, true);
                            c16130gX.A01(interfaceC16080gS, "InitSecondaryProcessBatteryMetrics", null, null, 183, true);
                        }
                        if (i21 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitTerminateHandler", new int[]{200}, null, 190, true);
                        }
                        if (i22 != 0) {
                            AbstractApplicationC14060cw.A07(interfaceC16080gS, c16130gX, new int[]{202});
                        }
                        if ((iA00 & 1) != 0) {
                            c16130gX.A01(interfaceC16080gS, "PreloadStartupLightSharedPreferenceUsages", null, null, 305, true);
                        }
                        if (i22 != 0) {
                            AbstractApplicationC14060cw.A0D(interfaceC16080gS, c16130gX, new int[]{202});
                        }
                        C18960nH.A0O("OnProcessInitInvoker", "Ignored missing AppInit dependency: %d:%s", 132, "FixArtDebugging");
                        c14460ddA00.close();
                        if (this.A05 == null) {
                        }
                        if (!C17890lF.A00().A05()) {
                        }
                        break;
                    case 10:
                        if ((iA00 & 63) != 0) {
                            AbstractApplicationC14060cw.A03(interfaceC16080gS, c16130gX);
                        }
                        i = iA00 & 61;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A02(interfaceC16080gS, c16130gX);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A08(interfaceC16080gS, c16130gX, new int[]{185, 323});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A06(interfaceC16080gS, c16130gX, new int[]{201});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0H(interfaceC16080gS, c16130gX, new int[]{337});
                        }
                        int i24 = iA00 & 41;
                        if (i24 != 0) {
                            AbstractApplicationC14060cw.A0A(interfaceC16080gS, c16130gX, new int[]{185});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0L(interfaceC16080gS, c16130gX, new int[]{337}, true);
                        }
                        if (i24 != 0) {
                            AbstractApplicationC14060cw.A05(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i24 != 0) {
                            AbstractApplicationC14060cw.A0F(interfaceC16080gS, c16130gX, new int[]{199});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0C(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i24 != 0) {
                            AbstractApplicationC14060cw.A0B(interfaceC16080gS, c16130gX, new int[]{168, 193, 208});
                            AbstractApplicationC14060cw.A0E(interfaceC16080gS, c16130gX, new int[]{142, 202});
                        }
                        if ((iA00 & 2) != 0) {
                            AbstractApplicationC14060cw.A04(interfaceC16080gS, c16130gX);
                        }
                        if ((iA00 & 4) != 0) {
                            AbstractApplicationC14060cw.A0G(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i24 != 0) {
                            AbstractApplicationC14060cw.A07(interfaceC16080gS, c16130gX, new int[]{202});
                            AbstractApplicationC14060cw.A0D(interfaceC16080gS, c16130gX, new int[]{202});
                            c16130gX.A01(interfaceC16080gS, "AddMainDexStoreInfoToReliabilityLogging", new int[]{199}, null, 0, false);
                            AbstractApplicationC14060cw.A0O(interfaceC16080gS, c16130gX, new int[]{199}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0M(interfaceC16080gS, c16130gX, new int[]{185}, false);
                            AbstractApplicationC14060cw.A0J(interfaceC16080gS, c16130gX, new int[]{337}, false);
                        }
                        int i25 = iA00 & 28;
                        if (i25 != 0) {
                            AbstractApplicationC14060cw.A0K(interfaceC16080gS, c16130gX, new int[]{157}, false);
                        }
                        if ((iA00 & 33) != 0) {
                            AbstractApplicationC14060cw.A0N(interfaceC16080gS, c16130gX, new int[]{201}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A09(interfaceC16080gS, c16130gX, new int[]{168, 208});
                        }
                        i2 = 200;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0I(interfaceC16080gS, c16130gX, new int[]{200}, false);
                        }
                        if (i25 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitProfiloForSecondaryProcess", new int[]{i2}, null, 179, false);
                            c16130gX.A01(interfaceC16080gS, "InitSecondaryProcessBatteryMetrics", null, null, 183, false);
                        }
                        if (i != 0) {
                        }
                        if ((iA00 & 1) != 0) {
                        }
                        C18960nH.A0O("OnProcessInitInvoker", "Ignored missing AppInit dependency: %d:%s", 132, "FixArtDebugging");
                        c14460ddA00.close();
                        if (this.A05 == null) {
                        }
                        if (!C17890lF.A00().A05()) {
                        }
                        break;
                    case 12:
                        if ((iA00 & 63) != 0) {
                            AbstractApplicationC14060cw.A03(interfaceC16080gS, c16130gX);
                        }
                        i = iA00 & 61;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A02(interfaceC16080gS, c16130gX);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A08(interfaceC16080gS, c16130gX, new int[]{185, 323});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A06(interfaceC16080gS, c16130gX, new int[]{201});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0H(interfaceC16080gS, c16130gX, new int[]{337});
                        }
                        int i26 = iA00 & 41;
                        if (i26 != 0) {
                            AbstractApplicationC14060cw.A0A(interfaceC16080gS, c16130gX, new int[]{185});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0L(interfaceC16080gS, c16130gX, new int[]{337}, true);
                        }
                        if (i26 != 0) {
                            AbstractApplicationC14060cw.A05(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i26 != 0) {
                            AbstractApplicationC14060cw.A0F(interfaceC16080gS, c16130gX, new int[]{199});
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0C(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i26 != 0) {
                            AbstractApplicationC14060cw.A0B(interfaceC16080gS, c16130gX, new int[]{168, 193, 208});
                            AbstractApplicationC14060cw.A0E(interfaceC16080gS, c16130gX, new int[]{142, 202});
                        }
                        if ((iA00 & 2) != 0) {
                            AbstractApplicationC14060cw.A04(interfaceC16080gS, c16130gX);
                        }
                        if ((iA00 & 4) != 0) {
                            AbstractApplicationC14060cw.A0G(interfaceC16080gS, c16130gX, new int[]{107});
                        }
                        if (i26 != 0) {
                            AbstractApplicationC14060cw.A07(interfaceC16080gS, c16130gX, new int[]{202});
                            AbstractApplicationC14060cw.A0D(interfaceC16080gS, c16130gX, new int[]{202});
                            c16130gX.A01(interfaceC16080gS, "AddMainDexStoreInfoToReliabilityLogging", new int[]{199}, null, 0, false);
                            AbstractApplicationC14060cw.A0O(interfaceC16080gS, c16130gX, new int[]{199}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0M(interfaceC16080gS, c16130gX, new int[]{185}, false);
                            AbstractApplicationC14060cw.A0J(interfaceC16080gS, c16130gX, new int[]{337}, false);
                        }
                        int i27 = iA00 & 28;
                        if (i27 != 0) {
                            AbstractApplicationC14060cw.A0K(interfaceC16080gS, c16130gX, new int[]{157}, false);
                        }
                        if ((iA00 & 33) != 0) {
                            AbstractApplicationC14060cw.A0N(interfaceC16080gS, c16130gX, new int[]{201}, false);
                        }
                        if (i != 0) {
                            AbstractApplicationC14060cw.A09(interfaceC16080gS, c16130gX, new int[]{168, 208});
                        }
                        i2 = 200;
                        if (i != 0) {
                            AbstractApplicationC14060cw.A0I(interfaceC16080gS, c16130gX, new int[]{200}, false);
                        }
                        if (i27 != 0) {
                            c16130gX.A01(interfaceC16080gS, "InitProfiloForSecondaryProcess", new int[]{i2}, null, 179, false);
                            c16130gX.A01(interfaceC16080gS, "InitSecondaryProcessBatteryMetrics", null, null, 183, false);
                        }
                        if (i != 0) {
                        }
                        if ((iA00 & 1) != 0) {
                        }
                        C18960nH.A0O("OnProcessInitInvoker", "Ignored missing AppInit dependency: %d:%s", 132, "FixArtDebugging");
                        c14460ddA00.close();
                        if (this.A05 == null) {
                        }
                        if (!C17890lF.A00().A05()) {
                        }
                        break;
                }
            } catch (Throwable th3) {
                try {
                    c14460ddA00.close();
                } catch (Throwable th4) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                    throw th3;
                }
            }
        }
    }

    public MessengerApplication() {
        this(0);
        C0zv c0zv = AbstractC25100zr.A00;
        C24750yX.A0G(c0zv, 0);
        C14470de c14470de = new C14470de(c0zv, 824316542);
        AbstractC16220gg.A01 = c14470de;
        this.A04 = c14470de;
    }
}

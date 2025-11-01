package p000X;

import android.content.ContentResolver;
import android.content.Context;
import com.facebook.msys.config.infranosqlite.MsysInfraNoSqliteObjectHolder;
import com.facebook.msys.mci.AppStateHandler;
import com.facebook.msys.mci.AuthDataStorage;
import com.facebook.msys.mci.Connectivity;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.FileManager;
import com.facebook.msys.mci.JsonSerialization;
import com.facebook.msys.mci.Localization;
import com.facebook.msys.mci.Log;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.msys.mci.NotificationCenter;
import com.facebook.msys.mci.Proxies;
import com.facebook.msys.mci.ProxyProvider;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.simplejni.fataljavaexceptiondescriptionhandler.breakpad.BreakpadFatalJavaExceptionDescriptionHandler;
import java.io.File;
import java.util.UUID;

/* renamed from: X.1Xb */
/* loaded from: classes2.dex */
public final class C31891Xb {
    public static NetworkSession A00(C1SS c1ss) {
        NetworkSession networkSessionA01;
        boolean z;
        synchronized (C31891Xb.class) {
            networkSessionA01 = MsysInfraNoSqliteObjectHolder.A01();
            if (networkSessionA01 == null) {
                NotificationCenter notificationCenterA00 = C1VM.A00();
                C1V8.A00(c1ss.A0G).A0C();
                NetworkSession networkSession = NetworkSession.$redex_init_class;
                String str = (String) c1ss.A0E.get();
                if (str != null) {
                    Object obj = c1ss.A0D.get();
                    Object obj2 = obj;
                    if (obj != null) {
                        C33091bI c33091bI = (C33091bI) obj;
                        obj2 = c33091bI;
                        if (c33091bI != null) {
                            networkSessionA01 = new NetworkSession(str, notificationCenterA00, c33091bI);
                            synchronized (MsysInfraNoSqliteObjectHolder.class) {
                                try {
                                    MsysInfraNoSqliteObjectHolder.A03.A02 = networkSessionA01;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            z = true;
                        }
                    }
                    C1RM.A00(obj2);
                } else {
                    C1RM.A00(str);
                }
                throw C0RU.createAndThrow();
            }
            z = false;
        }
        if (z) {
            C1V8.A00(c1ss.A0G).A0B();
        }
        return networkSessionA01;
    }

    public static synchronized String A01(C1SS c1ss) {
        String string;
        MsysInfraNoSqliteObjectHolder msysInfraNoSqliteObjectHolder;
        string = UUID.randomUUID().toString();
        synchronized (MsysInfraNoSqliteObjectHolder.class) {
            try {
                msysInfraNoSqliteObjectHolder = MsysInfraNoSqliteObjectHolder.A03;
                msysInfraNoSqliteObjectHolder.A00.add(string);
            } catch (Throwable th) {
                throw th;
            }
        }
        BreakpadFatalJavaExceptionDescriptionHandler.Companion companion = BreakpadFatalJavaExceptionDescriptionHandler.Companion;
        RunnableC50232Jd.A00.run();
        A02(c1ss);
        A00(c1ss);
        AppStateHandler appStateHandler = new AppStateHandler();
        appStateHandler.setRegularAppStateUpdate(false);
        appStateHandler.setDisableAppStatePersistence(false);
        synchronized (MsysInfraNoSqliteObjectHolder.class) {
            try {
                msysInfraNoSqliteObjectHolder.A01 = appStateHandler;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        InterfaceC19400o0 interfaceC19400o0 = c1ss.A0F;
        if (interfaceC19400o0 != null) {
            BackgroundStartupDetector.addListener(interfaceC19400o0);
        }
        return string;
    }

    public static void A02(C1SS c1ss) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        c1ss.A0J.run();
        Context context = c1ss.A07;
        QuickPerformanceLogger quickPerformanceLogger = c1ss.A0G;
        ProxyProvider proxyProvider = c1ss.A0C;
        C31191Rr c31191Rr = c1ss.A08;
        C1Rz c1Rz = c1ss.A0A;
        C1S0 c1s0 = c1ss.A09;
        Integer num = c1ss.A0I;
        synchronized (C31901Xc.class) {
            try {
                Proxies.configure(proxyProvider);
            } catch (IllegalStateException e) {
                Log.log(5, AbstractC10760Rg.A0Z("Proxies already configured: ", e.getMessage()));
            }
            AuthDataStorage.initialize(context);
            Execution.initialize(num, null);
            boolean z = JsonSerialization.sInitialized;
            synchronized (JsonSerialization.class) {
                try {
                    AbstractC11170Te.A02("JsonSerialization.initialize", 1276323159);
                    try {
                        if (JsonSerialization.sInitialized) {
                            i = -1039187552;
                        } else {
                            JsonSerialization.nativeInitialize();
                            JsonSerialization.sInitialized = true;
                            i = 1579119685;
                        }
                        AbstractC11170Te.A00(i);
                    } catch (Throwable th) {
                        AbstractC11170Te.A00(1228065072);
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            File cacheDir = context.getCacheDir();
            ContentResolver contentResolver = context.getContentResolver();
            boolean z2 = FileManager.sInitialized;
            synchronized (FileManager.class) {
                try {
                    AbstractC11170Te.A02("FileManager.initialize", -1610663637);
                    try {
                        if (FileManager.sInitialized) {
                            i2 = 2034290770;
                        } else {
                            FileManager.mCacheDir = cacheDir;
                            FileManager.mContentResolver = contentResolver;
                            FileManager.nativeInitialize();
                            FileManager.sInitialized = true;
                            i2 = -423764293;
                        }
                        AbstractC11170Te.A00(i2);
                    } catch (Throwable th3) {
                        AbstractC11170Te.A00(-198587051);
                        throw th3;
                    }
                } finally {
                }
            }
            boolean z3 = Log.sRegistered;
            synchronized (Log.class) {
                try {
                    AbstractC11170Te.A02("registerLogger", -1350856990);
                    try {
                        if (Log.sRegistered) {
                            i3 = 1776903346;
                        } else {
                            Log.registerLoggerNative(3959, 7, false, 5);
                            Log.setLogLevel(C18960nH.A01.B0a());
                            C32041Xt c32041Xt = new InterfaceC18970nI() { // from class: X.1Xt
                                @Override // p000X.InterfaceC18970nI
                                public void CDF(int i6) {
                                    Log.setLogLevel(i6);
                                }
                            };
                            synchronized (C18960nH.class) {
                                C18960nH.A00.add(c32041Xt);
                            }
                            Log.sRegistered = true;
                            i3 = -338705183;
                        }
                        AbstractC11170Te.A00(i3);
                    } catch (Throwable th4) {
                        AbstractC11170Te.A00(985533260);
                        throw th4;
                    }
                } finally {
                }
            }
            if (c31191Rr != null) {
                boolean z4 = Connectivity.sInitialized;
                synchronized (Connectivity.class) {
                    try {
                        AbstractC11170Te.A02("Connectivity.initialize", -1613548771);
                        try {
                            if (Connectivity.sInitialized) {
                                i5 = -329550800;
                            } else {
                                Connectivity.sConnectivityHandler = c31191Rr;
                                Connectivity.nativeInitialize();
                                Connectivity.sInitialized = true;
                                i5 = -1803039536;
                            }
                            AbstractC11170Te.A00(i5);
                        } catch (Throwable th5) {
                            AbstractC11170Te.A00(702405992);
                            throw th5;
                        }
                    } finally {
                    }
                }
            }
            C1Rz c1Rz2 = Localization.sLocalizedStringProvider;
            synchronized (Localization.class) {
                try {
                    AbstractC11170Te.A02("Localization.initialize", -1483488643);
                    try {
                        if (Localization.sLocalizedStringProvider == null && Localization.sLocalizedStringResolver == null) {
                            Localization.nativeInitialize();
                            Localization.sLocalizedStringProvider = c1Rz;
                            Localization.sLocalizedStringResolver = c1s0;
                            i4 = -604778595;
                        } else {
                            i4 = 1520686648;
                        }
                        AbstractC11170Te.A00(i4);
                    } catch (Throwable th6) {
                        AbstractC11170Te.A00(-326436352);
                        throw th6;
                    }
                } finally {
                }
            }
        }
        C1V8.A00(quickPerformanceLogger).A02();
    }
}

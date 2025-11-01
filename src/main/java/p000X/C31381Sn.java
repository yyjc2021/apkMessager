package p000X;

import android.content.Context;
import android.util.DisplayMetrics;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.msys.DgwNetworkSessionPluginImpl;
import com.facebook.distribgw.client.msys.DgwNotificationCallback;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.messagingconnectivitylogger.mclbase.MessagingConnectivityLogger;
import com.facebook.messenger.platform_logger.ttrclistener.TTRCMsysListeners;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.config.infranosqlite.MsysInfraNoSqliteObjectHolder;
import com.facebook.msys.config.plugins.mpl.impl.MPLTTRCPluginImpl;
import com.facebook.msys.dasm.DasmSupportHelper;
import com.facebook.msys.mca.DatabaseConfig;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxConfig;
import com.facebook.msys.mca.MailboxDatabaseCallbacks;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxMessengerMediaSendManagerConfig;
import com.facebook.msys.mca.MessageSyncService;
import com.facebook.msys.mca.SlimMailbox;
import com.facebook.msys.mcd.MqttNetworkSessionPlugin;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.AuthData;
import com.facebook.msys.mci.Database;
import com.facebook.msys.mci.DatabaseConnectionSettings;
import com.facebook.msys.mci.DatabaseFileManager;
import com.facebook.msys.mci.DatabaseHealthMonitorFatalErrorCallback;
import com.facebook.msys.mci.DatabaseMonitor;
import com.facebook.msys.mci.DatabaseUtils;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.msys.mci.NotificationCenter;
import com.facebook.msys.mci.SqlStatementCache;
import com.facebook.msys.mci.SqlUtils;
import com.facebook.msys.mci.Stats;
import com.facebook.msys.mci.TimeToOnlineExpectationsTrackerJNI;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.msys.mcs.DasmConfigCreator;
import com.facebook.msys.mdm.DatabaseExtensionsRegister;
import com.facebook.ohai.OhaiPlugin;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.systrace.Systrace;
import com.messenger.orca.MCAMailboxOrcaSlimMCFBridgejniDispatcher;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1Sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C31381Sn extends C4GJ {
    public C2U9 A00;
    public Mailbox A01;
    public C68493Ai A02;
    public SlimMailbox A03;
    public final C31361Sl A05;
    public final C31391So A04 = new C31391So();
    public final ConcurrentLinkedQueue A07 = new ConcurrentLinkedQueue();
    public final ConcurrentLinkedQueue A06 = new ConcurrentLinkedQueue();

    public C31381Sn(C31361Sl c31361Sl) {
        this.A05 = c31361Sl;
    }

    public static SlimMailbox A00(final C31381Sn c31381Sn, final MailboxCallback mailboxCallback, int i) {
        SlimMailbox slimMailbox;
        String str;
        synchronized (c31381Sn) {
            EnumC31401Sp enumC31401SpA00 = c31381Sn.A04.A00(C0RG.A00);
            int[] iArr = C1V5.A00;
            int iOrdinal = enumC31401SpA00.ordinal();
            switch (iArr[iOrdinal]) {
                case 1:
                case 3:
                case 8:
                    C18960nH.A0N("LazyMailbox", "Ignore run with mailbox calls after mailbox clean up start, current phase: %s", enumC31401SpA00);
                    return null;
                case 2:
                case 6:
                    if (c31381Sn.A03 == null) {
                        throw AnonymousClass001.A0J("the slim mailbox must not be null in the INITIALIZING phase");
                    }
                    if (mailboxCallback != null) {
                        c31381Sn.A07.add(mailboxCallback);
                    }
                    return c31381Sn.A03;
                case 4:
                default:
                    throw C18P.A0d(enumC31401SpA00, "calling RUN_WITH_MAILBOX must not return ", AnonymousClass001.A0k());
                case 5:
                    if (c31381Sn.A01 == null) {
                        throw AnonymousClass001.A0J("the mailbox must not be null in the READY phase");
                    }
                    slimMailbox = c31381Sn.A03;
                    if (slimMailbox == null) {
                        throw AnonymousClass001.A0J("the slim mailbox must not be null in the READY phase");
                    }
                    break;
                case 7:
                    if (mailboxCallback != null) {
                        c31381Sn.A07.add(mailboxCallback);
                    }
                    C31361Sl c31361Sl = c31381Sn.A05;
                    C24750yX.A0G(c31361Sl, 0);
                    C1SV c1sv = c31361Sl.A00;
                    QuickPerformanceLogger quickPerformanceLogger = c1sv.A01.A0G;
                    if (quickPerformanceLogger == null) {
                        quickPerformanceLogger = null;
                    }
                    C1V8 c1v8A00 = C1V8.A00(quickPerformanceLogger);
                    C02M.A05("MsysBootstrapper.SlimMailbox.Create", -1403554724);
                    c1v8A00.A0E();
                    SlimMailbox slimMailbox2 = SlimMailbox.$redex_init_class;
                    AccountSession accountSession = c1sv.A02;
                    NotificationCenter notificationCenterA00 = C1VM.A00();
                    Object obj = c31361Sl.A0f.get();
                    if (obj == null) {
                        C1RM.A00(obj);
                        throw C0RU.createAndThrow();
                    }
                    slimMailbox = new SlimMailbox(accountSession, notificationCenterA00, (String) obj, ExecutorC31651Vt.A00);
                    c1v8A00.A0D();
                    C02M.A00(766861128);
                    c31381Sn.A03 = slimMailbox;
                    break;
            }
            int i2 = iArr[iOrdinal];
            if (i2 == 5) {
                if (mailboxCallback == null) {
                    return slimMailbox;
                }
                Execution.execute(new AbstractRunnableC50869Og6() { // from class: X.2VM
                    public static final String __redex_internal_original_name = "LazyMailbox$2";

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("LazyMailbox-runWithMailbox");
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        Mailbox mailbox = this.A00.A01;
                        if (mailbox != null) {
                            mailboxCallback.onCompletion(mailbox);
                        }
                    }
                }, slimMailbox.mAccountSession, i, 0, 0L, true);
                return slimMailbox;
            }
            if (i2 != 7) {
                throw C18P.A0d(enumC31401SpA00, "Unsynchronized RUN_WITH_MAILBOX code does not exist for ", AnonymousClass001.A0k());
            }
            final C62232rt c62232rt = new C62232rt(c31381Sn, 24);
            final C31361Sl c31361Sl2 = c31381Sn.A05;
            AbstractC63242ta abstractC63242ta = c31361Sl2.A07;
            DatabaseHealthMonitorFatalErrorCallback databaseHealthMonitorFatalErrorCallback = (abstractC63242ta == null || abstractC63242ta.get() == null) ? null : new DatabaseHealthMonitorFatalErrorCallback() { // from class: X.34U
                @Override // com.facebook.msys.mci.DatabaseHealthMonitorFatalErrorCallback
                public void onError(Throwable th) {
                    DatabaseHealthMonitorFatalErrorCallback databaseHealthMonitorFatalErrorCallback2;
                    C31381Sn c31381Sn2 = this.A00;
                    c31381Sn2.A04.A00(C0RG.A0C);
                    C31381Sn.A01(c31381Sn2);
                    synchronized (c31381Sn2) {
                        AbstractC63242ta abstractC63242ta2 = c31381Sn2.A05.A07;
                        if (abstractC63242ta2 != null && (databaseHealthMonitorFatalErrorCallback2 = (DatabaseHealthMonitorFatalErrorCallback) abstractC63242ta2.get()) != null) {
                            databaseHealthMonitorFatalErrorCallback2.onError(th);
                        }
                    }
                }
            };
            MailboxDatabaseCallbacks mailboxDatabaseCallbacks = (c31361Sl2.A06.get() == null && c31361Sl2.A08.get() == null) ? null : new MailboxDatabaseCallbacks() { // from class: X.1Vu
                /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
                @Override // com.facebook.msys.mca.MailboxDatabaseCallbacks
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onConfig(SqliteHolder sqliteHolder, boolean z, DatabaseConnectionSettings databaseConnectionSettings) {
                    boolean z2;
                    AbstractC63242ta abstractC63242ta2 = this.A00.A05.A06;
                    if (abstractC63242ta2.get() != null) {
                        C31261Sa c31261Sa = (C31261Sa) abstractC63242ta2.get();
                        if (c31261Sa == null) {
                            C1RM.A00(c31261Sa);
                            throw C0RU.createAndThrow();
                        }
                        DatabaseExtensionsRegister.registerDatabaseExtensionsNative(sqliteHolder);
                        if (EndToEnd.A05() || EndToEnd.A04()) {
                            z2 = true;
                        } else {
                            z2 = false;
                            if (EndToEnd.isRunningEndToEndTest()) {
                            }
                        }
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c31261Sa.A01;
                        databaseConnectionSettings.config(2500, mobileConfigUnsafeContext.Ac4(36314700107686576L), 500, false, z2, 0, false, false, false, 1, (int) mobileConfigUnsafeContext.AxI(36596175085112332L), mobileConfigUnsafeContext.AxI(36603171587234451L));
                        C30761Pn c30761Pn = c31261Sa.A00;
                        C1ZY c1zy = (C1ZY) C272118f.A01(67822);
                        C24750yX.A0G(c30761Pn.A02, 0);
                        C24750yX.A0G(sqliteHolder, 1);
                        if (c1zy.ttrcListener == null || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318827570870908L) || c1zy.ttrcListener == null) {
                            return;
                        }
                        TTRCMsysListeners.loadInitialSyncStates(sqliteHolder);
                    }
                }

                @Override // com.facebook.msys.mca.MailboxDatabaseCallbacks
                public void onOpenWithMailbox(boolean z, Mailbox mailbox, Throwable th) {
                    if (th != null) {
                        C31381Sn c31381Sn2 = this.A00;
                        C0OO.A02(AnonymousClass001.A1T(c31381Sn2.A01), "calling cleanupInternal() under the assumption mMailbox is null");
                        c31381Sn2.A04.A00(C0RG.A0C);
                        C31381Sn.A01(c31381Sn2);
                    }
                    AbstractC63242ta abstractC63242ta2 = this.A00.A05.A08;
                    if (abstractC63242ta2.get() != null) {
                        Database.OpenCallback openCallback = (Database.OpenCallback) abstractC63242ta2.get();
                        if (openCallback != null) {
                            openCallback.onOpen(z, th);
                        } else {
                            C1RM.A00(openCallback);
                            throw C0RU.createAndThrow();
                        }
                    }
                }
            };
            C1SV c1sv2 = c31361Sl2.A00;
            QuickPerformanceLogger quickPerformanceLogger2 = c1sv2.A01.A0G;
            if (quickPerformanceLogger2 == null) {
                quickPerformanceLogger2 = null;
            }
            final C1V8 c1v8A002 = C1V8.A00(quickPerformanceLogger2);
            final String str2 = c1sv2.A0A;
            C24750yX.A0C(str2);
            c1v8A002.A0M((Long) c31361Sl2.A0g.get(), str2);
            C1SS c1ss = c1sv2.A01;
            UserFlowLogger userFlowLogger = c1ss.A0H;
            if (userFlowLogger == null) {
                userFlowLogger = null;
            }
            AbstractC31671Vv.A00(userFlowLogger).A02();
            c1ss.A07.getPackageName();
            if (AbstractC31771Wi.A02) {
                str = "account_switch";
            } else {
                AbstractC63242ta abstractC63242ta2 = c31361Sl2.A0S;
                if (C24750yX.areEqual(abstractC63242ta2.get(), "com.google.android.c2dm.intent.RECEIVE")) {
                    str = "notification_c2dm";
                } else if (C24750yX.areEqual(abstractC63242ta2.get(), AnonymousClass000.A00(223))) {
                    str = "notification_fbns";
                } else {
                    int iIntValue = ((Number) c31361Sl2.A0R.get()).intValue();
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    if (numValueOf == null) {
                        C1RM.A00(numValueOf);
                        throw C0RU.createAndThrow();
                    }
                    str = iIntValue == 0 ? "background_sync" : "cold_start";
                }
            }
            GGK.A00(str);
            C1SZ c1sz = c1sv2.A06;
            C24750yX.A0C(c1sz);
            c1sz.A00.put("DISABLE_DROP_ON_SECOND_SCHEMA_UPGRADE_FAILURE", Boolean.valueOf((c1sv2.A0C && str.equals("background_sync")) || (c1sv2.A0D && !str.equals("background_sync"))));
            AbstractC31771Wi.A02 = true;
            if (c1sv2.A03.getAuthType() != 2) {
                TraceLogger.createBootstrapTrace(AbstractC31771Wi.A00);
                AbstractC31771Wi.A00 = false;
                TimeToOnlineExpectationsTrackerJNI.passMailboxConfigCallSite(str);
                TimeToOnlineExpectationsTrackerJNI.addTimeToOnlineCheckpointAndAnnotations(null, C03S.A01(new C03R("intent", c31361Sl2.A0S.get())));
            }
            Execution.initialize(c1ss.A0I, null);
            Map map = c1ss.A0L;
            ConcurrentHashMap concurrentHashMap = Execution.sThreadPriorityMap;
            concurrentHashMap.clear();
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Number number = (Number) entry.getValue();
                concurrentHashMap.put(key, number);
                List<Integer> list = (List) C1RJ.A00.get(key);
                if (list != null) {
                    synchronized (list) {
                        for (Integer num : list) {
                            try {
                                AbstractC13400bm.A01(num.intValue(), number.intValue(), -1286739580);
                            } catch (IllegalArgumentException e) {
                                C18960nH.A0K("Execution", "Failed to set thread priority for non-existing thread %d", e, num);
                            }
                        }
                    }
                }
            }
            c1v8A002.A0F();
            Stats.setUInt64(1, System.currentTimeMillis());
            final DatabaseHealthMonitorFatalErrorCallback databaseHealthMonitorFatalErrorCallback2 = databaseHealthMonitorFatalErrorCallback;
            final MailboxDatabaseCallbacks mailboxDatabaseCallbacks2 = mailboxDatabaseCallbacks;
            final SlimMailbox slimMailbox3 = slimMailbox;
            Execution.executeOnMainContext(new AbstractRunnableC50869Og6() { // from class: X.1Yp
                public static final String __redex_internal_original_name = "MsysBootstrapper$createMailbox$1";

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("MsysBootstrapper.createMailbox");
                }

                /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
                /* JADX WARN: Type inference failed for: r0v4, types: [X.1tK] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public static C42241tK A00(final Context context, C1SV c1sv3, final Database.SchemaDeployer schemaDeployer, File file, final String str3) {
                    final boolean z;
                    if (!file.exists()) {
                        z = str3 == null;
                    }
                    QuickPerformanceLogger quickPerformanceLogger3 = c1sv3.A01.A0G;
                    if (quickPerformanceLogger3 == null) {
                        quickPerformanceLogger3 = null;
                    }
                    final C1V8 c1v8A003 = C1V8.A00(quickPerformanceLogger3);
                    return new Database.SchemaDeployer() { // from class: X.1tK
                        @Override // com.facebook.msys.mci.Database.SchemaDeployer
                        public int upgrade(SqliteHolder sqliteHolder) {
                            int i3;
                            C1V8 c1v8;
                            String str4;
                            int iRestoreFromExistingDatabase;
                            C02M.A05("PersistentSchemaDeployer.upgrade", 842197878);
                            int i4 = 1;
                            try {
                                try {
                                    c1v8 = c1v8A003;
                                    c1v8.A0H();
                                    str4 = str3;
                                } catch (IOException e2) {
                                    C18960nH.A0H("MsysInfraDatabase", "Exception when performing schema upgrade", e2);
                                    c1v8A003.A0L(i4);
                                    i3 = -882965865;
                                }
                                if (str4 != null && !z) {
                                    Context context2 = context;
                                    File fileCreateTempFile = File.createTempFile(AbstractC10760Rg.A0Z("PreloadedAsset", C18O.A0e()), ".db", context2.getCacheDir());
                                    if (DatabaseUtils.copyAssetToFile(context2, str4, fileCreateTempFile)) {
                                        iRestoreFromExistingDatabase = DatabaseUtils.restoreFromExistingDatabase(sqliteHolder, fileCreateTempFile.getPath());
                                        fileCreateTempFile.delete();
                                    } else {
                                        fileCreateTempFile.delete();
                                        C18960nH.A0E("MsysInfraDatabase", "Failed to copy asset to file");
                                        iRestoreFromExistingDatabase = 1;
                                    }
                                    i4 = iRestoreFromExistingDatabase;
                                    if (iRestoreFromExistingDatabase != 0) {
                                        c1v8.A0L(iRestoreFromExistingDatabase);
                                        i3 = 1796633695;
                                        C02M.A00(i3);
                                        return i4;
                                    }
                                }
                                int iUpgrade = schemaDeployer.upgrade(sqliteHolder);
                                c1v8.A0L(iUpgrade);
                                C02M.A00(-1532616214);
                                return iUpgrade;
                            } catch (Throwable th) {
                                c1v8A003.A0L(i4);
                                C02M.A00(870966026);
                                throw th;
                            }
                        }
                    };
                }

                /* JADX WARN: Removed duplicated region for block: B:100:0x0221 A[Catch: all -> 0x0568, PHI: r37 r38
                  0x0221: PHI (r37v1 boolean) = (r37v4 boolean), (r37v5 boolean) binds: [B:99:0x021f, B:97:0x021b] A[DONT_GENERATE, DONT_INLINE]
                  0x0221: PHI (r38v1 boolean) = (r38v4 boolean), (r38v5 boolean) binds: [B:99:0x021f, B:97:0x021b] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0568, blocks: (B:65:0x017e, B:67:0x018e, B:68:0x0191, B:70:0x0199, B:71:0x019c, B:73:0x01a0, B:74:0x01a3, B:76:0x01a7, B:77:0x01aa, B:79:0x01b4, B:82:0x01bc, B:85:0x01d2, B:87:0x01df, B:88:0x01e4, B:96:0x0217, B:103:0x0229, B:100:0x0221, B:104:0x0259), top: B:219:0x017e }] */
                /* JADX WARN: Removed duplicated region for block: B:102:0x0227 A[PHI: r37 r38
                  0x0227: PHI (r37v3 boolean) = (r37v1 boolean), (r37v4 boolean) binds: [B:101:0x0225, B:99:0x021f] A[DONT_GENERATE, DONT_INLINE]
                  0x0227: PHI (r38v3 boolean) = (r38v1 boolean), (r38v4 boolean) binds: [B:101:0x0225, B:99:0x021f] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:190:0x0554 A[PHI: r0
                  0x0554: PHI (r0v12 java.lang.Object) = 
                  (r0v112 java.lang.Object)
                  (r0v113 java.lang.Object)
                  (r0v114 java.lang.Object)
                  (r0v115 java.lang.Object)
                  (r0v116 java.lang.Object)
                  (r0v117 java.lang.Object)
                  (r0v118 java.lang.Object)
                  (r0v119 java.lang.Object)
                  (r0v120 java.lang.Object)
                  (r0v121 java.lang.Object)
                 binds: [B:117:0x02b5, B:119:0x02c3, B:123:0x02fb, B:125:0x0309, B:127:0x0317, B:129:0x0325, B:131:0x0333, B:133:0x0347, B:148:0x03c3, B:150:0x03d1] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:94:0x0213 A[PHI: r7
                  0x0213: PHI (r7v7 boolean) = (r7v6 boolean), (r7v12 boolean) binds: [B:89:0x0209, B:93:0x0211] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:96:0x0217 A[Catch: all -> 0x0568, PHI: r7 r37
                  0x0217: PHI (r7v11 boolean) = (r7v7 boolean), (r7v12 boolean) binds: [B:95:0x0215, B:93:0x0211] A[DONT_GENERATE, DONT_INLINE]
                  0x0217: PHI (r37v5 boolean) = (r37v0 boolean), (r37v6 boolean) binds: [B:95:0x0215, B:93:0x0211] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0568, blocks: (B:65:0x017e, B:67:0x018e, B:68:0x0191, B:70:0x0199, B:71:0x019c, B:73:0x01a0, B:74:0x01a3, B:76:0x01a7, B:77:0x01aa, B:79:0x01b4, B:82:0x01bc, B:85:0x01d2, B:87:0x01df, B:88:0x01e4, B:96:0x0217, B:103:0x0229, B:100:0x0221, B:104:0x0259), top: B:219:0x017e }] */
                /* JADX WARN: Removed duplicated region for block: B:98:0x021d A[PHI: r7 r37
                  0x021d: PHI (r7v10 boolean) = (r7v7 boolean), (r7v11 boolean) binds: [B:95:0x0215, B:97:0x021b] A[DONT_GENERATE, DONT_INLINE]
                  0x021d: PHI (r37v4 boolean) = (r37v0 boolean), (r37v5 boolean) binds: [B:95:0x0215, B:97:0x021b] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws Throwable {
                    int i3;
                    boolean z;
                    String strA01;
                    String strA00;
                    File databasePath;
                    File parentFile;
                    C02M.A05("MsysBootstrapper.createMailbox", -1052323780);
                    final C1V8 c1v8 = c1v8A002;
                    c1v8.A07();
                    final C31361Sl c31361Sl3 = c31361Sl2;
                    C1SV c1sv3 = c31361Sl3.A00;
                    C1SS c1ss2 = c1sv3.A01;
                    Context context = c1ss2.A07;
                    String strA0Z = AbstractC10760Rg.A0Z(str2, ".ephemeral");
                    File file = new File(strA0Z);
                    if (file.isFile() && !DatabaseFileManager.deleteDatabaseFilesForPathNative(strA0Z)) {
                        C18960nH.A0E("MsysBootstrapper", "Failed to delete ephemeral database file");
                    }
                    boolean z2 = c1sv3.A0I;
                    if (z2) {
                        DatabaseUtils.copyAssetToFile(context, "PreloadedInMemoryDatabase.db", file);
                    }
                    Runnable runnable = (Runnable) c31361Sl3.A0Y.get();
                    if (runnable != null) {
                        runnable.run();
                    }
                    SlimMailbox slimMailbox4 = slimMailbox3;
                    C02M.A05("MsysBootstrapper.configureInfra", 435002070);
                    try {
                        Context context2 = DasmSupportHelper.sContext;
                        synchronized (DasmSupportHelper.class) {
                            try {
                                AbstractC11170Te.A02("DasmSupportHelper.initialize", 1443598349);
                                try {
                                    if (DasmSupportHelper.sContext == null) {
                                        DasmSupportHelper.sContext = context.getApplicationContext();
                                    }
                                    AbstractC11170Te.A00(-1838310010);
                                } catch (Throwable th) {
                                    AbstractC11170Te.A00(-1535965724);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        slimMailbox4.mAccountSession.injectNetworkSession(C31891Xb.A00(c1ss2));
                        z = c1ss2.A00;
                        if (z) {
                            C31341Sj c31341Sj = (C31341Sj) c31361Sl3.A0d.get();
                            if (c31341Sj != null) {
                                C30761Pn c30761Pn = c31341Sj.A00;
                                C33161bP c33161bP = (C33161bP) c30761Pn.A06.get();
                                FbUserSession fbUserSession = c30761Pn.A02;
                                AccountSession accountSession2 = c1sv3.A02;
                                synchronized (c33161bP) {
                                    try {
                                        C24750yX.A0G(fbUserSession, 0);
                                        try {
                                            C02M.A05("DGWNSPRegisterWithAccountSession", 963397296);
                                            AbstractC33361bp.A00();
                                            MessagingConnectivityLogger.Companion.A00();
                                            C0M4 c0m4 = c33161bP.A02.A00;
                                            C1SO c1so = (C1SO) c0m4.get();
                                            C24750yX.A0G(c1so, 0);
                                            DgwNotificationCallback.gListener = c1so;
                                            ((C1SO) c0m4.get()).A00 = new C39871oY(c33161bP);
                                            DgwNetworkSessionPluginImpl dgwNetworkSessionPluginImpl = c33161bP.A00;
                                            String strA002 = C33161bP.A00(fbUserSession, c33161bP);
                                            if (strA002 == null) {
                                                strA002 = "";
                                            }
                                            dgwNetworkSessionPluginImpl.registerWithAccountSession(accountSession2, true, true, strA002);
                                            C02M.A00(-607109637);
                                        } catch (Throwable th3) {
                                            C02M.A00(620601748);
                                            throw th3;
                                        }
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                            }
                            AbstractC63242ta abstractC63242ta3 = c31361Sl3.A0W;
                            if (((C41931sY) abstractC63242ta3.get()) != null) {
                                MqttNetworkSessionPlugin mqttNetworkSessionPlugin = MqttNetworkSessionPlugin.get();
                                C41931sY c41931sY = (C41931sY) abstractC63242ta3.get();
                                if (c41931sY == null) {
                                    C24750yX.A08();
                                } else {
                                    NetworkSession networkSessionA01 = MsysInfraNoSqliteObjectHolder.A01();
                                    if (networkSessionA01 != null) {
                                        AccountSession accountSession3 = c1sv3.A02;
                                        AuthData authData = c1sv3.A03;
                                        Object obj2 = c31361Sl3.A0f.get();
                                        if (obj2 != null) {
                                            String str3 = (String) obj2;
                                            Boolean bool = (Boolean) c31361Sl3.A0O.get();
                                            boolean zBooleanValue = bool.booleanValue();
                                            if (bool != null) {
                                                bool = (Boolean) c31361Sl3.A0N.get();
                                                boolean zBooleanValue2 = bool.booleanValue();
                                                if (bool != null) {
                                                    bool = (Boolean) c31361Sl3.A0P.get();
                                                    boolean zBooleanValue3 = bool.booleanValue();
                                                    if (bool != null) {
                                                        bool = (Boolean) c31361Sl3.A0K.get();
                                                        boolean zBooleanValue4 = bool.booleanValue();
                                                        if (bool != null) {
                                                            bool = (Boolean) c31361Sl3.A0L.get();
                                                            boolean zBooleanValue5 = bool.booleanValue();
                                                            if (bool != null) {
                                                                mqttNetworkSessionPlugin.register(c41931sY, networkSessionA01, accountSession3, authData, null, str3, zBooleanValue, zBooleanValue2, zBooleanValue3, true, zBooleanValue4, zBooleanValue5);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            C1RM.A00(bool);
                                        } else {
                                            C1RM.A00(obj2);
                                        }
                                    } else {
                                        C1RM.A00(networkSessionA01);
                                    }
                                }
                                throw C0RU.createAndThrow();
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        i3 = -60431781;
                    }
                    synchronized (C42081sr.class) {
                        try {
                            C02M.A05("MsysInfraBootstrapper.bootstrap.setup", 1375968014);
                            if (c1sv3.A07.booleanValue()) {
                                SqlUtils.disableSqliteMemoryStatus();
                            }
                            if (c1sv3.A08.booleanValue()) {
                                SqlStatementCache.enableMemoryOptimizedStatementCache(true);
                            }
                            if (!c1sv3.A0G) {
                                Stats.enableFunctionProfile(false);
                            }
                            if (!c1sv3.A0H) {
                                Stats.enableFunctionProfileBloat(false);
                            }
                            C02M.A00(633747327);
                            if (c1sv3.A0F) {
                                C1RM.A01(Execution.getExecutionContext() == 1);
                                C31891Xb.A02(c1ss2);
                                String str4 = c1sv3.A0A;
                                File file2 = new File(str4);
                                String str5 = c1sv3.A0B;
                                C4GH c4gh = c1sv3.A00;
                                QuickPerformanceLogger quickPerformanceLogger3 = c1ss2.A0G;
                                if (quickPerformanceLogger3 == null) {
                                    quickPerformanceLogger3 = null;
                                }
                                C42231tJ c42231tJ = new C42231tJ(c4gh, C1V8.A00(quickPerformanceLogger3));
                                C62312s1 c62312s1 = !c1sv3.A0E ? new C62312s1(c42231tJ, 1) : null;
                                String facebookUserID = c1sv3.A03.getFacebookUserID();
                                C42241tK c42241tKA00 = A00(context, c1sv3, c42231tJ.A00.B2G(), file2, str5);
                                boolean z3 = c1sv3.A0J;
                                C24750yX.A0G(str4, 1);
                                C02M.A05("MsysBootstrapper.SlimMailbox.DeployEarlyDatabaseConnection", -544534194);
                                c1v8.A0J();
                                boolean z4 = false;
                                if (MsysInfraNoSqliteObjectHolder.A01() != null) {
                                    z4 = true;
                                    boolean z5 = true;
                                    if (!z) {
                                        z5 = false;
                                        if (z4) {
                                            boolean z6 = true;
                                            if (!c1ss2.A01) {
                                                z6 = false;
                                                if (z4) {
                                                    boolean z7 = c1ss2.A02;
                                                    slimMailbox4.deployEarlyDatabaseConnection(facebookUserID, str4, (Database.OpenCallback) c31361Sl3.A08.get(), c42241tKA00, c62312s1, false, c1sv3.A06.A00, z2, z3, z5, z6, z7, c1ss2.A05, c1ss2.A06);
                                                    c1v8.A0I();
                                                    C02M.A00(1122093832);
                                                }
                                            }
                                        }
                                    }
                                }
                                C02M.A00(i3);
                                throw th;
                            }
                            strA01 = C31891Xb.A01(c1ss2);
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                    AbstractC31771Wi.A01 = strA01;
                    if (C42001sh.A00() == null) {
                        C42001sh.A01(context);
                    }
                    C42001sh c42001shA00 = C42001sh.A00();
                    if (c42001shA00 != null) {
                        c42001shA00.A00.edit().putBoolean("vault_enabled", false).apply();
                    }
                    C02M.A00(369012725);
                    NetworkSession networkSessionA012 = MsysInfraNoSqliteObjectHolder.A01();
                    if (networkSessionA012 != null) {
                        AccountSession accountSession4 = c1sv3.A02;
                        DatabaseHealthMonitorFatalErrorCallback databaseHealthMonitorFatalErrorCallback3 = databaseHealthMonitorFatalErrorCallback2;
                        MailboxCallback mailboxCallback2 = c62232rt;
                        final MailboxDatabaseCallbacks mailboxDatabaseCallbacks3 = mailboxDatabaseCallbacks2;
                        MailboxConfig mailboxConfig = MailboxConfig.$redex_init_class;
                        C50312Jl.A00(context);
                        String str6 = C50312Jl.A00;
                        Object obj3 = c31361Sl3.A0f.get();
                        if (obj3 != null) {
                            String str7 = (String) obj3;
                            String str8 = c1ss2.A0K;
                            Object obj4 = c31361Sl3.A03.get();
                            Object obj5 = obj4;
                            if (obj4 != null) {
                                int iIntValue2 = ((Number) obj4).intValue();
                                Object obj6 = c31361Sl3.A0M.get();
                                obj5 = obj6;
                                if (obj6 != null) {
                                    boolean zBooleanValue6 = ((Boolean) obj6).booleanValue();
                                    Object obj7 = c31361Sl3.A05.get();
                                    if (obj7 != null) {
                                        DasmConfigCreator dasmConfigCreator = (DasmConfigCreator) obj7;
                                        List list2 = (List) c31361Sl3.A0e.get();
                                        List list3 = (List) c31361Sl3.A0C.get();
                                        int iIntValue3 = ((Number) c31361Sl3.A0R.get()).intValue();
                                        Integer numValueOf2 = Integer.valueOf(iIntValue3);
                                        obj5 = numValueOf2;
                                        if (numValueOf2 != null) {
                                            Boolean bool2 = (Boolean) c31361Sl3.A0T.get();
                                            boolean zBooleanValue7 = bool2.booleanValue();
                                            obj5 = bool2;
                                            if (bool2 != null) {
                                                Boolean bool3 = (Boolean) c31361Sl3.A0B.get();
                                                boolean zBooleanValue8 = bool3.booleanValue();
                                                obj5 = bool3;
                                                if (bool3 != null) {
                                                    Boolean bool4 = (Boolean) c31361Sl3.A0D.get();
                                                    boolean zBooleanValue9 = bool4.booleanValue();
                                                    obj5 = bool4;
                                                    if (bool4 != null) {
                                                        Boolean bool5 = (Boolean) c31361Sl3.A0G.get();
                                                        boolean zBooleanValue10 = bool5.booleanValue();
                                                        obj5 = bool5;
                                                        if (bool5 != null) {
                                                            boolean zA00 = C1HP.A00(21);
                                                            Boolean bool6 = (Boolean) c31361Sl3.A0H.get();
                                                            boolean zBooleanValue11 = bool6.booleanValue();
                                                            obj5 = bool6;
                                                            if (bool6 != null) {
                                                                String str9 = c1sv3.A0A;
                                                                C24750yX.A0C(str9);
                                                                File file3 = new File(str9);
                                                                C4GH c4gh2 = c1sv3.A00;
                                                                QuickPerformanceLogger quickPerformanceLogger4 = c1ss2.A0G;
                                                                if (quickPerformanceLogger4 == null) {
                                                                    quickPerformanceLogger4 = null;
                                                                }
                                                                C42231tJ c42231tJ2 = new C42231tJ(c4gh2, C1V8.A00(quickPerformanceLogger4));
                                                                try {
                                                                    databasePath = context.getDatabasePath(AbstractC10760Rg.A0Z("msys_database_health_", c1sv3.A03.getFacebookUserID()));
                                                                    parentFile = databasePath.getParentFile();
                                                                } catch (SecurityException unused) {
                                                                    if (!(c1v8 instanceof C34M)) {
                                                                        C1V8.A00.markerPoint(53084161, "MAILBOX_HEALTH_FILE_CREATE_FAILED");
                                                                    }
                                                                    strA00 = null;
                                                                }
                                                                if (parentFile == null) {
                                                                    C1RM.A00(parentFile);
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                parentFile.mkdirs();
                                                                strA00 = C1SX.A00(databasePath);
                                                                String str10 = c1sv3.A0B;
                                                                final C50352Jq c50352Jq = new C50352Jq(c31361Sl3, c1v8, mailboxCallback2, mailboxDatabaseCallbacks3);
                                                                MailboxDatabaseCallbacks mailboxDatabaseCallbacks4 = new MailboxDatabaseCallbacks() { // from class: X.2Jr
                                                                    @Override // com.facebook.msys.mca.MailboxDatabaseCallbacks
                                                                    public void onConfig(SqliteHolder sqliteHolder, boolean z8, DatabaseConnectionSettings databaseConnectionSettings) {
                                                                        C24750yX.A0G(sqliteHolder, 0);
                                                                        C24750yX.A0G(databaseConnectionSettings, 2);
                                                                        C02M.A05("Mailbox.DatabaseCallback.onConfig", -582315692);
                                                                        try {
                                                                            MailboxDatabaseCallbacks mailboxDatabaseCallbacks5 = mailboxDatabaseCallbacks3;
                                                                            if (mailboxDatabaseCallbacks5 != null) {
                                                                                mailboxDatabaseCallbacks5.onConfig(sqliteHolder, z8, databaseConnectionSettings);
                                                                            }
                                                                            C02M.A00(-1994908343);
                                                                        } catch (Throwable th7) {
                                                                            C02M.A00(-1864722976);
                                                                            throw th7;
                                                                        }
                                                                    }

                                                                    @Override // com.facebook.msys.mca.MailboxDatabaseCallbacks
                                                                    public void onInit(SqliteHolder sqliteHolder) {
                                                                        C02M.A05("Mailbox.DatabaseCallback.onInit", -2140139985);
                                                                        c1v8.A05();
                                                                        C02M.A00(1505991319);
                                                                    }

                                                                    @Override // com.facebook.msys.mca.MailboxDatabaseCallbacks
                                                                    public void onOpenWithMailbox(boolean z8, final Mailbox mailbox, Throwable th7) {
                                                                        List list4;
                                                                        C24750yX.A0G(mailbox, 1);
                                                                        C02M.A05("Mailbox.DatabaseCallback.onOpen", 822373834);
                                                                        try {
                                                                            try {
                                                                                C50352Jq c50352Jq2 = c50352Jq;
                                                                                if (th7 == null) {
                                                                                    C1V8 c1v82 = c50352Jq2.A01;
                                                                                    c1v82.A0O(z8);
                                                                                    final C31361Sl c31361Sl4 = c50352Jq2.A00;
                                                                                    C1SV c1sv4 = c31361Sl4.A00;
                                                                                    final AuthData authData2 = c1sv4.A03;
                                                                                    C24750yX.A0C(authData2);
                                                                                    NetworkSession networkSessionA013 = MsysInfraNoSqliteObjectHolder.A01();
                                                                                    if (networkSessionA013 != null) {
                                                                                        final C31311Sg c31311Sg = (C31311Sg) c31361Sl4.A0c.get();
                                                                                        if (c31311Sg != null) {
                                                                                            boolean zAc4 = ((MobileConfigUnsafeContext) c31311Sg.A01).Ac4(36322327969680195L);
                                                                                            C30761Pn c30761Pn2 = c31311Sg.A00;
                                                                                            if (zAc4) {
                                                                                                ((Executor) c30761Pn2.A09.get()).execute(new Runnable() { // from class: X.3YG
                                                                                                    public static final String __redex_internal_original_name = "MessengerMsysMailboxConfig$36$$ExternalSyntheticLambda0";

                                                                                                    @Override // java.lang.Runnable
                                                                                                    public final void run() {
                                                                                                        C31311Sg c31311Sg2 = c31311Sg;
                                                                                                        C30761Pn.A01(c31311Sg2.A00, mailbox);
                                                                                                    }
                                                                                                });
                                                                                            } else {
                                                                                                C30761Pn.A01(c30761Pn2, mailbox);
                                                                                            }
                                                                                        }
                                                                                        C31321Sh c31321Sh = (C31321Sh) c31361Sl4.A0b.get();
                                                                                        C1SS c1ss3 = c1sv4.A01;
                                                                                        if (!c1ss3.A04 || c31321Sh == null) {
                                                                                            C2S8.A00(c31361Sl4, mailbox, authData2, networkSessionA013);
                                                                                        } else {
                                                                                            final NetworkSession networkSessionA014 = MsysInfraNoSqliteObjectHolder.A01();
                                                                                            C1RM.A00(networkSessionA014);
                                                                                            C18N.A14(c31321Sh.A00.A09).execute(new Runnable() { // from class: X.3Zh
                                                                                                public static final String __redex_internal_original_name = "MessengerMsysMailboxConfig$37$$ExternalSyntheticLambda0";

                                                                                                @Override // java.lang.Runnable
                                                                                                public final void run() {
                                                                                                    C2S8.A00(c31361Sl4, mailbox, authData2, networkSessionA014);
                                                                                                }
                                                                                            });
                                                                                        }
                                                                                        C02M.A05("MsysSync.configureSyncParams", -962755523);
                                                                                        try {
                                                                                            DisplayMetrics displayMetrics = c1ss3.A07.getResources().getDisplayMetrics();
                                                                                            int i4 = displayMetrics.widthPixels;
                                                                                            int i5 = displayMetrics.heightPixels;
                                                                                            float f = displayMetrics.density;
                                                                                            L7B l7b = C2S9.A00;
                                                                                            C2S9 c2s9 = new C2S9(new C2SA(mailbox));
                                                                                            float f2 = i4;
                                                                                            Integer numValueOf3 = Integer.valueOf((int) (f2 * 0.5f));
                                                                                            float f3 = i5;
                                                                                            Integer numValueOf4 = Integer.valueOf((int) (0.5f * f3));
                                                                                            Integer numValueOf5 = Integer.valueOf(i4);
                                                                                            Integer numValueOf6 = Integer.valueOf(i5);
                                                                                            Float fValueOf = Float.valueOf(f);
                                                                                            Integer numValueOf7 = Integer.valueOf((int) (f2 * 0.3f));
                                                                                            Integer numValueOf8 = Integer.valueOf((int) (f3 * 0.3f));
                                                                                            String strA02 = c31361Sl4.A02();
                                                                                            AbstractC63242ta abstractC63242ta4 = c31361Sl4.A0Q;
                                                                                            String str11 = (String) abstractC63242ta4.get();
                                                                                            String str12 = (String) c31361Sl4.A02.get();
                                                                                            AbstractC63242ta abstractC63242ta5 = c31361Sl4.A0V;
                                                                                            String str13 = (String) abstractC63242ta5.get();
                                                                                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c2s9.mMailboxApiHandleMetaProvider.ARm(2);
                                                                                            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                                                                                            if (!interfaceExecutorC879147rARm.CtE(new C2SB(c2s9, mailboxFutureImpl, numValueOf3, numValueOf4, numValueOf5, numValueOf6, fValueOf, numValueOf7, numValueOf8, 0, strA02, str11, str12, str13))) {
                                                                                                mailboxFutureImpl.cancel(false);
                                                                                            }
                                                                                            String strA022 = c31361Sl4.A02();
                                                                                            String str14 = (String) abstractC63242ta4.get();
                                                                                            String str15 = (String) abstractC63242ta5.get();
                                                                                            InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c2s9.mMailboxApiHandleMetaProvider.ARm(2);
                                                                                            MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                                                                                            if (!interfaceExecutorC879147rARm2.CtE(new C52002Se(c2s9, mailboxFutureImpl2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, fValueOf, numValueOf7, numValueOf8, strA022, str14, str15))) {
                                                                                                mailboxFutureImpl2.cancel(false);
                                                                                            }
                                                                                            Integer numA01 = c31361Sl4.A01();
                                                                                            Integer numA00 = c31361Sl4.A00();
                                                                                            InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = c2s9.mMailboxApiHandleMetaProvider.ARm(2);
                                                                                            MailboxFutureImpl mailboxFutureImpl3 = new MailboxFutureImpl(interfaceExecutorC879147rARm3);
                                                                                            if (!interfaceExecutorC879147rARm3.CtE(new C62962t4(1, c2s9, numA00, numA01, mailboxFutureImpl3))) {
                                                                                                mailboxFutureImpl3.cancel(false);
                                                                                            }
                                                                                            AbstractC63242ta abstractC63242ta6 = c31361Sl4.A0a;
                                                                                            if (abstractC63242ta6 != null && (list4 = (List) abstractC63242ta6.get()) != null) {
                                                                                                InterfaceExecutorC879147r interfaceExecutorC879147rARm4 = c2s9.mMailboxApiHandleMetaProvider.ARm(2);
                                                                                                MailboxFutureImpl mailboxFutureImpl4 = new MailboxFutureImpl(interfaceExecutorC879147rARm4);
                                                                                                if (!interfaceExecutorC879147rARm4.CtE(new C62942t2(2, mailboxFutureImpl4, c2s9, list4))) {
                                                                                                    mailboxFutureImpl4.cancel(false);
                                                                                                }
                                                                                            }
                                                                                            String strA023 = c31361Sl4.A02();
                                                                                            InterfaceExecutorC879147r interfaceExecutorC879147rARm5 = c2s9.mMailboxApiHandleMetaProvider.ARm(2);
                                                                                            MailboxFutureImpl mailboxFutureImpl5 = new MailboxFutureImpl(interfaceExecutorC879147rARm5);
                                                                                            if (!interfaceExecutorC879147rARm5.CtE(new C56228Ryc(c2s9, mailboxFutureImpl5, fValueOf, strA023, 0))) {
                                                                                                mailboxFutureImpl5.cancel(false);
                                                                                            }
                                                                                            String strA024 = c31361Sl4.A02();
                                                                                            InterfaceExecutorC879147r interfaceExecutorC879147rARm6 = c2s9.mMailboxApiHandleMetaProvider.ARm(2);
                                                                                            MailboxFutureImpl mailboxFutureImpl6 = new MailboxFutureImpl(interfaceExecutorC879147rARm6);
                                                                                            if (!interfaceExecutorC879147rARm6.CtE(new L71(c2s9, mailboxFutureImpl6, strA024, 0))) {
                                                                                                mailboxFutureImpl6.cancel(false);
                                                                                            }
                                                                                            String strA025 = c31361Sl4.A02();
                                                                                            InterfaceExecutorC879147r interfaceExecutorC879147rARm7 = c2s9.mMailboxApiHandleMetaProvider.ARm(2);
                                                                                            MailboxFutureImpl mailboxFutureImpl7 = new MailboxFutureImpl(interfaceExecutorC879147rARm7);
                                                                                            if (!interfaceExecutorC879147rARm7.CtE(new L71(c2s9, mailboxFutureImpl7, strA025, 1))) {
                                                                                                mailboxFutureImpl7.cancel(false);
                                                                                            }
                                                                                            QuickPerformanceLogger quickPerformanceLogger5 = c1sv4.A01.A0G;
                                                                                            if (quickPerformanceLogger5 == null) {
                                                                                                quickPerformanceLogger5 = null;
                                                                                            }
                                                                                            C1V8.A00(quickPerformanceLogger5).A03();
                                                                                            C02M.A00(688980843);
                                                                                            MailboxCallback mailboxCallback3 = (MailboxCallback) c31361Sl4.A0U.get();
                                                                                            if (mailboxCallback3 != null) {
                                                                                                C02M.A05("mailboxWillActivateCallback.onCompletion", -810440196);
                                                                                                mailboxCallback3.onCompletion(mailbox);
                                                                                                C02M.A00(334594852);
                                                                                            }
                                                                                            Boolean bool7 = (Boolean) c31361Sl4.A04.get();
                                                                                            boolean zBooleanValue12 = bool7.booleanValue();
                                                                                            if (bool7 != null) {
                                                                                                if (!zBooleanValue12) {
                                                                                                    Execution.executeOnMainContext(new C2VN(mailbox), 0, 0L, true);
                                                                                                    if (!(C1V8.A00(quickPerformanceLogger5) instanceof C34M)) {
                                                                                                        C1V8.A00.markerPoint(53084161, "FIRST_SYNC");
                                                                                                    }
                                                                                                }
                                                                                                c1v82.A01();
                                                                                                TraceLogger.endBootstrapTrace();
                                                                                                UserFlowLogger userFlowLogger2 = c1ss3.A0H;
                                                                                                if (userFlowLogger2 == null) {
                                                                                                    userFlowLogger2 = null;
                                                                                                }
                                                                                                AbstractC31671Vv.A00(userFlowLogger2).A01();
                                                                                                MailboxDatabaseCallbacks mailboxDatabaseCallbacks5 = c50352Jq2.A03;
                                                                                                if (mailboxDatabaseCallbacks5 != null) {
                                                                                                    mailboxDatabaseCallbacks5.onOpenWithMailbox(z8, mailbox, th7);
                                                                                                }
                                                                                                c50352Jq2.A02.onCompletion(mailbox);
                                                                                            } else {
                                                                                                C1RM.A00(bool7);
                                                                                            }
                                                                                        } catch (Throwable th8) {
                                                                                            C02M.A00(1051379952);
                                                                                            throw th8;
                                                                                        }
                                                                                    } else {
                                                                                        C1RM.A00(networkSessionA013);
                                                                                    }
                                                                                    throw C0RU.createAndThrow();
                                                                                }
                                                                                String message = th7.getMessage();
                                                                                if (message == null) {
                                                                                    message = "Error while client opening DB";
                                                                                }
                                                                                c50352Jq2.A01.A0N(message);
                                                                                MailboxDatabaseCallbacks mailboxDatabaseCallbacks6 = c50352Jq2.A03;
                                                                                if (mailboxDatabaseCallbacks6 == null) {
                                                                                    throw C18N.A0r(AbstractC10760Rg.A1C("Open MSYS database failed:", th7), th7);
                                                                                }
                                                                                mailboxDatabaseCallbacks6.onOpenWithMailbox(z8, mailbox, th7);
                                                                                C02M.A00(-159289936);
                                                                            } catch (Exception e2) {
                                                                                C18960nH.A0H("MsysDatabase", "Exception when handling onOpen", e2);
                                                                                throw e2;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            C02M.A00(393181919);
                                                                            throw th9;
                                                                        }
                                                                    }

                                                                    @Override // com.facebook.msys.mca.MailboxDatabaseCallbacks
                                                                    public void onOpenWithMessageSyncService(boolean z8, MessageSyncService messageSyncService, Throwable th7) {
                                                                        C24750yX.A0G(messageSyncService, 1);
                                                                        C02M.A05("MessageSyncService.DatabaseCallback.onOpen", 24366470);
                                                                        try {
                                                                            try {
                                                                                C50352Jq c50352Jq2 = c50352Jq;
                                                                                if (th7 == null) {
                                                                                    throw AnonymousClass001.A0R("setStateActive");
                                                                                }
                                                                                MailboxDatabaseCallbacks mailboxDatabaseCallbacks5 = c50352Jq2.A03;
                                                                                if (mailboxDatabaseCallbacks5 == null) {
                                                                                    throw C18N.A0r(AbstractC10760Rg.A1C("Open MSYS database failed:", th7), th7);
                                                                                }
                                                                                mailboxDatabaseCallbacks5.onOpenWithMessageSyncService(z8, messageSyncService, th7);
                                                                                C02M.A00(261994390);
                                                                            } catch (Exception e2) {
                                                                                C18960nH.A0H("MsysDatabase", "Exception when handling onOpenWithMessageSyncService", e2);
                                                                                throw e2;
                                                                            }
                                                                        } catch (Throwable th8) {
                                                                            C02M.A00(1564064006);
                                                                            throw th8;
                                                                        }
                                                                    }
                                                                };
                                                                DatabaseConfig databaseConfig = DatabaseConfig.$redex_init_class;
                                                                Map map2 = c1sv3.A06.A00;
                                                                boolean zBooleanValue12 = c1sv3.A09.booleanValue();
                                                                Object obj8 = c31361Sl3.A0J.get();
                                                                obj5 = obj8;
                                                                if (obj8 != null) {
                                                                    boolean zBooleanValue13 = ((Boolean) obj8).booleanValue();
                                                                    Object obj9 = c31361Sl3.A0E.get();
                                                                    obj5 = obj9;
                                                                    if (obj9 != null) {
                                                                        boolean zBooleanValue14 = ((Boolean) obj9).booleanValue();
                                                                        boolean z8 = z2;
                                                                        boolean z9 = c1sv3.A0J;
                                                                        C4GH c4gh3 = c42231tJ2.A00;
                                                                        DatabaseConfig databaseConfig2 = new DatabaseConfig(str9, strA00, map2, databaseHealthMonitorFatalErrorCallback3, mailboxDatabaseCallbacks4, false, false, zBooleanValue12, zBooleanValue13, zBooleanValue14, z8, z9, 0, -1, A00(context, c1sv3, c4gh3.B5H(), file3, str10), A00(context, c1sv3, c4gh3.B2G(), file3, str10), new C62312s1(c42231tJ2, 1), c4gh3.BOE());
                                                                        File cacheDir = context.getCacheDir();
                                                                        C24750yX.A0C(cacheDir);
                                                                        MailboxMessengerMediaSendManagerConfig mailboxMessengerMediaSendManagerConfig = MailboxMessengerMediaSendManagerConfig.$redex_init_class;
                                                                        MailboxConfig mailboxConfig2 = new MailboxConfig(slimMailbox4, accountSession4, networkSessionA012, str6, str7, str8, 0, false, 2, 0, false, 500L, true, 500L, 0, false, 500L, 2, 0, false, iIntValue2, zBooleanValue6, dasmConfigCreator, list2, list3, null, false, iIntValue3, false, zBooleanValue7, false, false, zBooleanValue8, zBooleanValue9, zBooleanValue10, false, zA00, zBooleanValue11, databaseConfig2, new MailboxMessengerMediaSendManagerConfig(C1SX.A00(cacheDir), C1SX.A00(cacheDir), 262144000, 262144000, null), -1, (String) c31361Sl3.A0V.get());
                                                                        Runnable runnable2 = (Runnable) c31361Sl3.A0Z.get();
                                                                        if (runnable2 != null) {
                                                                            runnable2.run();
                                                                        }
                                                                        c1v8.A0A();
                                                                        C02M.A05("MsysDatabase.registerDatabaseTableToProcedureNameMappings", -1459923271);
                                                                        try {
                                                                            InterfaceC75883dq interfaceC75883dq = (InterfaceC75883dq) c31361Sl3.A0A.get();
                                                                            if (interfaceC75883dq != null) {
                                                                                interfaceC75883dq.registerMappings();
                                                                            }
                                                                            C02M.A00(-251466710);
                                                                            c1v8.A09();
                                                                            if (c31361Sl3.A09.get() != null) {
                                                                                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                                                                C24750yX.A0C(contextA00);
                                                                                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                                                                FbUserSession fbUserSession2 = C19p.A07;
                                                                                C1BN.A06(interfaceC90234Iy);
                                                                                final boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322439638043522L);
                                                                                Execution.executeOnUtilityContext(new AbstractRunnableC50869Og6() { // from class: X.2Ml
                                                                                    public static final String __redex_internal_original_name = "DolphinDatabaseTableRelatedKeysMapRegisterer$register$1";

                                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                                    {
                                                                                        super("registerRelatedKeysMap");
                                                                                    }

                                                                                    @Override // java.lang.Runnable
                                                                                    public void run() {
                                                                                        boolean z10 = zAc4;
                                                                                        List list4 = C50862Mh.A00;
                                                                                        List listA0e = list4;
                                                                                        if (z10) {
                                                                                            listA0e = AbstractC12100Xa.A0e(C50862Mh.A01, list4);
                                                                                        }
                                                                                        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA0e, 10));
                                                                                        Iterator it = listA0e.iterator();
                                                                                        while (it.hasNext()) {
                                                                                            arrayList.add(((C61662qv) it.next()).A02);
                                                                                        }
                                                                                        ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(listA0e, 10));
                                                                                        Iterator it2 = listA0e.iterator();
                                                                                        while (it2.hasNext()) {
                                                                                            arrayList2.add(Integer.valueOf(((C61662qv) it2.next()).A00));
                                                                                        }
                                                                                        ArrayList arrayList3 = new ArrayList(AnonymousClass177.A1Q(listA0e, 10));
                                                                                        Iterator it3 = listA0e.iterator();
                                                                                        while (it3.hasNext()) {
                                                                                            arrayList3.add(((C61662qv) it3.next()).A01);
                                                                                        }
                                                                                        DatabaseMonitor.registerRelatedKeysMap(arrayList, arrayList2, arrayList3);
                                                                                        ArrayList arrayListA0e = AbstractC12100Xa.A0e(C50862Mh.A01, list4);
                                                                                        ArrayList arrayList4 = new ArrayList(AnonymousClass177.A1Q(arrayListA0e, 10));
                                                                                        Iterator it4 = arrayListA0e.iterator();
                                                                                        while (it4.hasNext()) {
                                                                                            arrayList4.add(((C61662qv) it4.next()).A02);
                                                                                        }
                                                                                        MCAMailboxOrcaSlimMCFBridgejniDispatcher.m463xa5afa32f(arrayList4);
                                                                                    }
                                                                                }, 0, 0L, true);
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    c1v8.A08();
                                                                                    Mailbox mailbox = Mailbox.$redex_init_class;
                                                                                    Object obj10 = c31361Sl3.A01.get();
                                                                                    if (obj10 == null) {
                                                                                        C1RM.A00(obj10);
                                                                                        throw C0RU.createAndThrow();
                                                                                    }
                                                                                    new Mailbox(slimMailbox4, ((Boolean) obj10).booleanValue(), mailboxConfig2);
                                                                                    c1v8.A06();
                                                                                    Runnable runnable3 = (Runnable) c31361Sl3.A0X.get();
                                                                                    if (runnable3 != null) {
                                                                                        runnable3.run();
                                                                                    }
                                                                                    C02M.A00(-698970269);
                                                                                    return;
                                                                                } catch (Throwable th7) {
                                                                                    th = th7;
                                                                                    i3 = -19228227;
                                                                                }
                                                                            } catch (RuntimeException e2) {
                                                                                c1v8.A0N(AnonymousClass001.A0X(e2));
                                                                                UserFlowLogger userFlowLogger2 = c1ss2.A0H;
                                                                                if (userFlowLogger2 == null) {
                                                                                    userFlowLogger2 = null;
                                                                                }
                                                                                AbstractC31671Vv abstractC31671VvA00 = AbstractC31671Vv.A00(userFlowLogger2);
                                                                                String message = e2.getMessage();
                                                                                if (message == null) {
                                                                                    message = "MsysDatabase initialization failed.";
                                                                                }
                                                                                if (!(abstractC31671VvA00 instanceof C34L)) {
                                                                                    C31681Vw c31681Vw = (C31681Vw) abstractC31671VvA00;
                                                                                    c31681Vw.A00.flowEndFail(((AbstractC31671Vv) c31681Vw).A00, message, null);
                                                                                    ((AbstractC31671Vv) c31681Vw).A00 = 0L;
                                                                                }
                                                                                throw e2;
                                                                            }
                                                                        } catch (Throwable th8) {
                                                                            th = th8;
                                                                            i3 = -328718247;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        C1RM.A00(obj5);
                                    } else {
                                        C1RM.A00(obj7);
                                    }
                                } else {
                                    C1RM.A00(obj5);
                                }
                            }
                        } else {
                            C1RM.A00(obj3);
                        }
                    } else {
                        C1RM.A00(networkSessionA012);
                    }
                    throw C0RU.createAndThrow();
                }
            }, 0, 0L, false);
            return slimMailbox;
        }
    }

    public static void A01(C31381Sn c31381Sn) {
        int i;
        C3B6[] c3b6Arr;
        synchronized (c31381Sn) {
            C0OO.A02(C18O.A1W(c31381Sn.A04.A00(C0RG.A0Y), EnumC31401Sp.A02), "clean_up_ready can only result in destroyed phase");
            c31381Sn.A03 = null;
            c31381Sn.A01 = null;
            ConcurrentLinkedQueue concurrentLinkedQueue = c31381Sn.A06;
            c3b6Arr = (C3B6[]) concurrentLinkedQueue.toArray(new C3B6[0]);
            concurrentLinkedQueue.clear();
        }
        synchronized (c31381Sn) {
            C2U9 c2u9 = c31381Sn.A00;
            if (c2u9 != null) {
                C2U6 c2u6 = c2u9.A00.A00;
                C18N.A19();
                C1YE c1ye = c2u6.A00;
                c1ye.A05("msys.config.flipper.FlipperPluginInterfaceSpec", "maybeDisconnectFlipperPlugin");
                c1ye.A00();
                c31381Sn.A00 = null;
            }
        }
        C31361Sl c31361Sl = c31381Sn.A05;
        C24750yX.A0G(c31361Sl, 0);
        C1SV c1sv = c31361Sl.A00;
        QuickPerformanceLogger quickPerformanceLogger = c1sv.A01.A0G;
        if (quickPerformanceLogger == null) {
            quickPerformanceLogger = null;
        }
        if (C1V8.A00(quickPerformanceLogger) instanceof C1VA) {
            C1V8.A00.markerPoint(53084161, "CLEAN_UP_START");
        }
        NetworkSession networkSessionA01 = MsysInfraNoSqliteObjectHolder.A01();
        AccountSession accountSession = c1sv.A02;
        if (networkSessionA01 != null) {
            C31311Sg c31311Sg = (C31311Sg) c31361Sl.A0c.get();
            if (c31311Sg != null) {
                C30761Pn c30761Pn = c31311Sg.A00;
                AuthData authData = accountSession.getAuthData();
                C33161bP c33161bP = (C33161bP) c30761Pn.A06.get();
                synchronized (c33161bP) {
                    C24750yX.A0G(authData, 2);
                    try {
                        C02M.A05("DGWNSPUnregister", -243740589);
                        c33161bP.A00.unregister(networkSessionA01, authData);
                        C02M.A00(1946701766);
                    } catch (Throwable th) {
                        C02M.A00(307877754);
                        throw th;
                    }
                }
                ((OhaiPlugin) C272118f.A01(66108)).unregister(networkSessionA01);
            }
            if (c31361Sl.A0W.get() != null) {
                MqttNetworkSessionPlugin.get().unregister(accountSession, networkSessionA01);
            }
        }
        String str = AbstractC31771Wi.A01;
        if (str != null) {
            boolean z = c1sv.A01.A03;
            synchronized (MsysInfraNoSqliteObjectHolder.class) {
                if (!z) {
                    MsysInfraNoSqliteObjectHolder msysInfraNoSqliteObjectHolder = MsysInfraNoSqliteObjectHolder.A03;
                    HashSet hashSet = msysInfraNoSqliteObjectHolder.A00;
                    if (hashSet.contains(str) && hashSet.size() > 1) {
                        hashSet.remove(str);
                    } else if (hashSet.contains(str)) {
                        if (msysInfraNoSqliteObjectHolder.A02 != null) {
                            msysInfraNoSqliteObjectHolder.A02.dispose();
                        }
                        hashSet.clear();
                        msysInfraNoSqliteObjectHolder.A02 = null;
                        msysInfraNoSqliteObjectHolder.A01 = null;
                    }
                }
            }
        }
        if (C1V8.A00(quickPerformanceLogger) instanceof C1VA) {
            C1V8.A00.markerPoint(53084161, "CLEAN_UP_COMPLETE");
            C1V8.A03.decrementAndGet();
        }
        synchronized (C3FK.class) {
            if (C3FK.A00 == null) {
                C3FK.A00 = new C3FK();
            }
        }
        String str2 = c1sv.A0A;
        if (quickPerformanceLogger != null) {
            MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(53086316);
            markerEditorWithMarker.annotate("db_file_exist_at_end", str2 != null ? AnonymousClass001.A1V(str2) : false);
            markerEditorWithMarker.markerEditingCompleted();
            quickPerformanceLogger.markerEnd(53086316, (short) 2);
        }
        for (C3B6 c3b6 : c3b6Arr) {
            MailboxCallback mailboxCallback = c3b6.A00;
            if (mailboxCallback != null) {
                mailboxCallback.onCompletion(null);
            }
        }
    }

    public static void A02(C31381Sn c31381Sn) {
        Mailbox mailbox;
        C3B6 c3b6;
        synchronized (c31381Sn) {
            mailbox = c31381Sn.A01;
            c3b6 = (C3B6) c31381Sn.A06.peek();
        }
        if (mailbox == null) {
            C18960nH.A0M("LazyMailbox", "Mailbox is null, no shutdown has occurred for %s", AnonymousClass001.A0T("Shutdown skipped"), c31381Sn.A05.A00.A04);
            A01(c31381Sn);
            return;
        }
        C0OO.A00(c3b6);
        int iIntValue = c3b6.A01.intValue();
        synchronized (C3FK.class) {
            if (C3FK.A00 == null) {
                C3FK.A00 = new C3FK();
            }
        }
        C1SV c1sv = c31381Sn.A05.A00;
        QuickPerformanceLogger quickPerformanceLogger = c1sv.A01.A0G;
        if (quickPerformanceLogger == null) {
            quickPerformanceLogger = null;
        }
        String str = c1sv.A0A;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(53086316);
            MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(53086316);
            markerEditorWithMarker.annotate("bootstrapper_ver", 3);
            markerEditorWithMarker.annotate("mailbox_ver", 3);
            markerEditorWithMarker.annotate("cleanup_type", iIntValue);
            markerEditorWithMarker.annotate("db_file_exist_at_start", str != null ? AnonymousClass001.A1V(str) : false);
            markerEditorWithMarker.markerEditingCompleted();
        }
        Execution.executeOnMainContext(new C34W(c31381Sn, iIntValue), 0, 0L, false);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r16v0 X.1Sn) */
    public static synchronized void A03(C31381Sn c31381Sn, Mailbox mailbox) {
        long j;
        int i;
        C1YE c1ye;
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        TTRCMsysListeners tTRCMsysListeners;
        synchronized (c31381Sn) {
            C68493Ai c68493Ai = c31381Sn.A02;
            if (c68493Ai == null) {
                C3GF c3gf = (C3GF) C1Y5.A00("com_facebook_msys_config_plugins_interfaces_mpl_TTRCPluginInterfaceSpec", "TTRCMPL", C18N.A1Z());
                c68493Ai = new C68493Ai();
                c68493Ai.A00 = c3gf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c31381Sn.A02 = c68493Ai;
            }
            Context context = c31381Sn.A05.A00.A01.A07;
            C3BI c3bi = c68493Ai.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye2 = c3bi.A01;
            c1ye2.A05("msys.config.mpl.TTRCPluginInterfaceSpec", "maybeInitializeMPLTTRCListener");
            try {
                if (c3bi.A02 == null) {
                    try {
                        atomicIntegerA15.getAndIncrement();
                        c1ye = c3bi.A01;
                        c1ye.A02("msys.config.mpl.impl.MPLTTRCPluginImpl");
                        try {
                            C4H2 c4h2 = c3bi.A00;
                            if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.msys.config.plugins.mpl.MPLTTRCKillSwitch")) == null) {
                                int i2 = C1Y5.A00;
                                int i3 = C3AG.A00;
                                if (i3 != i2 || (bool = C3AG.A01) == null) {
                                    if (C3AG.A01 == null || i3 != i2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A03("msys.config.mpl.MPLTTRCKillSwitch");
                                        try {
                                            try {
                                                C3AG.A01 = true;
                                                C3AG.A00 = i2;
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } finally {
                                            c1ye.A01();
                                        }
                                    }
                                    zBooleanValue = C3AG.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            } else {
                                zBooleanValue = boolBZU.booleanValue();
                            }
                            c3bi.A02 = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                            C18P.A17(c1ye);
                        } catch (Exception e2) {
                            c3bi.A02 = C1Y5.A03;
                            throw e2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                if (c3bi.A02 != C1Y5.A03) {
                    try {
                        atomicIntegerA15.getAndIncrement();
                        c1ye2.A04("msys.config.mpl.impl.MPLTTRCPluginImpl", "maybeInitializeMPLTTRCListener");
                        try {
                            synchronized (MPLTTRCPluginImpl.class) {
                                C1ZY c1zy = (C1ZY) C272118f.A01(67822);
                                FbUserSession fbUserSessionA04 = C1BN.A04(context);
                                ArrayList arrayListA00 = AbstractC32721aZ.A00();
                                C24750yX.A0G(fbUserSessionA04, 0);
                                if (c1zy.ttrcListener != null && mailbox.getNotificationCenter() != null && (tTRCMsysListeners = c1zy.ttrcListener) != null) {
                                    NotificationCenter notificationCenter = mailbox.getNotificationCenter();
                                    C24750yX.A0C(notificationCenter);
                                    AccountSession accountSession = mailbox.getAccountSession();
                                    C24750yX.A0C(accountSession);
                                    tTRCMsysListeners.mNativeHolder = TTRCMsysListeners.initNativeHolder(arrayListA00);
                                    TTRCMsysListeners.registerNotificationCenter(notificationCenter, accountSession, true, false, false, 0L, false, false, false);
                                }
                            }
                            C18P.A18(c1ye2);
                        } catch (Exception e3) {
                            throw e3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
            } finally {
                c1ye2.A00();
            }
        }
    }

    @Override // p000X.C4GJ
    public String A04() {
        EnumC31401Sp enumC31401Sp;
        C31391So c31391So = this.A04;
        synchronized (c31391So) {
            enumC31401Sp = c31391So.A00;
        }
        return enumC31401Sp.toString();
    }

    @Override // p000X.C4GJ
    public boolean A05() {
        EnumC31401Sp enumC31401Sp;
        C31391So c31391So = this.A04;
        synchronized (c31391So) {
            enumC31401Sp = c31391So.A00;
        }
        return enumC31401Sp == EnumC31401Sp.A07;
    }

    @Override // p000X.C4GJ
    public boolean A06(MailboxCallback mailboxCallback) {
        return A07(mailboxCallback);
    }

    @Override // p000X.C4GJ
    public boolean A07(MailboxCallback mailboxCallback) {
        SlimMailbox slimMailboxA00 = A00(this, null, 1);
        if (slimMailboxA00 == null) {
            return false;
        }
        mailboxCallback.onCompletion(slimMailboxA00);
        return true;
    }

    @Override // p000X.C4GJ
    public boolean A08(MailboxCallback mailboxCallback) {
        int executionContext = Execution.getExecutionContext();
        Object obj = this.A05.A01.get();
        if (obj == null) {
            C1RM.A00(obj);
            throw C0RU.createAndThrow();
        }
        if (!((Boolean) obj).booleanValue() || executionContext == 0) {
            executionContext = 1;
        }
        return A00(this, mailboxCallback, executionContext) != null;
    }

    @Override // p000X.C4GJ
    public boolean A09(MailboxCallback mailboxCallback) {
        return A00(this, mailboxCallback, 1) != null;
    }

    public void A0A(MailboxCallback mailboxCallback, int i) {
        synchronized (this) {
            EnumC31401Sp enumC31401SpA00 = this.A04.A00(C0RG.A0N);
            int[] iArr = C1V5.A00;
            int iOrdinal = enumC31401SpA00.ordinal();
            int i2 = iArr[iOrdinal];
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = this.A06;
                    Integer numValueOf = Integer.valueOf(i);
                    C3B6 c3b6 = new C3B6();
                    c3b6.A01 = numValueOf;
                    c3b6.A00 = mailboxCallback;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    concurrentLinkedQueue.add(c3b6);
                    return;
                }
                if (i2 != 4) {
                    throw C18P.A0d(enumC31401SpA00, "calling CLEAN_UP must not return ", AnonymousClass001.A0k());
                }
                ConcurrentLinkedQueue concurrentLinkedQueue2 = this.A06;
                C0OO.A02(concurrentLinkedQueue2.isEmpty(), "The queue must be empty because the only way to get here is from the READY phase");
                Integer numValueOf2 = Integer.valueOf(i);
                C3B6 c3b62 = new C3B6();
                c3b62.A01 = numValueOf2;
                c3b62.A00 = mailboxCallback;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                concurrentLinkedQueue2.add(c3b62);
            }
            int i3 = iArr[iOrdinal];
            if (i3 == 1) {
                mailboxCallback.onCompletion(null);
            } else {
                if (i3 != 4) {
                    throw C18P.A0d(enumC31401SpA00, "Unsynchronized CLEAN_UP code does not exist for ", AnonymousClass001.A0k());
                }
                A02(this);
            }
        }
    }
}

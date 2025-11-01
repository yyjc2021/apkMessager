package p000X;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.os.PersistableBundle;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import com.facebook.media.attachment.Kaleidoscope;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4rC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC102864rC implements Runnable {
    public int A00 = 0;
    public final Context A01;
    public final C101914pP A02;
    public final C4rA A03;
    public static final String __redex_internal_original_name = "ForceStopRunnable";
    public static final String A04 = C101804pE.A00(__redex_internal_original_name);
    public static final long A05 = TimeUnit.DAYS.toMillis(3650);

    public RunnableC102864rC(Context context, C101914pP workManager) {
        this.A01 = context.getApplicationContext();
        this.A02 = workManager;
        this.A03 = workManager.A05;
    }

    public static void A00(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long jCurrentTimeMillis = System.currentTimeMillis() + A05;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x02de, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x02df, code lost:
    
        p000X.C79B.A01(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02e2, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0157, code lost:
    
        p000X.C101804pE.A01();
        r17 = true;
        r8.A0A();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x015f, code lost:
    
        r13 = r8.A0M();
        r12 = r10.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x016b, code lost:
    
        if (r12.hasNext() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x016d, code lost:
    
        r13.BiW((java.lang.String) r12.next(), -1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0179, code lost:
    
        r8.A0B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x017c, code lost:
    
        p000X.C79B.A01(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02d4 A[Catch: SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException -> 0x02e3, SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException -> 0x02e3, SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException -> 0x02e3, SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException -> 0x02e3, SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException -> 0x02e3, SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException -> 0x02e3, SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException -> 0x02e3, SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException -> 0x02e3, all -> 0x033c, TryCatch #2 {SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException -> 0x02e3, blocks: (B:27:0x00d6, B:29:0x00f9, B:30:0x00fd, B:33:0x0107, B:35:0x010d, B:36:0x0111, B:38:0x0117, B:40:0x0125, B:40:0x0125, B:40:0x0125, B:40:0x0125, B:40:0x0125, B:40:0x0125, B:40:0x0125, B:40:0x0125, B:42:0x012b, B:42:0x012b, B:42:0x012b, B:42:0x012b, B:42:0x012b, B:42:0x012b, B:42:0x012b, B:42:0x012b, B:43:0x0137, B:43:0x0137, B:43:0x0137, B:43:0x0137, B:43:0x0137, B:43:0x0137, B:43:0x0137, B:43:0x0137, B:44:0x013b, B:44:0x013b, B:44:0x013b, B:44:0x013b, B:44:0x013b, B:44:0x013b, B:44:0x013b, B:44:0x013b, B:45:0x0143, B:45:0x0143, B:45:0x0143, B:45:0x0143, B:45:0x0143, B:45:0x0143, B:45:0x0143, B:45:0x0143, B:46:0x0147, B:46:0x0147, B:46:0x0147, B:46:0x0147, B:46:0x0147, B:46:0x0147, B:46:0x0147, B:46:0x0147, B:48:0x014d, B:48:0x014d, B:48:0x014d, B:48:0x014d, B:48:0x014d, B:48:0x014d, B:48:0x014d, B:48:0x014d, B:50:0x0157, B:50:0x0157, B:50:0x0157, B:50:0x0157, B:50:0x0157, B:50:0x0157, B:50:0x0157, B:50:0x0157, B:56:0x017c, B:56:0x017c, B:56:0x017c, B:56:0x017c, B:56:0x017c, B:56:0x017c, B:56:0x017c, B:56:0x017c, B:111:0x02df, B:111:0x02df, B:111:0x02df, B:111:0x02df, B:111:0x02df, B:111:0x02df, B:111:0x02df, B:111:0x02df, B:112:0x02e2, B:112:0x02e2, B:112:0x02e2, B:112:0x02e2, B:112:0x02e2, B:112:0x02e2, B:112:0x02e2, B:112:0x02e2, B:57:0x017f, B:57:0x017f, B:57:0x017f, B:57:0x017f, B:57:0x017f, B:57:0x017f, B:57:0x017f, B:57:0x017f, B:68:0x01d8, B:68:0x01d8, B:68:0x01d8, B:68:0x01d8, B:68:0x01d8, B:68:0x01d8, B:68:0x01d8, B:68:0x01d8, B:72:0x01e1, B:72:0x01e1, B:72:0x01e1, B:72:0x01e1, B:72:0x01e1, B:72:0x01e1, B:72:0x01e1, B:72:0x01e1, B:74:0x01fe, B:74:0x01fe, B:74:0x01fe, B:74:0x01fe, B:74:0x01fe, B:74:0x01fe, B:74:0x01fe, B:74:0x01fe, B:76:0x0208, B:76:0x0208, B:76:0x0208, B:76:0x0208, B:76:0x0208, B:76:0x0208, B:76:0x0208, B:76:0x0208, B:77:0x0217, B:77:0x0217, B:77:0x0217, B:77:0x0217, B:77:0x0217, B:77:0x0217, B:77:0x0217, B:77:0x0217, B:79:0x0223, B:79:0x0223, B:79:0x0223, B:79:0x0223, B:79:0x0223, B:79:0x0223, B:79:0x0223, B:79:0x0223, B:82:0x022d, B:82:0x022d, B:82:0x022d, B:82:0x022d, B:82:0x022d, B:82:0x022d, B:82:0x022d, B:82:0x022d, B:85:0x024c, B:85:0x024c, B:85:0x024c, B:85:0x024c, B:85:0x024c, B:85:0x024c, B:85:0x024c, B:85:0x024c, B:86:0x024f, B:86:0x024f, B:86:0x024f, B:86:0x024f, B:86:0x024f, B:86:0x024f, B:86:0x024f, B:86:0x024f, B:88:0x025f, B:88:0x025f, B:88:0x025f, B:88:0x025f, B:88:0x025f, B:88:0x025f, B:88:0x025f, B:88:0x025f, B:90:0x0265, B:90:0x0265, B:90:0x0265, B:90:0x0265, B:90:0x0265, B:90:0x0265, B:90:0x0265, B:90:0x0265, B:92:0x0281, B:92:0x0281, B:92:0x0281, B:92:0x0281, B:92:0x0281, B:92:0x0281, B:92:0x0281, B:92:0x0281, B:95:0x0289, B:95:0x0289, B:95:0x0289, B:95:0x0289, B:95:0x0289, B:95:0x0289, B:95:0x0289, B:95:0x0289, B:97:0x028f, B:97:0x028f, B:97:0x028f, B:97:0x028f, B:97:0x028f, B:97:0x028f, B:97:0x028f, B:97:0x028f, B:99:0x029d, B:99:0x029d, B:99:0x029d, B:99:0x029d, B:99:0x029d, B:99:0x029d, B:99:0x029d, B:99:0x029d, B:107:0x02b8, B:107:0x02b8, B:107:0x02b8, B:107:0x02b8, B:107:0x02b8, B:107:0x02b8, B:107:0x02b8, B:107:0x02b8, B:102:0x02a6, B:102:0x02a6, B:102:0x02a6, B:102:0x02a6, B:102:0x02a6, B:102:0x02a6, B:102:0x02a6, B:102:0x02a6, B:109:0x02d4, B:109:0x02d4, B:109:0x02d4, B:109:0x02d4, B:109:0x02d4, B:109:0x02d4, B:109:0x02d4, B:109:0x02d4, B:104:0x02ab, B:104:0x02ab, B:104:0x02ab, B:104:0x02ab, B:104:0x02ab, B:104:0x02ab, B:104:0x02ab, B:104:0x02ab, B:106:0x02b0, B:106:0x02b0, B:106:0x02b0, B:106:0x02b0, B:106:0x02b0, B:106:0x02b0, B:106:0x02b0, B:106:0x02b0), top: B:140:0x00d6, outer: #5 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        IllegalStateException illegalStateException;
        C0U1 c0u1;
        boolean z;
        C103704t5 c103704t5;
        int i;
        PendingIntent broadcast;
        try {
            C101914pP c101914pP = this.A02;
            C101944pS c101944pS = c101914pP.A02;
            if (!TextUtils.isEmpty(c101944pS.A06)) {
                boolean zA00 = AbstractC102884rE.A00(this.A01, c101944pS);
                C101804pE.A01();
                if (zA00) {
                }
                c101914pP.A06();
            }
            C101804pE.A01();
            while (true) {
                try {
                    Context context = this.A01;
                    C24750yX.A0G(context, 0);
                    File databasePath = context.getDatabasePath("androidx.work.workdb");
                    C24750yX.A0C(databasePath);
                    if (databasePath.exists()) {
                        C101804pE.A01();
                        File databasePath2 = context.getDatabasePath("androidx.work.workdb");
                        C24750yX.A0C(databasePath2);
                        File noBackupFilesDir = context.getNoBackupFilesDir();
                        C24750yX.A0C(noBackupFilesDir);
                        File fileA0F = AnonymousClass001.A0F(noBackupFilesDir, "androidx.work.workdb");
                        String[] strArr = C7WP.A01;
                        int iA00 = C03S.A00(3);
                        if (iA00 < 16) {
                            iA00 = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
                        int i2 = 0;
                        do {
                            String str = strArr[i2];
                            C03R c03rA17 = C18N.A17(AnonymousClass001.A0G(AbstractC10760Rg.A0Z(databasePath2.getPath(), str)), AnonymousClass001.A0G(AbstractC10760Rg.A0Z(fileA0F.getPath(), str)));
                            linkedHashMap.put(c03rA17.first, c03rA17.second);
                            i2++;
                        } while (i2 < 3);
                        Iterator itA12 = AnonymousClass001.A12(C05A.A0B(linkedHashMap, C18N.A17(databasePath2, fileA0F)));
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            File file = (File) entryA13.getKey();
                            File file2 = (File) entryA13.getValue();
                            if (file.exists()) {
                                if (file2.exists()) {
                                    C101804pE.A01();
                                    Log.w(C7WP.A00, AnonymousClass001.A0Z(file2, "Over-writing contents of ", AnonymousClass001.A0k()));
                                }
                                file.renameTo(file2);
                                C101804pE.A01();
                            }
                        }
                    }
                    C101804pE.A01();
                    String str2 = A04;
                    try {
                        WorkDatabase workDatabase = c101914pP.A04;
                        JobScheduler jobSchedulerA00 = AbstractC102724qr.A00(context);
                        ArrayList arrayListA00 = C102714qq.A00(jobSchedulerA00, context);
                        List list = (List) DBUtil__DBUtil_androidKt.A02(((C102914rH) workDatabase.A0J()).A01, new L7W(2), true, false);
                        boolean z2 = false;
                        HashSet hashSet = new HashSet(arrayListA00 != null ? arrayListA00.size() : 0);
                        if (arrayListA00 != null && !arrayListA00.isEmpty()) {
                            Iterator it = arrayListA00.iterator();
                            while (it.hasNext()) {
                                JobInfo jobInfo = (JobInfo) it.next();
                                PersistableBundle extras = jobInfo.getExtras();
                                if (extras != null) {
                                    if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                                        extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0);
                                        String string = extras.getString("EXTRA_WORK_SPEC_ID");
                                        C24750yX.A0G(string, 1);
                                        hashSet.add(string);
                                    }
                                }
                                C102714qq.A01(jobSchedulerA00, jobInfo.getId());
                            }
                        }
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (!hashSet.contains(it2.next())) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        InterfaceC102504qV interfaceC102504qVA0M = workDatabase.A0M();
                        InterfaceC102554qa interfaceC102554qaA0L = workDatabase.A0L();
                        workDatabase.A0A();
                        List<C101824pG> list2 = (List) DBUtil__DBUtil_androidKt.A02(((C102894rF) interfaceC102504qVA0M).A02, new C56248Ryx(3), true, false);
                        if (list2 == null || list2.isEmpty()) {
                            z = false;
                        } else {
                            z = true;
                            for (C101824pG c101824pG : list2) {
                                EnumC101844pI enumC101844pI = EnumC101844pI.ENQUEUED;
                                String str3 = c101824pG.A0N;
                                interfaceC102504qVA0M.D4t(enumC101844pI, str3);
                                interfaceC102504qVA0M.D4v(str3, -512);
                                interfaceC102504qVA0M.BiW(str3, -1L);
                            }
                        }
                        DBUtil__DBUtil_androidKt.A02(((C103184s5) interfaceC102554qaA0L).A01, new L7W(3), false, true);
                        workDatabase.A0B();
                        boolean z3 = z || z2;
                        C4rA c4rA = c101914pP.A05;
                        Long l = (Long) DBUtil__DBUtil_androidKt.A02(((C103304sH) c4rA.A00.A0I()).A01, new L7X("reschedule_needed", 2), true, false);
                        if (l == null || l.longValue() != 1) {
                            try {
                                i = Build.VERSION.SDK_INT;
                                int i3 = Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION;
                                if (i >= 31) {
                                    i3 = 570425344;
                                }
                                Intent intent = new Intent();
                                intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                                intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                                broadcast = PendingIntent.getBroadcast(context, -1, intent, i3);
                            } catch (IllegalArgumentException | SecurityException e) {
                                C101804pE.A01();
                                Log.w(str2, "Ignoring exception", e);
                            }
                            if (i >= 30) {
                                if (broadcast != null) {
                                    broadcast.cancel();
                                }
                                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                                    Long l2 = (Long) DBUtil__DBUtil_androidKt.A02(((C103304sH) this.A03.A00.A0I()).A01, new L7X("last_force_stop_ms", 2), true, false);
                                    long jLongValue = l2 != null ? l2.longValue() : 0L;
                                    for (int i4 = 0; i4 < historicalProcessExitReasons.size(); i4++) {
                                        ApplicationExitInfo applicationExitInfo = historicalProcessExitReasons.get(i4);
                                        if (applicationExitInfo.getReason() == 10 && applicationExitInfo.getTimestamp() >= jLongValue) {
                                            C101804pE.A01();
                                            c101914pP.A07();
                                            c4rA = this.A03;
                                            c103704t5 = new C103704t5("last_force_stop_ms", Long.valueOf(System.currentTimeMillis()));
                                        }
                                    }
                                }
                                if (z3) {
                                    C101804pE.A01();
                                    AbstractC103644sy.A00(workDatabase, c101914pP.A07);
                                }
                            } else {
                                if (broadcast == null) {
                                    A00(context);
                                    C101804pE.A01();
                                    c101914pP.A07();
                                    c4rA = this.A03;
                                    c103704t5 = new C103704t5("last_force_stop_ms", Long.valueOf(System.currentTimeMillis()));
                                }
                                if (z3) {
                                }
                            }
                        } else {
                            C101804pE.A01();
                            c101914pP.A07();
                            c103704t5 = new C103704t5("reschedule_needed", C18O.A0Z());
                        }
                        c4rA.A00.A0I().BUI(c103704t5);
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e2) {
                        int i5 = this.A00 + 1;
                        this.A00 = i5;
                        if (i5 >= 3) {
                            String str4 = ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked() ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            C101804pE.A01();
                            Log.e(str2, str4, e2);
                            illegalStateException = new IllegalStateException(str4, e2);
                            c0u1 = c101944pS.A00;
                            if (c0u1 == null) {
                                throw illegalStateException;
                            }
                            C101804pE.A01();
                        } else {
                            C101804pE.A01();
                            try {
                                Thread.sleep(this.A00 * 300);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                } catch (SQLiteException e3) {
                    C101804pE.A01();
                    Log.e(A04, "Unexpected SQLite exception during migrations");
                    illegalStateException = new IllegalStateException("Unexpected SQLite exception during migrations", e3);
                    c0u1 = c101944pS.A00;
                    if (c0u1 == null) {
                        throw illegalStateException;
                    }
                }
            }
            c0u1.accept(illegalStateException);
            c101914pP.A06();
        } catch (Throwable th) {
            this.A02.A06();
            throw th;
        }
    }
}

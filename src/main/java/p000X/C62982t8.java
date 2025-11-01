package p000X;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.DefaultDatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.dextricks.DexErrorRecoveryInfo;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.2t8 */
/* loaded from: classes2.dex */
public class C62982t8 implements C4F0 {
    public static boolean A05;
    public SQLiteDatabase A00;
    public final Context A01;
    public final ImmutableList A02;
    public final String A03;
    public final InterfaceC75613dL A04;

    public C62982t8(Context context, InterfaceC75613dL interfaceC75613dL, ImmutableList immutableList, String str) {
        this.A01 = context;
        this.A04 = interfaceC75613dL;
        this.A02 = immutableList;
        this.A03 = str;
    }

    private SQLiteDatabase A00() {
        SQLiteDatabase sQLiteDatabaseA00;
        int i;
        C02M.A05("AbstractDatabaseSupplier.initializeDatabase", 471077447);
        try {
            Context context = this.A01;
            String str = this.A03;
            C1AN c1an = new SQLiteOpenHelper(context, new DefaultDatabaseErrorHandler(), str, this.A02, A02(), A05()) { // from class: X.1AN
                public final C27571Ab A00;

                public C1AN(Context context2, DatabaseErrorHandler databaseErrorHandler, String str2, List list, int i2, boolean z) {
                    super(context2, str2, null, 200, databaseErrorHandler);
                    this.A00 = new C27571Ab(context2, list, i2, z);
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public void onCreate(SQLiteDatabase sQLiteDatabase) {
                    C02M.A05("SharedSQLiteDbHelper.onCreate", -201894644);
                    try {
                        AbstractC058503g.A00(1959790794);
                        sQLiteDatabase.execSQL("CREATE TABLE _shared_version (name TEXT PRIMARY KEY, version INTEGER)");
                        AbstractC058503g.A00(-1724107687);
                        C02M.A00(242329556);
                    } catch (Throwable th) {
                        C02M.A00(1516622666);
                        throw th;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:234:0x0193 A[Catch: all -> 0x02b1, TRY_LEAVE, TryCatch #8 {all -> 0x02b1, blocks: (B:179:0x004a, B:181:0x004f, B:221:0x016f, B:232:0x018a, B:234:0x0193, B:240:0x01c4, B:245:0x01da, B:247:0x01e0, B:255:0x0209, B:261:0x0231, B:263:0x023c, B:275:0x0265, B:282:0x027b, B:264:0x0242, B:266:0x0246, B:267:0x024d, B:281:0x0276, B:249:0x01ef, B:251:0x01f3, B:253:0x01f9, B:272:0x025b, B:256:0x020d, B:258:0x0211, B:242:0x01ce, B:280:0x026f, B:283:0x027c, B:235:0x01a3, B:239:0x01c1, B:241:0x01cb, B:277:0x026a, B:278:0x026d, B:236:0x01b7, B:238:0x01bd), top: B:318:0x004a, outer: #2, inners: #6 }] */
                /* JADX WARN: Removed duplicated region for block: B:286:0x028b A[Catch: all -> 0x02c2, TRY_LEAVE, TryCatch #2 {all -> 0x02c2, blocks: (B:174:0x000c, B:178:0x003e, B:284:0x0282, B:286:0x028b, B:288:0x029c, B:297:0x02ba, B:299:0x02c1, B:298:0x02be, B:179:0x004a, B:181:0x004f, B:221:0x016f, B:232:0x018a, B:234:0x0193, B:240:0x01c4, B:245:0x01da, B:247:0x01e0, B:255:0x0209, B:261:0x0231, B:263:0x023c, B:275:0x0265, B:282:0x027b, B:264:0x0242, B:266:0x0246, B:267:0x024d, B:281:0x0276, B:249:0x01ef, B:251:0x01f3, B:253:0x01f9, B:272:0x025b, B:256:0x020d, B:258:0x0211, B:242:0x01ce, B:280:0x026f, B:283:0x027c), top: B:307:0x000c, inners: #8 }] */
                @Override // android.database.sqlite.SQLiteOpenHelper
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onOpen(SQLiteDatabase sQLiteDatabase) throws Throwable {
                    int i2;
                    boolean z;
                    Throwable th;
                    int i3;
                    int size;
                    int i4;
                    int size2;
                    int i5;
                    int i6;
                    int i7;
                    boolean z2;
                    long lastCompilationTime;
                    String strValueOf;
                    String string;
                    final C27571Ab c27571Ab = this.A00;
                    C02M.A05("SharedSQLiteDbHelper.onOpen", -1148158638);
                    try {
                        C02M.A05("SharedSQLiteDbHelper.setDbPragmas", -296445742);
                        try {
                            int iA00 = C27571Ab.A00(sQLiteDatabase, "page_size");
                            int i8 = c27571Ab.A00;
                            C27571Ab.A02(sQLiteDatabase, "wal_autocheckpoint", String.valueOf(Math.max(1, i8 / iA00)));
                            C27571Ab.A02(sQLiteDatabase, "journal_size_limit", String.valueOf(i8));
                            C27571Ab.A02(sQLiteDatabase, "journal_mode", "PERSIST");
                            C02M.A00(-861420098);
                            AbstractC058503g.A01(sQLiteDatabase, 1781997974);
                            try {
                                if (c27571Ab.A03) {
                                    C02M.A05("SharedSQLiteDbHelper.checkAppUpgrade", 997206474);
                                    try {
                                        int iA01 = BuildConstants.A01();
                                        String[] strArr = C27571Ab.A04;
                                        Cursor cursorQuery = sQLiteDatabase.query("_shared_version", strArr, "name=?", new String[]{"app_build_number"}, null, null, null);
                                        try {
                                            if (cursorQuery.moveToNext()) {
                                                i7 = cursorQuery.getInt(0);
                                                cursorQuery.close();
                                            } else {
                                                cursorQuery.close();
                                                i7 = -1;
                                            }
                                            boolean z3 = true;
                                            if (iA01 != i7) {
                                                ContentValues contentValues = new ContentValues();
                                                contentValues.put("name", "app_build_number");
                                                contentValues.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, Integer.valueOf(iA01));
                                                AbstractC058503g.A00(-413138429);
                                                sQLiteDatabase.replaceOrThrow("_shared_version", null, contentValues);
                                                AbstractC058503g.A00(-1344860925);
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            Context context2 = c27571Ab.A01;
                                            C24750yX.A0G(context2, 0);
                                            long j = -1;
                                            if (AbstractC071609q.A00 == -1) {
                                                try {
                                                    AbstractC071609q.A00 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).lastUpdateTime;
                                                } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                                                }
                                            }
                                            long j2 = AbstractC071609q.A00;
                                            Cursor cursorQuery2 = sQLiteDatabase.query("_shared_version", strArr, "name=?", new String[]{"app_upgrade_time"}, null, null, null);
                                            try {
                                                if (cursorQuery2.moveToNext()) {
                                                    j = cursorQuery2.getLong(0);
                                                } else {
                                                    cursorQuery2.close();
                                                }
                                                if (j2 != j) {
                                                    ContentValues contentValues2 = new ContentValues();
                                                    contentValues2.put("name", "app_upgrade_time");
                                                    contentValues2.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, Long.valueOf(j2));
                                                    AbstractC058503g.A00(995225640);
                                                    sQLiteDatabase.replaceOrThrow("_shared_version", null, contentValues2);
                                                    AbstractC058503g.A00(-209885610);
                                                    z2 = true;
                                                }
                                                if (BuildConstants.A01() > 1) {
                                                    strValueOf = null;
                                                } else {
                                                    try {
                                                        lastCompilationTime = DexErrorRecoveryInfo.getMainDexStoreLoadInformation().getLastCompilationTime();
                                                    } catch (Throwable th2) {
                                                        Log.w("AppBuildVersionHelper", "Could not load DexLibLoader compilation time, continuing without it", th2);
                                                        lastCompilationTime = 0;
                                                    }
                                                    strValueOf = String.valueOf(lastCompilationTime);
                                                }
                                                cursorQuery2 = sQLiteDatabase.query("_shared_version", strArr, "name=?", new String[]{"dex_update_time"}, null, null, null);
                                                if (cursorQuery2.moveToNext()) {
                                                    string = cursorQuery2.getString(0);
                                                    cursorQuery2.close();
                                                } else {
                                                    cursorQuery2.close();
                                                    string = null;
                                                }
                                                if (AbstractC29281Ij.A0B(strValueOf, string)) {
                                                    z3 = z2;
                                                } else {
                                                    ContentValues contentValues3 = new ContentValues();
                                                    contentValues3.put("name", "dex_update_time");
                                                    contentValues3.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, strValueOf);
                                                    AbstractC058503g.A00(-337363188);
                                                    sQLiteDatabase.replaceOrThrow("_shared_version", null, contentValues3);
                                                    AbstractC058503g.A00(-333246314);
                                                }
                                                C02M.A00(630730820);
                                                z = true;
                                                if (!z3) {
                                                }
                                                ImmutableList immutableList = c27571Ab.A02;
                                                size = immutableList.size();
                                                for (i4 = 0; i4 < size; i4++) {
                                                    C44x c44x = (C44x) immutableList.get(i4);
                                                    String str2 = c44x.A01;
                                                    C02M.A05("SharedSQLiteDbHelper.queryPartVersion", 1584224018);
                                                    try {
                                                        Cursor cursorQuery3 = sQLiteDatabase.query("_shared_version", C27571Ab.A04, "name=?", new String[]{str2}, null, null, null);
                                                        try {
                                                            if (cursorQuery3.moveToNext()) {
                                                                i5 = cursorQuery3.getInt(0);
                                                                cursorQuery3.close();
                                                                C02M.A00(-1880590367);
                                                            } else {
                                                                cursorQuery3.close();
                                                                C02M.A00(1930355593);
                                                                i5 = -1;
                                                            }
                                                            if (i5 == -1) {
                                                                if (sQLiteDatabase.isReadOnly()) {
                                                                    throw new SQLiteException("Can't upgrade readonly database");
                                                                }
                                                                C02M.A05("SharedSQLiteDbHelper.partOnCreate", 1542215867);
                                                                try {
                                                                    c44x.A05(sQLiteDatabase);
                                                                    i6 = -1364144917;
                                                                    C02M.A00(i6);
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    i3 = 2118881958;
                                                                    C02M.A00(i3);
                                                                    throw th;
                                                                }
                                                            } else if (i5 < c44x.A00) {
                                                                if (sQLiteDatabase.isReadOnly()) {
                                                                    throw new SQLiteException("Can't upgrade readonly database");
                                                                }
                                                                int i9 = c44x.A00;
                                                                C02M.A05("SharedSQLiteDbHelper.partOnUpgrade", 1123515050);
                                                                try {
                                                                    c44x.A09(sQLiteDatabase, i5, i9);
                                                                    i6 = 929454171;
                                                                    C02M.A00(i6);
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    i3 = 998099036;
                                                                    C02M.A00(i3);
                                                                    throw th;
                                                                }
                                                            } else if (i5 > c44x.A00) {
                                                                throw new SQLiteException(String.format("Can't downgrade version from %d to %d for %s", Integer.valueOf(i5), Integer.valueOf(c44x.A00), c44x.A01)) { // from class: X.2yb
                                                                };
                                                            }
                                                            if (z && i5 != -1) {
                                                                C02M.A05("SharedSQLiteDbHelper.partOnAppUpgrade", 1146393621);
                                                                try {
                                                                    c44x.A07(sQLiteDatabase);
                                                                    C02M.A00(1478125256);
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    i3 = 1470727450;
                                                                    C02M.A00(i3);
                                                                    throw th;
                                                                }
                                                            }
                                                            if (i5 != c44x.A00) {
                                                                C27571Ab.A01(sQLiteDatabase, c44x.A01, c44x.A00);
                                                            }
                                                        } catch (Throwable th6) {
                                                            cursorQuery3.close();
                                                            throw th6;
                                                        }
                                                    } catch (Throwable th7) {
                                                        C02M.A00(-825702409);
                                                        throw th7;
                                                    }
                                                }
                                                sQLiteDatabase.setTransactionSuccessful();
                                                AbstractC058503g.A03(sQLiteDatabase, -1587408170);
                                                size2 = immutableList.size();
                                                for (int i10 = 0; i10 < size2; i10++) {
                                                    C44x c44x2 = (C44x) immutableList.get(i10);
                                                    C02M.A05("SharedSQLiteDbHelper.partOnOpenAfterTransaction", -330958588);
                                                    try {
                                                        c44x2.A08(sQLiteDatabase);
                                                        C02M.A00(-836293851);
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        i2 = 1326544088;
                                                        C02M.A00(i2);
                                                        throw th;
                                                    }
                                                }
                                                C02M.A00(-828258349);
                                            } finally {
                                                cursorQuery2.close();
                                            }
                                        } catch (Throwable th9) {
                                            cursorQuery.close();
                                            throw th9;
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                        i3 = 999014990;
                                        C02M.A00(i3);
                                        throw th;
                                    }
                                }
                                z = false;
                                ImmutableList immutableList2 = c27571Ab.A02;
                                size = immutableList2.size();
                                while (i4 < size) {
                                }
                                sQLiteDatabase.setTransactionSuccessful();
                                AbstractC058503g.A03(sQLiteDatabase, -1587408170);
                                size2 = immutableList2.size();
                                while (i10 < size2) {
                                }
                                C02M.A00(-828258349);
                            } catch (Throwable th11) {
                                AbstractC058503g.A03(sQLiteDatabase, 599744899);
                                throw th11;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            i2 = -1142833604;
                        }
                    } catch (Throwable th13) {
                        C02M.A00(-819082934);
                        throw th13;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.database.sqlite.SQLiteOpenHelper
                public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
                    C27571Ab c27571Ab = this.A00;
                    C02M.A05("SharedSQLiteDbHelper.onUpgrade", -847895496);
                    if (i2 < 200) {
                        try {
                            AbstractC058503g.A00(2037050678);
                            sQLiteDatabase.execSQL("CREATE TABLE _shared_version (name TEXT PRIMARY KEY, version INTEGER)");
                            AbstractC058503g.A00(1173999346);
                            ImmutableList immutableList = c27571Ab.A02;
                            int size = immutableList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                C27571Ab.A01(sQLiteDatabase, ((C44x) immutableList.get(i4)).A01, i2);
                            }
                        } catch (Throwable th) {
                            C02M.A00(-2034811256);
                            throw th;
                        }
                    }
                    C02M.A00(-949989776);
                }
            };
            try {
                C02M.A05("getWritableDatabase", 1120602737);
                try {
                    sQLiteDatabaseA00 = c1an.getWritableDatabase();
                    C02M.A00(-1685139986);
                } catch (Throwable th) {
                    C02M.A00(-1382969215);
                    throw th;
                }
            } catch (StackOverflowError unused) {
                C18960nH.A0C(C62982t8.class, "Database %s corrupt and repair overflowed; deleting", str2);
                ANY();
                sQLiteDatabaseA00 = A00();
                i = -1281347347;
            }
            if (sQLiteDatabaseA00.isReadOnly() && !AnonymousClass001.A0G(sQLiteDatabaseA00.getPath()).isFile()) {
                C18O.A0D().DBI("AbstractDatabaseSupplier_READONLY_DB", AbstractC10760Rg.A0Z(str2, " was readonly and deleted on request"));
                sQLiteDatabaseA00.close();
                SQLiteDatabase.releaseMemory();
                throw new SQLiteException(AbstractC10760Rg.A0k("Readonly database ", str2, "  was returned on getWriteableDatabase call"));
            }
            if (A03() != -1) {
                sQLiteDatabaseA00.setMaximumSize(A03());
            }
            i = -1021683095;
            C02M.A00(i);
            return sQLiteDatabaseA00;
        } catch (Throwable th2) {
            C02M.A00(719991192);
            throw th2;
        }
    }

    public int A02() {
        return 51200;
    }

    public long A03() {
        return -1L;
    }

    public void A04(SQLiteException sQLiteException) {
        this.A01.deleteDatabase(this.A03);
    }

    public boolean A05() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4F0
    public void AFI() {
        if (A05) {
            ANY();
            return;
        }
        get();
        ImmutableList immutableList = this.A02;
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            ((C44x) immutableList.get(i)).A06(this.A00);
        }
    }

    @Override // p000X.C4F0
    public synchronized void AGI() {
        SQLiteDatabase sQLiteDatabase = this.A00;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
            this.A00 = null;
        }
        SQLiteDatabase.releaseMemory();
    }

    @Override // p000X.C4F0
    public synchronized void ANY() {
        try {
            SQLiteDatabase sQLiteDatabase = this.A00;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.A00 = null;
            }
            this.A01.deleteDatabase(this.A03);
        } finally {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:252)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:55)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    @Override // com.google.common.base.Supplier
    /* renamed from: AVx */
    public synchronized android.database.sqlite.SQLiteDatabase get() {
        /*
            r8 = this;
            r7 = r8
            monitor-enter(r7)
            X.3dL r0 = r8.A04     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L9
            r0.AEz()     // Catch: java.lang.Throwable -> Lac
        L9:
            android.database.sqlite.SQLiteDatabase r0 = r8.A00     // Catch: java.lang.Throwable -> Laa
            if (r0 == 0) goto L44
            boolean r0 = r0.isOpen()     // Catch: java.lang.Throwable -> Laa
            if (r0 == 0) goto L44
            android.database.sqlite.SQLiteDatabase r0 = r8.A00     // Catch: java.lang.Throwable -> Laa
            boolean r0 = r0.isReadOnly()     // Catch: java.lang.Throwable -> Laa
            if (r0 != 0) goto L30
            android.database.sqlite.SQLiteDatabase r0 = r8.A00     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L24
            java.lang.String r0 = r0.getPath()     // Catch: java.lang.Throwable -> L28
            goto L25
        L24:
            r0 = 0
        L25:
            if (r0 == 0) goto L30
            goto L2a
        L28:
            r4 = move-exception
            goto La5
        L2a:
            boolean r0 = p000X.AnonymousClass001.A1V(r0)     // Catch: java.lang.Throwable -> Laa
            if (r0 != 0) goto La6
        L30:
            java.lang.String r3 = "AbstractDatabaseSupplier_READONLY_DB_REFERENCE"
            java.lang.String r2 = r8.A03     // Catch: java.lang.Throwable -> Laa
            X.0NH r1 = p000X.C18O.A0D()     // Catch: java.lang.Throwable -> Laa
            java.lang.String r0 = " was readonly and deleted on request"
            java.lang.String r0 = p000X.AbstractC10760Rg.A0Z(r2, r0)     // Catch: java.lang.Throwable -> Laa
            r1.DBI(r3, r0)     // Catch: java.lang.Throwable -> Laa
            r8.AGI()     // Catch: java.lang.Throwable -> Laa
        L44:
            r4 = 0
            r8.A00 = r4     // Catch: java.lang.Throwable -> Laa
            java.lang.String r1 = "ensureDatabase(%s)"
            java.lang.String r6 = r8.A03     // Catch: java.lang.Throwable -> Laa
            r0 = 1483097034(0x586643ca, float:1.0127153E15)
            p000X.C02M.A07(r1, r6, r0)     // Catch: java.lang.Throwable -> Laa
            r5 = 0
            goto L56
        L53:
            r8.A04(r4)     // Catch: android.database.sqlite.SQLiteException -> L5d java.lang.Throwable -> L9e
        L56:
            android.database.sqlite.SQLiteDatabase r0 = r8.A00()     // Catch: android.database.sqlite.SQLiteException -> L5d java.lang.Throwable -> L9e
            r8.A00 = r0     // Catch: android.database.sqlite.SQLiteException -> L5d java.lang.Throwable -> L9e
            goto L71
        L5d:
            r4 = move-exception
            r0 = 30
            java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> L64 java.lang.Throwable -> L9e
            goto L67
        L64:
            p000X.AnonymousClass001.A16()     // Catch: java.lang.Throwable -> L9e
        L67:
            int r5 = r5 + 1
            r0 = 10
            if (r5 > r0) goto L73
            r0 = 5
            if (r5 <= r0) goto L56
            goto L53
        L71:
            if (r5 <= 0) goto L93
        L73:
            boolean r0 = r8 instanceof p000X.C37521jf     // Catch: java.lang.Throwable -> L9e
            if (r0 == 0) goto L7c
            r0 = 0
            p000X.C24750yX.A0G(r4, r0)     // Catch: java.lang.Throwable -> L9e
            goto L93
        L7c:
            X.0NH r3 = p000X.C18O.A0D()     // Catch: java.lang.Throwable -> L9e
            boolean r2 = r4 instanceof p000X.C65872yb     // Catch: java.lang.Throwable -> L9e
            java.lang.String r0 = " attempts for "
            java.lang.String r1 = "AbstractDatabaseSupplier_RETRIES"
            java.lang.String r0 = p000X.AbstractC10760Rg.A0E(r5, r0, r6)     // Catch: java.lang.Throwable -> L9e
            if (r2 == 0) goto L90
            r3.softReport(r1, r0, r4)     // Catch: java.lang.Throwable -> L9e
            goto L93
        L90:
            r3.DBS(r1, r0, r4)     // Catch: java.lang.Throwable -> L9e
        L93:
            r0 = -2122442569(0xffffffff817e18b7, float:-4.6670164E-38)
            p000X.C02M.A00(r0)     // Catch: java.lang.Throwable -> Laa
            android.database.sqlite.SQLiteDatabase r0 = r8.A00     // Catch: java.lang.Throwable -> Laa
            if (r0 == 0) goto La5
            goto La6
        L9e:
            r4 = move-exception
            r0 = 1363895060(0x514b6314, float:5.459629E10)
            p000X.C02M.A00(r0)     // Catch: java.lang.Throwable -> Laa
        La5:
            throw r4     // Catch: java.lang.Throwable -> Laa
        La6:
            android.database.sqlite.SQLiteDatabase r0 = r8.A00     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r7)
            return r0
        Laa:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> Lac
        Lac:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lac
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C62982t8.get():android.database.sqlite.SQLiteDatabase");
    }

    @Override // p000X.C4F0
    public long Ahx() {
        get();
        return C27571Ab.A00(this.A00, "page_count") * C27571Ab.A00(this.A00, "page_size");
    }
}

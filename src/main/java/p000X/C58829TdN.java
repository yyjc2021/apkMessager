package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteReadOnlyDatabaseException;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.p123io.Files;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.TdN, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58829TdN implements InterfaceC76653fj {
    public final C58361TBn A04;
    public final C0M4 A01 = C271818c.A00(131160);
    public final C0M4 A02 = C271818c.A00(16494);
    public final TAO A00 = new TAO();
    public final AtomicLong A03 = new AtomicLong(1);
    public final AtomicBoolean A05 = AbstractC93744aC.A10();

    public C58829TdN() {
        AbstractC63482u7 abstractC63482u7 = (AbstractC63482u7) C272118f.A01(65993);
        AbstractC272018e.A05(147627);
        this.A04 = new C58361TBn(AbstractC58292T8d.A00);
        abstractC63482u7.CmE(this);
    }

    public static int A00(SQLiteDatabase sQLiteDatabase, String str, String str2, String[] strArr) {
        C0NH c0nhA0D;
        String str3;
        String str4;
        try {
            return sQLiteDatabase.delete(str, str2, strArr);
        } catch (SQLiteReadOnlyDatabaseException e) {
            e = e;
            c0nhA0D = C18O.A0D();
            str3 = "GraphCursorDatabase_DB_MOVED";
            str4 = "Graph cursor database was moved while attempting to delete rows from the database";
            c0nhA0D.softReport(str3, str4, e);
            return 0;
        } catch (IllegalStateException e2) {
            e = e2;
            c0nhA0D = C18O.A0D();
            str3 = "GraphCursorDatabase_DB_CLOSED";
            str4 = "Graph cursor database was already closed while attempting to re-open it by delete()";
            c0nhA0D.softReport(str3, str4, e);
            return 0;
        }
    }

    public static long A01(ContentValues contentValues, SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
        C0NH c0nhA0D;
        String str2;
        String str3;
        try {
            AbstractC058503g.A00(-90459948);
            long jInsertOrThrow = sQLiteDatabase.insertOrThrow(str, null, contentValues);
            AbstractC058503g.A00(1006097698);
            return jInsertOrThrow;
        } catch (SQLiteReadOnlyDatabaseException e) {
            e = e;
            c0nhA0D = C18O.A0D();
            str2 = "GraphCursorDatabase_DB_MOVED";
            str3 = "Graph cursor database was moved while attempting to run insertOrThrow() for the database";
            c0nhA0D.softReport(str2, str3, e);
            return -1L;
        } catch (IllegalStateException e2) {
            e = e2;
            c0nhA0D = C18O.A0D();
            str2 = "GraphCursorDatabase_DB_CLOSED";
            str3 = "Graph cursor database was already closed while attempting to re-open it by insertOrThrow()";
            c0nhA0D.softReport(str2, str3, e);
            return -1L;
        }
    }

    public static Cursor A02(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        C0NH c0nhA0D;
        String str2;
        String str3;
        try {
            return sQLiteDatabase.rawQuery(str, strArr);
        } catch (SQLiteReadOnlyDatabaseException e) {
            e = e;
            c0nhA0D = C18O.A0D();
            str2 = "GraphCursorDatabase_DB_MOVED";
            str3 = "Graph cursor database was moved while attempting to run rawQuery() for the database";
            c0nhA0D.softReport(str2, str3, e);
            return null;
        } catch (IllegalStateException e2) {
            e = e2;
            c0nhA0D = C18O.A0D();
            str2 = "GraphCursorDatabase_DB_CLOSED";
            str3 = "Graph cursor database was already closed while attempting to re-open it by rawQuery()";
            c0nhA0D.softReport(str2, str3, e);
            return null;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r39v0 X.TdN) */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized C56346S2b A03(C58829TdN c58829TdN, TsG tsG) {
        C56346S2b c56346S2b;
        C0NH c0nhA0D;
        String str;
        String str2;
        ArrayList arrayListA0t;
        Cursor cursorA02;
        Cursor cursorQuery;
        synchronized (c58829TdN) {
            FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A05(65552));
            A0D(fbUserSessionA08, c58829TdN);
            C0M4 c0m4 = c58829TdN.A02;
            C18N.A0V(c0m4).markerStart(8716319);
            C18N.A0V(c0m4).markerTag(8716319, "GraphCursorDatabase");
            QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
            String str3 = tsG.A02;
            quickPerformanceLoggerA0V.markerTag(8716319, str3);
            Preconditions.checkState(!TextUtils.isEmpty(str3));
            SQLiteDatabase sQLiteDatabaseA0Q = AbstractC56224RyX.A0Q(fbUserSessionA08);
            c56346S2b = null;
            try {
                AbstractC058503g.A01(sQLiteDatabaseA0Q, 1685137632);
            } catch (SQLiteDiskIOException e) {
                C18O.A0D().softReport("GraphCursorDatabase_DB_CLOSED", "Disk I/O exception occurred in beginTransaction()", e);
            } catch (IllegalStateException e2) {
                C18O.A0D().softReport("GraphCursorDatabase_DB_CLOSED", "Graph cursor database was already closed while attempting to re-open it by beginTransaction()", e2);
            }
            try {
                try {
                    try {
                        try {
                            cursorQuery = sQLiteDatabaseA0Q.query(false, "chunks", new String[]{"start_cursor", "end_cursor", "has_previous_page", "has_next_page", "sort_key", "timestamp"}, "session_id = ?", new String[]{str3}, null, null, "sort_key DESC", null);
                        } catch (SQLiteReadOnlyDatabaseException e3) {
                            e = e3;
                            c0nhA0D = C18O.A0D();
                            str = "GraphCursorDatabase_DB_MOVED";
                            str2 = "Graph cursor database was moved while attempting to run query() for the database";
                            c0nhA0D.softReport(str, str2, e);
                            arrayListA0t = null;
                            cursorA02 = A02(sQLiteDatabaseA0Q, "SELECT edges._id AS _id, edges.sort_key AS sort_key, edges.version AS version, edges.flags AS flags, models.file AS file, models.file_type AS file_type,models.model_class_name AS model_class_name, models.model_type_tag AS model_type_tag, models.offset AS offset, models.mutation_data AS mutation_data, edges.model_type AS model_type, edges.optimistic_model - edges.confirmed_model AS is_optimistic FROM edges INNER JOIN models ON edges.optimistic_model = models._id WHERE edges.session_id=? ORDER BY edges.sort_key DESC", new String[]{str3});
                            if (cursorA02 != null) {
                            }
                            if (arrayListA0t != null) {
                            }
                            sQLiteDatabaseA0Q.setTransactionSuccessful();
                            return c56346S2b;
                        }
                    } catch (IllegalStateException e4) {
                        e = e4;
                        c0nhA0D = C18O.A0D();
                        str = "GraphCursorDatabase_DB_CLOSED";
                        str2 = "Graph cursor database was already closed while attempting to re-open it by query()";
                        c0nhA0D.softReport(str, str2, e);
                        arrayListA0t = null;
                        cursorA02 = A02(sQLiteDatabaseA0Q, "SELECT edges._id AS _id, edges.sort_key AS sort_key, edges.version AS version, edges.flags AS flags, models.file AS file, models.file_type AS file_type,models.model_class_name AS model_class_name, models.model_type_tag AS model_type_tag, models.offset AS offset, models.mutation_data AS mutation_data, edges.model_type AS model_type, edges.optimistic_model - edges.confirmed_model AS is_optimistic FROM edges INNER JOIN models ON edges.optimistic_model = models._id WHERE edges.session_id=? ORDER BY edges.sort_key DESC", new String[]{str3});
                        if (cursorA02 != null) {
                        }
                        if (arrayListA0t != null) {
                            TDW tdw = new TDW();
                            tdw.A02 = arrayListA0t;
                            tdw.A00 = ((C58360TBm) C1C7.A04(fbUserSessionA08, 163947)).A01.A00(str3);
                            tdw.A01 = str3;
                            c56346S2b = new C56346S2b(cursorA02, ((C58360TBm) C1C7.A04(fbUserSessionA08, 163947)).A00, tdw);
                        }
                        sQLiteDatabaseA0Q.setTransactionSuccessful();
                        return c56346S2b;
                    }
                    if (cursorQuery != null) {
                        try {
                            try {
                                cursorQuery.getCount();
                                arrayListA0t = AnonymousClass001.A0t();
                                int count = cursorQuery.getCount();
                                if (count != 0) {
                                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("start_cursor");
                                    int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("end_cursor");
                                    int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("has_previous_page");
                                    int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("has_next_page");
                                    int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow("sort_key");
                                    int columnIndexOrThrow6 = cursorQuery.getColumnIndexOrThrow("timestamp");
                                    String str4 = "";
                                    String string = "";
                                    String string2 = "";
                                    String string3 = "";
                                    long j = 0;
                                    int i = 0;
                                    boolean z = false;
                                    boolean z2 = false;
                                    while (i < count) {
                                        Preconditions.checkState(cursorQuery.moveToPosition(i));
                                        boolean zA1T = C18O.A1T(cursorQuery.getInt(columnIndexOrThrow3));
                                        boolean z3 = cursorQuery.getInt(columnIndexOrThrow4) > 0;
                                        if (i == 0) {
                                            string2 = cursorQuery.getString(columnIndexOrThrow);
                                            string3 = cursorQuery.getString(columnIndexOrThrow2);
                                            string = cursorQuery.getString(columnIndexOrThrow5);
                                            j = cursorQuery.getLong(columnIndexOrThrow6);
                                            z = zA1T;
                                            str4 = string;
                                        } else if (z2 && zA1T) {
                                            C58495TJo.A00(str4);
                                            arrayListA0t.add(new TDh(str4, string, string2, string3, 0, j, z, true));
                                            string2 = cursorQuery.getString(columnIndexOrThrow);
                                            string3 = cursorQuery.getString(columnIndexOrThrow2);
                                            string = cursorQuery.getString(columnIndexOrThrow5);
                                            j = cursorQuery.getLong(columnIndexOrThrow6);
                                            z = zA1T;
                                            str4 = string;
                                        } else {
                                            string3 = cursorQuery.getString(columnIndexOrThrow2);
                                            string = cursorQuery.getString(columnIndexOrThrow5);
                                        }
                                        i++;
                                        z2 = z3;
                                    }
                                    C58495TJo.A00(str4);
                                    arrayListA0t.add(new TDh(str4, string, string2, string3, 0, j, z, z2));
                                }
                                try {
                                    cursorQuery.close();
                                } catch (Exception unused) {
                                }
                            } catch (Throwable th) {
                                try {
                                    cursorQuery.close();
                                    throw th;
                                } catch (Exception unused2) {
                                    throw th;
                                }
                            }
                        } catch (SQLiteDatabaseCorruptException e5) {
                            C18O.A0D().softReport("GraphCursorDatabase_DB_CORRUPT", "Graph cursor database was corrupted while attempting to run getCount() for the chunks cursor", e5);
                            try {
                                cursorQuery.close();
                            } catch (Exception unused3) {
                            }
                            A05(sQLiteDatabaseA0Q);
                            AbstractC56224RyX.A0u(c0m4, 8716319, (short) 2);
                        }
                    } else {
                        arrayListA0t = null;
                    }
                    cursorA02 = A02(sQLiteDatabaseA0Q, "SELECT edges._id AS _id, edges.sort_key AS sort_key, edges.version AS version, edges.flags AS flags, models.file AS file, models.file_type AS file_type,models.model_class_name AS model_class_name, models.model_type_tag AS model_type_tag, models.offset AS offset, models.mutation_data AS mutation_data, edges.model_type AS model_type, edges.optimistic_model - edges.confirmed_model AS is_optimistic FROM edges INNER JOIN models ON edges.optimistic_model = models._id WHERE edges.session_id=? ORDER BY edges.sort_key DESC", new String[]{str3});
                    if (cursorA02 != null) {
                        try {
                            cursorA02.getCount();
                        } catch (SQLiteDatabaseCorruptException e6) {
                            C18O.A0D().softReport("GraphCursorDatabase_DB_CORRUPT", "Graph cursor database was corrupted while attempting to run getCount() for the database cursor", e6);
                            A05(sQLiteDatabaseA0Q);
                            AbstractC56224RyX.A0u(c0m4, 8716319, (short) 2);
                        }
                    }
                    if (arrayListA0t != null && cursorA02 != null) {
                        TDW tdw2 = new TDW();
                        tdw2.A02 = arrayListA0t;
                        tdw2.A00 = ((C58360TBm) C1C7.A04(fbUserSessionA08, 163947)).A01.A00(str3);
                        tdw2.A01 = str3;
                        c56346S2b = new C56346S2b(cursorA02, ((C58360TBm) C1C7.A04(fbUserSessionA08, 163947)).A00, tdw2);
                    }
                    try {
                        sQLiteDatabaseA0Q.setTransactionSuccessful();
                    } catch (IllegalStateException e7) {
                        C18O.A0D().softReport("GraphCursorDatabase_DB_CLOSED", "Graph cursor database was already closed while attempting to re-open it by setTransactionSuccessful()", e7);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } finally {
                A05(sQLiteDatabaseA0Q);
                AbstractC56224RyX.A0u(c0m4, 8716319, (short) 2);
            }
        }
        return c56346S2b;
    }

    public static void A04(SQLiteDatabase sQLiteDatabase) throws SQLException {
        C0NH c0nhA0D;
        String str;
        String str2;
        try {
            C275219w c275219w = UBJ.A06;
            C275219w c275219w2 = UBL.A00;
            C275219w c275219w3 = UBL.A03;
            AbstractC165637oT.A11(0, sQLiteDatabase, c275219w, c275219w2);
            C24750yX.A0G(c275219w3, 5);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AbstractC76793hO.A00(113));
            sbA0k.append("models");
            sbA0k.append(" WHERE ");
            sbA0k.append("_id");
            String strA00 = ECE.A00(220);
            sbA0k.append(strA00);
            sbA0k.append("confirmed_model");
            sbA0k.append(" FROM ");
            sbA0k.append("edges");
            sbA0k.append(" WHERE ");
            sbA0k.append("confirmed_model");
            sbA0k.append(" IS NOT NULL) AND ");
            sbA0k.append("_id");
            sbA0k.append(strA00);
            sbA0k.append("optimistic_model");
            sbA0k.append(" FROM ");
            sbA0k.append("edges");
            sbA0k.append(" WHERE ");
            sbA0k.append("optimistic_model");
            String strA0e = AnonymousClass001.A0e(" IS NOT NULL)", sbA0k);
            AbstractC058503g.A00(1635248646);
            sQLiteDatabase.execSQL(strA0e);
            AbstractC058503g.A00(-839155611);
        } catch (SQLiteReadOnlyDatabaseException e) {
            e = e;
            c0nhA0D = C18O.A0D();
            str = "GraphCursorDatabase_DB_MOVED";
            str2 = "Graph cursor database was moved while attempting to trim unused model rows";
            c0nhA0D.softReport(str, str2, e);
        } catch (IllegalStateException e2) {
            e = e2;
            c0nhA0D = C18O.A0D();
            str = "GraphCursorDatabase_DB_CLOSED";
            str2 = "Graph cursor database was already closed while attempting to re-open it (when trimming unused model rows)";
            c0nhA0D.softReport(str, str2, e);
        }
    }

    public static void A05(SQLiteDatabase sQLiteDatabase) {
        try {
            AbstractC058503g.A03(sQLiteDatabase, -662447267);
        } catch (IllegalStateException e) {
            C18O.A0D().softReport("GraphCursorDatabase_DB_CLOSED", "Graph cursor database was already closed while attempting to re-open it by endTransaction()", e);
        }
    }

    public static void A06(SQLiteDatabase sQLiteDatabase) {
        String str;
        String str2;
        try {
            if (sQLiteDatabase.inTransaction()) {
                return;
            }
            A0B(sQLiteDatabase, "VACUUM");
        } catch (SQLiteFullException e) {
            e = e;
            str = "GraphCursorDatabase";
            str2 = "SQLite disk too full to vacuum";
            C18960nH.A0H(str, str2, e);
        } catch (SQLException e2) {
            e = e2;
            str = "GraphCursorDatabase";
            str2 = "Could not vacuum, likely in a transaction or something";
            C18960nH.A0H(str, str2, e);
        }
    }

    public static void A07(SQLiteDatabase sQLiteDatabase, long j) {
        boolean z = true;
        int iA00 = A00(sQLiteDatabase, "edges", AbstractC10760Rg.A0Z("_id", " = ?"), new String[]{String.valueOf(j)});
        if (iA00 != 1 && iA00 != 0) {
            z = false;
        }
        Preconditions.checkState(z);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.TdN) */
    public static synchronized void A08(SQLiteDatabase sQLiteDatabase, FbUserSession fbUserSession, C58829TdN c58829TdN, String str) {
        synchronized (c58829TdN) {
            A0D(fbUserSession, c58829TdN);
            Preconditions.checkState(!TextUtils.isEmpty(str));
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(UBL.A04);
            A00(sQLiteDatabase, "edges", AnonymousClass001.A0e(" = ?", sbA0k), new String[]{str});
            A0B(sQLiteDatabase, "DELETE FROM chunks WHERE session_id NOT IN (SELECT DISTINCT session_id FROM edges)");
            A04(sQLiteDatabase);
        }
    }

    private synchronized void A09(SQLiteDatabase sQLiteDatabase, C57158ShC c57158ShC, Collection collection) {
        File file;
        File[] fileArrListFiles;
        try {
            file = c57158ShC.A02;
            AbstractC165637oT.A11(1, file, collection, UBJ.A00);
        } catch (SQLiteReadOnlyDatabaseException e) {
            C18O.A0D().softReport("GraphCursorDatabase_DB_MOVED", "Graph cursor database was moved while attempting to trim unused model files", e);
        } catch (IllegalStateException e2) {
            C18O.A0D().softReport("GraphCursorDatabase_DB_CLOSED", "Graph cursor database was already closed while attempting to re-open it (when trimming unused model files)", e2);
        }
        try {
            Cursor cursorQuery = sQLiteDatabase.query(true, "models", new String[]{"file"}, null, null, null, null, null, null);
            C24750yX.A0C(cursorQuery);
            try {
                HashSet hashSet = new HashSet(cursorQuery.getCount());
                if (cursorQuery.moveToFirst()) {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("file");
                    do {
                        hashSet.add(cursorQuery.getString(columnIndexOrThrow));
                    } while (cursorQuery.moveToNext());
                }
                try {
                    cursorQuery.close();
                } catch (Exception unused) {
                }
                hashSet.addAll(collection);
                if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (!hashSet.contains(file2.getName()) && !hashSet.contains(Files.A02(file2.getName()))) {
                            file2.delete();
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    cursorQuery.close();
                } catch (Exception unused2) {
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void A0A(SQLiteDatabase sQLiteDatabase, File file) {
        A00(sQLiteDatabase, "edges", null, null);
        A00(sQLiteDatabase, "chunks", null, null);
        A00(sQLiteDatabase, "models", null, null);
        A00(sQLiteDatabase, QplEventsProvider.TAG_IDENTIFIER, null, null);
        C24750yX.A0G(file, 0);
        if (file.exists()) {
            if (file.isDirectory()) {
                A0F(file);
            }
            file.delete();
        }
    }

    public static void A0B(SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
        C0NH c0nhA0D;
        String str2;
        String str3;
        try {
            AbstractC058503g.A00(191392728);
            sQLiteDatabase.execSQL(str);
            AbstractC058503g.A00(-1232326816);
        } catch (SQLiteReadOnlyDatabaseException e) {
            e = e;
            c0nhA0D = C18O.A0D();
            str2 = "GraphCursorDatabase_DB_MOVED";
            str3 = "Graph cursor database was moved while attempting to run execSQL() for the database";
            c0nhA0D.softReport(str2, str3, e);
        } catch (IllegalStateException e2) {
            e = e2;
            c0nhA0D = C18O.A0D();
            str2 = "GraphCursorDatabase_DB_CLOSED";
            str3 = "Graph cursor database was already closed while attempting to re-open it by execSQL()";
            c0nhA0D.softReport(str2, str3, e);
        }
    }

    private void A0C(FbUserSession fbUserSession, C57158ShC c57158ShC, String str, int i) {
        File[] fileArrListFiles;
        C0M4 c0m4 = this.A02;
        if (C18N.A0V(c0m4).isMarkerOn(i)) {
            long jAhx = ((AbstractC90724Lf) C1C7.A04(fbUserSession, 69418)).A00.Ahx();
            File file = c57158ShC.A02;
            C24750yX.A0G(file, 0);
            long length = 0;
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (!file2.isFile()) {
                        throw C18N.A0k();
                    }
                    length += file2.length();
                }
            }
            C18N.A0V(c0m4).markerAnnotate(i, AbstractC10760Rg.A0Z(str, "_db_size"), String.valueOf(jAhx));
            C18N.A0V(c0m4).markerAnnotate(i, AbstractC10760Rg.A0Z(str, "_file_size"), String.valueOf(length));
        }
    }

    public static void A0D(FbUserSession fbUserSession, C58829TdN c58829TdN) {
        if (c58829TdN.A05.compareAndSet(false, true)) {
            C58361TBn c58361TBn = c58829TdN.A04;
            FbSharedPreferences fbSharedPreferences = c58361TBn.A00;
            C28051Cd c28051Cd = c58361TBn.A01;
            if (fbSharedPreferences.Ac7(c28051Cd, false)) {
                c58829TdN.A0G(fbUserSession);
                C18N.A1I(fbSharedPreferences.edit(), c28051Cd, false);
                C18960nH.A0G(AbstractC10760Rg.A0Z("GraphCursorDatabase", "_DetectedFlatBufferCorruption"), "Cleared database");
            }
        }
    }

    private void A0E(FbUserSession fbUserSession, Map map) {
        Set<TAK> setA08;
        boolean zContainsKey;
        if (map.isEmpty()) {
            return;
        }
        C57334SlY c57334SlY = ((C58360TBm) C1C7.A04(fbUserSession, 163947)).A01;
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            TAO tao = this.A00;
            synchronized (tao) {
                Set set = (Set) tao.A00.get(strA0h);
                setA08 = set != null ? ImmutableSet.A08(set) : RegularImmutableSet.A05;
            }
            if (setA08.size() > 0) {
                synchronized (c57334SlY) {
                    Preconditions.checkArgument(!AbstractC29281Ij.A0A(strA0h));
                    zContainsKey = c57334SlY.A02.containsKey(strA0h);
                }
                if (zContainsKey) {
                    Object obj = map.get(strA0h);
                    Preconditions.checkNotNull(obj);
                    TET tet = ((C58359TBl) obj).A00;
                    long[] jArrA00 = tet.A00.A01() == 0 ? null : tet.A00();
                    TET tet2 = ((C58359TBl) map.get(strA0h)).A01;
                    long[] jArrA002 = tet2.A00.A01() != 0 ? tet2.A00() : null;
                    int iA01 = c57334SlY.A01(strA0h);
                    for (TAK tak : setA08) {
                        TsG tsGA02 = c57334SlY.A02(strA0h);
                        C56346S2b c56346S2bA03 = A03(this, tsGA02);
                        if (c56346S2bA03 != null) {
                            Preconditions.checkState(AnonymousClass001.A1T(c56346S2bA03.A00));
                            c56346S2bA03.A00 = tsGA02;
                            c56346S2bA03.Asw().A03 = jArrA00;
                            c56346S2bA03.Asw().A04 = jArrA002;
                            c56346S2bA03.Asw().A00 = iA01;
                            C58565TSt c58565TSt = tak.A00;
                            c58565TSt.A04.A00();
                            if (c58565TSt.A0J) {
                                RunnableC59686TvX runnableC59686TvX = new RunnableC59686TvX(AbstractC22358AkJ.A0N(c58565TSt.A01), tak, c56346S2bA03);
                                ReentrantLock reentrantLock = c58565TSt.A0I;
                                if (reentrantLock.tryLock()) {
                                    try {
                                        runnableC59686TvX.run();
                                    } finally {
                                        reentrantLock.unlock();
                                    }
                                } else {
                                    c58565TSt.A0F.add(runnableC59686TvX);
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public static final void A0F(File file) {
        File[] fileArrListFiles;
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        C09U c09u = new C09U(fileArrListFiles);
        while (c09u.hasNext()) {
            File file2 = (File) c09u.next();
            C24750yX.A0F(file2);
            C24750yX.A0G(file2, 0);
            if (file2.isDirectory()) {
                A0F(file2);
            }
            file2.delete();
        }
    }

    public synchronized void A0G(FbUserSession fbUserSession) {
        A0A(AbstractC56224RyX.A0Q(fbUserSession), ((C58360TBm) C1C7.A04(fbUserSession, 163947)).A00.A02);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00c3: INVOKE (r7v0 ?? I:X.0M4), (r6v0 ?? I:int), (r2 I:short) STATIC call: X.RyX.A0u(X.0M4, int, short):void A[Catch: all -> 0x00c7, MD:(X.0M4, int, short):void (m)], block:B:32:0x00c0 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x009c: INVOKE (r5 I:android.database.sqlite.SQLiteDatabase), (r0 I:int) STATIC call: X.03g.A03(android.database.sqlite.SQLiteDatabase, int):void A[Catch: all -> 0x00c7, MD:(android.database.sqlite.SQLiteDatabase, int):void (m), TRY_ENTER], block:B:24:0x009c */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00c0: INVOKE (r5 I:android.database.sqlite.SQLiteDatabase), (r0 I:int) STATIC call: X.03g.A03(android.database.sqlite.SQLiteDatabase, int):void A[Catch: all -> 0x00c7, MD:(android.database.sqlite.SQLiteDatabase, int):void (m), TRY_ENTER], block:B:32:0x00c0 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x008f: INVOKE (r7v1 ?? I:X.0M4), (r6 I:int) STATIC call: X.L6s.A12(X.0M4, int):void A[Catch: all -> 0x00bc, MD:(X.0M4, int):void (m)], block:B:20:0x008a */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00c3: INVOKE (r7v0 ?? I:X.0M4), (r6 I:int), (r2 I:short) STATIC call: X.RyX.A0u(X.0M4, int, short):void A[Catch: all -> 0x00c7, MD:(X.0M4, int, short):void (m)], block:B:32:0x00c0 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x008f: INVOKE (r7 I:X.0M4), (r6 I:int) STATIC call: X.L6s.A12(X.0M4, int):void A[Catch: all -> 0x00bc, MD:(X.0M4, int):void (m)], block:B:20:0x008a */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00c3: INVOKE (r7 I:X.0M4), (r6 I:int), (r2 I:short) STATIC call: X.RyX.A0u(X.0M4, int, short):void A[Catch: all -> 0x00c7, MD:(X.0M4, int, short):void (m)], block:B:32:0x00c0 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x008c: INVOKE (r9 I:java.lang.String), (r0 I:java.lang.String), (r1 I:java.lang.Throwable) STATIC call: X.0nH.A0H(java.lang.String, java.lang.String, java.lang.Throwable):void A[Catch: all -> 0x00bc, MD:(java.lang.String, java.lang.String, java.lang.Throwable):void (m)], block:B:20:0x008a */
    public synchronized void A0H(String str) {
        SQLiteDatabase sQLiteDatabaseA03;
        C0M4 c0m4A0u;
        int iA0u;
        short sA0u;
        String strA0H;
        C0M4 c0m4A12;
        int iA12;
        SQLiteDatabase sQLiteDatabaseA032;
        QuickPerformanceLogger quickPerformanceLoggerA0V;
        FbUserSession fbUserSessionA08;
        C58359TBl c58359TBl;
        try {
            try {
                fbUserSessionA08 = C1BN.A08(AbstractC272018e.A05(65552));
                A0D(fbUserSessionA08, this);
                Preconditions.checkState(!TextUtils.isEmpty(str));
                c58359TBl = new C58359TBl();
                C0M4 c0m4 = this.A02;
                iA12 = 8716298;
                C18N.A0V(c0m4).markerStart(8716298);
                C18N.A0V(c0m4).markerTag(8716298, "GraphCursorDatabase");
                C18N.A0V(c0m4).markerTag(8716298, str);
                SQLiteDatabase sQLiteDatabaseA0Q = AbstractC56224RyX.A0Q(fbUserSessionA08);
                AbstractC058503g.A01(sQLiteDatabaseA0Q, 1304970372);
                try {
                    Cursor cursorA02 = A02(sQLiteDatabaseA0Q, "SELECT _id FROM edges WHERE session_id = ? ", new String[]{str});
                    if (cursorA02 != null) {
                        try {
                            if (cursorA02.moveToFirst()) {
                                int columnIndexOrThrow = cursorA02.getColumnIndexOrThrow("_id");
                                do {
                                    long j = cursorA02.getLong(columnIndexOrThrow);
                                    TET tet = c58359TBl.A01;
                                    tet.A00.A0D(j, tet);
                                } while (cursorA02.moveToNext());
                            }
                            try {
                                cursorA02.close();
                            } catch (Exception unused) {
                            }
                        } catch (Throwable th) {
                            try {
                                cursorA02.close();
                                throw th;
                            } catch (Exception unused2) {
                                throw th;
                            }
                        }
                    }
                    A08(sQLiteDatabaseA0Q, fbUserSessionA08, this, str);
                    sQLiteDatabaseA0Q.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabaseA0Q, 1286668242);
                    quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Throwable th3) {
                AbstractC058503g.A03(sQLiteDatabaseA03, 140589434);
                AbstractC56224RyX.A0u(c0m4A0u, iA0u, sA0u);
                throw th3;
            }
        } catch (SQLException e) {
            C18960nH.A0H(strA0H, "Unable to delete", e);
            AbstractC44813L6s.A12(c0m4A12, iA12);
            if (e instanceof SQLiteFullException) {
                trimToNothing();
            }
            AbstractC058503g.A03(sQLiteDatabaseA032, -966302987);
            quickPerformanceLoggerA0V = C18N.A0V(c0m4A12);
        }
        quickPerformanceLoggerA0V.markerEnd(iA12, (short) 2);
        if (c58359TBl.A01.A00.A01() != 0) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put(str, c58359TBl);
            A0E(fbUserSessionA08, mapA0w);
        }
    }

    @Override // p000X.InterfaceC76653fj
    public synchronized void trimToMinimum() {
        QuickPerformanceLogger quickPerformanceLoggerA0V;
        C57158ShC c57158ShC;
        SQLiteDatabase sQLiteDatabaseA0Q;
        C6GI c6gi;
        HashSet hashSetA0x;
        Cursor cursorA02;
        Cursor cursorA022;
        Cursor cursorA023;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A05(65552));
        A0D(fbUserSessionA08, this);
        C0M4 c0m4 = this.A02;
        C18N.A0V(c0m4).markerStart(8716312);
        C18N.A0V(c0m4).markerTag(8716312, "GraphCursorDatabase");
        try {
            try {
                c57158ShC = ((C58360TBm) C1C7.A04(fbUserSessionA08, 163947)).A00;
                A0C(fbUserSessionA08, c57158ShC, "initial", 8716312);
                sQLiteDatabaseA0Q = AbstractC56224RyX.A0Q(fbUserSessionA08);
                c6gi = new C6GI("session_id", Arrays.asList(((C58360TBm) C1C7.A04(fbUserSessionA08, 163947)).A01.A03()));
                hashSetA0x = AnonymousClass001.A0x();
                cursorA02 = null;
            } catch (Exception unused) {
                AbstractC44813L6s.A12(c0m4, 8716312);
                quickPerformanceLoggerA0V = C18N.A0V(c0m4);
            }
            try {
                Cursor cursorA024 = A02(sQLiteDatabaseA0Q, AbstractC10760Rg.A0k("SELECT DISTINCT file FROM models WHERE _id IN (SELECT DISTINCT confirmed_model FROM edges WHERE ", c6gi.A01(), ")"), c6gi.A02());
                if (cursorA024 != null) {
                    try {
                        if (cursorA024.moveToFirst()) {
                            int columnIndexOrThrow = cursorA024.getColumnIndexOrThrow("file");
                            do {
                                hashSetA0x.add(cursorA024.getString(columnIndexOrThrow));
                            } while (cursorA024.moveToNext());
                        }
                        try {
                            cursorA024.close();
                        } catch (Exception unused2) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursorA02 = cursorA024;
                        try {
                            cursorA02.close();
                        } catch (Exception unused3) {
                            throw th;
                        }
                    }
                }
                try {
                    cursorA02 = A02(sQLiteDatabaseA0Q, AbstractC10760Rg.A0k("SELECT DISTINCT file FROM models WHERE _id IN (SELECT DISTINCT optimistic_model FROM edges WHERE ", c6gi.A01(), ")"), c6gi.A02());
                    if (cursorA02 != null) {
                        if (cursorA02.moveToFirst()) {
                            int columnIndexOrThrow2 = cursorA02.getColumnIndexOrThrow("file");
                            do {
                                hashSetA0x.add(cursorA02.getString(columnIndexOrThrow2));
                            } while (cursorA02.moveToNext());
                        }
                        try {
                            cursorA02.close();
                        } catch (Exception unused4) {
                        }
                    }
                    C18N.A0V(c0m4).markerStart(8716309);
                    try {
                        ImmutableSet immutableSetA09 = ImmutableSet.A09(((C58360TBm) C1C7.A04(fbUserSessionA08, 163947)).A01.A03());
                        AbstractC058503g.A01(sQLiteDatabaseA0Q, 451505856);
                        try {
                            cursorA022 = A02(sQLiteDatabaseA0Q, "SELECT session_id FROM (SELECT session_id, MAX(expiration_time) AS expiration_time FROM chunks GROUP BY session_id) WHERE expiration_time < CAST(? as INTEGER)", new String[]{String.valueOf(((InterfaceC17960lN) this.A01.get()).now())});
                            if (cursorA022 != null) {
                                try {
                                    if (cursorA022.moveToFirst()) {
                                        int columnIndexOrThrow3 = cursorA022.getColumnIndexOrThrow("session_id");
                                        do {
                                            String string = cursorA022.getString(columnIndexOrThrow3);
                                            if (!immutableSetA09.contains(string)) {
                                                A0H(string);
                                            }
                                        } while (cursorA022.moveToNext());
                                        A04(sQLiteDatabaseA0Q);
                                        A0B(sQLiteDatabaseA0Q, "DELETE FROM chunks WHERE session_id NOT IN (SELECT DISTINCT session_id FROM edges)");
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    AbstractC058503g.A03(sQLiteDatabaseA0Q, 1512965639);
                                    if (cursorA022 != null) {
                                        try {
                                            cursorA022.close();
                                        } catch (Exception unused5) {
                                        }
                                    }
                                    throw th;
                                }
                            }
                            sQLiteDatabaseA0Q.setTransactionSuccessful();
                            AbstractC058503g.A03(sQLiteDatabaseA0Q, 624342680);
                            if (cursorA022 != null) {
                                try {
                                    cursorA022.close();
                                } catch (Exception unused6) {
                                }
                            }
                            AbstractC56224RyX.A0u(c0m4, 8716309, (short) 2);
                            C18N.A0V(c0m4).markerStart(8716311);
                            try {
                                A09(sQLiteDatabaseA0Q, c57158ShC, hashSetA0x);
                                AbstractC56224RyX.A0u(c0m4, 8716311, (short) 2);
                                C18N.A0V(c0m4).markerStart(8716310);
                                try {
                                    HashMap mapA0w = AnonymousClass001.A0w();
                                    AbstractC058503g.A01(sQLiteDatabaseA0Q, -684034614);
                                    try {
                                        cursorA023 = A02(sQLiteDatabaseA0Q, "SELECT DISTINCT a.session_id AS session_id, a.sort_key AS sort_key, SUM(b.row_count) AS row_count FROM chunks AS a, (SELECT DISTINCT session_id, sort_key, row_count FROM chunks) AS b WHERE a.session_id = b.session_id AND a.sort_key <= b.sort_key GROUP BY a.session_id, a.sort_key ORDER BY a.sort_key DESC", null);
                                        if (cursorA023 != null) {
                                            try {
                                                if (cursorA023.moveToFirst()) {
                                                    int columnIndexOrThrow4 = cursorA023.getColumnIndexOrThrow("session_id");
                                                    int columnIndexOrThrow5 = cursorA023.getColumnIndexOrThrow("sort_key");
                                                    int columnIndexOrThrow6 = cursorA023.getColumnIndexOrThrow("row_count");
                                                    do {
                                                        String string2 = cursorA023.getString(columnIndexOrThrow4);
                                                        if (!mapA0w.containsKey(string2)) {
                                                            if (cursorA023.getInt(columnIndexOrThrow6) >= (string2.startsWith("FriendsCenter") ? 5000 : 100)) {
                                                                String string3 = cursorA023.getString(columnIndexOrThrow5);
                                                                C58359TBl c58359TBl = new C58359TBl();
                                                                try {
                                                                    int length = string3.length();
                                                                    Preconditions.checkArgument(AnonymousClass001.A1P(length, 24));
                                                                    Cursor cursorA025 = A02(sQLiteDatabaseA0Q, "SELECT _id FROM edges WHERE session_id = ? AND SUBSTR(sort_key, 0, ? + 1) < ?", new String[]{string2, String.valueOf(24), string3});
                                                                    if (cursorA025 != null) {
                                                                        try {
                                                                            if (cursorA025.moveToFirst()) {
                                                                                int columnIndexOrThrow7 = cursorA025.getColumnIndexOrThrow("_id");
                                                                                do {
                                                                                    long j = cursorA025.getLong(columnIndexOrThrow7);
                                                                                    A07(sQLiteDatabaseA0Q, j);
                                                                                    TET tet = c58359TBl.A01;
                                                                                    tet.A00.A0D(j, tet);
                                                                                } while (cursorA025.moveToNext());
                                                                                Preconditions.checkArgument(AnonymousClass001.A1P(length, 24));
                                                                                A00(sQLiteDatabaseA0Q, "chunks", "session_id = ? AND sort_key < ?", new String[]{string2, string3});
                                                                            }
                                                                            try {
                                                                                cursorA025.close();
                                                                            } catch (Exception unused7) {
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            try {
                                                                                cursorA025.close();
                                                                                throw th3;
                                                                            } catch (Exception unused8) {
                                                                                throw th3;
                                                                            }
                                                                        }
                                                                    }
                                                                    mapA0w.put(string2, c58359TBl);
                                                                } catch (Throwable th4) {
                                                                    throw th4;
                                                                }
                                                            }
                                                        }
                                                    } while (cursorA023.moveToNext());
                                                    A04(sQLiteDatabaseA0Q);
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                AbstractC058503g.A03(sQLiteDatabaseA0Q, 1715205500);
                                                if (cursorA023 != null) {
                                                    try {
                                                        cursorA023.close();
                                                    } catch (Exception unused9) {
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                        sQLiteDatabaseA0Q.setTransactionSuccessful();
                                        AbstractC058503g.A03(sQLiteDatabaseA0Q, -611224628);
                                        if (cursorA023 != null) {
                                            try {
                                                cursorA023.close();
                                            } catch (Exception unused10) {
                                            }
                                        }
                                        Preconditions.checkState(!sQLiteDatabaseA0Q.inTransaction());
                                        A0E(fbUserSessionA08, mapA0w);
                                        AbstractC56224RyX.A0u(c0m4, 8716310, (short) 2);
                                        A06(sQLiteDatabaseA0Q);
                                        A0C(fbUserSessionA08, c57158ShC, "final", 8716312);
                                        quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                                        quickPerformanceLoggerA0V.markerEnd(8716312, (short) 2);
                                    } catch (Throwable th6) {
                                        th = th6;
                                        cursorA023 = null;
                                    }
                                } catch (Throwable th7) {
                                    try {
                                        throw th7;
                                    } catch (Throwable th8) {
                                        AbstractC56224RyX.A0u(c0m4, 8716310, (short) 2);
                                        throw th8;
                                    }
                                }
                            } catch (Throwable th9) {
                                AbstractC56224RyX.A0u(c0m4, 8716311, (short) 2);
                                throw th9;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            cursorA022 = null;
                        }
                    } catch (Throwable th11) {
                        AbstractC56224RyX.A0u(c0m4, 8716309, (short) 2);
                        throw th11;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    if (cursorA02 == null) {
                        throw th;
                    }
                    cursorA02.close();
                }
            } catch (Throwable th13) {
                throw th13;
            }
        } catch (Throwable th14) {
            AbstractC56224RyX.A0u(c0m4, 8716312, (short) 2);
            throw th14;
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x009e: INVOKE (r5v0 ?? I:X.0M4), (r4v0 ?? I:int), (r3 I:short) STATIC call: X.RyX.A0u(X.0M4, int, short):void A[Catch: all -> 0x00a2, MD:(X.0M4, int, short):void (m), TRY_ENTER], block:B:19:0x009e */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x009e: INVOKE (r5v0 ?? I:X.0M4), (r4 I:int), (r3 I:short) STATIC call: X.RyX.A0u(X.0M4, int, short):void A[Catch: all -> 0x00a2, MD:(X.0M4, int, short):void (m), TRY_ENTER], block:B:19:0x009e */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x009e: INVOKE (r5 I:X.0M4), (r4 I:int), (r3 I:short) STATIC call: X.RyX.A0u(X.0M4, int, short):void A[Catch: all -> 0x00a2, MD:(X.0M4, int, short):void (m), TRY_ENTER], block:B:19:0x009e */
    @Override // p000X.InterfaceC76653fj
    public synchronized void trimToNothing() {
        C0M4 c0m4A0u;
        int iA0u;
        short sA0u;
        QuickPerformanceLogger quickPerformanceLoggerA0V;
        C57158ShC c57158ShC;
        SQLiteDatabase sQLiteDatabaseA0Q;
        try {
            FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A05(65552));
            A0D(fbUserSessionA08, this);
            C0M4 c0m4 = this.A02;
            C18N.A0V(c0m4).markerStart(8716316);
            try {
                c57158ShC = ((C58360TBm) C1C7.A04(fbUserSessionA08, 163947)).A00;
                A0C(fbUserSessionA08, c57158ShC, "initial", 8716316);
                sQLiteDatabaseA0Q = AbstractC56224RyX.A0Q(fbUserSessionA08);
                AbstractC058503g.A01(sQLiteDatabaseA0Q, -1267785528);
            } catch (Exception unused) {
                AbstractC44813L6s.A12(c0m4, 8716316);
                quickPerformanceLoggerA0V = C18N.A0V(c0m4);
            }
            try {
                C6GI c6gi = new C6GI("session_id", Arrays.asList(((C58360TBm) C1C7.A04(fbUserSessionA08, 163947)).A01.A03()), true);
                A00(sQLiteDatabaseA0Q, "edges", c6gi.A01(), c6gi.A02());
                A00(sQLiteDatabaseA0Q, "chunks", c6gi.A01(), c6gi.A02());
                A04(sQLiteDatabaseA0Q);
                sQLiteDatabaseA0Q.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabaseA0Q, -1225330227);
                A06(sQLiteDatabaseA0Q);
                A09(sQLiteDatabaseA0Q, c57158ShC, Collections.emptySet());
                A0C(fbUserSessionA08, c57158ShC, "final", 8716316);
                quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                quickPerformanceLoggerA0V.markerEnd(8716316, (short) 2);
            } catch (Throwable th) {
                AbstractC058503g.A03(sQLiteDatabaseA0Q, -726937922);
                throw th;
            }
        } catch (Throwable th2) {
            AbstractC56224RyX.A0u(c0m4A0u, iA0u, sA0u);
            throw th2;
        }
    }
}

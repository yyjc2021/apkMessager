package p000X;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.crudolib.sqliteproc.annotations.DefaultDataMigrator;
import com.facebook.crudolib.sqliteproc.annotations.DropAllTablesDataMigrator;
import com.facebook.crudolib.sqliteproc.annotations.DropTableDataMigrator;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.4Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C90644Kw {
    public final U82 A00;
    public final C883749u A01;
    public final C4ZU A02;
    public final boolean A03;
    public final C4LC A04;

    public C90644Kw(U82 u82, C4LC c4lc, C4ZU c4zu, boolean z) {
        this.A00 = u82;
        this.A02 = c4zu;
        this.A01 = new C883749u(u82);
        this.A03 = z;
        this.A04 = c4lc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private C101234o1 A00(SQLiteDatabase sQLiteDatabase, C883749u c883749u, C4ZZ c4zz, C101214nz c101214nz, C4ZU c4zu, Set set, C101184nw[] c101184nwArr, int i) {
        int i2;
        C101234o1 c101234o1;
        String str;
        SQLException sQLException;
        StringBuilder sbA0k;
        StringBuilder sb;
        AbstractC11170Te.A02("migrateTable", -314132230);
        try {
            String str2 = c101214nz.A01;
            C101184nw[] c101184nwArrA09 = A09(c883749u, str2);
            boolean z = false;
            boolean z2 = false;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            ArrayList arrayListA0t5 = AnonymousClass001.A0t();
            ArrayList arrayListA0t6 = AnonymousClass001.A0t();
            HashMap map = new HashMap(c101184nwArr.length);
            for (C101184nw c101184nw : c101184nwArr) {
                map.put(c101184nw.A05, c101184nw);
            }
            for (C101184nw c101184nw2 : c101184nwArrA09) {
                C101184nw c101184nw3 = (C101184nw) map.remove(c101184nw2.A05);
                if (c101184nw3 == null) {
                    arrayListA0t5.add(c101184nw2.A05);
                } else if (!c101184nw3.equals(c101184nw2)) {
                    if (c101184nw2.A0C || !c101184nw3.A0C) {
                        C4T2 c4t2 = new C4T2();
                        c4t2.A01 = c101184nw2;
                        c4t2.A00 = c101184nw3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(c4t2);
                    } else {
                        arrayListA0t4.add(c101184nw3);
                        String str3 = c101184nw3.A02;
                        if (DropAllTablesDataMigrator.class.getName().equals(str3)) {
                            z = true;
                        } else if (DropTableDataMigrator.class.getName().equals(str3)) {
                            z2 = true;
                        }
                    }
                }
            }
            for (C101184nw c101184nw4 : map.values()) {
                if (!c101184nw4.A0C) {
                    if (c101184nw4.A0A) {
                        arrayListA0t2.add(c101184nw4);
                        if (c101184nw4.A04 != null && c101184nw4.A03 != null && (!c101184nw4.A0D || c101184nw4.A01 != null)) {
                            arrayListA0t6.add(new Pair(c101184nw4.A05, "foreign_key_violation_added_column"));
                        }
                        String str4 = c101184nw4.A00;
                        if (DropAllTablesDataMigrator.class.getName().equals(str4)) {
                            z = true;
                        } else if (DropTableDataMigrator.class.getName().equals(str4)) {
                            z2 = true;
                        }
                    } else {
                        arrayListA0t3.add(c101184nw4.A05);
                    }
                }
            }
            C113555Ui c113555Ui = new C113555Ui();
            c113555Ui.A04 = Collections.unmodifiableList(Arrays.asList(c101184nwArrA09));
            c113555Ui.A03 = Collections.unmodifiableList(Arrays.asList(c101184nwArr));
            c113555Ui.A02 = Collections.unmodifiableList(arrayListA0t);
            c113555Ui.A00 = Collections.unmodifiableList(arrayListA0t2);
            c113555Ui.A01 = Collections.unmodifiableList(arrayListA0t3);
            c113555Ui.A06 = Collections.unmodifiableList(arrayListA0t4);
            c113555Ui.A07 = Collections.unmodifiableList(arrayListA0t5);
            List listUnmodifiableList = Collections.unmodifiableList(arrayListA0t6);
            c113555Ui.A05 = listUnmodifiableList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            List list = c113555Ui.A02;
            List list2 = c113555Ui.A00;
            List list3 = c113555Ui.A06;
            List list4 = c113555Ui.A07;
            List list5 = c113555Ui.A01;
            if (z) {
                set.add("data_migration");
            }
            if (!list4.isEmpty()) {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("You must use @Deleted to remove columns: ");
                sbA0k2.append(list4);
                sb = sbA0k2;
            } else if (!list5.isEmpty()) {
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                sbA0k3.append("You must use @Added to add columns: ");
                sbA0k3.append(list5);
                sb = sbA0k3;
            } else if (list.isEmpty()) {
                if (listUnmodifiableList.isEmpty()) {
                    if (z2 || z) {
                        C101194nx[] c101194nxArrAsv = c4zu.Asv(i);
                        String strA0Z = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", str2);
                        AbstractC058503g.A00(-463443053);
                        sQLiteDatabase.execSQL(strA0Z);
                        AbstractC058503g.A00(-474708895);
                        A03(sQLiteDatabase, str2, c101184nwArr, c101194nxArrAsv);
                        i2 = 3;
                        if (z) {
                            i2 = 5;
                        }
                    } else {
                        if (!list2.isEmpty()) {
                            int size = list2.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                C101184nw c101184nw5 = (C101184nw) list2.get(i3);
                                StringBuilder sbA0k4 = AnonymousClass001.A0k();
                                sbA0k4.append("ALTER TABLE ");
                                sbA0k4.append(str2);
                                sbA0k4.append(' ');
                                sbA0k4.append("ADD COLUMN ");
                                A06(c101184nw5, sbA0k4);
                                String string = sbA0k4.toString();
                                AbstractC058503g.A00(-309648884);
                                sQLiteDatabase.execSQL(string);
                                AbstractC058503g.A00(-386407652);
                            }
                        }
                        if (list3.isEmpty()) {
                            String str5 = c101214nz.A00;
                            Object[] objArr = {"sqliteproc_metadata ", new String[]{"_id", "index_hash"}, "table_name = ?", new String[]{String.valueOf(str2)}, null, null, null};
                            Object obj = objArr[5];
                            U82 u82 = c883749u.A00;
                            Cursor cursorRawQuery = obj != null ? u82.AVx().rawQuery((String) objArr[5], (String[]) objArr[6]) : u82.AVx().query((String) objArr[0], (String[]) objArr[1], (String) objArr[2], (String[]) objArr[3], null, null, (String) objArr[4]);
                            if (cursorRawQuery == null) {
                                throw AnonymousClass001.A0L("cursor is null");
                            }
                            try {
                                if (cursorRawQuery.isClosed()) {
                                    String stackTraceString = Log.getStackTraceString(null);
                                    C18960nH.A0E("AbstractDAOItem", stackTraceString);
                                    throw C18O.A0W("Can't access DAO when it is already closed: ", stackTraceString);
                                }
                                String string2 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getString(1) : null;
                                cursorRawQuery.close();
                                if (!str5.equals(string2)) {
                                    C4VT.A00(sQLiteDatabase, "recreate_indices_savepoint");
                                    try {
                                        try {
                                            C101194nx[] c101194nxArrAsv2 = this.A02.Asv(i);
                                            AbstractC11170Te.A02("recreateIndices", -1205995402);
                                            try {
                                                String strA0k = AbstractC10760Rg.A0k("sqlite_autoindex_", str2, "_");
                                                Cursor cursorRawQuery2 = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type == 'index' AND tbl_name == ?", new String[]{str2});
                                                while (cursorRawQuery2.moveToNext()) {
                                                    try {
                                                        String string3 = cursorRawQuery2.getString(0);
                                                        if (string3 != null && !string3.startsWith(strA0k)) {
                                                            String strA0Z2 = AbstractC10760Rg.A0Z("DROP INDEX ", string3);
                                                            AbstractC058503g.A00(392715864);
                                                            sQLiteDatabase.execSQL(strA0Z2);
                                                            AbstractC058503g.A00(-94312165);
                                                        }
                                                    } catch (Throwable th) {
                                                        cursorRawQuery2.close();
                                                        throw th;
                                                    }
                                                }
                                                cursorRawQuery2.close();
                                                A04(sQLiteDatabase, str2, c101194nxArrAsv2);
                                                AbstractC11170Te.A00(259119985);
                                                C4VT.A01(sQLiteDatabase, "recreate_indices_savepoint");
                                            } catch (Throwable th2) {
                                                AbstractC11170Te.A00(-1098610923);
                                                throw th2;
                                            }
                                        } catch (SQLException e) {
                                            C4VT.A02(sQLiteDatabase, "recreate_indices_savepoint");
                                            C4VT.A01(sQLiteDatabase, "recreate_indices_savepoint");
                                            c4zz.BzX(e, "Error recreating indices, so dropping database");
                                            str = "Detected exception when recreating indices: ";
                                            sbA0k = AnonymousClass001.A0k();
                                            sQLException = e;
                                        }
                                    } catch (Throwable th3) {
                                        C4VT.A01(sQLiteDatabase, "recreate_indices_savepoint");
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                cursorRawQuery.close();
                                throw th4;
                            }
                        }
                        if (!list3.isEmpty() || !list2.isEmpty()) {
                            c101234o1 = new C101234o1(c113555Ui, 6);
                            AbstractC11170Te.A00(1158937850);
                            return c101234o1;
                        }
                        i2 = 2;
                    }
                    c101234o1 = new C101234o1(null, i2);
                    AbstractC11170Te.A00(1158937850);
                    return c101234o1;
                }
                str = "Detected other columns introducing illegal changes: ";
                sbA0k = AnonymousClass001.A0k();
                sQLException = listUnmodifiableList;
                sbA0k.append(str);
                sbA0k.append(sQLException);
                sb = sbA0k;
            } else {
                StringBuilder sbA0k5 = AnonymousClass001.A0k();
                sbA0k5.append("Modification of columns is not permitted, use @Deleted and a new column instead: ");
                sbA0k5.append(list);
                sb = sbA0k5;
            }
            throw AnonymousClass001.A0q(AbstractC10760Rg.A0x("[", str2, "]: ", sb.toString()));
        } catch (Throwable th5) {
            AbstractC11170Te.A00(-1248369900);
            throw th5;
        }
    }

    public static void A01(SQLiteDatabase sQLiteDatabase, C4ZZ c4zz, C101214nz c101214nz, C101184nw[] c101184nwArr, C101194nx[] c101194nxArr) throws SQLException {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = c101184nwArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            C101184nw c101184nw = c101184nwArr[i];
            if (!c101184nw.A0C) {
                sbA0k.append(c101184nw.A05);
                break;
            }
            i++;
        }
        while (true) {
            i++;
            if (i >= length) {
                break;
            }
            C101184nw c101184nw2 = c101184nwArr[i];
            if (!c101184nw2.A0C) {
                sbA0k.append(", ");
                sbA0k.append(c101184nw2.A05);
            }
        }
        String string = sbA0k.toString();
        if (!TextUtils.isEmpty(string)) {
            C4VT.A00(sQLiteDatabase, "recreate_table_savepoint");
            try {
                try {
                    String str = c101214nz.A01;
                    String strA0Z = AbstractC10760Rg.A0Z("_temp_", str);
                    A03(sQLiteDatabase, strA0Z, c101184nwArr, c101194nxArr);
                    String str2 = String.format("INSERT OR IGNORE INTO %s (%s) SELECT %s FROM %s", strA0Z, string, string, str);
                    AbstractC058503g.A00(787066303);
                    sQLiteDatabase.execSQL(str2);
                    AbstractC058503g.A00(777775661);
                    String strA0Z2 = AbstractC10760Rg.A0Z("DROP TABLE ", str);
                    AbstractC058503g.A00(-2036823505);
                    sQLiteDatabase.execSQL(strA0Z2);
                    AbstractC058503g.A00(1172688247);
                    A03(sQLiteDatabase, str, c101184nwArr, c101194nxArr);
                    String str3 = String.format("INSERT OR IGNORE INTO %s (%s) SELECT %s FROM %s", str, string, string, strA0Z);
                    AbstractC058503g.A00(787066303);
                    sQLiteDatabase.execSQL(str3);
                    AbstractC058503g.A00(777775661);
                    String strA0Z3 = AbstractC10760Rg.A0Z("DROP TABLE ", strA0Z);
                    AbstractC058503g.A00(875723827);
                    sQLiteDatabase.execSQL(strA0Z3);
                    AbstractC058503g.A00(-567561128);
                    return;
                } catch (SQLException e) {
                    C4VT.A02(sQLiteDatabase, "recreate_table_savepoint");
                    C4VT.A01(sQLiteDatabase, "recreate_table_savepoint");
                    c4zz.BzX(e, AbstractC10760Rg.A0k("Failed to migrate data for table ", c101214nz.A01, "."));
                }
            } finally {
                C4VT.A01(sQLiteDatabase, "recreate_table_savepoint");
            }
        }
        String str4 = c101214nz.A01;
        String strA0Z4 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", str4);
        AbstractC058503g.A00(-463443053);
        sQLiteDatabase.execSQL(strA0Z4);
        AbstractC058503g.A00(-474708895);
        A03(sQLiteDatabase, str4, c101184nwArr, c101194nxArr);
    }

    public static void A02(SQLiteDatabase sQLiteDatabase, C4ZZ c4zz, C4UB c4ub, String str) throws SQLException {
        StringBuilder sbA0n;
        String str2;
        boolean z;
        InterfaceC93284Yo interfaceC93284Yo;
        String strA00 = C18M.A00(737);
        c4zz.BzQ();
        try {
            interfaceC93284Yo = (InterfaceC93284Yo) Class.forName(str).newInstance();
            C4VT.A00(sQLiteDatabase, "migrate_data_savepoint");
        } catch (ClassNotFoundException e) {
            e = e;
            sbA0n = AnonymousClass001.A0n(strA00);
            sbA0n.append(str);
            str2 = " because class was not found.";
            c4zz.BzX(e, AnonymousClass001.A0e(str2, sbA0n));
            z = false;
            c4zz.BzP(str, z);
        } catch (IllegalAccessException e2) {
            e = e2;
            sbA0n = AnonymousClass001.A0n(strA00);
            sbA0n.append(str);
            str2 = " because constructor is not accessible.";
            c4zz.BzX(e, AnonymousClass001.A0e(str2, sbA0n));
            z = false;
            c4zz.BzP(str, z);
        } catch (InstantiationException e3) {
            e = e3;
            sbA0n = AnonymousClass001.A0n(strA00);
            sbA0n.append(str);
            str2 = " because class does not have empty constructor.";
            c4zz.BzX(e, AnonymousClass001.A0e(str2, sbA0n));
            z = false;
            c4zz.BzP(str, z);
        }
        try {
            try {
                interfaceC93284Yo.BkG(sQLiteDatabase, c4ub);
                C4VT.A01(sQLiteDatabase, "migrate_data_savepoint");
                z = true;
            } catch (EO2 e4) {
                e = e4;
                C4VT.A02(sQLiteDatabase, "migrate_data_savepoint");
                C4VT.A01(sQLiteDatabase, "migrate_data_savepoint");
                c4zz.BzX(e, AbstractC10760Rg.A0k("Failed to migrate data with ", AnonymousClass001.A0X(interfaceC93284Yo), "."));
                z = false;
                c4zz.BzP(str, z);
            } catch (SQLException e5) {
                e = e5;
                C4VT.A02(sQLiteDatabase, "migrate_data_savepoint");
                C4VT.A01(sQLiteDatabase, "migrate_data_savepoint");
                c4zz.BzX(e, AbstractC10760Rg.A0k("Failed to migrate data with ", AnonymousClass001.A0X(interfaceC93284Yo), "."));
                z = false;
                c4zz.BzP(str, z);
            }
            c4zz.BzP(str, z);
        } catch (Throwable th) {
            C4VT.A01(sQLiteDatabase, "migrate_data_savepoint");
            throw th;
        }
    }

    public static void A03(SQLiteDatabase sQLiteDatabase, String str, C101184nw[] c101184nwArr, C101194nx[] c101194nxArr) {
        AbstractC11170Te.A02("createTableWithIndices", 1251039575);
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("CREATE TABLE ");
            sb.append(str);
            sb.append(" (");
            int length = c101184nwArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                C101184nw c101184nw = c101184nwArr[i];
                if (!c101184nw.A0C) {
                    A06(c101184nw, sb);
                    break;
                }
                i++;
            }
            while (true) {
                i++;
                if (i >= length) {
                    sb.append(')');
                    String string = sb.toString();
                    AbstractC058503g.A00(-1434718027);
                    sQLiteDatabase.execSQL(string);
                    AbstractC058503g.A00(478050478);
                    A04(sQLiteDatabase, str, c101194nxArr);
                    AbstractC11170Te.A00(-16535361);
                    return;
                }
                C101184nw c101184nw2 = c101184nwArr[i];
                if (!c101184nw2.A0C) {
                    sb.append(", ");
                    A06(c101184nw2, sb);
                }
            }
        } catch (Throwable th) {
            AbstractC11170Te.A00(1228390264);
            throw th;
        }
    }

    public static void A04(SQLiteDatabase sQLiteDatabase, String str, C101194nx[] c101194nxArr) throws SQLException {
        for (C101194nx c101194nx : c101194nxArr) {
            StringBuilder sb = new StringBuilder();
            sb.append("CREATE ");
            if (c101194nx.A00) {
                sb.append("UNIQUE ");
            }
            sb.append("INDEX ");
            sb.append(str);
            String[] strArr = c101194nx.A01;
            int length = strArr.length;
            for (String str2 : strArr) {
                sb.append("_");
                sb.append(str2);
            }
            sb.append(" ON ");
            sb.append(str);
            sb.append("(");
            sb.append(strArr[0]);
            String[] strArr2 = c101194nx.A02;
            String str3 = strArr2[0];
            if (!str3.isEmpty()) {
                sb.append(" ");
                sb.append(str3);
            }
            for (int i = 1; i < length; i++) {
                sb.append(',');
                sb.append(strArr[i]);
                if (!strArr2[i].isEmpty()) {
                    sb.append(" ");
                    sb.append(strArr2[i]);
                }
            }
            sb.append(")");
            String string = sb.toString();
            AbstractC058503g.A00(-1493524764);
            sQLiteDatabase.execSQL(string);
            AbstractC058503g.A00(-1741596280);
        }
    }

    public static void A05(U82 u82, String str, Map map, Set set) throws SQLException {
        if (set.contains(str)) {
            return;
        }
        if (map.containsKey(str)) {
            Iterator it = ((Set) map.get(str)).iterator();
            while (it.hasNext()) {
                A05(u82, AnonymousClass001.A0h(it), map, set);
            }
        }
        SQLiteDatabase sQLiteDatabaseAVx = u82.AVx();
        String strA0Z = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", str);
        AbstractC058503g.A00(1523472672);
        sQLiteDatabaseAVx.execSQL(strA0Z);
        AbstractC058503g.A00(-2022094031);
        SQLiteDatabase sQLiteDatabaseAVx2 = u82.AVx();
        sQLiteDatabaseAVx2.delete("sqliteproc_schema", "table_name = ?", new String[]{str});
        sQLiteDatabaseAVx2.delete("sqliteproc_metadata", "table_name = ?", new String[]{str});
        set.add(str);
    }

    public static void A06(C101184nw c101184nw, StringBuilder sb) {
        sb.append(c101184nw.A05);
        sb.append(" ");
        sb.append(c101184nw.A09);
        sb.append(" ");
        String str = c101184nw.A01;
        if (str != null) {
            sb.append("DEFAULT ");
            sb.append(str);
            sb.append(" ");
        }
        if (!c101184nw.A0D) {
            sb.append("NOT NULL ");
        }
        if (c101184nw.A0E) {
            sb.append("PRIMARY KEY ");
        }
        if (c101184nw.A0B) {
            sb.append("AUTOINCREMENT ");
        }
        String str2 = c101184nw.A04;
        if (str2 == null && c101184nw.A03 == null) {
            return;
        }
        sb.append("REFERENCES ");
        sb.append(str2);
        sb.append("(");
        sb.append(c101184nw.A03);
        sb.append(")");
        sb.append(" ON UPDATE ");
        sb.append(c101184nw.A07);
        sb.append(" ON DELETE ");
        sb.append(c101184nw.A06);
    }

    public static void A07(String str, Map map, C101184nw[] c101184nwArr) {
        for (C101184nw c101184nw : c101184nwArr) {
            String str2 = c101184nw.A04;
            if (str2 != null) {
                Set setA0x = (Set) map.get(str2);
                if (setA0x == null) {
                    setA0x = AnonymousClass001.A0x();
                    map.put(str2, setA0x);
                }
                setA0x.add(str);
            }
        }
    }

    public static boolean A08(String str) {
        return (TextUtils.isEmpty(str) || DefaultDataMigrator.class.getName().equals(str) || DropTableDataMigrator.class.getName().equals(str) || DropAllTablesDataMigrator.class.getName().equals(str)) ? false : true;
    }

    public static C101184nw[] A09(C883749u c883749u, String str) {
        Object[] objArr = {"sqliteproc_schema ", new String[]{"_id", "name", "type_name", "default_value", "is_nullable", "is_primary", "is_autoincrement", "is_deleted", "is_added", "foreign_table", "foreign_column", "on_foreign_key_update", "on_foreign_key_delete"}, "table_name = ?", new String[]{String.valueOf(str)}, null, null, null};
        Object obj = objArr[5];
        U82 u82 = c883749u.A00;
        Cursor cursorRawQuery = obj != null ? u82.AVx().rawQuery((String) objArr[5], (String[]) objArr[6]) : u82.AVx().query((String) objArr[0], (String[]) objArr[1], (String) objArr[2], (String[]) objArr[3], null, null, (String) objArr[4]);
        if (cursorRawQuery == null) {
            throw AnonymousClass001.A0L("cursor is null");
        }
        try {
            if (cursorRawQuery.isClosed()) {
                String stackTraceString = Log.getStackTraceString(null);
                C18960nH.A0E("AbstractDAOItem", stackTraceString);
                throw C18O.A0W("Can't access DAO when it is already closed: ", stackTraceString);
            }
            C101184nw[] c101184nwArr = new C101184nw[cursorRawQuery.getCount()];
            int i = 0;
            while (!cursorRawQuery.isClosed()) {
                if (!cursorRawQuery.moveToNext()) {
                    return c101184nwArr;
                }
                if (cursorRawQuery.getString(1) != null && cursorRawQuery.getString(2) != null) {
                    c101184nwArr[i] = new C101184nw(cursorRawQuery.getString(1), cursorRawQuery.getString(2), cursorRawQuery.getString(3), null, null, null, cursorRawQuery.getString(9), cursorRawQuery.getString(10), cursorRawQuery.getString(11), cursorRawQuery.getString(12), AnonymousClass001.A1N(cursorRawQuery.getInt(4)), AnonymousClass001.A1N(cursorRawQuery.getInt(5)), AnonymousClass001.A1N(cursorRawQuery.getInt(6)), AnonymousClass001.A1N(cursorRawQuery.getInt(7)), AnonymousClass001.A1N(cursorRawQuery.getInt(8)));
                }
                i++;
            }
            String stackTraceString2 = Log.getStackTraceString(null);
            C18960nH.A0E("AbstractDAOItem", stackTraceString2);
            throw C18O.A0W("Can't access DAO when it is already closed: ", stackTraceString2);
        } finally {
            cursorRawQuery.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00aa A[Catch: SQLiteException -> 0x027e, all -> 0x0327, TryCatch #2 {SQLiteException -> 0x027e, blocks: (B:8:0x0049, B:11:0x0068, B:13:0x007d, B:21:0x00b6, B:17:0x00a4, B:19:0x00aa, B:28:0x00c8, B:31:0x00cf, B:25:0x00c2, B:14:0x0086, B:16:0x008e, B:33:0x00d7, B:35:0x00dd, B:37:0x00e9, B:38:0x00f7, B:39:0x0101, B:41:0x0107, B:43:0x0112, B:44:0x011c, B:46:0x0122, B:48:0x0141, B:49:0x0145, B:51:0x014c, B:52:0x015f, B:54:0x0165, B:56:0x0173, B:57:0x0184, B:58:0x018a, B:60:0x0190, B:62:0x019e, B:63:0x01af, B:64:0x01b2, B:66:0x01b9, B:68:0x01ce, B:69:0x01db, B:80:0x022b, B:81:0x023d, B:83:0x0243, B:84:0x0271, B:70:0x01de, B:72:0x01e5, B:74:0x01fa, B:75:0x0207, B:79:0x020f), top: B:116:0x0049, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A(C4ZZ c4zz) {
        int i;
        boolean z;
        int i2;
        C101234o1 c101234o1A00;
        int i3;
        C883749u c883749u = this.A01;
        String strA00 = C4I2.A00(c883749u, "__database__");
        C4ZU c4zu = this.A02;
        if (c4zu.Aih().A00.equals(strA00)) {
            return;
        }
        boolean z2 = this.A03;
        if (!z2) {
            c4zz.BzW();
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        HashSet hashSetA01 = C4I2.A01(c883749u);
        HashSet hashSet = new HashSet(4);
        U82 u82 = this.A00;
        SQLiteDatabase sQLiteDatabaseAVx = u82.AVx();
        AbstractC058503g.A01(sQLiteDatabaseAVx, 1806125608);
        try {
            try {
                AbstractC058503g.A00(587199720);
                sQLiteDatabaseAVx.execSQL("PRAGMA defer_foreign_keys = ON");
                AbstractC058503g.A00(-238554985);
                C101214nz[] c101214nzArrBHi = c4zu.BHi();
                int length = c101214nzArrBHi.length;
                z = false;
                for (int i4 = 0; i4 < length; i4++) {
                    C101214nz c101214nz = c101214nzArrBHi[i4];
                    C101184nw[] c101184nwArrAf9 = c4zu.Af9(i4);
                    String str = c101214nz.A01;
                    hashSetA01.remove(str);
                    String strA002 = C4I2.A00(c883749u, str);
                    if (strA002 == null) {
                        A03(sQLiteDatabaseAVx, str, c101184nwArrAf9, c4zu.Asv(i4));
                        i2 = 4;
                    } else if (((C47Y) c101214nz).A00.equals(strA002)) {
                        i2 = 1;
                    } else {
                        c101234o1A00 = A00(sQLiteDatabaseAVx, c883749u, c4zz, c101214nz, c4zu, hashSet, c101184nwArrAf9, i4);
                        i3 = c101234o1A00.A00;
                        if (i3 == 1) {
                            C4I2.A03(sQLiteDatabaseAVx, str, c101184nwArrAf9);
                            C4I2.A02(sQLiteDatabaseAVx, str, ((C47Y) c101214nz).A00, c101214nz.A00);
                            if (i3 == 5) {
                                z = true;
                            } else if (i3 == 3) {
                                arrayList.add(str);
                            } else if (i3 == 6) {
                                sparseArray.put(i4, c101234o1A00.A01);
                            }
                        }
                    }
                    c101234o1A00 = new C101234o1(null, i2);
                    i3 = c101234o1A00.A00;
                    if (i3 == 1) {
                    }
                }
                if (z) {
                    int size = sparseArray.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        int iKeyAt = sparseArray.keyAt(i5);
                        C113555Ui c113555Ui = (C113555Ui) sparseArray.get(iKeyAt);
                        Preconditions.checkNotNull(c113555Ui);
                        if (!c113555Ui.A06.isEmpty()) {
                            A01(sQLiteDatabaseAVx, c4zz, c101214nzArrBHi[iKeyAt], c4zu.Af9(iKeyAt), c4zu.Asv(iKeyAt));
                        }
                    }
                    for (C101214nz c101214nz2 : c101214nzArrBHi) {
                        String strA0Z = AbstractC10760Rg.A0Z("DELETE FROM ", c101214nz2.A01);
                        AbstractC058503g.A00(-1292425346);
                        sQLiteDatabaseAVx.execSQL(strA0Z);
                        AbstractC058503g.A00(-337255030);
                    }
                } else {
                    if (!arrayList.isEmpty()) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        C101214nz[] c101214nzArrBHi2 = c4zu.BHi();
                        int length2 = c101214nzArrBHi2.length;
                        for (int i6 = 0; i6 < length2; i6++) {
                            A07(c101214nzArrBHi2[i6].A01, mapA0w, c4zu.Af9(i6));
                        }
                        HashSet hashSet2 = new HashSet(arrayList);
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        while (!arrayList2.isEmpty()) {
                            Object objRemove = arrayList2.remove(0);
                            if (mapA0w.containsKey(objRemove)) {
                                Iterator it = ((Set) mapA0w.get(objRemove)).iterator();
                                while (it.hasNext()) {
                                    String strA0h = AnonymousClass001.A0h(it);
                                    String strA0Z2 = AbstractC10760Rg.A0Z("DELETE FROM ", strA0h);
                                    AbstractC058503g.A00(-1292425346);
                                    sQLiteDatabaseAVx.execSQL(strA0Z2);
                                    AbstractC058503g.A00(-337255030);
                                    if (hashSet2.add(strA0h)) {
                                        arrayList2.add(strA0h);
                                    }
                                }
                            }
                        }
                    }
                    int size2 = sparseArray.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        int iKeyAt2 = sparseArray.keyAt(i7);
                        C113555Ui c113555Ui2 = (C113555Ui) sparseArray.get(iKeyAt2);
                        Preconditions.checkNotNull(c113555Ui2);
                        for (C101184nw c101184nw : c113555Ui2.A06) {
                            String str2 = c101184nw.A02;
                            if (A08(str2)) {
                                A02(sQLiteDatabaseAVx, c4zz, new C4UB(c113555Ui2, c101214nzArrBHi[iKeyAt2].A01, c101184nw.A05, c101184nw.A08), str2);
                            }
                        }
                        for (C101184nw c101184nw2 : c113555Ui2.A00) {
                            String str3 = c101184nw2.A00;
                            if (A08(str3)) {
                                A02(sQLiteDatabaseAVx, c4zz, new C4UB(c113555Ui2, c101214nzArrBHi[iKeyAt2].A01, c101184nw2.A05, c101184nw2.A08), str3);
                            }
                        }
                    }
                    int size3 = sparseArray.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        int iKeyAt3 = sparseArray.keyAt(i8);
                        C113555Ui c113555Ui3 = (C113555Ui) sparseArray.get(iKeyAt3);
                        Preconditions.checkNotNull(c113555Ui3);
                        if (!c113555Ui3.A06.isEmpty()) {
                            A01(sQLiteDatabaseAVx, c4zz, c101214nzArrBHi[iKeyAt3], c4zu.Af9(iKeyAt3), c4zu.Asv(iKeyAt3));
                        }
                    }
                }
                C4I2.A02(u82.AVx(), "__database__", c4zu.Aih().A00, null);
                Iterator it2 = hashSetA01.iterator();
                while (it2.hasNext()) {
                    String strA0h2 = AnonymousClass001.A0h(it2);
                    String strA0Z3 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", strA0h2);
                    AbstractC058503g.A00(-1831239079);
                    sQLiteDatabaseAVx.execSQL(strA0Z3);
                    AbstractC058503g.A00(377374831);
                    sQLiteDatabaseAVx.delete("sqliteproc_schema", "table_name = ?", new String[]{strA0h2});
                    sQLiteDatabaseAVx.delete("sqliteproc_metadata", "table_name = ?", new String[]{strA0h2});
                }
                sQLiteDatabaseAVx.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabaseAVx, 1497886630);
            } catch (SQLiteException e) {
                c4zz.BzX(e, "Error migrating database");
                AbstractC058503g.A03(sQLiteDatabaseAVx, 581579722);
                C18960nH.A0G("SchemaMigrator", "Failed to migrate database, so using fallback that safely drops/recreates all tables.");
                sQLiteDatabaseAVx = u82.AVx();
                AbstractC058503g.A01(sQLiteDatabaseAVx, -652041695);
                try {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    Iterator it3 = C4I2.A01(c883749u).iterator();
                    while (it3.hasNext()) {
                        String strA0h3 = AnonymousClass001.A0h(it3);
                        A07(strA0h3, mapA0w2, A09(c883749u, strA0h3));
                    }
                    Iterator it4 = C4I2.A01(c883749u).iterator();
                    while (it4.hasNext()) {
                        A05(u82, AnonymousClass001.A0h(it4), mapA0w2, hashSetA0x);
                    }
                    C101214nz[] c101214nzArrBHi3 = c4zu.BHi();
                    for (int i9 = 0; i9 < c101214nzArrBHi3.length; i9++) {
                        C101214nz c101214nz3 = c101214nzArrBHi3[i9];
                        String str4 = c101214nz3.A01;
                        C101194nx[] c101194nxArrAsv = c4zu.Asv(i9);
                        C101184nw[] c101184nwArrAf92 = c4zu.Af9(i9);
                        A03(u82.AVx(), str4, c101184nwArrAf92, c101194nxArrAsv);
                        C4I2.A03(u82.AVx(), str4, c101184nwArrAf92);
                        C4I2.A02(u82.AVx(), str4, ((C47Y) c101214nz3).A00, c101214nz3.A00);
                    }
                    C4I2.A02(u82.AVx(), "__database__", c4zu.Aih().A00, null);
                    sQLiteDatabaseAVx.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabaseAVx, -1254626903);
                } catch (Throwable th) {
                    th = th;
                    i = 2063064401;
                    AbstractC058503g.A03(sQLiteDatabaseAVx, i);
                    throw th;
                }
            }
            if (z) {
                c4zz.BoS(hashSet);
            }
            if (z2) {
                return;
            }
            c4zz.BoV();
        } catch (Throwable th2) {
            th = th2;
            i = 800240147;
            AbstractC058503g.A03(sQLiteDatabaseAVx, i);
            throw th;
        }
    }
}

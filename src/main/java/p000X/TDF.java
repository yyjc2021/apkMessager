package p000X;

import android.database.sqlite.SQLiteDatabase;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public final class TDF {
    public String A00;
    public String A01;
    public WeakHashMap A02;
    public String[] A03;
    public String[] A04;

    public static C58394TCv A00(SQLiteDatabase sQLiteDatabase, TDF tdf) {
        WeakHashMap weakHashMap = tdf.A02;
        C58394TCv c58394TCv = (C58394TCv) weakHashMap.get(sQLiteDatabase);
        if (c58394TCv != null) {
            return c58394TCv;
        }
        C58394TCv c58394TCv2 = new C58394TCv();
        weakHashMap.put(sQLiteDatabase, c58394TCv2);
        return c58394TCv2;
    }
}

package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.44x */
/* loaded from: classes3.dex */
public abstract class C44x {
    public final int A00;
    public final String A01;

    public C44x(String str, int i) {
        this.A01 = str;
        this.A00 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A05(SQLiteDatabase sQLiteDatabase) {
        if (!(this instanceof AbstractC88994Cz)) {
            AbstractC058503g.A00(-17699457);
            sQLiteDatabase.execSQL("CREATE TABLE user_values (_id INTEGER PRIMARY KEY,name TEXT,value TEXT);");
            AbstractC058503g.A00(-146046269);
            return;
        }
        AbstractC88994Cz abstractC88994Cz = (AbstractC88994Cz) this;
        if (abstractC88994Cz instanceof C88504Al) {
            C90644Kw.A03(sQLiteDatabase, "sqliteproc_metadata", InterfaceC101174nv.A00, InterfaceC101174nv.A01);
            C90644Kw.A03(sQLiteDatabase, "sqliteproc_schema", InterfaceC101204ny.A00, InterfaceC101204ny.A01);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C88504Al.A02(sQLiteDatabase, (C88504Al) abstractC88994Cz, true);
            return;
        }
        ImmutableList immutableList = abstractC88994Cz.A00;
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC877546r) immutableList.get(i)).A07(sQLiteDatabase);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A06(SQLiteDatabase sQLiteDatabase) {
        if (!(this instanceof AbstractC88994Cz)) {
            sQLiteDatabase.delete("user_values", null, null);
            return;
        }
        AbstractC88994Cz abstractC88994Cz = (AbstractC88994Cz) this;
        if (abstractC88994Cz instanceof C88504Al) {
            return;
        }
        ImmutableList immutableList = abstractC88994Cz.A00;
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            sQLiteDatabase.delete(((AbstractC877546r) immutableList.get(i)).A00, null, null);
        }
    }

    public void A07(SQLiteDatabase sQLiteDatabase) {
        if (this instanceof AbstractC88994Cz) {
            ImmutableList immutableList = ((AbstractC88994Cz) this).A00;
            int size = immutableList.size();
            for (int i = 0; i < size; i++) {
                immutableList.get(i);
            }
        }
    }

    public void A08(SQLiteDatabase sQLiteDatabase) {
    }

    public abstract void A09(SQLiteDatabase sQLiteDatabase, int i, int i2);
}

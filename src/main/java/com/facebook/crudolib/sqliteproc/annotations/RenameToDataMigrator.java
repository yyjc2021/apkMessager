package com.facebook.crudolib.sqliteproc.annotations;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.Iterator;
import p000X.AbstractC058503g;
import p000X.AbstractC10760Rg;
import p000X.AbstractC56223RyW;
import p000X.C101184nw;
import p000X.C113555Ui;
import p000X.C18960nH;
import p000X.C4UB;
import p000X.EO2;
import p000X.InterfaceC93284Yo;

/* loaded from: classes3.dex */
public class RenameToDataMigrator implements InterfaceC93284Yo {
    @Override // p000X.InterfaceC93284Yo
    public void BkG(SQLiteDatabase sQLiteDatabase, C4UB c4ub) throws SQLException {
        String str = c4ub.A02;
        if (str == null) {
            throw new EO2("Cannot rename to a null column name.");
        }
        C113555Ui c113555Ui = c4ub.A00;
        Iterator it = c113555Ui.A00.iterator();
        while (it.hasNext()) {
            if (((C101184nw) it.next()).A05.equals(str)) {
                String strA13 = AbstractC10760Rg.A13(AbstractC56223RyW.A00(29), c4ub.A03, " SET ", str, " = ", c4ub.A01);
                AbstractC058503g.A00(-2078666167);
                sQLiteDatabase.execSQL(strA13);
                AbstractC058503g.A00(-449701340);
                return;
            }
        }
        Iterator it2 = c113555Ui.A03.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C101184nw c101184nw = (C101184nw) it2.next();
            if (c101184nw.A05.equals(str)) {
                if (c101184nw.A0C) {
                    return;
                }
            }
        }
        C18960nH.A0G("RenameToDataMigrator", "Cannot rename to a column that was not added during this migration.");
        throw new EO2("Cannot rename to a column that was not added during this migration.");
    }
}

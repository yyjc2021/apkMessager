package com.facebook.messaging.database.threads.model;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import p000X.AbstractC058503g;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C18N;
import p000X.C38171l0;
import p000X.C4UB;
import p000X.EYS;
import p000X.InterfaceC93284Yo;

/* loaded from: classes4.dex */
public class ThreadThemesDataMigrator implements InterfaceC93284Yo {
    @Override // p000X.InterfaceC93284Yo
    public void BkG(SQLiteDatabase sQLiteDatabase, C4UB c4ub) throws IllegalArgumentException {
        EYS eys = new EYS(new C38171l0("theme_id", Long.toString(-1L)));
        Cursor cursorQuery = sQLiteDatabase.query("threads", null, eys.A01(), eys.A02(), "theme_id", null, null);
        int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("theme_id");
        int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("theme_fallback_color");
        int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("theme_gradient_colors");
        int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("theme_accessibility_label");
        cursorQuery.moveToFirst();
        try {
            AbstractC058503g.A01(sQLiteDatabase, -1107051705);
            while (!cursorQuery.isAfterLast()) {
                long j = cursorQuery.getLong(columnIndexOrThrow);
                int i = cursorQuery.getInt(columnIndexOrThrow2);
                String string = cursorQuery.getString(columnIndexOrThrow3);
                String string2 = cursorQuery.getString(columnIndexOrThrow4);
                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                C18N.A1B(contentValuesA0A, "fallback_color", i);
                contentValuesA0A.put("gradient_colors", string);
                contentValuesA0A.put("accessibility_label", string2);
                C38171l0 c38171l0 = new C38171l0("id", Long.toString(j));
                if (sQLiteDatabase.update("thread_themes", contentValuesA0A, c38171l0.A01(), c38171l0.A02()) == 0) {
                    AbstractC93744aC.A15(contentValuesA0A, "id", j);
                    AbstractC058503g.A00(-1400357233);
                    sQLiteDatabase.insert("thread_themes", null, contentValuesA0A);
                    AbstractC058503g.A00(-623399729);
                }
                cursorQuery.moveToNext();
            }
            sQLiteDatabase.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabase, 994128650);
            cursorQuery.close();
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabase, 1737930259);
            cursorQuery.close();
            throw th;
        }
    }
}

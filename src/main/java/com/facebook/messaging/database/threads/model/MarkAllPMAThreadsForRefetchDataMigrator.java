package com.facebook.messaging.database.threads.model;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import p000X.AbstractC10760Rg;
import p000X.C4UB;
import p000X.InterfaceC93284Yo;

/* loaded from: classes3.dex */
public class MarkAllPMAThreadsForRefetchDataMigrator implements InterfaceC93284Yo {
    @Override // p000X.InterfaceC93284Yo
    public void BkG(SQLiteDatabase sQLiteDatabase, C4UB c4ub) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("initial_fetch_complete", (Integer) 0);
        sQLiteDatabase.updateWithOnConflict("threads", contentValues, AbstractC10760Rg.A0Z("page_comm_item_data", " NOT NULL"), new String[0], 5);
    }
}

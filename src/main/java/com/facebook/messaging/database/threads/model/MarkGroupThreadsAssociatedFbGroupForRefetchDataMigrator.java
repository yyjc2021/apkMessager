package com.facebook.messaging.database.threads.model;

import android.database.sqlite.SQLiteDatabase;
import p000X.AbstractC76803hP;
import p000X.C4UB;
import p000X.InterfaceC93284Yo;

/* loaded from: classes3.dex */
public class MarkGroupThreadsAssociatedFbGroupForRefetchDataMigrator implements InterfaceC93284Yo {
    @Override // p000X.InterfaceC93284Yo
    public void BkG(SQLiteDatabase sQLiteDatabase, C4UB c4ub) {
        sQLiteDatabase.updateWithOnConflict("threads", AbstractC76803hP.A02(), "thread_associated_object_type = ?", new String[]{"Group"}, 5);
    }
}

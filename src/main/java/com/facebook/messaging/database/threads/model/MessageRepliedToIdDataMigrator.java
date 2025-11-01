package com.facebook.messaging.database.threads.model;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import java.io.IOException;
import p000X.AbstractC058503g;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C47P;
import p000X.C4UB;
import p000X.InterfaceC93284Yo;

/* loaded from: classes7.dex */
public final class MessageRepliedToIdDataMigrator implements InterfaceC93284Yo {
    public final C47P A00 = new C47P();

    @Override // p000X.InterfaceC93284Yo
    public void BkG(SQLiteDatabase sQLiteDatabase, C4UB c4ub) throws IllegalArgumentException {
        Cursor cursorQuery = sQLiteDatabase.query("messages", new String[]{TraceFieldType.MsgId, "message_replied_to_data"}, "message_replied_to_data IS NOT NULL", null, null, null, null);
        int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(TraceFieldType.MsgId);
        int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("message_replied_to_data");
        cursorQuery.moveToFirst();
        try {
            AbstractC058503g.A01(sQLiteDatabase, -1096602819);
            while (!cursorQuery.isAfterLast()) {
                String string = cursorQuery.getString(columnIndexOrThrow);
                String string2 = cursorQuery.getString(columnIndexOrThrow2);
                Preconditions.checkNotNull(string2);
                try {
                    String strA0q = AbstractC93744aC.A0q(this.A00.A0F(string2), "id", null);
                    ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                    contentValuesA0A.put(AbstractC93724aA.A00(1331), strA0q);
                    contentValuesA0A.put(AbstractC93724aA.A00(1332), "VALID");
                    sQLiteDatabase.update("messages", contentValuesA0A, "msg_id=?", new String[]{string});
                    cursorQuery.moveToNext();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            sQLiteDatabase.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabase, -2136543248);
            cursorQuery.close();
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabase, -724520761);
            cursorQuery.close();
            throw th;
        }
    }
}

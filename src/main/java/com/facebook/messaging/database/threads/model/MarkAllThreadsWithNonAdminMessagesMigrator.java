package com.facebook.messaging.database.threads.model;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableSet;
import p000X.AbstractC058503g;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C2A7;
import p000X.C2A9;
import p000X.C4GG;
import p000X.C4UB;
import p000X.InterfaceC93284Yo;

/* loaded from: classes4.dex */
public class MarkAllThreadsWithNonAdminMessagesMigrator implements InterfaceC93284Yo {
    @Override // p000X.InterfaceC93284Yo
    public void BkG(SQLiteDatabase sQLiteDatabase, C4UB c4ub) throws SQLException {
        AbstractC93734aB.A0A().put("has_non_admin_message", (Integer) 1);
        ImmutableSet immutableSet = C2A7.A07;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UPDATE threads SET has_non_admin_message = 1");
        sbA0k.append(" WHERE thread_key IN (SELECT DISTINCT thread_key FROM messages WHERE msg_type IN (");
        C4GG it = immutableSet.iterator();
        while (it.hasNext()) {
            sbA0k.append(Integer.toString(((C2A9) it.next()).dbKeyValue));
            sbA0k.append(',');
        }
        sbA0k.deleteCharAt(sbA0k.length() - 1);
        String strA0e = AnonymousClass001.A0e("))", sbA0k);
        AbstractC058503g.A00(554814829);
        sQLiteDatabase.execSQL(strA0e);
        AbstractC058503g.A00(1065134324);
    }
}

package com.facebook.messaging.database.threads.model;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import p000X.AbstractC105354x7;
import p000X.AbstractC76793hO;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C101154nt;
import p000X.C18N;
import p000X.C4UB;
import p000X.C6GI;
import p000X.ECI;
import p000X.EO2;
import p000X.EYP;
import p000X.EYR;
import p000X.InterfaceC93284Yo;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class RepliedToXmaDataRefetchMigrator implements InterfaceC93284Yo {
    @Override // p000X.InterfaceC93284Yo
    public void BkG(SQLiteDatabase sQLiteDatabase, C4UB c4ub) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            EYR eyr = new EYR("message_replied_to_data");
            String strA00 = AbstractC93724aA.A00(1664);
            EYP eyp = new EYP();
            eyp.A00 = strA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C101154nt c101154ntA00 = AbstractC105354x7.A00(eyr, eyp);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Cursor cursorQuery = sQLiteDatabase.query("messages", new String[]{"thread_key"}, c101154ntA00.A01(), c101154ntA00.A02(), null, null, null);
            try {
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("thread_key");
                while (cursorQuery.moveToNext()) {
                    hashSetA0x.add(cursorQuery.getString(columnIndexOrThrow));
                }
                cursorQuery.close();
                C6GI c6gi = new C6GI("thread_key", hashSetA0x);
                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                C18N.A1B(contentValuesA0A, AbstractC76793hO.A00(71), 0);
                ECI.A1B(contentValuesA0A, sQLiteDatabase, c6gi, "threads");
            } finally {
            }
        } catch (Exception e) {
            throw new EO2(e.getMessage());
        }
    }
}

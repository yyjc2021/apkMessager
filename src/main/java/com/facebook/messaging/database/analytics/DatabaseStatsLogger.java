package com.facebook.messaging.database.analytics;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29281Ij;
import p000X.AbstractC62122ri;
import p000X.AnonymousClass001;
import p000X.C104274uG;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C19p;
import p000X.C1C7;
import p000X.C272118f;
import p000X.C29931Lm;
import p000X.C35291fi;
import p000X.C44A;

/* loaded from: classes4.dex */
public final class DatabaseStatsLogger {
    public C104274uG A00 = null;
    public final C35291fi A01 = (C35291fi) C272118f.A01(65723);

    @NeverInline
    public DatabaseStatsLogger() {
    }

    public void A00() {
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSessionA02, 32933);
        try {
            C104274uG c104274uG = this.A00;
            if (c104274uG == null) {
                C35291fi c35291fi = this.A01;
                if (C104274uG.A00 == null) {
                    synchronized (C104274uG.class) {
                        try {
                            if (C104274uG.A00 == null) {
                                C104274uG.A00 = new C104274uG(c35291fi);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                c104274uG = C104274uG.A00;
                this.A00 = c104274uG;
            }
            AbstractC62122ri abstractC62122riA3q = c104274uG.A00.A3q("android_dbstats_threads");
            if (abstractC62122riA3q.A0C()) {
                SQLiteDatabase sQLiteDatabaseAVx = ((C44A) c29931Lm.get()).A00.AVx();
                abstractC62122riA3q.A07(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, sQLiteDatabaseAVx.getVersion());
                abstractC62122riA3q.A08(C18M.A00(525), sQLiteDatabaseAVx.getPageSize());
                abstractC62122riA3q.A08("db_size", AnonymousClass001.A0G(sQLiteDatabaseAVx.getPath()).length());
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Cursor cursorQuery = sQLiteDatabaseAVx.query("sqlite_master", new String[]{"name"}, "type=? AND name!=?", new String[]{"table", "android_metadata"}, null, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    while (!cursorQuery.isAfterLast()) {
                        arrayListA0t.add(cursorQuery.getString(0));
                        cursorQuery.moveToNext();
                    }
                }
                cursorQuery.close();
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    abstractC62122riA3q.A08(AbstractC10760Rg.A0Z(strA0h, "_row_count"), DatabaseUtils.queryNumEntries(sQLiteDatabaseAVx, strA0h));
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Cursor cursorRawQuery = sQLiteDatabaseAVx.rawQuery(AbstractC10760Rg.A0k("PRAGMA table_info(", strA0h, ")"), null);
                    try {
                        int columnIndexOrThrow = cursorRawQuery.getColumnIndexOrThrow("name");
                        int columnIndexOrThrow2 = cursorRawQuery.getColumnIndexOrThrow("type");
                        while (cursorRawQuery.moveToNext()) {
                            String string = cursorRawQuery.getString(columnIndexOrThrow2);
                            Preconditions.checkNotNull(string);
                            if (string.equals("TEXT") || string.equals("STRING")) {
                                arrayListA0t2.add(cursorRawQuery.getString(columnIndexOrThrow));
                            }
                        }
                        cursorRawQuery.close();
                        if (!arrayListA0t2.isEmpty()) {
                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                            for (int i = 0; i < arrayListA0t2.size(); i++) {
                                arrayListA0t3.add(AbstractC10760Rg.A0k("LENGTH(IFNULL(", (String) arrayListA0t2.get(i), ",''))"));
                            }
                            cursorRawQuery = sQLiteDatabaseAVx.rawQuery(AbstractC10760Rg.A0k("SELECT AVG(row_size),MIN(row_size),MAX(row_size) FROM (", AbstractC10760Rg.A0x("SELECT ", AbstractC29281Ij.A06("+", arrayListA0t3), " as row_size FROM ", strA0h), ")"), null);
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    float f = cursorRawQuery.getFloat(0);
                                    long j = cursorRawQuery.getLong(1);
                                    long j2 = cursorRawQuery.getLong(2);
                                    abstractC62122riA3q.A06(AbstractC10760Rg.A0Z(strA0h, "_row_textsize_avg"), f);
                                    abstractC62122riA3q.A08(AbstractC10760Rg.A0Z(strA0h, "_row_textsize_min"), j);
                                    abstractC62122riA3q.A08(AbstractC10760Rg.A0Z(strA0h, "_row_textsize_max"), j2);
                                }
                            } catch (Throwable th2) {
                                cursorRawQuery.close();
                                throw th2;
                            }
                        }
                    } finally {
                        cursorRawQuery.close();
                    }
                }
                abstractC62122riA3q.A03();
            }
        } catch (Throwable th3) {
            C18960nH.A08(DatabaseStatsLogger.class, "Error while retrieving for logging", th3, C18N.A1Z());
        }
    }
}

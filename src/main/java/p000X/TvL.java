package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class TvL implements Runnable {
    public static final String __redex_internal_original_name = "zzai";
    public final /* synthetic */ C56675SRe A00;
    public final /* synthetic */ TMI A01;

    public TvL(C56675SRe c56675SRe, TMI tmi) {
        this.A00 = c56675SRe;
        this.A01 = tmi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List listEmptyList;
        C56685SRo c56685SRo = this.A00.A00;
        TMI tmi = this.A01;
        C1ZW.A02(tmi);
        C58400TDc.A00();
        c56685SRo.A0N();
        if (c56685SRo.A09) {
            TVA.A0F(c56685SRo, "Hit delivery not possible. Missing network permissions. See http://goo.gl/8Rd3yj for instructions", 3);
        } else {
            c56685SRo.A0H("Delivering hit", tmi);
        }
        C1ZW.A04("_m");
        C1ZW.A08(!"_m".startsWith("&"), "Short param name required");
        Map map = tmi.A04;
        String strA0c = AnonymousClass001.A0c("_m", map);
        if (TextUtils.isEmpty(strA0c != null ? strA0c : "")) {
            C56678SRh c56678SRh = ((TVA) c56685SRo).A00.A0D;
            TRs.A01(c56678SRh);
            TL0 tl0 = c56678SRh.A02;
            C56678SRh c56678SRh2 = tl0.A01;
            long j = c56678SRh2.A01.getLong(String.valueOf("monitoring").concat(":start"), 0L);
            long jAbs = j != 0 ? Math.abs(j - System.currentTimeMillis()) : 0L;
            long j2 = tl0.A00;
            if (jAbs >= j2) {
                if (jAbs > (j2 << 1)) {
                    TL0.A00(tl0);
                } else {
                    String string = c56678SRh2.A01.getString(String.valueOf("monitoring").concat(":value"), null);
                    long j3 = c56678SRh2.A01.getLong(String.valueOf("monitoring").concat(":count"), 0L);
                    TL0.A00(tl0);
                    if (string != null && j3 > 0) {
                        Pair pair = new Pair(string, Long.valueOf(j3));
                        Object obj = pair.second;
                        String str = (String) pair.first;
                        String strValueOf = String.valueOf(obj);
                        StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(strValueOf) + 1 + C18O.A04(str));
                        sbA0l.append(strValueOf);
                        String strA0n = C18P.A0n(":", str, sbA0l);
                        HashMap mapA12 = AbstractC50863Ofy.A12(map);
                        mapA12.put("_m", strA0n);
                        tmi = new TMI(c56685SRo, tmi.A03, mapA12, 0, tmi.A02, 0L, true);
                    }
                }
            }
        }
        C56685SRo.A04(c56685SRo);
        if (c56685SRo.A01.A0P(tmi)) {
            TVA.A0F(c56685SRo, "Hit sent to the device AnalyticsService for delivery", 3);
            return;
        }
        try {
            C56686SRp c56686SRp = c56685SRo.A02;
            C58400TDc.A00();
            c56686SRp.A0N();
            Uri.Builder builder = new Uri.Builder();
            Iterator itA12 = AnonymousClass001.A12(tmi.A04);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                if (!"ht".equals(strA0j) && !"qt".equals(strA0j) && !"AppUID".equals(strA0j)) {
                    builder.appendQueryParameter(strA0j, AnonymousClass001.A0i(entryA13));
                }
            }
            String encodedQuery = builder.build().getEncodedQuery();
            if (encodedQuery == null) {
                encodedQuery = "";
            }
            if (encodedQuery.length() > 8192) {
                TVA.A0B(c56686SRp).A0O(tmi, "Hit length exceeds the maximum allowed size");
            } else {
                int iA01 = AnonymousClass001.A01(AbstractC58317T9i.A0E.A00);
                long jA00 = C56686SRp.A00(c56686SRp);
                if (jA00 > iA01 - 1) {
                    long j4 = (jA00 - iA01) + 1;
                    C58400TDc.A00();
                    c56686SRp.A0N();
                    if (j4 <= 0) {
                        listEmptyList = Collections.emptyList();
                    } else {
                        SQLiteDatabase sQLiteDatabaseA0O = c56686SRp.A0O();
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Cursor cursorQuery = null;
                        try {
                            try {
                                cursorQuery = sQLiteDatabaseA0O.query("hits2", new String[]{"hit_id"}, null, null, null, null, String.format("%s ASC", "hit_id"), Long.toString(j4));
                                if (cursorQuery.moveToFirst()) {
                                    do {
                                        arrayListA0t.add(Long.valueOf(cursorQuery.getLong(0)));
                                    } while (cursorQuery.moveToNext());
                                }
                            } catch (Throwable th) {
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e) {
                            c56686SRp.A0J("Error selecting hit ids", e);
                            listEmptyList = arrayListA0t;
                            if (cursorQuery != null) {
                            }
                        }
                        cursorQuery.close();
                        listEmptyList = arrayListA0t;
                    }
                    c56686SRp.A0J("Store full, deleting hits to make room, count", Integer.valueOf(listEmptyList.size()));
                    c56686SRp.A0R(listEmptyList);
                }
                SQLiteDatabase sQLiteDatabaseA0O2 = c56686SRp.A0O();
                ContentValues contentValues = new ContentValues();
                contentValues.put("hit_string", encodedQuery);
                contentValues.put("hit_time", Long.valueOf(tmi.A02));
                contentValues.put("hit_app_id", AbstractC93734aB.A10());
                contentValues.put("hit_url", (String) AbstractC58317T9i.A0N.A00);
                try {
                    AbstractC058503g.A00(-237847429);
                    long jInsert = sQLiteDatabaseA0O2.insert("hits2", null, contentValues);
                    AbstractC058503g.A00(-841256629);
                    if (jInsert == -1) {
                        TVA.A0F(c56686SRp, "Failed to insert a hit (got -1)", 6);
                    } else {
                        TVA.A0E(c56686SRp, Long.valueOf(jInsert), tmi, null, "Hit saved to database. db-id, hit", 3);
                    }
                } catch (SQLiteException e2) {
                    c56686SRp.A0K("Error storing a hit", e2);
                }
            }
            c56685SRo.A0P();
        } catch (SQLiteException e3) {
            c56685SRo.A0K("Delivery failed to save hit to a database", e3);
            TVA.A0B(c56685SRo).A0O(tmi, "deliver: failed to insert hit to database");
        }
    }
}

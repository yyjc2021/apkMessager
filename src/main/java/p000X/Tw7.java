package p000X;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class Tw7 implements Runnable {
    public static final String __redex_internal_original_name = "zzah";
    public final /* synthetic */ C56675SRe A00;
    public final /* synthetic */ Runnable A01;
    public final /* synthetic */ String A02;

    public Tw7(C56675SRe c56675SRe, Runnable runnable, String str) {
        this.A00 = c56675SRe;
        this.A02 = str;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() throws UnsupportedEncodingException {
        Cursor cursorQuery;
        int iA02;
        Map map;
        C56685SRo c56685SRo = this.A00.A00;
        String str = this.A02;
        C1ZW.A04(str);
        C58400TDc.A00();
        SRU sruA00 = TNw.A00(TVA.A0B(c56685SRo), str);
        if (sruA00 == null) {
            c56685SRo.A0J("Parsing failed. Ignoring invalid campaign data", str);
        } else {
            C56678SRh c56678SRh = ((TVA) c56685SRo).A00.A0D;
            TRs.A01(c56678SRh);
            C58400TDc.A00();
            c56678SRh.A0N();
            String string = c56678SRh.A01.getString("installation_campaign", null);
            if (TextUtils.isEmpty(string)) {
                string = null;
            }
            if (str.equals(string)) {
                TVA.A0F(c56685SRo, "Ignoring duplicate install campaign", 5);
            } else if (TextUtils.isEmpty(string)) {
                C56678SRh c56678SRh2 = ((TVA) c56685SRo).A00.A0D;
                TRs.A01(c56678SRh2);
                C58400TDc.A00();
                c56678SRh2.A0N();
                SharedPreferences.Editor editorEdit = c56678SRh2.A01.edit();
                if (TextUtils.isEmpty(str)) {
                    editorEdit.remove("installation_campaign");
                } else {
                    editorEdit.putString("installation_campaign", str);
                }
                if (!editorEdit.commit()) {
                    TVA.A0F(c56678SRh2, "Failed to commit campaign data", 5);
                }
                C56678SRh c56678SRh3 = ((TVA) c56685SRo).A00.A0D;
                TRs.A01(c56678SRh3);
                U75 u75 = ((TVA) c56678SRh3).A00.A04;
                long jA0O = c56678SRh3.A0O();
                C58422TEq c58422TEq = new C58422TEq();
                C1ZW.A02(u75);
                c58422TEq.A01 = u75;
                c58422TEq.A00 = jA0O;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c58422TEq.A00(AnonymousClass001.A07(AbstractC58317T9i.A04.A00))) {
                    c56685SRo.A0J("Campaign received too late, ignoring", sruA00);
                } else {
                    c56685SRo.A0I("Received installation campaign", sruA00);
                    C56686SRp c56686SRp = c56685SRo.A02;
                    c56686SRp.A0N();
                    C58400TDc.A00();
                    SQLiteDatabase sQLiteDatabaseA0O = c56686SRp.A0O();
                    try {
                        iA02 = AnonymousClass001.A02(AbstractC58317T9i.A0F.A00);
                        cursorQuery = sQLiteDatabaseA0O.query("properties", new String[]{"cid", "tid", "adid", "hits_count", "params"}, "app_uid=?", new String[]{ConstantsKt.CAMERA_ID_FRONT}, null, null, null, String.valueOf(iA02));
                    } catch (SQLiteException e) {
                        e = e;
                        cursorQuery = null;
                    }
                    try {
                        try {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            if (cursorQuery.moveToFirst()) {
                                do {
                                    String string2 = cursorQuery.getString(0);
                                    String string3 = cursorQuery.getString(1);
                                    boolean zA1N = AnonymousClass001.A1N(cursorQuery.getInt(2));
                                    long j = cursorQuery.getInt(3);
                                    String string4 = cursorQuery.getString(4);
                                    if (TextUtils.isEmpty(string4)) {
                                        map = new HashMap(0);
                                    } else {
                                        try {
                                            map = AbstractC48604NBw.A00(new URI(C18Q.A0H("?", string4)));
                                        } catch (URISyntaxException e2) {
                                            c56686SRp.A0K("Error parsing property parameters", e2);
                                            map = new HashMap(0);
                                        }
                                    }
                                    if (TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                                        c56686SRp.A0L("Read property with empty client id or tracker id", string2, string3);
                                    } else {
                                        C57173Shv c57173Shv = new C57173Shv();
                                        C1ZW.A04(string2);
                                        C1ZW.A04(string3);
                                        c57173Shv.A01 = string2;
                                        c57173Shv.A02 = string3;
                                        c57173Shv.A04 = zA1N;
                                        c57173Shv.A00 = j;
                                        c57173Shv.A03 = map != null ? AbstractC50863Ofy.A12(map) : Collections.emptyMap();
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0t.add(c57173Shv);
                                    }
                                } while (cursorQuery.moveToNext());
                            }
                            if (arrayListA0t.size() >= iA02) {
                                TVA.A0F(c56686SRp, "Sending hits to too many properties. Campaign report might be incorrect", 5);
                            }
                            cursorQuery.close();
                            Iterator it = arrayListA0t.iterator();
                            while (it.hasNext()) {
                                C56685SRo.A03((C57173Shv) it.next(), c56685SRo, sruA00);
                            }
                        } catch (Throwable th) {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        c56686SRp.A0K("Error loading hits from the database", e);
                        throw e;
                    }
                }
            } else {
                TVA.A0E(c56685SRo, string, str, null, "Ignoring multiple install campaigns. original, new", 6);
            }
        }
        this.A01.run();
    }
}

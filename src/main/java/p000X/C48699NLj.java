package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.NLj */
/* loaded from: classes9.dex */
public final class C48699NLj {
    public static final long A06 = TimeUnit.DAYS.toMillis(7);
    public final LruCache A00;
    public final OY0 A01;
    public final Nh5 A02;
    public final MOP A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public C48699NLj(OY0 oy0, Nh5 nh5, MOP mop) {
        C24750yX.A0J(oy0, nh5);
        this.A03 = mop;
        this.A01 = oy0;
        this.A02 = nh5;
        Integer num = C0RG.A0C;
        this.A05 = AnonymousClass016.A00(num, C50357ONt.A00);
        this.A00 = new C45000LIv(C18N.A08(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36602437146253546L), 1, this);
        this.A04 = AnonymousClass016.A00(num, new C55321RfK(this, 1));
    }

    public static final void A00(C48699NLj c48699NLj) {
        LruCache lruCache = c48699NLj.A00;
        int size = lruCache.size();
        C0K4 c0k4 = c48699NLj.A05;
        ((NNK) c0k4.getValue()).A04(size);
        Object objA00 = C50220OHg.A00(lruCache.snapshot().values().stream(), OPZ.A00);
        C24750yX.A0C(objA00);
        ((NNK) c0k4.getValue()).A03(((List) objA00).size());
    }

    public final List A01() {
        try {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Cursor cursorQuery = AbstractC44812L6r.A0B(this.A04).query("tabs_table", new String[]{"tab_id", "tab_url", "tab_title", "tracking_codes", "created_timestamp", "last_accessed_timestamp", "parent_tab_id", "parent_tab_url", "business_name", "business_image_url", "tab_type", "is_business_verified"}, null, null, null, null, AbstractC10760Rg.A0Z("last_accessed_timestamp", " ASC"));
            try {
                int columnIndex = cursorQuery.getColumnIndex("tab_id");
                int columnIndex2 = cursorQuery.getColumnIndex("tab_url");
                int columnIndex3 = cursorQuery.getColumnIndex("tab_title");
                int columnIndex4 = cursorQuery.getColumnIndex("tracking_codes");
                int columnIndex5 = cursorQuery.getColumnIndex("created_timestamp");
                int columnIndex6 = cursorQuery.getColumnIndex("last_accessed_timestamp");
                int columnIndex7 = cursorQuery.getColumnIndex("parent_tab_id");
                int columnIndex8 = cursorQuery.getColumnIndex("parent_tab_url");
                int columnIndex9 = cursorQuery.getColumnIndex("business_name");
                int columnIndex10 = cursorQuery.getColumnIndex("business_image_url");
                int columnIndex11 = cursorQuery.getColumnIndex("tab_type");
                int columnIndex12 = cursorQuery.getColumnIndex("is_business_verified");
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(columnIndex);
                    String string2 = cursorQuery.getString(columnIndex2);
                    String string3 = cursorQuery.getString(columnIndex3);
                    String string4 = cursorQuery.getString(columnIndex4);
                    long j = cursorQuery.getLong(columnIndex5);
                    long j2 = cursorQuery.getLong(columnIndex6);
                    String string5 = cursorQuery.getString(columnIndex7);
                    String string6 = cursorQuery.getString(columnIndex8);
                    String string7 = cursorQuery.getString(columnIndex9);
                    String string8 = cursorQuery.getString(columnIndex10);
                    boolean zA1T = !cursorQuery.isNull(columnIndex12) ? C18O.A1T(cursorQuery.getInt(columnIndex12)) : false;
                    int i = cursorQuery.isNull(columnIndex11) ? 0 : cursorQuery.getInt(columnIndex11);
                    if (string != null && string2 != null && string3 != null) {
                        if (string4 == null) {
                            string4 = "";
                        }
                        if (string5 == null) {
                            string5 = "";
                        }
                        if (string6 == null) {
                            string6 = "";
                        }
                        if (string7 == null) {
                            string7 = "";
                        }
                        if (string8 == null) {
                            string8 = "";
                        }
                        arrayListA0t.add(new C46113Lqe(string, string2, string3, string4, string5, string6, string7, string8, i, j, j2, zA1T, false));
                    }
                }
                cursorQuery.close();
                return arrayListA0t;
            } finally {
            }
        } catch (SQLiteException | IllegalStateException e) {
            C18960nH.A0H("BROWSER_LITE_TABS_DB_HELPER", "Error reading from Tabs database", e);
            List listEmptyList = Collections.emptyList();
            C24750yX.A0C(listEmptyList);
            return listEmptyList;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(List list) {
        String str;
        if (list == null) {
            Object obj = LAp.A00(ECH.A0p(AbstractC47484Mit.A00), this, 8).get();
            C24750yX.A0C(obj);
            list = (List) obj;
        }
        C46113Lqe c46113Lqe = (C46113Lqe) AbstractC12100Xa.A0X(list);
        if (c46113Lqe == null || (str = c46113Lqe.A04) == null) {
            str = "";
        }
        for (C46113Lqe c46113Lqe2 : list) {
            this.A00.put(c46113Lqe2.A04, c46113Lqe2);
        }
        Nh5 nh5 = this.A02;
        if (this.A00.snapshot().get(str) != null) {
            C0K4 c0k4 = nh5.A03;
            C46113Lqe c46113Lqe3 = (C46113Lqe) AbstractC12100Xa.A0Q(AbstractC44812L6r.A1A((C48699NLj) c0k4.getValue()));
            if (c46113Lqe3 != null) {
                C46833MRy c46833MRy = nh5.A01;
                if (!C24750yX.areEqual(c46833MRy.A01.A04, c46833MRy.A02.A04)) {
                    C48699NLj c48699NLj = (C48699NLj) c0k4.getValue();
                    String str2 = c46833MRy.A01.A04;
                    C24750yX.A0G(str2, 0);
                    if (!str2.equals("") && c48699NLj.A00.snapshot().containsKey(str2)) {
                        c46833MRy.A01 = c46113Lqe3;
                    }
                }
            }
        }
        A00(this);
        AbstractC48721NNh.A00(this.A01, "IABTabs.initializeStack_end");
    }
}

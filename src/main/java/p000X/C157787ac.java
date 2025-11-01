package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.7ac */
/* loaded from: classes4.dex */
public final class C157787ac {
    public final C37991kY A00 = (C37991kY) AbstractC272018e.A05(98420);
    public final InterfaceC12750aj A01 = new C28919Diu(AbstractC272018e.A05(65552), this, 0);

    public static void A00(SQLiteDatabase sQLiteDatabase, C157787ac c157787ac, Object obj, String str, String str2) {
        String strA0T = c157787ac.A00.A0T(obj);
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        contentValuesA0A.put(TraceFieldType.MsgId, str);
        contentValuesA0A.put("overlay_type", str2);
        contentValuesA0A.put("overlay_data", strA0T);
        AbstractC058503g.A00(884952563);
        sQLiteDatabase.insert(AbstractC76793hO.A00(186), null, contentValuesA0A);
        AbstractC058503g.A00(-1011721920);
    }
}

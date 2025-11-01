package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Txw, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59804Txw implements InterfaceC12750aj {
    public InterfaceC12750aj A00;
    public InterfaceC12750aj A01;
    public InterfaceC12750aj A02;
    public InterfaceC12750aj A03;
    public InterfaceC12750aj A04;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        InterfaceC60115U8q interfaceC60115U8q = (InterfaceC60115U8q) this.A00.get();
        InterfaceC60115U8q interfaceC60115U8q2 = (InterfaceC60115U8q) this.A04.get();
        U72 u72 = (U72) this.A02.get();
        C57206Sio c57206Sio = (C57206Sio) this.A03.get();
        final C57165ShX c57165ShX = (C57165ShX) this.A01.get();
        C59369Tn5 c59369Tn5 = new C59369Tn5();
        c59369Tn5.A02 = interfaceC60115U8q;
        c59369Tn5.A03 = interfaceC60115U8q2;
        c59369Tn5.A00 = u72;
        c59369Tn5.A01 = c57206Sio;
        c57165ShX.A03.execute(new Runnable() { // from class: X.Tu8
            public static final String __redex_internal_original_name = "WorkInitializer$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C57165ShX c57165ShX2 = c57165ShX;
                C59371TnB c59371TnB = (C59371TnB) c57165ShX2.A02;
                SQLiteDatabase sQLiteDatabaseA00 = C59371TnB.A00(c59371TnB);
                C59371TnB.A03(sQLiteDatabaseA00, c59371TnB);
                try {
                    SQLiteDatabase sQLiteDatabaseA002 = C59371TnB.A00((C59371TnB) c57165ShX2.A01);
                    AbstractC058503g.A01(sQLiteDatabaseA002, -1684447961);
                    try {
                        Cursor cursorRawQuery = sQLiteDatabaseA002.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                        try {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            while (cursorRawQuery.moveToNext()) {
                                String string = cursorRawQuery.getString(1);
                                if (string == null) {
                                    throw AnonymousClass001.A0R("Null backendName");
                                }
                                int i = cursorRawQuery.getInt(2);
                                SU6 su6 = (SU6) TKU.A00.get(i);
                                if (su6 == null) {
                                    throw AbstractC10760Rg.A03("Unknown Priority for value ", i);
                                }
                                String string2 = cursorRawQuery.getString(3);
                                arrayListA0t.add(AbstractC57718Sts.A00(su6, string, string2 == null ? null : Base64.decode(string2, 0)));
                            }
                            cursorRawQuery.close();
                            sQLiteDatabaseA002.setTransactionSuccessful();
                            AbstractC058503g.A03(sQLiteDatabaseA002, 1571926387);
                            Iterator it = arrayListA0t.iterator();
                            while (it.hasNext()) {
                                ((C59370TnA) c57165ShX2.A00).Cts((AbstractC57228SjF) it.next(), 1, false);
                            }
                            sQLiteDatabaseA00.setTransactionSuccessful();
                            AbstractC058503g.A03(sQLiteDatabaseA00, 1896311136);
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        AbstractC058503g.A03(sQLiteDatabaseA002, -1029534431);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    AbstractC058503g.A03(sQLiteDatabaseA00, -274389898);
                    throw th3;
                }
            }
        });
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59369Tn5;
    }
}

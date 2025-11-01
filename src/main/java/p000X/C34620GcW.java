package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

/* renamed from: X.GcW */
/* loaded from: classes7.dex */
public final class C34620GcW implements InterfaceC876346d {
    public final HTL A00 = AbstractC22355AkG.A0H(715);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, file);
        SQLiteDatabase sQLiteDatabase = this.A00.A0V(fbUserSession, C18M.A00(292)).A03.get();
        C24750yX.A0C(sQLiteDatabase);
        String strA00 = AbstractC93724aA.A00(1672);
        String strA002 = AbstractC93724aA.A00(994);
        String strA003 = AbstractC93724aA.A00(458);
        String strA004 = AbstractC93724aA.A00(459);
        Cursor cursorQuery = sQLiteDatabase.query("units", new String[]{"pos", "id", "type", strA00, strA002, "service_type", strA003, strA004}, null, null, null, null, "pos");
        C24750yX.A0C(cursorQuery);
        try {
            C38941mF c38941mF = C38941mF.A00;
            C77173i9 c77173i9 = new C77173i9(c38941mF);
            while (cursorQuery.moveToNext()) {
                C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                c2l6A0w.A0n("pos", cursorQuery.getInt(0));
                c2l6A0w.A0r("id", cursorQuery.getString(zA0Q ? 1 : 0));
                c2l6A0w.A0r("type", cursorQuery.getString(2));
                c2l6A0w.A0n(strA00, cursorQuery.getInt(3));
                c2l6A0w.A0n(strA002, cursorQuery.getInt(4));
                c2l6A0w.A0r("service_type", cursorQuery.getString(5));
                c2l6A0w.A0r(strA003, cursorQuery.getString(6));
                c2l6A0w.A0r(strA004, cursorQuery.getString(7));
                c77173i9.A0h(c2l6A0w);
            }
            cursorQuery.close();
            if (c77173i9._children.isEmpty()) {
                return new LVO("No inbox units available");
            }
            PrintWriter printWriter = new PrintWriter(file);
            try {
                printWriter.print(c77173i9);
                printWriter.close();
                return LVP.A00;
            } finally {
            }
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "inbox_units_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "InboxUnitStoreBugReportFileProvider";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}

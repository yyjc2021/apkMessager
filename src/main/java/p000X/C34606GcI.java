package p000X;

import android.database.Cursor;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.GcI */
/* loaded from: classes7.dex */
public final class C34606GcI implements InterfaceC876346d {
    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, file);
        GE5 ge5 = (GE5) C1C7.A02(null, fbUserSession, 100363);
        HashMap mapA0w = AnonymousClass001.A0w();
        Cursor cursorA01 = C09J.A01(ge5.A00, ge5.A01, null, null, new String[]{"key", "value"}, null, 848051636);
        if (cursorA01 != null) {
            while (cursorA01.moveToNext()) {
                try {
                    mapA0w.put(cursorA01.getString(0), cursorA01.getString(zA0Q ? 1 : 0));
                } catch (Throwable th) {
                    cursorA01.close();
                    throw th;
                }
            }
            cursorA01.close();
            if (!mapA0w.isEmpty()) {
                PrintWriter printWriter = new PrintWriter(file);
                try {
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    Iterator itA10 = AnonymousClass001.A10(mapA0w);
                    int i = 0;
                    while (true) {
                        if (!itA10.hasNext()) {
                            break;
                        }
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        String strA0i = AnonymousClass001.A0i(entryA13);
                        C24750yX.A0F(strA0j);
                        if (!AbstractC18140lj.A0d(strA0j, "/bug_reporter/", false)) {
                            JSONObject jSONObjectA152 = AnonymousClass001.A15();
                            jSONObjectA152.put("key", strA0j);
                            jSONObjectA152.put("value", strA0i);
                            int i2 = i + 1;
                            jSONObjectA15.put(String.valueOf(i), jSONObjectA152);
                            if (i2 == 100) {
                                JSONObject jSONObjectA153 = AnonymousClass001.A15();
                                jSONObjectA153.put("key", "property_table_row_count");
                                jSONObjectA153.put("value", mapA0w.size());
                                jSONObjectA15.put(String.valueOf(i2), jSONObjectA153);
                                break;
                            }
                            i = i2;
                        }
                    }
                    ECJ.A1E(printWriter, jSONObjectA15);
                    printWriter.close();
                    return LVP.A00;
                } finally {
                }
            }
        }
        return new LVO("No database properties available");
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "db_properties_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        C1BN.A0A();
        return ECK.A1Y();
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "PropertiesDbExtraFileProvider";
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

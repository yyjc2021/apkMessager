package p000X;

import android.content.ContentProviderClient;
import android.database.Cursor;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.56l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1082756l {
    public static final Map A00 = Collections.unmodifiableMap(new L8I(3));

    public static final Cursor A00(ContentProviderClient contentProviderClient, Enum r7, String str, String str2, AbstractC1518778s abstractC1518778s) throws RemoteException {
        C56n c56n = abstractC1518778s.A03;
        Cursor cursorQuery = null;
        if (c56n != null) {
            try {
                cursorQuery = contentProviderClient.query(abstractC1518778s.A00, c56n.A01, c56n.A00, new String[]{str, str2}, null);
                return cursorQuery;
            } catch (Exception e) {
                if (r7 instanceof EnumC1082056c) {
                    String message = e.getMessage();
                    throw new RemoteException((message == null || message.length() == 0) ? AbstractC10760Rg.A0Z("Failed to fetch credentials from provider.Exception type: ", AnonymousClass001.A0Y(e)) : e.getMessage());
                }
            }
        }
        return cursorQuery;
    }

    public static final HashMap A01(Integer num, String str) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("WATERFALL_ID", str);
        mapA0w.put("STORAGE_TYPE", num.intValue() != 1 ? "SHARED_PREFERENCES" : "ACCOUNT_MANAGER");
        return mapA0w;
    }

    public final ArrayList A02(ContentProviderClient contentProviderClient, String str, String str2, AbstractC1518778s abstractC1518778s, EnumC1082056c enumC1082056c) throws RemoteException {
        C18P.A1K(str, str2);
        Integer num = C0RG.A00;
        Cursor cursorA00 = A00(contentProviderClient, enumC1082056c, str, str2, abstractC1518778s);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (cursorA00 != null) {
            C56Y c56y = abstractC1518778s.A04;
            OYY oyy = (OYY) AbstractC47553MkJ.A00.get(c56y);
            try {
                try {
                    if (oyy == null) {
                        throw new OK8(AnonymousClass001.A0Z(c56y, "Can't find corresponding transformer for SsoSource =", AnonymousClass001.A0k()));
                    }
                    while (cursorA00.moveToNext()) {
                        C57L c57lDFi = oyy.DFi(cursorA00, enumC1082056c);
                        if (c57lDFi != null) {
                            c57lDFi.A00 = A01(num, str);
                            arrayListA0t.add(c57lDFi);
                        }
                    }
                } catch (Exception e) {
                    throw new OK8(e.getMessage());
                }
            } finally {
                cursorA00.close();
            }
        }
        return arrayListA0t;
    }

    public final ArrayList A03(ContentProviderClient contentProviderClient, String str, String str2, AbstractC1518778s abstractC1518778s, EnumC1082056c enumC1082056c) throws RemoteException {
        C18P.A1K(str, str2);
        C56Y c56y = abstractC1518778s.A04;
        if (c56y == C56Y.A07) {
            return A02(contentProviderClient, str, str2, abstractC1518778s, enumC1082056c);
        }
        Integer num = C0RG.A00;
        Cursor cursorA00 = A00(contentProviderClient, enumC1082056c, str, str2, abstractC1518778s);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (cursorA00 == null || !cursorA00.moveToNext()) {
            return arrayListA0t;
        }
        try {
            try {
                String string = cursorA00.getString(1);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                if (string != null) {
                    JSONArray jSONArray = new JSONArray(string);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        C18N.A1L(jSONArray.get(i), arrayListA0t2);
                    }
                }
                Iterator it = arrayListA0t2.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObjectA18 = C18N.A18(AnonymousClass001.A0h(it));
                    String string2 = jSONObjectA18.getJSONObject("profile").getString("uid");
                    C24750yX.A0C(string2);
                    String string3 = jSONObjectA18.getString("access_token");
                    C24750yX.A0C(string3);
                    Object obj = A00.get(c56y);
                    if (obj == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C57L c57l = new C57L(string2, string3, "FACEBOOK", null, (EnumC1081956b) obj, enumC1082056c);
                    c57l.A00 = A01(num, str);
                    arrayListA0t.add(c57l);
                }
                return arrayListA0t;
            } catch (Exception e) {
                throw new JSONException(e.getMessage());
            }
        } finally {
            cursorA00.close();
        }
    }
}

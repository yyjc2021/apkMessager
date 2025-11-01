package p000X;

import android.util.Base64;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.08a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C068008a {
    public static final C15840g2 A00(byte[] bArr) throws JSONException {
        byte[] bArrDecode;
        try {
            JSONArray jSONArray = new JSONObject(new String(bArr, AnonymousClass062.A05)).getJSONArray("entries");
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                C24750yX.A0F(jSONObject);
                C24750yX.A0G(jSONObject, 0);
                String string = jSONObject.getString("userId");
                JSONArray jSONArray2 = jSONObject.getJSONArray("features");
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                    C24750yX.A0C(jSONObject2);
                    String string2 = jSONObject2.getString(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE);
                    if (jSONObject2.has("backupData")) {
                        JSONArray jSONArray3 = jSONObject2.getJSONArray("backupData");
                        bArrDecode = new byte[jSONArray3.length()];
                        int length3 = jSONArray3.length();
                        for (int i3 = 0; i3 < length3; i3++) {
                            Object obj = jSONArray3.get(i3);
                            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Int");
                            bArrDecode[i3] = (byte) AnonymousClass001.A02(obj);
                        }
                    } else {
                        bArrDecode = Base64.decode(jSONObject2.getString("bd"), 0);
                    }
                    C24750yX.A0F(string2);
                    C24750yX.A0H(string2, 1, bArrDecode);
                    C16260gk c16260gk = new C16260gk();
                    c16260gk.A00 = string2;
                    c16260gk.A01 = bArrDecode;
                    arrayListA0t2.add(c16260gk);
                }
                C24750yX.A0F(string);
                C24750yX.A0G(string, 1);
                C16570ie c16570ie = new C16570ie();
                c16570ie.A00 = string;
                c16570ie.A01 = arrayListA0t2;
                arrayListA0t.add(c16570ie);
            }
            C15840g2 c15840g2 = new C15840g2();
            c15840g2.A00 = arrayListA0t;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c15840g2;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final byte[] A01(C15840g2 c15840g2) throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            JSONArray jSONArray = new JSONArray();
            for (C16570ie c16570ie : c15840g2.A00) {
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                JSONArray jSONArray2 = new JSONArray();
                for (C16260gk c16260gk : c16570ie.A01) {
                    JSONObject jSONObjectA153 = AnonymousClass001.A15();
                    jSONObjectA153.put(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, c16260gk.A00);
                    jSONObjectA153.put("bd", Base64.encodeToString(c16260gk.A01, 2));
                    jSONArray2.put(jSONObjectA153);
                }
                jSONObjectA152.put("userId", c16570ie.A00);
                jSONObjectA152.put("features", jSONArray2);
                jSONArray.put(jSONObjectA152);
            }
            jSONObjectA15.put("entries", jSONArray);
            byte[] bytes = C24750yX.A03(jSONObjectA15).getBytes(AnonymousClass062.A05);
            C24750yX.A0C(bytes);
            return bytes;
        } catch (Exception unused) {
            return null;
        }
    }
}

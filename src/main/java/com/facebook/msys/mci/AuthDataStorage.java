package com.facebook.msys.mci;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11170Te;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C1HP;
import p000X.C1US;
import p000X.C32031Xs;
import p000X.C79223mD;

/* loaded from: classes2.dex */
public class AuthDataStorage {
    public static volatile boolean sInitialized;
    public static volatile C32031Xs sObjectSerializer;
    public static volatile SharedPreferences sSharedPreferences;

    static {
        C1US.A00();
    }

    public static Object getFromRawKey(String str) throws JSONException, C79223mD {
        if (!sInitialized) {
            throw AnonymousClass001.A0T("Settings have not been initialized yet. Call initialize() first");
        }
        String string = sSharedPreferences.getString(str, null);
        try {
            if (string == null) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(string);
                String string2 = jSONObject.getString("type");
                if (string2.equals(StrictModeDI.empty)) {
                    return null;
                }
                if (string2.equals("double")) {
                    String string3 = jSONObject.getString("value");
                    try {
                        return Double.valueOf(Double.parseDouble(string3));
                    } catch (NumberFormatException unused) {
                        throw new JSONException(AbstractC10760Rg.A0Z("Could not parse double ", string3));
                    }
                }
                if (string2.equals("float")) {
                    String string4 = jSONObject.getString("value");
                    try {
                        return Float.valueOf(Float.parseFloat(string4));
                    } catch (NumberFormatException unused2) {
                        throw new JSONException(AbstractC10760Rg.A0Z("Could not parse float ", string4));
                    }
                }
                if (string2.equals("int")) {
                    String string5 = jSONObject.getString("value");
                    try {
                        return Integer.valueOf(Integer.parseInt(string5));
                    } catch (NumberFormatException unused3) {
                        throw new JSONException(AbstractC10760Rg.A0Z("Could not parse int ", string5));
                    }
                }
                if (string2.equals("long")) {
                    String string6 = jSONObject.getString("value");
                    try {
                        return C18O.A0c(string6);
                    } catch (NumberFormatException unused4) {
                        throw new JSONException(AbstractC10760Rg.A0Z("Could not parse long ", string6));
                    }
                }
                if (string2.equals("string")) {
                    return jSONObject.getString("value");
                }
                throw new JSONException(AbstractC10760Rg.A0Z("Unsupported type of object: ", string2));
            } catch (JSONException e) {
                throw new C79223mD(e);
            }
        } catch (C79223mD e2) {
            android.util.Log.e("AuthDataStorage", AbstractC10760Rg.A0Z("Error deserializing object for key ", str), e2);
            return null;
        }
    }

    public static synchronized boolean initialize(Context context) {
        boolean z;
        int i;
        AbstractC11170Te.A02("AuthDataStorage.initialize", 1546370689);
        try {
            z = false;
            if (sInitialized) {
                i = -76257947;
            } else {
                sSharedPreferences = context.getSharedPreferences("msys-auth-data", 0);
                sObjectSerializer = new C32031Xs();
                nativeInitialize();
                z = true;
                sInitialized = true;
                i = -1710046115;
            }
            AbstractC11170Te.A00(i);
        } catch (Throwable th) {
            AbstractC11170Te.A00(-1016893822);
            throw th;
        }
        return z;
    }

    public static boolean isMCPEnabledForAuthDataStorage() {
        return C1HP.A00(2);
    }

    public static native void nativeInitialize();

    public static void resetFromFacebookUserId(String str) {
        if (!sInitialized) {
            throw AnonymousClass001.A0T("Settings have not been initialized yet. Call initialize() first");
        }
        Map<String, ?> all = sSharedPreferences.getAll();
        SharedPreferences.Editor editorEdit = sSharedPreferences.edit();
        Iterator itA12 = AnonymousClass001.A12(all);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (AnonymousClass001.A0j(entryA13).startsWith(str)) {
                editorEdit.remove(AnonymousClass001.A0j(entryA13));
            }
        }
        editorEdit.commit();
    }

    public static void setWithRawKey(String str, Object obj) throws JSONException, C79223mD {
        if (!sInitialized) {
            throw AnonymousClass001.A0T("Settings have not been initialized yet. Call initialize() first");
        }
        try {
            SharedPreferences.Editor editorEdit = sSharedPreferences.edit();
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            try {
                if (obj == null) {
                    jSONObjectA15.put("type", StrictModeDI.empty);
                } else if (obj instanceof Double) {
                    jSONObjectA15.put("type", "double");
                    jSONObjectA15.put("value", obj.toString());
                } else if (obj instanceof Float) {
                    jSONObjectA15.put("type", "float");
                    jSONObjectA15.put("value", obj.toString());
                } else if (obj instanceof Integer) {
                    jSONObjectA15.put("type", "int");
                    jSONObjectA15.put("value", obj.toString());
                } else if (obj instanceof Long) {
                    jSONObjectA15.put("type", "long");
                    jSONObjectA15.put("value", obj.toString());
                } else {
                    if (!(obj instanceof String)) {
                        throw new C79223mD(AbstractC10760Rg.A0Z("Unsupported type of object: ", AnonymousClass001.A0Y(obj)));
                    }
                    jSONObjectA15.put("type", "string");
                    jSONObjectA15.put("value", obj.toString());
                }
                editorEdit.putString(str, jSONObjectA15.toString()).commit();
            } catch (JSONException e) {
                throw new C79223mD(e);
            }
        } catch (C79223mD e2) {
            android.util.Log.e("AuthDataStorage", AbstractC10760Rg.A0Z("Error serializing object for key ", str), e2);
        }
    }
}

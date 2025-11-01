package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import android.util.Log;
import java.util.Map;

/* renamed from: X.0Cz */
/* loaded from: classes.dex */
public final class C07950Cz {
    public static C17I A00;
    public static final C17I A01;
    public static final C17I A02 = new C17I() { // from class: X.0D0
        @Override // p000X.C17I
        public C09C[] AiG() {
            return new C09C[0];
        }

        @Override // p000X.C17I
        public C0A5[] Atx() {
            return new C0A5[0];
        }

        @Override // p000X.C17I
        public boolean D7W() {
            return false;
        }

        @Override // p000X.C17I
        public boolean D7X() {
            return false;
        }

        @Override // p000X.C17I
        public Map Aj4() {
            return AnonymousClass001.A0w();
        }
    };
    public static final AnonymousClass114 A03;

    static {
        C0D1 c0d1 = new C17I() { // from class: X.0D1
            @Override // p000X.C17I
            public C09C[] AiG() {
                return C07950Cz.A02().AiG();
            }

            @Override // p000X.C17I
            public Map Aj4() {
                return C07950Cz.A02().Aj4();
            }

            @Override // p000X.C17I
            public C0A5[] Atx() {
                return C07950Cz.A02().Atx();
            }

            @Override // p000X.C17I
            public boolean D7W() {
                return C07950Cz.A02().D7W();
            }

            @Override // p000X.C17I
            public boolean D7X() {
                return C07950Cz.A02().D7X();
            }
        };
        A01 = c0d1;
        A03 = new C0D2(c0d1);
    }

    public static SharedPreferences A00(Context context) {
        boolean zMoveSharedPreferencesFrom;
        if (context.isDeviceProtectedStorage()) {
            return A01(context);
        }
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        if (contextCreateDeviceProtectedStorageContext == null) {
            return null;
        }
        SharedPreferences sharedPreferencesA01 = A01(contextCreateDeviceProtectedStorageContext);
        if (sharedPreferencesA01 != null && !sharedPreferencesA01.getAll().isEmpty()) {
            return sharedPreferencesA01;
        }
        try {
            zMoveSharedPreferencesFrom = contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, "com.facebook.secure.switchoff");
        } catch (Throwable th) {
            Log.w("DefaultSwitchOffs", "Could not move SharedPreferences", th);
            zMoveSharedPreferencesFrom = false;
        }
        if (zMoveSharedPreferencesFrom) {
            sharedPreferencesA01 = A01(contextCreateDeviceProtectedStorageContext);
        }
        if (sharedPreferencesA01 == null) {
            return sharedPreferencesA01;
        }
        sharedPreferencesA01.edit().putInt("marker", 1).apply();
        return sharedPreferencesA01;
    }

    public static SharedPreferences A01(Context context) {
        try {
            return context.getSharedPreferences("com.facebook.secure.switchoff", 0);
        } catch (Throwable th) {
            Log.w("DefaultSwitchOffs", "Could not load SharedPreferences", th);
            return null;
        }
    }

    public static synchronized C17I A02() {
        C17I c17i;
        c17i = A00;
        if (c17i == null) {
            throw new IllegalStateException();
        }
        return c17i;
    }

    public static synchronized AnonymousClass114 A03() {
        return A03;
    }

    public static synchronized void A04(Context context) {
        context.getPackageName();
        if (A00 == null) {
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
            try {
                SharedPreferences sharedPreferencesA00 = A00(context);
                if (sharedPreferencesA00 == null) {
                    Log.w("DefaultSwitchOffs", "Could not load last config");
                } else {
                    String string = sharedPreferencesA00.getString("last_criteria", "");
                    String string2 = sharedPreferencesA00.getString("last_custom_config", "");
                    String string3 = sharedPreferencesA00.getString("last_deeplink_config", "");
                    A00 = new C0D5(C0D4.A00(string3), C0A5.A01(context, string), C09C.A00(string2));
                }
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                if (A00 == null) {
                    A00 = A02;
                }
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                throw th;
            }
        }
    }
}

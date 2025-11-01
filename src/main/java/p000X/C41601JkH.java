package p000X;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import java.util.Map;

/* renamed from: X.JkH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41601JkH {
    public static C41601JkH A02;
    public static final Object A03 = AnonymousClass001.A0S();
    public SharedPreferences A00;
    public C0K4 A01;

    public static final void A00(C41601JkH c41601JkH) {
        synchronized (A03) {
            c41601JkH.A00.edit().putString("acdc-device-uuid-map", new Gson().A08((Map) c41601JkH.A01.getValue())).apply();
        }
    }
}

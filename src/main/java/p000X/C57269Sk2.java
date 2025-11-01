package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.PreferenceScreen;

/* renamed from: X.Sk2, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57269Sk2 {
    public long A00;
    public Context A01;
    public SharedPreferences A02;
    public InterfaceC60099U7t A03;
    public U6M A04;
    public U6N A05;
    public PreferenceScreen A06;
    public String A07;

    public SharedPreferences A00() {
        SharedPreferences sharedPreferences = this.A02;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = this.A01.getSharedPreferences(this.A07, 0);
        this.A02 = sharedPreferences2;
        return sharedPreferences2;
    }
}

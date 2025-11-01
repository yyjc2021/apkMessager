package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

/* renamed from: X.40G, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C40G {
    public final Context A00;
    public final String A01;

    public C40G(Context context, String str) {
        this.A00 = context.getApplicationContext();
        this.A01 = str;
    }

    public void A00(C06T c06t) {
        C06T.A00(c06t, this.A01, "tier");
        C06T.A00(c06t, Double.valueOf(C1Tv.A00(System.currentTimeMillis())), "sent_time");
        Context context = this.A00;
        String networkOperatorName = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
        if (TextUtils.isEmpty(networkOperatorName)) {
            networkOperatorName = "n/a";
        }
        C06T.A00(c06t, networkOperatorName, "carrier");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        C06T.A00(c06t, activeNetworkInfo != null ? activeNetworkInfo.getTypeName() : "none", "conn");
    }
}

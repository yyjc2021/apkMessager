package p000X;

import android.util.Log;

/* renamed from: X.O3h, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C49904O3h implements OVU {
    public static final /* synthetic */ C49904O3h A00 = new C49904O3h();

    @Override // p000X.OVU
    public final void onFailure(Exception exc) {
        C47865Mpa c47865Mpa = O66.A05;
        if (Log.isLoggable("MobileVisionBase", 6)) {
            String str = c47865Mpa.A00;
            Log.e("MobileVisionBase", str != null ? str.concat("Error preloading model resource") : "Error preloading model resource", exc);
        }
    }
}

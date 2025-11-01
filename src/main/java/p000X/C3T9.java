package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.facebook.inject.FbInjector;

/* renamed from: X.3T9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3T9 implements C4J0 {
    public final Context A00 = FbInjector.A00();

    @Override // p000X.C4J0
    public boolean BRF() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) C28231Dh.A01(this.A00, 131195);
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    @Override // p000X.C4J0
    public Integer BcG() {
        return C0RG.A00;
    }
}

package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import com.facebook.conditionalworker.ConditionalWorkerManager;
import com.facebook.inject.FbInjector;

/* renamed from: X.4yT */
/* loaded from: classes4.dex */
public final class C105944yT {
    public C4EB A00;
    public final Context A01;
    public final Handler A02;
    public final C49Y A03;
    public final C105954yU A04;
    public volatile ConditionalWorkerManager A05;
    public volatile EnumC106214yv A06;

    public C105944yT() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C49Y c49y = (C49Y) C28231Dh.A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65621);
        C105954yU c105954yU = (C105954yU) C272118f.A01(131213);
        Handler handler = (Handler) AbstractC272018e.A05(16418);
        this.A01 = contextA00;
        this.A03 = c49y;
        this.A04 = c105954yU;
        this.A02 = handler;
    }

    public static EnumC106214yv A00(C105944yT c105944yT) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        Context context = c105944yT.A01;
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && (activeNetworkInfo = (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
            return connectivityManager.isActiveNetworkMetered() ? EnumC106214yv.CONNECTED_METERED : EnumC106214yv.CONNECTED_UNMETERED;
        }
        return null;
    }
}

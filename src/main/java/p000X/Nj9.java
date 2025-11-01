package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nj9 implements CallerContextable {
    public static final String __redex_internal_original_name = "CellularNetworkUtils";
    public final Context A00 = FbInjector.A00();
    public final C0M4 A02 = AbstractC93744aC.A0G();
    public final C0M4 A03 = C271818c.A00(131804);
    public final C110775Hk A01 = new C110775Hk((C110725Hf) C272118f.A01(131171), (C110715He) C272118f.A01(131172));

    public C4H6 A00(Integer num, String str, String str2, String str3, Map map) throws Exception {
        Context context = this.A00;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return AbstractC165617oR.A0h(AnonymousClass001.A0H("Failed to get connectivity manager"));
        }
        C110775Hk c110775Hk = this.A01;
        c110775Hk.A00(context, connectivityManager, C0RG.A0F, str3);
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addCapability(12);
        builder.addTransportType(0);
        try {
            SettableFuture settableFutureA0f = C18N.A0f();
            NKn nKn = (NKn) this.A03.get();
            LHU lhu = new LHU();
            lhu.A09 = new AtomicBoolean();
            lhu.A07 = str;
            lhu.A06 = str2;
            lhu.A05 = num;
            lhu.A08 = map;
            lhu.A01 = connectivityManager;
            lhu.A03 = c110775Hk;
            lhu.A00 = context;
            lhu.A02 = nKn;
            lhu.A04 = settableFutureA0f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            connectivityManager.requestNetwork(builder.build(), lhu, HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
            return settableFutureA0f;
        } catch (RuntimeException e) {
            C18N.A0I(this.A02).softReport(__redex_internal_original_name, e);
            return AbstractC165617oR.A0h(e);
        }
    }
}

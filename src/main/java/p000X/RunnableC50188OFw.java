package p000X;

import android.content.Context;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* renamed from: X.OFw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50188OFw implements Runnable {
    public static final String __redex_internal_original_name = "MessengerConsentBloksActionLauncher$prefetchAction$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ NDl A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    @NeverInline
    public RunnableC50188OFw(Context context, NDl nDl, String str, String str2, String str3, String str4, String str5) {
        this.A00 = context;
        this.A01 = nDl;
        this.A05 = str;
        this.A06 = str2;
        this.A03 = str3;
        this.A04 = str4;
        this.A02 = str5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.A00;
        HXU.A00(context);
        String strA0i = C18P.A0i();
        NDl nDl = this.A01;
        String str = this.A05;
        String str2 = this.A06;
        String str3 = this.A03;
        String str4 = this.A04;
        HashMap mapA03 = C05A.A03(AbstractC22356AkH.A1b("experience_id", strA0i, C18N.A17("flow_name", str)));
        if (str2 != null) {
            mapA03.put(Property.SYMBOL_Z_ORDER_SOURCE, str2);
        }
        if (str3 != null) {
            mapA03.put("device_id", str3);
        }
        if (str4 != null) {
            mapA03.put("extra_params_json", str4);
        }
        String str5 = this.A02;
        SettableFuture settableFutureA01 = NDl.A01(context, NDl.A00(str5, mapA03), nDl, str5);
        C273418w.A0J(nDl.A02, new C49925O4k(nDl, strA0i, AbstractC16250gj.A1H(str, str5, str2, str3, str4).toString(), 1), settableFutureA01);
    }
}

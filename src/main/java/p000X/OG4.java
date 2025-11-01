package p000X;

import android.content.Context;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class OG4 implements Runnable {
    public static final String __redex_internal_original_name = "MessengerConsentBloksActionLauncher$launchAction$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MYP A01;
    public final /* synthetic */ NDl A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public OG4(Context context, MYP myp, NDl nDl, String str, String str2, String str3, String str4, String str5, String str6) {
        this.A00 = context;
        this.A02 = nDl;
        this.A07 = str;
        this.A05 = str2;
        this.A08 = str3;
        this.A04 = str4;
        this.A06 = str5;
        this.A03 = str6;
        this.A01 = myp;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SettableFuture settableFutureA01;
        Context context = this.A00;
        HXU.A00(context);
        NDl nDl = this.A02;
        String str = this.A07;
        String str2 = this.A05;
        String str3 = this.A08;
        String str4 = this.A04;
        String str5 = this.A06;
        HashMap mapA03 = C05A.A03(AbstractC22356AkH.A1b("experience_id", str2, C18N.A17("flow_name", str)));
        if (str3 != null) {
            mapA03.put(Property.SYMBOL_Z_ORDER_SOURCE, str3);
        }
        if (str4 != null) {
            mapA03.put("device_id", str4);
        }
        if (str5 != null) {
            mapA03.put("extra_params_json", str5);
        }
        String str6 = this.A03;
        C64352vo c64352voA00 = NDl.A00(str6, mapA03);
        String string = AbstractC16250gj.A1H(str, str6, str3, str4, str5).toString();
        HashMap map = nDl.A05;
        if (map.containsKey(string)) {
            settableFutureA01 = C18N.A0f();
            BTR btr = (BTR) map.get(string);
            if (btr != null) {
                settableFutureA01.set(btr.A00);
                NMy nMy = NMy.A00;
                String str7 = btr.A01;
                synchronized (nMy) {
                    C24750yX.A0G(str7, 0);
                    NMy.A01.put(str7, str2);
                }
            } else {
                settableFutureA01 = NDl.A01(context, c64352voA00, nDl, str6);
            }
        }
        C273418w.A0J(nDl.A04, new LGU(16, context, nDl, this.A01), settableFutureA01);
    }
}

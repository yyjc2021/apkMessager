package p000X;

import android.content.Context;
import com.facebook.fbpay.deviceinfo.diinterfaces.BlueDeviceInfoProvider;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class OG2 implements Runnable {
    public static final String __redex_internal_original_name = "ModularGeneratePttHelper$generatePtt$2";
    public final /* synthetic */ C46983MZd A00;
    public final /* synthetic */ C48643NDz A01;
    public final /* synthetic */ N3G A02;
    public final /* synthetic */ NLX A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ Set A05;
    public final /* synthetic */ Executor A06;
    public final /* synthetic */ C03G A07;

    public OG2(C46983MZd c46983MZd, C48643NDz c48643NDz, N3G n3g, NLX nlx, List list, Set set, Executor executor, C03G c03g) {
        this.A03 = nlx;
        this.A00 = c46983MZd;
        this.A01 = c48643NDz;
        this.A07 = c03g;
        this.A04 = list;
        this.A05 = set;
        this.A06 = executor;
        this.A02 = n3g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NLX nlx = this.A03;
        C46983MZd c46983MZd = this.A00;
        C48643NDz c48643NDz = this.A01;
        Object obj = this.A07.element;
        C24750yX.A0G(c46983MZd, 0);
        HashMap map = new HashMap(c46983MZd.A0B);
        if (c48643NDz != null && C24750yX.areEqual(c46983MZd.A06, "VERIFY_FACTOR")) {
            map.put(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY, c48643NDz.A08);
            map.put("caps", c46983MZd.A09);
        }
        if (obj != null && C24750yX.areEqual(c46983MZd.A06, "ADD_CARD")) {
            C24750yX.areEqual(c46983MZd.A00.getPackageName(), "com.facebook.adsmanager");
        }
        Context context = c46983MZd.A00;
        map.put("device_id", BlueDeviceInfoProvider.A00(context).A00());
        map.put("app_id", context.getPackageName());
        HashSet hashSetA0y = C18N.A0y(this.A04);
        MRZ mrz = new MRZ();
        mrz.A00 = map;
        mrz.A01 = hashSetA0y;
        nlx.A03(new C49862O1o(c46983MZd, this.A02), mrz, c46983MZd.A06, this.A05, this.A06);
    }
}

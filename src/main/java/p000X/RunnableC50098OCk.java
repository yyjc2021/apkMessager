package p000X;

import com.facebook.wearlistener.DataLayerListenerService;
import com.google.android.gms.wearable.internal.zzhg;
import com.google.android.gms.wearable.zzag;
import java.util.Set;

/* renamed from: X.OCk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50098OCk implements Runnable {
    public static final String __redex_internal_original_name = "zzz";
    public final /* synthetic */ zzhg A00;
    public final /* synthetic */ zzag A01;

    public RunnableC50098OCk(zzhg zzhgVar, zzag zzagVar) {
        this.A01 = zzagVar;
        this.A00 = zzhgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DataLayerListenerService dataLayerListenerService = this.A01.A01;
        zzhg zzhgVar = this.A00;
        Set setA0r = AbstractC44815L6u.A0r(dataLayerListenerService);
        dataLayerListenerService.A06 = setA0r;
        setA0r.size();
        dataLayerListenerService.A06.size();
        DataLayerListenerService.A00(AbstractC53412Zr.A01(new O46(dataLayerListenerService, zzhgVar, 8), dataLayerListenerService.A06));
    }
}

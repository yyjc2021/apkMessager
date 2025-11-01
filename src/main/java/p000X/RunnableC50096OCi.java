package p000X;

import com.facebook.wearlistener.DataLayerListenerService;
import com.google.android.gms.wearable.internal.zzgp;
import com.google.android.gms.wearable.zzag;

/* renamed from: X.OCi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50096OCi implements Runnable {
    public static final String __redex_internal_original_name = "zzx";
    public final /* synthetic */ zzgp A00;
    public final /* synthetic */ zzag A01;

    public RunnableC50096OCi(zzgp zzgpVar, zzag zzagVar) {
        this.A01 = zzagVar;
        this.A00 = zzgpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DataLayerListenerService dataLayerListenerService = this.A01.A01;
        zzgp zzgpVar = this.A00;
        dataLayerListenerService.A06 = AbstractC44815L6u.A0r(dataLayerListenerService);
        dataLayerListenerService.A05.size();
        dataLayerListenerService.A05.size();
        DataLayerListenerService.A00(AbstractC53412Zr.A01(new O46(dataLayerListenerService, zzgpVar, 6), dataLayerListenerService.A05));
    }
}

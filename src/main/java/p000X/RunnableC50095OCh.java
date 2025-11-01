package p000X;

import com.facebook.wearlistener.DataLayerListenerService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.zzag;
import redex.C$StoreFenceHelper;

/* renamed from: X.OCh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50095OCh implements Runnable {
    public static final String __redex_internal_original_name = "zzw";
    public final /* synthetic */ DataHolder A00;
    public final /* synthetic */ zzag A01;

    public RunnableC50095OCh(DataHolder dataHolder, zzag zzagVar) {
        this.A01 = zzagVar;
        this.A00 = dataHolder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DataHolder dataHolder = this.A00;
        C46491M8f c46491M8f = new C46491M8f();
        ((AbstractC49887O2o) c46491M8f).A00 = dataHolder;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c46491M8f.A02 = false;
        c46491M8f.A00 = new Status(dataHolder.A05, null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            DataLayerListenerService dataLayerListenerService = this.A01.A01;
            dataLayerListenerService.A06 = AbstractC44815L6u.A0r(dataLayerListenerService);
            dataLayerListenerService.A04.size();
            dataLayerListenerService.A04.size();
            C46491M8f.A00(c46491M8f);
            c46491M8f.A01.size();
            DataLayerListenerService.A00(AbstractC53412Zr.A01(new O46(dataLayerListenerService, c46491M8f, 5), dataLayerListenerService.A04));
        } finally {
            DataHolder dataHolder2 = ((AbstractC49887O2o) c46491M8f).A00;
            if (dataHolder2 != null) {
                dataHolder2.close();
            }
        }
    }
}

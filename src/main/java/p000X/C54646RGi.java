package p000X;

import android.graphics.Bitmap;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import redex.C$StoreFenceHelper;

/* renamed from: X.RGi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54646RGi implements Style.OnStyleLoaded {

    /* renamed from: $t */
    public final int f3205$t;
    public final Object A00;
    public final Object A01;

    public C54646RGi(Object obj, Object obj2, int i) {
        this.f3205$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // com.mapbox.mapboxsdk.maps.Style.OnStyleLoaded
    public void onStyleLoaded(Style style) {
        switch (this.f3205$t) {
            case 0:
                InterfaceC55885Rrg locationEngine = ((C54417R4z) this.A00).A04.locationComponent.getLocationEngine();
                QWS qws = new QWS();
                qws.A01 = 1000L;
                qws.A00 = 0L;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                locationEngine.CrN(null, new RFO(this), qws);
                return;
            case 1:
                style.addImage(((R51) this.A00).A08, (Bitmap) this.A01);
                return;
            default:
                PaU paU = (PaU) this.A00;
                MapboxMap mapboxMap = (MapboxMap) this.A01;
                C53368QEd c53368QEd = PaU.A0D;
                if (c53368QEd == null || mapboxMap.getStyle() == null) {
                    return;
                }
                C35291fi c35291fi = (C35291fi) c53368QEd.A00.get();
                if (C51580Ovm.A00 == null) {
                    synchronized (C51580Ovm.class) {
                        if (C51580Ovm.A00 == null) {
                            C51580Ovm.A00 = new C51580Ovm(c35291fi);
                        }
                    }
                }
                AbstractC62122ri abstractC62122riA3q = C51580Ovm.A00.A00.A3q("mapbox_render_map");
                if (abstractC62122riA3q.A0C()) {
                    abstractC62122riA3q.A09("surface", paU.A0C.A03);
                    abstractC62122riA3q.A03();
                    return;
                }
                return;
        }
    }
}

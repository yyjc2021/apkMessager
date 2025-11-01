package p000X;

import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.layers.Layer;

/* loaded from: classes10.dex */
public final class RGg implements Style.OnStyleLoaded {

    /* renamed from: $t */
    public final int f3203$t;
    public final Object A00;

    public RGg(Object obj, int i) {
        this.f3203$t = i;
        this.A00 = obj;
    }

    @Override // com.mapbox.mapboxsdk.maps.Style.OnStyleLoaded
    public void onStyleLoaded(Style style) {
        int i = this.f3203$t;
        Object obj = this.A00;
        switch (i) {
            case 0:
                R51 r51 = (R51) obj;
                style.addLayer(r51.A06);
                style.addSource(r51.A07);
                break;
            case 1:
                R51 r512 = (R51) obj;
                style.removeLayer(r512.A06);
                style.removeSource(r512.A07);
                style.removeImage(r512.A08);
                break;
            case 2:
                C53869Qhg c53869Qhg = (C53869Qhg) obj;
                style.addSource(c53869Qhg.A04);
                style.addLayer(c53869Qhg.A03);
                break;
            default:
                PaU paU = (PaU) obj;
                paU.setForeground(null);
                if (paU.A0C.A04) {
                    Layer layer = style.getLayer("OSM_POIs_Labels");
                    Layer layer2 = style.getLayer("airport_labels");
                    if (layer != null) {
                        AbstractC50866Og1.A1N(layer, "none", "visibility");
                    }
                    if (layer2 != null) {
                        AbstractC50866Og1.A1N(layer2, "none", "visibility");
                        break;
                    }
                }
                break;
        }
    }
}

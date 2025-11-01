package p000X;

import com.facebook.messaging.photos.editing.ImageLayer;
import com.facebook.messaging.photos.editing.StickerLayer;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.layer.TextLayer;

/* renamed from: X.KUv */
/* loaded from: classes8.dex */
public final class RunnableC43021KUv implements Runnable {
    public static final String __redex_internal_original_name = "StickerLayerPresenter$2$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ IE9 A01;

    public RunnableC43021KUv(IE9 ie9, int i) {
        this.A01 = ie9;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C38794Ia9 c38794Ia9 = (C38794Ia9) this.A01.A00;
        C40658JNa c40658JNa = c38794Ia9.A06;
        if (c40658JNa == null) {
            return;
        }
        StickerLayer stickerLayer = c38794Ia9.A07;
        int i = this.A00;
        int i2 = 0;
        while (true) {
            C40994JaO c40994JaO = c40658JNa.A00.A0W;
            if (i2 >= c40994JaO.A06.size()) {
                return;
            }
            Layer layerA01 = c40994JaO.A01(i2);
            if (((layerA01 instanceof TextLayer) || (layerA01 instanceof ImageLayer)) && layerA01.A06 == stickerLayer.A06) {
                layerA01.A05 = i;
                C41734Jmf.A00(layerA01, EnumC39832Ivd.A03);
            }
            i2++;
        }
    }
}

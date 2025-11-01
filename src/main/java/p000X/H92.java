package p000X;

import com.mapbox.mapboxsdk.C0424R;

/* loaded from: classes7.dex */
public final class H92 implements InterfaceC44368KvW {
    public final /* synthetic */ FEO A00;

    public H92(FEO feo) {
        this.A00 = feo;
    }

    @Override // p000X.InterfaceC44368KvW
    public boolean DL1(int i, Object obj) {
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                this.A00.A01.A01 = AnonymousClass001.A01(obj);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                this.A00.A01.A02 = AnonymousClass001.A01(obj);
                break;
            case 45:
                this.A00.A01.A05 = (String) obj;
                break;
            case 46:
                this.A00.A01.A00 = AnonymousClass001.A01(obj);
                break;
        }
        return false;
    }
}

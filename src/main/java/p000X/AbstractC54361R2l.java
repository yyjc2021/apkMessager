package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.ColorFilter;

/* renamed from: X.R2l */
/* loaded from: classes10.dex */
public abstract class AbstractC54361R2l implements InterfaceC55982Rti {
    public FilterModel A00;
    public InterfaceC55630Rls A01;

    @Override // p000X.InterfaceC55982Rti
    public void A96(FilterManagerImpl filterManagerImpl) {
        FilterModel filterModel = this.A00;
        if (filterManagerImpl.mCachedModel != filterModel) {
            filterManagerImpl.mCachedModel = filterModel;
            filterManagerImpl.createFilter(this.A01.createFilterFactory(filterModel.getFilterName()));
        }
    }

    @Override // p000X.InterfaceC55982Rti
    public /* synthetic */ void A9B(FilterManagerImpl filterManagerImpl, InterfaceC55858RrB interfaceC55858RrB, Long l) {
    }

    @Override // p000X.InterfaceC55982Rti
    public /* synthetic */ void A9K(FilterManagerImpl filterManagerImpl, float f, int i, int i2) {
        if (!(this instanceof C51676OxV)) {
            throw AnonymousClass001.A0q("applyTransform is not supported");
        }
        ColorFilter colorFilter = (ColorFilter) this.A00;
        filterManagerImpl.setFloatArrayParameter("texture_transform", colorFilter.A09);
        filterManagerImpl.setFloatArrayParameter("content_transform", colorFilter.A08);
    }

    @Override // p000X.InterfaceC55982Rti
    public FilterModel Aor() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55982Rti
    public /* synthetic */ int BEs() {
        if (this instanceof C51676OxV) {
            return ((ColorFilter) this.A00).A01.A0A;
        }
        return 0;
    }

    @Override // p000X.InterfaceC55982Rti
    public /* synthetic */ int BF1() {
        if (this instanceof C51676OxV) {
            return ((ColorFilter) this.A00).A01.A0B;
        }
        return 0;
    }

    @Override // p000X.InterfaceC55982Rti
    public /* synthetic */ float getAspectRatio() {
        if (this instanceof C51676OxV) {
            return ((ColorFilter) this.A00).A01.A00;
        }
        return 0.0f;
    }
}

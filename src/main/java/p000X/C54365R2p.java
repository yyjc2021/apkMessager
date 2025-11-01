package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.impl.messenger.MessengerFilterFactoryProvider;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.ColorFilter;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterChain;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterGroup;
import redex.C$StoreFenceHelper;

/* renamed from: X.R2p */
/* loaded from: classes10.dex */
public final class C54365R2p implements InterfaceC55631Rlt {
    public MessengerFilterFactoryProvider A00 = new MessengerFilterFactoryProvider();

    public C54365R2p() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC55631Rlt
    public InterfaceC55982Rti Aos(FilterModel filterModel) {
        InterfaceC55982Rti c54364R2o;
        C24750yX.A0G(filterModel, 0);
        if (filterModel instanceof ColorFilter) {
            c54364R2o = new C51676OxV((ColorFilter) filterModel, this.A00);
        } else if (filterModel instanceof FilterChain) {
            c54364R2o = new C54363R2n((FilterChain) filterModel, this);
        } else if (filterModel instanceof FilterGroup) {
            c54364R2o = new C54362R2m((FilterGroup) filterModel, this);
        } else {
            if (!(filterModel instanceof ValueMapFilterModel)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                AbstractC50865Og0.A1T(filterModel, "No FilterUpdater for ", sbA0k);
                throw C18O.A0R(sbA0k);
            }
            ValueMapFilterModel valueMapFilterModel = (ValueMapFilterModel) filterModel;
            boolean zAreEqual = C24750yX.areEqual(valueMapFilterModel.getFilterName(), "split_screen");
            MessengerFilterFactoryProvider messengerFilterFactoryProvider = this.A00;
            if (zAreEqual) {
                C24750yX.A0G(messengerFilterFactoryProvider, 2);
                c54364R2o = new C51677OxW(valueMapFilterModel, messengerFilterFactoryProvider, this);
            } else {
                c54364R2o = new C54364R2o(valueMapFilterModel, messengerFilterFactoryProvider, this);
            }
        }
        return c54364R2o;
    }
}

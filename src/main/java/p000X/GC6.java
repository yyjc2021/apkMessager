package p000X;

import java.util.List;
import libraries.access.src.main.base.common.FXAccessLibraryDeviceRequest;
import libraries.access.src.main.base.common.FXAccessLibraryDeviceRequestItem;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GC6 {
    public final List A00 = AnonymousClass001.A0t();

    public final FXAccessLibraryDeviceRequest A00() {
        List list = this.A00;
        FXAccessLibraryDeviceRequest fXAccessLibraryDeviceRequest = new FXAccessLibraryDeviceRequest();
        fXAccessLibraryDeviceRequest.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fXAccessLibraryDeviceRequest;
    }

    public final void A01(EnumC1081956b enumC1081956b, MHI mhi) {
        List list = this.A00;
        FXAccessLibraryDeviceRequestItem fXAccessLibraryDeviceRequestItem = new FXAccessLibraryDeviceRequestItem();
        fXAccessLibraryDeviceRequestItem.A01 = enumC1081956b;
        fXAccessLibraryDeviceRequestItem.A02 = mhi;
        fXAccessLibraryDeviceRequestItem.A00 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(fXAccessLibraryDeviceRequestItem);
    }
}

package p000X;

import com.facebook.wearable.connectivity.bluetooth.gattreader2.GattReader2$requestMtu$$inlined$filter$1$2;

/* renamed from: X.DjU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28954DjU implements InterfaceC17500kW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC17500kW A01;

    public C28954DjU(InterfaceC17500kW interfaceC17500kW, int i) {
        this.A01 = interfaceC17500kW;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        Object objCollect = this.A01.collect(new GattReader2$requestMtu$$inlined$filter$1$2(interfaceC17470kT, this.A00), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}

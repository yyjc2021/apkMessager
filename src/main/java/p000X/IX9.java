package p000X;

import com.facebook.litho.annotations.Comparable;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* loaded from: classes8.dex */
public final class IX9 extends AbstractC64162vT implements InterfaceC1079254u {

    @Comparable(type = 3)
    public boolean A00;

    @Comparable(type = 3)
    public boolean A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        if (A9F(c52122Sr) != null) {
            throw AnonymousClass001.A0p();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0011  */
    @Override // p000X.InterfaceC1079254u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC51872Rq A9F(C52122Sr c52122Sr) {
        boolean z;
        if (c52122Sr.A00 != 0) {
            return null;
        }
        boolean z2 = this.A00;
        if (Boolean.valueOf(z2) != null) {
            z = z2 ? false : true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        C51932Rw c51932RwA02 = AbstractC51872Rq.A02("InboxAdsPostClickTruncatingDescriptionComponent");
        c51932RwA02.A03(C2IU.A01);
        c51932RwA02.A02 = new C51912Ru(3000.0d, 100.0d);
        C51932Rw c51932RwA022 = AbstractC51872Rq.A02("InboxAdsPostClickTruncatingDescriptionComponent");
        AbstractC22352AkD.A1L(c51932RwA022);
        c51932RwA022.A02(0.0f);
        c51932RwA022.A01(0.0f);
        AbstractC165607oQ.A1R(c51932RwA022, MapboxConstants.ANIMATION_DURATION_SHORT);
        C123295rH c123295rHA0K = AbstractC22357AkI.A0K(c51932RwA02, c51932RwA022);
        this.A00 = boolValueOf.booleanValue();
        return c123295rHA0K;
    }
}

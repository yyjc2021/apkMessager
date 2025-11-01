package p000X;

import android.content.Context;
import com.facebook.xapp.messaging.composer.theme.customization.event.OpenThemeCustomizationEvent;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AIP implements InterfaceC22036AeY {
    public C4H5 A00;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C24750yX.A0G(interfaceC1519178w, 1);
        if (C9ID.A00(10, interfaceC1519178w)) {
            C4H5 c4h5 = this.A00;
            Integer num = C0RG.A00;
            C24750yX.A0G(num, 0);
            OpenThemeCustomizationEvent openThemeCustomizationEvent = new OpenThemeCustomizationEvent();
            openThemeCustomizationEvent.A00 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4h5.ARf(openThemeCustomizationEvent);
        }
    }
}

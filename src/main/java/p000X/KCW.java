package p000X;

import android.app.Activity;
import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.stickers.model.Sticker;

/* loaded from: classes8.dex */
public final /* synthetic */ class KCW implements InterfaceC44280Ku1 {
    public final /* synthetic */ C41975Jt3 A00;

    public /* synthetic */ KCW(C41975Jt3 c41975Jt3) {
        this.A00 = c41975Jt3;
    }

    @Override // p000X.InterfaceC44280Ku1
    public final void ADM(Activity activity, Sticker sticker) {
        C41975Jt3 c41975Jt3 = this.A00;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("sticker", sticker);
        C42349K4c c42349K4c = c41975Jt3.A00;
        CallerContext callerContext = C42349K4c.A1j;
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) c42349K4c.A0C.get();
        C1ER.A00(C1EO.A01(bundleA0G, c42349K4c.A06, C42349K4c.A1j, blueServiceOperationFactory, AbstractC93724aA.A00(17), 0, -114021279), true);
        if (activity != null) {
            activity.setResult(-1);
        }
    }
}

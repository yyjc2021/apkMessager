package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;

/* renamed from: X.TjR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59163TjR implements InterfaceC09450Kv {
    public U9M A00;
    public final /* synthetic */ C57196SiS A01;

    public C59163TjR(C57196SiS c57196SiS) {
        this.A01 = c57196SiS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        int iA04 = C18P.A04(intent, -730074785);
        if (AnonymousClass001.A1W("com.facebook.instantexperiences.payment.ACTION_SHIPPING_OPTION_UPDATED", intent)) {
            U9M u9m = this.A00;
            if (u9m != 0) {
                String strAdQ = u9m.AdQ();
                if (strAdQ == null) {
                    IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    C0D8.A01(619839630, iA04);
                    throw illegalStateExceptionA0P;
                }
                u9m.AH7(AbstractC47085Mc3.A00(EnumC56811SWt.HANDLE_SHIPPING_OPTION, strAdQ, ((BrowserLiteJSBridgeCall) u9m).A05, intent.getStringExtra("shippingOptionID")));
            }
            C57196SiS c57196SiS = this.A01;
            C59165TjT.A00(null, c57196SiS.A06, c57196SiS);
            i = 357549598;
        } else {
            i = 1234092890;
        }
        C0D8.A01(i, iA04);
    }
}

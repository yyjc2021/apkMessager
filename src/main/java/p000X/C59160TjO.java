package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;

/* renamed from: X.TjO, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59160TjO implements InterfaceC09450Kv {
    public final /* synthetic */ C57196SiS A00;

    public C59160TjO(C57196SiS c57196SiS) {
        this.A00 = c57196SiS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        int iA04 = C18P.A04(intent, 2102688952);
        if (AnonymousClass001.A1W("intent_messenger_checkout_canceled", intent)) {
            C57196SiS c57196SiS = this.A00;
            U9M u9m = c57196SiS.A01;
            if (u9m != 0) {
                String strAdQ = u9m.AdQ();
                if (strAdQ == null) {
                    IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    C0D8.A01(-1157544534, iA04);
                    throw illegalStateExceptionA0P;
                }
                u9m.AH7(AbstractC47085Mc3.A00(EnumC56811SWt.HANDLE_PAYMENT_CANCEL, strAdQ, ((BrowserLiteJSBridgeCall) u9m).A05, null));
            }
            c57196SiS.A01 = null;
            C59165TjT.A00(null, c57196SiS.A06, c57196SiS);
            c57196SiS.A00.unregisterReceiver(c57196SiS.A02);
            i = 1178971241;
        } else {
            i = -36931732;
        }
        C0D8.A01(i, iA04);
    }
}

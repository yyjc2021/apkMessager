package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;

/* renamed from: X.TjT */
/* loaded from: classes11.dex */
public final class C59165TjT implements InterfaceC09450Kv {
    public U9M A00;
    public final /* synthetic */ C57196SiS A01;

    public C59165TjT(C57196SiS c57196SiS) {
        this.A01 = c57196SiS;
    }

    public static void A00(U9M u9m, C59162TjQ c59162TjQ, C57196SiS c57196SiS) {
        c59162TjQ.A00 = u9m;
        c57196SiS.A07.A00 = u9m;
        c57196SiS.A03.A00 = u9m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        int iA04 = C18P.A04(intent, 96420226);
        if (AnonymousClass001.A1W("com.facebook.instantexperiences.payment.ACTION_CHARGE_REQUEST", intent)) {
            U9M u9m = this.A00;
            if (u9m != 0) {
                String strAdQ = u9m.AdQ();
                if (strAdQ == null) {
                    IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    C0D8.A01(1605987487, iA04);
                    throw illegalStateExceptionA0P;
                }
                u9m.AH7(AbstractC47085Mc3.A00(EnumC56811SWt.HANDLE_CHARGE, strAdQ, ((BrowserLiteJSBridgeCall) u9m).A05, intent.getStringExtra("chargeRequestPayload")));
            }
            C57196SiS c57196SiS = this.A01;
            A00(null, c57196SiS.A06, c57196SiS);
            i = -1954109612;
        } else {
            i = 1963652568;
        }
        C0D8.A01(i, iA04);
    }
}

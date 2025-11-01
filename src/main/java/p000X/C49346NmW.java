package p000X;

import com.facebook.quicksilver.webviewprocess.QuicksilverWebViewActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import kotlin.jvm.functions.Function0;

/* renamed from: X.NmW */
/* loaded from: classes9.dex */
public final class C49346NmW implements InterfaceC44244KtQ {

    /* renamed from: $t */
    public final int f2882$t;
    public final Object A00;

    public C49346NmW(Object obj, int i) {
        this.f2882$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44244KtQ
    public final void CUL() {
        C46937MXb c46937MXb;
        switch (this.f2882$t) {
            case 0:
                Function0 function0 = (Function0) this.A00;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 1:
                InterfaceC44244KtQ interfaceC44244KtQ = ((C40964JZt) this.A00).A03;
                if (interfaceC44244KtQ != null) {
                    interfaceC44244KtQ.CUL();
                    return;
                }
                return;
            case 2:
                c46937MXb = (C46937MXb) this.A00;
                break;
            case 3:
                QuicksilverWebviewService quicksilverWebviewService = ((M0G) this.A00).A00;
                if (quicksilverWebviewService != null) {
                    quicksilverWebviewService.A0B(null, MJD.A0A);
                    return;
                }
                return;
            default:
                c46937MXb = ((QuicksilverWebViewActivity) this.A00).A04;
                if (c46937MXb == null) {
                    return;
                }
                break;
        }
        if (c46937MXb.A03) {
            return;
        }
        c46937MXb.A00.A00(EnumC46648MKa.NEW_GAME_TOAST, "impression");
        c46937MXb.A03 = true;
    }
}

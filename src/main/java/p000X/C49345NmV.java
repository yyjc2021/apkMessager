package p000X;

import android.view.View;
import android.view.WindowManager;
import com.facebook.quicksilver.webviewprocess.QuicksilverWebViewActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import java.lang.ref.WeakReference;

/* renamed from: X.NmV */
/* loaded from: classes9.dex */
public final class C49345NmV implements InterfaceC44243KtP {

    /* renamed from: $t */
    public final int f2881$t;
    public final Object A00;

    public C49345NmV(Object obj, int i) {
        this.f2881$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44243KtP
    public final void C18() {
        WindowManager windowManager;
        WeakReference weakReference;
        View view;
        C46937MXb c46937MXb;
        switch (this.f2881$t) {
            case 0:
                C40964JZt c40964JZt = (C40964JZt) this.A00;
                if (c40964JZt.A0A && (windowManager = c40964JZt.A0B) != null && (weakReference = c40964JZt.A05) != null && (view = (View) weakReference.get()) != null) {
                    c40964JZt.A0A = false;
                    if (view.isShown()) {
                        view.setVisibility(8);
                        try {
                            windowManager.removeView(view);
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                }
                InterfaceC44243KtP interfaceC44243KtP = c40964JZt.A02;
                if (interfaceC44243KtP != null) {
                    interfaceC44243KtP.C18();
                    return;
                }
                return;
            case 1:
                c46937MXb = (C46937MXb) this.A00;
                break;
            case 2:
                QuicksilverWebviewService quicksilverWebviewService = ((M0G) this.A00).A00;
                if (quicksilverWebviewService != null) {
                    quicksilverWebviewService.A0B(null, MJD.A08);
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
        if (c46937MXb.A01 || c46937MXb.A02) {
            return;
        }
        c46937MXb.A00.A00(EnumC46648MKa.NEW_GAME_TOAST, "auto_dismiss");
        c46937MXb.A01 = true;
    }
}

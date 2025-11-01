package p000X;

import android.content.Context;
import android.view.WindowManager;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.APk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21508APk implements Runnable {
    public static final String __redex_internal_original_name = "ActiveCallControls$audioDisabledRunnable$2$1";
    public final /* synthetic */ ActiveCallControls A00;

    public RunnableC21508APk(ActiveCallControls activeCallControls) {
        this.A00 = activeCallControls;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActiveCallControls activeCallControls = this.A00;
        if (activeCallControls.A0b) {
            C78353kW c78353kW = C78343kV.A03;
            c78353kW.A05("ActiveCallControls", "MESSENGER AUDIO DISABLED BY SYSTEM", new Object[0]);
            activeCallControls.A0Y = true;
            if (!activeCallControls.isShown() || !activeCallControls.isAttachedToWindow()) {
                Context context = activeCallControls.getContext();
                AbstractC165607oQ.A1G(context, C18O.A0f(context, activeCallControls.getResources().getString(2132026101), 2132031980), 1);
                return;
            }
            DialogInterfaceC37358Hog dialogInterfaceC37358Hog = activeCallControls.A0B;
            if (dialogInterfaceC37358Hog == null || !dialogInterfaceC37358Hog.isShowing()) {
                try {
                    C273418w.A0G(activeCallControls.A0u);
                    Context contextA0B = AbstractC93734aB.A0B(activeCallControls);
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(activeCallControls.A0q);
                    C24750yX.A0I(contextA0B, migColorSchemeA0o);
                    C23061AwO c23061AwO = new C23061AwO(contextA0B, migColorSchemeA0o);
                    c23061AwO.A0M(2132031983);
                    c23061AwO.A05(2132031982);
                    c23061AwO.A0K(false);
                    c23061AwO.A0D(new A6b(activeCallControls, 0), 2132031981);
                    DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
                    activeCallControls.A0B = dialogInterfaceC37358HogA0L;
                    dialogInterfaceC37358HogA0L.show();
                } catch (WindowManager.BadTokenException e) {
                    c78353kW.A02("ActiveCallControls", "Attempting to show audio disabled dialog failed with BadTokenException", e, new Object[0]);
                }
            }
        }
    }
}

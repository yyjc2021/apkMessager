package p000X;

import android.app.Activity;
import android.view.Window;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.OQf */
/* loaded from: classes9.dex */
public abstract class AbstractC50395OQf extends AbstractC46991MZm {
    public SoftReference A00;
    public WeakReference A01;
    public WeakReference A02;

    public final Activity A06() {
        WeakReference weakReference = this.A01;
        if (weakReference == null) {
            C24750yX.A0O("activityRef");
            throw C0RU.createAndThrow();
        }
        Activity activity = (Activity) weakReference.get();
        if (activity != null) {
            return activity;
        }
        throw AnonymousClass001.A0R("Activity is null");
    }

    public final Window A07() {
        WeakReference weakReference = this.A02;
        if (weakReference == null) {
            C24750yX.A0O("windowRef");
            throw C0RU.createAndThrow();
        }
        Window window = (Window) weakReference.get();
        if (window != null) {
            return window;
        }
        throw AnonymousClass001.A0R("Window is null");
    }

    @NeverInline
    public final InterfaceC50554OYg A08() {
        SoftReference softReference = this.A00;
        if (softReference == null) {
            C24750yX.A0O("unifiedLauncherFlowConfigRef");
            throw C0RU.createAndThrow();
        }
        InterfaceC50554OYg interfaceC50554OYg = (InterfaceC50554OYg) softReference.get();
        if (interfaceC50554OYg != null) {
            return interfaceC50554OYg;
        }
        throw AnonymousClass001.A0R("UnifiedLauncherFlowConfig is null");
    }

    public void A09(InterfaceC50554OYg interfaceC50554OYg) {
        String strAbq;
        String strAbp;
        Map mapA0w;
        this.A00 = new SoftReference(interfaceC50554OYg);
        try {
            this.A01 = AbstractC93734aB.A1C(A08().AXY());
            this.A02 = AbstractC93734aB.A1C(A06().getWindow());
            NKa nKaA00 = A00();
            try {
                strAbq = A08().Abq();
            } catch (Exception unused) {
                strAbq = "";
            }
            try {
                strAbp = A08().Abp();
            } catch (Exception unused2) {
                strAbp = "";
            }
            HashMap mapA0w2 = AnonymousClass001.A0w();
            C24750yX.A0I(strAbq, strAbp);
            String strAbp2 = "";
            NKa.A00(nKaA00, "initial_async_controller_request_start", "", strAbq, strAbp, mapA0w2);
            try {
                A04();
                InterfaceC44480KxM interfaceC44480KxMA01 = A01();
                try {
                    strAbp2 = A08().Abp();
                } catch (Exception unused3) {
                }
                C46941MXf c46941MXfA00 = AbstractC47438Mi8.A00(strAbp2);
                try {
                    mapA0w = A08().Abu();
                } catch (Exception unused4) {
                    mapA0w = AnonymousClass001.A0w();
                }
                c46941MXfA00.A03 = mapA0w;
                c46941MXfA00.A00 = new C49944O5d(this, 3);
                c46941MXfA00.A00(A06(), interfaceC44480KxMA01);
            } catch (Exception e) {
                String localizedMessage = e.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "async controller launch failed";
                }
                A05(localizedMessage);
            }
        } catch (Exception e2) {
            String localizedMessage2 = e2.getLocalizedMessage();
            if (localizedMessage2 == null) {
                localizedMessage2 = "async controller launch failed";
            }
            A05(localizedMessage2);
        }
    }
}

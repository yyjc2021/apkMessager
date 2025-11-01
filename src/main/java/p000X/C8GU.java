package p000X;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8GU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8GU implements InterfaceC22200AhY {
    public int A00;
    public Handler A01;
    public InterfaceC21969AdS A02;
    public boolean A03;
    public final Context A04;
    public final DisplayManager.DisplayListener A05;
    public final Looper A06;
    public final C0K4 A07;
    public final Function0 A08;
    public final boolean A09;

    public /* synthetic */ C8GU(Context context, Looper looper) {
        C186688qS c186688qS = new C186688qS(39, context, looper);
        C24750yX.A0G(looper, 2);
        this.A04 = context;
        this.A06 = looper;
        this.A08 = c186688qS;
        this.A00 = -1;
        this.A09 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319063793810328L);
        this.A07 = AnonymousClass016.A01(new C186548qD(this, 33));
        this.A05 = new DisplayManager.DisplayListener() { // from class: X.8GV
            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayAdded(int i) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayChanged(int i) {
                this.A00.A00();
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayRemoved(int i) {
            }
        };
    }

    public final void A00() {
        if (this.A09 && this.A03) {
            Object systemService = this.A04.getSystemService("window");
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
            if (rotation != this.A00) {
                this.A00 = rotation;
                Handler handler = this.A01;
                if (handler != null) {
                    handler.post(new ASE(this, rotation));
                }
            }
        }
    }

    @Override // p000X.InterfaceC22200AhY
    public void D0s(Handler handler, InterfaceC21969AdS interfaceC21969AdS) {
        C24750yX.A0G(interfaceC21969AdS, 0);
        this.A02 = interfaceC21969AdS;
        this.A01 = handler;
        if (this.A09) {
            return;
        }
        ((C8J4) this.A07.getValue()).D0s(handler, interfaceC21969AdS);
    }

    @Override // p000X.InterfaceC22200AhY
    public void DHC() {
        this.A02 = null;
        this.A01 = null;
        if (this.A09) {
            return;
        }
        ((C8J4) this.A07.getValue()).DHC();
    }

    @Override // p000X.InterfaceC22200AhY
    public void disable() {
        this.A03 = false;
        if (!this.A09) {
            ((OrientationEventListener) this.A07.getValue()).disable();
            return;
        }
        Object systemService = this.A04.getSystemService("display");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
            throw C0RU.createAndThrow();
        }
        ((DisplayManager) systemService).unregisterDisplayListener(this.A05);
    }

    @Override // p000X.InterfaceC22200AhY
    public void enable() {
        this.A03 = true;
        if (!this.A09) {
            ((OrientationEventListener) this.A07.getValue()).enable();
            return;
        }
        Object systemService = this.A04.getSystemService("display");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        ((DisplayManager) systemService).registerDisplayListener(this.A05, this.A01);
        A00();
    }
}

package p000X;

import android.hardware.display.DisplayManager;
import androidx.media3.common.util.Util;

/* renamed from: X.6KR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6KR implements InterfaceC163407kP, DisplayManager.DisplayListener {
    public InterfaceC161837hl A00;
    public final DisplayManager A01;

    public C6KR(DisplayManager displayManager) {
        this.A01 = displayManager;
    }

    @Override // p000X.InterfaceC163407kP
    public void Cm2(InterfaceC161837hl interfaceC161837hl) {
        this.A00 = interfaceC161837hl;
        DisplayManager displayManager = this.A01;
        displayManager.registerDisplayListener(this, Util.A0H(null));
        interfaceC161837hl.Bze(displayManager.getDisplay(0));
    }

    @Override // p000X.InterfaceC163407kP
    public void DGl() {
        this.A01.unregisterDisplayListener(this);
        this.A00 = null;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i) {
        InterfaceC161837hl interfaceC161837hl = this.A00;
        if (interfaceC161837hl == null || i != 0) {
            return;
        }
        interfaceC161837hl.Bze(this.A01.getDisplay(0));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i) {
    }
}

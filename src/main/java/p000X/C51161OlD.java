package p000X;

import android.hardware.display.DisplayManager;

/* renamed from: X.OlD */
/* loaded from: classes10.dex */
public final class C51161OlD implements DisplayManager.DisplayListener {
    public final DisplayManager A00;
    public final /* synthetic */ C51160OlC A01;

    public C51161OlD(DisplayManager displayManager, C51160OlC c51160OlC) {
        this.A01 = c51160OlC;
        this.A00 = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i) {
        if (i == 0) {
            C51160OlC.A00(this.A01);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i) {
    }
}

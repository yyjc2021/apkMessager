package p000X;

import android.os.Handler;
import android.view.Window;
import com.meta.metaai.contextual.screenshot.ScreenshotHelper;

/* loaded from: classes8.dex */
public final class KLU implements InterfaceC44391Kvu {
    public Handler A00;
    public JSM A01;
    public InterfaceC44391Kvu A02;

    @Override // p000X.InterfaceC44391Kvu
    public Object DEi(Window window, InterfaceC09350Kg interfaceC09350Kg) {
        return window.getDecorView().isHardwareAccelerated() ? ScreenshotHelper.A00.A00(window, this.A01, this.A02, interfaceC09350Kg, C43336Kdd.A00(this, window, null, 13)) : this.A02.DEi(window, interfaceC09350Kg);
    }
}

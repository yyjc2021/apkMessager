package p000X;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import com.meta.metaai.contextual.screenshot.ModernPixelCopyScreenshotProvider$takeScreenshot$2;
import com.meta.metaai.contextual.screenshot.ScreenshotHelper;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KLV implements InterfaceC44391Kvu {
    public final Handler A00;
    public final JSM A01;
    public final InterfaceC44391Kvu A02;

    public /* synthetic */ KLV(JSM jsm) {
        C24750yX.A0G(jsm, 1);
        KLT klt = new KLT();
        klt.A00 = jsm;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = jsm;
        this.A02 = klt;
        this.A00 = AnonymousClass001.A09();
    }

    @Override // p000X.InterfaceC44391Kvu
    public Object DEi(Window window, InterfaceC09350Kg interfaceC09350Kg) {
        View decorView = window.getDecorView();
        C24750yX.A0C(decorView);
        return decorView.isHardwareAccelerated() ? ScreenshotHelper.A00.A00(window, this.A01, this.A02, interfaceC09350Kg, new ModernPixelCopyScreenshotProvider$takeScreenshot$2(decorView, this, null)) : this.A02.DEi(window, interfaceC09350Kg);
    }
}

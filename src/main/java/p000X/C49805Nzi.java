package p000X;

import com.facebook.inject.FbInjector;

/* renamed from: X.Nzi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49805Nzi implements OYU {
    public final C46939MXd A00 = (C46939MXd) AbstractC272018e.A07(FbInjector.A00(), 132761);

    @Override // p000X.OYU
    public void C0J() {
        this.A00.A00(AbstractC10760Rg.A0Z("ScreenshotDetectionDebugger: Detector Paused: ", "App went to background."));
    }

    @Override // p000X.OYU
    public void C0K(String str) {
        this.A00.A00(AbstractC10760Rg.A0Z("ScreenshotDetectionDebugger: Detector Started: ", str));
    }

    @Override // p000X.OYU
    public void C4M(String str) {
        this.A00.A00(AbstractC10760Rg.A0Z("ScreenshotDetectionDebugger: Detection Failed: ", str));
    }

    @Override // p000X.OYU
    public void C9J(String str) {
        this.A00.A00(AbstractC10760Rg.A0Z("ScreenshotDetectionDebugger: Initialization Failed: ", str));
    }

    @Override // p000X.OYU
    public void CYR(String str, String str2) {
        this.A00.A00(AbstractC10760Rg.A0x("ScreenshotDetectionDebugger: Successfully detected a screeenshot! URI: ", str, " Path: ", str2));
    }
}

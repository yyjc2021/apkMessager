package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;

/* loaded from: classes8.dex */
public class HTB implements InterfaceC164147lf {
    public final int A00;
    public final LightweightQuickPerformanceLogger A01;
    public final String A02;

    public HTB(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, String str, int i) {
        this.A01 = lightweightQuickPerformanceLogger;
        this.A00 = i;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC164147lf
    public void C0j() {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
        int i = this.A00;
        lightweightQuickPerformanceLogger.markerAnnotate(i, "module", this.A02);
        lightweightQuickPerformanceLogger.markerEnd(i, (short) 2);
    }

    @Override // p000X.InterfaceC164147lf
    public void C2n() {
        this.A01.markerStart(this.A00);
    }

    @Override // p000X.InterfaceC164147lf
    public void CPQ(HVX hvx) {
        MarkerEditor markerEditorWithMarker = this.A01.withMarker(this.A00);
        markerEditorWithMarker.annotate("sfd", hvx.A02);
        markerEditorWithMarker.annotate("lfd", hvx.A00);
        markerEditorWithMarker.annotate(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, hvx.A03);
        markerEditorWithMarker.markerEditingCompleted();
    }
}

package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class HUX {
    public int A00;
    public int A01;
    public C0M4 A02;
    public LightweightQuickPerformanceLogger A03;
    public MarkerEditor A04;
    public String A05;
    public boolean A06;
    public String A07;

    public void A00() {
        MarkerEditor markerEditorWithMarker = this.A03.withMarker(this.A00, this.A01);
        this.A04 = markerEditorWithMarker;
        markerEditorWithMarker.annotate("module", this.A05);
        this.A04.annotate("surface_session_id", this.A07);
        this.A06 = true;
    }

    public void A01() {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A03;
        int i = this.A00;
        int i2 = this.A01;
        lightweightQuickPerformanceLogger.markerStart(i, i2);
        if (this.A07 == null) {
            this.A07 = AbstractC56282fG.A00;
        }
        C0M4 c0m4 = this.A02;
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "endpoint", ((C2TX) c0m4.get()).A00().isPresent() ? ((C2TX) c0m4.get()).A00().get().toString() : XplatRemoteAsset.UNKNOWN);
    }

    public void A02(String str, double d) {
        Preconditions.checkNotNull(this.A04);
        Preconditions.checkState(this.A06);
        this.A04.annotate(str, d);
    }

    public void A03(String str, int i) {
        Preconditions.checkNotNull(this.A04);
        Preconditions.checkState(this.A06);
        this.A04.annotate(str, i);
    }

    public void A04(String str, long j) {
        MarkerEditor markerEditor = this.A04;
        if (markerEditor != null) {
            boolean z = this.A06;
            if (z) {
                markerEditor.annotate(str, j);
                return;
            }
            Preconditions.checkState(z);
        } else {
            Preconditions.checkNotNull(markerEditor);
        }
        throw C0RU.createAndThrow();
    }

    public void A05(String str, String str2) {
        MarkerEditor markerEditor = this.A04;
        if (markerEditor != null) {
            boolean z = this.A06;
            if (z) {
                if (str2 != null) {
                    markerEditor.annotate(str, str2);
                    return;
                }
                return;
            }
            Preconditions.checkState(z);
        } else {
            Preconditions.checkNotNull(markerEditor);
        }
        throw C0RU.createAndThrow();
    }
}

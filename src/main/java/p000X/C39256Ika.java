package p000X;

import com.facebook.messaging.aibot.botpicker.ugcbot.creation.gallery.CircularCanvasCropOverlayView;

/* renamed from: X.Ika, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39256Ika extends KHZ {
    public final /* synthetic */ CircularCanvasCropOverlayView A00;

    public C39256Ika(CircularCanvasCropOverlayView circularCanvasCropOverlayView) {
        this.A00 = circularCanvasCropOverlayView;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    @Override // p000X.InterfaceC44539KyL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean CRS(JYP jyp) {
        boolean z;
        C24750yX.A0G(jyp, 0);
        CircularCanvasCropOverlayView circularCanvasCropOverlayView = this.A00;
        if (!circularCanvasCropOverlayView.A0A) {
            return true;
        }
        float fA00 = jyp.A00();
        float f = circularCanvasCropOverlayView.A02 * fA00;
        boolean zA1S = C18O.A1S((f > 200.0f ? 1 : (f == 200.0f ? 0 : -1)));
        float f2 = circularCanvasCropOverlayView.A00;
        if (f2 + f <= circularCanvasCropOverlayView.A08) {
            z = f2 - f >= ((float) circularCanvasCropOverlayView.A07);
        }
        float f3 = circularCanvasCropOverlayView.A01;
        boolean z2 = f3 + f <= ((float) circularCanvasCropOverlayView.A06) && f3 - f >= ((float) circularCanvasCropOverlayView.A09);
        if (!zA1S || !z2 || !z) {
            fA00 = 1.0f;
        }
        circularCanvasCropOverlayView.A03 = fA00;
        circularCanvasCropOverlayView.invalidate();
        return true;
    }

    @Override // p000X.InterfaceC44539KyL
    public boolean CRU(JYP jyp) {
        C24750yX.A0G(jyp, 0);
        CircularCanvasCropOverlayView circularCanvasCropOverlayView = this.A00;
        circularCanvasCropOverlayView.A0A = ECH.A1Z((((float) Math.hypot(jyp.A03 - circularCanvasCropOverlayView.A00, jyp.A04 - circularCanvasCropOverlayView.A01)) > circularCanvasCropOverlayView.A02 ? 1 : (((float) Math.hypot(jyp.A03 - circularCanvasCropOverlayView.A00, jyp.A04 - circularCanvasCropOverlayView.A01)) == circularCanvasCropOverlayView.A02 ? 0 : -1)));
        return true;
    }
}

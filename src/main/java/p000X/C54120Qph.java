package p000X;

import android.media.ImageReader;

/* renamed from: X.Qph, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54120Qph implements ImageReader.OnImageAvailableListener {
    public final /* synthetic */ C54093Qob A00;
    public final /* synthetic */ QNC A01;

    public C54120Qph(C54093Qob c54093Qob, QNC qnc) {
        this.A00 = c54093Qob;
        this.A01 = qnc;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        C54093Qob c54093Qob = this.A00;
        boolean z = c54093Qob.A09;
        QNC qnc = this.A01;
        if (z) {
            C54093Qob.A0E(c54093Qob, qnc);
        } else {
            C54093Qob.A0D(c54093Qob, qnc);
        }
    }
}

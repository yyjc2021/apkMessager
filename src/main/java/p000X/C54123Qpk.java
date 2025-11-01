package p000X;

import android.media.ImageWriter;
import com.facebook.common.time.AwakeTimeSinceBootClock;

/* renamed from: X.Qpk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54123Qpk implements ImageWriter.OnImageReleasedListener {
    public final /* synthetic */ AwakeTimeSinceBootClock A00;
    public final /* synthetic */ C53438QHh A01;
    public final /* synthetic */ C54093Qob A02;

    public C54123Qpk(AwakeTimeSinceBootClock awakeTimeSinceBootClock, C53438QHh c53438QHh, C54093Qob c54093Qob) {
        this.A02 = c54093Qob;
        this.A01 = c53438QHh;
        this.A00 = awakeTimeSinceBootClock;
    }

    @Override // android.media.ImageWriter.OnImageReleasedListener
    public final void onImageReleased(ImageWriter imageWriter) {
        C54093Qob c54093Qob = this.A02;
        ImageWriter imageWriter2 = c54093Qob.A03;
        if (imageWriter2 != null) {
            imageWriter2.setOnImageReleasedListener(null, c54093Qob.A04);
        }
        C53438QHh c53438QHh = this.A01;
        this.A00.nowNanos();
        InterfaceC55687Rmo interfaceC55687Rmo = c53438QHh.A00;
        if (interfaceC55687Rmo != null) {
            interfaceC55687Rmo.C69();
        }
    }
}

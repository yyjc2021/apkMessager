package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class RA1 implements InterfaceC56000Ru3 {
    public final BlockingQueue A00 = new LinkedBlockingQueue();
    public final BlockingQueue A01 = new LinkedBlockingQueue();

    @Override // p000X.InterfaceC56000Ru3
    public C54538R9z ANl(long j) {
        try {
            return (C54538R9z) this.A00.poll(j, TimeUnit.MICROSECONDS);
        } catch (InterruptedException unused) {
            AnonymousClass001.A16();
            return null;
        }
    }

    @Override // p000X.InterfaceC56000Ru3
    public C54538R9z ANn(long j) {
        try {
            return (C54538R9z) this.A01.poll(j, TimeUnit.MICROSECONDS);
        } catch (InterruptedException unused) {
            AnonymousClass001.A16();
            return null;
        }
    }

    @Override // p000X.InterfaceC56000Ru3
    public void Af1() {
    }

    @Override // p000X.InterfaceC56000Ru3
    public Surface AtJ() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC56000Ru3
    public MediaFormat B3l() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC56000Ru3
    public void CkU(C54538R9z c54538R9z) {
        this.A01.offer(c54538R9z);
    }

    @Override // p000X.InterfaceC56000Ru3
    public void Cmv(C54538R9z c54538R9z) {
        Cmw(c54538R9z, true);
    }

    @Override // p000X.InterfaceC56000Ru3
    public void Cmw(C54538R9z c54538R9z, boolean z) {
        if (c54538R9z.A02 >= 0) {
            this.A00.offer(c54538R9z);
        }
    }

    @Override // p000X.InterfaceC56000Ru3
    public void DAs() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC56000Ru3
    public void start() {
        this.A00.offer(new C54538R9z(0, null, new MediaCodec.BufferInfo()));
    }

    @Override // p000X.InterfaceC56000Ru3
    public void stop() {
    }
}

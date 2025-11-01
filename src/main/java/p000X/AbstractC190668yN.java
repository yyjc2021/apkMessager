package p000X;

import android.view.Surface;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.8yN */
/* loaded from: classes5.dex */
public abstract class AbstractC190668yN implements InterfaceC22252AiY {
    public Surface A00;
    public AbstractC51048OjA A01;
    public final AtomicBoolean A04 = new AtomicBoolean(false);
    public final AtomicBoolean A03 = new AtomicBoolean(false);
    public final AtomicReference A02 = new AtomicReference(null);
    public volatile boolean A05 = true;

    /* JADX WARN: Removed duplicated region for block: B:22:0x000a  */
    @Override // p000X.InterfaceC22252AiY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean ADS(long j, long j2) {
        boolean z;
        if (this.A01 != null) {
            z = this.A05;
        }
        return z;
    }

    @Override // p000X.InterfaceC22252AiY
    public void BTf(Surface surface, C8DN c8dn) {
        if (this.A01 != null) {
            if (this.A00 == surface) {
                C18960nH.A0E("BaseVideoOutput", "GLSurface already created, high chance it might cause an issue");
                return;
            }
            release();
        }
        if (surface != null && surface.isValid()) {
            this.A01 = c8dn.A08(surface);
            this.A00 = surface;
            this.A04.set(true);
        }
        this.A03.set(false);
    }

    @Override // p000X.InterfaceC22252AiY
    public boolean Bi3() {
        AbstractC51048OjA abstractC51048OjA = this.A01;
        if (abstractC51048OjA != null) {
            return abstractC51048OjA.A05();
        }
        return false;
    }

    @Override // p000X.InterfaceC22252AiY
    public void CYg() {
        String str;
        C206119q6 c206119q6 = (C206119q6) this.A02.get();
        if (!this.A03.compareAndSet(false, true) || c206119q6 == null) {
            return;
        }
        C8KY c8ky = c206119q6.A00;
        if (C8I7.A05(c8ky.A07)) {
            int i = c8ky.A00;
            if (i == 1) {
                str = "grid_view";
            } else if (i == 2) {
                str = "floating_view";
            } else if (i == 3) {
                str = "dominate_speaker_list";
            } else if (i != 4 && i == 5) {
                str = "media_grid_view";
            }
            C201669ha c201669ha = (C201669ha) C273418w.A0D(c8ky.A06);
            synchronized (c201669ha) {
                if (C273418w.A0C(c201669ha.A00).isMarkerOn(579669752)) {
                    C78353kW c78353kW = C78343kV.A03;
                    c78353kW.A05("AvatarEffectDeliveryQPLLogger", "markSelfVideoViewRendered with location %s", str);
                    C273418w.A0C(c201669ha.A00).markerPoint(579669752, "self_view_rendered");
                    C273418w.A0C(c201669ha.A00).markerAnnotate(579669752, "self_view_render_location", str);
                    if (c201669ha.A01) {
                        AbstractC165607oQ.A1T(c78353kW, "AvatarEffectDeliveryQPLLogger", "marker ends with success");
                        C273418w.A0C(c201669ha.A00).markerEnd(579669752, (short) 2);
                    }
                } else {
                    AbstractC165607oQ.A1T(C78343kV.A03, "AvatarEffectDeliveryQPLLogger", "markSelfVideoViewRendered skipped because marker is not started");
                }
            }
        }
        C8oM.A00(c8ky.A0J).BKZ(AbstractC165637oT.A0m(c8ky.A08).A0A).AHB("self_first_frame_rendered");
    }

    public void D3L(long j) {
        AbstractC51048OjA abstractC51048OjA = this.A01;
        if (abstractC51048OjA != null) {
            abstractC51048OjA.A04(j);
        }
    }

    @Override // p000X.InterfaceC22252AiY
    public int getHeight() {
        AbstractC51048OjA abstractC51048OjA = this.A01;
        if (abstractC51048OjA != null) {
            return abstractC51048OjA.A00();
        }
        return 0;
    }

    @Override // p000X.InterfaceC22252AiY
    public int getWidth() {
        AbstractC51048OjA abstractC51048OjA = this.A01;
        if (abstractC51048OjA != null) {
            return abstractC51048OjA.A01();
        }
        return 0;
    }

    @Override // p000X.InterfaceC22252AiY
    public void release() {
        AbstractC51048OjA abstractC51048OjA = this.A01;
        if (abstractC51048OjA != null) {
            abstractC51048OjA.A02();
            this.A01 = null;
        }
        this.A04.set(false);
        this.A00 = null;
    }

    @Override // p000X.InterfaceC22252AiY
    public final synchronized void setEnabled(boolean z) {
        this.A05 = z;
    }

    @Override // p000X.InterfaceC22252AiY
    public void swapBuffers() {
        AbstractC51048OjA abstractC51048OjA = this.A01;
        if (abstractC51048OjA != null) {
            abstractC51048OjA.A03();
        }
    }
}

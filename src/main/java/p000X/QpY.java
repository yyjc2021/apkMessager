package p000X;

import android.hardware.Camera;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes10.dex */
public final class QpY implements Camera.OnZoomChangeListener {
    public int A00;
    public int A01;
    public int A02;
    public Camera A03;
    public Handler A04;
    public C52865Pul A05;
    public C8F9 A06;
    public C53786QbC A07;
    public Callable A08;
    public volatile int A09;
    public volatile List A0A;
    public volatile boolean A0B;
    public volatile boolean A0C;
    public volatile boolean A0D;
    public volatile boolean A0E;

    public void A00(int i) {
        if (!this.A0B || i == this.A09 || i > this.A01 || i < 0) {
            return;
        }
        if (AbstractC36437HSs.A15() == Thread.currentThread()) {
            throw AnonymousClass001.A0T("Attempting to zoom on the UI thread!");
        }
        if (this.A0E) {
            synchronized (this) {
                this.A02 = i;
                if (!this.A0C) {
                    this.A0C = true;
                    Camera camera = this.A03;
                    C06D.A02(camera);
                    camera.startSmoothZoom(i);
                } else if (!this.A0D) {
                    this.A0D = true;
                    Camera camera2 = this.A03;
                    C06D.A02(camera2);
                    camera2.stopSmoothZoom();
                }
            }
        }
        try {
            C51803P3i c51803P3iA00 = this.A05.A00(this.A00);
            AbstractC53851QhI.A03(AbstractC53883Qhv.A12, c51803P3iA00, Integer.valueOf(i));
            c51803P3iA00.A02();
            Camera camera3 = this.A03;
            C06D.A02(camera3);
            onZoomChange(i, true, camera3);
        } catch (Exception e) {
            RuntimeException runtimeExceptionA0r = C18N.A0r(AbstractC10760Rg.A0V("Failed to set zoom level to: ", i), e);
            synchronized (this) {
                C18N.A1C(this.A04, runtimeExceptionA0r, 2);
            }
        }
    }

    @Override // android.hardware.Camera.OnZoomChangeListener
    public synchronized void onZoomChange(int i, boolean z, Camera camera) {
        this.A09 = i;
        if (this.A0E) {
            this.A0C = !z;
            if (z) {
                this.A0D = false;
                if (this.A0B && this.A02 != i) {
                    this.A07.A07("update_zoom_level", this.A08);
                }
            }
        }
        Handler handler = this.A04;
        handler.sendMessage(handler.obtainMessage(1, i, z ? 1 : 0));
    }
}

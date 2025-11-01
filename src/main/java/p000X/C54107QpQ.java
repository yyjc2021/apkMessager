package p000X;

import android.graphics.SurfaceTexture;

/* renamed from: X.QpQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54107QpQ implements SurfaceTexture.OnFrameAvailableListener {
    public int A00;
    public long A01;
    public SurfaceTexture A02;
    public C52721PsE A03;
    public Object A04;
    public boolean A05;
    public boolean A06;

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.A01++;
        Object obj = this.A04;
        synchronized (obj) {
            if (this.A05) {
                throw AnonymousClass001.A0T("frameAvailable already set, frame could be dropped");
            }
            this.A05 = true;
            obj.notifyAll();
        }
    }
}

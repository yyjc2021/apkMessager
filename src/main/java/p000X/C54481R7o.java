package p000X;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.ColorSpaceTransform;
import android.hardware.camera2.params.RggbChannelVector;
import android.os.SystemClock;
import java.lang.ref.WeakReference;

/* renamed from: X.R7o */
/* loaded from: classes10.dex */
public final class C54481R7o implements InterfaceC55912RsE, InterfaceC55808Rq2 {
    public static final float[] A0A = new float[4];
    public static final int[] A0B = new int[18];
    public QYS A00;
    public InterfaceC55698Rmz A01;
    public QQs A02;
    public QMa A03;
    public Long A04;
    public WeakReference A05;
    public boolean A06;
    public volatile C55160RbY A07;
    public volatile C52455Pnf A08;
    public volatile Boolean A09;

    @Override // p000X.InterfaceC55808Rq2
    public void AC6() {
        this.A02.A00();
    }

    @Override // p000X.InterfaceC55808Rq2
    public /* bridge */ /* synthetic */ Object BAr() {
        if (this.A09 == null) {
            throw AnonymousClass001.A0P("Photo capture operation hasn't completed yet.");
        }
        if (!this.A09.booleanValue()) {
            throw this.A07;
        }
        C52455Pnf c52455Pnf = this.A08;
        if (c52455Pnf == null || c52455Pnf.A01 == null) {
            throw AnonymousClass001.A0P("Photo capture data is null.");
        }
        return c52455Pnf;
    }

    @Override // p000X.InterfaceC55912RsE
    public void BtT(InterfaceC55937Rso interfaceC55937Rso, QMb qMb) {
        C53911QiT c53911QiTA00 = C53911QiT.A00();
        C53911QiT.A01(c53911QiTA00, 6, c53911QiTA00.A03);
        C53729QZs c53729QZsA01 = this.A00.A01(qMb);
        try {
            RggbChannelVector rggbChannelVector = (RggbChannelVector) qMb.A00(CaptureResult.COLOR_CORRECTION_GAINS);
            if (rggbChannelVector != null) {
                float[] fArr = A0A;
                rggbChannelVector.copyTo(fArr, 0);
                c53729QZsA01.A01(C53729QZs.A0H, fArr);
            }
        } catch (IllegalArgumentException unused) {
        }
        try {
            ColorSpaceTransform colorSpaceTransform = (ColorSpaceTransform) qMb.A00(CaptureResult.COLOR_CORRECTION_TRANSFORM);
            if (colorSpaceTransform != null) {
                int[] iArr = A0B;
                colorSpaceTransform.copyElements(iArr, 0);
                c53729QZsA01.A01(C53729QZs.A0I, iArr);
            }
        } catch (IllegalArgumentException unused2) {
        }
        this.A04 = (Long) qMb.A00(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (this.A06 && Boolean.TRUE.equals(this.A09)) {
            this.A02.A01();
        }
    }

    @Override // p000X.InterfaceC55912RsE
    public void BtZ(C53391QFc c53391QFc) {
        this.A05.clear();
    }

    @Override // p000X.InterfaceC55912RsE
    public void Btk(InterfaceC55937Rso interfaceC55937Rso) {
        C53911QiT.A00().A03 = SystemClock.elapsedRealtime();
    }

    @Override // p000X.InterfaceC55912RsE
    public void CDd(int i) {
        WeakReference weakReference = this.A05;
        weakReference.get();
        if (i == 100) {
            weakReference.clear();
        }
    }
}

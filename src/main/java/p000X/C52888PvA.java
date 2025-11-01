package p000X;

import android.graphics.Rect;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import java.util.concurrent.FutureTask;

/* renamed from: X.PvA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52888PvA {
    public CameraDevice A00;
    public CameraManager A01;
    public InterfaceC22015AeD A02;
    public QFT A03;
    public C52849PuT A04;
    public C54055QnF A05;
    public C54040Qmo A06;
    public C51801P3g A07;
    public QYE A08;
    public C53786QbC A09;
    public FutureTask A0A;
    public boolean A0B;
    public volatile boolean A0C;
    public volatile boolean A0D;
    public volatile boolean A0E;

    public synchronized void A00() {
        FutureTask futureTask = this.A0A;
        if (futureTask != null) {
            this.A09.A08(futureTask);
            this.A0A = null;
        }
    }

    public void A01(CaptureRequest.Builder builder, C54482R7p c54482R7p) {
        InterfaceC55937Rso interfaceC55937Rso;
        this.A04.A01("Can only reset focus on the Optic thread.");
        if (this.A05 == null || this.A06 == null || builder == null || this.A08 == null || !this.A0D || (interfaceC55937Rso = this.A05.A0B) == null) {
            return;
        }
        this.A0E = false;
        this.A0C = false;
        C54040Qmo c54040Qmo = this.A06;
        float fA01 = C54040Qmo.A01(c54040Qmo, c54040Qmo.A05()) * 100.0f;
        C54040Qmo c54040Qmo2 = this.A06;
        Rect rect = c54040Qmo2.A04;
        MeteringRectangle[] meteringRectangleArrA04 = C54040Qmo.A04(c54040Qmo2, c54040Qmo2.A0D);
        C54040Qmo c54040Qmo3 = this.A06;
        C54055QnF.A01(rect, builder, this.A08, meteringRectangleArrA04, C54040Qmo.A04(c54040Qmo3, c54040Qmo3.A0C), fA01);
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
        AbstractC50863Ofy.A1F(builder, key, 2);
        interfaceC55937Rso.AEL(builder.build(), c54482R7p);
        CameraManager cameraManager = this.A01;
        CameraDevice cameraDevice = this.A00;
        C06D.A02(cameraDevice);
        String id = cameraDevice.getId();
        C51801P3g c51801P3g = this.A07;
        C06D.A02(c51801P3g);
        int iA00 = AbstractC53614QSz.A00(cameraManager, builder, c51801P3g, this.A08, id, 0);
        builder.set(key, 0);
        interfaceC55937Rso.D46(builder.build(), c54482R7p);
        if (iA00 == 1) {
            AbstractC50863Ofy.A1F(builder, key, 1);
            interfaceC55937Rso.AEL(builder.build(), c54482R7p);
            builder.set(key, 0);
        }
    }

    public synchronized void A02(CaptureRequest.Builder builder, C54482R7p c54482R7p, long j) {
        CallableC55032RXu callableC55032RXu = new CallableC55032RXu(4, builder, this, c54482R7p);
        A00();
        this.A0A = this.A09.A02("reset_focus", callableC55032RXu, j);
    }

    public void A03(C54482R7p c54482R7p) {
        C51801P3g c51801P3g;
        QYE qye = this.A08;
        C06D.A02(qye);
        if (AbstractC50864Ofz.A1a(QYE.A0A, qye)) {
            if (AbstractC50864Ofz.A1a(QYE.A09, this.A08) && (c51801P3g = this.A07) != null && AbstractC50865Og0.A1a(AbstractC53883Qhv.A0Q, c51801P3g)) {
                this.A0B = true;
                c54482R7p.A08 = new InterfaceC55695Rmw() { // from class: X.R7f
                    @Override // p000X.InterfaceC55695Rmw
                    public final void C6V(boolean z) {
                        this.A00.A04(z ? C0RG.A0u : C0RG.A15, null);
                    }
                };
                return;
            }
        }
        c54482R7p.A08 = null;
        this.A0B = false;
    }

    public void A04(Integer num, float[] fArr) {
        if (this.A02 != null) {
            C53958Qju.A00(new RTZ(this, num, fArr));
        }
    }
}

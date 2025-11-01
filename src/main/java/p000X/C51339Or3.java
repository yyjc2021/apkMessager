package p000X;

import android.hardware.camera2.CameraDevice;
import java.util.concurrent.ExecutionException;

/* renamed from: X.Or3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51339Or3 extends CameraDevice.StateCallback implements InterfaceC55808Rq2 {
    public CameraDevice A00;
    public C55160RbY A01;
    public QFU A02;
    public QFW A03;
    public QQs A04;
    public Boolean A05;

    @Override // p000X.InterfaceC55808Rq2
    public void AC6() {
        this.A04.A00();
    }

    @Override // p000X.InterfaceC55808Rq2
    public /* bridge */ /* synthetic */ Object BAr() {
        Boolean bool = this.A05;
        if (bool == null) {
            throw AnonymousClass001.A0P("Open Camera operation hasn't completed yet.");
        }
        if (!bool.booleanValue()) {
            throw this.A01;
        }
        CameraDevice cameraDevice = this.A00;
        C06D.A02(cameraDevice);
        return cameraDevice;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public void onClosed(CameraDevice cameraDevice) throws ExecutionException, InterruptedException {
        super.onClosed(cameraDevice);
        this.A00 = null;
        QFU qfu = this.A02;
        if (qfu != null) {
            R8G r8g = qfu.A00;
            if (r8g.A0l == cameraDevice) {
                C54055QnF c54055QnF = r8g.A0V;
                QP5 qp5 = r8g.A0n;
                if (qp5 != null) {
                    r8g.A0a.A03();
                    if (!qp5.A00.isEmpty()) {
                        C53958Qju.A00(new RNB(qp5));
                    }
                }
                r8g.A0s = false;
                r8g.A0t = false;
                r8g.A0l = null;
                r8g.A0G = null;
                r8g.A0B = null;
                r8g.A0C = null;
                r8g.A07 = null;
                C54040Qmo c54040Qmo = r8g.A0A;
                if (c54040Qmo != null) {
                    c54040Qmo.A0E.removeMessages(1);
                    c54040Qmo.A08 = null;
                    c54040Qmo.A06 = null;
                    c54040Qmo.A07 = null;
                    c54040Qmo.A05 = null;
                    c54040Qmo.A04 = null;
                    c54040Qmo.A0A = null;
                    c54040Qmo.A0D = null;
                    c54040Qmo.A0C = null;
                }
                r8g.A09.D5B();
                r8g.A0U.A00();
                QRJ qrj = r8g.A0W;
                if (qrj.A0D && (!r8g.A0u || qrj.A0C)) {
                    InterfaceC56101Rvr interfaceC56101Rvr = r8g.A0D;
                    if (interfaceC56101Rvr != null) {
                        interfaceC56101Rvr.AWK(InterfaceC56101Rvr.A0a);
                    }
                    try {
                        r8g.A0b.A00(new C51795P3a(qfu, 13), "on_camera_closed_stop_video_recording", new RYD(qfu, 15)).get();
                    } catch (InterruptedException | ExecutionException e) {
                        AbstractC54007Qlg.A00(4, 0, e);
                    }
                }
                if (c54055QnF.A0B != null) {
                    synchronized (C54055QnF.A0U) {
                        C54482R7p c54482R7p = c54055QnF.A09;
                        if (c54482R7p != null) {
                            c54482R7p.A0J = false;
                            c54055QnF.A09 = null;
                        }
                    }
                    try {
                        c54055QnF.A0B.A3b();
                        c54055QnF.A0B.close();
                    } catch (Exception unused) {
                    }
                    c54055QnF.A0B = null;
                }
                String id = cameraDevice.getId();
                C51796P3b c51796P3b = r8g.A0S;
                if (id.equals(c51796P3b.A00)) {
                    c51796P3b.A01();
                    c51796P3b.A00 = null;
                }
            }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public void onDisconnected(CameraDevice cameraDevice) {
        if (this.A00 == null) {
            this.A05 = C18N.A0g();
            this.A01 = new C55160RbY("Could not open camera. Operation disconnected.");
            this.A04.A01();
        } else {
            QFW qfw = this.A03;
            if (qfw != null) {
                R8G.A07(qfw.A00, "Camera has been disconnected.", 2);
            }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public void onError(CameraDevice cameraDevice, int i) {
        String str;
        int i2;
        AbstractC14610dt abstractC14610dt = AbstractC14610dt.$redex_init_class;
        if (AbstractC09080Ik.A03()) {
            AbstractC09080Ik.A01(cameraDevice);
        }
        if (this.A00 == null) {
            this.A05 = C18N.A0g();
            this.A01 = new C55160RbY(AbstractC10760Rg.A0V("Could not open camera. Operation error: ", i));
            this.A04.A01();
            return;
        }
        QFW qfw = this.A03;
        if (qfw != null) {
            R8G r8g = qfw.A00;
            if (i == 1) {
                str = "Camera in use by higher priority component.";
            } else if (i == 2) {
                str = "There are too many open camera devices.";
            } else if (i == 3) {
                str = "Camera disabled, device policy error.";
            } else {
                if (i == 4 || i == 5) {
                    i2 = 100;
                    str = "Camera device has encountered a fatal error.";
                    R8G.A07(r8g, str, i2);
                }
                str = "Unknown camera error.";
            }
            i2 = 1;
            R8G.A07(r8g, str, i2);
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public void onOpened(CameraDevice cameraDevice) {
        AbstractC14610dt abstractC14610dt = AbstractC14610dt.$redex_init_class;
        if (AbstractC09080Ik.A03()) {
            AbstractC09080Ik.A02(cameraDevice);
        }
        this.A05 = AnonymousClass001.A0K();
        this.A00 = cameraDevice;
        this.A04.A01();
    }
}

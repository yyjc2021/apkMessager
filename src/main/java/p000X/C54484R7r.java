package p000X;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.ExtensionSessionConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.R7r, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54484R7r implements InterfaceC55937Rso {
    public final CameraExtensionSession A00;
    public final Executor A01;

    public C54484R7r(CameraExtensionSession cameraExtensionSession, Executor executor) {
        this.A00 = cameraExtensionSession;
        this.A01 = executor;
    }

    public static void A01(CameraDevice cameraDevice, R8P r8p, List list, Executor executor, int i) throws CameraAccessException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayListA0t.add(new OutputConfiguration(((C53466QIq) list.get(i2)).A02));
        }
        cameraDevice.createExtensionSession(new ExtensionSessionConfiguration(i, arrayListA0t, executor, new C51341Or5(r8p, executor)));
    }

    @Override // p000X.InterfaceC55937Rso
    public void A3b() {
    }

    @Override // p000X.InterfaceC55937Rso
    public void AEL(CaptureRequest captureRequest, InterfaceC55912RsE interfaceC55912RsE) throws CameraAccessException {
        this.A00.capture(captureRequest, this.A01, new C51340Or4(interfaceC55912RsE, this));
    }

    @Override // p000X.InterfaceC55937Rso
    public boolean BXK() {
        return true;
    }

    @Override // p000X.InterfaceC55937Rso
    public void D46(CaptureRequest captureRequest, InterfaceC55912RsE interfaceC55912RsE) throws CameraAccessException {
        this.A00.setRepeatingRequest(captureRequest, this.A01, new C51340Or4(interfaceC55912RsE, this));
    }

    @Override // p000X.InterfaceC55937Rso
    public void close() throws CameraAccessException {
        try {
            this.A00.close();
        } catch (CameraAccessException unused) {
            AbstractC54007Qlg.A02("Camera2ExtensionSession", "CameraAccessException on close()!");
        }
    }
}

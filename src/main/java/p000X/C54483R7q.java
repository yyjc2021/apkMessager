package p000X;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReadWriteLock;

/* renamed from: X.R7q, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54483R7q implements InterfaceC55937Rso {
    public CameraCaptureSession A00;

    public static void A00(CameraDevice cameraDevice, R8P r8p, List list, Executor executor) throws CameraAccessException {
        C51338Or2 c51338Or2 = new C51338Or2(r8p);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C53466QIq c53466QIq = (C53466QIq) list.get(i);
            OutputConfiguration outputConfiguration = new OutputConfiguration(c53466QIq.A02);
            outputConfiguration.setStreamUseCase(c53466QIq.A01);
            outputConfiguration.setDynamicRangeProfile(c53466QIq.A00 != 1 ? 1L : 2L);
            arrayListA0t.add(outputConfiguration);
        }
        List listEmptyList = Collections.emptyList();
        int size2 = listEmptyList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            arrayListA0t.add(new OutputConfiguration((Surface) listEmptyList.get(i2)));
        }
        cameraDevice.createCaptureSession(new SessionConfiguration(0, arrayListA0t, executor, c51338Or2));
    }

    public static void A01(CameraDevice cameraDevice, R8P r8p, List list, Executor executor, boolean z) throws CameraAccessException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayListA0t.add(((C53466QIq) list.get(i)).A02);
        }
        if (Build.VERSION.SDK_INT < 33 || !z) {
            cameraDevice.createCaptureSession(arrayListA0t, new C51338Or2(r8p), null);
        } else {
            A00(cameraDevice, r8p, list, executor);
        }
    }

    @Override // p000X.InterfaceC55937Rso
    public void A3b() throws CameraAccessException {
        this.A00.abortCaptures();
    }

    @Override // p000X.InterfaceC55937Rso
    public void AEL(CaptureRequest captureRequest, InterfaceC55912RsE interfaceC55912RsE) throws CameraAccessException {
        this.A00.capture(captureRequest, interfaceC55912RsE != null ? new C51337Or1(interfaceC55912RsE, this) : null, null);
    }

    @Override // p000X.InterfaceC55937Rso
    public boolean BXK() {
        return false;
    }

    @Override // p000X.InterfaceC55937Rso
    public void D46(CaptureRequest captureRequest, InterfaceC55912RsE interfaceC55912RsE) throws CameraAccessException {
        CameraCaptureSession cameraCaptureSession = this.A00;
        C51337Or1 c51337Or1 = interfaceC55912RsE != null ? new C51337Or1(interfaceC55912RsE, this) : null;
        AbstractC16810j3 abstractC16810j3 = AbstractC16810j3.$redex_init_class;
        cameraCaptureSession.setRepeatingRequest(captureRequest, c51337Or1, null);
        if (AbstractC09080Ik.A03()) {
            CameraDevice device = cameraCaptureSession.getDevice();
            try {
                ReadWriteLock readWriteLock = AbstractC09080Ik.A02;
                readWriteLock.readLock().lock();
                List list = AbstractC09080Ik.A01;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((C0In) list.get(i)).A00(device);
                }
                AnonymousClass001.A1K(readWriteLock);
            } catch (Throwable th) {
                AnonymousClass001.A1K(AbstractC09080Ik.A02);
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC55937Rso
    public void close() {
        CameraCaptureSession cameraCaptureSession = this.A00;
        AbstractC16810j3 abstractC16810j3 = AbstractC16810j3.$redex_init_class;
        cameraCaptureSession.close();
        if (AbstractC09080Ik.A03()) {
            CameraDevice device = cameraCaptureSession.getDevice();
            try {
                ReadWriteLock readWriteLock = AbstractC09080Ik.A02;
                readWriteLock.readLock().lock();
                List list = AbstractC09080Ik.A01;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((C0In) list.get(i)).A01(device);
                }
                AnonymousClass001.A1K(readWriteLock);
            } catch (Throwable th) {
                AnonymousClass001.A1K(AbstractC09080Ik.A02);
                throw th;
            }
        }
    }
}

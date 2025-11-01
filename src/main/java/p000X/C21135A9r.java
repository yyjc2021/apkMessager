package p000X;

import com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate;
import java.util.Collections;

/* renamed from: X.A9r, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21135A9r implements CameraControlServiceDelegate {
    public InterfaceC22162Agq A00;

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public boolean canUpdateCaptureDevicePosition(EnumC56723STg enumC56723STg) {
        InterfaceC22162Agq interfaceC22162Agq;
        EnumC174368Cd enumC174368Cd;
        int iOrdinal = enumC56723STg.ordinal();
        if (iOrdinal == 0) {
            interfaceC22162Agq = this.A00;
            enumC174368Cd = EnumC174368Cd.FRONT;
        } else {
            if (iOrdinal != 1) {
                return false;
            }
            interfaceC22162Agq = this.A00;
            enumC174368Cd = EnumC174368Cd.BACK;
        }
        return interfaceC22162Agq.ADo(enumC174368Cd);
    }

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public long getExposureTime() {
        C208939wQ c208939wQAhs;
        InterfaceC22263Aij interfaceC22263AijAdY = this.A00.AdY();
        if (interfaceC22263AijAdY == null || !interfaceC22263AijAdY.isOpen() || (c208939wQAhs = interfaceC22263AijAdY.Ahs()) == null) {
            return 0L;
        }
        return c208939wQAhs.A01;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public int getIso() {
        C208939wQ c208939wQAhs;
        InterfaceC22263Aij interfaceC22263AijAdY = this.A00.AdY();
        if (interfaceC22263AijAdY == null || !interfaceC22263AijAdY.isOpen() || (c208939wQAhs = interfaceC22263AijAdY.Ahs()) == null) {
            return 0;
        }
        return c208939wQAhs.A00;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public long getMaxExposureTime() {
        InterfaceC22263Aij interfaceC22263AijAdY = this.A00.AdY();
        if (interfaceC22263AijAdY != null && interfaceC22263AijAdY.isOpen()) {
            interfaceC22263AijAdY.AdV();
        }
        return 0L;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public int getMaxIso() {
        Integer numAyC;
        InterfaceC22263Aij interfaceC22263AijAdY = this.A00.AdY();
        if (interfaceC22263AijAdY == null || !interfaceC22263AijAdY.isOpen() || (numAyC = interfaceC22263AijAdY.AdV().AyC()) == null) {
            return 0;
        }
        return numAyC.intValue();
    }

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public long getMinExposureTime() {
        InterfaceC22263Aij interfaceC22263AijAdY = this.A00.AdY();
        if (interfaceC22263AijAdY != null && interfaceC22263AijAdY.isOpen()) {
            interfaceC22263AijAdY.AdV();
        }
        return 0L;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public int getMinIso() {
        Integer numB0Z;
        InterfaceC22263Aij interfaceC22263AijAdY = this.A00.AdY();
        if (interfaceC22263AijAdY == null || !interfaceC22263AijAdY.isOpen() || (numB0Z = interfaceC22263AijAdY.AdV().B0Z()) == null) {
            return 0;
        }
        return numB0Z.intValue();
    }

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public boolean isFocusModeSupported(EnumC56729STm enumC56729STm) {
        InterfaceC22263Aij interfaceC22263AijAdY = this.A00.AdY();
        if (interfaceC22263AijAdY == null || !interfaceC22263AijAdY.isOpen()) {
            return false;
        }
        InterfaceC22253AiZ interfaceC22253AiZAdV = interfaceC22263AijAdY.AdV();
        int iOrdinal = enumC56729STm.ordinal();
        if (iOrdinal != 1) {
            return interfaceC22253AiZAdV.ApD().contains(iOrdinal != 2 ? PeZ.A02 : PeZ.A04);
        }
        return interfaceC22253AiZAdV.BYr();
    }

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public boolean isLockExposureAndFocusSupported() {
        InterfaceC22263Aij interfaceC22263AijAdY = this.A00.AdY();
        if (interfaceC22263AijAdY == null || !interfaceC22263AijAdY.isOpen()) {
            return false;
        }
        return interfaceC22263AijAdY.AdV().isLockExposureAndFocusSupported();
    }

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public void lockExposureAndFocus(long j, int i) {
        InterfaceC22263Aij interfaceC22263AijAdY = this.A00.AdY();
        if (interfaceC22263AijAdY == null || !interfaceC22263AijAdY.isOpen()) {
            return;
        }
        C208939wQ c208939wQAhs = interfaceC22263AijAdY.Ahs();
        if (c208939wQAhs != null) {
            c208939wQAhs.A02 = c208939wQAhs.A02;
            c208939wQAhs.A01 = j;
            c208939wQAhs.A00 = i;
        }
        interfaceC22263AijAdY.Bel(new A9E(this, 1), c208939wQAhs);
    }

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public void unlockExposureAndFocus() {
        InterfaceC22263Aij interfaceC22263AijAdY = this.A00.AdY();
        if (interfaceC22263AijAdY == null || !interfaceC22263AijAdY.isOpen()) {
            return;
        }
        interfaceC22263AijAdY.DGd(new A9E(this, 2));
    }

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public void updateCaptureDevicePosition(EnumC56723STg enumC56723STg) {
        InterfaceC22162Agq interfaceC22162Agq;
        EnumC174368Cd enumC174368Cd;
        int iOrdinal = enumC56723STg.ordinal();
        if (iOrdinal == 0) {
            interfaceC22162Agq = this.A00;
            enumC174368Cd = EnumC174368Cd.FRONT;
        } else {
            if (iOrdinal != 1) {
                return;
            }
            interfaceC22162Agq = this.A00;
            enumC174368Cd = EnumC174368Cd.BACK;
        }
        interfaceC22162Agq.DHi(enumC174368Cd);
    }

    @Override // com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegate
    public void updateFocusMode(EnumC56729STm enumC56729STm) {
        InterfaceC22263Aij interfaceC22263AijAdY = this.A00.AdY();
        if (interfaceC22263AijAdY == null || !interfaceC22263AijAdY.isOpen()) {
            return;
        }
        boolean zBVr = interfaceC22263AijAdY.BVr();
        EnumC56729STm enumC56729STm2 = EnumC56729STm.Locked;
        if (zBVr) {
            if (enumC56729STm != enumC56729STm2) {
                interfaceC22263AijAdY.DGe(new A9G(interfaceC22263AijAdY, this, enumC56729STm));
            }
        } else if (enumC56729STm == enumC56729STm2) {
            interfaceC22263AijAdY.Bem(new A9E(this, 0));
        } else {
            interfaceC22263AijAdY.BkQ(new C53568QOk(null, null, null, enumC56729STm == EnumC56729STm.AutoFocus ? PeZ.A02 : PeZ.A04, null, null, null, null, null, null, null, Collections.emptyMap(), 0.0f, false, false));
        }
    }
}

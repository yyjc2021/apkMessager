package p000X;

import android.hardware.Camera;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class R22 implements InterfaceC22253AiZ {
    public Camera.CameraInfo A00;
    public C54057QnH A01;
    public List A02;
    public List A03;
    public List A04;
    public List A05;
    public List A06;

    public static ArrayList A00(List list) {
        if (list == null || list.isEmpty()) {
            return AnonymousClass001.A0t();
        }
        ArrayList arrayListA0r = C18O.A0r(list);
        for (int i = 0; i < list.size(); i++) {
            Camera.Size size = (Camera.Size) list.get(i);
            arrayListA0r.add(new C174378Ce(size.width, size.height));
        }
        return arrayListA0r;
    }

    @Override // p000X.InterfaceC22253AiZ
    public List Ap1() {
        List<String> supportedFlashModes;
        ArrayList arrayListA0r;
        List list = this.A02;
        if (list != null) {
            return list;
        }
        C54057QnH c54057QnH = this.A01;
        synchronized (c54057QnH) {
            supportedFlashModes = c54057QnH.A00.getSupportedFlashModes();
        }
        if (supportedFlashModes == null) {
            arrayListA0r = AnonymousClass001.A0t();
        } else {
            arrayListA0r = C18O.A0r(supportedFlashModes);
            for (int i = 0; i < supportedFlashModes.size(); i++) {
                Object obj = QDJ.A00.get(supportedFlashModes.get(i));
                if (obj != null) {
                    arrayListA0r.add(obj);
                }
            }
        }
        this.A02 = arrayListA0r;
        return arrayListA0r;
    }

    @Override // p000X.InterfaceC22253AiZ
    public List ApD() {
        List<String> supportedFocusModes;
        ArrayList arrayListA0r;
        List list = this.A03;
        if (list != null) {
            return list;
        }
        C54057QnH c54057QnH = this.A01;
        synchronized (c54057QnH) {
            supportedFocusModes = c54057QnH.A00.getSupportedFocusModes();
        }
        if (supportedFocusModes == null) {
            arrayListA0r = AnonymousClass001.A0t();
        } else {
            arrayListA0r = C18O.A0r(supportedFocusModes);
            for (int i = 0; i < supportedFocusModes.size(); i++) {
                Object obj = QDJ.A02.get(supportedFocusModes.get(i));
                if (obj != null) {
                    arrayListA0r.add(obj);
                }
            }
        }
        this.A03 = arrayListA0r;
        return arrayListA0r;
    }

    @Override // p000X.InterfaceC22253AiZ
    public int Ay9() {
        int maxZoom;
        C54057QnH c54057QnH = this.A01;
        synchronized (c54057QnH) {
            maxZoom = c54057QnH.A00.getMaxZoom();
        }
        return maxZoom;
    }

    @Override // p000X.InterfaceC22253AiZ
    public Integer AyC() {
        ArrayList arrayListA06 = this.A01.A06();
        if (arrayListA06 == null || arrayListA06.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC50864Ofz.A0w(arrayListA06);
    }

    @Override // p000X.InterfaceC22253AiZ
    public Integer B0Z() {
        ArrayList arrayListA06 = this.A01.A06();
        if (arrayListA06 == null || arrayListA06.isEmpty()) {
            return null;
        }
        return (Integer) arrayListA06.get(0);
    }

    @Override // p000X.InterfaceC22253AiZ
    public List B5a() {
        List<Camera.Size> supportedPictureSizes;
        List list = this.A04;
        if (list != null) {
            return list;
        }
        C54057QnH c54057QnH = this.A01;
        synchronized (c54057QnH) {
            supportedPictureSizes = c54057QnH.A00.getSupportedPictureSizes();
        }
        ArrayList arrayListA00 = A00(supportedPictureSizes);
        this.A04 = arrayListA00;
        return arrayListA00;
    }

    @Override // p000X.InterfaceC22253AiZ
    public List B6z() {
        return Collections.emptyList();
    }

    @Override // p000X.InterfaceC22253AiZ
    public List B78() {
        List<Camera.Size> supportedPreviewSizes;
        List list = this.A05;
        if (list != null) {
            return list;
        }
        C54057QnH c54057QnH = this.A01;
        synchronized (c54057QnH) {
            supportedPreviewSizes = c54057QnH.A00.getSupportedPreviewSizes();
        }
        ArrayList arrayListA00 = A00(supportedPreviewSizes);
        this.A05 = arrayListA00;
        return arrayListA00;
    }

    @Override // p000X.InterfaceC22253AiZ
    public int BD3() {
        return this.A00.orientation;
    }

    @Override // p000X.InterfaceC22253AiZ
    public List BNY() {
        List<Camera.Size> supportedVideoSizes;
        List list = this.A06;
        if (list != null) {
            return list;
        }
        C54057QnH c54057QnH = this.A01;
        synchronized (c54057QnH) {
            supportedVideoSizes = c54057QnH.A00.getSupportedVideoSizes();
        }
        ArrayList arrayListA00 = A00(supportedVideoSizes);
        this.A06 = arrayListA00;
        return arrayListA00;
    }

    @Override // p000X.InterfaceC22253AiZ
    public boolean BXJ() {
        return this.A01.A0F();
    }

    @Override // p000X.InterfaceC22253AiZ
    public boolean BYr() {
        return this.A01.A0E();
    }

    @Override // p000X.InterfaceC22253AiZ
    public boolean BbN() {
        C54057QnH c54057QnH = this.A01;
        if (c54057QnH.A0H()) {
            return true;
        }
        return c54057QnH.A0G() && c54057QnH.A0E();
    }

    @Override // p000X.InterfaceC22253AiZ
    public boolean Bcm() {
        boolean zIsZoomSupported;
        C54057QnH c54057QnH = this.A01;
        synchronized (c54057QnH) {
            zIsZoomSupported = c54057QnH.A00.isZoomSupported();
        }
        return zIsZoomSupported;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0018  */
    @Override // p000X.InterfaceC22253AiZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isLockExposureAndFocusSupported() {
        boolean z;
        C54057QnH c54057QnH = this.A01;
        synchronized (c54057QnH) {
            if (c54057QnH.A0E()) {
                Camera.Parameters parameters = c54057QnH.A00;
                if (parameters.isAutoExposureLockSupported()) {
                    z = parameters.isAutoWhiteBalanceLockSupported();
                }
            }
        }
        return z;
    }
}

package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2iy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58132iy implements InterfaceC76613fd {
    @Override // p000X.InterfaceC76613fd
    public void BzA(byte[] bArr) {
        C0E5.A03.A00(true);
        C0EU.A02.A00(bArr.length, false);
    }

    @Override // p000X.InterfaceC76613fd
    public void CG5(Integer num) {
        String str;
        C24750yX.A0G(num, 0);
        C06W c06wA00 = C06V.A00();
        switch (num.intValue()) {
            case 0:
                str = "START_SERVICE";
                break;
            case 1:
                str = "CONNECTION_LOST";
                break;
            case 2:
                str = "CONNECTIVITY_CHANGED";
                break;
            case 3:
                str = "FORCE_KICK";
                break;
            case 4:
                str = "EXIT_DOZE_MODE";
                break;
            default:
                str = "CONFIG_CHANGED";
                break;
        }
        List list = c06wA00.A01;
        synchronized (list) {
            c06wA00.A00 = false;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC09490Kz) it.next()).CGA(str);
            }
        }
    }

    @Override // p000X.InterfaceC76613fd
    public void CG6(String str) {
        C06W c06wA00 = C06V.A00();
        List<InterfaceC09490Kz> list = c06wA00.A01;
        synchronized (list) {
            for (InterfaceC09490Kz interfaceC09490Kz : list) {
                if (c06wA00.A00) {
                    interfaceC09490Kz.CGC(str);
                } else {
                    interfaceC09490Kz.CG9(XplatRemoteAsset.UNKNOWN);
                }
            }
            c06wA00.A00 = false;
        }
    }
}

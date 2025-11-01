package p000X;

import android.util.Pair;
import com.facebook.rsys.litecamera.LiteCameraProxy;

/* loaded from: classes10.dex */
public final class R4L implements InterfaceC55647RmA {
    public final /* synthetic */ LiteCameraProxy A00;

    public R4L(LiteCameraProxy liteCameraProxy) {
        this.A00 = liteCameraProxy;
    }

    @Override // p000X.InterfaceC55647RmA
    public void BsW(int i, int i2) {
        LiteCameraProxy liteCameraProxy = this.A00;
        if (liteCameraProxy.A0B) {
            Integer numValueOf = Integer.valueOf(i);
            Pair pairA09 = C18O.A09(Integer.valueOf((numValueOf.intValue() / 16) * 16), (Integer.valueOf(i2).intValue() / 16) * 16);
            i = AbstractC50864Ofz.A07(pairA09);
            i2 = AbstractC50864Ofz.A06(pairA09);
        }
        liteCameraProxy.A02 = i;
        liteCameraProxy.A01 = i2;
        QZ1 qz1 = liteCameraProxy.A09;
        if (qz1 != null) {
            qz1.A02(i, i2);
        }
    }
}

package p000X;

import android.hardware.Camera;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NRG implements Camera.PictureCallback {

    /* renamed from: $t */
    public final int f2809$t;
    public final Object A00;

    public NRG(Object obj, int i) {
        this.f2809$t = i;
        this.A00 = obj;
    }

    @Override // android.hardware.Camera.PictureCallback
    public void onPictureTaken(byte[] bArr, Camera camera) {
        if (this.f2809$t != 0) {
            CallableC21675AVw callableC21675AVw = (CallableC21675AVw) this.A00;
            C175088Ff c175088Ff = callableC21675AVw.A01;
            if (c175088Ff.A0J != null) {
                if (!callableC21675AVw.A02) {
                    synchronized (c175088Ff.A0F) {
                        C0R8.A01(c175088Ff.A0J);
                        c175088Ff.A0L = true;
                    }
                }
                c175088Ff.A0K = true;
            }
            C8L6.A01.post(new ARY(this, bArr));
            return;
        }
        NON non = (NON) this.A00;
        Integer num = C0RG.A0N;
        C48672NGb c48672NGb = non.A02;
        Camera.Size size = c48672NGb.A03;
        int i = size.width;
        int i2 = size.height;
        boolean zA04 = c48672NGb.A04();
        MTU mtu = new MTU();
        mtu.A03 = bArr;
        mtu.A01 = i;
        mtu.A00 = i2;
        mtu.A02 = zA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        NON.A04(non, num, mtu);
    }
}

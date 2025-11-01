package p000X;

import android.graphics.drawable.Animatable;

/* loaded from: classes5.dex */
public final class AE5 implements InterfaceC21996Adt {
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ C177818Xc A01;

    public AE5(C41681s6 c41681s6, C177818Xc c177818Xc) {
        this.A01 = c177818Xc;
        this.A00 = c41681s6;
    }

    @Override // p000X.InterfaceC21996Adt
    public void Buv(C181488gO c181488gO) {
        C41681s6 c41681s6;
        char c;
        Object[] objArr;
        boolean z;
        C177818Xc c177818Xc = this.A01;
        Animatable animatable = c177818Xc.A00;
        if (animatable == null || !animatable.isRunning()) {
            Animatable animatable2 = c177818Xc.A00;
            if (animatable2 != null) {
                animatable2.start();
            }
            c41681s6 = this.A00;
            c = 0;
            if (c41681s6.A02 == null) {
                return;
            }
            objArr = new Object[1];
            z = false;
        } else {
            Animatable animatable3 = c177818Xc.A00;
            if (animatable3 != null) {
                animatable3.stop();
            }
            c41681s6 = this.A00;
            if (c41681s6.A02 == null) {
                return;
            }
            objArr = new Object[1];
            c = 0;
            z = true;
        }
        objArr[c] = z;
        c41681s6.A0S(new C52122Sr(objArr, 3), "updateState:PhotoComponent.onUpdatePlayButton");
    }
}

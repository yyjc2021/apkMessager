package p000X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.Arrays;

/* renamed from: X.Oi0, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50980Oi0 implements InterfaceC55969RtS, InterfaceC55816RqC, InterfaceC56176RxG {
    public final InterfaceC55969RtS[] A00;
    public final InterfaceC55969RtS[] A01;

    public C50980Oi0(InterfaceC55969RtS... interfaceC55969RtSArr) {
        C24750yX.A0G(interfaceC55969RtSArr, 1);
        InterfaceC55969RtS[] interfaceC55969RtSArr2 = (InterfaceC55969RtS[]) Arrays.copyOf(interfaceC55969RtSArr, interfaceC55969RtSArr.length);
        C24750yX.A0G(interfaceC55969RtSArr2, 1);
        this.A00 = interfaceC55969RtSArr2;
        this.A01 = interfaceC55969RtSArr;
    }

    @Override // p000X.InterfaceC55969RtS
    public void C9H(SurfaceTexture surfaceTexture, Surface surface) {
        for (InterfaceC55969RtS interfaceC55969RtS : this.A00) {
            if (interfaceC55969RtS != null) {
                interfaceC55969RtS.C9H(surfaceTexture, surface);
            }
        }
    }

    @Override // p000X.InterfaceC55969RtS
    public void CYj(Surface surface) {
        for (InterfaceC55969RtS interfaceC55969RtS : this.A00) {
            if (interfaceC55969RtS != null) {
                interfaceC55969RtS.CYj(surface);
            }
        }
    }

    @Override // p000X.InterfaceC55969RtS
    public void CYm(SurfaceTexture surfaceTexture, Surface surface, int i, int i2) {
        for (InterfaceC55969RtS interfaceC55969RtS : this.A00) {
            if (interfaceC55969RtS != null) {
                interfaceC55969RtS.CYm(surfaceTexture, surface, i, i2);
            }
        }
    }

    @Override // p000X.InterfaceC55969RtS
    public void CYn(SurfaceTexture surfaceTexture, Surface surface) {
        for (InterfaceC55969RtS interfaceC55969RtS : this.A00) {
            if (interfaceC55969RtS != null) {
                interfaceC55969RtS.CYn(surfaceTexture, surface);
            }
        }
    }

    @Override // p000X.InterfaceC55969RtS
    public void CYo(SurfaceTexture surfaceTexture) {
        for (InterfaceC55969RtS interfaceC55969RtS : this.A00) {
            if (interfaceC55969RtS != null) {
                interfaceC55969RtS.CYo(surfaceTexture);
            }
        }
    }

    @Override // p000X.InterfaceC56178RxI
    public void CYp() {
        for (InterfaceC55969RtS interfaceC55969RtS : this.A01) {
            if (interfaceC55969RtS instanceof InterfaceC56176RxG) {
                ((InterfaceC56178RxI) interfaceC55969RtS).CYp();
            }
        }
    }

    @Override // p000X.InterfaceC56178RxI
    public void CYq(IllegalArgumentException illegalArgumentException) {
        for (InterfaceC55969RtS interfaceC55969RtS : this.A01) {
            if (interfaceC55969RtS instanceof InterfaceC56176RxG) {
                ((InterfaceC56178RxI) interfaceC55969RtS).CYq(illegalArgumentException);
            }
        }
    }

    @Override // p000X.InterfaceC56178RxI
    public void CYr(Surface surface) {
        for (InterfaceC55969RtS interfaceC55969RtS : this.A01) {
            if (interfaceC55969RtS instanceof InterfaceC56176RxG) {
                ((InterfaceC56178RxI) interfaceC55969RtS).CYr(surface);
            }
        }
    }

    @Override // p000X.InterfaceC55816RqC
    public void Ce9() {
        for (InterfaceC55969RtS interfaceC55969RtS : this.A01) {
            if (interfaceC55969RtS instanceof InterfaceC56176RxG) {
                ((InterfaceC55816RqC) interfaceC55969RtS).Ce9();
            }
        }
    }

    @Override // p000X.InterfaceC55816RqC
    public void CeG() {
        for (InterfaceC55969RtS interfaceC55969RtS : this.A01) {
            if (interfaceC55969RtS instanceof InterfaceC56176RxG) {
                ((InterfaceC55816RqC) interfaceC55969RtS).CeG();
            }
        }
    }

    @Override // p000X.InterfaceC55969RtS
    public void Cee(Surface surface) {
        for (InterfaceC55969RtS interfaceC55969RtS : this.A00) {
            if (interfaceC55969RtS != null) {
                interfaceC55969RtS.Cee(surface);
            }
        }
    }

    @Override // p000X.InterfaceC55969RtS
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        for (InterfaceC55969RtS interfaceC55969RtS : this.A00) {
            if (interfaceC55969RtS != null) {
                interfaceC55969RtS.onSurfaceTextureUpdated(surfaceTexture);
            }
        }
    }
}

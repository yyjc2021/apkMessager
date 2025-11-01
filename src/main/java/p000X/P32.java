package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.textureloader.SimpleTextureLoader;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P32 extends R6M implements InterfaceC55803Rpx {
    public int A00;
    public int A01;
    public InterfaceC55982Rti A02;
    public final C54360R2h A03;
    public final C53437QHg A04;
    public final R6R A05;
    public final List A06;
    public final boolean A07;
    public final C54358R2f A08;
    public final C54359R2g A09;

    public P32(QHD qhd, SimpleTextureLoader simpleTextureLoader, InterfaceC55858RrB interfaceC55858RrB, boolean z) {
        super.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = -1;
        this.A00 = -1;
        this.A07 = z;
        this.A04 = new C53437QHg();
        C54360R2h c54360R2h = new C54360R2h();
        this.A03 = c54360R2h;
        C54359R2g c54359R2g = new C54359R2g();
        this.A09 = c54359R2g;
        C54358R2f c54358R2f = new C54358R2f();
        this.A08 = c54358R2f;
        this.A06 = Arrays.asList(c54360R2h, c54359R2g, c54358R2f);
        R6R r6r = new R6R();
        r6r.A00 = qhd;
        r6r.A01 = simpleTextureLoader;
        r6r.A02 = interfaceC55858RrB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = r6r;
    }

    @Override // p000X.InterfaceC55803Rpx
    public boolean BYi() {
        return false;
    }

    @Override // p000X.InterfaceC55803Rpx
    public boolean Cl8(int i) {
        return false;
    }
}

package p000X;

import com.facebook.ffmpeg.FFMpegBufferInfo;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RBP implements InterfaceC55918RsM {
    public final C117345fP A00;
    public final boolean A01;

    public RBP(C117345fP c117345fP) {
        C24750yX.A0G(c117345fP, 1);
        this.A00 = c117345fP;
        this.A01 = false;
    }

    @Override // p000X.InterfaceC55918RsM
    public boolean ADj() {
        return true;
    }

    @Override // p000X.InterfaceC55918RsM
    public boolean ADk() {
        return true;
    }

    @Override // p000X.InterfaceC55918RsM
    public InterfaceC55996Rty AL9(C52670PrO c52670PrO) {
        C117345fP c117345fP = this.A00;
        int i = c52670PrO.A01;
        int i2 = c52670PrO.A00;
        boolean z = c52670PrO.A05;
        String str = c52670PrO.A03;
        boolean z2 = this.A01;
        Map map = c52670PrO.A04;
        C24750yX.A0G(c117345fP, 1);
        RBJ rbj = new RBJ();
        rbj.A03 = c117345fP;
        rbj.A02 = new FFMpegBufferInfo();
        rbj.A01 = i;
        rbj.A00 = i2;
        rbj.A07 = z;
        rbj.A04 = str;
        rbj.A08 = z2;
        rbj.A06 = map;
        rbj.A05 = "FFMpeg";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rbj;
    }

    @Override // p000X.InterfaceC55918RsM
    public boolean D7I() {
        return true;
    }

    public RBP(C117345fP c117345fP, boolean z) {
        C24750yX.A0G(c117345fP, 1);
        this.A00 = c117345fP;
        this.A01 = z;
    }
}

package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;

/* renamed from: X.Kbe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43252Kbe implements InterfaceC17500kW {

    /* renamed from: $t */
    public final int f2481$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public C43252Kbe(ImageAspectRatio imageAspectRatio, String str, String str2, InterfaceC17500kW interfaceC17500kW, int i) {
        this.f2481$t = i;
        this.A01 = interfaceC17500kW;
        this.A02 = str;
        this.A00 = imageAspectRatio;
        this.A03 = str2;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f2481$t;
        InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) this.A01;
        String str = this.A02;
        Object obj = this.A00;
        String str2 = this.A03;
        switch (i2) {
            case 0:
                i = 1;
                break;
            case 1:
                i = 2;
                break;
            case 2:
                i = 3;
                break;
            default:
                i = 4;
                break;
        }
        Object objCollect = interfaceC17500kW.collect(new C43256Kbj(interfaceC17470kT, obj, str, str2, i), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}

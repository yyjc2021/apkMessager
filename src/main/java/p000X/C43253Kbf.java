package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;

/* renamed from: X.Kbf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43253Kbf implements InterfaceC17500kW {

    /* renamed from: $t */
    public final int f2482$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public C43253Kbf(ImageAspectRatio imageAspectRatio, String str, String str2, String str3, InterfaceC17500kW interfaceC17500kW, int i) {
        this.f2482$t = i;
        this.A01 = interfaceC17500kW;
        this.A03 = str;
        this.A00 = imageAspectRatio;
        this.A02 = str2;
        this.A04 = str3;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.f2482$t;
        Object objCollect = ((InterfaceC17500kW) this.A01).collect(new C43257Kbk((ImageAspectRatio) this.A00, this.A03, this.A02, this.A04, interfaceC17470kT, i != 0 ? 1 : 0), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}

package p000X;

import com.facebook.fbavatar.artifacto.datasource.AvatarFeatureConfigMsys$observeFeatureConfig$$inlined$map$1$2;

/* renamed from: X.DjW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28956DjW implements InterfaceC17500kW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C26136CTj A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ InterfaceC17500kW A04;

    public C28956DjW(C26136CTj c26136CTj, String str, String str2, InterfaceC17500kW interfaceC17500kW, int i) {
        this.A04 = interfaceC17500kW;
        this.A01 = c26136CTj;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        Object objCollect = this.A04.collect(new AvatarFeatureConfigMsys$observeFeatureConfig$$inlined$map$1$2(this.A01, this.A03, this.A02, interfaceC17470kT, this.A00), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}

package p000X;

import com.meta.metaai.imagine.creation.impl.data.C0505x9e95c59e;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;

/* renamed from: X.Kbb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43249Kbb implements InterfaceC17500kW {
    public final /* synthetic */ ImagineGenerationImageRepository A00;
    public final /* synthetic */ InterfaceC17500kW A01;
    public final /* synthetic */ boolean A02;

    public C43249Kbb(ImagineGenerationImageRepository imagineGenerationImageRepository, InterfaceC17500kW interfaceC17500kW, boolean z) {
        this.A01 = interfaceC17500kW;
        this.A00 = imagineGenerationImageRepository;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        Object objCollect = this.A01.collect(new C0505x9e95c59e(this.A00, interfaceC17470kT, this.A02), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }
}

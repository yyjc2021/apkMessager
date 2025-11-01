package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LEP implements InterfaceC50507OVy {
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ InterfaceC44543KyP A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ Map A03;

    @NeverInline
    public LEP(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, Map map) {
        this.A00 = c36624HaZ;
        this.A03 = map;
        this.A02 = interfaceC44543KyP;
        this.A01 = interfaceC44543KyP2;
    }

    @Override // p000X.InterfaceC50507OVy
    public void CY7(JT1 jt1) {
        C36624HaZ c36624HaZ = this.A00;
        Map map = this.A03;
        InterfaceC44543KyP interfaceC44543KyP = this.A02;
        C36871Heg c36871Heg = interfaceC44543KyP == null ? null : new C36871Heg(c36624HaZ, interfaceC44543KyP);
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            AbstractC36971HgL.A02("BloksAsyncAction", "Async action executed with a null Context");
            return;
        }
        Object objA00 = AbstractC36680HbT.A00(AbstractC36766Hcw.A00(jt1, c118825ig, map), AbstractC44812L6r.A0x(c118825ig), jt1.A02.AIa(c36624HaZ.A02, null));
        if (c36871Heg != null) {
            C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(objA00);
            c36443HSzA0k.A03(c118825ig);
            c36871Heg.A00(null, c36443HSzA0k.A01());
        }
    }

    @Override // p000X.InterfaceC50507OVy
    public void onFailure(Throwable th) {
        C36624HaZ c36624HaZ = this.A00;
        AbstractC36971HgL.A00(c36624HaZ.A03, "MSGBloksAsyncActionWithDataManifestV2Implementation", "Failed to fetch action payload", th);
        AbstractC44810L6p.A1G(c36624HaZ, this.A01);
    }
}

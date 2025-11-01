package p000X;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class KEg implements InterfaceC44589Kz9 {
    public int A00;
    public C118825ig A01;
    public Integer A02;
    public List A03;

    @Override // p000X.InterfaceC44589Kz9
    public L02 A8p(L02 l02) {
        if (this.A02.intValue() != 0) {
            throw AnonymousClass001.A0q("Not an operation of type APPEND_CHILD.");
        }
        C118825ig c118825ig = this.A01;
        AbstractC36939Hfp.A00(c118825ig);
        List listA01 = AbstractC41936Js2.A01(c118825ig, this.A03);
        List listAeZ = l02.AeZ(32);
        ArrayList arrayListA0u = AnonymousClass001.A0u(listAeZ.size() + listA01.size());
        arrayListA0u.addAll(listAeZ);
        arrayListA0u.addAll(listA01);
        return AbstractC41105JcE.A00(l02, arrayListA0u, 32);
    }

    @Override // p000X.InterfaceC44589Kz9
    public int BHt() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44589Kz9
    public String BHv() {
        throw AnonymousClass001.A0q("TargetClientIdOperation operation only targets by client id, not server id.");
    }

    @Override // p000X.InterfaceC44589Kz9
    public Integer BI0() {
        return C0RG.A01;
    }

    @Override // p000X.InterfaceC44589Kz9
    public void CxI(L02 l02) {
    }

    @Override // p000X.InterfaceC44589Kz9
    public void D2X(int i) {
    }
}

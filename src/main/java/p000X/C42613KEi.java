package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.KEi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42613KEi implements InterfaceC44589Kz9 {
    public final C118825ig A00;
    public final Integer A01;
    public final String A02;
    public final List A03;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C42613KEi(C118825ig c118825ig, Integer num, String str, List list) {
        boolean z;
        if (num != C0RG.A00) {
            z = num == C0RG.A01;
        }
        C42033JuD.A08(z);
        this.A01 = num;
        this.A02 = str;
        this.A00 = c118825ig;
        this.A03 = list;
    }

    @Override // p000X.InterfaceC44589Kz9
    public L02 A8p(L02 l02) {
        List listA01;
        int i;
        List listAeZ;
        int size;
        int size2;
        int iIntValue = this.A01.intValue();
        C118825ig c118825ig = this.A00;
        AbstractC36939Hfp.A00(c118825ig);
        List list = this.A03;
        if (iIntValue != 0) {
            listAeZ = AbstractC41936Js2.A01(c118825ig, list);
            i = 32;
            listA01 = l02.AeZ(32);
            size = listA01.size();
            size2 = listAeZ.size();
        } else {
            listA01 = AbstractC41936Js2.A01(c118825ig, list);
            i = 32;
            listAeZ = l02.AeZ(32);
            size = listAeZ.size();
            size2 = listA01.size();
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(size + size2);
        arrayListA0u.addAll(listAeZ);
        arrayListA0u.addAll(listA01);
        return AbstractC41105JcE.A00(l02, arrayListA0u, i);
    }

    @Override // p000X.InterfaceC44589Kz9
    public int BHt() {
        throw AnonymousClass001.A0q("TargetServerIdOperation operation only targets by server id, not client id.");
    }

    @Override // p000X.InterfaceC44589Kz9
    public String BHv() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44589Kz9
    public Integer BI0() {
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC44589Kz9
    public void CxI(L02 l02) {
    }

    @Override // p000X.InterfaceC44589Kz9
    public void D2X(int i) {
    }
}

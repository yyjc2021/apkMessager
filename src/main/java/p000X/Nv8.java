package p000X;

import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class Nv8 implements OUE {
    public final /* synthetic */ C104674vK A00;
    public final /* synthetic */ MHC A01;
    public final /* synthetic */ OUE A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ List A04;

    public Nv8(C104674vK c104674vK, MHC mhc, OUE oue, List list, List list2) {
        this.A02 = oue;
        this.A00 = c104674vK;
        this.A03 = list;
        this.A04 = list2;
        this.A01 = mhc;
    }

    @Override // p000X.OUE
    public final void CQ2(InterfaceC50513OWf interfaceC50513OWf, MI9 mi9, Map map) {
        List list;
        this.A02.CQ2(interfaceC50513OWf, mi9, map);
        if (interfaceC50513OWf.BAn() == MGn.A0A) {
            C104674vK c104674vK = this.A00;
            boolean zA04 = c104674vK.A00.A04();
            boolean zA1X = C18N.A1X(C104494uz.A00(), 36314262023184592L);
            if (zA04) {
                String str = (String) AbstractC12100Xa.A0V(this.A03);
                if (str == null && ((list = this.A04) == null || (str = (String) AbstractC12100Xa.A0V(list)) == null)) {
                    str = "";
                }
                if (!zA1X) {
                    c104674vK.Ci3(EnumC46557MFk.A03, null, str);
                    return;
                }
                if (this.A01 == MHC.A03) {
                    EnumC46557MFk enumC46557MFk = EnumC46557MFk.A03;
                    c104674vK.Ci3(enumC46557MFk, new BRR(null, null, enumC46557MFk, str, null, null, null, false), str);
                    return;
                }
                C104664vI c104664vI = c104674vK.A01;
                EnumC46557MFk enumC46557MFk2 = EnumC46557MFk.A03;
                Object objA0N = AbstractC12100Xa.A0N(map.values());
                C24750yX.A0G(objA0N, 2);
                c104664vI.A00.A03(str, new C29050DmC(c104664vI, objA0N, enumC46557MFk2, str, null, 14), c104664vI.A04);
            }
        }
    }
}

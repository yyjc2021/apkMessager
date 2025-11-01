package p000X;

import java.util.List;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.89M, reason: invalid class name */
/* loaded from: classes5.dex */
public class C89M extends AbstractC1521779z implements InterfaceC22262Aii {
    public int A00;
    public long A01;
    public InterfaceC22232AiA A02;

    public C89M(InterfaceC22232AiA interfaceC22232AiA) {
        super(false);
        this.A02 = interfaceC22232AiA;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.HVH
    public Class A05() {
        return C6IN.class;
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        EnumC189138ve enumC189138ve;
        C6IN c6in = (C6IN) interfaceC21871Abq;
        C24750yX.A0G(c6in, 0);
        C6IX c6ix = c6in.A01;
        String str = c6in.A02;
        C24750yX.A0G(c6ix, 0);
        switch (c6ix.ordinal()) {
            case 0:
                enumC189138ve = EnumC189138ve.A0B;
                break;
            case 1:
                enumC189138ve = EnumC189138ve.A0C;
                break;
            case 2:
                enumC189138ve = EnumC189138ve.A09;
                break;
            case 3:
                enumC189138ve = EnumC189138ve.A03;
                break;
            case 4:
                enumC189138ve = EnumC189138ve.A08;
                break;
            case 5:
                enumC189138ve = EnumC189138ve.A0A;
                break;
            case 6:
                enumC189138ve = EnumC189138ve.A02;
                break;
            case 7:
                enumC189138ve = EnumC189138ve.A06;
                break;
            case 8:
                enumC189138ve = EnumC189138ve.A05;
                break;
            case 9:
                enumC189138ve = EnumC189138ve.A07;
                break;
            case 10:
                enumC189138ve = EnumC189138ve.A04;
                break;
            default:
                throw C18N.A16();
        }
        CL3(c6in.A00, enumC189138ve, str);
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void Bn7() {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void Bo8(boolean z) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void BoY() {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void Bou(String str) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void BqC(String str) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void BqK(C6PD c6pd, C6PD c6pd2) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void BqN(boolean z) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void Bz2(List list) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void Bz8(List list) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void C3W(EnumC52206Pfv enumC52206Pfv, EnumC51000OiK enumC51000OiK, String str, String str2) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void C67() {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void C68() {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void C6A() {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void C8b(AAR aar) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void C9h(byte[] bArr, long j, long j2) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void C9j(String str, JSONObject jSONObject) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void CBq(boolean z) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void CBs(boolean z) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void CHi(EnumC52206Pfv enumC52206Pfv, EnumC51000OiK enumC51000OiK, boolean z) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void CKJ(String str) {
    }

    @Override // p000X.InterfaceC22262Aii
    public void CL3(EnumC105054wK enumC105054wK, EnumC189138ve enumC189138ve, String str) {
        C24750yX.A0G(enumC189138ve, 1);
        if (enumC189138ve == EnumC189138ve.A03) {
            this.A02.BrZ();
            return;
        }
        if (enumC189138ve == EnumC189138ve.A08) {
            this.A02.CKH(this.A01);
            return;
        }
        if (enumC189138ve == EnumC189138ve.A02) {
            InterfaceC22232AiA interfaceC22232AiA = this.A02;
            if (enumC105054wK == null) {
                enumC105054wK = EnumC105054wK.A2f;
            }
            interfaceC22232AiA.BrY(enumC105054wK);
            return;
        }
        if (enumC189138ve != EnumC189138ve.A07) {
            if (enumC189138ve == EnumC189138ve.A05 || enumC189138ve != EnumC189138ve.A09) {
                return;
            }
            this.A02.CdJ();
            return;
        }
        InterfaceC22232AiA interfaceC22232AiA2 = this.A02;
        int i = this.A00;
        C6IQ c6iq = new C6IQ();
        c6iq.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC22232AiA2.CXI(c6iq);
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void CM5() {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void COq(EnumC105054wK enumC105054wK) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void CVp() {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void CWs(List list) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void CWx() {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void CXN(String str) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void CYX(String str) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void CYe() {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void CYh() {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void Cdb() {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void Cdr(int i, int i2, boolean z, boolean z2) {
    }

    @Override // p000X.InterfaceC22262Aii
    public /* synthetic */ void Cdu(String str, String str2) {
    }
}

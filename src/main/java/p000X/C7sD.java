package p000X;

import java.lang.ref.Reference;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.7sD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7sD implements InterfaceC22262Aii {
    public final AtomicReference A00 = new AtomicReference(null);

    private final C6IC A00() {
        Reference reference = (Reference) this.A00.get();
        if (reference != null) {
            return (C6IC) reference.get();
        }
        return null;
    }

    public static C6IC A01(C7sD c7sD, Object obj) {
        C24750yX.A0G(obj, 0);
        return c7sD.A00();
    }

    @Override // p000X.InterfaceC22262Aii
    public void Bn7() {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C133606Pl());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void Bo8(boolean z) {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VB());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void BoY() {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VT());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void Bou(String str) {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VC());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void BqC(String str) {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9V8());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void BqK(C6PD c6pd, C6PD c6pd2) {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            C9VN c9vn = new C9VN();
            c9vn.A00 = c6pd;
            c9vn.A01 = c6pd2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6icA00.A0A(c9vn);
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void BqN(boolean z) {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VH());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void Bz2(List list) {
        C6IC c6icA01 = A01(this, list);
        if (c6icA01 != null) {
            C138406dz c138406dz = new C138406dz();
            c138406dz.A00 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6icA01.A0A(c138406dz);
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void Bz8(List list) {
        C6IC c6icA01 = A01(this, list);
        if (c6icA01 != null) {
            C9VQ c9vq = new C9VQ();
            c9vq.A00 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6icA01.A0A(c9vq);
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void C3W(EnumC52206Pfv enumC52206Pfv, EnumC51000OiK enumC51000OiK, String str, String str2) {
        C24750yX.A0I(str, enumC52206Pfv);
        C24750yX.A0G(enumC51000OiK, 3);
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C6IJ(enumC52206Pfv, enumC51000OiK, str, str2));
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void C67() {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VW());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void C68() {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VV());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void C6A() {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C6IK());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void C8b(AAR aar) {
        C6IC c6icA01 = A01(this, aar);
        if (c6icA01 != null) {
            C9VJ c9vj = new C9VJ();
            c9vj.A00 = aar;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6icA01.A0A(c9vj);
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void C9h(byte[] bArr, long j, long j2) {
        C6IC c6icA01 = A01(this, bArr);
        if (c6icA01 != null) {
            C9VK c9vk = new C9VK();
            c9vk.A00 = bArr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6icA01.A0A(c9vk);
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void C9j(String str, JSONObject jSONObject) {
        C24750yX.A0I(str, jSONObject);
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            C9VL c9vl = new C9VL();
            c9vl.A00 = jSONObject;
            c6icA00.A0A(c9vl);
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CBq(boolean z) {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VD());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CBs(boolean z) {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VA());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CHi(EnumC52206Pfv enumC52206Pfv, EnumC51000OiK enumC51000OiK, boolean z) {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            C9VO c9vo = new C9VO();
            c9vo.A02 = z;
            c9vo.A01 = enumC51000OiK;
            c9vo.A00 = enumC52206Pfv;
            c6icA00.A0A(c9vo);
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CKJ(String str) {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VE());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CL3(EnumC105054wK enumC105054wK, EnumC189138ve enumC189138ve, String str) {
        C6IX c6ix;
        C24750yX.A0G(enumC189138ve, 1);
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            switch (enumC189138ve.ordinal()) {
                case 0:
                    c6ix = C6IX.A0B;
                    break;
                case 1:
                    c6ix = C6IX.A0C;
                    break;
                case 2:
                    c6ix = C6IX.A09;
                    break;
                case 3:
                    c6ix = C6IX.A03;
                    break;
                case 4:
                    c6ix = C6IX.A08;
                    break;
                case 5:
                    c6ix = C6IX.A0A;
                    break;
                case 6:
                    c6ix = C6IX.A02;
                    break;
                case 7:
                    c6ix = C6IX.A06;
                    break;
                case 8:
                    c6ix = C6IX.A05;
                    break;
                case 9:
                    c6ix = C6IX.A07;
                    break;
                case 10:
                    c6ix = C6IX.A04;
                    break;
                default:
                    throw C18N.A16();
            }
            c6icA00.A0A(new C6IN(enumC105054wK, c6ix, str));
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CM5() {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VU());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void COq(EnumC105054wK enumC105054wK) {
        C6IC c6icA01 = A01(this, enumC105054wK);
        if (c6icA01 != null) {
            C9VS c9vs = new C9VS();
            c9vs.A00 = enumC105054wK;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6icA01.A0A(c9vs);
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CVp() {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C39129Ih1());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CWs(List list) {
        C6IC c6icA01 = A01(this, list);
        if (c6icA01 != null) {
            C9VM c9vm = new C9VM();
            c9vm.A00 = list;
            c6icA01.A0A(c9vm);
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CWx() {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VX());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CXN(String str) {
        C6IC c6icA01 = A01(this, str);
        if (c6icA01 != null) {
            C9VR c9vr = new C9VR();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6icA01.A0A(c9vr);
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CYX(String str) {
        C24750yX.A0G(str, 0);
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C188898vG(str));
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CYe() {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C197809Vc());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void CYh() {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VZ());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void Cdb() {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VY());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void Cdr(int i, int i2, boolean z, boolean z2) {
        C6IC c6icA00 = A00();
        if (c6icA00 != null) {
            c6icA00.A0A(new C9VP());
        }
    }

    @Override // p000X.InterfaceC22262Aii
    public void Cdu(String str, String str2) {
        C6IC c6icA01 = A01(this, str);
        if (c6icA01 != null) {
            c6icA01.A0A(new C197789Va(str, str2));
        }
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes7.dex */
public final class EIX implements InterfaceC22232AiA {

    /* renamed from: $t */
    public final int f1664$t;
    public final Object A00;

    public EIX(Object obj, int i) {
        this.f1664$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22232AiA
    public void BrY(EnumC105054wK enumC105054wK) {
    }

    @Override // p000X.InterfaceC22232AiA
    public void BrZ() {
    }

    @Override // p000X.InterfaceC22232AiA
    public void C3E(FbUserSession fbUserSession, C6IJ c6ij) {
        switch (this.f1664$t) {
            case 0:
                ((C35030GjN) this.A00).A09.Bxx(ECF.A1I(c6ij.A03));
                break;
            case 1:
                GDL gdl = (GDL) ((C42549KBv) this.A00).A01.get();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(c6ij.A00);
                sbA0k.append(" ");
                gdl.A02(AnonymousClass001.A0e(c6ij.A03, sbA0k));
                break;
            case 2:
                C35202Gmn c35202Gmn = (C35202Gmn) this.A00;
                CallerContext callerContext = C35202Gmn.A0C;
                EIT eit = c35202Gmn.A00;
                if (eit != null) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Error loading montage video: ");
                    sbA0k2.append(c6ij.A00);
                    sbA0k2.append(" stage: ");
                    eit.A00.A0G.Bxx(AnonymousClass001.A0T(AnonymousClass001.A0e(c6ij.A02, sbA0k2)));
                    break;
                }
                break;
            default:
                C24750yX.A0G(c6ij, 1);
                EIS eis = (EIS) this.A00;
                CallerContext callerContext2 = EIS.A07;
                EIT eit2 = eis.A00;
                if (eit2 != null) {
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append("Error loading montage video: ");
                    sbA0k3.append(c6ij.A00);
                    sbA0k3.append(" stage: ");
                    eit2.A00.A0G.Bxx(AnonymousClass001.A0T(AnonymousClass001.A0e(c6ij.A02, sbA0k3)));
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC22232AiA
    public void C6F() {
        InterfaceC36391HQq interfaceC36391HQq;
        EIT eit;
        switch (this.f1664$t) {
            case 0:
                interfaceC36391HQq = ((C35030GjN) this.A00).A09;
                interfaceC36391HQq.By2();
            case 1:
                ((GDL) ((C42549KBv) this.A00).A01.get()).A00();
                return;
            case 2:
                C35202Gmn c35202Gmn = (C35202Gmn) this.A00;
                CallerContext callerContext = C35202Gmn.A0C;
                eit = c35202Gmn.A00;
                break;
            default:
                EIS eis = (EIS) this.A00;
                CallerContext callerContext2 = EIS.A07;
                eit = eis.A00;
                break;
        }
        if (eit != null) {
            interfaceC36391HQq = eit.A00.A0G;
            interfaceC36391HQq.By2();
        }
    }

    @Override // p000X.InterfaceC22232AiA
    public void CKH(long j) {
        EIT eit;
        InterfaceC36391HQq interfaceC36391HQq;
        switch (this.f1664$t) {
            case 0:
                interfaceC36391HQq = ((C35030GjN) this.A00).A09;
                interfaceC36391HQq.By2();
            case 1:
                return;
            case 2:
                C35202Gmn c35202Gmn = (C35202Gmn) this.A00;
                CallerContext callerContext = C35202Gmn.A0C;
                eit = c35202Gmn.A00;
                break;
            default:
                EIS eis = (EIS) this.A00;
                CallerContext callerContext2 = EIS.A07;
                eit = eis.A00;
                break;
        }
        if (eit != null) {
            interfaceC36391HQq = eit.A00.A0G;
            interfaceC36391HQq.By2();
        }
    }

    @Override // p000X.InterfaceC22232AiA
    public void CXI(C6IQ c6iq) {
        EIT eit;
        InterfaceC36391HQq interfaceC36391HQq;
        switch (this.f1664$t) {
            case 0:
                interfaceC36391HQq = ((C35030GjN) this.A00).A09;
                interfaceC36391HQq.By1();
            case 1:
                return;
            case 2:
                C35202Gmn c35202Gmn = (C35202Gmn) this.A00;
                CallerContext callerContext = C35202Gmn.A0C;
                eit = c35202Gmn.A00;
                break;
            default:
                EIS eis = (EIS) this.A00;
                CallerContext callerContext2 = EIS.A07;
                eit = eis.A00;
                break;
        }
        if (eit != null) {
            EI6 ei6 = eit.A00;
            ei6.A09 = true;
            interfaceC36391HQq = ei6.A0G;
            interfaceC36391HQq.By1();
        }
    }

    @Override // p000X.InterfaceC22232AiA
    public void CdJ() {
        switch (this.f1664$t) {
            case 0:
                ((C35030GjN) this.A00).A09.Bxy();
                break;
            case 2:
                C35202Gmn c35202Gmn = (C35202Gmn) this.A00;
                CallerContext callerContext = C35202Gmn.A0C;
                if (c35202Gmn.A00 != null) {
                    if (C18N.A1X(c35202Gmn.A04, 36311594856877500L)) {
                        c35202Gmn.A00.A00.A0G.Bxy();
                    }
                    c35202Gmn.A00.A00.A0G.By3();
                    break;
                }
                break;
        }
    }
}

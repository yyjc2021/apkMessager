package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gvd */
/* loaded from: classes7.dex */
public final class C35602Gvd implements InterfaceC36385HQk {

    /* renamed from: $t */
    public final int f1935$t;
    public final Object A00;
    public final Object A01;

    public C35602Gvd(Object obj, Object obj2, int i) {
        this.f1935$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC36385HQk
    public void BnV(Integer num) {
        switch (this.f1935$t) {
            case 0:
                C36624HaZ c36624HaZ = (C36624HaZ) this.A01;
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A00;
                if (interfaceC44543KyP != null) {
                    AbstractC165627oS.A0N().A06(new RunnableC43046KVu(c36624HaZ, interfaceC44543KyP, false));
                    break;
                }
                break;
            case 3:
                C24750yX.A0G(num, 0);
                InterfaceC36385HQk interfaceC36385HQk = (InterfaceC36385HQk) this.A00;
                if (interfaceC36385HQk != null) {
                    interfaceC36385HQk.BnV(num);
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC36385HQk
    public void Bne(Integer num) {
        switch (this.f1935$t) {
            case 0:
                C36624HaZ c36624HaZ = (C36624HaZ) this.A01;
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A00;
                if (interfaceC44543KyP != null) {
                    AbstractC165627oS.A0N().A06(new RunnableC43046KVu(c36624HaZ, interfaceC44543KyP, true));
                    break;
                }
                break;
            case 3:
                C24750yX.A0G(num, 0);
                InterfaceC36385HQk interfaceC36385HQk = (InterfaceC36385HQk) this.A00;
                if (interfaceC36385HQk != null) {
                    interfaceC36385HQk.Bne(num);
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC36385HQk
    public /* synthetic */ void Bnf(Integer num) {
        ELN eln;
        FbUserSession fbUserSession;
        switch (this.f1935$t) {
            case 0:
                return;
            case 1:
                eln = (ELN) this.A00;
                fbUserSession = ((C35497GtM) this.A01).A01;
                break;
            case 2:
                eln = (ELN) this.A00;
                fbUserSession = ((C35498GtN) this.A01).A01;
                break;
            default:
                C24750yX.A0G(num, 0);
                InterfaceC36385HQk interfaceC36385HQk = (InterfaceC36385HQk) this.A00;
                if (interfaceC36385HQk != null) {
                    interfaceC36385HQk.Bnf(num);
                    return;
                }
                return;
        }
        eln.A00(fbUserSession);
    }

    @Override // p000X.InterfaceC36385HQk
    public /* synthetic */ void onDismiss() {
        if (3 - this.f1935$t == 0) {
            HO9 ho9 = (HO9) this.A01;
            if (ho9 != null) {
                ho9.C1G();
            }
            InterfaceC36385HQk interfaceC36385HQk = (InterfaceC36385HQk) this.A00;
            if (interfaceC36385HQk != null) {
                interfaceC36385HQk.onDismiss();
            }
        }
    }
}

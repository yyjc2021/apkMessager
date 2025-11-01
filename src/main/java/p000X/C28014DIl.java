package p000X;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.DIl */
/* loaded from: classes6.dex */
public final class C28014DIl implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f1229$t;
    public final Object A00;

    public C28014DIl(Function1 function1, int i) {
        this.f1229$t = i;
        switch (i) {
            case 1:
            case 2:
            case 3:
                this.A00 = function1;
                break;
            default:
                this.A00 = function1;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.C5I, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21, types: [X.0Kg] */
    /* JADX WARN: Type inference failed for: r2v25, types: [X.0Kg] */
    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        Throwable th2;
        InterfaceC89424Fb interfaceC89424Fb;
        C5G c5g;
        InterfaceC89424Fb interfaceC89424Fb2;
        Object obj;
        InterfaceC89104Dm interfaceC89104Dm;
        Object objA00;
        InterfaceC89104Dm interfaceC89104Dm2;
        InterfaceC89104Dm interfaceC89104Dm3;
        switch (this.f1229$t) {
            case 0:
                ((N05) this.A00).A00(th.getMessage(), -2);
                break;
            case 1:
                C24750yX.A0G(th, 0);
            case 2:
            case 3:
                ((Function1) this.A00).invoke(th.toString());
                break;
            case 4:
            case 21:
                InterfaceC89424Fb interfaceC89424Fb3 = (InterfaceC89424Fb) this.A00;
                C24750yX.A0F(th);
                interfaceC89424Fb3.DGA(new C0AW(C0AX.A00(th)));
                break;
            case 5:
            case 15:
                interfaceC89104Dm = (InterfaceC09350Kg) this.A00;
                C24750yX.A0F(th);
                objA00 = C0AX.A00(th);
                interfaceC89104Dm2 = interfaceC89104Dm;
                interfaceC89104Dm2.resumeWith(objA00);
                break;
            case 6:
            case 7:
            case 10:
            default:
                ?? r2 = (InterfaceC09350Kg) this.A00;
                obj = C0J.A00;
                interfaceC89104Dm3 = r2;
                objA00 = new C39433Iox(obj);
                interfaceC89104Dm2 = interfaceC89104Dm3;
                interfaceC89104Dm2.resumeWith(objA00);
                break;
            case 8:
                InterfaceC89104Dm interfaceC89104Dm4 = (InterfaceC89104Dm) this.A00;
                if (interfaceC89104Dm4.BV1()) {
                    obj = C0I.A00;
                    interfaceC89104Dm3 = interfaceC89104Dm4;
                    objA00 = new C39433Iox(obj);
                    interfaceC89104Dm2 = interfaceC89104Dm3;
                    interfaceC89104Dm2.resumeWith(objA00);
                    break;
                }
                break;
            case 9:
                InterfaceC89104Dm interfaceC89104Dm5 = (InterfaceC89104Dm) this.A00;
                if (interfaceC89104Dm5.BV1()) {
                    obj = C0K.A00;
                    interfaceC89104Dm3 = interfaceC89104Dm5;
                    objA00 = new C39433Iox(obj);
                    interfaceC89104Dm2 = interfaceC89104Dm3;
                    interfaceC89104Dm2.resumeWith(objA00);
                    break;
                }
                break;
            case 11:
                ((CwV) this.A00).A00();
                break;
            case 12:
                C18960nH.A0E(C23338B4i.__redex_internal_original_name, th.getLocalizedMessage());
                C26188CXe c26188CXe = (C26188CXe) this.A00;
                AbstractC22357AkI.A0G(c26188CXe.A07).A01(c26188CXe.A05, C18N.A0g());
                break;
            case 13:
                ((C27495Cw7) this.A00).A00();
                break;
            case 14:
            case 24:
                th.getMessage();
                break;
            case 16:
                C4D0 c4d0 = (C4D0) this.A00;
                CancellationException cancellationException = new CancellationException("GraphQL API Error");
                cancellationException.initCause(th);
                AbstractC42831uN.A04(cancellationException, c4d0);
                break;
            case 17:
                AbstractC22352AkD.A1V(this.A00, th);
                break;
            case 18:
                InterfaceC89424Fb interfaceC89424Fb4 = (InterfaceC89424Fb) this.A00;
                Exception exc = new Exception(th);
                th2 = null;
                C5G c5g2 = new C5G();
                c5g2.A00 = exc;
                c5g = c5g2;
                interfaceC89424Fb = interfaceC89424Fb4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC89424Fb.DGA(c5g);
                interfaceC89424Fb2 = interfaceC89424Fb;
                interfaceC89424Fb2.AGG(th2);
                break;
            case 19:
                InterfaceC89424Fb interfaceC89424Fb5 = (InterfaceC89424Fb) this.A00;
                Exception exc2 = new Exception(th);
                th2 = null;
                ?? c5i = new C5I();
                c5i.A00 = exc2;
                c5g = c5i;
                interfaceC89424Fb = interfaceC89424Fb5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC89424Fb.DGA(c5g);
                interfaceC89424Fb2 = interfaceC89424Fb;
                interfaceC89424Fb2.AGG(th2);
                break;
            case 20:
            case 22:
                ((C4LW) this.A00).onFailure(th);
                break;
            case 23:
                InterfaceC89104Dm interfaceC89104Dm6 = (InterfaceC89104Dm) this.A00;
                boolean zBV1 = interfaceC89104Dm6.BV1();
                interfaceC89104Dm = interfaceC89104Dm6;
                if (!zBV1) {
                }
                C24750yX.A0F(th);
                objA00 = C0AX.A00(th);
                interfaceC89104Dm2 = interfaceC89104Dm;
                interfaceC89104Dm2.resumeWith(objA00);
                break;
            case 25:
                J66 j66 = (J66) this.A00;
                AbstractC22356AkH.A1U(j66.A06, new K8L(j66.A03, th));
                break;
            case 26:
                InterfaceC89424Fb interfaceC89424Fb6 = (InterfaceC89424Fb) this.A00;
                interfaceC89424Fb6.DGA(new C39433Iox(new C25876CHw(th)));
                th2 = null;
                interfaceC89424Fb2 = interfaceC89424Fb6;
                interfaceC89424Fb2.AGG(th2);
                break;
        }
    }

    public C28014DIl(Object obj, int i) {
        this.f1229$t = i;
        this.A00 = obj;
    }
}

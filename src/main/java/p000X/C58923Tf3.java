package p000X;

import com.facebook.privacy.e2ee.backuprestore.IVestaServerRestoreProvider;

/* renamed from: X.Tf3, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58923Tf3 implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f3362$t;
    public final Object A00;

    public C58923Tf3(Object obj, int i) {
        this.f3362$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        switch (this.f3362$t) {
            case 0:
            case 2:
                C18960nH.A0H("VestaLoginServerProvider", "[BEGIN] GraphQL query failed", th);
                IVestaServerRestoreProvider.BeginLoginCallback beginLoginCallback = (IVestaServerRestoreProvider.BeginLoginCallback) this.A00;
                C24750yX.A0F(th);
                beginLoginCallback.onFailure(th);
                break;
            case 1:
                C18960nH.A0H("VestaLoginServerProvider", "[FINISH] GraphQL query failed", th);
                IVestaServerRestoreProvider.FinishLoginCallback finishLoginCallback = (IVestaServerRestoreProvider.FinishLoginCallback) this.A00;
                C24750yX.A0F(th);
                finishLoginCallback.onFailure(th);
                break;
            case 3:
                C18960nH.A0H("VestaLoginServerProvider", "[INIT] GraphQL query failed", th);
                IVestaServerRestoreProvider.InitLoginCallback initLoginCallback = (IVestaServerRestoreProvider.InitLoginCallback) this.A00;
                C24750yX.A0F(th);
                initLoginCallback.onFailure(th);
                break;
            case 4:
                C18960nH.A0H("VestaRegisterServerProvider", "[FINISH] GraphQL query failed", th);
                C58417TEi c58417TEi = (C58417TEi) this.A00;
                C24750yX.A0F(th);
                c58417TEi.A00(th);
                break;
            case 5:
                C18960nH.A0H("VestaRegisterServerProvider", "[BEGIN] GraphQL query failed", th);
                TFI tfi = (TFI) this.A00;
                C24750yX.A0F(th);
                tfi.A00(th);
                break;
            case 6:
                ((C4LW) this.A00).onFailure(th);
                break;
            case 7:
                C27597CyI c27597CyI = (C27597CyI) this.A00;
                C24750yX.A0F(th);
                c27597CyI.A01(th);
                break;
            case 8:
                C58371TBx c58371TBx = (C58371TBx) this.A00;
                C24750yX.A0F(th);
                C24750yX.A0G(th, 0);
                c58371TBx.A00.A00.A01.onFailure(th);
                break;
        }
    }
}

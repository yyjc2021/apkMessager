package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.L9x */
/* loaded from: classes9.dex */
public final class C44881L9x implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f2672$t;
    public final Object A00;

    public C44881L9x(Object obj, int i) {
        this.f2672$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        switch (this.f2672$t) {
            case 0:
                ((Function1) this.A00).invoke("Not implemented on MSGR");
                break;
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            default:
                C24750yX.A0G(th, 0);
                ((LA4) this.A00).A00();
                break;
            case 2:
                C24750yX.A0G(th, 0);
                C99444kj c99444kj = (C99444kj) this.A00;
                AbstractC99534ks.A00(EnumC99524kr.A03, c99444kj.A02, null, null, c99444kj.A04, th.getMessage());
                break;
            case 8:
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                if (th == null) {
                    th = new Throwable();
                }
                abstractC62992t9.setException(th);
                break;
            case 9:
            case 10:
                ((C4LW) this.A00).onFailure(th);
                break;
            case 11:
                C18960nH.A0E("TokenAcknowledger", "ackTokenWithFbid failure");
                break;
            case 12:
                C55Y c55y = (C55Y) this.A00;
                if (th.getMessage() != null) {
                    th.getMessage();
                }
                C18N.A0I(c55y.A00).softReport("ZeroBalanceResultForBasicModeServerActionsController", "Query failed", th);
                break;
        }
    }
}

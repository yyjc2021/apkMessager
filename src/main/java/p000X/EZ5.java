package p000X;

import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class EZ5 extends AbstractC45222La6 {

    /* renamed from: $t */
    public final int f1723$t;
    public final Object A00;

    public EZ5(Object obj, int i) {
        this.f1723$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        F4O f4o;
        ArrayList arrayListA0t;
        InterfaceC36335HOk interfaceC36335HOk;
        Object objA09;
        switch (this.f1723$t) {
            case 0:
                ArrayList<LinkedFbUserFromIgSessionInfo> arrayListA0E = ECH.A0B(obj).A0E();
                SwitchAccountActivity switchAccountActivity = (SwitchAccountActivity) this.A00;
                C28051Cd c28051Cd = SwitchAccountActivity.A0G;
                f4o = switchAccountActivity.A00;
                if (arrayListA0E != null && f4o != null) {
                    arrayListA0t = AnonymousClass001.A0t();
                    for (LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo : arrayListA0E) {
                        if (linkedFbUserFromIgSessionInfo.A07 && !linkedFbUserFromIgSessionInfo.A06) {
                            arrayListA0t.add(linkedFbUserFromIgSessionInfo);
                        }
                    }
                    break;
                } else {
                    return;
                }
            case 1:
                ArrayList<LinkedFbUserFromIgSessionInfo> arrayListA0E2 = ECH.A0B(obj).A0E();
                SwitchAccountActivity switchAccountActivity2 = (SwitchAccountActivity) this.A00;
                C28051Cd c28051Cd2 = SwitchAccountActivity.A0G;
                f4o = switchAccountActivity2.A00;
                if (f4o != null && arrayListA0E2 != null && !arrayListA0E2.isEmpty()) {
                    arrayListA0t = AnonymousClass001.A0t();
                    for (LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo2 : arrayListA0E2) {
                        if (linkedFbUserFromIgSessionInfo2.A07 && !linkedFbUserFromIgSessionInfo2.A06) {
                            arrayListA0t.add(linkedFbUserFromIgSessionInfo2);
                        }
                    }
                    break;
                } else {
                    return;
                }
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            default:
                OperationResult operationResultA0B = ECH.A0B(obj);
                interfaceC36335HOk = (InterfaceC36335HOk) this.A00;
                objA09 = operationResultA0B.A09();
                C24750yX.A0K(objA09, "null cannot be cast to non-null type com.facebook.auth.component.AccountSwitchingAuthenticationResult");
                interfaceC36335HOk.onSuccess(objA09);
                return;
            case 7:
                interfaceC36335HOk = (InterfaceC36335HOk) this.A00;
                objA09 = null;
                interfaceC36335HOk.onSuccess(objA09);
                return;
            case 8:
                OperationResult operationResult = (OperationResult) obj;
                C24750yX.A0G(operationResult, 0);
                ArrayList arrayListA0E3 = operationResult.A0E();
                if (arrayListA0E3 != null) {
                    C34681GdZ c34681GdZ = (C34681GdZ) this.A00;
                    CallerContext callerContext = C34681GdZ.A0G;
                    InterfaceC36370HPv interfaceC36370HPv = c34681GdZ.A0B;
                    if (interfaceC36370HPv != null) {
                        LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo3 = (LinkedFbUserFromIgSessionInfo) arrayListA0E3.get(0);
                        if (!linkedFbUserFromIgSessionInfo3.A07 || linkedFbUserFromIgSessionInfo3.A06) {
                            return;
                        }
                        C33704FuB c33704FuB = new C33704FuB();
                        c33704FuB.A00 = (LinkedFbUserFromIgSessionInfo) arrayListA0E3.get(0);
                        interfaceC36370HPv.C8f(c33704FuB);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ((GCW) this.A00).A00();
                return;
            case 10:
                C58453TGs c58453TGs = (C58453TGs) this.A00;
                C18N.A1I(C273418w.A0A(c58453TGs.A08), c58453TGs.A0I, false);
                c58453TGs.A0N = false;
                return;
            case 11:
                return;
            case 12:
                CallerContext callerContext2 = C34645Gcx.A03;
                return;
        }
        f4o.A1f(arrayListA0t);
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        switch (this.f1723$t) {
            case 0:
            case 1:
            case 8:
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            default:
                C24750yX.A0G(serviceException, 0);
                ((InterfaceC36335HOk) this.A00).onFailure(serviceException);
                break;
            case 9:
                C24750yX.A0G(serviceException, 0);
                ((GCW) this.A00).A01(serviceException);
                break;
            case 10:
                C24750yX.A0G(serviceException, 0);
                C18960nH.A0E("HMPSController", AbstractC10760Rg.A1C("onServiceException ", serviceException));
                ((C58453TGs) this.A00).A0N = false;
                break;
            case 11:
                C24750yX.A0G(serviceException, 0);
                GBT gbt = (GBT) this.A00;
                C273418w.A06(gbt.A05).softReport(gbt.A08, serviceException);
                AbstractC165617oR.A1T(ECH.A0e(gbt.A07), 2132022332);
                break;
            case 12:
                CallerContext callerContext = C34645Gcx.A03;
                break;
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A06(Throwable th) {
        switch (this.f1723$t) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                C24750yX.A0G(th, 0);
                ((InterfaceC36335HOk) this.A00).onFailure(th);
                return;
            default:
                super.A06(th);
                throw C0RU.createAndThrow();
        }
    }
}

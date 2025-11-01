package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.registration.protocol.UpdateAccountRecoveryIdParams;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gg8 implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "MessengerRegistrationServiceHandler";
    public Context A00;
    public C0M4 A01;
    public C106444zJ A02;
    public C34924Ghd A03;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        String str = c1nl.A06;
        if (!C18M.A00(602).equals(str)) {
            throw AbstractC10760Rg.A04("Unknown operation type: ", str);
        }
        C1UK c1uk = (C1UK) this.A01.get();
        C34924Ghd c34924Ghd = this.A03;
        C106444zJ c106444zJ = this.A02;
        String strA04 = c106444zJ.A00.A04(C1QL.A2e);
        UpdateAccountRecoveryIdParams updateAccountRecoveryIdParams = new UpdateAccountRecoveryIdParams();
        updateAccountRecoveryIdParams.A00 = strA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1uk.A06(CallerContext.A06(Gg8.class), c34924Ghd, updateAccountRecoveryIdParams);
        C48c c48cEdit = c106444zJ.A02.edit();
        c48cEdit.Ck8(((C29051Hk) c106444zJ.A01.get()).A04(AbstractC28041Cc.A0B, AbstractC93724aA.A00(1465)), 0);
        c48cEdit.commit();
        return OperationResult.A00;
    }
}

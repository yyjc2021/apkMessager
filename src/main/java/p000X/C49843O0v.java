package p000X;

import android.os.Bundle;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateCodeMethod$Params;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.widget.splitinput.SplitFieldCodeInputView;
import com.google.common.base.Preconditions;

/* renamed from: X.O0v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49843O0v implements InterfaceC44349KvC {
    public final /* synthetic */ LTO A00;

    public C49843O0v(LTO lto) {
        this.A00 = lto;
    }

    @Override // p000X.InterfaceC44349KvC
    public void Bov(String str) {
        LTO lto = this.A00;
        SplitFieldCodeInputView splitFieldCodeInputView = lto.A06;
        Preconditions.checkNotNull(splitFieldCodeInputView);
        splitFieldCodeInputView.setEnabled(false);
        if (!AbstractC29281Ij.A09(str)) {
            LTO.A02(lto, true);
            Bundle bundleA0G = C18N.A0G();
            AccountCandidateModel accountCandidateModel = lto.A01;
            Preconditions.checkNotNull(accountCandidateModel);
            bundleA0G.putParcelable("accountRecoveryValidateCodeParamsKey", new AccountRecoveryValidateCodeMethod$Params(accountCandidateModel.f3498id, str, "", "", false));
            C5LB c5lbA0b = AbstractC36439HSu.A0b(lto.A0E);
            BlueServiceOperationFactory blueServiceOperationFactory = lto.A03;
            c5lbA0b.A04(new C45220La4(str, lto, 0), C1ER.A00(C1EO.A01(bundleA0G, lto.A02, CallerContext.A06(LTO.class), blueServiceOperationFactory, "account_recovery_validate_code", 0, 583151749), true), null);
        }
        lto.A06.A02();
    }
}

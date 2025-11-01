package p000X;

import com.facebook.account.common.model.ContactPointSuggestions;
import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.Nlu */
/* loaded from: classes9.dex */
public final class C49315Nlu implements C4G0 {
    public C49443NoM A00;
    public C49510Npj A01;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        C24750yX.A0G(c1nl, 0);
        String str = c1nl.A06;
        if (C18M.A00(1184).equals(str)) {
            C1UK c1uk = (C1UK) ECG.A0q();
            return OperationResult.A01((ContactPointSuggestions) AbstractC44810L6p.A0c(c1nl.A02, this.A00, c1uk, c1nl));
        }
        if (!C18M.A00(1378).equals(str)) {
            throw AnonymousClass001.A0T("Unknown type");
        }
        ((C1UK) ECG.A0q()).A06(c1nl.A02, this.A01, c1nl);
        OperationResult operationResult = OperationResult.A00;
        C24750yX.A0C(operationResult);
        return operationResult;
    }
}

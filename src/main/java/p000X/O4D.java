package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.google.common.base.Function;

/* loaded from: classes9.dex */
public final class O4D implements Function {
    public static final O4D A00 = new O4D();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        C24750yX.A0G(operationResult, 0);
        return operationResult.resultDataString;
    }
}

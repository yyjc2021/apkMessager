package p000X;

import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.Gg1 */
/* loaded from: classes7.dex */
public final class C34827Gg1 implements C4G0 {
    public final C5RA A00 = (C5RA) C272118f.A01(65736);
    public final C34902GhH A01 = (C34902GhH) C272118f.A01(100844);

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        C24750yX.A0G(c1nl, 0);
        String str = c1nl.A06;
        if (!C18M.A00(551).equals(str)) {
            throw AbstractC10760Rg.A04("Unknown operation type: ", str);
        }
        this.A00.A01(this.A01, c1nl.A00.getString("traceInfo"));
        OperationResult operationResult = OperationResult.A00;
        C24750yX.A0C(operationResult);
        return operationResult;
    }
}

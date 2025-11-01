package p000X;

import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.Gfv */
/* loaded from: classes7.dex */
public final class C34821Gfv implements C4G0 {
    public C34889Gh4 A00;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        String str = c1nl.A06;
        if ("update_saved_state".equals(str)) {
            return AnonymousClass001.A1U(((C1UK) ECG.A0q()).A08(this.A00, c1nl.A00.getParcelable("update_saved_state_params"))) ? OperationResult.A00 : OperationResult.A02(EnumC37701k2.OTHER);
        }
        throw AbstractC10760Rg.A04("Unknown operation type: ", str);
    }
}

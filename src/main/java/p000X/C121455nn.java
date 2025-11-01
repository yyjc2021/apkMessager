package p000X;

import com.google.common.collect.ImmutableSet;

/* renamed from: X.5nn */
/* loaded from: classes4.dex */
public final class C121455nn implements InterfaceC163827l7 {
    @Override // p000X.InterfaceC163827l7
    public C124745u3 A8t(C121415nj c121415nj, C119195jf c119195jf) {
        C24750yX.A0G(c119195jf, 0);
        C24750yX.A0G(c121415nj, 1);
        C121285nW c121285nW = c121415nj.A0B;
        ImmutableSet immutableSet = c121415nj.A0I;
        return (immutableSet.size() != 1 || immutableSet.iterator().next() == null) ? AbstractC124735u2.A03("Eligibility context has no or multiple triggers") : c121285nW.A00.DKF(c119195jf.A00);
    }

    @Override // p000X.InterfaceC163827l7
    public String DLX() {
        return "post_client_definition_content";
    }
}

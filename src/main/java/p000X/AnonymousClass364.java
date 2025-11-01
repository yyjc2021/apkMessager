package p000X;

import com.facebook.xapp.messaging.map.HeterogeneousMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.364, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass364 extends AbstractC88524Ao {
    @Override // p000X.AbstractC88524Ao
    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
        CharSequence charSequence;
        C24750yX.A0I(c41681s6, c1gb);
        C24750yX.A0G(c3d3, 3);
        C52992Xz c52992Xz = (C52992Xz) c3d3;
        HeterogeneousMap heterogeneousMap = c52992Xz.A01;
        AnonymousClass289 anonymousClass289 = C2Ux.A03;
        C2Ux c2Ux = (C2Ux) heterogeneousMap.A00(anonymousClass289);
        if (c2Ux == null || (charSequence = c2Ux.A00) == null) {
            return c1gb;
        }
        C2Ux c2Ux2 = (C2Ux) heterogeneousMap.A00(anonymousClass289);
        boolean z = c2Ux2 != null ? c2Ux2.A02 : false;
        C2Ux c2Ux3 = (C2Ux) heterogeneousMap.A00(anonymousClass289);
        boolean z2 = c2Ux3 != null ? c2Ux3.A01 : false;
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2P(c1gb);
        boolean z3 = c52992Xz.A04;
        C33H c33h = new C33H();
        c33h.A00 = charSequence;
        c33h.A01 = z3;
        c33h.A02 = z2;
        c33h.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass273A00.A2P(c33h);
        return anonymousClass273A00.A00;
    }
}

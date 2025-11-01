package p000X;

import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.4Ao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC88524Ao implements C4EP {
    public C1GB A00(C1GB c1gb, C41681s6 c41681s6, C3d3 c3d3, Object obj) {
        boolean z = this instanceof C78653l6;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c1gb, 1);
        C24750yX.A0G(c3d3, 3);
        HeterogeneousMap heterogeneousMap = ((C52992Xz) c3d3).A01;
        if (z) {
            if (heterogeneousMap.A00(C52482Un.A03) != null) {
                AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                anonymousClass273A00.A2Q(C28u.CENTER);
                anonymousClass273A00.A2P(c1gb);
                anonymousClass273A00.A2P(new C9MZ());
                return anonymousClass273A00.A00;
            }
        } else if (heterogeneousMap.A00(C52502Uq.A00) != null) {
            AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A002.A2Q(C28u.CENTER);
            anonymousClass273A002.A2P(c1gb);
            anonymousClass273A002.A2P(new C4QN());
            return anonymousClass273A002.A00;
        }
        return c1gb;
    }

    @Override // p000X.C4EP
    public final C1GB ANH(C1GB c1gb, C41681s6 c41681s6, Object obj, Object obj2) {
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c1gb, 1);
        if (obj2 instanceof C3d3) {
            return A00(c1gb, c41681s6, (C3d3) obj2, obj);
        }
        throw AnonymousClass002.A05(obj2, "Expected ThreadRow auxiliary data, got: ", AnonymousClass001.A0k());
    }
}

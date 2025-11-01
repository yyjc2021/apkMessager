package p000X;

import android.content.res.Resources;

/* renamed from: X.2ZK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2ZK implements C4EP {
    public final InterfaceC22037AeZ A00;

    public C2ZK(InterfaceC22037AeZ interfaceC22037AeZ) {
        this.A00 = interfaceC22037AeZ;
    }

    @Override // p000X.C4EP
    public C1GB ANH(C1GB c1gb, C41681s6 c41681s6, Object obj, Object obj2) {
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c1gb, 1);
        C2GO c2goA00 = C2GL.A00(c41681s6);
        c2goA00.A2P(c1gb);
        InterfaceC22037AeZ interfaceC22037AeZ = this.A00;
        if (interfaceC22037AeZ != null) {
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            Resources resources = c41681s6.A0C.getResources();
            C24750yX.A0C(resources);
            c2goA00.A1y(anonymousClass277, interfaceC22037AeZ.Cs9(resources));
        }
        return c2goA00.A2N();
    }

    public C2ZK() {
        this(null);
    }
}

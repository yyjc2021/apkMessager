package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKO implements InterfaceC44800L6e {
    public KKO() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC44489KxW
    public Integer BOH() {
        return C0RG.A0N;
    }

    @Override // p000X.InterfaceC44489KxW
    public /* bridge */ /* synthetic */ Object BOf(InterfaceC44222Kt4 interfaceC44222Kt4, InterfaceC44488KxV interfaceC44488KxV) {
        C24750yX.A0G(interfaceC44488KxV, 2);
        IK8 ik8 = new IK8();
        ik8.A00 = interfaceC44488KxV;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ik8;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof KKO);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CdsTogglePasswordVisibilityTextInputAddOn(onClick=");
        sbA0k.append((Object) null);
        sbA0k.append(", showPasswordAccessibilityLabel=");
        sbA0k.append((String) null);
        sbA0k.append(", hidePasswordAccessibilityLabel=");
        return AbstractC22360AkL.A0t(null, sbA0k);
    }
}

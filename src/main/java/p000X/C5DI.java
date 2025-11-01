package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.5DI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5DI implements InterfaceC162287iU {
    public int A00;
    public CharSequence A01;

    @Override // p000X.InterfaceC162287iU
    public boolean Ban(InterfaceC162287iU interfaceC162287iU) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC162287iU, 0), C5DI.class)) {
            return false;
        }
        C5DI c5di = (C5DI) interfaceC162287iU;
        return C24750yX.areEqual(this.A01, c5di.A01) && this.A00 == c5di.A00;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("name", this.A01);
        stringHelper.add("textColor", (Object) null);
        stringHelper.add("badgeColor", this.A00);
        return C24750yX.A03(stringHelper);
    }
}

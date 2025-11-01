package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.5DQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5DQ implements InterfaceC162287iU {
    public CharSequence A00;

    @Override // p000X.InterfaceC162287iU
    public boolean Ban(InterfaceC162287iU interfaceC162287iU) {
        if (C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC162287iU, 0), C5DQ.class)) {
            return C24750yX.areEqual(this.A00, ((C5DQ) interfaceC162287iU).A00);
        }
        return false;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("name", this.A00);
        return C24750yX.A03(stringHelper);
    }
}

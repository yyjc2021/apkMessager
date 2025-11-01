package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.5DS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5DS implements InterfaceC162287iU {
    public CharSequence A00;

    @Override // p000X.InterfaceC162287iU
    public boolean Ban(InterfaceC162287iU interfaceC162287iU) {
        if (interfaceC162287iU.getClass() != C5DS.class) {
            return false;
        }
        return this.A00.equals(((C5DS) interfaceC162287iU).A00);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("name", this.A00);
        stringHelper.add("color", (Object) null);
        return stringHelper.toString();
    }
}

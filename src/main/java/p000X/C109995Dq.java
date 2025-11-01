package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.5Dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109995Dq implements InterfaceC162297iV {
    public CharSequence A00;

    @Override // p000X.InterfaceC162297iV
    public boolean Bao(InterfaceC162297iV interfaceC162297iV) {
        if (interfaceC162297iV == null || interfaceC162297iV.getClass() != C109995Dq.class) {
            return false;
        }
        return this.A00.equals(((C109995Dq) interfaceC162297iV).A00);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("text", this.A00);
        return stringHelper.toString();
    }
}

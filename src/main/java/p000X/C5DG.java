package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.5DG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5DG implements InterfaceC162287iU {
    public final int A00;
    public final CharSequence A01;

    public C5DG(CharSequence charSequence, int i) {
        this.A01 = charSequence;
        this.A00 = Math.max(1, i);
    }

    @Override // p000X.InterfaceC162287iU
    public boolean Ban(InterfaceC162287iU interfaceC162287iU) {
        C24750yX.A0G(interfaceC162287iU, 0);
        if (!C24750yX.areEqual(interfaceC162287iU.getClass(), C5DG.class)) {
            return false;
        }
        C5DG c5dg = (C5DG) interfaceC162287iU;
        return C24750yX.areEqual(this.A01, c5dg.A01) && this.A00 == c5dg.A00;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("name", this.A01);
        stringHelper.add("maxLines", this.A00);
        return C24750yX.A03(stringHelper);
    }
}

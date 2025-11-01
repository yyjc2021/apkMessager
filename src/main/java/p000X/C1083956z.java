package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.56z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1083956z implements InterfaceC162287iU {
    public final CharSequence A00;
    public final Integer A01;

    public C1083956z(CharSequence charSequence) {
        this.A00 = charSequence;
        this.A01 = null;
    }

    @Override // p000X.InterfaceC162287iU
    public boolean Ban(InterfaceC162287iU interfaceC162287iU) {
        C24750yX.A0G(interfaceC162287iU, 0);
        if (!C24750yX.areEqual(interfaceC162287iU.getClass(), C1083956z.class)) {
            return false;
        }
        C1083956z c1083956z = (C1083956z) interfaceC162287iU;
        return C24750yX.areEqual(this.A00, c1083956z.A00) && C24750yX.areEqual(this.A01, c1083956z.A01);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("name", this.A00);
        stringHelper.add("color", this.A01);
        return C24750yX.A03(stringHelper);
    }

    public C1083956z(CharSequence charSequence, Integer num) {
        this.A00 = charSequence;
        this.A01 = num;
    }
}

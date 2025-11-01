package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.5DM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5DM implements InterfaceC162287iU {
    public final C53062Yh A00;

    public C5DM(C53062Yh c53062Yh) {
        this.A00 = c53062Yh;
    }

    @Override // p000X.InterfaceC162287iU
    public boolean Ban(InterfaceC162287iU interfaceC162287iU) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC162287iU, 0), C5DM.class)) {
            return false;
        }
        C53062Yh c53062Yh = this.A00;
        String str = c53062Yh.A03;
        C53062Yh c53062Yh2 = ((C5DM) interfaceC162287iU).A00;
        return C24750yX.areEqual(str, c53062Yh2.A03) && C24750yX.areEqual(c53062Yh.A02, c53062Yh2.A02);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        C53062Yh c53062Yh = this.A00;
        stringHelper.add("name", c53062Yh.A03);
        stringHelper.add("members", c53062Yh.A02);
        return C24750yX.A03(stringHelper);
    }
}

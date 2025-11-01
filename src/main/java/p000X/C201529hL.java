package p000X;

/* renamed from: X.9hL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201529hL {
    public EnumC142686lr A00;
    public InterfaceC22189AhI A01;
    public String A02;
    public boolean A03;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201529hL)) {
                C201529hL c201529hL = (C201529hL) obj;
                if (C24750yX.areEqual(this.A02, c201529hL.A02)) {
                    EnumC142686lr enumC142686lr = this.A00;
                    EnumC142686lr enumC142686lr2 = c201529hL.A00;
                    if (enumC142686lr == null) {
                        if (enumC142686lr2 != null) {
                            return false;
                        }
                    }
                    InterfaceC22189AhI interfaceC22189AhI = this.A01;
                    InterfaceC22189AhI interfaceC22189AhI2 = c201529hL.A01;
                    if (interfaceC22189AhI != null) {
                        if (!interfaceC22189AhI.equals(interfaceC22189AhI2)) {
                            return false;
                        }
                    } else if (interfaceC22189AhI2 != null) {
                        return false;
                    }
                    if (this.A03 != c201529hL.A03) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A08(this, this.A02, this.A00, this.A01, Boolean.valueOf(this.A03));
    }
}

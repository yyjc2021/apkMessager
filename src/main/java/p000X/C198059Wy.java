package p000X;

/* renamed from: X.9Wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C198059Wy extends AbstractC187088rA {
    public EnumC198409Yv A00;
    public InterfaceC21902AcM A01;
    public String A02;

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C198059Wy;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A01;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C198059Wy) {
                C198059Wy c198059Wy = (C198059Wy) obj;
                if (!C24750yX.areEqual(this.A02, c198059Wy.A02) || this.A00 != c198059Wy.A00 || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + C18P.A06(this.A02)) * 31;
        EnumC198409Yv enumC198409Yv = this.A00;
        return iHashCode + (enumC198409Yv != null ? enumC198409Yv.hashCode() : 0);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[StreamStatusMessage streamStatus=");
        sbA0k.append("***");
        sbA0k.append(", super=");
        sbA0k.append(super.toString());
        sbA0k.append("] streamStatusType =");
        return AnonymousClass001.A0b(this.A00, sbA0k);
    }
}

package p000X;

/* renamed from: X.9Wz, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Wz extends AbstractC187088rA {
    public InterfaceC21902AcM A00;
    public CharSequence A01;
    public CharSequence A02;
    public CharSequence A03;

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C9Wz;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A00;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9Wz) {
                C9Wz c9Wz = (C9Wz) obj;
                if (!C24750yX.areEqual(this.A01, c9Wz.A01) || !C24750yX.areEqual(this.A02, c9Wz.A02) || !C24750yX.areEqual(this.A03, c9Wz.A03) || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A01, super.hashCode() * 31);
        CharSequence charSequence = this.A02;
        int iHashCode = (iA03 + (charSequence != null ? charSequence.hashCode() : 0)) * 31;
        CharSequence charSequence2 = this.A03;
        return iHashCode + (charSequence2 != null ? charSequence2.hashCode() : 0);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[NoteReplyAttributionMessage firstLine=");
        sbA0k.append((Object) this.A01);
        sbA0k.append(", secondLine=");
        sbA0k.append((Object) this.A02);
        sbA0k.append(", thirdLine=");
        sbA0k.append((Object) this.A03);
        sbA0k.append(", super=");
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}

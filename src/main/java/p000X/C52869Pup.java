package p000X;

/* renamed from: X.Pup, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52869Pup {
    public int A00;
    public int A01;
    public C54356R2d A02;
    public R71 A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52869Pup) {
                C52869Pup c52869Pup = (C52869Pup) obj;
                if (!C24750yX.areEqual(this.A04, c52869Pup.A04) || !C24750yX.areEqual(this.A03, c52869Pup.A03) || this.A00 != c52869Pup.A00 || this.A01 != c52869Pup.A01 || !C24750yX.areEqual(this.A02, c52869Pup.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, (((((AbstractC93734aB.A03(this.A04) + AnonymousClass001.A00(this.A03)) * 31) + this.A00) * 31) + this.A01) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ElementDescriptor(elementName=");
        sbA0k.append(this.A04);
        sbA0k.append(", element=");
        sbA0k.append(this.A03);
        sbA0k.append(", layer=");
        sbA0k.append(this.A00);
        sbA0k.append(", position=");
        sbA0k.append(this.A01);
        sbA0k.append(", timeBasedCoordinator=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}

package p000X;

/* renamed from: X.8yU */
/* loaded from: classes5.dex */
public final class C190738yU implements InterfaceC21880Abz {
    public final C194939Hi A00;
    public final boolean A01;

    public C190738yU(C194939Hi c194939Hi, boolean z) {
        this.A00 = c194939Hi;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C190738yU) {
                C190738yU c190738yU = (C190738yU) obj;
                if (!C24750yX.areEqual(this.A00, c190738yU.A00) || this.A01 != c190738yU.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A03(this.A00), this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NotificationViewState{data=");
        sbA0k.append(this.A00);
        sbA0k.append(", isHalo=");
        return AbstractC165647oU.A0c(sbA0k, this.A01);
    }
}

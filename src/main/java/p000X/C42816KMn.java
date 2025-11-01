package p000X;

import java.util.List;

/* renamed from: X.KMn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42816KMn implements InterfaceC44172KsG {
    public final List A00;
    public final InterfaceC44807L6m A01;

    public C42816KMn(List list, InterfaceC44807L6m interfaceC44807L6m) {
        C24750yX.A0G(interfaceC44807L6m, 2);
        this.A00 = list;
        this.A01 = interfaceC44807L6m;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42816KMn) {
                C42816KMn c42816KMn = (C42816KMn) obj;
                if (!C24750yX.areEqual(this.A00, c42816KMn.A00) || !C24750yX.areEqual(this.A01, c42816KMn.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaSelected(selectedMedia=");
        sbA0k.append(this.A00);
        sbA0k.append(", selectedSuggestions=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}

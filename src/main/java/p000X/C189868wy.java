package p000X;

import java.util.ArrayList;

/* renamed from: X.8wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189868wy extends C0JW implements InterfaceC21880Abz {
    public final ArrayList A00;
    public final boolean A01;
    public final boolean A02;

    public C189868wy(ArrayList arrayList, boolean z, boolean z2) {
        this.A02 = z;
        this.A01 = z2;
        this.A00 = arrayList;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C189868wy) {
                C189868wy c189868wy = (C189868wy) obj;
                if (this.A02 != c189868wy.A02 || this.A01 != c189868wy.A01 || !C24750yX.areEqual(this.A00, c189868wy.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC56782gY.A01(AbstractC93734aB.A06(this.A02), this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EffectBarViewState(showEffectBar=");
        sbA0k.append(this.A02);
        sbA0k.append(", isLandscape=");
        sbA0k.append(this.A01);
        sbA0k.append(", buttons=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}

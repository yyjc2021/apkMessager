package p000X;

import java.util.List;

/* renamed from: X.Dcd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28549Dcd implements InterfaceC44165Ks9 {
    public String A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C28549Dcd) {
                C28549Dcd c28549Dcd = (C28549Dcd) obj;
                if (!C24750yX.areEqual(this.A00, c28549Dcd.A00) || !C24750yX.areEqual(this.A01, c28549Dcd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ShowSearchLinkSources(sourcesUrl=");
        sbA0k.append(this.A00);
        sbA0k.append(", sources=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}

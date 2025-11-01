package p000X;

import java.util.List;

/* renamed from: X.J9g, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40311J9g {
    public String A00;
    public List A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40311J9g) {
                C40311J9g c40311J9g = (C40311J9g) obj;
                if (!C24750yX.areEqual(this.A00, c40311J9g.A00) || !C24750yX.areEqual(this.A01, c40311J9g.A01) || this.A02 != c40311J9g.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A00)), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RawInitialResponseAndExtension(initialResponse=");
        sbA0k.append(this.A00);
        sbA0k.append(", extensions=");
        sbA0k.append(this.A01);
        sbA0k.append(", isResponseComplete=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}

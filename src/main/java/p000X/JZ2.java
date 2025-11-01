package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class JZ2 {
    public final String A00;
    public final List A01;
    public final boolean A02;

    public JZ2(String str, List list, boolean z) {
        C18P.A1I(str, list);
        this.A00 = str;
        this.A01 = list;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZ2) {
                JZ2 jz2 = (JZ2) obj;
                if (!C24750yX.areEqual(this.A00, jz2.A00) || !C24750yX.areEqual(this.A01, jz2.A01) || this.A02 != jz2.A02) {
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
        sbA0k.append("ImagineCanvasGeneratedMediaResult(prompt=");
        sbA0k.append(this.A00);
        sbA0k.append(", images=");
        sbA0k.append(this.A01);
        sbA0k.append(", isExistingMedia=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}

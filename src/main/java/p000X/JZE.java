package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class JZE {
    public final int A00;
    public final String A01;
    public final List A02;
    public final boolean A03;

    public JZE(String str, List list, int i, boolean z) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A02 = list;
        this.A00 = i;
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZE) {
                JZE jze = (JZE) obj;
                if (!C24750yX.areEqual(this.A01, jze.A01) || !C24750yX.areEqual(this.A02, jze.A02) || this.A00 != jze.A00 || this.A03 != jze.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A01)) + this.A00) * 31, this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineGenerateResponse(prompt=");
        sbA0k.append(this.A01);
        sbA0k.append(", images=");
        sbA0k.append(this.A02);
        sbA0k.append(", numOfImagesRequested=");
        sbA0k.append(this.A00);
        sbA0k.append(", isMEmuPrompt=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}

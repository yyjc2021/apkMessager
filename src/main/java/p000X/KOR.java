package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class KOR implements InterfaceC44187KsV {
    public int A00;
    public int A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KOR) {
                KOR kor = (KOR) obj;
                if (!C24750yX.areEqual(this.A02, kor.A02) || this.A01 != kor.A01 || this.A00 != kor.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A06(this.A02) + this.A01) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TableWidgetParams(data=");
        sbA0k.append(this.A02);
        sbA0k.append(", rowSize=");
        sbA0k.append(this.A01);
        sbA0k.append(", columnSize=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}

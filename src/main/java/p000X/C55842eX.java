package p000X;

import java.util.Set;

/* renamed from: X.2eX */
/* loaded from: classes2.dex */
public final class C55842eX {
    public Set A00 = AbstractC272018e.A0A(74);

    public String A00() {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (AbstractC88684Bk abstractC88684Bk : this.A00) {
            if (abstractC88684Bk.BXT()) {
                if (z) {
                    z = false;
                } else {
                    sb.append("-");
                }
                sb.append(abstractC88684Bk.A00().intValue() != 0 ? "ZR" : "DT");
            }
        }
        return sb.toString();
    }
}

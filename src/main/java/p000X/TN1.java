package p000X;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class TN1 {
    public View A00;
    public final Map A02 = AnonymousClass001.A0w();
    public final ArrayList A01 = AnonymousClass001.A0t();

    public TN1(View view) {
        this.A00 = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TN1)) {
            return false;
        }
        TN1 tn1 = (TN1) obj;
        return this.A00 == tn1.A00 && this.A02.equals(tn1.A02);
    }

    public int hashCode() {
        return C18N.A06(this.A00) + this.A02.hashCode();
    }

    public String toString() {
        StringBuilder sbA0n = AnonymousClass001.A0n(AbstractC10760Rg.A0k("TransitionValues@", Integer.toHexString(hashCode()), ":\n"));
        sbA0n.append("    view = ");
        sbA0n.append(this.A00);
        String strA0Z = AbstractC10760Rg.A0Z(AnonymousClass001.A0e("\n", sbA0n), "    values:");
        Map map = this.A02;
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            StringBuilder sbA0n2 = AnonymousClass001.A0n(strA0Z);
            sbA0n2.append("    ");
            sbA0n2.append(strA0h);
            sbA0n2.append(": ");
            sbA0n2.append(map.get(strA0h));
            strA0Z = AnonymousClass001.A0e("\n", sbA0n2);
        }
        return strA0Z;
    }

    @Deprecated
    public TN1() {
    }
}

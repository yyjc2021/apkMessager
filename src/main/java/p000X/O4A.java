package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Function;

/* loaded from: classes9.dex */
public final class O4A implements Function {
    public static final O4A A00 = new O4A();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        OKO okoA00;
        C58462jc c58462jcA0K;
        C58462jc c58462jcA0K2;
        C58462jc c58462jc = (C58462jc) obj;
        TreeJNI treeJNIA0L = null;
        if (c58462jc == null || (c58462jcA0K = C18N.A0K(c58462jc, -2061685216, 1324889998)) == null || (c58462jcA0K2 = C18N.A0K(c58462jcA0K, -860066186, -1973844842)) == null) {
            okoA00 = null;
            if (c58462jc != null) {
            }
            return new C40746JQq(okoA00, treeJNIA0L);
        }
        int intValue = c58462jcA0K2.getIntValue(1635686852);
        String strA0t = c58462jcA0K2.A0t(-817778335);
        if (strA0t == null) {
            strA0t = "";
        }
        String strA0k = AbstractC44810L6p.A0k(c58462jcA0K2);
        okoA00 = AbstractC47413Mhi.A00(strA0t, strA0k != null ? strA0k : "", intValue);
        C58462jc c58462jcA0K3 = C18N.A0K(c58462jc, -2061685216, 1324889998);
        if (c58462jcA0K3 != null) {
            treeJNIA0L = c58462jcA0K3.A0L(-303793002, C58462jc.class, 1784199743);
        }
        return new C40746JQq(okoA00, treeJNIA0L);
    }
}

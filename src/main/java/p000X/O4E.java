package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Function;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O4E implements Function {
    public static final O4E A00 = new O4E();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        HT4 ht4 = (HT4) obj;
        boolean booleanValue = false;
        C24750yX.A0F(ht4);
        if (ht4.A0L(1283302526, C45644Lhe.class, -729936186) != null) {
            TreeJNI treeJNIA0L = ht4.A0L(1283302526, C45644Lhe.class, -729936186);
            C24750yX.A0F(treeJNIA0L);
            booleanValue = treeJNIA0L.getBooleanValue(-218127162);
        }
        C46958MYc c46958MYc = new C46958MYc();
        c46958MYc.A00 = booleanValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46958MYc;
    }
}

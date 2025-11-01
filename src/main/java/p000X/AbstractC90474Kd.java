package p000X;

import com.facebook.pando.TreeWithGraphQL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4Kd */
/* loaded from: classes3.dex */
public abstract class AbstractC90474Kd extends L7K {
    @Override // p000X.L7K
    public TreeWithGraphQL A02(int i) {
        return (TreeWithGraphQL) getTreeValueByHashCode(i, TreeWithGraphQL.class);
    }

    public final List A0D(String str) {
        C24750yX.A0G(str, 0);
        List listBubbledNullPathsNative = bubbledNullPathsNative();
        C24750yX.A0C(listBubbledNullPathsNative);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listBubbledNullPathsNative);
        Iterator it = listBubbledNullPathsNative.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(AbstractC10760Rg.A0b(str, AnonymousClass001.A0h(it), '.'));
        }
        return arrayListA1R;
    }
}

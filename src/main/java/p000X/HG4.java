package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import java.util.Comparator;

/* loaded from: classes7.dex */
public final class HG4 implements Comparator {
    public static final HG4 A00 = new HG4();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        TreeJNI treeJNIA0W;
        HT4 ht4 = (HT4) obj2;
        HT4 ht4A0N = AbstractC22353AkE.A0N((HT4) obj, C31371ElW.class, 792689627);
        TreeJNI treeJNIA0W2 = ht4A0N != null ? ht4A0N.A0W(C30890Edf.class, 760568278, -728264925, 964743220) : null;
        if (treeJNIA0W2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        HT4 ht4A0N2 = AbstractC22353AkE.A0N(ht4, C31371ElW.class, 792689627);
        if (ht4A0N2 == null || (treeJNIA0W = ht4A0N2.A0W(C30890Edf.class, 760568278, -728264925, 964743220)) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        return Double.compare(treeJNIA0W.getDoubleValue(1581128895), treeJNIA0W2.getDoubleValue(1581128895));
    }
}

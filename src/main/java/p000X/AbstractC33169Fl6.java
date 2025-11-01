package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.Fl6 */
/* loaded from: classes7.dex */
public abstract class AbstractC33169Fl6 {
    public static final ArrayList A00(ImmutableList immutableList, String str) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            TreeJNI treeJNI = (TreeJNI) c4ggA0e.next();
            if (treeJNI.getTypeName() != null && C24750yX.areEqual(treeJNI.getTypeName(), str)) {
                arrayListA0t.add(treeJNI);
            }
        }
        if (arrayListA0t.isEmpty()) {
            throw AnonymousClass001.A0L("Do not call this method if you havent validated data exists");
        }
        return arrayListA0t;
    }
}

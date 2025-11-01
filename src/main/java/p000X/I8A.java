package p000X;

import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;

/* loaded from: classes8.dex */
public final class I8A extends HT4 implements InterfaceC39441nf {
    public I8A(int i, int[] iArr) {
        super(i, iArr);
    }

    public static I8A A00(I8A i8a) {
        TreeBuilderJNI treeBuilderJNI;
        Tree result;
        if (i8a.isValidGraphServicesJNIModel()) {
            result = i8a.reinterpret(I8A.class, -493292361);
        } else {
            if (!(i8a instanceof Tree) || !i8a.isValidGraphServicesJNIModel() || (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("NativeMask", C64Z.class, -493292361, i8a)) == null) {
                return null;
            }
            result = treeBuilderJNI.getResult(I8A.class, -493292361);
        }
        return (I8A) result;
    }
}

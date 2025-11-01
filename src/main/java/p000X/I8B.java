package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;

/* loaded from: classes8.dex */
public final class I8B extends HT4 implements InterfaceC39441nf, InterfaceC50609ObP {
    public I8B(int i, int[] iArr) {
        super(i, iArr);
    }

    public static I8B A00(I8B i8b) {
        TreeBuilderJNI treeBuilderJNI;
        Tree result;
        if (i8b == null) {
            return null;
        }
        if (i8b.isValidGraphServicesJNIModel()) {
            result = i8b.reinterpret(I8B.class, 1156700751);
        } else {
            String typeName = i8b.getTypeName();
            if (typeName == null || !(i8b instanceof Tree) || !i8b.isValidGraphServicesJNIModel() || (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(typeName, C64Z.class, 1156700751, i8b)) == null) {
                return null;
            }
            result = treeBuilderJNI.getResult(I8B.class, 1156700751);
        }
        return (I8B) result;
    }

    @Override // p000X.InterfaceC50609ObP
    public String AXD() {
        return A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(252), -1061837230);
    }
}

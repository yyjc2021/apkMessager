package p000X;

import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;

/* renamed from: X.LmF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45909LmF extends HT4 implements InterfaceC39441nf {
    public C45909LmF(int i, int[] iArr) {
        super(i, iArr);
    }

    public static C64Z A00() {
        return (C64Z) C58482jf.A00().newTreeBuilder("CurrencyQuantity", C64Z.class, 57213880);
    }

    public static C45909LmF A01(C45909LmF c45909LmF) {
        TreeBuilderJNI treeBuilderJNI;
        Tree result;
        if (c45909LmF == null) {
            return null;
        }
        if (c45909LmF.isValidGraphServicesJNIModel()) {
            result = c45909LmF.reinterpret(C45909LmF.class, 57213880);
        } else {
            if (!(c45909LmF instanceof Tree) || !c45909LmF.isValidGraphServicesJNIModel() || (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("CurrencyQuantity", C64Z.class, 57213880, c45909LmF)) == null) {
                return null;
            }
            result = treeBuilderJNI.getResult(C45909LmF.class, 57213880);
        }
        return (C45909LmF) result;
    }
}

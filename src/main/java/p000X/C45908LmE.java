package p000X;

import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;

/* renamed from: X.LmE, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45908LmE extends HT4 implements InterfaceC39441nf {
    public C45908LmE(int i, int[] iArr) {
        super(i, iArr);
    }

    public static C45908LmE A00(C45908LmE c45908LmE) {
        TreeBuilderJNI treeBuilderJNI;
        Tree result;
        if (c45908LmE == null) {
            return null;
        }
        if (c45908LmE.isValidGraphServicesJNIModel()) {
            result = c45908LmE.reinterpret(C45908LmE.class, -685673103);
        } else {
            if (!(c45908LmE instanceof Tree) || !c45908LmE.isValidGraphServicesJNIModel() || (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("MessengerPayTheme", C64Z.class, -685673103, c45908LmE)) == null) {
                return null;
            }
            result = treeBuilderJNI.getResult(C45908LmE.class, -685673103);
        }
        return (C45908LmE) result;
    }
}

package p000X;

import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeJNI;

/* renamed from: X.6GM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6GM extends HT4 implements InterfaceC22304AjR {
    public C6GM(int i, int[] iArr) {
        super(i, iArr);
    }

    public static C64Z A00() {
        return (C64Z) C58482jf.A00().newTreeBuilder("ExtensibleMessageAttachment", C64Z.class, 1042585914);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C6GM A01(InterfaceC22304AjR interfaceC22304AjR) {
        C64Z c64z;
        if (interfaceC22304AjR instanceof TreeJNI) {
            TreeJNI treeJNI = (TreeJNI) interfaceC22304AjR;
            if (treeJNI.isValidGraphServicesJNIModel()) {
                return (C6GM) treeJNI.reinterpret(C6GM.class, 1042585914);
            }
        }
        if (interfaceC22304AjR == 0 || !(interfaceC22304AjR instanceof Tree)) {
            return null;
        }
        Tree tree = (Tree) interfaceC22304AjR;
        if (!tree.isValidGraphServicesJNIModel() || (c64z = (C64Z) C58482jf.A00().newTreeBuilder("ExtensibleMessageAttachment", C64Z.class, 1042585914, tree)) == null) {
            return null;
        }
        return c64z.A04();
    }

    @Override // p000X.InterfaceC22304AjR
    public /* bridge */ /* synthetic */ C118265hN BG0() {
        return (C118265hN) A0L(-1606223187, C118265hN.class, 1548097390);
    }
}

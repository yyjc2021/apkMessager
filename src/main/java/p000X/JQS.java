package p000X;

import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class JQS {
    public InterfaceC76673fl A00;
    public InterfaceC12750aj A01;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ImmutableList A00(ImmutableList immutableList) {
        Tree result;
        TreeBuilderJNI treeBuilderJNI;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            TreeJNI treeJNI = (TreeJNI) it.next();
            Object obj = HTY.A01;
            if (treeJNI == null) {
                result = null;
            } else if (treeJNI.isValidGraphServicesJNIModel()) {
                result = treeJNI.reinterpret(C38102I7r.class, -563803127);
            } else if ((treeJNI instanceof Tree) && treeJNI.isValidGraphServicesJNIModel() && (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(AbstractC44809L6o.A00(34), C64Z.class, -563803127, treeJNI)) != null) {
                result = treeBuilderJNI.getResult(C38102I7r.class, -563803127);
            }
            builder.add((Object) result);
        }
        return builder.build();
    }
}

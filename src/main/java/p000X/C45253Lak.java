package p000X;

import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.Lak */
/* loaded from: classes9.dex */
public final class C45253Lak extends LAI {
    public static final String __redex_internal_original_name = "FetchThemeablesMethod";
    public final C273418w A00;

    public C45253Lak() {
        super((C5R9) C272118f.A01(49440), (C47P) C272118f.A01(98421));
        this.A00 = C273318u.A00(68409);
    }

    public static final C58462jc A00(String str, String str2) {
        ImmutableList immutableListBuild;
        Object obj = HTY.A01;
        TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("MessengerPayThemeAsset", C64Z.class, -2019381135);
        treeBuilderJNI.setString("asset_type", str);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) "ANDROID");
        if (immutableListM411of == null) {
            immutableListBuild = null;
        } else {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            Iterator<E> it = immutableListM411of.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof String) {
                    Object obj2 = next;
                    if (next == null) {
                        obj2 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                    }
                    builderA0x.add(obj2);
                }
                if (next instanceof Enum) {
                    builderA0x.add((Object) (next == null ? "UNSET_OR_UNRECOGNIZED_ENUM_VALUE" : next.toString()));
                }
            }
            immutableListBuild = builderA0x.build();
        }
        treeBuilderJNI.setStringList("compatible_with", (Iterable) immutableListBuild);
        TreeBuilderJNI treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("Image", C64Z.class, 1017057558);
        treeBuilderJNI2.setString(TraceFieldType.Uri, str2);
        treeBuilderJNI.setTree("image", treeBuilderJNI2.getResult(C58462jc.class, 1017057558));
        C58462jc c58462jc = (C58462jc) treeBuilderJNI.getResult(C58462jc.class, -2019381135);
        C24750yX.A0C(c58462jc);
        return c58462jc;
    }
}

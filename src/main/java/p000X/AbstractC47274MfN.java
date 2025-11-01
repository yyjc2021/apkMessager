package p000X;

import com.facebook.pando.TreeWithGraphQL;

/* renamed from: X.MfN */
/* loaded from: classes9.dex */
public abstract class AbstractC47274MfN {
    /* JADX WARN: Multi-variable type inference failed */
    public static final TreeWithGraphQL A00(InterfaceC39441nf interfaceC39441nf) {
        TreeWithGraphQL treeWithGraphQL;
        L7K l7k = interfaceC39441nf instanceof L7K ? (L7K) interfaceC39441nf : interfaceC39441nf instanceof C89174Dt ? ((C89174Dt) interfaceC39441nf).A00 : null;
        if (!(l7k instanceof TreeWithGraphQL) || (treeWithGraphQL = (TreeWithGraphQL) l7k) == null) {
            throw C18O.A0W("Unsupported model type: ", AnonymousClass001.A0Y(interfaceC39441nf));
        }
        return treeWithGraphQL;
    }
}

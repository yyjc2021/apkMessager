package p000X;

import com.facebook.graphservice.interfaces.Tree;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class EJN extends HT4 implements InterfaceC39441nf {
    public EJN(int i, int[] iArr) {
        super(i, iArr);
    }

    @NeverInline
    public static EJO A00() {
        return (EJO) C58482jf.A00().newTreeBuilder("Story", EJO.class, 332405866);
    }

    public static EJO A01(EJN ejn) {
        if (ejn != null && (ejn instanceof Tree) && ejn.isValidGraphServicesJNIModel()) {
            return (EJO) C58482jf.A00().newTreeBuilder("Story", EJO.class, 332405866, ejn);
        }
        return null;
    }

    public C58462jc A0w() {
        return C18N.A0K(this, -2034953805, 1597514020);
    }
}

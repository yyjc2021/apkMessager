package p000X;

import java.io.Serializable;

/* renamed from: X.1n5 */
/* loaded from: classes2.dex */
public final class C1n5 extends RDI implements Serializable {
    public static final long serialVersionUID = 1;

    public static AbstractC38111ku A00(AbstractC38111ku abstractC38111ku, Class cls) {
        AbstractC38111ku abstractC38111kuA0K = abstractC38111ku.A0K(cls);
        if (abstractC38111kuA0K != null) {
            return abstractC38111kuA0K;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C18P.A1G(cls, "Strange ", sbA0k);
        sbA0k.append(" sub-type, ");
        sbA0k.append(abstractC38111ku);
        throw AnonymousClass001.A0M(", can not find type parameters", sbA0k);
    }
}

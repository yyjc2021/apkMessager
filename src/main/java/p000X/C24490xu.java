package p000X;

import java.io.Serializable;

/* renamed from: X.0xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24490xu implements Serializable {
    public static final long serialVersionUID = 0;
    public InterfaceC09530Lf[] elements;

    private final Object readResolve() {
        InterfaceC09530Lf[] interfaceC09530LfArr = this.elements;
        InterfaceC09530Lf interfaceC09530LfPlus = C0AR.A00;
        for (InterfaceC09530Lf interfaceC09530Lf : interfaceC09530LfArr) {
            interfaceC09530LfPlus = interfaceC09530LfPlus.plus(interfaceC09530Lf);
        }
        return interfaceC09530LfPlus;
    }
}

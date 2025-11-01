package p000X;

import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.7aO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157657aO {
    public static final C4DL A00(String str, InterfaceC56098Rvo interfaceC56098Rvo, C5IJ c5ij) {
        C4DL c4dlA01 = c5ij.A01(str, interfaceC56098Rvo);
        if (c4dlA01 != null) {
            return c4dlA01;
        }
        AbstractC156517Vl.A00(str, c5ij.A00());
        throw C0RU.createAndThrow();
    }

    public static final InterfaceC874545e A01(Object obj, Encoder encoder, C5IJ c5ij) {
        C24750yX.A0G(c5ij, 0);
        InterfaceC874545e interfaceC874545eA02 = c5ij.A02(obj, encoder);
        if (interfaceC874545eA02 != null) {
            return interfaceC874545eA02;
        }
        C08O c08oA1G = AbstractC93734aB.A1G(obj.getClass());
        InterfaceC09800Mt interfaceC09800MtA00 = c5ij.A00();
        C24750yX.A0G(interfaceC09800MtA00, 1);
        String strA01 = AbstractC069208n.A01(c08oA1G.A00);
        if (strA01 == null) {
            strA01 = String.valueOf(c08oA1G);
        }
        AbstractC156517Vl.A00(strA01, interfaceC09800MtA00);
        throw C0RU.createAndThrow();
    }
}

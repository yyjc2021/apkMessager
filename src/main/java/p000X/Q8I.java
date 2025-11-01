package p000X;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public abstract class Q8I {
    public static final boolean A00(InterfaceC56077RvR interfaceC56077RvR, PfR pfR, C54044Qmv c54044Qmv, InterfaceC55877RrW interfaceC55877RrW, boolean z) throws IOException {
        HashMap mapA0E;
        InterfaceC55727RnS interfaceC55727RnSA00;
        InterfaceC55727RnS interfaceC55727RnS;
        InterfaceC55727RnS interfaceC55727RnSA002;
        if (interfaceC55877RrW != null) {
            try {
                Iterator itA0z = C18N.A0z(AbstractC54082QoB.A06(pfR, c54044Qmv));
                long jA00 = -1;
                while (itA0z.hasNext()) {
                    C53778Qax c53778Qax = (C53778Qax) C18N.A0o(itA0z);
                    if (jA00 != -1 && jA00 != c53778Qax.A00) {
                        return false;
                    }
                    jA00 = c53778Qax.A00 + AbstractC54082QoB.A00(null, interfaceC56077RvR, c53778Qax, false);
                }
            } catch (IOException unused) {
            }
            if ((!z || pfR != PfR.A02 || !AbstractC54082QoB.A09(interfaceC56077RvR, pfR, c54044Qmv)) && (mapA0E = c54044Qmv.A0E(pfR)) != null) {
                HashMap mapA0E2 = c54044Qmv.A0E(pfR);
                if (mapA0E2 != null) {
                    Iterator itA11 = AnonymousClass001.A11(mapA0E2);
                    while (itA11.hasNext()) {
                        Iterator itA00 = C53778Qax.A00((C53778Qax) itA11.next());
                        while (itA00.hasNext()) {
                            if (AbstractC50863Ofy.A0W(itA00).A03.A02(TimeUnit.MICROSECONDS) > 0) {
                                return false;
                            }
                        }
                    }
                }
                Iterator itA112 = AnonymousClass001.A11(mapA0E);
                InterfaceC55727RnS interfaceC55727RnS2 = null;
                boolean z2 = true;
                while (itA112.hasNext()) {
                    Iterator itA002 = C53778Qax.A00((C53778Qax) itA112.next());
                    while (itA002.hasNext()) {
                        File file = AbstractC50863Ofy.A0W(itA002).A04.A01;
                        if (file != null) {
                            String canonicalPath = file.getCanonicalPath();
                            if (!z2) {
                                C24750yX.A0F(canonicalPath);
                                if (pfR == PfR.A02) {
                                    interfaceC55727RnSA002 = Q8W.A00(interfaceC55877RrW, canonicalPath);
                                } else if (pfR == PfR.A05) {
                                    interfaceC55727RnSA002 = Q8X.A00(interfaceC55877RrW, canonicalPath);
                                } else {
                                    interfaceC55727RnS = null;
                                    if (interfaceC55727RnS2 != null || !interfaceC55727RnS2.BX3(interfaceC55727RnS)) {
                                    }
                                }
                                interfaceC55727RnS = interfaceC55727RnSA002;
                                return interfaceC55727RnS2 != null ? false : false;
                            }
                            C24750yX.A0F(canonicalPath);
                            if (pfR == PfR.A02) {
                                interfaceC55727RnSA00 = Q8W.A00(interfaceC55877RrW, canonicalPath);
                            } else if (pfR == PfR.A05) {
                                interfaceC55727RnSA00 = Q8X.A00(interfaceC55877RrW, canonicalPath);
                            } else {
                                interfaceC55727RnS2 = null;
                                z2 = false;
                            }
                            interfaceC55727RnS2 = interfaceC55727RnSA00;
                            z2 = false;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }
}

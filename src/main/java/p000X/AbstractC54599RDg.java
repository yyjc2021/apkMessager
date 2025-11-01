package p000X;

import java.util.Map;
import java.util.Set;

/* renamed from: X.RDg */
/* loaded from: classes10.dex */
public abstract class AbstractC54599RDg implements InterfaceC55566RkZ {
    public transient Map A00;
    public transient Set A01;

    public static Map A00(AbstractC54599RDg abstractC54599RDg) {
        Map map = abstractC54599RDg.A00;
        if (map != null) {
            return map;
        }
        AbstractC51893PMa abstractC51893PMa = (AbstractC51893PMa) abstractC54599RDg;
        C55223Rcn c55223Rcn = new C55223Rcn(abstractC51893PMa, abstractC51893PMa.A01);
        abstractC54599RDg.A00 = c55223Rcn;
        return c55223Rcn;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC55566RkZ) {
            return A00(this).equals(A00((AbstractC54599RDg) ((InterfaceC55566RkZ) obj)));
        }
        return false;
    }

    public final int hashCode() {
        return A00(this).hashCode();
    }

    public final String toString() {
        return ((C55223Rcn) A00(this)).A02.toString();
    }
}

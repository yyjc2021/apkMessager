package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: X.N2t */
/* loaded from: classes9.dex */
public final class C48401N2t {
    public static final MJ7[] A02 = {MJ7.CANCELED, MJ7.DECLINED, MJ7.TRANSFER_COMPLETED};
    public Comparator A00;
    public InterfaceC12750aj A01;

    public ImmutableList A00(ImmutableList immutableList) {
        ArrayList arrayListA0v = AnonymousClass001.A0v(immutableList);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = arrayListA0v.iterator();
        while (it.hasNext()) {
            InterfaceC50614ObU interfaceC50614ObU = (InterfaceC50614ObU) it.next();
            if (interfaceC50614ObU.BAP() == MJ7.TRANSFER_COMPLETED) {
                arrayListA0t.add(interfaceC50614ObU);
            }
        }
        arrayListA0v.removeAll(arrayListA0t);
        Collections.sort(arrayListA0v, this.A00);
        return C1C4.A02(AbstractC93734aB.A0x(), arrayListA0v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean A01(InterfaceC50614ObU interfaceC50614ObU) {
        C58462jc c58462jcA0K;
        InterfaceC12750aj interfaceC12750aj = this.A01;
        if (interfaceC12750aj.get() == null || (c58462jcA0K = C18N.A0K((HT4) interfaceC50614ObU, 693933935, 684260477)) == null) {
            return false;
        }
        return AbstractC44811L6q.A0k(interfaceC12750aj).equals(c58462jcA0K.A0m());
    }

    public boolean A02(InterfaceC50614ObU interfaceC50614ObU) {
        MJ7 mj7BAP;
        int iOrdinal;
        return A01(interfaceC50614ObU) && (mj7BAP = interfaceC50614ObU.BAP()) != null && ((iOrdinal = mj7BAP.ordinal()) == 4 || iOrdinal == 8 || iOrdinal == 7);
    }
}

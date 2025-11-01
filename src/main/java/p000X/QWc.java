package p000X;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.enums.EnumEntries;

/* loaded from: classes10.dex */
public final class QWc {
    public final AtomicBoolean A00;
    public final InterfaceC55872RrR[] A01;
    public final boolean[] A02;

    public QWc() {
        EnumEntries enumEntries = C8F8.A01;
        this.A01 = new InterfaceC55872RrR[enumEntries.size()];
        this.A02 = new boolean[enumEntries.size()];
        this.A00 = new AtomicBoolean();
    }

    public static final void A00(QWc qWc) {
        Iterator<E> it = C8F8.A01.iterator();
        while (it.hasNext()) {
            int iOrdinal = ((C8F8) it.next()).ordinal();
            InterfaceC55872RrR[] interfaceC55872RrRArr = qWc.A01;
            if (interfaceC55872RrRArr[iOrdinal] != null && qWc.A00.get() && qWc.A02[iOrdinal]) {
                InterfaceC55872RrR interfaceC55872RrR = interfaceC55872RrRArr[iOrdinal];
                C24750yX.A0F(interfaceC55872RrR);
                interfaceC55872RrR.enable();
            }
        }
    }
}

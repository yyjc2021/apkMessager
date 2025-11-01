package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7wU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC169757wU {
    public static final boolean A00(InterfaceC164647mX interfaceC164647mX) {
        C186288pk c186288pk = (C186288pk) interfaceC164647mX.B09(C69U.A00);
        if (c186288pk != null) {
            List list = (List) c186288pk.A00;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((C186318pn) it.next()).A01 instanceof C7pV) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

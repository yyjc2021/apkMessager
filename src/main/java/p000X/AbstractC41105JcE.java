package p000X;

import java.util.List;

/* renamed from: X.JcE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41105JcE {
    public static C42731KJe A00(L02 l02, Object obj, int i) {
        C42033JuD.A08(((C42731KJe) l02).A02);
        InterfaceC44369KvX interfaceC44369KvXACq = l02.ACq();
        interfaceC44369KvXACq.put(i, obj);
        return (C42731KJe) interfaceC44369KvXACq;
    }

    public static boolean A01(Object obj, int i, int i2) {
        if ((i == 50456 || !AbstractC41992JtN.A00(i, i2)) && (obj instanceof List)) {
            List list = (List) obj;
            if (!list.isEmpty() && (list.get(0) instanceof L02)) {
                return true;
            }
        }
        return false;
    }
}

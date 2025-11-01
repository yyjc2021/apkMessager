package p000X;

import java.util.Collection;

/* renamed from: X.0k4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC17270k4 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Collection collection, InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW) {
        C17400kM c17400kM;
        if (interfaceC09350Kg instanceof C17400kM) {
            c17400kM = (C17400kM) interfaceC09350Kg;
            int i = c17400kM.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17400kM.label = i - Integer.MIN_VALUE;
            } else {
                c17400kM = new C17400kM(interfaceC09350Kg);
            }
        }
        Object obj = c17400kM.result;
        Object obj2 = C0AY.A02;
        int i2 = c17400kM.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            Object obj3 = c17400kM.L$0;
            C0AX.A01(obj);
            return obj3;
        }
        C0AX.A01(obj);
        InterfaceC17470kT c271517y = new C271517y(collection, 0);
        c17400kM.L$0 = collection;
        c17400kM.label = 1;
        return interfaceC17500kW.collect(c271517y, c17400kM) == obj2 ? obj2 : collection;
    }
}

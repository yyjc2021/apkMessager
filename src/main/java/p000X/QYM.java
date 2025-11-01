package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class QYM {
    public static final QYM A01 = new QYM();
    public final Map A00 = AnonymousClass001.A0w();

    public synchronized void A00(InterfaceC55577Rkk creator, Class parametersClass) {
        Map map = this.A00;
        InterfaceC55577Rkk interfaceC55577Rkk = (InterfaceC55577Rkk) map.get(parametersClass);
        if (interfaceC55577Rkk != null && !interfaceC55577Rkk.equals(creator)) {
            throw AbstractC44810L6p.A0w("Different key creator for parameters class already inserted");
        }
        map.put(parametersClass, creator);
    }
}

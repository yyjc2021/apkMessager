package p000X;

import com.facebook.omnistore.module.OmnistoreComponent;
import java.util.HashMap;
import java.util.Set;

/* renamed from: X.2kA */
/* loaded from: classes2.dex */
public final class C58712kA {
    public final HashMap A00;
    public final HashMap A01;
    public final Set A02;
    public final Set A03;

    public C58712kA() {
        Set setA02 = C272118f.A02(54);
        this.A02 = setA02;
        Set setA022 = C272118f.A02(107);
        this.A03 = setA022;
        this.A00 = new HashMap(setA02.size());
        this.A01 = new HashMap(setA022.size());
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.2kA) */
    public static synchronized C59612nA A00(OmnistoreComponent omnistoreComponent, C58712kA c58712kA) {
        C59612nA c59612nA;
        synchronized (c58712kA) {
            HashMap map = c58712kA.A00;
            Object c59612nA2 = (InterfaceC59602n9) map.get(omnistoreComponent);
            if (c59612nA2 == null) {
                c59612nA2 = new C59612nA(omnistoreComponent);
                map.put(omnistoreComponent, c59612nA2);
            }
            c59612nA = (C59612nA) c59612nA2;
        }
        return c59612nA;
    }
}

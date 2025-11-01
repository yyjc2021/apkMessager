package p000X;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.1aE */
/* loaded from: classes2.dex */
public final class C32551aE {
    public int A00;
    public int A01;
    public InterfaceC89484Fk A02;
    public Set A03;
    public final Set A04;
    public final Set A05;

    public C32551aE(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.A05 = hashSet;
        this.A04 = new HashSet();
        this.A00 = 0;
        this.A01 = 0;
        this.A03 = new HashSet();
        hashSet.add(cls);
        for (Class cls2 : clsArr) {
            if (cls2 == null) {
                throw AnonymousClass001.A0R("Null interface");
            }
        }
        Collections.addAll(this.A05, clsArr);
    }

    public C32541aD A00() {
        if (this.A02 != null) {
            return new C32541aD(this.A02, new HashSet(this.A05), new HashSet(this.A04), this.A03, this.A00, this.A01);
        }
        throw AnonymousClass001.A0P("Missing required property: factory.");
    }

    public void A01(InterfaceC89484Fk interfaceC89484Fk) {
        this.A02 = interfaceC89484Fk;
    }

    public void A02(C32631aO c32631aO) {
        if (!(!this.A05.contains(c32631aO.A02))) {
            throw AnonymousClass001.A0L("Components are not allowed to depend on interfaces they themselves provide.");
        }
        this.A04.add(c32631aO);
    }
}

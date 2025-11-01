package com.google.firebase.iid;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC32811al;
import p000X.AnonymousClass001;
import p000X.C32301Zf;
import p000X.C32541aD;
import p000X.C32551aE;
import p000X.C32631aO;
import p000X.C32641aP;
import p000X.C32651aQ;
import p000X.C32661aR;
import p000X.C32731aa;
import p000X.InterfaceC876746h;

/* loaded from: classes2.dex */
public final class Registrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        C32551aE c32551aE = new C32551aE(FirebaseInstanceId.class, new Class[0]);
        c32551aE.A02(new C32631aO(C32301Zf.class, 1, 0));
        c32551aE.A02(new C32631aO(InterfaceC876746h.class, 1, 0));
        c32551aE.A02(new C32631aO(C32641aP.class, 1, 0));
        c32551aE.A02 = C32651aQ.A00;
        if (!(c32551aE.A00 == 0)) {
            throw AnonymousClass001.A0P("Instantiation type has already been set.");
        }
        c32551aE.A00 = 1;
        C32541aD c32541aDA00 = c32551aE.A00();
        C32551aE c32551aE2 = new C32551aE(C32661aR.class, new Class[0]);
        c32551aE2.A02(new C32631aO(FirebaseInstanceId.class, 1, 0));
        c32551aE2.A02 = C32731aa.A00;
        return Arrays.asList(c32541aDA00, c32551aE2.A00(), AbstractC32811al.A00("fire-iid", "18.0.0"));
    }
}

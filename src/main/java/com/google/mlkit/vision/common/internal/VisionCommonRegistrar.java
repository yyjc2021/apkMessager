package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import p000X.AbstractC56225RyY;
import p000X.AbstractC56693SRw;
import p000X.AbstractC57057Sd4;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C32541aD;
import p000X.C32551aE;
import p000X.C57112Sef;
import p000X.C59404Tnl;
import p000X.SS2;
import p000X.SS4;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        C32551aE c32551aEA0s = AbstractC56225RyY.A0s(C57112Sef.class);
        AbstractC56225RyY.A1F(c32551aEA0s, AbstractC57057Sd4.class, 2);
        C32541aD c32541aDA0t = AbstractC56225RyY.A0t(c32551aEA0s, C59404Tnl.A00);
        AbstractC56693SRw abstractC56693SRw = SS4.A00;
        Object[] objArr = {c32541aDA0t};
        if (objArr[0] == null) {
            StringBuilder sbA0l = AnonymousClass001.A0l(20);
            sbA0l.append("at index ");
            throw AnonymousClass001.A0R(AbstractC93734aB.A1A(sbA0l, 0));
        }
        SS2 ss2 = new SS2();
        ss2.A01 = objArr;
        ss2.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ss2;
    }
}

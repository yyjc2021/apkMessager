package com.fasterxml.jackson.databind.deser.std;

import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.C38921mD;
import p000X.C4MV;
import p000X.EnumC39391nP;

/* loaded from: classes2.dex */
public class NullifyingDeserializer extends StdDeserializer {
    public static final NullifyingDeserializer A00 = new NullifyingDeserializer();
    public static final long serialVersionUID = 1;

    public NullifyingDeserializer() {
        super(Object.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        if (!abstractC78133k5.A1b(EnumC39391nP.A03)) {
            abstractC78133k5.A2B();
            return null;
        }
        while (true) {
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            if (enumC39391nPA22 == null || enumC39391nPA22 == EnumC39391nP.A02) {
                return null;
            }
            abstractC78133k5.A2B();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 1 || iA14 == 3 || iA14 == 5) {
            return abstractC83623uT.A05(abstractC78133k5, c4mv);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        return Boolean.FALSE;
    }
}

package com.fasterxml.jackson.databind;

import java.util.Collection;
import p000X.AbstractC10760Rg;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass581;
import p000X.C0RU;
import p000X.C38921mD;
import p000X.C4MV;
import p000X.C4R5;
import p000X.C54706RJl;
import p000X.EnumC39421nW;
import p000X.EnumC83733ug;
import p000X.InterfaceC89324Ep;
import p000X.QY7;

/* loaded from: classes4.dex */
public abstract class JsonDeserializer implements InterfaceC89324Ep {

    /* loaded from: classes2.dex */
    public abstract class None extends JsonDeserializer {
        public None() {
            throw C0RU.createAndThrow();
        }
    }

    public Object A0L(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT, Object obj) throws C4R5 {
        c4mv.A0d(this);
        return A0Q(abstractC78133k5, c4mv, abstractC83623uT);
    }

    public EnumC83733ug A0M() {
        return EnumC83733ug.DYNAMIC;
    }

    public JsonDeserializer A0N(QY7 qy7) {
        return this;
    }

    public C54706RJl A0O() {
        return null;
    }

    public abstract Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv);

    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        return abstractC83623uT.A05(abstractC78133k5, c4mv);
    }

    public Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        c4mv.A0d(this);
        return A0P(abstractC78133k5, c4mv);
    }

    public Collection A0S() {
        return null;
    }

    public AnonymousClass581 A0T(String str) {
        throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Cannot handle managed/back reference '", str, "': type: value deserializer of type ", AnonymousClass001.A0Y(this), " does not support them"));
    }

    public Object A0U(C4MV c4mv) {
        return B2d(c4mv);
    }

    public EnumC39421nW A0V() {
        return null;
    }

    public Boolean A0W(C38921mD c38921mD) {
        return null;
    }

    public boolean A0X() {
        return false;
    }

    public Class A0Y() {
        return null;
    }

    @Override // p000X.InterfaceC89324Ep
    public Object AWl(C4MV c4mv) {
        return B2d(c4mv);
    }

    @Override // p000X.InterfaceC89324Ep
    public Object B2d(C4MV c4mv) {
        return null;
    }
}

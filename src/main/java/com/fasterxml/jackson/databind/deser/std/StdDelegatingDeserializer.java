package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import p000X.AbstractC10760Rg;
import p000X.AbstractC38111ku;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.C38921mD;
import p000X.C38991mN;
import p000X.C45M;
import p000X.C4MV;
import p000X.ECK;
import p000X.EnumC39421nW;
import p000X.EnumC83733ug;
import p000X.InterfaceC55881Rrc;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;
import p000X.QY7;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class StdDelegatingDeserializer extends StdDeserializer implements C45M, InterfaceC882849j {
    public static final long serialVersionUID = 1;
    public InterfaceC55881Rrc _converter;
    public JsonDeserializer _delegateDeserializer;
    public AbstractC38111ku _delegateType;

    @NeverInline
    public StdDelegatingDeserializer(InterfaceC55881Rrc interfaceC55881Rrc) {
        super(Object.class);
        this._converter = interfaceC55881Rrc;
        this._delegateType = null;
        this._delegateDeserializer = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0L(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT, Object obj) {
        if (ECK.A1b(this._delegateType._class, obj)) {
            return this._delegateDeserializer.A0R(abstractC78133k5, c4mv, obj);
        }
        throw AnonymousClass001.A0q(String.format(AbstractC10760Rg.A0Z("Cannot update object of type %s (using deserializer for type %s)", AnonymousClass001.A0Y(obj)), this._delegateType));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC83733ug A0M() {
        return this._delegateDeserializer.A0M();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public JsonDeserializer A0N(QY7 qy7) {
        C38991mN.A0G(StdDelegatingDeserializer.class, this, "unwrappingDeserializer");
        JsonDeserializer jsonDeserializerA0N = this._delegateDeserializer.A0N(qy7);
        C38991mN.A0G(StdDelegatingDeserializer.class, this, "replaceDelegatee");
        if (jsonDeserializerA0N == this._delegateDeserializer) {
            return this;
        }
        return new StdDelegatingDeserializer(this._delegateType, jsonDeserializerA0N, this._converter);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        Object objA0P = this._delegateDeserializer.A0P(abstractC78133k5, c4mv);
        if (objA0P == null) {
            return null;
        }
        return this._converter.AIO(objA0P);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        Object objA0P = this._delegateDeserializer.A0P(abstractC78133k5, c4mv);
        if (objA0P == null) {
            return null;
        }
        return this._converter.AIO(objA0P);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) {
        if (ECK.A1b(this._delegateType._class, obj)) {
            return this._delegateDeserializer.A0R(abstractC78133k5, c4mv, obj);
        }
        throw AnonymousClass001.A0q(String.format(AbstractC10760Rg.A0Z("Cannot update object of type %s (using deserializer for type %s)", AnonymousClass001.A0Y(obj)), this._delegateType));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Collection A0S() {
        return this._delegateDeserializer.A0S();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        Object objA0U = this._delegateDeserializer.A0U(c4mv);
        if (objA0U == null) {
            return null;
        }
        return this._converter.AIO(objA0U);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return this._delegateDeserializer.A0V();
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        return this._delegateDeserializer.A0W(c38921mD);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        return jsonDeserializer != null && jsonDeserializer.A0X();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Class A0Y() {
        return this._delegateDeserializer.A0Y();
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        JsonDeserializer jsonDeserializer = this._delegateDeserializer;
        if (jsonDeserializer == null) {
            AbstractC38111ku abstractC38111kuAtO = this._converter.AtO(c4mv.A09());
            InterfaceC55881Rrc interfaceC55881Rrc = this._converter;
            JsonDeserializer jsonDeserializerA0F = c4mv.A0F(interfaceC56093Rvi, abstractC38111kuAtO);
            C38991mN.A0G(StdDelegatingDeserializer.class, this, "withDelegate");
            return new StdDelegatingDeserializer(abstractC38111kuAtO, jsonDeserializerA0F, interfaceC55881Rrc);
        }
        JsonDeserializer jsonDeserializerA0H = c4mv.A0H(interfaceC56093Rvi, this._delegateType, jsonDeserializer);
        if (jsonDeserializerA0H == this._delegateDeserializer) {
            return this;
        }
        InterfaceC55881Rrc interfaceC55881Rrc2 = this._converter;
        AbstractC38111ku abstractC38111ku = this._delegateType;
        C38991mN.A0G(StdDelegatingDeserializer.class, this, "withDelegate");
        return new StdDelegatingDeserializer(abstractC38111ku, jsonDeserializerA0H, interfaceC55881Rrc2);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer, p000X.InterfaceC89324Ep
    public Object AWl(C4MV c4mv) {
        Object objAWl = this._delegateDeserializer.AWl(c4mv);
        if (objAWl == null) {
            return null;
        }
        return this._converter.AIO(objAWl);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer, p000X.InterfaceC89324Ep
    public Object B2d(C4MV c4mv) {
        Object objB2d = this._delegateDeserializer.B2d(c4mv);
        if (objB2d == null) {
            return null;
        }
        return this._converter.AIO(objB2d);
    }

    @Override // p000X.C45M
    public void CsC(C4MV c4mv) {
        InterfaceC89324Ep interfaceC89324Ep = this._delegateDeserializer;
        if (interfaceC89324Ep == null || !(interfaceC89324Ep instanceof C45M)) {
            return;
        }
        ((C45M) interfaceC89324Ep).CsC(c4mv);
    }

    @NeverInline
    public StdDelegatingDeserializer(AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, InterfaceC55881Rrc interfaceC55881Rrc) {
        super(abstractC38111ku);
        this._converter = interfaceC55881Rrc;
        this._delegateType = abstractC38111ku;
        this._delegateDeserializer = jsonDeserializer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
